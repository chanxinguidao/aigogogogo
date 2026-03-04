package I1I.I1I.ILil;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.UiAutomation;
import android.os.Build;
import android.os.Handler;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: UiAutomationService.java */
/* renamed from: I1I.I1I.ILil.iI丨Li丨lI, reason: invalid class name */
/* loaded from: classes.dex */
public class iILilI {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f2346I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public UiAutomation f2347IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public iiIIi11 f2348ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2349Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public AccessibilityServiceInfo f108IL;

    /* compiled from: UiAutomationService.java */
    /* renamed from: I1I.I1I.ILil.iI丨Li丨lI$ILil */
    public static class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final iILilI f2350IL1Iii = new iILilI();
    }

    public static iILilI I1I() {
        return ILil.f2350IL1Iii;
    }

    public boolean IL1Iii() {
        if (this.f2346I1I) {
            return true;
        }
        try {
            boolean zIlil = Ilil();
            this.f2346I1I = zIlil;
            return zIlil;
        } catch (Exception unused) {
            ILil();
            return false;
        }
    }

    public boolean ILil() {
        try {
            if (this.f2347IL1Iii != null) {
                this.f2348ILil.ILil();
                this.f2347IL1Iii = null;
            }
        } catch (Exception unused) {
        }
        this.f2346I1I = false;
        return true;
    }

    public final boolean Ilil() throws Exception {
        if (this.f2347IL1Iii != null) {
            return false;
        }
        iiIIi11 iiiii11 = new iiIIi11();
        this.f2348ILil = iiiii11;
        try {
            if (!iiiii11.IL1Iii()) {
                return false;
            }
            UiAutomation uiAutomationI1I = this.f2348ILil.I1I();
            this.f2347IL1Iii = uiAutomationI1I;
            if (uiAutomationI1I == null) {
                return false;
            }
            AccessibilityServiceInfo serviceInfo = uiAutomationI1I.getServiceInfo();
            this.f108IL = serviceInfo;
            serviceInfo.eventTypes |= -1;
            serviceInfo.notificationTimeout = 100L;
            serviceInfo.flags |= 122;
            this.f2347IL1Iii.setServiceInfo(serviceInfo);
            int i = this.f2349Ilil;
            if (i == -1) {
                return true;
            }
            m178iILLL1(i);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public AccessibilityNodeInfo m176IL() {
        UiAutomation uiAutomation = this.f2347IL1Iii;
        if (uiAutomation != null) {
            return null;
        }
        return uiAutomation.getRootInActiveWindow();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public List<AccessibilityNodeInfo> m177IiL() {
        if (this.f2347IL1Iii == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            Iterator<AccessibilityWindowInfo> it = this.f2347IL1Iii.getWindows().iterator();
            while (it.hasNext()) {
                AccessibilityNodeInfo root = it.next().getRoot();
                if (root != null) {
                    arrayList.add(root);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(this.f2347IL1Iii.getRootInActiveWindow());
        }
        return arrayList;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m178iILLL1(int i) {
        try {
            UiAutomation uiAutomation = this.f2347IL1Iii;
            if (uiAutomation != null) {
                if ((uiAutomation.getServiceInfo().flags & 2) == 2) {
                    if (i == 1) {
                        AccessibilityServiceInfo serviceInfo = this.f2347IL1Iii.getServiceInfo();
                        serviceInfo.flags &= -3;
                        this.f2347IL1Iii.setServiceInfo(serviceInfo);
                        return 1;
                    }
                } else if (i == 0) {
                    AccessibilityServiceInfo serviceInfo2 = this.f2347IL1Iii.getServiceInfo();
                    serviceInfo2.flags |= 2;
                    this.f2347IL1Iii.setServiceInfo(serviceInfo2);
                    return 1;
                }
                this.f2347IL1Iii.setServiceInfo(this.f2347IL1Iii.getServiceInfo());
            } else {
                this.f2349Ilil = i;
            }
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m179lLi1LL() {
        return this.f2346I1I;
    }

    public iILilI() {
        this.f2346I1I = false;
        this.f108IL = null;
        this.f2349Ilil = -1;
        new Handler();
    }
}
