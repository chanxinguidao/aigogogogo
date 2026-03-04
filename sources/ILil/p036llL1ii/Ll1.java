package ILil.p036llL1ii;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.lang.reflect.Field;

/* compiled from: ImageViewUtils.java */
/* renamed from: ILil.ll丨L1ii.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1 {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3529I1I = false;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f3530IL1Iii = true;

    /* renamed from: ILil, reason: collision with root package name */
    public static Field f3531ILil;

    @SuppressLint({"NewApi"})
    public static void I1I(ImageView imageView, Matrix matrix) {
        if (f3530IL1Iii) {
            try {
                imageView.animateTransform(matrix);
            } catch (NoSuchMethodError unused) {
                f3530IL1Iii = false;
            }
        }
    }

    public static void IL1Iii(ImageView imageView, Matrix matrix) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            imageView.animateTransform(matrix);
            return;
        }
        if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                imageView.invalidate();
                return;
            }
            return;
        }
        if (i >= 21) {
            I1I(imageView, matrix);
            return;
        }
        Drawable drawable2 = imageView.getDrawable();
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            Matrix matrix2 = null;
            ILil();
            Field field = f3531ILil;
            if (field != null) {
                try {
                    Matrix matrix3 = (Matrix) field.get(imageView);
                    if (matrix3 == null) {
                        try {
                            matrix2 = new Matrix();
                            f3531ILil.set(imageView, matrix2);
                        } catch (IllegalAccessException unused) {
                        }
                    } else {
                        matrix2 = matrix3;
                    }
                } catch (IllegalAccessException unused2) {
                }
            }
            if (matrix2 != null) {
                matrix2.set(matrix);
            }
            imageView.invalidate();
        }
    }

    public static void ILil() throws NoSuchFieldException {
        if (f3529I1I) {
            return;
        }
        try {
            Field declaredField = ImageView.class.getDeclaredField("mDrawMatrix");
            f3531ILil = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
        f3529I1I = true;
    }
}
