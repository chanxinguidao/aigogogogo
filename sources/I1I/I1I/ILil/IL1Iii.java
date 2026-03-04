package I1I.I1I.ILil;

import android.app.IAccessibServiceProxy;
import android.os.RemoteException;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

/* compiled from: AccessibServiceProxy.java */
/* loaded from: classes.dex */
public class IL1Iii extends IAccessibServiceProxy.Stub {

    /* renamed from: ILil, reason: collision with root package name */
    public I1I.Ilil.Ilil.ILil.IL1Iii f2200ILil;

    public IL1Iii(I1I.Ilil.Ilil.ILil.IL1Iii iL1Iii) {
        this.f2200ILil = iL1Iii;
    }

    @Override // android.app.IAccessibServiceProxy
    public AccessibilityNodeInfo getRootInActiveWindow() throws RemoteException {
        I1I.Ilil.Ilil.ILil.IL1Iii iL1Iii = this.f2200ILil;
        if (iL1Iii == null) {
            return null;
        }
        iL1Iii.IL1Iii();
        return this.f2200ILil.I1I();
    }

    @Override // android.app.IAccessibServiceProxy
    public List<AccessibilityNodeInfo> getWindows() throws RemoteException {
        I1I.Ilil.Ilil.ILil.IL1Iii iL1Iii = this.f2200ILil;
        if (iL1Iii == null) {
            return null;
        }
        iL1Iii.IL1Iii();
        return this.f2200ILil.mo20iILLL1();
    }
}
