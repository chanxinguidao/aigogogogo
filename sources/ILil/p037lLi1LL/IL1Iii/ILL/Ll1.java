package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import ILil.p037lLi1LL.IL1Iii.lLi1LL;

/* compiled from: Optimizer.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static boolean[] f3605IL1Iii = new boolean[3];

    public static void I1I(IiL iiL, lLi1LL lli1ll, iILLL1 iilll1) {
        iILLL1.ILil iLil = iiL.LL1IL[0];
        iILLL1.ILil iLil2 = iILLL1.ILil.WRAP_CONTENT;
        if (iLil != iLil2 && iilll1.LL1IL[0] == iILLL1.ILil.MATCH_PARENT) {
            int i = iilll1.iIi1.f3622Ilil;
            int iM1830L111 = iiL.m1830L111() - iilll1.I11li1.f3622Ilil;
            lLi1LL lli1ll2 = iilll1.iIi1;
            lli1ll2.f1050L11I = lli1ll.m1919lIlii(lli1ll2);
            lLi1LL lli1ll3 = iilll1.I11li1;
            lli1ll3.f1050L11I = lli1ll.m1919lIlii(lli1ll3);
            lli1ll.m1921lLi1LL(iilll1.iIi1.f1050L11I, i);
            lli1ll.m1921lLi1LL(iilll1.I11li1.f1050L11I, iM1830L111);
            iilll1.f3611IL1Iii = 2;
            iilll1.m1843iILilI(i, iM1830L111);
        }
        if (iiL.LL1IL[1] == iLil2 || iilll1.LL1IL[1] != iILLL1.ILil.MATCH_PARENT) {
            return;
        }
        int i2 = iilll1.iIlLiL.f3622Ilil;
        int iM1854lIlii = iiL.m1854lIlii() - iilll1.f1034lL.f3622Ilil;
        lLi1LL lli1ll4 = iilll1.iIlLiL;
        lli1ll4.f1050L11I = lli1ll.m1919lIlii(lli1ll4);
        lLi1LL lli1ll5 = iilll1.f1034lL;
        lli1ll5.f1050L11I = lli1ll.m1919lIlii(lli1ll5);
        lli1ll.m1921lLi1LL(iilll1.iIlLiL.f1050L11I, i2);
        lli1ll.m1921lLi1LL(iilll1.f1034lL.f1050L11I, iM1854lIlii);
        if (iilll1.f1000IIiI > 0 || iilll1.LL1IL() == 8) {
            lLi1LL lli1ll6 = iilll1.I11L;
            lli1ll6.f1050L11I = lli1ll.m1919lIlii(lli1ll6);
            lli1ll.m1921lLi1LL(iilll1.I11L.f1050L11I, iilll1.f1000IIiI + i2);
        }
        iilll1.f3612ILil = 2;
        iilll1.LL(i2, iM1854lIlii);
    }

    public static void IL1Iii(int i, iILLL1 iilll1) {
        iilll1.iIlL1();
        lIiI liiiM1891lLi1LL = iilll1.iIi1.m1891lLi1LL();
        lIiI liiiM1891lLi1LL2 = iilll1.iIlLiL.m1891lLi1LL();
        lIiI liiiM1891lLi1LL3 = iilll1.I11li1.m1891lLi1LL();
        lIiI liiiM1891lLi1LL4 = iilll1.f1034lL.m1891lLi1LL();
        boolean z = (i & 8) == 8;
        iILLL1.ILil iLil = iilll1.LL1IL[0];
        iILLL1.ILil iLil2 = iILLL1.ILil.MATCH_CONSTRAINT;
        boolean z2 = iLil == iLil2 && m1820IL(iilll1, 0);
        if (liiiM1891lLi1LL.f1041IiL != 4 && liiiM1891lLi1LL3.f1041IiL != 4) {
            if (iilll1.LL1IL[0] == iILLL1.ILil.FIXED || (z2 && iilll1.LL1IL() == 8)) {
                lLi1LL lli1ll = iilll1.iIi1.f1048IL;
                if (lli1ll == null && iilll1.I11li1.f1048IL == null) {
                    liiiM1891lLi1LL.LlLI1(1);
                    liiiM1891lLi1LL3.LlLI1(1);
                    if (z) {
                        liiiM1891lLi1LL3.m1880il(liiiM1891lLi1LL, 1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL3.m1876L11I(liiiM1891lLi1LL, iilll1.m1830L111());
                    }
                } else if (lli1ll != null && iilll1.I11li1.f1048IL == null) {
                    liiiM1891lLi1LL.LlLI1(1);
                    liiiM1891lLi1LL3.LlLI1(1);
                    if (z) {
                        liiiM1891lLi1LL3.m1880il(liiiM1891lLi1LL, 1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL3.m1876L11I(liiiM1891lLi1LL, iilll1.m1830L111());
                    }
                } else if (lli1ll == null && iilll1.I11li1.f1048IL != null) {
                    liiiM1891lLi1LL.LlLI1(1);
                    liiiM1891lLi1LL3.LlLI1(1);
                    liiiM1891lLi1LL.m1876L11I(liiiM1891lLi1LL3, -iilll1.m1830L111());
                    if (z) {
                        liiiM1891lLi1LL.m1880il(liiiM1891lLi1LL3, -1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL.m1876L11I(liiiM1891lLi1LL3, -iilll1.m1830L111());
                    }
                } else if (lli1ll != null && iilll1.I11li1.f1048IL != null) {
                    liiiM1891lLi1LL.LlLI1(2);
                    liiiM1891lLi1LL3.LlLI1(2);
                    if (z) {
                        iilll1.llliI().IL1Iii(liiiM1891lLi1LL);
                        iilll1.llliI().IL1Iii(liiiM1891lLi1LL3);
                        liiiM1891lLi1LL.Lil(liiiM1891lLi1LL3, -1, iilll1.llliI());
                        liiiM1891lLi1LL3.Lil(liiiM1891lLi1LL, 1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL.m1873ILl(liiiM1891lLi1LL3, -iilll1.m1830L111());
                        liiiM1891lLi1LL3.m1873ILl(liiiM1891lLi1LL, iilll1.m1830L111());
                    }
                }
            } else if (z2) {
                int iM1830L111 = iilll1.m1830L111();
                liiiM1891lLi1LL.LlLI1(1);
                liiiM1891lLi1LL3.LlLI1(1);
                lLi1LL lli1ll2 = iilll1.iIi1.f1048IL;
                if (lli1ll2 == null && iilll1.I11li1.f1048IL == null) {
                    if (z) {
                        liiiM1891lLi1LL3.m1880il(liiiM1891lLi1LL, 1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL3.m1876L11I(liiiM1891lLi1LL, iM1830L111);
                    }
                } else if (lli1ll2 == null || iilll1.I11li1.f1048IL != null) {
                    if (lli1ll2 != null || iilll1.I11li1.f1048IL == null) {
                        if (lli1ll2 != null && iilll1.I11li1.f1048IL != null) {
                            if (z) {
                                iilll1.llliI().IL1Iii(liiiM1891lLi1LL);
                                iilll1.llliI().IL1Iii(liiiM1891lLi1LL3);
                            }
                            if (iilll1.llI == 0.0f) {
                                liiiM1891lLi1LL.LlLI1(3);
                                liiiM1891lLi1LL3.LlLI1(3);
                                liiiM1891lLi1LL.m1873ILl(liiiM1891lLi1LL3, 0.0f);
                                liiiM1891lLi1LL3.m1873ILl(liiiM1891lLi1LL, 0.0f);
                            } else {
                                liiiM1891lLi1LL.LlLI1(2);
                                liiiM1891lLi1LL3.LlLI1(2);
                                liiiM1891lLi1LL.m1873ILl(liiiM1891lLi1LL3, -iM1830L111);
                                liiiM1891lLi1LL3.m1873ILl(liiiM1891lLi1LL, iM1830L111);
                                iilll1.ILI1Ll(iM1830L111);
                            }
                        }
                    } else if (z) {
                        liiiM1891lLi1LL.m1880il(liiiM1891lLi1LL3, -1, iilll1.llliI());
                    } else {
                        liiiM1891lLi1LL.m1876L11I(liiiM1891lLi1LL3, -iM1830L111);
                    }
                } else if (z) {
                    liiiM1891lLi1LL3.m1880il(liiiM1891lLi1LL, 1, iilll1.llliI());
                } else {
                    liiiM1891lLi1LL3.m1876L11I(liiiM1891lLi1LL, iM1830L111);
                }
            }
        }
        boolean z3 = iilll1.LL1IL[1] == iLil2 && m1820IL(iilll1, 1);
        if (liiiM1891lLi1LL2.f1041IiL == 4 || liiiM1891lLi1LL4.f1041IiL == 4) {
            return;
        }
        if (iilll1.LL1IL[1] != iILLL1.ILil.FIXED && (!z3 || iilll1.LL1IL() != 8)) {
            if (z3) {
                int iM1854lIlii = iilll1.m1854lIlii();
                liiiM1891lLi1LL2.LlLI1(1);
                liiiM1891lLi1LL4.LlLI1(1);
                lLi1LL lli1ll3 = iilll1.iIlLiL.f1048IL;
                if (lli1ll3 == null && iilll1.f1034lL.f1048IL == null) {
                    if (z) {
                        liiiM1891lLi1LL4.m1880il(liiiM1891lLi1LL2, 1, iilll1.I11L());
                        return;
                    } else {
                        liiiM1891lLi1LL4.m1876L11I(liiiM1891lLi1LL2, iM1854lIlii);
                        return;
                    }
                }
                if (lli1ll3 != null && iilll1.f1034lL.f1048IL == null) {
                    if (z) {
                        liiiM1891lLi1LL4.m1880il(liiiM1891lLi1LL2, 1, iilll1.I11L());
                        return;
                    } else {
                        liiiM1891lLi1LL4.m1876L11I(liiiM1891lLi1LL2, iM1854lIlii);
                        return;
                    }
                }
                if (lli1ll3 == null && iilll1.f1034lL.f1048IL != null) {
                    if (z) {
                        liiiM1891lLi1LL2.m1880il(liiiM1891lLi1LL4, -1, iilll1.I11L());
                        return;
                    } else {
                        liiiM1891lLi1LL2.m1876L11I(liiiM1891lLi1LL4, -iM1854lIlii);
                        return;
                    }
                }
                if (lli1ll3 == null || iilll1.f1034lL.f1048IL == null) {
                    return;
                }
                if (z) {
                    iilll1.I11L().IL1Iii(liiiM1891lLi1LL2);
                    iilll1.llliI().IL1Iii(liiiM1891lLi1LL4);
                }
                if (iilll1.llI == 0.0f) {
                    liiiM1891lLi1LL2.LlLI1(3);
                    liiiM1891lLi1LL4.LlLI1(3);
                    liiiM1891lLi1LL2.m1873ILl(liiiM1891lLi1LL4, 0.0f);
                    liiiM1891lLi1LL4.m1873ILl(liiiM1891lLi1LL2, 0.0f);
                    return;
                }
                liiiM1891lLi1LL2.LlLI1(2);
                liiiM1891lLi1LL4.LlLI1(2);
                liiiM1891lLi1LL2.m1873ILl(liiiM1891lLi1LL4, -iM1854lIlii);
                liiiM1891lLi1LL4.m1873ILl(liiiM1891lLi1LL2, iM1854lIlii);
                iilll1.iI(iM1854lIlii);
                if (iilll1.f1000IIiI > 0) {
                    iilll1.I11L.m1891lLi1LL().m1874IiL(1, liiiM1891lLi1LL2, iilll1.f1000IIiI);
                    return;
                }
                return;
            }
            return;
        }
        lLi1LL lli1ll4 = iilll1.iIlLiL.f1048IL;
        if (lli1ll4 == null && iilll1.f1034lL.f1048IL == null) {
            liiiM1891lLi1LL2.LlLI1(1);
            liiiM1891lLi1LL4.LlLI1(1);
            if (z) {
                liiiM1891lLi1LL4.m1880il(liiiM1891lLi1LL2, 1, iilll1.I11L());
            } else {
                liiiM1891lLi1LL4.m1876L11I(liiiM1891lLi1LL2, iilll1.m1854lIlii());
            }
            lLi1LL lli1ll5 = iilll1.I11L;
            if (lli1ll5.f1048IL != null) {
                lli1ll5.m1891lLi1LL().LlLI1(1);
                liiiM1891lLi1LL2.m1874IiL(1, iilll1.I11L.m1891lLi1LL(), -iilll1.f1000IIiI);
                return;
            }
            return;
        }
        if (lli1ll4 != null && iilll1.f1034lL.f1048IL == null) {
            liiiM1891lLi1LL2.LlLI1(1);
            liiiM1891lLi1LL4.LlLI1(1);
            if (z) {
                liiiM1891lLi1LL4.m1880il(liiiM1891lLi1LL2, 1, iilll1.I11L());
            } else {
                liiiM1891lLi1LL4.m1876L11I(liiiM1891lLi1LL2, iilll1.m1854lIlii());
            }
            if (iilll1.f1000IIiI > 0) {
                iilll1.I11L.m1891lLi1LL().m1874IiL(1, liiiM1891lLi1LL2, iilll1.f1000IIiI);
                return;
            }
            return;
        }
        if (lli1ll4 == null && iilll1.f1034lL.f1048IL != null) {
            liiiM1891lLi1LL2.LlLI1(1);
            liiiM1891lLi1LL4.LlLI1(1);
            if (z) {
                liiiM1891lLi1LL2.m1880il(liiiM1891lLi1LL4, -1, iilll1.I11L());
            } else {
                liiiM1891lLi1LL2.m1876L11I(liiiM1891lLi1LL4, -iilll1.m1854lIlii());
            }
            if (iilll1.f1000IIiI > 0) {
                iilll1.I11L.m1891lLi1LL().m1874IiL(1, liiiM1891lLi1LL2, iilll1.f1000IIiI);
                return;
            }
            return;
        }
        if (lli1ll4 == null || iilll1.f1034lL.f1048IL == null) {
            return;
        }
        liiiM1891lLi1LL2.LlLI1(2);
        liiiM1891lLi1LL4.LlLI1(2);
        if (z) {
            liiiM1891lLi1LL2.Lil(liiiM1891lLi1LL4, -1, iilll1.I11L());
            liiiM1891lLi1LL4.Lil(liiiM1891lLi1LL2, 1, iilll1.I11L());
            iilll1.I11L().IL1Iii(liiiM1891lLi1LL2);
            iilll1.llliI().IL1Iii(liiiM1891lLi1LL4);
        } else {
            liiiM1891lLi1LL2.m1873ILl(liiiM1891lLi1LL4, -iilll1.m1854lIlii());
            liiiM1891lLi1LL4.m1873ILl(liiiM1891lLi1LL2, iilll1.m1854lIlii());
        }
        if (iilll1.f1000IIiI > 0) {
            iilll1.I11L.m1891lLi1LL().m1874IiL(1, liiiM1891lLi1LL2, iilll1.f1000IIiI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[PHI: r11 r12
  0x0030: PHI (r11v17 boolean) = (r11v1 boolean), (r11v19 boolean) binds: [B:21:0x0040, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0030: PHI (r12v8 boolean) = (r12v1 boolean), (r12v10 boolean) binds: [B:21:0x0040, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[PHI: r11 r12
  0x0032: PHI (r11v3 boolean) = (r11v1 boolean), (r11v19 boolean) binds: [B:21:0x0040, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0032: PHI (r12v3 boolean) = (r12v1 boolean), (r12v10 boolean) binds: [B:21:0x0040, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean ILil(ILil.p037lLi1LL.IL1Iii.ILL.IiL r24, ILil.p037lLi1LL.IL1Iii.lLi1LL r25, int r26, int r27, ILil.p037lLi1LL.IL1Iii.ILL.IL r28) {
        /*
            Method dump skipped, instructions count: 895
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p037lLi1LL.IL1Iii.ILL.Ll1.ILil(ILil.l丨Li1LL.IL1Iii.ILL.I丨iL, ILil.l丨Li1LL.IL1Iii.l丨Li1LL, int, int, ILil.l丨Li1LL.IL1Iii.ILL.I丨L):boolean");
    }

    public static void Ilil(iILLL1 iilll1, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        iilll1.f1016LlLLL[i3].m1891lLi1LL().f1046lLi1LL = iilll1.I11li1().iIi1.m1891lLi1LL();
        iilll1.f1016LlLLL[i3].m1891lLi1LL().f1044iILLL1 = i2;
        iilll1.f1016LlLLL[i3].m1891lLi1LL().f3596ILil = 1;
        iilll1.f1016LlLLL[i4].m1891lLi1LL().f1046lLi1LL = iilll1.f1016LlLLL[i3].m1891lLi1LL();
        iilll1.f1016LlLLL[i4].m1891lLi1LL().f1044iILLL1 = iilll1.iIlLiL(i);
        iilll1.f1016LlLLL[i4].m1891lLi1LL().f3596ILil = 1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1820IL(iILLL1 iilll1, int i) {
        iILLL1.ILil[] iLilArr = iilll1.LL1IL;
        iILLL1.ILil iLil = iLilArr[i];
        iILLL1.ILil iLil2 = iILLL1.ILil.MATCH_CONSTRAINT;
        if (iLil != iLil2) {
            return false;
        }
        if (iilll1.llI != 0.0f) {
            if (iLilArr[i != 0 ? (char) 0 : (char) 1] == iLil2) {
            }
            return false;
        }
        if (i == 0) {
            if (iilll1.f3613Ilil != 0 || iilll1.f1006IiL != 0 || iilll1.f1015L11I != 0) {
                return false;
            }
        } else if (iilll1.f1028lLi1LL != 0 || iilll1.ILL != 0 || iilll1.f1013Ll1 != 0) {
            return false;
        }
        return true;
    }
}
