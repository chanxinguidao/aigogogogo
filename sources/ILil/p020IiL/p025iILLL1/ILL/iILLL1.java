package ILil.p020IiL.p025iILLL1.ILL;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: WrappedDrawableState.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.ILL.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public final class iILLL1 extends Drawable.ConstantState {

    /* renamed from: I1I, reason: collision with root package name */
    public ColorStateList f3285I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3286IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public Drawable.ConstantState f3287ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public PorterDuff.Mode f796IL;

    public iILLL1(iILLL1 iilll1) {
        this.f3285I1I = null;
        this.f796IL = IL.f792IiL;
        if (iilll1 != null) {
            this.f3286IL1Iii = iilll1.f3286IL1Iii;
            this.f3287ILil = iilll1.f3287ILil;
            this.f3285I1I = iilll1.f3285I1I;
            this.f796IL = iilll1.f796IL;
        }
    }

    public boolean IL1Iii() {
        return this.f3287ILil != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f3286IL1Iii;
        Drawable.ConstantState constantState = this.f3287ILil;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new lLi1LL(this, resources) : new IL(this, resources);
    }
}
