package ILil.ILil.p015lIlii;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p025iILLL1.ILL.IL1Iii;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: AppCompatSeekBarHelper.java */
/* loaded from: classes.dex */
public class ILL extends C0113il {

    /* renamed from: Ilil, reason: collision with root package name */
    public Drawable f2862Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final SeekBar f430IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f431IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f432L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public PorterDuff.Mode f433iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ColorStateList f434lLi1LL;

    public ILL(SeekBar seekBar) {
        super(seekBar);
        this.f434lLi1LL = null;
        this.f433iILLL1 = null;
        this.f431IiL = false;
        this.f432L11I = false;
        this.f430IL = seekBar;
    }

    @Override // ILil.ILil.p015lIlii.C0113il
    public void I1I(AttributeSet attributeSet, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.I1I(attributeSet, i);
        llI lliI11li1 = llI.I11li1(this.f430IL.getContext(), attributeSet, ILil.ILil.ILL.AppCompatSeekBar, i, 0);
        Drawable drawableM1013IiL = lliI11li1.m1013IiL(ILil.ILil.ILL.AppCompatSeekBar_android_thumb);
        if (drawableM1013IiL != null) {
            this.f430IL.setThumb(drawableM1013IiL);
        }
        m902il(lliI11li1.m1016iILLL1(ILil.ILil.ILL.AppCompatSeekBar_tickMark));
        int i2 = ILil.ILil.ILL.AppCompatSeekBar_tickMarkTintMode;
        if (lliI11li1.m1018lIlii(i2)) {
            this.f433iILLL1 = llL1ii.Ilil(lliI11li1.ILL(i2, -1), this.f433iILLL1);
            this.f432L11I = true;
        }
        int i3 = ILil.ILil.ILL.AppCompatSeekBar_tickMarkTint;
        if (lliI11li1.m1018lIlii(i3)) {
            this.f434lLi1LL = lliI11li1.I1I(i3);
            this.f431IiL = true;
        }
        lliI11li1.m1022lL();
        m901lLi1LL();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m898IiL() {
        Drawable drawable = this.f2862Ilil;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f430IL.getDrawableState())) {
            this.f430IL.invalidateDrawable(drawable);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m899L11I() {
        Drawable drawable = this.f2862Ilil;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m900iILLL1(Canvas canvas) {
        if (this.f2862Ilil != null) {
            int max = this.f430IL.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2862Ilil.getIntrinsicWidth();
                int intrinsicHeight = this.f2862Ilil.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2862Ilil.setBounds(-i, -i2, i, i2);
                float width = ((this.f430IL.getWidth() - this.f430IL.getPaddingLeft()) - this.f430IL.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f430IL.getPaddingLeft(), this.f430IL.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f2862Ilil.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m901lLi1LL() {
        Drawable drawable = this.f2862Ilil;
        if (drawable != null) {
            if (this.f431IiL || this.f432L11I) {
                Drawable drawableM1453lIlii = IL1Iii.m1453lIlii(drawable.mutate());
                this.f2862Ilil = drawableM1453lIlii;
                if (this.f431IiL) {
                    IL1Iii.Lil(drawableM1453lIlii, this.f434lLi1LL);
                }
                if (this.f432L11I) {
                    IL1Iii.LlLI1(this.f2862Ilil, this.f433iILLL1);
                }
                if (this.f2862Ilil.isStateful()) {
                    this.f2862Ilil.setState(this.f430IL.getDrawableState());
                }
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m902il(Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable drawable2 = this.f2862Ilil;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2862Ilil = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f430IL);
            IL1Iii.m1452lIiI(drawable, iIlLiL.m1330l(this.f430IL));
            if (drawable.isStateful()) {
                drawable.setState(this.f430IL.getDrawableState());
            }
            m901lLi1LL();
        }
        this.f430IL.invalidate();
    }
}
