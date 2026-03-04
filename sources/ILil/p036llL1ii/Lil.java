package ILil.p036llL1ii;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* compiled from: PathProperty.java */
/* loaded from: classes.dex */
public class Lil<T> extends Property<T, Float> {

    /* renamed from: I1I, reason: collision with root package name */
    public final float f3525I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Property<T, PointF> f3526IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final PathMeasure f3527ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final PointF f3528Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final float[] f938IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f939lLi1LL;

    public Lil(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f938IL = new float[2];
        this.f3528Ilil = new PointF();
        this.f3526IL1Iii = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f3527ILil = pathMeasure;
        this.f3525I1I = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.f939lLi1LL);
    }

    @Override // android.util.Property
    /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public void set(T t, Float f) {
        this.f939lLi1LL = f.floatValue();
        this.f3527ILil.getPosTan(this.f3525I1I * f.floatValue(), this.f938IL, null);
        PointF pointF = this.f3528Ilil;
        float[] fArr = this.f938IL;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f3526IL1Iii.set(t, pointF);
    }
}
