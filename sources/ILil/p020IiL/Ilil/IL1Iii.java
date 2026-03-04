package ILil.p020IiL.Ilil;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* compiled from: ActivityCompat.java */
/* loaded from: classes.dex */
public class IL1Iii extends ILil.p020IiL.p027lLi1LL.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static I1I f3191I1I;

    /* compiled from: ActivityCompat.java */
    public interface I1I {
        boolean IL1Iii(Activity activity, int i, int i2, Intent intent);

        boolean ILil(Activity activity, String[] strArr, int i);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: ILil.I丨iL.Ilil.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class RunnableC0047IL1Iii implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Activity f3192I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String[] f3193ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f719IL;

        public RunnableC0047IL1Iii(String[] strArr, Activity activity, int i) {
            this.f3193ILil = strArr;
            this.f3192I1I = activity;
            this.f719IL = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f3193ILil.length];
            PackageManager packageManager = this.f3192I1I.getPackageManager();
            String packageName = this.f3192I1I.getPackageName();
            int length = this.f3193ILil.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f3193ILil[i], packageName);
            }
            ((ILil) this.f3192I1I).onRequestPermissionsResult(this.f719IL, this.f3193ILil, iArr);
        }
    }

    /* compiled from: ActivityCompat.java */
    public interface ILil {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: ILil.I丨iL.Ilil.IL1Iii$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ILL(Activity activity, String[] strArr, int i) {
        I1I i1i = f3191I1I;
        if (i1i == null || !i1i.ILil(activity, strArr, i)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof IL) {
                    ((IL) activity).IL1Iii(i);
                }
                activity.requestPermissions(strArr, i);
            } else if (activity instanceof ILil) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0047IL1Iii(strArr, activity, i));
            }
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1361ILl(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m1362IiL(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m1363Ll1(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static I1I m1364L11I() {
        return f3191I1I;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static void m1365lIiI(Activity activity, Intent intent, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static void m1366il(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            if (ILil.p020IiL.Ilil.ILil.m1369L11I(activity)) {
                return;
            }
            activity.recreate();
        }
    }
}
