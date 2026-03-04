package ILil.p020IiL.p025iILLL1;

import ILil.Ilil.lIlii;
import ILil.p020IiL.ILL.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.I1I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: TypefaceCompatApi24Impl.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL extends L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public static final Constructor f3296I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public static final Class f3297ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static final Method f3298Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final Method f806IL;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f3296I1I = constructor;
        f3297ILil = cls;
        f806IL = method2;
        f3298Ilil = method;
    }

    public static boolean ILL(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f806IL.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static Object m1485ILl() {
        try {
            return f3296I1I.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static Typeface m1486Ll1(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f3297ILil, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f3298Ilil.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m1487lIiI() {
        Method method = f806IL;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    @Override // ILil.p020IiL.p025iILLL1.L11I
    public Typeface I1I(Context context, CancellationSignal cancellationSignal, ILil.iILLL1[] iilll1Arr, int i) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objM1485ILl = m1485ILl();
        if (objM1485ILl == null) {
            return null;
        }
        lIlii lilii = new lIlii();
        for (ILil.iILLL1 iilll1 : iilll1Arr) {
            Uri uriI1I = iilll1.I1I();
            ByteBuffer byteBufferM1490lLi1LL = (ByteBuffer) lilii.get(uriI1I);
            if (byteBufferM1490lLi1LL == null) {
                byteBufferM1490lLi1LL = C0125il.m1490lLi1LL(context, cancellationSignal, uriI1I);
                lilii.put(uriI1I, byteBufferM1490lLi1LL);
            }
            if (byteBufferM1490lLi1LL == null || !ILL(objM1485ILl, byteBufferM1490lLi1LL, iilll1.ILil(), iilll1.m1209IL(), iilll1.Ilil())) {
                return null;
            }
        }
        Typeface typefaceM1486Ll1 = m1486Ll1(objM1485ILl);
        if (typefaceM1486Ll1 == null) {
            return null;
        }
        return Typeface.create(typefaceM1486Ll1, i);
    }

    @Override // ILil.p020IiL.p025iILLL1.L11I
    public Typeface ILil(Context context, I1I.ILil iLil, Resources resources, int i) {
        Object objM1485ILl = m1485ILl();
        if (objM1485ILl == null) {
            return null;
        }
        for (I1I.C0054I1I c0054i1i : iLil.IL1Iii()) {
            ByteBuffer byteBufferILil = C0125il.ILil(context, resources, c0054i1i.ILil());
            if (byteBufferILil == null || !ILL(objM1485ILl, byteBufferILil, c0054i1i.I1I(), c0054i1i.Ilil(), c0054i1i.m1498lLi1LL())) {
                return null;
            }
        }
        return m1486Ll1(objM1485ILl);
    }
}
