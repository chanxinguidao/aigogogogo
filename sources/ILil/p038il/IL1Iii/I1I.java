package ILil.p038il.IL1Iii;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* compiled from: ViewDragHelper.java */
/* loaded from: classes.dex */
public class I1I {
    public static final Interpolator I11L = new IL1Iii();
    public final ViewGroup I11li1;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3655IL1Iii;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3656ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public float f1134ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public float[] f3657Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public float[] f1135IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int[] f1136IiL;
    public int Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public VelocityTracker f1137Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int[] f1138L11I;
    public View iIi1;
    public boolean iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public float[] f1139iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public float f1140lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final AbstractC0069I1I f1141lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public OverScroller f1142llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public float[] f1143lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int[] f1144il;

    /* renamed from: I1I, reason: collision with root package name */
    public int f3654I1I = -1;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final Runnable f1145lL = new ILil();

    /* compiled from: ViewDragHelper.java */
    /* renamed from: ILil.丨il.IL1Iii.I1I$I1I, reason: collision with other inner class name */
    public static abstract class AbstractC0069I1I {
        public abstract int clampViewPositionHorizontal(View view, int i, int i2);

        public abstract int clampViewPositionVertical(View view, int i, int i2);

        public int getOrderedChildIndex(int i) {
            return i;
        }

        public int getViewHorizontalDragRange(View view) {
            return 0;
        }

        public int getViewVerticalDragRange(View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i, int i2) {
        }

        public boolean onEdgeLock(int i) {
            return false;
        }

        public void onEdgeTouched(int i, int i2) {
        }

        public void onViewCaptured(View view, int i) {
        }

        public abstract void onViewDragStateChanged(int i);

        public abstract void onViewPositionChanged(View view, int i, int i2, int i3, int i4);

        public abstract void onViewReleased(View view, float f, float f2);

        public abstract boolean tryCaptureView(View view, int i);
    }

    /* compiled from: ViewDragHelper.java */
    public static class IL1Iii implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            I1I.this.m1956iILLl(0);
        }
    }

    public I1I(Context context, ViewGroup viewGroup, AbstractC0069I1I abstractC0069I1I) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0069I1I == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.I11li1 = viewGroup;
        this.f1141lIlii = abstractC0069I1I;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.Lil = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f3656ILil = viewConfiguration.getScaledTouchSlop();
        this.f1140lIiI = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f1134ILl = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1142llL1ii = new OverScroller(context, I11L);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static I1I m1936ILl(ViewGroup viewGroup, float f, AbstractC0069I1I abstractC0069I1I) {
        I1I i1iLil = Lil(viewGroup, abstractC0069I1I);
        i1iLil.f3656ILil = (int) (i1iLil.f3656ILil * (1.0f / f));
        return i1iLil;
    }

    public static I1I Lil(ViewGroup viewGroup, AbstractC0069I1I abstractC0069I1I) {
        return new I1I(viewGroup.getContext(), viewGroup, abstractC0069I1I);
    }

    public int I11L() {
        return this.Lil;
    }

    public final boolean I11li1(int i, int i2, int i3, int i4) {
        int left = this.iIi1.getLeft();
        int top = this.iIi1.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f1142llL1ii.abortAnimation();
            m1956iILLl(0);
            return false;
        }
        this.f1142llL1ii.startScroll(left, top, i5, i6, m1944Ll1(this.iIi1, i5, i6, i3, i4));
        m1956iILLl(2);
        return true;
    }

    public final boolean I1I(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.f1136IiL[i] & i2) != i2 || (this.LlLI1 & i2) == 0 || (this.f1144il[i] & i2) == i2 || (this.f1138L11I[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f3656ILil;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f1141lIlii.onEdgeLock(i2)) {
            return (this.f1138L11I[i] & i2) == 0 && fAbs > ((float) this.f3656ILil);
        }
        int[] iArr = this.f1144il;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    public void IL1Iii() {
        this.f3654I1I = -1;
        m1946L11I();
        VelocityTracker velocityTracker = this.f1137Ll1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1137Ll1 = null;
        }
    }

    public final int ILL(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.I11li1.getWidth();
        float f = width / 2;
        float fM1954llL1ii = f + (m1954llL1ii(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM1954llL1ii / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    public void ILil(View view, int i) {
        if (view.getParent() == this.I11li1) {
            this.iIi1 = view;
            this.f3654I1I = i;
            this.f1141lIlii.onViewCaptured(view, i);
            m1956iILLl(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.I11li1 + ")");
    }

    public boolean Ilil(int i, int i2) {
        if (!m1952lIII(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f1143lLi1LL[i2] - this.f1135IL[i2];
        float f2 = this.f1139iILLL1[i2] - this.f3657Ilil[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f3656ILil) : z2 && Math.abs(f2) > ((float) this.f3656ILil);
        }
        float f3 = (f * f) + (f2 * f2);
        int i3 = this.f3656ILil;
        return f3 > ((float) (i3 * i3));
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public void m1937IIi(int i) {
        this.LlLI1 = i;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1938IL(int i) {
        int length = this.f1135IL.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (Ilil(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final int m1939IiL(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        return iAbs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public boolean m1940L11(View view, int i, int i2) {
        this.iIi1 = view;
        this.f3654I1I = -1;
        boolean zI11li1 = I11li1(i, i2, 0, 0);
        if (!zI11li1 && this.f3655IL1Iii == 0 && this.iIi1 != null) {
            this.iIi1 = null;
        }
        return zI11li1;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m1941L111(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m1942LIll(float f) {
        this.f1134ILl = f;
    }

    public final boolean LL1IL(int i) {
        if (m1952lIII(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m1943LlIl(View view, int i) {
        if (view == this.iIi1 && this.f3654I1I == i) {
            return true;
        }
        if (view == null || !this.f1141lIlii.tryCaptureView(view, i)) {
            return false;
        }
        this.f3654I1I = i;
        ILil(view, i);
        return true;
    }

    public final void LlLI1(float f, float f2) {
        this.iIlLiL = true;
        this.f1141lIlii.onViewReleased(this.iIi1, f, f2);
        this.iIlLiL = false;
        if (this.f3655IL1Iii == 1) {
            m1956iILLl(0);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final int m1944Ll1(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iM1939IiL = m1939IiL(i3, (int) this.f1134ILl, (int) this.f1140lIiI);
        int iM1939IiL2 = m1939IiL(i4, (int) this.f1134ILl, (int) this.f1140lIiI);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM1939IiL);
        int iAbs4 = Math.abs(iM1939IiL2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iM1939IiL != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iM1939IiL2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((ILL(i, iM1939IiL, this.f1141lIlii.getViewHorizontalDragRange(view)) * f5) + (ILL(i2, iM1939IiL2, this.f1141lIlii.getViewVerticalDragRange(view)) * (f3 / f4)));
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public final void m1945L1l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (LL1IL(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f1143lLi1LL[pointerId] = x;
                this.f1139iILLL1[pointerId] = y;
            }
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1946L11I() {
        float[] fArr = this.f1135IL;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f3657Ilil, 0.0f);
        Arrays.fill(this.f1143lLi1LL, 0.0f);
        Arrays.fill(this.f1139iILLL1, 0.0f);
        Arrays.fill(this.f1136IiL, 0);
        Arrays.fill(this.f1138L11I, 0);
        Arrays.fill(this.f1144il, 0);
        this.ILL = 0;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m1947LlLLL(int i, int i2) {
        return m1941L111(this.iIi1, i, i2);
    }

    public final void iIi1(int i) {
        float[] fArr = this.f1135IL;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3657Ilil;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f1143lLi1LL;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f1139iILLL1;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f1136IiL;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f1138L11I;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f1144il;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f1135IL = fArr2;
            this.f3657Ilil = fArr3;
            this.f1143lLi1LL = fArr4;
            this.f1139iILLL1 = fArr5;
            this.f1136IiL = iArr;
            this.f1138L11I = iArr2;
            this.f1144il = iArr3;
        }
    }

    public View iIlLiL(int i, int i2) {
        for (int childCount = this.I11li1.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.I11li1.getChildAt(this.f1141lIlii.getOrderedChildIndex(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final float m1948iILLL1(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        return fAbs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public boolean m1949ill(int i, int i2) {
        if (this.iIlLiL) {
            return I11li1(i, i2, (int) this.f1137Ll1.getXVelocity(this.f3654I1I), (int) this.f1137Ll1.getYVelocity(this.f3654I1I));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m1950l1IIi1(float f, float f2, int i) {
        iIi1(i);
        float[] fArr = this.f1135IL;
        this.f1143lLi1LL[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f3657Ilil;
        this.f1139iILLL1[i] = f2;
        fArr2[i] = f2;
        this.f1136IiL[i] = llliI((int) f, (int) f2);
        this.ILL |= 1 << i;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1951lIiI(boolean z) {
        if (this.f3655IL1Iii == 2) {
            boolean zComputeScrollOffset = this.f1142llL1ii.computeScrollOffset();
            int currX = this.f1142llL1ii.getCurrX();
            int currY = this.f1142llL1ii.getCurrY();
            int left = currX - this.iIi1.getLeft();
            int top = currY - this.iIi1.getTop();
            if (left != 0) {
                iIlLiL.m1285I1L11L(this.iIi1, left);
            }
            if (top != 0) {
                iIlLiL.m1287ILLIi(this.iIi1, top);
            }
            if (left != 0 || top != 0) {
                this.f1141lIlii.onViewPositionChanged(this.iIi1, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f1142llL1ii.getFinalX() && currY == this.f1142llL1ii.getFinalY()) {
                this.f1142llL1ii.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.I11li1.post(this.f1145lL);
                } else {
                    m1956iILLl(0);
                }
            }
        }
        return this.f3655IL1Iii == 2;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m1952lIII(int i) {
        return ((1 << i) & this.ILL) != 0;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m1953lIlii(int i, int i2, int i3, int i4) {
        int left = this.iIi1.getLeft();
        int top = this.iIi1.getTop();
        if (i3 != 0) {
            i = this.f1141lIlii.clampViewPositionHorizontal(this.iIi1, i, i3);
            iIlLiL.m1285I1L11L(this.iIi1, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f1141lIlii.clampViewPositionVertical(this.iIi1, i2, i4);
            iIlLiL.m1287ILLIi(this.iIi1, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f1141lIlii.onViewPositionChanged(this.iIi1, i5, i6, i5 - left, i6 - top);
    }

    public final void llI(float f, float f2, int i) {
        int i2 = I1I(f, f2, i, 1) ? 1 : 0;
        if (I1I(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (I1I(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (I1I(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f1138L11I;
            iArr[i] = iArr[i] | i2;
            this.f1141lIlii.onEdgeDragStarted(i2, i);
        }
    }

    public final int llliI(int i, int i2) {
        int i3 = i < this.I11li1.getLeft() + this.Lil ? 1 : 0;
        if (i2 < this.I11li1.getTop() + this.Lil) {
            i3 |= 4;
        }
        if (i > this.I11li1.getRight() - this.Lil) {
            i3 |= 2;
        }
        return i2 > this.I11li1.getBottom() - this.Lil ? i3 | 8 : i3;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final float m1954llL1ii(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1955lLi1LL(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f1141lIlii.getViewHorizontalDragRange(view) > 0;
        boolean z2 = this.f1141lIlii.getViewVerticalDragRange(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f3656ILil) : z2 && Math.abs(f2) > ((float) this.f3656ILil);
        }
        float f3 = (f * f) + (f2 * f2);
        int i = this.f3656ILil;
        return f3 > ((float) (i * i));
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m1956iILLl(int i) {
        this.I11li1.removeCallbacks(this.f1145lL);
        if (this.f3655IL1Iii != i) {
            this.f3655IL1Iii = i;
            this.f1141lIlii.onViewDragStateChanged(i);
            if (this.f3655IL1Iii == 0) {
                this.iIi1 = null;
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m1957il(int i) {
        if (this.f1135IL == null || !m1952lIII(i)) {
            return;
        }
        this.f1135IL[i] = 0.0f;
        this.f3657Ilil[i] = 0.0f;
        this.f1143lLi1LL[i] = 0.0f;
        this.f1139iILLL1[i] = 0.0f;
        this.f1136IiL[i] = 0;
        this.f1138L11I[i] = 0;
        this.f1144il[i] = 0;
        this.ILL = (~(1 << i)) & this.ILL;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public View m1958lL() {
        return this.iIi1;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int m1959l() {
        return this.f3656ILil;
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m1960() {
        this.f1137Ll1.computeCurrentVelocity(1000, this.f1140lIiI);
        LlLI1(m1948iILLL1(this.f1137Ll1.getXVelocity(this.f3654I1I), this.f1134ILl, this.f1140lIiI), m1948iILLL1(this.f1137Ll1.getYVelocity(this.f3654I1I), this.f1134ILl, this.f1140lIiI));
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m1961LLlI1(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            IL1Iii();
        }
        if (this.f1137Ll1 == null) {
            this.f1137Ll1 = VelocityTracker.obtain();
        }
        this.f1137Ll1.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewIIlLiL = iIlLiL((int) x, (int) y);
            m1950l1IIi1(x, y, pointerId);
            m1943LlIl(viewIIlLiL, pointerId);
            int i3 = this.f1136IiL[pointerId];
            int i4 = this.LlLI1;
            if ((i3 & i4) != 0) {
                this.f1141lIlii.onEdgeTouched(i3 & i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f3655IL1Iii == 1) {
                m1960();
            }
            IL1Iii();
            return;
        }
        if (actionMasked == 2) {
            if (this.f3655IL1Iii == 1) {
                if (LL1IL(this.f3654I1I)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f3654I1I);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f1143lLi1LL;
                    int i5 = this.f3654I1I;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.f1139iILLL1[i5]);
                    m1953lIlii(this.iIi1.getLeft() + i6, this.iIi1.getTop() + i7, i6, i7);
                    m1945L1l(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i2 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i2);
                if (LL1IL(pointerId2)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f1135IL[pointerId2];
                    float f2 = y3 - this.f3657Ilil[pointerId2];
                    llI(f, f2, pointerId2);
                    if (this.f3655IL1Iii != 1) {
                        View viewIIlLiL2 = iIlLiL((int) x3, (int) y3);
                        if (m1955lLi1LL(viewIIlLiL2, f, f2) && m1943LlIl(viewIIlLiL2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            m1945L1l(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f3655IL1Iii == 1) {
                LlLI1(0.0f, 0.0f);
            }
            IL1Iii();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x4 = motionEvent.getX(actionIndex);
            float y4 = motionEvent.getY(actionIndex);
            m1950l1IIi1(x4, y4, pointerId3);
            if (this.f3655IL1Iii != 0) {
                if (m1947LlLLL((int) x4, (int) y4)) {
                    m1943LlIl(this.iIi1, pointerId3);
                    return;
                }
                return;
            } else {
                m1943LlIl(iIlLiL((int) x4, (int) y4), pointerId3);
                int i8 = this.f1136IiL[pointerId3];
                int i9 = this.LlLI1;
                if ((i8 & i9) != 0) {
                    this.f1141lIlii.onEdgeTouched(i8 & i9, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f3655IL1Iii == 1 && pointerId4 == this.f3654I1I) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i2);
                if (pointerId5 != this.f3654I1I) {
                    View viewIIlLiL3 = iIlLiL((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                    View view = this.iIi1;
                    if (viewIIlLiL3 == view && m1943LlIl(view, pointerId5)) {
                        i = this.f3654I1I;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                m1960();
            }
        }
        m1957il(pointerId4);
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int m19621() {
        return this.f3655IL1Iii;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m1963(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p038il.IL1Iii.I1I.m1963(android.view.MotionEvent):boolean");
    }
}
