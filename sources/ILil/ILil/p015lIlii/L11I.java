package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.ILil.p014lIiI.IL1Iii.IL1Iii;
import ILil.p020IiL.Lil.lLi1LL;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: AppCompatImageHelper.java */
/* renamed from: ILil.ILil.lI丨lii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public C0114LLlI1 f2883I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ImageView f2884IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public C0114LLlI1 f2885ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public C0114LLlI1 f449IL;

    public L11I(ImageView imageView) {
        this.f2884IL1Iii = imageView;
    }

    public ColorStateList I1I() {
        C0114LLlI1 c0114LLlI1 = this.f2883I1I;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2955IL1Iii;
        }
        return null;
    }

    public final boolean IL1Iii(Drawable drawable) {
        if (this.f449IL == null) {
            this.f449IL = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f449IL;
        c0114LLlI1.IL1Iii();
        ColorStateList colorStateListIL1Iii = lLi1LL.IL1Iii(this.f2884IL1Iii);
        if (colorStateListIL1Iii != null) {
            c0114LLlI1.f514IL = true;
            c0114LLlI1.f2955IL1Iii = colorStateListIL1Iii;
        }
        PorterDuff.Mode modeILil = lLi1LL.ILil(this.f2884IL1Iii);
        if (modeILil != null) {
            c0114LLlI1.f2954I1I = true;
            c0114LLlI1.f2956ILil = modeILil;
        }
        if (!c0114LLlI1.f514IL && !c0114LLlI1.f2954I1I) {
            return false;
        }
        iILLL1.m969L11I(drawable, c0114LLlI1, this.f2884IL1Iii.getDrawableState());
        return true;
    }

    public void ILil() {
        Drawable drawable = this.f2884IL1Iii.getDrawable();
        if (drawable != null) {
            llL1ii.ILil(drawable);
        }
        if (drawable != null) {
            if (m949il() && IL1Iii(drawable)) {
                return;
            }
            C0114LLlI1 c0114LLlI1 = this.f2883I1I;
            if (c0114LLlI1 != null) {
                iILLL1.m969L11I(drawable, c0114LLlI1, this.f2884IL1Iii.getDrawableState());
                return;
            }
            C0114LLlI1 c0114LLlI12 = this.f2885ILil;
            if (c0114LLlI12 != null) {
                iILLL1.m969L11I(drawable, c0114LLlI12, this.f2884IL1Iii.getDrawableState());
            }
        }
    }

    public boolean Ilil() {
        return Build.VERSION.SDK_INT < 21 || !(this.f2884IL1Iii.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public PorterDuff.Mode m944IL() {
        C0114LLlI1 c0114LLlI1 = this.f2883I1I;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2956ILil;
        }
        return null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m945IiL(ColorStateList colorStateList) {
        if (this.f2883I1I == null) {
            this.f2883I1I = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f2883I1I;
        c0114LLlI1.f2955IL1Iii = colorStateList;
        c0114LLlI1.f514IL = true;
        ILil();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m946L11I(PorterDuff.Mode mode) {
        if (this.f2883I1I == null) {
            this.f2883I1I = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f2883I1I;
        c0114LLlI1.f2956ILil = mode;
        c0114LLlI1.f2954I1I = true;
        ILil();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m947iILLL1(int i) {
        if (i != 0) {
            Drawable drawableM874IL = IL1Iii.m874IL(this.f2884IL1Iii.getContext(), i);
            if (drawableM874IL != null) {
                llL1ii.ILil(drawableM874IL);
            }
            this.f2884IL1Iii.setImageDrawable(drawableM874IL);
        } else {
            this.f2884IL1Iii.setImageDrawable(null);
        }
        ILil();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m948lLi1LL(AttributeSet attributeSet, int i) {
        int iM1011ILl;
        llI lliI11li1 = llI.I11li1(this.f2884IL1Iii.getContext(), attributeSet, ILL.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.f2884IL1Iii.getDrawable();
            if (drawable == null && (iM1011ILl = lliI11li1.m1011ILl(ILL.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = IL1Iii.m874IL(this.f2884IL1Iii.getContext(), iM1011ILl)) != null) {
                this.f2884IL1Iii.setImageDrawable(drawable);
            }
            if (drawable != null) {
                llL1ii.ILil(drawable);
            }
            int i2 = ILL.AppCompatImageView_tint;
            if (lliI11li1.m1018lIlii(i2)) {
                lLi1LL.I1I(this.f2884IL1Iii, lliI11li1.I1I(i2));
            }
            int i3 = ILL.AppCompatImageView_tintMode;
            if (lliI11li1.m1018lIlii(i3)) {
                lLi1LL.m1416IL(this.f2884IL1Iii, llL1ii.Ilil(lliI11li1.ILL(i3, -1), null));
            }
        } finally {
            lliI11li1.m1022lL();
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean m949il() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f2885ILil != null : i == 21;
    }
}
