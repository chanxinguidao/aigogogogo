package ILil.Lil.p029IL;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FastScroller.java */
/* renamed from: ILil.Lil.I丨L.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends RecyclerView.Lil implements RecyclerView.iIi1 {

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static final int[] f831L111 = {R.attr.state_pressed};

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final int[] f832LLlI1 = new int[0];

    /* renamed from: I1I, reason: collision with root package name */
    public final StateListDrawable f3370I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final int f3371IL1Iii;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f3372ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f833ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f3373Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Drawable f834IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final Drawable f835IiL;
    public final RecyclerView.iIlLiL LL1IL;
    public int Lil;
    public float LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f836Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f837L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public int f838LlLLL;
    public RecyclerView iIi1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final StateListDrawable f839iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public float f840lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final Runnable f841lIII;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f844lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int f845il;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final ValueAnimator f8481;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f843llL1ii = 0;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f842lIlii = 0;
    public boolean iIlLiL = false;
    public boolean I11li1 = false;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public int f846lL = 0;
    public int I11L = 0;
    public final int[] llliI = new int[2];

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final int[] f847l = new int[2];

    /* compiled from: FastScroller.java */
    /* renamed from: ILil.Lil.I丨L.I丨L$I1I */
    public class I1I extends AnimatorListenerAdapter {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3374IL1Iii = false;

        public I1I() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3374IL1Iii = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3374IL1Iii) {
                this.f3374IL1Iii = false;
                return;
            }
            if (((Float) IL.this.f8481.getAnimatedValue()).floatValue() == 0.0f) {
                IL il = IL.this;
                il.f838LlLLL = 0;
                il.iIi1(0);
            } else {
                IL il2 = IL.this;
                il2.f838LlLLL = 2;
                il2.LlLI1();
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: ILil.Lil.I丨L.I丨L$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL.this.ILL(500);
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: ILil.Lil.I丨L.I丨L$ILil */
    public class ILil extends RecyclerView.iIlLiL {
        public ILil() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.iIlLiL
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            IL.this.m1593lL(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: ILil.Lil.I丨L.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public class C0059IL implements ValueAnimator.AnimatorUpdateListener {
        public C0059IL() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            IL.this.f3370I1I.setAlpha(iFloatValue);
            IL.this.f834IL.setAlpha(iFloatValue);
            IL.this.LlLI1();
        }
    }

    public IL(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8481 = valueAnimatorOfFloat;
        this.f838LlLLL = 0;
        this.f841lIII = new IL1Iii();
        this.LL1IL = new ILil();
        this.f3370I1I = stateListDrawable;
        this.f834IL = drawable;
        this.f839iILLL1 = stateListDrawable2;
        this.f835IiL = drawable2;
        this.f3373Ilil = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f844lLi1LL = Math.max(i, drawable.getIntrinsicWidth());
        this.f837L11I = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f845il = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3371IL1Iii = i2;
        this.f3372ILil = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new I1I());
        valueAnimatorOfFloat.addUpdateListener(new C0059IL());
        m1583IL(recyclerView);
    }

    public final void I11L(float f) {
        int[] iArrM1592il = m1592il();
        float fMax = Math.max(iArrM1592il[0], Math.min(iArrM1592il[1], f));
        if (Math.abs(this.f836Ll1 - fMax) < 2.0f) {
            return;
        }
        int iM1589lIlii = m1589lIlii(this.f840lIiI, fMax, iArrM1592il, this.iIi1.computeVerticalScrollRange(), this.iIi1.computeVerticalScrollOffset(), this.f842lIlii);
        if (iM1589lIlii != 0) {
            this.iIi1.scrollBy(0, iM1589lIlii);
        }
        this.f840lIiI = fMax;
    }

    public void I11li1() {
        int i = this.f838LlLLL;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.f8481.cancel();
            }
        }
        this.f838LlLLL = 1;
        ValueAnimator valueAnimator = this.f8481;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f8481.setDuration(500L);
        this.f8481.setStartDelay(0L);
        this.f8481.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.iIi1
    public void I1I(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.iIi1
    public void IL1Iii(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f846lL == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zLil = Lil(motionEvent.getX(), motionEvent.getY());
            boolean zM1582ILl = m1582ILl(motionEvent.getX(), motionEvent.getY());
            if (zLil || zM1582ILl) {
                if (zM1582ILl) {
                    this.I11L = 1;
                    this.LlLI1 = (int) motionEvent.getX();
                } else if (zLil) {
                    this.I11L = 2;
                    this.f840lIiI = (int) motionEvent.getY();
                }
                iIi1(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f846lL == 2) {
            this.f840lIiI = 0.0f;
            this.LlLI1 = 0.0f;
            iIi1(1);
            this.I11L = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f846lL == 2) {
            I11li1();
            if (this.I11L == 1) {
                m1585Ll1(motionEvent.getX());
            }
            if (this.I11L == 2) {
                I11L(motionEvent.getY());
            }
        }
    }

    public void ILL(int i) {
        int i2 = this.f838LlLLL;
        if (i2 == 1) {
            this.f8481.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.f838LlLLL = 3;
        ValueAnimator valueAnimator = this.f8481;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f8481.setDuration(i);
        this.f8481.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.iIi1
    public boolean ILil(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i = this.f846lL;
        if (i == 1) {
            boolean zLil = Lil(motionEvent.getX(), motionEvent.getY());
            boolean zM1582ILl = m1582ILl(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zLil && !zM1582ILl) {
                return false;
            }
            if (zM1582ILl) {
                this.I11L = 1;
                this.LlLI1 = (int) motionEvent.getX();
            } else if (zLil) {
                this.I11L = 2;
                this.f840lIiI = (int) motionEvent.getY();
            }
            iIi1(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m1582ILl(float f, float f2) {
        if (f2 >= this.f842lIlii - this.f837L11I) {
            int i = this.Lil;
            int i2 = this.f833ILl;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    public final void Ilil() {
        this.iIi1.removeCallbacks(this.f841lIII);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1583IL(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.iIi1;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m1591lLi1LL();
        }
        this.iIi1 = recyclerView;
        if (recyclerView != null) {
            iIlLiL();
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m1584IiL(Canvas canvas) {
        int i = this.f843llL1ii;
        int i2 = this.f3373Ilil;
        int i3 = i - i2;
        int i4 = this.f836Ll1;
        int i5 = this.ILL;
        int i6 = i4 - (i5 / 2);
        this.f3370I1I.setBounds(0, 0, i2, i5);
        this.f834IL.setBounds(0, 0, this.f844lLi1LL, this.f842lIlii);
        if (!m1588lIiI()) {
            canvas.translate(i3, 0.0f);
            this.f834IL.draw(canvas);
            canvas.translate(0.0f, i6);
            this.f3370I1I.draw(canvas);
            canvas.translate(-i3, -i6);
            return;
        }
        this.f834IL.draw(canvas);
        canvas.translate(this.f3373Ilil, i6);
        canvas.scale(-1.0f, 1.0f);
        this.f3370I1I.draw(canvas);
        canvas.scale(1.0f, 1.0f);
        canvas.translate(-this.f3373Ilil, -i6);
    }

    public boolean Lil(float f, float f2) {
        if (!m1588lIiI() ? f >= this.f843llL1ii - this.f3373Ilil : f <= this.f3373Ilil / 2) {
            int i = this.f836Ll1;
            int i2 = this.ILL;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    public void LlLI1() {
        this.iIi1.invalidate();
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1585Ll1(float f) {
        int[] iArrM1586L11I = m1586L11I();
        float fMax = Math.max(iArrM1586L11I[0], Math.min(iArrM1586L11I[1], f));
        if (Math.abs(this.Lil - fMax) < 2.0f) {
            return;
        }
        int iM1589lIlii = m1589lIlii(this.LlLI1, fMax, iArrM1586L11I, this.iIi1.computeHorizontalScrollRange(), this.iIi1.computeHorizontalScrollOffset(), this.f843llL1ii);
        if (iM1589lIlii != 0) {
            this.iIi1.scrollBy(iM1589lIlii, 0);
        }
        this.LlLI1 = fMax;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int[] m1586L11I() {
        int[] iArr = this.f847l;
        int i = this.f3372ILil;
        iArr[0] = i;
        iArr[1] = this.f843llL1ii - i;
        return iArr;
    }

    public void iIi1(int i) {
        if (i == 2 && this.f846lL != 2) {
            this.f3370I1I.setState(f831L111);
            Ilil();
        }
        if (i == 0) {
            LlLI1();
        } else {
            I11li1();
        }
        if (this.f846lL == 2 && i != 2) {
            this.f3370I1I.setState(f832LLlI1);
            m1590llL1ii(1200);
        } else if (i == 1) {
            m1590llL1ii(1500);
        }
        this.f846lL = i;
    }

    public final void iIlLiL() {
        this.iIi1.addItemDecoration(this);
        this.iIi1.addOnItemTouchListener(this);
        this.iIi1.addOnScrollListener(this.LL1IL);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1587iILLL1(Canvas canvas) {
        int i = this.f842lIlii;
        int i2 = this.f837L11I;
        int i3 = this.Lil;
        int i4 = this.f833ILl;
        this.f839iILLL1.setBounds(0, 0, i4, i2);
        this.f835IiL.setBounds(0, 0, this.f843llL1ii, this.f845il);
        canvas.translate(0.0f, i - i2);
        this.f835IiL.draw(canvas);
        canvas.translate(i3 - (i4 / 2), 0.0f);
        this.f839iILLL1.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m1588lIiI() {
        return iIlLiL.m1330l(this.iIi1) == 1;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final int m1589lIlii(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m1590llL1ii(int i) {
        Ilil();
        this.iIi1.postDelayed(this.f841lIII, i);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1591lLi1LL() {
        this.iIi1.removeItemDecoration(this);
        this.iIi1.removeOnItemTouchListener(this);
        this.iIi1.removeOnScrollListener(this.LL1IL);
        Ilil();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Lil
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1 c1) {
        if (this.f843llL1ii != this.iIi1.getWidth() || this.f842lIlii != this.iIi1.getHeight()) {
            this.f843llL1ii = this.iIi1.getWidth();
            this.f842lIlii = this.iIi1.getHeight();
            iIi1(0);
        } else if (this.f838LlLLL != 0) {
            if (this.iIlLiL) {
                m1584IiL(canvas);
            }
            if (this.I11li1) {
                m1587iILLL1(canvas);
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int[] m1592il() {
        int[] iArr = this.llliI;
        int i = this.f3372ILil;
        iArr[0] = i;
        iArr[1] = this.f842lIlii - i;
        return iArr;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m1593lL(int i, int i2) {
        int iComputeVerticalScrollRange = this.iIi1.computeVerticalScrollRange();
        int i3 = this.f842lIlii;
        this.iIlLiL = iComputeVerticalScrollRange - i3 > 0 && i3 >= this.f3371IL1Iii;
        int iComputeHorizontalScrollRange = this.iIi1.computeHorizontalScrollRange();
        int i4 = this.f843llL1ii;
        boolean z = iComputeHorizontalScrollRange - i4 > 0 && i4 >= this.f3371IL1Iii;
        this.I11li1 = z;
        boolean z2 = this.iIlLiL;
        if (!z2 && !z) {
            if (this.f846lL != 0) {
                iIi1(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            this.f836Ll1 = (int) ((f * (i2 + (f / 2.0f))) / iComputeVerticalScrollRange);
            this.ILL = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (this.I11li1) {
            float f2 = i4;
            this.Lil = (int) ((f2 * (i + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f833ILl = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = this.f846lL;
        if (i5 == 0 || i5 == 1) {
            iIi1(1);
        }
    }
}
