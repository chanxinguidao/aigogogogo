package ILil.Lil.p029IL;

import ILil.Lil.p029IL.C0128il;
import ILil.p020IiL.p026lIiI.iILLL1;
import ILil.p020IiL.p026lIiI.lLi1LL;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AdapterHelper.java */
/* loaded from: classes.dex */
public class IL1Iii implements C0128il.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public final ArrayList<ILil> f3355I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL<ILil> f3356IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final ArrayList<ILil> f3357ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Runnable f3358Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final InterfaceC0057IL1Iii f826IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f827IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final C0128il f828iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f829lLi1LL;

    /* compiled from: AdapterHelper.java */
    /* renamed from: ILil.Lil.I丨L.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0057IL1Iii {
        void I1I(int i, int i2, Object obj);

        void IL1Iii(int i, int i2);

        void ILil(ILil iLil);

        RecyclerView.LL1IL Ilil(int i);

        /* renamed from: I丨L, reason: contains not printable characters */
        void mo1546IL(ILil iLil);

        /* renamed from: I丨iL, reason: contains not printable characters */
        void mo1547IiL(int i, int i2);

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        void mo1548iILLL1(int i, int i2);

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        void mo1549lLi1LL(int i, int i2);
    }

    /* compiled from: AdapterHelper.java */
    public static class ILil {

        /* renamed from: I1I, reason: collision with root package name */
        public Object f3359I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3360IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3361ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f830IL;

        public ILil(int i, int i2, int i3, Object obj) {
            this.f3360IL1Iii = i;
            this.f3361ILil = i2;
            this.f830IL = i3;
            this.f3359I1I = obj;
        }

        public String IL1Iii() {
            int i = this.f3360IL1Iii;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ILil.class != obj.getClass()) {
                return false;
            }
            ILil iLil = (ILil) obj;
            int i = this.f3360IL1Iii;
            if (i != iLil.f3360IL1Iii) {
                return false;
            }
            if (i == 8 && Math.abs(this.f830IL - this.f3361ILil) == 1 && this.f830IL == iLil.f3361ILil && this.f3361ILil == iLil.f830IL) {
                return true;
            }
            if (this.f830IL != iLil.f830IL || this.f3361ILil != iLil.f3361ILil) {
                return false;
            }
            Object obj2 = this.f3359I1I;
            if (obj2 != null) {
                if (!obj2.equals(iLil.f3359I1I)) {
                    return false;
                }
            } else if (iLil.f3359I1I != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3360IL1Iii * 31) + this.f3361ILil) * 31) + this.f830IL;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + IL1Iii() + ",s:" + this.f3361ILil + "c:" + this.f830IL + ",p:" + this.f3359I1I + "]";
        }
    }

    public IL1Iii(InterfaceC0057IL1Iii interfaceC0057IL1Iii) {
        this(interfaceC0057IL1Iii, false);
    }

    public void I11L() {
        this.f828iILLL1.ILil(this.f3357ILil);
        int size = this.f3357ILil.size();
        for (int i = 0; i < size; i++) {
            ILil iLil = this.f3357ILil.get(i);
            int i2 = iLil.f3360IL1Iii;
            if (i2 == 1) {
                I1I(iLil);
            } else if (i2 == 2) {
                m1541lLi1LL(iLil);
            } else if (i2 == 4) {
                m1537iILLL1(iLil);
            } else if (i2 == 8) {
                m1533IL(iLil);
            }
            Runnable runnable = this.f3358Ilil;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3357ILil.clear();
    }

    public boolean I11li1(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3357ILil.add(ILil(2, i, i2, null));
        this.f827IiL |= 2;
        return this.f3357ILil.size() == 1;
    }

    public final void I1I(ILil iLil) {
        m1543lL(iLil);
    }

    @Override // ILil.Lil.p029IL.C0128il.IL1Iii
    public void IL1Iii(ILil iLil) {
        if (this.f829lLi1LL) {
            return;
        }
        iLil.f3359I1I = null;
        this.f3356IL1Iii.IL1Iii(iLil);
    }

    public final void ILL(ILil iLil) {
        int i;
        int i2 = iLil.f3360IL1Iii;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM15451 = m15451(iLil.f3361ILil, i2);
        int i3 = iLil.f3361ILil;
        int i4 = iLil.f3360IL1Iii;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + iLil);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < iLil.f830IL; i6++) {
            int iM154512 = m15451(iLil.f3361ILil + (i * i6), iLil.f3360IL1Iii);
            int i7 = iLil.f3360IL1Iii;
            if (i7 == 2 ? iM154512 == iM15451 : i7 == 4 && iM154512 == iM15451 + 1) {
                i5++;
            } else {
                ILil ILil2 = ILil(i7, iM15451, i5, iLil.f3359I1I);
                m1535Ll1(ILil2, i3);
                IL1Iii(ILil2);
                if (iLil.f3360IL1Iii == 4) {
                    i3 += i5;
                }
                iM15451 = iM154512;
                i5 = 1;
            }
        }
        Object obj = iLil.f3359I1I;
        IL1Iii(iLil);
        if (i5 > 0) {
            ILil ILil3 = ILil(iLil.f3360IL1Iii, iM15451, i5, obj);
            m1535Ll1(ILil3, i3);
            IL1Iii(ILil3);
        }
    }

    @Override // ILil.Lil.p029IL.C0128il.IL1Iii
    public ILil ILil(int i, int i2, int i3, Object obj) {
        ILil ILil2 = this.f3356IL1Iii.ILil();
        if (ILil2 == null) {
            return new ILil(i, i2, i3, obj);
        }
        ILil2.f3360IL1Iii = i;
        ILil2.f3361ILil = i2;
        ILil2.f830IL = i3;
        ILil2.f3359I1I = obj;
        return ILil2;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int m1532ILl(int i, int i2) {
        int size = this.f3355I1I.size();
        while (i2 < size) {
            ILil iLil = this.f3355I1I.get(i2);
            int i3 = iLil.f3360IL1Iii;
            if (i3 == 8) {
                int i4 = iLil.f3361ILil;
                if (i4 == i) {
                    i = iLil.f830IL;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (iLil.f830IL <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = iLil.f3361ILil;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = iLil.f830IL;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += iLil.f830IL;
                }
            }
            i2++;
        }
        return i;
    }

    public int Ilil(int i) {
        int size = this.f3357ILil.size();
        for (int i2 = 0; i2 < size; i2++) {
            ILil iLil = this.f3357ILil.get(i2);
            int i3 = iLil.f3360IL1Iii;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = iLil.f3361ILil;
                    if (i4 <= i) {
                        int i5 = iLil.f830IL;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = iLil.f3361ILil;
                    if (i6 == i) {
                        i = iLil.f830IL;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (iLil.f830IL <= i) {
                            i++;
                        }
                    }
                }
            } else if (iLil.f3361ILil <= i) {
                i += iLil.f830IL;
            }
        }
        return i;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1533IL(ILil iLil) {
        m1543lL(iLil);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m1534IiL(int i) {
        int size = this.f3355I1I.size();
        for (int i2 = 0; i2 < size; i2++) {
            ILil iLil = this.f3355I1I.get(i2);
            int i3 = iLil.f3360IL1Iii;
            if (i3 == 8) {
                if (m1532ILl(iLil.f830IL, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = iLil.f3361ILil;
                int i5 = iLil.f830IL + i4;
                while (i4 < i5) {
                    if (m1532ILl(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean Lil(int i) {
        return (i & this.f827IiL) != 0;
    }

    public boolean LlLI1() {
        return this.f3357ILil.size() > 0;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1535Ll1(ILil iLil, int i) {
        this.f826IL.ILil(iLil);
        int i2 = iLil.f3360IL1Iii;
        if (i2 == 2) {
            this.f826IL.mo1547IiL(i, iLil.f830IL);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f826IL.I1I(i, iLil.f830IL, iLil.f3359I1I);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1536L11I() {
        int size = this.f3355I1I.size();
        for (int i = 0; i < size; i++) {
            this.f826IL.mo1546IL(this.f3355I1I.get(i));
        }
        llliI(this.f3355I1I);
        this.f827IiL = 0;
    }

    public boolean iIi1(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3357ILil.add(ILil(1, i, i2, null));
        this.f827IiL |= 1;
        return this.f3357ILil.size() == 1;
    }

    public boolean iIlLiL(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f3357ILil.add(ILil(8, i, i2, null));
        this.f827IiL |= 8;
        return this.f3357ILil.size() == 1;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1537iILLL1(ILil iLil) {
        int i = iLil.f3361ILil;
        int i2 = iLil.f830IL + i;
        int i3 = i;
        char c = 65535;
        int i4 = 0;
        while (i < i2) {
            if (this.f826IL.Ilil(i) != null || m1534IiL(i)) {
                if (c == 0) {
                    ILL(ILil(4, i3, i4, iLil.f3359I1I));
                    i3 = i;
                    i4 = 0;
                }
                c = 1;
            } else {
                if (c == 1) {
                    m1543lL(ILil(4, i3, i4, iLil.f3359I1I));
                    i3 = i;
                    i4 = 0;
                }
                c = 0;
            }
            i4++;
            i++;
        }
        if (i4 != iLil.f830IL) {
            Object obj = iLil.f3359I1I;
            IL1Iii(iLil);
            iLil = ILil(4, i3, i4, obj);
        }
        if (c == 0) {
            ILL(iLil);
        } else {
            m1543lL(iLil);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m1538lIiI(int i) {
        return m1532ILl(i, 0);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m1539lIlii(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f3357ILil.add(ILil(4, i, i2, obj));
        this.f827IiL |= 4;
        return this.f3357ILil.size() == 1;
    }

    public void llliI(List<ILil> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            IL1Iii(list.get(i));
        }
        list.clear();
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m1540llL1ii() {
        return (this.f3355I1I.isEmpty() || this.f3357ILil.isEmpty()) ? false : true;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1541lLi1LL(ILil iLil) {
        boolean z;
        char c;
        int i = iLil.f3361ILil;
        int i2 = iLil.f830IL + i;
        char c2 = 65535;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f826IL.Ilil(i3) != null || m1534IiL(i3)) {
                if (c2 == 0) {
                    ILL(ILil(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c2 == 1) {
                    m1543lL(ILil(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            c2 = c;
        }
        if (i4 != iLil.f830IL) {
            IL1Iii(iLil);
            iLil = ILil(2, i, i4, null);
        }
        if (c2 == 0) {
            ILL(iLil);
        } else {
            m1543lL(iLil);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1542il() {
        m1536L11I();
        int size = this.f3357ILil.size();
        for (int i = 0; i < size; i++) {
            ILil iLil = this.f3357ILil.get(i);
            int i2 = iLil.f3360IL1Iii;
            if (i2 == 1) {
                this.f826IL.mo1546IL(iLil);
                this.f826IL.mo1548iILLL1(iLil.f3361ILil, iLil.f830IL);
            } else if (i2 == 2) {
                this.f826IL.mo1546IL(iLil);
                this.f826IL.mo1547IiL(iLil.f3361ILil, iLil.f830IL);
            } else if (i2 == 4) {
                this.f826IL.mo1546IL(iLil);
                this.f826IL.I1I(iLil.f3361ILil, iLil.f830IL, iLil.f3359I1I);
            } else if (i2 == 8) {
                this.f826IL.mo1546IL(iLil);
                this.f826IL.IL1Iii(iLil.f3361ILil, iLil.f830IL);
            }
            Runnable runnable = this.f3358Ilil;
            if (runnable != null) {
                runnable.run();
            }
        }
        llliI(this.f3357ILil);
        this.f827IiL = 0;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final void m1543lL(ILil iLil) {
        this.f3355I1I.add(iLil);
        int i = iLil.f3360IL1Iii;
        if (i == 1) {
            this.f826IL.mo1548iILLL1(iLil.f3361ILil, iLil.f830IL);
            return;
        }
        if (i == 2) {
            this.f826IL.mo1549lLi1LL(iLil.f3361ILil, iLil.f830IL);
            return;
        }
        if (i == 4) {
            this.f826IL.I1I(iLil.f3361ILil, iLil.f830IL, iLil.f3359I1I);
        } else {
            if (i == 8) {
                this.f826IL.IL1Iii(iLil.f3361ILil, iLil.f830IL);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + iLil);
        }
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m1544l() {
        llliI(this.f3357ILil);
        llliI(this.f3355I1I);
        this.f827IiL = 0;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final int m15451(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f3355I1I.size() - 1; size >= 0; size--) {
            ILil iLil = this.f3355I1I.get(size);
            int i5 = iLil.f3360IL1Iii;
            if (i5 == 8) {
                int i6 = iLil.f3361ILil;
                int i7 = iLil.f830IL;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            iLil.f3361ILil = i6 + 1;
                            iLil.f830IL = i7 + 1;
                        } else if (i2 == 2) {
                            iLil.f3361ILil = i6 - 1;
                            iLil.f830IL = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        iLil.f830IL = i7 + 1;
                    } else if (i2 == 2) {
                        iLil.f830IL = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        iLil.f3361ILil = i6 + 1;
                    } else if (i2 == 2) {
                        iLil.f3361ILil = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = iLil.f3361ILil;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= iLil.f830IL;
                    } else if (i5 == 2) {
                        i += iLil.f830IL;
                    }
                } else if (i2 == 1) {
                    iLil.f3361ILil = i8 + 1;
                } else if (i2 == 2) {
                    iLil.f3361ILil = i8 - 1;
                }
            }
        }
        for (int size2 = this.f3355I1I.size() - 1; size2 >= 0; size2--) {
            ILil iLil2 = this.f3355I1I.get(size2);
            if (iLil2.f3360IL1Iii == 8) {
                int i9 = iLil2.f830IL;
                if (i9 == iLil2.f3361ILil || i9 < 0) {
                    this.f3355I1I.remove(size2);
                    IL1Iii(iLil2);
                }
            } else if (iLil2.f830IL <= 0) {
                this.f3355I1I.remove(size2);
                IL1Iii(iLil2);
            }
        }
        return i;
    }

    public IL1Iii(InterfaceC0057IL1Iii interfaceC0057IL1Iii, boolean z) {
        this.f3356IL1Iii = new iILLL1(30);
        this.f3357ILil = new ArrayList<>();
        this.f3355I1I = new ArrayList<>();
        this.f827IiL = 0;
        this.f826IL = interfaceC0057IL1Iii;
        this.f829lLi1LL = z;
        this.f828iILLL1 = new C0128il(this);
    }
}
