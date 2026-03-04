package ILil.p020IiL.p027lLi1LL.I1I;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: GradientColorInflaterCompat.java */
/* renamed from: ILil.I丨iL.l丨Li1LL.I1I.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public final class IL {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        return new ILil.p020IiL.p027lLi1LL.I1I.IL.IL1Iii(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ILil.p020IiL.p027lLi1LL.I1I.IL.IL1Iii I1I(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r10.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r10.next()
            if (r3 == r1) goto L81
            int r5 = r10.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L81
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r10.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = ILil.p020IiL.IL.GradientColorItem
            android.content.res.TypedArray r3 = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(r9, r12, r11, r3)
            int r5 = ILil.p020IiL.IL.GradientColorItem_android_color
            boolean r6 = r3.hasValue(r5)
            int r7 = ILil.p020IiL.IL.GradientColorItem_android_offset
            boolean r8 = r3.hasValue(r7)
            if (r6 == 0) goto L66
            if (r8 == 0) goto L66
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            r6 = 0
            float r6 = r3.getFloat(r7, r6)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L66:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r10 = r10.getPositionDescription()
            r11.append(r10)
            java.lang.String r10 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L81:
            int r9 = r4.size()
            if (r9 <= 0) goto L8d
            ILil.I丨iL.l丨Li1LL.I1I.I丨L$IL1Iii r9 = new ILil.I丨iL.l丨Li1LL.I1I.I丨L$IL1Iii
            r9.<init>(r4, r2)
            return r9
        L8d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p020IiL.p027lLi1LL.I1I.IL.I1I(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):ILil.I丨iL.l丨Li1LL.I1I.I丨L$IL1Iii");
    }

    public static IL1Iii IL1Iii(IL1Iii iL1Iii, int i, int i2, boolean z, int i3) {
        return iL1Iii != null ? iL1Iii : z ? new IL1Iii(i, i3, i2) : new IL1Iii(i, i2);
    }

    public static Shader ILil(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p020IiL.IL.GradientColor);
        float fM1514lLi1LL = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "startX", ILil.p020IiL.IL.GradientColor_android_startX, 0.0f);
        float fM1514lLi1LL2 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "startY", ILil.p020IiL.IL.GradientColor_android_startY, 0.0f);
        float fM1514lLi1LL3 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "endX", ILil.p020IiL.IL.GradientColor_android_endX, 0.0f);
        float fM1514lLi1LL4 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "endY", ILil.p020IiL.IL.GradientColor_android_endY, 0.0f);
        float fM1514lLi1LL5 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "centerX", ILil.p020IiL.IL.GradientColor_android_centerX, 0.0f);
        float fM1514lLi1LL6 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "centerY", ILil.p020IiL.IL.GradientColor_android_centerY, 0.0f);
        int iM1513iILLL1 = IiL.m1513iILLL1(typedArrayILL, xmlPullParser, "type", ILil.p020IiL.IL.GradientColor_android_type, 0);
        int iILil = IiL.ILil(typedArrayILL, xmlPullParser, "startColor", ILil.p020IiL.IL.GradientColor_android_startColor, 0);
        boolean zM1515il = IiL.m1515il(xmlPullParser, "centerColor");
        int iILil2 = IiL.ILil(typedArrayILL, xmlPullParser, "centerColor", ILil.p020IiL.IL.GradientColor_android_centerColor, 0);
        int iILil3 = IiL.ILil(typedArrayILL, xmlPullParser, "endColor", ILil.p020IiL.IL.GradientColor_android_endColor, 0);
        int iM1513iILLL12 = IiL.m1513iILLL1(typedArrayILL, xmlPullParser, "tileMode", ILil.p020IiL.IL.GradientColor_android_tileMode, 0);
        float fM1514lLi1LL7 = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "gradientRadius", ILil.p020IiL.IL.GradientColor_android_gradientRadius, 0.0f);
        typedArrayILL.recycle();
        IL1Iii IL1Iii2 = IL1Iii(I1I(resources, xmlPullParser, attributeSet, theme), iILil, iILil3, zM1515il, iILil2);
        if (iM1513iILLL1 != 1) {
            return iM1513iILLL1 != 2 ? new LinearGradient(fM1514lLi1LL, fM1514lLi1LL2, fM1514lLi1LL3, fM1514lLi1LL4, IL1Iii2.f3317IL1Iii, IL1Iii2.f3318ILil, m1508IL(iM1513iILLL12)) : new SweepGradient(fM1514lLi1LL5, fM1514lLi1LL6, IL1Iii2.f3317IL1Iii, IL1Iii2.f3318ILil);
        }
        if (fM1514lLi1LL7 > 0.0f) {
            return new RadialGradient(fM1514lLi1LL5, fM1514lLi1LL6, fM1514lLi1LL7, IL1Iii2.f3317IL1Iii, IL1Iii2.f3318ILil, m1508IL(iM1513iILLL12));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Shader.TileMode m1508IL(int i) {
        return i != 1 ? i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    /* compiled from: GradientColorInflaterCompat.java */
    /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.I丨L$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int[] f3317IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final float[] f3318ILil;

        public IL1Iii(List<Integer> list, List<Float> list2) {
            int size = list.size();
            this.f3317IL1Iii = new int[size];
            this.f3318ILil = new float[size];
            for (int i = 0; i < size; i++) {
                this.f3317IL1Iii[i] = list.get(i).intValue();
                this.f3318ILil[i] = list2.get(i).floatValue();
            }
        }

        public IL1Iii(int i, int i2) {
            this.f3317IL1Iii = new int[]{i, i2};
            this.f3318ILil = new float[]{0.0f, 1.0f};
        }

        public IL1Iii(int i, int i2, int i3) {
            this.f3317IL1Iii = new int[]{i, i2, i3};
            this.f3318ILil = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
