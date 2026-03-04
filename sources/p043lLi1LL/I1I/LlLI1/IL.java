package p043lLi1LL.I1I.LlLI1;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NamedThreadFactory.java */
/* renamed from: l丨Li1LL.I1I.LlLI1.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL implements ThreadFactory {

    /* renamed from: I1I, reason: collision with root package name */
    public final String f4563I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final ThreadFactory f4564IL1Iii = Executors.defaultThreadFactory();

    /* renamed from: ILil, reason: collision with root package name */
    public final AtomicInteger f4565ILil = new AtomicInteger(1);

    public IL(String str) {
        this.f4563I1I = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f4564IL1Iii.newThread(runnable);
        threadNewThread.setName(this.f4563I1I + "-" + this.f4565ILil);
        return threadNewThread;
    }
}
