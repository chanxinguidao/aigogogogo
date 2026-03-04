package p043lLi1LL.ILil.IL1Iii;

import java.util.logging.Level;

/* compiled from: BackgroundPoster.java */
/* loaded from: classes.dex */
public final class ILil implements Runnable, lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public final I1I f4659I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Ll1 f4660ILil = new Ll1();

    /* renamed from: I丨L, reason: contains not printable characters */
    public volatile boolean f2153IL;

    public ILil(I1I i1i) {
        this.f4659I1I = i1i;
    }

    @Override // p043lLi1LL.ILil.IL1Iii.lIiI
    public void IL1Iii(lIlii lilii, Object obj) {
        ILL illIL1Iii = ILL.IL1Iii(lilii, obj);
        synchronized (this) {
            this.f4660ILil.IL1Iii(illIL1Iii);
            if (!this.f2153IL) {
                this.f2153IL = true;
                this.f4659I1I.m2889IL().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                ILL illI1I = this.f4660ILil.I1I(1000);
                if (illI1I == null) {
                    synchronized (this) {
                        illI1I = this.f4660ILil.ILil();
                        if (illI1I == null) {
                            return;
                        }
                    }
                }
                this.f4659I1I.m2893iILLL1(illI1I);
            } catch (InterruptedException e) {
                this.f4659I1I.Ilil().ILil(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f2153IL = false;
            }
        }
    }
}
