package ILil.Ilil;

/* compiled from: LongSparseArray.java */
/* loaded from: classes.dex */
public class Lil<E> implements Cloneable {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Object f642lLi1LL = new Object();

    /* renamed from: I1I, reason: collision with root package name */
    public long[] f3066I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f3067ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3068Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object[] f643IL;

    public Lil() {
        this(10);
    }

    /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil<E> clone() {
        try {
            Lil<E> lil = (Lil) super.clone();
            lil.f3066I1I = (long[]) this.f3066I1I.clone();
            lil.f643IL = (Object[]) this.f643IL.clone();
            return lil;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void IL1Iii(long j, E e) {
        int i = this.f3068Ilil;
        if (i != 0 && j <= this.f3066I1I[i - 1]) {
            ILL(j, e);
            return;
        }
        if (this.f3067ILil && i >= this.f3066I1I.length) {
            Ilil();
        }
        int i2 = this.f3068Ilil;
        if (i2 >= this.f3066I1I.length) {
            int iM1129lLi1LL = C0119ILl.m1129lLi1LL(i2 + 1);
            long[] jArr = new long[iM1129lLi1LL];
            Object[] objArr = new Object[iM1129lLi1LL];
            long[] jArr2 = this.f3066I1I;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f643IL;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3066I1I = jArr;
            this.f643IL = objArr;
        }
        this.f3066I1I[i2] = j;
        this.f643IL[i2] = e;
        this.f3068Ilil = i2 + 1;
    }

    public void ILL(long j, E e) {
        int iILil = C0119ILl.ILil(this.f3066I1I, this.f3068Ilil, j);
        if (iILil >= 0) {
            this.f643IL[iILil] = e;
            return;
        }
        int i = ~iILil;
        int i2 = this.f3068Ilil;
        if (i < i2) {
            Object[] objArr = this.f643IL;
            if (objArr[i] == f642lLi1LL) {
                this.f3066I1I[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f3067ILil && i2 >= this.f3066I1I.length) {
            Ilil();
            i = ~C0119ILl.ILil(this.f3066I1I, this.f3068Ilil, j);
        }
        int i3 = this.f3068Ilil;
        if (i3 >= this.f3066I1I.length) {
            int iM1129lLi1LL = C0119ILl.m1129lLi1LL(i3 + 1);
            long[] jArr = new long[iM1129lLi1LL];
            Object[] objArr2 = new Object[iM1129lLi1LL];
            long[] jArr2 = this.f3066I1I;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f643IL;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3066I1I = jArr;
            this.f643IL = objArr2;
        }
        int i4 = this.f3068Ilil;
        if (i4 - i != 0) {
            long[] jArr3 = this.f3066I1I;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f643IL;
            System.arraycopy(objArr4, i, objArr4, i5, this.f3068Ilil - i);
        }
        this.f3066I1I[i] = j;
        this.f643IL[i] = e;
        this.f3068Ilil++;
    }

    public void ILil() {
        int i = this.f3068Ilil;
        Object[] objArr = this.f643IL;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f3068Ilil = 0;
        this.f3067ILil = false;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int m1130ILl() {
        if (this.f3067ILil) {
            Ilil();
        }
        return this.f3068Ilil;
    }

    public final void Ilil() {
        int i = this.f3068Ilil;
        long[] jArr = this.f3066I1I;
        Object[] objArr = this.f643IL;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f642lLi1LL) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f3067ILil = false;
        this.f3068Ilil = i2;
    }

    @Deprecated
    /* renamed from: I丨L, reason: contains not printable characters */
    public void m1131IL(long j) {
        m1132Ll1(j);
    }

    public E Lil(int i) {
        if (this.f3067ILil) {
            Ilil();
        }
        return (E) this.f643IL[i];
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m1132Ll1(long j) {
        int iILil = C0119ILl.ILil(this.f3066I1I, this.f3068Ilil, j);
        if (iILil >= 0) {
            Object[] objArr = this.f643IL;
            Object obj = objArr[iILil];
            Object obj2 = f642lLi1LL;
            if (obj != obj2) {
                objArr[iILil] = obj2;
                this.f3067ILil = true;
            }
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m1133L11I(long j) {
        if (this.f3067ILil) {
            Ilil();
        }
        return C0119ILl.ILil(this.f3066I1I, this.f3068Ilil, j);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public E m1134iILLL1(long j, E e) {
        int iILil = C0119ILl.ILil(this.f3066I1I, this.f3068Ilil, j);
        if (iILil >= 0) {
            Object[] objArr = this.f643IL;
            if (objArr[iILil] != f642lLi1LL) {
                return (E) objArr[iILil];
            }
        }
        return e;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m1135lIiI(int i) {
        Object[] objArr = this.f643IL;
        Object obj = objArr[i];
        Object obj2 = f642lLi1LL;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f3067ILil = true;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public E m1136lLi1LL(long j) {
        return m1134iILLL1(j, null);
    }

    public String toString() {
        if (m1130ILl() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3068Ilil * 28);
        sb.append('{');
        for (int i = 0; i < this.f3068Ilil; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m1137il(i));
            sb.append('=');
            E eLil = Lil(i);
            if (eLil != this) {
                sb.append(eLil);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public long m1137il(int i) {
        if (this.f3067ILil) {
            Ilil();
        }
        return this.f3066I1I[i];
    }

    public Lil(int i) {
        this.f3067ILil = false;
        if (i == 0) {
            this.f3066I1I = C0119ILl.f3065ILil;
            this.f643IL = C0119ILl.f3063I1I;
        } else {
            int iM1129lLi1LL = C0119ILl.m1129lLi1LL(i);
            this.f3066I1I = new long[iM1129lLi1LL];
            this.f643IL = new Object[iM1129lLi1LL];
        }
    }
}
