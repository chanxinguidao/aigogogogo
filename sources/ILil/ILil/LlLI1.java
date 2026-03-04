package ILil.Ilil;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class LlLI1<K, V> {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3069I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final LinkedHashMap<K, V> f3070IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3071ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f3072Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f644IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f645IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f646iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f647lLi1LL;

    public LlLI1(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f3069I1I = i;
        this.f3070IL1Iii = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V I1I(K k) {
        V v;
        Objects.requireNonNull(k, "key == null");
        synchronized (this) {
            V v2 = this.f3070IL1Iii.get(k);
            if (v2 != null) {
                this.f646iILLL1++;
                return v2;
            }
            this.f645IiL++;
            V vIL1Iii = IL1Iii(k);
            if (vIL1Iii == null) {
                return null;
            }
            synchronized (this) {
                this.f3072Ilil++;
                v = (V) this.f3070IL1Iii.put(k, vIL1Iii);
                if (v != null) {
                    this.f3070IL1Iii.put(k, v);
                } else {
                    this.f3071ILil += Ilil(k, vIL1Iii);
                }
            }
            if (v != null) {
                ILil(false, k, vIL1Iii, v);
                return v;
            }
            m1139iILLL1(this.f3069I1I);
            return vIL1Iii;
        }
    }

    public V IL1Iii(K k) {
        return null;
    }

    public void ILil(boolean z, K k, V v, V v2) {
    }

    public final int Ilil(K k, V v) {
        int iM1140lLi1LL = m1140lLi1LL(k, v);
        if (iM1140lLi1LL >= 0) {
            return iM1140lLi1LL;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final V m1138IL(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f644IL++;
            this.f3071ILil += Ilil(k, v);
            vPut = this.f3070IL1Iii.put(k, v);
            if (vPut != null) {
                this.f3071ILil -= Ilil(k, vPut);
            }
        }
        if (vPut != null) {
            ILil(false, k, vPut, v);
        }
        m1139iILLL1(this.f3069I1I);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1139iILLL1(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f3071ILil     // Catch: java.lang.Throwable -> L71
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, V> r0 = r4.f3070IL1Iii     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L11
            int r0 = r4.f3071ILil     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L52
        L11:
            int r0 = r4.f3071ILil     // Catch: java.lang.Throwable -> L71
            if (r0 <= r5) goto L50
            java.util.LinkedHashMap<K, V> r0 = r4.f3070IL1Iii     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L1e
            goto L50
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r4.f3070IL1Iii     // Catch: java.lang.Throwable -> L71
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L71
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.util.LinkedHashMap<K, V> r2 = r4.f3070IL1Iii     // Catch: java.lang.Throwable -> L71
            r2.remove(r1)     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f3071ILil     // Catch: java.lang.Throwable -> L71
            int r3 = r4.Ilil(r1, r0)     // Catch: java.lang.Throwable -> L71
            int r2 = r2 - r3
            r4.f3071ILil = r2     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f647lLi1LL     // Catch: java.lang.Throwable -> L71
            r3 = 1
            int r2 = r2 + r3
            r4.f647lLi1LL = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r4.ILil(r3, r1, r0, r2)
            goto L0
        L50:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            return
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.lang.Throwable -> L71
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L71
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r5     // Catch: java.lang.Throwable -> L71
        L71:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.Ilil.LlLI1.m1139iILLL1(int):void");
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1140lLi1LL(K k, V v) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f646iILLL1;
        i2 = this.f645IiL + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f3069I1I), Integer.valueOf(this.f646iILLL1), Integer.valueOf(this.f645IiL), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
