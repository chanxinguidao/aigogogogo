package ILil.ILil.p015lIlii;

import ILil.ILil.p014lIiI.IL1Iii.IL1Iii;
import ILil.p020IiL.p027lLi1LL.I1I.iILLL1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* compiled from: TintTypedArray.java */
/* loaded from: classes.dex */
public class llI {

    /* renamed from: I1I, reason: collision with root package name */
    public TypedValue f2930I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f2931IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final TypedArray f2932ILil;

    public llI(Context context, TypedArray typedArray) {
        this.f2931IL1Iii = context;
        this.f2932ILil = typedArray;
    }

    public static llI I11li1(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new llI(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static llI iIi1(Context context, int i, int[] iArr) {
        return new llI(context, context.obtainStyledAttributes(i, iArr));
    }

    public static llI iIlLiL(Context context, AttributeSet attributeSet, int[] iArr) {
        return new llI(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public ColorStateList I1I(int i) {
        int resourceId;
        ColorStateList colorStateListI1I;
        return (!this.f2932ILil.hasValue(i) || (resourceId = this.f2932ILil.getResourceId(i, 0)) == 0 || (colorStateListI1I = IL1Iii.I1I(this.f2931IL1Iii, resourceId)) == null) ? this.f2932ILil.getColorStateList(i) : colorStateListI1I;
    }

    public boolean IL1Iii(int i, boolean z) {
        return this.f2932ILil.getBoolean(i, z);
    }

    public int ILL(int i, int i2) {
        return this.f2932ILil.getInt(i, i2);
    }

    public int ILil(int i, int i2) {
        return this.f2932ILil.getColor(i, i2);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int m1011ILl(int i, int i2) {
        return this.f2932ILil.getResourceId(i, i2);
    }

    public int Ilil(int i, int i2) {
        return this.f2932ILil.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public float m1012IL(int i, float f) {
        return this.f2932ILil.getDimension(i, f);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Drawable m1013IiL(int i) {
        int resourceId;
        if (!this.f2932ILil.hasValue(i) || (resourceId = this.f2932ILil.getResourceId(i, 0)) == 0) {
            return null;
        }
        return iILLL1.ILil().m970IL(this.f2931IL1Iii, resourceId, true);
    }

    public String Lil(int i) {
        return this.f2932ILil.getString(i);
    }

    public CharSequence LlLI1(int i) {
        return this.f2932ILil.getText(i);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int m1014Ll1(int i, int i2) {
        return this.f2932ILil.getInteger(i, i2);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float m1015L11I(int i, float f) {
        return this.f2932ILil.getFloat(i, f);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable m1016iILLL1(int i) {
        int resourceId;
        return (!this.f2932ILil.hasValue(i) || (resourceId = this.f2932ILil.getResourceId(i, 0)) == 0) ? this.f2932ILil.getDrawable(i) : IL1Iii.m874IL(this.f2931IL1Iii, resourceId);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m1017lIiI(int i, int i2) {
        return this.f2932ILil.getLayoutDimension(i, i2);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m1018lIlii(int i) {
        return this.f2932ILil.hasValue(i);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public CharSequence[] m1019llL1ii(int i) {
        return this.f2932ILil.getTextArray(i);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1020lLi1LL(int i, int i2) {
        return this.f2932ILil.getDimensionPixelSize(i, i2);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public Typeface m1021il(int i, int i2, iILLL1.IL1Iii iL1Iii) {
        int resourceId = this.f2932ILil.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2930I1I == null) {
            this.f2930I1I = new TypedValue();
        }
        return iILLL1.I1I(this.f2931IL1Iii, resourceId, this.f2930I1I, i2, iL1Iii);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m1022lL() {
        this.f2932ILil.recycle();
    }
}
