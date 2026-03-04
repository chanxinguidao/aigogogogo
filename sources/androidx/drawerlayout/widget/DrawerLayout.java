package androidx.drawerlayout.widget;

import ILil.p020IiL.p021ILl.LL1IL.I1I;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p038il.IL1Iii.I1I;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.customview.view.AbsSavedState;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import org.opencv.calib3d.Calib3d;
import org.opencv.videoio.Videoio;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: L11丨, reason: contains not printable characters */
    public static final boolean f1685L11;

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static final int[] f1686LIll = {R.attr.colorPrimaryDark};

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public static final int[] f1687ill = {R.attr.layout_gravity};

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final boolean f1688;
    public float I11L;
    public List<IL> I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public float f4092I1I;
    public final lLi1LL ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final I1I f4093ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1689ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4094Ilil;

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public Matrix f1690IIi;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1691IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final ILil.p038il.IL1Iii.I1I f1692IiL;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f1693L111;
    public Object LL1IL;
    public int Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f1694Ll1;

    /* renamed from: L丨1l, reason: contains not printable characters */
    public final ArrayList<View> f1695L1l;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ILil.p038il.IL1Iii.I1I f1696L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public CharSequence f1697LlLLL;
    public boolean iIi1;
    public IL iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Paint f1698iILLL1;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public Drawable f1699l1IIi1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f1700lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public CharSequence f1701lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1702lIlii;
    public Drawable llI;
    public Drawable llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f1703llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f1704lLi1LL;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public Rect f1705iILLl;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final lLi1LL f1706il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public float f1707lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public Drawable f1708l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public Drawable f1709;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Drawable f1710LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Drawable f17111;

    public static final class I1I extends ILil.p020IiL.p021ILl.IL1Iii {
        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityNodeInfo(View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            super.onInitializeAccessibilityNodeInfo(view, i1i);
            if (DrawerLayout.m2404l(view)) {
                return;
            }
            i1i.LI11(null);
        }
    }

    public class IL1Iii implements View.OnApplyWindowInsetsListener {
        public IL1Iii(DrawerLayout drawerLayout) {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m2419ill(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class ILil extends ILil.p020IiL.p021ILl.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Rect f4095IL1Iii = new Rect();

        public ILil() {
        }

        public final void IL1Iii(ILil.p020IiL.p021ILl.LL1IL.I1I i1i, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m2404l(childAt)) {
                    i1i.I1I(childAt);
                }
            }
        }

        public final void ILil(ILil.p020IiL.p021ILl.LL1IL.I1I i1i, ILil.p020IiL.p021ILl.LL1IL.I1I i1i2) {
            Rect rect = this.f4095IL1Iii;
            i1i2.m1250Ll1(rect);
            i1i.m1239ILLIi(rect);
            i1i2.m1264lIiI(rect);
            i1i.m1271li11(rect);
            i1i.m1268l(i1i2.m1247LIll());
            i1i.m1275i11LL(i1i2.iIlLiL());
            i1i.m1246LIl(i1i2.Lil());
            i1i.m1258iiIIi11(i1i2.m1267llL1ii());
            i1i.m1274i11i(i1i2.m1245L111());
            i1i.iI(i1i2.LL1IL());
            i1i.lL(i1i2.m1281LLlI1());
            i1i.l1Lll(i1i2.m1280());
            i1i.m1253iI1iI(i1i2.m12821());
            i1i.m1260i1I1I1l(i1i2.m1276iILLl());
            i1i.m1263lIIiIlL(i1i2.llI());
            i1i.IL1Iii(i1i2.m1277il());
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM2406ILl = DrawerLayout.this.m2406ILl();
            if (viewM2406ILl == null) {
                return true;
            }
            CharSequence charSequenceM2424llL1ii = DrawerLayout.this.m2424llL1ii(DrawerLayout.this.m2423lIlii(viewM2406ILl));
            if (charSequenceM2424llL1ii == null) {
                return true;
            }
            text.add(charSequenceM2424llL1ii);
            return true;
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityNodeInfo(View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            if (DrawerLayout.f1688) {
                super.onInitializeAccessibilityNodeInfo(view, i1i);
            } else {
                ILil.p020IiL.p021ILl.LL1IL.I1I i1iM1233L11 = ILil.p020IiL.p021ILl.LL1IL.I1I.m1233L11(i1i);
                super.onInitializeAccessibilityNodeInfo(view, i1iM1233L11);
                i1i.m12721(view);
                Object objM1331 = iIlLiL.m1331(view);
                if (objM1331 instanceof View) {
                    i1i.LI11((View) objM1331);
                }
                ILil(i1i, i1iM1233L11);
                i1iM1233L11.m1238IIiI();
                IL1Iii(i1i, (ViewGroup) view);
            }
            i1i.m1246LIl(DrawerLayout.class.getName());
            i1i.lL(false);
            i1i.l1Lll(false);
            i1i.m1270lliiI1(I1I.IL1Iii.f3153Ilil);
            i1i.m1270lliiI1(I1I.IL1Iii.f706lLi1LL);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f1688 || DrawerLayout.m2404l(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$I丨L, reason: invalid class name */
    public interface IL {
        void I1I(int i);

        void IL1Iii(View view);

        void ILil(View view);

        /* renamed from: I丨L, reason: contains not printable characters */
        void m2432IL(View view, float f);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends I1I.AbstractC0069I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public final Runnable f4103I1I = new IL1Iii();

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int f4104IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public ILil.p038il.IL1Iii.I1I f4105ILil;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$l丨Li1LL$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                lLi1LL.this.ILil();
            }
        }

        public lLi1LL(int i) {
            this.f4104IL1Iii = i;
        }

        public void I1I() {
            DrawerLayout.this.removeCallbacks(this.f4103I1I);
        }

        public final void IL1Iii() {
            View viewM2414Ll1 = DrawerLayout.this.m2414Ll1(this.f4104IL1Iii == 3 ? 5 : 3);
            if (viewM2414Ll1 != null) {
                DrawerLayout.this.m2408IL(viewM2414Ll1);
            }
        }

        public void ILil() {
            View viewM2414Ll1;
            int width;
            int iI11L = this.f4105ILil.I11L();
            boolean z = this.f4104IL1Iii == 3;
            if (z) {
                viewM2414Ll1 = DrawerLayout.this.m2414Ll1(3);
                width = (viewM2414Ll1 != null ? -viewM2414Ll1.getWidth() : 0) + iI11L;
            } else {
                viewM2414Ll1 = DrawerLayout.this.m2414Ll1(5);
                width = DrawerLayout.this.getWidth() - iI11L;
            }
            if (viewM2414Ll1 != null) {
                if (((!z || viewM2414Ll1.getLeft() >= width) && (z || viewM2414Ll1.getLeft() <= width)) || DrawerLayout.this.LlLI1(viewM2414Ll1) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewM2414Ll1.getLayoutParams();
                this.f4105ILil.m1940L11(viewM2414Ll1, width, viewM2414Ll1.getTop());
                layoutParams.f4097I1I = true;
                DrawerLayout.this.invalidate();
                IL1Iii();
                DrawerLayout.this.ILil();
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2433IL(ILil.p038il.IL1Iii.I1I i1i) {
            this.f4105ILil = i1i;
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            if (DrawerLayout.this.I1I(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.m2422lIII(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onEdgeDragStarted(int i, int i2) {
            View viewM2414Ll1 = (i & 1) == 1 ? DrawerLayout.this.m2414Ll1(3) : DrawerLayout.this.m2414Ll1(5);
            if (viewM2414Ll1 == null || DrawerLayout.this.LlLI1(viewM2414Ll1) != 0) {
                return;
            }
            this.f4105ILil.ILil(viewM2414Ll1, i2);
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public boolean onEdgeLock(int i) {
            return false;
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onEdgeTouched(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f4103I1I, 160L);
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onViewCaptured(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f4097I1I = false;
            IL1Iii();
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onViewDragStateChanged(int i) {
            DrawerLayout.this.m2405IIiI(this.f4104IL1Iii, i, this.f4105ILil.m1958lL());
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            float width = (DrawerLayout.this.I1I(view, 3) ? i + r3 : DrawerLayout.this.getWidth() - i) / view.getWidth();
            DrawerLayout.this.m2410L11(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public void onViewReleased(View view, float f, float f2) {
            int i;
            float fIIi1 = DrawerLayout.this.iIi1(view);
            int width = view.getWidth();
            if (DrawerLayout.this.I1I(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fIIi1 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && fIIi1 > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f4105ILil.m1949ill(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // ILil.p038il.IL1Iii.I1I.AbstractC0069I1I
        public boolean tryCaptureView(View view, int i) {
            return DrawerLayout.this.m2422lIII(view) && DrawerLayout.this.I1I(view, this.f4104IL1Iii) && DrawerLayout.this.LlLI1(view) == 0;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f1688 = i >= 19;
        f1685L11 = i >= 21;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static String I11li1(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m2403lL(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m2404l(View view) {
        return (iIlLiL.I11L(view) == 4 || iIlLiL.I11L(view) == 2) ? false : true;
    }

    public final boolean I11L() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f4097I1I) {
                return true;
            }
        }
        return false;
    }

    public boolean I1I(View view, int i) {
        return (m2423lIlii(view) & i) == i;
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m2405IIiI(int i, int i2, View view) {
        int iM19621 = this.f1692IiL.m19621();
        int iM196212 = this.f1696L11I.m19621();
        int i3 = 2;
        if (iM19621 == 1 || iM196212 == 1) {
            i3 = 1;
        } else if (iM19621 != 2 && iM196212 != 2) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f = ((LayoutParams) view.getLayoutParams()).f4099ILil;
            if (f == 0.0f) {
                m2409IiL(view);
            } else if (f == 1.0f) {
                m2416L11I(view);
            }
        }
        if (i3 != this.f1694Ll1) {
            this.f1694Ll1 = i3;
            List<IL> list = this.I11li1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I11li1.get(size).I1I(i3);
                }
            }
        }
    }

    public void IL1Iii(IL il) {
        if (il == null) {
            return;
        }
        if (this.I11li1 == null) {
            this.I11li1 = new ArrayList();
        }
        this.I11li1.add(il);
    }

    public final boolean ILL(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventIIlLiL = iIlLiL(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventIIlLiL);
            motionEventIIlLiL.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    public void ILil() {
        if (this.iIi1) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.iIi1 = true;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public View m2406ILl() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m2422lIII(childAt) && LL1IL(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public void Ilil(View view, boolean z) {
        if (!m2422lIII(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f1689ILl) {
            layoutParams.f4099ILil = 0.0f;
            layoutParams.f1712IL = 0;
        } else if (z) {
            layoutParams.f1712IL |= 4;
            if (I1I(view, 3)) {
                this.f1692IiL.m1940L11(view, -view.getWidth(), view.getTop());
            } else {
                this.f1696L11I.m1940L11(view, getWidth(), view.getTop());
            }
        } else {
            m2428(view, 0.0f);
            m2405IIiI(layoutParams.f4098IL1Iii, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final Drawable m2407IIi() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM1330l = iIlLiL.m1330l(this);
        if (iM1330l == 0) {
            Drawable drawable = this.f1709;
            if (drawable != null) {
                m2429LLlI1(drawable, iM1330l);
                return this.f1709;
            }
        } else {
            Drawable drawable2 = this.f1710LLlI1;
            if (drawable2 != null) {
                m2429LLlI1(drawable2, iM1330l);
                return this.f1710LLlI1;
            }
        }
        return this.f1699l1IIi1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m2408IL(View view) {
        Ilil(view, true);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m2409IiL(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1712IL & 1) == 1) {
            layoutParams.f1712IL = 0;
            List<IL> list = this.I11li1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I11li1.get(size).ILil(view);
                }
            }
            m2413LlIl(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m2410L11(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f == layoutParams.f4099ILil) {
            return;
        }
        layoutParams.f4099ILil = f;
        m2427il(view, f);
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m2411L111(float f, float f2, View view) {
        if (this.f1705iILLl == null) {
            this.f1705iILLl = new Rect();
        }
        view.getHitRect(this.f1705iILLl);
        return this.f1705iILLl.contains((int) f, (int) f2);
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m2412LIll() {
        if (f1685L11) {
            return;
        }
        this.f1708l = m2426iILLl();
        this.f17111 = m2407IIi();
    }

    public boolean LL1IL(View view) {
        if (m2422lIII(view)) {
            return ((LayoutParams) view.getLayoutParams()).f4099ILil > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public int Lil(int i) {
        int iM1330l = iIlLiL.m1330l(this);
        if (i == 3) {
            int i2 = this.Lil;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iM1330l == 0 ? this.f1703llL1ii : this.f1702lIlii;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.LlLI1;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iM1330l == 0 ? this.f1702lIlii : this.f1703llL1ii;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.f1703llL1ii;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iM1330l == 0 ? this.Lil : this.LlLI1;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.f1702lIlii;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iM1330l == 0 ? this.LlLI1 : this.Lil;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final void m2413LlIl(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m2422lIII(childAt)) && !(z && childAt == view)) {
                iIlLiL.LL(childAt, 4);
            } else {
                iIlLiL.LL(childAt, 1);
            }
        }
    }

    public int LlLI1(View view) {
        if (m2422lIII(view)) {
            return Lil(((LayoutParams) view.getLayoutParams()).f4098IL1Iii);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public View m2414Ll1(int i) {
        int iILil = ILil.p020IiL.p021ILl.I1I.ILil(i, iIlLiL.m1330l(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m2423lIlii(childAt) & 7) == iILil) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2415L1l(IL il) {
        List<IL> list;
        if (il == null || (list = this.I11li1) == null) {
            return;
        }
        list.remove(il);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m2416L11I(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1712IL & 1) == 0) {
            layoutParams.f1712IL = 1;
            List<IL> list = this.I11li1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I11li1.get(size).IL1Iii(view);
                }
            }
            m2413LlIl(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m2417LlLLL(View view) {
        if (m2422lIII(view)) {
            return (((LayoutParams) view.getLayoutParams()).f1712IL & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!m2422lIII(childAt)) {
                this.f1695L1l.add(childAt);
            } else if (m2417LlLLL(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.f1695L1l.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.f1695L1l.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.f1695L1l.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m2421lIiI() != null || m2422lIII(view)) {
            iIlLiL.LL(view, 4);
        } else {
            iIlLiL.LL(view, 1);
        }
        if (f1688) {
            return;
        }
        iIlLiL.lL(view, this.f4093ILil);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i).getLayoutParams()).f4099ILil);
        }
        this.f1704lLi1LL = fMax;
        boolean zM1951lIiI = this.f1692IiL.m1951lIiI(true);
        boolean zM1951lIiI2 = this.f1696L11I.m1951lIiI(true);
        if (zM1951lIiI || zM1951lIiI2) {
            iIlLiL.m1295LIl(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f1704lLi1LL <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m2411L111(x, y, childAt) && !m24301(childAt) && ILL(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean zM24301 = m24301(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zM24301) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m2403lL(childAt) && m2422lIII(childAt) && childAt.getHeight() >= height) {
                    if (I1I(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.f1704lLi1LL;
        if (f > 0.0f && zM24301) {
            this.f1698iILLL1.setColor((this.f4094Ilil & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f1698iILLL1);
        } else if (this.f1708l != null && I1I(view, 3)) {
            int intrinsicWidth = this.f1708l.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f1692IiL.I11L(), 1.0f));
            this.f1708l.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f1708l.setAlpha((int) (fMax * 255.0f));
            this.f1708l.draw(canvas);
        } else if (this.f17111 != null && I1I(view, 5)) {
            int intrinsicWidth2 = this.f17111.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f1696L11I.I11L(), 1.0f));
            this.f17111.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f17111.setAlpha((int) (fMax2 * 255.0f));
            this.f17111.draw(canvas);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (f1685L11) {
            return this.f4092I1I;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.llliI;
    }

    public float iIi1(View view) {
        return ((LayoutParams) view.getLayoutParams()).f4099ILil;
    }

    public final MotionEvent iIlLiL(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f1690IIi == null) {
                this.f1690IIi = new Matrix();
            }
            matrix.invert(this.f1690IIi);
            motionEventObtain.transform(this.f1690IIi);
        }
        return motionEventObtain;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2418iILLL1(boolean z) {
        int childCount = getChildCount();
        boolean zM1940L11 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m2422lIII(childAt) && (!z || layoutParams.f4097I1I)) {
                zM1940L11 |= I1I(childAt, 3) ? this.f1692IiL.m1940L11(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1696L11I.m1940L11(childAt, getWidth(), childAt.getTop());
                layoutParams.f4097I1I = false;
            }
        }
        this.f1706il.I1I();
        this.ILL.I1I();
        if (zM1940L11) {
            invalidate();
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m2419ill(Object obj, boolean z) {
        this.LL1IL = obj;
        this.f1693L111 = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m2420l1IIi1(View view, boolean z) {
        if (!m2422lIII(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f1689ILl) {
            layoutParams.f4099ILil = 1.0f;
            layoutParams.f1712IL = 1;
            m2413LlIl(view, true);
        } else if (z) {
            layoutParams.f1712IL |= 2;
            if (I1I(view, 3)) {
                this.f1692IiL.m1940L11(view, 0, view.getTop());
            } else {
                this.f1696L11I.m1940L11(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m2428(view, 1.0f);
            m2405IIiI(layoutParams.f4098IL1Iii, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public View m2421lIiI() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f1712IL & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m2422lIII(View view) {
        int iILil = ILil.p020IiL.p021ILl.I1I.ILil(((LayoutParams) view.getLayoutParams()).f4098IL1Iii, iIlLiL.m1330l(view));
        return ((iILil & 3) == 0 && (iILil & 5) == 0) ? false : true;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int m2423lIlii(View view) {
        return ILil.p020IiL.p021ILl.I1I.ILil(((LayoutParams) view.getLayoutParams()).f4098IL1Iii, iIlLiL.m1330l(this));
    }

    public void llI(View view) {
        m2420l1IIi1(view, true);
    }

    public final boolean llliI() {
        return m2406ILl() != null;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public CharSequence m2424llL1ii(int i) {
        int iILil = ILil.p020IiL.p021ILl.I1I.ILil(i, iIlLiL.m1330l(this));
        if (iILil == 3) {
            return this.f1697LlLLL;
        }
        if (iILil == 5) {
            return this.f1701lIII;
        }
        return null;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2425lLi1LL() {
        m2418iILLL1(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1689ILl = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1689ILl = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (!this.f1693L111 || this.llliI == null) {
            return;
        }
        int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.LL1IL) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
        if (systemWindowInsetTop > 0) {
            this.llliI.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.llliI.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            ILil.丨il.IL1Iii.I1I r1 = r6.f1692IiL
            boolean r1 = r1.m1963(r7)
            ILil.丨il.IL1Iii.I1I r2 = r6.f1696L11I
            boolean r2 = r2.m1963(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            ILil.丨il.IL1Iii.I1I r7 = r6.f1692IiL
            boolean r7 = r7.m1938IL(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$l丨Li1LL r7 = r6.f1706il
            r7.I1I()
            androidx.drawerlayout.widget.DrawerLayout$l丨Li1LL r7 = r6.ILL
            r7.I1I()
            goto L36
        L31:
            r6.m2418iILLL1(r2)
            r6.iIi1 = r3
        L36:
            r7 = 0
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f1707lL = r0
            r6.I11L = r7
            float r4 = r6.f1704lLi1LL
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            ILil.丨il.IL1Iii.I1I r4 = r6.f1692IiL
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.iIlLiL(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.m24301(r7)
            if (r7 == 0) goto L5d
            r7 = 1
            goto L5e
        L5d:
            r7 = 0
        L5e:
            r6.iIi1 = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.I11L()
            if (r7 != 0) goto L70
            boolean r7 = r6.iIi1
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            r2 = 0
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !llliI()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewM2406ILl = m2406ILl();
        if (viewM2406ILl != null && LlLI1(viewM2406ILl) == 0) {
            m2425lLi1LL();
        }
        return viewM2406ILl != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        this.f1700lIiI = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m24301(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (I1I(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f4099ILil * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (layoutParams.f4099ILil * f3));
                    }
                    boolean z2 = f != layoutParams.f4099ILil;
                    int i9 = layoutParams.f4098IL1Iii & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i13 > i10 - i14) {
                                i11 = (i10 - i14) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z2) {
                        m2410L11(childAt, f);
                    }
                    int i17 = layoutParams.f4099ILil > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
        }
        this.f1700lIiI = false;
        this.f1689ILl = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.LL1IL != null && iIlLiL.m1329lL(this);
        int iM1330l = iIlLiL.m1330l(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int iILil = ILil.p020IiL.p021ILl.I1I.ILil(layoutParams.f4098IL1Iii, iM1330l);
                    if (iIlLiL.m1329lL(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.LL1IL;
                            if (iILil == 3) {
                                windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i3, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                            } else if (iILil == 5) {
                                windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i3, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.LL1IL;
                        if (iILil == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i3, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iILil == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i3, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m24301(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, Videoio.CAP_OPENNI_IMAGE_GENERATOR), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, Videoio.CAP_OPENNI_IMAGE_GENERATOR));
                } else {
                    if (!m2422lIII(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f1685L11) {
                        float fIIlLiL = iIlLiL.iIlLiL(childAt);
                        float f = this.f4092I1I;
                        if (fIIlLiL != f) {
                            iIlLiL.LI11(childAt, f);
                        }
                    }
                    int iM2423lIlii = m2423lIlii(childAt) & 7;
                    boolean z4 = iM2423lIlii == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + I11li1(iM2423lIlii) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f1691IL + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
            i4++;
            i3 = 0;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM2414Ll1;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i = savedState.f4101ILil;
        if (i != 0 && (viewM2414Ll1 = m2414Ll1(i)) != null) {
            llI(viewM2414Ll1);
        }
        int i2 = savedState.f4100I1I;
        if (i2 != 3) {
            m2431(i2, 3);
        }
        int i3 = savedState.f1713IL;
        if (i3 != 3) {
            m2431(i3, 5);
        }
        int i4 = savedState.f4102Ilil;
        if (i4 != 3) {
            m2431(i4, 8388611);
        }
        int i5 = savedState.f1714lLi1LL;
        if (i5 != 3) {
            m2431(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m2412LIll();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int i2 = layoutParams.f1712IL;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                savedState.f4101ILil = layoutParams.f4098IL1Iii;
                break;
            }
        }
        savedState.f4100I1I = this.Lil;
        savedState.f1713IL = this.LlLI1;
        savedState.f4102Ilil = this.f1703llL1ii;
        savedState.f1714lLi1LL = this.f1702lIlii;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            ILil.丨il.IL1Iii.I1I r0 = r6.f1692IiL
            r0.m1961LLlI1(r7)
            ILil.丨il.IL1Iii.I1I r0 = r6.f1696L11I
            r0.m1961LLlI1(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L62
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L70
        L1a:
            r6.m2418iILLL1(r2)
            r6.iIi1 = r1
            goto L70
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            ILil.丨il.IL1Iii.I1I r3 = r6.f1692IiL
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.iIlLiL(r4, r5)
            if (r3 == 0) goto L5d
            boolean r3 = r6.m24301(r3)
            if (r3 == 0) goto L5d
            float r3 = r6.f1707lL
            float r0 = r0 - r3
            float r3 = r6.I11L
            float r7 = r7 - r3
            ILil.丨il.IL1Iii.I1I r3 = r6.f1692IiL
            int r3 = r3.m1959l()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5d
            android.view.View r7 = r6.m2421lIiI()
            if (r7 == 0) goto L5d
            int r7 = r6.LlLI1(r7)
            r0 = 2
            if (r7 != r0) goto L5e
        L5d:
            r1 = 1
        L5e:
            r6.m2418iILLL1(r1)
            goto L70
        L62:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f1707lL = r0
            r6.I11L = r7
            r6.iIi1 = r1
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            m2418iILLL1(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f1700lIiI) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.f4092I1I = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m2422lIII(childAt)) {
                iIlLiL.LI11(childAt, this.f4092I1I);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(IL il) {
        IL il2 = this.iIlLiL;
        if (il2 != null) {
            m2415L1l(il2);
        }
        if (il != null) {
            IL1Iii(il);
        }
        this.iIlLiL = il;
    }

    public void setDrawerLockMode(int i) {
        m2431(i, 3);
        m2431(i, 5);
    }

    public void setScrimColor(int i) {
        this.f4094Ilil = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.llliI = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.llliI = new ColorDrawable(i);
        invalidate();
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final Drawable m2426iILLl() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM1330l = iIlLiL.m1330l(this);
        if (iM1330l == 0) {
            Drawable drawable = this.f1710LLlI1;
            if (drawable != null) {
                m2429LLlI1(drawable, iM1330l);
                return this.f1710LLlI1;
            }
        } else {
            Drawable drawable2 = this.f1709;
            if (drawable2 != null) {
                m2429LLlI1(drawable2, iM1330l);
                return this.f1709;
            }
        }
        return this.llI;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m2427il(View view, float f) {
        List<IL> list = this.I11li1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.I11li1.get(size).m2432IL(view, f);
            }
        }
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public void m2428(View view, float f) {
        float fIIi1 = iIi1(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (fIIi1 * width));
        if (!I1I(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m2410L11(view, f);
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m2429LLlI1(Drawable drawable, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (drawable == null || !ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1448IiL(drawable)) {
            return false;
        }
        ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1452lIiI(drawable, i);
        return true;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m24301(View view) {
        return ((LayoutParams) view.getLayoutParams()).f4098IL1Iii == 0;
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m2431(int i, int i2) {
        View viewM2414Ll1;
        int iILil = ILil.p020IiL.p021ILl.I1I.ILil(i2, iIlLiL.m1330l(this));
        if (i2 == 3) {
            this.Lil = i;
        } else if (i2 == 5) {
            this.LlLI1 = i;
        } else if (i2 == 8388611) {
            this.f1703llL1ii = i;
        } else if (i2 == 8388613) {
            this.f1702lIlii = i;
        }
        if (i != 0) {
            (iILil == 3 ? this.f1692IiL : this.f1696L11I).IL1Iii();
        }
        if (i != 1) {
            if (i == 2 && (viewM2414Ll1 = m2414Ll1(iILil)) != null) {
                llI(viewM2414Ll1);
                return;
            }
            return;
        }
        View viewM2414Ll12 = m2414Ll1(iILil);
        if (viewM2414Ll12 != null) {
            m2408IL(viewM2414Ll12);
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4093ILil = new I1I();
        this.f4094Ilil = -1728053248;
        this.f1698iILLL1 = new Paint();
        this.f1689ILl = true;
        this.Lil = 3;
        this.LlLI1 = 3;
        this.f1703llL1ii = 3;
        this.f1702lIlii = 3;
        this.f1710LLlI1 = null;
        this.f1709 = null;
        this.llI = null;
        this.f1699l1IIi1 = null;
        setDescendantFocusability(Calib3d.CALIB_TILTED_MODEL);
        float f = getResources().getDisplayMetrics().density;
        this.f1691IL = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        lLi1LL lli1ll = new lLi1LL(3);
        this.f1706il = lli1ll;
        lLi1LL lli1ll2 = new lLi1LL(5);
        this.ILL = lli1ll2;
        ILil.p038il.IL1Iii.I1I i1iM1936ILl = ILil.p038il.IL1Iii.I1I.m1936ILl(this, 1.0f, lli1ll);
        this.f1692IiL = i1iM1936ILl;
        i1iM1936ILl.m1937IIi(1);
        i1iM1936ILl.m1942LIll(f2);
        lli1ll.m2433IL(i1iM1936ILl);
        ILil.p038il.IL1Iii.I1I i1iM1936ILl2 = ILil.p038il.IL1Iii.I1I.m1936ILl(this, 1.0f, lli1ll2);
        this.f1696L11I = i1iM1936ILl2;
        i1iM1936ILl2.m1937IIi(2);
        i1iM1936ILl2.m1942LIll(f2);
        lli1ll2.m2433IL(i1iM1936ILl2);
        setFocusableInTouchMode(true);
        iIlLiL.LL(this, 1);
        iIlLiL.lL(this, new ILil());
        setMotionEventSplittingEnabled(false);
        if (iIlLiL.m1329lL(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new IL1Iii(this));
                setSystemUiVisibility(MysqlErrorNumbers.ER_WRONG_NAME_FOR_INDEX);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f1686LIll);
                try {
                    this.llliI = typedArrayObtainStyledAttributes.getDrawable(0);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            } else {
                this.llliI = null;
            }
        }
        this.f4092I1I = f * 10.0f;
        this.f1695L1l = new ArrayList<>();
    }

    public void setStatusBarBackground(int i) {
        this.llliI = i != 0 ? ILil.p020IiL.p027lLi1LL.IL1Iii.m1518IL(getContext(), i) : null;
        invalidate();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4097I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4098IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public float f4099ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1712IL;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4098IL1Iii = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f1687ill);
            this.f4098IL1Iii = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4098IL1Iii = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f4098IL1Iii = 0;
            this.f4098IL1Iii = layoutParams.f4098IL1Iii;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4098IL1Iii = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4098IL1Iii = 0;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: I1I, reason: collision with root package name */
        public int f4100I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4101ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4102Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1713IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1714lLi1LL;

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
            this.f4101ILil = 0;
            this.f4101ILil = parcel.readInt();
            this.f4100I1I = parcel.readInt();
            this.f1713IL = parcel.readInt();
            this.f4102Ilil = parcel.readInt();
            this.f1714lLi1LL = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4101ILil);
            parcel.writeInt(this.f4100I1I);
            parcel.writeInt(this.f1713IL);
            parcel.writeInt(this.f4102Ilil);
            parcel.writeInt(this.f1714lLi1LL);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f4101ILil = 0;
        }
    }
}
