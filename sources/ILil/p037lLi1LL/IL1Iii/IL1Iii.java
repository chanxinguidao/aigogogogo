package ILil.p037lLi1LL.IL1Iii;

import ILil.p037lLi1LL.IL1Iii.C0139il;
import com.google.android.flexbox.BuildConfig;
import java.util.Arrays;

/* compiled from: ArrayLinkedVariables.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public final I1I f3586I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final ILil f3588ILil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3587IL1Iii = 0;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f963IL = 8;

    /* renamed from: Ilil, reason: collision with root package name */
    public C0139il f3589Ilil = null;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int[] f967lLi1LL = new int[8];

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int[] f966iILLL1 = new int[8];

    /* renamed from: I丨iL, reason: contains not printable characters */
    public float[] f964IiL = new float[8];

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f965L11I = -1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f968il = -1;
    public boolean ILL = false;

    public IL1Iii(ILil iLil, I1I i1i) {
        this.f3588ILil = iLil;
        this.f3586I1I = i1i;
    }

    public final void I1I() {
        int i = this.f965L11I;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            C0139il c0139il = this.f3586I1I.f3583I1I[this.f967lLi1LL[i]];
            if (c0139il != null) {
                c0139il.I1I(this.f3588ILil);
            }
            i = this.f966iILLL1[i];
        }
        this.f965L11I = -1;
        this.f968il = -1;
        this.ILL = false;
        this.f3587IL1Iii = 0;
    }

    public final void IL1Iii(C0139il c0139il, float f, boolean z) {
        if (f == 0.0f) {
            return;
        }
        int i = this.f965L11I;
        if (i == -1) {
            this.f965L11I = 0;
            this.f964IiL[0] = f;
            this.f967lLi1LL[0] = c0139il.f3644ILil;
            this.f966iILLL1[0] = -1;
            c0139il.f1087il++;
            c0139il.IL1Iii(this.f3588ILil);
            this.f3587IL1Iii++;
            if (this.ILL) {
                return;
            }
            int i2 = this.f968il + 1;
            this.f968il = i2;
            int[] iArr = this.f967lLi1LL;
            if (i2 >= iArr.length) {
                this.ILL = true;
                this.f968il = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f3587IL1Iii; i4++) {
            int[] iArr2 = this.f967lLi1LL;
            int i5 = iArr2[i];
            int i6 = c0139il.f3644ILil;
            if (i5 == i6) {
                float[] fArr = this.f964IiL;
                fArr[i] = fArr[i] + f;
                if (fArr[i] == 0.0f) {
                    if (i == this.f965L11I) {
                        this.f965L11I = this.f966iILLL1[i];
                    } else {
                        int[] iArr3 = this.f966iILLL1;
                        iArr3[i3] = iArr3[i];
                    }
                    if (z) {
                        c0139il.I1I(this.f3588ILil);
                    }
                    if (this.ILL) {
                        this.f968il = i;
                    }
                    c0139il.f1087il--;
                    this.f3587IL1Iii--;
                    return;
                }
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f966iILLL1[i];
        }
        int length = this.f968il;
        int i7 = length + 1;
        if (this.ILL) {
            int[] iArr4 = this.f967lLi1LL;
            if (iArr4[length] != -1) {
                length = iArr4.length;
            }
        } else {
            length = i7;
        }
        int[] iArr5 = this.f967lLi1LL;
        if (length >= iArr5.length && this.f3587IL1Iii < iArr5.length) {
            int i8 = 0;
            while (true) {
                int[] iArr6 = this.f967lLi1LL;
                if (i8 >= iArr6.length) {
                    break;
                }
                if (iArr6[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr7 = this.f967lLi1LL;
        if (length >= iArr7.length) {
            length = iArr7.length;
            int i9 = this.f963IL * 2;
            this.f963IL = i9;
            this.ILL = false;
            this.f968il = length - 1;
            this.f964IiL = Arrays.copyOf(this.f964IiL, i9);
            this.f967lLi1LL = Arrays.copyOf(this.f967lLi1LL, this.f963IL);
            this.f966iILLL1 = Arrays.copyOf(this.f966iILLL1, this.f963IL);
        }
        this.f967lLi1LL[length] = c0139il.f3644ILil;
        this.f964IiL[length] = f;
        if (i3 != -1) {
            int[] iArr8 = this.f966iILLL1;
            iArr8[length] = iArr8[i3];
            iArr8[i3] = length;
        } else {
            this.f966iILLL1[length] = this.f965L11I;
            this.f965L11I = length;
        }
        c0139il.f1087il++;
        c0139il.IL1Iii(this.f3588ILil);
        this.f3587IL1Iii++;
        if (!this.ILL) {
            this.f968il++;
        }
        int i10 = this.f968il;
        int[] iArr9 = this.f967lLi1LL;
        if (i10 >= iArr9.length) {
            this.ILL = true;
            this.f968il = iArr9.length - 1;
        }
    }

    public final boolean ILL(C0139il c0139il, lLi1LL lli1ll) {
        return c0139il.f1087il <= 1;
    }

    public C0139il ILil(lLi1LL lli1ll) {
        int i = this.f965L11I;
        C0139il c0139il = null;
        C0139il c0139il2 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            float[] fArr = this.f964IiL;
            float f3 = fArr[i];
            C0139il c0139il3 = this.f3586I1I.f3583I1I[this.f967lLi1LL[i]];
            if (f3 < 0.0f) {
                if (f3 > -0.001f) {
                    fArr[i] = 0.0f;
                    c0139il3.I1I(this.f3588ILil);
                    f3 = 0.0f;
                }
            } else if (f3 < 0.001f) {
                fArr[i] = 0.0f;
                c0139il3.I1I(this.f3588ILil);
                f3 = 0.0f;
            }
            if (f3 != 0.0f) {
                if (c0139il3.f1085iILLL1 == C0139il.IL1Iii.UNRESTRICTED) {
                    if (c0139il2 == null || f > f3) {
                        boolean zILL = ILL(c0139il3, lli1ll);
                        z = zILL;
                        f = f3;
                        c0139il2 = c0139il3;
                    } else if (!z && ILL(c0139il3, lli1ll)) {
                        f = f3;
                        c0139il2 = c0139il3;
                        z = true;
                    }
                } else if (c0139il2 == null && f3 < 0.0f) {
                    if (c0139il == null || f2 > f3) {
                        boolean zILL2 = ILL(c0139il3, lli1ll);
                        z2 = zILL2;
                        f2 = f3;
                        c0139il = c0139il3;
                    } else if (!z2 && ILL(c0139il3, lli1ll)) {
                        f2 = f3;
                        c0139il = c0139il3;
                        z2 = true;
                    }
                }
            }
            i = this.f966iILLL1[i];
        }
        return c0139il2 != null ? c0139il2 : c0139il;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m1782ILl(ILil iLil, ILil iLil2, boolean z) {
        int i = this.f965L11I;
        while (true) {
            for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
                int i3 = this.f967lLi1LL[i];
                C0139il c0139il = iLil2.f3629IL1Iii;
                if (i3 == c0139il.f3644ILil) {
                    float f = this.f964IiL[i];
                    m1788lIiI(c0139il, z);
                    IL1Iii iL1Iii = iLil2.f1056IL;
                    int i4 = iL1Iii.f965L11I;
                    for (int i5 = 0; i4 != -1 && i5 < iL1Iii.f3587IL1Iii; i5++) {
                        IL1Iii(this.f3586I1I.f3583I1I[iL1Iii.f967lLi1LL[i4]], iL1Iii.f964IiL[i4] * f, z);
                        i4 = iL1Iii.f966iILLL1[i4];
                    }
                    iLil.f3630ILil += iLil2.f3630ILil * f;
                    if (z) {
                        iLil2.f3629IL1Iii.I1I(iLil);
                    }
                    i = this.f965L11I;
                } else {
                    i = this.f966iILLL1[i];
                }
            }
            return;
        }
    }

    public void Ilil(float f) {
        int i = this.f965L11I;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            float[] fArr = this.f964IiL;
            fArr[i] = fArr[i] / f;
            i = this.f966iILLL1[i];
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final boolean m1783IL(C0139il c0139il) {
        int i = this.f965L11I;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            if (this.f967lLi1LL[i] == c0139il.f3644ILil) {
                return true;
            }
            i = this.f966iILLL1[i];
        }
        return false;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final C0139il m1784IiL(int i) {
        int i2 = this.f965L11I;
        for (int i3 = 0; i2 != -1 && i3 < this.f3587IL1Iii; i3++) {
            if (i3 == i) {
                return this.f3586I1I.f3583I1I[this.f967lLi1LL[i2]];
            }
            i2 = this.f966iILLL1[i2];
        }
        return null;
    }

    public void Lil(ILil iLil, ILil[] iLilArr) {
        int i = this.f965L11I;
        while (true) {
            for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
                C0139il c0139il = this.f3586I1I.f3583I1I[this.f967lLi1LL[i]];
                if (c0139il.f3642I1I != -1) {
                    float f = this.f964IiL[i];
                    m1788lIiI(c0139il, true);
                    ILil iLil2 = iLilArr[c0139il.f3642I1I];
                    if (!iLil2.f3631Ilil) {
                        IL1Iii iL1Iii = iLil2.f1056IL;
                        int i3 = iL1Iii.f965L11I;
                        for (int i4 = 0; i3 != -1 && i4 < iL1Iii.f3587IL1Iii; i4++) {
                            IL1Iii(this.f3586I1I.f3583I1I[iL1Iii.f967lLi1LL[i3]], iL1Iii.f964IiL[i3] * f, true);
                            i3 = iL1Iii.f966iILLL1[i3];
                        }
                    }
                    iLil.f3630ILil += iLil2.f3630ILil * f;
                    iLil2.f3629IL1Iii.I1I(iLil);
                    i = this.f965L11I;
                } else {
                    i = this.f966iILLL1[i];
                }
            }
            return;
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1785Ll1(C0139il c0139il, float f) {
        if (f == 0.0f) {
            m1788lIiI(c0139il, true);
            return;
        }
        int i = this.f965L11I;
        if (i == -1) {
            this.f965L11I = 0;
            this.f964IiL[0] = f;
            this.f967lLi1LL[0] = c0139il.f3644ILil;
            this.f966iILLL1[0] = -1;
            c0139il.f1087il++;
            c0139il.IL1Iii(this.f3588ILil);
            this.f3587IL1Iii++;
            if (this.ILL) {
                return;
            }
            int i2 = this.f968il + 1;
            this.f968il = i2;
            int[] iArr = this.f967lLi1LL;
            if (i2 >= iArr.length) {
                this.ILL = true;
                this.f968il = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f3587IL1Iii; i4++) {
            int[] iArr2 = this.f967lLi1LL;
            int i5 = iArr2[i];
            int i6 = c0139il.f3644ILil;
            if (i5 == i6) {
                this.f964IiL[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f966iILLL1[i];
        }
        int length = this.f968il;
        int i7 = length + 1;
        if (this.ILL) {
            int[] iArr3 = this.f967lLi1LL;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.f967lLi1LL;
        if (length >= iArr4.length && this.f3587IL1Iii < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f967lLi1LL;
                if (i8 >= iArr5.length) {
                    break;
                }
                if (iArr5[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr6 = this.f967lLi1LL;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i9 = this.f963IL * 2;
            this.f963IL = i9;
            this.ILL = false;
            this.f968il = length - 1;
            this.f964IiL = Arrays.copyOf(this.f964IiL, i9);
            this.f967lLi1LL = Arrays.copyOf(this.f967lLi1LL, this.f963IL);
            this.f966iILLL1 = Arrays.copyOf(this.f966iILLL1, this.f963IL);
        }
        this.f967lLi1LL[length] = c0139il.f3644ILil;
        this.f964IiL[length] = f;
        if (i3 != -1) {
            int[] iArr7 = this.f966iILLL1;
            iArr7[length] = iArr7[i3];
            iArr7[i3] = length;
        } else {
            this.f966iILLL1[length] = this.f965L11I;
            this.f965L11I = length;
        }
        c0139il.f1087il++;
        c0139il.IL1Iii(this.f3588ILil);
        int i10 = this.f3587IL1Iii + 1;
        this.f3587IL1Iii = i10;
        if (!this.ILL) {
            this.f968il++;
        }
        int[] iArr8 = this.f967lLi1LL;
        if (i10 >= iArr8.length) {
            this.ILL = true;
        }
        if (this.f968il >= iArr8.length) {
            this.ILL = true;
            this.f968il = iArr8.length - 1;
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final float m1786L11I(int i) {
        int i2 = this.f965L11I;
        for (int i3 = 0; i2 != -1 && i3 < this.f3587IL1Iii; i3++) {
            if (i3 == i) {
                return this.f964IiL[i2];
            }
            i2 = this.f966iILLL1[i2];
        }
        return 0.0f;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public C0139il m1787iILLL1(boolean[] zArr, C0139il c0139il) {
        C0139il.IL1Iii iL1Iii;
        int i = this.f965L11I;
        C0139il c0139il2 = null;
        float f = 0.0f;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            float[] fArr = this.f964IiL;
            if (fArr[i] < 0.0f) {
                C0139il c0139il3 = this.f3586I1I.f3583I1I[this.f967lLi1LL[i]];
                if ((zArr == null || !zArr[c0139il3.f3644ILil]) && c0139il3 != c0139il && ((iL1Iii = c0139il3.f1085iILLL1) == C0139il.IL1Iii.SLACK || iL1Iii == C0139il.IL1Iii.ERROR)) {
                    float f2 = fArr[i];
                    if (f2 < f) {
                        f = f2;
                        c0139il2 = c0139il3;
                    }
                }
            }
            i = this.f966iILLL1[i];
        }
        return c0139il2;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final float m1788lIiI(C0139il c0139il, boolean z) {
        if (this.f3589Ilil == c0139il) {
            this.f3589Ilil = null;
        }
        int i = this.f965L11I;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f3587IL1Iii) {
            if (this.f967lLi1LL[i] == c0139il.f3644ILil) {
                if (i == this.f965L11I) {
                    this.f965L11I = this.f966iILLL1[i];
                } else {
                    int[] iArr = this.f966iILLL1;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c0139il.I1I(this.f3588ILil);
                }
                c0139il.f1087il--;
                this.f3587IL1Iii--;
                this.f967lLi1LL[i] = -1;
                if (this.ILL) {
                    this.f968il = i;
                }
                return this.f964IiL[i];
            }
            i2++;
            i3 = i;
            i = this.f966iILLL1[i];
        }
        return 0.0f;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final float m1789lLi1LL(C0139il c0139il) {
        int i = this.f965L11I;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            if (this.f967lLi1LL[i] == c0139il.f3644ILil) {
                return this.f964IiL[i];
            }
            i = this.f966iILLL1[i];
        }
        return 0.0f;
    }

    public String toString() {
        int i = this.f965L11I;
        String str = BuildConfig.FLAVOR;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            str = ((str + " -> ") + this.f964IiL[i] + " : ") + this.f3586I1I.f3583I1I[this.f967lLi1LL[i]];
            i = this.f966iILLL1[i];
        }
        return str;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1790il() {
        int i = this.f965L11I;
        for (int i2 = 0; i != -1 && i2 < this.f3587IL1Iii; i2++) {
            float[] fArr = this.f964IiL;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f966iILLL1[i];
        }
    }
}
