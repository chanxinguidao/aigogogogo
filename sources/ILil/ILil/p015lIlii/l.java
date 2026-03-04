package ILil.ILil.p015lIlii;

/* compiled from: RtlSpacingHelper.java */
/* renamed from: ILil.ILil.lI丨lii.丨l丨, reason: invalid class name */
/* loaded from: classes.dex */
public class l {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f2950IL1Iii = 0;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2951ILil = 0;

    /* renamed from: I1I, reason: collision with root package name */
    public int f2949I1I = Integer.MIN_VALUE;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f510IL = Integer.MIN_VALUE;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2952Ilil = 0;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f513lLi1LL = 0;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f512iILLL1 = false;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f511IiL = false;

    public int I1I() {
        return this.f2951ILil;
    }

    public int IL1Iii() {
        return this.f512iILLL1 ? this.f2950IL1Iii : this.f2951ILil;
    }

    public int ILil() {
        return this.f2950IL1Iii;
    }

    public void Ilil(int i, int i2) {
        this.f511IiL = false;
        if (i != Integer.MIN_VALUE) {
            this.f2952Ilil = i;
            this.f2950IL1Iii = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f513lLi1LL = i2;
            this.f2951ILil = i2;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m1038IL() {
        return this.f512iILLL1 ? this.f2951ILil : this.f2950IL1Iii;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1039iILLL1(int i, int i2) {
        this.f2949I1I = i;
        this.f510IL = i2;
        this.f511IiL = true;
        if (this.f512iILLL1) {
            if (i2 != Integer.MIN_VALUE) {
                this.f2950IL1Iii = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f2951ILil = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f2950IL1Iii = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f2951ILil = i2;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1040lLi1LL(boolean z) {
        if (z == this.f512iILLL1) {
            return;
        }
        this.f512iILLL1 = z;
        if (!this.f511IiL) {
            this.f2950IL1Iii = this.f2952Ilil;
            this.f2951ILil = this.f513lLi1LL;
            return;
        }
        if (z) {
            int i = this.f510IL;
            if (i == Integer.MIN_VALUE) {
                i = this.f2952Ilil;
            }
            this.f2950IL1Iii = i;
            int i2 = this.f2949I1I;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f513lLi1LL;
            }
            this.f2951ILil = i2;
            return;
        }
        int i3 = this.f2949I1I;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.f2952Ilil;
        }
        this.f2950IL1Iii = i3;
        int i4 = this.f510IL;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f513lLi1LL;
        }
        this.f2951ILil = i4;
    }
}
