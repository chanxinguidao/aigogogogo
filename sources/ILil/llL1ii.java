package Ilil;

import javax.annotation.Nullable;

/* compiled from: Segment.java */
/* renamed from: Ilil.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public final class llL1ii {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3699I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f3700IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3701ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3702Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f1157IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public llL1ii f1158iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public llL1ii f1159lLi1LL;

    public llL1ii() {
        this.f3700IL1Iii = new byte[8192];
        this.f3702Ilil = true;
        this.f1157IL = false;
    }

    public final llL1ii I1I(llL1ii lll1ii) {
        lll1ii.f1158iILLL1 = this;
        lll1ii.f1159lLi1LL = this.f1159lLi1LL;
        this.f1159lLi1LL.f1158iILLL1 = lll1ii;
        this.f1159lLi1LL = lll1ii;
        return lll1ii;
    }

    public final void IL1Iii() {
        llL1ii lll1ii = this.f1158iILLL1;
        if (lll1ii == this) {
            throw new IllegalStateException();
        }
        if (lll1ii.f3702Ilil) {
            int i = this.f3699I1I - this.f3701ILil;
            if (i > (8192 - lll1ii.f3699I1I) + (lll1ii.f1157IL ? 0 : lll1ii.f3701ILil)) {
                return;
            }
            m2043iILLL1(lll1ii, i);
            ILil();
            lIlii.IL1Iii(this);
        }
    }

    @Nullable
    public final llL1ii ILil() {
        llL1ii lll1ii = this.f1159lLi1LL;
        llL1ii lll1ii2 = lll1ii != this ? lll1ii : null;
        llL1ii lll1ii3 = this.f1158iILLL1;
        lll1ii3.f1159lLi1LL = lll1ii;
        this.f1159lLi1LL.f1158iILLL1 = lll1ii3;
        this.f1159lLi1LL = null;
        this.f1158iILLL1 = null;
        return lll1ii2;
    }

    public final llL1ii Ilil(int i) {
        llL1ii lll1iiILil;
        if (i <= 0 || i > this.f3699I1I - this.f3701ILil) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            lll1iiILil = m2042IL();
        } else {
            lll1iiILil = lIlii.ILil();
            System.arraycopy(this.f3700IL1Iii, this.f3701ILil, lll1iiILil.f3700IL1Iii, 0, i);
        }
        lll1iiILil.f3699I1I = lll1iiILil.f3701ILil + i;
        this.f3701ILil += i;
        this.f1158iILLL1.I1I(lll1iiILil);
        return lll1iiILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final llL1ii m2042IL() {
        this.f1157IL = true;
        return new llL1ii(this.f3700IL1Iii, this.f3701ILil, this.f3699I1I, true, false);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2043iILLL1(llL1ii lll1ii, int i) {
        if (!lll1ii.f3702Ilil) {
            throw new IllegalArgumentException();
        }
        int i2 = lll1ii.f3699I1I;
        if (i2 + i > 8192) {
            if (lll1ii.f1157IL) {
                throw new IllegalArgumentException();
            }
            int i3 = lll1ii.f3701ILil;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = lll1ii.f3700IL1Iii;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            lll1ii.f3699I1I -= lll1ii.f3701ILil;
            lll1ii.f3701ILil = 0;
        }
        System.arraycopy(this.f3700IL1Iii, this.f3701ILil, lll1ii.f3700IL1Iii, lll1ii.f3699I1I, i);
        lll1ii.f3699I1I += i;
        this.f3701ILil += i;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final llL1ii m2044lLi1LL() {
        return new llL1ii((byte[]) this.f3700IL1Iii.clone(), this.f3701ILil, this.f3699I1I, false, true);
    }

    public llL1ii(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f3700IL1Iii = bArr;
        this.f3701ILil = i;
        this.f3699I1I = i2;
        this.f1157IL = z;
        this.f3702Ilil = z2;
    }
}
