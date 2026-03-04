package ILil.p036llL1ii;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.reflect.InvocationTargetException;

/* compiled from: GhostViewPort.java */
@SuppressLint({"ViewConstructor"})
/* renamed from: ILil.ll丨L1ii.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0135il extends ViewGroup implements iILLL1 {

    /* renamed from: I1I, reason: collision with root package name */
    public View f3567I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public ViewGroup f3568ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3569Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final View f959IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ViewTreeObserver.OnPreDrawListener f960iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Matrix f961lLi1LL;

    /* compiled from: GhostViewPort.java */
    /* renamed from: ILil.ll丨L1ii.丨il$IL1Iii */
    public class IL1Iii implements ViewTreeObserver.OnPreDrawListener {
        public IL1Iii() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            iIlLiL.m1295LIl(C0135il.this);
            C0135il c0135il = C0135il.this;
            ViewGroup viewGroup = c0135il.f3568ILil;
            if (viewGroup == null || (view = c0135il.f3567I1I) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            iIlLiL.m1295LIl(C0135il.this.f3568ILil);
            C0135il c0135il2 = C0135il.this;
            c0135il2.f3568ILil = null;
            c0135il2.f3567I1I = null;
            return true;
        }
    }

    public C0135il(View view) {
        super(view.getContext());
        this.f960iILLL1 = new IL1Iii();
        this.f959IL = view;
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    public static void I1I(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        IIi.m1757il(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        IIi.ILL(viewGroup, matrix);
    }

    public static C0135il ILil(View view, ViewGroup viewGroup, Matrix matrix) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IiL iiL;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        IiL iiLILil = IiL.ILil(viewGroup);
        C0135il c0135ilIlil = Ilil(view);
        int i = 0;
        if (c0135ilIlil != null && (iiL = (IiL) c0135ilIlil.getParent()) != iiLILil) {
            i = c0135ilIlil.f3569Ilil;
            iiL.removeView(c0135ilIlil);
            c0135ilIlil = null;
        }
        if (c0135ilIlil == null) {
            if (matrix == null) {
                matrix = new Matrix();
                I1I(view, viewGroup, matrix);
            }
            c0135ilIlil = new C0135il(view);
            c0135ilIlil.m1780IiL(matrix);
            if (iiLILil == null) {
                iiLILil = new IiL(viewGroup);
            } else {
                iiLILil.m1760iILLL1();
            }
            m1777IL(viewGroup, iiLILil);
            m1777IL(viewGroup, c0135ilIlil);
            iiLILil.IL1Iii(c0135ilIlil);
            c0135ilIlil.f3569Ilil = i;
        } else if (matrix != null) {
            c0135ilIlil.m1780IiL(matrix);
        }
        c0135ilIlil.f3569Ilil++;
        return c0135ilIlil;
    }

    public static C0135il Ilil(View view) {
        return (C0135il) view.getTag(llL1ii.ghost_view);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1777IL(View view, View view2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IIi.m1755iILLL1(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1778iILLL1(View view, C0135il c0135il) {
        view.setTag(llL1ii.ghost_view, c0135il);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1779lLi1LL(View view) {
        C0135il c0135ilIlil = Ilil(view);
        if (c0135ilIlil != null) {
            int i = c0135ilIlil.f3569Ilil - 1;
            c0135ilIlil.f3569Ilil = i;
            if (i <= 0) {
                ((IiL) c0135ilIlil.getParent()).removeView(c0135ilIlil);
            }
        }
    }

    @Override // ILil.p036llL1ii.iILLL1
    public void IL1Iii(ViewGroup viewGroup, View view) {
        this.f3568ILil = viewGroup;
        this.f3567I1I = view;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1780IiL(Matrix matrix) {
        this.f961lLi1LL = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super.onAttachedToWindow();
        m1778iILLL1(this.f959IL, this);
        this.f959IL.getViewTreeObserver().addOnPreDrawListener(this.f960iILLL1);
        IIi.m1754L11I(this.f959IL, 4);
        if (this.f959IL.getParent() != null) {
            ((View) this.f959IL.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        this.f959IL.getViewTreeObserver().removeOnPreDrawListener(this.f960iILLL1);
        IIi.m1754L11I(this.f959IL, 0);
        m1778iILLL1(this.f959IL, null);
        if (this.f959IL.getParent() != null) {
            ((View) this.f959IL.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ILil.IL1Iii(canvas, true);
        canvas.setMatrix(this.f961lLi1LL);
        IIi.m1754L11I(this.f959IL, 0);
        this.f959IL.invalidate();
        IIi.m1754L11I(this.f959IL, 4);
        drawChild(canvas, this.f959IL, getDrawingTime());
        ILil.IL1Iii(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, ILil.p036llL1ii.iILLL1
    public void setVisibility(int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super.setVisibility(i);
        if (Ilil(this.f959IL) == this) {
            IIi.m1754L11I(this.f959IL, i == 0 ? 4 : 0);
        }
    }
}
