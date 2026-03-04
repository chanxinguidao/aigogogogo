package androidx.viewpager.widget;

import ILil.p020IiL.p021ILl.C0121lIII;
import ILil.p020IiL.p021ILl.LlLI1;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.opencv.calib3d.Calib3d;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public boolean I11L;
    public boolean I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public final ArrayList<iILLL1> f4324I1I;

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public InterfaceC0156il f1906I1L11L;

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f1907IIiI;
    public Scroller ILL;

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public InterfaceC0156il f1908ILLIi;

    /* renamed from: ILil, reason: collision with root package name */
    public int f4325ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1909ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Rect f4326Ilil;

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public int f1910IIi;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 f1911IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1912IiL;

    /* renamed from: L11丨, reason: contains not printable characters */
    public EdgeEffect f1913L11;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public float f1914L111;

    /* renamed from: LI丨l, reason: contains not printable characters */
    public ArrayList<View> f1915LIl;

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int f1916LIll;
    public int LL1IL;
    public int LLL;
    public Drawable Lil;

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public EdgeEffect f1917LlIl;
    public int LlLI1;

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f1918LlLiLL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f1919Ll1;

    /* renamed from: L丨1l, reason: contains not printable characters */
    public VelocityTracker f1920L1l;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Parcelable f1921L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public int f1922LlLLL;
    public int i1;
    public final Runnable iI;

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public List<InterfaceC0156il> f1923iI1iI;
    public float iIi1;
    public ILL iIilII1;
    public int iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f1924iILLL1;

    /* renamed from: ili丨11, reason: contains not printable characters */
    public int f1925ili11;

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public int f1926ill;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public int f1927l1IIi1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public Ll1 f1928lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public int f1929lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public float f1930lIlii;
    public float llI;
    public int llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f1931llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil.iIlLiL.IL1Iii.IL1Iii f1932lLi1LL;

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f1933lliiI1;

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public List<L11I> f1934li11;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f1935iILLl;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ClassLoader f1936il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f1937lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public boolean f1938l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public float f1939;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public float f1940LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f19411;

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f1942;

    /* renamed from: I丨, reason: contains not printable characters */
    public static final int[] f1903I = {R.attr.layout_gravity};

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final Comparator<iILLL1> f1905iiIIi11 = new IL1Iii();

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final Interpolator f1904iILilI = new ILil();
    public static final lIiI I1 = new lIiI();

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m2632LLlI1();
        }
    }

    public static class IL1Iii implements Comparator<iILLL1> {
        @Override // java.util.Comparator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(iILLL1 iilll1, iILLL1 iilll12) {
            return iilll1.f4340ILil - iilll12.f4340ILil;
        }
    }

    public interface ILL {
        void IL1Iii(View view, float f);
    }

    public static class ILil implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$I丨L, reason: invalid class name */
    public class IL implements LlLI1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Rect f4328IL1Iii = new Rect();

        public IL() {
        }

        @Override // ILil.p020IiL.p021ILl.LlLI1
        public C0121lIII onApplyWindowInsets(View view, C0121lIII c0121lIII) {
            C0121lIII c0121lIIIM1322li11 = iIlLiL.m1322li11(view, c0121lIII);
            if (c0121lIIIM1322li11.m1353iILLL1()) {
                return c0121lIIIM1322li11;
            }
            Rect rect = this.f4328IL1Iii;
            rect.left = c0121lIIIM1322li11.I1I();
            rect.top = c0121lIIIM1322li11.Ilil();
            rect.right = c0121lIIIM1322li11.m1351IL();
            rect.bottom = c0121lIIIM1322li11.ILil();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C0121lIII c0121lIIIM1306iILLL1 = iIlLiL.m1306iILLL1(ViewPager.this.getChildAt(i), c0121lIIIM1322li11);
                rect.left = Math.min(c0121lIIIM1306iILLL1.I1I(), rect.left);
                rect.top = Math.min(c0121lIIIM1306iILLL1.Ilil(), rect.top);
                rect.right = Math.min(c0121lIIIM1306iILLL1.m1351IL(), rect.right);
                rect.bottom = Math.min(c0121lIIIM1306iILLL1.ILil(), rect.bottom);
            }
            return c0121lIIIM1322li11.m1352IiL(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$I丨iL, reason: invalid class name */
    public class IiL extends ILil.p020IiL.p021ILl.IL1Iii {
        public IiL() {
        }

        public final boolean IL1Iii() {
            ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii = ViewPager.this.f1932lLi1LL;
            return iL1Iii != null && iL1Iii.Ilil() > 1;
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(IL1Iii());
            if (accessibilityEvent.getEventType() != 4096 || (iL1Iii = ViewPager.this.f1932lLi1LL) == null) {
                return;
            }
            accessibilityEvent.setItemCount(iL1Iii.Ilil());
            accessibilityEvent.setFromIndex(ViewPager.this.f1924iILLL1);
            accessibilityEvent.setToIndex(ViewPager.this.f1924iILLL1);
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public void onInitializeAccessibilityNodeInfo(View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
            super.onInitializeAccessibilityNodeInfo(view, i1i);
            i1i.m1246LIl(ViewPager.class.getName());
            i1i.LL(IL1Iii());
            if (ViewPager.this.canScrollHorizontally(1)) {
                i1i.IL1Iii(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                i1i.IL1Iii(8192);
            }
        }

        @Override // ILil.p020IiL.p021ILl.IL1Iii
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f1924iILLL1 + 1);
                return true;
            }
            if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f1924iILLL1 - 1);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$Ll丨1, reason: invalid class name */
    public class Ll1 extends DataSetObserver {
        public Ll1() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            ViewPager.this.m2609IiL();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            ViewPager.this.m2609IiL();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$L丨1丨1丨I, reason: invalid class name */
    public interface L11I {
        void onAdapterChanged(ViewPager viewPager, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii, ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii2);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: I1I, reason: collision with root package name */
        public Parcelable f4336I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4337ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public ClassLoader f1945IL;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4337ILil + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4337ILil);
            parcel.writeParcelable(this.f4336I1I, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f4337ILil = parcel.readInt();
            this.f4336I1I = parcel.readParcelable(classLoader);
            this.f1945IL = classLoader;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4338I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public Object f4339IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4340ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public float f4341Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public float f1946IL;
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$lIi丨I, reason: invalid class name */
    public static class lIiI implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f4332IL1Iii;
            return z != layoutParams2.f4332IL1Iii ? z ? 1 : -1 : layoutParams.f4334Ilil - layoutParams2.f4334Ilil;
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$l丨Li1LL, reason: invalid class name */
    public @interface lLi1LL {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$丨il, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC0156il {
        void onPageScrollStateChanged(int i);

        void onPageScrolled(int i, float f, int i2);

        void onPageSelected(int i);
    }

    public ViewPager(Context context) {
        super(context);
        this.f4324I1I = new ArrayList<>();
        this.f1911IL = new iILLL1();
        this.f4326Ilil = new Rect();
        this.f1912IiL = -1;
        this.f1921L11I = null;
        this.f1936il = null;
        this.f1930lIlii = -3.4028235E38f;
        this.iIi1 = Float.MAX_VALUE;
        this.llliI = 1;
        this.f1927l1IIi1 = -1;
        this.f1907IIiI = true;
        this.iI = new I1I();
        this.f1918LlLiLL = 0;
        m2629lL();
    }

    public static boolean I11L(View view) {
        return view.getClass().getAnnotation(lLi1LL.class) != null;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f1937lL != z) {
            this.f1937lL = z;
        }
    }

    public iILLL1 I11li1(int i) {
        for (int i2 = 0; i2 < this.f4324I1I.size(); i2++) {
            iILLL1 iilll1 = this.f4324I1I.get(i2);
            if (iilll1.f4340ILil == i) {
                return iilll1;
            }
        }
        return null;
    }

    public void I1I(InterfaceC0156il interfaceC0156il) {
        if (this.f1923iI1iI == null) {
            this.f1923iI1iI = new ArrayList();
        }
        this.f1923iI1iI.add(interfaceC0156il);
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public InterfaceC0156il m2605IIiI(InterfaceC0156il interfaceC0156il) {
        InterfaceC0156il interfaceC0156il2 = this.f1908ILLIi;
        this.f1908ILLIi = interfaceC0156il;
        return interfaceC0156il2;
    }

    public iILLL1 IL1Iii(int i, int i2) {
        iILLL1 iilll1 = new iILLL1();
        iilll1.f4340ILil = i;
        iilll1.f4339IL1Iii = this.f1932lLi1LL.mo458il(this, i);
        iilll1.f1946IL = this.f1932lLi1LL.m1680IiL(i);
        if (i2 < 0 || i2 >= this.f4324I1I.size()) {
            this.f4324I1I.add(iilll1);
        } else {
            this.f4324I1I.add(i2, iilll1);
        }
        return iilll1;
    }

    public final void ILL(int i) {
        InterfaceC0156il interfaceC0156il = this.f1906I1L11L;
        if (interfaceC0156il != null) {
            interfaceC0156il.onPageSelected(i);
        }
        List<InterfaceC0156il> list = this.f1923iI1iI;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0156il interfaceC0156il2 = this.f1923iI1iI.get(i2);
                if (interfaceC0156il2 != null) {
                    interfaceC0156il2.onPageSelected(i);
                }
            }
        }
        InterfaceC0156il interfaceC0156il3 = this.f1908ILLIi;
        if (interfaceC0156il3 != null) {
            interfaceC0156il3.onPageSelected(i);
        }
    }

    public void ILil(L11I l11i) {
        if (this.f1934li11 == null) {
            this.f1934li11 = new ArrayList();
        }
        this.f1934li11.add(l11i);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m2606ILl(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.i1 : 0, null);
        }
    }

    public final void Ilil(iILLL1 iilll1, int i, iILLL1 iilll12) {
        int i2;
        int i3;
        iILLL1 iilll13;
        iILLL1 iilll14;
        int iIlil = this.f1932lLi1LL.Ilil();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f1909ILl / clientWidth : 0.0f;
        if (iilll12 != null) {
            int i4 = iilll12.f4340ILil;
            int i5 = iilll1.f4340ILil;
            if (i4 < i5) {
                int i6 = 0;
                float fM1680IiL = iilll12.f4341Ilil + iilll12.f1946IL + f;
                while (true) {
                    i4++;
                    if (i4 > iilll1.f4340ILil || i6 >= this.f4324I1I.size()) {
                        break;
                    }
                    iILLL1 iilll15 = this.f4324I1I.get(i6);
                    while (true) {
                        iilll14 = iilll15;
                        if (i4 <= iilll14.f4340ILil || i6 >= this.f4324I1I.size() - 1) {
                            break;
                        }
                        i6++;
                        iilll15 = this.f4324I1I.get(i6);
                    }
                    while (i4 < iilll14.f4340ILil) {
                        fM1680IiL += this.f1932lLi1LL.m1680IiL(i4) + f;
                        i4++;
                    }
                    iilll14.f4341Ilil = fM1680IiL;
                    fM1680IiL += iilll14.f1946IL + f;
                }
            } else if (i4 > i5) {
                int size = this.f4324I1I.size() - 1;
                float fM1680IiL2 = iilll12.f4341Ilil;
                while (true) {
                    i4--;
                    if (i4 < iilll1.f4340ILil || size < 0) {
                        break;
                    }
                    iILLL1 iilll16 = this.f4324I1I.get(size);
                    while (true) {
                        iilll13 = iilll16;
                        if (i4 >= iilll13.f4340ILil || size <= 0) {
                            break;
                        }
                        size--;
                        iilll16 = this.f4324I1I.get(size);
                    }
                    while (i4 > iilll13.f4340ILil) {
                        fM1680IiL2 -= this.f1932lLi1LL.m1680IiL(i4) + f;
                        i4--;
                    }
                    fM1680IiL2 -= iilll13.f1946IL + f;
                    iilll13.f4341Ilil = fM1680IiL2;
                }
            }
        }
        int size2 = this.f4324I1I.size();
        float fM1680IiL3 = iilll1.f4341Ilil;
        int i7 = iilll1.f4340ILil;
        int i8 = i7 - 1;
        this.f1930lIlii = i7 == 0 ? fM1680IiL3 : -3.4028235E38f;
        int i9 = iIlil - 1;
        this.iIi1 = i7 == i9 ? (iilll1.f1946IL + fM1680IiL3) - 1.0f : Float.MAX_VALUE;
        int i10 = i - 1;
        while (i10 >= 0) {
            iILLL1 iilll17 = this.f4324I1I.get(i10);
            while (true) {
                i3 = iilll17.f4340ILil;
                if (i8 <= i3) {
                    break;
                }
                fM1680IiL3 -= this.f1932lLi1LL.m1680IiL(i8) + f;
                i8--;
            }
            fM1680IiL3 -= iilll17.f1946IL + f;
            iilll17.f4341Ilil = fM1680IiL3;
            if (i3 == 0) {
                this.f1930lIlii = fM1680IiL3;
            }
            i10--;
            i8--;
        }
        float fM1680IiL4 = iilll1.f4341Ilil + iilll1.f1946IL + f;
        int i11 = iilll1.f4340ILil + 1;
        int i12 = i + 1;
        while (i12 < size2) {
            iILLL1 iilll18 = this.f4324I1I.get(i12);
            while (true) {
                i2 = iilll18.f4340ILil;
                if (i11 >= i2) {
                    break;
                }
                fM1680IiL4 += this.f1932lLi1LL.m1680IiL(i11) + f;
                i11++;
            }
            if (i2 == i9) {
                this.iIi1 = (iilll18.f1946IL + fM1680IiL4) - 1.0f;
            }
            iilll18.f4341Ilil = fM1680IiL4;
            fM1680IiL4 += iilll18.f1946IL + f;
            i12++;
            i11++;
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final void m2607IIi(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m2608IL(int i) throws Resources.NotFoundException {
        boolean z;
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        boolean zM2617LlLLL = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z = false;
                    break;
                }
                if (parent == this) {
                    z = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i == 17) {
                zRequestFocus = (viewFindFocus == null || m2624llL1ii(this.f4326Ilil, viewFindNextFocus).left < m2624llL1ii(this.f4326Ilil, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m2617LlLLL();
            } else if (i == 66) {
                zRequestFocus = (viewFindFocus == null || m2624llL1ii(this.f4326Ilil, viewFindNextFocus).left > m2624llL1ii(this.f4326Ilil, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m2622lIII();
            }
            zM2617LlLLL = zRequestFocus;
        } else if (i == 17 || i == 1) {
            zM2617LlLLL = m2617LlLLL();
        } else if (i == 66 || i == 2) {
            zM2617LlLLL = m2622lIII();
        }
        if (zM2617LlLLL) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zM2617LlLLL;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m2609IiL() throws Resources.NotFoundException {
        int iIlil = this.f1932lLi1LL.Ilil();
        this.f4325ILil = iIlil;
        boolean z = this.f4324I1I.size() < (this.llliI * 2) + 1 && this.f4324I1I.size() < iIlil;
        int iMax = this.f1924iILLL1;
        int i = 0;
        boolean z2 = false;
        while (i < this.f4324I1I.size()) {
            iILLL1 iilll1 = this.f4324I1I.get(i);
            int iM1686lLi1LL = this.f1932lLi1LL.m1686lLi1LL(iilll1.f4339IL1Iii);
            if (iM1686lLi1LL != -1) {
                if (iM1686lLi1LL == -2) {
                    this.f4324I1I.remove(i);
                    i--;
                    if (!z2) {
                        this.f1932lLi1LL.iIlLiL(this);
                        z2 = true;
                    }
                    this.f1932lLi1LL.ILil(this, iilll1.f4340ILil, iilll1.f4339IL1Iii);
                    int i2 = this.f1924iILLL1;
                    if (i2 == iilll1.f4340ILil) {
                        iMax = Math.max(0, Math.min(i2, iIlil - 1));
                    }
                } else {
                    int i3 = iilll1.f4340ILil;
                    if (i3 != iM1686lLi1LL) {
                        if (i3 == this.f1924iILLL1) {
                            iMax = iM1686lLi1LL;
                        }
                        iilll1.f4340ILil = iM1686lLi1LL;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f1932lLi1LL.m1679IL(this);
        }
        Collections.sort(this.f4324I1I, f1905iiIIi11);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
                if (!layoutParams.f4332IL1Iii) {
                    layoutParams.f4331I1I = 0.0f;
                }
            }
            m2610L11(iMax, false, true);
            requestLayout();
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m2610L11(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        m2613LlIl(i, z, z2, 0);
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m2611L111(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f1914L111 - f;
        this.f1914L111 = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f1930lIlii * clientWidth;
        float f4 = this.iIi1 * clientWidth;
        boolean z3 = false;
        iILLL1 iilll1 = this.f4324I1I.get(0);
        ArrayList<iILLL1> arrayList = this.f4324I1I;
        iILLL1 iilll12 = arrayList.get(arrayList.size() - 1);
        if (iilll1.f4340ILil != 0) {
            f3 = iilll1.f4341Ilil * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (iilll12.f4340ILil != this.f1932lLi1LL.Ilil() - 1) {
            f4 = iilll12.f4341Ilil * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f1913L11.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f1917LlIl.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f1914L111 += scrollX - i;
        scrollTo(i, getScrollY());
        LL1IL(i);
        return z3;
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final boolean m2612LIll() {
        this.f1927l1IIi1 = -1;
        Lil();
        this.f1913L11.onRelease();
        this.f1917LlIl.onRelease();
        return this.f1913L11.isFinished() || this.f1917LlIl.isFinished();
    }

    public final boolean LL1IL(int i) {
        if (this.f4324I1I.size() == 0) {
            if (this.f1907IIiI) {
                return false;
            }
            this.f1933lliiI1 = false;
            m2630l(0, 0.0f, 0);
            if (this.f1933lliiI1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        iILLL1 iilll1IIlLiL = iIlLiL();
        int clientWidth = getClientWidth();
        int i2 = this.f1909ILl;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = iilll1IIlLiL.f4340ILil;
        float f2 = ((i / f) - iilll1IIlLiL.f4341Ilil) / (iilll1IIlLiL.f1946IL + (i2 / f));
        this.f1933lliiI1 = false;
        m2630l(i4, f2, (int) (i3 * f2));
        if (this.f1933lliiI1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void LLL() {
        if (this.f1925ili11 != 0) {
            ArrayList<View> arrayList = this.f1915LIl;
            if (arrayList == null) {
                this.f1915LIl = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f1915LIl.add(getChildAt(i));
            }
            Collections.sort(this.f1915LIl, I1);
        }
    }

    public final void Lil() {
        this.f1938l = false;
        this.f19411 = false;
        VelocityTracker velocityTracker = this.f1920L1l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1920L1l = null;
        }
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public void m2613LlIl(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii = this.f1932lLi1LL;
        if (iL1Iii == null || iL1Iii.Ilil() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f1924iILLL1 == i && this.f4324I1I.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f1932lLi1LL.Ilil()) {
            i = this.f1932lLi1LL.Ilil() - 1;
        }
        int i3 = this.llliI;
        int i4 = this.f1924iILLL1;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f4324I1I.size(); i5++) {
                this.f4324I1I.get(i5).f4338I1I = true;
            }
        }
        boolean z3 = this.f1924iILLL1 != i;
        if (!this.f1907IIiI) {
            m2631(i);
            m2619ill(i, z, i2, z3);
        } else {
            this.f1924iILLL1 = i;
            if (z3) {
                ILL(i);
            }
            requestLayout();
        }
    }

    public boolean LlLI1(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? m2617LlLLL() : m2608IL(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? m2622lIII() : m2608IL(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m2608IL(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m2608IL(1);
                }
            }
        }
        return false;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2614Ll1(int i) {
        InterfaceC0156il interfaceC0156il = this.f1906I1L11L;
        if (interfaceC0156il != null) {
            interfaceC0156il.onPageScrollStateChanged(i);
        }
        List<InterfaceC0156il> list = this.f1923iI1iI;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0156il interfaceC0156il2 = this.f1923iI1iI.get(i2);
                if (interfaceC0156il2 != null) {
                    interfaceC0156il2.onPageScrollStateChanged(i);
                }
            }
        }
        InterfaceC0156il interfaceC0156il3 = this.f1908ILLIi;
        if (interfaceC0156il3 != null) {
            interfaceC0156il3.onPageScrollStateChanged(i);
        }
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2615L1l(L11I l11i) {
        List<L11I> list = this.f1934li11;
        if (list != null) {
            list.remove(l11i);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m2616L11I(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f1916LIll || Math.abs(i2) <= this.f1935iILLl) {
            i += (int) (f + (i >= this.f1924iILLL1 ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f4324I1I.size() <= 0) {
            return i;
        }
        return Math.max(this.f4324I1I.get(0).f4340ILil, Math.min(i, this.f4324I1I.get(r4.size() - 1).f4340ILil));
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m2617LlLLL() throws Resources.NotFoundException {
        int i = this.f1924iILLL1;
        if (i <= 0) {
            return false;
        }
        m2634(i - 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        iILLL1 iilll1IIi1;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (iilll1IIi1 = iIi1(childAt)) != null && iilll1IIi1.f4340ILil == this.f1924iILLL1) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        iILLL1 iilll1IIi1;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (iilll1IIi1 = iIi1(childAt)) != null && iilll1IIi1.f4340ILil == this.f1924iILLL1) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zI11L = layoutParams2.f4332IL1Iii | I11L(view);
        layoutParams2.f4332IL1Iii = zI11L;
        if (!this.I11li1) {
            super.addView(view, i, layoutParams);
        } else {
            if (layoutParams2 != null && zI11L) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f1943IL = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f1932lLi1LL == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f1930lIlii)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.iIi1));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f1919Ll1 = true;
        if (this.ILL.isFinished() || !this.ILL.computeScrollOffset()) {
            m2618iILLL1(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.ILL.getCurrX();
        int currY = this.ILL.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!LL1IL(currX)) {
                this.ILL.abortAnimation();
                scrollTo(0, currY);
            }
        }
        iIlLiL.m1295LIl(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || LlLI1(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        iILLL1 iilll1IIi1;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (iilll1IIi1 = iIi1(childAt)) != null && iilll1IIi1.f4340ILil == this.f1924iILLL1 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (iL1Iii = this.f1932lLi1LL) != null && iL1Iii.Ilil() > 1)) {
            if (!this.f1913L11.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f1930lIlii * width);
                this.f1913L11.setSize(height, width);
                zDraw = false | this.f1913L11.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f1917LlIl.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.iIi1 + 1.0f)) * width2);
                this.f1917LlIl.setSize(height2, width2);
                zDraw |= this.f1917LlIl.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f1913L11.finish();
            this.f1917LlIl.finish();
        }
        if (zDraw) {
            iIlLiL.m1295LIl(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.Lil;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public ILil.iIlLiL.IL1Iii.IL1Iii getAdapter() {
        return this.f1932lLi1LL;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f1925ili11 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f1915LIl.get(i2).getLayoutParams()).f1944lLi1LL;
    }

    public int getCurrentItem() {
        return this.f1924iILLL1;
    }

    public int getOffscreenPageLimit() {
        return this.llliI;
    }

    public int getPageMargin() {
        return this.f1909ILl;
    }

    public iILLL1 iIi1(View view) {
        for (int i = 0; i < this.f4324I1I.size(); i++) {
            iILLL1 iilll1 = this.f4324I1I.get(i);
            if (this.f1932lLi1LL.ILL(view, iilll1.f4339IL1Iii)) {
                return iilll1;
            }
        }
        return null;
    }

    public final iILLL1 iIlLiL() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f1909ILl / clientWidth : 0.0f;
        iILLL1 iilll1 = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.f4324I1I.size()) {
            iILLL1 iilll12 = this.f4324I1I.get(i3);
            if (!z && iilll12.f4340ILil != (i = i2 + 1)) {
                iilll12 = this.f1911IL;
                iilll12.f4341Ilil = f + f3 + f2;
                iilll12.f4340ILil = i;
                iilll12.f1946IL = this.f1932lLi1LL.m1680IiL(i);
                i3--;
            }
            f = iilll12.f4341Ilil;
            float f4 = iilll12.f1946IL + f + f2;
            if (!z && scrollX < f) {
                return iilll1;
            }
            if (scrollX < f4 || i3 == this.f4324I1I.size() - 1) {
                return iilll12;
            }
            i2 = iilll12.f4340ILil;
            f3 = iilll12.f1946IL;
            i3++;
            iilll1 = iilll12;
            z = false;
        }
        return iilll1;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2618iILLL1(boolean z) {
        boolean z2 = this.f1918LlLiLL == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.ILL.isFinished()) {
                this.ILL.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.ILL.getCurrX();
                int currY = this.ILL.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LL1IL(currX);
                    }
                }
            }
        }
        this.I11L = false;
        for (int i = 0; i < this.f4324I1I.size(); i++) {
            iILLL1 iilll1 = this.f4324I1I.get(i);
            if (iilll1.f4338I1I) {
                iilll1.f4338I1I = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                iIlLiL.iI(this, this.iI);
            } else {
                this.iI.run();
            }
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final void m2619ill(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        iILLL1 iilll1I11li1 = I11li1(i);
        int clientWidth = iilll1I11li1 != null ? (int) (getClientWidth() * Math.max(this.f1930lIlii, Math.min(iilll1I11li1.f4341Ilil, this.iIi1))) : 0;
        if (z) {
            m2626lliiI1(clientWidth, 0, i2);
            if (z2) {
                ILL(i);
                return;
            }
            return;
        }
        if (z2) {
            ILL(i);
        }
        m2618iILLL1(false);
        scrollTo(clientWidth, 0);
        LL1IL(clientWidth);
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m2620l1IIi1() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f4332IL1Iii) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public float m2621lIiI(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m2622lIII() throws Resources.NotFoundException {
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii = this.f1932lLi1LL;
        if (iL1Iii == null || this.f1924iILLL1 >= iL1Iii.Ilil() - 1) {
            return false;
        }
        m2634(this.f1924iILLL1 + 1, true);
        return true;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public iILLL1 m2623lIlii(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return iIi1(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public final void llI(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.f4324I1I.isEmpty()) {
            if (!this.ILL.isFinished()) {
                this.ILL.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        iILLL1 iilll1I11li1 = I11li1(this.f1924iILLL1);
        int iMin = (int) ((iilll1I11li1 != null ? Math.min(iilll1I11li1.f4341Ilil, this.iIi1) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m2618iILLL1(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public final boolean llliI(float f, float f2) {
        return (f < ((float) this.f1929lIII) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f1929lIII)) && f2 < 0.0f);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Rect m2624llL1ii(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2625lLi1LL(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m2625lLi1LL(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public void m2626lliiI1(int i, int i2, int i3) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.ILL;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.f1919Ll1 ? this.ILL.getCurrX() : this.ILL.getStartX();
            this.ILL.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m2618iILLL1(false);
            m2632LLlI1();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fM2621lIiI = f2 + (m2621lIiI(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs = Math.abs(i3);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fM2621lIiI / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / ((f * this.f1932lLi1LL.m1680IiL(this.f1924iILLL1)) + this.f1909ILl)) + 1.0f) * 100.0f), 600);
        this.f1919Ll1 = false;
        this.ILL.startScroll(i4, scrollY, i5, i6, iMin);
        iIlLiL.m1295LIl(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1907IIiI = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.iI);
        Scroller scroller = this.ILL;
        if (scroller != null && !scroller.isFinished()) {
            this.ILL.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f1909ILl <= 0 || this.Lil == null || this.f4324I1I.size() <= 0 || this.f1932lLi1LL == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.f1909ILl / width;
        int i2 = 0;
        iILLL1 iilll1 = this.f4324I1I.get(0);
        float f4 = iilll1.f4341Ilil;
        int size = this.f4324I1I.size();
        int i3 = iilll1.f4340ILil;
        int i4 = this.f4324I1I.get(size - 1).f4340ILil;
        while (i3 < i4) {
            while (true) {
                i = iilll1.f4340ILil;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                iilll1 = this.f4324I1I.get(i2);
            }
            if (i3 == i) {
                float f5 = iilll1.f4341Ilil;
                float f6 = iilll1.f1946IL;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                float fM1680IiL = this.f1932lLi1LL.m1680IiL(i3);
                f = (f4 + fM1680IiL) * width;
                f4 += fM1680IiL + f3;
            }
            if (this.f1909ILl + f > scrollX) {
                f2 = f3;
                this.Lil.setBounds(Math.round(f), this.LlLI1, Math.round(this.f1909ILl + f), this.f1931llL1ii);
                this.Lil.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + r2) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m2612LIll();
            return false;
        }
        if (action != 0) {
            if (this.f1938l) {
                return true;
            }
            if (this.f19411) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f1939 = x;
            this.f1914L111 = x;
            float y = motionEvent.getY();
            this.llI = y;
            this.f1940LLlI1 = y;
            this.f1927l1IIi1 = motionEvent.getPointerId(0);
            this.f19411 = false;
            this.f1919Ll1 = true;
            this.ILL.computeScrollOffset();
            if (this.f1918LlLiLL != 2 || Math.abs(this.ILL.getFinalX() - this.ILL.getCurrX()) <= this.f1926ill) {
                m2618iILLL1(false);
                this.f1938l = false;
            } else {
                this.ILL.abortAnimation();
                this.I11L = false;
                m2632LLlI1();
                this.f1938l = true;
                m2607IIi(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f1927l1IIi1;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.f1914L111;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.llI);
                if (f != 0.0f && !llliI(this.f1914L111, f) && m2625lLi1LL(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f1914L111 = x2;
                    this.f1940LLlI1 = y2;
                    this.f19411 = true;
                    return false;
                }
                int i2 = this.LL1IL;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.f1938l = true;
                    m2607IIi(true);
                    setScrollState(1);
                    float f2 = this.f1939;
                    float f3 = this.LL1IL;
                    this.f1914L111 = f > 0.0f ? f2 + f3 : f2 - f3;
                    this.f1940LLlI1 = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.f19411 = true;
                }
                if (this.f1938l && m2611L111(x2)) {
                    iIlLiL.m1295LIl(this);
                }
            }
        } else if (action == 6) {
            m26331(motionEvent);
        }
        if (this.f1920L1l == null) {
            this.f1920L1l = VelocityTracker.obtain();
        }
        this.f1920L1l.addMovement(motionEvent);
        return this.f1938l;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        iILLL1 iilll1IIi1;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (iilll1IIi1 = iIi1(childAt)) != null && iilll1IIi1.f4340ILil == this.f1924iILLL1 && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii = this.f1932lLi1LL;
        if (iL1Iii != null) {
            iL1Iii.m1678ILl(savedState.f4336I1I, savedState.f1945IL);
            m2610L11(savedState.f4337ILil, false, true);
        } else {
            this.f1912IiL = savedState.f4337ILil;
            this.f1921L11I = savedState.f4336I1I;
            this.f1936il = savedState.f1945IL;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4337ILil = this.f1924iILLL1;
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii = this.f1932lLi1LL;
        if (iL1Iii != null) {
            savedState.f4336I1I = iL1Iii.Lil();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f1909ILl;
            llI(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.I11li1) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii) throws Resources.NotFoundException {
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii2 = this.f1932lLi1LL;
        if (iL1Iii2 != null) {
            iL1Iii2.m1684lIlii(null);
            this.f1932lLi1LL.iIlLiL(this);
            for (int i = 0; i < this.f4324I1I.size(); i++) {
                iILLL1 iilll1 = this.f4324I1I.get(i);
                this.f1932lLi1LL.ILil(this, iilll1.f4340ILil, iilll1.f4339IL1Iii);
            }
            this.f1932lLi1LL.m1679IL(this);
            this.f4324I1I.clear();
            m2620l1IIi1();
            this.f1924iILLL1 = 0;
            scrollTo(0, 0);
        }
        ILil.iIlLiL.IL1Iii.IL1Iii iL1Iii3 = this.f1932lLi1LL;
        this.f1932lLi1LL = iL1Iii;
        this.f4325ILil = 0;
        if (iL1Iii != null) {
            if (this.f1928lIiI == null) {
                this.f1928lIiI = new Ll1();
            }
            this.f1932lLi1LL.m1684lIlii(this.f1928lIiI);
            this.I11L = false;
            boolean z = this.f1907IIiI;
            this.f1907IIiI = true;
            this.f4325ILil = this.f1932lLi1LL.Ilil();
            if (this.f1912IiL >= 0) {
                this.f1932lLi1LL.m1678ILl(this.f1921L11I, this.f1936il);
                m2610L11(this.f1912IiL, false, true);
                this.f1912IiL = -1;
                this.f1921L11I = null;
                this.f1936il = null;
            } else if (z) {
                requestLayout();
            } else {
                m2632LLlI1();
            }
        }
        List<L11I> list = this.f1934li11;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f1934li11.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f1934li11.get(i2).onAdapterChanged(this, iL1Iii3, iL1Iii);
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.I11L = false;
        m2610L11(i, !this.f1907IIiI, false);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.llliI) {
            this.llliI = i;
            m2632LLlI1();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC0156il interfaceC0156il) {
        this.f1906I1L11L = interfaceC0156il;
    }

    public void setPageMargin(int i) {
        int i2 = this.f1909ILl;
        this.f1909ILl = i;
        int width = getWidth();
        llI(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.Lil = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.f1918LlLiLL == i) {
            return;
        }
        this.f1918LlLiLL = i;
        if (this.iIilII1 != null) {
            m2606ILl(i != 0);
        }
        m2614Ll1(i);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Lil;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m2627iILLl(InterfaceC0156il interfaceC0156il) {
        List<InterfaceC0156il> list = this.f1923iI1iI;
        if (list != null) {
            list.remove(interfaceC0156il);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m2628il(int i, float f, int i2) {
        InterfaceC0156il interfaceC0156il = this.f1906I1L11L;
        if (interfaceC0156il != null) {
            interfaceC0156il.onPageScrolled(i, f, i2);
        }
        List<InterfaceC0156il> list = this.f1923iI1iI;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                InterfaceC0156il interfaceC0156il2 = this.f1923iI1iI.get(i3);
                if (interfaceC0156il2 != null) {
                    interfaceC0156il2.onPageScrolled(i, f, i2);
                }
            }
        }
        InterfaceC0156il interfaceC0156il3 = this.f1908ILLIi;
        if (interfaceC0156il3 != null) {
            interfaceC0156il3.onPageScrolled(i, f, i2);
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m2629lL() {
        setWillNotDraw(false);
        setDescendantFocusability(Calib3d.CALIB_TILTED_MODEL);
        setFocusable(true);
        Context context = getContext();
        this.ILL = new Scroller(context, f1904iILilI);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.LL1IL = viewConfiguration.getScaledPagingTouchSlop();
        this.f1935iILLl = (int) (400.0f * f);
        this.f1910IIi = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f1913L11 = new EdgeEffect(context);
        this.f1917LlIl = new EdgeEffect(context);
        this.f1916LIll = (int) (25.0f * f);
        this.f1926ill = (int) (2.0f * f);
        this.f1922LlLLL = (int) (f * 16.0f);
        iIlLiL.lL(this, new IiL());
        if (iIlLiL.I11L(this) == 0) {
            iIlLiL.LL(this, 1);
        }
        iIlLiL.m1305iI1LI(this, new IL());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* renamed from: 丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2630l(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.LLL
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.f4332IL1Iii
            if (r10 != 0) goto L2c
            goto L68
        L2c:
            int r9 = r9.f4333ILil
            r9 = r9 & 7
            if (r9 == r2) goto L4d
            r10 = 3
            if (r9 == r10) goto L47
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5c
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L59
        L47:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4d:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L59:
            r11 = r9
            r9 = r3
            r3 = r11
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.m2628il(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$ILL r13 = r12.iIilII1
            if (r13 == 0) goto L9f
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9f
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = (androidx.viewpager.widget.ViewPager.LayoutParams) r0
            boolean r0 = r0.f4332IL1Iii
            if (r0 == 0) goto L8b
            goto L9c
        L8b:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$ILL r3 = r12.iIilII1
            r3.IL1Iii(r15, r0)
        L9c:
            int r1 = r1 + 1
            goto L7a
        L9f:
            r12.f1933lliiI1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m2630l(int, float, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7 A[PHI: r7 r10 r15
  0x00f7: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00f7: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00f7: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:62:0x00ec, B:59:0x00d6, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: 丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2631(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m2631(int):void");
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m2632LLlI1() throws Resources.NotFoundException {
        m2631(this.f1924iILLL1);
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m26331(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1927l1IIi1) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f1914L111 = motionEvent.getX(i);
            this.f1927l1IIi1 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f1920L1l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m2634(int i, boolean z) throws Resources.NotFoundException {
        this.I11L = false;
        m2610L11(i, z, false);
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: I1I, reason: collision with root package name */
        public float f4331I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f4332IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4333ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4334Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f1943IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1944lLi1LL;

        public LayoutParams() {
            super(-1, -1);
            this.f4331I1I = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4331I1I = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f1903I);
            this.f4333ILil = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ILil.p020IiL.p027lLi1LL.IL1Iii.m1518IL(getContext(), i));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4324I1I = new ArrayList<>();
        this.f1911IL = new iILLL1();
        this.f4326Ilil = new Rect();
        this.f1912IiL = -1;
        this.f1921L11I = null;
        this.f1936il = null;
        this.f1930lIlii = -3.4028235E38f;
        this.iIi1 = Float.MAX_VALUE;
        this.llliI = 1;
        this.f1927l1IIi1 = -1;
        this.f1907IIiI = true;
        this.iI = new I1I();
        this.f1918LlLiLL = 0;
        m2629lL();
    }
}
