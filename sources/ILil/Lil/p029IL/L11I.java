package ILil.Lil.p029IL;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LinearSnapHelper.java */
/* renamed from: ILil.Lil.I丨L.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I extends LlLI1 {

    /* renamed from: Ilil, reason: collision with root package name */
    public ILL f3387Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILL f851IL;

    @Override // ILil.Lil.p029IL.LlLI1
    public int[] I1I(RecyclerView.LlLI1 llLI1, View view) {
        int[] iArr = new int[2];
        if (llLI1.canScrollHorizontally()) {
            iArr[0] = m1621ILl(llLI1, view, m1624llL1ii(llLI1));
        } else {
            iArr[0] = 0;
        }
        if (llLI1.canScrollVertically()) {
            iArr[1] = m1621ILl(llLI1, view, m1623lIlii(llLI1));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m1621ILl(RecyclerView.LlLI1 llLI1, View view, ILL ill) {
        return (ill.mo1555iILLL1(view) + (ill.Ilil(view) / 2)) - (ill.mo1556lIiI() + (ill.mo1550ILl() / 2));
    }

    @Override // ILil.Lil.p029IL.LlLI1
    /* renamed from: I丨iL */
    public View mo1611IiL(RecyclerView.LlLI1 llLI1) {
        if (llLI1.canScrollVertically()) {
            return LlLI1(llLI1, m1623lIlii(llLI1));
        }
        if (llLI1.canScrollHorizontally()) {
            return LlLI1(llLI1, m1624llL1ii(llLI1));
        }
        return null;
    }

    public final int Lil(RecyclerView.LlLI1 llLI1, ILL ill, int i, int i2) {
        int[] iArrM1610IL = m1610IL(i, i2);
        float fM1622lIiI = m1622lIiI(llLI1, ill);
        if (fM1622lIiI <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrM1610IL[0]) > Math.abs(iArrM1610IL[1]) ? iArrM1610IL[0] : iArrM1610IL[1]) / fM1622lIiI);
    }

    public final View LlLI1(RecyclerView.LlLI1 llLI1, ILL ill) {
        int childCount = llLI1.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iMo1556lIiI = ill.mo1556lIiI() + (ill.mo1550ILl() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = llLI1.getChildAt(i2);
            int iAbs = Math.abs((ill.mo1555iILLL1(childAt) + (ill.Ilil(childAt) / 2)) - iMo1556lIiI);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ILil.Lil.p029IL.LlLI1
    /* renamed from: L丨1丨1丨I */
    public int mo1613L11I(RecyclerView.LlLI1 llLI1, int i, int i2) {
        int itemCount;
        View viewMo1611IiL;
        int position;
        int i3;
        PointF pointFComputeScrollVectorForPosition;
        int iLil;
        int iLil2;
        if (!(llLI1 instanceof RecyclerView.l.ILil) || (itemCount = llLI1.getItemCount()) == 0 || (viewMo1611IiL = mo1611IiL(llLI1)) == null || (position = llLI1.getPosition(viewMo1611IiL)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.l.ILil) llLI1).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (llLI1.canScrollHorizontally()) {
            iLil = Lil(llLI1, m1624llL1ii(llLI1), i, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iLil = -iLil;
            }
        } else {
            iLil = 0;
        }
        if (llLI1.canScrollVertically()) {
            iLil2 = Lil(llLI1, m1623lIlii(llLI1), 0, i2);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iLil2 = -iLil2;
            }
        } else {
            iLil2 = 0;
        }
        if (llLI1.canScrollVertically()) {
            iLil = iLil2;
        }
        if (iLil == 0) {
            return -1;
        }
        int i4 = position + iLil;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= itemCount ? i3 : i5;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final float m1622lIiI(RecyclerView.LlLI1 llLI1, ILL ill) {
        int childCount = llLI1.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = llLI1.getChildAt(i3);
            int position = llLI1.getPosition(childAt);
            if (position != -1) {
                if (position < i) {
                    view = childAt;
                    i = position;
                }
                if (position > i2) {
                    view2 = childAt;
                    i2 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(ill.mo1551IL(view), ill.mo1551IL(view2)) - Math.min(ill.mo1555iILLL1(view), ill.mo1555iILLL1(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i2 - i) + 1);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final ILL m1623lIlii(RecyclerView.LlLI1 llLI1) {
        ILL ill = this.f851IL;
        if (ill == null || ill.f3363IL1Iii != llLI1) {
            this.f851IL = ILL.I1I(llLI1);
        }
        return this.f851IL;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final ILL m1624llL1ii(RecyclerView.LlLI1 llLI1) {
        ILL ill = this.f3387Ilil;
        if (ill == null || ill.f3363IL1Iii != llLI1) {
            this.f3387Ilil = ILL.IL1Iii(llLI1);
        }
        return this.f3387Ilil;
    }
}
