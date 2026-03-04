package ILil.p020IiL.p021ILl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* compiled from: ViewPropertyAnimatorCompat.java */
/* loaded from: classes.dex */
public final class llliI {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public WeakReference<View> f3179IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Runnable f3180ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public Runnable f3178I1I = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f717IL = -1;

    /* compiled from: ViewPropertyAnimatorCompat.java */
    public static class I1I implements l {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public llliI f3181IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f3182ILil;

        public I1I(llliI lllii) {
            this.f3181IL1Iii = lllii;
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void I1I(View view) {
            this.f3182ILil = false;
            if (this.f3181IL1Iii.f717IL > -1) {
                view.setLayerType(2, null);
            }
            llliI lllii = this.f3181IL1Iii;
            Runnable runnable = lllii.f3180ILil;
            if (runnable != null) {
                lllii.f3180ILil = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            l lVar = tag instanceof l ? (l) tag : null;
            if (lVar != null) {
                lVar.I1I(view);
            }
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void IL1Iii(View view) {
            Object tag = view.getTag(2113929216);
            l lVar = tag instanceof l ? (l) tag : null;
            if (lVar != null) {
                lVar.IL1Iii(view);
            }
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            int i = this.f3181IL1Iii.f717IL;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f3181IL1Iii.f717IL = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f3182ILil) {
                llliI lllii = this.f3181IL1Iii;
                Runnable runnable = lllii.f3178I1I;
                if (runnable != null) {
                    lllii.f3178I1I = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                l lVar = tag instanceof l ? (l) tag : null;
                if (lVar != null) {
                    lVar.ILil(view);
                }
                this.f3182ILil = true;
            }
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    public class IL1Iii extends AnimatorListenerAdapter {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ l f3183IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3184ILil;

        public IL1Iii(llliI lllii, l lVar, View view) {
            this.f3183IL1Iii = lVar;
            this.f3184ILil = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3183IL1Iii.IL1Iii(this.f3184ILil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3183IL1Iii.ILil(this.f3184ILil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3183IL1Iii.I1I(this.f3184ILil);
        }
    }

    /* compiled from: ViewPropertyAnimatorCompat.java */
    public class ILil implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ LlLLL f3185IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3186ILil;

        public ILil(llliI lllii, LlLLL llLLL, View view) {
            this.f3185IL1Iii = llLLL;
            this.f3186ILil = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f3185IL1Iii.IL1Iii(this.f3186ILil);
        }
    }

    public llliI(View view) {
        this.f3179IL1Iii = new WeakReference<>(view);
    }

    public long I1I() {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public llliI IL1Iii(float f) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public llliI ILL(float f) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }

    public void ILil() {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public llliI Ilil(Interpolator interpolator) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public llliI m1355IL(long j) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public llliI m1356IiL(long j) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public llliI m1357L11I(LlLLL llLLL) {
        View view = this.f3179IL1Iii.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(llLLL != null ? new ILil(this, llLLL, view) : null);
        }
        return this;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1358iILLL1(View view, l lVar) {
        if (lVar != null) {
            view.animate().setListener(new IL1Iii(this, lVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public llliI m1359lLi1LL(l lVar) {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                m1358iILLL1(view, lVar);
            } else {
                view.setTag(2113929216, lVar);
                m1358iILLL1(view, new I1I(this));
            }
        }
        return this;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1360il() {
        View view = this.f3179IL1Iii.get();
        if (view != null) {
            view.animate().start();
        }
    }
}
