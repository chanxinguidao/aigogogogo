package androidx.transition;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import ILil.p036llL1ii.IIi;
import ILil.p036llL1ii.lL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class Fade extends Visibility {

    public class IL1Iii extends lL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ View f4284IL1Iii;

        public IL1Iii(Fade fade, View view) {
            this.f4284IL1Iii = view;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            IIi.m1753IiL(this.f4284IL1Iii, 1.0f);
            IIi.IL1Iii(this.f4284IL1Iii);
            transition.removeListener(this);
        }
    }

    public static class ILil extends AnimatorListenerAdapter {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final View f4285IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4286ILil = false;

        public ILil(View view) {
            this.f4285IL1Iii = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            IIi.m1753IiL(this.f4285IL1Iii, 1.0f);
            if (this.f4286ILil) {
                this.f4285IL1Iii.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (iIlLiL.m1296LIll(this.f4285IL1Iii) && this.f4285IL1Iii.getLayerType() == 0) {
                this.f4286ILil = true;
                this.f4285IL1Iii.setLayerType(2, null);
            }
        }
    }

    public Fade(int i) {
        m2600iILLL1(i);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static float m2585il(C1 c1, float f) {
        Float f2;
        return (c1 == null || (f2 = (Float) c1.f3581IL1Iii.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility
    public Animator I1I(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        float fM2585il = m2585il(c1, 0.0f);
        return m2586L11I(view, fM2585il != 1.0f ? fM2585il : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator Ilil(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        IIi.Ilil(view);
        return m2586L11I(view, m2585il(c1, 1.0f), 0.0f);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Animator m2586L11I(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        IIi.m1753IiL(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, IIi.f3519ILil, f2);
        objectAnimatorOfFloat.addListener(new ILil(view));
        addListener(new IL1Iii(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(C1 c1) {
        super.captureStartValues(c1);
        c1.f3581IL1Iii.put("android:fade:transitionAlpha", Float.valueOf(IIi.I1I(c1.f3582ILil)));
    }

    public Fade() {
    }

    @SuppressLint({"RestrictedApi"})
    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f931IL);
        m2600iILLL1(IiL.m1513iILLL1(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, IL1Iii()));
        typedArrayObtainStyledAttributes.recycle();
    }
}
