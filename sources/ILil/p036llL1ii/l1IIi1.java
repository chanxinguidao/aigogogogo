package ILil.p036llL1ii;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;

/* compiled from: ViewOverlayApi14.java */
/* renamed from: ILil.ll丨L1ii.l1IIi1丨, reason: invalid class name */
/* loaded from: classes.dex */
public class l1IIi1 implements iILLl {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f3544IL1Iii;

    /* compiled from: ViewOverlayApi14.java */
    /* renamed from: ILil.ll丨L1ii.l1IIi1丨$IL1Iii */
    public static class IL1Iii extends ViewGroup {

        /* renamed from: I1I, reason: collision with root package name */
        public View f3545I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public ViewGroup f3546ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public l1IIi1 f3547Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public ArrayList<Drawable> f948IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f949lLi1LL;

        static {
            try {
                Class cls = Integer.TYPE;
                ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        public IL1Iii(Context context, ViewGroup viewGroup, View view, l1IIi1 l1iii1) {
            super(context);
            this.f948IL = null;
            this.f3546ILil = viewGroup;
            this.f3545I1I = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f3547Ilil = l1iii1;
        }

        public final void I1I() {
            if (this.f949lLi1LL) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        public void IL1Iii(Drawable drawable) {
            I1I();
            if (this.f948IL == null) {
                this.f948IL = new ArrayList<>();
            }
            if (this.f948IL.contains(drawable)) {
                return;
            }
            this.f948IL.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        public void ILil(View view) {
            I1I();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.f3546ILil && viewGroup.getParent() != null && iIlLiL.m1293L11(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f3546ILil.getLocationOnScreen(iArr2);
                    iIlLiL.m1285I1L11L(view, iArr[0] - iArr2[0]);
                    iIlLiL.m1287ILLIi(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        public final void Ilil(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f3546ILil.getLocationOnScreen(iArr2);
            this.f3545I1I.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public final void m1769IL() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f948IL;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f949lLi1LL = true;
                    this.f3546ILil.removeView(this);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            this.f3546ILil.getLocationOnScreen(new int[2]);
            this.f3545I1I.getLocationOnScreen(new int[2]);
            canvas.translate(r0[0] - r1[0], r0[1] - r1[1]);
            canvas.clipRect(new Rect(0, 0, this.f3545I1I.getWidth(), this.f3545I1I.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f948IL;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f948IL.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1770iILLL1(View view) {
            super.removeView(view);
            m1769IL();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f3546ILil == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (!(this.f3546ILil instanceof ViewGroup)) {
                invalidate(rect);
                return null;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int[] iArr2 = new int[2];
            Ilil(iArr2);
            rect.offset(iArr2[0], iArr2[1]);
            return super.invalidateChildInParent(iArr, rect);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1771lLi1LL(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f948IL;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                m1769IL();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        public boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f948IL) != null && arrayList.contains(drawable));
        }
    }

    public l1IIi1(Context context, ViewGroup viewGroup, View view) {
        this.f3544IL1Iii = new IL1Iii(context, viewGroup, view, this);
    }

    public static l1IIi1 Ilil(View view) {
        ViewGroup viewGroupM1768lLi1LL = m1768lLi1LL(view);
        if (viewGroupM1768lLi1LL == null) {
            return null;
        }
        int childCount = viewGroupM1768lLi1LL.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroupM1768lLi1LL.getChildAt(i);
            if (childAt instanceof IL1Iii) {
                return ((IL1Iii) childAt).f3547Ilil;
            }
        }
        return new LL1IL(viewGroupM1768lLi1LL.getContext(), viewGroupM1768lLi1LL, view);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ViewGroup m1768lLi1LL(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    @Override // ILil.p036llL1ii.iILLl
    public void IL1Iii(Drawable drawable) {
        this.f3544IL1Iii.IL1Iii(drawable);
    }

    @Override // ILil.p036llL1ii.iILLl
    public void ILil(Drawable drawable) {
        this.f3544IL1Iii.m1771lLi1LL(drawable);
    }
}
