package ILil.p018IL.p019iILLL1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: RoundRectDrawable.java */
/* renamed from: ILil.I丨L.iI丨LLL1.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends Drawable {

    /* renamed from: I1I, reason: collision with root package name */
    public final RectF f3100I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public float f3101IL1Iii;

    /* renamed from: Ilil, reason: collision with root package name */
    public float f3103Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Rect f677IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ColorStateList f678IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public PorterDuffColorFilter f679L11I;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ColorStateList f682il;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f681lLi1LL = false;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f680iILLL1 = true;
    public PorterDuff.Mode ILL = PorterDuff.Mode.SRC_IN;

    /* renamed from: ILil, reason: collision with root package name */
    public final Paint f3102ILil = new Paint(5);

    public iILLL1(ColorStateList colorStateList, float f) {
        this.f3101IL1Iii = f;
        Ilil(colorStateList);
        this.f3100I1I = new RectF();
        this.f677IL = new Rect();
    }

    public float I1I() {
        return this.f3103Ilil;
    }

    public final PorterDuffColorFilter IL1Iii(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public ColorStateList ILil() {
        return this.f678IiL;
    }

    public final void Ilil(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f678IiL = colorStateList;
        this.f3102ILil.setColor(colorStateList.getColorForState(getState(), this.f678IiL.getDefaultColor()));
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public float m1196IL() {
        return this.f3101IL1Iii;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1197IiL(float f) {
        if (f == this.f3101IL1Iii) {
            return;
        }
        this.f3101IL1Iii = f;
        m1198L11I(null);
        invalidateSelf();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1198L11I(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f3100I1I.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f677IL.set(rect);
        if (this.f681lLi1LL) {
            this.f677IL.inset((int) Math.ceil(IiL.I1I(this.f3103Ilil, this.f3101IL1Iii, this.f680iILLL1)), (int) Math.ceil(IiL.m1185IL(this.f3103Ilil, this.f3101IL1Iii, this.f680iILLL1)));
            this.f3100I1I.set(this.f677IL);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f3102ILil;
        if (this.f679L11I == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f679L11I);
            z = true;
        }
        RectF rectF = this.f3100I1I;
        float f = this.f3101IL1Iii;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f677IL, this.f3101IL1Iii);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1199iILLL1(float f, boolean z, boolean z2) {
        if (f == this.f3103Ilil && this.f681lLi1LL == z && this.f680iILLL1 == z2) {
            return;
        }
        this.f3103Ilil = f;
        this.f681lLi1LL = z;
        this.f680iILLL1 = z2;
        m1198L11I(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f682il;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f678IiL) != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1200lLi1LL(ColorStateList colorStateList) {
        Ilil(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m1198L11I(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f678IiL;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f3102ILil.getColor();
        if (z) {
            this.f3102ILil.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f682il;
        if (colorStateList2 == null || (mode = this.ILL) == null) {
            return z;
        }
        this.f679L11I = IL1Iii(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3102ILil.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3102ILil.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f682il = colorStateList;
        this.f679L11I = IL1Iii(colorStateList, this.ILL);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.ILL = mode;
        this.f679L11I = IL1Iii(this.f682il, mode);
        invalidateSelf();
    }
}
