package p039IL;

import java.io.IOException;

/* compiled from: Interceptor.java */
/* loaded from: classes.dex */
public interface LL1IL {

    /* compiled from: Interceptor.java */
    public interface IL1Iii {
        int connectTimeoutMillis();

        IIi proceed(L1l l1l) throws IOException;

        int readTimeoutMillis();

        L1l request();

        int writeTimeoutMillis();
    }

    IIi intercept(IL1Iii iL1Iii) throws IOException;
}
