package ILil.ILil.p015lIlii;

import ILil.ILil.p016llL1ii.ILL.llL1ii;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* compiled from: ForwardingListener.java */
/* loaded from: classes.dex */
public abstract class iIlLiL implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f2890I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final float f2891ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final View f2892Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f458IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f459IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f460L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Runnable f461iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Runnable f462lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int[] f463il = new int[2];

    /* compiled from: ForwardingListener.java */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = iIlLiL.this.f2892Ilil.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* compiled from: ForwardingListener.java */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iIlLiL.this.Ilil();
        }
    }

    public iIlLiL(View view) {
        this.f2892Ilil = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f2891ILil = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f2890I1I = tapTimeout;
        this.f458IL = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m962IiL(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    public abstract boolean I1I();

    public final void IL1Iii() {
        Runnable runnable = this.f461iILLL1;
        if (runnable != null) {
            this.f2892Ilil.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f462lLi1LL;
        if (runnable2 != null) {
            this.f2892Ilil.removeCallbacks(runnable2);
        }
    }

    public abstract llL1ii ILil();

    public void Ilil() {
        IL1Iii();
        View view = this.f2892Ilil;
        if (view.isEnabled() && !view.isLongClickable() && I1I()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f459IiL = true;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean mo963IL() {
        llL1ii lll1iiILil = ILil();
        if (lll1iiILil == null || !lll1iiILil.IL1Iii()) {
            return true;
        }
        lll1iiILil.dismiss();
        return true;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m964L11I(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f463il);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m965iILLL1(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f2892Ilil
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f460L11I
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f2891ILil
            boolean r6 = m962IiL(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.IL1Iii()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.IL1Iii()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f460L11I = r6
            java.lang.Runnable r6 = r5.f462lLi1LL
            if (r6 != 0) goto L52
            ILil.ILil.lI丨lii.iIlLiL$IL1Iii r6 = new ILil.ILil.lI丨lii.iIlLiL$IL1Iii
            r6.<init>()
            r5.f462lLi1LL = r6
        L52:
            java.lang.Runnable r6 = r5.f462lLi1LL
            int r1 = r5.f2890I1I
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f461iILLL1
            if (r6 != 0) goto L65
            ILil.ILil.lI丨lii.iIlLiL$ILil r6 = new ILil.ILil.lI丨lii.iIlLiL$ILil
            r6.<init>()
            r5.f461iILLL1 = r6
        L65:
            java.lang.Runnable r6 = r5.f461iILLL1
            int r1 = r5.f458IL
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p015lIlii.iIlLiL.m965iILLL1(android.view.MotionEvent):boolean");
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m966lLi1LL(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        lIlii lilii;
        View view = this.f2892Ilil;
        llL1ii lll1iiILil = ILil();
        if (lll1iiILil == null || !lll1iiILil.IL1Iii() || (lilii = (lIlii) lll1iiILil.mo1065IiL()) == null || !lilii.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m964L11I(view, motionEventObtainNoHistory);
        m967il(lilii, motionEventObtainNoHistory);
        boolean zIlil = lilii.Ilil(motionEventObtainNoHistory, this.f460L11I);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zIlil && (actionMasked != 1 && actionMasked != 3);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.f459IiL;
        if (z2) {
            z = m966lLi1LL(motionEvent) || !mo963IL();
        } else {
            z = m965iILLL1(motionEvent) && I1I();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f2892Ilil.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f459IiL = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f459IiL = false;
        this.f460L11I = -1;
        Runnable runnable = this.f462lLi1LL;
        if (runnable != null) {
            this.f2892Ilil.removeCallbacks(runnable);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean m967il(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f463il);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }
}
