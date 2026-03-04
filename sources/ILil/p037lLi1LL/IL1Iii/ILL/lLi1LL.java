package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.C0139il;

/* compiled from: ConstraintAnchor.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {

    /* renamed from: I1I, reason: collision with root package name */
    public final IL f3619I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f3621ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL f1048IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1049IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public C0139il f1050L11I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public lIiI f3620IL1Iii = new lIiI(this);

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3622Ilil = 0;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1052lLi1LL = -1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public I1I f1051iILLL1 = I1I.NONE;

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.l丨Li1LL$I1I */
    public enum I1I {
        NONE,
        STRONG,
        WEAK
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.l丨Li1LL$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f3624IL1Iii;

        static {
            int[] iArr = new int[IL.values().length];
            f3624IL1Iii = iArr;
            try {
                iArr[IL.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3624IL1Iii[IL.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3624IL1Iii[IL.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3624IL1Iii[IL.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3624IL1Iii[IL.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3624IL1Iii[IL.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3624IL1Iii[IL.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3624IL1Iii[IL.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3624IL1Iii[IL.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.l丨Li1LL$ILil */
    public enum ILil {
        RELAXED,
        STRICT
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.l丨Li1LL$I丨L, reason: invalid class name */
    public enum IL {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public lLi1LL(iILLL1 iilll1, IL il) {
        ILil iLil = ILil.RELAXED;
        this.f1049IiL = 0;
        this.f3621ILil = iilll1;
        this.f3619I1I = il;
    }

    public int I1I() {
        return this.f1049IiL;
    }

    public boolean IL1Iii(lLi1LL lli1ll, int i, int i2, I1I i1i, int i3, boolean z) {
        if (lli1ll == null) {
            this.f1048IL = null;
            this.f3622Ilil = 0;
            this.f1052lLi1LL = -1;
            this.f1051iILLL1 = I1I.NONE;
            this.f1049IiL = 2;
            return true;
        }
        if (!z && !m1887Ll1(lli1ll)) {
            return false;
        }
        this.f1048IL = lli1ll;
        if (i > 0) {
            this.f3622Ilil = i;
        } else {
            this.f3622Ilil = 0;
        }
        this.f1052lLi1LL = i2;
        this.f1051iILLL1 = i1i;
        this.f1049IiL = i3;
        return true;
    }

    public boolean ILL() {
        return this.f1048IL != null;
    }

    public boolean ILil(lLi1LL lli1ll, int i, I1I i1i, int i2) {
        return IL1Iii(lli1ll, i, -1, i1i, i2, false);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1884ILl(ILil.p037lLi1LL.IL1Iii.I1I i1i) {
        C0139il c0139il = this.f1050L11I;
        if (c0139il == null) {
            this.f1050L11I = new C0139il(C0139il.IL1Iii.UNRESTRICTED, null);
        } else {
            c0139il.m1928IL();
        }
    }

    public iILLL1 Ilil() {
        return this.f3621ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m1885IL() {
        lLi1LL lli1ll;
        if (this.f3621ILil.LL1IL() == 8) {
            return 0;
        }
        return (this.f1052lLi1LL <= -1 || (lli1ll = this.f1048IL) == null || lli1ll.f3621ILil.LL1IL() != 8) ? this.f3622Ilil : this.f1052lLi1LL;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public I1I m1886IiL() {
        return this.f1051iILLL1;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m1887Ll1(lLi1LL lli1ll) {
        if (lli1ll == null) {
            return false;
        }
        IL ilM1892il = lli1ll.m1892il();
        IL il = this.f3619I1I;
        if (ilM1892il == il) {
            return il != IL.BASELINE || (lli1ll.Ilil().m1836L1l() && Ilil().m1836L1l());
        }
        switch (IL1Iii.f3624IL1Iii[il.ordinal()]) {
            case 1:
                return (ilM1892il == IL.BASELINE || ilM1892il == IL.CENTER_X || ilM1892il == IL.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = ilM1892il == IL.LEFT || ilM1892il == IL.RIGHT;
                if (lli1ll.Ilil() instanceof C0138il) {
                    return z || ilM1892il == IL.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = ilM1892il == IL.TOP || ilM1892il == IL.BOTTOM;
                if (lli1ll.Ilil() instanceof C0138il) {
                    return z2 || ilM1892il == IL.CENTER_Y;
                }
                return z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f3619I1I.name());
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lLi1LL m1888L11I() {
        return this.f1048IL;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public C0139il m1889iILLL1() {
        return this.f1050L11I;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m1890lIiI() {
        this.f1048IL = null;
        this.f3622Ilil = 0;
        this.f1052lLi1LL = -1;
        this.f1051iILLL1 = I1I.STRONG;
        this.f1049IiL = 0;
        ILil iLil = ILil.RELAXED;
        this.f3620IL1Iii.Ilil();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public lIiI m1891lLi1LL() {
        return this.f3620IL1Iii;
    }

    public String toString() {
        return this.f3621ILil.m1825ILl() + ":" + this.f3619I1I.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public IL m1892il() {
        return this.f3619I1I;
    }
}
