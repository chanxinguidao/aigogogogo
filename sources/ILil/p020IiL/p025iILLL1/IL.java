package ILil.p020IiL.p025iILLL1;

import ILil.p020IiL.ILL.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.I1I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: TypefaceCompatApi21Impl.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public static Constructor f3292I1I = null;

    /* renamed from: ILil, reason: collision with root package name */
    public static Class f3293ILil = null;

    /* renamed from: Ilil, reason: collision with root package name */
    public static Method f3294Ilil = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Method f798IL = null;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f799lLi1LL = false;

    public static boolean ILL(Object obj, String str, int i, boolean z) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        m1467ILl();
        try {
            return ((Boolean) f798IL.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1467ILl() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f799lLi1LL) {
            return;
        }
        f799lLi1LL = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f3292I1I = constructor;
        f3293ILil = cls;
        f798IL = method2;
        f3294Ilil = method;
    }

    public static Object Lil() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        m1467ILl();
        try {
            return f3292I1I.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static Typeface m1468Ll1(Object obj) throws NoSuchMethodException, ClassNotFoundException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        m1467ILl();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f3293ILil, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f3294Ilil.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // ILil.p020IiL.p025iILLL1.L11I
    public Typeface I1I(Context context, CancellationSignal cancellationSignal, ILil.iILLL1[] iilll1Arr, int i) throws IOException {
        if (iilll1Arr.length < 1) {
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
                File fileM1469lIiI = m1469lIiI(parcelFileDescriptorOpenFileDescriptor);
                if (fileM1469lIiI != null && fileM1469lIiI.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM1469lIiI);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceM1473IL = super.m1473IL(context, fileInputStream);
                    fileInputStream.close();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return typefaceM1473IL;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // ILil.p020IiL.p025iILLL1.L11I
    public Typeface ILil(Context context, I1I.ILil iLil, Resources resources, int i) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Object objLil = Lil();
        for (I1I.C0054I1I c0054i1i : iLil.IL1Iii()) {
            File fileIlil = C0125il.Ilil(context);
            if (fileIlil == null) {
                return null;
            }
            try {
                if (!C0125il.I1I(fileIlil, resources, c0054i1i.ILil())) {
                    return null;
                }
                if (!ILL(objLil, fileIlil.getPath(), c0054i1i.Ilil(), c0054i1i.m1498lLi1LL())) {
                    return null;
                }
                fileIlil.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileIlil.delete();
            }
        }
        return m1468Ll1(objLil);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final File m1469lIiI(ParcelFileDescriptor parcelFileDescriptor) throws ErrnoException {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }
}
