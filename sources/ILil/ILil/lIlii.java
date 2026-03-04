package ILil.Ilil;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: SimpleArrayMap.java */
/* renamed from: ILil.Ilil.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public class lIlii<K, V> {

    /* renamed from: Ilil, reason: collision with root package name */
    public static Object[] f3079Ilil;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static int f659IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Object[] f660iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int f661lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    public Object[] f3080I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public int[] f3081ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f662IL;

    public lIlii() {
        this.f3081ILil = C0119ILl.f3064IL1Iii;
        this.f3080I1I = C0119ILl.f3063I1I;
        this.f662IL = 0;
    }

    public static int ILil(int[] iArr, int i, int i2) {
        try {
            return C0119ILl.IL1Iii(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1159IL(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (lIlii.class) {
                if (f659IiL < 10) {
                    objArr[0] = f660iILLL1;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    f660iILLL1 = objArr;
                    f659IiL++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (lIlii.class) {
                if (f661lLi1LL < 10) {
                    objArr[0] = f3079Ilil;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f3079Ilil = objArr;
                    f661lLi1LL++;
                }
            }
        }
    }

    public void I1I(int i) {
        int i2 = this.f662IL;
        int[] iArr = this.f3081ILil;
        if (iArr.length < i) {
            Object[] objArr = this.f3080I1I;
            IL1Iii(i);
            if (this.f662IL > 0) {
                System.arraycopy(iArr, 0, this.f3081ILil, 0, i2);
                System.arraycopy(objArr, 0, this.f3080I1I, 0, i2 << 1);
            }
            m1159IL(iArr, objArr, i2);
        }
        if (this.f662IL != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final void IL1Iii(int i) {
        if (i == 8) {
            synchronized (lIlii.class) {
                Object[] objArr = f660iILLL1;
                if (objArr != null) {
                    this.f3080I1I = objArr;
                    f660iILLL1 = (Object[]) objArr[0];
                    this.f3081ILil = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f659IiL--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (lIlii.class) {
                Object[] objArr2 = f3079Ilil;
                if (objArr2 != null) {
                    this.f3080I1I = objArr2;
                    f3079Ilil = (Object[]) objArr2[0];
                    this.f3081ILil = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f661lLi1LL--;
                    return;
                }
            }
        }
        this.f3081ILil = new int[i];
        this.f3080I1I = new Object[i << 1];
    }

    public V ILL(int i) {
        Object[] objArr = this.f3080I1I;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.f662IL;
        int i4 = 0;
        if (i3 <= 1) {
            m1159IL(this.f3081ILil, objArr, i3);
            this.f3081ILil = C0119ILl.f3064IL1Iii;
            this.f3080I1I = C0119ILl.f3063I1I;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.f3081ILil;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.f3080I1I;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.f3080I1I;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                IL1Iii(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.f662IL) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.f3081ILil, 0, i);
                    System.arraycopy(objArr, 0, this.f3080I1I, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.f3081ILil, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.f3080I1I, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.f662IL) {
            throw new ConcurrentModificationException();
        }
        this.f662IL = i4;
        return v;
    }

    public int Ilil(Object obj, int i) {
        int i2 = this.f662IL;
        if (i2 == 0) {
            return -1;
        }
        int iILil = ILil(this.f3081ILil, i2, i);
        if (iILil < 0 || obj.equals(this.f3080I1I[iILil << 1])) {
            return iILil;
        }
        int i3 = iILil + 1;
        while (i3 < i2 && this.f3081ILil[i3] == i) {
            if (obj.equals(this.f3080I1I[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iILil - 1; i4 >= 0 && this.f3081ILil[i4] == i; i4--) {
            if (obj.equals(this.f3080I1I[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int m1160IiL(Object obj) {
        int i = this.f662IL * 2;
        Object[] objArr = this.f3080I1I;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public V m1161Ll1(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f3080I1I;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public K m1162L11I(int i) {
        return (K) this.f3080I1I[i << 1];
    }

    public void clear() {
        int i = this.f662IL;
        if (i > 0) {
            int[] iArr = this.f3081ILil;
            Object[] objArr = this.f3080I1I;
            this.f3081ILil = C0119ILl.f3064IL1Iii;
            this.f3080I1I = C0119ILl.f3063I1I;
            this.f662IL = 0;
            m1159IL(iArr, objArr, i);
        }
        if (this.f662IL > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m1165lLi1LL(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m1160IiL(obj) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lIlii) {
            lIlii lilii = (lIlii) obj;
            if (size() != lilii.size()) {
                return false;
            }
            for (int i = 0; i < this.f662IL; i++) {
                try {
                    K kM1162L11I = m1162L11I(i);
                    V vM1164lIiI = m1164lIiI(i);
                    Object obj2 = lilii.get(kM1162L11I);
                    if (vM1164lIiI == null) {
                        if (obj2 != null || !lilii.containsKey(kM1162L11I)) {
                            return false;
                        }
                    } else if (!vM1164lIiI.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f662IL; i2++) {
                try {
                    K kM1162L11I2 = m1162L11I(i2);
                    V vM1164lIiI2 = m1164lIiI(i2);
                    Object obj3 = map.get(kM1162L11I2);
                    if (vM1164lIiI2 == null) {
                        if (obj3 != null || !map.containsKey(kM1162L11I2)) {
                            return false;
                        }
                    } else if (!vM1164lIiI2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int iM1165lLi1LL = m1165lLi1LL(obj);
        return iM1165lLi1LL >= 0 ? (V) this.f3080I1I[(iM1165lLi1LL << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.f3081ILil;
        Object[] objArr = this.f3080I1I;
        int i = this.f662IL;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1163iILLL1() {
        int i = this.f662IL;
        if (i == 0) {
            return -1;
        }
        int iILil = ILil(this.f3081ILil, i, 0);
        if (iILil < 0 || this.f3080I1I[iILil << 1] == null) {
            return iILil;
        }
        int i2 = iILil + 1;
        while (i2 < i && this.f3081ILil[i2] == 0) {
            if (this.f3080I1I[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iILil - 1; i3 >= 0 && this.f3081ILil[i3] == 0; i3--) {
            if (this.f3080I1I[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public boolean isEmpty() {
        return this.f662IL <= 0;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public V m1164lIiI(int i) {
        return (V) this.f3080I1I[(i << 1) + 1];
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1165lLi1LL(Object obj) {
        return obj == null ? m1163iILLL1() : Ilil(obj, obj.hashCode());
    }

    public V put(K k, V v) {
        int i;
        int iIlil;
        int i2 = this.f662IL;
        if (k == null) {
            iIlil = m1163iILLL1();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iIlil = Ilil(k, iHashCode);
        }
        if (iIlil >= 0) {
            int i3 = (iIlil << 1) + 1;
            Object[] objArr = this.f3080I1I;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = ~iIlil;
        int[] iArr = this.f3081ILil;
        if (i2 >= iArr.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            Object[] objArr2 = this.f3080I1I;
            IL1Iii(i5);
            if (i2 != this.f662IL) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3081ILil;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f3080I1I, 0, objArr2.length);
            }
            m1159IL(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.f3081ILil;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.f3080I1I;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.f662IL - i4) << 1);
        }
        int i7 = this.f662IL;
        if (i2 == i7) {
            int[] iArr4 = this.f3081ILil;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.f3080I1I;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.f662IL = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    public V remove(Object obj) {
        int iM1165lLi1LL = m1165lLi1LL(obj);
        if (iM1165lLi1LL >= 0) {
            return ILL(iM1165lLi1LL);
        }
        return null;
    }

    public V replace(K k, V v) {
        int iM1165lLi1LL = m1165lLi1LL(k);
        if (iM1165lLi1LL >= 0) {
            return m1161Ll1(iM1165lLi1LL, v);
        }
        return null;
    }

    public int size() {
        return this.f662IL;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f662IL * 28);
        sb.append('{');
        for (int i = 0; i < this.f662IL; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kM1162L11I = m1162L11I(i);
            if (kM1162L11I != this) {
                sb.append(kM1162L11I);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vM1164lIiI = m1164lIiI(i);
            if (vM1164lIiI != this) {
                sb.append(vM1164lIiI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1166il(lIlii<? extends K, ? extends V> lilii) {
        int i = lilii.f662IL;
        I1I(this.f662IL + i);
        if (this.f662IL != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(lilii.m1162L11I(i2), lilii.m1164lIiI(i2));
            }
        } else if (i > 0) {
            System.arraycopy(lilii.f3081ILil, 0, this.f3081ILil, 0, i);
            System.arraycopy(lilii.f3080I1I, 0, this.f3080I1I, 0, i << 1);
            this.f662IL = i;
        }
    }

    public boolean remove(Object obj, Object obj2) {
        int iM1165lLi1LL = m1165lLi1LL(obj);
        if (iM1165lLi1LL < 0) {
            return false;
        }
        V vM1164lIiI = m1164lIiI(iM1165lLi1LL);
        if (obj2 != vM1164lIiI && (obj2 == null || !obj2.equals(vM1164lIiI))) {
            return false;
        }
        ILL(iM1165lLi1LL);
        return true;
    }

    public boolean replace(K k, V v, V v2) {
        int iM1165lLi1LL = m1165lLi1LL(k);
        if (iM1165lLi1LL < 0) {
            return false;
        }
        V vM1164lIiI = m1164lIiI(iM1165lLi1LL);
        if (vM1164lIiI != v && (v == null || !v.equals(vM1164lIiI))) {
            return false;
        }
        m1161Ll1(iM1165lLi1LL, v2);
        return true;
    }

    public lIlii(int i) {
        if (i == 0) {
            this.f3081ILil = C0119ILl.f3064IL1Iii;
            this.f3080I1I = C0119ILl.f3063I1I;
        } else {
            IL1Iii(i);
        }
        this.f662IL = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lIlii(lIlii<K, V> lilii) {
        this();
        if (lilii != 0) {
            m1166il(lilii);
        }
    }
}
