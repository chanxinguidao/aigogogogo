package ILil.ILil.p015lIlii;

import android.os.Build;
import android.view.View;

/* compiled from: TooltipCompat.java */
/* renamed from: ILil.ILil.lI丨lii.L丨1l, reason: invalid class name */
/* loaded from: classes.dex */
public class L1l {
    public static void IL1Iii(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
        } else {
            iILLl.m1028lLi1LL(view, charSequence);
        }
    }
}
