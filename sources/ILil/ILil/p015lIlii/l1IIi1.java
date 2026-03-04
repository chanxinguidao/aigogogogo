package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.ILil.L11I;
import ILil.ILil.iILLL1;
import ILil.ILil.lLi1LL;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.p020IiL.p021ILl.C1;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.llliI;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.badge.BadgeDrawable;

/* compiled from: ToolbarWidgetWrapper.java */
/* renamed from: ILil.ILil.lI丨lii.l1IIi1丨, reason: invalid class name */
/* loaded from: classes.dex */
public class l1IIi1 implements LlLI1 {

    /* renamed from: I1I, reason: collision with root package name */
    public View f2903I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Toolbar f2904IL1Iii;
    public CharSequence ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2905ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ActionMenuPresenter f466ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public Drawable f2906Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public View f467IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f468IiL;
    public int Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Window.Callback f469Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public CharSequence f470L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable f471iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f472lIiI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public Drawable f473llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Drawable f474lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public CharSequence f475il;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* renamed from: ILil.ILil.lI丨lii.l1IIi1丨$IL1Iii */
    public class IL1Iii implements View.OnClickListener {

        /* renamed from: ILil, reason: collision with root package name */
        public final ILil.ILil.p016llL1ii.ILL.IL1Iii f2908ILil;

        public IL1Iii() {
            this.f2908ILil = new ILil.ILil.p016llL1ii.ILL.IL1Iii(l1IIi1.this.f2904IL1Iii.getContext(), 0, R.id.home, 0, 0, l1IIi1.this.f470L11I);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l1IIi1 l1iii1 = l1IIi1.this;
            Window.Callback callback = l1iii1.f469Ll1;
            if (callback == null || !l1iii1.f472lIiI) {
                return;
            }
            callback.onMenuItemSelected(0, this.f2908ILil);
        }
    }

    /* compiled from: ToolbarWidgetWrapper.java */
    /* renamed from: ILil.ILil.lI丨lii.l1IIi1丨$ILil */
    public class ILil extends C1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f2910IL1Iii = false;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2911ILil;

        public ILil(int i) {
            this.f2911ILil = i;
        }

        @Override // ILil.p020IiL.p021ILl.C1, ILil.p020IiL.p021ILl.l
        public void I1I(View view) {
            l1IIi1.this.f2904IL1Iii.setVisibility(0);
        }

        @Override // ILil.p020IiL.p021ILl.C1, ILil.p020IiL.p021ILl.l
        public void IL1Iii(View view) {
            this.f2910IL1Iii = true;
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            if (this.f2910IL1Iii) {
                return;
            }
            l1IIi1.this.f2904IL1Iii.setVisibility(this.f2911ILil);
        }
    }

    public l1IIi1(Toolbar toolbar, boolean z) {
        this(toolbar, z, L11I.abc_action_bar_up_description, lLi1LL.abc_ic_ab_back_material);
    }

    public void I11L(View view) {
        View view2 = this.f467IL;
        if (view2 != null && (this.f2905ILil & 16) != 0) {
            this.f2904IL1Iii.removeView(view2);
        }
        this.f467IL = view;
        if (view == null || (this.f2905ILil & 16) == 0) {
            return;
        }
        this.f2904IL1Iii.addView(view);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void I11li1(boolean z) {
        this.f2904IL1Iii.setCollapsible(z);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void I1I() {
        this.f472lIiI = true;
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void IL1Iii(Menu menu, InterfaceC0115ILl.IL1Iii iL1Iii) {
        if (this.f466ILl == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f2904IL1Iii.getContext());
            this.f466ILl = actionMenuPresenter;
            actionMenuPresenter.m1060L11I(iILLL1.action_menu_presenter);
        }
        this.f466ILl.setCallback(iL1Iii);
        this.f2904IL1Iii.setMenu((IiL) menu, this.f466ILl);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void ILL(int i) {
        View view;
        int i2 = this.f2905ILil ^ i;
        this.f2905ILil = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m985();
                }
                llI();
            }
            if ((i2 & 3) != 0) {
                m981l1IIi1();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f2904IL1Iii.setTitle(this.f470L11I);
                    this.f2904IL1Iii.setSubtitle(this.f475il);
                } else {
                    this.f2904IL1Iii.setTitle((CharSequence) null);
                    this.f2904IL1Iii.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f467IL) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f2904IL1Iii.addView(view);
            } else {
                this.f2904IL1Iii.removeView(view);
            }
        }
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public boolean ILil() {
        return this.f2904IL1Iii.isOverflowMenuShowing();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: IL丨丨l */
    public llliI mo933ILl(int i, long j) {
        llliI llliiI1I = iIlLiL.I1I(this.f2904IL1Iii);
        llliiI1I.IL1Iii(i == 0 ? 1.0f : 0.0f);
        llliiI1I.m1355IL(j);
        llliiI1I.m1359lLi1LL(new ILil(i));
        return llliiI1I;
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public boolean Ilil() {
        return this.f2904IL1Iii.isOverflowMenuShowPending();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: I丨L */
    public boolean mo934IL() {
        return this.f2904IL1Iii.canShowOverflowMenu();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: I丨iL */
    public void mo935IiL() {
        this.f2904IL1Iii.dismissPopupMenus();
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m979L111(CharSequence charSequence) {
        this.f468IiL = true;
        m986LLlI1(charSequence);
    }

    public void LL1IL(CharSequence charSequence) {
        this.f475il = charSequence;
        if ((this.f2905ILil & 8) != 0) {
            this.f2904IL1Iii.setSubtitle(charSequence);
        }
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public ViewGroup Lil() {
        return this.f2904IL1Iii;
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void LlLI1(boolean z) {
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: Ll丨1 */
    public void mo936Ll1(int i) {
        m984l(i != 0 ? ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(mo941llL1ii(), i) : null);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: L丨1丨1丨I */
    public void mo937L11I(C1 c1) {
        View view = this.f2903I1I;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f2904IL1Iii;
            if (parent == toolbar) {
                toolbar.removeView(this.f2903I1I);
            }
        }
        this.f2903I1I = c1;
        if (c1 == null || this.Lil != 2) {
            return;
        }
        this.f2904IL1Iii.addView(c1, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f2903I1I.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.f3853IL1Iii = BadgeDrawable.BOTTOM_START;
        c1.setAllowCollapse(true);
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m980LlLLL(CharSequence charSequence) {
        this.ILL = charSequence;
        m985();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void collapseActionView() {
        this.f2904IL1Iii.collapseActionView();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public CharSequence getTitle() {
        return this.f2904IL1Iii.getTitle();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void iIi1() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void iIlLiL() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: iI丨LLL1 */
    public boolean mo938iILLL1() {
        return this.f2904IL1Iii.showOverflowMenu();
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m981l1IIi1() {
        Drawable drawable;
        int i = this.f2905ILil;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f474lLi1LL) == null) {
            drawable = this.f2906Ilil;
        }
        this.f2904IL1Iii.setLogo(drawable);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: lIi丨I */
    public int mo939lIiI() {
        return this.Lil;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m982lIII(Drawable drawable) {
        this.f471iILLL1 = drawable;
        llI();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: lI丨lii */
    public int mo940lIlii() {
        return this.f2905ILil;
    }

    public final void llI() {
        if ((this.f2905ILil & 4) == 0) {
            this.f2904IL1Iii.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f2904IL1Iii;
        Drawable drawable = this.f471iILLL1;
        if (drawable == null) {
            drawable = this.f473llL1ii;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public void llliI(int i) {
        if (i == this.LlLI1) {
            return;
        }
        this.LlLI1 = i;
        if (TextUtils.isEmpty(this.f2904IL1Iii.getNavigationContentDescription())) {
            m9871(this.LlLI1);
        }
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: ll丨L1ii */
    public Context mo941llL1ii() {
        return this.f2904IL1Iii.getContext();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: l丨Li1LL */
    public boolean mo942lLi1LL() {
        return this.f2904IL1Iii.hideOverflowMenu();
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void setIcon(int i) {
        setIcon(i != 0 ? ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(mo941llL1ii(), i) : null);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void setVisibility(int i) {
        this.f2904IL1Iii.setVisibility(i);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void setWindowCallback(Window.Callback callback) {
        this.f469Ll1 = callback;
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f468IiL) {
            return;
        }
        m986LLlI1(charSequence);
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    /* renamed from: 丨il */
    public boolean mo943il() {
        return this.f2904IL1Iii.hasExpandedActionView();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final int m983lL() {
        if (this.f2904IL1Iii.getNavigationIcon() == null) {
            return 11;
        }
        this.f473llL1ii = this.f2904IL1Iii.getNavigationIcon();
        return 15;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m984l(Drawable drawable) {
        this.f474lLi1LL = drawable;
        m981l1IIi1();
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m985() {
        if ((this.f2905ILil & 4) != 0) {
            if (TextUtils.isEmpty(this.ILL)) {
                this.f2904IL1Iii.setNavigationContentDescription(this.LlLI1);
            } else {
                this.f2904IL1Iii.setNavigationContentDescription(this.ILL);
            }
        }
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m986LLlI1(CharSequence charSequence) {
        this.f470L11I = charSequence;
        if ((this.f2905ILil & 8) != 0) {
            this.f2904IL1Iii.setTitle(charSequence);
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m9871(int i) {
        m980LlLLL(i == 0 ? null : mo941llL1ii().getString(i));
    }

    public l1IIi1(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.Lil = 0;
        this.LlLI1 = 0;
        this.f2904IL1Iii = toolbar;
        this.f470L11I = toolbar.getTitle();
        this.f475il = toolbar.getSubtitle();
        this.f468IiL = this.f470L11I != null;
        this.f471iILLL1 = toolbar.getNavigationIcon();
        llI lliI11li1 = llI.I11li1(toolbar.getContext(), null, ILL.ActionBar, ILil.ILil.IL1Iii.actionBarStyle, 0);
        this.f473llL1ii = lliI11li1.m1016iILLL1(ILL.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence charSequenceLlLI1 = lliI11li1.LlLI1(ILL.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceLlLI1)) {
                m979L111(charSequenceLlLI1);
            }
            CharSequence charSequenceLlLI12 = lliI11li1.LlLI1(ILL.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceLlLI12)) {
                LL1IL(charSequenceLlLI12);
            }
            Drawable drawableM1016iILLL1 = lliI11li1.m1016iILLL1(ILL.ActionBar_logo);
            if (drawableM1016iILLL1 != null) {
                m984l(drawableM1016iILLL1);
            }
            Drawable drawableM1016iILLL12 = lliI11li1.m1016iILLL1(ILL.ActionBar_icon);
            if (drawableM1016iILLL12 != null) {
                setIcon(drawableM1016iILLL12);
            }
            if (this.f471iILLL1 == null && (drawable = this.f473llL1ii) != null) {
                m982lIII(drawable);
            }
            ILL(lliI11li1.ILL(ILL.ActionBar_displayOptions, 0));
            int iM1011ILl = lliI11li1.m1011ILl(ILL.ActionBar_customNavigationLayout, 0);
            if (iM1011ILl != 0) {
                I11L(LayoutInflater.from(this.f2904IL1Iii.getContext()).inflate(iM1011ILl, (ViewGroup) this.f2904IL1Iii, false));
                ILL(this.f2905ILil | 16);
            }
            int iM1017lIiI = lliI11li1.m1017lIiI(ILL.ActionBar_height, 0);
            if (iM1017lIiI > 0) {
                ViewGroup.LayoutParams layoutParams = this.f2904IL1Iii.getLayoutParams();
                layoutParams.height = iM1017lIiI;
                this.f2904IL1Iii.setLayoutParams(layoutParams);
            }
            int iIlil = lliI11li1.Ilil(ILL.ActionBar_contentInsetStart, -1);
            int iIlil2 = lliI11li1.Ilil(ILL.ActionBar_contentInsetEnd, -1);
            if (iIlil >= 0 || iIlil2 >= 0) {
                this.f2904IL1Iii.setContentInsetsRelative(Math.max(iIlil, 0), Math.max(iIlil2, 0));
            }
            int iM1011ILl2 = lliI11li1.m1011ILl(ILL.ActionBar_titleTextStyle, 0);
            if (iM1011ILl2 != 0) {
                Toolbar toolbar2 = this.f2904IL1Iii;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iM1011ILl2);
            }
            int iM1011ILl3 = lliI11li1.m1011ILl(ILL.ActionBar_subtitleTextStyle, 0);
            if (iM1011ILl3 != 0) {
                Toolbar toolbar3 = this.f2904IL1Iii;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iM1011ILl3);
            }
            int iM1011ILl4 = lliI11li1.m1011ILl(ILL.ActionBar_popupTheme, 0);
            if (iM1011ILl4 != 0) {
                this.f2904IL1Iii.setPopupTheme(iM1011ILl4);
            }
        } else {
            this.f2905ILil = m983lL();
        }
        lliI11li1.m1022lL();
        llliI(i);
        this.ILL = this.f2904IL1Iii.getNavigationContentDescription();
        this.f2904IL1Iii.setNavigationOnClickListener(new IL1Iii());
    }

    @Override // ILil.ILil.p015lIlii.LlLI1
    public void setIcon(Drawable drawable) {
        this.f2906Ilil = drawable;
        m981l1IIi1();
    }
}
