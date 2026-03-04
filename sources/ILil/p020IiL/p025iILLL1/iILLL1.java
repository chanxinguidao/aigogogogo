package ILil.p020IiL.p025iILLL1;

import ILil.p020IiL.ILL.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.I1I;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: TypefaceCompatApi26Impl.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends IL {
    public final Method ILL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final Constructor f800IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final Method f801Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Method f802L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Class f803iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final Method f804lIiI;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final Method f805il;

    public iILLL1() throws NoSuchMethodException, SecurityException {
        Method methodLlliI;
        Constructor constructorM14841;
        Method methodM1482lL;
        Method methodI11L;
        Method methodM1479LlLLL;
        Method methodI11li1;
        Class cls = null;
        try {
            Class clsM1483l = m1483l();
            constructorM14841 = m14841(clsM1483l);
            methodM1482lL = m1482lL(clsM1483l);
            methodI11L = I11L(clsM1483l);
            methodM1479LlLLL = m1479LlLLL(clsM1483l);
            methodI11li1 = I11li1(clsM1483l);
            methodLlliI = llliI(clsM1483l);
            cls = clsM1483l;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            methodLlliI = null;
            constructorM14841 = null;
            methodM1482lL = null;
            methodI11L = null;
            methodM1479LlLLL = null;
            methodI11li1 = null;
        }
        this.f803iILLL1 = cls;
        this.f800IiL = constructorM14841;
        this.f802L11I = methodM1482lL;
        this.f805il = methodI11L;
        this.ILL = methodM1479LlLLL;
        this.f801Ll1 = methodI11li1;
        this.f804lIiI = methodLlliI;
    }

    private Object Lil() {
        try {
            return this.f800IiL.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method I11L(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method I11li1(Class cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    @Override // ILil.p020IiL.p025iILLL1.IL, ILil.p020IiL.p025iILLL1.L11I
    public Typeface I1I(Context context, CancellationSignal cancellationSignal, ILil.iILLL1[] iilll1Arr, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Typeface typefaceMo1470Ll1;
        if (iilll1Arr.length < 1) {
            return null;
        }
        if (iIlLiL()) {
            Map<Uri, ByteBuffer> mapM1206L11I = ILil.m1206L11I(context, iilll1Arr, cancellationSignal);
            Object objLil = Lil();
            if (objLil == null) {
                return null;
            }
            boolean z = false;
            for (ILil.iILLL1 iilll1 : iilll1Arr) {
                ByteBuffer byteBuffer = mapM1206L11I.get(iilll1.I1I());
                if (byteBuffer != null) {
                    if (!m1480lIlii(objLil, byteBuffer, iilll1.ILil(), iilll1.m1209IL(), iilll1.Ilil() ? 1 : 0)) {
                        LlLI1(objLil);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                LlLI1(objLil);
                return null;
            }
            if (iIi1(objLil) && (typefaceMo1470Ll1 = mo1470Ll1(objLil)) != null) {
                return Typeface.create(typefaceMo1470Ll1, i);
            }
            return null;
        }
        ILil.iILLL1 iilll1M1474IiL = m1474IiL(iilll1Arr, i);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(iilll1M1474IiL.I1I(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(iilll1M1474IiL.m1209IL()).setItalic(iilll1M1474IiL.Ilil()).build();
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return typefaceBuild;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // ILil.p020IiL.p025iILLL1.IL, ILil.p020IiL.p025iILLL1.L11I
    public Typeface ILil(Context context, I1I.ILil iLil, Resources resources, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!iIlLiL()) {
            return super.ILil(context, iLil, resources, i);
        }
        Object objLil = Lil();
        if (objLil == null) {
            return null;
        }
        for (I1I.C0054I1I c0054i1i : iLil.IL1Iii()) {
            if (!m1481llL1ii(context, objLil, c0054i1i.IL1Iii(), c0054i1i.I1I(), c0054i1i.Ilil(), c0054i1i.m1498lLi1LL() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0054i1i.m1497IL()))) {
                LlLI1(objLil);
                return null;
            }
        }
        if (iIi1(objLil)) {
            return mo1470Ll1(objLil);
        }
        return null;
    }

    @Override // ILil.p020IiL.p025iILLL1.L11I
    public Typeface Ilil(Context context, Resources resources, int i, String str, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!iIlLiL()) {
            return super.Ilil(context, resources, i, str, i2);
        }
        Object objLil = Lil();
        if (objLil == null) {
            return null;
        }
        if (!m1481llL1ii(context, objLil, str, 0, -1, -1, null)) {
            LlLI1(objLil);
            return null;
        }
        if (iIi1(objLil)) {
            return mo1470Ll1(objLil);
        }
        return null;
    }

    public final void LlLI1(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f801Ll1.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: Ll丨1 */
    public Typeface mo1470Ll1(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f803iILLL1, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f804lIiI.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public Method m1479LlLLL(Class cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }

    public final boolean iIi1(Object obj) {
        try {
            return ((Boolean) this.ILL.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean iIlLiL() {
        if (this.f802L11I == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f802L11I != null;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m1480lIlii(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f805il.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method llliI(Class cls) throws NoSuchMethodException, SecurityException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m1481llL1ii(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f802L11I.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public Method m1482lL(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public Class m1483l() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Constructor m14841(Class cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }
}
