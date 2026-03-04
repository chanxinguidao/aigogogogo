package androidx.appcompat.widget;

import ILil.ILil.p015lIlii.L1l;
import ILil.ILil.p015lIlii.iIlLiL;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.ILil.p016llL1ii.ILL.Lil;
import ILil.ILil.p016llL1ii.ILL.iIi1;
import ILil.ILil.p016llL1ii.ILL.lIiI;
import ILil.ILil.p016llL1ii.ILL.llL1ii;
import ILil.p020IiL.p021ILl.ILil;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ActionMenuPresenter extends ILil.ILil.p016llL1ii.ILL.ILil implements ILil.IL1Iii {
    public int I11L;
    public boolean I11li1;
    public IL ILL;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1455ILl;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public int f1456L111;
    public final iILLL1 LL1IL;
    public boolean Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Drawable f1457Ll1;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public I1I f1458LlLLL;
    public boolean iIi1;
    public boolean iIlLiL;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f1459lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public ILil f1460lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f1461lIlii;
    public final SparseBooleanArray llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f1462llL1ii;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f1463lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public lLi1LL f1464l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IL1Iii f14651;

    public class I1I implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public lLi1LL f3931ILil;

        public I1I(lLi1LL lli1ll) {
            this.f3931ILil = lli1ll;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f537IL != null) {
                ActionMenuPresenter.this.f537IL.changeMenuMode();
            }
            View view = (View) ActionMenuPresenter.this.f539L11I;
            if (view != null && view.getWindowToken() != null && this.f3931ILil.m1083lIiI()) {
                ActionMenuPresenter.this.f1464l = this.f3931ILil;
            }
            ActionMenuPresenter.this.f1458LlLLL = null;
        }
    }

    public class IL1Iii extends lIiI {
        public IL1Iii(Context context, iIi1 iii1, View view) {
            super(context, iii1, view, false, ILil.ILil.IL1Iii.actionOverflowMenuStyle);
            if (!((C0116il) iii1.getItem()).m1091Ll1()) {
                View view2 = ActionMenuPresenter.this.ILL;
                m1084lLi1LL(view2 == null ? (View) ActionMenuPresenter.this.f539L11I : view2);
            }
            m1085il(ActionMenuPresenter.this.LL1IL);
        }

        @Override // ILil.ILil.p016llL1ii.ILL.lIiI
        public void Ilil() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f14651 = null;
            actionMenuPresenter.f1456L111 = 0;
            super.Ilil();
        }
    }

    public class ILil extends ActionMenuItemView.ILil {
        public ILil() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.ILil
        public llL1ii IL1Iii() {
            IL1Iii iL1Iii = ActionMenuPresenter.this.f14651;
            if (iL1Iii != null) {
                return iL1Iii.I1I();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$I丨L, reason: invalid class name */
    public class IL extends AppCompatImageView implements ActionMenuView.IL1Iii {

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$I丨L$IL1Iii */
        public class IL1Iii extends iIlLiL {
            public IL1Iii(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
            }

            @Override // ILil.ILil.p015lIlii.iIlLiL
            public boolean I1I() {
                ActionMenuPresenter.this.LL1IL();
                return true;
            }

            @Override // ILil.ILil.p015lIlii.iIlLiL
            public llL1ii ILil() {
                lLi1LL lli1ll = ActionMenuPresenter.this.f1464l;
                if (lli1ll == null) {
                    return null;
                }
                return lli1ll.I1I();
            }

            @Override // ILil.ILil.p015lIlii.iIlLiL
            /* renamed from: I丨L */
            public boolean mo963IL() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f1458LlLLL != null) {
                    return false;
                }
                actionMenuPresenter.iIlLiL();
                return true;
            }
        }

        public IL(Context context) {
            super(context, null, ILil.ILil.IL1Iii.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            L1l.IL1Iii(this, getContentDescription());
            setOnTouchListener(new IL1Iii(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.IL1Iii
        public boolean IL1Iii() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.IL1Iii
        public boolean ILil() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.LL1IL();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1449Ll1(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public int f3933ILil;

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

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3933ILil);
        }

        public SavedState(Parcel parcel) {
            this.f3933ILil = parcel.readInt();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements InterfaceC0115ILl.IL1Iii {
        public iILLL1() {
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public boolean IL1Iii(IiL iiL) {
            if (iiL == null) {
                return false;
            }
            ActionMenuPresenter.this.f1456L111 = ((iIi1) iiL).getItem().getItemId();
            InterfaceC0115ILl.IL1Iii iL1IiiM1062lLi1LL = ActionMenuPresenter.this.m1062lLi1LL();
            if (iL1IiiM1062lLi1LL != null) {
                return iL1IiiM1062lLi1LL.IL1Iii(iiL);
            }
            return false;
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public void onCloseMenu(IiL iiL, boolean z) {
            if (iiL instanceof iIi1) {
                iiL.getRootMenu().close(false);
            }
            InterfaceC0115ILl.IL1Iii iL1IiiM1062lLi1LL = ActionMenuPresenter.this.m1062lLi1LL();
            if (iL1IiiM1062lLi1LL != null) {
                iL1IiiM1062lLi1LL.onCloseMenu(iiL, z);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends lIiI {
        public lLi1LL(Context context, IiL iiL, View view, boolean z) {
            super(context, iiL, view, z, ILil.ILil.IL1Iii.actionOverflowMenuStyle);
            m1079IiL(8388613);
            m1085il(ActionMenuPresenter.this.LL1IL);
        }

        @Override // ILil.ILil.p016llL1ii.ILL.lIiI
        public void Ilil() {
            if (ActionMenuPresenter.this.f537IL != null) {
                ActionMenuPresenter.this.f537IL.close();
            }
            ActionMenuPresenter.this.f1464l = null;
            super.Ilil();
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, ILil.ILil.IiL.abc_action_menu_layout, ILil.ILil.IiL.abc_action_menu_item_layout);
        this.llliI = new SparseBooleanArray();
        this.LL1IL = new iILLL1();
    }

    public boolean I11L() {
        lLi1LL lli1ll = this.f1464l;
        return lli1ll != null && lli1ll.m1078IL();
    }

    public boolean I11li1() {
        IL1Iii iL1Iii = this.f14651;
        if (iL1Iii == null) {
            return false;
        }
        iL1Iii.ILil();
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil
    public void I1I(C0116il c0116il, Lil.IL1Iii iL1Iii) {
        iL1Iii.initialize(c0116il, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) iL1Iii;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f539L11I);
        if (this.f1460lIII == null) {
            this.f1460lIII = new ILil();
        }
        actionMenuItemView.setPopupCallback(this.f1460lIII);
    }

    @Override // ILil.I丨iL.IL丨丨l.ILil.IL1Iii
    public void IL1Iii(boolean z) {
        if (z) {
            super.onSubMenuSelected(null);
            return;
        }
        IiL iiL = this.f537IL;
        if (iiL != null) {
            iiL.close(false);
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil
    public boolean Ilil(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.ILL) {
            return false;
        }
        return super.Ilil(viewGroup, i);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil
    /* renamed from: I丨iL */
    public Lil mo1059IiL(ViewGroup viewGroup) {
        Lil lil = this.f539L11I;
        Lil lilMo1059IiL = super.mo1059IiL(viewGroup);
        if (lil != lilMo1059IiL) {
            ((ActionMenuView) lilMo1059IiL).setPresenter(this);
        }
        return lilMo1059IiL;
    }

    public boolean LL1IL() {
        IiL iiL;
        if (!this.f1455ILl || I11L() || (iiL = this.f537IL) == null || this.f539L11I == null || this.f1458LlLLL != null || iiL.getNonActionItems().isEmpty()) {
            return false;
        }
        I1I i1i = new I1I(new lLi1LL(this.f2986I1I, this.f537IL, this.ILL, true));
        this.f1458LlLLL = i1i;
        ((View) this.f539L11I).post(i1i);
        super.onSubMenuSelected(null);
        return true;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m2274LlLLL(Drawable drawable) {
        IL il = this.ILL;
        if (il != null) {
            il.setImageDrawable(drawable);
        } else {
            this.f1459lIiI = true;
            this.f1457Ll1 = drawable;
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean flagActionItems() {
        ArrayList<C0116il> visibleItems;
        int size;
        int i;
        int iM2281ILl;
        int i2;
        ActionMenuPresenter actionMenuPresenter = this;
        IiL iiL = actionMenuPresenter.f537IL;
        View view = null;
        int i3 = 0;
        if (iiL != null) {
            visibleItems = iiL.getVisibleItems();
            size = visibleItems.size();
        } else {
            visibleItems = null;
            size = 0;
        }
        int i4 = actionMenuPresenter.f1461lIlii;
        int i5 = actionMenuPresenter.f1462llL1ii;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f539L11I;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            C0116il c0116il = visibleItems.get(i8);
            if (c0116il.Lil()) {
                i6++;
            } else if (c0116il.m1089ILl()) {
                i7++;
            } else {
                z = true;
            }
            if (actionMenuPresenter.f1463lL && c0116il.isActionViewExpanded()) {
                i4 = 0;
            }
        }
        if (actionMenuPresenter.f1455ILl && (z || i7 + i6 > i4)) {
            i4--;
        }
        int i9 = i4 - i6;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.llliI;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.iIlLiL) {
            int i10 = actionMenuPresenter.I11L;
            iM2281ILl = i5 / i10;
            i = i10 + ((i5 % i10) / iM2281ILl);
        } else {
            i = 0;
            iM2281ILl = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            C0116il c0116il2 = visibleItems.get(i11);
            if (c0116il2.Lil()) {
                View viewMo1061iILLL1 = actionMenuPresenter.mo1061iILLL1(c0116il2, view, viewGroup);
                if (actionMenuPresenter.iIlLiL) {
                    iM2281ILl -= ActionMenuView.m2281ILl(viewMo1061iILLL1, i, iM2281ILl, iMakeMeasureSpec, i3);
                } else {
                    viewMo1061iILLL1.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo1061iILLL1.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                int groupId = c0116il2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0116il2.I11li1(true);
                i2 = size;
            } else if (c0116il2.m1089ILl()) {
                int groupId2 = c0116il2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i9 > 0 || z2) && i5 > 0 && (!actionMenuPresenter.iIlLiL || iM2281ILl > 0);
                boolean z4 = z3;
                i2 = size;
                if (z3) {
                    View viewMo1061iILLL12 = actionMenuPresenter.mo1061iILLL1(c0116il2, null, viewGroup);
                    if (actionMenuPresenter.iIlLiL) {
                        int iM2281ILl2 = ActionMenuView.m2281ILl(viewMo1061iILLL12, i, iM2281ILl, iMakeMeasureSpec, 0);
                        iM2281ILl -= iM2281ILl2;
                        if (iM2281ILl2 == 0) {
                            z4 = false;
                        }
                    } else {
                        viewMo1061iILLL12.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = viewMo1061iILLL12.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z3 = z5 & (!actionMenuPresenter.iIlLiL ? i5 + i12 <= 0 : i5 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i13 = 0; i13 < i11; i13++) {
                        C0116il c0116il3 = visibleItems.get(i13);
                        if (c0116il3.getGroupId() == groupId2) {
                            if (c0116il3.m1091Ll1()) {
                                i9++;
                            }
                            c0116il3.I11li1(false);
                        }
                    }
                }
                if (z3) {
                    i9--;
                }
                c0116il2.I11li1(z3);
            } else {
                i2 = size;
                c0116il2.I11li1(false);
                i11++;
                view = null;
                actionMenuPresenter = this;
                size = i2;
                i3 = 0;
            }
            i11++;
            view = null;
            actionMenuPresenter = this;
            size = i2;
            i3 = 0;
        }
        return true;
    }

    public Drawable iIi1() {
        IL il = this.ILL;
        if (il != null) {
            return il.getDrawable();
        }
        if (this.f1459lIiI) {
            return this.f1457Ll1;
        }
        return null;
    }

    public boolean iIlLiL() {
        Object obj;
        I1I i1i = this.f1458LlLLL;
        if (i1i != null && (obj = this.f539L11I) != null) {
            ((View) obj).removeCallbacks(i1i);
            this.f1458LlLLL = null;
            return true;
        }
        lLi1LL lli1ll = this.f1464l;
        if (lli1ll == null) {
            return false;
        }
        lli1ll.ILil();
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil
    /* renamed from: iI丨LLL1 */
    public View mo1061iILLL1(C0116il c0116il, View view, ViewGroup viewGroup) {
        View actionView = c0116il.getActionView();
        if (actionView == null || c0116il.m1100il()) {
            actionView = super.mo1061iILLL1(c0116il, view, viewGroup);
        }
        actionView.setVisibility(c0116il.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil, ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void initForMenu(Context context, IiL iiL) {
        super.initForMenu(context, iiL);
        Resources resources = context.getResources();
        ILil.ILil.p016llL1ii.IL1Iii iL1IiiILil = ILil.ILil.p016llL1ii.IL1Iii.ILil(context);
        if (!this.Lil) {
            this.f1455ILl = iL1IiiILil.m1045IiL();
        }
        if (!this.I11li1) {
            this.LlLI1 = iL1IiiILil.I1I();
        }
        if (!this.iIi1) {
            this.f1461lIlii = iL1IiiILil.m1044IL();
        }
        int measuredWidth = this.LlLI1;
        if (this.f1455ILl) {
            if (this.ILL == null) {
                IL il = new IL(this.f2987ILil);
                this.ILL = il;
                if (this.f1459lIiI) {
                    il.setImageDrawable(this.f1457Ll1);
                    this.f1457Ll1 = null;
                    this.f1459lIiI = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.ILL.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.ILL.getMeasuredWidth();
        } else {
            this.ILL = null;
        }
        this.f1462llL1ii = measuredWidth;
        this.I11L = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m2275lIII(boolean z) {
        this.f1455ILl = z;
        this.Lil = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final View m2276lIlii(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f539L11I;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof Lil.IL1Iii) && ((Lil.IL1Iii) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public void llliI(Configuration configuration) {
        if (!this.iIi1) {
            this.f1461lIlii = ILil.ILil.p016llL1ii.IL1Iii.ILil(this.f2986I1I).m1044IL();
        }
        IiL iiL = this.f537IL;
        if (iiL != null) {
            iiL.onItemsChanged(true);
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m2277llL1ii() {
        return iIlLiL() | I11li1();
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil, ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onCloseMenu(IiL iiL, boolean z) {
        m2277llL1ii();
        super.onCloseMenu(iiL, z);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i = ((SavedState) parcelable).f3933ILil) > 0 && (menuItemFindItem = this.f537IL.findItem(i)) != null) {
            onSubMenuSelected((iIi1) menuItemFindItem.getSubMenu());
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f3933ILil = this.f1456L111;
        return savedState;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil, ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean onSubMenuSelected(iIi1 iii1) {
        boolean z = false;
        if (!iii1.hasVisibleItems()) {
            return false;
        }
        iIi1 iii12 = iii1;
        while (iii12.getParentMenu() != this.f537IL) {
            iii12 = (iIi1) iii12.getParentMenu();
        }
        View viewM2276lIlii = m2276lIlii(iii12.getItem());
        if (viewM2276lIlii == null) {
            return false;
        }
        this.f1456L111 = iii1.getItem().getItemId();
        int size = iii1.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = iii1.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        IL1Iii iL1Iii = new IL1Iii(this.f2986I1I, iii1, viewM2276lIlii);
        this.f14651 = iL1Iii;
        iL1Iii.m1082iILLL1(z);
        this.f14651.ILL();
        super.onSubMenuSelected(iii1);
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil, ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void updateMenuView(boolean z) {
        super.updateMenuView(z);
        ((View) this.f539L11I).requestLayout();
        IiL iiL = this.f537IL;
        boolean z2 = false;
        if (iiL != null) {
            ArrayList<C0116il> actionItems = iiL.getActionItems();
            int size = actionItems.size();
            for (int i = 0; i < size; i++) {
                ILil.p020IiL.p021ILl.ILil ILil2 = actionItems.get(i).ILil();
                if (ILil2 != null) {
                    ILil2.m1227L11I(this);
                }
            }
        }
        IiL iiL2 = this.f537IL;
        ArrayList<C0116il> nonActionItems = iiL2 != null ? iiL2.getNonActionItems() : null;
        if (this.f1455ILl && nonActionItems != null) {
            int size2 = nonActionItems.size();
            if (size2 == 1) {
                z2 = !nonActionItems.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.ILL == null) {
                this.ILL = new IL(this.f2987ILil);
            }
            ViewGroup viewGroup = (ViewGroup) this.ILL.getParent();
            if (viewGroup != this.f539L11I) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.ILL);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f539L11I;
                actionMenuView.addView(this.ILL, actionMenuView.m2283IiL());
            }
        } else {
            IL il = this.ILL;
            if (il != null) {
                Object parent = il.getParent();
                Object obj = this.f539L11I;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.ILL);
                }
            }
        }
        ((ActionMenuView) this.f539L11I).setOverflowReserved(this.f1455ILl);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.ILil
    /* renamed from: 丨il */
    public boolean mo1063il(int i, C0116il c0116il) {
        return c0116il.m1091Ll1();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean m2278lL() {
        return this.f1458LlLLL != null || I11L();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m2279l(boolean z) {
        this.f1463lL = z;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m22801(ActionMenuView actionMenuView) {
        this.f539L11I = actionMenuView;
        actionMenuView.initialize(this.f537IL);
    }
}
