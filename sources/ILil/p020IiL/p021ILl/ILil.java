package ILil.p020IiL.p021ILl;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: ActionProvider.java */
/* loaded from: classes.dex */
public abstract class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f3144IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public InterfaceC0044ILil f3145ILil;

    /* compiled from: ActionProvider.java */
    public interface IL1Iii {
        void IL1Iii(boolean z);
    }

    /* compiled from: ActionProvider.java */
    /* renamed from: ILil.I丨iL.IL丨丨l.ILil$ILil, reason: collision with other inner class name */
    public interface InterfaceC0044ILil {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public ILil(Context context) {
    }

    public abstract View I1I();

    public boolean IL1Iii() {
        return false;
    }

    public void ILL(boolean z) {
        IL1Iii iL1Iii = this.f3144IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(z);
        }
    }

    public boolean ILil() {
        return true;
    }

    public boolean Ilil() {
        return false;
    }

    /* renamed from: I丨L */
    public View mo1055IL(MenuItem menuItem) {
        return I1I();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1226IiL() {
        this.f3145ILil = null;
        this.f3144IL1Iii = null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1227L11I(IL1Iii iL1Iii) {
        this.f3144IL1Iii = iL1Iii;
    }

    /* renamed from: iI丨LLL1 */
    public boolean mo1056iILLL1() {
        return false;
    }

    /* renamed from: l丨Li1LL */
    public void mo1054lLi1LL(SubMenu subMenu) {
    }

    /* renamed from: 丨il */
    public void mo1057il(InterfaceC0044ILil interfaceC0044ILil) {
        if (this.f3145ILil != null && interfaceC0044ILil != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3145ILil = interfaceC0044ILil;
    }
}
