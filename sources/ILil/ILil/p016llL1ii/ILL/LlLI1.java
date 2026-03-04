package ILil.ILil.p016llL1ii.ILL;

import ILil.p020IiL.p022IiL.IL1Iii.IL1Iii;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* compiled from: MenuWrapperICS.java */
/* loaded from: classes.dex */
public class LlLI1 extends I1I implements Menu {

    /* renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f560IL;

    public LlLI1(Context context, IL1Iii iL1Iii) {
        super(context);
        if (iL1Iii == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f560IL = iL1Iii;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return I1I(this.f560IL.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f560IL.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = I1I(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m1048IL(this.f560IL.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        Ilil();
        this.f560IL.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f560IL.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return I1I(this.f560IL.findItem(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return I1I(this.f560IL.getItem(i));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f560IL.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f560IL.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.f560IL.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f560IL.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        m1050lLi1LL(i);
        this.f560IL.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m1049iILLL1(i);
        this.f560IL.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f560IL.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.f560IL.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.f560IL.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f560IL.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f560IL.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return I1I(this.f560IL.add(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return m1048IL(this.f560IL.addSubMenu(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return I1I(this.f560IL.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return m1048IL(this.f560IL.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return I1I(this.f560IL.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return m1048IL(this.f560IL.addSubMenu(i, i2, i3, i4));
    }
}
