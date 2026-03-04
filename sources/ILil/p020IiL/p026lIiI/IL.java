package ILil.p020IiL.p026lIiI;

/* compiled from: Pair.java */
/* renamed from: ILil.I丨iL.lIi丨I.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL<F, S> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final F f3301IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final S f3302ILil;

    public IL(F f, S s) {
        this.f3301IL1Iii = f;
        this.f3302ILil = s;
    }

    public static <A, B> IL<A, B> IL1Iii(A a, B b) {
        return new IL<>(a, b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IL)) {
            return false;
        }
        IL il = (IL) obj;
        return I1I.IL1Iii(il.f3301IL1Iii, this.f3301IL1Iii) && I1I.IL1Iii(il.f3302ILil, this.f3302ILil);
    }

    public int hashCode() {
        F f = this.f3301IL1Iii;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.f3302ILil;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f3301IL1Iii) + " " + String.valueOf(this.f3302ILil) + "}";
    }
}
