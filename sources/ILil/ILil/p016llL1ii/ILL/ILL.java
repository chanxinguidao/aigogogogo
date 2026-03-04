package ILil.ILil.p016llL1ii.ILL;

import ILil.p020IiL.p021ILl.ILil;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: MenuItemWrapperICS.java */
/* loaded from: classes.dex */
public class ILL extends ILil.ILil.p016llL1ii.ILL.I1I implements MenuItem {

    /* renamed from: Ilil, reason: collision with root package name */
    public Method f2978Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final ILil.p020IiL.p022IiL.IL1Iii.ILil f535IL;

    /* compiled from: MenuItemWrapperICS.java */
    public static class I1I extends FrameLayout implements ILil.ILil.p016llL1ii.I1I {

        /* renamed from: ILil, reason: collision with root package name */
        public final CollapsibleActionView f2979ILil;

        /* JADX WARN: Multi-variable type inference failed */
        public I1I(View view) {
            super(view.getContext());
            this.f2979ILil = (CollapsibleActionView) view;
            addView(view);
        }

        @Override // ILil.ILil.p016llL1ii.I1I
        public void I1I() {
            this.f2979ILil.onActionViewCollapsed();
        }

        public View IL1Iii() {
            return (View) this.f2979ILil;
        }

        @Override // ILil.ILil.p016llL1ii.I1I
        public void ILil() {
            this.f2979ILil.onActionViewExpanded();
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    public class IL1Iii extends ILil.p020IiL.p021ILl.ILil {

        /* renamed from: I1I, reason: collision with root package name */
        public final ActionProvider f2980I1I;

        public IL1Iii(Context context, ActionProvider actionProvider) {
            super(context);
            this.f2980I1I = actionProvider;
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        public View I1I() {
            return this.f2980I1I.onCreateActionView();
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        public boolean IL1Iii() {
            return this.f2980I1I.hasSubMenu();
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        public boolean Ilil() {
            return this.f2980I1I.onPerformDefaultAction();
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void mo1054lLi1LL(SubMenu subMenu) {
            this.f2980I1I.onPrepareSubMenu(ILL.this.m1048IL(subMenu));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    public class ILil extends IL1Iii implements ActionProvider.VisibilityListener {

        /* renamed from: Ilil, reason: collision with root package name */
        public ILil.InterfaceC0044ILil f2981Ilil;

        public ILil(ILL ill, Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        public boolean ILil() {
            return this.f2980I1I.isVisible();
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        /* renamed from: I丨L, reason: contains not printable characters */
        public View mo1055IL(MenuItem menuItem) {
            return this.f2980I1I.onCreateActionView(menuItem);
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean mo1056iILLL1() {
            return this.f2980I1I.overridesItemVisibility();
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            ILil.InterfaceC0044ILil interfaceC0044ILil = this.f2981Ilil;
            if (interfaceC0044ILil != null) {
                interfaceC0044ILil.onActionProviderVisibilityChanged(z);
            }
        }

        @Override // ILil.p020IiL.p021ILl.ILil
        /* renamed from: 丨il, reason: contains not printable characters */
        public void mo1057il(ILil.InterfaceC0044ILil interfaceC0044ILil) {
            this.f2981Ilil = interfaceC0044ILil;
            this.f2980I1I.setVisibilityListener(interfaceC0044ILil != null ? this : null);
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.ILL$I丨L, reason: invalid class name */
    public class IL implements MenuItem.OnActionExpandListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final MenuItem.OnActionExpandListener f2982IL1Iii;

        public IL(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f2982IL1Iii = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f2982IL1Iii.onMenuItemActionCollapse(ILL.this.I1I(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f2982IL1Iii.onMenuItemActionExpand(ILL.this.I1I(menuItem));
        }
    }

    /* compiled from: MenuItemWrapperICS.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.ILL$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements MenuItem.OnMenuItemClickListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final MenuItem.OnMenuItemClickListener f2984IL1Iii;

        public lLi1LL(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f2984IL1Iii = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f2984IL1Iii.onMenuItemClick(ILL.this.I1I(menuItem));
        }
    }

    public ILL(Context context, ILil.p020IiL.p022IiL.IL1Iii.ILil iLil) {
        super(context);
        if (iLil == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f535IL = iLil;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1053IiL(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.f2978Ilil == null) {
                this.f2978Ilil = this.f535IL.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f2978Ilil.invoke(this.f535IL, Boolean.valueOf(z));
        } catch (Exception e) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        }
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f535IL.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f535IL.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        ILil.p020IiL.p021ILl.ILil ILil2 = this.f535IL.ILil();
        if (ILil2 instanceof IL1Iii) {
            return ((IL1Iii) ILil2).f2980I1I;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f535IL.getActionView();
        return actionView instanceof I1I ? ((I1I) actionView).IL1Iii() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f535IL.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f535IL.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f535IL.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f535IL.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f535IL.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f535IL.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f535IL.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f535IL.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f535IL.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f535IL.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f535IL.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f535IL.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f535IL.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m1048IL(this.f535IL.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f535IL.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f535IL.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f535IL.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f535IL.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f535IL.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f535IL.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f535IL.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f535IL.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f535IL.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        ILil.p020IiL.p021ILl.ILil iLil = Build.VERSION.SDK_INT >= 16 ? new ILil(this, this.f2972IL1Iii, actionProvider) : new IL1Iii(this.f2972IL1Iii, actionProvider);
        ILil.p020IiL.p022IiL.IL1Iii.ILil iLil2 = this.f535IL;
        if (actionProvider == null) {
            iLil = null;
        }
        iLil2.IL1Iii(iLil);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new I1I(view);
        }
        this.f535IL.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f535IL.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f535IL.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f535IL.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f535IL.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f535IL.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f535IL.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f535IL.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f535IL.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f535IL.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f535IL.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f535IL.setOnActionExpandListener(onActionExpandListener != null ? new IL(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f535IL.setOnMenuItemClickListener(onMenuItemClickListener != null ? new lLi1LL(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f535IL.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.f535IL.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.f535IL.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f535IL.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f535IL.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f535IL.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.f535IL.setVisible(z);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f535IL.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f535IL.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f535IL.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f535IL.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f535IL.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.f535IL.setActionView(i);
        View actionView = this.f535IL.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f535IL.setActionView(new I1I(actionView));
        }
        return this;
    }
}
