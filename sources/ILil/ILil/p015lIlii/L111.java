package ILil.ILil.p015lIlii;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: TintContextWrapper.java */
/* renamed from: ILil.ILil.lI丨lii.L11丨丨丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class L111 extends ContextWrapper {

    /* renamed from: I1I, reason: collision with root package name */
    public static final Object f2876I1I = new Object();

    /* renamed from: I丨L, reason: contains not printable characters */
    public static ArrayList<WeakReference<L111>> f448IL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Resources f2877IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Resources.Theme f2878ILil;

    public L111(Context context) {
        super(context);
        if (!LIll.ILil()) {
            this.f2877IL1Iii = new C0036(this, context.getResources());
            this.f2878ILil = null;
            return;
        }
        LIll lIll = new LIll(this, context.getResources());
        this.f2877IL1Iii = lIll;
        Resources.Theme themeNewTheme = lIll.newTheme();
        this.f2878ILil = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static boolean IL1Iii(Context context) {
        if ((context instanceof L111) || (context.getResources() instanceof C0036) || (context.getResources() instanceof LIll)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || LIll.ILil();
    }

    public static Context ILil(Context context) {
        if (!IL1Iii(context)) {
            return context;
        }
        synchronized (f2876I1I) {
            ArrayList<WeakReference<L111>> arrayList = f448IL;
            if (arrayList == null) {
                f448IL = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<L111> weakReference = f448IL.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f448IL.remove(size);
                    }
                }
                for (int size2 = f448IL.size() - 1; size2 >= 0; size2--) {
                    WeakReference<L111> weakReference2 = f448IL.get(size2);
                    L111 l111 = weakReference2 != null ? weakReference2.get() : null;
                    if (l111 != null && l111.getBaseContext() == context) {
                        return l111;
                    }
                }
            }
            L111 l1112 = new L111(context);
            f448IL.add(new WeakReference<>(l1112));
            return l1112;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f2877IL1Iii.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f2877IL1Iii;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2878ILil;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f2878ILil;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
