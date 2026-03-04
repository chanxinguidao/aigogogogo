package ILil.Lil.p029IL;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SimpleItemAnimator.java */
/* loaded from: classes.dex */
public abstract class Lil extends RecyclerView.lIiI {

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f849iILLL1 = true;

    public abstract boolean I11L(RecyclerView.LL1IL ll1il);

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public boolean I1I(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2) {
        int i = i1i.f4193IL1Iii;
        int i2 = i1i.f4194ILil;
        View view = ll1il.itemView;
        int left = i1i2 == null ? view.getLeft() : i1i2.f4193IL1Iii;
        int top = i1i2 == null ? view.getTop() : i1i2.f4194ILil;
        if (ll1il.isRemoved() || (i == left && i2 == top)) {
            return mo15311(ll1il);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo1530l(ll1il, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public boolean IL1Iii(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2) {
        int i;
        int i2;
        return (i1i == null || ((i = i1i.f4193IL1Iii) == (i2 = i1i2.f4193IL1Iii) && i1i.f4194ILil == i1i2.f4194ILil)) ? I11L(ll1il) : mo1530l(ll1il, i, i1i.f4194ILil, i2, i1i2.f4194ILil);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public boolean ILil(RecyclerView.LL1IL ll1il, RecyclerView.LL1IL ll1il2, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2) {
        int i;
        int i2;
        int i3 = i1i.f4193IL1Iii;
        int i4 = i1i.f4194ILil;
        if (ll1il2.shouldIgnore()) {
            int i5 = i1i.f4193IL1Iii;
            i2 = i1i.f4194ILil;
            i = i5;
        } else {
            i = i1i2.f4193IL1Iii;
            i2 = i1i2.f4194ILil;
        }
        return llliI(ll1il, ll1il2, i3, i4, i, i2);
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public void m1594IIi(RecyclerView.LL1IL ll1il, boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean mo1595IL(RecyclerView.LL1IL ll1il, RecyclerView.lIiI.I1I i1i, RecyclerView.lIiI.I1I i1i2) {
        int i = i1i.f4193IL1Iii;
        int i2 = i1i2.f4193IL1Iii;
        if (i != i2 || i1i.f4194ILil != i1i2.f4194ILil) {
            return mo1530l(ll1il, i, i1i.f4194ILil, i2, i1i2.f4194ILil);
        }
        m1608LLlI1(ll1il);
        return false;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m1596L11(RecyclerView.LL1IL ll1il) {
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1597L111(RecyclerView.LL1IL ll1il, boolean z) {
        m1598LIll(ll1il, z);
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m1598LIll(RecyclerView.LL1IL ll1il, boolean z) {
    }

    public final void LL1IL(RecyclerView.LL1IL ll1il, boolean z) {
        m1594IIi(ll1il, z);
        m2480IiL(ll1il);
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public void m1599LlIl(RecyclerView.LL1IL ll1il) {
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m1600L1l(RecyclerView.LL1IL ll1il) {
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m1601LlLLL(RecyclerView.LL1IL ll1il) {
        m1600L1l(ll1il);
        m2480IiL(ll1il);
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m1602ill(RecyclerView.LL1IL ll1il) {
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m1603l1IIi1(RecyclerView.LL1IL ll1il) {
        m1599LlIl(ll1il);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final void m1604lIII(RecyclerView.LL1IL ll1il) {
        m1606iILLl(ll1il);
    }

    public final void llI(RecyclerView.LL1IL ll1il) {
        m1596L11(ll1il);
        m2480IiL(ll1il);
    }

    public abstract boolean llliI(RecyclerView.LL1IL ll1il, RecyclerView.LL1IL ll1il2, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo1605lLi1LL(RecyclerView.LL1IL ll1il) {
        return !this.f849iILLL1 || ll1il.isInvalid();
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m1606iILLl(RecyclerView.LL1IL ll1il) {
    }

    /* renamed from: 丨l丨 */
    public abstract boolean mo1530l(RecyclerView.LL1IL ll1il, int i, int i2, int i3, int i4);

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m1607(RecyclerView.LL1IL ll1il) {
        m1609(ll1il);
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m1608LLlI1(RecyclerView.LL1IL ll1il) {
        m1602ill(ll1il);
        m2480IiL(ll1il);
    }

    /* renamed from: 丨丨丨1丨 */
    public abstract boolean mo15311(RecyclerView.LL1IL ll1il);

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m1609(RecyclerView.LL1IL ll1il) {
    }
}
