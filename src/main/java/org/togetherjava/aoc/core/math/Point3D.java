package org.togetherjava.aoc.core.math;

public record Point3D(double x, double y, double z) {
    public static final Point3D ORIGIN = new Point3D(0, 0, 0);

    public Point3D move(double x, double y, double z) {
        return new Point3D(this.x + x, this.y + y, this.z + z);
    }

    public static Point3D of(double x, double y, double z) {
        return new Point3D(x, y, z);
    }
}
