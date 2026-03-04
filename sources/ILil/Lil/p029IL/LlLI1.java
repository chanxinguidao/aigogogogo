package ILil.Lil.p029IL;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SnapHelper.java */
/* loaded from: classes.dex */
public abstract class LlLI1 extends RecyclerView.lIlii {

    /* renamed from: I1I, reason: collision with root package name */
    public final RecyclerView.iIlLiL f3379I1I = new IL1Iii();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public RecyclerView f3380IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Scroller f3381ILil;

    /* compiled from: SnapHelper.java */
    public class IL1Iii extends RecyclerView.iIlLiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3382IL1Iii = false;

        public IL1Iii() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.iIlLiL
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.f3382IL1Iii) {
                this.f3382IL1Iii = false;
                LlLI1.this.m1612Ll1();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.iIlLiL
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3382IL1Iii = true;
        }
    }

    /* compiled from: SnapHelper.java */
    public class ILil extends IiL {
        public ILil(Context context) {
            super(context);
        }

        @Override // ILil.Lil.p029IL.IiL
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // ILil.Lil.p029IL.IiL, androidx.recyclerview.widget.RecyclerView.l
        public void onTargetFound(View view, RecyclerView.C1 c1, RecyclerView.l.IL1Iii iL1Iii) {
            LlLI1 llLI1 = LlLI1.this;
            RecyclerView recyclerView = llLI1.f3380IL1Iii;
            if (recyclerView == null) {
                return;
            }
            int[] iArrI1I = llLI1.I1I(recyclerView.getLayoutManager(), view);
            int i = iArrI1I[0];
            int i2 = iArrI1I[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (iCalculateTimeForDeceleration > 0) {
                iL1Iii.m2515IL(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    public abstract int[] I1I(RecyclerView.LlLI1 llLI1, View view);

    @Override // androidx.recyclerview.widget.RecyclerView.lIlii
    public boolean IL1Iii(int i, int i2) {
        RecyclerView.LlLI1 layoutManager = this.f3380IL1Iii.getLayoutManager();
        if (layoutManager == null || this.f3380IL1Iii.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3380IL1Iii.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && ILL(layoutManager, i, i2);
    }

    public final boolean ILL(RecyclerView.LlLI1 llLI1, int i, int i2) {
        RecyclerView.l lVarIlil;
        int iMo1613L11I;
        if (!(llLI1 instanceof RecyclerView.l.ILil) || (lVarIlil = Ilil(llLI1)) == null || (iMo1613L11I = mo1613L11I(llLI1, i, i2)) == -1) {
            return false;
        }
        lVarIlil.setTargetPosition(iMo1613L11I);
        llLI1.startSmoothScroll(lVarIlil);
        return true;
    }

    public void ILil(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f3380IL1Iii;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m1614iILLL1();
        }
        this.f3380IL1Iii = recyclerView;
        if (recyclerView != null) {
            m1616il();
            this.f3381ILil = new Scroller(this.f3380IL1Iii.getContext(), new DecelerateInterpolator());
            m1612Ll1();
        }
    }

    public RecyclerView.l Ilil(RecyclerView.LlLI1 llLI1) {
        return mo1615lLi1LL(llLI1);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int[] m1610IL(int i, int i2) {
        this.f3381ILil.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f3381ILil.getFinalX(), this.f3381ILil.getFinalY()};
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public abstract View mo1611IiL(RecyclerView.LlLI1 llLI1);

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1612Ll1() {
        RecyclerView.LlLI1 layoutManager;
        View viewMo1611IiL;
        RecyclerView recyclerView = this.f3380IL1Iii;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo1611IiL = mo1611IiL(layoutManager)) == null) {
            return;
        }
        int[] iArrI1I = I1I(layoutManager, viewMo1611IiL);
        if (iArrI1I[0] == 0 && iArrI1I[1] == 0) {
            return;
        }
        this.f3380IL1Iii.smoothScrollBy(iArrI1I[0], iArrI1I[1]);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract int mo1613L11I(RecyclerView.LlLI1 llLI1, int i, int i2);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1614iILLL1() {
        this.f3380IL1Iii.removeOnScrollListener(this.f3379I1I);
        this.f3380IL1Iii.setOnFlingListener(null);
    }

    @Deprecated
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public IiL mo1615lLi1LL(RecyclerView.LlLI1 llLI1) {
        if (llLI1 instanceof RecyclerView.l.ILil) {
            return new ILil(this.f3380IL1Iii.getContext());
        }
        return null;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m1616il() throws IllegalStateException {
        if (this.f3380IL1Iii.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f3380IL1Iii.addOnScrollListener(this.f3379I1I);
        this.f3380IL1Iii.setOnFlingListener(this);
    }
}
