package com.RGB_people.threedmodellib.util;

import net.minecraft.world.phys.Vec3;

public class MathUtils {

    public static final float DEG_TO_RAD = (float) (Math.PI / 180.0);
    public static final float RAD_TO_DEG = (float) (180.0 / Math.PI);

    public static float toRadians(float degrees) {
        return degrees * DEG_TO_RAD;
    }

    public static float toDegrees(float radians) {
        return radians * RAD_TO_DEG;
    }

    public static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    public static Vec3 lerp(Vec3 a, Vec3 b, float t) {
        return new Vec3(
            lerp((float)a.x, (float)b.x, t),
            lerp((float)a.y, (float)b.y, t),
            lerp((float)a.z, (float)b.z, t)
        );
    }

    public static float easeInOutCubic(float t) {
        return t < 0.5 ? 4 * t * t * t : 1 - (float)Math.pow(-2 * t + 2, 3) / 2;
    }

    public static float easeOutQuad(float t) {
        return 1 - (1 - t) * (1 - t);
    }

    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public static float clamp01(float value) {
        return clamp(value, 0.0f, 1.0f);
    }

    public static float wrapAngle(float angle) {
        angle %= 360.0f;
        if (angle > 180.0f) {
            angle -= 360.0f;
        } else if (angle < -180.0f) {
            angle += 360.0f;
        }
        return angle;
    }

    public static float distance(float x1, float y1, float z1, float x2, float y2, float z2) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float dz = z2 - z1;
        return (float)Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static float distanceSquared(float x1, float y1, float z1, float x2, float y2, float z2) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float dz = z2 - z1;
        return dx * dx + dy * dy + dz * dz;
    }

    public static float[] normalizeVector(float x, float y, float z) {
        float length = (float)Math.sqrt(x * x + y * y + z * z);
        if (length > 0.0f) {
            return new float[]{x / length, y / length, z / length};
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    public static float dotProduct(float x1, float y1, float z1, float x2, float y2, float z2) {
        return x1 * x2 + y1 * y2 + z1 * z2;
    }

    public static float[] crossProduct(float x1, float y1, float z1, float x2, float y2, float z2) {
        return new float[]{
            y1 * z2 - z1 * y2,
            z1 * x2 - x1 * z2,
            x1 * y2 - y1 * x2
        };
    }

    public static float[] createRotationMatrix(float pitch, float yaw, float roll) {
        float radPitch = toRadians(pitch);
        float radYaw = toRadians(yaw);
        float radRoll = toRadians(roll);

        float cosPitch = (float)Math.cos(radPitch);
        float sinPitch = (float)Math.sin(radPitch);
        float cosYaw = (float)Math.cos(radYaw);
        float sinYaw = (float)Math.sin(radYaw);
        float cosRoll = (float)Math.cos(radRoll);
        float sinRoll = (float)Math.sin(radRoll);

        return new float[]{
            cosYaw * cosRoll,
            -cosYaw * sinRoll,
            sinYaw,

            sinPitch * sinYaw * cosRoll + cosPitch * sinRoll,
            -sinPitch * sinYaw * sinRoll + cosPitch * cosRoll,
            -sinPitch * cosYaw,

            -cosPitch * sinYaw * cosRoll + sinPitch * sinRoll,
            cosPitch * sinYaw * sinRoll + sinPitch * cosRoll,
            cosPitch * cosYaw
        };
    }

    public static float[] transformPoint(float[] point, float[] matrix) {
        return new float[]{
            point[0] * matrix[0] + point[1] * matrix[1] + point[2] * matrix[2],
            point[0] * matrix[3] + point[1] * matrix[4] + point[2] * matrix[5],
            point[0] * matrix[6] + point[1] * matrix[7] + point[2] * matrix[8]
        };
    }

    public static float smoothDamp(float current, float target, float[] currentVelocity, float smoothTime, float deltaTime) {
        smoothTime = Math.max(0.0001f, smoothTime);
        float omega = 2.0f / smoothTime;
        float x = omega * deltaTime;
        float exp = 1.0f / (1.0f + x + 0.48f * x * x + 0.235f * x * x * x);
        float change = current - target;
        float temp = (currentVelocity[0] + omega * change) * deltaTime;
        currentVelocity[0] = (currentVelocity[0] - omega * temp) * exp;
        return target + (change + temp) * exp;
    }

    public static float mapRange(float value, float fromMin, float fromMax, float toMin, float toMax) {
        return toMin + (value - fromMin) * (toMax - toMin) / (fromMax - fromMin);
    }

    public static boolean approximately(float a, float b, float tolerance) {
        return Math.abs(a - b) <= tolerance;
    }

    public static boolean approximately(float a, float b) {
        return approximately(a, b, 0.0001f);
    }

    public static float angleBetweenVectors(float x1, float y1, float z1, float x2, float y2, float z2) {
        float dot = dotProduct(x1, y1, z1, x2, y2, z2);
        float mag1 = (float)Math.sqrt(x1 * x1 + y1 * y1 + z1 * z1);
        float mag2 = (float)Math.sqrt(x2 * x2 + y2 * y2 + z2 * z2);

        if (mag1 > 0 && mag2 > 0) {
            float cosAngle = dot / (mag1 * mag2);
            return toDegrees((float)Math.acos(Math.max(-1.0f, Math.min(1.0f, cosAngle))));
        }
        return 0.0f;
    }
}
