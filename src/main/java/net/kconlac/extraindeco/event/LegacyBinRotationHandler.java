package net.kconlac.extraindeco.event;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.WeakHashMap;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.kconlac.extraindeco.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;

public final class LegacyBinRotationHandler {

	private static final String DATA_NAME = "extraindeco_bin_migration";
	private static final String ROTATED_BIN_KEY = "rotated_bin_chunks";
	private static final int CHUNKS_PER_TICK = 4;
	private static final Map<ServerLevel, ArrayDeque<Long>> PENDING = new WeakHashMap<>();

	public static void onChunkLoad(ChunkEvent.Load event) {
		if (!(event.getLevel() instanceof ServerLevel level) || !(event.getChunk() instanceof LevelChunk chunk))
			return;
		long chunkKey = chunk.getPos().toLong();
		if (migrationData(level).rotatedBinChunks.contains(chunkKey))
			return;
		synchronized (PENDING) {
			PENDING.computeIfAbsent(level, key -> new ArrayDeque<>()).add(chunkKey);
		}
	}

	public static void onLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level))
			return;
		for (int processed = 0; processed < CHUNKS_PER_TICK; processed++) {
			Long chunkKey;
			synchronized (PENDING) {
				ArrayDeque<Long> queue = PENDING.get(level);
				chunkKey = queue == null ? null : queue.poll();
			}
			if (chunkKey == null)
				return;
			ChunkPos pos = new ChunkPos(chunkKey);
			LevelChunk chunk = level.getChunkSource().getChunkNow(pos.x, pos.z);
			if (chunk != null)
				rotateBins(level, chunk);
		}
	}

	private static void rotateBins(ServerLevel level, LevelChunk chunk) {
		MigrationData data = migrationData(level);
		if (!data.rotatedBinChunks.add(chunk.getPos().toLong()))
			return;
		data.setDirty();

		LevelChunkSection[] sections = chunk.getSections();
		for (int i = 0; i < sections.length; i++) {
			LevelChunkSection section = sections[i];
			if (section.hasOnlyAir() || !section.maybeHas(state -> state.is(ModBlocks.TRAINBIN.get())))
				continue;
			int baseY = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(i));
			for (int y = 0; y < 16; y++) {
				for (int z = 0; z < 16; z++) {
					for (int x = 0; x < 16; x++) {
						BlockState state = section.getBlockState(x, y, z);
						if (state.is(ModBlocks.TRAINBIN.get())) {
							BlockPos pos = new BlockPos(chunk.getPos().getBlockX(x), baseY + y, chunk.getPos().getBlockZ(z));
							level.setBlock(pos, state.rotate(Rotation.CLOCKWISE_180), Block.UPDATE_ALL);
						}
					}
				}
			}
		}
	}

	private static MigrationData migrationData(ServerLevel level) {
		return level.getDataStorage().computeIfAbsent(MigrationData::load, MigrationData::new, DATA_NAME);
	}

	private static final class MigrationData extends SavedData {
		private final LongSet rotatedBinChunks = new LongOpenHashSet();

		private static MigrationData load(CompoundTag tag) {
			MigrationData data = new MigrationData();
			for (long chunk : tag.getLongArray(ROTATED_BIN_KEY))
				data.rotatedBinChunks.add(chunk);
			return data;
		}

		@Override
		public CompoundTag save(CompoundTag tag) {
			tag.putLongArray(ROTATED_BIN_KEY, rotatedBinChunks.toLongArray());
			return tag;
		}
	}

	private LegacyBinRotationHandler() {
	}
}
