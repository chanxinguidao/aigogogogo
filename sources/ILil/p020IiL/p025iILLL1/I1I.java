package ILil.p020IiL.p025iILLL1;

import ILil.Ilil.LlLI1;
import ILil.p020IiL.ILL.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.I1I;
import ILil.p020IiL.p027lLi1LL.I1I.iILLL1;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;

/* compiled from: TypefaceCompat.java */
/* loaded from: classes.dex */
public class I1I {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final L11I f3277IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final LlLI1<String, Typeface> f3278ILil;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            f3277IL1Iii = new IiL();
        } else if (i >= 26) {
            f3277IL1Iii = new iILLL1();
        } else if (i >= 24 && lLi1LL.m1487lIiI()) {
            f3277IL1Iii = new lLi1LL();
        } else if (i >= 21) {
            f3277IL1Iii = new IL();
        } else {
            f3277IL1Iii = new L11I();
        }
        f3278ILil = new LlLI1<>(16);
    }

    public static Typeface I1I(Context context, I1I.IL1Iii iL1Iii, Resources resources, int i, int i2, iILLL1.IL1Iii iL1Iii2, Handler handler, boolean z) throws NoSuchFieldException {
        Typeface typefaceILil;
        if (iL1Iii instanceof I1I.IL) {
            I1I.IL il = (I1I.IL) iL1Iii;
            boolean z2 = false;
            if (!z ? iL1Iii2 == null : il.IL1Iii() == 0) {
                z2 = true;
            }
            typefaceILil = ILil.m1207iILLL1(context, il.ILil(), iL1Iii2, handler, z2, z ? il.I1I() : -1, i2);
        } else {
            typefaceILil = f3277IL1Iii.ILil(context, (I1I.ILil) iL1Iii, resources, i2);
            if (iL1Iii2 != null) {
                if (typefaceILil != null) {
                    iL1Iii2.callbackSuccessAsync(typefaceILil, handler);
                } else {
                    iL1Iii2.callbackFailAsync(-3, handler);
                }
            }
        }
        if (typefaceILil != null) {
            f3278ILil.m1138IL(Ilil(resources, i, i2), typefaceILil);
        }
        return typefaceILil;
    }

    public static Typeface IL1Iii(Context context, Typeface typeface, int i) {
        Typeface typefaceM1443iILLL1;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceM1443iILLL1 = m1443iILLL1(context, typeface, i)) == null) ? Typeface.create(typeface, i) : typefaceM1443iILLL1;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface ILil(Context context, CancellationSignal cancellationSignal, ILil.iILLL1[] iilll1Arr, int i) {
        return f3277IL1Iii.I1I(context, cancellationSignal, iilll1Arr, i);
    }

    public static String Ilil(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Typeface m1442IL(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceIlil = f3277IL1Iii.Ilil(context, resources, i, str, i2);
        if (typefaceIlil != null) {
            f3278ILil.m1138IL(Ilil(resources, i, i2), typefaceIlil);
        }
        return typefaceIlil;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Typeface m1443iILLL1(Context context, Typeface typeface, int i) throws NoSuchFieldException {
        L11I l11i = f3277IL1Iii;
        I1I.ILil iLilM1475L11I = l11i.m1475L11I(typeface);
        if (iLilM1475L11I == null) {
            return null;
        }
        return l11i.ILil(context, iLilM1475L11I, context.getResources(), i);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Typeface m1444lLi1LL(Resources resources, int i, int i2) {
        return f3278ILil.I1I(Ilil(resources, i, i2));
    }
}
