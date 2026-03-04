package I1I.Ilil.Ilil.ILil;

import I1I.I1I.p000IL.lIlii;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.http2.Settings;

/* compiled from: AccessibilityBridge.java */
/* loaded from: classes.dex */
public abstract class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f2638IL1Iii = false;

    /* renamed from: ILil, reason: collision with root package name */
    public int f2639ILil = 0;

    public AccessibilityNodeInfo I1I() {
        AccessibilityService accessibilityServiceMo18IL = mo18IL();
        if (accessibilityServiceMo18IL == null) {
            return null;
        }
        return (this.f2639ILil == 1 && (accessibilityServiceMo18IL instanceof com.nx.uiauto.accessibility.AccessibilityService)) ? ((com.nx.uiauto.accessibility.AccessibilityService) accessibilityServiceMo18IL).ILil() : accessibilityServiceMo18IL.getRootInActiveWindow();
    }

    public abstract void IL1Iii();

    public abstract I1I.Ilil.Ilil.IL1Iii.I1I ILil();

    public boolean Ilil() {
        return this.f2638IL1Iii;
    }

    /* renamed from: I丨L */
    public abstract AccessibilityService mo18IL();

    /* renamed from: iI丨LLL1 */
    public List<AccessibilityNodeInfo> mo20iILLL1() {
        AccessibilityService accessibilityServiceMo18IL = mo18IL();
        if (accessibilityServiceMo18IL == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 21) {
            Iterator<AccessibilityWindowInfo> it = accessibilityServiceMo18IL.getWindows().iterator();
            while (it.hasNext()) {
                AccessibilityNodeInfo root = it.next().getRoot();
                if (root != null) {
                    arrayList.add(root);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(I1I());
        }
        return arrayList;
    }

    /* renamed from: l丨Li1LL */
    public int mo21lLi1LL(int i) {
        if (i < 0) {
            return 0;
        }
        try {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{44, 107}, I1I.IL1Iii.IL1Iii(new byte[]{4, 6, 3, 84, 81, 0}, I1I.IL1Iii.IL1Iii(new byte[]{80, 4, 3, 85, 90, 3}, "612495"))), I1I.IL1Iii.IL1Iii(new byte[]{69, 1, 70, 127, 88, 0, 83, 41, 93, 85, 82, 89, 11, 90}, I1I.IL1Iii.IL1Iii(new byte[]{14, 86, 86, 84, 2, 6}, I1I.IL1Iii.IL1Iii(new byte[]{89, 86, 93, 80, 3, 3}, "ad956a"))) + i);
            int i2 = ((-65536) & i) >> 16;
            if (i2 == 1) {
                this.f2638IL1Iii = true;
            } else {
                this.f2638IL1Iii = false;
            }
            int i3 = i & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{120, 60}, I1I.IL1Iii.IL1Iii(new byte[]{5, 92, 5, 14, 0, 2}, I1I.IL1Iii.IL1Iii(new byte[]{85, 92, 5, 0, 86, 2}, "fdd6c1"))), I1I.IL1Iii.IL1Iii(new byte[]{75, 7, 65, 47, 93, 92, 93, 47, 90, 5, 87, 9, 5, 95, 11}, I1I.IL1Iii.IL1Iii(new byte[]{15, 81, 83, 0, 2, 91}, I1I.IL1Iii.IL1Iii(new byte[]{4, 3, 85, 83, 8, 83}, "303280"))) + i3 + I1I.IL1Iii.IL1Iii(new byte[]{73}, I1I.IL1Iii.IL1Iii(new byte[]{1, 84, 6, 6, 0, 7}, I1I.IL1Iii.IL1Iii(new byte[]{0, 5, 6, 12, 92, 87}, "ddc89b"))) + i2);
            AccessibilityService accessibilityServiceM313LlLLL = lIlii.m313LlLLL();
            if (accessibilityServiceM313LlLLL != null) {
                if ((accessibilityServiceM313LlLLL.getServiceInfo().flags & 2) == 2) {
                    if (i3 == 1) {
                        AccessibilityServiceInfo serviceInfo = accessibilityServiceM313LlLLL.getServiceInfo();
                        serviceInfo.flags &= -3;
                        accessibilityServiceM313LlLLL.setServiceInfo(serviceInfo);
                        return 1;
                    }
                } else if (i3 == 0) {
                    AccessibilityServiceInfo serviceInfo2 = accessibilityServiceM313LlLLL.getServiceInfo();
                    serviceInfo2.flags = 2 | serviceInfo2.flags;
                    accessibilityServiceM313LlLLL.setServiceInfo(serviceInfo2);
                    return 1;
                }
                accessibilityServiceM313LlLLL.setServiceInfo(accessibilityServiceM313LlLLL.getServiceInfo());
                return 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
