package androidx.core.widget;

import ILil.p020IiL.Lil.IL;
import ILil.p020IiL.p021ILl.ILL;
import ILil.p020IiL.p021ILl.InterfaceC0122il;
import ILil.p020IiL.p021ILl.LL1IL.I1I;
import ILil.p020IiL.p021ILl.LL1IL.lLi1LL;
import ILil.p020IiL.p021ILl.Lil;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.lIiI;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import org.opencv.calib3d.Calib3d;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements lIiI, InterfaceC0122il {
    public SavedState I11L;
    public int I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public final Rect f4088I1I;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public long f4089ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1670ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public EdgeEffect f4090Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public OverScroller f1671IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1672IiL;
    public int Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public VelocityTracker f1673Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1674L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public ILil f1675LlLLL;
    public final int[] iIi1;
    public final int[] iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f1676iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f1677lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1678lIlii;
    public final Lil llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f1679llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public EdgeEffect f1680lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public View f1681il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public int f1682lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final ILL f1683l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public float f16841;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public static final IL1Iii f1669lIII = new IL1Iii();
    public static final int[] LL1IL = {R.attr.fillViewport};

    public static class IL1Iii extends ILil.p020IiL.p021ILl.IL1Iii {
        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            lLi1LL.IL1Iii(accessibilityEvent, nestedScrollView.getScrollX());
            lLi1LL.ILil(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityNodeInfo(View view, I1I i1i) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, i1i);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            i1i.m1246LIl(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            i1i.LL(true);
            if (nestedScrollView.getScrollY() > 0) {
                i1i.IL1Iii(8192);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                i1i.IL1Iii(4096);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (iMin == nestedScrollView.getScrollY()) {
                    return false;
                }
                nestedScrollView.llI(0, iMin);
                return true;
            }
            if (i != 8192) {
                return false;
            }
            int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
            if (iMax == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.llI(0, iMax);
            return true;
        }
    }

    public interface ILil {
        void IL1Iii(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public int f4091ILil;

        public static class IL1Iii implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f4091ILil + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4091ILil);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f4091ILil = parcel.readInt();
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public static boolean I11li1(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && I11li1((View) parent, view2);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m2382IL(int i, int i2, int i3) {
        if (i2 >= i3 || i < 0) {
            return 0;
        }
        return i2 + i > i3 ? i3 - i2 : i;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f16841 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f16841 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f16841;
    }

    public final void I11L(int i, int i2, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1683l.Ilil(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    public final boolean I1I() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final void IL1Iii() {
        this.f1671IL.abortAnimation();
        m2387L1l(1);
    }

    public boolean ILL(KeyEvent keyEvent) {
        this.f4088I1I.setEmpty();
        if (!I1I()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? ILil(33) : m2383ILl(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? ILil(130) : m2383ILl(130);
        }
        if (keyCode != 62) {
            return false;
        }
        m24021(keyEvent.isShiftPressed() ? 33 : 130);
        return false;
    }

    public boolean ILil(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m2398lL(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m2384IiL(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.f4088I1I);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f4088I1I);
            m2384IiL(Ilil(this.f4088I1I));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || !iIlLiL(viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m2383ILl(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.f4088I1I;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f4088I1I.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f4088I1I;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f4088I1I;
        return LL1IL(i, rect3.top, rect3.bottom);
    }

    public int Ilil(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i2) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2384IiL(int i) {
        if (i != 0) {
            if (this.f1670ILl) {
                m2400(0, i);
            } else {
                scrollBy(0, i);
            }
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m2385L111(View view) {
        view.getDrawingRect(this.f4088I1I);
        offsetDescendantRectToMyCoords(view, this.f4088I1I);
        int iIlil = Ilil(this.f4088I1I);
        if (iIlil != 0) {
            scrollBy(0, iIlil);
        }
    }

    public final boolean LL1IL(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean z2 = i == 33;
        View viewM2386Ll1 = m2386Ll1(z2, i2, i3);
        if (viewM2386Ll1 == null) {
            viewM2386Ll1 = this;
        }
        if (i2 < scrollY || i3 > i4) {
            m2384IiL(z2 ? i2 - scrollY : i3 - i4);
            z = true;
        }
        if (viewM2386Ll1 != findFocus()) {
            viewM2386Ll1.requestFocus(i);
        }
        return z;
    }

    public boolean Lil(int i) {
        return this.f1683l.m1218Ll1(i);
    }

    public final boolean LlLI1(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i2 >= childAt.getTop() - scrollY && i2 < childAt.getBottom() - scrollY && i >= childAt.getLeft() && i < childAt.getRight();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m2386Ll1(boolean r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 2
            java.util.ArrayList r0 = r12.getFocusables(r0)
            int r1 = r0.size()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        Ld:
            if (r4 >= r1) goto L53
            java.lang.Object r6 = r0.get(r4)
            android.view.View r6 = (android.view.View) r6
            int r7 = r6.getTop()
            int r8 = r6.getBottom()
            r9 = 1
            if (r14 >= r8) goto L50
            if (r7 >= r15) goto L50
            if (r14 >= r7) goto L28
            if (r8 >= r15) goto L28
            r10 = 1
            goto L29
        L28:
            r10 = 0
        L29:
            if (r3 != 0) goto L2e
            r3 = r6
            r5 = r10
            goto L50
        L2e:
            if (r13 == 0) goto L36
            int r11 = r3.getTop()
            if (r7 < r11) goto L3e
        L36:
            if (r13 != 0) goto L40
            int r7 = r3.getBottom()
            if (r8 <= r7) goto L40
        L3e:
            r7 = 1
            goto L41
        L40:
            r7 = 0
        L41:
            if (r5 == 0) goto L48
            if (r10 == 0) goto L50
            if (r7 == 0) goto L50
            goto L4f
        L48:
            if (r10 == 0) goto L4d
            r3 = r6
            r5 = 1
            goto L50
        L4d:
            if (r7 == 0) goto L50
        L4f:
            r3 = r6
        L50:
            int r4 = r4 + 1
            goto Ld
        L53:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m2386Ll1(boolean, int, int):android.view.View");
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2387L1l(int i) {
        this.f1683l.iIi1(i);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2388L11I() {
        this.ILL = false;
        m2389LlLLL();
        m2387L1l(0);
        EdgeEffect edgeEffect = this.f4090Ilil;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f1680lLi1LL.onRelease();
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m2389LlLLL() {
        VelocityTracker velocityTracker = this.f1673Ll1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1673Ll1 = null;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f1671IL.isFinished()) {
            return;
        }
        this.f1671IL.computeScrollOffset();
        int currY = this.f1671IL.getCurrY();
        int i = currY - this.f1682lL;
        this.f1682lL = currY;
        int[] iArr = this.iIlLiL;
        boolean z = true;
        iArr[1] = 0;
        m2396lLi1LL(0, i, iArr, null, 1);
        int i2 = i - this.iIlLiL[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int scrollY = getScrollY();
            m2399l(0, i2, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i3 = i2 - scrollY2;
            int[] iArr2 = this.iIlLiL;
            iArr2[1] = 0;
            m2390iILLL1(0, scrollY2, 0, i3, this.iIi1, 1, iArr2);
            i2 = i3 - this.iIlLiL[1];
        }
        if (i2 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode != 0 && (overScrollMode != 1 || scrollRange <= 0)) {
                z = false;
            }
            if (z) {
                m2397il();
                if (i2 < 0) {
                    if (this.f4090Ilil.isFinished()) {
                        this.f4090Ilil.onAbsorb((int) this.f1671IL.getCurrVelocity());
                    }
                } else if (this.f1680lLi1LL.isFinished()) {
                    this.f1680lLi1LL.onAbsorb((int) this.f1671IL.getCurrVelocity());
                }
            }
            IL1Iii();
        }
        if (this.f1671IL.isFinished()) {
            return;
        }
        iIlLiL.m1295LIl(this);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || ILL(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f1683l.IL1Iii(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f1683l.ILil(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return m2396lLi1LL(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f1683l.m1224lLi1LL(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f4090Ilil != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.f4090Ilil.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                int i = Build.VERSION.SDK_INT;
                if (i < 21 || getClipToPadding()) {
                    width -= getPaddingLeft() + getPaddingRight();
                    paddingLeft = getPaddingLeft() + 0;
                } else {
                    paddingLeft = 0;
                }
                if (i >= 21 && getClipToPadding()) {
                    height -= getPaddingTop() + getPaddingBottom();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.f4090Ilil.setSize(width, height);
                if (this.f4090Ilil.draw(canvas)) {
                    iIlLiL.m1295LIl(this);
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f1680lLi1LL.isFinished()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 21 || getClipToPadding()) {
                width2 -= getPaddingLeft() + getPaddingRight();
                paddingLeft2 = 0 + getPaddingLeft();
            }
            if (i2 >= 21 && getClipToPadding()) {
                height2 -= getPaddingTop() + getPaddingBottom();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f1680lLi1LL.setSize(width2, height2);
            if (this.f1680lLi1LL.draw(canvas)) {
                iIlLiL.m1295LIl(this);
            }
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.llliI.IL1Iii();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return Lil(0);
    }

    public final void iIi1() {
        if (this.f1673Ll1 == null) {
            this.f1673Ll1 = VelocityTracker.obtain();
        }
    }

    public final boolean iIlLiL(View view) {
        return !m2398lL(view, 0, getHeight());
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2390iILLL1(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.f1683l.Ilil(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View, ILil.p020IiL.p021ILl.InterfaceC0122il
    public boolean isNestedScrollingEnabled() {
        return this.f1683l.m1221lIiI();
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m2391l1IIi1(int i, int i2) {
        return this.f1683l.m1223llL1ii(i, i2);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2392lIiI(int i) {
        if (getChildCount() > 0) {
            this.f1671IL.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m2393lIII(true);
        }
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final void m2393lIII(boolean z) {
        if (z) {
            m2391l1IIi1(2, 1);
        } else {
            m2387L1l(1);
        }
        this.f1682lL = getScrollY();
        iIlLiL.m1295LIl(this);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2394lIlii() {
        this.f1671IL = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(Calib3d.CALIB_TILTED_MODEL);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.Lil = viewConfiguration.getScaledTouchSlop();
        this.LlLI1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1679llL1ii = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void llI(int i, int i2) {
        m2400(i - getScrollX(), i2 - getScrollY());
    }

    public final void llliI(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1678lIlii) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1676iILLL1 = (int) motionEvent.getY(i);
            this.f1678lIlii = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f1673Ll1;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m2395llL1ii() {
        VelocityTracker velocityTracker = this.f1673Ll1;
        if (velocityTracker == null) {
            this.f1673Ll1 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2396lLi1LL(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.f1683l.m1216IL(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1674L11I = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.ILL) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i = scrollY - verticalScrollFactorCompat;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            r1 = 2
            r2 = 1
            if (r0 != r1) goto Ld
            boolean r3 = r11.ILL
            if (r3 == 0) goto Ld
            return r2
        Ld:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r3 = 0
            if (r0 == 0) goto La2
            r4 = -1
            if (r0 == r2) goto L7d
            if (r0 == r1) goto L24
            r1 = 3
            if (r0 == r1) goto L7d
            r1 = 6
            if (r0 == r1) goto L1f
            goto Ld9
        L1f:
            r11.llliI(r12)
            goto Ld9
        L24:
            int r0 = r11.f1678lIlii
            if (r0 != r4) goto L2a
            goto Ld9
        L2a:
            int r5 = r12.findPointerIndex(r0)
            if (r5 != r4) goto L4d
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r1 = "Invalid pointerId="
            r12.append(r1)
            r12.append(r0)
            java.lang.String r0 = " in onInterceptTouchEvent"
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            java.lang.String r0 = "NestedScrollView"
            android.util.Log.e(r0, r12)
            goto Ld9
        L4d:
            float r0 = r12.getY(r5)
            int r0 = (int) r0
            int r4 = r11.f1676iILLL1
            int r4 = r0 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r11.Lil
            if (r4 <= r5) goto Ld9
            int r4 = r11.getNestedScrollAxes()
            r1 = r1 & r4
            if (r1 != 0) goto Ld9
            r11.ILL = r2
            r11.f1676iILLL1 = r0
            r11.iIi1()
            android.view.VelocityTracker r0 = r11.f1673Ll1
            r0.addMovement(r12)
            r11.I11li1 = r3
            android.view.ViewParent r12 = r11.getParent()
            if (r12 == 0) goto Ld9
            r12.requestDisallowInterceptTouchEvent(r2)
            goto Ld9
        L7d:
            r11.ILL = r3
            r11.f1678lIlii = r4
            r11.m2389LlLLL()
            android.widget.OverScroller r4 = r11.f1671IL
            int r5 = r11.getScrollX()
            int r6 = r11.getScrollY()
            r7 = 0
            r8 = 0
            r9 = 0
            int r10 = r11.getScrollRange()
            boolean r12 = r4.springBack(r5, r6, r7, r8, r9, r10)
            if (r12 == 0) goto L9e
            ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(r11)
        L9e:
            r11.m2387L1l(r3)
            goto Ld9
        La2:
            float r0 = r12.getY()
            int r0 = (int) r0
            float r4 = r12.getX()
            int r4 = (int) r4
            boolean r4 = r11.LlLI1(r4, r0)
            if (r4 != 0) goto Lb8
            r11.ILL = r3
            r11.m2389LlLLL()
            goto Ld9
        Lb8:
            r11.f1676iILLL1 = r0
            int r0 = r12.getPointerId(r3)
            r11.f1678lIlii = r0
            r11.m2395llL1ii()
            android.view.VelocityTracker r0 = r11.f1673Ll1
            r0.addMovement(r12)
            android.widget.OverScroller r12 = r11.f1671IL
            r12.computeScrollOffset()
            android.widget.OverScroller r12 = r11.f1671IL
            boolean r12 = r12.isFinished()
            r12 = r12 ^ r2
            r11.ILL = r12
            r11.m2391l1IIi1(r1, r3)
        Ld9:
            boolean r12 = r11.ILL
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = 0;
        this.f1672IiL = false;
        View view = this.f1681il;
        if (view != null && I11li1(view, this)) {
            m2385L111(this.f1681il);
        }
        this.f1681il = null;
        if (!this.f1674L11I) {
            if (this.I11L != null) {
                scrollTo(getScrollX(), this.I11L.f4091ILil);
                this.I11L = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM2382IL = m2382IL(scrollY, paddingTop, measuredHeight);
            if (iM2382IL != scrollY) {
                scrollTo(getScrollX(), iM2382IL);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1674L11I = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1677lIiI && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Videoio.CAP_OPENNI_IMAGE_GENERATOR));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        m2392lIiI((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        m2396lLi1LL(i, i2, iArr, null, i3);
    }

    @Override // ILil.p020IiL.p021ILl.lIiI
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        I11L(i4, i5, iArr);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.llliI.I1I(view, view2, i, i2);
        m2391l1IIi1(2, i2);
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || iIlLiL(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.I11L = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4091ILil = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ILil iLil = this.f1675LlLLL;
        if (iLil != null) {
            iLil.IL1Iii(this, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m2398lL(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f4088I1I);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f4088I1I);
        m2384IiL(Ilil(this.f4088I1I));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onStopNestedScroll(View view, int i) {
        this.llliI.m1284IL(view, i);
        m2387L1l(i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        iIi1();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.I11li1 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.I11li1);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1673Ll1;
                velocityTracker.computeCurrentVelocity(1000, this.f1679llL1ii);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1678lIlii);
                if (Math.abs(yVelocity) > this.LlLI1) {
                    int i = -yVelocity;
                    float f = i;
                    if (!dispatchNestedPreFling(0.0f, f)) {
                        dispatchNestedFling(0.0f, f, true);
                        m2392lIiI(i);
                    }
                } else if (this.f1671IL.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    iIlLiL.m1295LIl(this);
                }
                this.f1678lIlii = -1;
                m2388L11I();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1678lIlii);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1678lIlii + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i2 = this.f1676iILLL1 - y;
                    if (m2396lLi1LL(0, i2, this.iIlLiL, this.iIi1, 0)) {
                        i2 -= this.iIlLiL[1];
                        this.I11li1 += this.iIi1[1];
                    }
                    if (!this.ILL && Math.abs(i2) > this.Lil) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.ILL = true;
                        i2 = i2 > 0 ? i2 - this.Lil : i2 + this.Lil;
                    }
                    int i3 = i2;
                    if (this.ILL) {
                        this.f1676iILLL1 = y - this.iIi1[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (m2399l(0, i3, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !Lil(0)) {
                            this.f1673Ll1.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.iIlLiL;
                        iArr[1] = 0;
                        m2390iILLL1(0, scrollY2, 0, i3 - scrollY2, this.iIi1, 0, iArr);
                        int i4 = this.f1676iILLL1;
                        int[] iArr2 = this.iIi1;
                        this.f1676iILLL1 = i4 - iArr2[1];
                        this.I11li1 += iArr2[1];
                        if (z) {
                            int i5 = i3 - this.iIlLiL[1];
                            m2397il();
                            int i6 = scrollY + i5;
                            if (i6 < 0) {
                                IL.IL1Iii(this.f4090Ilil, i5 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f1680lLi1LL.isFinished()) {
                                    this.f1680lLi1LL.onRelease();
                                }
                            } else if (i6 > scrollRange) {
                                IL.IL1Iii(this.f1680lLi1LL, i5 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!this.f4090Ilil.isFinished()) {
                                    this.f4090Ilil.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect = this.f4090Ilil;
                            if (edgeEffect != null && (!edgeEffect.isFinished() || !this.f1680lLi1LL.isFinished())) {
                                iIlLiL.m1295LIl(this);
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.ILL && getChildCount() > 0 && this.f1671IL.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    iIlLiL.m1295LIl(this);
                }
                this.f1678lIlii = -1;
                m2388L11I();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1676iILLL1 = (int) motionEvent.getY(actionIndex);
                this.f1678lIlii = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                llliI(motionEvent);
                this.f1676iILLL1 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1678lIlii));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean z2 = !this.f1671IL.isFinished();
            this.ILL = z2;
            if (z2 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1671IL.isFinished()) {
                IL1Iii();
            }
            this.f1676iILLL1 = (int) motionEvent.getY();
            this.f1678lIlii = motionEvent.getPointerId(0);
            m2391l1IIi1(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f1673Ll1;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f1672IiL) {
            this.f1681il = view2;
        } else {
            m2385L111(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m2401LLlI1(rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            m2389LlLLL();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1672IiL = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM2382IL = m2382IL(i, width, width2);
            int iM2382IL2 = m2382IL(i2, height, height2);
            if (iM2382IL == getScrollX() && iM2382IL2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM2382IL, iM2382IL2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.f1677lIiI) {
            this.f1677lIiI = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f1683l.m1215ILl(z);
    }

    public void setOnScrollChangeListener(ILil iLil) {
        this.f1675LlLLL = iLil;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.f1670ILl = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return m2391l1IIi1(i, 0);
    }

    @Override // android.view.View, ILil.p020IiL.p021ILl.InterfaceC0122il
    public void stopNestedScroll() {
        m2387L1l(0);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m2397il() {
        if (getOverScrollMode() == 2) {
            this.f4090Ilil = null;
            this.f1680lLi1LL = null;
        } else if (this.f4090Ilil == null) {
            Context context = getContext();
            this.f4090Ilil = new EdgeEffect(context);
            this.f1680lLi1LL = new EdgeEffect(context);
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m2398lL(View view, int i, int i2) {
        view.getDrawingRect(this.f4088I1I);
        offsetDescendantRectToMyCoords(view, this.f4088I1I);
        return this.f4088I1I.bottom + i >= getScrollY() && this.f4088I1I.top - i <= getScrollY() + i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083 A[ADDED_TO_REGION] */
    /* renamed from: 丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m2399l(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r12 = this;
            r0 = r12
            int r1 = r12.getOverScrollMode()
            int r2 = r12.computeHorizontalScrollRange()
            int r3 = r12.computeHorizontalScrollExtent()
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            int r3 = r12.computeVerticalScrollRange()
            int r6 = r12.computeVerticalScrollExtent()
            if (r3 <= r6) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            if (r1 == 0) goto L2a
            if (r1 != r5) goto L28
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r2 = 0
            goto L2b
        L2a:
            r2 = 1
        L2b:
            if (r1 == 0) goto L34
            if (r1 != r5) goto L32
            if (r3 == 0) goto L32
            goto L34
        L32:
            r1 = 0
            goto L35
        L34:
            r1 = 1
        L35:
            int r3 = r15 + r13
            if (r2 != 0) goto L3b
            r2 = 0
            goto L3d
        L3b:
            r2 = r19
        L3d:
            int r6 = r16 + r14
            if (r1 != 0) goto L43
            r1 = 0
            goto L45
        L43:
            r1 = r20
        L45:
            int r7 = -r2
            int r2 = r2 + r17
            int r8 = -r1
            int r1 = r1 + r18
            if (r3 <= r2) goto L50
            r3 = r2
        L4e:
            r2 = 1
            goto L55
        L50:
            if (r3 >= r7) goto L54
            r3 = r7
            goto L4e
        L54:
            r2 = 0
        L55:
            if (r6 <= r1) goto L5a
            r6 = r1
        L58:
            r1 = 1
            goto L5f
        L5a:
            if (r6 >= r8) goto L5e
            r6 = r8
            goto L58
        L5e:
            r1 = 0
        L5f:
            if (r1 == 0) goto L7e
            boolean r7 = r12.Lil(r5)
            if (r7 != 0) goto L7e
            android.widget.OverScroller r7 = r0.f1671IL
            r8 = 0
            r9 = 0
            r10 = 0
            int r11 = r12.getScrollRange()
            r13 = r7
            r14 = r3
            r15 = r6
            r16 = r8
            r17 = r9
            r18 = r10
            r19 = r11
            r13.springBack(r14, r15, r16, r17, r18, r19)
        L7e:
            r12.onOverScrolled(r3, r6, r2, r1)
            if (r2 != 0) goto L85
            if (r1 == 0) goto L86
        L85:
            r4 = 1
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m2399l(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m2400(int i, int i2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f4089ILil > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f1671IL.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY);
            m2393lIII(false);
        } else {
            if (!this.f1671IL.isFinished()) {
                IL1Iii();
            }
            scrollBy(i, i2);
        }
        this.f4089ILil = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m2401LLlI1(Rect rect, boolean z) {
        int iIlil = Ilil(rect);
        boolean z2 = iIlil != 0;
        if (z2) {
            if (z) {
                scrollBy(0, iIlil);
            } else {
                m2400(0, iIlil);
            }
        }
        return z2;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m24021(int i) {
        boolean z = i == 130;
        int height = getHeight();
        if (z) {
            this.f4088I1I.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f4088I1I;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f4088I1I.top = getScrollY() - height;
            Rect rect2 = this.f4088I1I;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f4088I1I;
        int i2 = rect3.top;
        int i3 = height + i2;
        rect3.bottom = i3;
        return LL1IL(i, i2, i3);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // ILil.p020IiL.p021ILl.Ll1
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        I11L(i4, i5, null);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4088I1I = new Rect();
        this.f1672IiL = true;
        this.f1674L11I = false;
        this.f1681il = null;
        this.ILL = false;
        this.f1670ILl = true;
        this.f1678lIlii = -1;
        this.iIi1 = new int[2];
        this.iIlLiL = new int[2];
        m2394lIlii();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LL1IL, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.llliI = new Lil(this);
        this.f1683l = new ILL(this);
        setNestedScrollingEnabled(true);
        iIlLiL.lL(this, f1669lIII);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        I11L(i4, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, ILil.p020IiL.p021ILl.InterfaceC0120ILl
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
