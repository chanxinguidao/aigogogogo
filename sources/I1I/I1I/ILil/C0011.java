package I1I.I1I.ILil;

import java.util.Objects;

/* compiled from: Point.java */
/* renamed from: I1I.I1I.ILil.丨丨丨丨, reason: contains not printable characters */
/* loaded from: classes.dex */
public class C0011 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final int f2422IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f2423ILil;

    public C0011(int i, int i2) {
        this.f2422IL1Iii = i;
        this.f2423ILil = i2;
    }

    public int IL1Iii() {
        return this.f2422IL1Iii;
    }

    public int ILil() {
        return this.f2423ILil;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0011.class != obj.getClass()) {
            return false;
        }
        C0011 c0011 = (C0011) obj;
        return this.f2422IL1Iii == c0011.f2422IL1Iii && this.f2423ILil == c0011.f2423ILil;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2422IL1Iii), Integer.valueOf(this.f2423ILil));
    }

    public String toString() {
        return I1I.IL1Iii.IL1Iii(new byte[]{98, 90, 12, 8, 17, 73, 74, 8}, I1I.IL1Iii.IL1Iii(new byte[]{86, 4, 92, 86, 0, 2}, I1I.IL1Iii.IL1Iii(new byte[]{81, 7, 0, 1, 81, 85}, "56914e"))) + this.f2422IL1Iii + I1I.IL1Iii.IL1Iii(new byte[]{73, 22, 26, 91}, I1I.IL1Iii.IL1Iii(new byte[]{93, 83, 1, 3, 89, 4}, I1I.IL1Iii.IL1Iii(new byte[]{1, 81, 90, 4, 91, 4}, "948ac7"))) + this.f2423ILil + '}';
    }
}
