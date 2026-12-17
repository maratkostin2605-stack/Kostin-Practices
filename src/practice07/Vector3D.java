package practice07;

public class Vector3D {
    private double x;
    private double y;
    private double z;

    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3D() {
        this(0.0, 0.0, 0.0);
    }

    public Vector3D add(Vector3D other) {
        if (other == null) {
            return new Vector3D(this.x, this.y, this.z);
        }
        return new Vector3D(this.x + other.x, this.y + other.y, this.z + other.z);
    }

    public double dotProduct(Vector3D other) {
        if (other == null) {
            return 0.0;
        }
        return this.x * other.x + this.y * other.y + this.z * other.z;
    }

    public Vector3D crossProduct(Vector3D other) {
        if (other == null) {
            return new Vector3D();
        }
        double cx = this.y * other.z - this.z * other.y;
        double cy = this.z * other.x - this.x * other.z;
        double cz = this.x * other.y - this.y * other.x;
        return new Vector3D(cx, cy, cz);
    }

    public boolean isOrthogonalTo(Vector3D other) {
        if (other == null) {
            return false;
        }
        return Math.abs(dotProduct(other)) < 1e-9;
    }

    public boolean isEqualTo(Vector3D other) {
        if (other == null) {
            return false;
        }
        return Math.abs(this.x - other.x) < 1e-9 &&
                Math.abs(this.y - other.y) < 1e-9 &&
                Math.abs(this.z - other.z) < 1e-9;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }
}
