package ILil.p036llL1ii;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: ViewUtilsApi21.java */
/* renamed from: ILil.ll丨L1ii.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0133ill extends LIll {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f945IiL = true;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean f946L11I = true;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean f947iILLL1 = true;

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    public void Ilil(View view, Matrix matrix) {
        if (f947iILLL1) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f947iILLL1 = false;
            }
        }
    }

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    /* renamed from: L丨1丨1丨I */
    public void mo1748L11I(View view, Matrix matrix) {
        if (f945IiL) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f945IiL = false;
            }
        }
    }

    @Override // ILil.p036llL1ii.IIiI
    @SuppressLint({"NewApi"})
    /* renamed from: 丨il */
    public void mo1751il(View view, Matrix matrix) {
        if (f946L11I) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f946L11I = false;
            }
        }
    }
}
