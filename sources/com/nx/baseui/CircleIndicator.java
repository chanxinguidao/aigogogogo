package com.nx.baseui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.xjfz.R;

/* loaded from: classes.dex */
public class CircleIndicator extends LinearLayout {

    /* renamed from: I1I, reason: collision with root package name */
    public Animator f4508I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public Animator f4509ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final ViewPager.InterfaceC0156il f2047ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4510Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f2048IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f2049IiL;
    public int Lil;
    public ViewPager LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f2050Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2051L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Animator f2052iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public DataSetObserver f2053lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Animator f2054lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f2055il;

    public class I1I implements Interpolator {
        public /* synthetic */ I1I(CircleIndicator circleIndicator, IL1Iii iL1Iii) {
            this(circleIndicator);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return Math.abs(1.0f - f);
        }

        public I1I(CircleIndicator circleIndicator) {
        }
    }

    public class IL1Iii extends DataSetObserver {
        public IL1Iii() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            int iIlil;
            super.onChanged();
            ViewPager viewPager = CircleIndicator.this.LlLI1;
            if (viewPager == null || (iIlil = viewPager.getAdapter().Ilil()) == CircleIndicator.this.getChildCount()) {
                return;
            }
            CircleIndicator circleIndicator = CircleIndicator.this;
            if (circleIndicator.Lil < iIlil) {
                circleIndicator.Lil = circleIndicator.LlLI1.getCurrentItem();
            } else {
                circleIndicator.Lil = -1;
            }
            CircleIndicator.this.Ilil();
        }
    }

    public class ILil implements ViewPager.InterfaceC0156il {
        public ILil() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageSelected(int i) {
            View childAt;
            if (CircleIndicator.this.LlLI1.getAdapter() == null || CircleIndicator.this.LlLI1.getAdapter().Ilil() <= 0) {
                return;
            }
            if (CircleIndicator.this.f4509ILil.isRunning()) {
                CircleIndicator.this.f4509ILil.end();
                CircleIndicator.this.f4509ILil.cancel();
            }
            if (CircleIndicator.this.f4508I1I.isRunning()) {
                CircleIndicator.this.f4508I1I.end();
                CircleIndicator.this.f4508I1I.cancel();
            }
            CircleIndicator circleIndicator = CircleIndicator.this;
            int i2 = circleIndicator.Lil;
            if (i2 >= 0 && (childAt = circleIndicator.getChildAt(i2)) != null) {
                childAt.setBackgroundResource(CircleIndicator.this.ILL);
                CircleIndicator.this.f4509ILil.setTarget(childAt);
                CircleIndicator.this.f4509ILil.start();
            }
            View childAt2 = CircleIndicator.this.getChildAt(i);
            if (childAt2 != null) {
                childAt2.setBackgroundResource(CircleIndicator.this.f2049IiL);
                CircleIndicator.this.f4508I1I.setTarget(childAt2);
                CircleIndicator.this.f4508I1I.start();
            }
            CircleIndicator.this.Lil = i;
        }
    }

    public CircleIndicator(Context context) throws Resources.NotFoundException {
        super(context);
        this.f2048IL = R.animator.no_animator;
        this.f4510Ilil = 0;
        this.f2049IiL = R.mipmap.ci_blue_point;
        this.f2051L11I = -1;
        this.f2055il = -1;
        this.ILL = R.mipmap.ci_gray_point;
        this.f2050Ll1 = -1;
        this.f2053lIiI = new IL1Iii();
        this.f2047ILl = new ILil();
        this.Lil = -1;
        m2719IiL(context, null);
    }

    public final Animator I1I(Context context) throws Resources.NotFoundException {
        int i = this.f4510Ilil;
        if (i != 0) {
            return AnimatorInflater.loadAnimator(context, i);
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, this.f2048IL);
        animatorLoadAnimator.setInterpolator(new I1I(this, null));
        return animatorLoadAnimator;
    }

    public final void IL1Iii(int i, int i2, Animator animator) {
        if (animator.isRunning()) {
            animator.end();
            animator.cancel();
        }
        View view = new View(getContext());
        view.setBackgroundResource(i2);
        addView(view, this.f2050Ll1, this.f2051L11I);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i == 0) {
            int i3 = this.f2055il;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        } else {
            int i4 = this.f2055il;
            layoutParams.topMargin = i4;
            layoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(layoutParams);
        animator.setTarget(view);
        animator.start();
    }

    public final void ILil(Context context) throws Resources.NotFoundException {
        int iM2721lLi1LL = this.f2050Ll1;
        if (iM2721lLi1LL < 0) {
            iM2721lLi1LL = m2721lLi1LL(8.0f);
        }
        this.f2050Ll1 = iM2721lLi1LL;
        int iM2721lLi1LL2 = this.f2051L11I;
        if (iM2721lLi1LL2 < 0) {
            iM2721lLi1LL2 = m2721lLi1LL(8.0f);
        }
        this.f2051L11I = iM2721lLi1LL2;
        int iM2721lLi1LL3 = this.f2055il;
        if (iM2721lLi1LL3 < 0) {
            iM2721lLi1LL3 = m2721lLi1LL(8.0f);
        }
        this.f2055il = iM2721lLi1LL3;
        int i = this.f2048IL;
        if (i == 0) {
            i = R.animator.scale_with_alpha;
        }
        this.f2048IL = i;
        this.f4508I1I = m2718IL(context);
        Animator animatorM2718IL = m2718IL(context);
        this.f2052iILLL1 = animatorM2718IL;
        animatorM2718IL.setDuration(0L);
        this.f4509ILil = I1I(context);
        Animator animatorI1I = I1I(context);
        this.f2054lLi1LL = animatorI1I;
        animatorI1I.setDuration(0L);
        int i2 = this.f2049IiL;
        if (i2 == 0) {
            i2 = R.drawable.white_radius;
        }
        this.f2049IiL = i2;
        int i3 = this.ILL;
        if (i3 != 0) {
            i2 = i3;
        }
        this.ILL = i2;
    }

    public void Ilil() {
        removeAllViews();
        int iIlil = this.LlLI1.getAdapter().Ilil();
        if (iIlil > 0) {
            int currentItem = this.LlLI1.getCurrentItem();
            int orientation = getOrientation();
            for (int i = 0; i < iIlil; i++) {
                if (currentItem == i) {
                    IL1Iii(orientation, this.f2049IiL, this.f2052iILLL1);
                } else {
                    IL1Iii(orientation, this.ILL, this.f2054lLi1LL);
                }
            }
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Animator m2718IL(Context context) {
        return AnimatorInflater.loadAnimator(context, this.f2048IL);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2719IiL(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        m2720iILLL1(context, attributeSet);
        ILil(context);
    }

    public DataSetObserver getDataSetObserver() {
        return this.f2053lIiI;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2720iILLL1(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I1I.Ilil.p005IL.IL1Iii.CircleIndicator);
            this.f2050Ll1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            this.f2051L11I = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            this.f2055il = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            this.f2048IL = typedArrayObtainStyledAttributes.getResourceId(0, R.animator.scale_with_alpha);
            this.f4510Ilil = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.white_radius);
            this.f2049IiL = resourceId;
            this.ILL = typedArrayObtainStyledAttributes.getResourceId(3, resourceId);
            setOrientation(typedArrayObtainStyledAttributes.getInt(7, -1) == 1 ? 1 : 0);
            int i = typedArrayObtainStyledAttributes.getInt(4, -1);
            if (i < 0) {
                i = 17;
            }
            setGravity(i);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m2721lLi1LL(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Deprecated
    public void setOnPageChangeListener(ViewPager.InterfaceC0156il interfaceC0156il) {
        ViewPager viewPager = this.LlLI1;
        if (viewPager == null) {
            throw new NullPointerException(I1I.IL1Iii.IL1Iii(new byte[]{86, 7, 11, 18, 11, 86, 65, 70, 3, 91, 11, 93, 21, 48, 12, 87, 18, 73, 84, 1, 0, 64, 69, 21, 21, 21, 0, 70, 51, 80, 80, 17, 53, 83, 2, 92, 71, 70, 3, 91, 23, 74, 65}, I1I.IL1Iii.IL1Iii(new byte[]{5, 85, 6, 87, 1, 95}, I1I.IL1Iii.IL1Iii(new byte[]{84, 5, 84, 86, 0, 5}, "d673dc"))));
        }
        viewPager.m2627iILLl(interfaceC0156il);
        this.LlLI1.I1I(interfaceC0156il);
    }

    public void setViewPager(ViewPager viewPager) {
        this.LlLI1 = viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.Lil = -1;
        Ilil();
        this.LlLI1.m2627iILLl(this.f2047ILl);
        this.LlLI1.I1I(this.f2047ILl);
        this.f2047ILl.onPageSelected(this.LlLI1.getCurrentItem());
    }

    public CircleIndicator(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f2048IL = R.animator.no_animator;
        this.f4510Ilil = 0;
        this.f2049IiL = R.mipmap.ci_blue_point;
        this.f2051L11I = -1;
        this.f2055il = -1;
        this.ILL = R.mipmap.ci_gray_point;
        this.f2050Ll1 = -1;
        this.f2053lIiI = new IL1Iii();
        this.f2047ILl = new ILil();
        this.Lil = -1;
        m2719IiL(context, attributeSet);
    }

    public CircleIndicator(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.f2048IL = R.animator.no_animator;
        this.f4510Ilil = 0;
        this.f2049IiL = R.mipmap.ci_blue_point;
        this.f2051L11I = -1;
        this.f2055il = -1;
        this.ILL = R.mipmap.ci_gray_point;
        this.f2050Ll1 = -1;
        this.f2053lIiI = new IL1Iii();
        this.f2047ILl = new ILil();
        this.Lil = -1;
        m2719IiL(context, attributeSet);
    }
}
