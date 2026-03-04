package I1I.I1I.ILil;

import android.content.pm.PackageInfo;
import android.os.IInterface;
import java.lang.reflect.Method;

/* compiled from: PkgManager.java */
/* renamed from: I1I.I1I.ILil.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0089ill {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final IInterface f2357IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Method f2358ILil = null;

    public C0089ill(IInterface iInterface) {
        this.f2357IL1Iii = iInterface;
    }

    public PackageInfo IL1Iii(String str, int i, int i2) {
        try {
            if (this.f2358ILil == null) {
                Class<?> cls = this.f2357IL1Iii.getClass();
                String strIL1Iii = I1I.IL1Iii.IL1Iii(new byte[]{94, 93, 18, 100, 89, 87, 82, 89, 1, 81, 113, 90, 95, 87}, I1I.IL1Iii.IL1Iii(new byte[]{11, 0, 95, 7, 10, 5}, I1I.IL1Iii.IL1Iii(new byte[]{4, 10, 9, 7, 83, 82}, "6204ac")));
                Class<?> cls2 = Integer.TYPE;
                this.f2358ILil = cls.getMethod(strIL1Iii, String.class, cls2, cls2);
            }
            Method method = this.f2358ILil;
            if (method != null) {
                return (PackageInfo) method.invoke(this.f2357IL1Iii, str, Integer.valueOf(i), Integer.valueOf(i2));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
