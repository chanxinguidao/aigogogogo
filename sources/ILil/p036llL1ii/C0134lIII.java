package ILil.p036llL1ii;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;

/* compiled from: TranslationAnimationCreator.java */
/* renamed from: ILil.ll丨L1ii.lI丨II, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0134lIII {

    /* compiled from: TranslationAnimationCreator.java */
    /* renamed from: ILil.ll丨L1ii.lI丨II$IL1Iii */
    public static class IL1Iii extends AnimatorListenerAdapter implements Transition.IiL {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3549I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final View f3550IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final View f3551ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int[] f3552Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final int f950IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final float f951IiL;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final float f952L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public float f953iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public float f954lLi1LL;

        public IL1Iii(View view, View view2, int i, int i2, float f, float f2) {
            this.f3551ILil = view;
            this.f3550IL1Iii = view2;
            this.f3549I1I = i - Math.round(view.getTranslationX());
            this.f950IL = i2 - Math.round(view.getTranslationY());
            this.f951IiL = f;
            this.f952L11I = f2;
            int i3 = llL1ii.transition_position;
            int[] iArr = (int[]) view2.getTag(i3);
            this.f3552Ilil = iArr;
            if (iArr != null) {
                view2.setTag(i3, null);
            }
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            this.f3551ILil.setTranslationX(this.f951IiL);
            this.f3551ILil.setTranslationY(this.f952L11I);
            transition.removeListener(this);
        }

        @Override // androidx.transition.Transition.IiL
        public void IL1Iii(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        public void ILil(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        public void Ilil(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        /* renamed from: I丨L, reason: contains not printable characters */
        public void mo1772IL(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3552Ilil == null) {
                this.f3552Ilil = new int[2];
            }
            this.f3552Ilil[0] = Math.round(this.f3549I1I + this.f3551ILil.getTranslationX());
            this.f3552Ilil[1] = Math.round(this.f950IL + this.f3551ILil.getTranslationY());
            this.f3550IL1Iii.setTag(llL1ii.transition_position, this.f3552Ilil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f954lLi1LL = this.f3551ILil.getTranslationX();
            this.f953iILLL1 = this.f3551ILil.getTranslationY();
            this.f3551ILil.setTranslationX(this.f951IiL);
            this.f3551ILil.setTranslationY(this.f952L11I);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f3551ILil.setTranslationX(this.f954lLi1LL);
            this.f3551ILil.setTranslationY(this.f953iILLL1);
        }
    }

    public static Animator IL1Iii(View view, C1 c1, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) c1.f3582ILil.getTag(llL1ii.transition_position)) != null) {
            f5 = (r4[0] - i) + translationX;
            f6 = (r4[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        int iRound = i + Math.round(f5 - translationX);
        int iRound2 = i2 + Math.round(f6 - translationY);
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f6, f4));
        IL1Iii iL1Iii = new IL1Iii(view, c1.f3582ILil, iRound, iRound2, translationX, translationY);
        transition.addListener(iL1Iii);
        objectAnimatorOfPropertyValuesHolder.addListener(iL1Iii);
        ILil.p036llL1ii.IL1Iii.IL1Iii(objectAnimatorOfPropertyValuesHolder, iL1Iii);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
