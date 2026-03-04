package ILil.I1I.IL1Iii.ILil;

import ILil.I1I.IL1Iii.ILil.ILil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FastSafeIterableMap.java */
/* loaded from: classes.dex */
public class IL1Iii<K, V> extends ILil<K, V> {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public HashMap<K, ILil.I1I<K, V>> f279lLi1LL = new HashMap<>();

    @Override // ILil.I1I.IL1Iii.ILil.ILil
    public ILil.I1I<K, V> I1I(K k) {
        return this.f279lLi1LL.get(k);
    }

    @Override // ILil.I1I.IL1Iii.ILil.ILil
    /* renamed from: I丨iL, reason: contains not printable characters */
    public V mo618IiL(K k) {
        V v = (V) super.mo618IiL(k);
        this.f279lLi1LL.remove(k);
        return v;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Map.Entry<K, V> m619L11I(K k) {
        if (contains(k)) {
            return this.f279lLi1LL.get(k).f2717Ilil;
        }
        return null;
    }

    public boolean contains(K k) {
        return this.f279lLi1LL.containsKey(k);
    }

    @Override // ILil.I1I.IL1Iii.ILil.ILil
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public V mo620iILLL1(K k, V v) {
        ILil.I1I<K, V> I1I2 = I1I(k);
        if (I1I2 != null) {
            return I1I2.f2715I1I;
        }
        this.f279lLi1LL.put(k, m622lLi1LL(k, v));
        return null;
    }
}
