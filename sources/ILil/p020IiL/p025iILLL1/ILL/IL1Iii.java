package ILil.p020IiL.p025iILLL1.ILL;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: DrawableCompat.java */
/* loaded from: classes.dex */
public final class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static Method f3279I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Method f3280IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static boolean f3281ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean f791IL;

    /* JADX WARN: Multi-variable type inference failed */
    public static void I1I(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            drawable.clearColorFilter();
            return;
        }
        if (i < 21) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            I1I(((InsetDrawable) drawable).getDrawable());
            return;
        }
        if (drawable instanceof I1I) {
            I1I(((I1I) drawable).ILil());
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            Drawable child = drawableContainerState.getChild(i2);
            if (child != null) {
                I1I(child);
            }
        }
    }

    public static void IL1Iii(Drawable drawable, Resources.Theme theme) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.applyTheme(theme);
        }
    }

    public static void ILL(Drawable drawable, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspot(f, f2);
        }
    }

    public static boolean ILil(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1446ILl(Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTint(i);
        } else if (drawable instanceof ILil) {
            ((ILil) drawable).setTint(i);
        }
    }

    public static ColorFilter Ilil(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m1447IL(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.getAlpha();
        }
        return 0;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1448IiL(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return drawable.isAutoMirrored();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Lil(Drawable drawable, ColorStateList colorStateList) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof ILil) {
            ((ILil) drawable).setTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LlLI1(Drawable drawable, PorterDuff.Mode mode) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof ILil) {
            ((ILil) drawable).setTintMode(mode);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static void m1449Ll1(Drawable drawable, int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }
    }

    @Deprecated
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m1450L11I(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1451iILLL1(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (Build.VERSION.SDK_INT >= 21) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        } else {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m1452lIiI(Drawable drawable, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return drawable.setLayoutDirection(i);
        }
        if (i2 >= 17) {
            if (!f3281ILil) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                    f3280IL1Iii = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e);
                }
                f3281ILil = true;
            }
            Method method = f3280IL1Iii;
            if (method != null) {
                try {
                    method.invoke(drawable, Integer.valueOf(i));
                    return true;
                } catch (Exception e2) {
                    Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e2);
                    f3280IL1Iii = null;
                }
            }
        }
        return false;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public static Drawable m1453lIlii(Drawable drawable) {
        int i = Build.VERSION.SDK_INT;
        return i >= 23 ? drawable : i >= 21 ? !(drawable instanceof ILil) ? new lLi1LL(drawable) : drawable : !(drawable instanceof ILil) ? new IL(drawable) : drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static <T extends Drawable> T m1454llL1ii(Drawable drawable) {
        return drawable instanceof I1I ? (T) ((I1I) drawable).ILil() : drawable;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m1455lLi1LL(Drawable drawable) throws NoSuchMethodException, SecurityException {
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            return drawable.getLayoutDirection();
        }
        if (i >= 17) {
            if (!f791IL) {
                try {
                    Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                    f3279I1I = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e);
                }
                f791IL = true;
            }
            Method method = f3279I1I;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(drawable, new Object[0])).intValue();
                } catch (Exception e2) {
                    Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e2);
                    f3279I1I = null;
                }
            }
        }
        return 0;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static void m1456il(Drawable drawable, boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            drawable.setAutoMirrored(z);
        }
    }
}
