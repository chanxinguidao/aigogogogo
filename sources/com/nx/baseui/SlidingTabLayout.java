package com.nx.baseui;

import I1I.Ilil.ILil.IiL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.xjfz.R;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4520I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public SparseArray<String> f4521ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4522Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final I1I.Ilil.ILil.ILil f2059IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ViewPager f2060IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ViewPager.InterfaceC0156il f2061L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f2062iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f2063lLi1LL;

    public class I1I implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            for (int i = 0; i < SlidingTabLayout.this.f2059IL.getChildCount(); i++) {
                if (view == SlidingTabLayout.this.f2059IL.getChildAt(i)) {
                    SlidingTabLayout.this.f2060IiL.setCurrentItem(i);
                    return;
                }
            }
        }

        public I1I() {
        }
    }

    public class ILil implements ViewPager.InterfaceC0156il {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4524IL1Iii;

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrollStateChanged(int i) {
            this.f4524IL1Iii = i;
            ViewPager.InterfaceC0156il interfaceC0156il = SlidingTabLayout.this.f2061L11I;
            if (interfaceC0156il != null) {
                interfaceC0156il.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageScrolled(int i, float f, int i2) {
            int childCount = SlidingTabLayout.this.f2059IL.getChildCount();
            if (childCount == 0 || i < 0 || i >= childCount) {
                return;
            }
            SlidingTabLayout.this.f2059IL.ILil(i, f);
            SlidingTabLayout.this.m2723IL(i, SlidingTabLayout.this.f2059IL.getChildAt(i) != null ? (int) (r0.getWidth() * f) : 0);
            ViewPager.InterfaceC0156il interfaceC0156il = SlidingTabLayout.this.f2061L11I;
            if (interfaceC0156il != null) {
                interfaceC0156il.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC0156il
        public void onPageSelected(int i) {
            if (this.f4524IL1Iii == 0) {
                SlidingTabLayout.this.f2059IL.ILil(i, 0.0f);
                SlidingTabLayout.this.m2723IL(i, 0);
            }
            int i2 = 0;
            while (i2 < SlidingTabLayout.this.f2059IL.getChildCount()) {
                SlidingTabLayout.this.f2059IL.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            ViewPager.InterfaceC0156il interfaceC0156il = SlidingTabLayout.this.f2061L11I;
            if (interfaceC0156il != null) {
                interfaceC0156il.onPageSelected(i);
            }
        }

        public ILil() {
        }
    }

    /* renamed from: com.nx.baseui.SlidingTabLayout$I丨L, reason: invalid class name */
    public interface IL {
        int IL1Iii(int i);
    }

    public SlidingTabLayout(Context context) {
        this(context, null);
    }

    public final void I1I() {
        View viewILil;
        TextView textView;
        ILil.iIlLiL.IL1Iii.IL1Iii adapter = this.f2060IiL.getAdapter();
        I1I i1i = new I1I();
        for (int i = 0; i < adapter.Ilil(); i++) {
            if (this.f4522Ilil != 0) {
                viewILil = LayoutInflater.from(getContext()).inflate(this.f4522Ilil, (ViewGroup) this.f2059IL, false);
                textView = (TextView) viewILil.findViewById(this.f2063lLi1LL);
            } else {
                viewILil = null;
                textView = null;
            }
            if (viewILil == null) {
                viewILil = ILil(getContext());
            }
            if (textView == null && TextView.class.isInstance(viewILil)) {
                textView = (TextView) viewILil;
            }
            if (this.f4520I1I) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewILil.getLayoutParams();
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            }
            textView.setTextColor(getResources().getColorStateList(R.color.selector_tab));
            textView.setTextSize(2, 14.0f);
            textView.setText(adapter.mo457iILLL1(i));
            textView.setAllCaps(false);
            viewILil.setOnClickListener(i1i);
            String str = this.f4521ILil.get(i, null);
            if (str != null) {
                viewILil.setContentDescription(str);
            }
            this.f2059IL.addView(viewILil);
            if (i == this.f2060IiL.getCurrentItem()) {
                viewILil.setSelected(true);
            }
        }
    }

    public void IL1Iii(LinearLayout linearLayout, String str) throws Resources.NotFoundException {
        IiL iiL = (IiL) this.f2060IiL.getAdapter();
        iiL.m459lL(linearLayout, str);
        this.f2060IiL.setAdapter(iiL);
        setViewPager(this.f2060IiL);
    }

    public TextView ILil(Context context) {
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(2, 12.0f);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        textView.setBackgroundResource(typedValue.resourceId);
        textView.setAllCaps(true);
        int i = (int) (getResources().getDisplayMetrics().density * 4.0f);
        textView.setPadding(i, i, i, i);
        textView.setSingleLine(true);
        return textView;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2723IL(int i, int i2) {
        View childAt;
        int childCount = this.f2059IL.getChildCount();
        if (childCount == 0 || i < 0 || i >= childCount || (childAt = this.f2059IL.getChildAt(i)) == null) {
            return;
        }
        int left = childAt.getLeft() + i2;
        if (i > 0 || i2 > 0) {
            left -= this.f2062iILLL1;
        }
        scrollTo(left, 0);
    }

    public ViewPager getViewPager() {
        return this.f2060IiL;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewPager viewPager = this.f2060IiL;
        if (viewPager != null) {
            m2723IL(viewPager.getCurrentItem(), 0);
        }
    }

    public void setCustomTabColorizer(IL il) {
        this.f2059IL.m455IL(il);
    }

    public void setDistributeEvenly(boolean z) {
        this.f4520I1I = z;
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC0156il interfaceC0156il) {
        this.f2061L11I = interfaceC0156il;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f2059IL.Ilil(iArr);
    }

    public void setViewPager(ViewPager viewPager) {
        this.f2059IL.removeAllViews();
        this.f2060IiL = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(new ILil());
            I1I();
        }
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4521ILil = new SparseArray<>();
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.f2062iILLL1 = (int) (getResources().getDisplayMetrics().density * 24.0f);
        I1I.Ilil.ILil.ILil iLil = new I1I.Ilil.ILil.ILil(context);
        this.f2059IL = iLil;
        addView(iLil, -1, -2);
    }
}
