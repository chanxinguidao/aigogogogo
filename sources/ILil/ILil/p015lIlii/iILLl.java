package ILil.ILil.p015lIlii;

import ILil.p020IiL.p021ILl.I11li1;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* compiled from: TooltipCompatHandler.java */
/* renamed from: ILil.ILil.lI丨lii.丨iI丨丨LLl, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLl implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static iILLl ILL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static iILLl f499Ll1;

    /* renamed from: I1I, reason: collision with root package name */
    public final CharSequence f2941I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final View f2942ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f500IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f501IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IIi f502L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f503iILLL1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f505il;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Runnable f2943Ilil = new IL1Iii();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Runnable f504lLi1LL = new ILil();

    /* compiled from: TooltipCompatHandler.java */
    /* renamed from: ILil.ILil.lI丨lii.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            iILLl.this.m1031iILLL1(false);
        }
    }

    /* compiled from: TooltipCompatHandler.java */
    /* renamed from: ILil.ILil.lI丨lii.丨iI丨丨LLl$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.I1I();
        }
    }

    public iILLl(View view, CharSequence charSequence) {
        this.f2942ILil = view;
        this.f2941I1I = charSequence;
        this.f500IL = I11li1.I1I(ViewConfiguration.get(view.getContext()));
        ILil();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void Ilil(iILLl iilll) {
        iILLl iilll2 = ILL;
        if (iilll2 != null) {
            iilll2.IL1Iii();
        }
        ILL = iilll;
        if (iilll != null) {
            iilll.m1029IL();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1028lLi1LL(View view, CharSequence charSequence) {
        iILLl iilll = ILL;
        if (iilll != null && iilll.f2942ILil == view) {
            Ilil(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new iILLl(view, charSequence);
            return;
        }
        iILLl iilll2 = f499Ll1;
        if (iilll2 != null && iilll2.f2942ILil == view) {
            iilll2.I1I();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public void I1I() {
        if (f499Ll1 == this) {
            f499Ll1 = null;
            IIi iIi = this.f502L11I;
            if (iIi != null) {
                iIi.I1I();
                this.f502L11I = null;
                ILil();
                this.f2942ILil.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (ILL == this) {
            Ilil(null);
        }
        this.f2942ILil.removeCallbacks(this.f504lLi1LL);
    }

    public final void IL1Iii() {
        this.f2942ILil.removeCallbacks(this.f2943Ilil);
    }

    public final void ILil() {
        this.f503iILLL1 = Integer.MAX_VALUE;
        this.f501IiL = Integer.MAX_VALUE;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1029IL() {
        this.f2942ILil.postDelayed(this.f2943Ilil, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m1030IiL(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f503iILLL1) <= this.f500IL && Math.abs(y - this.f501IiL) <= this.f500IL) {
            return false;
        }
        this.f503iILLL1 = x;
        this.f501IiL = y;
        return true;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1031iILLL1(boolean z) throws Resources.NotFoundException {
        long j;
        int longPressTimeout;
        long j2;
        if (iIlLiL.m1293L11(this.f2942ILil)) {
            Ilil(null);
            iILLl iilll = f499Ll1;
            if (iilll != null) {
                iilll.I1I();
            }
            f499Ll1 = this;
            this.f505il = z;
            IIi iIi = new IIi(this.f2942ILil.getContext());
            this.f502L11I = iIi;
            iIi.Ilil(this.f2942ILil, this.f503iILLL1, this.f501IiL, this.f505il, this.f2941I1I);
            this.f2942ILil.addOnAttachStateChangeListener(this);
            if (this.f505il) {
                j2 = 2500;
            } else {
                if ((iIlLiL.m1300L1l(this.f2942ILil) & 1) == 1) {
                    j = 3000;
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                } else {
                    j = 15000;
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                }
                j2 = j - longPressTimeout;
            }
            this.f2942ILil.removeCallbacks(this.f504lLi1LL);
            this.f2942ILil.postDelayed(this.f504lLi1LL, j2);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f502L11I != null && this.f505il) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f2942ILil.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                ILil();
                I1I();
            }
        } else if (this.f2942ILil.isEnabled() && this.f502L11I == null && m1030IiL(motionEvent)) {
            Ilil(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f503iILLL1 = view.getWidth() / 2;
        this.f501IiL = view.getHeight() / 2;
        m1031iILLL1(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        I1I();
    }
}
