package ILil.Lil.p029IL;

import ILil.Ilil.Lil;
import ILil.p020IiL.p026lIiI.iILLL1;
import ILil.p020IiL.p026lIiI.lLi1LL;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewInfoStore.java */
/* renamed from: ILil.Lil.I丨L.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public class lIlii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ILil.Ilil.lIlii<RecyclerView.LL1IL, IL1Iii> f3394IL1Iii = new ILil.Ilil.lIlii<>();

    /* renamed from: ILil, reason: collision with root package name */
    public final Lil<RecyclerView.LL1IL> f3395ILil = new Lil<>();

    /* compiled from: ViewInfoStore.java */
    /* renamed from: ILil.Lil.I丨L.lI丨lii$IL1Iii */
    public static class IL1Iii {

        /* renamed from: I丨L, reason: contains not printable characters */
        public static lLi1LL<IL1Iii> f857IL = new iILLL1(20);

        /* renamed from: I1I, reason: collision with root package name */
        public RecyclerView.lIiI.I1I f3396I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3397IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public RecyclerView.lIiI.I1I f3398ILil;

        public static void I1I(IL1Iii iL1Iii) {
            iL1Iii.f3397IL1Iii = 0;
            iL1Iii.f3398ILil = null;
            iL1Iii.f3396I1I = null;
            f857IL.IL1Iii(iL1Iii);
        }

        public static void IL1Iii() {
            while (f857IL.ILil() != null) {
            }
        }

        public static IL1Iii ILil() {
            IL1Iii iL1IiiILil = f857IL.ILil();
            return iL1IiiILil == null ? new IL1Iii() : iL1IiiILil;
        }
    }

    /* compiled from: ViewInfoStore.java */
    /* renamed from: ILil.Lil.I丨L.lI丨lii$ILil */
    public interface ILil {
        void I1I(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2);

        void IL1Iii(RecyclerView.LL1IL ll1il);

        void ILil(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2);

        /* renamed from: I丨L, reason: contains not printable characters */
        void mo1635IL(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2);
    }

    public void I1I(long j, RecyclerView.LL1IL ll1il) {
        this.f3395ILil.ILL(j, ll1il);
    }

    public void IL1Iii(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i) {
        IL1Iii iL1IiiILil = this.f3394IL1Iii.get(ll1il);
        if (iL1IiiILil == null) {
            iL1IiiILil = IL1Iii.ILil();
            this.f3394IL1Iii.put(ll1il, iL1IiiILil);
        }
        iL1IiiILil.f3397IL1Iii |= 2;
        iL1IiiILil.f3398ILil = i1i;
    }

    public void ILL(RecyclerView.LL1IL ll1il) {
        LlLI1(ll1il);
    }

    public void ILil(RecyclerView.LL1IL ll1il) {
        IL1Iii iL1IiiILil = this.f3394IL1Iii.get(ll1il);
        if (iL1IiiILil == null) {
            iL1IiiILil = IL1Iii.ILil();
            this.f3394IL1Iii.put(ll1il, iL1IiiILil);
        }
        iL1IiiILil.f3397IL1Iii |= 1;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public RecyclerView.lIiI.I1I m1625ILl(RecyclerView.LL1IL ll1il) {
        return m1628Ll1(ll1il, 4);
    }

    public void Ilil(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i) {
        IL1Iii iL1IiiILil = this.f3394IL1Iii.get(ll1il);
        if (iL1IiiILil == null) {
            iL1IiiILil = IL1Iii.ILil();
            this.f3394IL1Iii.put(ll1il, iL1IiiILil);
        }
        iL1IiiILil.f3398ILil = i1i;
        iL1IiiILil.f3397IL1Iii |= 4;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1626IL(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i) {
        IL1Iii iL1IiiILil = this.f3394IL1Iii.get(ll1il);
        if (iL1IiiILil == null) {
            iL1IiiILil = IL1Iii.ILil();
            this.f3394IL1Iii.put(ll1il, iL1IiiILil);
        }
        iL1IiiILil.f3396I1I = i1i;
        iL1IiiILil.f3397IL1Iii |= 8;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m1627IiL(RecyclerView.LL1IL ll1il) {
        IL1Iii iL1Iii = this.f3394IL1Iii.get(ll1il);
        return (iL1Iii == null || (iL1Iii.f3397IL1Iii & 1) == 0) ? false : true;
    }

    public void Lil(ILil iLil) {
        for (int size = this.f3394IL1Iii.size() - 1; size >= 0; size--) {
            RecyclerView.LL1IL ll1ilM1162L11I = this.f3394IL1Iii.m1162L11I(size);
            IL1Iii iL1IiiILL = this.f3394IL1Iii.ILL(size);
            int i = iL1IiiILL.f3397IL1Iii;
            if ((i & 3) == 3) {
                iLil.IL1Iii(ll1ilM1162L11I);
            } else if ((i & 1) != 0) {
                RecyclerView.lIiI.I1I i1i = iL1IiiILL.f3398ILil;
                if (i1i == null) {
                    iLil.IL1Iii(ll1ilM1162L11I);
                } else {
                    iLil.I1I(ll1ilM1162L11I, i1i, iL1IiiILL.f3396I1I);
                }
            } else if ((i & 14) == 14) {
                iLil.ILil(ll1ilM1162L11I, iL1IiiILL.f3398ILil, iL1IiiILL.f3396I1I);
            } else if ((i & 12) == 12) {
                iLil.mo1635IL(ll1ilM1162L11I, iL1IiiILL.f3398ILil, iL1IiiILL.f3396I1I);
            } else if ((i & 4) != 0) {
                iLil.I1I(ll1ilM1162L11I, iL1IiiILL.f3398ILil, null);
            } else if ((i & 8) != 0) {
                iLil.ILil(ll1ilM1162L11I, iL1IiiILL.f3398ILil, iL1IiiILL.f3396I1I);
            }
            IL1Iii.I1I(iL1IiiILL);
        }
    }

    public void LlLI1(RecyclerView.LL1IL ll1il) {
        IL1Iii iL1Iii = this.f3394IL1Iii.get(ll1il);
        if (iL1Iii == null) {
            return;
        }
        iL1Iii.f3397IL1Iii &= -2;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final RecyclerView.lIiI.I1I m1628Ll1(RecyclerView.LL1IL ll1il, int i) {
        IL1Iii iL1IiiM1164lIiI;
        RecyclerView.lIiI.I1I i1i;
        int iM1165lLi1LL = this.f3394IL1Iii.m1165lLi1LL(ll1il);
        if (iM1165lLi1LL >= 0 && (iL1IiiM1164lIiI = this.f3394IL1Iii.m1164lIiI(iM1165lLi1LL)) != null) {
            int i2 = iL1IiiM1164lIiI.f3397IL1Iii;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                iL1IiiM1164lIiI.f3397IL1Iii = i3;
                if (i == 4) {
                    i1i = iL1IiiM1164lIiI.f3398ILil;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    i1i = iL1IiiM1164lIiI.f3396I1I;
                }
                if ((i3 & 12) == 0) {
                    this.f3394IL1Iii.ILL(iM1165lLi1LL);
                    IL1Iii.I1I(iL1IiiM1164lIiI);
                }
                return i1i;
            }
        }
        return null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1629L11I(RecyclerView.LL1IL ll1il) {
        IL1Iii iL1Iii = this.f3394IL1Iii.get(ll1il);
        return (iL1Iii == null || (iL1Iii.f3397IL1Iii & 4) == 0) ? false : true;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public RecyclerView.LL1IL m1630iILLL1(long j) {
        return this.f3395ILil.m1136lLi1LL(j);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public RecyclerView.lIiI.I1I m1631lIiI(RecyclerView.LL1IL ll1il) {
        return m1628Ll1(ll1il, 8);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1632llL1ii(RecyclerView.LL1IL ll1il) {
        int iM1130ILl = this.f3395ILil.m1130ILl() - 1;
        while (true) {
            if (iM1130ILl < 0) {
                break;
            }
            if (ll1il == this.f3395ILil.Lil(iM1130ILl)) {
                this.f3395ILil.m1135lIiI(iM1130ILl);
                break;
            }
            iM1130ILl--;
        }
        IL1Iii iL1IiiRemove = this.f3394IL1Iii.remove(ll1il);
        if (iL1IiiRemove != null) {
            IL1Iii.I1I(iL1IiiRemove);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1633lLi1LL() {
        this.f3394IL1Iii.clear();
        this.f3395ILil.ILil();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1634il() {
        IL1Iii.IL1Iii();
    }
}
