package ILil.p020IiL.Ilil;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: ActivityRecreator.java */
/* loaded from: classes.dex */
public final class ILil {

    /* renamed from: I1I, reason: collision with root package name */
    public static final Field f3194I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final Class<?> f3195IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final Field f3196ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static final Method f3197Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final Method f720IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Handler f721iILLL1 = new Handler(Looper.getMainLooper());

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Method f722lLi1LL;

    /* compiled from: ActivityRecreator.java */
    public static class I1I implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Object f3198I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Object f3199ILil;

        public I1I(Object obj, Object obj2) {
            this.f3199ILil = obj;
            this.f3198I1I = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = ILil.f720IL;
                if (method != null) {
                    method.invoke(this.f3199ILil, this.f3198I1I, Boolean.FALSE, "AppCompat recreation");
                } else {
                    ILil.f3197Ilil.invoke(this.f3199ILil, this.f3198I1I, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* compiled from: ActivityRecreator.java */
    public static class IL1Iii implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Object f3200I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ IL f3201ILil;

        public IL1Iii(IL il, Object obj) {
            this.f3201ILil = il;
            this.f3200I1I = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3201ILil.f3205ILil = this.f3200I1I;
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* renamed from: ILil.I丨iL.Ilil.ILil$ILil, reason: collision with other inner class name */
    public static class RunnableC0048ILil implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ IL f3202I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Application f3203ILil;

        public RunnableC0048ILil(Application application, IL il) {
            this.f3203ILil = application;
            this.f3202I1I = il;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3203ILil.unregisterActivityLifecycleCallbacks(this.f3202I1I);
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* renamed from: ILil.I丨iL.Ilil.ILil$I丨L, reason: invalid class name */
    public static final class IL implements Application.ActivityLifecycleCallbacks {

        /* renamed from: I1I, reason: collision with root package name */
        public Activity f3204I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public Object f3205ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f723IL = false;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f3206Ilil = false;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f724lLi1LL = false;

        public IL(Activity activity) {
            this.f3204I1I = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f3204I1I == activity) {
                this.f3204I1I = null;
                this.f3206Ilil = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f3206Ilil || this.f724lLi1LL || this.f723IL || !ILil.m1368IiL(this.f3205ILil, activity)) {
                return;
            }
            this.f724lLi1LL = true;
            this.f3205ILil = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f3204I1I == activity) {
                this.f723IL = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsIL1Iii = IL1Iii();
        f3195IL1Iii = clsIL1Iii;
        f3196ILil = ILil();
        f3194I1I = m1371lLi1LL();
        f720IL = m1367IL(clsIL1Iii);
        f3197Ilil = I1I(clsIL1Iii);
        f722lLi1LL = Ilil(clsIL1Iii);
    }

    public static Method I1I(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> IL1Iii() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Field ILil() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method Ilil(Class<?> cls) {
        if (m1370iILLL1() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Method m1367IL(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1368IiL(Object obj, Activity activity) {
        try {
            Object obj2 = f3194I1I.get(activity);
            if (obj2 != obj) {
                return false;
            }
            f721iILLL1.postAtFrontOfQueue(new I1I(f3196ILil.get(activity), obj2));
            return true;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m1369L11I(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m1370iILLL1() && f722lLi1LL == null) {
            return false;
        }
        if (f3197Ilil == null && f720IL == null) {
            return false;
        }
        try {
            Object obj2 = f3194I1I.get(activity);
            if (obj2 == null || (obj = f3196ILil.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            IL il = new IL(activity);
            application.registerActivityLifecycleCallbacks(il);
            Handler handler = f721iILLL1;
            handler.post(new IL1Iii(il, obj2));
            try {
                if (m1370iILLL1()) {
                    Method method = f722lLi1LL;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new RunnableC0048ILil(application, il));
                return true;
            } catch (Throwable th) {
                f721iILLL1.post(new RunnableC0048ILil(application, il));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m1370iILLL1() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Field m1371lLi1LL() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }
}
