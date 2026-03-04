package androidx.appcompat.widget;

import ILil.ILil.iILLL1;
import ILil.ILil.p015lIlii.C0111ill;
import ILil.ILil.p015lIlii.Lil;
import ILil.ILil.p015lIlii.LlLI1;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.p020IiL.p021ILl.InterfaceC0120ILl;
import ILil.p020IiL.p021ILl.Ll1;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.lIiI;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements Lil, InterfaceC0120ILl, Ll1, lIiI {
    public static final int[] LL1IL = {ILil.ILil.IL1Iii.actionBarSize, R.attr.windowContentOverlay};
    public OverScroller I11L;
    public final Rect I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public int f3924I1I;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3925ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1439ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public ActionBarContainer f3926Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ContentFrameLayout f1440IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1441IiL;
    public final Rect Lil;
    public final Rect LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f1442Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1443L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final Runnable f1444LlLLL;
    public final Rect iIi1;
    public final Rect iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable f1445iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f1446lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final ILil.p020IiL.p021ILl.Lil f1447lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final Rect f1448lIlii;
    public ViewPropertyAnimator llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Rect f1449llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public LlLI1 f1450lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1451il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public IL f1452lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final AnimatorListenerAdapter f1453l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Runnable f14541;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.Lil();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.llliI = actionBarOverlayLayout.f3926Ilil.animate().translationY(-ActionBarOverlayLayout.this.f3926Ilil.getHeight()).setListener(ActionBarOverlayLayout.this.f1453l);
        }
    }

    public class IL1Iii extends AnimatorListenerAdapter {
        public IL1Iii() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.llliI = null;
            actionBarOverlayLayout.f1442Ll1 = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.llliI = null;
            actionBarOverlayLayout.f1442Ll1 = false;
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.Lil();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.llliI = actionBarOverlayLayout.f3926Ilil.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f1453l);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$I丨L, reason: invalid class name */
    public interface IL {
        void I1I(boolean z);

        void IL1Iii();

        void ILil();

        void Ilil();

        /* renamed from: I丨L */
        void mo846IL();

        /* renamed from: l丨Li1LL */
        void mo858lLi1LL(int i);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public final void I11li1() {
        Lil();
        this.f14541.run();
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public void I1I() {
        iIlLiL();
        this.f1450lLi1LL.I1I();
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public void IL1Iii(Menu menu, InterfaceC0115ILl.IL1Iii iL1Iii) {
        iIlLiL();
        this.f1450lLi1LL.IL1Iii(menu, iL1Iii);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ILL(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.LayoutParams) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.ILL(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public boolean ILil() {
        iIlLiL();
        return this.f1450lLi1LL.ILil();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final LlLI1 m2264ILl(View view) {
        if (view instanceof LlLI1) {
            return (LlLI1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public boolean Ilil() {
        iIlLiL();
        return this.f1450lLi1LL.Ilil();
    }

    @Override // ILil.ILil.p015lIlii.Lil
    /* renamed from: I丨L */
    public boolean mo928IL() {
        iIlLiL();
        return this.f1450lLi1LL.mo934IL();
    }

    @Override // ILil.ILil.p015lIlii.Lil
    /* renamed from: I丨iL */
    public void mo929IiL(int i) {
        iIlLiL();
        if (i == 2) {
            this.f1450lLi1LL.iIi1();
        } else if (i == 5) {
            this.f1450lLi1LL.iIlLiL();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public void Lil() {
        removeCallbacks(this.f14541);
        removeCallbacks(this.f1444LlLLL);
        ViewPropertyAnimator viewPropertyAnimator = this.llliI;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void LlLI1(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(LL1IL);
        this.f3925ILil = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1445iILLL1 = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1441IiL = context.getApplicationInfo().targetSdkVersion < 19;
        this.I11L = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    /* renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // ILil.ILil.p015lIlii.Lil
    /* renamed from: L丨1丨1丨I */
    public void mo930L11I() {
        iIlLiL();
        this.f1450lLi1LL.mo935IiL();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1445iILLL1 == null || this.f1441IiL) {
            return;
        }
        int bottom = this.f3926Ilil.getVisibility() == 0 ? (int) (this.f3926Ilil.getBottom() + this.f3926Ilil.getTranslationY() + 0.5f) : 0;
        this.f1445iILLL1.setBounds(0, bottom, getWidth(), this.f1445iILLL1.getIntrinsicHeight() + bottom);
        this.f1445iILLL1.draw(canvas);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        iIlLiL();
        int iM1300L1l = iIlLiL.m1300L1l(this) & 256;
        boolean zILL = ILL(this.f3926Ilil, rect, true, true, false, true);
        this.f1448lIlii.set(rect);
        C0111ill.IL1Iii(this, this.f1448lIlii, this.Lil);
        if (!this.iIi1.equals(this.f1448lIlii)) {
            this.iIi1.set(this.f1448lIlii);
            zILL = true;
        }
        if (!this.LlLI1.equals(this.Lil)) {
            this.LlLI1.set(this.Lil);
            zILL = true;
        }
        if (zILL) {
            requestLayout();
        }
        return true;
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f3926Ilil;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1447lIII.IL1Iii();
    }

    public CharSequence getTitle() {
        iIlLiL();
        return this.f1450lLi1LL.getTitle();
    }

    public final void iIi1() {
        Lil();
        postDelayed(this.f14541, 600L);
    }

    public void iIlLiL() {
        if (this.f1440IL == null) {
            this.f1440IL = (ContentFrameLayout) findViewById(iILLL1.action_bar_activity_content);
            this.f3926Ilil = (ActionBarContainer) findViewById(iILLL1.action_bar_container);
            this.f1450lLi1LL = m2264ILl(findViewById(iILLL1.action_bar));
        }
    }

    @Override // ILil.ILil.p015lIlii.Lil
    /* renamed from: iI丨LLL1 */
    public boolean mo931iILLL1() {
        iIlLiL();
        return this.f1450lLi1LL.mo938iILLL1();
    }

    @Override // android.view.ViewGroup
    /* renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2267lIlii() {
        Lil();
        postDelayed(this.f1444LlLLL, 600L);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m2268llL1ii() {
        return this.f1443L11I;
    }

    @Override // ILil.ILil.p015lIlii.Lil
    /* renamed from: l丨Li1LL */
    public boolean mo932lLi1LL() {
        iIlLiL();
        return this.f1450lLi1LL.mo942lLi1LL();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LlLI1(getContext());
        iIlLiL.I1(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Lil();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        iIlLiL();
        measureChildWithMargins(this.f3926Ilil, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.f3926Ilil.getLayoutParams();
        int iMax = Math.max(0, this.f3926Ilil.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.f3926Ilil.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f3926Ilil.getMeasuredState());
        boolean z = (iIlLiL.m1300L1l(this) & 256) != 0;
        if (z) {
            measuredHeight = this.f3925ILil;
            if (this.f1451il && this.f3926Ilil.getTabContainer() != null) {
                measuredHeight += this.f3925ILil;
            }
        } else {
            measuredHeight = this.f3926Ilil.getVisibility() != 8 ? this.f3926Ilil.getMeasuredHeight() : 0;
        }
        this.f1449llL1ii.set(this.Lil);
        this.iIlLiL.set(this.f1448lIlii);
        if (this.f1443L11I || z) {
            Rect rect = this.iIlLiL;
            rect.top += measuredHeight;
            rect.bottom += 0;
        } else {
            Rect rect2 = this.f1449llL1ii;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        ILL(this.f1440IL, this.f1449llL1ii, true, true, true, true);
        if (!this.I11li1.equals(this.iIlLiL)) {
            this.I11li1.set(this.iIlLiL);
            this.f1440IL.IL1Iii(this.iIlLiL);
        }
        measureChildWithMargins(this.f1440IL, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f1440IL.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1440IL.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1440IL.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1440IL.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.ILL || !z) {
            return false;
        }
        if (m2270lL(f, f2)) {
            m2269il();
        } else {
            I11li1();
        }
        this.f1442Ll1 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // ILil.p020IiL.p021ILl.lIiI
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScroll(view, i, i2, i3, i4, i5);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onStopNestedScroll(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        iIlLiL();
        int i2 = this.f1439ILl ^ i;
        this.f1439ILl = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        IL il = this.f1452lL;
        if (il != null) {
            il.I1I(!z2);
            if (z || !z2) {
                this.f1452lL.IL1Iii();
            } else {
                this.f1452lL.mo846IL();
            }
        }
        if ((i2 & 256) == 0 || this.f1452lL == null) {
            return;
        }
        iIlLiL.I1(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f3924I1I = i;
        IL il = this.f1452lL;
        if (il != null) {
            il.mo858lLi1LL(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        Lil();
        this.f3926Ilil.setTranslationY(-Math.max(0, Math.min(i, this.f3926Ilil.getHeight())));
    }

    public void setActionBarVisibilityCallback(IL il) {
        this.f1452lL = il;
        if (getWindowToken() != null) {
            this.f1452lL.mo858lLi1LL(this.f3924I1I);
            int i = this.f1439ILl;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                iIlLiL.I1(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f1451il = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.ILL) {
            this.ILL = z;
            if (z) {
                return;
            }
            Lil();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        iIlLiL();
        this.f1450lLi1LL.setIcon(i);
    }

    public void setLogo(int i) {
        iIlLiL();
        this.f1450lLi1LL.mo936Ll1(i);
    }

    public void setOverlayMode(boolean z) {
        this.f1443L11I = z;
        this.f1441IiL = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public void setWindowCallback(Window.Callback callback) {
        iIlLiL();
        this.f1450lLi1LL.setWindowCallback(callback);
    }

    @Override // ILil.ILil.p015lIlii.Lil
    public void setWindowTitle(CharSequence charSequence) {
        iIlLiL();
        this.f1450lLi1LL.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m2269il() {
        Lil();
        this.f1444LlLLL.run();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m2270lL(float f, float f2) {
        this.I11L.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.I11L.getFinalY() > this.f3926Ilil.getHeight();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3924I1I = 0;
        this.Lil = new Rect();
        this.LlLI1 = new Rect();
        this.f1449llL1ii = new Rect();
        this.f1448lIlii = new Rect();
        this.iIi1 = new Rect();
        this.iIlLiL = new Rect();
        this.I11li1 = new Rect();
        this.f1453l = new IL1Iii();
        this.f14541 = new ILil();
        this.f1444LlLLL = new I1I();
        LlLI1(context);
        this.f1447lIII = new ILil.p020IiL.p021ILl.Lil(this);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f1447lIII.ILil(view, view2, i);
        this.f1446lIiI = getActionBarHideOffset();
        Lil();
        IL il = this.f1452lL;
        if (il != null) {
            il.Ilil();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f3926Ilil.getVisibility() != 0) {
            return false;
        }
        return this.ILL;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onStopNestedScroll(View view) {
        if (this.ILL && !this.f1442Ll1) {
            if (this.f1446lIiI <= this.f3926Ilil.getHeight()) {
                iIi1();
            } else {
                m2267lIlii();
            }
        }
        IL il = this.f1452lL;
        if (il != null) {
            il.ILil();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f1446lIiI + i2;
        this.f1446lIiI = i5;
        setActionBarHideOffset(i5);
    }

    public void setIcon(Drawable drawable) {
        iIlLiL();
        this.f1450lLi1LL.setIcon(drawable);
    }
}
