package ILil.p020IiL.p026lIiI;

/* compiled from: Pools.java */
/* renamed from: ILil.I丨iL.lIi丨I.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL<T> extends iILLL1<T> {

    /* renamed from: I1I, reason: collision with root package name */
    public final Object f3303I1I;

    public IiL(int i) {
        super(i);
        this.f3303I1I = new Object();
    }

    @Override // ILil.p020IiL.p026lIiI.iILLL1, ILil.p020IiL.p026lIiI.lLi1LL
    public boolean IL1Iii(T t) {
        boolean zIL1Iii;
        synchronized (this.f3303I1I) {
            zIL1Iii = super.IL1Iii(t);
        }
        return zIL1Iii;
    }

    @Override // ILil.p020IiL.p026lIiI.iILLL1, ILil.p020IiL.p026lIiI.lLi1LL
    public T ILil() {
        T t;
        synchronized (this.f3303I1I) {
            t = (T) super.ILil();
        }
        return t;
    }
}
