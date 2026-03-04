package ILil.ILil.p016llL1ii;

import ILil.ILil.C0118il;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* compiled from: ContextThemeWrapper.java */
/* renamed from: ILil.ILil.ll丨L1ii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends ContextWrapper {

    /* renamed from: I1I, reason: collision with root package name */
    public LayoutInflater f3029I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3030IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Resources.Theme f3031ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Resources f3032Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Configuration f608IL;

    public IL() {
        super(null);
    }

    public final void I1I() {
        boolean z = this.f3031ILil == null;
        if (z) {
            this.f3031ILil = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f3031ILil.setTo(theme);
            }
        }
        m1108IL(this.f3031ILil, this.f3030IL1Iii, z);
    }

    public final Resources IL1Iii() {
        if (this.f3032Ilil == null) {
            Configuration configuration = this.f608IL;
            if (configuration == null) {
                this.f3032Ilil = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f3032Ilil = createConfigurationContext(configuration).getResources();
            }
        }
        return this.f3032Ilil;
    }

    public int ILil() {
        return this.f3030IL1Iii;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1108IL(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return IL1Iii();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f3029I1I == null) {
            this.f3029I1I = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f3029I1I;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3031ILil;
        if (theme != null) {
            return theme;
        }
        if (this.f3030IL1Iii == 0) {
            this.f3030IL1Iii = C0118il.Theme_AppCompat_Light;
        }
        I1I();
        return this.f3031ILil;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f3030IL1Iii != i) {
            this.f3030IL1Iii = i;
            I1I();
        }
    }

    public IL(Context context, int i) {
        super(context);
        this.f3030IL1Iii = i;
    }

    public IL(Context context, Resources.Theme theme) {
        super(context);
        this.f3031ILil = theme;
    }
}
