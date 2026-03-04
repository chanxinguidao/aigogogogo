package ILil.Lil.p029IL;

import ILil.p020IiL.p021ILl.LL1IL.I1I;
import ILil.p020IiL.p021ILl.LL1IL.IL;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: RecyclerViewAccessibilityDelegate.java */
/* renamed from: ILil.Lil.I丨L.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI extends ILil.p020IiL.p021ILl.IL1Iii {
    private final IL1Iii mItemDelegate;
    public final RecyclerView mRecyclerView;

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* renamed from: ILil.Lil.I丨L.lIi丨I$IL1Iii */
    public static class IL1Iii extends ILil.p020IiL.p021ILl.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final lIiI f3392IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public Map<View, ILil.p020IiL.p021ILl.IL1Iii> f3393ILil = new WeakHashMap();

        public IL1Iii(lIiI liii) {
            this.f3392IL1Iii = liii;
        }

        public ILil.p020IiL.p021ILl.IL1Iii IL1Iii(View view) {
            return this.f3393ILil.remove(view);
        }

        public void ILil(View view) {
            ILil.p020IiL.p021ILl.IL1Iii iL1IiiILL = iIlLiL.ILL(view);
            if (iL1IiiILL == null || iL1IiiILL == this) {
                return;
            }
            this.f3393ILil.put(view, iL1IiiILL);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            return iL1Iii != null ? iL1Iii.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public IL getAccessibilityNodeProvider(View view) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            return iL1Iii != null ? iL1Iii.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                iL1Iii.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityNodeInfo(View view, I1I i1i) {
            if (this.f3392IL1Iii.shouldIgnore() || this.f3392IL1Iii.mRecyclerView.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, i1i);
                return;
            }
            this.f3392IL1Iii.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, i1i);
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                iL1Iii.onInitializeAccessibilityNodeInfo(view, i1i);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, i1i);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                iL1Iii.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(viewGroup);
            return iL1Iii != null ? iL1Iii.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (this.f3392IL1Iii.shouldIgnore() || this.f3392IL1Iii.mRecyclerView.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                if (iL1Iii.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            return this.f3392IL1Iii.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void sendAccessibilityEvent(View view, int i) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                iL1Iii.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            ILil.p020IiL.p021ILl.IL1Iii iL1Iii = this.f3393ILil.get(view);
            if (iL1Iii != null) {
                iL1Iii.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public lIiI(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        ILil.p020IiL.p021ILl.IL1Iii itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof IL1Iii)) {
            this.mItemDelegate = new IL1Iii(this);
        } else {
            this.mItemDelegate = (IL1Iii) itemDelegate;
        }
    }

    public ILil.p020IiL.p021ILl.IL1Iii getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // ILil.p020IiL.p021ILl.IL1Iii
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // ILil.p020IiL.p021ILl.IL1Iii
    public void onInitializeAccessibilityNodeInfo(View view, I1I i1i) {
        super.onInitializeAccessibilityNodeInfo(view, i1i);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        this.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(i1i);
    }

    @Override // ILil.p020IiL.p021ILl.IL1Iii
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        return this.mRecyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
