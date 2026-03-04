package ILil.p020IiL.p021ILl;

import android.view.View;
import android.view.ViewParent;

/* compiled from: NestedScrollingChildHelper.java */
/* loaded from: classes.dex */
public class ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public final View f3140I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ViewParent f3141IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public ViewParent f3142ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int[] f3143Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f695IL;

    public ILL(View view) {
        this.f3140I1I = view;
    }

    public boolean I1I(int i, int i2, int[] iArr, int[] iArr2) {
        return m1216IL(i, i2, iArr, iArr2, 0);
    }

    public boolean IL1Iii(float f, float f2, boolean z) {
        ViewParent viewParentM1219L11I;
        if (!m1221lIiI() || (viewParentM1219L11I = m1219L11I(0)) == null) {
            return false;
        }
        return I11L.IL1Iii(viewParentM1219L11I, this.f3140I1I, f, f2, z);
    }

    public boolean ILL() {
        return m1218Ll1(0);
    }

    public boolean ILil(float f, float f2) {
        ViewParent viewParentM1219L11I;
        if (!m1221lIiI() || (viewParentM1219L11I = m1219L11I(0)) == null) {
            return false;
        }
        return I11L.ILil(viewParentM1219L11I, this.f3140I1I, f, f2);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1215ILl(boolean z) {
        if (this.f695IL) {
            iIlLiL.LII(this.f3140I1I);
        }
        this.f695IL = z;
    }

    public void Ilil(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m1217IiL(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1216IL(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentM1219L11I;
        int i4;
        int i5;
        if (!m1221lIiI() || (viewParentM1219L11I = m1219L11I(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f3140I1I.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m1225il();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        I11L.I1I(viewParentM1219L11I, this.f3140I1I, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.f3140I1I.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m1217IiL(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM1219L11I;
        int i6;
        int i7;
        int[] iArr3;
        if (!m1221lIiI() || (viewParentM1219L11I = m1219L11I(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f3140I1I.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM1225il = m1225il();
            iArrM1225il[0] = 0;
            iArrM1225il[1] = 0;
            iArr3 = iArrM1225il;
        } else {
            iArr3 = iArr2;
        }
        I11L.m1210IL(viewParentM1219L11I, this.f3140I1I, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f3140I1I.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public final void Lil(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f3141IL1Iii = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.f3142ILil = viewParent;
        }
    }

    public boolean LlLI1(int i) {
        return m1223llL1ii(i, 0);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m1218Ll1(int i) {
        return m1219L11I(i) != null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ViewParent m1219L11I(int i) {
        if (i == 0) {
            return this.f3141IL1Iii;
        }
        if (i != 1) {
            return null;
        }
        return this.f3142ILil;
    }

    public void iIi1(int i) {
        ViewParent viewParentM1219L11I = m1219L11I(i);
        if (viewParentM1219L11I != null) {
            I11L.m1212iILLL1(viewParentM1219L11I, this.f3140I1I, i);
            Lil(i, null);
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m1220iILLL1(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return m1217IiL(i, i2, i3, i4, iArr, i5, null);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1221lIiI() {
        return this.f695IL;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m1222lIlii() {
        iIi1(0);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m1223llL1ii(int i, int i2) {
        if (m1218Ll1(i2)) {
            return true;
        }
        if (!m1221lIiI()) {
            return false;
        }
        View view = this.f3140I1I;
        for (ViewParent parent = this.f3140I1I.getParent(); parent != null; parent = parent.getParent()) {
            if (I11L.m1213lLi1LL(parent, view, this.f3140I1I, i, i2)) {
                Lil(i2, parent);
                I11L.Ilil(parent, view, this.f3140I1I, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m1224lLi1LL(int i, int i2, int i3, int i4, int[] iArr) {
        return m1217IiL(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int[] m1225il() {
        if (this.f3143Ilil == null) {
            this.f3143Ilil = new int[2];
        }
        return this.f3143Ilil;
    }
}
