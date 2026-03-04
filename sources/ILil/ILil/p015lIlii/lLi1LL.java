package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.p020IiL.Lil.I1I;
import ILil.p020IiL.p025iILLL1.ILL.IL1Iii;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* compiled from: AppCompatCompoundButtonHelper.java */
/* renamed from: ILil.ILil.lI丨lii.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final CompoundButton f2938IL1Iii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f498lLi1LL;

    /* renamed from: ILil, reason: collision with root package name */
    public ColorStateList f2939ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public PorterDuff.Mode f2937I1I = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f497IL = false;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f2940Ilil = false;

    public lLi1LL(CompoundButton compoundButton) {
        this.f2938IL1Iii = compoundButton;
    }

    public ColorStateList I1I() {
        return this.f2939ILil;
    }

    public void IL1Iii() throws NoSuchFieldException {
        Drawable drawableIL1Iii = I1I.IL1Iii(this.f2938IL1Iii);
        if (drawableIL1Iii != null) {
            if (this.f497IL || this.f2940Ilil) {
                Drawable drawableMutate = IL1Iii.m1453lIlii(drawableIL1Iii).mutate();
                if (this.f497IL) {
                    IL1Iii.Lil(drawableMutate, this.f2939ILil);
                }
                if (this.f2940Ilil) {
                    IL1Iii.LlLI1(drawableMutate, this.f2937I1I);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2938IL1Iii.getDrawableState());
                }
                this.f2938IL1Iii.setButtonDrawable(drawableMutate);
            }
        }
    }

    public int ILil(int i) {
        Drawable drawableIL1Iii;
        return (Build.VERSION.SDK_INT >= 17 || (drawableIL1Iii = I1I.IL1Iii(this.f2938IL1Iii)) == null) ? i : i + drawableIL1Iii.getIntrinsicWidth();
    }

    public void Ilil(AttributeSet attributeSet, int i) {
        boolean z;
        int resourceId;
        int resourceId2;
        TypedArray typedArrayObtainStyledAttributes = this.f2938IL1Iii.getContext().obtainStyledAttributes(attributeSet, ILL.CompoundButton, i, 0);
        try {
            int i2 = ILL.CompoundButton_buttonCompat;
            if (!typedArrayObtainStyledAttributes.hasValue(i2) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i2, 0)) == 0) {
                z = false;
            } else {
                try {
                    CompoundButton compoundButton = this.f2938IL1Iii;
                    compoundButton.setButtonDrawable(ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(compoundButton.getContext(), resourceId2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                }
            }
            if (!z) {
                int i3 = ILL.CompoundButton_android_button;
                if (typedArrayObtainStyledAttributes.hasValue(i3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i3, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f2938IL1Iii;
                    compoundButton2.setButtonDrawable(ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(compoundButton2.getContext(), resourceId));
                }
            }
            int i4 = ILL.CompoundButton_buttonTint;
            if (typedArrayObtainStyledAttributes.hasValue(i4)) {
                I1I.I1I(this.f2938IL1Iii, typedArrayObtainStyledAttributes.getColorStateList(i4));
            }
            int i5 = ILL.CompoundButton_buttonTintMode;
            if (typedArrayObtainStyledAttributes.hasValue(i5)) {
                I1I.m1395IL(this.f2938IL1Iii, llL1ii.Ilil(typedArrayObtainStyledAttributes.getInt(i5, -1), null));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public PorterDuff.Mode m1024IL() {
        return this.f2937I1I;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m1025IiL(PorterDuff.Mode mode) throws NoSuchFieldException {
        this.f2937I1I = mode;
        this.f2940Ilil = true;
        IL1Iii();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1026iILLL1(ColorStateList colorStateList) throws NoSuchFieldException {
        this.f2939ILil = colorStateList;
        this.f497IL = true;
        IL1Iii();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1027lLi1LL() throws NoSuchFieldException {
        if (this.f498lLi1LL) {
            this.f498lLi1LL = false;
        } else {
            this.f498lLi1LL = true;
            IL1Iii();
        }
    }
}
