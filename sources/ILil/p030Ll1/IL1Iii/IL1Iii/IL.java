package ILil.p030Ll1.IL1Iii.IL1Iii;

import android.view.animation.Interpolator;

/* compiled from: LookupTableInterpolator.java */
/* renamed from: ILil.Ll丨1.IL1Iii.IL1Iii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IL implements Interpolator {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final float[] f3421IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final float f3422ILil;

    public IL(float[] fArr) {
        this.f3421IL1Iii = fArr;
        this.f3422ILil = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f3421IL1Iii;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f3422ILil;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.f3421IL1Iii;
        return fArr2[iMin] + (f3 * (fArr2[iMin + 1] - fArr2[iMin]));
    }
}
