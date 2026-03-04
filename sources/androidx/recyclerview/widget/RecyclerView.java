package androidx.recyclerview.widget;

import ILil.Lil.p029IL.IL1Iii;
import ILil.Lil.p029IL.ILil;
import ILil.Lil.p029IL.lIiI;
import ILil.Lil.p029IL.lIlii;
import ILil.Lil.p029IL.lLi1LL;
import ILil.Lil.p029IL.llL1ii;
import ILil.p020IiL.p021ILl.InterfaceC0122il;
import ILil.p020IiL.p021ILl.LL1IL.I1I;
import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import com.google.android.flexbox.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.opencv.calib3d.Calib3d;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0122il {
    public static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
    public static final boolean ALLOW_THREAD_GAP_WORK;
    public static final boolean DEBUG = false;
    public static final int DEFAULT_ORIENTATION = 1;
    public static final boolean DISPATCH_TEMP_DETACH = false;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION;
    public static final boolean FORCE_INVALIDATE_DISPLAY_LIST;
    public static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    public static final int MAX_SCROLL_DURATION = 2000;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    public static final boolean POST_UPDATES_ON_ANIMATION;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    public static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    public static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    public static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    public static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    public static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    public static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    public static final Interpolator sQuinticInterpolator;
    public ILil.Lil.p029IL.lIiI mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    public IiL mAdapter;
    public ILil.Lil.p029IL.IL1Iii mAdapterHelper;
    public boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private ILL mChildDrawingOrderCallback;
    public ILil.Lil.p029IL.ILil mChildHelper;
    public boolean mClipToPadding;
    public boolean mDataSetHasChangedAfterLayout;
    public boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private Ll1 mEdgeEffectFactory;
    public boolean mEnableFastScroller;
    public boolean mFirstLayoutComplete;
    public ILil.Lil.p029IL.lLi1LL mGapWorker;
    public boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private iIi1 mInterceptingOnItemTouchListener;
    public boolean mIsAttached;
    public lIiI mItemAnimator;
    private lIiI.ILil mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    public final ArrayList<Lil> mItemDecorations;
    public boolean mItemsAddedOrRemoved;
    public boolean mItemsChanged;
    private int mLastTouchX;
    private int mLastTouchY;
    public LlLI1 mLayout;
    private int mLayoutOrScrollCounter;
    public boolean mLayoutSuppressed;
    public boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final llliI mObserver;
    private List<llL1ii> mOnChildAttachStateListeners;
    private lIlii mOnFlingListener;
    private final ArrayList<iIi1> mOnItemTouchListeners;
    public final List<LL1IL> mPendingAccessibilityImportanceChange;
    private SavedState mPendingSavedState;
    public boolean mPostedAnimatorRunner;
    public lLi1LL.ILil mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    public final lL mRecycler;
    public I11L mRecyclerListener;
    public final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private iIlLiL mScrollListener;
    private List<iIlLiL> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private ILil.p020IiL.p021ILl.ILL mScrollingChildHelper;
    public final C1 mState;
    public final Rect mTempRect;
    private final Rect mTempRect2;
    public final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    public final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    public final RunnableC0152lIII mViewFlinger;
    private final lIlii.ILil mViewInfoProcessCallback;
    public final ILil.Lil.p029IL.lIlii mViewInfoStore;

    public interface I11L {
        void IL1Iii(LL1IL ll1il);
    }

    public static class I11li1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public SparseArray<IL1Iii> f4170IL1Iii = new SparseArray<>();

        /* renamed from: ILil, reason: collision with root package name */
        public int f4171ILil = 0;

        public static class IL1Iii {

            /* renamed from: IL1Iii, reason: collision with root package name */
            public final ArrayList<LL1IL> f4173IL1Iii = new ArrayList<>();

            /* renamed from: ILil, reason: collision with root package name */
            public int f4174ILil = 5;

            /* renamed from: I1I, reason: collision with root package name */
            public long f4172I1I = 0;

            /* renamed from: I丨L, reason: contains not printable characters */
            public long f1785IL = 0;
        }

        public void I1I() {
            this.f4171ILil--;
        }

        public void IL1Iii() {
            this.f4171ILil++;
        }

        public boolean ILL(int i, long j, long j2) {
            long j3 = m2471iILLL1(i).f1785IL;
            return j3 == 0 || j + j3 < j2;
        }

        public void ILil() {
            for (int i = 0; i < this.f4170IL1Iii.size(); i++) {
                this.f4170IL1Iii.valueAt(i).f4173IL1Iii.clear();
            }
        }

        public void Ilil(int i, long j) {
            IL1Iii iL1IiiM2471iILLL1 = m2471iILLL1(i);
            iL1IiiM2471iILLL1.f4172I1I = m2473il(iL1IiiM2471iILLL1.f4172I1I, j);
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2467IL(int i, long j) {
            IL1Iii iL1IiiM2471iILLL1 = m2471iILLL1(i);
            iL1IiiM2471iILLL1.f1785IL = m2473il(iL1IiiM2471iILLL1.f1785IL, j);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m2468IiL(IiL iiL, IiL iiL2, boolean z) {
            if (iiL != null) {
                I1I();
            }
            if (!z && this.f4171ILil == 0) {
                ILil();
            }
            if (iiL2 != null) {
                IL1Iii();
            }
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public boolean m2469Ll1(int i, long j, long j2) {
            long j3 = m2471iILLL1(i).f4172I1I;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m2470L11I(LL1IL ll1il) {
            int itemViewType = ll1il.getItemViewType();
            ArrayList<LL1IL> arrayList = m2471iILLL1(itemViewType).f4173IL1Iii;
            if (this.f4170IL1Iii.get(itemViewType).f4174ILil <= arrayList.size()) {
                return;
            }
            ll1il.resetInternal();
            arrayList.add(ll1il);
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final IL1Iii m2471iILLL1(int i) {
            IL1Iii iL1Iii = this.f4170IL1Iii.get(i);
            if (iL1Iii != null) {
                return iL1Iii;
            }
            IL1Iii iL1Iii2 = new IL1Iii();
            this.f4170IL1Iii.put(i, iL1Iii2);
            return iL1Iii2;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public LL1IL m2472lLi1LL(int i) {
            IL1Iii iL1Iii = this.f4170IL1Iii.get(i);
            if (iL1Iii == null || iL1Iii.f4173IL1Iii.isEmpty()) {
                return null;
            }
            ArrayList<LL1IL> arrayList = iL1Iii.f4173IL1Iii;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public long m2473il(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }
    }

    public static class I1I implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.mIsAttached) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.mLayoutSuppressed) {
                recyclerView2.mLayoutWasDefered = true;
            } else {
                recyclerView2.consumePendingUpdateOperations();
            }
        }
    }

    public interface ILL {
        int IL1Iii(int i, int i2);
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lIiI liii = RecyclerView.this.mItemAnimator;
            if (liii != null) {
                liii.I11li1();
            }
            RecyclerView.this.mPostedAnimatorRunner = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C0151ILl implements lIiI.ILil {
        public C0151ILl() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.lIiI.ILil
        public void IL1Iii(LL1IL ll1il) {
            ll1il.setIsRecyclable(true);
            if (ll1il.mShadowedHolder != null && ll1il.mShadowingHolder == null) {
                ll1il.mShadowedHolder = null;
            }
            ll1il.mShadowingHolder = null;
            if (ll1il.shouldBeKeptAsChild() || RecyclerView.this.removeAnimatingView(ll1il.itemView) || !ll1il.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(ll1il.itemView, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$I丨L, reason: invalid class name */
    public class IL implements lIlii.ILil {
        public IL() {
        }

        @Override // ILil.Lil.p029IL.lIlii.ILil
        public void I1I(LL1IL ll1il, lIiI.I1I i1i, lIiI.I1I i1i2) {
            RecyclerView.this.mRecycler.m2508iILLl(ll1il);
            RecyclerView.this.animateDisappearance(ll1il, i1i, i1i2);
        }

        @Override // ILil.Lil.p029IL.lIlii.ILil
        public void IL1Iii(LL1IL ll1il) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mLayout.removeAndRecycleView(ll1il.itemView, recyclerView.mRecycler);
        }

        @Override // ILil.Lil.p029IL.lIlii.ILil
        public void ILil(LL1IL ll1il, lIiI.I1I i1i, lIiI.I1I i1i2) {
            RecyclerView.this.animateAppearance(ll1il, i1i, i1i2);
        }

        @Override // ILil.Lil.p029IL.lIlii.ILil
        /* renamed from: I丨L */
        public void mo1635IL(LL1IL ll1il, lIiI.I1I i1i, lIiI.I1I i1i2) {
            ll1il.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mDataSetHasChangedAfterLayout) {
                if (recyclerView.mItemAnimator.ILil(ll1il, ll1il, i1i, i1i2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            } else if (recyclerView.mItemAnimator.mo1595IL(ll1il, i1i, i1i2)) {
                RecyclerView.this.postAnimationRunner();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$I丨iL, reason: invalid class name */
    public static abstract class IiL<VH extends LL1IL> {
        private final L11I mObservable = new L11I();
        private boolean mHasStableIds = false;

        public final void bindViewHolder(VH vh, int i) {
            vh.mPosition = i;
            if (hasStableIds()) {
                vh.mItemId = getItemId(i);
            }
            vh.setFlags(1, 519);
            ILil.p020IiL.p028il.IL1Iii.IL1Iii(RecyclerView.TRACE_BIND_VIEW_TAG);
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).f4179I1I = true;
            }
            ILil.p020IiL.p028il.IL1Iii.ILil();
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                ILil.p020IiL.p028il.IL1Iii.IL1Iii(RecyclerView.TRACE_CREATE_VIEW_TAG);
                VH vh = (VH) onCreateViewHolder(viewGroup, i);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i;
                return vh;
            } finally {
                ILil.p020IiL.p028il.IL1Iii.ILil();
            }
        }

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public final boolean hasObservers() {
            return this.mObservable.IL1Iii();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.ILil();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m2475IL(i, 1);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m2477lLi1LL(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.I1I(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m2475IL(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m2477lLi1LL(i, i2);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m2476iILLL1(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m2476iILLL1(i, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void registerAdapterDataObserver(AbstractC0153il abstractC0153il) {
            this.mObservable.registerObserver(abstractC0153il);
        }

        public void setHasStableIds(boolean z) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z;
        }

        public void unregisterAdapterDataObserver(AbstractC0153il abstractC0153il) {
            this.mObservable.unregisterObserver(abstractC0153il);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.Ilil(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.Ilil(i, i2, obj);
        }
    }

    public static abstract class LL1IL {
        public static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        public static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        public static final int FLAG_BOUND = 1;
        public static final int FLAG_IGNORE = 128;
        public static final int FLAG_INVALID = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_NOT_RECYCLABLE = 16;
        public static final int FLAG_REMOVED = 8;
        public static final int FLAG_RETURNED_FROM_SCRAP = 32;
        public static final int FLAG_TMP_DETACHED = 256;
        public static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        public static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        public int mFlags;
        public WeakReference<RecyclerView> mNestedRecyclerView;
        public RecyclerView mOwnerRecyclerView;
        public int mPosition = -1;
        public int mOldPosition = -1;
        public long mItemId = -1;
        public int mItemViewType = -1;
        public int mPreLayoutPosition = -1;
        public LL1IL mShadowedHolder = null;
        public LL1IL mShadowingHolder = null;
        public List<Object> mPayloads = null;
        public List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        public lL mScrapContainer = null;
        public boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        public int mPendingAccessibilityState = -1;

        public LL1IL(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && ILil.p020IiL.p021ILl.iIlLiL.m1310ill(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionFor(this);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !ILil.p020IiL.p021ILl.iIlLiL.m1310ill(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).f4179I1I = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = ILil.p020IiL.p021ILl.iIlLiL.I11L(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        public final void setIsRecyclable(boolean z) {
            int i = this.mIsRecyclableCount;
            int i2 = z ? i - 1 : i + 1;
            this.mIsRecyclableCount = i2;
            if (i2 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.mFlags |= 16;
            } else if (z && i2 == 0) {
                this.mFlags &= -17;
            }
        }

        public void setScrapContainer(lL lLVar, boolean z) {
            this.mScrapContainer = lLVar;
            this.mInChangeScrap = z;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public void unScrap() {
            this.mScrapContainer.m2508iILLl(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    public static abstract class Lil {
        @Deprecated
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, C1 c1) {
            onDraw(canvas, recyclerView);
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, C1 c1) {
            onDrawOver(canvas, recyclerView);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C1 c1) {
            getItemOffsets(rect, ((LayoutParams) view.getLayoutParams()).IL1Iii(), recyclerView);
        }
    }

    public static abstract class LlLI1 {
        public boolean mAutoMeasure;
        public ILil.Lil.p029IL.ILil mChildHelper;
        private int mHeight;
        private int mHeightMode;
        public ILil.Lil.p029IL.llL1ii mHorizontalBoundCheck;
        private final llL1ii.ILil mHorizontalBoundCheckCallback;
        public boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        public int mPrefetchMaxCountObserved;
        public boolean mPrefetchMaxObservedInInitialPrefetch;
        public RecyclerView mRecyclerView;
        public boolean mRequestedSimpleAnimations;
        public l mSmoothScroller;
        public ILil.Lil.p029IL.llL1ii mVerticalBoundCheck;
        private final llL1ii.ILil mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        public interface I1I {
            void IL1Iii(int i, int i2);
        }

        public class IL1Iii implements llL1ii.ILil {
            public IL1Iii() {
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int I1I() {
                return LlLI1.this.getPaddingLeft();
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public View IL1Iii(int i) {
                return LlLI1.this.getChildAt(i);
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int ILil(View view) {
                return LlLI1.this.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int Ilil(View view) {
                return LlLI1.this.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            /* renamed from: I丨L */
            public int mo1637IL() {
                return LlLI1.this.getWidth() - LlLI1.this.getPaddingRight();
            }
        }

        public class ILil implements llL1ii.ILil {
            public ILil() {
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int I1I() {
                return LlLI1.this.getPaddingTop();
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public View IL1Iii(int i) {
                return LlLI1.this.getChildAt(i);
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int ILil(View view) {
                return LlLI1.this.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            public int Ilil(View view) {
                return LlLI1.this.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }

            @Override // ILil.Lil.p029IL.llL1ii.ILil
            /* renamed from: I丨L */
            public int mo1637IL() {
                return LlLI1.this.getHeight() - LlLI1.this.getPaddingBottom();
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LlLI1$I丨L, reason: invalid class name */
        public static class IL {

            /* renamed from: I1I, reason: collision with root package name */
            public boolean f4184I1I;

            /* renamed from: IL1Iii, reason: collision with root package name */
            public int f4185IL1Iii;

            /* renamed from: ILil, reason: collision with root package name */
            public int f4186ILil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public boolean f1787IL;
        }

        public LlLI1() {
            IL1Iii iL1Iii = new IL1Iii();
            this.mHorizontalBoundCheckCallback = iL1Iii;
            ILil iLil = new ILil();
            this.mVerticalBoundCheckCallback = iLil;
            this.mHorizontalBoundCheck = new ILil.Lil.p029IL.llL1ii(iL1Iii);
            this.mVerticalBoundCheck = new ILil.Lil.p029IL.llL1ii(iLil);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View view, int i, boolean z) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.ILil(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.LlLI1(childViewHolderInt);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.I1I(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int iM1567lIiI = this.mChildHelper.m1567lIiI(view);
                if (i == -1) {
                    i = this.mChildHelper.m1566iILLL1();
                }
                if (iM1567lIiI == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                }
                if (iM1567lIiI != i) {
                    this.mRecyclerView.mLayout.moveView(iM1567lIiI, i);
                }
            } else {
                this.mChildHelper.IL1Iii(view, i, false);
                layoutParams.f4179I1I = true;
                l lVar = this.mSmoothScroller;
                if (lVar != null && lVar.isRunning()) {
                    this.mSmoothScroller.onChildAttachedToWindow(view);
                }
            }
            if (layoutParams.f1786IL) {
                childViewHolderInt.itemView.invalidate();
                layoutParams.f1786IL = false;
            }
        }

        public static int chooseSize(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        private void detachViewInternal(int i, View view) {
            this.mChildHelper.m1562IL(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
        @java.lang.Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
            /*
                int r1 = r1 - r2
                r2 = 0
                int r1 = java.lang.Math.max(r2, r1)
                r0 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto Lf
                if (r3 < 0) goto Ld
                goto L11
            Ld:
                r3 = 0
                goto L21
            Lf:
                if (r3 < 0) goto L14
            L11:
                r2 = 1073741824(0x40000000, float:2.0)
                goto L21
            L14:
                r4 = -1
                if (r3 != r4) goto L1b
                r2 = 1073741824(0x40000000, float:2.0)
            L19:
                r3 = r1
                goto L21
            L1b:
                r4 = -2
                if (r3 != r4) goto Ld
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L19
            L21:
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.LlLI1.getChildMeasureSpec(int, int, int, boolean):int");
        }

        private int[] getChildRectangleOnScreenScrollAmount(View view, Rect rect) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - paddingLeft;
            int iMin = Math.min(0, i);
            int i2 = top - paddingTop;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - width;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        public static IL getProperties(Context context, AttributeSet attributeSet, int i, int i2) {
            IL il = new IL();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILil.Lil.I1I.RecyclerView, i, i2);
            il.f4185IL1Iii = typedArrayObtainStyledAttributes.getInt(ILil.Lil.I1I.RecyclerView_android_orientation, 1);
            il.f4186ILil = typedArrayObtainStyledAttributes.getInt(ILil.Lil.I1I.RecyclerView_spanCount, 1);
            il.f4184I1I = typedArrayObtainStyledAttributes.getBoolean(ILil.Lil.I1I.RecyclerView_reverseLayout, false);
            il.f1787IL = typedArrayObtainStyledAttributes.getBoolean(ILil.Lil.I1I.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return il;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i < width && rect.right - i > paddingLeft && rect.top - i2 < height && rect.bottom - i2 > paddingTop;
        }

        private static boolean isMeasurementUpToDate(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        private void scrapOrRecycleView(lL lLVar, int i, View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.shouldIgnore()) {
                return;
            }
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.hasStableIds()) {
                removeViewAt(i);
                lLVar.LL1IL(childViewHolderInt);
            } else {
                detachViewAt(i);
                lLVar.m2494L111(view);
                this.mRecyclerView.mViewInfoStore.ILL(childViewHolderInt);
            }
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertInLayoutOrScroll(str);
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public void attachView(View view, int i, LayoutParams layoutParams) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.ILil(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.LlLI1(childViewHolderInt);
            }
            this.mChildHelper.I1I(view, i, layoutParams, childViewHolderInt.isRemoved());
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public void collectAdjacentPrefetchPositions(int i, int i2, C1 c1, I1I i1i) {
        }

        public void collectInitialPrefetchPositions(int i, I1I i1i) {
        }

        public int computeHorizontalScrollExtent(C1 c1) {
            return 0;
        }

        public int computeHorizontalScrollOffset(C1 c1) {
            return 0;
        }

        public int computeHorizontalScrollRange(C1 c1) {
            return 0;
        }

        public int computeVerticalScrollExtent(C1 c1) {
            return 0;
        }

        public int computeVerticalScrollOffset(C1 c1) {
            return 0;
        }

        public int computeVerticalScrollRange(C1 c1) {
            return 0;
        }

        public void detachAndScrapAttachedViews(lL lLVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(lLVar, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(View view, lL lLVar) {
            scrapOrRecycleView(lLVar, this.mChildHelper.m1567lIiI(view), view);
        }

        public void detachAndScrapViewAt(int i, lL lLVar) {
            scrapOrRecycleView(lLVar, i, getChildAt(i));
        }

        public void detachView(View view) {
            int iM1567lIiI = this.mChildHelper.m1567lIiI(view);
            if (iM1567lIiI >= 0) {
                detachViewInternal(iM1567lIiI, view);
            }
        }

        public void detachViewAt(int i) {
            detachViewInternal(i, getChildAt(i));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, lL lLVar) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, lLVar);
        }

        public void endAnimation(View view) {
            lIiI liii = this.mRecyclerView.mItemAnimator;
            if (liii != null) {
                liii.mo1529il(RecyclerView.getChildViewHolderInt(view));
            }
        }

        public View findContainingItemView(View view) {
            View viewFindContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.m1561ILl(viewFindContainingItemView)) {
                return null;
            }
            return viewFindContainingItemView;
        }

        public View findViewByPosition(int i) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.Ilil() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4181ILil.bottom;
        }

        public View getChildAt(int i) {
            ILil.Lil.p029IL.ILil iLil = this.mChildHelper;
            if (iLil != null) {
                return iLil.m1570lLi1LL(i);
            }
            return null;
        }

        public int getChildCount() {
            ILil.Lil.p029IL.ILil iLil = this.mChildHelper;
            if (iLil != null) {
                return iLil.m1566iILLL1();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public int getColumnCountForAccessibility(lL lLVar, C1 c1) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.mAdapter == null || !canScrollHorizontally()) {
                return 1;
            }
            return this.mRecyclerView.mAdapter.getItemCount();
        }

        public int getDecoratedBottom(View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f4181ILil;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f4181ILil;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m1561ILl(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            IiL adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public int getItemViewType(View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        public int getLayoutDirection() {
            return ILil.p020IiL.p021ILl.iIlLiL.m1330l(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4181ILil.left;
        }

        public int getMinimumHeight() {
            return ILil.p020IiL.p021ILl.iIlLiL.m1302LlLLL(this.mRecyclerView);
        }

        public int getMinimumWidth() {
            return ILil.p020IiL.p021ILl.iIlLiL.m1316lIII(this.mRecyclerView);
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ILil.p020IiL.p021ILl.iIlLiL.m1294L111(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return ILil.p020IiL.p021ILl.iIlLiL.m1332LLlI1(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(View view) {
            return ((LayoutParams) view.getLayoutParams()).IL1Iii();
        }

        public int getRightDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4181ILil.right;
        }

        public int getRowCountForAccessibility(lL lLVar, C1 c1) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.mAdapter == null || !canScrollVertically()) {
                return 1;
            }
            return this.mRecyclerView.mAdapter.getItemCount();
        }

        public int getSelectionModeForAccessibility(lL lLVar, C1 c1) {
            return 0;
        }

        public int getTopDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4181ILil.top;
        }

        public void getTransformedBoundingBox(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f4181ILil;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
            }
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.m1632llL1ii(childViewHolderInt);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(lL lLVar, C1 c1) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            l lVar = this.mSmoothScroller;
            return lVar != null && lVar.isRunning();
        }

        public boolean isViewPartiallyVisible(View view, boolean z, boolean z2) {
            boolean z3 = this.mHorizontalBoundCheck.ILil(view, 24579) && this.mVerticalBoundCheck.ILil(view, 24579);
            return z ? z3 : !z3;
        }

        public void layoutDecorated(View view, int i, int i2, int i3, int i4) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f4181ILil;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f4181ILil;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public void measureChild(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i3 = i + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i4 = i2 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void moveView(int i, int i2) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                detachViewAt(i);
                attachView(childAt, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.mRecyclerView.toString());
            }
        }

        public void offsetChildrenHorizontal(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i);
            }
        }

        public void offsetChildrenVertical(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i);
            }
        }

        public void onAdapterChanged(IiL iiL, IiL iiL2) {
        }

        public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, lL lLVar) {
            onDetachedFromWindow(recyclerView);
        }

        public View onFocusSearchFailed(View view, int i, lL lLVar, C1 c1) {
            return null;
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, i1i);
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.isRemoved() || this.mChildHelper.m1561ILl(childViewHolderInt.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, i1i);
        }

        public View onInterceptFocusSearch(View view, int i) {
            return null;
        }

        public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
            onItemsUpdated(recyclerView, i, i2);
        }

        public void onLayoutChildren(lL lLVar, C1 c1) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onLayoutCompleted(C1 c1) {
        }

        public void onMeasure(lL lLVar, C1 c1, int i, int i2) {
            this.mRecyclerView.defaultOnMeasure(i, i2);
        }

        @Deprecated
        public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i) {
        }

        public void onSmoothScrollerStopped(l lVar) {
            if (this.mSmoothScroller == lVar) {
                this.mSmoothScroller = null;
            }
        }

        public boolean performAccessibilityAction(int i, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i, bundle);
        }

        public boolean performAccessibilityActionForItem(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i, bundle);
        }

        public boolean performAccessibilityActionForItem(lL lLVar, C1 c1, View view, int i, Bundle bundle) {
            return false;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                ILil.p020IiL.p021ILl.iIlLiL.iI(recyclerView, runnable);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m1569llL1ii(childCount);
            }
        }

        public void removeAndRecycleAllViews(lL lLVar) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, lLVar);
                }
            }
        }

        public void removeAndRecycleScrapInt(lL lLVar) {
            int iM2509il = lLVar.m2509il();
            for (int i = iM2509il - 1; i >= 0; i--) {
                View viewM2490ILl = lLVar.m2490ILl(i);
                LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(viewM2490ILl);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(viewM2490ILl, false);
                    }
                    lIiI liii = this.mRecyclerView.mItemAnimator;
                    if (liii != null) {
                        liii.mo1529il(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    lLVar.m2511l(viewM2490ILl);
                }
            }
            lLVar.Ilil();
            if (iM2509il > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(View view, lL lLVar) {
            removeView(view);
            lLVar.m2504lIII(view);
        }

        public void removeAndRecycleViewAt(int i, lL lLVar) {
            View childAt = getChildAt(i);
            removeViewAt(i);
            lLVar.m2504lIII(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            this.mChildHelper.LlLI1(view);
        }

        public void removeViewAt(int i) {
            if (getChildAt(i) != null) {
                this.mChildHelper.m1569llL1ii(i);
            }
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z, false);
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int scrollHorizontallyBy(int i, lL lLVar, C1 c1) {
            return 0;
        }

        public void scrollToPosition(int i) {
        }

        public int scrollVerticallyBy(int i, lL lLVar, C1 c1) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z) {
            this.mAutoMeasure = z;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), Videoio.CAP_OPENNI_IMAGE_GENERATOR), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), Videoio.CAP_OPENNI_IMAGE_GENERATOR));
        }

        public final void setItemPrefetchEnabled(boolean z) {
            if (z != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.mRecycler.m2491IIi();
                }
            }
        }

        public void setMeasureSpecs(int i, int i2) {
            this.mWidth = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.mWidthMode = mode;
            if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mHeightMode = mode2;
            if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                return;
            }
            this.mHeight = 0;
        }

        public void setMeasuredDimension(Rect rect, int i, int i2) {
            setMeasuredDimension(chooseSize(i, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i2, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i, int i2) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.mRecyclerView.mTempRect.set(i5, i6, i3, i4);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i, i2);
        }

        public void setMeasurementCacheEnabled(boolean z) {
            this.mMeasurementCacheEnabled = z;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = Videoio.CAP_OPENNI_IMAGE_GENERATOR;
            this.mHeightMode = Videoio.CAP_OPENNI_IMAGE_GENERATOR;
        }

        public boolean shouldMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            return (this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, C1 c1, int i) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(l lVar) {
            l lVar2 = this.mSmoothScroller;
            if (lVar2 != null && lVar != lVar2 && lVar2.isRunning()) {
                this.mSmoothScroller.stop();
            }
            this.mSmoothScroller = lVar;
            lVar.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void stopSmoothScroller() {
            l lVar = this.mSmoothScroller;
            if (lVar != null) {
                lVar.stop();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public void addDisappearingView(View view, int i) {
            addViewInt(view, i, true);
        }

        public void addView(View view, int i) {
            addViewInt(view, i, false);
        }

        public void onInitializeAccessibilityEvent(lL lLVar, C1 c1, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            IiL iiL = this.mRecyclerView.mAdapter;
            if (iiL != null) {
                accessibilityEvent.setItemCount(iiL.getItemCount());
            }
        }

        public void onInitializeAccessibilityNodeInfo(lL lLVar, C1 c1, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                i1i.IL1Iii(8192);
                i1i.LL(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                i1i.IL1Iii(4096);
                i1i.LL(true);
            }
            i1i.m1249LlLiLL(I1I.ILil.ILil(getRowCountForAccessibility(lLVar, c1), getColumnCountForAccessibility(lLVar, c1), isLayoutHierarchical(lLVar, c1), getSelectionModeForAccessibility(lLVar, c1)));
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, C1 c1, View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public boolean performAccessibilityAction(lL lLVar, C1 c1, int i, Bundle bundle) {
            int height;
            int width;
            int i2;
            int i3;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                height = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    i2 = height;
                    i3 = width;
                }
                i2 = height;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                height = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    width = -((getWidth() - getPaddingLeft()) - getPaddingRight());
                    i2 = height;
                    i3 = width;
                }
                i2 = height;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(view, rect);
            int i = childRectangleOnScreenScrollAmount[0];
            int i2 = childRectangleOnScreenScrollAmount[1];
            if ((z2 && !isFocusedChildVisibleAfterScrolling(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.smoothScrollBy(i, i2);
            }
            return true;
        }

        public static int getChildMeasureSpec(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                        i2 = 0;
                        i4 = 0;
                    } else {
                        i4 = iMax;
                    }
                }
                i2 = Videoio.CAP_OPENNI_IMAGE_GENERATOR;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = iMax;
                }
                i2 = Videoio.CAP_OPENNI_IMAGE_GENERATOR;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public void onInitializeAccessibilityNodeInfoForItem(lL lLVar, C1 c1, View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            i1i.m1241I(I1I.C0045I1I.IL1Iii(canScrollVertically() ? getPosition(view) : 0, 1, canScrollHorizontally() ? getPosition(view) : 0, 1, false, false));
        }

        public void attachView(View view, int i) {
            attachView(view, i, (LayoutParams) view.getLayoutParams());
        }

        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public void setMeasuredDimension(int i, int i2) {
            this.mRecyclerView.setMeasuredDimension(i, i2);
        }

        public void attachView(View view) {
            attachView(view, -1);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$Ll丨1, reason: invalid class name */
    public static class Ll1 {
        public EdgeEffect IL1Iii(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends Observable<AbstractC0153il> {
        public void I1I(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0153il) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i, i2, 1);
            }
        }

        public boolean IL1Iii() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void ILil() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0153il) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        public void Ilil(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0153il) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i, i2, obj);
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2475IL(int i, int i2) {
            Ilil(i, i2, null);
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m2476iILLL1(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0153il) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i, i2);
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m2477lLi1LL(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0153il) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i, i2);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$L丨lLLL, reason: invalid class name */
    public static abstract class LlLLL {
        public abstract View IL1Iii(lL lLVar, int i, int i2);
    }

    public interface iIi1 {
        void I1I(boolean z);

        void IL1Iii(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean ILil(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class iIlLiL {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements IL1Iii.InterfaceC0057IL1Iii {
        public iILLL1() {
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        public void I1I(int i, int i2, Object obj) {
            RecyclerView.this.viewRangeUpdate(i, i2, obj);
            RecyclerView.this.mItemsChanged = true;
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        public void IL1Iii(int i, int i2) {
            RecyclerView.this.offsetPositionRecordsForMove(i, i2);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        public void ILil(IL1Iii.ILil iLil) {
            m2478L11I(iLil);
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        public LL1IL Ilil(int i) {
            LL1IL ll1ilFindViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i, true);
            if (ll1ilFindViewHolderForPosition == null || RecyclerView.this.mChildHelper.m1561ILl(ll1ilFindViewHolderForPosition.itemView)) {
                return null;
            }
            return ll1ilFindViewHolderForPosition;
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        /* renamed from: I丨L */
        public void mo1546IL(IL1Iii.ILil iLil) {
            m2478L11I(iLil);
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        /* renamed from: I丨iL */
        public void mo1547IiL(int i, int i2) {
            RecyclerView.this.offsetPositionRecordsForRemove(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f1803IL += i2;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m2478L11I(IL1Iii.ILil iLil) {
            int i = iLil.f3360IL1Iii;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mLayout.onItemsAdded(recyclerView, iLil.f3361ILil, iLil.f830IL);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.mLayout.onItemsRemoved(recyclerView2, iLil.f3361ILil, iLil.f830IL);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.mLayout.onItemsUpdated(recyclerView3, iLil.f3361ILil, iLil.f830IL, iLil.f3359I1I);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.mLayout.onItemsMoved(recyclerView4, iLil.f3361ILil, iLil.f830IL, 1);
            }
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        /* renamed from: iI丨LLL1 */
        public void mo1548iILLL1(int i, int i2) {
            RecyclerView.this.offsetPositionRecordsForInsert(i, i2);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // ILil.Lil.p029IL.IL1Iii.InterfaceC0057IL1Iii
        /* renamed from: l丨Li1LL */
        public void mo1549lLi1LL(int i, int i2) {
            RecyclerView.this.offsetPositionRecordsForRemove(i, i2, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$lIi丨I, reason: invalid class name */
    public static abstract class lIiI {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public ILil f4190IL1Iii = null;

        /* renamed from: ILil, reason: collision with root package name */
        public ArrayList<IL1Iii> f4191ILil = new ArrayList<>();

        /* renamed from: I1I, reason: collision with root package name */
        public long f4189I1I = 120;

        /* renamed from: I丨L, reason: contains not printable characters */
        public long f1788IL = 120;

        /* renamed from: Ilil, reason: collision with root package name */
        public long f4192Ilil = 250;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f1789lLi1LL = 250;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$lIi丨I$I1I */
        public static class I1I {

            /* renamed from: IL1Iii, reason: collision with root package name */
            public int f4193IL1Iii;

            /* renamed from: ILil, reason: collision with root package name */
            public int f4194ILil;

            public I1I IL1Iii(LL1IL ll1il) {
                ILil(ll1il, 0);
                return this;
            }

            public I1I ILil(LL1IL ll1il, int i) {
                View view = ll1il.itemView;
                this.f4193IL1Iii = view.getLeft();
                this.f4194ILil = view.getTop();
                view.getRight();
                view.getBottom();
                return this;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$lIi丨I$IL1Iii */
        public interface IL1Iii {
            void IL1Iii();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$lIi丨I$ILil */
        public interface ILil {
            void IL1Iii(LL1IL ll1il);
        }

        public static int Ilil(LL1IL ll1il) {
            int i = ll1il.mFlags & 14;
            if (ll1il.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = ll1il.getOldPosition();
            int adapterPosition = ll1il.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | 2048;
        }

        public abstract void I11li1();

        public abstract boolean I1I(LL1IL ll1il, I1I i1i, I1I i1i2);

        public abstract boolean IL1Iii(LL1IL ll1il, I1I i1i, I1I i1i2);

        public abstract void ILL();

        public abstract boolean ILil(LL1IL ll1il, LL1IL ll1il2, I1I i1i, I1I i1i2);

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public long m2479ILl() {
            return this.f4192Ilil;
        }

        /* renamed from: I丨L */
        public abstract boolean mo1595IL(LL1IL ll1il, I1I i1i, I1I i1i2);

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final void m2480IiL(LL1IL ll1il) {
            m2484lIlii(ll1il);
            ILil iLil = this.f4190IL1Iii;
            if (iLil != null) {
                iLil.IL1Iii(ll1il);
            }
        }

        public long Lil() {
            return this.f1788IL;
        }

        public abstract boolean LlLI1();

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public long m2481Ll1() {
            return this.f4189I1I;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m2482L11I() {
            int size = this.f4191ILil.size();
            for (int i = 0; i < size; i++) {
                this.f4191ILil.get(i).IL1Iii();
            }
            this.f4191ILil.clear();
        }

        public I1I iIi1(C1 c1, LL1IL ll1il) {
            I1I i1iM2485llL1ii = m2485llL1ii();
            i1iM2485llL1ii.IL1Iii(ll1il);
            return i1iM2485llL1ii;
        }

        public I1I iIlLiL(C1 c1, LL1IL ll1il, int i, List<Object> list) {
            I1I i1iM2485llL1ii = m2485llL1ii();
            i1iM2485llL1ii.IL1Iii(ll1il);
            return i1iM2485llL1ii;
        }

        /* renamed from: iI丨LLL1 */
        public boolean mo1525iILLL1(LL1IL ll1il, List<Object> list) {
            return mo1605lLi1LL(ll1il);
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public long m2483lIiI() {
            return this.f1789lLi1LL;
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public void m2484lIlii(LL1IL ll1il) {
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public I1I m2485llL1ii() {
            return new I1I();
        }

        /* renamed from: l丨Li1LL */
        public abstract boolean mo1605lLi1LL(LL1IL ll1il);

        /* renamed from: 丨il */
        public abstract void mo1529il(LL1IL ll1il);

        /* renamed from: 丨lL, reason: contains not printable characters */
        public void m2486lL(ILil iLil) {
            this.f4190IL1Iii = iLil;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$lI丨II, reason: invalid class name and case insensitive filesystem */
    public class RunnableC0152lIII implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public int f4195I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4196ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public Interpolator f4197Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public OverScroller f1790IL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f1792iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1793lLi1LL;

        public RunnableC0152lIII() {
            Interpolator interpolator = RecyclerView.sQuinticInterpolator;
            this.f4197Ilil = interpolator;
            this.f1793lLi1LL = false;
            this.f1792iILLL1 = false;
            this.f1790IL = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void I1I(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f4195I1I = 0;
            this.f4196ILil = 0;
            Interpolator interpolator = this.f4197Ilil;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.f4197Ilil = interpolator2;
                this.f1790IL = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f1790IL.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            Ilil();
        }

        public final int IL1Iii(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fILil = f2 + (ILil(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fILil / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        public final float ILil(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        public void Ilil() {
            if (this.f1793lLi1LL) {
                this.f1792iILLL1 = true;
            } else {
                m2487IL();
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public final void m2487IL() {
            RecyclerView.this.removeCallbacks(this);
            ILil.p020IiL.p021ILl.iIlLiL.iI(RecyclerView.this, this);
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m2488iILLL1() {
            RecyclerView.this.removeCallbacks(this);
            this.f1790IL.abortAnimation();
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m2489lLi1LL(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = IL1Iii(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.f4197Ilil != interpolator) {
                this.f4197Ilil = interpolator;
                this.f1790IL = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f4195I1I = 0;
            this.f4196ILil = 0;
            RecyclerView.this.setScrollState(2);
            this.f1790IL.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f1790IL.computeScrollOffset();
            }
            Ilil();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mLayout == null) {
                m2488iILLL1();
                return;
            }
            this.f1792iILLL1 = false;
            this.f1793lLi1LL = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.f1790IL;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f4196ILil;
                int i4 = currY - this.f4195I1I;
                this.f4196ILil = currX;
                this.f4195I1I = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.dispatchNestedPreScroll(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.mReusableIntPair;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.mAdapter != null) {
                    int[] iArr3 = recyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.scrollStep(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.mReusableIntPair;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i3 -= i2;
                    i4 -= i;
                    l lVar = recyclerView4.mLayout.mSmoothScroller;
                    if (lVar != null && !lVar.isPendingInitialRun() && lVar.isRunning()) {
                        int iILil = RecyclerView.this.mState.ILil();
                        if (iILil == 0) {
                            lVar.stop();
                        } else if (lVar.getTargetPosition() >= iILil) {
                            lVar.setTargetPosition(iILil - 1);
                            lVar.onAnimation(i2, i);
                        } else {
                            lVar.onAnimation(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.dispatchNestedScroll(i2, i, i3, i4, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.mReusableIntPair;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.dispatchOnScrolled(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                l lVar2 = RecyclerView.this.mLayout.mSmoothScroller;
                if ((lVar2 != null && lVar2.isPendingInitialRun()) || !z) {
                    Ilil();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    ILil.Lil.p029IL.lLi1LL lli1ll = recyclerView7.mGapWorker;
                    if (lli1ll != null) {
                        lli1ll.m1642lLi1LL(recyclerView7, i2, i);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i7, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.ILil();
                    }
                }
            }
            l lVar3 = RecyclerView.this.mLayout.mSmoothScroller;
            if (lVar3 != null && lVar3.isPendingInitialRun()) {
                lVar3.onAnimation(0, 0);
            }
            this.f1793lLi1LL = false;
            if (this.f1792iILLL1) {
                m2487IL();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.stopNestedScroll(1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$lI丨lii, reason: invalid class name */
    public static abstract class lIlii {
        public abstract boolean IL1Iii(int i, int i2);
    }

    public class llliI extends AbstractC0153il {
        public llliI() {
        }

        public void IL1Iii() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                    ILil.p020IiL.p021ILl.iIlLiL.iI(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.mAdapterUpdateDuringMeasure = true;
            recyclerView2.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0153il
        public void onChanged() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mState.f1807iILLL1 = true;
            recyclerView.processDataSetCompletelyChanged(true);
            if (RecyclerView.this.mAdapterHelper.LlLI1()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0153il
        public void onItemRangeChanged(int i, int i2, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m1539lIlii(i, i2, obj)) {
                IL1Iii();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0153il
        public void onItemRangeInserted(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.iIi1(i, i2)) {
                IL1Iii();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0153il
        public void onItemRangeMoved(int i, int i2, int i3) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.iIlLiL(i, i2, i3)) {
                IL1Iii();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0153il
        public void onItemRangeRemoved(int i, int i2) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.I11li1(i, i2)) {
                IL1Iii();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$ll丨L1ii, reason: invalid class name */
    public interface llL1ii {
        void IL1Iii(View view);

        void ILil(View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements ILil.InterfaceC0058ILil {
        public lLi1LL() {
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        public int I1I() {
            return RecyclerView.this.getChildCount();
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        public View IL1Iii(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        public void ILL(View view, int i, ViewGroup.LayoutParams layoutParams) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                }
                childViewHolderInt.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        public void ILil(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        public int Ilil(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: I丨L */
        public void mo1576IL() {
            int iI1I = I1I();
            for (int i = 0; i < iI1I; i++) {
                View viewIL1Iii = IL1Iii(i);
                RecyclerView.this.dispatchChildDetached(viewIL1Iii);
                viewIL1Iii.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: I丨iL */
        public void mo1577IiL(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: L丨1丨1丨I */
        public void mo1578L11I(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.dispatchChildAttached(view);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: iI丨LLL1 */
        public void mo1579iILLL1(int i) {
            LL1IL childViewHolderInt;
            View viewIL1Iii = IL1Iii(i);
            if (viewIL1Iii != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(viewIL1Iii)) != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                }
                childViewHolderInt.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: l丨Li1LL */
        public LL1IL mo1580lLi1LL(View view) {
            return RecyclerView.getChildViewHolderInt(view);
        }

        @Override // ILil.Lil.p029IL.ILil.InterfaceC0058ILil
        /* renamed from: 丨il */
        public void mo1581il(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$丨il, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC0153il {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i, int i2) {
        }

        public void onItemRangeChanged(int i, int i2, Object obj) {
            onItemRangeChanged(i, i2);
        }

        public void onItemRangeInserted(int i, int i2) {
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
        }

        public void onItemRangeRemoved(int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$丨lL, reason: invalid class name */
    public final class lL {

        /* renamed from: I1I, reason: collision with root package name */
        public final ArrayList<LL1IL> f4200I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ArrayList<LL1IL> f4201IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public ArrayList<LL1IL> f4202ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4203Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final List<LL1IL> f1794IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public LlLLL f1795IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public I11li1 f1797iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1798lLi1LL;

        public lL() {
            ArrayList<LL1IL> arrayList = new ArrayList<>();
            this.f4201IL1Iii = arrayList;
            this.f4202ILil = null;
            this.f4200I1I = new ArrayList<>();
            this.f1794IL = Collections.unmodifiableList(arrayList);
            this.f4203Ilil = 2;
            this.f1798lLi1LL = 2;
        }

        public void I11L(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f4200I1I.size() - 1; size >= 0; size--) {
                LL1IL ll1il = this.f4200I1I.get(size);
                if (ll1il != null) {
                    int i4 = ll1il.mPosition;
                    if (i4 >= i3) {
                        ll1il.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        ll1il.addFlags(8);
                        m2499LlLLL(size);
                    }
                }
            }
        }

        public void I11li1(int i, int i2) {
            int size = this.f4200I1I.size();
            for (int i3 = 0; i3 < size; i3++) {
                LL1IL ll1il = this.f4200I1I.get(i3);
                if (ll1il != null && ll1il.mPosition >= i) {
                    ll1il.offsetPosition(i2, true);
                }
            }
        }

        public void I1I() {
            this.f4201IL1Iii.clear();
            m25141();
        }

        public void IL1Iii(LL1IL ll1il, boolean z) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(ll1il);
            View view = ll1il.itemView;
            ILil.Lil.p029IL.lIiI liii = RecyclerView.this.mAccessibilityDelegate;
            if (liii != null) {
                ILil.p020IiL.p021ILl.IL1Iii itemDelegate = liii.getItemDelegate();
                ILil.p020IiL.p021ILl.iIlLiL.lL(view, itemDelegate instanceof lIiI.IL1Iii ? ((lIiI.IL1Iii) itemDelegate).IL1Iii(view) : null);
            }
            if (z) {
                m2500iILLL1(ll1il);
            }
            ll1il.mOwnerRecyclerView = null;
            m2498L11I().m2470L11I(ll1il);
        }

        public List<LL1IL> ILL() {
            return this.f1794IL;
        }

        public final void ILil(LL1IL ll1il) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = ll1il.itemView;
                if (ILil.p020IiL.p021ILl.iIlLiL.I11L(view) == 0) {
                    ILil.p020IiL.p021ILl.iIlLiL.LL(view, 1);
                }
                ILil.Lil.p029IL.lIiI liii = RecyclerView.this.mAccessibilityDelegate;
                if (liii == null) {
                    return;
                }
                ILil.p020IiL.p021ILl.IL1Iii itemDelegate = liii.getItemDelegate();
                if (itemDelegate instanceof lIiI.IL1Iii) {
                    ((lIiI.IL1Iii) itemDelegate).ILil(view);
                }
                ILil.p020IiL.p021ILl.iIlLiL.lL(view, itemDelegate);
            }
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public View m2490ILl(int i) {
            return this.f4201IL1Iii.get(i).itemView;
        }

        public void Ilil() {
            this.f4201IL1Iii.clear();
            ArrayList<LL1IL> arrayList = this.f4202ILil;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public void m2491IIi() {
            LlLI1 llLI1 = RecyclerView.this.mLayout;
            this.f1798lLi1LL = this.f4203Ilil + (llLI1 != null ? llLI1.mPrefetchMaxCountObserved : 0);
            for (int size = this.f4200I1I.size() - 1; size >= 0 && this.f4200I1I.size() > this.f1798lLi1LL; size--) {
                m2499LlLLL(size);
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2492IL() {
            int size = this.f4200I1I.size();
            for (int i = 0; i < size; i++) {
                this.f4200I1I.get(i).clearOldPosition();
            }
            int size2 = this.f4201IL1Iii.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f4201IL1Iii.get(i2).clearOldPosition();
            }
            ArrayList<LL1IL> arrayList = this.f4202ILil;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f4202ILil.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public LL1IL m2493IiL(int i) {
            int size;
            int iM1538lIiI;
            ArrayList<LL1IL> arrayList = this.f4202ILil;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    LL1IL ll1il = this.f4202ILil.get(i2);
                    if (!ll1il.wasReturnedFromScrap() && ll1il.getLayoutPosition() == i) {
                        ll1il.addFlags(32);
                        return ll1il;
                    }
                }
                if (RecyclerView.this.mAdapter.hasStableIds() && (iM1538lIiI = RecyclerView.this.mAdapterHelper.m1538lIiI(i)) > 0 && iM1538lIiI < RecyclerView.this.mAdapter.getItemCount()) {
                    long itemId = RecyclerView.this.mAdapter.getItemId(iM1538lIiI);
                    for (int i3 = 0; i3 < size; i3++) {
                        LL1IL ll1il2 = this.f4202ILil.get(i3);
                        if (!ll1il2.wasReturnedFromScrap() && ll1il2.getItemId() == itemId) {
                            ll1il2.addFlags(32);
                            return ll1il2;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public void m2494L111(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f4202ILil == null) {
                    this.f4202ILil = new ArrayList<>();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.f4202ILil.add(childViewHolderInt);
                return;
            }
            if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || RecyclerView.this.mAdapter.hasStableIds()) {
                childViewHolderInt.setScrapContainer(this, false);
                this.f4201IL1Iii.add(childViewHolderInt);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.exceptionLabel());
            }
        }

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public boolean m2495LIll(LL1IL ll1il) {
            if (ll1il.isRemoved()) {
                return RecyclerView.this.mState.Ilil();
            }
            int i = ll1il.mPosition;
            if (i >= 0 && i < RecyclerView.this.mAdapter.getItemCount()) {
                if (RecyclerView.this.mState.Ilil() || RecyclerView.this.mAdapter.getItemViewType(ll1il.mPosition) == ll1il.getItemViewType()) {
                    return !RecyclerView.this.mAdapter.hasStableIds() || ll1il.getItemId() == RecyclerView.this.mAdapter.getItemId(ll1il.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ll1il + RecyclerView.this.exceptionLabel());
        }

        public void LL1IL(LL1IL ll1il) {
            boolean z;
            boolean z2 = true;
            if (ll1il.isScrap() || ll1il.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(ll1il.isScrap());
                sb.append(" isAttached:");
                sb.append(ll1il.itemView.getParent() != null);
                sb.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb.toString());
            }
            if (ll1il.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ll1il + RecyclerView.this.exceptionLabel());
            }
            if (ll1il.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
            }
            boolean zDoesTransientStatePreventRecycling = ll1il.doesTransientStatePreventRecycling();
            IiL iiL = RecyclerView.this.mAdapter;
            if ((iiL != null && zDoesTransientStatePreventRecycling && iiL.onFailedToRecycleView(ll1il)) || ll1il.isRecyclable()) {
                if (this.f1798lLi1LL <= 0 || ll1il.hasAnyOfTheFlags(526)) {
                    z = false;
                } else {
                    int size = this.f4200I1I.size();
                    if (size >= this.f1798lLi1LL && size > 0) {
                        m2499LlLLL(0);
                        size--;
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.m1644IL(ll1il.mPosition)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.mPrefetchRegistry.m1644IL(this.f4200I1I.get(i).mPosition)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.f4200I1I.add(size, ll1il);
                    z = true;
                }
                if (z) {
                    z = z;
                    z2 = false;
                } else {
                    IL1Iii(ll1il, true);
                    z = z;
                }
            } else {
                z2 = false;
            }
            RecyclerView.this.mViewInfoStore.m1632llL1ii(ll1il);
            if (z || z2 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            ll1il.mOwnerRecyclerView = null;
        }

        public View Lil(int i) {
            return LlLI1(i, false);
        }

        public View LlLI1(int i, boolean z) {
            return m2497L1l(i, z, RecyclerView.FOREVER_NS).itemView;
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public LL1IL m2496Ll1(long j, int i, boolean z) {
            for (int size = this.f4201IL1Iii.size() - 1; size >= 0; size--) {
                LL1IL ll1il = this.f4201IL1Iii.get(size);
                if (ll1il.getItemId() == j && !ll1il.wasReturnedFromScrap()) {
                    if (i == ll1il.getItemViewType()) {
                        ll1il.addFlags(32);
                        if (ll1il.isRemoved() && !RecyclerView.this.mState.Ilil()) {
                            ll1il.setFlags(2, 14);
                        }
                        return ll1il;
                    }
                    if (!z) {
                        this.f4201IL1Iii.remove(size);
                        RecyclerView.this.removeDetachedView(ll1il.itemView, false);
                        m2511l(ll1il.itemView);
                    }
                }
            }
            int size2 = this.f4200I1I.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                LL1IL ll1il2 = this.f4200I1I.get(size2);
                if (ll1il2.getItemId() == j && !ll1il2.isAttachedToTransitionOverlay()) {
                    if (i == ll1il2.getItemViewType()) {
                        if (!z) {
                            this.f4200I1I.remove(size2);
                        }
                        return ll1il2;
                    }
                    if (!z) {
                        m2499LlLLL(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0228 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0181 A[PHI: r1 r4
  0x0181: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$LL1IL) = (r1v11 androidx.recyclerview.widget.RecyclerView$LL1IL), (r1v31 androidx.recyclerview.widget.RecyclerView$LL1IL) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]
  0x0181: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01a2  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01ce  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01fe  */
        /* renamed from: L丨1l, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.LL1IL m2497L1l(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 615
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.lL.m2497L1l(int, boolean, long):androidx.recyclerview.widget.RecyclerView$LL1IL");
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public I11li1 m2498L11I() {
            if (this.f1797iILLL1 == null) {
                this.f1797iILLL1 = new I11li1();
            }
            return this.f1797iILLL1;
        }

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public void m2499LlLLL(int i) {
            IL1Iii(this.f4200I1I.get(i), true);
            this.f4200I1I.remove(i);
        }

        public void iIi1() {
            int size = this.f4200I1I.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) this.f4200I1I.get(i).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f4179I1I = true;
                }
            }
        }

        public void iIlLiL() {
            int size = this.f4200I1I.size();
            for (int i = 0; i < size; i++) {
                LL1IL ll1il = this.f4200I1I.get(i);
                if (ll1il != null) {
                    ll1il.addFlags(6);
                    ll1il.addChangePayload(null);
                }
            }
            IiL iiL = RecyclerView.this.mAdapter;
            if (iiL == null || !iiL.hasStableIds()) {
                m25141();
            }
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m2500iILLL1(LL1IL ll1il) {
            I11L i11l = RecyclerView.this.mRecyclerListener;
            if (i11l != null) {
                i11l.IL1Iii(ll1il);
            }
            IiL iiL = RecyclerView.this.mAdapter;
            if (iiL != null) {
                iiL.onViewRecycled(ll1il);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.m1632llL1ii(ll1il);
            }
        }

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public void m2501ill(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f4200I1I.size() - 1; size >= 0; size--) {
                LL1IL ll1il = this.f4200I1I.get(size);
                if (ll1il != null && (i3 = ll1il.mPosition) >= i && i3 < i4) {
                    ll1il.addFlags(2);
                    m2499LlLLL(size);
                }
            }
        }

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public final boolean m2502l1IIi1(LL1IL ll1il, int i, int i2, long j) {
            ll1il.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = ll1il.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != RecyclerView.FOREVER_NS && !this.f1797iILLL1.ILL(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.mAdapter.bindViewHolder(ll1il, i);
            this.f1797iILLL1.m2467IL(ll1il.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            ILil(ll1il);
            if (!RecyclerView.this.mState.Ilil()) {
                return true;
            }
            ll1il.mPreLayoutPosition = i2;
            return true;
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public LL1IL m2503lIiI(int i, boolean z) {
            View viewIlil;
            int size = this.f4201IL1Iii.size();
            for (int i2 = 0; i2 < size; i2++) {
                LL1IL ll1il = this.f4201IL1Iii.get(i2);
                if (!ll1il.wasReturnedFromScrap() && ll1il.getLayoutPosition() == i && !ll1il.isInvalid() && (RecyclerView.this.mState.f1804IiL || !ll1il.isRemoved())) {
                    ll1il.addFlags(32);
                    return ll1il;
                }
            }
            if (z || (viewIlil = RecyclerView.this.mChildHelper.Ilil(i)) == null) {
                int size2 = this.f4200I1I.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    LL1IL ll1il2 = this.f4200I1I.get(i3);
                    if (!ll1il2.isInvalid() && ll1il2.getLayoutPosition() == i && !ll1il2.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f4200I1I.remove(i3);
                        }
                        return ll1il2;
                    }
                }
                return null;
            }
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(viewIlil);
            RecyclerView.this.mChildHelper.iIi1(viewIlil);
            int iM1567lIiI = RecyclerView.this.mChildHelper.m1567lIiI(viewIlil);
            if (iM1567lIiI != -1) {
                RecyclerView.this.mChildHelper.m1562IL(iM1567lIiI);
                m2494L111(viewIlil);
                childViewHolderInt.addFlags(8224);
                return childViewHolderInt;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: lI丨II, reason: contains not printable characters */
        public void m2504lIII(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            LL1IL(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
                return;
            }
            RecyclerView.this.mItemAnimator.mo1529il(childViewHolderInt);
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public final void m2505lIlii(LL1IL ll1il) {
            View view = ll1il.itemView;
            if (view instanceof ViewGroup) {
                m2506llL1ii((ViewGroup) view, false);
            }
        }

        public void llI(int i) {
            this.f4203Ilil = i;
            m2491IIi();
        }

        public void llliI(IiL iiL, IiL iiL2, boolean z) {
            I1I();
            m2498L11I().m2468IiL(iiL, iiL2, z);
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void m2506llL1ii(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m2506llL1ii((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m2507lLi1LL(int i) {
            if (i >= 0 && i < RecyclerView.this.mState.ILil()) {
                return !RecyclerView.this.mState.Ilil() ? i : RecyclerView.this.mAdapterHelper.m1538lIiI(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.mState.ILil() + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public void m2508iILLl(LL1IL ll1il) {
            if (ll1il.mInChangeScrap) {
                this.f4202ILil.remove(ll1il);
            } else {
                this.f4201IL1Iii.remove(ll1il);
            }
            ll1il.mScrapContainer = null;
            ll1il.mInChangeScrap = false;
            ll1il.clearReturnedFromScrapFlag();
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public int m2509il() {
            return this.f4201IL1Iii.size();
        }

        /* renamed from: 丨lL, reason: contains not printable characters */
        public void m2510lL(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f4200I1I.size();
            for (int i7 = 0; i7 < size; i7++) {
                LL1IL ll1il = this.f4200I1I.get(i7);
                if (ll1il != null && (i6 = ll1il.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        ll1il.offsetPosition(i2 - i, false);
                    } else {
                        ll1il.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public void m2511l(View view) {
            LL1IL childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            LL1IL(childViewHolderInt);
        }

        /* renamed from: 丨丨, reason: contains not printable characters */
        public void m2512(LlLLL llLLL) {
        }

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public void m2513LLlI1(I11li1 i11li1) {
            I11li1 i11li12 = this.f1797iILLL1;
            if (i11li12 != null) {
                i11li12.I1I();
            }
            this.f1797iILLL1 = i11li1;
            if (i11li1 == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f1797iILLL1.IL1Iii();
        }

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public void m25141() {
            for (int size = this.f4200I1I.size() - 1; size >= 0; size--) {
                m2499LlLLL(size);
            }
            this.f4200I1I.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.ILil();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$丨l丨, reason: invalid class name */
    public static abstract class l {
        private LlLI1 mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final IL1Iii mRecyclingAction = new IL1Iii(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$丨l丨$IL1Iii */
        public static class IL1Iii {

            /* renamed from: I1I, reason: collision with root package name */
            public int f4204I1I;

            /* renamed from: IL1Iii, reason: collision with root package name */
            public int f4205IL1Iii;

            /* renamed from: ILil, reason: collision with root package name */
            public int f4206ILil;

            /* renamed from: Ilil, reason: collision with root package name */
            public Interpolator f4207Ilil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public int f1799IL;

            /* renamed from: iI丨LLL1, reason: contains not printable characters */
            public int f1800iILLL1;

            /* renamed from: l丨Li1LL, reason: contains not printable characters */
            public boolean f1801lLi1LL;

            public IL1Iii(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public void I1I(RecyclerView recyclerView) {
                int i = this.f1799IL;
                if (i >= 0) {
                    this.f1799IL = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i);
                    this.f1801lLi1LL = false;
                } else {
                    if (!this.f1801lLi1LL) {
                        this.f1800iILLL1 = 0;
                        return;
                    }
                    Ilil();
                    recyclerView.mViewFlinger.m2489lLi1LL(this.f4205IL1Iii, this.f4206ILil, this.f4204I1I, this.f4207Ilil);
                    int i2 = this.f1800iILLL1 + 1;
                    this.f1800iILLL1 = i2;
                    if (i2 > 10) {
                        Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f1801lLi1LL = false;
                }
            }

            public boolean IL1Iii() {
                return this.f1799IL >= 0;
            }

            public void ILil(int i) {
                this.f1799IL = i;
            }

            public final void Ilil() {
                if (this.f4207Ilil != null && this.f4204I1I < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f4204I1I < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* renamed from: I丨L, reason: contains not printable characters */
            public void m2515IL(int i, int i2, int i3, Interpolator interpolator) {
                this.f4205IL1Iii = i;
                this.f4206ILil = i2;
                this.f4204I1I = i3;
                this.f4207Ilil = interpolator;
                this.f1801lLi1LL = true;
            }

            public IL1Iii(int i, int i2, int i3, Interpolator interpolator) {
                this.f1799IL = -1;
                this.f1801lLi1LL = false;
                this.f1800iILLL1 = 0;
                this.f4205IL1Iii = i;
                this.f4206ILil = i2;
                this.f4204I1I = i3;
                this.f4207Ilil = interpolator;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$丨l丨$ILil */
        public interface ILil {
            PointF computeScrollVectorForPosition(int i);
        }

        public PointF computeScrollVectorForPosition(int i) {
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof ILil) {
                return ((ILil) layoutManager).computeScrollVectorForPosition(i);
            }
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ILil.class.getCanonicalName());
            return null;
        }

        public View findViewByPosition(int i) {
            return this.mRecyclerView.mLayout.findViewByPosition(i);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.getChildLayoutPosition(view);
        }

        public LlLI1 getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int i) {
            this.mRecyclerView.scrollToPosition(i);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        public void normalize(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void onAnimation(int i, int i2) {
            PointF pointFComputeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
                float f = pointFComputeScrollVectorForPosition.x;
                if (f != 0.0f || pointFComputeScrollVectorForPosition.y != 0.0f) {
                    recyclerView.scrollStep((int) Math.signum(f), (int) Math.signum(pointFComputeScrollVectorForPosition.y), null);
                }
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                    this.mRecyclingAction.I1I(recyclerView);
                    stop();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i, i2, recyclerView.mState, this.mRecyclingAction);
                boolean zIL1Iii = this.mRecyclingAction.IL1Iii();
                this.mRecyclingAction.I1I(recyclerView);
                if (zIL1Iii && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.mViewFlinger.Ilil();
                }
            }
        }

        public void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
            }
        }

        public abstract void onSeekTargetStep(int i, int i2, C1 c1, IL1Iii iL1Iii);

        public abstract void onStart();

        public abstract void onStop();

        public abstract void onTargetFound(View view, C1 c1, IL1Iii iL1Iii);

        public void setTargetPosition(int i) {
            this.mTargetPosition = i;
        }

        public void start(RecyclerView recyclerView, LlLI1 llLI1) {
            recyclerView.mViewFlinger.m2488iILLL1();
            if (this.mStarted) {
                Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = llLI1;
            int i = this.mTargetPosition;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.mState.f4209IL1Iii = i;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.Ilil();
            this.mStarted = true;
        }

        public final void stop() {
            if (this.mRunning) {
                this.mRunning = false;
                onStop();
                this.mRecyclerView.mState.f4209IL1Iii = -1;
                this.mTargetView = null;
                this.mTargetPosition = -1;
                this.mPendingInitialRun = false;
                this.mLayoutManager.onSmoothScrollerStopped(this);
                this.mLayoutManager = null;
                this.mRecyclerView = null;
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$丨丨丨1丨, reason: invalid class name */
    public static class C1 {

        /* renamed from: ILil, reason: collision with root package name */
        public SparseArray<Object> f4210ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public long f1802ILl;
        public int Lil;
        public int LlLI1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int f1808lIiI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f1809llL1ii;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4209IL1Iii = -1;

        /* renamed from: I1I, reason: collision with root package name */
        public int f4208I1I = 0;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1803IL = 0;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4211Ilil = 1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1810lLi1LL = 0;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f1807iILLL1 = false;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean f1804IiL = false;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f1806L11I = false;

        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean f1811il = false;
        public boolean ILL = false;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f1805Ll1 = false;

        public int I1I() {
            return this.f4209IL1Iii;
        }

        public void IL1Iii(int i) {
            if ((this.f4211Ilil & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f4211Ilil));
        }

        public int ILil() {
            return this.f1804IiL ? this.f4208I1I - this.f1803IL : this.f1810lLi1LL;
        }

        public boolean Ilil() {
            return this.f1804IiL;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean m2516IL() {
            return this.f4209IL1Iii != -1;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m2517iILLL1() {
            return this.f1805Ll1;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m2518lLi1LL(IiL iiL) {
            this.f4211Ilil = 1;
            this.f1810lLi1LL = iiL.getItemCount();
            this.f1804IiL = false;
            this.f1806L11I = false;
            this.f1811il = false;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f4209IL1Iii + ", mData=" + this.f4210ILil + ", mItemCount=" + this.f1810lLi1LL + ", mIsMeasuring=" + this.f1811il + ", mPreviousLayoutItemCount=" + this.f4208I1I + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1803IL + ", mStructureChanged=" + this.f1807iILLL1 + ", mInPreLayout=" + this.f1804IiL + ", mRunSimpleAnimations=" + this.ILL + ", mRunPredictiveAnimations=" + this.f1805Ll1 + '}';
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        FORCE_INVALIDATE_DISPLAY_LIST = i == 18 || i == 19 || i == 20;
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = i >= 23;
        POST_UPDATES_ON_ANIMATION = i >= 16;
        ALLOW_THREAD_GAP_WORK = i >= 21;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = i <= 15;
        IGNORE_DETACHED_FOCUSED_CHILD = i <= 15;
        Class<?> cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new I1I();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void addAnimatingView(LL1IL ll1il) {
        View view = ll1il.itemView;
        boolean z = view.getParent() == this;
        this.mRecycler.m2508iILLl(getChildViewHolder(view));
        if (ll1il.isTmpDetached()) {
            this.mChildHelper.I1I(view, -1, view.getLayoutParams(), true);
        } else if (z) {
            this.mChildHelper.ILL(view);
        } else {
            this.mChildHelper.ILil(view, true);
        }
    }

    private void animateChange(LL1IL ll1il, LL1IL ll1il2, lIiI.I1I i1i, lIiI.I1I i1i2, boolean z, boolean z2) {
        ll1il.setIsRecyclable(false);
        if (z) {
            addAnimatingView(ll1il);
        }
        if (ll1il != ll1il2) {
            if (z2) {
                addAnimatingView(ll1il2);
            }
            ll1il.mShadowedHolder = ll1il2;
            addAnimatingView(ll1il);
            this.mRecycler.m2508iILLl(ll1il);
            ll1il2.setIsRecyclable(false);
            ll1il2.mShadowingHolder = ll1il;
        }
        if (this.mItemAnimator.ILil(ll1il, ll1il2, i1i, i1i2)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(LL1IL ll1il) {
        WeakReference<RecyclerView> weakReference = ll1il.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == ll1il.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            ll1il.mNestedRecyclerView = null;
        }
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i, int i2) throws NoSuchMethodException, SecurityException {
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LlLI1.class);
                Object[] objArr = null;
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((LlLI1) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e7);
            }
        }
    }

    private boolean didChildRangeChange(int i, int i2) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        ILil.p020IiL.p021ILl.LL1IL.ILil.ILil(accessibilityEventObtain, i);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        this.mState.IL1Iii(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f1811il = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.m1633lLi1LL();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C1 c1 = this.mState;
        c1.f1806L11I = c1.ILL && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        c1.f1804IiL = c1.f1805Ll1;
        c1.f1810lLi1LL = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.ILL) {
            int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
            for (int i = 0; i < iM1566iILLL1; i++) {
                LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.Ilil(childViewHolderInt, this.mItemAnimator.iIlLiL(this.mState, childViewHolderInt, lIiI.Ilil(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.f1806L11I && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.I1I(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f1805Ll1) {
            saveOldPositions();
            C1 c12 = this.mState;
            boolean z = c12.f1807iILLL1;
            c12.f1807iILLL1 = false;
            this.mLayout.onLayoutChildren(this.mRecycler, c12);
            this.mState.f1807iILLL1 = z;
            for (int i2 = 0; i2 < this.mChildHelper.m1566iILLL1(); i2++) {
                LL1IL childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(i2));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.m1629L11I(childViewHolderInt2)) {
                    int iIlil = lIiI.Ilil(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iIlil |= 4096;
                    }
                    lIiI.I1I i1iIIlLiL = this.mItemAnimator.iIlLiL(this.mState, childViewHolderInt2, iIlil, childViewHolderInt2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, i1iIIlLiL);
                    } else {
                        this.mViewInfoStore.IL1Iii(childViewHolderInt2, i1iIIlLiL);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f4211Ilil = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.IL1Iii(6);
        this.mAdapterHelper.m1542il();
        this.mState.f1810lLi1LL = this.mAdapter.getItemCount();
        C1 c1 = this.mState;
        c1.f1803IL = 0;
        c1.f1804IiL = false;
        this.mLayout.onLayoutChildren(this.mRecycler, c1);
        C1 c12 = this.mState;
        c12.f1807iILLL1 = false;
        this.mPendingSavedState = null;
        c12.ILL = c12.ILL && this.mItemAnimator != null;
        c12.f4211Ilil = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        this.mState.IL1Iii(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C1 c1 = this.mState;
        c1.f4211Ilil = 1;
        if (c1.ILL) {
            for (int iM1566iILLL1 = this.mChildHelper.m1566iILLL1() - 1; iM1566iILLL1 >= 0; iM1566iILLL1--) {
                LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(iM1566iILLL1));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    lIiI.I1I i1iIIi1 = this.mItemAnimator.iIi1(this.mState, childViewHolderInt);
                    LL1IL ll1ilM1630iILLL1 = this.mViewInfoStore.m1630iILLL1(changedHolderKey);
                    if (ll1ilM1630iILLL1 == null || ll1ilM1630iILLL1.shouldIgnore()) {
                        this.mViewInfoStore.m1626IL(childViewHolderInt, i1iIIi1);
                    } else {
                        boolean zM1627IiL = this.mViewInfoStore.m1627IiL(ll1ilM1630iILLL1);
                        boolean zM1627IiL2 = this.mViewInfoStore.m1627IiL(childViewHolderInt);
                        if (zM1627IiL && ll1ilM1630iILLL1 == childViewHolderInt) {
                            this.mViewInfoStore.m1626IL(childViewHolderInt, i1iIIi1);
                        } else {
                            lIiI.I1I i1iM1625ILl = this.mViewInfoStore.m1625ILl(ll1ilM1630iILLL1);
                            this.mViewInfoStore.m1626IL(childViewHolderInt, i1iIIi1);
                            lIiI.I1I i1iM1631lIiI = this.mViewInfoStore.m1631lIiI(childViewHolderInt);
                            if (i1iM1625ILl == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, ll1ilM1630iILLL1);
                            } else {
                                animateChange(ll1ilM1630iILLL1, childViewHolderInt, i1iM1625ILl, i1iM1631lIiI, zM1627IiL, zM1627IiL2);
                            }
                        }
                    }
                }
            }
            this.mViewInfoStore.Lil(this.mViewInfoProcessCallback);
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        C1 c12 = this.mState;
        c12.f4208I1I = c12.f1810lLi1LL;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        c12.ILL = false;
        c12.f1805Ll1 = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList<LL1IL> arrayList = this.mRecycler.f4202ILil;
        if (arrayList != null) {
            arrayList.clear();
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1.mPrefetchMaxObservedInInitialPrefetch) {
            llLI1.mPrefetchMaxCountObserved = 0;
            llLI1.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.m2491IIi();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mViewInfoStore.m1633lLi1LL();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        iIi1 iii1 = this.mInterceptingOnItemTouchListener;
        if (iii1 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        iii1.IL1Iii(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            iIi1 iii1 = this.mOnItemTouchListeners.get(i);
            if (iii1.ILil(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = iii1;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        if (iM1566iILLL1 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iM1566iILLL1; i3++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        LL1IL ll1ilFindViewHolderForAdapterPosition;
        C1 c1 = this.mState;
        int i = c1.f1808lIiI;
        if (i == -1) {
            i = 0;
        }
        int iILil = c1.ILil();
        for (int i2 = i; i2 < iILil; i2++) {
            LL1IL ll1ilFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i2);
            if (ll1ilFindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (ll1ilFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return ll1ilFindViewHolderForAdapterPosition2.itemView;
            }
        }
        int iMin = Math.min(iILil, i);
        do {
            iMin--;
            if (iMin < 0 || (ll1ilFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!ll1ilFindViewHolderForAdapterPosition.itemView.hasFocusable());
        return ll1ilFindViewHolderForAdapterPosition.itemView;
    }

    public static LL1IL getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f4180IL1Iii;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f4181ILil;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private ILil.p020IiL.p021ILl.ILL getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new ILil.p020IiL.p021ILl.ILL(this);
        }
        return this.mScrollingChildHelper;
    }

    private void handleMissingPreInfoForChangeError(long j, LL1IL ll1il, LL1IL ll1il2) {
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        for (int i = 0; i < iM1566iILLL1; i++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(i));
            if (childViewHolderInt != ll1il && getChangedHolderKey(childViewHolderInt) == j) {
                IiL iiL = this.mAdapter;
                if (iiL == null || !iiL.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + ll1il + exceptionLabel());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + ll1il + exceptionLabel());
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + ll1il2 + " cannot be found but it is necessary for " + ll1il + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        for (int i = 0; i < iM1566iILLL1; i++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1570lLi1LL(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (ILil.p020IiL.p021ILl.iIlLiL.llliI(this) == 0) {
            ILil.p020IiL.p021ILl.iIlLiL.m1311i1I1I1l(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new ILil.Lil.p029IL.ILil(new lLi1LL());
    }

    private boolean isPreferredNextFocus(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        char c = 65535;
        int i3 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i4 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            c = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                c = 0;
            }
        }
        if (i == 1) {
            return c < 0 || (c == 0 && i2 * i3 <= 0);
        }
        if (i == 2) {
            return c > 0 || (c == 0 && i2 * i3 >= 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + exceptionLabel());
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z;
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.m1544l();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.I11L();
        } else {
            this.mAdapterHelper.m1542il();
        }
        boolean z2 = false;
        boolean z3 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.ILL = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z = this.mDataSetHasChangedAfterLayout) || z3 || this.mLayout.mRequestedSimpleAnimations) && (!z || this.mAdapter.hasStableIds());
        C1 c1 = this.mState;
        if (c1.ILL && z3 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z2 = true;
        }
        c1.f1805Ll1 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void pullGlows(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.ensureLeftGlow()
            android.widget.EdgeEffect r3 = r6.mLeftGlow
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            ILil.p020IiL.Lil.IL.IL1Iii(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.ensureRightGlow()
            android.widget.EdgeEffect r3 = r6.mRightGlow
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            ILil.p020IiL.Lil.IL.IL1Iii(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.ensureTopGlow()
            android.widget.EdgeEffect r9 = r6.mTopGlow
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            ILil.p020IiL.Lil.IL.IL1Iii(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.ensureBottomGlow()
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            ILil.p020IiL.Lil.IL.IL1Iii(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7c
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.pullGlows(float, float, float, float):void");
    }

    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mChildHelper.m1561ILl(focusedChild)) {
                    return;
                }
            } else if (this.mChildHelper.m1566iILLL1() == 0) {
                requestFocus();
                return;
            }
        }
        View viewFindNextViewToFocus = null;
        LL1IL ll1ilFindViewHolderForItemId = (this.mState.f1802ILl == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f1802ILl);
        if (ll1ilFindViewHolderForItemId != null && !this.mChildHelper.m1561ILl(ll1ilFindViewHolderForItemId.itemView) && ll1ilFindViewHolderForItemId.itemView.hasFocusable()) {
            viewFindNextViewToFocus = ll1ilFindViewHolderForItemId.itemView;
        } else if (this.mChildHelper.m1566iILLL1() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i = this.mState.Lil;
            if (i != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(this);
        }
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f4179I1I) {
                Rect rect = layoutParams2.f4181ILil;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        C1 c1 = this.mState;
        c1.f1802ILl = -1L;
        c1.f1808lIiI = -1;
        c1.Lil = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        LL1IL ll1ilFindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (ll1ilFindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f1802ILl = this.mAdapter.hasStableIds() ? ll1ilFindContainingViewHolder.getItemId() : -1L;
        this.mState.f1808lIiI = this.mDataSetHasChangedAfterLayout ? -1 : ll1ilFindContainingViewHolder.isRemoved() ? ll1ilFindContainingViewHolder.mOldPosition : ll1ilFindContainingViewHolder.getAdapterPosition();
        this.mState.Lil = getDeepestFocusedViewWithId(ll1ilFindContainingViewHolder.itemView);
    }

    private void setAdapterInternal(IiL iiL, boolean z, boolean z2) {
        IiL iiL2 = this.mAdapter;
        if (iiL2 != null) {
            iiL2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.m1544l();
        IiL iiL3 = this.mAdapter;
        this.mAdapter = iiL;
        if (iiL != null) {
            iiL.registerAdapterDataObserver(this.mObserver);
            iiL.onAttachedToRecyclerView(this);
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.onAdapterChanged(iiL3, this.mAdapter);
        }
        this.mRecycler.llliI(iiL3, this.mAdapter, z);
        this.mState.f1807iILLL1 = true;
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.m2488iILLL1();
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i, int i2) {
        if (i < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i);
            }
        } else if (i > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null || !llLI1.onAddFocusables(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    public void addItemDecoration(Lil lil, int i) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.mItemDecorations.add(lil);
        } else {
            this.mItemDecorations.add(i, lil);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(llL1ii lll1ii) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(lll1ii);
    }

    public void addOnItemTouchListener(iIi1 iii1) {
        this.mOnItemTouchListeners.add(iii1);
    }

    public void addOnScrollListener(iIlLiL iillil) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(iillil);
    }

    public void animateAppearance(LL1IL ll1il, lIiI.I1I i1i, lIiI.I1I i1i2) {
        ll1il.setIsRecyclable(false);
        if (this.mItemAnimator.IL1Iii(ll1il, i1i, i1i2)) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(LL1IL ll1il, lIiI.I1I i1i, lIiI.I1I i1i2) {
        addAnimatingView(ll1il);
        ll1il.setIsRecyclable(false);
        if (this.mItemAnimator.I1I(ll1il, i1i, i1i2)) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        throw new IllegalStateException(str + exceptionLabel());
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(BuildConfig.FLAVOR + exceptionLabel()));
        }
    }

    public boolean canReuseUpdatedViewHolder(LL1IL ll1il) {
        lIiI liii = this.mItemAnimator;
        return liii == null || liii.mo1525iILLL1(ll1il, ll1il.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.mLayout.checkLayoutParams((LayoutParams) layoutParams);
    }

    public void clearOldPositions() {
        int iM1571il = this.mChildHelper.m1571il();
        for (int i = 0; i < iM1571il; i++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.m2492IL();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<llL1ii> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<iIlLiL> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null && llLI1.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(this);
        }
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            ILil.p020IiL.p028il.IL1Iii.IL1Iii(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            ILil.p020IiL.p028il.IL1Iii.ILil();
            return;
        }
        if (this.mAdapterHelper.LlLI1()) {
            if (!this.mAdapterHelper.Lil(4) || this.mAdapterHelper.Lil(11)) {
                if (this.mAdapterHelper.LlLI1()) {
                    ILil.p020IiL.p028il.IL1Iii.IL1Iii(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    ILil.p020IiL.p028il.IL1Iii.ILil();
                    return;
                }
                return;
            }
            ILil.p020IiL.p028il.IL1Iii.IL1Iii(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.I11L();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.m1536L11I();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            ILil.p020IiL.p028il.IL1Iii.ILil();
        }
    }

    public void defaultOnMeasure(int i, int i2) {
        setMeasuredDimension(LlLI1.chooseSize(i, getPaddingLeft() + getPaddingRight(), ILil.p020IiL.p021ILl.iIlLiL.m1316lIII(this)), LlLI1.chooseSize(i2, getPaddingTop() + getPaddingBottom(), ILil.p020IiL.p021ILl.iIlLiL.m1302LlLLL(this)));
    }

    public void dispatchChildAttached(View view) {
        LL1IL childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        IiL iiL = this.mAdapter;
        if (iiL != null && childViewHolderInt != null) {
            iiL.onViewAttachedToWindow(childViewHolderInt);
        }
        List<llL1ii> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).ILil(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        LL1IL childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        IiL iiL = this.mAdapter;
        if (iiL != null && childViewHolderInt != null) {
            iiL.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<llL1ii> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).IL1Iii(view);
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.e(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        C1 c1 = this.mState;
        c1.f1811il = false;
        if (c1.f4211Ilil == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else if (!this.mAdapterHelper.m1540llL1ii() && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
            this.mLayout.setExactMeasureSpecsFrom(this);
        } else {
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().IL1Iii(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().ILil(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().I1I(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m1224lLi1LL(i, i2, i3, i4, iArr);
    }

    public void dispatchOnScrollStateChanged(int i) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.onScrollStateChanged(i);
        }
        onScrollStateChanged(i);
        iIlLiL iillil = this.mScrollListener;
        if (iillil != null) {
            iillil.onScrollStateChanged(this, i);
        }
        List<iIlLiL> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i);
            }
        }
    }

    public void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        onScrolled(i, i2);
        iIlLiL iillil = this.mScrollListener;
        if (iillil != null) {
            iillil.onScrolled(this, i, i2);
        }
        List<iIlLiL> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            LL1IL ll1il = this.mPendingAccessibilityImportanceChange.get(size);
            if (ll1il.itemView.getParent() == this && !ll1il.shouldIgnore() && (i = ll1il.mPendingAccessibilityState) != -1) {
                ILil.p020IiL.p021ILl.iIlLiL.LL(ll1il.itemView, i);
                ll1il.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.LlLI1()) ? z : true) {
            ILil.p020IiL.p021ILl.iIlLiL.m1295LIl(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffectIL1Iii = this.mEdgeEffectFactory.IL1Iii(this, 3);
        this.mBottomGlow = edgeEffectIL1Iii;
        if (this.mClipToPadding) {
            edgeEffectIL1Iii.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectIL1Iii.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffectIL1Iii = this.mEdgeEffectFactory.IL1Iii(this, 0);
        this.mLeftGlow = edgeEffectIL1Iii;
        if (this.mClipToPadding) {
            edgeEffectIL1Iii.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectIL1Iii.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffectIL1Iii = this.mEdgeEffectFactory.IL1Iii(this, 2);
        this.mRightGlow = edgeEffectIL1Iii;
        if (this.mClipToPadding) {
            edgeEffectIL1Iii.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectIL1Iii.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffectIL1Iii = this.mEdgeEffectFactory.IL1Iii(this, 1);
        this.mTopGlow = edgeEffectIL1Iii;
        if (this.mClipToPadding) {
            edgeEffectIL1Iii.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectIL1Iii.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(C1 c1) {
        if (getScrollState() != 2) {
            c1.LlLI1 = 0;
            c1.f1809llL1ii = 0;
        } else {
            OverScroller overScroller = this.mViewFlinger.f1790IL;
            c1.LlLI1 = overScroller.getFinalX() - overScroller.getCurrX();
            c1.f1809llL1ii = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View findChildViewUnder(float f, float f2) {
        for (int iM1566iILLL1 = this.mChildHelper.m1566iILLL1() - 1; iM1566iILLL1 >= 0; iM1566iILLL1--) {
            View viewM1570lLi1LL = this.mChildHelper.m1570lLi1LL(iM1566iILLL1);
            float translationX = viewM1570lLi1LL.getTranslationX();
            float translationY = viewM1570lLi1LL.getTranslationY();
            if (f >= viewM1570lLi1LL.getLeft() + translationX && f <= viewM1570lLi1LL.getRight() + translationX && f2 >= viewM1570lLi1LL.getTop() + translationY && f2 <= viewM1570lLi1LL.getBottom() + translationY) {
                return viewM1570lLi1LL;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public LL1IL findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public LL1IL findViewHolderForAdapterPosition(int i) {
        LL1IL ll1il = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iM1571il = this.mChildHelper.m1571il();
        for (int i2 = 0; i2 < iM1571il; i2++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionFor(childViewHolderInt) == i) {
                if (!this.mChildHelper.m1561ILl(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                ll1il = childViewHolderInt;
            }
        }
        return ll1il;
    }

    public LL1IL findViewHolderForItemId(long j) {
        IiL iiL = this.mAdapter;
        LL1IL ll1il = null;
        if (iiL != null && iiL.hasStableIds()) {
            int iM1571il = this.mChildHelper.m1571il();
            for (int i = 0; i < iM1571il; i++) {
                LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                    if (!this.mChildHelper.m1561ILl(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    ll1il = childViewHolderInt;
                }
            }
        }
        return ll1il;
    }

    public LL1IL findViewHolderForLayoutPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    @Deprecated
    public LL1IL findViewHolderForPosition(int i) {
        return findViewHolderForPosition(i, false);
    }

    public boolean fling(int i, int i2) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        boolean zCanScrollHorizontally = llLI1.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (!zCanScrollHorizontally || Math.abs(i) < this.mMinFlingVelocity) {
            i = 0;
        }
        if (!zCanScrollVertically || Math.abs(i2) < this.mMinFlingVelocity) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = zCanScrollHorizontally || zCanScrollVertically;
            dispatchNestedFling(f, f2, z);
            lIlii lilii = this.mOnFlingListener;
            if (lilii != null && lilii.IL1Iii(i, i2)) {
                return true;
            }
            if (z) {
                int i3 = zCanScrollHorizontally ? 1 : 0;
                if (zCanScrollVertically) {
                    i3 |= 2;
                }
                startNestedScroll(i3, 1);
                int i4 = this.mMaxFlingVelocity;
                int iMax = Math.max(-i4, Math.min(i, i4));
                int i5 = this.mMaxFlingVelocity;
                this.mViewFlinger.I1I(iMax, Math.max(-i5, Math.min(i2, i5)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewOnFocusSearchFailed;
        boolean z;
        View viewOnInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z2 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.mLayout.canScrollVertically()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.mLayout.canScrollHorizontally()) {
                int i3 = (this.mLayout.getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewOnFocusSearchFailed = this.mLayout.onFocusSearchFailed(view, i, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return isPreferredNextFocus(view, viewOnFocusSearchFailed, i) ? viewOnFocusSearchFailed : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        requestChildOnScreen(viewOnFocusSearchFailed, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            return llLI1.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            return llLI1.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public IiL getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionFor(LL1IL ll1il) {
        if (ll1il.hasAnyOfTheFlags(524) || !ll1il.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.Ilil(ll1il.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        LlLI1 llLI1 = this.mLayout;
        return llLI1 != null ? llLI1.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(LL1IL ll1il) {
        return this.mAdapter.hasStableIds() ? ll1il.getItemId() : ll1il.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        LL1IL childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        ILL ill = this.mChildDrawingOrderCallback;
        return ill == null ? super.getChildDrawingOrder(i, i2) : ill.IL1Iii(i, i2);
    }

    public long getChildItemId(View view) {
        LL1IL childViewHolderInt;
        IiL iiL = this.mAdapter;
        if (iiL == null || !iiL.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        LL1IL childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public LL1IL getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public ILil.Lil.p029IL.lIiI getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public Ll1 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public lIiI getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f4179I1I) {
            return layoutParams.f4181ILil;
        }
        if (this.mState.Ilil() && (layoutParams.ILil() || layoutParams.m2474IL())) {
            return layoutParams.f4181ILil;
        }
        Rect rect = layoutParams.f4181ILil;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i2 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f4179I1I = false;
        return rect;
    }

    public Lil getItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.mItemDecorations.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public LlLI1 getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public lIlii getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public I11li1 getRecycledViewPool() {
        return this.mRecycler.m2498L11I();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().ILL();
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.LlLI1();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new ILil.Lil.p029IL.IL1Iii(new iILLL1());
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new ILil.Lil.p029IL.IL(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(ILil.Lil.ILil.fastscroll_default_thickness), resources.getDimensionPixelSize(ILil.Lil.ILil.fastscroll_minimum_range), resources.getDimensionPixelOffset(ILil.Lil.ILil.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
        }
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        lIiI liii = this.mItemAnimator;
        return liii != null && liii.LlLI1();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View, ILil.p020IiL.p021ILl.InterfaceC0122il
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m1221lIiI();
    }

    public void jumpToPositionForSmoothScroller(int i) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iM1571il = this.mChildHelper.m1571il();
        for (int i = 0; i < iM1571il; i++) {
            ((LayoutParams) this.mChildHelper.m1565L11I(i).getLayoutParams()).f4179I1I = true;
        }
        this.mRecycler.iIi1();
    }

    public void markKnownViewsInvalid() {
        int iM1571il = this.mChildHelper.m1571il();
        for (int i = 0; i < iM1571il; i++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.iIlLiL();
    }

    public void offsetChildrenHorizontal(int i) {
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        for (int i2 = 0; i2 < iM1566iILLL1; i2++) {
            this.mChildHelper.m1570lLi1LL(i2).offsetLeftAndRight(i);
        }
    }

    public void offsetChildrenVertical(int i) {
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        for (int i2 = 0; i2 < iM1566iILLL1; i2++) {
            this.mChildHelper.m1570lLi1LL(i2).offsetTopAndBottom(i);
        }
    }

    public void offsetPositionRecordsForInsert(int i, int i2) {
        int iM1571il = this.mChildHelper.m1571il();
        for (int i3 = 0; i3 < iM1571il; i3++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                childViewHolderInt.offsetPosition(i2, false);
                this.mState.f1807iILLL1 = true;
            }
        }
        this.mRecycler.I11li1(i, i2);
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM1571il = this.mChildHelper.m1571il();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iM1571il; i7++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i7));
            if (childViewHolderInt != null && (i6 = childViewHolderInt.mPosition) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    childViewHolderInt.offsetPosition(i2 - i, false);
                } else {
                    childViewHolderInt.offsetPosition(i5, false);
                }
                this.mState.f1807iILLL1 = true;
            }
        }
        this.mRecycler.m2510lL(i, i2);
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iM1571il = this.mChildHelper.m1571il();
        for (int i4 = 0; i4 < iM1571il; i4++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i5 = childViewHolderInt.mPosition;
                if (i5 >= i3) {
                    childViewHolderInt.offsetPosition(-i2, z);
                    this.mState.f1807iILLL1 = true;
                } else if (i5 >= i) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.mState.f1807iILLL1 = true;
                }
            }
        }
        this.mRecycler.I11L(i, i2, z);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal<ILil.Lil.p029IL.lLi1LL> threadLocal = ILil.Lil.p029IL.lLi1LL.f860lLi1LL;
            ILil.Lil.p029IL.lLi1LL lli1ll = threadLocal.get();
            this.mGapWorker = lli1ll;
            if (lli1ll == null) {
                this.mGapWorker = new ILil.Lil.p029IL.lLi1LL();
                Display displayIIi1 = ILil.p020IiL.p021ILl.iIlLiL.iIi1(this);
                float f = 60.0f;
                if (!isInEditMode() && displayIIi1 != null) {
                    float refreshRate = displayIIi1.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f = refreshRate;
                    }
                }
                ILil.Lil.p029IL.lLi1LL lli1ll2 = this.mGapWorker;
                lli1ll2.f861IL = (long) (1.0E9f / f);
                threadLocal.set(lli1ll2);
            }
            this.mGapWorker.IL1Iii(this);
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ILil.Lil.p029IL.lLi1LL lli1ll;
        super.onDetachedFromWindow();
        lIiI liii = this.mItemAnimator;
        if (liii != null) {
            liii.ILL();
        }
        stopScroll();
        this.mIsAttached = false;
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.m1634il();
        if (!ALLOW_THREAD_GAP_WORK || (lli1ll = this.mGapWorker) == null) {
            return;
        }
        lli1ll.m1643il(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i = 0; i < size; i++) {
            this.mItemDecorations.get(i).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$LlLI1 r0 = r5.mLayout
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.mLayoutSuppressed
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$LlLI1 r0 = r5.mLayout
            boolean r0 = r0.canScrollVertically()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$LlLI1 r3 = r5.mLayout
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$LlLI1 r3 = r5.mLayout
            boolean r3 = r3.canScrollVertically()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            androidx.recyclerview.widget.RecyclerView$LlLI1 r3 = r5.mLayout
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6a:
            float r2 = r5.mScaledHorizontalScrollFactor
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.mScaledVerticalScrollFactor
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.scrollByInternal(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            return false;
        }
        boolean zCanScrollHorizontally = llLI1.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
            if (this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zCanScrollHorizontally;
            if (zCanScrollVertically) {
                i = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            startNestedScroll(i, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i2 = x2 - this.mInitialTouchX;
                int i3 = y2 - this.mInitialTouchY;
                if (zCanScrollHorizontally == 0 || Math.abs(i2) <= this.mTouchSlop) {
                    z = false;
                } else {
                    this.mLastTouchX = x2;
                    z = true;
                }
                if (zCanScrollVertically && Math.abs(i3) > this.mTouchSlop) {
                    this.mLastTouchY = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x3;
            this.mInitialTouchX = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y3;
            this.mInitialTouchY = y3;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ILil.p020IiL.p028il.IL1Iii.IL1Iii(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        ILil.p020IiL.p028il.IL1Iii.ILil();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean z = false;
        if (llLI1.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (z || this.mAdapter == null) {
                return;
            }
            if (this.mState.f4211Ilil == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.setMeasureSpecs(i, i2);
            this.mState.f1811il = true;
            dispatchLayoutStep2();
            this.mLayout.setMeasuredDimensionFromChildren(i, i2);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Videoio.CAP_OPENNI_IMAGE_GENERATOR), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Videoio.CAP_OPENNI_IMAGE_GENERATOR));
                this.mState.f1811il = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                return;
            }
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            C1 c1 = this.mState;
            if (c1.f1805Ll1) {
                c1.f1804IiL = true;
            } else {
                this.mAdapterHelper.m1542il();
                this.mState.f1804IiL = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f1805Ll1) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        IiL iiL = this.mAdapter;
        if (iiL != null) {
            this.mState.f1810lLi1LL = iiL.getItemCount();
        } else {
            this.mState.f1810lLi1LL = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i, i2);
        stopInterceptRequestLayout(false);
        this.mState.f1804IiL = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.getSuperState());
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null || (parcelable2 = this.mPendingSavedState.f4187ILil) == null) {
            return;
        }
        llLI1.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.IL1Iii(savedState2);
        } else {
            LlLI1 llLI1 = this.mLayout;
            if (llLI1 != null) {
                savedState.f4187ILil = llLI1.onSaveInstanceState();
            } else {
                savedState.f4187ILil = null;
            }
        }
        return savedState;
    }

    public void onScrollStateChanged(int i) {
    }

    public void onScrolled(int i, int i2) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r0
  0x00df: PHI (r0v36 int) = (r0v26 int), (r0v40 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        ILil.p020IiL.p021ILl.iIlLiL.iI(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(LL1IL ll1il, lIiI.I1I i1i) {
        ll1il.setFlags(0, 8192);
        if (this.mState.f1806L11I && ll1il.isUpdated() && !ll1il.isRemoved() && !ll1il.shouldIgnore()) {
            this.mViewInfoStore.I1I(getChangedHolderKey(ll1il), ll1il);
        }
        this.mViewInfoStore.Ilil(ll1il, i1i);
    }

    public void removeAndRecycleViews() {
        lIiI liii = this.mItemAnimator;
        if (liii != null) {
            liii.ILL();
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.I1I();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean zM1568lIlii = this.mChildHelper.m1568lIlii(view);
        if (zM1568lIlii) {
            LL1IL childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m2508iILLl(childViewHolderInt);
            this.mRecycler.LL1IL(childViewHolderInt);
        }
        stopInterceptRequestLayout(!zM1568lIlii);
        return zM1568lIlii;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        LL1IL childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + childViewHolderInt + exceptionLabel());
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z);
    }

    public void removeItemDecoration(Lil lil) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            llLI1.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(lil);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i));
            return;
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(llL1ii lll1ii) {
        List<llL1ii> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(lll1ii);
    }

    public void removeOnItemTouchListener(iIi1 iii1) {
        this.mOnItemTouchListeners.remove(iii1);
        if (this.mInterceptingOnItemTouchListener == iii1) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(iIlLiL iillil) {
        List<iIlLiL> list = this.mScrollListeners;
        if (list != null) {
            list.remove(iillil);
        }
    }

    public void repositionShadowingViews() {
        LL1IL ll1il;
        int iM1566iILLL1 = this.mChildHelper.m1566iILLL1();
        for (int i = 0; i < iM1566iILLL1; i++) {
            View viewM1570lLi1LL = this.mChildHelper.m1570lLi1LL(i);
            LL1IL childViewHolder = getChildViewHolder(viewM1570lLi1LL);
            if (childViewHolder != null && (ll1il = childViewHolder.mShadowingHolder) != null) {
                View view = ll1il.itemView;
                int left = viewM1570lLi1LL.getLeft();
                int top = viewM1570lLi1LL.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).I1I(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iM1571il = this.mChildHelper.m1571il();
        for (int i = 0; i < iM1571il; i++) {
            LL1IL childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m1565L11I(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = llLI1.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i = 0;
            }
            if (!zCanScrollVertically) {
                i2 = 0;
            }
            scrollByInternal(i, i2, null);
        }
    }

    public boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i, i2, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i7 = iArr2[0];
            int i8 = iArr2[1];
            i3 = i8;
            i4 = i7;
            i5 = i - i7;
            i6 = i2 - i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i4, i3, i5, i6, this.mScrollOffset, 0, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i9 = i5 - iArr4[0];
        int i10 = i6 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i11 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        this.mLastTouchX = i11 - iArr5[0];
        this.mLastTouchY -= iArr5[1];
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !ILil.p020IiL.p021ILl.L11I.IL1Iii(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i9, motionEvent.getY(), i10);
            }
            considerReleasingGlowsOnScroll(i, i2);
        }
        if (i4 != 0 || i3 != 0) {
            dispatchOnScrolled(i4, i3);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i4 == 0 && i3 == 0) ? false : true;
    }

    public void scrollStep(int i, int i2, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        ILil.p020IiL.p028il.IL1Iii.IL1Iii(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iScrollHorizontallyBy = i != 0 ? this.mLayout.scrollHorizontallyBy(i, this.mRecycler, this.mState) : 0;
        int iScrollVerticallyBy = i2 != 0 ? this.mLayout.scrollVerticallyBy(i2, this.mRecycler, this.mState) : 0;
        ILil.p020IiL.p028il.IL1Iii.ILil();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            llLI1.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(ILil.Lil.p029IL.lIiI liii) {
        this.mAccessibilityDelegate = liii;
        ILil.p020IiL.p021ILl.iIlLiL.lL(this, liii);
    }

    public void setAdapter(IiL iiL) {
        setLayoutFrozen(false);
        setAdapterInternal(iiL, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(ILL ill) {
        if (ill == this.mChildDrawingOrderCallback) {
            return;
        }
        this.mChildDrawingOrderCallback = ill;
        setChildrenDrawingOrderEnabled(ill != null);
    }

    public boolean setChildImportantForAccessibilityInternal(LL1IL ll1il, int i) {
        if (!isComputingLayout()) {
            ILil.p020IiL.p021ILl.iIlLiL.LL(ll1il.itemView, i);
            return true;
        }
        ll1il.mPendingAccessibilityState = i;
        this.mPendingAccessibilityImportanceChange.add(ll1il);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(Ll1 ll1) {
        ILil.p020IiL.p026lIiI.L11I.m1492IL(ll1);
        this.mEdgeEffectFactory = ll1;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public void setItemAnimator(lIiI liii) {
        lIiI liii2 = this.mItemAnimator;
        if (liii2 != null) {
            liii2.ILL();
            this.mItemAnimator.m2486lL(null);
        }
        this.mItemAnimator = liii;
        if (liii != null) {
            liii.m2486lL(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.mRecycler.llI(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(LlLI1 llLI1) {
        if (llLI1 == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            lIiI liii = this.mItemAnimator;
            if (liii != null) {
                liii.ILL();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            this.mRecycler.I1I();
            if (this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            this.mRecycler.I1I();
        }
        this.mChildHelper.Lil();
        this.mLayout = llLI1;
        if (llLI1 != null) {
            if (llLI1.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + llLI1 + " is already attached to a RecyclerView:" + llLI1.mRecyclerView.exceptionLabel());
            }
            llLI1.setRecyclerView(this);
            if (this.mIsAttached) {
                this.mLayout.dispatchAttachedToWindow(this);
            }
        }
        this.mRecycler.m2491IIi();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m1215ILl(z);
    }

    public void setOnFlingListener(lIlii lilii) {
        this.mOnFlingListener = lilii;
    }

    @Deprecated
    public void setOnScrollListener(iIlLiL iillil) {
        this.mScrollListener = iillil;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public void setRecycledViewPool(I11li1 i11li1) {
        this.mRecycler.m2513LLlI1(i11li1);
    }

    public void setRecyclerListener(I11L i11l) {
        this.mRecyclerListener = i11l;
    }

    public void setScrollState(int i) {
        if (i == this.mScrollState) {
            return;
        }
        this.mScrollState = i;
        if (i != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(LlLLL llLLL) {
        this.mRecycler.m2512(llLLL);
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int iIL1Iii = accessibilityEvent != null ? ILil.p020IiL.p021ILl.LL1IL.ILil.IL1Iii(accessibilityEvent) : 0;
        this.mEatenAccessibilityChangeFlags |= iIL1Iii != 0 ? iIL1Iii : 0;
        return true;
    }

    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, null);
    }

    public void smoothScrollToPosition(int i) {
        if (this.mLayoutSuppressed) {
            return;
        }
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            llLI1.smoothScrollToPosition(this, this.mState, i);
        }
    }

    public void startInterceptRequestLayout() {
        int i = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i;
        if (i != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().LlLI1(i);
    }

    public void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View, ILil.p020IiL.p021ILl.InterfaceC0122il
    public void stopNestedScroll() {
        getScrollingChildHelper().m1222lIlii();
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(IiL iiL, boolean z) {
        setLayoutFrozen(false);
        setAdapterInternal(iiL, true, z);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i, int i2, Object obj) {
        int i3;
        int iM1571il = this.mChildHelper.m1571il();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iM1571il; i5++) {
            View viewM1565L11I = this.mChildHelper.m1565L11I(i5);
            LL1IL childViewHolderInt = getChildViewHolderInt(viewM1565L11I);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i3 = childViewHolderInt.mPosition) >= i && i3 < i4) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((LayoutParams) viewM1565L11I.getLayoutParams()).f4179I1I = true;
            }
        }
        this.mRecycler.m2501ill(i, i2);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ILil.Lil.IL1Iii.recyclerViewStyle);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m1216IL(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m1220iILLL1(i, i2, i3, i4, iArr, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.RecyclerView.LL1IL findViewHolderForPosition(int r6, boolean r7) {
        /*
            r5 = this;
            ILil.Lil.I丨L.ILil r0 = r5.mChildHelper
            int r0 = r0.m1571il()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            ILil.Lil.I丨L.ILil r3 = r5.mChildHelper
            android.view.View r3 = r3.m1565L11I(r2)
            androidx.recyclerview.widget.RecyclerView$LL1IL r3 = getChildViewHolderInt(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            ILil.Lil.I丨L.ILil r1 = r5.mChildHelper
            android.view.View r4 = r3.itemView
            boolean r1 = r1.m1561ILl(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(int, boolean):androidx.recyclerview.widget.RecyclerView$LL1IL");
    }

    public boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().m1218Ll1(i);
    }

    public void onExitLayoutOrScroll(boolean z) {
        int i = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i;
        if (i < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().m1223llL1ii(i, i2);
    }

    public void stopNestedScroll(int i) {
        getScrollingChildHelper().iIi1(i);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) throws NoSuchMethodException, SecurityException {
        super(context, attributeSet, i);
        this.mObserver = new llliI();
        this.mRecycler = new lL();
        this.mViewInfoStore = new ILil.Lil.p029IL.lIlii();
        this.mUpdateChildViewsRunnable = new IL1Iii();
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new Ll1();
        this.mItemAnimator = new ILil.Lil.p029IL.I1I();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        boolean z = true;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC0152lIII();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new lLi1LL.ILil() : null;
        this.mState = new C1();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C0151ILl();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new ILil();
        this.mViewInfoProcessCallback = new IL();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = ILil.p020IiL.p021ILl.I11li1.ILil(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = ILil.p020IiL.p021ILl.I11li1.m1214IL(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.m2486lL(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (ILil.p020IiL.p021ILl.iIlLiL.I11L(this) == 0) {
            ILil.p020IiL.p021ILl.iIlLiL.LL(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new ILil.Lil.p029IL.lIiI(this));
        int[] iArr = ILil.Lil.I1I.RecyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(ILil.Lil.I1I.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(ILil.Lil.I1I.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(Calib3d.CALIB_TILTED_MODEL);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(ILil.Lil.I1I.RecyclerView_android_clipToPadding, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(ILil.Lil.I1I.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z2;
        if (z2) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(ILil.Lil.I1I.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(ILil.Lil.I1I.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(ILil.Lil.I1I.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(ILil.Lil.I1I.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i, 0);
        if (i2 >= 21) {
            int[] iArr2 = NESTED_SCROLLING_ATTRS;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
            if (i2 >= 29) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
            }
            z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().Ilil(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4179I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public LL1IL f4180IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Rect f4181ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f1786IL;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4181ILil = new Rect();
            this.f4179I1I = true;
            this.f1786IL = false;
        }

        public boolean I1I() {
            return this.f4180IL1Iii.isRemoved();
        }

        public int IL1Iii() {
            return this.f4180IL1Iii.getLayoutPosition();
        }

        public boolean ILil() {
            return this.f4180IL1Iii.isUpdated();
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean m2474IL() {
            return this.f4180IL1Iii.isInvalid();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4181ILil = new Rect();
            this.f4179I1I = true;
            this.f1786IL = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4181ILil = new Rect();
            this.f4179I1I = true;
            this.f1786IL = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4181ILil = new Rect();
            this.f4179I1I = true;
            this.f1786IL = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f4181ILil = new Rect();
            this.f4179I1I = true;
            this.f1786IL = false;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public Parcelable f4187ILil;

        public static class IL1Iii implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4187ILil = parcel.readParcelable(classLoader == null ? LlLI1.class.getClassLoader() : classLoader);
        }

        public void IL1Iii(SavedState savedState) {
            this.f4187ILil = savedState.f4187ILil;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f4187ILil, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 != null) {
            return llLI1.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        LlLI1 llLI1 = this.mLayout;
        if (llLI1 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!llLI1.canScrollHorizontally()) {
            i = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 == Integer.MIN_VALUE || i3 > 0) {
            if (z) {
                int i4 = i != 0 ? 1 : 0;
                if (i2 != 0) {
                    i4 |= 2;
                }
                startNestedScroll(i4, 1);
            }
            this.mViewFlinger.m2489lLi1LL(i, i2, i3, interpolator);
            return;
        }
        scrollBy(i, i2);
    }

    public void addItemDecoration(Lil lil) {
        addItemDecoration(lil, -1);
    }
}
