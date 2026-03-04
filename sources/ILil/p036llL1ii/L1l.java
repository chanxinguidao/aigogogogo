package ILil.p036llL1ii;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* compiled from: ViewOverlayApi18.java */
/* renamed from: ILil.ll丨L1ii.L丨1l, reason: invalid class name */
/* loaded from: classes.dex */
public class L1l implements iILLl {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ViewOverlay f3532IL1Iii;

    public L1l(View view) {
        this.f3532IL1Iii = view.getOverlay();
    }

    @Override // ILil.p036llL1ii.iILLl
    public void IL1Iii(Drawable drawable) {
        this.f3532IL1Iii.add(drawable);
    }

    @Override // ILil.p036llL1ii.iILLl
    public void ILil(Drawable drawable) {
        this.f3532IL1Iii.remove(drawable);
    }
}
