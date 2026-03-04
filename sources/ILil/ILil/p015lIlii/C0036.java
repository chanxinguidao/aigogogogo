package ILil.ILil.p015lIlii;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: TintResources.java */
/* renamed from: ILil.ILil.lI丨lii.丨丨, reason: contains not printable characters */
/* loaded from: classes.dex */
public class C0036 extends llliI {

    /* renamed from: ILil, reason: collision with root package name */
    public final WeakReference<Context> f2953ILil;

    public C0036(Context context, Resources resources) {
        super(resources);
        this.f2953ILil = new WeakReference<>(context);
    }

    @Override // ILil.ILil.p015lIlii.llliI, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f2953ILil.get();
        if (drawable != null && context != null) {
            I11L.m877IiL().llliI(context, i, drawable);
        }
        return drawable;
    }
}
