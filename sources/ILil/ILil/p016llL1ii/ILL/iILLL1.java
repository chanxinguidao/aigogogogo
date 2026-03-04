package ILil.ILil.p016llL1ii.ILL;

import ILil.ILil.p016llL1ii.ILL.Lil;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: MenuAdapter.java */
/* renamed from: ILil.ILil.ll丨L1ii.ILL.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends BaseAdapter {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3005I1I = -1;

    /* renamed from: ILil, reason: collision with root package name */
    public IiL f3006ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final boolean f3007Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f562IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f563iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final LayoutInflater f564lLi1LL;

    public iILLL1(IiL iiL, LayoutInflater layoutInflater, boolean z, int i) {
        this.f3007Ilil = z;
        this.f564lLi1LL = layoutInflater;
        this.f3006ILil = iiL;
        this.f563iILLL1 = i;
        IL1Iii();
    }

    @Override // android.widget.Adapter
    /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public C0116il getItem(int i) {
        ArrayList<C0116il> nonActionItems = this.f3007Ilil ? this.f3006ILil.getNonActionItems() : this.f3006ILil.getVisibleItems();
        int i2 = this.f3005I1I;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return nonActionItems.get(i);
    }

    public void IL1Iii() {
        C0116il expandedItem = this.f3006ILil.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<C0116il> nonActionItems = this.f3006ILil.getNonActionItems();
            int size = nonActionItems.size();
            for (int i = 0; i < size; i++) {
                if (nonActionItems.get(i) == expandedItem) {
                    this.f3005I1I = i;
                    return;
                }
            }
        }
        this.f3005I1I = -1;
    }

    public IiL ILil() {
        return this.f3006ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1076IL(boolean z) {
        this.f562IL = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3005I1I < 0 ? (this.f3007Ilil ? this.f3006ILil.getNonActionItems() : this.f3006ILil.getVisibleItems()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f564lLi1LL.inflate(this.f563iILLL1, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f3006ILil.isGroupDividerEnabled() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        Lil.IL1Iii iL1Iii = (Lil.IL1Iii) view;
        if (this.f562IL) {
            listMenuItemView.setForceShowIcon(true);
        }
        iL1Iii.initialize(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        IL1Iii();
        super.notifyDataSetChanged();
    }
}
