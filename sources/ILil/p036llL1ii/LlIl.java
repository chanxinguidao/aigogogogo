package ILil.p036llL1ii;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: ViewUtilsApi29.java */
/* renamed from: ILil.ll丨L1ii.LlIl丨, reason: invalid class name */
/* loaded from: classes.dex */
public class LlIl extends L11 {
    @Override // ILil.p036llL1ii.LIll, ILil.p036llL1ii.IIiI
    public float I1I(View view) {
        return view.getTransitionAlpha();
    }

    @Override // ILil.p036llL1ii.C0133ill, ILil.p036llL1ii.IIiI
    public void Ilil(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // ILil.p036llL1ii.L11, ILil.p036llL1ii.IIiI
    /* renamed from: I丨iL */
    public void mo1747IiL(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // ILil.p036llL1ii.C0133ill, ILil.p036llL1ii.IIiI
    /* renamed from: L丨1丨1丨I */
    public void mo1748L11I(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // ILil.p036llL1ii.LIll, ILil.p036llL1ii.IIiI
    /* renamed from: iI丨LLL1 */
    public void mo1749iILLL1(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // ILil.p036llL1ii.C0067, ILil.p036llL1ii.IIiI
    /* renamed from: l丨Li1LL */
    public void mo1750lLi1LL(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // ILil.p036llL1ii.C0133ill, ILil.p036llL1ii.IIiI
    /* renamed from: 丨il */
    public void mo1751il(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
