package ILil.Lil.p029IL;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public class I1I extends Lil {
    public static TimeInterpolator iIi1;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ArrayList<RecyclerView.LL1IL> f810IiL = new ArrayList<>();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ArrayList<RecyclerView.LL1IL> f812L11I = new ArrayList<>();

    /* renamed from: 丨il, reason: contains not printable characters */
    public ArrayList<ILL> f816il = new ArrayList<>();
    public ArrayList<C0126il> ILL = new ArrayList<>();

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public ArrayList<ArrayList<RecyclerView.LL1IL>> f811Ll1 = new ArrayList<>();

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public ArrayList<ArrayList<ILL>> f813lIiI = new ArrayList<>();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ArrayList<ArrayList<C0126il>> f809ILl = new ArrayList<>();
    public ArrayList<RecyclerView.LL1IL> Lil = new ArrayList<>();
    public ArrayList<RecyclerView.LL1IL> LlLI1 = new ArrayList<>();

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ArrayList<RecyclerView.LL1IL> f815llL1ii = new ArrayList<>();

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public ArrayList<RecyclerView.LL1IL> f814lIlii = new ArrayList<>();

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$I1I, reason: collision with other inner class name */
    public class RunnableC0056I1I implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3326ILil;

        public RunnableC0056I1I(ArrayList arrayList) {
            this.f3326ILil = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3326ILil.iterator();
            while (it.hasNext()) {
                I1I.this.m1522IIiI((RecyclerView.LL1IL) it.next());
            }
            this.f3326ILil.clear();
            I1I.this.f811Ll1.remove(this.f3326ILil);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    public class IL1Iii implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3328ILil;

        public IL1Iii(ArrayList arrayList) {
            this.f3328ILil = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3328ILil.iterator();
            while (it.hasNext()) {
                ILL ill = (ILL) it.next();
                I1I.this.LLL(ill.f3330IL1Iii, ill.f3331ILil, ill.f3329I1I, ill.f817IL, ill.f3332Ilil);
            }
            this.f3328ILil.clear();
            I1I.this.f813lIiI.remove(this.f3328ILil);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    public static class ILL {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3329I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public RecyclerView.LL1IL f3330IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3331ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3332Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f817IL;

        public ILL(RecyclerView.LL1IL ll1il, int i, int i2, int i3, int i4) {
            this.f3330IL1Iii = ll1il;
            this.f3331ILil = i;
            this.f3329I1I = i2;
            this.f817IL = i3;
            this.f3332Ilil = i4;
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    public class ILil implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3334ILil;

        public ILil(ArrayList arrayList) {
            this.f3334ILil = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f3334ILil.iterator();
            while (it.hasNext()) {
                I1I.this.m1527lliiI1((C0126il) it.next());
            }
            this.f3334ILil.clear();
            I1I.this.f809ILl.remove(this.f3334ILil);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$I丨L, reason: invalid class name */
    public class IL extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3335I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.LL1IL f3336IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f3337ILil;

        public IL(RecyclerView.LL1IL ll1il, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3336IL1Iii = ll1il;
            this.f3337ILil = viewPropertyAnimator;
            this.f3335I1I = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3337ILil.setListener(null);
            this.f3335I1I.setAlpha(1.0f);
            I1I.this.llI(this.f3336IL1Iii);
            I1I.this.f815llL1ii.remove(this.f3336IL1Iii);
            I1I.this.m1523ILLIi();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            I1I.this.m1603l1IIi1(this.f3336IL1Iii);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$I丨iL, reason: invalid class name */
    public class IiL extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3338I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ C0126il f3339IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f3340ILil;

        public IiL(C0126il c0126il, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3339IL1Iii = c0126il;
            this.f3340ILil = viewPropertyAnimator;
            this.f3338I1I = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3340ILil.setListener(null);
            this.f3338I1I.setAlpha(1.0f);
            this.f3338I1I.setTranslationX(0.0f);
            this.f3338I1I.setTranslationY(0.0f);
            I1I.this.LL1IL(this.f3339IL1Iii.f3352IL1Iii, true);
            I1I.this.f814lIlii.remove(this.f3339IL1Iii.f3352IL1Iii);
            I1I.this.m1523ILLIi();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            I1I.this.m1597L111(this.f3339IL1Iii.f3352IL1Iii, true);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3341I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ C0126il f3342IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f3343ILil;

        public L11I(C0126il c0126il, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3342IL1Iii = c0126il;
            this.f3343ILil = viewPropertyAnimator;
            this.f3341I1I = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3343ILil.setListener(null);
            this.f3341I1I.setAlpha(1.0f);
            this.f3341I1I.setTranslationX(0.0f);
            this.f3341I1I.setTranslationY(0.0f);
            I1I.this.LL1IL(this.f3342IL1Iii.f3353ILil, false);
            I1I.this.f814lIlii.remove(this.f3342IL1Iii.f3353ILil);
            I1I.this.m1523ILLIi();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            I1I.this.m1597L111(this.f3342IL1Iii.f3353ILil, false);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3344I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.LL1IL f3345IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f3346ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f3347Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f821IL;

        public iILLL1(RecyclerView.LL1IL ll1il, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3345IL1Iii = ll1il;
            this.f3346ILil = i;
            this.f3344I1I = view;
            this.f821IL = i2;
            this.f3347Ilil = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3346ILil != 0) {
                this.f3344I1I.setTranslationX(0.0f);
            }
            if (this.f821IL != 0) {
                this.f3344I1I.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3347Ilil.setListener(null);
            I1I.this.m1608LLlI1(this.f3345IL1Iii);
            I1I.this.LlLI1.remove(this.f3345IL1Iii);
            I1I.this.m1523ILLIi();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            I1I.this.m1607(this.f3345IL1Iii);
        }
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f3348I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.LL1IL f3349IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3350ILil;

        public lLi1LL(RecyclerView.LL1IL ll1il, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3349IL1Iii = ll1il;
            this.f3350ILil = view;
            this.f3348I1I = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3350ILil.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3348I1I.setListener(null);
            I1I.this.m1601LlLLL(this.f3349IL1Iii);
            I1I.this.Lil.remove(this.f3349IL1Iii);
            I1I.this.m1523ILLIi();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            I1I.this.m1604lIII(this.f3349IL1Iii);
        }
    }

    @Override // ILil.Lil.p029IL.Lil
    public boolean I11L(RecyclerView.LL1IL ll1il) {
        m1526ili11(ll1il);
        ll1il.itemView.setAlpha(0.0f);
        this.f812L11I.add(ll1il);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public void I11li1() {
        boolean z = !this.f810IiL.isEmpty();
        boolean z2 = !this.f816il.isEmpty();
        boolean z3 = !this.ILL.isEmpty();
        boolean z4 = !this.f812L11I.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.LL1IL> it = this.f810IiL.iterator();
            while (it.hasNext()) {
                m1524iI1iI(it.next());
            }
            this.f810IiL.clear();
            if (z2) {
                ArrayList<ILL> arrayList = new ArrayList<>();
                arrayList.addAll(this.f816il);
                this.f813lIiI.add(arrayList);
                this.f816il.clear();
                IL1Iii iL1Iii = new IL1Iii(arrayList);
                if (z) {
                    iIlLiL.m1298LlLiLL(arrayList.get(0).f3330IL1Iii.itemView, iL1Iii, Lil());
                } else {
                    iL1Iii.run();
                }
            }
            if (z3) {
                ArrayList<C0126il> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.ILL);
                this.f809ILl.add(arrayList2);
                this.ILL.clear();
                ILil iLil = new ILil(arrayList2);
                if (z) {
                    iIlLiL.m1298LlLiLL(arrayList2.get(0).f3352IL1Iii.itemView, iLil, Lil());
                } else {
                    iLil.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.LL1IL> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f812L11I);
                this.f811Ll1.add(arrayList3);
                this.f812L11I.clear();
                RunnableC0056I1I runnableC0056I1I = new RunnableC0056I1I(arrayList3);
                if (z || z2 || z3) {
                    iIlLiL.m1298LlLiLL(arrayList3.get(0).itemView, runnableC0056I1I, (z ? Lil() : 0L) + Math.max(z2 ? m2479ILl() : 0L, z3 ? m2483lIiI() : 0L));
                } else {
                    runnableC0056I1I.run();
                }
            }
        }
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public void m1521I1L11L(List<RecyclerView.LL1IL> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m1522IIiI(RecyclerView.LL1IL ll1il) {
        View view = ll1il.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.Lil.add(ll1il);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m2481Ll1()).setListener(new lLi1LL(ll1il, view, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public void ILL() {
        int size = this.f816il.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ILL ill = this.f816il.get(size);
            View view = ill.f3330IL1Iii.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m1608LLlI1(ill.f3330IL1Iii);
            this.f816il.remove(size);
        }
        for (int size2 = this.f810IiL.size() - 1; size2 >= 0; size2--) {
            llI(this.f810IiL.get(size2));
            this.f810IiL.remove(size2);
        }
        int size3 = this.f812L11I.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.LL1IL ll1il = this.f812L11I.get(size3);
            ll1il.itemView.setAlpha(1.0f);
            m1601LlLLL(ll1il);
            this.f812L11I.remove(size3);
        }
        for (int size4 = this.ILL.size() - 1; size4 >= 0; size4--) {
            iIilII1(this.ILL.get(size4));
        }
        this.ILL.clear();
        if (LlLI1()) {
            for (int size5 = this.f813lIiI.size() - 1; size5 >= 0; size5--) {
                ArrayList<ILL> arrayList = this.f813lIiI.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    ILL ill2 = arrayList.get(size6);
                    View view2 = ill2.f3330IL1Iii.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m1608LLlI1(ill2.f3330IL1Iii);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f813lIiI.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f811Ll1.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.LL1IL> arrayList2 = this.f811Ll1.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.LL1IL ll1il2 = arrayList2.get(size8);
                    ll1il2.itemView.setAlpha(1.0f);
                    m1601LlLLL(ll1il2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f811Ll1.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f809ILl.size() - 1; size9 >= 0; size9--) {
                ArrayList<C0126il> arrayList3 = this.f809ILl.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    iIilII1(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f809ILl.remove(arrayList3);
                    }
                }
            }
            m1521I1L11L(this.f815llL1ii);
            m1521I1L11L(this.LlLI1);
            m1521I1L11L(this.Lil);
            m1521I1L11L(this.f814lIlii);
            m2482L11I();
        }
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m1523ILLIi() {
        if (LlLI1()) {
            return;
        }
        m2482L11I();
    }

    public void LLL(RecyclerView.LL1IL ll1il, int i, int i2, int i3, int i4) {
        View view = ll1il.itemView;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.LlLI1.add(ll1il);
        viewPropertyAnimatorAnimate.setDuration(m2479ILl()).setListener(new iILLL1(ll1il, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    public boolean LlLI1() {
        return (this.f812L11I.isEmpty() && this.ILL.isEmpty() && this.f816il.isEmpty() && this.f810IiL.isEmpty() && this.LlLI1.isEmpty() && this.f815llL1ii.isEmpty() && this.Lil.isEmpty() && this.f814lIlii.isEmpty() && this.f813lIiI.isEmpty() && this.f811Ll1.isEmpty() && this.f809ILl.isEmpty()) ? false : true;
    }

    public final boolean i1(C0126il c0126il, RecyclerView.LL1IL ll1il) {
        boolean z = false;
        if (c0126il.f3353ILil == ll1il) {
            c0126il.f3353ILil = null;
        } else {
            if (c0126il.f3352IL1Iii != ll1il) {
                return false;
            }
            c0126il.f3352IL1Iii = null;
            z = true;
        }
        ll1il.itemView.setAlpha(1.0f);
        ll1il.itemView.setTranslationX(0.0f);
        ll1il.itemView.setTranslationY(0.0f);
        LL1IL(ll1il, z);
        return true;
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m1524iI1iI(RecyclerView.LL1IL ll1il) {
        View view = ll1il.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f815llL1ii.add(ll1il);
        viewPropertyAnimatorAnimate.setDuration(Lil()).alpha(0.0f).setListener(new IL(ll1il, viewPropertyAnimatorAnimate, view)).start();
    }

    public final void iIilII1(C0126il c0126il) {
        RecyclerView.LL1IL ll1il = c0126il.f3352IL1Iii;
        if (ll1il != null) {
            i1(c0126il, ll1il);
        }
        RecyclerView.LL1IL ll1il2 = c0126il.f3353ILil;
        if (ll1il2 != null) {
            i1(c0126il, ll1il2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo1525iILLL1(RecyclerView.LL1IL ll1il, List<Object> list) {
        return !list.isEmpty() || super.mo1525iILLL1(ll1il, list);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public final void m1526ili11(RecyclerView.LL1IL ll1il) {
        if (iIi1 == null) {
            iIi1 = new ValueAnimator().getInterpolator();
        }
        ll1il.itemView.animate().setInterpolator(iIi1);
        mo1529il(ll1il);
    }

    @Override // ILil.Lil.p029IL.Lil
    public boolean llliI(RecyclerView.LL1IL ll1il, RecyclerView.LL1IL ll1il2, int i, int i2, int i3, int i4) {
        if (ll1il == ll1il2) {
            return mo1530l(ll1il, i, i2, i3, i4);
        }
        float translationX = ll1il.itemView.getTranslationX();
        float translationY = ll1il.itemView.getTranslationY();
        float alpha = ll1il.itemView.getAlpha();
        m1526ili11(ll1il);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        ll1il.itemView.setTranslationX(translationX);
        ll1il.itemView.setTranslationY(translationY);
        ll1il.itemView.setAlpha(alpha);
        if (ll1il2 != null) {
            m1526ili11(ll1il2);
            ll1il2.itemView.setTranslationX(-i5);
            ll1il2.itemView.setTranslationY(-i6);
            ll1il2.itemView.setAlpha(0.0f);
        }
        this.ILL.add(new C0126il(ll1il, ll1il2, i, i2, i3, i4));
        return true;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public void m1527lliiI1(C0126il c0126il) {
        RecyclerView.LL1IL ll1il = c0126il.f3352IL1Iii;
        View view = ll1il == null ? null : ll1il.itemView;
        RecyclerView.LL1IL ll1il2 = c0126il.f3353ILil;
        View view2 = ll1il2 != null ? ll1il2.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m2483lIiI());
            this.f814lIlii.add(c0126il.f3352IL1Iii);
            duration.translationX(c0126il.f3354Ilil - c0126il.f3351I1I);
            duration.translationY(c0126il.f825lLi1LL - c0126il.f824IL);
            duration.alpha(0.0f).setListener(new IiL(c0126il, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f814lIlii.add(c0126il.f3353ILil);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m2483lIiI()).alpha(1.0f).setListener(new L11I(c0126il, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m1528li11(List<C0126il> list, RecyclerView.LL1IL ll1il) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C0126il c0126il = list.get(size);
            if (i1(c0126il, ll1il) && c0126il.f3352IL1Iii == null && c0126il.f3353ILil == null) {
                list.remove(c0126il);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.lIiI
    /* renamed from: 丨il, reason: contains not printable characters */
    public void mo1529il(RecyclerView.LL1IL ll1il) {
        View view = ll1il.itemView;
        view.animate().cancel();
        int size = this.f816il.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f816il.get(size).f3330IL1Iii == ll1il) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m1608LLlI1(ll1il);
                this.f816il.remove(size);
            }
        }
        m1528li11(this.ILL, ll1il);
        if (this.f810IiL.remove(ll1il)) {
            view.setAlpha(1.0f);
            llI(ll1il);
        }
        if (this.f812L11I.remove(ll1il)) {
            view.setAlpha(1.0f);
            m1601LlLLL(ll1il);
        }
        for (int size2 = this.f809ILl.size() - 1; size2 >= 0; size2--) {
            ArrayList<C0126il> arrayList = this.f809ILl.get(size2);
            m1528li11(arrayList, ll1il);
            if (arrayList.isEmpty()) {
                this.f809ILl.remove(size2);
            }
        }
        for (int size3 = this.f813lIiI.size() - 1; size3 >= 0; size3--) {
            ArrayList<ILL> arrayList2 = this.f813lIiI.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f3330IL1Iii == ll1il) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m1608LLlI1(ll1il);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f813lIiI.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f811Ll1.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.LL1IL> arrayList3 = this.f811Ll1.get(size5);
            if (arrayList3.remove(ll1il)) {
                view.setAlpha(1.0f);
                m1601LlLLL(ll1il);
                if (arrayList3.isEmpty()) {
                    this.f811Ll1.remove(size5);
                }
            }
        }
        this.f815llL1ii.remove(ll1il);
        this.Lil.remove(ll1il);
        this.f814lIlii.remove(ll1il);
        this.LlLI1.remove(ll1il);
        m1523ILLIi();
    }

    @Override // ILil.Lil.p029IL.Lil
    /* renamed from: 丨l丨, reason: contains not printable characters */
    public boolean mo1530l(RecyclerView.LL1IL ll1il, int i, int i2, int i3, int i4) {
        View view = ll1il.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) ll1il.itemView.getTranslationY());
        m1526ili11(ll1il);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m1608LLlI1(ll1il);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f816il.add(new ILL(ll1il, translationX, translationY, i3, i4));
        return true;
    }

    @Override // ILil.Lil.p029IL.Lil
    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean mo15311(RecyclerView.LL1IL ll1il) {
        m1526ili11(ll1il);
        this.f810IiL.add(ll1il);
        return true;
    }

    /* compiled from: DefaultItemAnimator.java */
    /* renamed from: ILil.Lil.I丨L.I1I$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C0126il {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3351I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public RecyclerView.LL1IL f3352IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public RecyclerView.LL1IL f3353ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3354Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f824IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f825lLi1LL;

        public C0126il(RecyclerView.LL1IL ll1il, RecyclerView.LL1IL ll1il2) {
            this.f3352IL1Iii = ll1il;
            this.f3353ILil = ll1il2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3352IL1Iii + ", newHolder=" + this.f3353ILil + ", fromX=" + this.f3351I1I + ", fromY=" + this.f824IL + ", toX=" + this.f3354Ilil + ", toY=" + this.f825lLi1LL + '}';
        }

        public C0126il(RecyclerView.LL1IL ll1il, RecyclerView.LL1IL ll1il2, int i, int i2, int i3, int i4) {
            this(ll1il, ll1il2);
            this.f3351I1I = i;
            this.f824IL = i2;
            this.f3354Ilil = i3;
            this.f825lLi1LL = i4;
        }
    }
}
