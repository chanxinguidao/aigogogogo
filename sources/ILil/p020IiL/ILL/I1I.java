package ILil.p020IiL.ILL;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: SelfDestructiveThread.java */
/* loaded from: classes.dex */
public class I1I {

    /* renamed from: I1I, reason: collision with root package name */
    public Handler f3104I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public HandlerThread f3106ILil;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final String f684IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f685iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f686lLi1LL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f3105IL1Iii = new Object();

    /* renamed from: Ilil, reason: collision with root package name */
    public Handler.Callback f3107Ilil = new IL1Iii();

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f683IL = 0;

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: ILil.I丨iL.ILL.I1I$I1I, reason: collision with other inner class name */
    public class RunnableC0041I1I implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Callable f3108I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f3109ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f3110Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ ReentrantLock f687IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ Condition f688lLi1LL;

        public RunnableC0041I1I(I1I i1i, AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f3109ILil = atomicReference;
            this.f3108I1I = callable;
            this.f687IL = reentrantLock;
            this.f3110Ilil = atomicBoolean;
            this.f688lLi1LL = condition;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3109ILil.set(this.f3108I1I.call());
            } catch (Exception unused) {
            }
            this.f687IL.lock();
            try {
                this.f3110Ilil.set(false);
                this.f688lLi1LL.signal();
            } finally {
                this.f687IL.unlock();
            }
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    public class IL1Iii implements Handler.Callback {
        public IL1Iii() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                I1I.this.IL1Iii();
                return true;
            }
            if (i != 1) {
                return true;
            }
            I1I.this.ILil((Runnable) message.obj);
            return true;
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    public class ILil implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Handler f3112I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Callable f3113ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ IL f689IL;

        /* compiled from: SelfDestructiveThread.java */
        public class IL1Iii implements Runnable {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ Object f3115ILil;

            public IL1Iii(Object obj) {
                this.f3115ILil = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                ILil.this.f689IL.IL1Iii(this.f3115ILil);
            }
        }

        public ILil(I1I i1i, Callable callable, Handler handler, IL il) {
            this.f3113ILil = callable;
            this.f3112I1I = handler;
            this.f689IL = il;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            Object objCall;
            try {
                objCall = this.f3113ILil.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f3112I1I.post(new IL1Iii(objCall));
        }
    }

    /* compiled from: SelfDestructiveThread.java */
    /* renamed from: ILil.I丨iL.ILL.I1I$I丨L, reason: invalid class name */
    public interface IL<T> {
        void IL1Iii(T t);
    }

    public I1I(String str, int i, int i2) {
        this.f684IiL = str;
        this.f685iILLL1 = i;
        this.f686lLi1LL = i2;
    }

    public final void I1I(Runnable runnable) {
        synchronized (this.f3105IL1Iii) {
            if (this.f3106ILil == null) {
                HandlerThread handlerThread = new HandlerThread(this.f684IiL, this.f685iILLL1);
                this.f3106ILil = handlerThread;
                handlerThread.start();
                this.f3104I1I = new Handler(this.f3106ILil.getLooper(), this.f3107Ilil);
                this.f683IL++;
            }
            this.f3104I1I.removeMessages(0);
            Handler handler = this.f3104I1I;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    public void IL1Iii() {
        synchronized (this.f3105IL1Iii) {
            if (this.f3104I1I.hasMessages(1)) {
                return;
            }
            this.f3106ILil.quit();
            this.f3106ILil = null;
            this.f3104I1I = null;
        }
    }

    public void ILil(Runnable runnable) {
        runnable.run();
        synchronized (this.f3105IL1Iii) {
            this.f3104I1I.removeMessages(0);
            Handler handler = this.f3104I1I;
            handler.sendMessageDelayed(handler.obtainMessage(0), this.f686lLi1LL);
        }
    }

    public <T> T Ilil(Callable<T> callable, int i) throws InterruptedException {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        I1I(new RunnableC0041I1I(this, atomicReference, callable, reentrantLock, atomicBoolean, conditionNewCondition));
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                return (T) atomicReference.get();
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    return (T) atomicReference.get();
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public <T> void m1201IL(Callable<T> callable, IL<T> il) {
        I1I(new ILil(this, callable, new Handler(), il));
    }
}
