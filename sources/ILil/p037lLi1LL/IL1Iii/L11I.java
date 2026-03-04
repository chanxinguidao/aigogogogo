package ILil.p037lLi1LL.IL1Iii;

/* compiled from: Pools.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I<T> implements IiL<T> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object[] f3632IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3633ILil;

    public L11I(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f3632IL1Iii = new Object[i];
    }

    @Override // ILil.p037lLi1LL.IL1Iii.IiL
    public void I1I(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.f3633ILil;
            Object[] objArr = this.f3632IL1Iii;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.f3633ILil = i3 + 1;
            }
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.IiL
    public boolean IL1Iii(T t) {
        int i = this.f3633ILil;
        Object[] objArr = this.f3632IL1Iii;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f3633ILil = i + 1;
        return true;
    }

    @Override // ILil.p037lLi1LL.IL1Iii.IiL
    public T ILil() {
        int i = this.f3633ILil;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f3632IL1Iii;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f3633ILil = i - 1;
        return t;
    }
}
