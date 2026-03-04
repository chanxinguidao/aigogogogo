package ILil.p036llL1ii;

import ILil.p020IiL.p021ILl.iIlLiL;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ViewUtils.java */
/* renamed from: ILil.ll丨L1ii.I丨Ii, reason: invalid class name */
/* loaded from: classes.dex */
public class IIi {

    /* renamed from: I1I, reason: collision with root package name */
    public static final Property<View, Rect> f3517I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final IIiI f3518IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static final Property<View, Float> f3519ILil;

    /* compiled from: ViewUtils.java */
    /* renamed from: ILil.ll丨L1ii.I丨Ii$IL1Iii */
    public static class IL1Iii extends Property<View, Float> {
        public IL1Iii(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(IIi.I1I(view));
        }

        @Override // android.util.Property
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            IIi.m1753IiL(view, f.floatValue());
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: ILil.ll丨L1ii.I丨Ii$ILil */
    public static class ILil extends Property<View, Rect> {
        public ILil(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return iIlLiL.m1317lIlii(view);
        }

        @Override // android.util.Property
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            iIlLiL.m1304iIl1il(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f3518IL1Iii = new LlIl();
        } else if (i >= 23) {
            f3518IL1Iii = new L11();
        } else if (i >= 22) {
            f3518IL1Iii = new C0067();
        } else if (i >= 21) {
            f3518IL1Iii = new C0133ill();
        } else if (i >= 19) {
            f3518IL1Iii = new LIll();
        } else {
            f3518IL1Iii = new IIiI();
        }
        f3519ILil = new IL1Iii(Float.class, "translationAlpha");
        f3517I1I = new ILil(Rect.class, "clipBounds");
    }

    public static float I1I(View view) {
        return f3518IL1Iii.I1I(view);
    }

    public static void IL1Iii(View view) {
        f3518IL1Iii.IL1Iii(view);
    }

    public static void ILL(View view, Matrix matrix) {
        f3518IL1Iii.mo1751il(view, matrix);
    }

    public static iILLl ILil(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new L1l(view) : l1IIi1.Ilil(view);
    }

    public static void Ilil(View view) {
        f3518IL1Iii.mo1746IL(view);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static I1L11L m1752IL(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new iI1iI(view) : new LLL(view.getWindowToken());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m1753IiL(View view, float f) {
        f3518IL1Iii.mo1749iILLL1(view, f);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m1754L11I(View view, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        f3518IL1Iii.mo1747IiL(view, i);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1755iILLL1(View view, int i, int i2, int i3, int i4) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        f3518IL1Iii.mo1750lLi1LL(view, i, i2, i3, i4);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1756lLi1LL(View view, Matrix matrix) {
        f3518IL1Iii.Ilil(view, matrix);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static void m1757il(View view, Matrix matrix) {
        f3518IL1Iii.mo1748L11I(view, matrix);
    }
}
