package ILil.p020IiL.p021ILl;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* compiled from: OneShotPreDrawListener.java */
/* renamed from: ILil.I丨iL.IL丨丨l.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public final class llL1ii implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: I1I, reason: collision with root package name */
    public ViewTreeObserver f3187I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final View f3188ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Runnable f718IL;

    public llL1ii(View view, Runnable runnable) {
        this.f3188ILil = view;
        this.f3187I1I = view.getViewTreeObserver();
        this.f718IL = runnable;
    }

    public static llL1ii IL1Iii(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        Objects.requireNonNull(runnable, "runnable == null");
        llL1ii lll1ii = new llL1ii(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(lll1ii);
        view.addOnAttachStateChangeListener(lll1ii);
        return lll1ii;
    }

    public void ILil() {
        if (this.f3187I1I.isAlive()) {
            this.f3187I1I.removeOnPreDrawListener(this);
        } else {
            this.f3188ILil.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f3188ILil.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ILil();
        this.f718IL.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3187I1I = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ILil();
    }
}
