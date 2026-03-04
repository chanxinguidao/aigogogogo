package ILil.p037lLi1LL.IL1Iii;

import ILil.p037lLi1LL.IL1Iii.C0139il;
import ILil.p037lLi1LL.IL1Iii.lLi1LL;

/* compiled from: ArrayRow.java */
/* loaded from: classes.dex */
public class ILil implements lLi1LL.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f3628I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public C0139il f3629IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public float f3630ILil = 0.0f;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3631Ilil = false;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f1056IL;

    public ILil(I1I i1i) {
        this.f1056IL = new IL1Iii(this, i1i);
    }

    public void I11L() {
        this.f3629IL1Iii = null;
        this.f1056IL.I1I();
        this.f3630ILil = 0.0f;
        this.f3631Ilil = false;
    }

    public C0139il I11li1(C0139il c0139il) {
        return this.f1056IL.m1787iILLL1(null, c0139il);
    }

    @Override // ILil.p037lLi1LL.IL1Iii.lLi1LL.IL1Iii
    public void I1I(lLi1LL.IL1Iii iL1Iii) {
        if (!(iL1Iii instanceof ILil)) {
            return;
        }
        ILil iLil = (ILil) iL1Iii;
        this.f3629IL1Iii = null;
        this.f1056IL.I1I();
        int i = 0;
        while (true) {
            IL1Iii iL1Iii2 = iLil.f1056IL;
            if (i >= iL1Iii2.f3587IL1Iii) {
                return;
            }
            this.f1056IL.IL1Iii(iL1Iii2.m1784IiL(i), iLil.f1056IL.m1786L11I(i), true);
            i++;
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.lLi1LL.IL1Iii
    public void IL1Iii(C0139il c0139il) {
        int i = c0139il.f1082IL;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f1056IL.m1785Ll1(c0139il, f);
    }

    public ILil ILL(float f, float f2, float f3, C0139il c0139il, C0139il c0139il2, C0139il c0139il3, C0139il c0139il4) {
        this.f3630ILil = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f1056IL.m1785Ll1(c0139il4, 1.0f);
            this.f1056IL.m1785Ll1(c0139il3, -1.0f);
        } else if (f == 0.0f) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f1056IL.m1785Ll1(c0139il3, 1.0f);
            this.f1056IL.m1785Ll1(c0139il4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f1056IL.m1785Ll1(c0139il4, f4);
            this.f1056IL.m1785Ll1(c0139il3, -f4);
        }
        return this;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.lLi1LL.IL1Iii
    public C0139il ILil(lLi1LL lli1ll, boolean[] zArr) {
        return this.f1056IL.m1787iILLL1(zArr, null);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ILil m1897ILl(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f3630ILil = i;
        }
        if (z) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f1056IL.m1785Ll1(c0139il3, -1.0f);
        } else {
            this.f1056IL.m1785Ll1(c0139il, -1.0f);
            this.f1056IL.m1785Ll1(c0139il2, 1.0f);
            this.f1056IL.m1785Ll1(c0139il3, 1.0f);
        }
        return this;
    }

    public ILil Ilil(C0139il c0139il, int i) {
        this.f1056IL.m1785Ll1(c0139il, i);
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILil m1898IL(lLi1LL lli1ll, int i) {
        this.f1056IL.m1785Ll1(lli1ll.LlLI1(i, "ep"), 1.0f);
        this.f1056IL.m1785Ll1(lli1ll.LlLI1(i, "em"), -1.0f);
        return this;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ILil m1899IiL(C0139il c0139il, int i) {
        this.f3629IL1Iii = c0139il;
        float f = i;
        c0139il.f3645Ilil = f;
        this.f3630ILil = f;
        this.f3631Ilil = true;
        return this;
    }

    public ILil Lil(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f3630ILil = i;
        }
        if (z) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f1056IL.m1785Ll1(c0139il3, 1.0f);
        } else {
            this.f1056IL.m1785Ll1(c0139il, -1.0f);
            this.f1056IL.m1785Ll1(c0139il2, 1.0f);
            this.f1056IL.m1785Ll1(c0139il3, -1.0f);
        }
        return this;
    }

    public ILil LlLI1(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, C0139il c0139il4, float f) {
        this.f1056IL.m1785Ll1(c0139il3, 0.5f);
        this.f1056IL.m1785Ll1(c0139il4, 0.5f);
        this.f1056IL.m1785Ll1(c0139il, -0.5f);
        this.f1056IL.m1785Ll1(c0139il2, -0.5f);
        this.f3630ILil = -f;
        return this;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public ILil m1900Ll1(C0139il c0139il, int i) {
        if (i < 0) {
            this.f3630ILil = i * (-1);
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
        } else {
            this.f3630ILil = i;
            this.f1056IL.m1785Ll1(c0139il, -1.0f);
        }
        return this;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ILil m1901L11I(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, float f) {
        this.f1056IL.m1785Ll1(c0139il, -1.0f);
        this.f1056IL.m1785Ll1(c0139il2, 1.0f - f);
        this.f1056IL.m1785Ll1(c0139il3, f);
        return this;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.lLi1LL.IL1Iii
    public void clear() {
        this.f1056IL.I1I();
        this.f3629IL1Iii = null;
        this.f3630ILil = 0.0f;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.lLi1LL.IL1Iii
    public C0139il getKey() {
        return this.f3629IL1Iii;
    }

    public boolean iIi1(C0139il c0139il) {
        return this.f1056IL.m1783IL(c0139il);
    }

    public boolean iIlLiL() {
        return this.f3629IL1Iii == null && this.f3630ILil == 0.0f && this.f1056IL.f3587IL1Iii == 0;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil m1902iILLL1(C0139il c0139il, C0139il c0139il2, int i, float f, C0139il c0139il3, C0139il c0139il4, int i2) {
        if (c0139il2 == c0139il3) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il4, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f1056IL.m1785Ll1(c0139il3, -1.0f);
            this.f1056IL.m1785Ll1(c0139il4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f3630ILil = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f1056IL.m1785Ll1(c0139il, -1.0f);
            this.f1056IL.m1785Ll1(c0139il2, 1.0f);
            this.f3630ILil = i;
        } else if (f >= 1.0f) {
            this.f1056IL.m1785Ll1(c0139il3, -1.0f);
            this.f1056IL.m1785Ll1(c0139il4, 1.0f);
            this.f3630ILil = i2;
        } else {
            float f2 = 1.0f - f;
            this.f1056IL.m1785Ll1(c0139il, f2 * 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, f2 * (-1.0f));
            this.f1056IL.m1785Ll1(c0139il3, (-1.0f) * f);
            this.f1056IL.m1785Ll1(c0139il4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f3630ILil = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public ILil m1903lIiI(C0139il c0139il, C0139il c0139il2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f3630ILil = i;
        }
        if (z) {
            this.f1056IL.m1785Ll1(c0139il, 1.0f);
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
        } else {
            this.f1056IL.m1785Ll1(c0139il, -1.0f);
            this.f1056IL.m1785Ll1(c0139il2, 1.0f);
        }
        return this;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m1904lIlii() {
        C0139il c0139il = this.f3629IL1Iii;
        return c0139il != null && (c0139il.f1085iILLL1 == C0139il.IL1Iii.UNRESTRICTED || this.f3630ILil >= 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String llliI() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p037lLi1LL.IL1Iii.ILil.llliI():java.lang.String");
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1905llL1ii() {
        float f = this.f3630ILil;
        if (f < 0.0f) {
            this.f3630ILil = f * (-1.0f);
            this.f1056IL.m1790il();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1906lLi1LL(lLi1LL lli1ll) {
        boolean z;
        C0139il c0139ilILil = this.f1056IL.ILil(lli1ll);
        if (c0139ilILil == null) {
            z = true;
        } else {
            m1908lL(c0139ilILil);
            z = false;
        }
        if (this.f1056IL.f3587IL1Iii == 0) {
            this.f3631Ilil = true;
        }
        return z;
    }

    public String toString() {
        return llliI();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public ILil m1907il(C0139il c0139il, C0139il c0139il2, C0139il c0139il3, C0139il c0139il4, float f) {
        this.f1056IL.m1785Ll1(c0139il, -1.0f);
        this.f1056IL.m1785Ll1(c0139il2, 1.0f);
        this.f1056IL.m1785Ll1(c0139il3, f);
        this.f1056IL.m1785Ll1(c0139il4, -f);
        return this;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m1908lL(C0139il c0139il) {
        C0139il c0139il2 = this.f3629IL1Iii;
        if (c0139il2 != null) {
            this.f1056IL.m1785Ll1(c0139il2, -1.0f);
            this.f3629IL1Iii = null;
        }
        float fM1788lIiI = this.f1056IL.m1788lIiI(c0139il, true) * (-1.0f);
        this.f3629IL1Iii = c0139il;
        if (fM1788lIiI == 1.0f) {
            return;
        }
        this.f3630ILil /= fM1788lIiI;
        this.f1056IL.Ilil(fM1788lIiI);
    }
}
