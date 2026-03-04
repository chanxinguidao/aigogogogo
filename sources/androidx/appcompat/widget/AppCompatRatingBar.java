package androidx.appcompat.widget;

import ILil.ILil.IL1Iii;
import ILil.ILil.p015lIlii.C0113il;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {

    /* renamed from: ILil, reason: collision with root package name */
    public final C0113il f3962ILil;

    public AppCompatRatingBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmapILil = this.f3962ILil.ILil();
        if (bitmapILil != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapILil.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, IL1Iii.ratingBarStyle);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C0113il c0113il = new C0113il(this);
        this.f3962ILil = c0113il;
        c0113il.I1I(attributeSet, i);
    }
}
