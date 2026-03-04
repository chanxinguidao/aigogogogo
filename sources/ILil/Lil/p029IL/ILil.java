package ILil.Lil.p029IL;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ChildHelper.java */
/* loaded from: classes.dex */
public class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final InterfaceC0058ILil f3366IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f3367ILil = new IL1Iii();

    /* renamed from: I1I, reason: collision with root package name */
    public final List<View> f3365I1I = new ArrayList();

    /* compiled from: ChildHelper.java */
    public static class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public long f3368IL1Iii = 0;

        /* renamed from: ILil, reason: collision with root package name */
        public IL1Iii f3369ILil;

        public final void I1I() {
            if (this.f3369ILil == null) {
                this.f3369ILil = new IL1Iii();
            }
        }

        public void IL1Iii(int i) {
            if (i < 64) {
                this.f3368IL1Iii &= ~(1 << i);
                return;
            }
            IL1Iii iL1Iii = this.f3369ILil;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii(i - 64);
            }
        }

        public int ILil(int i) {
            IL1Iii iL1Iii = this.f3369ILil;
            return iL1Iii == null ? i >= 64 ? Long.bitCount(this.f3368IL1Iii) : Long.bitCount(this.f3368IL1Iii & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f3368IL1Iii & ((1 << i) - 1)) : iL1Iii.ILil(i - 64) + Long.bitCount(this.f3368IL1Iii);
        }

        public void Ilil(int i, boolean z) {
            if (i >= 64) {
                I1I();
                this.f3369ILil.Ilil(i - 64, z);
                return;
            }
            long j = this.f3368IL1Iii;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f3368IL1Iii = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m1573IiL(i);
            } else {
                IL1Iii(i);
            }
            if (z2 || this.f3369ILil != null) {
                I1I();
                this.f3369ILil.Ilil(0, z2);
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean m1572IL(int i) {
            if (i < 64) {
                return (this.f3368IL1Iii & (1 << i)) != 0;
            }
            I1I();
            return this.f3369ILil.m1572IL(i - 64);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m1573IiL(int i) {
            if (i < 64) {
                this.f3368IL1Iii |= 1 << i;
            } else {
                I1I();
                this.f3369ILil.m1573IiL(i - 64);
            }
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1574iILLL1() {
            this.f3368IL1Iii = 0L;
            IL1Iii iL1Iii = this.f3369ILil;
            if (iL1Iii != null) {
                iL1Iii.m1574iILLL1();
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m1575lLi1LL(int i) {
            if (i >= 64) {
                I1I();
                return this.f3369ILil.m1575lLi1LL(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f3368IL1Iii;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f3368IL1Iii = j3;
            long j4 = j - 1;
            this.f3368IL1Iii = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            IL1Iii iL1Iii = this.f3369ILil;
            if (iL1Iii != null) {
                if (iL1Iii.m1572IL(0)) {
                    m1573IiL(63);
                }
                this.f3369ILil.m1575lLi1LL(0);
            }
            return z;
        }

        public String toString() {
            if (this.f3369ILil == null) {
                return Long.toBinaryString(this.f3368IL1Iii);
            }
            return this.f3369ILil.toString() + "xx" + Long.toBinaryString(this.f3368IL1Iii);
        }
    }

    /* compiled from: ChildHelper.java */
    /* renamed from: ILil.Lil.I丨L.ILil$ILil, reason: collision with other inner class name */
    public interface InterfaceC0058ILil {
        int I1I();

        View IL1Iii(int i);

        void ILL(View view, int i, ViewGroup.LayoutParams layoutParams);

        void ILil(View view);

        int Ilil(View view);

        /* renamed from: I丨L, reason: contains not printable characters */
        void mo1576IL();

        /* renamed from: I丨iL, reason: contains not printable characters */
        void mo1577IiL(View view);

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        void mo1578L11I(View view, int i);

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        void mo1579iILLL1(int i);

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        RecyclerView.LL1IL mo1580lLi1LL(View view);

        /* renamed from: 丨il, reason: contains not printable characters */
        void mo1581il(int i);
    }

    public ILil(InterfaceC0058ILil interfaceC0058ILil) {
        this.f3366IL1Iii = interfaceC0058ILil;
    }

    public void I1I(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iI1I = i < 0 ? this.f3366IL1Iii.I1I() : m1563IiL(i);
        this.f3367ILil.Ilil(iI1I, z);
        if (z) {
            m1564Ll1(view);
        }
        this.f3366IL1Iii.ILL(view, iI1I, layoutParams);
    }

    public void IL1Iii(View view, int i, boolean z) {
        int iI1I = i < 0 ? this.f3366IL1Iii.I1I() : m1563IiL(i);
        this.f3367ILil.Ilil(iI1I, z);
        if (z) {
            m1564Ll1(view);
        }
        this.f3366IL1Iii.mo1578L11I(view, iI1I);
    }

    public void ILL(View view) {
        int iIlil = this.f3366IL1Iii.Ilil(view);
        if (iIlil >= 0) {
            this.f3367ILil.m1573IiL(iIlil);
            m1564Ll1(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void ILil(View view, boolean z) {
        IL1Iii(view, -1, z);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m1561ILl(View view) {
        return this.f3365I1I.contains(view);
    }

    public View Ilil(int i) {
        int size = this.f3365I1I.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3365I1I.get(i2);
            RecyclerView.LL1IL ll1ilMo1580lLi1LL = this.f3366IL1Iii.mo1580lLi1LL(view);
            if (ll1ilMo1580lLi1LL.getLayoutPosition() == i && !ll1ilMo1580lLi1LL.isInvalid() && !ll1ilMo1580lLi1LL.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1562IL(int i) {
        int iM1563IiL = m1563IiL(i);
        this.f3367ILil.m1575lLi1LL(iM1563IiL);
        this.f3366IL1Iii.mo1579iILLL1(iM1563IiL);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final int m1563IiL(int i) {
        if (i < 0) {
            return -1;
        }
        int iI1I = this.f3366IL1Iii.I1I();
        int i2 = i;
        while (i2 < iI1I) {
            int iILil = i - (i2 - this.f3367ILil.ILil(i2));
            if (iILil == 0) {
                while (this.f3367ILil.m1572IL(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iILil;
        }
        return -1;
    }

    public void Lil() {
        this.f3367ILil.m1574iILLL1();
        for (int size = this.f3365I1I.size() - 1; size >= 0; size--) {
            this.f3366IL1Iii.mo1577IiL(this.f3365I1I.get(size));
            this.f3365I1I.remove(size);
        }
        this.f3366IL1Iii.mo1576IL();
    }

    public void LlLI1(View view) {
        int iIlil = this.f3366IL1Iii.Ilil(view);
        if (iIlil < 0) {
            return;
        }
        if (this.f3367ILil.m1575lLi1LL(iIlil)) {
            iIlLiL(view);
        }
        this.f3366IL1Iii.mo1581il(iIlil);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1564Ll1(View view) {
        this.f3365I1I.add(view);
        this.f3366IL1Iii.ILil(view);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public View m1565L11I(int i) {
        return this.f3366IL1Iii.IL1Iii(i);
    }

    public void iIi1(View view) {
        int iIlil = this.f3366IL1Iii.Ilil(view);
        if (iIlil < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f3367ILil.m1572IL(iIlil)) {
            this.f3367ILil.IL1Iii(iIlil);
            iIlLiL(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public final boolean iIlLiL(View view) {
        if (!this.f3365I1I.remove(view)) {
            return false;
        }
        this.f3366IL1Iii.mo1577IiL(view);
        return true;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1566iILLL1() {
        return this.f3366IL1Iii.I1I() - this.f3365I1I.size();
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m1567lIiI(View view) {
        int iIlil = this.f3366IL1Iii.Ilil(view);
        if (iIlil == -1 || this.f3367ILil.m1572IL(iIlil)) {
            return -1;
        }
        return iIlil - this.f3367ILil.ILil(iIlil);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m1568lIlii(View view) {
        int iIlil = this.f3366IL1Iii.Ilil(view);
        if (iIlil == -1) {
            iIlLiL(view);
            return true;
        }
        if (!this.f3367ILil.m1572IL(iIlil)) {
            return false;
        }
        this.f3367ILil.m1575lLi1LL(iIlil);
        iIlLiL(view);
        this.f3366IL1Iii.mo1581il(iIlil);
        return true;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1569llL1ii(int i) {
        int iM1563IiL = m1563IiL(i);
        View viewIL1Iii = this.f3366IL1Iii.IL1Iii(iM1563IiL);
        if (viewIL1Iii == null) {
            return;
        }
        if (this.f3367ILil.m1575lLi1LL(iM1563IiL)) {
            iIlLiL(viewIL1Iii);
        }
        this.f3366IL1Iii.mo1581il(iM1563IiL);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public View m1570lLi1LL(int i) {
        return this.f3366IL1Iii.IL1Iii(m1563IiL(i));
    }

    public String toString() {
        return this.f3367ILil.toString() + ", hidden list:" + this.f3365I1I.size();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m1571il() {
        return this.f3366IL1Iii.I1I();
    }
}
