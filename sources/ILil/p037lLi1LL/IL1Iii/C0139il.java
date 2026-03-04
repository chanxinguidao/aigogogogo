package ILil.p037lLi1LL.IL1Iii;

import com.google.android.flexbox.BuildConfig;
import java.util.Arrays;

/* compiled from: SolverVariable.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0139il {
    public static int ILL = 1;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public String f3643IL1Iii;

    /* renamed from: Ilil, reason: collision with root package name */
    public float f3645Ilil;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii f1085iILLL1;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3644ILil = -1;

    /* renamed from: I1I, reason: collision with root package name */
    public int f3642I1I = -1;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1082IL = 0;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public float[] f1086lLi1LL = new float[7];

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ILil[] f1083IiL = new ILil[8];

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1084L11I = 0;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f1087il = 0;

    /* compiled from: SolverVariable.java */
    /* renamed from: ILil.l丨Li1LL.IL1Iii.丨il$IL1Iii */
    public enum IL1Iii {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C0139il(IL1Iii iL1Iii, String str) {
        this.f1085iILLL1 = iL1Iii;
    }

    public static void ILil() {
        ILL++;
    }

    public final void I1I(ILil iLil) {
        int i = this.f1084L11I;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f1083IiL[i2] == iLil) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    ILil[] iLilArr = this.f1083IiL;
                    int i4 = i2 + i3;
                    iLilArr[i4] = iLilArr[i4 + 1];
                }
                this.f1084L11I--;
                return;
            }
        }
    }

    public final void IL1Iii(ILil iLil) {
        int i = 0;
        while (true) {
            int i2 = this.f1084L11I;
            if (i >= i2) {
                ILil[] iLilArr = this.f1083IiL;
                if (i2 >= iLilArr.length) {
                    this.f1083IiL = (ILil[]) Arrays.copyOf(iLilArr, iLilArr.length * 2);
                }
                ILil[] iLilArr2 = this.f1083IiL;
                int i3 = this.f1084L11I;
                iLilArr2[i3] = iLil;
                this.f1084L11I = i3 + 1;
                return;
            }
            if (this.f1083IiL[i] == iLil) {
                return;
            } else {
                i++;
            }
        }
    }

    public void Ilil(IL1Iii iL1Iii, String str) {
        this.f1085iILLL1 = iL1Iii;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1928IL() {
        this.f3643IL1Iii = null;
        this.f1085iILLL1 = IL1Iii.UNKNOWN;
        this.f1082IL = 0;
        this.f3644ILil = -1;
        this.f3642I1I = -1;
        this.f3645Ilil = 0.0f;
        this.f1084L11I = 0;
        this.f1087il = 0;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1929lLi1LL(ILil iLil) {
        int i = this.f1084L11I;
        for (int i2 = 0; i2 < i; i2++) {
            ILil[] iLilArr = this.f1083IiL;
            iLilArr[i2].f1056IL.m1782ILl(iLilArr[i2], iLil, false);
        }
        this.f1084L11I = 0;
    }

    public String toString() {
        return BuildConfig.FLAVOR + this.f3643IL1Iii;
    }
}
