package I1I.I1I.p000IL;

import java.util.HashMap;
import java.util.Map;

/* compiled from: ObjectStorage.java */
/* renamed from: I1I.I1I.I丨L.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Map<Long, Object> f2474IL1Iii = new HashMap();

    /* renamed from: ILil, reason: collision with root package name */
    public static Long f2473ILil = new Long(1);

    /* renamed from: I1I, reason: collision with root package name */
    public static final lIiI f2472I1I = new lIiI();

    public static lIiI ILil() {
        return f2472I1I;
    }

    public synchronized Object I1I(long j) {
        return this.f2474IL1Iii.get(Long.valueOf(j));
    }

    public synchronized long IL1Iii(Object obj) {
        long jLongValue;
        jLongValue = f2473ILil.longValue();
        this.f2474IL1Iii.put(Long.valueOf(jLongValue), obj);
        f2473ILil = Long.valueOf(f2473ILil.longValue() + 1);
        return jLongValue;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m278IL(long j) {
        if (this.f2474IL1Iii.get(Long.valueOf(j)) != null) {
            this.f2474IL1Iii.remove(Long.valueOf(j));
        }
    }
}
