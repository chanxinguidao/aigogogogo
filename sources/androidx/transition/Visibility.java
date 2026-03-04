package androidx.transition;

import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import ILil.p036llL1ii.C0066;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import ILil.p036llL1ii.IIi;
import ILil.p036llL1ii.IL1Iii;
import ILil.p036llL1ii.lL;
import ILil.p036llL1ii.llL1ii;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* renamed from: I1I, reason: collision with root package name */
    public static final String[] f4302I1I = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: ILil, reason: collision with root package name */
    public int f4303ILil;

    public static class I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public int f4304I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f4305IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4306ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public ViewGroup f4307Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1879IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public ViewGroup f1880lLi1LL;
    }

    public class IL1Iii extends lL {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f4308I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f4309IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f4310ILil;

        public IL1Iii(ViewGroup viewGroup, View view, View view2) {
            this.f4309IL1Iii = viewGroup;
            this.f4310ILil = view;
            this.f4308I1I = view2;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            this.f4308I1I.setTag(llL1ii.save_overlay_view, null);
            C0066.ILil(this.f4309IL1Iii).mo1761IL(this.f4310ILil);
            transition.removeListener(this);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void ILil(Transition transition) {
            C0066.ILil(this.f4309IL1Iii).mo1761IL(this.f4310ILil);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void Ilil(Transition transition) {
            if (this.f4310ILil.getParent() == null) {
                C0066.ILil(this.f4309IL1Iii).I1I(this.f4310ILil);
            } else {
                Visibility.this.cancel();
            }
        }
    }

    public static class ILil extends AnimatorListenerAdapter implements Transition.IiL, IL1Iii.InterfaceC0065IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final ViewGroup f4311I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final View f4312IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f4313ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f4314Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final boolean f1882IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1883lLi1LL = false;

        public ILil(View view, int i, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f4312IL1Iii = view;
            this.f4313ILil = i;
            this.f4311I1I = (ViewGroup) view.getParent();
            this.f1882IL = z;
            m2602iILLL1(true);
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            m2603lLi1LL();
            transition.removeListener(this);
        }

        @Override // androidx.transition.Transition.IiL
        public void IL1Iii(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        public void ILil(Transition transition) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            m2602iILLL1(false);
        }

        @Override // androidx.transition.Transition.IiL
        public void Ilil(Transition transition) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            m2602iILLL1(true);
        }

        @Override // androidx.transition.Transition.IiL
        /* renamed from: I丨L */
        public void mo1772IL(Transition transition) {
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m2602iILLL1(boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            ViewGroup viewGroup;
            if (!this.f1882IL || this.f4314Ilil == z || (viewGroup = this.f4311I1I) == null) {
                return;
            }
            this.f4314Ilil = z;
            C0066.m1781IL(viewGroup, z);
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m2603lLi1LL() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!this.f1883lLi1LL) {
                IIi.m1754L11I(this.f4312IL1Iii, this.f4313ILil);
                ViewGroup viewGroup = this.f4311I1I;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m2602iILLL1(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1883lLi1LL = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            m2603lLi1LL();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, ILil.p036llL1ii.IL1Iii.InterfaceC0065IL1Iii
        public void onAnimationPause(Animator animator) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
            if (this.f1883lLi1LL) {
                return;
            }
            IIi.m1754L11I(this.f4312IL1Iii, this.f4313ILil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, ILil.p036llL1ii.IL1Iii.InterfaceC0065IL1Iii
        public void onAnimationResume(Animator animator) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
            if (this.f1883lLi1LL) {
                return;
            }
            IIi.m1754L11I(this.f4312IL1Iii, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public Visibility() {
        this.f4303ILil = 3;
    }

    public Animator I1I(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        return null;
    }

    public int IL1Iii() {
        return this.f4303ILil;
    }

    public final I1I ILil(C1 c1, C1 c12) {
        I1I i1i = new I1I();
        i1i.f4305IL1Iii = false;
        i1i.f4306ILil = false;
        if (c1 == null || !c1.f3581IL1Iii.containsKey("android:visibility:visibility")) {
            i1i.f4304I1I = -1;
            i1i.f4307Ilil = null;
        } else {
            i1i.f4304I1I = ((Integer) c1.f3581IL1Iii.get("android:visibility:visibility")).intValue();
            i1i.f4307Ilil = (ViewGroup) c1.f3581IL1Iii.get("android:visibility:parent");
        }
        if (c12 == null || !c12.f3581IL1Iii.containsKey("android:visibility:visibility")) {
            i1i.f1879IL = -1;
            i1i.f1880lLi1LL = null;
        } else {
            i1i.f1879IL = ((Integer) c12.f3581IL1Iii.get("android:visibility:visibility")).intValue();
            i1i.f1880lLi1LL = (ViewGroup) c12.f3581IL1Iii.get("android:visibility:parent");
        }
        if (c1 != null && c12 != null) {
            int i = i1i.f4304I1I;
            int i2 = i1i.f1879IL;
            if (i == i2 && i1i.f4307Ilil == i1i.f1880lLi1LL) {
                return i1i;
            }
            if (i != i2) {
                if (i == 0) {
                    i1i.f4306ILil = false;
                    i1i.f4305IL1Iii = true;
                } else if (i2 == 0) {
                    i1i.f4306ILil = true;
                    i1i.f4305IL1Iii = true;
                }
            } else if (i1i.f1880lLi1LL == null) {
                i1i.f4306ILil = false;
                i1i.f4305IL1Iii = true;
            } else if (i1i.f4307Ilil == null) {
                i1i.f4306ILil = true;
                i1i.f4305IL1Iii = true;
            }
        } else if (c1 == null && i1i.f1879IL == 0) {
            i1i.f4306ILil = true;
            i1i.f4305IL1Iii = true;
        } else if (c12 == null && i1i.f4304I1I == 0) {
            i1i.f4306ILil = false;
            i1i.f4305IL1Iii = true;
        }
        return i1i;
    }

    public Animator Ilil(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        return null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Animator m2599IL(ViewGroup viewGroup, C1 c1, int i, C1 c12, int i2) {
        if ((this.f4303ILil & 1) != 1 || c12 == null) {
            return null;
        }
        if (c1 == null) {
            View view = (View) c12.f3582ILil.getParent();
            if (ILil(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).f4305IL1Iii) {
                return null;
            }
        }
        return I1I(viewGroup, c12.f3582ILil, c1, c12);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(C1 c1) {
        captureValues(c1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(C1 c1) {
        captureValues(c1);
    }

    public final void captureValues(C1 c1) {
        c1.f3581IL1Iii.put("android:visibility:visibility", Integer.valueOf(c1.f3582ILil.getVisibility()));
        c1.f3581IL1Iii.put("android:visibility:parent", c1.f3582ILil.getParent());
        int[] iArr = new int[2];
        c1.f3582ILil.getLocationOnScreen(iArr);
        c1.f3581IL1Iii.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, C1 c1, C1 c12) {
        I1I i1iILil = ILil(c1, c12);
        if (!i1iILil.f4305IL1Iii) {
            return null;
        }
        if (i1iILil.f4307Ilil == null && i1iILil.f1880lLi1LL == null) {
            return null;
        }
        return i1iILil.f4306ILil ? m2599IL(viewGroup, c1, i1iILil.f4304I1I, c12, i1iILil.f1879IL) : m2601lLi1LL(viewGroup, c1, i1iILil.f4304I1I, c12, i1iILil.f1879IL);
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return f4302I1I;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2600iILLL1(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f4303ILil = i;
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(C1 c1, C1 c12) {
        if (c1 == null && c12 == null) {
            return false;
        }
        if (c1 != null && c12 != null && c12.f3581IL1Iii.containsKey("android:visibility:visibility") != c1.f3581IL1Iii.containsKey("android:visibility:visibility")) {
            return false;
        }
        I1I i1iILil = ILil(c1, c12);
        if (i1iILil.f4305IL1Iii) {
            return i1iILil.f4304I1I == 0 || i1iILil.f1879IL == 0;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f A[PHI: r8
  0x008f: PHI (r8v3 android.view.View) = 
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v2 android.view.View)
  (r8v6 android.view.View)
 binds: [B:26:0x0048, B:31:0x0057, B:36:0x007c, B:38:0x007f, B:40:0x0085, B:42:0x0089, B:34:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator m2601lLi1LL(android.view.ViewGroup r18, ILil.p036llL1ii.C1 r19, int r20, ILil.p036llL1ii.C1 r21, int r22) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.m2601lLi1LL(android.view.ViewGroup, ILil.ll丨L1ii.丨丨丨1丨, int, ILil.ll丨L1ii.丨丨丨1丨, int):android.animation.Animator");
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4303ILil = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f3505I1I);
        int iM1513iILLL1 = IiL.m1513iILLL1(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iM1513iILLL1 != 0) {
            m2600iILLL1(iM1513iILLL1);
        }
    }
}
