package ILil.ILil.p013Ll1;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
import java.util.Map;

/* compiled from: ResourcesFlusher.java */
/* renamed from: ILil.ILil.Ll丨1.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 {

    /* renamed from: I1I, reason: collision with root package name */
    public static Class<?> f2835I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Field f2836IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static boolean f2837ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static Field f2838Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean f395IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f396IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Field f397iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f398lLi1LL;

    public static void I1I(Resources resources) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (!f2837ILil) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f2836IL1Iii = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f2837ILil = true;
        }
        Object obj = null;
        Field field = f2836IL1Iii;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
        }
        if (obj == null) {
            return;
        }
        Ilil(obj);
    }

    public static void IL1Iii(Resources resources) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        if (i >= 24) {
            m844IL(resources);
        } else if (i >= 23) {
            I1I(resources);
        } else if (i >= 21) {
            ILil(resources);
        }
    }

    public static void ILil(Resources resources) throws NoSuchFieldException {
        if (!f2837ILil) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f2836IL1Iii = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
            }
            f2837ILil = true;
        }
        Field field = f2836IL1Iii;
        if (field != null) {
            Map map = null;
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e2);
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    public static void Ilil(Object obj) throws NoSuchFieldException {
        if (!f395IL) {
            try {
                f2835I1I = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e);
            }
            f395IL = true;
        }
        Class<?> cls = f2835I1I;
        if (cls == null) {
            return;
        }
        if (!f398lLi1LL) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f2838Ilil = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e2);
            }
            f398lLi1LL = true;
        }
        Field field = f2838Ilil;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e3) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e3);
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m844IL(Resources resources) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Object obj;
        if (!f396IiL) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f397iILLL1 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
            }
            f396IiL = true;
        }
        Field field = f397iILLL1;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e2) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f2837ILil) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f2836IL1Iii = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
            }
            f2837ILil = true;
        }
        Field field2 = f2836IL1Iii;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e4) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
            }
        }
        if (obj2 != null) {
            Ilil(obj2);
        }
    }
}
