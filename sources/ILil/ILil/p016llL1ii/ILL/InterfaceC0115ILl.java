package ILil.ILil.p016llL1ii.ILL;

import android.content.Context;
import android.os.Parcelable;

/* compiled from: MenuPresenter.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0115ILl {

    /* compiled from: MenuPresenter.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.IL丨丨l$IL1Iii */
    public interface IL1Iii {
        boolean IL1Iii(IiL iiL);

        void onCloseMenu(IiL iiL, boolean z);
    }

    boolean collapseItemActionView(IiL iiL, C0116il c0116il);

    boolean expandItemActionView(IiL iiL, C0116il c0116il);

    boolean flagActionItems();

    int getId();

    void initForMenu(Context context, IiL iiL);

    void onCloseMenu(IiL iiL, boolean z);

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();

    boolean onSubMenuSelected(iIi1 iii1);

    void setCallback(IL1Iii iL1Iii);

    void updateMenuView(boolean z);
}
