package ILil.p020IiL.p027lLi1LL.I1I;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: FontResourcesParserCompat.java */
/* loaded from: classes.dex */
public class I1I {

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.I1I$I1I, reason: collision with other inner class name */
    public static final class C0054I1I {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f3306I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final String f3307IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3308ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3309Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public String f807IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f808lLi1LL;

        public C0054I1I(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f3307IL1Iii = str;
            this.f3308ILil = i;
            this.f3306I1I = z;
            this.f807IL = str2;
            this.f3309Ilil = i2;
            this.f808lLi1LL = i3;
        }

        public int I1I() {
            return this.f3309Ilil;
        }

        public String IL1Iii() {
            return this.f3307IL1Iii;
        }

        public int ILil() {
            return this.f808lLi1LL;
        }

        public int Ilil() {
            return this.f3308ILil;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public String m1497IL() {
            return this.f807IL;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m1498lLi1LL() {
            return this.f3306I1I;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    public interface IL1Iii {
    }

    /* compiled from: FontResourcesParserCompat.java */
    public static final class ILil implements IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final C0054I1I[] f3310IL1Iii;

        public ILil(C0054I1I[] c0054i1iArr) {
            this.f3310IL1Iii = c0054i1iArr;
        }

        public C0054I1I[] IL1Iii() {
            return this.f3310IL1Iii;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: ILil.I丨iL.l丨Li1LL.I1I.I1I$I丨L, reason: invalid class name */
    public static final class IL implements IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3311I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ILil.p020IiL.ILL.IL1Iii f3312IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f3313ILil;

        public IL(ILil.p020IiL.ILL.IL1Iii iL1Iii, int i, int i2) {
            this.f3312IL1Iii = iL1Iii;
            this.f3311I1I = i;
            this.f3313ILil = i2;
        }

        public int I1I() {
            return this.f3313ILil;
        }

        public int IL1Iii() {
            return this.f3311I1I;
        }

        public ILil.p020IiL.ILL.IL1Iii ILil() {
            return this.f3312IL1Iii;
        }
    }

    public static List<List<byte[]>> I1I(Resources resources, int i) throws Resources.NotFoundException {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (IL1Iii(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(m1494IiL(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m1494IiL(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static int IL1Iii(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    public static IL1Iii ILil(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m1493IL(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static IL1Iii Ilil(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), ILil.p020IiL.IL.FontFamily);
        String string = typedArrayObtainAttributes.getString(ILil.p020IiL.IL.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(ILil.p020IiL.IL.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(ILil.p020IiL.IL.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(ILil.p020IiL.IL.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(ILil.p020IiL.IL.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(ILil.p020IiL.IL.FontFamily_fontProviderFetchTimeout, 500);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m1495iILLL1(xmlPullParser);
            }
            return new IL(new ILil.p020IiL.ILL.IL1Iii(string, string2, string3, I1I(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m1496lLi1LL(xmlPullParser, resources));
                } else {
                    m1495iILLL1(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ILil((C0054I1I[]) arrayList.toArray(new C0054I1I[arrayList.size()]));
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m1493IL(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return Ilil(xmlPullParser, resources);
        }
        m1495iILLL1(xmlPullParser);
        return null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static List<byte[]> m1494IiL(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1495iILLL1(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static C0054I1I m1496lLi1LL(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), ILil.p020IiL.IL.FontFamilyFont);
        int i = ILil.p020IiL.IL.FontFamilyFont_fontWeight;
        if (!typedArrayObtainAttributes.hasValue(i)) {
            i = ILil.p020IiL.IL.FontFamilyFont_android_fontWeight;
        }
        int i2 = typedArrayObtainAttributes.getInt(i, 400);
        int i3 = ILil.p020IiL.IL.FontFamilyFont_fontStyle;
        if (!typedArrayObtainAttributes.hasValue(i3)) {
            i3 = ILil.p020IiL.IL.FontFamilyFont_android_fontStyle;
        }
        boolean z = 1 == typedArrayObtainAttributes.getInt(i3, 0);
        int i4 = ILil.p020IiL.IL.FontFamilyFont_ttcIndex;
        if (!typedArrayObtainAttributes.hasValue(i4)) {
            i4 = ILil.p020IiL.IL.FontFamilyFont_android_ttcIndex;
        }
        int i5 = ILil.p020IiL.IL.FontFamilyFont_fontVariationSettings;
        if (!typedArrayObtainAttributes.hasValue(i5)) {
            i5 = ILil.p020IiL.IL.FontFamilyFont_android_fontVariationSettings;
        }
        String string = typedArrayObtainAttributes.getString(i5);
        int i6 = typedArrayObtainAttributes.getInt(i4, 0);
        int i7 = ILil.p020IiL.IL.FontFamilyFont_font;
        if (!typedArrayObtainAttributes.hasValue(i7)) {
            i7 = ILil.p020IiL.IL.FontFamilyFont_android_font;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i7, 0);
        String string2 = typedArrayObtainAttributes.getString(i7);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m1495iILLL1(xmlPullParser);
        }
        return new C0054I1I(string2, i2, z, string, i6, resourceId);
    }
}
