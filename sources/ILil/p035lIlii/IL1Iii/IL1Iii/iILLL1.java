package ILil.p035lIlii.IL1Iii.IL1Iii;

import ILil.p020IiL.p025iILLL1.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PathInterpolatorCompat.java */
/* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 implements Interpolator {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public float[] f3495IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public float[] f3496ILil;

    public iILLL1(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public final void I1I(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        ILil(path);
    }

    public final void IL1Iii(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        ILil(path);
    }

    public final void ILil(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int iMin = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (iMin <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.f3495IL1Iii = new float[iMin];
        this.f3496ILil = new float[iMin];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < iMin; i2++) {
            pathMeasure.getPosTan((i2 * length) / (iMin - 1), fArr, null);
            this.f3495IL1Iii[i2] = fArr[0];
            this.f3496ILil[i2] = fArr[1];
        }
        if (Math.abs(this.f3495IL1Iii[0]) <= 1.0E-5d && Math.abs(this.f3496ILil[0]) <= 1.0E-5d) {
            int i3 = iMin - 1;
            if (Math.abs(this.f3495IL1Iii[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f3496ILil[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < iMin) {
                    float[] fArr2 = this.f3495IL1Iii;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.f3495IL1Iii[0]);
        sb.append(",");
        sb.append(this.f3496ILil[0]);
        sb.append(" end:");
        int i6 = iMin - 1;
        sb.append(this.f3495IL1Iii[i6]);
        sb.append(",");
        sb.append(this.f3496ILil[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1743IL(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (IiL.m1515il(xmlPullParser, "pathData")) {
            String strM1512L11I = IiL.m1512L11I(typedArray, xmlPullParser, "pathData", 4);
            Path pathIlil = ILil.Ilil(strM1512L11I);
            if (pathIlil != null) {
                ILil(pathIlil);
                return;
            }
            throw new InflateException("The path is null, which is created from " + strM1512L11I);
        }
        if (!IiL.m1515il(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        }
        if (!IiL.m1515il(xmlPullParser, "controlY1")) {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
        float fM1514lLi1LL = IiL.m1514lLi1LL(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
        float fM1514lLi1LL2 = IiL.m1514lLi1LL(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
        boolean zM1515il = IiL.m1515il(xmlPullParser, "controlX2");
        if (zM1515il != IiL.m1515il(xmlPullParser, "controlY2")) {
            throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
        }
        if (zM1515il) {
            IL1Iii(fM1514lLi1LL, fM1514lLi1LL2, IiL.m1514lLi1LL(typedArray, xmlPullParser, "controlX2", 2, 0.0f), IiL.m1514lLi1LL(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
        } else {
            I1I(fM1514lLi1LL, fM1514lLi1LL2);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f3495IL1Iii.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f3495IL1Iii[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f3495IL1Iii;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f3496ILil[i];
        }
        float f3 = (f - fArr[i]) / f2;
        float[] fArr2 = this.f3496ILil;
        float f4 = fArr2[i];
        return f4 + (f3 * (fArr2[length] - f4));
    }

    public iILLL1(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, IL1Iii.f883Ll1);
        m1743IL(typedArrayILL, xmlPullParser);
        typedArrayILL.recycle();
    }
}
