package androidx.activity;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements lLi1LL {

    /* renamed from: I1I, reason: collision with root package name */
    public static Field f3842I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public static int f3843ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static Field f3844Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Field f1286IL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Activity f3845IL1Iii;

    public ImmLeaksCleaner(Activity activity) {
        this.f3845IL1Iii = activity;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m2193IiL() throws NoSuchFieldException {
        try {
            f3843ILil = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f1286IL = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f3844Ilil = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f3842I1I = declaredField3;
            declaredField3.setAccessible(true);
            f3843ILil = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // ILil.p034lIiI.lLi1LL
    public void I1I(IiL iiL, IL.IL1Iii iL1Iii) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (iL1Iii != IL.IL1Iii.ON_DESTROY) {
            return;
        }
        if (f3843ILil == 0) {
            m2193IiL();
        }
        if (f3843ILil == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f3845IL1Iii.getSystemService("input_method");
            try {
                Object obj = f3842I1I.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f1286IL.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f3844Ilil.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (ClassCastException unused2) {
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
