package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.C0139il;
import ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL;
import ILil.p037lLi1LL.IL1Iii.lLi1LL;

/* compiled from: ResolutionAnchor.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI extends Lil {

    /* renamed from: I1I, reason: collision with root package name */
    public lLi1LL f3617I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public float f3618Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public lIiI f1040IL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lIiI f1043L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f1044iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public lIiI f1046lLi1LL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1041IiL = 0;

    /* renamed from: 丨il, reason: contains not printable characters */
    public C0137ILl f1047il = null;
    public int ILL = 1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public C0137ILl f1042Ll1 = null;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f1045lIiI = 1;

    public lIiI(lLi1LL lli1ll) {
        this.f3617I1I = lli1ll;
    }

    public float ILL() {
        return this.f1044iILLL1;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1873ILl(lIiI liii, float f) {
        this.f1043L11I = liii;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.Lil
    public void Ilil() {
        super.Ilil();
        this.f1040IL = null;
        this.f3618Ilil = 0.0f;
        this.f1047il = null;
        this.ILL = 1;
        this.f1042Ll1 = null;
        this.f1045lIiI = 1;
        this.f1046lLi1LL = null;
        this.f1044iILLL1 = 0.0f;
        this.f1043L11I = null;
        this.f1041IiL = 0;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1874IiL(int i, lIiI liii, int i2) {
        this.f1041IiL = i;
        this.f1040IL = liii;
        this.f3618Ilil = i2;
        liii.IL1Iii(this);
    }

    public void Lil(lIiI liii, int i, C0137ILl c0137ILl) {
        this.f1043L11I = liii;
        this.f1042Ll1 = c0137ILl;
        this.f1045lIiI = i;
    }

    public void LlLI1(int i) {
        this.f1041IiL = i;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1875Ll1(lIiI liii, float f) {
        int i = this.f3596ILil;
        if (i == 0 || !(this.f1046lLi1LL == liii || this.f1044iILLL1 == f)) {
            this.f1046lLi1LL = liii;
            this.f1044iILLL1 = f;
            if (i == 1) {
                I1I();
            }
            ILil();
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1876L11I(lIiI liii, int i) {
        this.f1040IL = liii;
        this.f3618Ilil = i;
        liii.IL1Iii(this);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1877iILLL1(lLi1LL lli1ll) {
        C0139il c0139ilM1889iILLL1 = this.f3617I1I.m1889iILLL1();
        lIiI liii = this.f1046lLi1LL;
        if (liii == null) {
            lli1ll.m1921lLi1LL(c0139ilM1889iILLL1, (int) (this.f1044iILLL1 + 0.5f));
        } else {
            lli1ll.Ilil(c0139ilM1889iILLL1, lli1ll.m1919lIlii(liii.f3617I1I), (int) (this.f1044iILLL1 + 0.5f), 6);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public String m1878lIiI(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1879llL1ii() {
        lLi1LL lli1llM1888L11I = this.f3617I1I.m1888L11I();
        if (lli1llM1888L11I == null) {
            return;
        }
        if (lli1llM1888L11I.m1888L11I() == this.f3617I1I) {
            this.f1041IiL = 4;
            lli1llM1888L11I.m1891lLi1LL().f1041IiL = 4;
        }
        int iM1885IL = this.f3617I1I.m1885IL();
        lLi1LL.IL il = this.f3617I1I.f3619I1I;
        if (il == lLi1LL.IL.RIGHT || il == lLi1LL.IL.BOTTOM) {
            iM1885IL = -iM1885IL;
        }
        m1876L11I(lli1llM1888L11I.m1891lLi1LL(), iM1885IL);
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.Lil
    /* renamed from: l丨Li1LL */
    public void mo1819lLi1LL() {
        int i;
        lIiI liii;
        lIiI liii2;
        lIiI liii3;
        lIiI liii4;
        lIiI liii5;
        lIiI liii6;
        float fM1830L111;
        float f;
        lIiI liii7;
        boolean z = true;
        if (this.f3596ILil == 1 || (i = this.f1041IiL) == 4) {
            return;
        }
        C0137ILl c0137ILl = this.f1047il;
        if (c0137ILl != null) {
            if (c0137ILl.f3596ILil != 1) {
                return;
            } else {
                this.f3618Ilil = this.ILL * c0137ILl.f3590I1I;
            }
        }
        C0137ILl c0137ILl2 = this.f1042Ll1;
        if (c0137ILl2 != null) {
            if (c0137ILl2.f3596ILil != 1) {
                return;
            } else {
                float f2 = c0137ILl2.f3590I1I;
            }
        }
        if (i == 1 && ((liii7 = this.f1040IL) == null || liii7.f3596ILil == 1)) {
            if (liii7 == null) {
                this.f1046lLi1LL = this;
                this.f1044iILLL1 = this.f3618Ilil;
            } else {
                this.f1046lLi1LL = liii7.f1046lLi1LL;
                this.f1044iILLL1 = liii7.f1044iILLL1 + this.f3618Ilil;
            }
            ILil();
            return;
        }
        if (i != 2 || (liii4 = this.f1040IL) == null || liii4.f3596ILil != 1 || (liii5 = this.f1043L11I) == null || (liii6 = liii5.f1040IL) == null || liii6.f3596ILil != 1) {
            if (i != 3 || (liii = this.f1040IL) == null || liii.f3596ILil != 1 || (liii2 = this.f1043L11I) == null || (liii3 = liii2.f1040IL) == null || liii3.f3596ILil != 1) {
                if (i == 5) {
                    this.f3617I1I.f3621ILil.mo1799I1L11L();
                    return;
                }
                return;
            }
            if (ILil.p037lLi1LL.IL1Iii.lLi1LL.llliI() != null) {
                ILil.p037lLi1LL.IL1Iii.lLi1LL.llliI().I11L++;
            }
            lIiI liii8 = this.f1040IL;
            this.f1046lLi1LL = liii8.f1046lLi1LL;
            lIiI liii9 = this.f1043L11I;
            lIiI liii10 = liii9.f1040IL;
            liii9.f1046lLi1LL = liii10.f1046lLi1LL;
            this.f1044iILLL1 = liii8.f1044iILLL1 + this.f3618Ilil;
            liii9.f1044iILLL1 = liii10.f1044iILLL1 + liii9.f3618Ilil;
            ILil();
            this.f1043L11I.ILil();
            return;
        }
        if (ILil.p037lLi1LL.IL1Iii.lLi1LL.llliI() != null) {
            ILil.p037lLi1LL.IL1Iii.lLi1LL.llliI().f1069lL++;
        }
        lIiI liii11 = this.f1040IL;
        this.f1046lLi1LL = liii11.f1046lLi1LL;
        lIiI liii12 = this.f1043L11I;
        lIiI liii13 = liii12.f1040IL;
        liii12.f1046lLi1LL = liii13.f1046lLi1LL;
        lLi1LL.IL il = this.f3617I1I.f3619I1I;
        lLi1LL.IL il2 = lLi1LL.IL.RIGHT;
        int i2 = 0;
        if (il != il2 && il != lLi1LL.IL.BOTTOM) {
            z = false;
        }
        float f3 = z ? liii11.f1044iILLL1 - liii13.f1044iILLL1 : liii13.f1044iILLL1 - liii11.f1044iILLL1;
        if (il == lLi1LL.IL.LEFT || il == il2) {
            fM1830L111 = f3 - r2.f3621ILil.m1830L111();
            f = this.f3617I1I.f3621ILil.f1001ILLIi;
        } else {
            fM1830L111 = f3 - r2.f3621ILil.m1854lIlii();
            f = this.f3617I1I.f3621ILil.f1030li11;
        }
        int iM1885IL = this.f3617I1I.m1885IL();
        int iM1885IL2 = this.f1043L11I.f3617I1I.m1885IL();
        if (this.f3617I1I.m1888L11I() == this.f1043L11I.f3617I1I.m1888L11I()) {
            f = 0.5f;
            iM1885IL2 = 0;
        } else {
            i2 = iM1885IL;
        }
        float f4 = i2;
        float f5 = iM1885IL2;
        float f6 = (fM1830L111 - f4) - f5;
        if (z) {
            lIiI liii14 = this.f1043L11I;
            liii14.f1044iILLL1 = liii14.f1040IL.f1044iILLL1 + f5 + (f6 * f);
            this.f1044iILLL1 = (this.f1040IL.f1044iILLL1 - f4) - (f6 * (1.0f - f));
        } else {
            this.f1044iILLL1 = this.f1040IL.f1044iILLL1 + f4 + (f6 * f);
            lIiI liii15 = this.f1043L11I;
            liii15.f1044iILLL1 = (liii15.f1040IL.f1044iILLL1 - f5) - (f6 * (1.0f - f));
        }
        ILil();
        this.f1043L11I.ILil();
    }

    public String toString() {
        if (this.f3596ILil != 1) {
            return "{ " + this.f3617I1I + " UNRESOLVED} type: " + m1878lIiI(this.f1041IiL);
        }
        if (this.f1046lLi1LL == this) {
            return "[" + this.f3617I1I + ", RESOLVED: " + this.f1044iILLL1 + "]  type: " + m1878lIiI(this.f1041IiL);
        }
        return "[" + this.f3617I1I + ", RESOLVED: " + this.f1046lLi1LL + ":" + this.f1044iILLL1 + "] type: " + m1878lIiI(this.f1041IiL);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1880il(lIiI liii, int i, C0137ILl c0137ILl) {
        this.f1040IL = liii;
        liii.IL1Iii(this);
        this.f1047il = c0137ILl;
        this.ILL = i;
        c0137ILl.IL1Iii(this);
    }
}
