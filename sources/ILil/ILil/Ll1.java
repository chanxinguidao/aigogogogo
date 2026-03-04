package ILil.Ilil;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: ArrayMap.java */
/* renamed from: ILil.Ilil.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1<K, V> extends lIlii<K, V> implements Map<K, V> {

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public llL1ii<K, V> f648L11I;

    /* compiled from: ArrayMap.java */
    /* renamed from: ILil.Ilil.Ll丨1$IL1Iii */
    public class IL1Iii extends llL1ii<K, V> {
        public IL1Iii() {
        }

        @Override // ILil.Ilil.llL1ii
        public Map<K, V> I1I() {
            return Ll1.this;
        }

        @Override // ILil.Ilil.llL1ii
        public void IL1Iii() {
            Ll1.this.clear();
        }

        @Override // ILil.Ilil.llL1ii
        public Object ILil(int i, int i2) {
            return Ll1.this.f3080I1I[(i << 1) + i2];
        }

        @Override // ILil.Ilil.llL1ii
        public int Ilil(Object obj) {
            return Ll1.this.m1165lLi1LL(obj);
        }

        @Override // ILil.Ilil.llL1ii
        /* renamed from: I丨L, reason: contains not printable characters */
        public int mo1142IL() {
            return Ll1.this.f662IL;
        }

        @Override // ILil.Ilil.llL1ii
        /* renamed from: I丨iL, reason: contains not printable characters */
        public void mo1143IiL(int i) {
            Ll1.this.ILL(i);
        }

        @Override // ILil.Ilil.llL1ii
        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public V mo1144L11I(int i, V v) {
            return Ll1.this.m1161Ll1(i, v);
        }

        @Override // ILil.Ilil.llL1ii
        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void mo1145iILLL1(K k, V v) {
            Ll1.this.put(k, v);
        }

        @Override // ILil.Ilil.llL1ii
        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int mo1146lLi1LL(Object obj) {
            return Ll1.this.m1160IiL(obj);
        }
    }

    public Ll1() {
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final llL1ii<K, V> m1141ILl() {
        if (this.f648L11I == null) {
            this.f648L11I = new IL1Iii();
        }
        return this.f648L11I;
    }

    public boolean Lil(Collection<?> collection) {
        return llL1ii.LlLI1(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m1141ILl().m1169Ll1();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m1141ILl().m1170lIiI();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        I1I(this.f662IL + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m1141ILl().m1168ILl();
    }

    public Ll1(int i) {
        super(i);
    }

    public Ll1(lIlii lilii) {
        super(lilii);
    }
}
