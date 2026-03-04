package ILil.ILil.p015lIlii;

import ILil.p020IiL.p025iILLL1.IL1Iii;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;

/* compiled from: ThemeUtils.java */
/* renamed from: ILil.ILil.lI丨lii.lI丨II, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0112lIII {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f2922IL1Iii = new ThreadLocal<>();

    /* renamed from: ILil, reason: collision with root package name */
    public static final int[] f2923ILil = {-16842910};

    /* renamed from: I1I, reason: collision with root package name */
    public static final int[] f2921I1I = {R.attr.state_focused};

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final int[] f484IL = {R.attr.state_pressed};

    /* renamed from: Ilil, reason: collision with root package name */
    public static final int[] f2924Ilil = {R.attr.state_checked};

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final int[] f486lLi1LL = new int[0];

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final int[] f485iILLL1 = new int[1];

    public static int I1I(Context context, int i, float f) {
        return IL1Iii.m1445IL(ILil(context, i), Math.round(Color.alpha(r0) * f));
    }

    public static int IL1Iii(Context context, int i) {
        ColorStateList colorStateListM1004IL = m1004IL(context, i);
        if (colorStateListM1004IL != null && colorStateListM1004IL.isStateful()) {
            return colorStateListM1004IL.getColorForState(f2923ILil, colorStateListM1004IL.getDefaultColor());
        }
        TypedValue typedValueIlil = Ilil();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueIlil, true);
        return I1I(context, i, typedValueIlil.getFloat());
    }

    public static int ILil(Context context, int i) {
        int[] iArr = f485iILLL1;
        iArr[0] = i;
        llI lliIIlLiL = llI.iIlLiL(context, null, iArr);
        try {
            return lliIIlLiL.ILil(0, 0);
        } finally {
            lliIIlLiL.m1022lL();
        }
    }

    public static TypedValue Ilil() {
        ThreadLocal<TypedValue> threadLocal = f2922IL1Iii;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static ColorStateList m1004IL(Context context, int i) {
        int[] iArr = f485iILLL1;
        iArr[0] = i;
        llI lliIIlLiL = llI.iIlLiL(context, null, iArr);
        try {
            return lliIIlLiL.I1I(0);
        } finally {
            lliIIlLiL.m1022lL();
        }
    }
}
