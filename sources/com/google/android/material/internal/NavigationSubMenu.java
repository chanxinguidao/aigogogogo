package com.google.android.material.internal;

import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.iIi1;
import android.content.Context;

/* loaded from: classes.dex */
public class NavigationSubMenu extends iIi1 {
    public NavigationSubMenu(Context context, NavigationMenu navigationMenu, C0116il c0116il) {
        super(context, navigationMenu, c0116il);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL
    public void onItemsChanged(boolean z) {
        super.onItemsChanged(z);
        ((IiL) getParentMenu()).onItemsChanged(z);
    }
}
