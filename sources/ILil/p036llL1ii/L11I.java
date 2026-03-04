package ILil.p036llL1ii;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: GhostViewPlatform.java */
/* renamed from: ILil.ll丨L1ii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I implements iILLL1 {

    /* renamed from: I1I, reason: collision with root package name */
    public static Class<?> f3533I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public static Method f3534Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean f940IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f941IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Method f942iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f943lLi1LL;

    /* renamed from: ILil, reason: collision with root package name */
    public final View f3535ILil;

    public L11I(View view) {
        this.f3535ILil = view;
    }

    public static void I1I() throws NoSuchMethodException, SecurityException {
        if (f943lLi1LL) {
            return;
        }
        try {
            m1763IL();
            Method declaredMethod = f3533I1I.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            f3534Ilil = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
        }
        f943lLi1LL = true;
    }

    public static iILLL1 ILil(View view, ViewGroup viewGroup, Matrix matrix) throws NoSuchMethodException, SecurityException {
        I1I();
        Method method = f3534Ilil;
        if (method != null) {
            try {
                return new L11I((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    public static void Ilil() throws NoSuchMethodException, SecurityException {
        if (f941IiL) {
            return;
        }
        try {
            m1763IL();
            Method declaredMethod = f3533I1I.getDeclaredMethod("removeGhost", View.class);
            f942iILLL1 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
        }
        f941IiL = true;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1763IL() {
        if (f940IL) {
            return;
        }
        try {
            f3533I1I = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e);
        }
        f940IL = true;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1764lLi1LL(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Ilil();
        Method method = f942iILLL1;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // ILil.p036llL1ii.iILLL1
    public void IL1Iii(ViewGroup viewGroup, View view) {
    }

    @Override // ILil.p036llL1ii.iILLL1
    public void setVisibility(int i) {
        this.f3535ILil.setVisibility(i);
    }
}
