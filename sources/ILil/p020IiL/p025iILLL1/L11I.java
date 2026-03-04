package ILil.p020IiL.p025iILLL1;

import ILil.p020IiL.ILL.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.I1I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: TypefaceCompatBaseImpl.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ConcurrentHashMap<Long, I1I.ILil> f3295IL1Iii = new ConcurrentHashMap<>();

    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: ILil.I丨iL.iI丨LLL1.L丨1丨1丨I$I1I */
    public interface I1I<T> {
        int IL1Iii(T t);

        boolean ILil(T t);
    }

    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: ILil.I丨iL.iI丨LLL1.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements I1I<ILil.iILLL1> {
        public IL1Iii(L11I l11i) {
        }

        @Override // ILil.p020IiL.p025iILLL1.L11I.I1I
        /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public int IL1Iii(ILil.iILLL1 iilll1) {
            return iilll1.m1209IL();
        }

        @Override // ILil.p020IiL.p025iILLL1.L11I.I1I
        /* renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean ILil(ILil.iILLL1 iilll1) {
            return iilll1.Ilil();
        }
    }

    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: ILil.I丨iL.iI丨LLL1.L丨1丨1丨I$ILil */
    public class ILil implements I1I<I1I.C0054I1I> {
        public ILil(L11I l11i) {
        }

        @Override // ILil.p020IiL.p025iILLL1.L11I.I1I
        /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public int IL1Iii(I1I.C0054I1I c0054i1i) {
            return c0054i1i.Ilil();
        }

        @Override // ILil.p020IiL.p025iILLL1.L11I.I1I
        /* renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public boolean ILil(I1I.C0054I1I c0054i1i) {
            return c0054i1i.m1498lLi1LL();
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static <T> T m1471iILLL1(T[] tArr, int i, I1I<T> i1i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(i1i.IL1Iii(t2) - i2) * 2) + (i1i.ILil(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static long m1472il(Typeface typeface) throws NoSuchFieldException {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    public Typeface I1I(Context context, CancellationSignal cancellationSignal, ILil.iILLL1[] iilll1Arr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (iilll1Arr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(m1474IiL(iilll1Arr, i).I1I());
            try {
                Typeface typefaceM1473IL = m1473IL(context, inputStreamOpenInputStream);
                C0125il.IL1Iii(inputStreamOpenInputStream);
                return typefaceM1473IL;
            } catch (IOException unused) {
                C0125il.IL1Iii(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                C0125il.IL1Iii(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void IL1Iii(Typeface typeface, I1I.ILil iLil) throws NoSuchFieldException {
        long jM1472il = m1472il(typeface);
        if (jM1472il != 0) {
            this.f3295IL1Iii.put(Long.valueOf(jM1472il), iLil);
        }
    }

    public Typeface ILil(Context context, I1I.ILil iLil, Resources resources, int i) throws NoSuchFieldException {
        I1I.C0054I1I c0054i1iM1476lLi1LL = m1476lLi1LL(iLil, i);
        if (c0054i1iM1476lLi1LL == null) {
            return null;
        }
        Typeface typefaceM1442IL = ILil.p020IiL.p025iILLL1.I1I.m1442IL(context, resources, c0054i1iM1476lLi1LL.ILil(), c0054i1iM1476lLi1LL.IL1Iii(), i);
        IL1Iii(typefaceM1442IL, iLil);
        return typefaceM1442IL;
    }

    public Typeface Ilil(Context context, Resources resources, int i, String str, int i2) {
        File fileIlil = C0125il.Ilil(context);
        if (fileIlil == null) {
            return null;
        }
        try {
            if (C0125il.I1I(fileIlil, resources, i)) {
                return Typeface.createFromFile(fileIlil.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileIlil.delete();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public Typeface m1473IL(Context context, InputStream inputStream) {
        File fileIlil = C0125il.Ilil(context);
        if (fileIlil == null) {
            return null;
        }
        try {
            if (C0125il.m1488IL(fileIlil, inputStream)) {
                return Typeface.createFromFile(fileIlil.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileIlil.delete();
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ILil.iILLL1 m1474IiL(ILil.iILLL1[] iilll1Arr, int i) {
        return (ILil.iILLL1) m1471iILLL1(iilll1Arr, i, new IL1Iii(this));
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public I1I.ILil m1475L11I(Typeface typeface) throws NoSuchFieldException {
        long jM1472il = m1472il(typeface);
        if (jM1472il == 0) {
            return null;
        }
        return this.f3295IL1Iii.get(Long.valueOf(jM1472il));
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I1I.C0054I1I m1476lLi1LL(I1I.ILil iLil, int i) {
        return (I1I.C0054I1I) m1471iILLL1(iLil.IL1Iii(), i, new ILil(this));
    }
}
