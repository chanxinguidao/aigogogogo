package ILil.I1I.IL1Iii.ILil;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
/* loaded from: classes.dex */
public class ILil<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: I1I, reason: collision with root package name */
    public I1I<K, V> f2712I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public I1I<K, V> f2713ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public WeakHashMap<iILLL1<K, V>, Boolean> f280IL = new WeakHashMap<>();

    /* renamed from: Ilil, reason: collision with root package name */
    public int f2714Ilil = 0;

    /* compiled from: SafeIterableMap.java */
    public static class I1I<K, V> implements Map.Entry<K, V> {

        /* renamed from: I1I, reason: collision with root package name */
        public final V f2715I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final K f2716ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public I1I<K, V> f2717Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public I1I<K, V> f281IL;

        public I1I(K k, V v) {
            this.f2716ILil = k;
            this.f2715I1I = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof I1I)) {
                return false;
            }
            I1I i1i = (I1I) obj;
            return this.f2716ILil.equals(i1i.f2716ILil) && this.f2715I1I.equals(i1i.f2715I1I);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f2716ILil;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f2715I1I;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f2716ILil.hashCode() ^ this.f2715I1I.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f2716ILil + "=" + this.f2715I1I;
        }
    }

    /* compiled from: SafeIterableMap.java */
    public static class IL1Iii<K, V> extends lLi1LL<K, V> {
        public IL1Iii(I1I<K, V> i1i, I1I<K, V> i1i2) {
            super(i1i, i1i2);
        }

        @Override // ILil.I1I.IL1Iii.ILil.ILil.lLi1LL
        public I1I<K, V> I1I(I1I<K, V> i1i) {
            return i1i.f281IL;
        }

        @Override // ILil.I1I.IL1Iii.ILil.ILil.lLi1LL
        public I1I<K, V> ILil(I1I<K, V> i1i) {
            return i1i.f2717Ilil;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: ILil.I1I.IL1Iii.ILil.ILil$ILil, reason: collision with other inner class name */
    public static class C0028ILil<K, V> extends lLi1LL<K, V> {
        public C0028ILil(I1I<K, V> i1i, I1I<K, V> i1i2) {
            super(i1i, i1i2);
        }

        @Override // ILil.I1I.IL1Iii.ILil.ILil.lLi1LL
        public I1I<K, V> I1I(I1I<K, V> i1i) {
            return i1i.f2717Ilil;
        }

        @Override // ILil.I1I.IL1Iii.ILil.ILil.lLi1LL
        public I1I<K, V> ILil(I1I<K, V> i1i) {
            return i1i.f281IL;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: ILil.I1I.IL1Iii.ILil.ILil$I丨L, reason: invalid class name */
    public class IL implements Iterator<Map.Entry<K, V>>, iILLL1<K, V> {

        /* renamed from: I1I, reason: collision with root package name */
        public boolean f2718I1I = true;

        /* renamed from: ILil, reason: collision with root package name */
        public I1I<K, V> f2719ILil;

        public IL() {
        }

        @Override // ILil.I1I.IL1Iii.ILil.ILil.iILLL1
        public void IL1Iii(I1I<K, V> i1i) {
            I1I<K, V> i1i2 = this.f2719ILil;
            if (i1i == i1i2) {
                I1I<K, V> i1i3 = i1i2.f2717Ilil;
                this.f2719ILil = i1i3;
                this.f2718I1I = i1i3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f2718I1I) {
                this.f2718I1I = false;
                this.f2719ILil = ILil.this.f2713ILil;
            } else {
                I1I<K, V> i1i = this.f2719ILil;
                this.f2719ILil = i1i != null ? i1i.f281IL : null;
            }
            return this.f2719ILil;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2718I1I) {
                return ILil.this.f2713ILil != null;
            }
            I1I<K, V> i1i = this.f2719ILil;
            return (i1i == null || i1i.f281IL == null) ? false : true;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: ILil.I1I.IL1Iii.ILil.ILil$iI丨LLL1, reason: invalid class name */
    public interface iILLL1<K, V> {
        void IL1Iii(I1I<K, V> i1i);
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: ILil.I1I.IL1Iii.ILil.ILil$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL<K, V> implements Iterator<Map.Entry<K, V>>, iILLL1<K, V> {

        /* renamed from: I1I, reason: collision with root package name */
        public I1I<K, V> f2720I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public I1I<K, V> f2721ILil;

        public lLi1LL(I1I<K, V> i1i, I1I<K, V> i1i2) {
            this.f2721ILil = i1i2;
            this.f2720I1I = i1i;
        }

        public abstract I1I<K, V> I1I(I1I<K, V> i1i);

        @Override // ILil.I1I.IL1Iii.ILil.ILil.iILLL1
        public void IL1Iii(I1I<K, V> i1i) {
            if (this.f2721ILil == i1i && i1i == this.f2720I1I) {
                this.f2720I1I = null;
                this.f2721ILil = null;
            }
            I1I<K, V> i1i2 = this.f2721ILil;
            if (i1i2 == i1i) {
                this.f2721ILil = ILil(i1i2);
            }
            if (this.f2720I1I == i1i) {
                this.f2720I1I = Ilil();
            }
        }

        public abstract I1I<K, V> ILil(I1I<K, V> i1i);

        public final I1I<K, V> Ilil() {
            I1I<K, V> i1i = this.f2720I1I;
            I1I<K, V> i1i2 = this.f2721ILil;
            if (i1i == i1i2 || i1i2 == null) {
                return null;
            }
            return I1I(i1i);
        }

        @Override // java.util.Iterator
        /* renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            I1I<K, V> i1i = this.f2720I1I;
            this.f2720I1I = Ilil();
            return i1i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2720I1I != null;
        }
    }

    public I1I<K, V> I1I(K k) {
        I1I<K, V> i1i = this.f2713ILil;
        while (i1i != null && !i1i.f2716ILil.equals(k)) {
            i1i = i1i.f281IL;
        }
        return i1i;
    }

    public Iterator<Map.Entry<K, V>> IL1Iii() {
        C0028ILil c0028ILil = new C0028ILil(this.f2712I1I, this.f2713ILil);
        this.f280IL.put(c0028ILil, Boolean.FALSE);
        return c0028ILil;
    }

    public Map.Entry<K, V> ILil() {
        return this.f2713ILil;
    }

    public Map.Entry<K, V> Ilil() {
        return this.f2712I1I;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public ILil<K, V>.IL m621IL() {
        ILil<K, V>.IL il = new IL();
        this.f280IL.put(il, Boolean.FALSE);
        return il;
    }

    /* renamed from: I丨iL */
    public V mo618IiL(K k) {
        I1I<K, V> I1I2 = I1I(k);
        if (I1I2 == null) {
            return null;
        }
        this.f2714Ilil--;
        if (!this.f280IL.isEmpty()) {
            Iterator<iILLL1<K, V>> it = this.f280IL.keySet().iterator();
            while (it.hasNext()) {
                it.next().IL1Iii(I1I2);
            }
        }
        I1I<K, V> i1i = I1I2.f2717Ilil;
        if (i1i != null) {
            i1i.f281IL = I1I2.f281IL;
        } else {
            this.f2713ILil = I1I2.f281IL;
        }
        I1I<K, V> i1i2 = I1I2.f281IL;
        if (i1i2 != null) {
            i1i2.f2717Ilil = i1i;
        } else {
            this.f2712I1I = i1i;
        }
        I1I2.f281IL = null;
        I1I2.f2717Ilil = null;
        return I1I2.f2715I1I;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        if (size() != iLil.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = iLil.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    /* renamed from: iI丨LLL1 */
    public V mo620iILLL1(K k, V v) {
        I1I<K, V> I1I2 = I1I(k);
        if (I1I2 != null) {
            return I1I2.f2715I1I;
        }
        m622lLi1LL(k, v);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        IL1Iii iL1Iii = new IL1Iii(this.f2713ILil, this.f2712I1I);
        this.f280IL.put(iL1Iii, Boolean.FALSE);
        return iL1Iii;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public I1I<K, V> m622lLi1LL(K k, V v) {
        I1I<K, V> i1i = new I1I<>(k, v);
        this.f2714Ilil++;
        I1I<K, V> i1i2 = this.f2712I1I;
        if (i1i2 == null) {
            this.f2713ILil = i1i;
            this.f2712I1I = i1i;
            return i1i;
        }
        i1i2.f281IL = i1i;
        i1i.f2717Ilil = i1i2;
        this.f2712I1I = i1i;
        return i1i;
    }

    public int size() {
        return this.f2714Ilil;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
