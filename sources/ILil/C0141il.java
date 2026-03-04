package Ilil;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* renamed from: Ilil.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0141il extends lL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public lL f3703IL1Iii;

    public C0141il(lL lLVar) {
        if (lLVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f3703IL1Iii = lLVar;
    }

    public final lL IL1Iii() {
        return this.f3703IL1Iii;
    }

    public final C0141il ILil(lL lLVar) {
        if (lLVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f3703IL1Iii = lLVar;
        return this;
    }

    @Override // Ilil.lL
    public lL clearDeadline() {
        return this.f3703IL1Iii.clearDeadline();
    }

    @Override // Ilil.lL
    public lL clearTimeout() {
        return this.f3703IL1Iii.clearTimeout();
    }

    @Override // Ilil.lL
    public long deadlineNanoTime() {
        return this.f3703IL1Iii.deadlineNanoTime();
    }

    @Override // Ilil.lL
    public boolean hasDeadline() {
        return this.f3703IL1Iii.hasDeadline();
    }

    @Override // Ilil.lL
    public void throwIfReached() throws IOException {
        this.f3703IL1Iii.throwIfReached();
    }

    @Override // Ilil.lL
    public lL timeout(long j, TimeUnit timeUnit) {
        return this.f3703IL1Iii.timeout(j, timeUnit);
    }

    @Override // Ilil.lL
    public long timeoutNanos() {
        return this.f3703IL1Iii.timeoutNanos();
    }

    @Override // Ilil.lL
    public lL deadlineNanoTime(long j) {
        return this.f3703IL1Iii.deadlineNanoTime(j);
    }
}
