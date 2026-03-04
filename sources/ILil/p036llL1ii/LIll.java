package ILil.p036llL1ii;

import android.annotation.SuppressLint;
import android.view.View;

/* compiled from: ViewUtilsApi19.java */
/* renamed from: ILil.ll丨L1ii.LI丨丨l丨l, reason: invalid class name */
/* loaded from: classes.dex */
public class LIll extends IIiI {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f937lLi1LL = true;

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    public float I1I(View view) {
        if (f937lLi1LL) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f937lLi1LL = false;
            }
        }
        return view.getAlpha();
    }

    @Override // ILil.p036llL1ii.IIiI
    public void IL1Iii(View view) {
    }

    @Override // ILil.p036llL1ii.IIiI
    /* renamed from: I丨L */
    public void mo1746IL(View view) {
    }

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    /* renamed from: iI丨LLL1 */
    public void mo1749iILLL1(View view, float f) {
        if (f937lLi1LL) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f937lLi1LL = false;
            }
        }
        view.setAlpha(f);
    }
}
