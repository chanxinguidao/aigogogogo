package ILil.p036llL1ii;

import android.view.View;
import android.view.WindowId;

/* compiled from: WindowIdApi18.java */
/* renamed from: ILil.ll丨L1ii.iI1i丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class iI1iI implements I1L11L {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final WindowId f3539IL1Iii;

    public iI1iI(View view) {
        this.f3539IL1Iii = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof iI1iI) && ((iI1iI) obj).f3539IL1Iii.equals(this.f3539IL1Iii);
    }

    public int hashCode() {
        return this.f3539IL1Iii.hashCode();
    }
}
