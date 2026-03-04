package com.maning.mndialoglibrary.view;

import I1I.p006IL.IL1Iii.lLi1LL;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class MNHudCircularProgressBar extends View {

    /* renamed from: I1I, reason: collision with root package name */
    public float f4484I1I;
    public Paint ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public float f4485ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public float f4486Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public float f2015IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public long f2016IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Paint f2017Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2018L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f2019iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f2020lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public RectF f2021il;

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MNHudCircularProgressBar.this.f4485ILil = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MNHudCircularProgressBar.this.postInvalidate();
        }
    }

    public MNHudCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4485ILil = 0.0f;
        this.f4484I1I = 0.0f;
        this.f2015IL = 10.0f;
        this.f4486Ilil = 10.0f;
        this.f2020lLi1LL = WebView.NIGHT_MODE_COLOR;
        this.f2019iILLL1 = -7829368;
        this.f2016IiL = 300L;
        this.f2018L11I = -90;
        ILil(context, attributeSet);
    }

    public void I1I(float f, boolean z) {
        this.f4485ILil = f <= 100.0f ? f : 100.0f;
        if (!z) {
            invalidate();
        } else {
            Ilil();
            this.f4484I1I = f;
        }
    }

    public final void ILil(Context context, AttributeSet attributeSet) {
        this.f2021il = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, lLi1LL.MNHudCircularProgressBar, 0, 0);
        try {
            this.f4485ILil = typedArrayObtainStyledAttributes.getFloat(lLi1LL.MNHudCircularProgressBar_mn_progress, this.f4485ILil);
            this.f2015IL = typedArrayObtainStyledAttributes.getDimension(lLi1LL.MNHudCircularProgressBar_mn_progressbar_width, this.f2015IL);
            this.f4486Ilil = typedArrayObtainStyledAttributes.getDimension(lLi1LL.MNHudCircularProgressBar_mn_background_progressbar_width, this.f4486Ilil);
            this.f2020lLi1LL = typedArrayObtainStyledAttributes.getInt(lLi1LL.MNHudCircularProgressBar_mn_progressbar_color, this.f2020lLi1LL);
            this.f2019iILLL1 = typedArrayObtainStyledAttributes.getInt(lLi1LL.MNHudCircularProgressBar_mn_background_progressbar_color, this.f2019iILLL1);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.ILL = paint;
            paint.setColor(this.f2019iILLL1);
            this.ILL.setStyle(Paint.Style.STROKE);
            this.ILL.setStrokeWidth(this.f4486Ilil);
            Paint paint2 = new Paint(1);
            this.f2017Ll1 = paint2;
            paint2.setColor(this.f2020lLi1LL);
            this.f2017Ll1.setStyle(Paint.Style.STROKE);
            this.f2017Ll1.setStrokeWidth(this.f2015IL);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void Ilil() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f4484I1I, this.f4485ILil);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(this.f2016IiL);
        valueAnimatorOfFloat.addUpdateListener(new IL1Iii());
        valueAnimatorOfFloat.start();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2713IL(float f, int i) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", f);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
    }

    public int getBackgroundColor() {
        return this.f2019iILLL1;
    }

    public float getBackgroundProgressBarWidth() {
        return this.f4486Ilil;
    }

    public int getColor() {
        return this.f2020lLi1LL;
    }

    public float getProgress() {
        return this.f4485ILil;
    }

    public float getProgressBarWidth() {
        return this.f2015IL;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawOval(this.f2021il, this.ILL);
        canvas.drawArc(this.f2021il, this.f2018L11I, (this.f4485ILil * 360.0f) / 100.0f, false, this.f2017Ll1);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        setMeasuredDimension(iMin, iMin);
        float f = this.f2015IL;
        float f2 = this.f4486Ilil;
        if (f <= f2) {
            f = f2;
        }
        float f3 = f / 2.0f;
        float f4 = 0.0f + f3;
        float f5 = iMin - f3;
        this.f2021il.set(f4, f4, f5, f5);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f2019iILLL1 = i;
        this.ILL.setColor(i);
        invalidate();
        requestLayout();
    }

    public void setBackgroundProgressBarWidth(float f) {
        this.f4486Ilil = f;
        this.ILL.setStrokeWidth(f);
        requestLayout();
        invalidate();
    }

    public void setColor(int i) {
        this.f2020lLi1LL = i;
        this.f2017Ll1.setColor(i);
        invalidate();
        requestLayout();
    }

    public void setProgress(float f) {
        I1I(f, true);
    }

    public void setProgressBarWidth(float f) {
        this.f2015IL = f;
        this.f2017Ll1.setStrokeWidth(f);
        requestLayout();
        invalidate();
    }

    public void setProgressWithAnimation(float f) {
        m2713IL(f, 1500);
    }
}
