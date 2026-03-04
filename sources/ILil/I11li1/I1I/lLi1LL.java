package ILil.I11li1.I1I;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* compiled from: ScrollEventAdapter.java */
/* renamed from: ILil.I11li1.I1I.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class lLi1LL extends RecyclerView.iIlLiL {

    /* renamed from: I1I, reason: collision with root package name */
    public final RecyclerView f2699I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ViewPager2.AbstractC0158il f2700IL1Iii;
    public boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final ViewPager2 f2701ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2702Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final LinearLayoutManager f271IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f272IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f273Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f274L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii f275iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f276lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f277lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f278il;

    /* compiled from: ScrollEventAdapter.java */
    /* renamed from: ILil.I11li1.I1I.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f2703I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f2704IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public float f2705ILil;

        public void IL1Iii() {
            this.f2704IL1Iii = -1;
            this.f2705ILil = 0.0f;
            this.f2703I1I = 0;
        }
    }

    public lLi1LL(ViewPager2 viewPager2) {
        this.f2701ILil = viewPager2;
        RecyclerView recyclerView = viewPager2.ILL;
        this.f2699I1I = recyclerView;
        this.f271IL = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f275iILLL1 = new IL1Iii();
        m612Ll1();
    }

    public final void I1I(int i) {
        if ((this.f2702Ilil == 3 && this.f277lLi1LL == 0) || this.f277lLi1LL == i) {
            return;
        }
        this.f277lLi1LL = i;
        ViewPager2.AbstractC0158il abstractC0158il = this.f2700IL1Iii;
        if (abstractC0158il != null) {
            abstractC0158il.onPageScrollStateChanged(i);
        }
    }

    public final void IL1Iii(int i, float f, int i2) {
        ViewPager2.AbstractC0158il abstractC0158il = this.f2700IL1Iii;
        if (abstractC0158il != null) {
            abstractC0158il.onPageScrolled(i, f, i2);
        }
    }

    public void ILL(int i, boolean z) {
        this.f2702Ilil = z ? 2 : 3;
        this.f276lIiI = false;
        boolean z2 = this.f274L11I != i;
        this.f274L11I = i;
        I1I(2);
        if (z2) {
            ILil(i);
        }
    }

    public final void ILil(int i) {
        ViewPager2.AbstractC0158il abstractC0158il = this.f2700IL1Iii;
        if (abstractC0158il != null) {
            abstractC0158il.onPageSelected(i);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m609ILl(boolean z) {
        this.f276lIiI = z;
        this.f2702Ilil = z ? 4 : 1;
        int i = this.f274L11I;
        if (i != -1) {
            this.f272IiL = i;
            this.f274L11I = -1;
        } else if (this.f272IiL == -1) {
            this.f272IiL = m610IL();
        }
        I1I(1);
    }

    public double Ilil() {
        Lil();
        IL1Iii iL1Iii = this.f275iILLL1;
        return iL1Iii.f2704IL1Iii + iL1Iii.f2705ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int m610IL() {
        return this.f271IL.findFirstVisibleItemPosition();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m611IiL() {
        return this.f277lLi1LL == 0;
    }

    public final void Lil() {
        int top;
        IL1Iii iL1Iii = this.f275iILLL1;
        int iFindFirstVisibleItemPosition = this.f271IL.findFirstVisibleItemPosition();
        iL1Iii.f2704IL1Iii = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            iL1Iii.IL1Iii();
            return;
        }
        View viewFindViewByPosition = this.f271IL.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            iL1Iii.IL1Iii();
            return;
        }
        int leftDecorationWidth = this.f271IL.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f271IL.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f271IL.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f271IL.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f271IL.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f2699I1I.getPaddingLeft();
            if (this.f2701ILil.m2636IL()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f2699I1I.getPaddingTop();
        }
        int i = -top;
        iL1Iii.f2703I1I = i;
        if (i >= 0) {
            iL1Iii.f2705ILil = height == 0 ? 0.0f : i / height;
        } else {
            if (!new ILil.I11li1.I1I.IL1Iii(this.f271IL).m608IL()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(iL1Iii.f2703I1I)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m612Ll1() {
        this.f2702Ilil = 0;
        this.f277lLi1LL = 0;
        this.f275iILLL1.IL1Iii();
        this.f272IiL = -1;
        this.f274L11I = -1;
        this.f278il = false;
        this.ILL = false;
        this.f276lIiI = false;
        this.f273Ll1 = false;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m613L11I() {
        int i = this.f2702Ilil;
        return i == 1 || i == 4;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m614iILLL1() {
        return this.f276lIiI;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m615lIiI(ViewPager2.AbstractC0158il abstractC0158il) {
        this.f2700IL1Iii = abstractC0158il;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m616lLi1LL() {
        return this.f277lLi1LL;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.iIlLiL
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.f2702Ilil == 1 && this.f277lLi1LL == 1) && i == 1) {
            m609ILl(false);
            return;
        }
        if (m613L11I() && i == 2) {
            if (this.ILL) {
                I1I(2);
                this.f278il = true;
                return;
            }
            return;
        }
        if (m613L11I() && i == 0) {
            Lil();
            if (this.ILL) {
                IL1Iii iL1Iii = this.f275iILLL1;
                if (iL1Iii.f2703I1I == 0) {
                    int i2 = this.f272IiL;
                    int i3 = iL1Iii.f2704IL1Iii;
                    if (i2 != i3) {
                        ILil(i3);
                    }
                } else {
                    z = false;
                }
            } else {
                int i4 = this.f275iILLL1.f2704IL1Iii;
                if (i4 != -1) {
                    IL1Iii(i4, 0.0f, 0);
                }
            }
            if (z) {
                I1I(0);
                m612Ll1();
            }
        }
        if (this.f2702Ilil == 2 && i == 0 && this.f273Ll1) {
            Lil();
            IL1Iii iL1Iii2 = this.f275iILLL1;
            if (iL1Iii2.f2703I1I == 0) {
                int i5 = this.f274L11I;
                int i6 = iL1Iii2.f2704IL1Iii;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    ILil(i6);
                }
                I1I(0);
                m612Ll1();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    @Override // androidx.recyclerview.widget.RecyclerView.iIlLiL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.ILL = r4
            r3.Lil()
            boolean r0 = r3.f278il
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L3d
            r3.f278il = r2
            if (r6 > 0) goto L22
            if (r6 != 0) goto L20
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f2701ILil
            boolean r6 = r6.m2636IL()
            if (r5 != r6) goto L20
            goto L22
        L20:
            r5 = 0
            goto L23
        L22:
            r5 = 1
        L23:
            if (r5 == 0) goto L2f
            ILil.I11li1.I1I.l丨Li1LL$IL1Iii r5 = r3.f275iILLL1
            int r6 = r5.f2703I1I
            if (r6 == 0) goto L2f
            int r5 = r5.f2704IL1Iii
            int r5 = r5 + r4
            goto L33
        L2f:
            ILil.I11li1.I1I.l丨Li1LL$IL1Iii r5 = r3.f275iILLL1
            int r5 = r5.f2704IL1Iii
        L33:
            r3.f274L11I = r5
            int r6 = r3.f272IiL
            if (r6 == r5) goto L4b
            r3.ILil(r5)
            goto L4b
        L3d:
            int r5 = r3.f2702Ilil
            if (r5 != 0) goto L4b
            ILil.I11li1.I1I.l丨Li1LL$IL1Iii r5 = r3.f275iILLL1
            int r5 = r5.f2704IL1Iii
            if (r5 != r1) goto L48
            r5 = 0
        L48:
            r3.ILil(r5)
        L4b:
            ILil.I11li1.I1I.l丨Li1LL$IL1Iii r5 = r3.f275iILLL1
            int r6 = r5.f2704IL1Iii
            if (r6 != r1) goto L52
            r6 = 0
        L52:
            float r0 = r5.f2705ILil
            int r5 = r5.f2703I1I
            r3.IL1Iii(r6, r0, r5)
            ILil.I11li1.I1I.l丨Li1LL$IL1Iii r5 = r3.f275iILLL1
            int r6 = r5.f2704IL1Iii
            int r0 = r3.f274L11I
            if (r6 == r0) goto L63
            if (r0 != r1) goto L71
        L63:
            int r5 = r5.f2703I1I
            if (r5 != 0) goto L71
            int r5 = r3.f277lLi1LL
            if (r5 == r4) goto L71
            r3.I1I(r2)
            r3.m612Ll1()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.I11li1.I1I.lLi1LL.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m617il() {
        this.f273Ll1 = true;
    }
}
