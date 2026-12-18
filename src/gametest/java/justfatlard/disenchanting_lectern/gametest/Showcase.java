package justfatlard.disenchanting_lectern.gametest;

import justfatlard.pandorical.gametest.Pictures;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerConnection;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The picture for the readme and the mod page: a lectern in front of a wall of bookshelves, a
 * blank book open on it, and hung either side of it what came of the last one: an enchanted book,
 * and the diamond pickaxe it was taken off, clean.
 *
 * <p>The book and the pickaxe are the lectern's own work, done the way a player's click does it,
 * not items summoned to look like it.
 */
public final class Showcase implements FabricClientGameTest {
	private static final long SEED = 20261218L;

	@Override
	public void runTest(ClientGameTestContext context) {
		// Only a picture comes of this, so without -Ppictures its world is not built at all.
		if (!Pictures.wanted()) return;
		try (TestSingleplayerContext world = Pictures.world(context, SEED)) {
			TestServerContext server = world.getServer();
			TestServerConnection connection = world.getConnection();
			connection.waitForChunksRender();

			BlockPos at = server.computeOnServer(s -> {
				BlockPos spawn = connection.getServerPlayer().blockPosition();
				return Pictures.dryGround(s.overworld(), spawn.getX(), spawn.getZ(), 24);
			});
			if (at == null) throw new AssertionError("no dry ground near spawn");
			server.runOnServer(s -> {
				ServerLevel level = s.overworld();
				Pictures.clearAround(level, at, 10, 8);
				for (BlockPos pos : BlockPos.betweenClosed(at.offset(-5, -1, -6), at.offset(5, -1, 2))) {
					level.setBlock(pos, Blocks.DARK_OAK_PLANKS.defaultBlockState(), 3);
					for (int up = 1; up <= 6; up++) level.setBlock(pos.above(up), Blocks.AIR.defaultBlockState(), 3);
				}
				for (BlockPos pos : BlockPos.betweenClosed(at.offset(-5, 0, 2), at.offset(5, 3, 2))) {
					level.setBlock(pos, Blocks.BOOKSHELF.defaultBlockState(), 3);
				}
				level.setBlock(at.offset(-3, 1, 1), Blocks.LANTERN.defaultBlockState(), 3);
				level.setBlock(at.offset(-3, 0, 1), Blocks.DARK_OAK_FENCE.defaultBlockState(), 3);

				// The lectern faces the camera, to the north.
				BlockPos lectern = at.above(0);
				laid(level, lectern);
				ServerPlayer player = connection.getServerPlayer();
				ItemStack pickaxe = new ItemStack(Items.DIAMOND_PICKAXE);
				ItemEnchantments.Mutable on = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
				var enchantments = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
				on.set(enchantments.getOrThrow(Enchantments.EFFICIENCY), 4);
				on.set(enchantments.getOrThrow(Enchantments.FORTUNE), 2);
				on.set(enchantments.getOrThrow(Enchantments.UNBREAKING), 3);
				pickaxe.set(DataComponents.ENCHANTMENTS, on.toImmutable());
				player.setItemInHand(InteractionHand.MAIN_HAND, pickaxe);
				var used = player.gameMode.useItemOn(player, level, pickaxe, InteractionHand.MAIN_HAND,
					new BlockHitResult(Vec3.atCenterOf(lectern).add(0, 0.5, 0), Direction.UP, lectern, false));
				if (!used.consumesAction()) throw new AssertionError("the lectern did not take the enchantments off: " + used);
				if (!pickaxe.getEnchantments().isEmpty()) throw new AssertionError("the pickaxe kept its enchantments");
				var books = level.getEntitiesOfClass(ItemEntity.class, new AABB(lectern).inflate(3), item -> item.getItem().is(Items.ENCHANTED_BOOK));
				if (books.size() != 1) throw new AssertionError(books.size() + " books came off the lectern");
				// Both hung on the shelves either side of the lectern, facing the camera, where an
				// item on the floor turned edge-on as often as not.
				ItemEntity book = books.getFirst();
				frame(level, lectern.offset(1, 1, 1), book.getItem().copy());
				frame(level, lectern.offset(-1, 1, 1), pickaxe.copy());
				book.discard();
				player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
				// And a fresh blank book on the lectern, ready for the next.
				laid(level, lectern);
			});

			Pictures.stage(context, server, Pictures.AFTERNOON);
			Pictures.look(server, Vec3.atBottomCenterOf(at).add(-0.9, 0.5, -3.6), Vec3.atBottomCenterOf(at).add(0, 1.0, 0.5));
			Pictures.shoot(context, connection, "lectern");
		}
	}

	/** An item frame on the face of the shelf south of {@code at}, holding this. */
	private static void frame(ServerLevel level, BlockPos at, ItemStack item) {
		var frame = new net.minecraft.world.entity.decoration.ItemFrame(level, at, Direction.NORTH);
		frame.setItem(item, false);
		level.addFreshEntity(frame);
	}

	/** A lectern facing north with a blank book and quill on it. */
	private static void laid(ServerLevel level, BlockPos pos) {
		level.setBlockAndUpdate(pos, Blocks.LECTERN.defaultBlockState()
			.setValue(LecternBlock.FACING, Direction.NORTH).setValue(LecternBlock.HAS_BOOK, true));
		if (level.getBlockEntity(pos) instanceof LecternBlockEntity lectern) lectern.setBook(new ItemStack(Items.WRITABLE_BOOK));
	}
}
