package androidx.core.graphics.drawable;

import ILil.iIi1.IL1Iii;
import android.content.res.ColorStateList;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(IL1Iii iL1Iii) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f4080IL1Iii = iL1Iii.LlLI1(iconCompat.f4080IL1Iii, 1);
        iconCompat.f4079I1I = iL1Iii.m1671il(iconCompat.f4079I1I, 2);
        iconCompat.f1661IL = iL1Iii.m1667lIlii(iconCompat.f1661IL, 3);
        iconCompat.f4082Ilil = iL1Iii.LlLI1(iconCompat.f4082Ilil, 4);
        iconCompat.f1665lLi1LL = iL1Iii.LlLI1(iconCompat.f1665lLi1LL, 5);
        iconCompat.f1664iILLL1 = (ColorStateList) iL1Iii.m1667lIlii(iconCompat.f1664iILLL1, 6);
        iconCompat.f1663L11I = iL1Iii.iIlLiL(iconCompat.f1663L11I, 7);
        iconCompat.Ilil();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, IL1Iii iL1Iii) {
        iL1Iii.llliI(true, true);
        iconCompat.m2381lLi1LL(iL1Iii.m1669lLi1LL());
        int i = iconCompat.f4080IL1Iii;
        if (-1 != i) {
            iL1Iii.m1674(i, 1);
        }
        byte[] bArr = iconCompat.f4079I1I;
        if (bArr != null) {
            iL1Iii.m1666lIII(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f1661IL;
        if (parcelable != null) {
            iL1Iii.m1664l1IIi1(parcelable, 3);
        }
        int i2 = iconCompat.f4082Ilil;
        if (i2 != 0) {
            iL1Iii.m1674(i2, 4);
        }
        int i3 = iconCompat.f1665lLi1LL;
        if (i3 != 0) {
            iL1Iii.m1674(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f1664iILLL1;
        if (colorStateList != null) {
            iL1Iii.m1664l1IIi1(colorStateList, 6);
        }
        String str = iconCompat.f1663L11I;
        if (str != null) {
            iL1Iii.m1670iILLl(str, 7);
        }
    }
}
