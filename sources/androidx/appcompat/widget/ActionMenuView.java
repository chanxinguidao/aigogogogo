package androidx.appcompat.widget;

import ILil.ILil.p015lIlii.C0111ill;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.ILil.p016llL1ii.ILL.Lil;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.LinearLayoutCompat;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements IiL.ILil, Lil {

    /* renamed from: I1I, reason: collision with root package name */
    public Context f3935I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public IiL f3936ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f3937Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1469IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public IiL.IL1Iii f1470IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f1471Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1472L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii f1473iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public IL f1474lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ActionMenuPresenter f1475lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f1476il;

    public class I1I implements IiL.IL1Iii {
        public I1I() {
        }

        @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
        public boolean onMenuItemSelected(IiL iiL, MenuItem menuItem) {
            IL il = ActionMenuView.this.f1474lIiI;
            return il != null && il.onMenuItemClick(menuItem);
        }

        @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
        public void onMenuModeChange(IiL iiL) {
            IiL.IL1Iii iL1Iii = ActionMenuView.this.f1470IiL;
            if (iL1Iii != null) {
                iL1Iii.onMenuModeChange(iiL);
            }
        }
    }

    public interface IL1Iii {
        boolean IL1Iii();

        boolean ILil();
    }

    public static class ILil implements InterfaceC0115ILl.IL1Iii {
        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public boolean IL1Iii(IiL iiL) {
            return false;
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public void onCloseMenu(IiL iiL, boolean z) {
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$I丨L, reason: invalid class name */
    public interface IL {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        /* renamed from: I1I, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f3939I1I;

        /* renamed from: Ilil, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f3940Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public int f1477IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean f1478IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public boolean f1479iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        @ViewDebug.ExportedProperty
        public boolean f1480lLi1LL;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f3939I1I = layoutParams.f3939I1I;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f3939I1I = false;
        }
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m2281ILl(View view, int i, int i2, int i3, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = actionMenuItemView != null && actionMenuItemView.I1I();
        int i5 = 2;
        if (i2 <= 0 || (z && i2 < 2)) {
            i5 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), iMakeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i6 = measuredWidth / i;
            if (measuredWidth % i != 0) {
                i6++;
            }
            if (!z || i6 >= 2) {
                i5 = i6;
            }
        }
        layoutParams.f1480lLi1LL = !layoutParams.f3939I1I && z;
        layoutParams.f1477IL = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, Videoio.CAP_OPENNI_IMAGE_GENERATOR), iMakeMeasureSpec);
        return i5;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.ILil
    public boolean IL1Iii(C0116il c0116il) {
        return this.f3936ILil.performItemAction(c0116il, 0);
    }

    public boolean ILL() {
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        return actionMenuPresenter != null && actionMenuPresenter.m2278lL();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f3984ILil = 16;
        return layoutParams;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2282IL() {
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m2277llL1ii();
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public LayoutParams m2283IiL() {
        LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.f3939I1I = true;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    public final void Lil(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int i7 = size - paddingLeft;
        int i8 = this.ILL;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = i8 + (i10 / i9);
        int childCount = getChildCount();
        int iMax = 0;
        int i12 = 0;
        boolean z4 = false;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        long j = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            int i15 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i16 = i13 + 1;
                if (z5) {
                    int i17 = this.f1471Ll1;
                    i6 = i16;
                    r14 = 0;
                    childAt.setPadding(i17, 0, i17, 0);
                } else {
                    i6 = i16;
                    r14 = 0;
                }
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.f1478IiL = r14;
                layoutParams.f3940Ilil = r14;
                layoutParams.f1477IL = r14;
                layoutParams.f1480lLi1LL = r14;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = r14;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = r14;
                layoutParams.f1479iILLL1 = z5 && ((ActionMenuItemView) childAt).I1I();
                int iM2281ILl = m2281ILl(childAt, i11, layoutParams.f3939I1I ? 1 : i9, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM2281ILl);
                if (layoutParams.f1480lLi1LL) {
                    i14++;
                }
                if (layoutParams.f3939I1I) {
                    z4 = true;
                }
                i9 -= iM2281ILl;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM2281ILl == 1) {
                    j |= 1 << i12;
                    iMax = iMax;
                }
                i13 = i6;
            }
            i12++;
            size2 = i15;
        }
        int i18 = size2;
        boolean z6 = z4 && i13 == 2;
        boolean z7 = false;
        while (i14 > 0 && i9 > 0) {
            int i19 = 0;
            int i20 = 0;
            int i21 = Integer.MAX_VALUE;
            long j2 = 0;
            while (i20 < childCount) {
                boolean z8 = z7;
                LayoutParams layoutParams2 = (LayoutParams) getChildAt(i20).getLayoutParams();
                int i22 = iMax;
                if (layoutParams2.f1480lLi1LL) {
                    int i23 = layoutParams2.f1477IL;
                    if (i23 < i21) {
                        j2 = 1 << i20;
                        i21 = i23;
                        i19 = 1;
                    } else if (i23 == i21) {
                        i19++;
                        j2 |= 1 << i20;
                    }
                }
                i20++;
                iMax = i22;
                z7 = z8;
            }
            z = z7;
            i5 = iMax;
            j |= j2;
            if (i19 > i9) {
                i3 = mode;
                i4 = i7;
                break;
            }
            int i24 = i21 + 1;
            int i25 = 0;
            while (i25 < childCount) {
                View childAt2 = getChildAt(i25);
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                int i26 = i7;
                int i27 = mode;
                long j3 = 1 << i25;
                if ((j2 & j3) == 0) {
                    if (layoutParams3.f1477IL == i24) {
                        j |= j3;
                    }
                    z3 = z6;
                } else {
                    if (z6 && layoutParams3.f1479iILLL1 && i9 == 1) {
                        int i28 = this.f1471Ll1;
                        z3 = z6;
                        childAt2.setPadding(i28 + i11, 0, i28, 0);
                    } else {
                        z3 = z6;
                    }
                    layoutParams3.f1477IL++;
                    layoutParams3.f1478IiL = true;
                    i9--;
                }
                i25++;
                mode = i27;
                i7 = i26;
                z6 = z3;
            }
            iMax = i5;
            z7 = true;
        }
        i3 = mode;
        i4 = i7;
        z = z7;
        i5 = iMax;
        boolean z9 = !z4 && i13 == 1;
        if (i9 <= 0 || j == 0 || (i9 >= i13 - 1 && !z9 && iMax2 <= 1)) {
            z2 = z;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z9) {
                if ((j & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).f1479iILLL1) {
                    fBitCount -= 0.5f;
                }
                int i29 = childCount - 1;
                if ((j & (1 << i29)) != 0 && !((LayoutParams) getChildAt(i29).getLayoutParams()).f1479iILLL1) {
                    fBitCount -= 0.5f;
                }
            }
            int i30 = fBitCount > 0.0f ? (int) ((i9 * i11) / fBitCount) : 0;
            z2 = z;
            for (int i31 = 0; i31 < childCount; i31++) {
                if ((j & (1 << i31)) != 0) {
                    View childAt3 = getChildAt(i31);
                    LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams4.f3940Ilil = i30;
                        layoutParams4.f1478IiL = true;
                        if (i31 == 0 && !layoutParams4.f1479iILLL1) {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = (-i30) / 2;
                        }
                    } else if (layoutParams4.f3939I1I) {
                        layoutParams4.f3940Ilil = i30;
                        layoutParams4.f1478IiL = true;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = (-i30) / 2;
                    } else {
                        if (i31 != 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = i30 / 2;
                        }
                        if (i31 != childCount - 1) {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = i30 / 2;
                        }
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            for (int i32 = 0; i32 < childCount; i32++) {
                View childAt4 = getChildAt(i32);
                LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams5.f1478IiL) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams5.f1477IL * i11) + layoutParams5.f3940Ilil, Videoio.CAP_OPENNI_IMAGE_GENERATOR), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i4, i3 != 1073741824 ? i5 : i18);
    }

    public IiL LlLI1() {
        return this.f3936ILil;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m2284Ll1() {
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        return actionMenuPresenter != null && actionMenuPresenter.I11L();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m2285L11I(int i) {
        boolean zIL1Iii = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof IL1Iii)) {
            zIL1Iii = false | ((IL1Iii) childAt).IL1Iii();
        }
        return (i <= 0 || !(childAt2 instanceof IL1Iii)) ? zIL1Iii : zIL1Iii | ((IL1Iii) childAt2).ILil();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f3936ILil == null) {
            Context context = getContext();
            IiL iiL = new IiL(context);
            this.f3936ILil = iiL;
            iiL.setCallback(new I1I());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f1475lLi1LL = actionMenuPresenter;
            actionMenuPresenter.m2275lIII(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f1475lLi1LL;
            InterfaceC0115ILl.IL1Iii iLil = this.f1473iILLL1;
            if (iLil == null) {
                iLil = new ILil();
            }
            actionMenuPresenter2.setCallback(iLil);
            this.f3936ILil.addMenuPresenter(this.f1475lLi1LL, this.f3935I1I);
            this.f1475lLi1LL.m22801(this);
        }
        return this.f3936ILil;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1475lLi1LL.iIi1();
    }

    public int getPopupTheme() {
        return this.f1469IL;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (layoutParams2.f3984ILil <= 0) {
            layoutParams2.f3984ILil = 16;
        }
        return layoutParams2;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.Lil
    public void initialize(IiL iiL) {
        this.f3936ILil = iiL;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m2287lIiI() {
        return this.f3937Ilil;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m2288lIlii() {
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        return actionMenuPresenter != null && actionMenuPresenter.LL1IL();
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2289llL1ii(InterfaceC0115ILl.IL1Iii iL1Iii, IiL.IL1Iii iL1Iii2) {
        this.f1473iILLL1 = iL1Iii;
        this.f1470IiL = iL1Iii2;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.updateMenuView(false);
            if (this.f1475lLi1LL.I11L()) {
                this.f1475lLi1LL.iIlLiL();
                this.f1475lLi1LL.LL1IL();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2282IL();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.f1472L11I) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zILil = C0111ill.ILil(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f3939I1I) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m2285L11I(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zILil) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    m2285L11I(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zILil) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f3939I1I) {
                    int i15 = width2 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f3939I1I) {
                int i18 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i, int i2) {
        IiL iiL;
        boolean z = this.f1472L11I;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f1472L11I = z2;
        if (z != z2) {
            this.f1476il = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f1472L11I && (iiL = this.f3936ILil) != null && size != this.f1476il) {
            this.f1476il = size;
            iiL.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (this.f1472L11I && childCount > 0) {
            Lil(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f1475lLi1LL.m2279l(z);
    }

    public void setOnMenuItemClickListener(IL il) {
        this.f1474lIiI = il;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f1475lLi1LL.m2274LlLLL(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.f3937Ilil = z;
    }

    public void setPopupTheme(int i) {
        if (this.f1469IL != i) {
            this.f1469IL = i;
            if (i == 0) {
                this.f3935I1I = getContext();
            } else {
                this.f3935I1I = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f1475lLi1LL = actionMenuPresenter;
        actionMenuPresenter.m22801(this);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m2291il() {
        ActionMenuPresenter actionMenuPresenter = this.f1475lLi1LL;
        return actionMenuPresenter != null && actionMenuPresenter.iIlLiL();
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.ILL = (int) (56.0f * f);
        this.f1471Ll1 = (int) (f * 4.0f);
        this.f3935I1I = context;
        this.f1469IL = 0;
    }
}
