package ILil.p020IiL.p021ILl;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* compiled from: PointerIconCompat.java */
/* renamed from: ILil.I丨iL.IL丨丨l.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIlii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Object f3177IL1Iii;

    public lIlii(Object obj) {
        this.f3177IL1Iii = obj;
    }

    public static lIlii ILil(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new lIlii(PointerIcon.getSystemIcon(context, i)) : new lIlii(null);
    }

    public Object IL1Iii() {
        return this.f3177IL1Iii;
    }
}
