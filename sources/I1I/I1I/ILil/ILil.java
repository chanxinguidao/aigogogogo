package I1I.I1I.ILil;

import I1I.I1I.ILil.llliI;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;

/* compiled from: AccessibilityActionProxy.java */
/* loaded from: classes.dex */
public class ILil extends llliI.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public I1I.Ilil.Ilil.ILil.I1I f2216I1I;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Handler f18IL;

    public ILil(Context context) {
        this.f2216I1I = null;
        this.f18IL = null;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f18IL = handler;
        this.f2216I1I = new I1I.Ilil.Ilil.ILil.I1I(handler);
    }

    @Override // I1I.I1I.ILil.llliI
    public boolean click(int i, int i2, int i3) throws RemoteException {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f2216I1I.Lil(i, i2, i3);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.llliI
    public boolean dispatchGesture(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f2216I1I.I1I(str);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.llliI
    public boolean keyPress(int i) throws RemoteException {
        if (i == 3) {
            return this.f2216I1I.m489IiL();
        }
        if (i == 4) {
            return this.f2216I1I.ILil();
        }
        if (i == 187) {
            return this.f2216I1I.m495llL1ii();
        }
        if (i == 26) {
            return this.f2216I1I.m493lIiI();
        }
        return false;
    }

    @Override // I1I.I1I.ILil.llliI
    public boolean longClick(int i, int i2) throws RemoteException {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f2216I1I.m491L11I(i, i2);
        }
        return false;
    }

    @Override // I1I.I1I.ILil.llliI
    public boolean swipe(int i, int i2, int i3, int i4, int i5) throws RemoteException {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f2216I1I.iIlLiL(i, i2, i3, i4, i5);
        }
        return false;
    }
}
