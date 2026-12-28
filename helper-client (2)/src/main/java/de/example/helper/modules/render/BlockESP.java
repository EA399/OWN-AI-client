package de.example.helper.modules.render;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

import java.util.HashSet;
import java.util.Set;

public class BlockESP extends Module {
    private static boolean active = false;
    private static final Set<Block> TARGETS = new HashSet<>();
    private static boolean registered = false;

    static {
        TARGETS.add(Blocks.CHEST);
        TARGETS.add(Blocks.TRAPPED_CHEST);
        TARGETS.add(Blocks.ENDER_CHEST);
        TARGETS.add(Blocks.BARREL);
        TARGETS.add(Blocks.SPAWNER);
        TARGETS.add(Blocks.SHULKER_BOX);
        TARGETS.add(Blocks.DIAMOND_ORE);
        TARGETS.add(Blocks.DEEPSLATE_DIAMOND_ORE);
        TARGETS.add(Blocks.ANCIENT_DEBRIS);
    }

    public BlockESP() {
        super("BlockESP", "Zeigt Chests, Spawner, Ores", Category.RENDER);
        if (!registered) {
            registered = true;
            WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> {
                if (!active) return;
                if (context.matrixStack() == null || context.consumers() == null || context.camera() == null) return;

                MatrixStack matrices = context.matrixStack();
                Vec3d cam = context.camera().getPos();
                VertexConsumerProvider consumers = context.consumers();
                VertexConsumer lines = consumers.getBuffer(RenderLayer.getLines());

                matrices.push();
                matrices.translate(-cam.x, -cam.y, -cam.z);

                BlockPos origin = BlockPos.ofFloored(cam);
                int range = 32;

                for (int x = -range; x <= range; x++) {
                    for (int y = -16; y <= 16; y++) {
                        for (int z = -range; z <= range; z++) {
                            BlockPos pos = origin.add(x, y, z);
                            Block block = context.world().getBlockState(pos).getBlock();
                            if (!TARGETS.contains(block)) continue;

                            float r = 0.2f, g = 1f, b = 0.3f;
                            if (block == Blocks.SPAWNER) { r = 1f; g = 0.2f; b = 0.2f; }
                            else if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
                                r = 0.3f; g = 0.8f; b = 1f;
                            } else if (block == Blocks.ANCIENT_DEBRIS) {
                                r = 0.6f; g = 0.3f; b = 0.1f;
                            } else if (block == Blocks.ENDER_CHEST) {
                                r = 0.6f; g = 0.2f; b = 0.9f;
                            }

                            drawBox(matrices, lines, new Box(pos), r, g, b, 0.9f);
                        }
                    }
                }
                matrices.pop();
            });
        }
    }

    @Override
    protected void onEnable() { active = true; }

    @Override
    protected void onDisable() { active = false; }

    private static void drawBox(MatrixStack matrices, VertexConsumer consumer, Box box,
                                float r, float g, float b, float a) {
        Matrix4f m = matrices.peek().getPositionMatrix();
        float x1 = (float) box.minX, y1 = (float) box.minY, z1 = (float) box.minZ;
        float x2 = (float) box.maxX, y2 = (float) box.maxY, z2 = (float) box.maxZ;

        line(consumer, m, x1, y1, z1, x2, y1, z1, r, g, b, a);
        line(consumer, m, x2, y1, z1, x2, y1, z2, r, g, b, a);
        line(consumer, m, x2, y1, z2, x1, y1, z2, r, g, b, a);
        line(consumer, m, x1, y1, z2, x1, y1, z1, r, g, b, a);
        line(consumer, m, x1, y2, z1, x2, y2, z1, r, g, b, a);
        line(consumer, m, x2, y2, z1, x2, y2, z2, r, g, b, a);
        line(consumer, m, x2, y2, z2, x1, y2, z2, r, g, b, a);
        line(consumer, m, x1, y2, z2, x1, y2, z1, r, g, b, a);
        line(consumer, m, x1, y1, z1, x1, y2, z1, r, g, b, a);
        line(consumer, m, x2, y1, z1, x2, y2, z1, r, g, b, a);
        line(consumer, m, x2, y1, z2, x2, y2, z2, r, g, b, a);
        line(consumer, m, x1, y1, z2, x1, y2, z2, r, g, b, a);
    }

    private static void line(VertexConsumer c, Matrix4f m,
                             float x1, float y1, float z1,
                             float x2, float y2, float z2,
                             float r, float g, float b, float a) {
        c.vertex(m, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        c.vertex(m, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
    }
}
