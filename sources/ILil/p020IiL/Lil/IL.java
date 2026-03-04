package ILil.p020IiL.Lil;

import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: EdgeEffectCompat.java */
/* renamed from: ILil.I丨iL.Lil.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public final class IL {
    public static void IL1Iii(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f, f2);
        } else {
            edgeEffect.onPull(f);
        }
    }
}
