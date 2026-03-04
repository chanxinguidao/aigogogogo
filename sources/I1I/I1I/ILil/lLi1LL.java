package I1I.I1I.ILil;

import I1I.I1I.p000IL.IiL;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ActivityManager.java */
/* renamed from: I1I.I1I.ILil.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {

    /* renamed from: Ilil, reason: collision with root package name */
    public static final String f2391Ilil = "I1I.I1I.ILil.l丨Li1LL";

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f2392I1I = false;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final IInterface f2393IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Method f2394ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Method f120IL;

    public lLi1LL(IInterface iInterface) {
        this.f2393IL1Iii = iInterface;
    }

    public final Method I1I() throws NoSuchMethodException {
        if (this.f120IL == null) {
            this.f120IL = this.f2393IL1Iii.getClass().getMethod(I1I.IL1Iii.IL1Iii(new byte[]{69, 81, 94, 11, 18, 84, 116, 91, 93, 16, 1, 95, 67, 100, 65, 11, 18, 88, 83, 81, 65, 33, 28, 69, 82, 70, 93, 5, 8}, I1I.IL1Iii.IL1Iii(new byte[]{7, 6, 10, 6, 2, 0}, I1I.IL1Iii.IL1Iii(new byte[]{6, 5, 13, 1, 87, 85}, "674c1d"))), String.class, IBinder.class);
        }
        return this.f120IL;
    }

    public IiL IL1Iii(String str, IBinder iBinder) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = ILil().invoke(this.f2393IL1Iii, !this.f2392I1I ? new Object[]{str, 0, iBinder, null} : new Object[]{str, 0, iBinder});
            if (objInvoke == null) {
                return null;
            }
            Field declaredField = objInvoke.getClass().getDeclaredField(I1I.IL1Iii.IL1Iii(new byte[]{67, 23, 90, 66, 94, 84, 86, 23}, I1I.IL1Iii.IL1Iii(new byte[]{80, 7, 4, 12, 5, 4}, I1I.IL1Iii.IL1Iii(new byte[]{85, 86, 5, 94, 6, 13}, "644f49"))));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            if (obj == null) {
                return null;
            }
            return new IiL(this, obj, str, iBinder);
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
            IiL.IL1Iii(f2391Ilil, I1I.IL1Iii.IL1Iii(new byte[]{33, 87, 22, 15, 87, 19, 12, 87, 23, 67, 90, 93, 20, 87, 8, 6, 19, 94, 7, 76, 11, 12, 87}, I1I.IL1Iii.IL1Iii(new byte[]{1, 11, 84, 1, 11, 87}, I1I.IL1Iii.IL1Iii(new byte[]{0, 3, 86, 87, 93, 0}, "c0a5ed"))) + e.toString());
            return null;
        }
    }

    public final Method ILil() throws NoSuchMethodException {
        if (this.f2394ILil == null) {
            try {
                this.f2394ILil = this.f2393IL1Iii.getClass().getMethod(I1I.IL1Iii.IL1Iii(new byte[]{4, 4, 76, 115, 89, 13, 23, 4, 86, 68, 102, 17, 12, 23, 81, 84, 83, 17, 38, 25, 76, 85, 68, 13, 2, 13}, I1I.IL1Iii.IL1Iii(new byte[]{5, 89, 10, 84, 14, 87}, I1I.IL1Iii.IL1Iii(new byte[]{82, 0, 80, 80, 90, 13}, "48b4b9"))), String.class, Integer.TYPE, IBinder.class, String.class);
            } catch (NoSuchMethodException unused) {
                this.f2394ILil = this.f2393IL1Iii.getClass().getMethod(I1I.IL1Iii.IL1Iii(new byte[]{87, 6, 71, 114, 87, 93, 68, 6, 93, 69, 104, 65, 95, 21, 90, 85, 93, 65, 117, 27, 71, 84, 74, 93, 81, 15}, I1I.IL1Iii.IL1Iii(new byte[]{9, 2, 86, 8, 1, 80}, I1I.IL1Iii.IL1Iii(new byte[]{95, 7, 0, 10, 0, 2}, "ffe39a"))), String.class, Integer.TYPE, IBinder.class);
                this.f2392I1I = true;
            }
        }
        return this.f2394ILil;
    }

    public void Ilil(String str, IBinder iBinder) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            I1I().invoke(this.f2393IL1Iii, str, iBinder);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            IiL.IL1Iii(f2391Ilil, I1I.IL1Iii.IL1Iii(new byte[]{116, 11, 65, 85, 7, 65, 89, 11, 64, 25, 10, 15, 65, 11, 95, 92, 67, 12, 82, 16, 92, 86, 7}, I1I.IL1Iii.IL1Iii(new byte[]{2, 93, 87, 93, 0, 85}, I1I.IL1Iii.IL1Iii(new byte[]{83, 11, 2, 87, 81, 86}, "f2a32b"))) + e.toString());
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m200IL() {
        IBinder iBinderAsBinder;
        IInterface iInterface = this.f2393IL1Iii;
        return iInterface == null || (iBinderAsBinder = iInterface.asBinder()) == null || !iBinderAsBinder.isBinderAlive();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0503 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0504 A[RETURN] */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m201lLi1LL(java.lang.String r30) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.lLi1LL.m201lLi1LL(java.lang.String):boolean");
    }
}
