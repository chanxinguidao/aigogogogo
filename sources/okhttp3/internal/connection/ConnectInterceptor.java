package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.internal.http.RealInterceptorChain;
import p039IL.C0074;
import p039IL.IIi;
import p039IL.L1l;
import p039IL.LL1IL;

/* loaded from: classes.dex */
public final class ConnectInterceptor implements LL1IL {
    public final C0074 client;

    public ConnectInterceptor(C0074 c0074) {
        this.client = c0074;
    }

    @Override // p039IL.LL1IL
    public IIi intercept(LL1IL.IL1Iii iL1Iii) throws IOException {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) iL1Iii;
        L1l l1lRequest = realInterceptorChain.request();
        Transmitter transmitter = realInterceptorChain.transmitter();
        return realInterceptorChain.proceed(l1lRequest, transmitter, transmitter.newExchange(iL1Iii, !l1lRequest.m2081iILLL1().equals("GET")));
    }
}
