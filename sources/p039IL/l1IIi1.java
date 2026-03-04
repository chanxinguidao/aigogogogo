package p039IL;

import Ilil.lL;
import com.google.android.flexbox.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.platform.Platform;

/* compiled from: RealCall.java */
/* renamed from: I丨L.l1IIi1丨, reason: invalid class name */
/* loaded from: classes.dex */
public final class l1IIi1 implements ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public Transmitter f3760I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final C0074 f3761ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final boolean f3762Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final L1l f1205IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f1206lLi1LL;

    /* compiled from: RealCall.java */
    /* renamed from: I丨L.l1IIi1丨$IL1Iii */
    public final class IL1Iii extends NamedRunnable {

        /* renamed from: I1I, reason: collision with root package name */
        public volatile AtomicInteger f3763I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final Ll1 f3764ILil;

        public IL1Iii(Ll1 ll1) {
            super("OkHttp %s", l1IIi1.this.Ilil());
            this.f3763I1I = new AtomicInteger(0);
            this.f3764ILil = ll1;
        }

        public l1IIi1 I1I() {
            return l1IIi1.this;
        }

        public AtomicInteger IL1Iii() {
            return this.f3763I1I;
        }

        public void ILil(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    l1IIi1.this.f3760I1I.noMoreExchanges(interruptedIOException);
                    this.f3764ILil.onFailure(l1IIi1.this, interruptedIOException);
                    l1IIi1.this.f3761ILil.m2184il().m2049lLi1LL(this);
                }
            } catch (Throwable th) {
                l1IIi1.this.f3761ILil.m2184il().m2049lLi1LL(this);
                throw th;
            }
        }

        public void Ilil(IL1Iii iL1Iii) {
            this.f3763I1I = iL1Iii.f3763I1I;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public String m2108IL() {
            return l1IIi1.this.f1205IL.m2083il().m2119lIiI();
        }

        @Override // okhttp3.internal.NamedRunnable
        public void execute() {
            Throwable th;
            boolean z;
            IOException e;
            l1IIi1.this.f3760I1I.timeoutEnter();
            try {
                try {
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
                try {
                    this.f3764ILil.onResponse(l1IIi1.this, l1IIi1.this.I1I());
                } catch (IOException e3) {
                    e = e3;
                    if (z) {
                        Platform.get().log(4, "Callback failure for " + l1IIi1.this.m2107lLi1LL(), e);
                    } else {
                        this.f3764ILil.onFailure(l1IIi1.this, e);
                    }
                    l1IIi1.this.f3761ILil.m2184il().m2049lLi1LL(this);
                } catch (Throwable th3) {
                    th = th3;
                    l1IIi1.this.cancel();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        iOException.addSuppressed(th);
                        this.f3764ILil.onFailure(l1IIi1.this, iOException);
                    }
                    throw th;
                }
                l1IIi1.this.f3761ILil.m2184il().m2049lLi1LL(this);
            } catch (Throwable th4) {
                l1IIi1.this.f3761ILil.m2184il().m2049lLi1LL(this);
                throw th4;
            }
        }
    }

    public l1IIi1(C0074 c0074, L1l l1l, boolean z) {
        this.f3761ILil = c0074;
        this.f1205IL = l1l;
        this.f3762Ilil = z;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static l1IIi1 m2106IL(C0074 c0074, L1l l1l, boolean z) {
        l1IIi1 l1iii1 = new l1IIi1(c0074, l1l, z);
        l1iii1.f3760I1I = new Transmitter(c0074, l1iii1);
        return l1iii1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p039IL.IIi I1I() throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            I丨L.丨丨 r0 = r11.f3761ILil
            java.util.List r0 = r0.LlLI1()
            r1.addAll(r0)
            okhttp3.internal.http.RetryAndFollowUpInterceptor r0 = new okhttp3.internal.http.RetryAndFollowUpInterceptor
            I丨L.丨丨 r2 = r11.f3761ILil
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.http.BridgeInterceptor r0 = new okhttp3.internal.http.BridgeInterceptor
            I丨L.丨丨 r2 = r11.f3761ILil
            I丨L.iIlLiL r2 = r2.m2176L11I()
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.cache.CacheInterceptor r0 = new okhttp3.internal.cache.CacheInterceptor
            I丨L.丨丨 r2 = r11.f3761ILil
            okhttp3.internal.cache.InternalCache r2 = r2.m2182llL1ii()
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.connection.ConnectInterceptor r0 = new okhttp3.internal.connection.ConnectInterceptor
            I丨L.丨丨 r2 = r11.f3761ILil
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r11.f3762Ilil
            if (r0 != 0) goto L4b
            I丨L.丨丨 r0 = r11.f3761ILil
            java.util.List r0 = r0.m2181lIlii()
            r1.addAll(r0)
        L4b:
            okhttp3.internal.http.CallServerInterceptor r0 = new okhttp3.internal.http.CallServerInterceptor
            boolean r2 = r11.f3762Ilil
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.http.RealInterceptorChain r10 = new okhttp3.internal.http.RealInterceptorChain
            okhttp3.internal.connection.Transmitter r2 = r11.f3760I1I
            r3 = 0
            r4 = 0
            I丨L.L丨1l r5 = r11.f1205IL
            I丨L.丨丨 r0 = r11.f3761ILil
            int r7 = r0.Ilil()
            I丨L.丨丨 r0 = r11.f3761ILil
            int r8 = r0.m21871()
            I丨L.丨丨 r0 = r11.f3761ILil
            int r9 = r0.m2174L111()
            r0 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            r1 = 0
            I丨L.L丨1l r2 = r11.f1205IL     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            I丨L.I丨Ii r2 = r10.proceed(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            okhttp3.internal.connection.Transmitter r3 = r11.f3760I1I     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            boolean r3 = r3.isCanceled()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            if (r3 != 0) goto L8a
            okhttp3.internal.connection.Transmitter r0 = r11.f3760I1I
            r0.noMoreExchanges(r1)
            return r2
        L8a:
            okhttp3.internal.Util.closeQuietly(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            throw r2     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
        L95:
            r2 = move-exception
            goto La3
        L97:
            r0 = move-exception
            r2 = 1
            okhttp3.internal.connection.Transmitter r3 = r11.f3760I1I     // Catch: java.lang.Throwable -> La0
            java.io.IOException r0 = r3.noMoreExchanges(r0)     // Catch: java.lang.Throwable -> La0
            throw r0     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            r2 = r0
            r0 = 1
        La3:
            if (r0 != 0) goto Laa
            okhttp3.internal.connection.Transmitter r0 = r11.f3760I1I
            r0.noMoreExchanges(r1)
        Laa:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p039IL.l1IIi1.I1I():I丨L.I丨Ii");
    }

    /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public l1IIi1 clone() {
        return m2106IL(this.f3761ILil, this.f1205IL, this.f3762Ilil);
    }

    public String Ilil() {
        return this.f1205IL.m2083il().m2120lIII();
    }

    @Override // p039IL.ILL
    /* renamed from: I丨iL */
    public void mo2050IiL(Ll1 ll1) {
        synchronized (this) {
            if (this.f1206lLi1LL) {
                throw new IllegalStateException("Already Executed");
            }
            this.f1206lLi1LL = true;
        }
        this.f3760I1I.callStart();
        this.f3761ILil.m2184il().IL1Iii(new IL1Iii(ll1));
    }

    @Override // p039IL.ILL
    public void cancel() throws IOException {
        this.f3760I1I.cancel();
    }

    @Override // p039IL.ILL
    public IIi execute() throws IOException {
        synchronized (this) {
            if (this.f1206lLi1LL) {
                throw new IllegalStateException("Already Executed");
            }
            this.f1206lLi1LL = true;
        }
        this.f3760I1I.timeoutEnter();
        this.f3760I1I.callStart();
        try {
            this.f3761ILil.m2184il().ILil(this);
            return I1I();
        } finally {
            this.f3761ILil.m2184il().m2048iILLL1(this);
        }
    }

    @Override // p039IL.ILL
    public boolean isCanceled() {
        return this.f3760I1I.isCanceled();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m2107lLi1LL() {
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "canceled " : BuildConfig.FLAVOR);
        sb.append(this.f3762Ilil ? "web socket" : "call");
        sb.append(" to ");
        sb.append(Ilil());
        return sb.toString();
    }

    @Override // p039IL.ILL
    public L1l request() {
        return this.f1205IL;
    }

    @Override // p039IL.ILL
    public lL timeout() {
        return this.f3760I1I.timeout();
    }
}
