package ILil.p036llL1ii;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtils.java */
/* renamed from: ILil.ll丨L1ii.丨丨, reason: contains not printable characters */
/* loaded from: classes.dex */
public class C0066 {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3577I1I = false;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f3578IL1Iii = true;

    /* renamed from: ILil, reason: collision with root package name */
    public static Method f3579ILil;

    @SuppressLint({"NewApi"})
    public static void I1I(ViewGroup viewGroup, boolean z) {
        if (f3578IL1Iii) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f3578IL1Iii = false;
            }
        }
    }

    public static int IL1Iii(ViewGroup viewGroup, int i) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT >= 29) {
            return viewGroup.getChildDrawingOrder(i);
        }
        if (!f3577I1I) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                f3579ILil = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f3577I1I = true;
        }
        Method method = f3579ILil;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i;
    }

    public static InterfaceC0136LLlI1 ILil(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new L111(viewGroup) : LL1IL.m1762iILLL1(viewGroup);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1781IL(ViewGroup viewGroup, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            I1I(viewGroup, z);
        } else {
            llI.ILil(viewGroup, z);
        }
    }
}
