package ILil.Ilil;

/* compiled from: SparseArrayCompat.java */
/* loaded from: classes.dex */
public class iIi1<E> implements Cloneable {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Object f650lLi1LL = new Object();

    /* renamed from: I1I, reason: collision with root package name */
    public int[] f3073I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f3074ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3075Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object[] f651IL;

    public iIi1() {
        this(10);
    }

    /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public iIi1<E> clone() {
        try {
            iIi1<E> iii1 = (iIi1) super.clone();
            iii1.f3073I1I = (int[]) this.f3073I1I.clone();
            iii1.f651IL = (Object[]) this.f651IL.clone();
            return iii1;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void IL1Iii(int i, E e) {
        int i2 = this.f3075Ilil;
        if (i2 != 0 && i <= this.f3073I1I[i2 - 1]) {
            ILL(i, e);
            return;
        }
        if (this.f3074ILil && i2 >= this.f3073I1I.length) {
            m1148IL();
        }
        int i3 = this.f3075Ilil;
        if (i3 >= this.f3073I1I.length) {
            int iIlil = C0119ILl.Ilil(i3 + 1);
            int[] iArr = new int[iIlil];
            Object[] objArr = new Object[iIlil];
            int[] iArr2 = this.f3073I1I;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f651IL;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3073I1I = iArr;
            this.f651IL = objArr;
        }
        this.f3073I1I[i3] = i;
        this.f651IL[i3] = e;
        this.f3075Ilil = i3 + 1;
    }

    public void ILL(int i, E e) {
        int iIL1Iii = C0119ILl.IL1Iii(this.f3073I1I, this.f3075Ilil, i);
        if (iIL1Iii >= 0) {
            this.f651IL[iIL1Iii] = e;
            return;
        }
        int i2 = ~iIL1Iii;
        int i3 = this.f3075Ilil;
        if (i2 < i3) {
            Object[] objArr = this.f651IL;
            if (objArr[i2] == f650lLi1LL) {
                this.f3073I1I[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f3074ILil && i3 >= this.f3073I1I.length) {
            m1148IL();
            i2 = ~C0119ILl.IL1Iii(this.f3073I1I, this.f3075Ilil, i);
        }
        int i4 = this.f3075Ilil;
        if (i4 >= this.f3073I1I.length) {
            int iIlil = C0119ILl.Ilil(i4 + 1);
            int[] iArr = new int[iIlil];
            Object[] objArr2 = new Object[iIlil];
            int[] iArr2 = this.f3073I1I;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f651IL;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3073I1I = iArr;
            this.f651IL = objArr2;
        }
        int i5 = this.f3075Ilil;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f3073I1I;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f651IL;
            System.arraycopy(objArr4, i2, objArr4, i6, this.f3075Ilil - i2);
        }
        this.f3073I1I[i2] = i;
        this.f651IL[i2] = e;
        this.f3075Ilil++;
    }

    public void ILil() {
        int i = this.f3075Ilil;
        Object[] objArr = this.f651IL;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f3075Ilil = 0;
        this.f3074ILil = false;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public E m1147ILl(int i) {
        if (this.f3074ILil) {
            m1148IL();
        }
        return (E) this.f651IL[i];
    }

    public E Ilil(int i) {
        return m1153lLi1LL(i, null);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m1148IL() {
        int i = this.f3075Ilil;
        int[] iArr = this.f3073I1I;
        Object[] objArr = this.f651IL;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f650lLi1LL) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f3074ILil = false;
        this.f3075Ilil = i2;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1149Ll1(int i) {
        int iIL1Iii = C0119ILl.IL1Iii(this.f3073I1I, this.f3075Ilil, i);
        if (iIL1Iii >= 0) {
            Object[] objArr = this.f651IL;
            Object obj = objArr[iIL1Iii];
            Object obj2 = f650lLi1LL;
            if (obj != obj2) {
                objArr[iIL1Iii] = obj2;
                this.f3074ILil = true;
            }
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m1150L11I(E e) {
        if (this.f3074ILil) {
            m1148IL();
        }
        for (int i = 0; i < this.f3075Ilil; i++) {
            if (this.f651IL[i] == e) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1151iILLL1(int i) {
        if (this.f3074ILil) {
            m1148IL();
        }
        return C0119ILl.IL1Iii(this.f3073I1I, this.f3075Ilil, i);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m1152lIiI() {
        if (this.f3074ILil) {
            m1148IL();
        }
        return this.f3075Ilil;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public E m1153lLi1LL(int i, E e) {
        int iIL1Iii = C0119ILl.IL1Iii(this.f3073I1I, this.f3075Ilil, i);
        if (iIL1Iii >= 0) {
            Object[] objArr = this.f651IL;
            if (objArr[iIL1Iii] != f650lLi1LL) {
                return (E) objArr[iIL1Iii];
            }
        }
        return e;
    }

    public String toString() {
        if (m1152lIiI() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3075Ilil * 28);
        sb.append('{');
        for (int i = 0; i < this.f3075Ilil; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m1154il(i));
            sb.append('=');
            E eM1147ILl = m1147ILl(i);
            if (eM1147ILl != this) {
                sb.append(eM1147ILl);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m1154il(int i) {
        if (this.f3074ILil) {
            m1148IL();
        }
        return this.f3073I1I[i];
    }

    public iIi1(int i) {
        this.f3074ILil = false;
        if (i == 0) {
            this.f3073I1I = C0119ILl.f3064IL1Iii;
            this.f651IL = C0119ILl.f3063I1I;
        } else {
            int iIlil = C0119ILl.Ilil(i);
            this.f3073I1I = new int[iIlil];
            this.f651IL = new Object[iIlil];
        }
    }
}
