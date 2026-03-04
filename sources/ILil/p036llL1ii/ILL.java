package ILil.p036llL1ii;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;

/* compiled from: GhostViewUtils.java */
/* loaded from: classes.dex */
public class ILL {
    public static iILLL1 IL1Iii(View view, ViewGroup viewGroup, Matrix matrix) {
        return Build.VERSION.SDK_INT == 28 ? L11I.ILil(view, viewGroup, matrix) : C0135il.ILil(view, viewGroup, matrix);
    }

    public static void ILil(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT == 28) {
            L11I.m1764lLi1LL(view);
        } else {
            C0135il.m1779lLi1LL(view);
        }
    }
}
