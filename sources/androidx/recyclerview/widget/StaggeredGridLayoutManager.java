package androidx.recyclerview.widget;

import ILil.Lil.p029IL.C0127ILl;
import ILil.Lil.p029IL.ILL;
import ILil.Lil.p029IL.IiL;
import ILil.Lil.p029IL.iILLL1;
import ILil.p020IiL.p021ILl.LL1IL.I1I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LlLI1 implements RecyclerView.l.ILil {
    public int[] I11L;

    /* renamed from: I1I, reason: collision with root package name */
    public ILL f4212I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public I1I[] f4214ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4215Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILL f1813IL;
    public boolean Lil;
    public boolean LlLI1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final iILLL1 f1817iILLL1;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1819lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public SavedState f1820llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1821lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public BitSet f1822il;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f4213IL1Iii = -1;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1814IiL = false;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1816L11I = false;
    public int ILL = -1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f1815Ll1 = Integer.MIN_VALUE;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public LazySpanLookup f1818lIiI = new LazySpanLookup();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1812ILl = 2;
    public final Rect iIi1 = new Rect();
    public final ILil iIlLiL = new ILil();
    public boolean I11li1 = false;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f1823lL = true;
    public final Runnable llliI = new IL1Iii();

    public class I1I {

        /* renamed from: Ilil, reason: collision with root package name */
        public final int f4219Ilil;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public ArrayList<View> f4217IL1Iii = new ArrayList<>();

        /* renamed from: ILil, reason: collision with root package name */
        public int f4218ILil = Integer.MIN_VALUE;

        /* renamed from: I1I, reason: collision with root package name */
        public int f4216I1I = Integer.MIN_VALUE;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1824IL = 0;

        public I1I(int i) {
            this.f4219Ilil = i;
        }

        public void I11li1(View view) {
            LayoutParams layoutParamsM2553ILl = m2553ILl(view);
            layoutParamsM2553ILl.f4225Ilil = this;
            this.f4217IL1Iii.add(0, view);
            this.f4218ILil = Integer.MIN_VALUE;
            if (this.f4217IL1Iii.size() == 1) {
                this.f4216I1I = Integer.MIN_VALUE;
            }
            if (layoutParamsM2553ILl.I1I() || layoutParamsM2553ILl.ILil()) {
                this.f1824IL += StaggeredGridLayoutManager.this.f4212I1I.Ilil(view);
            }
        }

        public void I1I() {
            LazySpanLookup.FullSpanItem fullSpanItemM2574lLi1LL;
            ArrayList<View> arrayList = this.f4217IL1Iii;
            View view = arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParamsM2553ILl = m2553ILl(view);
            this.f4216I1I = StaggeredGridLayoutManager.this.f4212I1I.mo1551IL(view);
            if (layoutParamsM2553ILl.f1829lLi1LL && (fullSpanItemM2574lLi1LL = StaggeredGridLayoutManager.this.f1818lIiI.m2574lLi1LL(layoutParamsM2553ILl.IL1Iii())) != null && fullSpanItemM2574lLi1LL.f4228I1I == 1) {
                this.f4216I1I += fullSpanItemM2574lLi1LL.IL1Iii(this.f4219Ilil);
            }
        }

        public void IL1Iii(View view) {
            LayoutParams layoutParamsM2553ILl = m2553ILl(view);
            layoutParamsM2553ILl.f4225Ilil = this;
            this.f4217IL1Iii.add(view);
            this.f4216I1I = Integer.MIN_VALUE;
            if (this.f4217IL1Iii.size() == 1) {
                this.f4218ILil = Integer.MIN_VALUE;
            }
            if (layoutParamsM2553ILl.I1I() || layoutParamsM2553ILl.ILil()) {
                this.f1824IL += StaggeredGridLayoutManager.this.f4212I1I.Ilil(view);
            }
        }

        public int ILL() {
            int i = this.f4216I1I;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            I1I();
            return this.f4216I1I;
        }

        public void ILil(boolean z, int i) {
            int iM2556Ll1 = z ? m2556Ll1(Integer.MIN_VALUE) : LlLI1(Integer.MIN_VALUE);
            Ilil();
            if (iM2556Ll1 == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iM2556Ll1 >= StaggeredGridLayoutManager.this.f4212I1I.mo1554L11I()) {
                if (z || iM2556Ll1 <= StaggeredGridLayoutManager.this.f4212I1I.mo1556lIiI()) {
                    if (i != Integer.MIN_VALUE) {
                        iM2556Ll1 += i;
                    }
                    this.f4216I1I = iM2556Ll1;
                    this.f4218ILil = iM2556Ll1;
                }
            }
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public LayoutParams m2553ILl(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        public void Ilil() {
            this.f4217IL1Iii.clear();
            m2561llL1ii();
            this.f1824IL = 0;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2554IL() {
            LazySpanLookup.FullSpanItem fullSpanItemM2574lLi1LL;
            View view = this.f4217IL1Iii.get(0);
            LayoutParams layoutParamsM2553ILl = m2553ILl(view);
            this.f4218ILil = StaggeredGridLayoutManager.this.f4212I1I.mo1555iILLL1(view);
            if (layoutParamsM2553ILl.f1829lLi1LL && (fullSpanItemM2574lLi1LL = StaggeredGridLayoutManager.this.f1818lIiI.m2574lLi1LL(layoutParamsM2553ILl.IL1Iii())) != null && fullSpanItemM2574lLi1LL.f4228I1I == -1) {
                this.f4218ILil -= fullSpanItemM2574lLi1LL.IL1Iii(this.f4219Ilil);
            }
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int m2555IiL(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iMo1556lIiI = StaggeredGridLayoutManager.this.f4212I1I.mo1556lIiI();
            int iMo1554L11I = StaggeredGridLayoutManager.this.f4212I1I.mo1554L11I();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f4217IL1Iii.get(i);
                int iMo1555iILLL1 = StaggeredGridLayoutManager.this.f4212I1I.mo1555iILLL1(view);
                int iMo1551IL = StaggeredGridLayoutManager.this.f4212I1I.mo1551IL(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iMo1555iILLL1 >= iMo1554L11I : iMo1555iILLL1 > iMo1554L11I;
                if (!z3 ? iMo1551IL > iMo1556lIiI : iMo1551IL >= iMo1556lIiI) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iMo1555iILLL1 >= iMo1556lIiI && iMo1551IL <= iMo1554L11I) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iMo1555iILLL1 < iMo1556lIiI || iMo1551IL > iMo1554L11I) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i += i3;
            }
            return -1;
        }

        public int Lil() {
            int i = this.f4218ILil;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            m2554IL();
            return this.f4218ILil;
        }

        public int LlLI1(int i) {
            int i2 = this.f4218ILil;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f4217IL1Iii.size() == 0) {
                return i;
            }
            m2554IL();
            return this.f4218ILil;
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public int m2556Ll1(int i) {
            int i2 = this.f4216I1I;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f4217IL1Iii.size() == 0) {
                return i;
            }
            I1I();
            return this.f4216I1I;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int m2557L11I(int i, int i2, boolean z) {
            return m2555IiL(i, i2, false, false, z);
        }

        public void iIi1() {
            int size = this.f4217IL1Iii.size();
            View viewRemove = this.f4217IL1Iii.remove(size - 1);
            LayoutParams layoutParamsM2553ILl = m2553ILl(viewRemove);
            layoutParamsM2553ILl.f4225Ilil = null;
            if (layoutParamsM2553ILl.I1I() || layoutParamsM2553ILl.ILil()) {
                this.f1824IL -= StaggeredGridLayoutManager.this.f4212I1I.Ilil(viewRemove);
            }
            if (size == 1) {
                this.f4218ILil = Integer.MIN_VALUE;
            }
            this.f4216I1I = Integer.MIN_VALUE;
        }

        public void iIlLiL() {
            View viewRemove = this.f4217IL1Iii.remove(0);
            LayoutParams layoutParamsM2553ILl = m2553ILl(viewRemove);
            layoutParamsM2553ILl.f4225Ilil = null;
            if (this.f4217IL1Iii.size() == 0) {
                this.f4216I1I = Integer.MIN_VALUE;
            }
            if (layoutParamsM2553ILl.I1I() || layoutParamsM2553ILl.ILil()) {
                this.f1824IL -= StaggeredGridLayoutManager.this.f4212I1I.Ilil(viewRemove);
            }
            this.f4218ILil = Integer.MIN_VALUE;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int m2558iILLL1() {
            return StaggeredGridLayoutManager.this.f1814IiL ? m2557L11I(0, this.f4217IL1Iii.size(), true) : m2557L11I(this.f4217IL1Iii.size() - 1, -1, true);
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public View m2559lIiI(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.f4217IL1Iii.size() - 1;
                while (size >= 0) {
                    View view2 = this.f4217IL1Iii.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f1814IiL && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f1814IiL && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f4217IL1Iii.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.f4217IL1Iii.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f1814IiL && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f1814IiL && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public void m2560lIlii(int i) {
            int i2 = this.f4218ILil;
            if (i2 != Integer.MIN_VALUE) {
                this.f4218ILil = i2 + i;
            }
            int i3 = this.f4216I1I;
            if (i3 != Integer.MIN_VALUE) {
                this.f4216I1I = i3 + i;
            }
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public void m2561llL1ii() {
            this.f4218ILil = Integer.MIN_VALUE;
            this.f4216I1I = Integer.MIN_VALUE;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m2562lLi1LL() {
            return StaggeredGridLayoutManager.this.f1814IiL ? m2557L11I(this.f4217IL1Iii.size() - 1, -1, true) : m2557L11I(0, this.f4217IL1Iii.size(), true);
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public int m2563il() {
            return this.f1824IL;
        }

        /* renamed from: 丨lL, reason: contains not printable characters */
        public void m2564lL(int i) {
            this.f4218ILil = i;
            this.f4216I1I = i;
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m2535iILLL1();
        }
    }

    public class ILil {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f4221I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f4222IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4223ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f4224Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f1826IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int[] f1828lLi1LL;

        public ILil() {
            I1I();
        }

        public void I1I() {
            this.f4222IL1Iii = -1;
            this.f4223ILil = Integer.MIN_VALUE;
            this.f4221I1I = false;
            this.f1826IL = false;
            this.f4224Ilil = false;
            int[] iArr = this.f1828lLi1LL;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void IL1Iii() {
            this.f4223ILil = this.f4221I1I ? StaggeredGridLayoutManager.this.f4212I1I.mo1554L11I() : StaggeredGridLayoutManager.this.f4212I1I.mo1556lIiI();
        }

        public void ILil(int i) {
            if (this.f4221I1I) {
                this.f4223ILil = StaggeredGridLayoutManager.this.f4212I1I.mo1554L11I() - i;
            } else {
                this.f4223ILil = StaggeredGridLayoutManager.this.f4212I1I.mo1556lIiI() + i;
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2565IL(I1I[] i1iArr) {
            int length = i1iArr.length;
            int[] iArr = this.f1828lLi1LL;
            if (iArr == null || iArr.length < length) {
                this.f1828lLi1LL = new int[StaggeredGridLayoutManager.this.f4214ILil.length];
            }
            for (int i = 0; i < length; i++) {
                this.f1828lLi1LL[i] = i1iArr[i].LlLI1(Integer.MIN_VALUE);
            }
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: Ilil, reason: collision with root package name */
        public I1I f4225Ilil;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1829lLi1LL;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int Ilil() {
            I1I i1i = this.f4225Ilil;
            if (i1i == null) {
                return -1;
            }
            return i1i.f4219Ilil;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m2566lLi1LL() {
            return this.f1829lLi1LL;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: I1I, reason: collision with root package name */
        public int f4231I1I;
        public boolean ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public int f4232ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int[] f4233Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1831IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public List<LazySpanLookup.FullSpanItem> f1832IiL;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f1833L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int[] f1834iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1835lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean f1836il;

        public static class IL1Iii implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        public void IL1Iii() {
            this.f4233Ilil = null;
            this.f1831IL = 0;
            this.f4232ILil = -1;
            this.f4231I1I = -1;
        }

        public void ILil() {
            this.f4233Ilil = null;
            this.f1831IL = 0;
            this.f1835lLi1LL = 0;
            this.f1834iILLL1 = null;
            this.f1832IiL = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f4232ILil);
            parcel.writeInt(this.f4231I1I);
            parcel.writeInt(this.f1831IL);
            if (this.f1831IL > 0) {
                parcel.writeIntArray(this.f4233Ilil);
            }
            parcel.writeInt(this.f1835lLi1LL);
            if (this.f1835lLi1LL > 0) {
                parcel.writeIntArray(this.f1834iILLL1);
            }
            parcel.writeInt(this.f1833L11I ? 1 : 0);
            parcel.writeInt(this.f1836il ? 1 : 0);
            parcel.writeInt(this.ILL ? 1 : 0);
            parcel.writeList(this.f1832IiL);
        }

        public SavedState(Parcel parcel) {
            this.f4232ILil = parcel.readInt();
            this.f4231I1I = parcel.readInt();
            int i = parcel.readInt();
            this.f1831IL = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f4233Ilil = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.f1835lLi1LL = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f1834iILLL1 = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f1833L11I = parcel.readInt() == 1;
            this.f1836il = parcel.readInt() == 1;
            this.ILL = parcel.readInt() == 1;
            this.f1832IiL = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f1831IL = savedState.f1831IL;
            this.f4232ILil = savedState.f4232ILil;
            this.f4231I1I = savedState.f4231I1I;
            this.f4233Ilil = savedState.f4233Ilil;
            this.f1835lLi1LL = savedState.f1835lLi1LL;
            this.f1834iILLL1 = savedState.f1834iILLL1;
            this.f1833L11I = savedState.f1833L11I;
            this.f1836il = savedState.f1836il;
            this.ILL = savedState.ILL;
            this.f1832IiL = savedState.f1832IiL;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LlLI1.IL properties = RecyclerView.LlLI1.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.f4185IL1Iii);
        m2526L11(properties.f4186ILil);
        setReverseLayout(properties.f4184I1I);
        this.f1817iILLL1 = new iILLL1();
        ILL();
    }

    public final int I11L(int i) {
        int iLlLI1 = this.f4214ILil[0].LlLI1(i);
        for (int i2 = 1; i2 < this.f4213IL1Iii; i2++) {
            int iLlLI12 = this.f4214ILil[i2].LlLI1(i);
            if (iLlLI12 > iLlLI1) {
                iLlLI1 = iLlLI12;
            }
        }
        return iLlLI1;
    }

    public int I11li1() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public boolean I1I() {
        int iM2556Ll1 = this.f4214ILil[0].m2556Ll1(Integer.MIN_VALUE);
        for (int i = 1; i < this.f4213IL1Iii; i++) {
            if (this.f4214ILil[i].m2556Ll1(Integer.MIN_VALUE) != iM2556Ll1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public void m2519I1L11L(int i) {
        this.f1821lLi1LL = i / this.f4213IL1Iii;
        this.f1819lIlii = View.MeasureSpec.makeMeasureSpec(i, this.f1813IL.ILL());
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean m2520IIiI(RecyclerView.C1 c1, ILil iLil) {
        iLil.f4222IL1Iii = this.Lil ? m2541llL1ii(c1.ILil()) : m2538lIiI(c1.ILil());
        iLil.f4223ILil = Integer.MIN_VALUE;
        return true;
    }

    public final void IL1Iii(View view) {
        for (int i = this.f4213IL1Iii - 1; i >= 0; i--) {
            this.f4214ILil[i].IL1Iii(view);
        }
    }

    public final void ILL() {
        this.f4212I1I = ILL.ILil(this, this.f4215Ilil);
        this.f1813IL = ILL.ILil(this, 1 - this.f4215Ilil);
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m2521ILLIi(I1I i1i, int i, int i2) {
        int iM2563il = i1i.m2563il();
        if (i == -1) {
            if (i1i.Lil() + iM2563il <= i2) {
                this.f1822il.set(i1i.f4219Ilil, false);
            }
        } else if (i1i.ILL() - iM2563il >= i2) {
            this.f1822il.set(i1i.f4219Ilil, false);
        }
    }

    public final void ILil(ILil iLil) {
        SavedState savedState = this.f1820llL1ii;
        int i = savedState.f1831IL;
        if (i > 0) {
            if (i == this.f4213IL1Iii) {
                for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
                    this.f4214ILil[i2].Ilil();
                    SavedState savedState2 = this.f1820llL1ii;
                    int iMo1554L11I = savedState2.f4233Ilil[i2];
                    if (iMo1554L11I != Integer.MIN_VALUE) {
                        iMo1554L11I += savedState2.f1836il ? this.f4212I1I.mo1554L11I() : this.f4212I1I.mo1556lIiI();
                    }
                    this.f4214ILil[i2].m2564lL(iMo1554L11I);
                }
            } else {
                savedState.ILil();
                SavedState savedState3 = this.f1820llL1ii;
                savedState3.f4232ILil = savedState3.f4231I1I;
            }
        }
        SavedState savedState4 = this.f1820llL1ii;
        this.LlLI1 = savedState4.ILL;
        setReverseLayout(savedState4.f1833L11I);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.f1820llL1ii;
        int i3 = savedState5.f4232ILil;
        if (i3 != -1) {
            this.ILL = i3;
            iLil.f4221I1I = savedState5.f1836il;
        } else {
            iLil.f4221I1I = this.f1816L11I;
        }
        if (savedState5.f1835lLi1LL > 1) {
            LazySpanLookup lazySpanLookup = this.f1818lIiI;
            lazySpanLookup.f4226IL1Iii = savedState5.f1834iILLL1;
            lazySpanLookup.f4227ILil = savedState5.f1832IiL;
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public View m2522ILl(boolean z) {
        int iMo1556lIiI = this.f4212I1I.mo1556lIiI();
        int iMo1554L11I = this.f4212I1I.mo1554L11I();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iMo1555iILLL1 = this.f4212I1I.mo1555iILLL1(childAt);
            int iMo1551IL = this.f4212I1I.mo1551IL(childAt);
            if (iMo1551IL > iMo1556lIiI && iMo1555iILLL1 < iMo1554L11I) {
                if (iMo1551IL <= iMo1554L11I || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void Ilil(View view, LayoutParams layoutParams, iILLL1 iilll1) {
        if (iilll1.f3391Ilil == 1) {
            if (layoutParams.f1829lLi1LL) {
                IL1Iii(view);
                return;
            } else {
                layoutParams.f4225Ilil.IL1Iii(view);
                return;
            }
        }
        if (layoutParams.f1829lLi1LL) {
            m2531L1l(view);
        } else {
            layoutParams.f4225Ilil.I11li1(view);
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final void m2523IIi(RecyclerView.lL lLVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f4212I1I.mo1555iILLL1(childAt) < i || this.f4212I1I.mo1558llL1ii(childAt) < i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f1829lLi1LL) {
                for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
                    if (this.f4214ILil[i2].f4217IL1Iii.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f4213IL1Iii; i3++) {
                    this.f4214ILil[i3].iIi1();
                }
            } else if (layoutParams.f4225Ilil.f4217IL1Iii.size() == 1) {
                return;
            } else {
                layoutParams.f4225Ilil.iIi1();
            }
            removeAndRecycleView(childAt, lLVar);
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m2524IL() {
        int iLlLI1 = this.f4214ILil[0].LlLI1(Integer.MIN_VALUE);
        for (int i = 1; i < this.f4213IL1Iii; i++) {
            if (this.f4214ILil[i].LlLI1(Integer.MIN_VALUE) != iLlLI1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m2525IiL(I1I i1i) {
        if (this.f1816L11I) {
            if (i1i.ILL() < this.f4212I1I.mo1554L11I()) {
                ArrayList<View> arrayList = i1i.f4217IL1Iii;
                return !i1i.m2553ILl(arrayList.get(arrayList.size() - 1)).f1829lLi1LL;
            }
        } else if (i1i.Lil() > this.f4212I1I.mo1556lIiI()) {
            return !i1i.m2553ILl(i1i.f4217IL1Iii.get(0)).f1829lLi1LL;
        }
        return false;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m2526L11(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.f4213IL1Iii) {
            LL1IL();
            this.f4213IL1Iii = i;
            this.f1822il = new BitSet(this.f4213IL1Iii);
            this.f4214ILil = new I1I[this.f4213IL1Iii];
            for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
                this.f4214ILil[i2] = new I1I(i2);
            }
            requestLayout();
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m2527L111(View view, int i, int i2, boolean z) {
        calculateItemDecorationsForChild(view, this.iIi1);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.iIi1;
        int iM2544li11 = m2544li11(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.iIi1;
        int iM2544li112 = m2544li11(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z ? shouldReMeasureChild(view, iM2544li11, iM2544li112, layoutParams) : shouldMeasureChild(view, iM2544li11, iM2544li112, layoutParams)) {
            view.measure(iM2544li11, iM2544li112);
        }
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m2528LIll(RecyclerView.lL lLVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f4212I1I.mo1551IL(childAt) > i || this.f4212I1I.LlLI1(childAt) > i) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f1829lLi1LL) {
                for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
                    if (this.f4214ILil[i2].f4217IL1Iii.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.f4213IL1Iii; i3++) {
                    this.f4214ILil[i3].iIlLiL();
                }
            } else if (layoutParams.f4225Ilil.f4217IL1Iii.size() == 1) {
                return;
            } else {
                layoutParams.f4225Ilil.iIlLiL();
            }
            removeAndRecycleView(childAt, lLVar);
        }
    }

    public void LL1IL() {
        this.f1818lIiI.ILil();
        requestLayout();
    }

    public void LLL(RecyclerView.C1 c1, ILil iLil) {
        if (m2543lliiI1(c1, iLil) || m2520IIiI(c1, iLil)) {
            return;
        }
        iLil.IL1Iii();
        iLil.f4222IL1Iii = 0;
    }

    public View Lil(boolean z) {
        int iMo1556lIiI = this.f4212I1I.mo1556lIiI();
        int iMo1554L11I = this.f4212I1I.mo1554L11I();
        int childCount = getChildCount();
        View view = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int iMo1555iILLL1 = this.f4212I1I.mo1555iILLL1(childAt);
            if (this.f4212I1I.mo1551IL(childAt) > iMo1556lIiI && iMo1555iILLL1 < iMo1554L11I) {
                if (iMo1555iILLL1 >= iMo1556lIiI || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final void m2529LlIl(int i, int i2) {
        for (int i3 = 0; i3 < this.f4213IL1Iii; i3++) {
            if (!this.f4214ILil[i3].f4217IL1Iii.isEmpty()) {
                m2521ILLIi(this.f4214ILil[i3], i, i2);
            }
        }
    }

    public int LlLI1() {
        View viewM2522ILl = this.f1816L11I ? m2522ILl(true) : Lil(true);
        if (viewM2522ILl == null) {
            return -1;
        }
        return getPosition(viewM2522ILl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final int m2530Ll1(RecyclerView.lL lLVar, iILLL1 iilll1, RecyclerView.C1 c1) {
        int i;
        I1I i1iM25511;
        int iIlil;
        int i2;
        int iIlil2;
        int iIlil3;
        ?? r9 = 0;
        this.f1822il.set(0, this.f4213IL1Iii, true);
        if (this.f1817iILLL1.f854L11I) {
            i = iilll1.f3391Ilil == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = iilll1.f3391Ilil == 1 ? iilll1.f855iILLL1 + iilll1.f3390ILil : iilll1.f856lLi1LL - iilll1.f3390ILil;
        }
        m2529LlIl(iilll1.f3391Ilil, i);
        int iMo1554L11I = this.f1816L11I ? this.f4212I1I.mo1554L11I() : this.f4212I1I.mo1556lIiI();
        boolean z = false;
        while (iilll1.IL1Iii(c1) && (this.f1817iILLL1.f854L11I || !this.f1822il.isEmpty())) {
            View viewILil = iilll1.ILil(lLVar);
            LayoutParams layoutParams = (LayoutParams) viewILil.getLayoutParams();
            int iIL1Iii = layoutParams.IL1Iii();
            int iM2572iILLL1 = this.f1818lIiI.m2572iILLL1(iIL1Iii);
            boolean z2 = iM2572iILLL1 == -1;
            if (z2) {
                i1iM25511 = layoutParams.f1829lLi1LL ? this.f4214ILil[r9] : m25511(iilll1);
                this.f1818lIiI.m2567ILl(iIL1Iii, i1iM25511);
            } else {
                i1iM25511 = this.f4214ILil[iM2572iILLL1];
            }
            I1I i1i = i1iM25511;
            layoutParams.f4225Ilil = i1i;
            if (iilll1.f3391Ilil == 1) {
                addView(viewILil);
            } else {
                addView(viewILil, r9);
            }
            m2550LLlI1(viewILil, layoutParams, r9);
            if (iilll1.f3391Ilil == 1) {
                int iM2547lL = layoutParams.f1829lLi1LL ? m2547lL(iMo1554L11I) : i1i.m2556Ll1(iMo1554L11I);
                int iIlil4 = this.f4212I1I.Ilil(viewILil) + iM2547lL;
                if (z2 && layoutParams.f1829lLi1LL) {
                    LazySpanLookup.FullSpanItem fullSpanItemM2532L11I = m2532L11I(iM2547lL);
                    fullSpanItemM2532L11I.f4228I1I = -1;
                    fullSpanItemM2532L11I.f4229ILil = iIL1Iii;
                    this.f1818lIiI.IL1Iii(fullSpanItemM2532L11I);
                }
                i2 = iIlil4;
                iIlil = iM2547lL;
            } else {
                int iM2548l = layoutParams.f1829lLi1LL ? m2548l(iMo1554L11I) : i1i.LlLI1(iMo1554L11I);
                iIlil = iM2548l - this.f4212I1I.Ilil(viewILil);
                if (z2 && layoutParams.f1829lLi1LL) {
                    LazySpanLookup.FullSpanItem fullSpanItemM2546il = m2546il(iM2548l);
                    fullSpanItemM2546il.f4228I1I = 1;
                    fullSpanItemM2546il.f4229ILil = iIL1Iii;
                    this.f1818lIiI.IL1Iii(fullSpanItemM2546il);
                }
                i2 = iM2548l;
            }
            if (layoutParams.f1829lLi1LL && iilll1.f852IL == -1) {
                if (z2) {
                    this.I11li1 = true;
                } else {
                    if (!(iilll1.f3391Ilil == 1 ? I1I() : m2524IL())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM2574lLi1LL = this.f1818lIiI.m2574lLi1LL(iIL1Iii);
                        if (fullSpanItemM2574lLi1LL != null) {
                            fullSpanItemM2574lLi1LL.f4230Ilil = true;
                        }
                        this.I11li1 = true;
                    }
                }
            }
            Ilil(viewILil, layoutParams, iilll1);
            if (isLayoutRTL() && this.f4215Ilil == 1) {
                int iMo1554L11I2 = layoutParams.f1829lLi1LL ? this.f1813IL.mo1554L11I() : this.f1813IL.mo1554L11I() - (((this.f4213IL1Iii - 1) - i1i.f4219Ilil) * this.f1821lLi1LL);
                iIlil3 = iMo1554L11I2;
                iIlil2 = iMo1554L11I2 - this.f1813IL.Ilil(viewILil);
            } else {
                int iMo1556lIiI = layoutParams.f1829lLi1LL ? this.f1813IL.mo1556lIiI() : (i1i.f4219Ilil * this.f1821lLi1LL) + this.f1813IL.mo1556lIiI();
                iIlil2 = iMo1556lIiI;
                iIlil3 = this.f1813IL.Ilil(viewILil) + iMo1556lIiI;
            }
            if (this.f4215Ilil == 1) {
                layoutDecoratedWithMargins(viewILil, iIlil2, iIlil, iIlil3, i2);
            } else {
                layoutDecoratedWithMargins(viewILil, iIlil, iIlil2, i2, iIlil3);
            }
            if (layoutParams.f1829lLi1LL) {
                m2529LlIl(this.f1817iILLL1.f3391Ilil, i);
            } else {
                m2521ILLIi(i1i, this.f1817iILLL1.f3391Ilil, i);
            }
            m2545iILLl(lLVar, this.f1817iILLL1);
            if (this.f1817iILLL1.f853IiL && viewILil.hasFocusable()) {
                if (layoutParams.f1829lLi1LL) {
                    this.f1822il.clear();
                } else {
                    this.f1822il.set(i1i.f4219Ilil, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            m2545iILLl(lLVar, this.f1817iILLL1);
        }
        int iMo1556lIiI2 = this.f1817iILLL1.f3391Ilil == -1 ? this.f4212I1I.mo1556lIiI() - m2548l(this.f4212I1I.mo1556lIiI()) : m2547lL(this.f4212I1I.mo1554L11I()) - this.f4212I1I.mo1554L11I();
        if (iMo1556lIiI2 > 0) {
            return Math.min(iilll1.f3390ILil, iMo1556lIiI2);
        }
        return 0;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public final void m2531L1l(View view) {
        for (int i = this.f4213IL1Iii - 1; i >= 0; i--) {
            this.f4214ILil[i].I11li1(view);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final LazySpanLookup.FullSpanItem m2532L11I(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f1830IL = new int[this.f4213IL1Iii];
        for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
            fullSpanItem.f1830IL[i2] = i - this.f4214ILil[i2].m2556Ll1(i);
        }
        return fullSpanItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* renamed from: L丨lLLL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2533LlLLL(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f1816L11I
            if (r0 == 0) goto L9
            int r0 = r6.I11li1()
            goto Ld
        L9:
            int r0 = r6.iIlLiL()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f1818lIiI
            r4.m2569IiL(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f1818lIiI
            r9.ILL(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f1818lIiI
            r7.m2575il(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f1818lIiI
            r9.ILL(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f1818lIiI
            r9.m2575il(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.f1816L11I
            if (r7 == 0) goto L4d
            int r7 = r6.iIlLiL()
            goto L51
        L4d:
            int r7 = r6.I11li1()
        L51:
            if (r3 > r7) goto L56
            r6.requestLayout()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m2533LlLLL(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f1820llL1ii == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean canScrollHorizontally() {
        return this.f4215Ilil == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean canScrollVertically() {
        return this.f4215Ilil == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.C1 c1, RecyclerView.LlLI1.I1I i1i) {
        int iM2556Ll1;
        int iLlLI1;
        if (this.f4215Ilil != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        m2537l1IIi1(i, c1);
        int[] iArr = this.I11L;
        if (iArr == null || iArr.length < this.f4213IL1Iii) {
            this.I11L = new int[this.f4213IL1Iii];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f4213IL1Iii; i4++) {
            iILLL1 iilll1 = this.f1817iILLL1;
            if (iilll1.f852IL == -1) {
                iM2556Ll1 = iilll1.f856lLi1LL;
                iLlLI1 = this.f4214ILil[i4].LlLI1(iM2556Ll1);
            } else {
                iM2556Ll1 = this.f4214ILil[i4].m2556Ll1(iilll1.f855iILLL1);
                iLlLI1 = this.f1817iILLL1.f855iILLL1;
            }
            int i5 = iM2556Ll1 - iLlLI1;
            if (i5 >= 0) {
                this.I11L[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.I11L, 0, i3);
        for (int i6 = 0; i6 < i3 && this.f1817iILLL1.IL1Iii(c1); i6++) {
            i1i.IL1Iii(this.f1817iILLL1.f3388I1I, this.I11L[i6]);
            iILLL1 iilll12 = this.f1817iILLL1;
            iilll12.f3388I1I += iilll12.f852IL;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeHorizontalScrollExtent(RecyclerView.C1 c1) {
        return computeScrollExtent(c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeHorizontalScrollOffset(RecyclerView.C1 c1) {
        return computeScrollOffset(c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeHorizontalScrollRange(RecyclerView.C1 c1) {
        return computeScrollRange(c1);
    }

    public final int computeScrollExtent(RecyclerView.C1 c1) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C0127ILl.IL1Iii(c1, this.f4212I1I, Lil(!this.f1823lL), m2522ILl(!this.f1823lL), this, this.f1823lL);
    }

    public final int computeScrollOffset(RecyclerView.C1 c1) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C0127ILl.ILil(c1, this.f4212I1I, Lil(!this.f1823lL), m2522ILl(!this.f1823lL), this, this.f1823lL, this.f1816L11I);
    }

    public final int computeScrollRange(RecyclerView.C1 c1) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C0127ILl.I1I(c1, this.f4212I1I, Lil(!this.f1823lL), m2522ILl(!this.f1823lL), this, this.f1823lL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l.ILil
    public PointF computeScrollVectorForPosition(int i) {
        int iM2542lLi1LL = m2542lLi1LL(i);
        PointF pointF = new PointF();
        if (iM2542lLi1LL == 0) {
            return null;
        }
        if (this.f4215Ilil == 0) {
            pointF.x = iM2542lLi1LL;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iM2542lLi1LL;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeVerticalScrollExtent(RecyclerView.C1 c1) {
        return computeScrollExtent(c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeVerticalScrollOffset(RecyclerView.C1 c1) {
        return computeScrollOffset(c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int computeVerticalScrollRange(RecyclerView.C1 c1) {
        return computeScrollRange(c1);
    }

    public final int convertFocusDirectionToLayoutDirection(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f4215Ilil == 1) ? 1 : Integer.MIN_VALUE : this.f4215Ilil == 0 ? 1 : Integer.MIN_VALUE : this.f4215Ilil == 1 ? -1 : Integer.MIN_VALUE : this.f4215Ilil == 0 ? -1 : Integer.MIN_VALUE : (this.f4215Ilil != 1 && isLayoutRTL()) ? -1 : 1 : (this.f4215Ilil != 1 && isLayoutRTL()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.f4215Ilil == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int getColumnCountForAccessibility(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        return this.f4215Ilil == 1 ? this.f4213IL1Iii : super.getColumnCountForAccessibility(lLVar, c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int getRowCountForAccessibility(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        return this.f4215Ilil == 0 ? this.f4213IL1Iii : super.getRowCountForAccessibility(lLVar, c1);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* renamed from: iI1i丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2534iI1iI(int r5, androidx.recyclerview.widget.RecyclerView.C1 r6) {
        /*
            r4 = this;
            ILil.Lil.I丨L.iI丨LLL1 r0 = r4.f1817iILLL1
            r1 = 0
            r0.f3390ILil = r1
            r0.f3388I1I = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L2e
            int r6 = r6.I1I()
            r0 = -1
            if (r6 == r0) goto L2e
            boolean r0 = r4.f1816L11I
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L25
            ILil.Lil.I丨L.ILL r5 = r4.f4212I1I
            int r5 = r5.mo1550ILl()
            goto L2f
        L25:
            ILil.Lil.I丨L.ILL r5 = r4.f4212I1I
            int r5 = r5.mo1550ILl()
            r6 = r5
            r5 = 0
            goto L30
        L2e:
            r5 = 0
        L2f:
            r6 = 0
        L30:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L4d
            ILil.Lil.I丨L.iI丨LLL1 r0 = r4.f1817iILLL1
            ILil.Lil.I丨L.ILL r3 = r4.f4212I1I
            int r3 = r3.mo1556lIiI()
            int r3 = r3 - r6
            r0.f856lLi1LL = r3
            ILil.Lil.I丨L.iI丨LLL1 r6 = r4.f1817iILLL1
            ILil.Lil.I丨L.ILL r0 = r4.f4212I1I
            int r0 = r0.mo1554L11I()
            int r0 = r0 + r5
            r6.f855iILLL1 = r0
            goto L5d
        L4d:
            ILil.Lil.I丨L.iI丨LLL1 r0 = r4.f1817iILLL1
            ILil.Lil.I丨L.ILL r3 = r4.f4212I1I
            int r3 = r3.mo1552IiL()
            int r3 = r3 + r5
            r0.f855iILLL1 = r3
            ILil.Lil.I丨L.iI丨LLL1 r5 = r4.f1817iILLL1
            int r6 = -r6
            r5.f856lLi1LL = r6
        L5d:
            ILil.Lil.I丨L.iI丨LLL1 r5 = r4.f1817iILLL1
            r5.f853IiL = r1
            r5.f3389IL1Iii = r2
            ILil.Lil.I丨L.ILL r6 = r4.f4212I1I
            int r6 = r6.ILL()
            if (r6 != 0) goto L74
            ILil.Lil.I丨L.ILL r6 = r4.f4212I1I
            int r6 = r6.mo1552IiL()
            if (r6 != 0) goto L74
            r1 = 1
        L74:
            r5.f854L11I = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m2534iI1iI(int, androidx.recyclerview.widget.RecyclerView$丨丨丨1丨):void");
    }

    public final void iIi1(RecyclerView.lL lLVar, RecyclerView.C1 c1, boolean z) {
        int iMo1556lIiI;
        int iM2548l = m2548l(Integer.MAX_VALUE);
        if (iM2548l != Integer.MAX_VALUE && (iMo1556lIiI = iM2548l - this.f4212I1I.mo1556lIiI()) > 0) {
            int iScrollBy = iMo1556lIiI - scrollBy(iMo1556lIiI, lLVar, c1);
            if (!z || iScrollBy <= 0) {
                return;
            }
            this.f4212I1I.mo1557lIlii(-iScrollBy);
        }
    }

    public int iIlLiL() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2535iILLL1() {
        int iIIlLiL;
        int iI11li1;
        if (getChildCount() == 0 || this.f1812ILl == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f1816L11I) {
            iIIlLiL = I11li1();
            iI11li1 = iIlLiL();
        } else {
            iIIlLiL = iIlLiL();
            iI11li1 = I11li1();
        }
        if (iIIlLiL == 0 && m2539lIII() != null) {
            this.f1818lIiI.ILil();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.I11li1) {
            return false;
        }
        int i = this.f1816L11I ? -1 : 1;
        int i2 = iI11li1 + 1;
        LazySpanLookup.FullSpanItem fullSpanItemIlil = this.f1818lIiI.Ilil(iIIlLiL, i2, i, true);
        if (fullSpanItemIlil == null) {
            this.I11li1 = false;
            this.f1818lIiI.m2568IL(i2);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemIlil2 = this.f1818lIiI.Ilil(iIIlLiL, fullSpanItemIlil.f4229ILil, i * (-1), true);
        if (fullSpanItemIlil2 == null) {
            this.f1818lIiI.m2568IL(fullSpanItemIlil.f4229ILil);
        } else {
            this.f1818lIiI.m2568IL(fullSpanItemIlil2.f4229ILil + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final void m2536ill() {
        if (this.f1813IL.ILL() == 1073741824) {
            return;
        }
        float fMax = 0.0f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float fIlil = this.f1813IL.Ilil(childAt);
            if (fIlil >= fMax) {
                if (((LayoutParams) childAt.getLayoutParams()).m2566lLi1LL()) {
                    fIlil = (fIlil * 1.0f) / this.f4213IL1Iii;
                }
                fMax = Math.max(fMax, fIlil);
            }
        }
        int i2 = this.f1821lLi1LL;
        int iRound = Math.round(fMax * this.f4213IL1Iii);
        if (this.f1813IL.ILL() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f1813IL.mo1550ILl());
        }
        m2519I1L11L(iRound);
        if (this.f1821lLi1LL == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.f1829lLi1LL) {
                if (isLayoutRTL() && this.f4215Ilil == 1) {
                    int i4 = this.f4213IL1Iii;
                    int i5 = layoutParams.f4225Ilil.f4219Ilil;
                    childAt2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f1821lLi1LL) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = layoutParams.f4225Ilil.f4219Ilil;
                    int i7 = this.f1821lLi1LL * i6;
                    int i8 = i6 * i2;
                    if (this.f4215Ilil == 1) {
                        childAt2.offsetLeftAndRight(i7 - i8);
                    } else {
                        childAt2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean isAutoMeasureEnabled() {
        return this.f1812ILl != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m2537l1IIi1(int i, RecyclerView.C1 c1) {
        int iIIlLiL;
        int i2;
        if (i > 0) {
            iIIlLiL = I11li1();
            i2 = 1;
        } else {
            iIIlLiL = iIlLiL();
            i2 = -1;
        }
        this.f1817iILLL1.f3389IL1Iii = true;
        m2534iI1iI(iIIlLiL, c1);
        m2552(i2);
        iILLL1 iilll1 = this.f1817iILLL1;
        iilll1.f3388I1I = iIIlLiL + iilll1.f852IL;
        iilll1.f3390ILil = Math.abs(i);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final int m2538lIiI(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* renamed from: lI丨II, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m2539lIII() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f4213IL1Iii
            r2.<init>(r3)
            int r3 = r12.f4213IL1Iii
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f4215Ilil
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = -1
        L21:
            boolean r6 = r12.f1816L11I
            if (r6 == 0) goto L27
            r6 = -1
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L2b:
            if (r0 >= r6) goto L2e
            r5 = 1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$I1I r9 = r8.f4225Ilil
            int r9 = r9.f4219Ilil
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$I1I r9 = r8.f4225Ilil
            boolean r9 = r12.m2525IiL(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$I1I r9 = r8.f4225Ilil
            int r9 = r9.f4219Ilil
            r2.clear(r9)
        L54:
            boolean r9 = r8.f1829lLi1LL
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f1816L11I
            if (r10 == 0) goto L77
            ILil.Lil.I丨L.ILL r10 = r12.f4212I1I
            int r10 = r10.mo1551IL(r7)
            ILil.Lil.I丨L.ILL r11 = r12.f4212I1I
            int r11 = r11.mo1551IL(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            ILil.Lil.I丨L.ILL r10 = r12.f4212I1I
            int r10 = r10.mo1555iILLL1(r7)
            ILil.Lil.I丨L.ILL r11 = r12.f4212I1I
            int r11 = r11.mo1555iILLL1(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = 1
            goto L8b
        L8a:
            r10 = 0
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$I1I r8 = r8.f4225Ilil
            int r8 = r8.f4219Ilil
            androidx.recyclerview.widget.StaggeredGridLayoutManager$I1I r9 = r9.f4225Ilil
            int r9 = r9.f4219Ilil
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = 1
            goto La1
        La0:
            r8 = 0
        La1:
            if (r3 >= 0) goto La5
            r9 = 1
            goto La6
        La5:
            r9 = 0
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m2539lIII():android.view.View");
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2540lIlii(RecyclerView.lL lLVar, RecyclerView.C1 c1, boolean z) {
        int iMo1554L11I;
        int iM2547lL = m2547lL(Integer.MIN_VALUE);
        if (iM2547lL != Integer.MIN_VALUE && (iMo1554L11I = this.f4212I1I.mo1554L11I() - iM2547lL) > 0) {
            int i = iMo1554L11I - (-scrollBy(-iMo1554L11I, lLVar, c1));
            if (!z || i <= 0) {
                return;
            }
            this.f4212I1I.mo1557lIlii(i);
        }
    }

    public final boolean llI(int i) {
        if (this.f4215Ilil == 0) {
            return (i == -1) != this.f1816L11I;
        }
        return ((i == -1) == this.f1816L11I) == isLayoutRTL();
    }

    public final int llliI(int i) {
        int iM2556Ll1 = this.f4214ILil[0].m2556Ll1(i);
        for (int i2 = 1; i2 < this.f4213IL1Iii; i2++) {
            int iM2556Ll12 = this.f4214ILil[i2].m2556Ll1(i);
            if (iM2556Ll12 < iM2556Ll1) {
                iM2556Ll1 = iM2556Ll12;
            }
        }
        return iM2556Ll1;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m2541llL1ii(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m2542lLi1LL(int i) {
        if (getChildCount() == 0) {
            return this.f1816L11I ? 1 : -1;
        }
        return (i < iIlLiL()) != this.f1816L11I ? -1 : 1;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m2543lliiI1(RecyclerView.C1 c1, ILil iLil) {
        int i;
        if (!c1.Ilil() && (i = this.ILL) != -1) {
            if (i >= 0 && i < c1.ILil()) {
                SavedState savedState = this.f1820llL1ii;
                if (savedState == null || savedState.f4232ILil == -1 || savedState.f1831IL < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.ILL);
                    if (viewFindViewByPosition != null) {
                        iLil.f4222IL1Iii = this.f1816L11I ? I11li1() : iIlLiL();
                        if (this.f1815Ll1 != Integer.MIN_VALUE) {
                            if (iLil.f4221I1I) {
                                iLil.f4223ILil = (this.f4212I1I.mo1554L11I() - this.f1815Ll1) - this.f4212I1I.mo1551IL(viewFindViewByPosition);
                            } else {
                                iLil.f4223ILil = (this.f4212I1I.mo1556lIiI() + this.f1815Ll1) - this.f4212I1I.mo1555iILLL1(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f4212I1I.Ilil(viewFindViewByPosition) > this.f4212I1I.mo1550ILl()) {
                            iLil.f4223ILil = iLil.f4221I1I ? this.f4212I1I.mo1554L11I() : this.f4212I1I.mo1556lIiI();
                            return true;
                        }
                        int iMo1555iILLL1 = this.f4212I1I.mo1555iILLL1(viewFindViewByPosition) - this.f4212I1I.mo1556lIiI();
                        if (iMo1555iILLL1 < 0) {
                            iLil.f4223ILil = -iMo1555iILLL1;
                            return true;
                        }
                        int iMo1554L11I = this.f4212I1I.mo1554L11I() - this.f4212I1I.mo1551IL(viewFindViewByPosition);
                        if (iMo1554L11I < 0) {
                            iLil.f4223ILil = iMo1554L11I;
                            return true;
                        }
                        iLil.f4223ILil = Integer.MIN_VALUE;
                    } else {
                        int i2 = this.ILL;
                        iLil.f4222IL1Iii = i2;
                        int i3 = this.f1815Ll1;
                        if (i3 == Integer.MIN_VALUE) {
                            iLil.f4221I1I = m2542lLi1LL(i2) == 1;
                            iLil.IL1Iii();
                        } else {
                            iLil.ILil(i3);
                        }
                        iLil.f1826IL = true;
                    }
                } else {
                    iLil.f4223ILil = Integer.MIN_VALUE;
                    iLil.f4222IL1Iii = this.ILL;
                }
                return true;
            }
            this.ILL = -1;
            this.f1815Ll1 = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public final int m2544li11(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
            this.f4214ILil[i2].m2560lIlii(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
            this.f4214ILil[i2].m2560lIlii(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.lL lLVar) {
        super.onDetachedFromWindow(recyclerView, lLVar);
        removeCallbacks(this.llliI);
        for (int i = 0; i < this.f4213IL1Iii; i++) {
            this.f4214ILil[i].Ilil();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public View onFocusSearchFailed(View view, int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        View viewFindContainingItemView;
        View viewM2559lIiI;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        boolean z = layoutParams.f1829lLi1LL;
        I1I i1i = layoutParams.f4225Ilil;
        int iI11li1 = iConvertFocusDirectionToLayoutDirection == 1 ? I11li1() : iIlLiL();
        m2534iI1iI(iI11li1, c1);
        m2552(iConvertFocusDirectionToLayoutDirection);
        iILLL1 iilll1 = this.f1817iILLL1;
        iilll1.f3388I1I = iilll1.f852IL + iI11li1;
        iilll1.f3390ILil = (int) (this.f4212I1I.mo1550ILl() * 0.33333334f);
        iILLL1 iilll12 = this.f1817iILLL1;
        iilll12.f853IiL = true;
        iilll12.f3389IL1Iii = false;
        m2530Ll1(lLVar, iilll12, c1);
        this.Lil = this.f1816L11I;
        if (!z && (viewM2559lIiI = i1i.m2559lIiI(iI11li1, iConvertFocusDirectionToLayoutDirection)) != null && viewM2559lIiI != viewFindContainingItemView) {
            return viewM2559lIiI;
        }
        if (llI(iConvertFocusDirectionToLayoutDirection)) {
            for (int i2 = this.f4213IL1Iii - 1; i2 >= 0; i2--) {
                View viewM2559lIiI2 = this.f4214ILil[i2].m2559lIiI(iI11li1, iConvertFocusDirectionToLayoutDirection);
                if (viewM2559lIiI2 != null && viewM2559lIiI2 != viewFindContainingItemView) {
                    return viewM2559lIiI2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.f4213IL1Iii; i3++) {
                View viewM2559lIiI3 = this.f4214ILil[i3].m2559lIiI(iI11li1, iConvertFocusDirectionToLayoutDirection);
                if (viewM2559lIiI3 != null && viewM2559lIiI3 != viewFindContainingItemView) {
                    return viewM2559lIiI3;
                }
            }
        }
        boolean z2 = (this.f1814IiL ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z) {
            View viewFindViewByPosition = findViewByPosition(z2 ? i1i.m2562lLi1LL() : i1i.m2558iILLL1());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (llI(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.f4213IL1Iii - 1; i4 >= 0; i4--) {
                if (i4 != i1i.f4219Ilil) {
                    View viewFindViewByPosition2 = findViewByPosition(z2 ? this.f4214ILil[i4].m2562lLi1LL() : this.f4214ILil[i4].m2558iILLL1());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f4213IL1Iii; i5++) {
                View viewFindViewByPosition3 = findViewByPosition(z2 ? this.f4214ILil[i5].m2562lLi1LL() : this.f4214ILil[i5].m2558iILLL1());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewLil = Lil(false);
            View viewM2522ILl = m2522ILl(false);
            if (viewLil == null || viewM2522ILl == null) {
                return;
            }
            int position = getPosition(viewLil);
            int position2 = getPosition(viewM2522ILl);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.lL lLVar, RecyclerView.C1 c1, View view, ILil.p020IiL.p021ILl.LL1IL.I1I i1i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, i1i);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.f4215Ilil == 0) {
            i1i.m1241I(I1I.C0045I1I.IL1Iii(layoutParams2.Ilil(), layoutParams2.f1829lLi1LL ? this.f4213IL1Iii : 1, -1, -1, false, false));
        } else {
            i1i.m1241I(I1I.C0045I1I.IL1Iii(-1, -1, layoutParams2.Ilil(), layoutParams2.f1829lLi1LL ? this.f4213IL1Iii : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        m2533LlLLL(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f1818lIiI.ILil();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        m2533LlLLL(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        m2533LlLLL(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        m2533LlLLL(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onLayoutChildren(RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        m2549(lLVar, c1, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onLayoutCompleted(RecyclerView.C1 c1) {
        super.onLayoutCompleted(c1);
        this.ILL = -1;
        this.f1815Ll1 = Integer.MIN_VALUE;
        this.f1820llL1ii = null;
        this.iIlLiL.I1I();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f1820llL1ii = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public Parcelable onSaveInstanceState() {
        int iLlLI1;
        int iMo1556lIiI;
        int[] iArr;
        if (this.f1820llL1ii != null) {
            return new SavedState(this.f1820llL1ii);
        }
        SavedState savedState = new SavedState();
        savedState.f1833L11I = this.f1814IiL;
        savedState.f1836il = this.Lil;
        savedState.ILL = this.LlLI1;
        LazySpanLookup lazySpanLookup = this.f1818lIiI;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f4226IL1Iii) == null) {
            savedState.f1835lLi1LL = 0;
        } else {
            savedState.f1834iILLL1 = iArr;
            savedState.f1835lLi1LL = iArr.length;
            savedState.f1832IiL = lazySpanLookup.f4227ILil;
        }
        if (getChildCount() > 0) {
            savedState.f4232ILil = this.Lil ? I11li1() : iIlLiL();
            savedState.f4231I1I = LlLI1();
            int i = this.f4213IL1Iii;
            savedState.f1831IL = i;
            savedState.f4233Ilil = new int[i];
            for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
                if (this.Lil) {
                    iLlLI1 = this.f4214ILil[i2].m2556Ll1(Integer.MIN_VALUE);
                    if (iLlLI1 != Integer.MIN_VALUE) {
                        iMo1556lIiI = this.f4212I1I.mo1554L11I();
                        iLlLI1 -= iMo1556lIiI;
                    }
                } else {
                    iLlLI1 = this.f4214ILil[i2].LlLI1(Integer.MIN_VALUE);
                    if (iLlLI1 != Integer.MIN_VALUE) {
                        iMo1556lIiI = this.f4212I1I.mo1556lIiI();
                        iLlLI1 -= iMo1556lIiI;
                    }
                }
                savedState.f4233Ilil[i2] = iLlLI1;
            }
        } else {
            savedState.f4232ILil = -1;
            savedState.f4231I1I = -1;
            savedState.f1831IL = 0;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            m2535iILLL1();
        }
    }

    public final void resolveShouldLayoutReverse() {
        if (this.f4215Ilil == 1 || !isLayoutRTL()) {
            this.f1816L11I = this.f1814IiL;
        } else {
            this.f1816L11I = !this.f1814IiL;
        }
    }

    public int scrollBy(int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m2537l1IIi1(i, c1);
        int iM2530Ll1 = m2530Ll1(lLVar, this.f1817iILLL1, c1);
        if (this.f1817iILLL1.f3390ILil >= iM2530Ll1) {
            i = i < 0 ? -iM2530Ll1 : iM2530Ll1;
        }
        this.f4212I1I.mo1557lIlii(-i);
        this.Lil = this.f1816L11I;
        iILLL1 iilll1 = this.f1817iILLL1;
        iilll1.f3390ILil = 0;
        m2545iILLl(lLVar, iilll1);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int scrollHorizontallyBy(int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        return scrollBy(i, lLVar, c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void scrollToPosition(int i) {
        SavedState savedState = this.f1820llL1ii;
        if (savedState != null && savedState.f4232ILil != i) {
            savedState.IL1Iii();
        }
        this.ILL = i;
        this.f1815Ll1 = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public int scrollVerticallyBy(int i, RecyclerView.lL lLVar, RecyclerView.C1 c1) {
        return scrollBy(i, lLVar, c1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f4215Ilil == 1) {
            iChooseSize2 = RecyclerView.LlLI1.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.LlLI1.chooseSize(i, (this.f1821lLi1LL * this.f4213IL1Iii) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LlLI1.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.LlLI1.chooseSize(i2, (this.f1821lLi1LL * this.f4213IL1Iii) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.f4215Ilil) {
            return;
        }
        this.f4215Ilil = i;
        ILL ill = this.f4212I1I;
        this.f4212I1I = this.f1813IL;
        this.f1813IL = ill;
        requestLayout();
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f1820llL1ii;
        if (savedState != null && savedState.f1833L11I != z) {
            savedState.f1833L11I = z;
        }
        this.f1814IiL = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1 c1, int i) {
        IiL iiL = new IiL(recyclerView.getContext());
        iiL.setTargetPosition(i);
        startSmoothScroll(iiL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public boolean supportsPredictiveItemAnimations() {
        return this.f1820llL1ii == null;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m2545iILLl(RecyclerView.lL lLVar, iILLL1 iilll1) {
        if (!iilll1.f3389IL1Iii || iilll1.f854L11I) {
            return;
        }
        if (iilll1.f3390ILil == 0) {
            if (iilll1.f3391Ilil == -1) {
                m2523IIi(lLVar, iilll1.f855iILLL1);
                return;
            } else {
                m2528LIll(lLVar, iilll1.f856lLi1LL);
                return;
            }
        }
        if (iilll1.f3391Ilil != -1) {
            int iLlliI = llliI(iilll1.f855iILLL1) - iilll1.f855iILLL1;
            m2528LIll(lLVar, iLlliI < 0 ? iilll1.f856lLi1LL : Math.min(iLlliI, iilll1.f3390ILil) + iilll1.f856lLi1LL);
        } else {
            int i = iilll1.f856lLi1LL;
            int iI11L = i - I11L(i);
            m2523IIi(lLVar, iI11L < 0 ? iilll1.f855iILLL1 : iilll1.f855iILLL1 - Math.min(iI11L, iilll1.f3390ILil));
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final LazySpanLookup.FullSpanItem m2546il(int i) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f1830IL = new int[this.f4213IL1Iii];
        for (int i2 = 0; i2 < this.f4213IL1Iii; i2++) {
            fullSpanItem.f1830IL[i2] = this.f4214ILil[i2].LlLI1(i) - i;
        }
        return fullSpanItem;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final int m2547lL(int i) {
        int iM2556Ll1 = this.f4214ILil[0].m2556Ll1(i);
        for (int i2 = 1; i2 < this.f4213IL1Iii; i2++) {
            int iM2556Ll12 = this.f4214ILil[i2].m2556Ll1(i);
            if (iM2556Ll12 > iM2556Ll1) {
                iM2556Ll1 = iM2556Ll12;
            }
        }
        return iM2556Ll1;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final int m2548l(int i) {
        int iLlLI1 = this.f4214ILil[0].LlLI1(i);
        for (int i2 = 1; i2 < this.f4213IL1Iii; i2++) {
            int iLlLI12 = this.f4214ILil[i2].LlLI1(i);
            if (iLlLI12 < iLlLI1) {
                iLlLI1 = iLlLI12;
            }
        }
        return iLlLI1;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x015a  */
    /* renamed from: 丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2549(androidx.recyclerview.widget.RecyclerView.lL r9, androidx.recyclerview.widget.RecyclerView.C1 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m2549(androidx.recyclerview.widget.RecyclerView$丨lL, androidx.recyclerview.widget.RecyclerView$丨丨丨1丨, boolean):void");
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m2550LLlI1(View view, LayoutParams layoutParams, boolean z) {
        if (layoutParams.f1829lLi1LL) {
            if (this.f4215Ilil == 1) {
                m2527L111(view, this.f1819lIlii, RecyclerView.LlLI1.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
                return;
            } else {
                m2527L111(view, RecyclerView.LlLI1.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.f1819lIlii, z);
                return;
            }
        }
        if (this.f4215Ilil == 1) {
            m2527L111(view, RecyclerView.LlLI1.getChildMeasureSpec(this.f1821lLi1LL, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LlLI1.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z);
        } else {
            m2527L111(view, RecyclerView.LlLI1.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LlLI1.getChildMeasureSpec(this.f1821lLi1LL, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z);
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final I1I m25511(iILLL1 iilll1) {
        int i;
        int i2;
        int i3 = -1;
        if (llI(iilll1.f3391Ilil)) {
            i = this.f4213IL1Iii - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.f4213IL1Iii;
            i2 = 1;
        }
        I1I i1i = null;
        if (iilll1.f3391Ilil == 1) {
            int i4 = Integer.MAX_VALUE;
            int iMo1556lIiI = this.f4212I1I.mo1556lIiI();
            while (i != i3) {
                I1I i1i2 = this.f4214ILil[i];
                int iM2556Ll1 = i1i2.m2556Ll1(iMo1556lIiI);
                if (iM2556Ll1 < i4) {
                    i1i = i1i2;
                    i4 = iM2556Ll1;
                }
                i += i2;
            }
            return i1i;
        }
        int i5 = Integer.MIN_VALUE;
        int iMo1554L11I = this.f4212I1I.mo1554L11I();
        while (i != i3) {
            I1I i1i3 = this.f4214ILil[i];
            int iLlLI1 = i1i3.LlLI1(iMo1554L11I);
            if (iLlLI1 > i5) {
                i1i = i1i3;
                i5 = iLlLI1;
            }
            i += i2;
        }
        return i1i;
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2552(int i) {
        iILLL1 iilll1 = this.f1817iILLL1;
        iilll1.f3391Ilil = i;
        iilll1.f852IL = this.f1816L11I != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LlLI1
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LazySpanLookup {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int[] f4226IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public List<FullSpanItem> f4227ILil;

        public void I1I(int i) {
            int[] iArr = this.f4226IL1Iii;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f4226IL1Iii = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[Lil(i)];
                this.f4226IL1Iii = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f4226IL1Iii;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public void IL1Iii(FullSpanItem fullSpanItem) {
            if (this.f4227ILil == null) {
                this.f4227ILil = new ArrayList();
            }
            int size = this.f4227ILil.size();
            for (int i = 0; i < size; i++) {
                FullSpanItem fullSpanItem2 = this.f4227ILil.get(i);
                if (fullSpanItem2.f4229ILil == fullSpanItem.f4229ILil) {
                    this.f4227ILil.remove(i);
                }
                if (fullSpanItem2.f4229ILil >= fullSpanItem.f4229ILil) {
                    this.f4227ILil.add(i, fullSpanItem);
                    return;
                }
            }
            this.f4227ILil.add(fullSpanItem);
        }

        public void ILL(int i, int i2) {
            int[] iArr = this.f4226IL1Iii;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            I1I(i3);
            int[] iArr2 = this.f4226IL1Iii;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f4226IL1Iii;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m2573lIiI(i, i2);
        }

        public void ILil() {
            int[] iArr = this.f4226IL1Iii;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4227ILil = null;
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public void m2567ILl(int i, I1I i1i) {
            I1I(i);
            this.f4226IL1Iii[i] = i1i.f4219Ilil;
        }

        public FullSpanItem Ilil(int i, int i2, int i3, boolean z) {
            List<FullSpanItem> list = this.f4227ILil;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                FullSpanItem fullSpanItem = this.f4227ILil.get(i4);
                int i5 = fullSpanItem.f4229ILil;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || fullSpanItem.f4228I1I == i3 || (z && fullSpanItem.f4230Ilil))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public int m2568IL(int i) {
            List<FullSpanItem> list = this.f4227ILil;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f4227ILil.get(size).f4229ILil >= i) {
                        this.f4227ILil.remove(size);
                    }
                }
            }
            return m2569IiL(i);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public int m2569IiL(int i) {
            int[] iArr = this.f4226IL1Iii;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iM2571L11I = m2571L11I(i);
            if (iM2571L11I == -1) {
                int[] iArr2 = this.f4226IL1Iii;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f4226IL1Iii.length;
            }
            int i2 = iM2571L11I + 1;
            Arrays.fill(this.f4226IL1Iii, i, i2, -1);
            return i2;
        }

        public int Lil(int i) {
            int length = this.f4226IL1Iii.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final void m2570Ll1(int i, int i2) {
            List<FullSpanItem> list = this.f4227ILil;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f4227ILil.get(size);
                int i3 = fullSpanItem.f4229ILil;
                if (i3 >= i) {
                    fullSpanItem.f4229ILil = i3 + i2;
                }
            }
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final int m2571L11I(int i) {
            if (this.f4227ILil == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM2574lLi1LL = m2574lLi1LL(i);
            if (fullSpanItemM2574lLi1LL != null) {
                this.f4227ILil.remove(fullSpanItemM2574lLi1LL);
            }
            int size = this.f4227ILil.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.f4227ILil.get(i2).f4229ILil >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.f4227ILil.get(i2);
            this.f4227ILil.remove(i2);
            return fullSpanItem.f4229ILil;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public int m2572iILLL1(int i) {
            int[] iArr = this.f4226IL1Iii;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public final void m2573lIiI(int i, int i2) {
            List<FullSpanItem> list = this.f4227ILil;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f4227ILil.get(size);
                int i4 = fullSpanItem.f4229ILil;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.f4227ILil.remove(size);
                    } else {
                        fullSpanItem.f4229ILil = i4 - i2;
                    }
                }
            }
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public FullSpanItem m2574lLi1LL(int i) {
            List<FullSpanItem> list = this.f4227ILil;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f4227ILil.get(size);
                if (fullSpanItem.f4229ILil == i) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public void m2575il(int i, int i2) {
            int[] iArr = this.f4226IL1Iii;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            I1I(i3);
            int[] iArr2 = this.f4226IL1Iii;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f4226IL1Iii, i, i3, -1);
            m2570Ll1(i, i2);
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new IL1Iii();

            /* renamed from: I1I, reason: collision with root package name */
            public int f4228I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public int f4229ILil;

            /* renamed from: Ilil, reason: collision with root package name */
            public boolean f4230Ilil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public int[] f1830IL;

            public static class IL1Iii implements Parcelable.Creator<FullSpanItem> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i) {
                    return new FullSpanItem[i];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.f4229ILil = parcel.readInt();
                this.f4228I1I = parcel.readInt();
                this.f4230Ilil = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f1830IL = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            public int IL1Iii(int i) {
                int[] iArr = this.f1830IL;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f4229ILil + ", mGapDir=" + this.f4228I1I + ", mHasUnwantedGapAfter=" + this.f4230Ilil + ", mGapPerSpan=" + Arrays.toString(this.f1830IL) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f4229ILil);
                parcel.writeInt(this.f4228I1I);
                parcel.writeInt(this.f4230Ilil ? 1 : 0);
                int[] iArr = this.f1830IL;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f1830IL);
                }
            }

            public FullSpanItem() {
            }
        }
    }
}
