package ILil.ILil.p014lIiI.IL1Iii;

import ILil.ILil.p015lIlii.I11L;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* compiled from: AppCompatResources.java */
@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public final class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f2848IL1Iii = new ThreadLocal<>();

    /* renamed from: ILil, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0033IL1Iii>> f2849ILil = new WeakHashMap<>(0);

    /* renamed from: I1I, reason: collision with root package name */
    public static final Object f2847I1I = new Object();

    /* compiled from: AppCompatResources.java */
    /* renamed from: ILil.ILil.lIi丨I.IL1Iii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0033IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ColorStateList f2850IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Configuration f2851ILil;

        public C0033IL1Iii(ColorStateList colorStateList, Configuration configuration) {
            this.f2850IL1Iii = colorStateList;
            this.f2851ILil = configuration;
        }
    }

    public static ColorStateList I1I(Context context, int i) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateListILil = ILil(context, i);
        if (colorStateListILil != null) {
            return colorStateListILil;
        }
        ColorStateList colorStateListM876lLi1LL = m876lLi1LL(context, i);
        if (colorStateListM876lLi1LL == null) {
            return ILil.p020IiL.p027lLi1LL.IL1Iii.I1I(context, i);
        }
        IL1Iii(context, i, colorStateListM876lLi1LL);
        return colorStateListM876lLi1LL;
    }

    public static void IL1Iii(Context context, int i, ColorStateList colorStateList) {
        synchronized (f2847I1I) {
            WeakHashMap<Context, SparseArray<C0033IL1Iii>> weakHashMap = f2849ILil;
            SparseArray<C0033IL1Iii> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new C0033IL1Iii(colorStateList, context.getResources().getConfiguration()));
        }
    }

    public static ColorStateList ILil(Context context, int i) {
        C0033IL1Iii c0033IL1Iii;
        synchronized (f2847I1I) {
            SparseArray<C0033IL1Iii> sparseArray = f2849ILil.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0033IL1Iii = sparseArray.get(i)) != null) {
                if (c0033IL1Iii.f2851ILil.equals(context.getResources().getConfiguration())) {
                    return c0033IL1Iii.f2850IL1Iii;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static TypedValue Ilil() {
        ThreadLocal<TypedValue> threadLocal = f2848IL1Iii;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Drawable m874IL(Context context, int i) {
        return I11L.m877IiL().m887il(context, i);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m875iILLL1(Context context, int i) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        TypedValue typedValueIlil = Ilil();
        resources.getValue(i, typedValueIlil, true);
        int i2 = typedValueIlil.type;
        return i2 >= 28 && i2 <= 31;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ColorStateList m876lLi1LL(Context context, int i) throws Resources.NotFoundException {
        if (m875iILLL1(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return ILil.p020IiL.p027lLi1LL.I1I.IL1Iii.IL1Iii(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }
}
