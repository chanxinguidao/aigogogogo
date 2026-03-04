package p039IL;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import p039IL.l1IIi1;

/* compiled from: Dispatcher.java */
/* loaded from: classes.dex */
public final class I11li1 {

    /* renamed from: I1I, reason: collision with root package name */
    @Nullable
    public Runnable f3705I1I;

    /* renamed from: I丨L, reason: contains not printable characters */
    @Nullable
    public ExecutorService f1160IL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3706IL1Iii = 64;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3707ILil = 5;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Deque<l1IIi1.IL1Iii> f3708Ilil = new ArrayDeque();

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Deque<l1IIi1.IL1Iii> f1162lLi1LL = new ArrayDeque();

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Deque<l1IIi1> f1161iILLL1 = new ArrayDeque();

    public synchronized ExecutorService I1I() {
        if (this.f1160IL == null) {
            this.f1160IL = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false));
        }
        return this.f1160IL;
    }

    public void IL1Iii(l1IIi1.IL1Iii iL1Iii) {
        l1IIi1.IL1Iii iL1IiiM2045IL;
        synchronized (this) {
            this.f3708Ilil.add(iL1Iii);
            if (!iL1Iii.I1I().f3762Ilil && (iL1IiiM2045IL = m2045IL(iL1Iii.m2108IL())) != null) {
                iL1Iii.Ilil(iL1IiiM2045IL);
            }
        }
        m2046IiL();
    }

    public synchronized void ILil(l1IIi1 l1iii1) {
        this.f1161iILLL1.add(l1iii1);
    }

    public final <T> void Ilil(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f3705I1I;
        }
        if (m2046IiL() || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Nullable
    /* renamed from: I丨L, reason: contains not printable characters */
    public final l1IIi1.IL1Iii m2045IL(String str) {
        for (l1IIi1.IL1Iii iL1Iii : this.f1162lLi1LL) {
            if (iL1Iii.m2108IL().equals(str)) {
                return iL1Iii;
            }
        }
        for (l1IIi1.IL1Iii iL1Iii2 : this.f3708Ilil) {
            if (iL1Iii2.m2108IL().equals(str)) {
                return iL1Iii2;
            }
        }
        return null;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m2046IiL() {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<l1IIi1.IL1Iii> it = this.f3708Ilil.iterator();
            while (it.hasNext()) {
                l1IIi1.IL1Iii next = it.next();
                if (this.f1162lLi1LL.size() >= this.f3706IL1Iii) {
                    break;
                }
                if (next.IL1Iii().get() < this.f3707ILil) {
                    it.remove();
                    next.IL1Iii().incrementAndGet();
                    arrayList.add(next);
                    this.f1162lLi1LL.add(next);
                }
            }
            z = m2047L11I() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((l1IIi1.IL1Iii) arrayList.get(i)).ILil(I1I());
        }
        return z;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized int m2047L11I() {
        return this.f1162lLi1LL.size() + this.f1161iILLL1.size();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2048iILLL1(l1IIi1 l1iii1) {
        Ilil(this.f1161iILLL1, l1iii1);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2049lLi1LL(l1IIi1.IL1Iii iL1Iii) {
        iL1Iii.IL1Iii().decrementAndGet();
        Ilil(this.f1162lLi1LL, iL1Iii);
    }
}
