package ILil.p020IiL.p021ILl;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: NestedScrollingParentHelper.java */
/* loaded from: classes.dex */
public class Lil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3162IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3163ILil;

    public Lil(ViewGroup viewGroup) {
    }

    public void I1I(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f3163ILil = i;
        } else {
            this.f3162IL1Iii = i;
        }
    }

    public int IL1Iii() {
        return this.f3162IL1Iii | this.f3163ILil;
    }

    public void ILil(View view, View view2, int i) {
        I1I(view, view2, i, 0);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1284IL(View view, int i) {
        if (i == 1) {
            this.f3163ILil = 0;
        } else {
            this.f3162IL1Iii = 0;
        }
    }
}
