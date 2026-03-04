package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: AppCompatBackgroundHelper.java */
/* renamed from: ILil.ILil.lI丨lii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final View f2873IL1Iii;

    /* renamed from: Ilil, reason: collision with root package name */
    public C0114LLlI1 f2875Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public C0114LLlI1 f446IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public C0114LLlI1 f447lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    public int f2872I1I = -1;

    /* renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f2874ILil = iILLL1.ILil();

    public IL(View view) {
        this.f2873IL1Iii = view;
    }

    public ColorStateList I1I() {
        C0114LLlI1 c0114LLlI1 = this.f2875Ilil;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2955IL1Iii;
        }
        return null;
    }

    public final boolean IL1Iii(Drawable drawable) {
        if (this.f447lLi1LL == null) {
            this.f447lLi1LL = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f447lLi1LL;
        c0114LLlI1.IL1Iii();
        ColorStateList colorStateListLlLI1 = iIlLiL.LlLI1(this.f2873IL1Iii);
        if (colorStateListLlLI1 != null) {
            c0114LLlI1.f514IL = true;
            c0114LLlI1.f2955IL1Iii = colorStateListLlLI1;
        }
        PorterDuff.Mode modeM1318llL1ii = iIlLiL.m1318llL1ii(this.f2873IL1Iii);
        if (modeM1318llL1ii != null) {
            c0114LLlI1.f2954I1I = true;
            c0114LLlI1.f2956ILil = modeM1318llL1ii;
        }
        if (!c0114LLlI1.f514IL && !c0114LLlI1.f2954I1I) {
            return false;
        }
        iILLL1.m969L11I(drawable, c0114LLlI1, this.f2873IL1Iii.getDrawableState());
        return true;
    }

    public final boolean ILL() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f446IL != null : i == 21;
    }

    public void ILil() {
        Drawable background = this.f2873IL1Iii.getBackground();
        if (background != null) {
            if (ILL() && IL1Iii(background)) {
                return;
            }
            C0114LLlI1 c0114LLlI1 = this.f2875Ilil;
            if (c0114LLlI1 != null) {
                iILLL1.m969L11I(background, c0114LLlI1, this.f2873IL1Iii.getDrawableState());
                return;
            }
            C0114LLlI1 c0114LLlI12 = this.f446IL;
            if (c0114LLlI12 != null) {
                iILLL1.m969L11I(background, c0114LLlI12, this.f2873IL1Iii.getDrawableState());
            }
        }
    }

    public void Ilil(AttributeSet attributeSet, int i) {
        llI lliI11li1 = llI.I11li1(this.f2873IL1Iii.getContext(), attributeSet, ILL.ViewBackgroundHelper, i, 0);
        try {
            int i2 = ILL.ViewBackgroundHelper_android_background;
            if (lliI11li1.m1018lIlii(i2)) {
                this.f2872I1I = lliI11li1.m1011ILl(i2, -1);
                ColorStateList colorStateListM972lLi1LL = this.f2874ILil.m972lLi1LL(this.f2873IL1Iii.getContext(), this.f2872I1I);
                if (colorStateListM972lLi1LL != null) {
                    m923IiL(colorStateListM972lLi1LL);
                }
            }
            int i3 = ILL.ViewBackgroundHelper_backgroundTint;
            if (lliI11li1.m1018lIlii(i3)) {
                iIlLiL.m1314lIIiIlL(this.f2873IL1Iii, lliI11li1.I1I(i3));
            }
            int i4 = ILL.ViewBackgroundHelper_backgroundTintMode;
            if (lliI11li1.m1018lIlii(i4)) {
                iIlLiL.m1326i11LL(this.f2873IL1Iii, llL1ii.Ilil(lliI11li1.ILL(i4, -1), null));
            }
        } finally {
            lliI11li1.m1022lL();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public PorterDuff.Mode m922IL() {
        C0114LLlI1 c0114LLlI1 = this.f2875Ilil;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2956ILil;
        }
        return null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m923IiL(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f446IL == null) {
                this.f446IL = new C0114LLlI1();
            }
            C0114LLlI1 c0114LLlI1 = this.f446IL;
            c0114LLlI1.f2955IL1Iii = colorStateList;
            c0114LLlI1.f514IL = true;
        } else {
            this.f446IL = null;
        }
        ILil();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m924L11I(ColorStateList colorStateList) {
        if (this.f2875Ilil == null) {
            this.f2875Ilil = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f2875Ilil;
        c0114LLlI1.f2955IL1Iii = colorStateList;
        c0114LLlI1.f514IL = true;
        ILil();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m925iILLL1(int i) {
        this.f2872I1I = i;
        iILLL1 iilll1 = this.f2874ILil;
        m923IiL(iilll1 != null ? iilll1.m972lLi1LL(this.f2873IL1Iii.getContext(), i) : null);
        ILil();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m926lLi1LL(Drawable drawable) {
        this.f2872I1I = -1;
        m923IiL(null);
        ILil();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m927il(PorterDuff.Mode mode) {
        if (this.f2875Ilil == null) {
            this.f2875Ilil = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f2875Ilil;
        c0114LLlI1.f2956ILil = mode;
        c0114LLlI1.f2954I1I = true;
        ILil();
    }
}
