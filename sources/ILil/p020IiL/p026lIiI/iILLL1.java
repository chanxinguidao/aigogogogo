package ILil.p020IiL.p026lIiI;

/* compiled from: Pools.java */
/* renamed from: ILil.I丨iL.lIi丨I.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1<T> implements lLi1LL<T> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object[] f3304IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3305ILil;

    public iILLL1(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f3304IL1Iii = new Object[i];
    }

    public final boolean I1I(T t) {
        for (int i = 0; i < this.f3305ILil; i++) {
            if (this.f3304IL1Iii[i] == t) {
                return true;
            }
        }
        return false;
    }

    @Override // ILil.p020IiL.p026lIiI.lLi1LL
    public boolean IL1Iii(T t) {
        if (I1I(t)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i = this.f3305ILil;
        Object[] objArr = this.f3304IL1Iii;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f3305ILil = i + 1;
        return true;
    }

    @Override // ILil.p020IiL.p026lIiI.lLi1LL
    public T ILil() {
        int i = this.f3305ILil;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f3304IL1Iii;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f3305ILil = i - 1;
        return t;
    }
}
