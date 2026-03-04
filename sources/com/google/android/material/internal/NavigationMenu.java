package com.google.android.material.internal;

import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import android.content.Context;
import android.view.SubMenu;

/* loaded from: classes.dex */
public class NavigationMenu extends IiL {
    public NavigationMenu(Context context) {
        super(context);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0116il c0116il = (C0116il) addInternal(i, i2, i3, charSequence);
        NavigationSubMenu navigationSubMenu = new NavigationSubMenu(getContext(), this, c0116il);
        c0116il.llliI(navigationSubMenu);
        return navigationSubMenu;
    }
}
