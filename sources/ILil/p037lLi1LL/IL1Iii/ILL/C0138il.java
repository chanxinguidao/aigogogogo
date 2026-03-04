package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.C0139il;
import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL;
import java.util.ArrayList;

/* compiled from: Guideline.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0138il extends iILLL1 {
    public float l1Lll = -1.0f;
    public int I1IILIIL = -1;
    public int ill1LI1l = -1;

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public lLi1LL f1054lIIiIlL = this.iIlLiL;

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public int f1055i11LL = 0;

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public boolean f1053iIl1il = false;

    /* compiled from: Guideline.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.丨il$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f3627IL1Iii;

        static {
            int[] iArr = new int[lLi1LL.IL.values().length];
            f3627IL1Iii = iArr;
            try {
                iArr[lLi1LL.IL.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3627IL1Iii[lLi1LL.IL.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C0138il() {
        this.f1025lIII.clear();
        this.f1025lIII.add(this.f1054lIIiIlL);
        int length = this.f1016LlLLL.length;
        for (int i = 0; i < length; i++) {
            this.f1016LlLLL[i] = this.f1054lIIiIlL;
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    public boolean I1I() {
        return true;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    public void ILil(ILil.p037lLi1LL.IL1Iii.lLi1LL lli1ll) {
        IiL iiL = (IiL) I11li1();
        if (iiL == null) {
            return;
        }
        lLi1LL lli1llMo1828IiL = iiL.mo1828IiL(lLi1LL.IL.LEFT);
        lLi1LL lli1llMo1828IiL2 = iiL.mo1828IiL(lLi1LL.IL.RIGHT);
        iILLL1 iilll1 = this.f1008L111;
        boolean z = iilll1 != null && iilll1.LL1IL[0] == iILLL1.ILil.WRAP_CONTENT;
        if (this.f1055i11LL == 0) {
            lli1llMo1828IiL = iiL.mo1828IiL(lLi1LL.IL.TOP);
            lli1llMo1828IiL2 = iiL.mo1828IiL(lLi1LL.IL.BOTTOM);
            iILLL1 iilll12 = this.f1008L111;
            z = iilll12 != null && iilll12.LL1IL[1] == iILLL1.ILil.WRAP_CONTENT;
        }
        if (this.I1IILIIL != -1) {
            C0139il c0139ilM1919lIlii = lli1ll.m1919lIlii(this.f1054lIIiIlL);
            lli1ll.Ilil(c0139ilM1919lIlii, lli1ll.m1919lIlii(lli1llMo1828IiL), this.I1IILIIL, 6);
            if (z) {
                lli1ll.m1914L11I(lli1ll.m1919lIlii(lli1llMo1828IiL2), c0139ilM1919lIlii, 0, 5);
                return;
            }
            return;
        }
        if (this.ill1LI1l == -1) {
            if (this.l1Lll != -1.0f) {
                lli1ll.m1910IL(ILil.p037lLi1LL.IL1Iii.lLi1LL.iIlLiL(lli1ll, lli1ll.m1919lIlii(this.f1054lIIiIlL), lli1ll.m1919lIlii(lli1llMo1828IiL), lli1ll.m1919lIlii(lli1llMo1828IiL2), this.l1Lll, this.f1053iIl1il));
                return;
            }
            return;
        }
        C0139il c0139ilM1919lIlii2 = lli1ll.m1919lIlii(this.f1054lIIiIlL);
        C0139il c0139ilM1919lIlii3 = lli1ll.m1919lIlii(lli1llMo1828IiL2);
        lli1ll.Ilil(c0139ilM1919lIlii2, c0139ilM1919lIlii3, -this.ill1LI1l, 6);
        if (z) {
            lli1ll.m1914L11I(c0139ilM1919lIlii2, lli1ll.m1919lIlii(lli1llMo1828IiL), 0, 5);
            lli1ll.m1914L11I(c0139ilM1919lIlii3, c0139ilM1919lIlii2, 0, 5);
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: I丨L */
    public void mo1800IL(int i) {
        iILLL1 iilll1I11li1 = I11li1();
        if (iilll1I11li1 == null) {
            return;
        }
        if (m1895ILI() == 1) {
            this.iIlLiL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), 0);
            this.f1034lL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), 0);
            if (this.I1IILIIL != -1) {
                this.iIi1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), this.I1IILIIL);
                this.I11li1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), this.I1IILIIL);
                return;
            } else if (this.ill1LI1l != -1) {
                this.iIi1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.I11li1.m1891lLi1LL(), -this.ill1LI1l);
                this.I11li1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.I11li1.m1891lLi1LL(), -this.ill1LI1l);
                return;
            } else {
                if (this.l1Lll == -1.0f || iilll1I11li1.iIi1() != iILLL1.ILil.FIXED) {
                    return;
                }
                int i2 = (int) (iilll1I11li1.f1037LLlI1 * this.l1Lll);
                this.iIi1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), i2);
                this.I11li1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), i2);
                return;
            }
        }
        this.iIi1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), 0);
        this.I11li1.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIi1.m1891lLi1LL(), 0);
        if (this.I1IILIIL != -1) {
            this.iIlLiL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), this.I1IILIIL);
            this.f1034lL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), this.I1IILIIL);
        } else if (this.ill1LI1l != -1) {
            this.iIlLiL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.f1034lL.m1891lLi1LL(), -this.ill1LI1l);
            this.f1034lL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.f1034lL.m1891lLi1LL(), -this.ill1LI1l);
        } else {
            if (this.l1Lll == -1.0f || iilll1I11li1.m1853lIII() != iILLL1.ILil.FIXED) {
                return;
            }
            int i3 = (int) (iilll1I11li1.f1036 * this.l1Lll);
            this.iIlLiL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), i3);
            this.f1034lL.m1891lLi1LL().m1874IiL(1, iilll1I11li1.iIlLiL.m1891lLi1LL(), i3);
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: I丨iL */
    public lLi1LL mo1828IiL(lLi1LL.IL il) {
        switch (IL1Iii.f3627IL1Iii[il.ordinal()]) {
            case 1:
            case 2:
                if (this.f1055i11LL == 1) {
                    return this.f1054lIIiIlL;
                }
                break;
            case 3:
            case 4:
                if (this.f1055i11LL == 0) {
                    return this.f1054lIIiIlL;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(il.name());
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: L丨1丨1丨I */
    public ArrayList<lLi1LL> mo1837L11I() {
        return this.f1025lIII;
    }

    /* renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void m1893iI1L1Ll(int i) {
        if (i > -1) {
            this.l1Lll = -1.0f;
            this.I1IILIIL = -1;
            this.ill1LI1l = i;
        }
    }

    /* renamed from: iLiLI丨, reason: contains not printable characters */
    public void m1894iLiLI(float f) {
        if (f > -1.0f) {
            this.l1Lll = f;
            this.I1IILIIL = -1;
            this.ill1LI1l = -1;
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: iil1丨 */
    public void mo1845iil1(ILil.p037lLi1LL.IL1Iii.lLi1LL lli1ll) {
        if (I11li1() == null) {
            return;
        }
        int iM1924l = lli1ll.m1924l(this.f1054lIIiIlL);
        if (this.f1055i11LL == 1) {
            LIlLi(iM1924l);
            lI1I1(0);
            iI(I11li1().m1854lIlii());
            ILI1Ll(0);
            return;
        }
        LIlLi(0);
        lI1I1(iM1924l);
        ILI1Ll(I11li1().m1830L111());
        iI(0);
    }

    public void lLIL1(int i) {
        if (i > -1) {
            this.l1Lll = -1.0f;
            this.I1IILIIL = i;
            this.ill1LI1l = -1;
        }
    }

    /* renamed from: 丨ILI, reason: contains not printable characters */
    public int m1895ILI() {
        return this.f1055i11LL;
    }

    /* renamed from: 丨ili丨, reason: contains not printable characters */
    public void m1896ili(int i) {
        if (this.f1055i11LL == i) {
            return;
        }
        this.f1055i11LL = i;
        this.f1025lIII.clear();
        if (this.f1055i11LL == 1) {
            this.f1054lIIiIlL = this.iIi1;
        } else {
            this.f1054lIIiIlL = this.iIlLiL;
        }
        this.f1025lIII.add(this.f1054lIIiIlL);
        int length = this.f1016LlLLL.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f1016LlLLL[i2] = this.f1054lIIiIlL;
        }
    }
}
