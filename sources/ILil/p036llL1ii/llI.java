package ILil.p036llL1ii;

import android.animation.LayoutTransition;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtilsApi14.java */
/* loaded from: classes.dex */
public class llI {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3554I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static LayoutTransition f3555IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static Field f3556ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static boolean f3557Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Method f955IL;

    /* compiled from: ViewGroupUtilsApi14.java */
    public static class IL1Iii extends LayoutTransition {
        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    public static void IL1Iii(LayoutTransition layoutTransition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!f3557Ilil) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                f955IL = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            f3557Ilil = true;
        }
        Method method = f955IL;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ILil(android.view.ViewGroup r5, boolean r6) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L28
            ILil.ll丨L1ii.llI$IL1Iii r0 = new ILil.ll丨L1ii.llI$IL1Iii
            r0.<init>()
            ILil.p036llL1ii.llI.f3555IL1Iii = r0
            r4 = 2
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            r0.setAnimator(r2, r3)
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            r0.setAnimator(r1, r3)
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            r4 = 3
            r0.setAnimator(r4, r3)
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            r4 = 4
            r0.setAnimator(r4, r3)
        L28:
            if (r6 == 0) goto L48
            android.animation.LayoutTransition r6 = r5.getLayoutTransition()
            if (r6 == 0) goto L42
            boolean r0 = r6.isRunning()
            if (r0 == 0) goto L39
            IL1Iii(r6)
        L39:
            android.animation.LayoutTransition r0 = ILil.p036llL1ii.llI.f3555IL1Iii
            if (r6 == r0) goto L42
            int r0 = ILil.p036llL1ii.llL1ii.transition_layout_save
            r5.setTag(r0, r6)
        L42:
            android.animation.LayoutTransition r6 = ILil.p036llL1ii.llI.f3555IL1Iii
            r5.setLayoutTransition(r6)
            goto L94
        L48:
            r5.setLayoutTransition(r3)
            boolean r6 = ILil.p036llL1ii.llI.f3554I1I
            java.lang.String r0 = "ViewGroupUtilsApi14"
            if (r6 != 0) goto L66
            java.lang.Class<android.view.ViewGroup> r6 = android.view.ViewGroup.class
            java.lang.String r4 = "mLayoutSuppressed"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L5f
            ILil.p036llL1ii.llI.f3556ILil = r6     // Catch: java.lang.NoSuchFieldException -> L5f
            r6.setAccessible(r1)     // Catch: java.lang.NoSuchFieldException -> L5f
            goto L64
        L5f:
            java.lang.String r6 = "Failed to access mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r6)
        L64:
            ILil.p036llL1ii.llI.f3554I1I = r1
        L66:
            java.lang.reflect.Field r6 = ILil.p036llL1ii.llI.f3556ILil
            if (r6 == 0) goto L7f
            boolean r6 = r6.getBoolean(r5)     // Catch: java.lang.IllegalAccessException -> L7a
            if (r6 == 0) goto L78
            java.lang.reflect.Field r1 = ILil.p036llL1ii.llI.f3556ILil     // Catch: java.lang.IllegalAccessException -> L76
            r1.setBoolean(r5, r2)     // Catch: java.lang.IllegalAccessException -> L76
            goto L78
        L76:
            r2 = r6
            goto L7a
        L78:
            r2 = r6
            goto L7f
        L7a:
            java.lang.String r6 = "Failed to get mLayoutSuppressed field by reflection"
            android.util.Log.i(r0, r6)
        L7f:
            if (r2 == 0) goto L84
            r5.requestLayout()
        L84:
            int r6 = ILil.p036llL1ii.llL1ii.transition_layout_save
            java.lang.Object r0 = r5.getTag(r6)
            android.animation.LayoutTransition r0 = (android.animation.LayoutTransition) r0
            if (r0 == 0) goto L94
            r5.setTag(r6, r3)
            r5.setLayoutTransition(r0)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p036llL1ii.llI.ILil(android.view.ViewGroup, boolean):void");
    }
}
