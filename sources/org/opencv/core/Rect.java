package org.opencv.core;

import I1I.IL1Iii;

/* loaded from: classes.dex */
public class Rect {
    public int height;
    public int width;
    public int x;
    public int y;

    public Rect(int i, int i2, int i3, int i4) {
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
    }

    public double area() {
        return this.width * this.height;
    }

    public Point br() {
        return new Point(this.x + this.width, this.y + this.height);
    }

    public boolean contains(Point point) {
        double d = this.x;
        double d2 = point.x;
        if (d <= d2 && d2 < r0 + this.width) {
            double d3 = this.y;
            double d4 = point.y;
            if (d3 <= d4 && d4 < r0 + this.height) {
                return true;
            }
        }
        return false;
    }

    public boolean empty() {
        return this.width <= 0 || this.height <= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) obj;
        return this.x == rect.x && this.y == rect.y && this.width == rect.width && this.height == rect.height;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.height);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.width);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.x);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.y);
        return (i2 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)));
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.x = dArr.length > 0 ? (int) dArr[0] : 0;
            this.y = dArr.length > 1 ? (int) dArr[1] : 0;
            this.width = dArr.length > 2 ? (int) dArr[2] : 0;
            this.height = dArr.length > 3 ? (int) dArr[3] : 0;
            return;
        }
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
    }

    public Size size() {
        return new Size(this.width, this.height);
    }

    public Point tl() {
        return new Point(this.x, this.y);
    }

    public String toString() {
        return IL1Iii.IL1Iii(new byte[]{74}, IL1Iii.IL1Iii(new byte[]{83, 93, 6, 1, 95, 0}, IL1Iii.IL1Iii(new byte[]{80, 0, 81, 14, 87, 95}, "2de819"))) + this.x + IL1Iii.IL1Iii(new byte[]{26, 24}, IL1Iii.IL1Iii(new byte[]{80, 1, 1, 93, 80, 8}, IL1Iii.IL1Iii(new byte[]{84, 13, 0, 91, 81, 81}, "249bea"))) + this.y + IL1Iii.IL1Iii(new byte[]{21, 18}, IL1Iii.IL1Iii(new byte[]{9, 4, 14, 3, 13, 7}, IL1Iii.IL1Iii(new byte[]{85, 84, 0, 83, 91, 4}, "eb6fc6"))) + this.width + IL1Iii.IL1Iii(new byte[]{28}, IL1Iii.IL1Iii(new byte[]{0, 93, 5, 13, 7, 7}, IL1Iii.IL1Iii(new byte[]{5, 1, 4, 86, 2, 0}, "a8ec2a"))) + this.height + IL1Iii.IL1Iii(new byte[]{73}, IL1Iii.IL1Iii(new byte[]{6, 86, 1, 1, 6, 83}, IL1Iii.IL1Iii(new byte[]{11, 14, 15, 0, 81, 94}, "996148")));
    }

    public Rect clone() {
        return new Rect(this.x, this.y, this.width, this.height);
    }

    public Rect() {
        this(0, 0, 0, 0);
    }

    public Rect(Point point, Point point2) {
        double d = point.x;
        double d2 = point2.x;
        int i = (int) (d < d2 ? d : d2);
        this.x = i;
        double d3 = point.y;
        double d4 = point2.y;
        int i2 = (int) (d3 < d4 ? d3 : d4);
        this.y = i2;
        this.width = ((int) (d <= d2 ? d2 : d)) - i;
        this.height = ((int) (d3 <= d4 ? d4 : d3)) - i2;
    }

    public Rect(Point point, Size size) {
        this((int) point.x, (int) point.y, (int) size.width, (int) size.height);
    }

    public Rect(double[] dArr) {
        set(dArr);
    }
}
