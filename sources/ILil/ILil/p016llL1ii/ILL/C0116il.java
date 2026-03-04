package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.L11I;
import ILil.ILil.p016llL1ii.ILL.Lil;
import ILil.p020IiL.p021ILl.ILil;
import ILil.p020IiL.p022IiL.IL1Iii.ILil;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.flexbox.BuildConfig;

/* compiled from: MenuItemImpl.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0116il implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f3022I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final int f3023IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f3024ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public IiL f590ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public CharSequence f3025Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f591IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public char f592IiL;
    public MenuItem.OnActionExpandListener LL1IL;
    public iIi1 Lil;
    public Runnable LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Drawable f594Ll1;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public View f596LlLLL;
    public CharSequence iIi1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Intent f597iILLL1;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public ILil.p020IiL.p021ILl.ILil f599lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public CharSequence f600lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public MenuItem.OnMenuItemClickListener f601llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public CharSequence f602lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public char f603il;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public ContextMenu.ContextMenuInfo f606LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int f6071;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f595L11I = 4096;
    public int ILL = 4096;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f598lIiI = 0;
    public ColorStateList iIlLiL = null;
    public PorterDuff.Mode I11li1 = null;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f604lL = false;
    public boolean I11L = false;
    public boolean llliI = false;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int f605l = 16;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f593L111 = false;

    /* compiled from: MenuItemImpl.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.丨il$IL1Iii */
    public class IL1Iii implements ILil.InterfaceC0044ILil {
        public IL1Iii() {
        }

        @Override // ILil.p020IiL.p021ILl.ILil.InterfaceC0044ILil
        public void onActionProviderVisibilityChanged(boolean z) {
            C0116il c0116il = C0116il.this;
            c0116il.f590ILl.onItemVisibleChanged(c0116il);
        }
    }

    public C0116il(IiL iiL, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f6071 = 0;
        this.f590ILl = iiL;
        this.f3023IL1Iii = i2;
        this.f3024ILil = i;
        this.f3022I1I = i3;
        this.f591IL = i4;
        this.f3025Ilil = charSequence;
        this.f6071 = i5;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1088IL(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    public ILil.p020IiL.p022IiL.IL1Iii.ILil I11L(int i) {
        setShowAsAction(i);
        return this;
    }

    public void I11li1(boolean z) {
        if (z) {
            this.f605l |= 32;
        } else {
            this.f605l &= -33;
        }
    }

    public void I1I() {
        this.f590ILl.onItemActionRequestChanged(this);
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil
    public ILil.p020IiL.p022IiL.IL1Iii.ILil IL1Iii(ILil.p020IiL.p021ILl.ILil iLil) {
        ILil.p020IiL.p021ILl.ILil iLil2 = this.f599lIII;
        if (iLil2 != null) {
            iLil2.m1226IiL();
        }
        this.f596LlLLL = null;
        this.f599lIII = iLil;
        this.f590ILl.onItemsChanged(true);
        ILil.p020IiL.p021ILl.ILil iLil3 = this.f599lIII;
        if (iLil3 != null) {
            iLil3.mo1057il(new IL1Iii());
        }
        return this;
    }

    public boolean ILL() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f601llL1ii;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        IiL iiL = this.f590ILl;
        if (iiL.dispatchMenuItemSelected(iiL, this)) {
            return true;
        }
        Runnable runnable = this.LlLI1;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f597iILLL1 != null) {
            try {
                this.f590ILl.getContext().startActivity(this.f597iILLL1);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        ILil.p020IiL.p021ILl.ILil iLil = this.f599lIII;
        return iLil != null && iLil.Ilil();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil
    public ILil.p020IiL.p021ILl.ILil ILil() {
        return this.f599lIII;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m1089ILl() {
        return (this.f6071 & 1) == 1;
    }

    public final Drawable Ilil(Drawable drawable) {
        if (drawable != null && this.llliI && (this.f604lL || this.I11L)) {
            drawable = ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1453lIlii(drawable).mutate();
            if (this.f604lL) {
                ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawable, this.iIlLiL);
            }
            if (this.I11L) {
                ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(drawable, this.I11li1);
            }
            this.llliI = false;
        }
        return drawable;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public String m1090IiL() {
        char cM1094iILLL1 = m1094iILLL1();
        if (cM1094iILLL1 == 0) {
            return BuildConfig.FLAVOR;
        }
        Resources resources = this.f590ILl.getContext().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f590ILl.getContext()).hasPermanentMenuKey()) {
            sb.append(resources.getString(L11I.abc_prepend_shortcut_label));
        }
        int i = this.f590ILl.isQwertyMode() ? this.ILL : this.f595L11I;
        m1088IL(sb, i, 65536, resources.getString(L11I.abc_menu_meta_shortcut_label));
        m1088IL(sb, i, 4096, resources.getString(L11I.abc_menu_ctrl_shortcut_label));
        m1088IL(sb, i, 2, resources.getString(L11I.abc_menu_alt_shortcut_label));
        m1088IL(sb, i, 1, resources.getString(L11I.abc_menu_shift_shortcut_label));
        m1088IL(sb, i, 4, resources.getString(L11I.abc_menu_sym_shortcut_label));
        m1088IL(sb, i, 8, resources.getString(L11I.abc_menu_function_shortcut_label));
        if (cM1094iILLL1 == '\b') {
            sb.append(resources.getString(L11I.abc_menu_delete_shortcut_label));
        } else if (cM1094iILLL1 == '\n') {
            sb.append(resources.getString(L11I.abc_menu_enter_shortcut_label));
        } else if (cM1094iILLL1 != ' ') {
            sb.append(cM1094iILLL1);
        } else {
            sb.append(resources.getString(L11I.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    public boolean Lil() {
        return (this.f6071 & 2) == 2;
    }

    public ILil.p020IiL.p022IiL.IL1Iii.ILil LlLI1(int i) {
        Context context = this.f590ILl.getContext();
        m1098llL1ii(LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m1091Ll1() {
        return (this.f605l & 32) == 32;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public CharSequence m1092L11I(Lil.IL1Iii iL1Iii) {
        return (iL1Iii == null || !iL1Iii.prefersCondensedTitle()) ? getTitle() : getTitleCondensed();
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m1093LlLLL() {
        return this.f590ILl.isShortcutsVisible() && m1094iILLL1() != 0;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f6071 & 8) == 0) {
            return false;
        }
        if (this.f596LlLLL == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.LL1IL;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f590ILl.collapseItemActionView(this);
        }
        return false;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean expandActionView() {
        if (!m1100il()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.LL1IL;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f590ILl.expandItemActionView(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public View getActionView() {
        View view = this.f596LlLLL;
        if (view != null) {
            return view;
        }
        ILil.p020IiL.p021ILl.ILil iLil = this.f599lIII;
        if (iLil == null) {
            return null;
        }
        View viewMo1055IL = iLil.mo1055IL(this);
        this.f596LlLLL = viewMo1055IL;
        return viewMo1055IL;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.ILL;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f603il;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f600lIlii;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f3024ILil;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f594Ll1;
        if (drawable != null) {
            return Ilil(drawable);
        }
        if (this.f598lIiI == 0) {
            return null;
        }
        Drawable drawableM874IL = ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(this.f590ILl.getContext(), this.f598lIiI);
        this.f598lIiI = 0;
        this.f594Ll1 = drawableM874IL;
        return Ilil(drawableM874IL);
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.iIlLiL;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.I11li1;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f597iILLL1;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f3023IL1Iii;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f606LLlI1;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f595L11I;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f592IiL;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f3022I1I;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.Lil;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f3025Ilil;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f602lLi1LL;
        if (charSequence == null) {
            charSequence = this.f3025Ilil;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.iIi1;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.Lil != null;
    }

    public void iIi1(boolean z) {
        int i = this.f605l;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.f605l = i2;
        if (i != i2) {
            this.f590ILl.onItemsChanged(false);
        }
    }

    public void iIlLiL(boolean z) {
        this.f605l = (z ? 4 : 0) | (this.f605l & (-5));
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public char m1094iILLL1() {
        return this.f590ILl.isQwertyMode() ? this.f603il : this.f592IiL;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f593L111;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f605l & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f605l & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f605l & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ILil.p020IiL.p021ILl.ILil iLil = this.f599lIII;
        return (iLil == null || !iLil.mo1056iILLL1()) ? (this.f605l & 8) == 0 : (this.f605l & 8) == 0 && this.f599lIII.ILil();
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1095lIiI() {
        return (this.f605l & 4) != 0;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean m1096lIII() {
        return (this.f6071 & 4) == 4;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m1097lIlii(boolean z) {
        this.f593L111 = z;
        this.f590ILl.onItemsChanged(false);
    }

    public void llliI(iIi1 iii1) {
        this.Lil = iii1;
        iii1.setHeaderTitle(getTitle());
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ILil.p020IiL.p022IiL.IL1Iii.ILil m1098llL1ii(View view) {
        int i;
        this.f596LlLLL = view;
        this.f599lIII = null;
        if (view != null && view.getId() == -1 && (i = this.f3023IL1Iii) > 0) {
            view.setId(i);
        }
        this.f590ILl.onItemActionRequestChanged(this);
        return this;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1099lLi1LL() {
        return this.f591IL;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(int i) {
        LlLI1(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f603il == c) {
            return this;
        }
        this.f603il = Character.toLowerCase(c);
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f605l;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f605l = i2;
        if (i != i2) {
            this.f590ILl.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f605l & 4) != 0) {
            this.f590ILl.setExclusiveItemChecked(this);
        } else {
            iIi1(z);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f605l |= 16;
        } else {
            this.f605l &= -17;
        }
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f598lIiI = 0;
        this.f594Ll1 = drawable;
        this.llliI = true;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.iIlLiL = colorStateList;
        this.f604lL = true;
        this.llliI = true;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.I11li1 = mode;
        this.I11L = true;
        this.llliI = true;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f597iILLL1 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f592IiL == c) {
            return this;
        }
        this.f592IiL = c;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.LL1IL = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f601llL1ii = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f592IiL = c;
        this.f603il = Character.toLowerCase(c2);
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f6071 = i;
        this.f590ILl.onItemActionRequestChanged(this);
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShowAsActionFlags(int i) {
        I11L(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3025Ilil = charSequence;
        this.f590ILl.onItemsChanged(false);
        iIi1 iii1 = this.Lil;
        if (iii1 != null) {
            iii1.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f602lLi1LL = charSequence;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m1102l(z)) {
            this.f590ILl.onItemVisibleChanged(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f3025Ilil;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m1100il() {
        ILil.p020IiL.p021ILl.ILil iLil;
        if ((this.f6071 & 8) == 0) {
            return false;
        }
        if (this.f596LlLLL == null && (iLil = this.f599lIII) != null) {
            this.f596LlLLL = iLil.mo1055IL(this);
        }
        return this.f596LlLLL != null;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m1101lL(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f606LLlI1 = contextMenuInfo;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m1102l(boolean z) {
        int i = this.f605l;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f605l = i2;
        return i != i2;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m11031() {
        return this.f590ILl.getOptionalIconsVisible();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        m1098llL1ii(view);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ILil.p020IiL.p022IiL.IL1Iii.ILil setContentDescription(CharSequence charSequence) {
        this.f600lIlii = charSequence;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ILil.p020IiL.p022IiL.IL1Iii.ILil setTooltipText(CharSequence charSequence) {
        this.iIi1 = charSequence;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f603il == c && this.ILL == i) {
            return this;
        }
        this.f603il = Character.toLowerCase(c);
        this.ILL = KeyEvent.normalizeMetaState(i);
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f592IiL == c && this.f595L11I == i) {
            return this;
        }
        this.f592IiL = c;
        this.f595L11I = KeyEvent.normalizeMetaState(i);
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f592IiL = c;
        this.f595L11I = KeyEvent.normalizeMetaState(i);
        this.f603il = Character.toLowerCase(c2);
        this.ILL = KeyEvent.normalizeMetaState(i2);
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f594Ll1 = null;
        this.f598lIiI = i;
        this.llliI = true;
        this.f590ILl.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        setTitle(this.f590ILl.getContext().getString(i));
        return this;
    }
}
