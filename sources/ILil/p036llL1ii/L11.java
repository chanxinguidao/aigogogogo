package ILil.p036llL1ii;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* compiled from: ViewUtilsApi23.java */
/* renamed from: ILil.ll丨L1ii.L11丨, reason: invalid class name */
/* loaded from: classes.dex */
public class L11 extends C0067 {
    public static boolean ILL = true;

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    /* renamed from: I丨iL */
    public void mo1747IiL(View view, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo1747IiL(view, i);
        } else if (ILL) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                ILL = false;
            }
        }
    }
}
