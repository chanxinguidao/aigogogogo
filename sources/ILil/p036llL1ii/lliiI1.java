package ILil.p036llL1ii;

import android.view.View;

/* compiled from: VisibilityPropagation.java */
/* renamed from: ILil.ll丨L1ii.l丨liiI1, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class lliiI1 extends llliI {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f3566IL1Iii = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m1774IL(C1 c1, int i) {
        int[] iArr;
        if (c1 == null || (iArr = (int[]) c1.f3581IL1Iii.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // ILil.p036llL1ii.llliI
    public void IL1Iii(C1 c1) {
        View view = c1.f3582ILil;
        Integer numValueOf = (Integer) c1.f3581IL1Iii.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        c1.f3581IL1Iii.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        iArr[0] = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        c1.f3581IL1Iii.put("android:visibilityPropagation:center", iArr);
    }

    @Override // ILil.p036llL1ii.llliI
    public String[] ILil() {
        return f3566IL1Iii;
    }

    public int Ilil(C1 c1) {
        Integer num;
        if (c1 == null || (num = (Integer) c1.f3581IL1Iii.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1775iILLL1(C1 c1) {
        return m1774IL(c1, 1);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1776lLi1LL(C1 c1) {
        return m1774IL(c1, 0);
    }
}
