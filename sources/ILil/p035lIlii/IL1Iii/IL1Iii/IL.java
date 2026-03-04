package ILil.p035lIlii.IL1Iii.IL1Iii;

import ILil.p020IiL.p025iILLL1.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import com.google.android.flexbox.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatorInflaterCompat.java */
/* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* compiled from: AnimatorInflaterCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.I丨L$IL1Iii */
    public static class IL1Iii implements TypeEvaluator<ILil.C0053ILil[]> {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public ILil.C0053ILil[] f3474IL1Iii;

        @Override // android.animation.TypeEvaluator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ILil.C0053ILil[] evaluate(float f, ILil.C0053ILil[] c0053ILilArr, ILil.C0053ILil[] c0053ILilArr2) {
            if (!ILil.ILil(c0053ILilArr, c0053ILilArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!ILil.ILil(this.f3474IL1Iii, c0053ILilArr)) {
                this.f3474IL1Iii = ILil.m1464lLi1LL(c0053ILilArr);
            }
            for (int i = 0; i < c0053ILilArr.length; i++) {
                this.f3474IL1Iii[i].m1466IL(c0053ILilArr[i], c0053ILilArr2[i], f);
            }
            return this.f3474IL1Iii;
        }
    }

    public static Keyframe I1I(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static Animator IL1Iii(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) throws XmlPullParserException, IOException {
        return ILil(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    public static Animator ILL(Context context, Resources resources, Resources.Theme theme, int i, float f) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i);
                    return IL1Iii(context, resources, theme, animation, f);
                } catch (IOException e) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } finally {
            if (animation != null) {
                animation.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
    
        if (r23 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        if (r13 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e1, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        if (r2.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        r1[r14] = (android.animation.Animator) r2.next();
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fd, code lost:
    
        if (r24 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ff, code lost:
    
        r23.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0103, code lost:
    
        r23.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0106, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.animation.Animator ILil(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p035lIlii.IL1Iii.IL1Iii.IL.ILil(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static ObjectAnimator m1711ILl(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m1714Ll1(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    public static PropertyValuesHolder Ilil(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && m1713IiL(i4)) || (z2 && m1713IiL(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i != 2) {
            lLi1LL lli1llIL1Iii = i == 3 ? lLi1LL.IL1Iii() : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
                propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
            } else if (z) {
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : m1713IiL(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m1713IiL(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z2) {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m1713IiL(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
            }
            if (propertyValuesHolderOfInt == null || lli1llIL1Iii == null) {
                return propertyValuesHolderOfInt;
            }
            propertyValuesHolderOfInt.setEvaluator(lli1llIL1Iii);
            return propertyValuesHolderOfInt;
        }
        String string = typedArray.getString(i2);
        String string2 = typedArray.getString(i3);
        ILil.C0053ILil[] c0053ILilArrM1460IL = ILil.m1460IL(string);
        ILil.C0053ILil[] c0053ILilArrM1460IL2 = ILil.m1460IL(string2);
        if (c0053ILilArrM1460IL == null && c0053ILilArrM1460IL2 == null) {
            return null;
        }
        if (c0053ILilArrM1460IL == null) {
            if (c0053ILilArrM1460IL2 != null) {
                return PropertyValuesHolder.ofObject(str, new IL1Iii(), c0053ILilArrM1460IL2);
            }
            return null;
        }
        IL1Iii iL1Iii = new IL1Iii();
        if (c0053ILilArrM1460IL2 == null) {
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, iL1Iii, c0053ILilArrM1460IL);
        } else {
            if (!ILil.ILil(c0053ILilArrM1460IL, c0053ILilArrM1460IL2)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, iL1Iii, c0053ILilArrM1460IL, c0053ILilArrM1460IL2);
        }
        return propertyValuesHolderOfObject;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1712IL(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1713IiL(int i) {
        return i >= 28 && i <= 31;
    }

    public static PropertyValuesHolder Lil(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolderOfKeyframe = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = m1716iILLL1(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe keyframeM1717lIiI = m1717lIiI(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i, xmlPullParser);
                if (keyframeM1717lIiI != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM1717lIiI);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), I1I(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, I1I(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i2 = 0; i2 < size; i2++) {
                Keyframe keyframe3 = keyframeArr[i2];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i2 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i3 = size - 1;
                        if (i2 == i3) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i4 = i2;
                            for (int i5 = i2 + 1; i5 < i3 && keyframeArr[i5].getFraction() < 0.0f; i5++) {
                                i4 = i5;
                            }
                            m1712IL(keyframeArr, keyframeArr[i4 + 1].getFraction() - keyframeArr[i2 - 1].getFraction(), i2, i4);
                        }
                    }
                }
            }
            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i == 3) {
                propertyValuesHolderOfKeyframe.setEvaluator(lLi1LL.IL1Iii());
            }
        }
        return propertyValuesHolderOfKeyframe;
    }

    public static PropertyValuesHolder[] LlLI1(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f884L11I);
                    String strM1512L11I = IiL.m1512L11I(typedArrayILL, xmlPullParser, "propertyName", 3);
                    int iM1513iILLL1 = IiL.m1513iILLL1(typedArrayILL, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderLil = Lil(context, resources, theme, xmlPullParser, strM1512L11I, iM1513iILLL1);
                    if (propertyValuesHolderLil == null) {
                        propertyValuesHolderLil = Ilil(typedArrayILL, iM1513iILLL1, 0, 1, strM1512L11I);
                    }
                    if (propertyValuesHolderLil != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderLil);
                    }
                    typedArrayILL.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i = 0; i < size; i++) {
                propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
            }
        }
        return propertyValuesHolderArr;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static ValueAnimator m1714Ll1(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f885iILLL1);
        TypedArray typedArrayILL2 = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.ILL);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m1719llL1ii(valueAnimator, typedArrayILL, typedArrayILL2, f, xmlPullParser);
        int iM1510IiL = IiL.m1510IiL(typedArrayILL, xmlPullParser, "interpolator", 0, 0);
        if (iM1510IiL > 0) {
            valueAnimator.setInterpolator(I1I.ILil(context, iM1510IiL));
        }
        typedArrayILL.recycle();
        if (typedArrayILL2 != null) {
            typedArrayILL2.recycle();
        }
        return valueAnimator;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Animator m1715L11I(Context context, int i) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i) : m1721il(context, context.getResources(), context.getTheme(), i);
    }

    public static void iIi1(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f3 = length / (iMin - 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i2)).floatValue(), fArr3, null);
            fArr[i] = fArr3[0];
            fArr2[i] = fArr3[1];
            f2 += f3;
            int i3 = i2 + 1;
            if (i3 < arrayList.size() && f2 > ((Float) arrayList.get(i3)).floatValue()) {
                pathMeasure2.nextContour();
                i2 = i3;
            }
            i++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat2);
        } else if (propertyValuesHolderOfFloat2 == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat);
        } else {
            objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m1716iILLL1(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f887il);
        int i = 0;
        TypedValue typedValueM1511Ll1 = IiL.m1511Ll1(typedArrayILL, xmlPullParser, "value", 0);
        if ((typedValueM1511Ll1 != null) && m1713IiL(typedValueM1511Ll1.type)) {
            i = 3;
        }
        typedArrayILL.recycle();
        return i;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static Keyframe m1717lIiI(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f887il);
        float fM1514lLi1LL = IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM1511Ll1 = IiL.m1511Ll1(typedArrayILL, xmlPullParser, "value", 0);
        boolean z = typedValueM1511Ll1 != null;
        if (i == 4) {
            i = (z && m1713IiL(typedValueM1511Ll1.type)) ? 3 : 0;
        }
        Keyframe keyframeOfInt = z ? i != 0 ? (i == 1 || i == 3) ? Keyframe.ofInt(fM1514lLi1LL, IiL.m1513iILLL1(typedArrayILL, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(fM1514lLi1LL, IiL.m1514lLi1LL(typedArrayILL, xmlPullParser, "value", 0, 0.0f)) : i == 0 ? Keyframe.ofFloat(fM1514lLi1LL) : Keyframe.ofInt(fM1514lLi1LL);
        int iM1510IiL = IiL.m1510IiL(typedArrayILL, xmlPullParser, "interpolator", 1, 0);
        if (iM1510IiL > 0) {
            keyframeOfInt.setInterpolator(I1I.ILil(context, iM1510IiL));
        }
        typedArrayILL.recycle();
        return keyframeOfInt;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public static void m1718lIlii(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM1512L11I = IiL.m1512L11I(typedArray, xmlPullParser, "pathData", 1);
        if (strM1512L11I == null) {
            objectAnimator.setPropertyName(IiL.m1512L11I(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM1512L11I2 = IiL.m1512L11I(typedArray, xmlPullParser, "propertyXName", 2);
        String strM1512L11I3 = IiL.m1512L11I(typedArray, xmlPullParser, "propertyYName", 3);
        if (i != 2) {
        }
        if (strM1512L11I2 != null || strM1512L11I3 != null) {
            iIi1(ILil.Ilil(strM1512L11I), objectAnimator, f * 0.5f, strM1512L11I2, strM1512L11I3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m1719llL1ii(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long jM1513iILLL1 = IiL.m1513iILLL1(typedArray, xmlPullParser, "duration", 1, 300);
        long jM1513iILLL12 = IiL.m1513iILLL1(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM1513iILLL1 = IiL.m1513iILLL1(typedArray, xmlPullParser, "valueType", 7, 4);
        if (IiL.m1515il(xmlPullParser, "valueFrom") && IiL.m1515il(xmlPullParser, "valueTo")) {
            if (iM1513iILLL1 == 4) {
                iM1513iILLL1 = m1720lLi1LL(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderIlil = Ilil(typedArray, iM1513iILLL1, 5, 6, BuildConfig.FLAVOR);
            if (propertyValuesHolderIlil != null) {
                valueAnimator.setValues(propertyValuesHolderIlil);
            }
        }
        valueAnimator.setDuration(jM1513iILLL1);
        valueAnimator.setStartDelay(jM1513iILLL12);
        valueAnimator.setRepeatCount(IiL.m1513iILLL1(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(IiL.m1513iILLL1(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m1718lIlii(valueAnimator, typedArray2, iM1513iILLL1, f, xmlPullParser);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m1720lLi1LL(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        boolean z = typedValuePeekValue != null;
        int i3 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i2);
        boolean z2 = typedValuePeekValue2 != null;
        return ((z && m1713IiL(i3)) || (z2 && m1713IiL(z2 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static Animator m1721il(Context context, Resources resources, Resources.Theme theme, int i) throws Resources.NotFoundException {
        return ILL(context, resources, theme, i, 1.0f);
    }
}
