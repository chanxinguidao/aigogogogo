package ILil.ILil.p015lIlii;

import ILil.ILil.p012ILl.IL1Iii.I1I;
import ILil.p020IiL.Lil.iILLL1;
import ILil.p020IiL.p021ILl.llliI;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import org.opencv.videoio.Videoio;

/* compiled from: DropDownListView.java */
/* renamed from: ILil.ILil.lI丨lii.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public class lIlii extends ListView {

    /* renamed from: I1I, reason: collision with root package name */
    public int f2925I1I;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final Rect f2926ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public iILLL1 f487ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2927Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f488IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Field f489IiL;
    public ILil Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f490Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f491L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f492iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public llliI f493lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f494lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f495il;

    /* compiled from: DropDownListView.java */
    /* renamed from: ILil.ILil.lI丨lii.lI丨lii$IL1Iii */
    public static class IL1Iii extends I1I {

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f2928ILil;

        public IL1Iii(Drawable drawable) {
            super(drawable);
            this.f2928ILil = true;
        }

        public void IL1Iii(boolean z) {
            this.f2928ILil = z;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.I1I, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f2928ILil) {
                super.draw(canvas);
            }
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.I1I, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.f2928ILil) {
                super.setHotspot(f, f2);
            }
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.I1I, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.f2928ILil) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.I1I, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f2928ILil) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.I1I, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.f2928ILil) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    /* compiled from: DropDownListView.java */
    /* renamed from: ILil.ILil.lI丨lii.lI丨lii$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        public void IL1Iii() {
            lIlii lilii = lIlii.this;
            lilii.Lil = null;
            lilii.removeCallbacks(this);
        }

        public void ILil() {
            lIlii.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            lIlii lilii = lIlii.this;
            lilii.Lil = null;
            lilii.drawableStateChanged();
        }
    }

    public lIlii(Context context, boolean z) throws NoSuchFieldException {
        super(context, null, ILil.ILil.IL1Iii.dropDownListViewStyle);
        this.f2926ILil = new Rect();
        this.f2925I1I = 0;
        this.f488IL = 0;
        this.f2927Ilil = 0;
        this.f494lLi1LL = 0;
        this.ILL = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f489IiL = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z) {
        IL1Iii iL1Iii = this.f491L11I;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(z);
        }
    }

    public final void I1I(Canvas canvas) {
        Drawable selector;
        if (this.f2926ILil.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f2926ILil);
        selector.draw(canvas);
    }

    public final void IL1Iii() {
        this.f490Ll1 = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f492iILLL1 - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        llliI lllii = this.f493lIiI;
        if (lllii != null) {
            lllii.ILil();
            this.f493lIiI = null;
        }
    }

    public final void ILL() {
        Drawable selector = getSelector();
        if (selector != null && m1010il() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public final void ILil(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Ilil(android.view.MotionEvent r8, int r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m1007L11I(r3, r5, r4, r9)
            if (r0 != r2) goto Le
            r7.ILil(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.IL1Iii()
        L4d:
            if (r3 == 0) goto L65
            ILil.I丨iL.Lil.iI丨LLL1 r9 = r7.f487ILl
            if (r9 != 0) goto L5a
            ILil.I丨iL.Lil.iI丨LLL1 r9 = new ILil.I丨iL.Lil.iI丨LLL1
            r9.<init>(r7)
            r7.f487ILl = r9
        L5a:
            ILil.I丨iL.Lil.iI丨LLL1 r9 = r7.f487ILl
            r9.m1403lIiI(r2)
            ILil.I丨iL.Lil.iI丨LLL1 r9 = r7.f487ILl
            r9.onTouch(r7, r8)
            goto L6c
        L65:
            ILil.I丨iL.Lil.iI丨LLL1 r8 = r7.f487ILl
            if (r8 == 0) goto L6c
            r8.m1403lIiI(r1)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p015lIlii.lIlii.Ilil(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m1005IL(int i, int i2, int i3, int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        getListPaddingLeft();
        getListPaddingRight();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < count) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, Videoio.CAP_OPENNI_IMAGE_GENERATOR) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return (i5 < 0 || i6 <= i5 || i8 <= 0 || measuredHeight == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i6 >= i5) {
                i8 = measuredHeight;
            }
            i6++;
        }
        return measuredHeight;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m1006IiL(int i, View view, float f, float f2) throws IllegalAccessException, IllegalArgumentException {
        m1008iILLL1(i, view);
        Drawable selector = getSelector();
        if (selector == null || i == -1) {
            return;
        }
        ILil.p020IiL.p025iILLL1.ILL.IL1Iii.ILL(selector, f, f2);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1007L11I(View view, int i, float f, float f2) throws IllegalAccessException, IllegalArgumentException {
        View childAt;
        this.f490Ll1 = true;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            drawableHotspotChanged(f, f2);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i3 = this.f492iILLL1;
        if (i3 != -1 && (childAt = getChildAt(i3 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f492iILLL1 = i;
        float left = f - view.getLeft();
        float top = f2 - view.getTop();
        if (i2 >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m1006IiL(i, view, f, f2);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        I1I(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.Lil != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        ILL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.ILL || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.ILL || super.hasWindowFocus();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1008iILLL1(int i, View view) throws IllegalAccessException, IllegalArgumentException {
        Drawable selector = getSelector();
        boolean z = (selector == null || i == -1) ? false : true;
        if (z) {
            selector.setVisible(false, false);
        }
        m1009lLi1LL(i, view);
        if (z) {
            Rect rect = this.f2926ILil;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.ILL(selector, fExactCenterX, fExactCenterY);
        }
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.ILL || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.ILL && this.f495il) || super.isInTouchMode();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1009lLi1LL(int i, View view) throws IllegalAccessException, IllegalArgumentException {
        Rect rect = this.f2926ILil;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f2925I1I;
        rect.top -= this.f488IL;
        rect.right += this.f2927Ilil;
        rect.bottom += this.f494lLi1LL;
        try {
            boolean z = this.f489IiL.getBoolean(this);
            if (view.isEnabled() != z) {
                this.f489IiL.set(this, Boolean.valueOf(!z));
                if (i != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.Lil = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.Lil == null) {
            ILil iLil = new ILil();
            this.Lil = iLil;
            iLil.ILil();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                ILL();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f492iILLL1 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        ILil iLil = this.Lil;
        if (iLil != null) {
            iLil.IL1Iii();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f495il = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        IL1Iii iL1Iii = drawable != null ? new IL1Iii(drawable) : null;
        this.f491L11I = iL1Iii;
        super.setSelector(iL1Iii);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2925I1I = rect.left;
        this.f488IL = rect.top;
        this.f2927Ilil = rect.right;
        this.f494lLi1LL = rect.bottom;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean m1010il() {
        return this.f490Ll1;
    }
}
