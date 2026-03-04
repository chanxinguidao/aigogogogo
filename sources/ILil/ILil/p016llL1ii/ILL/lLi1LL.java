package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.IiL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.ILil.p016llL1ii.ILL.Lil;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import java.util.ArrayList;

/* compiled from: ListMenuPresenter.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL implements InterfaceC0115ILl, AdapterView.OnItemClickListener {

    /* renamed from: I1I, reason: collision with root package name */
    public LayoutInflater f3017I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f3018ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public ExpandedMenuView f3019Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public IiL f584IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f585IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public InterfaceC0115ILl.IL1Iii f586L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f587iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f588lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f589il;

    /* compiled from: ListMenuPresenter.java */
    /* renamed from: ILil.ILil.ll丨L1ii.ILL.l丨Li1LL$IL1Iii */
    public class IL1Iii extends BaseAdapter {

        /* renamed from: ILil, reason: collision with root package name */
        public int f3021ILil = -1;

        public IL1Iii() {
            IL1Iii();
        }

        public void IL1Iii() {
            C0116il expandedItem = lLi1LL.this.f584IL.getExpandedItem();
            if (expandedItem != null) {
                ArrayList<C0116il> nonActionItems = lLi1LL.this.f584IL.getNonActionItems();
                int size = nonActionItems.size();
                for (int i = 0; i < size; i++) {
                    if (nonActionItems.get(i) == expandedItem) {
                        this.f3021ILil = i;
                        return;
                    }
                }
            }
            this.f3021ILil = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public C0116il getItem(int i) {
            ArrayList<C0116il> nonActionItems = lLi1LL.this.f584IL.getNonActionItems();
            int i2 = i + lLi1LL.this.f588lLi1LL;
            int i3 = this.f3021ILil;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return nonActionItems.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = lLi1LL.this.f584IL.getNonActionItems().size() - lLi1LL.this.f588lLi1LL;
            return this.f3021ILil < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                lLi1LL lli1ll = lLi1LL.this;
                view = lli1ll.f3017I1I.inflate(lli1ll.f585IiL, viewGroup, false);
            }
            ((Lil.IL1Iii) view).initialize(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            IL1Iii();
            super.notifyDataSetChanged();
        }
    }

    public lLi1LL(Context context, int i) {
        this(i, 0);
        this.f3018ILil = context;
        this.f3017I1I = LayoutInflater.from(context);
    }

    public void I1I(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f3019Ilil.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public ListAdapter IL1Iii() {
        if (this.f589il == null) {
            this.f589il = new IL1Iii();
        }
        return this.f589il;
    }

    public Lil ILil(ViewGroup viewGroup) {
        if (this.f3019Ilil == null) {
            this.f3019Ilil = (ExpandedMenuView) this.f3017I1I.inflate(IiL.abc_expanded_menu_layout, viewGroup, false);
            if (this.f589il == null) {
                this.f589il = new IL1Iii();
            }
            this.f3019Ilil.setAdapter((ListAdapter) this.f589il);
            this.f3019Ilil.setOnItemClickListener(this);
        }
        return this.f3019Ilil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1087IL(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f3019Ilil;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean collapseItemActionView(IiL iiL, C0116il c0116il) {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean expandItemActionView(IiL iiL, C0116il c0116il) {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean flagActionItems() {
        return false;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public int getId() {
        return this.ILL;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void initForMenu(Context context, IiL iiL) {
        if (this.f587iILLL1 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f587iILLL1);
            this.f3018ILil = contextThemeWrapper;
            this.f3017I1I = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f3018ILil != null) {
            this.f3018ILil = context;
            if (this.f3017I1I == null) {
                this.f3017I1I = LayoutInflater.from(context);
            }
        }
        this.f584IL = iiL;
        IL1Iii iL1Iii = this.f589il;
        if (iL1Iii != null) {
            iL1Iii.notifyDataSetChanged();
        }
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onCloseMenu(IiL iiL, boolean z) {
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f586L11I;
        if (iL1Iii != null) {
            iL1Iii.onCloseMenu(iiL, z);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f584IL.performItemAction(this.f589il.getItem(i), this, 0);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void onRestoreInstanceState(Parcelable parcelable) {
        I1I((Bundle) parcelable);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public Parcelable onSaveInstanceState() {
        if (this.f3019Ilil == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m1087IL(bundle);
        return bundle;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public boolean onSubMenuSelected(iIi1 iii1) {
        if (!iii1.hasVisibleItems()) {
            return false;
        }
        new L11I(iii1).I1I(null);
        InterfaceC0115ILl.IL1Iii iL1Iii = this.f586L11I;
        if (iL1Iii == null) {
            return true;
        }
        iL1Iii.IL1Iii(iii1);
        return true;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void setCallback(InterfaceC0115ILl.IL1Iii iL1Iii) {
        this.f586L11I = iL1Iii;
    }

    @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl
    public void updateMenuView(boolean z) {
        IL1Iii iL1Iii = this.f589il;
        if (iL1Iii != null) {
            iL1Iii.notifyDataSetChanged();
        }
    }

    public lLi1LL(int i, int i2) {
        this.f585IiL = i;
        this.f587iILLL1 = i2;
    }
}
