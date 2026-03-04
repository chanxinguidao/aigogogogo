package androidx.transition;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p036llL1ii.C0134lIII;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class Slide extends Visibility {

    /* renamed from: I丨L, reason: contains not printable characters */
    public IiL f1875IL;

    /* renamed from: Ilil, reason: collision with root package name */
    public static final TimeInterpolator f4289Ilil = new DecelerateInterpolator();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final TimeInterpolator f1873lLi1LL = new AccelerateInterpolator();

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IiL f1872iILLL1 = new IL1Iii();

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final IiL f1869IiL = new ILil();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IiL f1871L11I = new I1I();

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final IiL f1874il = new IL();
    public static final IiL ILL = new lLi1LL();

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static final IiL f1870Ll1 = new iILLL1();

    public static class I1I extends AbstractC0155il {
        public I1I() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float IL1Iii(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    public static class IL1Iii extends L11I {
        public IL1Iii() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float ILil(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    public static class ILil extends L11I {
        public ILil() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float ILil(ViewGroup viewGroup, View view) {
            return iIlLiL.m1330l(viewGroup) == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* renamed from: androidx.transition.Slide$I丨L, reason: invalid class name */
    public static class IL extends L11I {
        public IL() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float ILil(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* renamed from: androidx.transition.Slide$I丨iL, reason: invalid class name */
    public interface IiL {
        float IL1Iii(ViewGroup viewGroup, View view);

        float ILil(ViewGroup viewGroup, View view);
    }

    /* renamed from: androidx.transition.Slide$L丨1丨1丨I, reason: invalid class name */
    public static abstract class L11I implements IiL {
        public L11I() {
        }

        @Override // androidx.transition.Slide.IiL
        public float IL1Iii(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        public /* synthetic */ L11I(IL1Iii iL1Iii) {
            this();
        }
    }

    /* renamed from: androidx.transition.Slide$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends AbstractC0155il {
        public iILLL1() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float IL1Iii(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* renamed from: androidx.transition.Slide$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends L11I {
        public lLi1LL() {
            super(null);
        }

        @Override // androidx.transition.Slide.IiL
        public float ILil(ViewGroup viewGroup, View view) {
            return iIlLiL.m1330l(viewGroup) == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* renamed from: androidx.transition.Slide$丨il, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC0155il implements IiL {
        public AbstractC0155il() {
        }

        @Override // androidx.transition.Slide.IiL
        public float ILil(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        public /* synthetic */ AbstractC0155il(IL1Iii iL1Iii) {
            this();
        }
    }

    public Slide() {
        this.f1875IL = f1870Ll1;
        m2587L11I(80);
    }

    private void captureValues(C1 c1) {
        int[] iArr = new int[2];
        c1.f3582ILil.getLocationOnScreen(iArr);
        c1.f3581IL1Iii.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility
    public Animator I1I(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        if (c12 == null) {
            return null;
        }
        int[] iArr = (int[]) c12.f3581IL1Iii.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return C0134lIII.IL1Iii(view, c12, iArr[0], iArr[1], this.f1875IL.ILil(viewGroup, view), this.f1875IL.IL1Iii(viewGroup, view), translationX, translationY, f4289Ilil, this);
    }

    @Override // androidx.transition.Visibility
    public Animator Ilil(ViewGroup viewGroup, View view, C1 c1, C1 c12) {
        if (c1 == null) {
            return null;
        }
        int[] iArr = (int[]) c1.f3581IL1Iii.get("android:slide:screenPosition");
        return C0134lIII.IL1Iii(view, c1, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f1875IL.ILil(viewGroup, view), this.f1875IL.IL1Iii(viewGroup, view), f1873lLi1LL, this);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m2587L11I(int i) {
        if (i == 3) {
            this.f1875IL = f1872iILLL1;
        } else if (i == 5) {
            this.f1875IL = f1874il;
        } else if (i == 48) {
            this.f1875IL = f1871L11I;
        } else if (i == 80) {
            this.f1875IL = f1870Ll1;
        } else if (i == 8388611) {
            this.f1875IL = f1869IiL;
        } else {
            if (i != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f1875IL = ILL;
        }
        ILil.p036llL1ii.iIlLiL iillil = new ILil.p036llL1ii.iIlLiL();
        iillil.m1767il(i);
        setPropagation(iillil);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(C1 c1) {
        super.captureEndValues(c1);
        captureValues(c1);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(C1 c1) {
        super.captureStartValues(c1);
        captureValues(c1);
    }

    @SuppressLint({"RestrictedApi"})
    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1875IL = f1870Ll1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f935lLi1LL);
        int iM1513iILLL1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        m2587L11I(iM1513iILLL1);
    }
}
