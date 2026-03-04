package ILil.ILil.p016llL1ii.ILL;

import ILil.Ilil.Ll1;
import ILil.p020IiL.p022IiL.IL1Iii.ILil;
import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

/* compiled from: BaseMenuWrapper.java */
/* loaded from: classes.dex */
public abstract class I1I {

    /* renamed from: I1I, reason: collision with root package name */
    public Map<ILil.p020IiL.p022IiL.IL1Iii.I1I, SubMenu> f2971I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f2972IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Map<ILil, MenuItem> f2973ILil;

    public I1I(Context context) {
        this.f2972IL1Iii = context;
    }

    public final MenuItem I1I(MenuItem menuItem) {
        if (!(menuItem instanceof ILil)) {
            return menuItem;
        }
        ILil iLil = (ILil) menuItem;
        if (this.f2973ILil == null) {
            this.f2973ILil = new Ll1();
        }
        MenuItem menuItem2 = this.f2973ILil.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ILL ill = new ILL(this.f2972IL1Iii, iLil);
        this.f2973ILil.put(iLil, ill);
        return ill;
    }

    public final void Ilil() {
        Map<ILil, MenuItem> map = this.f2973ILil;
        if (map != null) {
            map.clear();
        }
        Map<ILil.p020IiL.p022IiL.IL1Iii.I1I, SubMenu> map2 = this.f2971I1I;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final SubMenu m1048IL(SubMenu subMenu) {
        if (!(subMenu instanceof ILil.p020IiL.p022IiL.IL1Iii.I1I)) {
            return subMenu;
        }
        ILil.p020IiL.p022IiL.IL1Iii.I1I i1i = (ILil.p020IiL.p022IiL.IL1Iii.I1I) subMenu;
        if (this.f2971I1I == null) {
            this.f2971I1I = new Ll1();
        }
        SubMenu subMenu2 = this.f2971I1I.get(i1i);
        if (subMenu2 != null) {
            return subMenu2;
        }
        iIlLiL iillil = new iIlLiL(this.f2972IL1Iii, i1i);
        this.f2971I1I.put(i1i, iillil);
        return iillil;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1049iILLL1(int i) {
        Map<ILil, MenuItem> map = this.f2973ILil;
        if (map == null) {
            return;
        }
        Iterator<ILil> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i == it.next().getItemId()) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1050lLi1LL(int i) {
        Map<ILil, MenuItem> map = this.f2973ILil;
        if (map == null) {
            return;
        }
        Iterator<ILil> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i == it.next().getGroupId()) {
                it.remove();
            }
        }
    }
}
