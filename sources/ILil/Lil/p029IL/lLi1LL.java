package ILil.Lil.p029IL;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* compiled from: GapWorker.java */
/* renamed from: ILil.Lil.I丨L.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class lLi1LL implements Runnable {

    /* renamed from: I1I, reason: collision with root package name */
    public long f3405I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public ArrayList<RecyclerView> f3406ILil = new ArrayList<>();

    /* renamed from: Ilil, reason: collision with root package name */
    public ArrayList<I1I> f3407Ilil = new ArrayList<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public long f861IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final ThreadLocal<lLi1LL> f860lLi1LL = new ThreadLocal<>();

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Comparator<I1I> f859iILLL1 = new IL1Iii();

    /* compiled from: GapWorker.java */
    /* renamed from: ILil.Lil.I丨L.l丨Li1LL$I1I */
    public static class I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3408I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3409IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3410ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3411Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public RecyclerView f862IL;

        public void IL1Iii() {
            this.f3409IL1Iii = false;
            this.f3410ILil = 0;
            this.f3408I1I = 0;
            this.f862IL = null;
            this.f3411Ilil = 0;
        }
    }

    /* compiled from: GapWorker.java */
    /* renamed from: ILil.Lil.I丨L.l丨Li1LL$IL1Iii */
    public static class IL1Iii implements Comparator<I1I> {
        @Override // java.util.Comparator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(I1I i1i, I1I i1i2) {
            RecyclerView recyclerView = i1i.f862IL;
            if ((recyclerView == null) != (i1i2.f862IL == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = i1i.f3409IL1Iii;
            if (z != i1i2.f3409IL1Iii) {
                return z ? -1 : 1;
            }
            int i = i1i2.f3410ILil - i1i.f3410ILil;
            if (i != 0) {
                return i;
            }
            int i2 = i1i.f3408I1I - i1i2.f3408I1I;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    /* renamed from: ILil.Lil.I丨L.l丨Li1LL$ILil */
    public static class ILil implements RecyclerView.LlLI1.I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public int[] f3412I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3413IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3414ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f863IL;

        public void I1I(RecyclerView recyclerView, boolean z) {
            this.f863IL = 0;
            int[] iArr = this.f3412I1I;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LlLI1 llLI1 = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || llLI1 == null || !llLI1.isItemPrefetchEnabled()) {
                return;
            }
            if (z) {
                if (!recyclerView.mAdapterHelper.LlLI1()) {
                    llLI1.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                llLI1.collectAdjacentPrefetchPositions(this.f3413IL1Iii, this.f3414ILil, recyclerView.mState, this);
            }
            int i = this.f863IL;
            if (i > llLI1.mPrefetchMaxCountObserved) {
                llLI1.mPrefetchMaxCountObserved = i;
                llLI1.mPrefetchMaxObservedInInitialPrefetch = z;
                recyclerView.mRecycler.m2491IIi();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LlLI1.I1I
        public void IL1Iii(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f863IL * 2;
            int[] iArr = this.f3412I1I;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3412I1I = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.f3412I1I = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3412I1I;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.f863IL++;
        }

        public void ILil() {
            int[] iArr = this.f3412I1I;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f863IL = 0;
        }

        public void Ilil(int i, int i2) {
            this.f3413IL1Iii = i;
            this.f3414ILil = i2;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean m1644IL(int i) {
            if (this.f3412I1I != null) {
                int i2 = this.f863IL * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3412I1I[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static boolean Ilil(RecyclerView recyclerView, int i) {
        int iM1571il = recyclerView.mChildHelper.m1571il();
        for (int i2 = 0; i2 < iM1571il; i2++) {
            RecyclerView.LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m1565L11I(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    public final void I1I(I1I i1i, long j) {
        RecyclerView.LL1IL ll1ilM1640L11I = m1640L11I(i1i.f862IL, i1i.f3411Ilil, i1i.f3409IL1Iii ? RecyclerView.FOREVER_NS : j);
        if (ll1ilM1640L11I == null || ll1ilM1640L11I.mNestedRecyclerView == null || !ll1ilM1640L11I.isBound() || ll1ilM1640L11I.isInvalid()) {
            return;
        }
        m1639IiL(ll1ilM1640L11I.mNestedRecyclerView.get(), j);
    }

    public void IL1Iii(RecyclerView recyclerView) {
        this.f3406ILil.add(recyclerView);
    }

    public final void ILil() {
        I1I i1i;
        int size = this.f3406ILil.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3406ILil.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.I1I(recyclerView, false);
                i += recyclerView.mPrefetchRegistry.f863IL;
            }
        }
        this.f3407Ilil.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3406ILil.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                ILil iLil = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(iLil.f3413IL1Iii) + Math.abs(iLil.f3414ILil);
                for (int i5 = 0; i5 < iLil.f863IL * 2; i5 += 2) {
                    if (i3 >= this.f3407Ilil.size()) {
                        i1i = new I1I();
                        this.f3407Ilil.add(i1i);
                    } else {
                        i1i = this.f3407Ilil.get(i3);
                    }
                    int[] iArr = iLil.f3412I1I;
                    int i6 = iArr[i5 + 1];
                    i1i.f3409IL1Iii = i6 <= iAbs;
                    i1i.f3410ILil = iAbs;
                    i1i.f3408I1I = i6;
                    i1i.f862IL = recyclerView2;
                    i1i.f3411Ilil = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f3407Ilil, f859iILLL1);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1638IL(long j) {
        for (int i = 0; i < this.f3407Ilil.size(); i++) {
            I1I i1i = this.f3407Ilil.get(i);
            if (i1i.f862IL == null) {
                return;
            }
            I1I(i1i, j);
            i1i.IL1Iii();
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m1639IiL(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m1571il() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        ILil iLil = recyclerView.mPrefetchRegistry;
        iLil.I1I(recyclerView, true);
        if (iLil.f863IL != 0) {
            try {
                ILil.p020IiL.p028il.IL1Iii.IL1Iii(RecyclerView.TRACE_NESTED_PREFETCH_TAG);
                recyclerView.mState.m2518lLi1LL(recyclerView.mAdapter);
                for (int i = 0; i < iLil.f863IL * 2; i += 2) {
                    m1640L11I(recyclerView, iLil.f3412I1I[i], j);
                }
            } finally {
                ILil.p020IiL.p028il.IL1Iii.ILil();
            }
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final RecyclerView.LL1IL m1640L11I(RecyclerView recyclerView, int i, long j) {
        if (Ilil(recyclerView, i)) {
            return null;
        }
        RecyclerView.lL lLVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.LL1IL ll1ilM2497L1l = lLVar.m2497L1l(i, false, j);
            if (ll1ilM2497L1l != null) {
                if (!ll1ilM2497L1l.isBound() || ll1ilM2497L1l.isInvalid()) {
                    lLVar.IL1Iii(ll1ilM2497L1l, false);
                } else {
                    lLVar.m2504lIII(ll1ilM2497L1l.itemView);
                }
            }
            return ll1ilM2497L1l;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1641iILLL1(long j) {
        ILil();
        m1638IL(j);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1642lLi1LL(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3405I1I == 0) {
            this.f3405I1I = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.Ilil(i, i2);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ILil.p020IiL.p028il.IL1Iii.IL1Iii(RecyclerView.TRACE_PREFETCH_TAG);
            if (!this.f3406ILil.isEmpty()) {
                int size = this.f3406ILil.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3406ILil.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m1641iILLL1(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f861IL);
                }
            }
        } finally {
            this.f3405I1I = 0L;
            ILil.p020IiL.p028il.IL1Iii.ILil();
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1643il(RecyclerView recyclerView) {
        this.f3406ILil.remove(recyclerView);
    }
}
