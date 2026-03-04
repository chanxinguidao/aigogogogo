package Ilil;

import java.io.IOException;

/* compiled from: ForwardingSink.java */
/* renamed from: Ilil.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IiL implements iIlLiL {
    private final iIlLiL delegate;

    public IiL(iIlLiL iillil) {
        if (iillil == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.delegate = iillil;
    }

    @Override // Ilil.iIlLiL, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final iIlLiL delegate() {
        return this.delegate;
    }

    @Override // Ilil.iIlLiL, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // Ilil.iIlLiL
    public lL timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }

    @Override // Ilil.iIlLiL
    public void write(I1I i1i, long j) throws IOException {
        this.delegate.write(i1i, j);
    }
}
