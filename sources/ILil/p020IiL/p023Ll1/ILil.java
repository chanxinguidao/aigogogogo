package ILil.p020IiL.p023Ll1;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: ICUCompat.java */
/* loaded from: classes.dex */
public final class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Method f3265IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static Method f3266ILil;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i < 24) {
                try {
                    f3266ILil = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                    return;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
            return;
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            if (cls != null) {
                f3265IL1Iii = cls.getMethod("getScript", String.class);
                f3266ILil = cls.getMethod("addLikelySubtags", String.class);
            }
        } catch (Exception e2) {
            f3265IL1Iii = null;
            f3266ILil = null;
            Log.w("ICUCompat", e2);
        }
    }

    public static String I1I(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i < 21) {
            String strIL1Iii = IL1Iii(locale);
            if (strIL1Iii != null) {
                return ILil(strIL1Iii);
            }
            return null;
        }
        try {
            return ((Locale) f3266ILil.invoke(null, locale)).getScript();
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
            return locale.getScript();
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
            return locale.getScript();
        }
    }

    public static String IL1Iii(Locale locale) {
        String string = locale.toString();
        try {
            Method method = f3266ILil;
            if (method != null) {
                return (String) method.invoke(null, string);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return string;
    }

    public static String ILil(String str) {
        try {
            Method method = f3265IL1Iii;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return null;
    }
}
