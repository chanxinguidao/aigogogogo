package ILil.p036llL1ii;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.opencv.videoio.Videoio;

/* compiled from: TransitionUtils.java */
/* renamed from: ILil.ll丨L1ii.丨l丨, reason: invalid class name */
/* loaded from: classes.dex */
public class l {

    /* renamed from: I1I, reason: collision with root package name */
    public static final boolean f3571I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final boolean f3572IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final boolean f3573ILil;

    /* compiled from: TransitionUtils.java */
    /* renamed from: ILil.ll丨L1ii.丨l丨$IL1Iii */
    public static class IL1Iii implements TypeEvaluator<Matrix> {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final float[] f3575IL1Iii = new float[9];

        /* renamed from: ILil, reason: collision with root package name */
        public final float[] f3576ILil = new float[9];

        /* renamed from: I1I, reason: collision with root package name */
        public final Matrix f3574I1I = new Matrix();

        @Override // android.animation.TypeEvaluator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f3575IL1Iii);
            matrix2.getValues(this.f3576ILil);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f3576ILil;
                float f2 = fArr[i];
                float[] fArr2 = this.f3575IL1Iii;
                fArr[i] = fArr2[i] + ((f2 - fArr2[i]) * f);
            }
            this.f3574I1I.setValues(this.f3576ILil);
            return this.f3574I1I;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f3572IL1Iii = i >= 19;
        f3573ILil = i >= 18;
        f3571I1I = i >= 28;
    }

    public static Animator I1I(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }

    public static View IL1Iii(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        IIi.m1757il(view, matrix);
        IIi.ILL(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int iRound = Math.round(rectF.left);
        int iRound2 = Math.round(rectF.top);
        int iRound3 = Math.round(rectF.right);
        int iRound4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmapILil = ILil(view, matrix, rectF, viewGroup);
        if (bitmapILil != null) {
            imageView.setImageBitmap(bitmapILil);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, Videoio.CAP_OPENNI_IMAGE_GENERATOR), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, Videoio.CAP_OPENNI_IMAGE_GENERATOR));
        imageView.layout(iRound, iRound2, iRound3, iRound4);
        return imageView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap ILil(android.view.View r9, android.graphics.Matrix r10, android.graphics.RectF r11, android.view.ViewGroup r12) {
        /*
            boolean r0 = ILil.p036llL1ii.l.f3572IL1Iii
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r9.isAttachedToWindow()
            r0 = r0 ^ 1
            if (r12 != 0) goto Le
            goto L14
        Le:
            boolean r2 = r12.isAttachedToWindow()
            goto L15
        L13:
            r0 = 0
        L14:
            r2 = 0
        L15:
            boolean r3 = ILil.p036llL1ii.l.f3573ILil
            r4 = 0
            if (r3 == 0) goto L31
            if (r0 == 0) goto L31
            if (r2 != 0) goto L1f
            return r4
        L1f:
            android.view.ViewParent r1 = r9.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            int r2 = r1.indexOfChild(r9)
            android.view.ViewGroupOverlay r5 = r12.getOverlay()
            r5.add(r9)
            goto L33
        L31:
            r1 = r4
            r2 = 0
        L33:
            float r5 = r11.width()
            int r5 = java.lang.Math.round(r5)
            float r6 = r11.height()
            int r6 = java.lang.Math.round(r6)
            if (r5 <= 0) goto L99
            if (r6 <= 0) goto L99
            r4 = 1065353216(0x3f800000, float:1.0)
            r7 = 1233125376(0x49800000, float:1048576.0)
            int r8 = r5 * r6
            float r8 = (float) r8
            float r7 = r7 / r8
            float r4 = java.lang.Math.min(r4, r7)
            float r5 = (float) r5
            float r5 = r5 * r4
            int r5 = java.lang.Math.round(r5)
            float r6 = (float) r6
            float r6 = r6 * r4
            int r6 = java.lang.Math.round(r6)
            float r7 = r11.left
            float r7 = -r7
            float r11 = r11.top
            float r11 = -r11
            r10.postTranslate(r7, r11)
            r10.postScale(r4, r4)
            boolean r11 = ILil.p036llL1ii.l.f3571I1I
            if (r11 == 0) goto L88
            android.graphics.Picture r11 = new android.graphics.Picture
            r11.<init>()
            android.graphics.Canvas r4 = r11.beginRecording(r5, r6)
            r4.concat(r10)
            r9.draw(r4)
            r11.endRecording()
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r11)
            goto L99
        L88:
            android.graphics.Bitmap$Config r11 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r5, r6, r11)
            android.graphics.Canvas r11 = new android.graphics.Canvas
            r11.<init>(r4)
            r11.concat(r10)
            r9.draw(r11)
        L99:
            if (r3 == 0) goto La7
            if (r0 == 0) goto La7
            android.view.ViewGroupOverlay r10 = r12.getOverlay()
            r10.remove(r9)
            r1.addView(r9, r2)
        La7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p036llL1ii.l.ILil(android.view.View, android.graphics.Matrix, android.graphics.RectF, android.view.ViewGroup):android.graphics.Bitmap");
    }
}
