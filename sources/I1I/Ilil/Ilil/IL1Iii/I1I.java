package I1I.Ilil.Ilil.IL1Iii;

import android.accessibilityservice.AccessibilityService;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.flexbox.BuildConfig;
import java.util.Set;

/* compiled from: AccessibilityInfoProvider.java */
/* loaded from: classes.dex */
public class I1I implements ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public PackageManager f2618I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public volatile String f2619ILil = BuildConfig.FLAVOR;

    public I1I(PackageManager packageManager) {
        this.f2618I1I = packageManager;
    }

    @Override // I1I.Ilil.Ilil.IL1Iii.ILil
    public Set<Integer> I1I() {
        return ILil.f2622IL1Iii;
    }

    @Override // I1I.Ilil.Ilil.IL1Iii.ILil
    public boolean IL1Iii(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return false;
        }
        m485IL(accessibilityEvent.getPackageName(), accessibilityEvent.getClassName());
        return false;
    }

    public String ILil() {
        return this.f2619ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m485IL(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return;
        }
        String string = charSequence.toString();
        String string2 = charSequence2.toString();
        if (string2.startsWith(I1I.IL1Iii.IL1Iii(new byte[]{2, 86, 92, 16, 91, 95, 7, 22, 78, 11, 81, 65, 77}, I1I.IL1Iii.IL1Iii(new byte[]{2, 13, 1, 90, 2, 80}, I1I.IL1Iii.IL1Iii(new byte[]{87, 7, 14, 10, 82, 94}, "6272d8")))) || string2.startsWith(I1I.IL1Iii.IL1Iii(new byte[]{87, 86, 0, 23, 12, 13, 82, 22, 19, 12, 7, 3, 83, 76, 74}, I1I.IL1Iii.IL1Iii(new byte[]{4, 15, 2, 85, 85, 1}, I1I.IL1Iii.IL1Iii(new byte[]{86, 7, 87, 85, 7, 6}, "d01e1c"))))) {
            return;
        }
        try {
            String str = this.f2618I1I.getActivityInfo(new ComponentName(string, string2), 0).name;
            this.f2619ILil = charSequence.toString();
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
