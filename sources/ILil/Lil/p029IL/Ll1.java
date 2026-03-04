package ILil.Lil.p029IL;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: PagerSnapHelper.java */
/* renamed from: ILil.Lil.I丨L.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1 extends LlLI1 {

    /* renamed from: Ilil, reason: collision with root package name */
    public ILL f3385Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILL f850IL;

    /* compiled from: PagerSnapHelper.java */
    /* renamed from: ILil.Lil.I丨L.Ll丨1$IL1Iii */
    public class IL1Iii extends IiL {
        public IL1Iii(Context context) {
            super(context);
        }

        @Override // ILil.Lil.p029IL.IiL
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // ILil.Lil.p029IL.IiL
        public int calculateTimeForScrolling(int i) {
            return Math.min(100, super.calculateTimeForScrolling(i));
        }

        @Override // ILil.Lil.p029IL.IiL, androidx.recyclerview.widget.RecyclerView.l
        public void onTargetFound(View view, RecyclerView.C1 c1, RecyclerView.l.IL1Iii iL1Iii) {
            Ll1 ll1 = Ll1.this;
            int[] iArrI1I = ll1.I1I(ll1.f3380IL1Iii.getLayoutManager(), view);
            int i = iArrI1I[0];
            int i2 = iArrI1I[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (iCalculateTimeForDeceleration > 0) {
                iL1Iii.m2515IL(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    @Override // ILil.Lil.p029IL.LlLI1
    public int[] I1I(RecyclerView.LlLI1 llLI1, View view) {
        int[] iArr = new int[2];
        if (llLI1.canScrollHorizontally()) {
            iArr[0] = m1618lIiI(llLI1, view, Lil(llLI1));
        } else {
            iArr[0] = 0;
        }
        if (llLI1.canScrollVertically()) {
            iArr[1] = m1618lIiI(llLI1, view, m1620llL1ii(llLI1));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final View m1617ILl(RecyclerView.LlLI1 llLI1, ILL ill) {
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

    @Override // ILil.Lil.p029IL.LlLI1
    /* renamed from: I丨iL */
    public View mo1611IiL(RecyclerView.LlLI1 llLI1) {
        if (llLI1.canScrollVertically()) {
            return m1617ILl(llLI1, m1620llL1ii(llLI1));
        }
        if (llLI1.canScrollHorizontally()) {
            return m1617ILl(llLI1, Lil(llLI1));
        }
        return null;
    }

    public final ILL Lil(RecyclerView.LlLI1 llLI1) {
        ILL ill = this.f3385Ilil;
        if (ill == null || ill.f3363IL1Iii != llLI1) {
            this.f3385Ilil = ILL.IL1Iii(llLI1);
        }
        return this.f3385Ilil;
    }

    public final ILL LlLI1(RecyclerView.LlLI1 llLI1) {
        if (llLI1.canScrollVertically()) {
            return m1620llL1ii(llLI1);
        }
        if (llLI1.canScrollHorizontally()) {
            return Lil(llLI1);
        }
        return null;
    }

    @Override // ILil.Lil.p029IL.LlLI1
    /* renamed from: L丨1丨1丨I */
    public int mo1613L11I(RecyclerView.LlLI1 llLI1, int i, int i2) {
        ILL illLlLI1;
        int itemCount = llLI1.getItemCount();
        if (itemCount == 0 || (illLlLI1 = LlLI1(llLI1)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int childCount = llLI1.getChildCount();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = llLI1.getChildAt(i5);
            if (childAt != null) {
                int iM1618lIiI = m1618lIiI(llLI1, childAt, illLlLI1);
                if (iM1618lIiI <= 0 && iM1618lIiI > i3) {
                    view2 = childAt;
                    i3 = iM1618lIiI;
                }
                if (iM1618lIiI >= 0 && iM1618lIiI < i4) {
                    view = childAt;
                    i4 = iM1618lIiI;
                }
            }
        }
        boolean zM1619lIlii = m1619lIlii(llLI1, i, i2);
        if (zM1619lIlii && view != null) {
            return llLI1.getPosition(view);
        }
        if (!zM1619lIlii && view2 != null) {
            return llLI1.getPosition(view2);
        }
        if (zM1619lIlii) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = llLI1.getPosition(view) + (iIi1(llLI1) == zM1619lIlii ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean iIi1(RecyclerView.LlLI1 llLI1) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = llLI1.getItemCount();
        if (!(llLI1 instanceof RecyclerView.l.ILil) || (pointFComputeScrollVectorForPosition = ((RecyclerView.l.ILil) llLI1).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final int m1618lIiI(RecyclerView.LlLI1 llLI1, View view, ILL ill) {
        return (ill.mo1555iILLL1(view) + (ill.Ilil(view) / 2)) - (ill.mo1556lIiI() + (ill.mo1550ILl() / 2));
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m1619lIlii(RecyclerView.LlLI1 llLI1, int i, int i2) {
        return llLI1.canScrollHorizontally() ? i > 0 : i2 > 0;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final ILL m1620llL1ii(RecyclerView.LlLI1 llLI1) {
        ILL ill = this.f850IL;
        if (ill == null || ill.f3363IL1Iii != llLI1) {
            this.f850IL = ILL.I1I(llLI1);
        }
        return this.f850IL;
    }

    @Override // ILil.Lil.p029IL.LlLI1
    /* renamed from: l丨Li1LL */
    public IiL mo1615lLi1LL(RecyclerView.LlLI1 llLI1) {
        if (llLI1 instanceof RecyclerView.l.ILil) {
            return new IL1Iii(this.f3380IL1Iii.getContext());
        }
        return null;
    }
}
