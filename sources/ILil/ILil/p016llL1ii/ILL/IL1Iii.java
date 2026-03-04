package ILil.ILil.p016llL1ii.ILL;

import ILil.p020IiL.p022IiL.IL1Iii.ILil;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: ActionMenuItem.java */
/* loaded from: classes.dex */
public class IL1Iii implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f2974I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final int f2975IL1Iii;
    public Drawable ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f2976ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public CharSequence f524ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public CharSequence f2977Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public CharSequence f525IL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Context f527Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public char f528L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public char f529iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public CharSequence f530lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Intent f533lLi1LL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f526IiL = 4096;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f534il = 4096;
    public ColorStateList Lil = null;
    public PorterDuff.Mode LlLI1 = null;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f532llL1ii = false;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f531lIlii = false;
    public int iIi1 = 16;

    public IL1Iii(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f527Ll1 = context;
        this.f2975IL1Iii = i2;
        this.f2976ILil = i;
        this.f2974I1I = i4;
        this.f525IL = charSequence;
    }

    public final void I1I() {
        Drawable drawable = this.ILL;
        if (drawable != null) {
            if (this.f532llL1ii || this.f531lIlii) {
                Drawable drawableM1453lIlii = ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1453lIlii(drawable);
                this.ILL = drawableM1453lIlii;
                Drawable drawableMutate = drawableM1453lIlii.mutate();
                this.ILL = drawableMutate;
                if (this.f532llL1ii) {
                    ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawableMutate, this.Lil);
                }
                if (this.f531lIlii) {
                    ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(this.ILL, this.LlLI1);
                }
            }
        }
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil
    public ILil IL1Iii(ILil.p020IiL.p021ILl.ILil iLil) {
        throw new UnsupportedOperationException();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil
    public ILil.p020IiL.p021ILl.ILil ILil() {
        return null;
    }

    public ILil Ilil(View view) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILil m1051IL(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f534il;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f528L11I;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f530lIiI;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2976ILil;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.ILL;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.Lil;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.LlLI1;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f533lLi1LL;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f2975IL1Iii;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f526IiL;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f529iILLL1;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2974I1I;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f525IL;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2977Ilil;
        return charSequence != null ? charSequence : this.f525IL;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f524ILl;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.iIi1 & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.iIi1 & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.iIi1 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.iIi1 & 8) == 0;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil m1052lLi1LL(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(int i) {
        m1051IL(i);
        throw null;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f528L11I = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.iIi1 = (z ? 1 : 0) | (this.iIi1 & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.iIi1 = (z ? 2 : 0) | (this.iIi1 & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.iIi1 = (z ? 16 : 0) | (this.iIi1 & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.ILL = drawable;
        I1I();
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.Lil = colorStateList;
        this.f532llL1ii = true;
        I1I();
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.LlLI1 = mode;
        this.f531lIlii = true;
        I1I();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f533lLi1LL = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f529iILLL1 = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f529iILLL1 = c;
        this.f528L11I = Character.toLowerCase(c2);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShowAsActionFlags(int i) {
        m1052lLi1LL(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f525IL = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2977Ilil = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.iIi1 = (this.iIi1 & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        Ilil(view);
        throw null;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f528L11I = Character.toLowerCase(c);
        this.f534il = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ILil setContentDescription(CharSequence charSequence) {
        this.f530lIiI = charSequence;
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f529iILLL1 = c;
        this.f526IiL = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f525IL = this.f527Ll1.getResources().getString(i);
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public ILil setTooltipText(CharSequence charSequence) {
        this.f524ILl = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.ILL = ILil.p020IiL.p027lLi1LL.IL1Iii.m1518IL(this.f527Ll1, i);
        I1I();
        return this;
    }

    @Override // ILil.p020IiL.p022IiL.IL1Iii.ILil, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f529iILLL1 = c;
        this.f526IiL = KeyEvent.normalizeMetaState(i);
        this.f528L11I = Character.toLowerCase(c2);
        this.f534il = KeyEvent.normalizeMetaState(i2);
        return this;
    }
}
