package com.nx.baseui;

import I1I.Ilil.ILil.IiL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class ViewPagerEx extends ViewPager {
    public boolean L1iI1;
    public boolean lL;

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f2064i11i;

    public ViewPagerEx(Context context) {
        super(context);
        this.f2064i11i = 0;
        this.L1iI1 = false;
        this.lL = true;
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public void m2724iI1iI(int i) {
        if (this.L1iI1 && getChildCount() > i) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, this.f2064i11i);
            } else {
                layoutParams.height = this.f2064i11i;
            }
            setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        View viewM460l;
        if (this.L1iI1 && getAdapter() != null && (viewM460l = ((IiL) getAdapter()).m460l(getCurrentItem())) != null) {
            viewM460l.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = viewM460l.getMeasuredHeight();
            this.f2064i11i = measuredHeight;
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, Videoio.CAP_OPENNI_IMAGE_GENERATOR);
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.lL) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setIsNeedSetHeight(boolean z) {
        this.L1iI1 = z;
    }

    public void setScrollble(boolean z) {
        this.lL = z;
    }

    public ViewPagerEx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2064i11i = 0;
        this.L1iI1 = false;
        this.lL = true;
    }
}
