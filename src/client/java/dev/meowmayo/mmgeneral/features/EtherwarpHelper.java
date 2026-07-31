package dev.meowmayo.mmgeneral.features;

import dev.meowmayo.mmgeneral.config.GeneralConfig;
import dev.meowmayo.mmcore.config.settings.ToggleSetting;
import dev.meowmayo.mmcore.rendering.MayoWorldRenderer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

public class EtherwarpHelper {
    private static ToggleSetting etherwarpHelper = (ToggleSetting) GeneralConfig.config.getSetting("Etherwarp Helper");

    private static Set<Block> special = new HashSet<Block>();
    private static Set<Block> blocking = new HashSet<Block>();
    private static Set<Block> fences = new HashSet<Block>();

    static { // this might need to be expanded
        blocking.add(Blocks.PLAYER_HEAD);
        blocking.add(Blocks.PLAYER_WALL_HEAD);
        blocking.add(Blocks.ZOMBIE_HEAD);
        blocking.add(Blocks.ZOMBIE_WALL_HEAD);
        blocking.add(Blocks.SKELETON_SKULL);
        blocking.add(Blocks.SKELETON_WALL_SKULL);
        blocking.add(Blocks.WITHER_SKELETON_SKULL);
        blocking.add(Blocks.WITHER_SKELETON_WALL_SKULL);
        blocking.add(Blocks.FLOWER_POT);

        fences.add(Blocks.ANDESITE_WALL);
        fences.add(Blocks.COBBLESTONE_WALL);
        fences.add(Blocks.BLACKSTONE_WALL);
        fences.add(Blocks.BRICK_WALL);
        fences.add(Blocks.COBBLED_DEEPSLATE_WALL);
        fences.add(Blocks.DEEPSLATE_BRICK_WALL);
        fences.add(Blocks.DEEPSLATE_TILE_WALL);
        fences.add(Blocks.DIORITE_WALL);
        fences.add(Blocks.END_STONE_BRICK_WALL);
        fences.add(Blocks.GRANITE_WALL);
        fences.add(Blocks.MOSSY_COBBLESTONE_WALL);
        fences.add(Blocks.MOSSY_STONE_BRICK_WALL);
        fences.add(Blocks.MUD_BRICK_WALL);
        fences.add(Blocks.NETHER_BRICK_WALL);
        fences.add(Blocks.POLISHED_BLACKSTONE_WALL);
        fences.add(Blocks.POLISHED_BLACKSTONE_BRICK_WALL);
        fences.add(Blocks.POLISHED_DEEPSLATE_WALL);
        fences.add(Blocks.PRISMARINE_WALL);
        fences.add(Blocks.RED_SANDSTONE_WALL);
        fences.add(Blocks.RED_NETHER_BRICK_WALL);
        fences.add(Blocks.RESIN_BRICK_WALL);
        fences.add(Blocks.SANDSTONE_WALL);
        fences.add(Blocks.STONE_BRICK_WALL);
        fences.add(Blocks.TUFF_BRICK_WALL);
        fences.add(Blocks.TUFF_WALL);
        fences.add(Blocks.ACACIA_FENCE);
        fences.add(Blocks.BAMBOO_FENCE);
        fences.add(Blocks.BIRCH_FENCE);
        fences.add(Blocks.CHERRY_FENCE);
        fences.add(Blocks.CRIMSON_FENCE);
        fences.add(Blocks.JUNGLE_FENCE);
        fences.add(Blocks.MANGROVE_FENCE);
        fences.add(Blocks.OAK_FENCE);
        fences.add(Blocks.SPRUCE_FENCE);
        fences.add(Blocks.DARK_OAK_FENCE);
        fences.add(Blocks.WARPED_FENCE);
        fences.add(Blocks.PALE_OAK_FENCE);
        fences.add(Blocks.NETHER_BRICK_FENCE);

        special.add(Blocks.TORCH);
        special.add(Blocks.WALL_TORCH);
        special.add(Blocks.TRIPWIRE);
        special.add(Blocks.PLAYER_HEAD);
        special.add(Blocks.PLAYER_WALL_HEAD);
        special.add(Blocks.ZOMBIE_HEAD);
        special.add(Blocks.ZOMBIE_WALL_HEAD);
        special.add(Blocks.SKELETON_SKULL);
        special.add(Blocks.SKELETON_WALL_SKULL);
        special.add(Blocks.WITHER_SKELETON_SKULL);
        special.add(Blocks.WITHER_SKELETON_WALL_SKULL);
        special.add(Blocks.TRIPWIRE_HOOK);
        special.add(Blocks.LEVER);
        special.add(Blocks.BAMBOO_BUTTON);
        special.add(Blocks.ACACIA_BUTTON);
        special.add(Blocks.BIRCH_BUTTON);
        special.add(Blocks.CHERRY_BUTTON);
        special.add(Blocks.CRIMSON_BUTTON);
        special.add(Blocks.OAK_BUTTON);
        special.add(Blocks.DARK_OAK_BUTTON);
        special.add(Blocks.JUNGLE_BUTTON);
        special.add(Blocks.MANGROVE_BUTTON);
        special.add(Blocks.PALE_OAK_BUTTON);
        special.add(Blocks.SPRUCE_BUTTON);
        special.add(Blocks.WARPED_BUTTON);
        special.add(Blocks.STONE_BUTTON);
        special.add(Blocks.POLISHED_BLACKSTONE_BUTTON);
        special.add(Blocks.FLOWER_POT);
        special.add(Blocks.ACACIA_SAPLING);
        special.add(Blocks.BAMBOO_SAPLING);
        special.add(Blocks.BIRCH_SAPLING);
        special.add(Blocks.CHERRY_SAPLING);
        special.add(Blocks.DARK_OAK_SAPLING);
        special.add(Blocks.JUNGLE_SAPLING);
        special.add(Blocks.PALE_OAK_SAPLING);
        special.add(Blocks.OAK_SAPLING);
        special.add(Blocks.SPRUCE_SAPLING);
        special.add(Blocks.TALL_DRY_GRASS);
        special.add(Blocks.TALL_GRASS);
        special.add(Blocks.TALL_SEAGRASS);
        special.add(Blocks.SHORT_DRY_GRASS);
        special.add(Blocks.SHORT_GRASS);
        special.add(Blocks.SEAGRASS);
        special.add(Blocks.FIRE);
        special.add(Blocks.RAIL);
        special.add(Blocks.ACTIVATOR_RAIL);
        special.add(Blocks.DETECTOR_RAIL);
        special.add(Blocks.POWERED_RAIL);
        special.add(Blocks.REDSTONE_WIRE);
        special.add(Blocks.REDSTONE_TORCH);
        special.add(Blocks.REDSTONE_WALL_TORCH);
        special.add(Blocks.LADDER);
        special.add(Blocks.ACACIA_PRESSURE_PLATE);
        special.add(Blocks.BAMBOO_PRESSURE_PLATE);
        special.add(Blocks.BIRCH_PRESSURE_PLATE);
        special.add(Blocks.CHERRY_PRESSURE_PLATE);
        special.add(Blocks.CRIMSON_PRESSURE_PLATE);
        special.add(Blocks.DARK_OAK_PRESSURE_PLATE);
        special.add(Blocks.JUNGLE_PRESSURE_PLATE);
        special.add(Blocks.PALE_OAK_PRESSURE_PLATE);
        special.add(Blocks.OAK_PRESSURE_PLATE);
        special.add(Blocks.SPRUCE_PRESSURE_PLATE);
        special.add(Blocks.WARPED_PRESSURE_PLATE);
        special.add(Blocks.STONE_PRESSURE_PLATE);
        special.add(Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE);
        special.add(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE);
        special.add(Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE);
        special.add(Blocks.ALLIUM);
        special.add(Blocks.CORNFLOWER);
        special.add(Blocks.POPPY);
        special.add(Blocks.RED_TULIP);
        special.add(Blocks.AZURE_BLUET);
        special.add(Blocks.DANDELION);
        special.add(Blocks.TORCHFLOWER);
        special.add(Blocks.WHITE_TULIP);
        special.add(Blocks.BLUE_ORCHID);
        special.add(Blocks.CLOSED_EYEBLOSSOM);
        special.add(Blocks.LILY_OF_THE_VALLEY);
        special.add(Blocks.ORANGE_TULIP);
        special.add(Blocks.WITHER_ROSE);
        special.add(Blocks.OPEN_EYEBLOSSOM);
        special.add(Blocks.OXEYE_DAISY);
        special.add(Blocks.PINK_TULIP);
        special.add(Blocks.LILAC);
        special.add(Blocks.PEONY);
        special.add(Blocks.PITCHER_PLANT);
        special.add(Blocks.ROSE_BUSH);
        special.add(Blocks.SUNFLOWER);
        special.add(Blocks.CANDLE);
        special.add(Blocks.FERN);
        special.add(Blocks.LARGE_FERN);
        special.add(Blocks.VINE);
    }

    public static final double range = 61.0;
    public static final double step = 0.1;

    public static BlockPos hitBlock = null;
    public static int renderId = -1;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;
            Level world = mc.level;

            if (player == null || world == null) return;

            if (etherwarpHelper.getValue()) {
                ItemStack held = player.getMainHandItem();
                if (held.isEmpty()) return;

                boolean isAotv = (held.getDisplayName().getString().toLowerCase().contains("aspect of the void") && held.getItem() == Items.DIAMOND_SHOVEL);

                if (!player.isCrouching() || !isAotv) {
                    hitBlock = null;
                    if (renderId != -1) {
                        MayoWorldRenderer.removeBox(renderId);
                        renderId = -1;
                    }
                    return;
                }

                Vec3 eye = player.getEyePosition(1.0F);
                Vec3 look = player.getLookAngle();

                double x = eye.x;
                double y = eye.y;
                double z = eye.z;

                for (double d = 0; d <= range; d += step) {
                    // Move along look vector
                    x += look.x * step;
                    y += look.y * step;
                    z += look.z * step;

                    BlockPos pos = BlockPos.containing(x, y, z);
                    Block block = world.getBlockState(pos).getBlock();

                    if (block != Blocks.AIR) {
                        if (special.contains(block)) continue;

                        if (fences.contains(block)) {
                            pos = pos.above(1);
                        }

                        BlockPos above1 = pos.above(1);
                        BlockPos above2 = pos.above(2);

                        Block blockAbove1 = world.getBlockState(above1).getBlock();
                        Block blockAbove2 = world.getBlockState(above2).getBlock();

                        boolean allowed = (
                                ((blockAbove1 == Blocks.AIR || special.contains(blockAbove1)) && !blocking.contains(blockAbove1)) &&
                                        ((blockAbove2 == Blocks.AIR || special.contains(blockAbove2)) && !blocking.contains(blockAbove2))
                        );

                        if (!allowed) continue;

                        if (hitBlock == null || (hitBlock.getX() != x || hitBlock.getY() != y || hitBlock.getZ() != z)) {
                            hitBlock = pos;

                            double rX = hitBlock.getX()+0.5;
                            double rY = hitBlock.getY()+0.5;
                            double rZ = hitBlock.getZ()+0.5;

                            if (renderId != -1) {
                                MayoWorldRenderer.moveBox(renderId, rX, rY, rZ);
                            } else {
                                renderId = MayoWorldRenderer.addBox(rX, rY, rZ, 1.05f, 0xFF0000FF, true, false);
                            }
                        }
                        return; // first solid block found
                    }
                }

                hitBlock = null;
                if (renderId != -1) {
                    MayoWorldRenderer.removeBox(renderId);
                    renderId = -1;
                }
            }
        });
    }
}

