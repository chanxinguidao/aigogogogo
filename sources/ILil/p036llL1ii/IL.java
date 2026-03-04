package ILil.p036llL1ii;

import android.animation.TypeEvaluator;

/* compiled from: FloatArrayEvaluator.java */
/* renamed from: ILil.ll丨L1ii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL implements TypeEvaluator<float[]> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public float[] f3520IL1Iii;

    public IL(float[] fArr) {
        this.f3520IL1Iii = fArr;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public float[] evaluate(float f, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.f3520IL1Iii;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i = 0; i < fArr3.length; i++) {
            float f2 = fArr[i];
            fArr3[i] = f2 + ((fArr2[i] - f2) * f);
        }
        return fArr3;
    }
}
