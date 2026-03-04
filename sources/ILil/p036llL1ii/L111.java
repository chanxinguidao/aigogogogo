package ILil.p036llL1ii;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* compiled from: ViewGroupOverlayApi18.java */
/* renamed from: ILil.ll丨L1ii.L11丨丨丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class L111 implements InterfaceC0136LLlI1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ViewGroupOverlay f3523IL1Iii;

    public L111(ViewGroup viewGroup) {
        this.f3523IL1Iii = viewGroup.getOverlay();
    }

    @Override // ILil.p036llL1ii.InterfaceC0136LLlI1
    public void I1I(View view) {
        this.f3523IL1Iii.add(view);
    }

    @Override // ILil.p036llL1ii.iILLl
    public void IL1Iii(Drawable drawable) {
        this.f3523IL1Iii.add(drawable);
    }

    @Override // ILil.p036llL1ii.iILLl
    public void ILil(Drawable drawable) {
        this.f3523IL1Iii.remove(drawable);
    }

    @Override // ILil.p036llL1ii.InterfaceC0136LLlI1
    /* renamed from: I丨L, reason: contains not printable characters */
    public void mo1761IL(View view) {
        this.f3523IL1Iii.remove(view);
    }
}
