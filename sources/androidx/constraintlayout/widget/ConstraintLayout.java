package androidx.constraintlayout.widget;

import ILil.p037lLi1LL.IL1Iii.ILL.C0138il;
import ILil.p037lLi1LL.IL1Iii.ILL.IiL;
import ILil.p037lLi1LL.IL1Iii.ILL.iILLL1;
import ILil.p037lLi1LL.ILil.I1I;
import ILil.p037lLi1LL.ILil.IL1Iii;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: I1I, reason: collision with root package name */
    public ArrayList<ConstraintHelper> f4033I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public SparseArray<View> f4034ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public HashMap<String, Integer> f1580ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public IiL f4035Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final ArrayList<iILLL1> f1581IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1582IiL;
    public int Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public IL1Iii f1583Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1584L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f1585iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f1586lIiI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ILil.p037lLi1LL.IL1Iii.iILLL1 f1587llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1588lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1589il;

    public ConstraintLayout(Context context) throws XmlPullParserException, IOException {
        super(context);
        this.f4034ILil = new SparseArray<>();
        this.f4033I1I = new ArrayList<>(4);
        this.f1581IL = new ArrayList<>(100);
        this.f4035Ilil = new IiL();
        this.f1588lLi1LL = 0;
        this.f1585iILLL1 = 0;
        this.f1582IiL = Integer.MAX_VALUE;
        this.f1584L11I = Integer.MAX_VALUE;
        this.f1589il = true;
        this.ILL = 7;
        this.f1583Ll1 = null;
        this.f1586lIiI = -1;
        this.f1580ILl = new HashMap<>();
        this.Lil = -1;
        this.LlLI1 = -1;
        m2356iILLL1(null);
    }

    public Object I1I(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f1580ILl;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f1580ILl.get(str);
    }

    @Override // android.view.ViewGroup
    /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public void ILL(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1580ILl == null) {
                this.f1580ILl = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f1580ILl.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m2351ILl() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            this.f1581IL.clear();
            m2359il();
        }
    }

    public View Ilil(int i) {
        return this.f4034ILil.get(i);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 m2352IL(int i) {
        if (i == 0) {
            return this.f4035Ilil;
        }
        View viewFindViewById = this.f4034ILil.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f4035Ilil;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).l1Lll;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2353IiL(int i, int i2) {
        boolean z;
        boolean z2;
        int baseline;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z3;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                iILLL1 iilll1 = layoutParams.l1Lll;
                if (!layoutParams.iIilII1 && !layoutParams.i1) {
                    iilll1.m1849iILiiLl(childAt.getVisibility());
                    int measuredWidth = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    boolean z4 = layoutParams.f1590I1L11L;
                    if (z4 || (z3 = layoutParams.f1592ILLIi) || (!z4 && layoutParams.f1614l1IIi1 == 1) || measuredWidth == -1 || (!z3 && (layoutParams.f1605L1l == 1 || measuredHeight == -1))) {
                        if (measuredWidth == 0) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -2);
                            z = true;
                        } else if (measuredWidth == -1) {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, -1);
                            z = false;
                        } else {
                            z = measuredWidth == -2;
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(i, paddingLeft, measuredWidth);
                        }
                        if (measuredHeight == 0) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
                            z2 = true;
                        } else if (measuredHeight == -1) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, -1);
                            z2 = false;
                        } else {
                            z2 = measuredHeight == -2;
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, paddingTop, measuredHeight);
                        }
                        childAt.measure(childMeasureSpec, childMeasureSpec2);
                        ILil.p037lLi1LL.IL1Iii.iILLL1 iilll12 = this.f1587llL1ii;
                        if (iilll12 != null) {
                            iilll12.f3635IL1Iii++;
                        }
                        iilll1.m1856l(measuredWidth == -2);
                        iilll1.m1834LlLiLL(measuredHeight == -2);
                        measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                    } else {
                        z = false;
                        z2 = false;
                    }
                    iilll1.ILI1Ll(measuredWidth);
                    iilll1.iI(measuredHeight);
                    if (z) {
                        iilll1.LII(measuredWidth);
                    }
                    if (z2) {
                        iilll1.m18611iIl(measuredHeight);
                    }
                    if (layoutParams.f1621li11 && (baseline = childAt.getBaseline()) != -1) {
                        iilll1.m1824ILLIi(baseline);
                    }
                }
            }
        }
    }

    public final void Lil() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Placeholder) {
                ((Placeholder) childAt).ILil(this);
            }
        }
        int size = this.f4033I1I.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.f4033I1I.get(i2).m2349IL(this);
            }
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2354Ll1(int i, int i2) {
        int iMin;
        iILLL1.ILil iLil;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        iILLL1.ILil iLil2 = iILLL1.ILil.FIXED;
        getLayoutParams();
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                iLil = iILLL1.ILil.WRAP_CONTENT;
            } else if (mode != 1073741824) {
                iLil = iLil2;
            } else {
                iMin = Math.min(this.f1582IiL, size) - paddingLeft;
                iLil = iLil2;
            }
            iMin = 0;
        } else {
            iMin = size;
            iLil = iILLL1.ILil.WRAP_CONTENT;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                iLil2 = iILLL1.ILil.WRAP_CONTENT;
            } else if (mode2 == 1073741824) {
                size2 = Math.min(this.f1584L11I, size2) - paddingTop;
            }
            size2 = 0;
        } else {
            iLil2 = iILLL1.ILil.WRAP_CONTENT;
        }
        this.f4035Ilil.ill1LI1l(0);
        this.f4035Ilil.I1IILIIL(0);
        this.f4035Ilil.I1(iLil);
        this.f4035Ilil.ILI1Ll(iMin);
        this.f4035Ilil.m1848i1I1I1l(iLil2);
        this.f4035Ilil.iI(size2);
        this.f4035Ilil.ill1LI1l((this.f1588lLi1LL - getPaddingLeft()) - getPaddingRight());
        this.f4035Ilil.I1IILIIL((this.f1585iILLL1 - getPaddingTop()) - getPaddingBottom());
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2355L11I(int r24, int r25) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m2355L11I(int, int):void");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        int i4 = Integer.parseInt(strArrSplit[2]);
                        int i5 = (int) ((i2 / 1080.0f) * width);
                        int i6 = (int) ((i3 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i5;
                        float f2 = i6;
                        float f3 = i5 + ((int) ((i4 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i6 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public int getMaxHeight() {
        return this.f1584L11I;
    }

    public int getMaxWidth() {
        return this.f1582IiL;
    }

    public int getMinHeight() {
        return this.f1585iILLL1;
    }

    public int getMinWidth() {
        return this.f1588lLi1LL;
    }

    public int getOptimizationLevel() {
        return this.f4035Ilil.L1li1();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2356iILLL1(AttributeSet attributeSet) throws XmlPullParserException, IOException {
        this.f4035Ilil.m1859li11(this);
        this.f4034ILil.put(getId(), this);
        this.f1583Ll1 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, I1I.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == I1I.ConstraintLayout_Layout_android_minWidth) {
                    this.f1588lLi1LL = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1588lLi1LL);
                } else if (index == I1I.ConstraintLayout_Layout_android_minHeight) {
                    this.f1585iILLL1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1585iILLL1);
                } else if (index == I1I.ConstraintLayout_Layout_android_maxWidth) {
                    this.f1582IiL = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1582IiL);
                } else if (index == I1I.ConstraintLayout_Layout_android_maxHeight) {
                    this.f1584L11I = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1584L11I);
                } else if (index == I1I.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.ILL = typedArrayObtainStyledAttributes.getInt(index, this.ILL);
                } else if (index == I1I.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        IL1Iii iL1Iii = new IL1Iii();
                        this.f1583Ll1 = iL1Iii;
                        iL1Iii.Ilil(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.f1583Ll1 = null;
                    }
                    this.f1586lIiI = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f4035Ilil.m1810LllI11(this.ILL);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2357lIiI(String str) {
        this.f4035Ilil.mo1811iI1L1Ll();
        ILil.p037lLi1LL.IL1Iii.iILLL1 iilll1 = this.f1587llL1ii;
        if (iilll1 != null) {
            iilll1.f3634I1I++;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLL1 m2358lLi1LL(View view) {
        if (view == this) {
            return this.f4035Ilil;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).l1Lll;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            iILLL1 iilll1 = layoutParams.l1Lll;
            if ((childAt.getVisibility() != 8 || layoutParams.iIilII1 || layoutParams.i1 || zIsInEditMode) && !layoutParams.f1612ili11) {
                int iLlLI1 = iilll1.LlLI1();
                int iM1855llL1ii = iilll1.m1855llL1ii();
                int iM1830L111 = iilll1.m1830L111() + iLlLI1;
                int iM1854lIlii = iilll1.m1854lIlii() + iM1855llL1ii;
                childAt.layout(iLlLI1, iM1855llL1ii, iM1830L111, iM1854lIlii);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iLlLI1, iM1855llL1ii, iM1830L111, iM1854lIlii);
                }
            }
        }
        int size = this.f4033I1I.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f4033I1I.get(i6).I1I(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r24, int r25) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 949
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        iILLL1 iilll1M2358lLi1LL = m2358lLi1LL(view);
        if ((view instanceof Guideline) && !(iilll1M2358lLi1LL instanceof C0138il)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            C0138il c0138il = new C0138il();
            layoutParams.l1Lll = c0138il;
            layoutParams.iIilII1 = true;
            c0138il.m1896ili(layoutParams.f1620lliiI1);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m2350lLi1LL();
            ((LayoutParams) view.getLayoutParams()).i1 = true;
            if (!this.f4033I1I.contains(constraintHelper)) {
                this.f4033I1I.add(constraintHelper);
            }
        }
        this.f4034ILil.put(view.getId(), view);
        this.f1589il = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f4034ILil.remove(view.getId());
        iILLL1 iilll1M2358lLi1LL = m2358lLi1LL(view);
        this.f4035Ilil.m1881iLiLI(iilll1M2358lLi1LL);
        this.f4033I1I.remove(view);
        this.f1581IL.remove(iilll1M2358lLi1LL);
        this.f1589il = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.f1589il = true;
        this.Lil = -1;
        this.LlLI1 = -1;
    }

    public void setConstraintSet(IL1Iii iL1Iii) {
        this.f1583Ll1 = iL1Iii;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f4034ILil.remove(getId());
        super.setId(i);
        this.f4034ILil.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f1584L11I) {
            return;
        }
        this.f1584L11I = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f1582IiL) {
            return;
        }
        this.f1582IiL = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f1585iILLL1) {
            return;
        }
        this.f1585iILLL1 = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f1588lLi1LL) {
            return;
        }
        this.f1588lLi1LL = i;
        requestLayout();
    }

    public void setOptimizationLevel(int i) {
        this.f4035Ilil.m1810LllI11(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c3  */
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.ViewGroup, androidx.constraintlayout.widget.ConstraintLayout] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2359il() throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 996
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m2359il():void");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        super(context, attributeSet);
        this.f4034ILil = new SparseArray<>();
        this.f4033I1I = new ArrayList<>(4);
        this.f1581IL = new ArrayList<>(100);
        this.f4035Ilil = new IiL();
        this.f1588lLi1LL = 0;
        this.f1585iILLL1 = 0;
        this.f1582IiL = Integer.MAX_VALUE;
        this.f1584L11I = Integer.MAX_VALUE;
        this.f1589il = true;
        this.ILL = 7;
        this.f1583Ll1 = null;
        this.f1586lIiI = -1;
        this.f1580ILl = new HashMap<>();
        this.Lil = -1;
        this.LlLI1 = -1;
        m2356iILLL1(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        super(context, attributeSet, i);
        this.f4034ILil = new SparseArray<>();
        this.f4033I1I = new ArrayList<>(4);
        this.f1581IL = new ArrayList<>(100);
        this.f4035Ilil = new IiL();
        this.f1588lLi1LL = 0;
        this.f1585iILLL1 = 0;
        this.f1582IiL = Integer.MAX_VALUE;
        this.f1584L11I = Integer.MAX_VALUE;
        this.f1589il = true;
        this.ILL = 7;
        this.f1583Ll1 = null;
        this.f1586lIiI = -1;
        this.f1580ILl = new HashMap<>();
        this.Lil = -1;
        this.LlLI1 = -1;
        m2356iILLL1(attributeSet);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float I1;
        public int I11L;
        public int I11li1;

        /* renamed from: I1I, reason: collision with root package name */
        public float f4036I1I;
        public boolean I1IILIIL;

        /* renamed from: I1L丨11L, reason: contains not printable characters */
        public boolean f1590I1L11L;

        /* renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f1591IIiI;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4037IL1Iii;
        public int ILL;

        /* renamed from: ILL丨Ii, reason: contains not printable characters */
        public boolean f1592ILLIi;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4038ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public int f1593ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4039Ilil;

        /* renamed from: I丨, reason: contains not printable characters */
        public int f1594I;

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public int f1595IIi;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1596IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f1597IiL;

        /* renamed from: L11丨, reason: contains not printable characters */
        public float f1598L11;

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public float f1599L111;
        public int L1iI1;

        /* renamed from: LI丨l, reason: contains not printable characters */
        public int f1600LIl;

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public int f1601LIll;
        public int LL1IL;
        public boolean LLL;
        public float Lil;

        /* renamed from: LlIl丨, reason: contains not printable characters */
        public int f1602LlIl;
        public int LlLI1;

        /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public int f1603LlLiLL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public int f1604Ll1;

        /* renamed from: L丨1l, reason: contains not printable characters */
        public int f1605L1l;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f1606L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public float f1607LlLLL;
        public boolean i1;
        public int iI;

        /* renamed from: iI1i丨I, reason: contains not printable characters */
        public boolean f1608iI1iI;
        public int iIi1;
        public boolean iIilII1;
        public int iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f1609iILLL1;

        /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public int f1610iILilI;

        /* renamed from: iiIIi丨11, reason: contains not printable characters */
        public int f1611iiIIi11;

        /* renamed from: ili丨11, reason: contains not printable characters */
        public boolean f1612ili11;

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public int f1613ill;

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public int f1614l1IIi1;
        public iILLL1 l1Lll;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int f1615lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public String f1616lIII;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public int f1617lIlii;
        public float lL;
        public int llI;
        public int llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f1618llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1619lLi1LL;

        /* renamed from: l丨liiI1, reason: contains not printable characters */
        public int f1620lliiI1;

        /* renamed from: l丨丨i11, reason: contains not printable characters */
        public boolean f1621li11;

        /* renamed from: 丨i1丨1i, reason: contains not printable characters */
        public int f1622i11i;

        /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public int f1623iILLl;

        /* renamed from: 丨il, reason: contains not printable characters */
        public int f1624il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public int f1625lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public int f1626l;

        /* renamed from: 丨丨, reason: contains not printable characters */
        public int f1627;

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public float f1628LLlI1;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public float f16291;

        /* renamed from: 丨丨丨丨, reason: contains not printable characters */
        public float f1630;

        public static class IL1Iii {

            /* renamed from: IL1Iii, reason: collision with root package name */
            public static final SparseIntArray f4040IL1Iii;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f4040IL1Iii = sparseIntArray;
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(I1I.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) throws NumberFormatException {
            int i;
            super(context, attributeSet);
            this.f4037IL1Iii = -1;
            this.f4038ILil = -1;
            this.f4036I1I = -1.0f;
            this.f1596IL = -1;
            this.f4039Ilil = -1;
            this.f1619lLi1LL = -1;
            this.f1609iILLL1 = -1;
            this.f1597IiL = -1;
            this.f1606L11I = -1;
            this.f1624il = -1;
            this.ILL = -1;
            this.f1604Ll1 = -1;
            this.f1615lIiI = -1;
            this.f1593ILl = 0;
            this.Lil = 0.0f;
            this.LlLI1 = -1;
            this.f1618llL1ii = -1;
            this.f1617lIlii = -1;
            this.iIi1 = -1;
            this.iIlLiL = -1;
            this.I11li1 = -1;
            this.f1625lL = -1;
            this.I11L = -1;
            this.llliI = -1;
            this.f1626l = -1;
            this.f16291 = 0.5f;
            this.f1607LlLLL = 0.5f;
            this.f1616lIII = null;
            this.LL1IL = 1;
            this.f1599L111 = -1.0f;
            this.f1628LLlI1 = -1.0f;
            this.f1627 = 0;
            this.llI = 0;
            this.f1614l1IIi1 = 0;
            this.f1605L1l = 0;
            this.f1623iILLl = 0;
            this.f1595IIi = 0;
            this.f1601LIll = 0;
            this.f1613ill = 0;
            this.f1630 = 1.0f;
            this.f1598L11 = 1.0f;
            this.f1602LlIl = -1;
            this.f1591IIiI = -1;
            this.f1620lliiI1 = -1;
            this.LLL = false;
            this.f1608iI1iI = false;
            this.f1590I1L11L = true;
            this.f1592ILLIi = true;
            this.f1621li11 = false;
            this.iIilII1 = false;
            this.i1 = false;
            this.f1612ili11 = false;
            this.f1600LIl = -1;
            this.iI = -1;
            this.f1603LlLiLL = -1;
            this.f1594I = -1;
            this.f1611iiIIi11 = -1;
            this.f1610iILilI = -1;
            this.I1 = 0.5f;
            this.l1Lll = new iILLL1();
            this.I1IILIIL = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I1I.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = IL1Iii.f4040IL1Iii.get(index);
                switch (i3) {
                    case 1:
                        this.f1620lliiI1 = typedArrayObtainStyledAttributes.getInt(index, this.f1620lliiI1);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1615lIiI);
                        this.f1615lIiI = resourceId;
                        if (resourceId == -1) {
                            this.f1615lIiI = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f1593ILl = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1593ILl);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.Lil) % 360.0f;
                        this.Lil = f;
                        if (f < 0.0f) {
                            this.Lil = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f4037IL1Iii = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4037IL1Iii);
                        break;
                    case 6:
                        this.f4038ILil = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f4038ILil);
                        break;
                    case 7:
                        this.f4036I1I = typedArrayObtainStyledAttributes.getFloat(index, this.f4036I1I);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1596IL);
                        this.f1596IL = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1596IL = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f4039Ilil);
                        this.f4039Ilil = resourceId3;
                        if (resourceId3 == -1) {
                            this.f4039Ilil = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1619lLi1LL);
                        this.f1619lLi1LL = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1619lLi1LL = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1609iILLL1);
                        this.f1609iILLL1 = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1609iILLL1 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1597IiL);
                        this.f1597IiL = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1597IiL = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1606L11I);
                        this.f1606L11I = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1606L11I = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1624il);
                        this.f1624il = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1624il = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.ILL);
                        this.ILL = resourceId9;
                        if (resourceId9 == -1) {
                            this.ILL = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1604Ll1);
                        this.f1604Ll1 = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1604Ll1 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.LlLI1);
                        this.LlLI1 = resourceId11;
                        if (resourceId11 == -1) {
                            this.LlLI1 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1618llL1ii);
                        this.f1618llL1ii = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1618llL1ii = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1617lIlii);
                        this.f1617lIlii = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1617lIlii = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.iIi1);
                        this.iIi1 = resourceId14;
                        if (resourceId14 == -1) {
                            this.iIi1 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.iIlLiL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.iIlLiL);
                        break;
                    case 22:
                        this.I11li1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I11li1);
                        break;
                    case 23:
                        this.f1625lL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1625lL);
                        break;
                    case 24:
                        this.I11L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I11L);
                        break;
                    case 25:
                        this.llliI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.llliI);
                        break;
                    case 26:
                        this.f1626l = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1626l);
                        break;
                    case 27:
                        this.LLL = typedArrayObtainStyledAttributes.getBoolean(index, this.LLL);
                        break;
                    case 28:
                        this.f1608iI1iI = typedArrayObtainStyledAttributes.getBoolean(index, this.f1608iI1iI);
                        break;
                    case 29:
                        this.f16291 = typedArrayObtainStyledAttributes.getFloat(index, this.f16291);
                        break;
                    case 30:
                        this.f1607LlLLL = typedArrayObtainStyledAttributes.getFloat(index, this.f1607LlLLL);
                        break;
                    case 31:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1614l1IIi1 = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1605L1l = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f1623iILLl = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1623iILLl);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1623iILLl) == -2) {
                                this.f1623iILLl = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f1601LIll = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1601LIll);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1601LIll) == -2) {
                                this.f1601LIll = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f1630 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1630));
                        break;
                    case 36:
                        try {
                            this.f1595IIi = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1595IIi);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1595IIi) == -2) {
                                this.f1595IIi = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f1613ill = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1613ill);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1613ill) == -2) {
                                this.f1613ill = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f1598L11 = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1598L11));
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f1616lIII = string;
                                this.LL1IL = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f1616lIII.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.f1616lIII.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.LL1IL = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.LL1IL = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f1616lIII.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f1616lIII.substring(i);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        String strSubstring3 = this.f1616lIII.substring(i, iIndexOf2);
                                        String strSubstring4 = this.f1616lIII.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                            break;
                                        } else {
                                            try {
                                                float f2 = Float.parseFloat(strSubstring3);
                                                float f3 = Float.parseFloat(strSubstring4);
                                                if (f2 <= 0.0f || f3 <= 0.0f) {
                                                    break;
                                                } else if (this.LL1IL == 1) {
                                                    Math.abs(f3 / f2);
                                                    break;
                                                } else {
                                                    Math.abs(f2 / f3);
                                                    break;
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case 45:
                                this.f1599L111 = typedArrayObtainStyledAttributes.getFloat(index, this.f1599L111);
                                break;
                            case 46:
                                this.f1628LLlI1 = typedArrayObtainStyledAttributes.getFloat(index, this.f1628LLlI1);
                                break;
                            case 47:
                                this.f1627 = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.llI = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f1602LlIl = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1602LlIl);
                                break;
                            case 50:
                                this.f1591IIiI = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1591IIiI);
                                break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            IL1Iii();
        }

        public void IL1Iii() {
            this.iIilII1 = false;
            this.f1590I1L11L = true;
            this.f1592ILLIi = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.LLL) {
                this.f1590I1L11L = false;
                this.f1614l1IIi1 = 1;
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.f1608iI1iI) {
                this.f1592ILLIi = false;
                this.f1605L1l = 1;
            }
            if (i == 0 || i == -1) {
                this.f1590I1L11L = false;
                if (i == 0 && this.f1614l1IIi1 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.LLL = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f1592ILLIi = false;
                if (i2 == 0 && this.f1605L1l == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f1608iI1iI = true;
                }
            }
            if (this.f4036I1I == -1.0f && this.f4037IL1Iii == -1 && this.f4038ILil == -1) {
                return;
            }
            this.iIilII1 = true;
            this.f1590I1L11L = true;
            this.f1592ILLIi = true;
            if (!(this.l1Lll instanceof C0138il)) {
                this.l1Lll = new C0138il();
            }
            ((C0138il) this.l1Lll).m1896ili(this.f1620lliiI1);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4037IL1Iii = -1;
            this.f4038ILil = -1;
            this.f4036I1I = -1.0f;
            this.f1596IL = -1;
            this.f4039Ilil = -1;
            this.f1619lLi1LL = -1;
            this.f1609iILLL1 = -1;
            this.f1597IiL = -1;
            this.f1606L11I = -1;
            this.f1624il = -1;
            this.ILL = -1;
            this.f1604Ll1 = -1;
            this.f1615lIiI = -1;
            this.f1593ILl = 0;
            this.Lil = 0.0f;
            this.LlLI1 = -1;
            this.f1618llL1ii = -1;
            this.f1617lIlii = -1;
            this.iIi1 = -1;
            this.iIlLiL = -1;
            this.I11li1 = -1;
            this.f1625lL = -1;
            this.I11L = -1;
            this.llliI = -1;
            this.f1626l = -1;
            this.f16291 = 0.5f;
            this.f1607LlLLL = 0.5f;
            this.f1616lIII = null;
            this.LL1IL = 1;
            this.f1599L111 = -1.0f;
            this.f1628LLlI1 = -1.0f;
            this.f1627 = 0;
            this.llI = 0;
            this.f1614l1IIi1 = 0;
            this.f1605L1l = 0;
            this.f1623iILLl = 0;
            this.f1595IIi = 0;
            this.f1601LIll = 0;
            this.f1613ill = 0;
            this.f1630 = 1.0f;
            this.f1598L11 = 1.0f;
            this.f1602LlIl = -1;
            this.f1591IIiI = -1;
            this.f1620lliiI1 = -1;
            this.LLL = false;
            this.f1608iI1iI = false;
            this.f1590I1L11L = true;
            this.f1592ILLIi = true;
            this.f1621li11 = false;
            this.iIilII1 = false;
            this.i1 = false;
            this.f1612ili11 = false;
            this.f1600LIl = -1;
            this.iI = -1;
            this.f1603LlLiLL = -1;
            this.f1594I = -1;
            this.f1611iiIIi11 = -1;
            this.f1610iILilI = -1;
            this.I1 = 0.5f;
            this.l1Lll = new iILLL1();
            this.I1IILIIL = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4037IL1Iii = -1;
            this.f4038ILil = -1;
            this.f4036I1I = -1.0f;
            this.f1596IL = -1;
            this.f4039Ilil = -1;
            this.f1619lLi1LL = -1;
            this.f1609iILLL1 = -1;
            this.f1597IiL = -1;
            this.f1606L11I = -1;
            this.f1624il = -1;
            this.ILL = -1;
            this.f1604Ll1 = -1;
            this.f1615lIiI = -1;
            this.f1593ILl = 0;
            this.Lil = 0.0f;
            this.LlLI1 = -1;
            this.f1618llL1ii = -1;
            this.f1617lIlii = -1;
            this.iIi1 = -1;
            this.iIlLiL = -1;
            this.I11li1 = -1;
            this.f1625lL = -1;
            this.I11L = -1;
            this.llliI = -1;
            this.f1626l = -1;
            this.f16291 = 0.5f;
            this.f1607LlLLL = 0.5f;
            this.f1616lIII = null;
            this.LL1IL = 1;
            this.f1599L111 = -1.0f;
            this.f1628LLlI1 = -1.0f;
            this.f1627 = 0;
            this.llI = 0;
            this.f1614l1IIi1 = 0;
            this.f1605L1l = 0;
            this.f1623iILLl = 0;
            this.f1595IIi = 0;
            this.f1601LIll = 0;
            this.f1613ill = 0;
            this.f1630 = 1.0f;
            this.f1598L11 = 1.0f;
            this.f1602LlIl = -1;
            this.f1591IIiI = -1;
            this.f1620lliiI1 = -1;
            this.LLL = false;
            this.f1608iI1iI = false;
            this.f1590I1L11L = true;
            this.f1592ILLIi = true;
            this.f1621li11 = false;
            this.iIilII1 = false;
            this.i1 = false;
            this.f1612ili11 = false;
            this.f1600LIl = -1;
            this.iI = -1;
            this.f1603LlLiLL = -1;
            this.f1594I = -1;
            this.f1611iiIIi11 = -1;
            this.f1610iILilI = -1;
            this.I1 = 0.5f;
            this.l1Lll = new iILLL1();
            this.I1IILIIL = false;
        }
    }
}
