package ILil.p036llL1ii;

import android.view.ViewGroup;

/* compiled from: Scene.java */
/* loaded from: classes.dex */
public class iIi1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ViewGroup f3540IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Runnable f3541ILil;

    public static void I1I(ViewGroup viewGroup, iIi1 iii1) {
        viewGroup.setTag(llL1ii.transition_current_scene, iii1);
    }

    public static iIi1 ILil(ViewGroup viewGroup) {
        return (iIi1) viewGroup.getTag(llL1ii.transition_current_scene);
    }

    public void IL1Iii() {
        Runnable runnable;
        if (ILil(this.f3540IL1Iii) != this || (runnable = this.f3541ILil) == null) {
            return;
        }
        runnable.run();
    }
}
