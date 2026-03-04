package ILil.p020IiL.Lil;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* compiled from: AutoScrollHelper.java */
/* loaded from: classes.dex */
public abstract class IL1Iii implements View.OnTouchListener {
    public static final int iIi1 = ViewConfiguration.getTapTimeout();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f761ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public Runnable f3228Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final View f762IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f763IiL;
    public boolean Lil;
    public boolean LlLI1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f765L11I;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f767lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f768lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f769llL1ii;

    /* renamed from: ILil, reason: collision with root package name */
    public final C0049IL1Iii f3227ILil = new C0049IL1Iii();

    /* renamed from: I1I, reason: collision with root package name */
    public final Interpolator f3226I1I = new AccelerateInterpolator();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public float[] f770lLi1LL = {0.0f, 0.0f};

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public float[] f766iILLL1 = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: 丨il, reason: contains not printable characters */
    public float[] f771il = {0.0f, 0.0f};
    public float[] ILL = {0.0f, 0.0f};

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public float[] f764Ll1 = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* compiled from: AutoScrollHelper.java */
    /* renamed from: ILil.I丨iL.Lil.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0049IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public float f3229I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3230IL1Iii;
        public int ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3231ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public float f772IL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public float f777il;

        /* renamed from: Ilil, reason: collision with root package name */
        public long f3232Ilil = Long.MIN_VALUE;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public long f774L11I = -1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f776lLi1LL = 0;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f775iILLL1 = 0;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f773IiL = 0;

        public int I1I() {
            return this.f773IiL;
        }

        public void IL1Iii() {
            if (this.f776lLi1LL == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM1412iILLL1 = m1412iILLL1(Ilil(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.f776lLi1LL;
            this.f776lLi1LL = jCurrentAnimationTimeMillis;
            float f = j * fM1412iILLL1;
            this.f775iILLL1 = (int) (this.f3229I1I * f);
            this.f773IiL = (int) (f * this.f772IL);
        }

        public void ILL(int i) {
            this.f3230IL1Iii = i;
        }

        public int ILil() {
            return this.f775iILLL1;
        }

        public final float Ilil(long j) {
            if (j < this.f3232Ilil) {
                return 0.0f;
            }
            long j2 = this.f774L11I;
            if (j2 < 0 || j < j2) {
                return IL1Iii.Ilil((j - r0) / this.f3230IL1Iii, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f777il;
            return (1.0f - f) + (f * IL1Iii.Ilil((j - j2) / this.ILL, 0.0f, 1.0f));
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public int m1408IL() {
            float f = this.f3229I1I;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean m1409IiL() {
            return this.f774L11I > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f774L11I + ((long) this.ILL);
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public void m1410Ll1(float f, float f2) {
            this.f3229I1I = f;
            this.f772IL = f2;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m1411L11I() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.ILL = IL1Iii.m1396lLi1LL((int) (jCurrentAnimationTimeMillis - this.f3232Ilil), 0, this.f3231ILil);
            this.f777il = Ilil(jCurrentAnimationTimeMillis);
            this.f774L11I = jCurrentAnimationTimeMillis;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final float m1412iILLL1(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public void m1413lIiI() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3232Ilil = jCurrentAnimationTimeMillis;
            this.f774L11I = -1L;
            this.f776lLi1LL = jCurrentAnimationTimeMillis;
            this.f777il = 0.5f;
            this.f775iILLL1 = 0;
            this.f773IiL = 0;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m1414lLi1LL() {
            float f = this.f772IL;
            return (int) (f / Math.abs(f));
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public void m1415il(int i) {
            this.f3231ILil = i;
        }
    }

    /* compiled from: AutoScrollHelper.java */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii iL1Iii = IL1Iii.this;
            if (iL1Iii.LlLI1) {
                if (iL1Iii.f761ILl) {
                    iL1Iii.f761ILl = false;
                    iL1Iii.f3227ILil.m1413lIiI();
                }
                C0049IL1Iii c0049IL1Iii = IL1Iii.this.f3227ILil;
                if (c0049IL1Iii.m1409IiL() || !IL1Iii.this.I11li1()) {
                    IL1Iii.this.LlLI1 = false;
                    return;
                }
                IL1Iii iL1Iii2 = IL1Iii.this;
                if (iL1Iii2.Lil) {
                    iL1Iii2.Lil = false;
                    iL1Iii2.I1I();
                }
                c0049IL1Iii.IL1Iii();
                IL1Iii.this.mo1406il(c0049IL1Iii.ILil(), c0049IL1Iii.I1I());
                iIlLiL.iI(IL1Iii.this.f762IL, this);
            }
        }
    }

    public IL1Iii(View view) {
        this.f762IL = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        Lil(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        LlLI1(f3, f3);
        m1400Ll1(1);
        m1397ILl(Float.MAX_VALUE, Float.MAX_VALUE);
        iIi1(0.2f, 0.2f);
        iIlLiL(1.0f, 1.0f);
        ILL(iIi1);
        m1404lIlii(500);
        m1405llL1ii(500);
    }

    public static float Ilil(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m1396lLi1LL(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    public boolean I11li1() {
        C0049IL1Iii c0049IL1Iii = this.f3227ILil;
        int iM1414lLi1LL = c0049IL1Iii.m1414lLi1LL();
        int iM1408IL = c0049IL1Iii.m1408IL();
        return (iM1414lLi1LL != 0 && ILil(iM1414lLi1LL)) || (iM1408IL != 0 && IL1Iii(iM1408IL));
    }

    public void I1I() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f762IL.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract boolean IL1Iii(int i);

    public IL1Iii ILL(int i) {
        this.f765L11I = i;
        return this;
    }

    public abstract boolean ILil(int i);

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public IL1Iii m1397ILl(float f, float f2) {
        float[] fArr = this.f766iILLL1;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final float m1398IL(int i, float f, float f2, float f3) {
        float fM1399IiL = m1399IiL(this.f770lLi1LL[i], f2, this.f766iILLL1[i], f);
        if (fM1399IiL == 0.0f) {
            return 0.0f;
        }
        float f4 = this.f771il[i];
        float f5 = this.ILL[i];
        float f6 = this.f764Ll1[i];
        float f7 = f4 * f3;
        return fM1399IiL > 0.0f ? Ilil(fM1399IiL * f7, f5, f6) : -Ilil((-fM1399IiL) * f7, f5, f6);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final float m1399IiL(float f, float f2, float f3, float f4) {
        float interpolation;
        float fIlil = Ilil(f * f2, 0.0f, f3);
        float fM1402iILLL1 = m1402iILLL1(f2 - f4, fIlil) - m1402iILLL1(f4, fIlil);
        if (fM1402iILLL1 < 0.0f) {
            interpolation = -this.f3226I1I.getInterpolation(-fM1402iILLL1);
        } else {
            if (fM1402iILLL1 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f3226I1I.getInterpolation(fM1402iILLL1);
        }
        return Ilil(interpolation, -1.0f, 1.0f);
    }

    public IL1Iii Lil(float f, float f2) {
        float[] fArr = this.f764Ll1;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    public IL1Iii LlLI1(float f, float f2) {
        float[] fArr = this.ILL;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public IL1Iii m1400Ll1(int i) {
        this.f763IiL = i;
        return this;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1401L11I() {
        if (this.f761ILl) {
            this.LlLI1 = false;
        } else {
            this.f3227ILil.m1411L11I();
        }
    }

    public IL1Iii iIi1(float f, float f2) {
        float[] fArr = this.f770lLi1LL;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    public IL1Iii iIlLiL(float f, float f2) {
        float[] fArr = this.f771il;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final float m1402iILLL1(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.f763IiL;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.LlLI1 && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public IL1Iii m1403lIiI(boolean z) {
        if (this.f769llL1ii && !z) {
            m1401L11I();
        }
        this.f769llL1ii = z;
        return this;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public IL1Iii m1404lIlii(int i) {
        this.f3227ILil.ILL(i);
        return this;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii m1405llL1ii(int i) {
        this.f3227ILil.m1415il(i);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f769llL1ii
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m1401L11I()
            goto L58
        L1a:
            r5.Lil = r2
            r5.f767lIiI = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f762IL
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m1398IL(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f762IL
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m1398IL(r2, r7, r6, r3)
            ILil.I丨iL.Lil.IL1Iii$IL1Iii r7 = r5.f3227ILil
            r7.m1410Ll1(r0, r6)
            boolean r6 = r5.LlLI1
            if (r6 != 0) goto L58
            boolean r6 = r5.I11li1()
            if (r6 == 0) goto L58
            r5.m1407lL()
        L58:
            boolean r6 = r5.f768lIlii
            if (r6 == 0) goto L61
            boolean r6 = r5.LlLI1
            if (r6 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p020IiL.Lil.IL1Iii.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public abstract void mo1406il(int i, int i2);

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final void m1407lL() {
        int i;
        if (this.f3228Ilil == null) {
            this.f3228Ilil = new ILil();
        }
        this.LlLI1 = true;
        this.f761ILl = true;
        if (this.f767lIiI || (i = this.f765L11I) <= 0) {
            this.f3228Ilil.run();
        } else {
            iIlLiL.m1298LlLiLL(this.f762IL, this.f3228Ilil, i);
        }
        this.f767lIiI = true;
    }
}
