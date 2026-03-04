package ILil.LlLI1;

import ILil.p034lIiI.IL;
import android.os.Bundle;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;

/* compiled from: SavedStateRegistryController.java */
/* loaded from: classes.dex */
public final class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f3416IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final SavedStateRegistry f3417ILil = new SavedStateRegistry();

    public IL1Iii(ILil iLil) {
        this.f3416IL1Iii = iLil;
    }

    public static IL1Iii IL1Iii(ILil iLil) {
        return new IL1Iii(iLil);
    }

    public void I1I(Bundle bundle) {
        IL lifecycle = this.f3416IL1Iii.getLifecycle();
        if (lifecycle.ILil() != IL.ILil.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.IL1Iii(new Recreator(this.f3416IL1Iii));
        this.f3417ILil.ILil(lifecycle, bundle);
    }

    public SavedStateRegistry ILil() {
        return this.f3417ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1647IL(Bundle bundle) {
        this.f3417ILil.I1I(bundle);
    }
}
