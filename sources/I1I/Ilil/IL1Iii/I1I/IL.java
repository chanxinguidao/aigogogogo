package I1I.Ilil.IL1Iii.I1I;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.nx.assist.lua.ApkLoader;

/* compiled from: PluginContext.java */
/* renamed from: I1I.Ilil.IL1Iii.I1I.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends ContextWrapper {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ApkLoader f2545IL1Iii;

    public IL(Context context, ApkLoader apkLoader) {
        super(context);
        this.f2545IL1Iii = null;
        this.f2545IL1Iii = apkLoader;
    }

    public final Context IL1Iii(Context context) {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f2545IL1Iii.getAssets();
    }

    @Override // android.content.ContextWrapper
    public Context getBaseContext() {
        return IL1Iii(super.getBaseContext());
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        return this.f2545IL1Iii.getPluginLoader();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f2545IL1Iii.getResources();
    }
}
