package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import java.util.ArrayList;

/* compiled from: ChainHead.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: I1I, reason: collision with root package name */
    public iILLL1 f3591I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public iILLL1 f3592IL1Iii;
    public float ILL = 0.0f;

    /* renamed from: ILil, reason: collision with root package name */
    public iILLL1 f3593ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f971ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public iILLL1 f3594Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public iILLL1 f972IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ArrayList<iILLL1> f973IiL;
    public boolean Lil;
    public boolean LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f974Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f975L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public iILLL1 f976iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f977lIiI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f978llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLL1 f979lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f980il;

    public IL(iILLL1 iilll1, int i, boolean z) {
        this.f977lIiI = false;
        this.f3592IL1Iii = iilll1;
        this.f974Ll1 = i;
        this.f977lIiI = z;
    }

    public static boolean I1I(iILLL1 iilll1, int i) {
        if (iilll1.LL1IL() != 8 && iilll1.LL1IL[i] == iILLL1.ILil.MATCH_CONSTRAINT) {
            int[] iArr = iilll1.f1018iILLL1;
            if (iArr[i] == 0 || iArr[i] == 3) {
                return true;
            }
        }
        return false;
    }

    public void IL1Iii() {
        if (!this.f978llL1ii) {
            ILil();
        }
        this.f978llL1ii = true;
    }

    public final void ILil() {
        int i = this.f974Ll1 * 2;
        iILLL1 iilll1 = this.f3592IL1Iii;
        boolean z = false;
        iILLL1 iilll12 = iilll1;
        boolean z2 = false;
        while (!z2) {
            this.f975L11I++;
            iILLL1[] iilll1Arr = iilll1.L1iI1;
            int i2 = this.f974Ll1;
            iILLL1 iilll13 = null;
            iilll1Arr[i2] = null;
            iilll1.f1031i11i[i2] = null;
            if (iilll1.LL1IL() != 8) {
                if (this.f3593ILil == null) {
                    this.f3593ILil = iilll1;
                }
                this.f972IL = iilll1;
                iILLL1.ILil[] iLilArr = iilll1.LL1IL;
                int i3 = this.f974Ll1;
                if (iLilArr[i3] == iILLL1.ILil.MATCH_CONSTRAINT) {
                    int[] iArr = iilll1.f1018iILLL1;
                    if (iArr[i3] == 0 || iArr[i3] == 3 || iArr[i3] == 2) {
                        this.f980il++;
                        float[] fArr = iilll1.I1;
                        float f = fArr[i3];
                        if (f > 0.0f) {
                            this.ILL += fArr[i3];
                        }
                        if (I1I(iilll1, i3)) {
                            if (f < 0.0f) {
                                this.f971ILl = true;
                            } else {
                                this.Lil = true;
                            }
                            if (this.f973IiL == null) {
                                this.f973IiL = new ArrayList<>();
                            }
                            this.f973IiL.add(iilll1);
                        }
                        if (this.f979lLi1LL == null) {
                            this.f979lLi1LL = iilll1;
                        }
                        iILLL1 iilll14 = this.f976iILLL1;
                        if (iilll14 != null) {
                            iilll14.f1031i11i[this.f974Ll1] = iilll1;
                        }
                        this.f976iILLL1 = iilll1;
                    }
                }
            }
            if (iilll12 != iilll1) {
                iilll12.L1iI1[this.f974Ll1] = iilll1;
            }
            lLi1LL lli1ll = iilll1.f1016LlLLL[i + 1].f1048IL;
            if (lli1ll != null) {
                iILLL1 iilll15 = lli1ll.f3621ILil;
                lLi1LL[] lli1llArr = iilll15.f1016LlLLL;
                if (lli1llArr[i].f1048IL != null && lli1llArr[i].f1048IL.f3621ILil == iilll1) {
                    iilll13 = iilll15;
                }
            }
            if (iilll13 == null) {
                iilll13 = iilll1;
                z2 = true;
            }
            iilll12 = iilll1;
            iilll1 = iilll13;
        }
        this.f3591I1I = iilll1;
        if (this.f974Ll1 == 0 && this.f977lIiI) {
            this.f3594Ilil = iilll1;
        } else {
            this.f3594Ilil = this.f3592IL1Iii;
        }
        if (this.Lil && this.f971ILl) {
            z = true;
        }
        this.LlLI1 = z;
    }
}
