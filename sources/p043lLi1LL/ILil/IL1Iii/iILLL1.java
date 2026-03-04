package p043lLi1LL.ILil.IL1Iii;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* compiled from: HandlerPoster.java */
/* renamed from: l丨Li1LL.ILil.IL1Iii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends Handler implements lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f4677I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Ll1 f4678ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4679Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final I1I f2164IL;

    public iILLL1(I1I i1i, Looper looper, int i) {
        super(looper);
        this.f2164IL = i1i;
        this.f4677I1I = i;
        this.f4678ILil = new Ll1();
    }

    @Override // p043lLi1LL.ILil.IL1Iii.lIiI
    public void IL1Iii(lIlii lilii, Object obj) {
        ILL illIL1Iii = ILL.IL1Iii(lilii, obj);
        synchronized (this) {
            this.f4678ILil.IL1Iii(illIL1Iii);
            if (!this.f4679Ilil) {
                this.f4679Ilil = true;
                if (!sendMessage(obtainMessage())) {
                    throw new lLi1LL("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                ILL illILil = this.f4678ILil.ILil();
                if (illILil == null) {
                    synchronized (this) {
                        illILil = this.f4678ILil.ILil();
                        if (illILil == null) {
                            this.f4679Ilil = false;
                            return;
                        }
                    }
                }
                this.f2164IL.m2893iILLL1(illILil);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f4677I1I);
            if (!sendMessage(obtainMessage())) {
                throw new lLi1LL("Could not send handler message");
            }
            this.f4679Ilil = true;
        } finally {
            this.f4679Ilil = false;
        }
    }
}
