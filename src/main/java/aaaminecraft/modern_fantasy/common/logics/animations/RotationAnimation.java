package aaaminecraft.modern_fantasy.common.logics.animations;

public final class RotationAnimation {

    private RotationAnimation(){}

    public static float calculateAngle(long gameTime, float partialTick, float speed){

        double elapsedTime = gameTime + partialTick;
        double angle = elapsedTime * speed;

        return (float) (angle % 360.0D);
    }
}
