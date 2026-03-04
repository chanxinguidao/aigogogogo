package p043lLi1LL.ILil.IL1Iii;

/* compiled from: PendingPostQueue.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public final class Ll1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public ILL f4672IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public ILL f4673ILil;

    public synchronized ILL I1I(int i) throws InterruptedException {
        if (this.f4672IL1Iii == null) {
            wait(i);
        }
        return ILil();
    }

    public synchronized void IL1Iii(ILL ill) {
        try {
            if (ill == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            ILL ill2 = this.f4673ILil;
            if (ill2 != null) {
                ill2.f4656I1I = ill;
                this.f4673ILil = ill;
            } else {
                if (this.f4672IL1Iii != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f4673ILil = ill;
                this.f4672IL1Iii = ill;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized ILL ILil() {
        ILL ill;
        ill = this.f4672IL1Iii;
        if (ill != null) {
            ILL ill2 = ill.f4656I1I;
            this.f4672IL1Iii = ill2;
            if (ill2 == null) {
                this.f4673ILil = null;
            }
        }
        return ill;
    }
}
