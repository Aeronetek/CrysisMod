package com.blaster.crysismod.utilities;

import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.awt.*;

public class ModMath {
    private static final double[] sin = new double[360]; private static boolean sinIsLoaded = false;
    private static final double[] cos = new double[360]; private static boolean cosIsLoaded = false;
    private static final double[] tan = new double[360]; private static boolean tanIsLoaded = false;

    public static class Vectors {
        public static final Vec3 UP_VEC3 = new Vec3(0, 1, 0);
        public static final Vec2 UP_VEC2 = new Vec2(0, 1);

        public static final Vector3f HALF = new Vector3f(0.5f);
        public static final Vector3f NEGATIVE_HALF = new Vector3f(-0.5f);
    }
    public static float Increment(float sourceNumber, float endValue, float speed) {
        if (sourceNumber < endValue) {
            sourceNumber += speed;
            if (sourceNumber > endValue)
                sourceNumber = endValue;
        } else if (sourceNumber > endValue) {
            sourceNumber -= speed;
            if (sourceNumber < endValue)
                sourceNumber = endValue;
        }
        return sourceNumber;
    }

    public static float Increment(float sourceNumber, float endValue) {
        return Increment(sourceNumber, endValue, 0.05f);
    }

    public static double sin(int degrees){
        degrees %= 360;
        if (!sinIsLoaded){
            for (int i = 0; i < 360; i++){
                sin[i] = Math.sin(Math.toRadians(i));
            }
            sinIsLoaded = true;
        }
        if (degrees > 0)
            return sin[degrees];
        else
            return -sin[-degrees];
    }
    public static double cos(int degrees){
        degrees %= 360;
        if (!cosIsLoaded){
            for (int i = 0; i < 360; i++){
                cos[i] = Math.cos(Math.toRadians(i));
            }
            cosIsLoaded = true;
        }
        if (degrees > 0)
            return cos[degrees];
        else
            return cos[-degrees];
    }
    public static double tan(int degrees){
        degrees %= 360;
        if (!tanIsLoaded){
            for (int i = 0; i < 360; i++){
                tan[i] = Math.tan(Math.toRadians(i));
            }
            tanIsLoaded = true;
        }
        if (degrees > 0)
            return tan[degrees];
        else
            return -tan[-degrees];
    }


    public static int findClosestNumber(int number, int divisor) {
        int quotient = number / divisor;
        int possibility1 = divisor * quotient;
        int possibility2 = (number * divisor) > 0 ? (divisor * (quotient + 1)) : (divisor * (quotient - 1));

        if (Math.abs(number - possibility1) < Math.abs(number - possibility2))
            return possibility1;
        else
            return possibility2;
    }

    public static float rotateXCoordinate(float x, float y, int degrees, float anchorX, float anchorY) {
        return (float) ((cos(degrees) * (x - anchorX)) + -(sin(degrees) * (y - anchorY))) + anchorX;
    }

    public static float rotateYCoordinate(float x, float y, int degrees, float anchorX, float anchorY) {
        return (float) ((sin(degrees) * (x - anchorX)) + (cos(degrees) * (y - anchorY))) + anchorY;
    }

    public static Point rotateCoordinate(Point coordinate, int degrees, float anchorX, float anchorY) {
        return new Point((int) rotateXCoordinate(coordinate.x, coordinate.y, degrees, anchorX, anchorY), (int) rotateYCoordinate(coordinate.x, coordinate.y, degrees, anchorX, anchorY));
    }

    public static Point rotateCoordinate(Point coordinate, int  degrees, Point pivotPoint) {
        return rotateCoordinate(coordinate, degrees, pivotPoint.x, pivotPoint.y);
    }

    public static Point rotateCoordinateAroundOrigin(Point coordinate, int  degrees) {
        return rotateCoordinate(coordinate, degrees, 0, 0);
    }

    @SuppressWarnings("All")
    public static int rotateXCoordinateAroundOrigin(int x, int y, int  degrees) {
        return (int) ((cos(degrees) * (x)) + -(sin(degrees) * (y)));
    }
    @SuppressWarnings("All")
    public static int rotateYCoordinateAroundOrigin(int x, int y, int  degrees) {
        return (int) ((sin(degrees) * (x)) + (cos(degrees) * (y)));
    }

}
