package de.example.helper.modules.movement;

import de.example.helper.Category;
import de.example.helper.modules.Module;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.Vec3d;

public class Freecam extends Module {
    private Vec3d startPos;
    private float startYaw, startPitch;
    private double camX, camY, camZ;
    private float camYaw, camPitch;

    public Freecam() {
        super("Freecam", "Freie Kamera – Körper bleibt stehen", Category.MOVEMENT);
    }

    @Override
    protected void onEnable() {
        if (mc.player == null) {
            setEnabled(false);
            return;
        }
        startPos = mc.player.getPos();
        startYaw = mc.player.getYaw();
        startPitch = mc.player.getPitch();

        camX = startPos.x;
        camY = startPos.y + mc.player.getStandingEyeHeight();
        camZ = startPos.z;
        camYaw = startYaw;
        camPitch = startPitch;

        mc.options.setPerspective(Perspective.FIRST_PERSON);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;

        // Keep real player still
        mc.player.setVelocity(0, 0, 0);
        mc.player.setPosition(startPos.x, startPos.y, startPos.z);
        mc.player.setYaw(startYaw);
        mc.player.setPitch(startPitch);

        // Camera movement
        double speed = mc.options.sprintKey.isPressed() ? 1.5 : 0.6;
        double forward = 0, strafe = 0, up = 0;

        if (mc.options.forwardKey.isPressed()) forward += 1;
        if (mc.options.backKey.isPressed()) forward -= 1;
        if (mc.options.leftKey.isPressed()) strafe += 1;
        if (mc.options.rightKey.isPressed()) strafe -= 1;
        if (mc.options.jumpKey.isPressed()) up += 1;
        if (mc.options.sneakKey.isPressed()) up -= 1;

        float yaw = mc.player.getYaw(); // still use current look for direction? better use cam
        // Use camera rotation for movement direction
        double rad = Math.toRadians(camYaw);
        camX += (-Math.sin(rad) * forward + Math.cos(rad) * strafe) * speed;
        camZ += (Math.cos(rad) * forward + Math.sin(rad) * strafe) * speed;
        camY += up * speed;

        // Update camera rotation from mouse (player look is locked, so we need another way)
        // Simple: still allow mouse to change player look temporarily then copy
        camYaw = mc.player.getYaw();
        camPitch = mc.player.getPitch();
    }

    @Override
    protected void onDisable() {
        if (mc.player != null && startPos != null) {
            mc.player.setPosition(startPos.x, startPos.y, startPos.z);
            mc.player.setYaw(startYaw);
            mc.player.setPitch(startPitch);
        }
    }

    public double getCamX() { return camX; }
    public double getCamY() { return camY; }
    public double getCamZ() { return camZ; }
    public float getCamYaw() { return camYaw; }
    public float getCamPitch() { return camPitch; }
}
