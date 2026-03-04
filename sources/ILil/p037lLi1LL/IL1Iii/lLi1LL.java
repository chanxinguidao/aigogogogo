package ILil.p037lLi1LL.IL1Iii;

import ILil.p037lLi1LL.IL1Iii.C0139il;
import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: LinearSystem.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {
    public static int LlLI1 = 1000;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static iILLL1 f1072llL1ii;

    /* renamed from: I1I, reason: collision with root package name */
    public IL1Iii f3638I1I;
    public final IL1Iii Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final I1I f1076Ll1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil[] f1080lLi1LL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3639IL1Iii = 0;

    /* renamed from: ILil, reason: collision with root package name */
    public HashMap<String, C0139il> f3640ILil = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1074IL = 32;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3641Ilil = 32;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f1078iILLL1 = false;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean[] f1075IiL = new boolean[32];

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1077L11I = 1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f1081il = 0;
    public int ILL = 32;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public C0139il[] f1079lIiI = new C0139il[LlLI1];

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1073ILl = 0;

    /* compiled from: LinearSystem.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.l丨Li1LL$IL1Iii */
    public interface IL1Iii {
        void I1I(IL1Iii iL1Iii);

        void IL1Iii(C0139il c0139il);

        C0139il ILil(lLi1LL lli1ll, boolean[] zArr);

        void clear();

        C0139il getKey();
    }

    public lLi1LL() {
        this.f1080lLi1LL = null;
        this.f1080lLi1LL = new ILil[32];
        m1912L111();
        I1I i1i = new I1I();
        this.f1076Ll1 = i1i;
        this.f3638I1I = new IL(i1i);
        this.Lil = new ILil(i1i);
    }

    public static ILil iIlLiL(lLi1LL lli1ll, C0139il c0139il, C0139il c0139il2, C0139il c0139il3, float f, boolean z) {
        ILil iLilIIi1 = lli1ll.iIi1();
        if (z) {
            lli1ll.m1916iILLL1(iLilIIi1);
        }
        iLilIIi1.m1901L11I(c0139il, c0139il2, c0139il3, f);
        return iLilIIi1;
    }

    public static iILLL1 llliI() {
        return f1072llL1ii;
    }

    public I1I I11L() {
        return this.f1076Ll1;
    }

    public C0139il I11li1() {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1064lIiI++;
        }
        if (this.f1077L11I + 1 >= this.f3641Ilil) {
            m19271();
        }
        C0139il c0139ilIL1Iii = IL1Iii(C0139il.IL1Iii.SLACK, null);
        int i = this.f3639IL1Iii + 1;
        this.f3639IL1Iii = i;
        this.f1077L11I++;
        c0139ilIL1Iii.f3644ILil = i;
        this.f1076Ll1.f3583I1I[i] = c0139ilIL1Iii;
        return c0139ilIL1Iii;
    }

    public void I1I(C0139il c0139il, C0139il c0139il2, int i, float f, C0139il c0139il3, C0139il c0139il4, int i2, int i3) {
        ILil iLilIIi1 = iIi1();
        iLilIIi1.m1902iILLL1(c0139il, c0139il2, i, f, c0139il3, c0139il4, i2);
        if (i3 != 6) {
            iLilIIi1.m1898IL(this, i3);
        }
        m1910IL(iLilIIi1);
    }

    public final C0139il IL1Iii(C0139il.IL1Iii iL1Iii, String str) {
        C0139il c0139ilILil = this.f1076Ll1.f3585ILil.ILil();
        if (c0139ilILil == null) {
            c0139ilILil = new C0139il(iL1Iii, str);
            c0139ilILil.Ilil(iL1Iii, str);
        } else {
            c0139ilILil.m1928IL();
            c0139ilILil.Ilil(iL1Iii, str);
        }
        int i = this.f1073ILl;
        int i2 = LlLI1;
        if (i >= i2) {
            int i3 = i2 * 2;
            LlLI1 = i3;
            this.f1079lIiI = (C0139il[]) Arrays.copyOf(this.f1079lIiI, i3);
        }
        C0139il[] c0139ilArr = this.f1079lIiI;
        int i4 = this.f1073ILl;
        this.f1073ILl = i4 + 1;
        c0139ilArr[i4] = c0139ilILil;
        return c0139ilILil;
    }

    public void ILL(C0139il c0139il, C0139il c0139il2, int i, int i2) {
        ILil iLilIIi1 = iIi1();
        C0139il c0139ilI11li1 = I11li1();
        c0139ilI11li1.f1082IL = 0;
        iLilIIi1.Lil(c0139il, c0139il2, c0139ilI11li1, i);
        if (i2 != 6) {
            m1909ILl(iLilIIi1, (int) (iLilIIi1.f1056IL.m1789lLi1LL(c0139ilI11li1) * (-1.0f)), i2);
        }
        m1910IL(iLilIIi1);
    }

    public void ILil(iILLL1 iilll1, iILLL1 iilll12, float f, int i) {
        lLi1LL.IL il = lLi1LL.IL.LEFT;
        C0139il c0139ilM1919lIlii = m1919lIlii(iilll1.mo1828IiL(il));
        lLi1LL.IL il2 = lLi1LL.IL.TOP;
        C0139il c0139ilM1919lIlii2 = m1919lIlii(iilll1.mo1828IiL(il2));
        lLi1LL.IL il3 = lLi1LL.IL.RIGHT;
        C0139il c0139ilM1919lIlii3 = m1919lIlii(iilll1.mo1828IiL(il3));
        lLi1LL.IL il4 = lLi1LL.IL.BOTTOM;
        C0139il c0139ilM1919lIlii4 = m1919lIlii(iilll1.mo1828IiL(il4));
        C0139il c0139ilM1919lIlii5 = m1919lIlii(iilll12.mo1828IiL(il));
        C0139il c0139ilM1919lIlii6 = m1919lIlii(iilll12.mo1828IiL(il2));
        C0139il c0139ilM1919lIlii7 = m1919lIlii(iilll12.mo1828IiL(il3));
        C0139il c0139ilM1919lIlii8 = m1919lIlii(iilll12.mo1828IiL(il4));
        ILil iLilIIi1 = iIi1();
        double d = f;
        double d2 = i;
        iLilIIi1.LlLI1(c0139ilM1919lIlii2, c0139ilM1919lIlii4, c0139ilM1919lIlii6, c0139ilM1919lIlii8, (float) (Math.sin(d) * d2));
        m1910IL(iLilIIi1);
        ILil iLilIIi12 = iIi1();
        iLilIIi12.LlLI1(c0139ilM1919lIlii, c0139ilM1919lIlii3, c0139ilM1919lIlii5, c0139ilM1919lIlii7, (float) (Math.cos(d) * d2));
        m1910IL(iLilIIi12);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1909ILl(ILil iLil, int i, int i2) {
        iLil.Ilil(LlLI1(i2, null), i);
    }

    public ILil Ilil(C0139il c0139il, C0139il c0139il2, int i, int i2) {
        ILil iLilIIi1 = iIi1();
        iLilIIi1.m1903lIiI(c0139il, c0139il2, i);
        if (i2 != 6) {
            iLilIIi1.m1898IL(this, i2);
        }
        m1910IL(iLilIIi1);
        return iLilIIi1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1910IL(ILil iLil) {
        C0139il c0139ilI11li1;
        if (iLil == null) {
            return;
        }
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1067lLi1LL++;
            if (iLil.f3631Ilil) {
                iilll1.f1063iILLL1++;
            }
        }
        boolean z = true;
        if (this.f1081il + 1 >= this.ILL || this.f1077L11I + 1 >= this.f3641Ilil) {
            m19271();
        }
        boolean z2 = false;
        if (!iLil.f3631Ilil) {
            m1925(iLil);
            if (iLil.iIlLiL()) {
                return;
            }
            iLil.m1905llL1ii();
            if (iLil.m1906lLi1LL(this)) {
                C0139il c0139ilM1920llL1ii = m1920llL1ii();
                iLil.f3629IL1Iii = c0139ilM1920llL1ii;
                m1917lIiI(iLil);
                this.Lil.I1I(iLil);
                LL1IL(this.Lil, true);
                if (c0139ilM1920llL1ii.f3642I1I == -1) {
                    if (iLil.f3629IL1Iii == c0139ilM1920llL1ii && (c0139ilI11li1 = iLil.I11li1(c0139ilM1920llL1ii)) != null) {
                        iILLL1 iilll12 = f1072llL1ii;
                        if (iilll12 != null) {
                            iilll12.f1068il++;
                        }
                        iLil.m1908lL(c0139ilI11li1);
                    }
                    if (!iLil.f3631Ilil) {
                        iLil.f3629IL1Iii.m1929lLi1LL(iLil);
                    }
                    this.f1081il--;
                }
            } else {
                z = false;
            }
            if (!iLil.m1904lIlii()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        m1917lIiI(iLil);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1911IiL(C0139il c0139il, C0139il c0139il2, boolean z) {
        ILil iLilIIi1 = iIi1();
        C0139il c0139ilI11li1 = I11li1();
        c0139ilI11li1.f1082IL = 0;
        iLilIIi1.m1897ILl(c0139il, c0139il2, c0139ilI11li1, 0);
        if (z) {
            m1909ILl(iLilIIi1, (int) (iLilIIi1.f1056IL.m1789lLi1LL(c0139ilI11li1) * (-1.0f)), 1);
        }
        m1910IL(iLilIIi1);
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1912L111() {
        int i = 0;
        while (true) {
            ILil[] iLilArr = this.f1080lLi1LL;
            if (i >= iLilArr.length) {
                return;
            }
            ILil iLil = iLilArr[i];
            if (iLil != null) {
                this.f1076Ll1.f3584IL1Iii.IL1Iii(iLil);
            }
            this.f1080lLi1LL[i] = null;
            i++;
        }
    }

    public final int LL1IL(IL1Iii iL1Iii, boolean z) {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1059IiL++;
        }
        for (int i = 0; i < this.f1077L11I; i++) {
            this.f1075IiL[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            iILLL1 iilll12 = f1072llL1ii;
            if (iilll12 != null) {
                iilll12.f1061L11I++;
            }
            i2++;
            if (i2 >= this.f1077L11I * 2) {
                return i2;
            }
            if (iL1Iii.getKey() != null) {
                this.f1075IiL[iL1Iii.getKey().f3644ILil] = true;
            }
            C0139il c0139ilILil = iL1Iii.ILil(this, this.f1075IiL);
            if (c0139ilILil != null) {
                boolean[] zArr = this.f1075IiL;
                int i3 = c0139ilILil.f3644ILil;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (c0139ilILil != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.f1081il; i5++) {
                    ILil iLil = this.f1080lLi1LL[i5];
                    if (iLil.f3629IL1Iii.f1085iILLL1 != C0139il.IL1Iii.UNRESTRICTED && !iLil.f3631Ilil && iLil.iIi1(c0139ilILil)) {
                        float fM1789lLi1LL = iLil.f1056IL.m1789lLi1LL(c0139ilILil);
                        if (fM1789lLi1LL < 0.0f) {
                            float f2 = (-iLil.f3630ILil) / fM1789lLi1LL;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    ILil iLil2 = this.f1080lLi1LL[i4];
                    iLil2.f3629IL1Iii.f3642I1I = -1;
                    iILLL1 iilll13 = f1072llL1ii;
                    if (iilll13 != null) {
                        iilll13.f1068il++;
                    }
                    iLil2.m1908lL(c0139ilILil);
                    C0139il c0139il = iLil2.f3629IL1Iii;
                    c0139il.f3642I1I = i4;
                    c0139il.m1929lLi1LL(iLil2);
                }
            }
            z2 = true;
        }
        return i2;
    }

    public final void Lil() {
        for (int i = 0; i < this.f1081il; i++) {
            ILil iLil = this.f1080lLi1LL[i];
            iLil.f3629IL1Iii.f3645Ilil = iLil.f3630ILil;
        }
    }

    public C0139il LlLI1(int i, String str) {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1060Ll1++;
        }
        if (this.f1077L11I + 1 >= this.f3641Ilil) {
            m19271();
        }
        C0139il c0139ilIL1Iii = IL1Iii(C0139il.IL1Iii.ERROR, str);
        int i2 = this.f3639IL1Iii + 1;
        this.f3639IL1Iii = i2;
        this.f1077L11I++;
        c0139ilIL1Iii.f3644ILil = i2;
        c0139ilIL1Iii.f1082IL = i;
        this.f1076Ll1.f3583I1I[i2] = c0139ilIL1Iii;
        this.f3638I1I.IL1Iii(c0139ilIL1Iii);
        return c0139ilIL1Iii;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1913Ll1(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, C0139il c0139il4, float f, int i) {
        ILil iLilIIi1 = iIi1();
        iLilIIi1.m1907il(c0139il, c0139il2, c0139il3, c0139il4, f);
        if (i != 6) {
            iLilIIi1.m1898IL(this, i);
        }
        m1910IL(iLilIIi1);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1914L11I(C0139il c0139il, C0139il c0139il2, int i, int i2) {
        ILil iLilIIi1 = iIi1();
        C0139il c0139ilI11li1 = I11li1();
        c0139ilI11li1.f1082IL = 0;
        iLilIIi1.m1897ILl(c0139il, c0139il2, c0139ilI11li1, i);
        if (i2 != 6) {
            m1909ILl(iLilIIi1, (int) (iLilIIi1.f1056IL.m1789lLi1LL(c0139ilI11li1) * (-1.0f)), i2);
        }
        m1910IL(iLilIIi1);
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m1915LlLLL() throws Exception {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f3637Ilil++;
        }
        if (!this.f1078iILLL1) {
            m1918lIII(this.f3638I1I);
            return;
        }
        if (iilll1 != null) {
            iilll1.f1066llL1ii++;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= this.f1081il) {
                z = true;
                break;
            } else if (!this.f1080lLi1LL[i].f3631Ilil) {
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            m1918lIII(this.f3638I1I);
            return;
        }
        iILLL1 iilll12 = f1072llL1ii;
        if (iilll12 != null) {
            iilll12.LlLI1++;
        }
        Lil();
    }

    public ILil iIi1() {
        ILil ILil2 = this.f1076Ll1.f3584IL1Iii.ILil();
        if (ILil2 == null) {
            ILil2 = new ILil(this.f1076Ll1);
        } else {
            ILil2.I11L();
        }
        C0139il.ILil();
        return ILil2;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1916iILLL1(ILil iLil) {
        iLil.m1898IL(this, 0);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final void m1917lIiI(ILil iLil) {
        ILil[] iLilArr = this.f1080lLi1LL;
        int i = this.f1081il;
        if (iLilArr[i] != null) {
            this.f1076Ll1.f3584IL1Iii.IL1Iii(iLilArr[i]);
        }
        ILil[] iLilArr2 = this.f1080lLi1LL;
        int i2 = this.f1081il;
        iLilArr2[i2] = iLil;
        C0139il c0139il = iLil.f3629IL1Iii;
        c0139il.f3642I1I = i2;
        this.f1081il = i2 + 1;
        c0139il.m1929lLi1LL(iLil);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m1918lIII(IL1Iii iL1Iii) throws Exception {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.iIi1++;
            iilll1.iIlLiL = Math.max(iilll1.iIlLiL, this.f1077L11I);
            iILLL1 iilll12 = f1072llL1ii;
            iilll12.I11li1 = Math.max(iilll12.I11li1, this.f1081il);
        }
        m1925((ILil) iL1Iii);
        m1923lL(iL1Iii);
        LL1IL(iL1Iii, false);
        Lil();
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public C0139il m1919lIlii(Object obj) {
        C0139il c0139ilM1889iILLL1 = null;
        if (obj == null) {
            return null;
        }
        if (this.f1077L11I + 1 >= this.f3641Ilil) {
            m19271();
        }
        if (obj instanceof ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL) {
            ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL lli1ll = (ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL) obj;
            c0139ilM1889iILLL1 = lli1ll.m1889iILLL1();
            if (c0139ilM1889iILLL1 == null) {
                lli1ll.m1884ILl(this.f1076Ll1);
                c0139ilM1889iILLL1 = lli1ll.m1889iILLL1();
            }
            int i = c0139ilM1889iILLL1.f3644ILil;
            if (i == -1 || i > this.f3639IL1Iii || this.f1076Ll1.f3583I1I[i] == null) {
                if (i != -1) {
                    c0139ilM1889iILLL1.m1928IL();
                }
                int i2 = this.f3639IL1Iii + 1;
                this.f3639IL1Iii = i2;
                this.f1077L11I++;
                c0139ilM1889iILLL1.f3644ILil = i2;
                c0139ilM1889iILLL1.f1085iILLL1 = C0139il.IL1Iii.UNRESTRICTED;
                this.f1076Ll1.f3583I1I[i2] = c0139ilM1889iILLL1;
            }
        }
        return c0139ilM1889iILLL1;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public C0139il m1920llL1ii() {
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1057ILl++;
        }
        if (this.f1077L11I + 1 >= this.f3641Ilil) {
            m19271();
        }
        C0139il c0139ilIL1Iii = IL1Iii(C0139il.IL1Iii.SLACK, null);
        int i = this.f3639IL1Iii + 1;
        this.f3639IL1Iii = i;
        this.f1077L11I++;
        c0139ilIL1Iii.f3644ILil = i;
        this.f1076Ll1.f3583I1I[i] = c0139ilIL1Iii;
        return c0139ilIL1Iii;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1921lLi1LL(C0139il c0139il, int i) {
        int i2 = c0139il.f3642I1I;
        if (i2 == -1) {
            ILil iLilIIi1 = iIi1();
            iLilIIi1.m1899IiL(c0139il, i);
            m1910IL(iLilIIi1);
            return;
        }
        ILil iLil = this.f1080lLi1LL[i2];
        if (iLil.f3631Ilil) {
            iLil.f3630ILil = i;
            return;
        }
        if (iLil.f1056IL.f3587IL1Iii == 0) {
            iLil.f3631Ilil = true;
            iLil.f3630ILil = i;
        } else {
            ILil iLilIIi12 = iIi1();
            iLilIIi12.m1900Ll1(c0139il, i);
            m1910IL(iLilIIi12);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1922il(C0139il c0139il, C0139il c0139il2, boolean z) {
        ILil iLilIIi1 = iIi1();
        C0139il c0139ilI11li1 = I11li1();
        c0139ilI11li1.f1082IL = 0;
        iLilIIi1.Lil(c0139il, c0139il2, c0139ilI11li1, 0);
        if (z) {
            m1909ILl(iLilIIi1, (int) (iLilIIi1.f1056IL.m1789lLi1LL(c0139ilI11li1) * (-1.0f)), 1);
        }
        m1910IL(iLilIIi1);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final int m1923lL(IL1Iii iL1Iii) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f1081il) {
                z = false;
                break;
            }
            ILil[] iLilArr = this.f1080lLi1LL;
            if (iLilArr[i].f3629IL1Iii.f1085iILLL1 != C0139il.IL1Iii.UNRESTRICTED && iLilArr[i].f3630ILil < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            iILLL1 iilll1 = f1072llL1ii;
            if (iilll1 != null) {
                iilll1.ILL++;
            }
            i2++;
            float f2 = Float.MAX_VALUE;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            while (i3 < this.f1081il) {
                ILil iLil = this.f1080lLi1LL[i3];
                if (iLil.f3629IL1Iii.f1085iILLL1 != C0139il.IL1Iii.UNRESTRICTED && !iLil.f3631Ilil && iLil.f3630ILil < f) {
                    int i7 = 1;
                    while (i7 < this.f1077L11I) {
                        C0139il c0139il = this.f1076Ll1.f3583I1I[i7];
                        float fM1789lLi1LL = iLil.f1056IL.m1789lLi1LL(c0139il);
                        if (fM1789lLi1LL > f) {
                            for (int i8 = 0; i8 < 7; i8++) {
                                float f3 = c0139il.f1086lLi1LL[i8] / fM1789lLi1LL;
                                if ((f3 < f2 && i8 == i6) || i8 > i6) {
                                    i5 = i7;
                                    i6 = i8;
                                    f2 = f3;
                                    i4 = i3;
                                }
                            }
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                ILil iLil2 = this.f1080lLi1LL[i4];
                iLil2.f3629IL1Iii.f3642I1I = -1;
                iILLL1 iilll12 = f1072llL1ii;
                if (iilll12 != null) {
                    iilll12.f1068il++;
                }
                iLil2.m1908lL(this.f1076Ll1.f3583I1I[i5]);
                C0139il c0139il2 = iLil2.f3629IL1Iii;
                c0139il2.f3642I1I = i4;
                c0139il2.m1929lLi1LL(iLil2);
            } else {
                z2 = true;
            }
            if (i2 > this.f1077L11I / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int m1924l(Object obj) {
        C0139il c0139ilM1889iILLL1 = ((ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL) obj).m1889iILLL1();
        if (c0139ilM1889iILLL1 != null) {
            return (int) (c0139ilM1889iILLL1.f3645Ilil + 0.5f);
        }
        return 0;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m1925(ILil iLil) {
        if (this.f1081il > 0) {
            iLil.f1056IL.Lil(iLil, this.f1080lLi1LL);
            if (iLil.f1056IL.f3587IL1Iii == 0) {
                iLil.f3631Ilil = true;
            }
        }
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m1926LLlI1() {
        I1I i1i;
        int i = 0;
        while (true) {
            i1i = this.f1076Ll1;
            C0139il[] c0139ilArr = i1i.f3583I1I;
            if (i >= c0139ilArr.length) {
                break;
            }
            C0139il c0139il = c0139ilArr[i];
            if (c0139il != null) {
                c0139il.m1928IL();
            }
            i++;
        }
        i1i.f3585ILil.I1I(this.f1079lIiI, this.f1073ILl);
        this.f1073ILl = 0;
        Arrays.fill(this.f1076Ll1.f3583I1I, (Object) null);
        HashMap<String, C0139il> map = this.f3640ILil;
        if (map != null) {
            map.clear();
        }
        this.f3639IL1Iii = 0;
        this.f3638I1I.clear();
        this.f1077L11I = 1;
        for (int i2 = 0; i2 < this.f1081il; i2++) {
            this.f1080lLi1LL[i2].f3628I1I = false;
        }
        m1912L111();
        this.f1081il = 0;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m19271() {
        int i = this.f1074IL * 2;
        this.f1074IL = i;
        this.f1080lLi1LL = (ILil[]) Arrays.copyOf(this.f1080lLi1LL, i);
        I1I i1i = this.f1076Ll1;
        i1i.f3583I1I = (C0139il[]) Arrays.copyOf(i1i.f3583I1I, this.f1074IL);
        int i2 = this.f1074IL;
        this.f1075IiL = new boolean[i2];
        this.f3641Ilil = i2;
        this.ILL = i2;
        iILLL1 iilll1 = f1072llL1ii;
        if (iilll1 != null) {
            iilll1.f1058IL++;
            iilll1.Lil = Math.max(iilll1.Lil, i2);
            iILLL1 iilll12 = f1072llL1ii;
            iilll12.f1062LlLLL = iilll12.Lil;
        }
    }
}
