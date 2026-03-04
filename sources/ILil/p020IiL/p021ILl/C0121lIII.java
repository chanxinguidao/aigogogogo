package ILil.p020IiL.p021ILl;

import android.os.Build;
import android.view.WindowInsets;

/* compiled from: WindowInsetsCompat.java */
/* renamed from: ILil.I丨iL.IL丨丨l.lI丨II, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0121lIII {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f3176IL1Iii;

    public C0121lIII(Object obj) {
        this.f3176IL1Iii = obj;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Object m1349L11I(C0121lIII c0121lIII) {
        if (c0121lIII == null) {
            return null;
        }
        return c0121lIII.f3176IL1Iii;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static C0121lIII m1350il(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C0121lIII(obj);
    }

    public int I1I() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3176IL1Iii).getSystemWindowInsetLeft();
        }
        return 0;
    }

    public C0121lIII IL1Iii() {
        if (Build.VERSION.SDK_INT >= 20) {
            return new C0121lIII(((WindowInsets) this.f3176IL1Iii).consumeSystemWindowInsets());
        }
        return null;
    }

    public int ILil() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3176IL1Iii).getSystemWindowInsetBottom();
        }
        return 0;
    }

    public int Ilil() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3176IL1Iii).getSystemWindowInsetTop();
        }
        return 0;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m1351IL() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3176IL1Iii).getSystemWindowInsetRight();
        }
        return 0;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public C0121lIII m1352IiL(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 20) {
            return new C0121lIII(((WindowInsets) this.f3176IL1Iii).replaceSystemWindowInsets(i, i2, i3, i4));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0121lIII.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f3176IL1Iii;
        Object obj3 = ((C0121lIII) obj).f3176IL1Iii;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f3176IL1Iii;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m1353iILLL1() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f3176IL1Iii).isConsumed();
        }
        return false;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1354lLi1LL() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f3176IL1Iii).hasSystemWindowInsets();
        }
        return false;
    }
}
