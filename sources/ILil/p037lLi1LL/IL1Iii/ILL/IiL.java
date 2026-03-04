package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL;
import ILil.p037lLi1LL.IL1Iii.lLi1LL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ConstraintWidgetContainer.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL extends llL1ii {
    public int LI11;
    public int LiL1;

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public int f981iIl1il;

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public LlLI1 f985lIIiIlL;

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public int f990i11LL;
    public boolean I1IILIIL = false;
    public lLi1LL ill1LI1l = new lLi1LL();
    public int Liil1L1l = 0;
    public int LL = 0;

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public IL[] f983i1I1I1l = new IL[4];

    /* renamed from: iI丨1LI, reason: contains not printable characters */
    public IL[] f982iI1LI = new IL[4];

    /* renamed from: 丨1, reason: contains not printable characters */
    public List<L11I> f9871 = new ArrayList();

    /* renamed from: i丨ILiiLl, reason: contains not printable characters */
    public boolean f984iILiiLl = false;
    public boolean ILI1Ll = false;

    /* renamed from: l丨, reason: contains not printable characters */
    public boolean f986l = false;

    /* renamed from: 丨1丨iIl, reason: contains not printable characters */
    public int f9881iIl = 0;
    public int LII = 0;
    public int LIlLi = 7;
    public boolean lI1I1 = false;
    public boolean li = false;

    /* renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f989IillIi = false;

    /* renamed from: I11II丨i, reason: contains not printable characters */
    public void m1805I11IIi() {
        if (!m1808LL(8)) {
            mo1800IL(this.LIlLi);
        }
        Ll1();
    }

    public final void IIi1II(iILLL1 iilll1) {
        int i = this.Liil1L1l + 1;
        IL[] ilArr = this.f982iI1LI;
        if (i >= ilArr.length) {
            this.f982iI1LI = (IL[]) Arrays.copyOf(ilArr, ilArr.length * 2);
        }
        this.f982iI1LI[this.Liil1L1l] = new IL(iilll1, 0, Li1l());
        this.Liil1L1l++;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.llL1ii, ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void mo1806IIiI() {
        this.ill1LI1l.m1926LLlI1();
        this.f990i11LL = 0;
        this.LI11 = 0;
        this.f981iIl1il = 0;
        this.LiL1 = 0;
        this.f9871.clear();
        this.lI1I1 = false;
        super.mo1806IIiI();
    }

    public void IL1(boolean z) {
        this.I1IILIIL = z;
    }

    /* renamed from: IL11L丨, reason: contains not printable characters */
    public boolean m1807IL11L() {
        return false;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: I丨L */
    public void mo1800IL(int i) {
        super.mo1800IL(i);
        int size = this.l1Lll.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.l1Lll.get(i2).mo1800IL(i);
        }
    }

    public boolean L1ii1() {
        return this.f989IillIi;
    }

    public int L1li1() {
        return this.LIlLi;
    }

    public void LIiiILi(lLi1LL lli1ll, boolean[] zArr) {
        zArr[2] = false;
        mo1845iil1(lli1ll);
        int size = this.l1Lll.size();
        for (int i = 0; i < size; i++) {
            iILLL1 iilll1 = this.l1Lll.get(i);
            iilll1.mo1845iil1(lli1ll);
            iILLL1.ILil iLil = iilll1.LL1IL[0];
            iILLL1.ILil iLil2 = iILLL1.ILil.MATCH_CONSTRAINT;
            if (iLil == iLil2 && iilll1.m1830L111() < iilll1.m1869()) {
                zArr[2] = true;
            }
            if (iilll1.LL1IL[1] == iLil2 && iilll1.m1854lIlii() < iilll1.m1870LLlI1()) {
                zArr[2] = true;
            }
        }
    }

    /* renamed from: LL丨, reason: contains not printable characters */
    public boolean m1808LL(int i) {
        return (this.LIlLi & i) == i;
    }

    public boolean Li1l() {
        return this.I1IILIIL;
    }

    /* renamed from: Li1丨IL1, reason: contains not printable characters */
    public void m1809Li1IL1(iILLL1 iilll1, int i) {
        if (i == 0) {
            IIi1II(iilll1);
        } else if (i == 1) {
            m1815i(iilll1);
        }
    }

    public void Ll1() {
        lIiI liiiM1891lLi1LL = mo1828IiL(lLi1LL.IL.LEFT).m1891lLi1LL();
        lIiI liiiM1891lLi1LL2 = mo1828IiL(lLi1LL.IL.TOP).m1891lLi1LL();
        liiiM1891lLi1LL.m1875Ll1(null, 0.0f);
        liiiM1891lLi1LL2.m1875Ll1(null, 0.0f);
    }

    /* renamed from: Lll丨I11, reason: contains not printable characters */
    public void m1810LllI11(int i) {
        this.LIlLi = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c2 A[PHI: r0 r9
  0x02c2: PHI (r0v31 boolean) = (r0v30 boolean), (r0v33 boolean), (r0v33 boolean), (r0v33 boolean) binds: [B:113:0x0285, B:121:0x02aa, B:122:0x02ac, B:124:0x02b2] A[DONT_GENERATE, DONT_INLINE]
  0x02c2: PHI (r9v7 boolean) = (r9v6 boolean), (r9v9 boolean), (r9v9 boolean), (r9v9 boolean) binds: [B:113:0x0285, B:121:0x02aa, B:122:0x02ac, B:124:0x02b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // ILil.p037lLi1LL.IL1Iii.ILL.llL1ii
    /* renamed from: iI1L1丨Ll, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1811iI1L1Ll() {
        /*
            Method dump skipped, instructions count: 835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p037lLi1LL.IL1Iii.ILL.IiL.mo1811iI1L1Ll():void");
    }

    /* renamed from: il丨iiL丨, reason: contains not printable characters */
    public boolean m1812iliiL(ILil.p037lLi1LL.IL1Iii.lLi1LL lli1ll) {
        ILil(lli1ll);
        int size = this.l1Lll.size();
        for (int i = 0; i < size; i++) {
            iILLL1 iilll1 = this.l1Lll.get(i);
            if (iilll1 instanceof IiL) {
                iILLL1.ILil[] iLilArr = iilll1.LL1IL;
                iILLL1.ILil iLil = iLilArr[0];
                iILLL1.ILil iLil2 = iLilArr[1];
                iILLL1.ILil iLil3 = iILLL1.ILil.WRAP_CONTENT;
                if (iLil == iLil3) {
                    iilll1.I1(iILLL1.ILil.FIXED);
                }
                if (iLil2 == iLil3) {
                    iilll1.m1848i1I1I1l(iILLL1.ILil.FIXED);
                }
                iilll1.ILil(lli1ll);
                if (iLil == iLil3) {
                    iilll1.I1(iLil);
                }
                if (iLil2 == iLil3) {
                    iilll1.m1848i1I1I1l(iLil2);
                }
            } else {
                Ll1.I1I(this, lli1ll, iilll1);
                iilll1.ILil(lli1ll);
            }
        }
        if (this.Liil1L1l > 0) {
            I1I.IL1Iii(this, lli1ll, 0);
        }
        if (this.LL > 0) {
            I1I.IL1Iii(this, lli1ll, 1);
        }
        return true;
    }

    /* renamed from: i丨LI, reason: contains not printable characters */
    public final void m1813iLI() {
        this.Liil1L1l = 0;
        this.LL = 0;
    }

    public void lI11lLL() {
        m1816li1Ii1i();
        mo1800IL(this.LIlLi);
    }

    /* renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public void m1814IL1iLI(int i, int i2) {
        C0137ILl c0137ILl;
        C0137ILl c0137ILl2;
        iILLL1.ILil iLil = this.LL1IL[0];
        iILLL1.ILil iLil2 = iILLL1.ILil.WRAP_CONTENT;
        if (iLil != iLil2 && (c0137ILl2 = this.f3610I1I) != null) {
            c0137ILl2.m1803IiL(i);
        }
        if (this.LL1IL[1] == iLil2 || (c0137ILl = this.f1005IL) == null) {
            return;
        }
        c0137ILl.m1803IiL(i2);
    }

    /* renamed from: 丨i, reason: contains not printable characters */
    public final void m1815i(iILLL1 iilll1) {
        int i = this.LL + 1;
        IL[] ilArr = this.f983i1I1I1l;
        if (i >= ilArr.length) {
            this.f983i1I1I1l = (IL[]) Arrays.copyOf(ilArr, ilArr.length * 2);
        }
        this.f983i1I1I1l[this.LL] = new IL(iilll1, 1, Li1l());
        this.LL++;
    }

    /* renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public void m1816li1Ii1i() {
        int size = this.l1Lll.size();
        LLL();
        for (int i = 0; i < size; i++) {
            this.l1Lll.get(i).LLL();
        }
    }

    /* renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean m1817llI11I() {
        return this.li;
    }
}
