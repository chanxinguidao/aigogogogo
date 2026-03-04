package androidx.recyclerview.widget;

import ILil.p020IiL.p021ILl.LL1IL.I1I;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: I1I, reason: collision with root package name */
    public int[] f4149I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f4150IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f4151ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final SparseIntArray f4152Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public View[] f1767IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final Rect f1768IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1769L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil f1770iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final SparseIntArray f1771lLi1LL;

    public static final class IL1Iii extends ILil {
        @Override // androidx.recyclerview.widget.GridLayoutManager.ILil
        public int Ilil(int i, int i2) {
            return i % i2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.ILil
        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int mo2459lLi1LL(int i) {
            return 1;
        }
    }

    public static abstract class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final SparseIntArray f4154IL1Iii = new SparseIntArray();

        /* renamed from: ILil, reason: collision with root package name */
        public final SparseIntArray f4155ILil = new SparseIntArray();

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4153I1I = false;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f1772IL = false;

        public static int IL1Iii(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        public int I1I(int i, int i2) {
            if (!this.f4153I1I) {
                return Ilil(i, i2);
            }
            int i3 = this.f4154IL1Iii.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iIlil = Ilil(i, i2);
            this.f4154IL1Iii.put(i, iIlil);
            return iIlil;
        }

        public int ILil(int i, int i2) {
            if (!this.f1772IL) {
                return m2460IL(i, i2);
            }
            int i3 = this.f4155ILil.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iM2460IL = m2460IL(i, i2);
            this.f4155ILil.put(i, iM2460IL);
            return iM2460IL;
        }

        public abstract int Ilil(int i, int i2);

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /* renamed from: I丨L, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m2460IL(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f1772IL
                r1 = 0
                if (r0 == 0) goto L24
                android.util.SparseIntArray r0 = r6.f4155ILil
                int r0 = IL1Iii(r0, r7)
                r2 = -1
                if (r0 == r2) goto L24
                android.util.SparseIntArray r2 = r6.f4155ILil
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.I1I(r0, r8)
                int r0 = r6.mo2459lLi1LL(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L27
                int r2 = r2 + 1
                goto L26
            L24:
                r2 = 0
                r3 = 0
            L26:
                r4 = 0
            L27:
                int r0 = r6.mo2459lLi1LL(r7)
            L2b:
                if (r3 >= r7) goto L40
                int r5 = r6.mo2459lLi1LL(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L38
                int r2 = r2 + 1
                r4 = 0
                goto L3d
            L38:
                if (r4 <= r8) goto L3d
                int r2 = r2 + 1
                r4 = r5
            L3d:
                int r3 = r3 + 1
                goto L2b
            L40:
                int r4 = r4 + r0
                if (r4 <= r8) goto L45
                int r2 = r2 + 1
            L45:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.ILil.m2460IL(int, int):int");
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m2461IiL() {
            this.f4154IL1Iii.clear();
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m2462iILLL1() {
            this.f4155ILil.clear();
        }

        /* renamed from: l丨Li1LL */
        public abstract int mo2459lLi1LL(int i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f4150IL1Iii = false;
        this.f4151ILil = -1;
        this.f4152Ilil = new SparseIntArray();
        this.f1771lLi1LL = new SparseIntArray();
        this.f1770iILLL1 = new IL1Iii();
        this.f1768IiL = new Rect();
        m2455lIlii(RecyclerView.LlLI1.getProperties(context, attributeSet, i, i2).f4186ILil);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int[] m2448IL(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    public final void I1I(int i) {
        this.f4149I1I = m2448IL(this.f4149I1I, this.f4151ILil, i);
    }

    public final void IL1Iii(RecyclerView.lL lLVar, RecyclerView.C1 c1, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = -1;
        if (z) {
            i5 = i;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
        }
        while (i2 != i5) {
            View view = this.f1767IL[i2];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iM2449ILl = m2449ILl(lLVar, c1, getPosition(view));
            layoutParams.f1773lLi1LL = iM2449ILl;
            layoutParams.f4156Ilil = i4;
            i4 += iM2449ILl;
            i2 += i3;
        }
    }

    public int ILL() {
        return this.f4151ILil;
    }

    public final void ILil() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int iIL1Iii = layoutParams.IL1Iii();
            this.f4152Ilil.put(iIL1Iii, layoutParams.m2463lLi1LL());
            this.f1771lLi1LL.put(iIL1Iii, layoutParams.Ilil());
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m2449ILl(RecyclerView.lL lLVar, RecyclerView.C1 c1, int i) {
        if (!c1.Ilil()) {
            return this.f1770iILLL1.mo2459lLi1LL(i);
        }
        int i2 = this.f4152Ilil.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM2507lLi1LL = lLVar.m2507lLi1LL(i);
        if (iM2507lLi1LL != -1) {
            return this.f1770iILLL1.mo2459lLi1LL(iM2507lLi1LL);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    public final void Ilil() {
        this.f4152Ilil.clear();
        this.f1771lLi1LL.clear();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2450IiL(RecyclerView.lL lLVar, RecyclerView.C1 c1, LinearLayoutManager.IL1Iii iL1Iii, int i) {
        boolean z = i == 1;
        int iM2454lIiI = m2454lIiI(lLVar, c1, iL1Iii.f4163ILil);
        if (z) {
            while (iM2454lIiI > 0) {
                int i2 = iL1Iii.f4163ILil;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                iL1Iii.f4163ILil = i3;
                iM2454lIiI = m2454lIiI(lLVar, c1, i3);
            }
            return;
        }
        int iILil = c1.ILil() - 1;
        int i4 = iL1Iii.f4163ILil;
        while (i4 < iILil) {
            int i5 = i4 + 1;
            int iM2454lIiI2 = m2454lIiI(lLVar, c1, i5);
            if (iM2454lIiI2 <= iM2454lIiI) {
                break;
            }
            i4 = i5;
            iM2454lIiI = iM2454lIiI2;
        }
        iL1Iii.f4163ILil = i4;
    }

    public final void Lil(float f, int i) {
        I1I(Math.max(Math.round(f * this.f4151ILil), i));
    }

    public final void LlLI1(View view, int i, boolean z) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f4181ILil;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iM2458il = m2458il(layoutParams.f4156Ilil, layoutParams.f1773lLi1LL);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.LlLI1.getChildMeasureSpec(iM2458il, i, i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            childMeasureSpec = RecyclerView.LlLI1.getChildMeasureSpec(this.mOrientationHelper.mo1550ILl(), getHeightMode(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.LlLI1.getChildMeasureSpec(iM2458il, i, i2, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec4 = RecyclerView.LlLI1.getChildMeasureSpec(this.mOrientationHelper.mo1550ILl(), getWidthMode(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        m2456llL1ii(view, childMeasureSpec2, childMeasureSpec, z);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final int m2451Ll1(RecyclerView.lL lLVar, RecyclerView.C1 c1, int i) {
        if (!c1.Ilil()) {
            return this.f1770iILLL1.ILil(i, this.f4151ILil);
        }
        int iM2507lLi1LL = lLVar.m2507lLi1LL(i);
        if (iM2507lLi1LL != -1) {
            return this.f1770iILLL1.ILil(iM2507lLi1LL, this.f4151ILil);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2452L11I() {
        View[] viewArr = this.f1767IL;
        if (viewArr == null || viewArr.length != this.f4151ILil) {
            this.f1767IL = new View[this.f4151ILil];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.C1 c1, LinearLayoutManager.I1I i1i, RecyclerView.LlLI1.I1I i1i2) {
        int iMo2459lLi1LL = this.f4151ILil;
        for (int i = 0; i < this.f4151ILil && i1i.I1I(c1) && iMo2459lLi1LL > 0; i++) {
            int i2 = i1i.f1774IL;
            i1i2.IL1Iii(i2, Math.max(0, i1i.f1778iILLL1));
            iMo2459lLi1LL -= this.f1770iILLL1.mo2459lLi1LL(i2);
            i1i.f1774IL += i1i.f4160Ilil;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeHorizontalScrollOffset(RecyclerView.C1 c1) {
        return this.f1769L11I ? m2457lLi1LL(c1) : super.computeHorizontalScrollOffset(c1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeHorizontalScrollRange(RecyclerView.C1 c1) {
        return this.f1769L11I ? m2453iILLL1(c1) : super.computeHorizontalScrollRange(c1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeVerticalScrollOffset(RecyclerView.C1 c1) {
        return this.f1769L11I ? m2457lLi1LL(c1) : super.computeVerticalScrollOffset(c1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeVerticalScrollRange(RecyclerView.C1 c1) {
        return this.f1769L11I ? m2453iILLL1(c1) : super.computeVerticalScrollRange(c1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.lL lLVar, RecyclerView.C1 c1, int i, int i2, int i3) {
        ensureLayoutState();
        int iMo1556lIiI = this.mOrientationHelper.mo1556lIiI();
        int iMo1554L11I = this.mOrientationHelper.mo1554L11I();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3 && m2454lIiI(lLVar, c1, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).I1I()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo1555iILLL1(childAt) < iMo1554L11I && this.mOrientationHelper.mo1551IL(childAt) >= iMo1556lIiI) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int getColumnCountForAccessibility(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        if (this.mOrientation == 1) {
            return this.f4151ILil;
        }
        if (c1.ILil() < 1) {
            return 0;
        }
        return m2451Ll1(lLVar, c1, c1.ILil() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int getRowCountForAccessibility(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        if (this.mOrientation == 0) {
            return this.f4151ILil;
        }
        if (c1.ILil() < 1) {
            return 0;
        }
        return m2451Ll1(lLVar, c1, c1.ILil() - 1) + 1;
    }

    public final void iIi1() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        I1I(height - paddingTop);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m2453iILLL1(RecyclerView.C1 c1) {
        if (getChildCount() != 0 && c1.ILil() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f1770iILLL1.ILil(c1.ILil() - 1, this.f4151ILil) + 1;
                }
                int iMo1551IL = this.mOrientationHelper.mo1551IL(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo1555iILLL1(viewFindFirstVisibleChildClosestToStart);
                int iILil = this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToStart), this.f4151ILil);
                return (int) ((iMo1551IL / ((this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f4151ILil) - iILil) + 1)) * (this.f1770iILLL1.ILil(c1.ILil() - 1, this.f4151ILil) + 1));
            }
        }
        return 0;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final int m2454lIiI(RecyclerView.lL lLVar, RecyclerView.C1 c1, int i) {
        if (!c1.Ilil()) {
            return this.f1770iILLL1.I1I(i, this.f4151ILil);
        }
        int i2 = this.f1771lLi1LL.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iM2507lLi1LL = lLVar.m2507lLi1LL(i);
        if (iM2507lLi1LL != -1) {
            return this.f1770iILLL1.I1I(iM2507lLi1LL, this.f4151ILil);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m2455lIlii(int i) {
        if (i == this.f4151ILil) {
            return;
        }
        this.f4150IL1Iii = true;
        if (i >= 1) {
            this.f4151ILil = i;
            this.f1770iILLL1.m2461IiL();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0219  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void layoutChunk(androidx.recyclerview.widget.RecyclerView.lL r18, androidx.recyclerview.widget.RecyclerView.C1 r19, androidx.recyclerview.widget.LinearLayoutManager.I1I r20, androidx.recyclerview.widget.LinearLayoutManager.ILil r21) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.layoutChunk(androidx.recyclerview.widget.RecyclerView$丨lL, androidx.recyclerview.widget.RecyclerView$丨丨丨1丨, androidx.recyclerview.widget.LinearLayoutManager$I1I, androidx.recyclerview.widget.LinearLayoutManager$ILil):void");
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m2456llL1ii(View view, int i, int i2, boolean z) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z ? shouldReMeasureChild(view, i, i2, layoutParams) : shouldMeasureChild(view, i, i2, layoutParams)) {
            view.measure(i, i2);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m2457lLi1LL(RecyclerView.C1 c1) {
        if (getChildCount() != 0 && c1.ILil() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int iILil = this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToStart), this.f4151ILil);
                int iILil2 = this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f4151ILil);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.f1770iILLL1.ILil(c1.ILil() - 1, this.f4151ILil) + 1) - Math.max(iILil, iILil2)) - 1) : Math.max(0, Math.min(iILil, iILil2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.mo1551IL(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo1555iILLL1(viewFindFirstVisibleChildClosestToStart)) / ((this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f4151ILil) - this.f1770iILLL1.ILil(getPosition(viewFindFirstVisibleChildClosestToStart), this.f4151ILil)) + 1))) + (this.mOrientationHelper.mo1556lIiI() - this.mOrientationHelper.mo1555iILLL1(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.lL lLVar, RecyclerView.C1 c1, LinearLayoutManager.IL1Iii iL1Iii, int i) {
        super.onAnchorReady(lLVar, c1, iL1Iii, i);
        iIi1();
        if (c1.ILil() > 0 && !c1.Ilil()) {
            m2450IiL(lLVar, c1, iL1Iii, i);
        }
        m2452L11I();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.lL r26, androidx.recyclerview.widget.RecyclerView.C1 r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$丨lL, androidx.recyclerview.widget.RecyclerView$丨丨丨1丨):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.lL lLVar, RecyclerView.C1 c1, View view, I1I i1i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, i1i);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iM2451Ll1 = m2451Ll1(lLVar, c1, layoutParams2.IL1Iii());
        if (this.mOrientation == 0) {
            i1i.m1241I(I1I.C0045I1I.IL1Iii(layoutParams2.Ilil(), layoutParams2.m2463lLi1LL(), iM2451Ll1, 1, false, false));
        } else {
            i1i.m1241I(I1I.C0045I1I.IL1Iii(iM2451Ll1, 1, layoutParams2.Ilil(), layoutParams2.m2463lLi1LL(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        this.f1770iILLL1.m2461IiL();
        this.f1770iILLL1.m2462iILLL1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f1770iILLL1.m2461IiL();
        this.f1770iILLL1.m2462iILLL1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f1770iILLL1.m2461IiL();
        this.f1770iILLL1.m2462iILLL1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        this.f1770iILLL1.m2461IiL();
        this.f1770iILLL1.m2462iILLL1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f1770iILLL1.m2461IiL();
        this.f1770iILLL1.m2462iILLL1();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onLayoutChildren(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        if (c1.Ilil()) {
            ILil();
        }
        super.onLayoutChildren(lLVar, c1);
        Ilil();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onLayoutCompleted(RecyclerView.C1 c1) {
        super.onLayoutCompleted(c1);
        this.f4150IL1Iii = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int scrollHorizontallyBy(int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        iIi1();
        m2452L11I();
        return super.scrollHorizontallyBy(i, lLVar, c1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public int scrollVerticallyBy(int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        iIi1();
        m2452L11I();
        return super.scrollVerticallyBy(i, lLVar, c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f4149I1I == null) {
            super.setMeasuredDimension(rect, i, i2);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.LlLI1.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f4149I1I;
            iChooseSize = RecyclerView.LlLI1.chooseSize(i, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LlLI1.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f4149I1I;
            iChooseSize2 = RecyclerView.LlLI1.chooseSize(i2, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f4150IL1Iii;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m2458il(int i, int i2) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f4149I1I;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f4149I1I;
        int i3 = this.f4151ILil;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4156Ilil;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1773lLi1LL;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4156Ilil = -1;
            this.f1773lLi1LL = 0;
        }

        public int Ilil() {
            return this.f4156Ilil;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m2463lLi1LL() {
            return this.f1773lLi1LL;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4156Ilil = -1;
            this.f1773lLi1LL = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4156Ilil = -1;
            this.f1773lLi1LL = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4156Ilil = -1;
            this.f1773lLi1LL = 0;
        }
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.f4150IL1Iii = false;
        this.f4151ILil = -1;
        this.f4152Ilil = new SparseIntArray();
        this.f1771lLi1LL = new SparseIntArray();
        this.f1770iILLL1 = new IL1Iii();
        this.f1768IiL = new Rect();
        m2455lIlii(i);
    }
}
