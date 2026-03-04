package org.opencv.core;

import I1I.IL1Iii;

/* loaded from: classes.dex */
public class Point {
    public double x;
    public double y;

    public Point(double d, double d2) {
        this.x = d;
        this.y = d2;
    }

    public double dot(Point point) {
        return (this.x * point.x) + (this.y * point.y);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.x == point.x && this.y == point.y;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.x);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.y);
        return (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public boolean inside(Rect rect) {
        return rect.contains(this);
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.x = dArr.length > 0 ? dArr[0] : 0.0d;
            this.y = dArr.length > 1 ? dArr[1] : 0.0d;
        } else {
            this.x = 0.0d;
            this.y = 0.0d;
        }
    }

    public String toString() {
        return IL1Iii.IL1Iii(new byte[]{78}, IL1Iii.IL1Iii(new byte[]{4, 84, 86, 4, 7, 80}, IL1Iii.IL1Iii(new byte[]{87, 4, 93, 91, 80, 1}, "fe99f2"))) + this.x + IL1Iii.IL1Iii(new byte[]{24, 24}, IL1Iii.IL1Iii(new byte[]{1, 1, 8, 80, 0, 6}, IL1Iii.IL1Iii(new byte[]{84, 95, 6, 84, 85, 7}, "af6a1c"))) + this.y + IL1Iii.IL1Iii(new byte[]{69}, IL1Iii.IL1Iii(new byte[]{8, 89, 0, 11, 1, 4}, IL1Iii.IL1Iii(new byte[]{1, 93, 93, 2, 13, 93}, "1ed048")));
    }

    public Point clone() {
        return new Point(this.x, this.y);
    }

    public Point() {
        this(0.0d, 0.0d);
    }

    public Point(double[] dArr) {
        this();
        set(dArr);
    }
}
