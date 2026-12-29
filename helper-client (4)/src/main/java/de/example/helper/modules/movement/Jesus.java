package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Jesus extends Module {
    public Jesus() {
        super("Jesus", "Auf Wasser/Lava laufen", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        if (mc.player.isSneaking()) return;

        BlockPos pos = mc.player.getBlockPos();
        if (mc.world.getBlockState(pos.down()).isOf(Blocks.WATER)
                || mc.world.getBlockState(pos.down()).isOf(Blocks.LAVA)
                || mc.world.getBlockState(pos).isOf(Blocks.WATER)
                || mc.world.getBlockState(pos).isOf(Blocks.LAVA)) {

            Vec3d vel = mc.player.getVelocity();
            mc.player.setVelocity(vel.x, 0.11, vel.z);
            mc.player.setOnGround(true);
        }
    }
}
