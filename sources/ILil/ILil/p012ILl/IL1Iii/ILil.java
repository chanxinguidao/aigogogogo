package ILil.ILil.p012ILl.IL1Iii;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;

/* compiled from: DrawableContainer.java */
/* loaded from: classes.dex */
public class ILil extends Drawable implements Drawable.Callback {

    /* renamed from: I1I, reason: collision with root package name */
    public Rect f2811I1I;
    public long ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public I1I f2812ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Drawable f2813Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Drawable f359IL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public long f361Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f362L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f363iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public C0031ILil f364lIiI;

    /* renamed from: 丨il, reason: contains not printable characters */
    public Runnable f366il;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f365lLi1LL = 255;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f360IiL = -1;

    /* compiled from: DrawableContainer.java */
    public static abstract class I1I extends Drawable.ConstantState {
        public boolean I11L;
        public boolean I11li1;

        /* renamed from: I1I, reason: collision with root package name */
        public int f2814I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ILil f2815IL1Iii;
        public Rect ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public Resources f2816ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public int f367ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f2817Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f368IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int f369IiL;

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public ColorFilter f370L111;
        public boolean LL1IL;
        public int Lil;
        public int LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f371Ll1;

        /* renamed from: L丨1l, reason: contains not printable characters */
        public boolean f372L1l;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f373L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public int f374LlLLL;
        public int iIi1;
        public boolean iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public Drawable[] f375iILLL1;

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public boolean f376l1IIi1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public boolean f377lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public int f378lIII;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public boolean f379lIlii;
        public PorterDuff.Mode llI;
        public boolean llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f380llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public SparseArray<Drawable.ConstantState> f381lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean f382il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public boolean f383lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public boolean f384l;

        /* renamed from: 丨丨, reason: contains not printable characters */
        public ColorStateList f385;

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public boolean f386LLlI1;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public int f3871;

        public I1I(I1I i1i, ILil iLil, Resources resources) {
            this.f2814I1I = 160;
            this.f373L11I = false;
            this.f371Ll1 = false;
            this.llliI = true;
            this.f374LlLLL = 0;
            this.f378lIII = 0;
            this.f2815IL1Iii = iLil;
            this.f2816ILil = resources != null ? resources : i1i != null ? i1i.f2816ILil : null;
            int iM807lLi1LL = ILil.m807lLi1LL(resources, i1i != null ? i1i.f2814I1I : 0);
            this.f2814I1I = iM807lLi1LL;
            if (i1i == null) {
                this.f375iILLL1 = new Drawable[10];
                this.f369IiL = 0;
                return;
            }
            this.f368IL = i1i.f368IL;
            this.f2817Ilil = i1i.f2817Ilil;
            this.f383lL = true;
            this.I11L = true;
            this.f373L11I = i1i.f373L11I;
            this.f371Ll1 = i1i.f371Ll1;
            this.llliI = i1i.llliI;
            this.f384l = i1i.f384l;
            this.f3871 = i1i.f3871;
            this.f374LlLLL = i1i.f374LlLLL;
            this.f378lIII = i1i.f378lIII;
            this.LL1IL = i1i.LL1IL;
            this.f370L111 = i1i.f370L111;
            this.f386LLlI1 = i1i.f386LLlI1;
            this.f385 = i1i.f385;
            this.llI = i1i.llI;
            this.f376l1IIi1 = i1i.f376l1IIi1;
            this.f372L1l = i1i.f372L1l;
            if (i1i.f2814I1I == iM807lLi1LL) {
                if (i1i.f382il) {
                    this.ILL = new Rect(i1i.ILL);
                    this.f382il = true;
                }
                if (i1i.f377lIiI) {
                    this.f367ILl = i1i.f367ILl;
                    this.Lil = i1i.Lil;
                    this.LlLI1 = i1i.LlLI1;
                    this.f380llL1ii = i1i.f380llL1ii;
                    this.f377lIiI = true;
                }
            }
            if (i1i.f379lIlii) {
                this.iIi1 = i1i.iIi1;
                this.f379lIlii = true;
            }
            if (i1i.iIlLiL) {
                this.I11li1 = i1i.I11li1;
                this.iIlLiL = true;
            }
            Drawable[] drawableArr = i1i.f375iILLL1;
            this.f375iILLL1 = new Drawable[drawableArr.length];
            this.f369IiL = i1i.f369IiL;
            SparseArray<Drawable.ConstantState> sparseArray = i1i.f381lLi1LL;
            if (sparseArray != null) {
                this.f381lLi1LL = sparseArray.clone();
            } else {
                this.f381lLi1LL = new SparseArray<>(this.f369IiL);
            }
            int i = this.f369IiL;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2] != null) {
                    Drawable.ConstantState constantState = drawableArr[i2].getConstantState();
                    if (constantState != null) {
                        this.f381lLi1LL.put(i2, constantState);
                    } else {
                        this.f375iILLL1[i2] = drawableArr[i2];
                    }
                }
            }
        }

        public final boolean I11L(int i, int i2) {
            int i3 = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                if (drawableArr[i4] != null) {
                    boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawableArr[i4].setLayoutDirection(i) : false;
                    if (i4 == i2) {
                        z = layoutDirection;
                    }
                }
            }
            this.f3871 = i;
            return z;
        }

        public final void I11li1(int i) {
            this.f374LlLLL = i;
        }

        public synchronized boolean I1I() {
            if (this.f383lL) {
                return this.I11L;
            }
            Ilil();
            this.f383lL = true;
            int i = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.I11L = false;
                    return false;
                }
            }
            this.I11L = true;
            return true;
        }

        public final int IL1Iii(Drawable drawable) {
            int i = this.f369IiL;
            if (i >= this.f375iILLL1.length) {
                Lil(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2815IL1Iii);
            this.f375iILLL1[i] = drawable;
            this.f369IiL++;
            this.f2817Ilil = drawable.getChangingConfigurations() | this.f2817Ilil;
            LlLI1();
            this.ILL = null;
            this.f382il = false;
            this.f377lIiI = false;
            this.f383lL = false;
            return i;
        }

        public final int ILL() {
            if (!this.f377lIiI) {
                m812IL();
            }
            return this.LlLI1;
        }

        public final void ILil(Resources.Theme theme) {
            if (theme != null) {
                Ilil();
                int i = this.f369IiL;
                Drawable[] drawableArr = this.f375iILLL1;
                for (int i2 = 0; i2 < i; i2++) {
                    if (drawableArr[i2] != null && drawableArr[i2].canApplyTheme()) {
                        drawableArr[i2].applyTheme(theme);
                        this.f2817Ilil |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m822l(theme.getResources());
            }
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public final int m811ILl() {
            if (this.f379lIlii) {
                return this.iIi1;
            }
            Ilil();
            int i = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.iIi1 = opacity;
            this.f379lIlii = true;
            return opacity;
        }

        public final void Ilil() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f381lLi1LL;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f375iILLL1[this.f381lLi1LL.keyAt(i)] = iIi1(this.f381lLi1LL.valueAt(i).newDrawable(this.f2816ILil));
                }
                this.f381lLi1LL = null;
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m812IL() {
            this.f377lIiI = true;
            Ilil();
            int i = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            this.Lil = -1;
            this.f367ILl = -1;
            this.f380llL1ii = 0;
            this.LlLI1 = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f367ILl) {
                    this.f367ILl = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.Lil) {
                    this.Lil = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.LlLI1) {
                    this.LlLI1 = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f380llL1ii) {
                    this.f380llL1ii = minimumHeight;
                }
            }
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final int m813IiL() {
            return this.f369IiL;
        }

        public void Lil(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            System.arraycopy(this.f375iILLL1, 0, drawableArr, 0, i);
            this.f375iILLL1 = drawableArr;
        }

        public void LlLI1() {
            this.f379lIlii = false;
            this.iIlLiL = false;
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final Rect m814Ll1() {
            Rect rect = null;
            if (this.f373L11I) {
                return null;
            }
            Rect rect2 = this.ILL;
            if (rect2 != null || this.f382il) {
                return rect2;
            }
            Ilil();
            Rect rect3 = new Rect();
            int i = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.f382il = true;
            this.ILL = rect;
            return rect;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final int m815L11I() {
            if (!this.f377lIiI) {
                m812IL();
            }
            return this.Lil;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f369IiL;
            Drawable[] drawableArr = this.f375iILLL1;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f381lLi1LL.get(i2);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f368IL | this.f2817Ilil;
        }

        public final Drawable iIi1(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f3871);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f2815IL1Iii);
            return drawableMutate;
        }

        public final void iIlLiL(boolean z) {
            this.f371Ll1 = z;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Drawable m816iILLL1(int i) {
            int iIndexOfKey;
            Drawable drawable = this.f375iILLL1[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f381lLi1LL;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableIIi1 = iIi1(this.f381lLi1LL.valueAt(iIndexOfKey).newDrawable(this.f2816ILil));
            this.f375iILLL1[i] = drawableIIi1;
            this.f381lLi1LL.removeAt(iIndexOfKey);
            if (this.f381lLi1LL.size() == 0) {
                this.f381lLi1LL = null;
            }
            return drawableIIi1;
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public final int m817lIiI() {
            if (!this.f377lIiI) {
                m812IL();
            }
            return this.f367ILl;
        }

        /* renamed from: lI丨lii */
        public abstract void mo803lIlii();

        public final void llliI(boolean z) {
            this.f373L11I = z;
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public final boolean m818llL1ii() {
            return this.f371Ll1;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int m819lLi1LL() {
            return this.f375iILLL1.length;
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public final int m820il() {
            if (!this.f377lIiI) {
                m812IL();
            }
            return this.f380llL1ii;
        }

        /* renamed from: 丨lL, reason: contains not printable characters */
        public final void m821lL(int i) {
            this.f378lIII = i;
        }

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public final void m822l(Resources resources) {
            if (resources != null) {
                this.f2816ILil = resources;
                int iM807lLi1LL = ILil.m807lLi1LL(resources, this.f2814I1I);
                int i = this.f2814I1I;
                this.f2814I1I = iM807lLi1LL;
                if (i != iM807lLi1LL) {
                    this.f377lIiI = false;
                    this.f382il = false;
                }
            }
        }
    }

    /* compiled from: DrawableContainer.java */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.this.IL1Iii(true);
            ILil.this.invalidateSelf();
        }
    }

    /* compiled from: DrawableContainer.java */
    /* renamed from: ILil.ILil.IL丨丨l.IL1Iii.ILil$ILil, reason: collision with other inner class name */
    public static class C0031ILil implements Drawable.Callback {

        /* renamed from: ILil, reason: collision with root package name */
        public Drawable.Callback f2819ILil;

        public Drawable.Callback IL1Iii() {
            Drawable.Callback callback = this.f2819ILil;
            this.f2819ILil = null;
            return callback;
        }

        public C0031ILil ILil(Drawable.Callback callback) {
            this.f2819ILil = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f2819ILil;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2819ILil;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m807lLi1LL(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    public int I1I() {
        return this.f360IiL;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void IL1Iii(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f363iILLL1 = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f359IL
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L38
            long r9 = r13.ILL
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f365lLi1LL
            r3.setAlpha(r9)
            r13.ILL = r7
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r9 = r13.f2812ILil
            int r9 = r9.f374LlLLL
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f365lLi1LL
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.ILL = r7
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f2813Ilil
            if (r9 == 0) goto L65
            long r10 = r13.f361Ll1
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f2813Ilil = r0
            r13.f361Ll1 = r7
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r4 = r13.f2812ILil
            int r4 = r4.f378lIII
            int r3 = r3 / r4
            int r4 = r13.f365lLi1LL
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f361Ll1 = r7
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f366il
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p012ILl.IL1Iii.ILil.IL1Iii(boolean):void");
    }

    public I1I ILil() {
        throw null;
    }

    public final boolean Ilil() {
        return isAutoMirrored() && ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1455lLi1LL(this) == 1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m808IL(Drawable drawable) {
        if (this.f364lIiI == null) {
            this.f364lIiI = new C0031ILil();
        }
        C0031ILil c0031ILil = this.f364lIiI;
        c0031ILil.ILil(drawable.getCallback());
        drawable.setCallback(c0031ILil);
        try {
            if (this.f2812ILil.f374LlLLL <= 0 && this.f363iILLL1) {
                drawable.setAlpha(this.f365lLi1LL);
            }
            I1I i1i = this.f2812ILil;
            if (i1i.f386LLlI1) {
                drawable.setColorFilter(i1i.f370L111);
            } else {
                if (i1i.f376l1IIi1) {
                    ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawable, i1i.f385);
                }
                I1I i1i2 = this.f2812ILil;
                if (i1i2.f372L1l) {
                    ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(drawable, i1i2.llI);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2812ILil.llliI);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            if (i >= 19) {
                drawable.setAutoMirrored(this.f2812ILil.LL1IL);
            }
            Rect rect = this.f2811I1I;
            if (i >= 21 && rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f364lIiI.IL1Iii());
        }
    }

    /* renamed from: I丨iL */
    public void mo794IiL(I1I i1i) {
        this.f2812ILil = i1i;
        int i = this.f360IiL;
        if (i >= 0) {
            Drawable drawableM816iILLL1 = i1i.m816iILLL1(i);
            this.f359IL = drawableM816iILLL1;
            if (drawableM816iILLL1 != null) {
                m808IL(drawableM816iILLL1);
            }
        }
        this.f2813Ilil = null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m809L11I(Resources resources) {
        this.f2812ILil.m822l(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f2812ILil.ILil(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f2812ILil.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2813Ilil;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f365lLi1LL;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f2812ILil.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f2812ILil.I1I()) {
            return null;
        }
        this.f2812ILil.f368IL = getChangingConfigurations();
        return this.f2812ILil;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f359IL;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f2811I1I;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f2812ILil.m818llL1ii()) {
            return this.f2812ILil.m815L11I();
        }
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f2812ILil.m818llL1ii()) {
            return this.f2812ILil.m817lIiI();
        }
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f2812ILil.m818llL1ii()) {
            return this.f2812ILil.m820il();
        }
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f2812ILil.m818llL1ii()) {
            return this.f2812ILil.ILL();
        }
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f359IL;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f2812ILil.m811ILl();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM814Ll1 = this.f2812ILil.m814Ll1();
        if (rectM814Ll1 != null) {
            rect.set(rectM814Ll1);
            padding = (rectM814Ll1.right | ((rectM814Ll1.left | rectM814Ll1.top) | rectM814Ll1.bottom)) != 0;
        } else {
            Drawable drawable = this.f359IL;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (Ilil()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m810iILLL1(int r10) {
        /*
            r9 = this;
            int r0 = r9.f360IiL
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r0 = r9.f2812ILil
            int r0 = r0.f378lIII
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f2813Ilil
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f359IL
            if (r0 == 0) goto L29
            r9.f2813Ilil = r0
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r0 = r9.f2812ILil
            int r0 = r0.f378lIII
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f361Ll1 = r0
            goto L35
        L29:
            r9.f2813Ilil = r4
            r9.f361Ll1 = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f359IL
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r0 = r9.f2812ILil
            int r1 = r0.f369IiL
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.m816iILLL1(r10)
            r9.f359IL = r0
            r9.f360IiL = r10
            if (r0 == 0) goto L5a
            ILil.ILil.IL丨丨l.IL1Iii.ILil$I1I r10 = r9.f2812ILil
            int r10 = r10.f374LlLLL
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.ILL = r2
        L51:
            r9.m808IL(r0)
            goto L5a
        L55:
            r9.f359IL = r4
            r10 = -1
            r9.f360IiL = r10
        L5a:
            long r0 = r9.ILL
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f361Ll1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f366il
            if (r0 != 0) goto L73
            ILil.ILil.IL丨丨l.IL1Iii.ILil$IL1Iii r0 = new ILil.ILil.IL丨丨l.IL1Iii.ILil$IL1Iii
            r0.<init>()
            r9.f366il = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.IL1Iii(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p012ILl.IL1Iii.ILil.m810iILLL1(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        I1I i1i = this.f2812ILil;
        if (i1i != null) {
            i1i.LlLI1();
        }
        if (drawable != this.f359IL || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2812ILil.LL1IL;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f2813Ilil;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2813Ilil = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f359IL;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f363iILLL1) {
                this.f359IL.setAlpha(this.f365lLi1LL);
            }
        }
        if (this.f361Ll1 != 0) {
            this.f361Ll1 = 0L;
            z = true;
        }
        if (this.ILL != 0) {
            this.ILL = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f362L11I && super.mutate() == this) {
            I1I i1iILil = ILil();
            i1iILil.mo803lIlii();
            mo794IiL(i1iILil);
            this.f362L11I = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2813Ilil;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f359IL;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f2812ILil.I11L(i, I1I());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f2813Ilil;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f359IL;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2813Ilil;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f359IL;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f359IL || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f363iILLL1 && this.f365lLi1LL == i) {
            return;
        }
        this.f363iILLL1 = true;
        this.f365lLi1LL = i;
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            if (this.ILL == 0) {
                drawable.setAlpha(i);
            } else {
                IL1Iii(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        I1I i1i = this.f2812ILil;
        if (i1i.LL1IL != z) {
            i1i.LL1IL = z;
            Drawable drawable = this.f359IL;
            if (drawable != null) {
                ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1456il(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        I1I i1i = this.f2812ILil;
        i1i.f386LLlI1 = true;
        if (i1i.f370L111 != colorFilter) {
            i1i.f370L111 = colorFilter;
            Drawable drawable = this.f359IL;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        I1I i1i = this.f2812ILil;
        if (i1i.llliI != z) {
            i1i.llliI = z;
            Drawable drawable = this.f359IL;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.ILL(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f2811I1I;
        if (rect == null) {
            this.f2811I1I = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f359IL;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1449Ll1(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        I1I i1i = this.f2812ILil;
        i1i.f376l1IIi1 = true;
        if (i1i.f385 != colorStateList) {
            i1i.f385 = colorStateList;
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(this.f359IL, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        I1I i1i = this.f2812ILil;
        i1i.f372L1l = true;
        if (i1i.llI != mode) {
            i1i.llI = mode;
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(this.f359IL, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f2813Ilil;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f359IL;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f359IL || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
