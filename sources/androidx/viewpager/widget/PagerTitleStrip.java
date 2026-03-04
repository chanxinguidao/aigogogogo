package androidx.viewpager.widget;

import ILil.p020IiL.Lil.C0124il;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.lLi1LL
/* loaded from: classes.dex */
public class PagerTitleStrip extends ViewGroup {
    public static final int[] LlLI1 = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final int[] f1893llL1ii = {R.attr.textAllCaps};

    /* renamed from: I1I, reason: collision with root package name */
    public TextView f4318I1I;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public ViewPager f4319ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1894ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public TextView f4320Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public TextView f1895IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1896IiL;
    public int Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final IL1Iii f1897Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1898L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f1899iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public WeakReference<ILil.iIlLiL.IL1Iii.IL1Iii> f1900lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1901lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1902il;

    public class IL1Iii extends DataSetObserver implements ViewPager.InterfaceC0156il, ViewPager.L11I {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4321IL1Iii;

        public IL1Iii() {
        }

        @Override // androidx.viewpager.widget.ViewPager.L11I
        public void onAdapterChanged(ViewPager viewPager, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii2) {
            PagerTitleStrip.this.ILil(iL1Iii, iL1Iii2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.I1I(pagerTitleStrip.f4319ILil.getCurrentItem(), PagerTitleStrip.this.f4319ILil.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f = pagerTitleStrip2.f1899iILLL1;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo2604IL(pagerTitleStrip2.f4319ILil.getCurrentItem(), f, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrollStateChanged(int i) {
            this.f4321IL1Iii = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrolled(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.mo2604IL(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageSelected(int i) {
            if (this.f4321IL1Iii == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.I1I(pagerTitleStrip.f4319ILil.getCurrentItem(), PagerTitleStrip.this.f4319ILil.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f = pagerTitleStrip2.f1899iILLL1;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo2604IL(pagerTitleStrip2.f4319ILil.getCurrentItem(), f, true);
            }
        }
    }

    public static class ILil extends SingleLineTransformationMethod {

        /* renamed from: ILil, reason: collision with root package name */
        public Locale f4323ILil;

        public ILil(Context context) {
            this.f4323ILil = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f4323ILil);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new ILil(textView.getContext()));
    }

    public void I1I(int i, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii) {
        int iIlil = iL1Iii != null ? iL1Iii.Ilil() : 0;
        this.f1902il = true;
        CharSequence charSequenceMo457iILLL1 = null;
        this.f4318I1I.setText((i < 1 || iL1Iii == null) ? null : iL1Iii.mo457iILLL1(i - 1));
        this.f1895IL.setText((iL1Iii == null || i >= iIlil) ? null : iL1Iii.mo457iILLL1(i));
        int i2 = i + 1;
        if (i2 < iIlil && iL1Iii != null) {
            charSequenceMo457iILLL1 = iL1Iii.mo457iILLL1(i2);
        }
        this.f4320Ilil.setText(charSequenceMo457iILLL1);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f4318I1I.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f1895IL.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f4320Ilil.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f1901lLi1LL = i;
        if (!this.ILL) {
            mo2604IL(i, this.f1899iILLL1, false);
        }
        this.f1902il = false;
    }

    public void IL1Iii(int i, float f) {
        this.f4318I1I.setTextSize(i, f);
        this.f1895IL.setTextSize(i, f);
        this.f4320Ilil.setTextSize(i, f);
    }

    public void ILil(ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii2) {
        if (iL1Iii != null) {
            iL1Iii.I11li1(this.f1897Ll1);
            this.f1900lIiI = null;
        }
        if (iL1Iii2 != null) {
            iL1Iii2.m1683lIiI(this.f1897Ll1);
            this.f1900lIiI = new WeakReference<>(iL1Iii2);
        }
        ViewPager viewPager = this.f4319ILil;
        if (viewPager != null) {
            this.f1901lLi1LL = -1;
            this.f1899iILLL1 = -1.0f;
            I1I(viewPager.getCurrentItem(), iL1Iii2);
            requestLayout();
        }
    }

    /* renamed from: I丨L */
    public void mo2604IL(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f1901lLi1LL) {
            I1I(i, this.f4319ILil.getAdapter());
        } else if (!z && f == this.f1899iILLL1) {
            return;
        }
        this.ILL = true;
        int measuredWidth = this.f4318I1I.getMeasuredWidth();
        int measuredWidth2 = this.f1895IL.getMeasuredWidth();
        int measuredWidth3 = this.f4320Ilil.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.f4318I1I.getBaseline();
        int baseline2 = this.f1895IL.getBaseline();
        int baseline3 = this.f4320Ilil.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = iMax - baseline;
        int i12 = iMax - baseline2;
        int i13 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f4318I1I.getMeasuredHeight() + i11, this.f1895IL.getMeasuredHeight() + i12), this.f4320Ilil.getMeasuredHeight() + i13);
        int i14 = this.f1898L11I & 112;
        if (i14 == 16) {
            i2 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else {
            if (i14 != 80) {
                i3 = i11 + paddingTop;
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
                TextView textView = this.f1895IL;
                textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
                int iMin = Math.min(paddingLeft, (i9 - this.f1896IiL) - measuredWidth);
                TextView textView2 = this.f4318I1I;
                textView2.layout(iMin, i3, measuredWidth + iMin, textView2.getMeasuredHeight() + i3);
                int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f1896IiL);
                TextView textView3 = this.f4320Ilil;
                textView3.layout(iMax3, i5, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
                this.f1899iILLL1 = f;
                this.ILL = false;
            }
            i2 = (height - paddingBottom) - iMax2;
        }
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f1895IL;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int iMin2 = Math.min(paddingLeft, (i9 - this.f1896IiL) - measuredWidth);
        TextView textView22 = this.f4318I1I;
        textView22.layout(iMin2, i3, measuredWidth + iMin2, textView22.getMeasuredHeight() + i3);
        int iMax32 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f1896IiL);
        TextView textView32 = this.f4320Ilil;
        textView32.layout(iMax32, i5, iMax32 + measuredWidth3, textView32.getMeasuredHeight() + i5);
        this.f1899iILLL1 = f;
        this.ILL = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f1896IiL;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        ILil.iIlLiL.IL1Iii.IL1Iii adapter = viewPager.getAdapter();
        viewPager.m2605IIiI(this.f1897Ll1);
        viewPager.ILil(this.f1897Ll1);
        this.f4319ILil = viewPager;
        WeakReference<ILil.iIlLiL.IL1Iii.IL1Iii> weakReference = this.f1900lIiI;
        ILil(weakReference != null ? weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f4319ILil;
        if (viewPager != null) {
            ILil(viewPager.getAdapter(), null);
            this.f4319ILil.m2605IIiI(null);
            this.f4319ILil.m2615L1l(this.f1897Ll1);
            this.f4319ILil = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f4319ILil != null) {
            float f = this.f1899iILLL1;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo2604IL(this.f1901lLi1LL, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.f4318I1I.measure(childMeasureSpec2, childMeasureSpec);
        this.f1895IL.measure(childMeasureSpec2, childMeasureSpec);
        this.f4320Ilil.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(getMinHeight(), this.f1895IL.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.f1895IL.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f1902il) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.f1898L11I = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.f1894ILl = i;
        int i2 = (i << 24) | (this.Lil & 16777215);
        this.f4318I1I.setTextColor(i2);
        this.f4320Ilil.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.Lil = i;
        this.f1895IL.setTextColor(i);
        int i2 = (this.f1894ILl << 24) | (this.Lil & 16777215);
        this.f4318I1I.setTextColor(i2);
        this.f4320Ilil.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f1896IiL = i;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f1901lLi1LL = -1;
        this.f1899iILLL1 = -1.0f;
        this.f1897Ll1 = new IL1Iii();
        TextView textView = new TextView(context);
        this.f4318I1I = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f1895IL = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f4320Ilil = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LlLI1);
        boolean z = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            C0124il.m1425llL1ii(this.f4318I1I, resourceId);
            C0124il.m1425llL1ii(this.f1895IL, resourceId);
            C0124il.m1425llL1ii(this.f4320Ilil, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            IL1Iii(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.f4318I1I.setTextColor(color);
            this.f1895IL.setTextColor(color);
            this.f4320Ilil.setTextColor(color);
        }
        this.f1898L11I = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.Lil = this.f1895IL.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f4318I1I.setEllipsize(TextUtils.TruncateAt.END);
        this.f1895IL.setEllipsize(TextUtils.TruncateAt.END);
        this.f4320Ilil.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f1893llL1ii);
            z = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z) {
            setSingleLineAllCaps(this.f4318I1I);
            setSingleLineAllCaps(this.f1895IL);
            setSingleLineAllCaps(this.f4320Ilil);
        } else {
            this.f4318I1I.setSingleLine();
            this.f1895IL.setSingleLine();
            this.f4320Ilil.setSingleLine();
        }
        this.f1896IiL = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
