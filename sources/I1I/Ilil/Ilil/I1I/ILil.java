package I1I.Ilil.Ilil.I1I;

/* compiled from: VolatileDispose.java */
/* loaded from: classes.dex */
public class ILil<T> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public volatile T f2617IL1Iii;

    public T IL1Iii() {
        synchronized (this) {
            if (this.f2617IL1Iii != null) {
                return this.f2617IL1Iii;
            }
            try {
                wait();
                return this.f2617IL1Iii;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void ILil(T t) {
        synchronized (this) {
            this.f2617IL1Iii = t;
            notify();
        }
    }
}
