package androidx.transition;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import ILil.p036llL1ii.IIi;
import ILil.p036llL1ii.ILL;
import ILil.p036llL1ii.LlLI1;
import ILil.p036llL1ii.lIiI;
import ILil.p036llL1ii.lL;
import ILil.p036llL1ii.llL1ii;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ChangeTransform extends Transition {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final boolean f1854IiL;

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4267I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f4268ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Matrix f1857IL;

    /* renamed from: Ilil, reason: collision with root package name */
    public static final String[] f4266Ilil = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Property<lLi1LL, float[]> f1856lLi1LL = new IL1Iii(float[].class, "nonTranslations");

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Property<lLi1LL, PointF> f1855iILLL1 = new ILil(PointF.class, "translations");

    public class I1I extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f4269I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f4270IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public Matrix f4271ILil = new Matrix();

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ View f4272Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ Matrix f1858IL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ lLi1LL f1860iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f1861lLi1LL;

        public I1I(boolean z, Matrix matrix, View view, iILLL1 iilll1, lLi1LL lli1ll) {
            this.f4269I1I = z;
            this.f1858IL = matrix;
            this.f4272Ilil = view;
            this.f1861lLi1LL = iilll1;
            this.f1860iILLL1 = lli1ll;
        }

        public final void IL1Iii(Matrix matrix) {
            this.f4271ILil.set(matrix);
            this.f4272Ilil.setTag(llL1ii.transition_transform, this.f4271ILil);
            this.f1861lLi1LL.IL1Iii(this.f4272Ilil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4270IL1Iii = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f4270IL1Iii) {
                if (this.f4269I1I && ChangeTransform.this.f4268ILil) {
                    IL1Iii(this.f1858IL);
                } else {
                    this.f4272Ilil.setTag(llL1ii.transition_transform, null);
                    this.f4272Ilil.setTag(llL1ii.parent_matrix, null);
                }
            }
            IIi.m1756lLi1LL(this.f4272Ilil, null);
            this.f1861lLi1LL.IL1Iii(this.f4272Ilil);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            IL1Iii(this.f1860iILLL1.IL1Iii());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.m2580IL(this.f4272Ilil);
        }
    }

    public static class IL1Iii extends Property<lLi1LL, float[]> {
        public IL1Iii(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public float[] get(lLi1LL lli1ll) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void set(lLi1LL lli1ll, float[] fArr) {
            lli1ll.m2582IL(fArr);
        }
    }

    public static class ILil extends Property<lLi1LL, PointF> {
        public ILil(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public PointF get(lLi1LL lli1ll) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void set(lLi1LL lli1ll, PointF pointF) {
            lli1ll.I1I(pointF);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$I丨L, reason: invalid class name */
    public static class IL extends lL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public View f4273IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public ILil.p036llL1ii.iILLL1 f4274ILil;

        public IL(View view, ILil.p036llL1ii.iILLL1 iilll1) {
            this.f4273IL1Iii = view;
            this.f4274ILil = iilll1;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            transition.removeListener(this);
            ILL.ILil(this.f4273IL1Iii);
            this.f4273IL1Iii.setTag(llL1ii.transition_transform, null);
            this.f4273IL1Iii.setTag(llL1ii.parent_matrix, null);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void ILil(Transition transition) {
            this.f4274ILil.setVisibility(4);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void Ilil(Transition transition) {
            this.f4274ILil.setVisibility(0);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* renamed from: I1I, reason: collision with root package name */
        public final float f4275I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final float f4276IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final float f4277ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final float f4278Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final float f1862IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final float f1863IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final float f1864iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final float f1865lLi1LL;

        public iILLL1(View view) {
            this.f4276IL1Iii = view.getTranslationX();
            this.f4277ILil = view.getTranslationY();
            this.f4275I1I = iIlLiL.m1313l1IIi1(view);
            this.f1862IL = view.getScaleX();
            this.f4278Ilil = view.getScaleY();
            this.f1865lLi1LL = view.getRotationX();
            this.f1864iILLL1 = view.getRotationY();
            this.f1863IiL = view.getRotation();
        }

        public void IL1Iii(View view) {
            ChangeTransform.m2581lLi1LL(view, this.f4276IL1Iii, this.f4277ILil, this.f4275I1I, this.f1862IL, this.f4278Ilil, this.f1865lLi1LL, this.f1864iILLL1, this.f1863IiL);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof iILLL1)) {
                return false;
            }
            iILLL1 iilll1 = (iILLL1) obj;
            return iilll1.f4276IL1Iii == this.f4276IL1Iii && iilll1.f4277ILil == this.f4277ILil && iilll1.f4275I1I == this.f4275I1I && iilll1.f1862IL == this.f1862IL && iilll1.f4278Ilil == this.f4278Ilil && iilll1.f1865lLi1LL == this.f1865lLi1LL && iilll1.f1864iILLL1 == this.f1864iILLL1 && iilll1.f1863IiL == this.f1863IiL;
        }

        public int hashCode() {
            float f = this.f4276IL1Iii;
            int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
            float f2 = this.f4277ILil;
            int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f4275I1I;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
            float f4 = this.f1862IL;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f4278Ilil;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
            float f6 = this.f1865lLi1LL;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
            float f7 = this.f1864iILLL1;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
            float f8 = this.f1863IiL;
            return iFloatToIntBits7 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }
    }

    /* renamed from: androidx.transition.ChangeTransform$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* renamed from: I1I, reason: collision with root package name */
        public final float[] f4279I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Matrix f4280IL1Iii = new Matrix();

        /* renamed from: ILil, reason: collision with root package name */
        public final View f4281ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public float f4282Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public float f1866IL;

        public lLi1LL(View view, float[] fArr) {
            this.f4281ILil = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f4279I1I = fArr2;
            this.f1866IL = fArr2[2];
            this.f4282Ilil = fArr2[5];
            ILil();
        }

        public void I1I(PointF pointF) {
            this.f1866IL = pointF.x;
            this.f4282Ilil = pointF.y;
            ILil();
        }

        public Matrix IL1Iii() {
            return this.f4280IL1Iii;
        }

        public final void ILil() {
            float[] fArr = this.f4279I1I;
            fArr[2] = this.f1866IL;
            fArr[5] = this.f4282Ilil;
            this.f4280IL1Iii.setValues(fArr);
            IIi.m1756lLi1LL(this.f4281ILil, this.f4280IL1Iii);
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2582IL(float[] fArr) {
            System.arraycopy(fArr, 0, this.f4279I1I, 0, fArr.length);
            ILil();
        }
    }

    static {
        f1854IiL = Build.VERSION.SDK_INT >= 21;
    }

    public ChangeTransform() {
        this.f4268ILil = true;
        this.f4267I1I = true;
        this.f1857IL = new Matrix();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m2580IL(View view) {
        m2581lLi1LL(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2581lLi1LL(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        iIlLiL.m13241iIl(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean I1I(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            r3 = this;
            boolean r0 = r3.isValidTarget(r4)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r3.isValidTarget(r5)
            if (r0 != 0) goto Lf
            goto L1a
        Lf:
            ILil.ll丨L1ii.丨丨丨1丨 r4 = r3.getMatchedTransitionValues(r4, r1)
            if (r4 == 0) goto L1f
            android.view.View r4 = r4.f3582ILil
            if (r5 != r4) goto L1d
            goto L1e
        L1a:
            if (r4 != r5) goto L1d
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r2 = r1
        L1f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeTransform.I1I(android.view.ViewGroup, android.view.ViewGroup):boolean");
    }

    public final void IL1Iii(ViewGroup viewGroup, C1 c1, C1 c12) {
        View view = c12.f3582ILil;
        Matrix matrix = new Matrix((Matrix) c12.f3581IL1Iii.get("android:changeTransform:parentMatrix"));
        IIi.ILL(viewGroup, matrix);
        ILil.p036llL1ii.iILLL1 iilll1IL1Iii = ILL.IL1Iii(view, viewGroup, matrix);
        if (iilll1IL1Iii == null) {
            return;
        }
        iilll1IL1Iii.IL1Iii((ViewGroup) c1.f3581IL1Iii.get("android:changeTransform:parent"), c1.f3582ILil);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.mParent;
            if (transition2 == null) {
                break;
            } else {
                transition = transition2;
            }
        }
        transition.addListener(new IL(view, iilll1IL1Iii));
        if (f1854IiL) {
            View view2 = c1.f3582ILil;
            if (view2 != c12.f3582ILil) {
                IIi.m1753IiL(view2, 0.0f);
            }
            IIi.m1753IiL(view, 1.0f);
        }
    }

    public final ObjectAnimator ILil(C1 c1, C1 c12, boolean z) {
        Matrix matrix = (Matrix) c1.f3581IL1Iii.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) c12.f3581IL1Iii.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = lIiI.f3548IL1Iii;
        }
        if (matrix2 == null) {
            matrix2 = lIiI.f3548IL1Iii;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        iILLL1 iilll1 = (iILLL1) c12.f3581IL1Iii.get("android:changeTransform:transforms");
        View view = c12.f3582ILil;
        m2580IL(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        lLi1LL lli1ll = new lLi1LL(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(lli1ll, PropertyValuesHolder.ofObject(f1856lLi1LL, new ILil.p036llL1ii.IL(new float[9]), fArr, fArr2), LlLI1.IL1Iii(f1855iILLL1, getPathMotion().IL1Iii(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        I1I i1i = new I1I(z, matrix3, view, iilll1, lli1ll);
        objectAnimatorOfPropertyValuesHolder.addListener(i1i);
        ILil.p036llL1ii.IL1Iii.IL1Iii(objectAnimatorOfPropertyValuesHolder, i1i);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public final void Ilil(C1 c1, C1 c12) {
        Matrix matrix = (Matrix) c12.f3581IL1Iii.get("android:changeTransform:parentMatrix");
        c12.f3582ILil.setTag(llL1ii.parent_matrix, matrix);
        Matrix matrix2 = this.f1857IL;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) c1.f3581IL1Iii.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            c1.f3581IL1Iii.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) c1.f3581IL1Iii.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(C1 c1) {
        captureValues(c1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(C1 c1) {
        captureValues(c1);
        if (f1854IiL) {
            return;
        }
        ((ViewGroup) c1.f3582ILil.getParent()).startViewTransition(c1.f3582ILil);
    }

    public final void captureValues(C1 c1) {
        View view = c1.f3582ILil;
        if (view.getVisibility() == 8) {
            return;
        }
        c1.f3581IL1Iii.put("android:changeTransform:parent", view.getParent());
        c1.f3581IL1Iii.put("android:changeTransform:transforms", new iILLL1(view));
        Matrix matrix = view.getMatrix();
        c1.f3581IL1Iii.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.f4267I1I) {
            Matrix matrix2 = new Matrix();
            IIi.m1757il((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            c1.f3581IL1Iii.put("android:changeTransform:parentMatrix", matrix2);
            c1.f3581IL1Iii.put("android:changeTransform:intermediateMatrix", view.getTag(llL1ii.transition_transform));
            c1.f3581IL1Iii.put("android:changeTransform:intermediateParentMatrix", view.getTag(llL1ii.parent_matrix));
        }
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, C1 c1, C1 c12) {
        if (c1 == null || c12 == null || !c1.f3581IL1Iii.containsKey("android:changeTransform:parent") || !c12.f3581IL1Iii.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) c1.f3581IL1Iii.get("android:changeTransform:parent");
        boolean z = this.f4267I1I && !I1I(viewGroup2, (ViewGroup) c12.f3581IL1Iii.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) c1.f3581IL1Iii.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            c1.f3581IL1Iii.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) c1.f3581IL1Iii.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            c1.f3581IL1Iii.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z) {
            Ilil(c1, c12);
        }
        ObjectAnimator objectAnimatorILil = ILil(c1, c12, z);
        if (z && objectAnimatorILil != null && this.f4268ILil) {
            IL1Iii(viewGroup, c1, c12);
        } else if (!f1854IiL) {
            viewGroup2.endViewTransition(c1.f3582ILil);
        }
        return objectAnimatorILil;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return f4266Ilil;
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4268ILil = true;
        this.f4267I1I = true;
        this.f1857IL = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f3508Ilil);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f4268ILil = IiL.IL1Iii(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.f4267I1I = IiL.IL1Iii(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
