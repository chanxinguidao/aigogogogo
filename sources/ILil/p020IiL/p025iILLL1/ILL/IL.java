package ILil.p020IiL.p025iILLL1.ILL;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* compiled from: WrappedDrawableApi14.java */
/* renamed from: ILil.I丨iL.iI丨LLL1.ILL.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends Drawable implements Drawable.Callback, I1I, ILil {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final PorterDuff.Mode f792IiL = PorterDuff.Mode.SRC_IN;

    /* renamed from: I1I, reason: collision with root package name */
    public PorterDuff.Mode f3282I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3283ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public iILLL1 f3284Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f793IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable f794iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f795lLi1LL;

    public IL(iILLL1 iilll1, Resources resources) {
        this.f3284Ilil = iilll1;
        Ilil(resources);
    }

    public boolean I1I() {
        return true;
    }

    @Override // ILil.p020IiL.p025iILLL1.ILL.I1I
    public final void IL1Iii(Drawable drawable) {
        Drawable drawable2 = this.f794iILLL1;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f794iILLL1 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            iILLL1 iilll1 = this.f3284Ilil;
            if (iilll1 != null) {
                iilll1.f3287ILil = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // ILil.p020IiL.p025iILLL1.ILL.I1I
    public final Drawable ILil() {
        return this.f794iILLL1;
    }

    public final void Ilil(Resources resources) {
        Drawable.ConstantState constantState;
        iILLL1 iilll1 = this.f3284Ilil;
        if (iilll1 == null || (constantState = iilll1.f3287ILil) == null) {
            return;
        }
        IL1Iii(constantState.newDrawable(resources));
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 m1457IL() {
        return new iILLL1(this.f3284Ilil);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f794iILLL1.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        iILLL1 iilll1 = this.f3284Ilil;
        return changingConfigurations | (iilll1 != null ? iilll1.getChangingConfigurations() : 0) | this.f794iILLL1.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        iILLL1 iilll1 = this.f3284Ilil;
        if (iilll1 == null || !iilll1.IL1Iii()) {
            return null;
        }
        this.f3284Ilil.f3286IL1Iii = getChangingConfigurations();
        return this.f3284Ilil;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f794iILLL1.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f794iILLL1.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f794iILLL1.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f794iILLL1.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f794iILLL1.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f794iILLL1.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f794iILLL1.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f794iILLL1.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f794iILLL1.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f794iILLL1.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        iILLL1 iilll1;
        ColorStateList colorStateList = (!I1I() || (iilll1 = this.f3284Ilil) == null) ? null : iilll1.f3285I1I;
        return (colorStateList != null && colorStateList.isStateful()) || this.f794iILLL1.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f794iILLL1.jumpToCurrentState();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1458lLi1LL(int[] iArr) {
        if (!I1I()) {
            return false;
        }
        iILLL1 iilll1 = this.f3284Ilil;
        ColorStateList colorStateList = iilll1.f3285I1I;
        PorterDuff.Mode mode = iilll1.f796IL;
        if (colorStateList == null || mode == null) {
            this.f793IL = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f793IL || colorForState != this.f3283ILil || mode != this.f3282I1I) {
                setColorFilter(colorForState, mode);
                this.f3283ILil = colorForState;
                this.f3282I1I = mode;
                this.f793IL = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f795lLi1LL && super.mutate() == this) {
            this.f3284Ilil = m1457IL();
            Drawable drawable = this.f794iILLL1;
            if (drawable != null) {
                drawable.mutate();
            }
            iILLL1 iilll1 = this.f3284Ilil;
            if (iilll1 != null) {
                Drawable drawable2 = this.f794iILLL1;
                iilll1.f3287ILil = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f795lLi1LL = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f794iILLL1;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        return this.f794iILLL1.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f794iILLL1.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        this.f794iILLL1.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f794iILLL1.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f794iILLL1.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f794iILLL1.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f794iILLL1.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m1458lLi1LL(iArr) || this.f794iILLL1.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintList(ColorStateList colorStateList) {
        this.f3284Ilil.f3285I1I = colorStateList;
        m1458lLi1LL(getState());
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3284Ilil.f796IL = mode;
        m1458lLi1LL(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f794iILLL1.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public IL(Drawable drawable) {
        this.f3284Ilil = m1457IL();
        IL1Iii(drawable);
    }
}
