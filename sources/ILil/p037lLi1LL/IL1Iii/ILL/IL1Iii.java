package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Analyzer.java */
/* loaded from: classes.dex */
public class IL1Iii {
    public static int I1I(L11I l11i, int i) {
        int i2 = i * 2;
        List<iILLL1> listILil = l11i.ILil(i);
        int size = listILil.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iILLL1 iilll1 = listILil.get(i3);
            lLi1LL[] lli1llArr = iilll1.f1016LlLLL;
            int i4 = i2 + 1;
            iMax = Math.max(iMax, m1791IL(iilll1, i, lli1llArr[i4].f1048IL == null || !(lli1llArr[i2].f1048IL == null || lli1llArr[i4].f1048IL == null), 0));
        }
        l11i.f3609Ilil[i] = iMax;
        return iMax;
    }

    public static void IL1Iii(IiL iiL) {
        if ((iiL.L1li1() & 32) != 32) {
            m1797il(iiL);
            return;
        }
        iiL.lI1I1 = true;
        iiL.f984iILiiLl = false;
        iiL.ILI1Ll = false;
        iiL.f986l = false;
        ArrayList<iILLL1> arrayList = iiL.l1Lll;
        List<L11I> list = iiL.f9871;
        iILLL1.ILil iLilIIi1 = iiL.iIi1();
        iILLL1.ILil iLil = iILLL1.ILil.WRAP_CONTENT;
        boolean z = iLilIIi1 == iLil;
        boolean z2 = iiL.m1853lIII() == iLil;
        boolean z3 = z || z2;
        list.clear();
        for (iILLL1 iilll1 : arrayList) {
            iilll1.LlLI1 = null;
            iilll1.f1003I = false;
            iilll1.LLL();
        }
        for (iILLL1 iilll12 : arrayList) {
            if (iilll12.LlLI1 == null && !ILil(iilll12, list, z3)) {
                m1797il(iiL);
                iiL.lI1I1 = false;
                return;
            }
        }
        int iMax = 0;
        int iMax2 = 0;
        for (L11I l11i : list) {
            iMax = Math.max(iMax, I1I(l11i, 0));
            iMax2 = Math.max(iMax2, I1I(l11i, 1));
        }
        if (z) {
            iiL.I1(iILLL1.ILil.FIXED);
            iiL.ILI1Ll(iMax);
            iiL.f984iILiiLl = true;
            iiL.ILI1Ll = true;
            iiL.f9881iIl = iMax;
        }
        if (z2) {
            iiL.m1848i1I1I1l(iILLL1.ILil.FIXED);
            iiL.iI(iMax2);
            iiL.f984iILiiLl = true;
            iiL.f986l = true;
            iiL.LII = iMax2;
        }
        m1794L11I(list, 0, iiL.m1830L111());
        m1794L11I(list, 1, iiL.m1854lIlii());
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean ILL(ILil.p037lLi1LL.IL1Iii.ILL.iILLL1 r8, ILil.p037lLi1LL.IL1Iii.ILL.L11I r9, java.util.List<ILil.p037lLi1LL.IL1Iii.ILL.L11I> r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p037lLi1LL.IL1Iii.ILL.IL1Iii.ILL(ILil.l丨Li1LL.IL1Iii.ILL.iI丨LLL1, ILil.l丨Li1LL.IL1Iii.ILL.L丨1丨1丨I, java.util.List, boolean):boolean");
    }

    public static boolean ILil(iILLL1 iilll1, List<L11I> list, boolean z) {
        L11I l11i = new L11I(new ArrayList(), true);
        list.add(l11i);
        return ILL(iilll1, l11i, list, z);
    }

    public static int Ilil(iILLL1 iilll1, int i) {
        lLi1LL lli1ll;
        int i2 = i * 2;
        lLi1LL[] lli1llArr = iilll1.f1016LlLLL;
        lLi1LL lli1ll2 = lli1llArr[i2];
        lLi1LL lli1ll3 = lli1llArr[i2 + 1];
        lLi1LL lli1ll4 = lli1ll2.f1048IL;
        if (lli1ll4 == null) {
            return 0;
        }
        iILLL1 iilll12 = lli1ll4.f3621ILil;
        iILLL1 iilll13 = iilll1.f1008L111;
        if (iilll12 != iilll13 || (lli1ll = lli1ll3.f1048IL) == null || lli1ll.f3621ILil != iilll13) {
            return 0;
        }
        return (int) ((((iilll13.iIlLiL(i) - lli1ll2.m1885IL()) - lli1ll3.m1885IL()) - iilll1.iIlLiL(i)) * (i == 0 ? iilll1.f1001ILLIi : iilll1.f1030li11));
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m1791IL(iILLL1 iilll1, int i, boolean z, int i2) {
        int iM1854lIlii;
        int iM1866il;
        int i3;
        int i4;
        int i5;
        int iM1830L111;
        int i6;
        int i7;
        int i8;
        int iMax = 0;
        if (!iilll1.iI) {
            return 0;
        }
        boolean z2 = iilll1.I11L.f1048IL != null && i == 1;
        if (z) {
            iM1854lIlii = iilll1.m1866il();
            iM1866il = iilll1.m1854lIlii() - iilll1.m1866il();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            iM1854lIlii = iilll1.m1854lIlii() - iilll1.m1866il();
            iM1866il = iilll1.m1866il();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        lLi1LL[] lli1llArr = iilll1.f1016LlLLL;
        if (lli1llArr[i3].f1048IL == null || lli1llArr[i4].f1048IL != null) {
            i5 = 1;
        } else {
            i5 = -1;
            int i9 = i3;
            i3 = i4;
            i4 = i9;
        }
        int i10 = z2 ? i2 - iM1854lIlii : i2;
        int iM1885IL = (lli1llArr[i4].m1885IL() * i5) + Ilil(iilll1, i);
        int i11 = i10 + iM1885IL;
        int iM1830L1112 = (i == 0 ? iilll1.m1830L111() : iilll1.m1854lIlii()) * i5;
        Iterator<Lil> it = iilll1.f1016LlLLL[i4].m1891lLi1LL().f3595IL1Iii.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, m1791IL(((lIiI) it.next()).f3617I1I.f3621ILil, i, z, i11));
        }
        int iMax2 = 0;
        for (Iterator<Lil> it2 = iilll1.f1016LlLLL[i3].m1891lLi1LL().f3595IL1Iii.iterator(); it2.hasNext(); it2 = it2) {
            iMax2 = Math.max(iMax2, m1791IL(((lIiI) it2.next()).f3617I1I.f3621ILil, i, z, iM1830L1112 + i11));
        }
        if (z2) {
            iMax -= iM1854lIlii;
            iM1830L111 = iMax2 + iM1866il;
        } else {
            iM1830L111 = iMax2 + ((i == 0 ? iilll1.m1830L111() : iilll1.m1854lIlii()) * i5);
        }
        int i12 = 1;
        if (i == 1) {
            Iterator<Lil> it3 = iilll1.I11L.m1891lLi1LL().f3595IL1Iii.iterator();
            int iMax3 = 0;
            while (it3.hasNext()) {
                Iterator<Lil> it4 = it3;
                lIiI liii = (lIiI) it3.next();
                if (i5 == i12) {
                    iMax3 = Math.max(iMax3, m1791IL(liii.f3617I1I.f3621ILil, i, z, iM1854lIlii + i11));
                    i8 = i3;
                } else {
                    i8 = i3;
                    iMax3 = Math.max(iMax3, m1791IL(liii.f3617I1I.f3621ILil, i, z, (iM1866il * i5) + i11));
                }
                it3 = it4;
                i3 = i8;
                i12 = 1;
            }
            i6 = i3;
            int i13 = iMax3;
            i7 = (iilll1.I11L.m1891lLi1LL().f3595IL1Iii.size() <= 0 || z2) ? i13 : i5 == 1 ? i13 + iM1854lIlii : i13 - iM1866il;
        } else {
            i6 = i3;
            i7 = 0;
        }
        int iMax4 = iM1885IL + Math.max(iMax, Math.max(iM1830L111, i7));
        int i14 = iM1830L1112 + i11;
        if (i5 == -1) {
            i14 = i11;
            i11 = i14;
        }
        if (z) {
            Ll1.Ilil(iilll1, i, i11);
            iilll1.m1846ili11(i11, i14, i);
        } else {
            iilll1.LlLI1.IL1Iii(iilll1, i);
            iilll1.LI11(i11, i);
        }
        if (iilll1.Lil(i) == iILLL1.ILil.MATCH_CONSTRAINT && iilll1.llI != 0.0f) {
            iilll1.LlLI1.IL1Iii(iilll1, i);
        }
        lLi1LL[] lli1llArr2 = iilll1.f1016LlLLL;
        if (lli1llArr2[i4].f1048IL != null && lli1llArr2[i6].f1048IL != null) {
            iILLL1 iilll1I11li1 = iilll1.I11li1();
            lLi1LL[] lli1llArr3 = iilll1.f1016LlLLL;
            if (lli1llArr3[i4].f1048IL.f3621ILil == iilll1I11li1 && lli1llArr3[i6].f1048IL.f3621ILil == iilll1I11li1) {
                iilll1.LlLI1.IL1Iii(iilll1, i);
            }
        }
        return iMax4;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m1792IiL(lLi1LL lli1ll) {
        lIiI liiiM1891lLi1LL = lli1ll.m1891lLi1LL();
        lLi1LL lli1ll2 = lli1ll.f1048IL;
        if (lli1ll2 == null || lli1ll2.f1048IL == lli1ll) {
            return;
        }
        lli1ll2.m1891lLi1LL().IL1Iii(liiiM1891lLi1LL);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static void m1793Ll1(iILLL1 iilll1, int i, int i2) {
        int i3 = i * 2;
        lLi1LL[] lli1llArr = iilll1.f1016LlLLL;
        lLi1LL lli1ll = lli1llArr[i3];
        lLi1LL lli1ll2 = lli1llArr[i3 + 1];
        if ((lli1ll.f1048IL == null || lli1ll2.f1048IL == null) ? false : true) {
            Ll1.Ilil(iilll1, i, Ilil(iilll1, i) + lli1ll.m1885IL());
            return;
        }
        if (iilll1.llI == 0.0f || iilll1.Lil(i) != iILLL1.ILil.MATCH_CONSTRAINT) {
            int iM1867lL = i2 - iilll1.m1867lL(i);
            int iIIlLiL = iM1867lL - iilll1.iIlLiL(i);
            iilll1.m1846ili11(iIIlLiL, iM1867lL, i);
            Ll1.Ilil(iilll1, i, iIIlLiL);
            return;
        }
        int iM1795iILLL1 = m1795iILLL1(iilll1);
        int i4 = (int) iilll1.f1016LlLLL[i3].m1891lLi1LL().f1044iILLL1;
        lli1ll2.m1891lLi1LL().f1046lLi1LL = lli1ll.m1891lLi1LL();
        lli1ll2.m1891lLi1LL().f1044iILLL1 = iM1795iILLL1;
        lli1ll2.m1891lLi1LL().f3596ILil = 1;
        iilll1.m1846ili11(i4, i4 + iM1795iILLL1, i);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m1794L11I(List<L11I> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (iILLL1 iilll1 : list.get(i3).I1I(i)) {
                if (iilll1.iI) {
                    m1793Ll1(iilll1, i, i2);
                }
            }
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m1795iILLL1(iILLL1 iilll1) {
        iILLL1.ILil iLilIIi1 = iilll1.iIi1();
        iILLL1.ILil iLil = iILLL1.ILil.MATCH_CONSTRAINT;
        if (iLilIIi1 == iLil) {
            int iM1854lIlii = (int) (iilll1.f1023l1IIi1 == 0 ? iilll1.m1854lIlii() * iilll1.llI : iilll1.m1854lIlii() / iilll1.llI);
            iilll1.ILI1Ll(iM1854lIlii);
            return iM1854lIlii;
        }
        if (iilll1.m1853lIII() != iLil) {
            return -1;
        }
        int iM1830L111 = (int) (iilll1.f1023l1IIi1 == 1 ? iilll1.m1830L111() * iilll1.llI : iilll1.m1830L111() / iilll1.llI);
        iilll1.iI(iM1830L111);
        return iM1830L111;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1796lLi1LL(IiL iiL, iILLL1 iilll1, L11I l11i) {
        l11i.f993IL = false;
        iiL.lI1I1 = false;
        iilll1.iI = false;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static void m1797il(IiL iiL) {
        iiL.f9871.clear();
        iiL.f9871.add(0, new L11I(iiL.l1Lll));
    }
}
