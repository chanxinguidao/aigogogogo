package ILil.Lil.p029IL;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* loaded from: classes.dex */
public abstract class ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public final Rect f3362I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final RecyclerView.LlLI1 f3363IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3364ILil;

    /* compiled from: OrientationHelper.java */
    public static class IL1Iii extends ILL {
        public IL1Iii(RecyclerView.LlLI1 llLI1) {
            super(llLI1, null);
        }

        @Override // ILil.Lil.p029IL.ILL
        public int ILL() {
            return this.f3363IL1Iii.getWidthMode();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: IL丨丨l */
        public int mo1550ILl() {
            return (this.f3363IL1Iii.getWidth() - this.f3363IL1Iii.getPaddingLeft()) - this.f3363IL1Iii.getPaddingRight();
        }

        @Override // ILil.Lil.p029IL.ILL
        public int Ilil(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f3363IL1Iii.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: I丨L */
        public int mo1551IL(View view) {
            return this.f3363IL1Iii.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: I丨iL */
        public int mo1552IiL() {
            return this.f3363IL1Iii.getWidth();
        }

        @Override // ILil.Lil.p029IL.ILL
        public int LlLI1(View view) {
            this.f3363IL1Iii.getTransformedBoundingBox(view, true, this.f3362I1I);
            return this.f3362I1I.right;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: Ll丨1 */
        public int mo1553Ll1() {
            return this.f3363IL1Iii.getHeightMode();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: L丨1丨1丨I */
        public int mo1554L11I() {
            return this.f3363IL1Iii.getWidth() - this.f3363IL1Iii.getPaddingRight();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: iI丨LLL1 */
        public int mo1555iILLL1(View view) {
            return this.f3363IL1Iii.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: lIi丨I */
        public int mo1556lIiI() {
            return this.f3363IL1Iii.getPaddingLeft();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: lI丨lii */
        public void mo1557lIlii(int i) {
            this.f3363IL1Iii.offsetChildrenHorizontal(i);
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: ll丨L1ii */
        public int mo1558llL1ii(View view) {
            this.f3363IL1Iii.getTransformedBoundingBox(view, true, this.f3362I1I);
            return this.f3362I1I.left;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: l丨Li1LL */
        public int mo1559lLi1LL(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f3363IL1Iii.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: 丨il */
        public int mo1560il() {
            return this.f3363IL1Iii.getPaddingRight();
        }
    }

    /* compiled from: OrientationHelper.java */
    public static class ILil extends ILL {
        public ILil(RecyclerView.LlLI1 llLI1) {
            super(llLI1, null);
        }

        @Override // ILil.Lil.p029IL.ILL
        public int ILL() {
            return this.f3363IL1Iii.getHeightMode();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: IL丨丨l */
        public int mo1550ILl() {
            return (this.f3363IL1Iii.getHeight() - this.f3363IL1Iii.getPaddingTop()) - this.f3363IL1Iii.getPaddingBottom();
        }

        @Override // ILil.Lil.p029IL.ILL
        public int Ilil(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f3363IL1Iii.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: I丨L */
        public int mo1551IL(View view) {
            return this.f3363IL1Iii.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: I丨iL */
        public int mo1552IiL() {
            return this.f3363IL1Iii.getHeight();
        }

        @Override // ILil.Lil.p029IL.ILL
        public int LlLI1(View view) {
            this.f3363IL1Iii.getTransformedBoundingBox(view, true, this.f3362I1I);
            return this.f3362I1I.bottom;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: Ll丨1 */
        public int mo1553Ll1() {
            return this.f3363IL1Iii.getWidthMode();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: L丨1丨1丨I */
        public int mo1554L11I() {
            return this.f3363IL1Iii.getHeight() - this.f3363IL1Iii.getPaddingBottom();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: iI丨LLL1 */
        public int mo1555iILLL1(View view) {
            return this.f3363IL1Iii.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: lIi丨I */
        public int mo1556lIiI() {
            return this.f3363IL1Iii.getPaddingTop();
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: lI丨lii */
        public void mo1557lIlii(int i) {
            this.f3363IL1Iii.offsetChildrenVertical(i);
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: ll丨L1ii */
        public int mo1558llL1ii(View view) {
            this.f3363IL1Iii.getTransformedBoundingBox(view, true, this.f3362I1I);
            return this.f3362I1I.top;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: l丨Li1LL */
        public int mo1559lLi1LL(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f3363IL1Iii.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // ILil.Lil.p029IL.ILL
        /* renamed from: 丨il */
        public int mo1560il() {
            return this.f3363IL1Iii.getPaddingBottom();
        }
    }

    public /* synthetic */ ILL(RecyclerView.LlLI1 llLI1, IL1Iii iL1Iii) {
        this(llLI1);
    }

    public static ILL I1I(RecyclerView.LlLI1 llLI1) {
        return new ILil(llLI1);
    }

    public static ILL IL1Iii(RecyclerView.LlLI1 llLI1) {
        return new IL1Iii(llLI1);
    }

    public static ILL ILil(RecyclerView.LlLI1 llLI1, int i) {
        if (i == 0) {
            return IL1Iii(llLI1);
        }
        if (i == 1) {
            return I1I(llLI1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int ILL();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract int mo1550ILl();

    public abstract int Ilil(View view);

    /* renamed from: I丨L, reason: contains not printable characters */
    public abstract int mo1551IL(View view);

    /* renamed from: I丨iL, reason: contains not printable characters */
    public abstract int mo1552IiL();

    public int Lil() {
        if (Integer.MIN_VALUE == this.f3364ILil) {
            return 0;
        }
        return mo1550ILl() - this.f3364ILil;
    }

    public abstract int LlLI1(View view);

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public abstract int mo1553Ll1();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract int mo1554L11I();

    public void iIi1() {
        this.f3364ILil = mo1550ILl();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract int mo1555iILLL1(View view);

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public abstract int mo1556lIiI();

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public abstract void mo1557lIlii(int i);

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract int mo1558llL1ii(View view);

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract int mo1559lLi1LL(View view);

    /* renamed from: 丨il, reason: contains not printable characters */
    public abstract int mo1560il();

    public ILL(RecyclerView.LlLI1 llLI1) {
        this.f3364ILil = Integer.MIN_VALUE;
        this.f3362I1I = new Rect();
        this.f3363IL1Iii = llLI1;
    }
}
