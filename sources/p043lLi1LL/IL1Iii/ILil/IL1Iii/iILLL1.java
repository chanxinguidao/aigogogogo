package p043lLi1LL.IL1Iii.ILil.IL1Iii;

/* compiled from: GeneralPurposeBit.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public final class iILLL1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f4618IL1Iii = false;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f4619ILil = false;

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4617I1I = false;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f2127IL = false;

    public static iILLL1 IL1Iii(byte[] bArr, int i) {
        int iIlil = l.Ilil(bArr, i);
        iILLL1 iilll1 = new iILLL1();
        iilll1.ILil((iIlil & 8) != 0);
        iilll1.Ilil((iIlil & 2048) != 0);
        iilll1.m2866IL((iIlil & 64) != 0);
        iilll1.I1I((iIlil & 1) != 0);
        return iilll1;
    }

    public void I1I(boolean z) {
        this.f4617I1I = z;
    }

    public void ILil(boolean z) {
        this.f4619ILil = z;
    }

    public void Ilil(boolean z) {
        this.f4618IL1Iii = z;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2866IL(boolean z) {
        this.f2127IL = z;
        if (z) {
            I1I(true);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof iILLL1)) {
            return false;
        }
        iILLL1 iilll1 = (iILLL1) obj;
        return iilll1.f4617I1I == this.f4617I1I && iilll1.f2127IL == this.f2127IL && iilll1.f4618IL1Iii == this.f4618IL1Iii && iilll1.f4619ILil == this.f4619ILil;
    }

    public int hashCode() {
        return (((((((this.f4617I1I ? 1 : 0) * 17) + (this.f2127IL ? 1 : 0)) * 13) + (this.f4618IL1Iii ? 1 : 0)) * 7) + (this.f4619ILil ? 1 : 0)) * 3;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2867iILLL1() {
        return this.f4618IL1Iii;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2868lLi1LL() {
        return this.f4617I1I;
    }
}
