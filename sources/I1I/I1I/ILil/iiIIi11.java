package I1I.I1I.ILil;

import android.app.UiAutomation;
import android.os.HandlerThread;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: UiAutomationConnector.java */
/* renamed from: I1I.I1I.ILil.iiIIi丨11, reason: invalid class name */
/* loaded from: classes.dex */
public class iiIIi11 {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String f109lLi1LL = I1I.IL1Iii.IL1Iii(new byte[]{108, 94, 117, 77, 22, 11, 84, 86, 64, 87, 16, 44, 88, 89, 80, 84, 7, 22, 109, 95, 70, 93, 3, 0}, I1I.IL1Iii.IL1Iii(new byte[]{88, 7, 0, 0, 82, 93}, I1I.IL1Iii.IL1Iii(new byte[]{0, 84, 87, 13, 3, 95}, "adc53f")));

    /* renamed from: I1I, reason: collision with root package name */
    public Method f2351I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public HandlerThread f2352IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public UiAutomation f2353ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Method f2354Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Method f110IL;

    public iiIIi11() throws NoSuchMethodException {
        try {
            this.f110IL = UiAutomation.class.getDeclaredMethod(I1I.IL1Iii.IL1Iii(new byte[]{5, 12, 95, 88, 83, 1, 18}, I1I.IL1Iii.IL1Iii(new byte[]{7, 81, 2, 7, 15, 6}, I1I.IL1Iii.IL1Iii(new byte[]{81, 83, 85, 9, 14, 85}, "0af871"))), Integer.TYPE);
        } catch (Exception unused) {
        }
        try {
            this.f2354Ilil = UiAutomation.class.getDeclaredMethod(I1I.IL1Iii.IL1Iii(new byte[]{1, 93, 93, 88, 0, 90, 22}, I1I.IL1Iii.IL1Iii(new byte[]{91, 10, 11, 15, 3, 88}, I1I.IL1Iii.IL1Iii(new byte[]{1, 93, 14, 91, 85, 80}, "8e6b31"))), new Class[0]);
        } catch (Exception unused2) {
        }
        this.f2351I1I = UiAutomation.class.getDeclaredMethod(I1I.IL1Iii.IL1Iii(new byte[]{0, 92, 16, 86, 88, 94, 10, 80, 0, 65}, I1I.IL1Iii.IL1Iii(new byte[]{81, 87, 2, 7, 2, 7}, I1I.IL1Iii.IL1Iii(new byte[]{2, 6, 88, 86, 2, 6}, "7d9d71"))), new Class[0]);
    }

    public UiAutomation I1I() {
        return this.f2353ILil;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[Catch: Exception -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x005e, blocks: (B:6:0x0013, B:16:0x005a, B:10:0x004d), top: B:21:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean IL1Iii() throws java.lang.Exception {
        /*
            r6 = this;
            android.os.HandlerThread r0 = r6.f2352IL1Iii
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r2 = I1I.I1I.ILil.iiIIi11.f109lLi1LL
            r0.<init>(r2)
            r6.f2352IL1Iii = r0
            r0.start()
            r0 = 0
            java.lang.Class<android.app.UiAutomation> r2 = android.app.UiAutomation.class
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L5e
            java.lang.Class<android.os.Looper> r5 = android.os.Looper.class
            r4[r0] = r5     // Catch: java.lang.Exception -> L5e
            java.lang.Class<android.app.IUiAutomationConnection> r5 = android.app.IUiAutomationConnection.class
            r4[r1] = r5     // Catch: java.lang.Exception -> L5e
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.Exception -> L5e
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L5e
            android.os.HandlerThread r4 = r6.f2352IL1Iii     // Catch: java.lang.Exception -> L5e
            android.os.Looper r4 = r4.getLooper()     // Catch: java.lang.Exception -> L5e
            r3[r0] = r4     // Catch: java.lang.Exception -> L5e
            android.app.UiAutomationConnection r4 = new android.app.UiAutomationConnection     // Catch: java.lang.Exception -> L5e
            r4.<init>()     // Catch: java.lang.Exception -> L5e
            r3[r1] = r4     // Catch: java.lang.Exception -> L5e
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Exception -> L5e
            android.app.UiAutomation r2 = (android.app.UiAutomation) r2     // Catch: java.lang.Exception -> L5e
            r6.f2353ILil = r2     // Catch: java.lang.Exception -> L5e
            java.lang.reflect.Method r3 = r6.f110IL     // Catch: java.lang.Exception -> L5e
            if (r3 == 0) goto L4d
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L57
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L57
            r4[r0] = r5     // Catch: java.lang.Exception -> L57
            r3.invoke(r2, r4)     // Catch: java.lang.Exception -> L57
            goto L58
        L4d:
            java.lang.reflect.Method r3 = r6.f2354Ilil     // Catch: java.lang.Exception -> L5e
            if (r3 == 0) goto L57
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L57
            r3.invoke(r2, r4)     // Catch: java.lang.Exception -> L57
            goto L58
        L57:
            r1 = 0
        L58:
            if (r1 != 0) goto L5d
            r6.ILil()     // Catch: java.lang.Exception -> L5e
        L5d:
            return r1
        L5e:
            r6.ILil()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.iiIIi11.IL1Iii():boolean");
    }

    public void ILil() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f2352IL1Iii != null) {
            try {
                this.f2351I1I.invoke(this.f2353ILil, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                this.f2352IL1Iii.quit();
            } catch (Exception unused2) {
            }
            this.f2353ILil = null;
            this.f2352IL1Iii = null;
        }
    }
}
