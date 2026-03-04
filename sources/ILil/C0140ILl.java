package Ilil;

import com.mysql.jdbc.StatementImpl;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Options.java */
/* renamed from: Ilil.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140ILl extends AbstractList<iILLL1> implements RandomAccess {

    /* renamed from: I1I, reason: collision with root package name */
    public final int[] f3680I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final iILLL1[] f3681ILil;

    public C0140ILl(iILLL1[] iilll1Arr, int[] iArr) {
        this.f3681ILil = iilll1Arr;
        this.f3680I1I = iArr;
    }

    public static int I1I(I1I i1i) {
        return (int) (i1i.m1980I() / 4);
    }

    public static void IL1Iii(long j, I1I i1i, int i, List<iILLL1> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        int i6;
        I1I i1i2;
        int i7 = i2;
        if (i7 >= i3) {
            throw new AssertionError();
        }
        for (int i8 = i7; i8 < i3; i8++) {
            if (list.get(i8).size() < i) {
                throw new AssertionError();
            }
        }
        iILLL1 iilll1 = list.get(i2);
        iILLL1 iilll12 = list.get(i3 - 1);
        int iIntValue = -1;
        if (i == iilll1.size()) {
            iIntValue = list2.get(i7).intValue();
            i7++;
            iilll1 = list.get(i7);
        }
        int i9 = i7;
        if (iilll1.getByte(i) == iilll12.getByte(i)) {
            int i10 = 0;
            int iMin = Math.min(iilll1.size(), iilll12.size());
            for (int i11 = i; i11 < iMin && iilll1.getByte(i11) == iilll12.getByte(i11); i11++) {
                i10++;
            }
            long jI1I = 1 + j + I1I(i1i) + 2 + i10;
            i1i.m2002lIIiIlL(-i10);
            i1i.m2002lIIiIlL(iIntValue);
            int i12 = i;
            while (true) {
                i4 = i + i10;
                if (i12 >= i4) {
                    break;
                }
                i1i.m2002lIIiIlL(iilll1.getByte(i12) & StatementImpl.USES_VARIABLES_UNKNOWN);
                i12++;
            }
            if (i9 + 1 == i3) {
                if (i4 != list.get(i9).size()) {
                    throw new AssertionError();
                }
                i1i.m2002lIIiIlL(list2.get(i9).intValue());
                return;
            } else {
                I1I i1i3 = new I1I();
                i1i.m2002lIIiIlL((int) ((I1I(i1i3) + jI1I) * (-1)));
                IL1Iii(jI1I, i1i3, i4, list, i9, i3, list2);
                i1i.write(i1i3, i1i3.m1980I());
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i9 + 1; i14 < i3; i14++) {
            if (list.get(i14 - 1).getByte(i) != list.get(i14).getByte(i)) {
                i13++;
            }
        }
        long jI1I2 = j + I1I(i1i) + 2 + (i13 * 2);
        i1i.m2002lIIiIlL(i13);
        i1i.m2002lIIiIlL(iIntValue);
        for (int i15 = i9; i15 < i3; i15++) {
            byte b = list.get(i15).getByte(i);
            if (i15 == i9 || b != list.get(i15 - 1).getByte(i)) {
                i1i.m2002lIIiIlL(b & StatementImpl.USES_VARIABLES_UNKNOWN);
            }
        }
        I1I i1i4 = new I1I();
        int i16 = i9;
        while (i16 < i3) {
            byte b2 = list.get(i16).getByte(i);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i5 = i3;
                    break;
                } else {
                    if (b2 != list.get(i18).getByte(i)) {
                        i5 = i18;
                        break;
                    }
                    i18++;
                }
            }
            if (i17 == i5 && i + 1 == list.get(i16).size()) {
                i1i.m2002lIIiIlL(list2.get(i16).intValue());
                i6 = i5;
                i1i2 = i1i4;
            } else {
                i1i.m2002lIIiIlL((int) ((I1I(i1i4) + jI1I2) * (-1)));
                i6 = i5;
                i1i2 = i1i4;
                IL1Iii(jI1I2, i1i4, i + 1, list, i16, i5, list2);
            }
            i1i4 = i1i2;
            i16 = i6;
        }
        I1I i1i5 = i1i4;
        i1i.write(i1i5, i1i5.m1980I());
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
    
        continue;
     */
    /* renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Ilil.C0140ILl m2027IL(Ilil.iILLL1... r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ilil.C0140ILl.m2027IL(Ilil.iI丨LLL1[]):Ilil.IL丨丨l");
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public iILLL1 get(int i) {
        return this.f3681ILil[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3681ILil.length;
    }
}
