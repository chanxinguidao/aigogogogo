package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.p020IiL.Lil.ILil;
import ILil.p020IiL.p027lLi1LL.I1I.iILLL1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: AppCompatTextHelper.java */
/* renamed from: ILil.ILil.lI丨lii.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public C0114LLlI1 f2912I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final TextView f2913IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public C0114LLlI1 f2914ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public C0114LLlI1 f2915Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public C0114LLlI1 f476IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public C0114LLlI1 f477IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public Typeface f478Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C0110ILl f479L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public C0114LLlI1 f480iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f481lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public C0114LLlI1 f482lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f483il = 0;
    public int ILL = -1;

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: ILil.ILil.lI丨lii.lIi丨I$IL1Iii */
    public static class IL1Iii extends iILLL1.IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f2916I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final WeakReference<lIiI> f2917IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f2918ILil;

        /* compiled from: AppCompatTextHelper.java */
        /* renamed from: ILil.ILil.lI丨lii.lIi丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0035IL1Iii implements Runnable {

            /* renamed from: I1I, reason: collision with root package name */
            public final Typeface f2919I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public final WeakReference<lIiI> f2920ILil;

            public RunnableC0035IL1Iii(IL1Iii iL1Iii, WeakReference<lIiI> weakReference, Typeface typeface) {
                this.f2920ILil = weakReference;
                this.f2919I1I = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                lIiI liii = this.f2920ILil.get();
                if (liii == null) {
                    return;
                }
                liii.m996lIII(this.f2919I1I);
            }
        }

        public IL1Iii(lIiI liii, int i, int i2) {
            this.f2917IL1Iii = new WeakReference<>(liii);
            this.f2918ILil = i;
            this.f2916I1I = i2;
        }

        @Override // ILil.p020IiL.p027lLi1LL.I1I.iILLL1.IL1Iii
        public void onFontRetrievalFailed(int i) {
        }

        @Override // ILil.p020IiL.p027lLi1LL.I1I.iILLL1.IL1Iii
        public void onFontRetrieved(Typeface typeface) {
            int i;
            lIiI liii = this.f2917IL1Iii.get();
            if (liii == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f2918ILil) != -1) {
                typeface = Typeface.create(typeface, i, (this.f2916I1I & 2) != 0);
            }
            liii.m998llL1ii(new RunnableC0035IL1Iii(this, this.f2917IL1Iii, typeface));
        }
    }

    public lIiI(TextView textView) {
        this.f2913IL1Iii = textView;
        this.f479L11I = new C0110ILl(textView);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static C0114LLlI1 m988IL(Context context, iILLL1 iilll1, int i) {
        ColorStateList colorStateListM972lLi1LL = iilll1.m972lLi1LL(context, i);
        if (colorStateListM972lLi1LL == null) {
            return null;
        }
        C0114LLlI1 c0114LLlI1 = new C0114LLlI1();
        c0114LLlI1.f514IL = true;
        c0114LLlI1.f2955IL1Iii = colorStateListM972lLi1LL;
        return c0114LLlI1;
    }

    public void I11L(PorterDuff.Mode mode) {
        if (this.f477IiL == null) {
            this.f477IiL = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f477IiL;
        c0114LLlI1.f2956ILil = mode;
        c0114LLlI1.f2954I1I = mode != null;
        m1002l();
    }

    public void I11li1(int i) {
        this.f479L11I.I11L(i);
    }

    public void I1I() {
        this.f479L11I.ILil();
    }

    public final void IL1Iii(Drawable drawable, C0114LLlI1 c0114LLlI1) {
        if (drawable == null || c0114LLlI1 == null) {
            return;
        }
        iILLL1.m969L11I(drawable, c0114LLlI1, this.f2913IL1Iii.getDrawableState());
    }

    public PorterDuff.Mode ILL() {
        C0114LLlI1 c0114LLlI1 = this.f477IiL;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2956ILil;
        }
        return null;
    }

    public void ILil() {
        if (this.f2914ILil != null || this.f2912I1I != null || this.f476IL != null || this.f2915Ilil != null) {
            Drawable[] compoundDrawables = this.f2913IL1Iii.getCompoundDrawables();
            IL1Iii(compoundDrawables[0], this.f2914ILil);
            IL1Iii(compoundDrawables[1], this.f2912I1I);
            IL1Iii(compoundDrawables[2], this.f476IL);
            IL1Iii(compoundDrawables[3], this.f2915Ilil);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f482lLi1LL == null && this.f480iILLL1 == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f2913IL1Iii.getCompoundDrawablesRelative();
            IL1Iii(compoundDrawablesRelative[0], this.f482lLi1LL);
            IL1Iii(compoundDrawablesRelative[2], this.f480iILLL1);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m989ILl(boolean z, int i, int i2, int i3, int i4) {
        if (ILil.f3234IL1Iii) {
            return;
        }
        I1I();
    }

    public int Ilil() {
        return this.f479L11I.m916il();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int[] m990IiL() {
        return this.f479L11I.m912lIiI();
    }

    public final void LL1IL(Context context, llI lli) {
        String strLil;
        this.f483il = lli.ILL(ILL.TextAppearance_android_textStyle, this.f483il);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iILL = lli.ILL(ILL.TextAppearance_android_textFontWeight, -1);
            this.ILL = iILL;
            if (iILL != -1) {
                this.f483il = (this.f483il & 2) | 0;
            }
        }
        int i2 = ILL.TextAppearance_android_fontFamily;
        if (!lli.m1018lIlii(i2) && !lli.m1018lIlii(ILL.TextAppearance_fontFamily)) {
            int i3 = ILL.TextAppearance_android_typeface;
            if (lli.m1018lIlii(i3)) {
                this.f481lIiI = false;
                int iILL2 = lli.ILL(i3, 1);
                if (iILL2 == 1) {
                    this.f478Ll1 = Typeface.SANS_SERIF;
                    return;
                } else if (iILL2 == 2) {
                    this.f478Ll1 = Typeface.SERIF;
                    return;
                } else {
                    if (iILL2 != 3) {
                        return;
                    }
                    this.f478Ll1 = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f478Ll1 = null;
        int i4 = ILL.TextAppearance_fontFamily;
        if (lli.m1018lIlii(i4)) {
            i2 = i4;
        }
        int i5 = this.ILL;
        int i6 = this.f483il;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM1021il = lli.m1021il(i2, this.f483il, new IL1Iii(this, i5, i6));
                if (typefaceM1021il != null) {
                    if (i < 28 || this.ILL == -1) {
                        this.f478Ll1 = typefaceM1021il;
                    } else {
                        this.f478Ll1 = Typeface.create(Typeface.create(typefaceM1021il, 0), this.ILL, (this.f483il & 2) != 0);
                    }
                }
                this.f481lIiI = this.f478Ll1 == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f478Ll1 != null || (strLil = lli.Lil(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.ILL == -1) {
            this.f478Ll1 = Typeface.create(strLil, this.f483il);
        } else {
            this.f478Ll1 = Typeface.create(Typeface.create(strLil, 0), this.ILL, (this.f483il & 2) != 0);
        }
    }

    public void Lil() {
        ILil();
    }

    public void LlLI1(Context context, int i) {
        String strLil;
        ColorStateList colorStateListI1I;
        llI lliIIi1 = llI.iIi1(context, i, ILL.TextAppearance);
        int i2 = ILL.TextAppearance_textAllCaps;
        if (lliIIi1.m1018lIlii(i2)) {
            m997lIlii(lliIIi1.IL1Iii(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = ILL.TextAppearance_android_textColor;
            if (lliIIi1.m1018lIlii(i4) && (colorStateListI1I = lliIIi1.I1I(i4)) != null) {
                this.f2913IL1Iii.setTextColor(colorStateListI1I);
            }
        }
        int i5 = ILL.TextAppearance_android_textSize;
        if (lliIIi1.m1018lIlii(i5) && lliIIi1.m1020lLi1LL(i5, -1) == 0) {
            this.f2913IL1Iii.setTextSize(0, 0.0f);
        }
        LL1IL(context, lliIIi1);
        if (i3 >= 26) {
            int i6 = ILL.TextAppearance_fontVariationSettings;
            if (lliIIi1.m1018lIlii(i6) && (strLil = lliIIi1.Lil(i6)) != null) {
                this.f2913IL1Iii.setFontVariationSettings(strLil);
            }
        }
        lliIIi1.m1022lL();
        Typeface typeface = this.f478Ll1;
        if (typeface != null) {
            this.f2913IL1Iii.setTypeface(typeface, this.f483il);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m991Ll1() {
        return this.f479L11I.iIi1();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m992L11I() {
        return this.f479L11I.m904ILl();
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m993LlLLL(int i, float f) {
        this.f479L11I.m918l(i, f);
    }

    public void iIi1(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f479L11I.I11li1(i, i2, i3, i4);
    }

    public void iIlLiL(int[] iArr, int i) throws IllegalArgumentException {
        this.f479L11I.m917lL(iArr, i);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m994iILLL1() {
        return this.f479L11I.m908Ll1();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b A[PHI: r11 r13
  0x015b: PHI (r11v2 android.content.res.ColorStateList) = (r11v1 android.content.res.ColorStateList), (r11v7 android.content.res.ColorStateList) binds: [B:62:0x0134, B:70:0x0154] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r13v2 android.content.res.ColorStateList) = (r13v1 android.content.res.ColorStateList), (r13v4 android.content.res.ColorStateList) binds: [B:62:0x0134, B:70:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0196  */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: lIi丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m995lIiI(android.util.AttributeSet r24, int r25) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p015lIlii.lIiI.m995lIiI(android.util.AttributeSet, int):void");
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m996lIII(Typeface typeface) {
        if (this.f481lIiI) {
            this.f2913IL1Iii.setTypeface(typeface);
            this.f478Ll1 = typeface;
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m997lIlii(boolean z) {
        this.f2913IL1Iii.setAllCaps(z);
    }

    public final void llliI(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f2913IL1Iii.getCompoundDrawablesRelative();
            TextView textView = this.f2913IL1Iii;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (i >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.f2913IL1Iii.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.f2913IL1Iii;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.f2913IL1Iii.getCompoundDrawables();
        TextView textView3 = this.f2913IL1Iii;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m998llL1ii(Runnable runnable) {
        this.f2913IL1Iii.post(runnable);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m999lLi1LL() {
        return this.f479L11I.ILL();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public ColorStateList m1000il() {
        C0114LLlI1 c0114LLlI1 = this.f477IiL;
        if (c0114LLlI1 != null) {
            return c0114LLlI1.f2955IL1Iii;
        }
        return null;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m1001lL(ColorStateList colorStateList) {
        if (this.f477IiL == null) {
            this.f477IiL = new C0114LLlI1();
        }
        C0114LLlI1 c0114LLlI1 = this.f477IiL;
        c0114LLlI1.f2955IL1Iii = colorStateList;
        c0114LLlI1.f514IL = colorStateList != null;
        m1002l();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final void m1002l() {
        C0114LLlI1 c0114LLlI1 = this.f477IiL;
        this.f2914ILil = c0114LLlI1;
        this.f2912I1I = c0114LLlI1;
        this.f476IL = c0114LLlI1;
        this.f2915Ilil = c0114LLlI1;
        this.f482lLi1LL = c0114LLlI1;
        this.f480iILLL1 = c0114LLlI1;
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m10031(int i, float f) {
        if (ILil.f3234IL1Iii || m991Ll1()) {
            return;
        }
        m993LlLLL(i, f);
    }
}
