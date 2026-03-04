package okhttp3.internal.http;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.annotation.Nullable;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.opencv.videoio.Videoio;
import p039IL.C0074;
import p039IL.C0143ill;
import p039IL.C0144lIII;
import p039IL.IIi;
import p039IL.L1l;
import p039IL.LL1IL;
import p039IL.iILLl;

/* loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements LL1IL {
    private static final int MAX_FOLLOW_UPS = 20;
    private final C0074 client;

    public RetryAndFollowUpInterceptor(C0074 c0074) {
        this.client = c0074;
    }

    private L1l followUpRequest(IIi iIi, @Nullable C0143ill c0143ill) throws IOException {
        String strM2052IIiI;
        C0144lIII c0144lIIILL1IL;
        if (iIi == null) {
            throw new IllegalStateException();
        }
        int iM2055L11 = iIi.m2055L11();
        String strM2081iILLL1 = iIi.m2056LIl().m2081iILLL1();
        if (iM2055L11 == 307 || iM2055L11 == 308) {
            if (!strM2081iILLL1.equals("GET") && !strM2081iILLL1.equals("HEAD")) {
                return null;
            }
        } else {
            if (iM2055L11 == 401) {
                return this.client.ILil().IL1Iii(c0143ill, iIi);
            }
            if (iM2055L11 == 503) {
                if ((iIi.iIilII1() == null || iIi.iIilII1().m2055L11() != 503) && retryAfter(iIi, Integer.MAX_VALUE) == 0) {
                    return iIi.m2056LIl();
                }
                return null;
            }
            if (iM2055L11 == 407) {
                if ((c0143ill != null ? c0143ill.ILil() : this.client.I11L()).type() == Proxy.Type.HTTP) {
                    return this.client.llliI().IL1Iii(c0143ill, iIi);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iM2055L11 == 408) {
                if (!this.client.m2177LlLLL()) {
                    return null;
                }
                iILLl iilllIL1Iii = iIi.m2056LIl().IL1Iii();
                if (iilllIL1Iii != null && iilllIL1Iii.isOneShot()) {
                    return null;
                }
                if ((iIi.iIilII1() == null || iIi.iIilII1().m2055L11() != 408) && retryAfter(iIi, 0) <= 0) {
                    return iIi.m2056LIl();
                }
                return null;
            }
            switch (iM2055L11) {
                case 300:
                case Videoio.CAP_PROP_PVAPI_FRAMESTARTTRIGGERMODE /* 301 */:
                case Videoio.CAP_PROP_PVAPI_DECIMATIONHORIZONTAL /* 302 */:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.client.m2179lIiI() || (strM2052IIiI = iIi.m2052IIiI("Location")) == null || (c0144lIIILL1IL = iIi.m2056LIl().m2083il().LL1IL(strM2052IIiI)) == null) {
            return null;
        }
        if (!c0144lIIILL1IL.m2116L111().equals(iIi.m2056LIl().m2083il().m2116L111()) && !this.client.m2172ILl()) {
            return null;
        }
        L1l.IL1Iii iL1IiiM2079IiL = iIi.m2056LIl().m2079IiL();
        if (HttpMethod.permitsRequestBody(strM2081iILLL1)) {
            boolean zRedirectsWithBody = HttpMethod.redirectsWithBody(strM2081iILLL1);
            if (HttpMethod.redirectsToGet(strM2081iILLL1)) {
                iL1IiiM2079IiL.Ilil("GET", null);
            } else {
                iL1IiiM2079IiL.Ilil(strM2081iILLL1, zRedirectsWithBody ? iIi.m2056LIl().IL1Iii() : null);
            }
            if (!zRedirectsWithBody) {
                iL1IiiM2079IiL.m2087iILLL1("Transfer-Encoding");
                iL1IiiM2079IiL.m2087iILLL1("Content-Length");
                iL1IiiM2079IiL.m2087iILLL1("Content-Type");
            }
        }
        if (!Util.sameConnection(iIi.m2056LIl().m2083il(), c0144lIIILL1IL)) {
            iL1IiiM2079IiL.m2087iILLL1("Authorization");
        }
        iL1IiiM2079IiL.m2089il(c0144lIIILL1IL);
        return iL1IiiM2079IiL.ILil();
    }

    private boolean isRecoverable(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private boolean recover(IOException iOException, Transmitter transmitter, boolean z, L1l l1l) {
        if (this.client.m2177LlLLL()) {
            return !(z && requestIsOneShot(iOException, l1l)) && isRecoverable(iOException, z) && transmitter.canRetry();
        }
        return false;
    }

    private boolean requestIsOneShot(IOException iOException, L1l l1l) {
        iILLl iilllIL1Iii = l1l.IL1Iii();
        return (iilllIL1Iii != null && iilllIL1Iii.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    private int retryAfter(IIi iIi, int i) {
        String strM2052IIiI = iIi.m2052IIiI("Retry-After");
        if (strM2052IIiI == null) {
            return i;
        }
        if (strM2052IIiI.matches("\\d+")) {
            return Integer.valueOf(strM2052IIiI).intValue();
        }
        return Integer.MAX_VALUE;
    }

    @Override // p039IL.LL1IL
    public IIi intercept(LL1IL.IL1Iii iL1Iii) throws IOException {
        Exchange exchange;
        L1l l1lFollowUpRequest;
        L1l l1lRequest = iL1Iii.request();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) iL1Iii;
        Transmitter transmitter = realInterceptorChain.transmitter();
        IIi iIi = null;
        int i = 0;
        while (true) {
            transmitter.prepareToConnect(l1lRequest);
            if (transmitter.isCanceled()) {
                throw new IOException("Canceled");
            }
            try {
                try {
                    try {
                        IIi iIiProceed = realInterceptorChain.proceed(l1lRequest, transmitter, null);
                        if (iIi != null) {
                            IIi.IL1Iii iL1IiiM2061li11 = iIiProceed.m2061li11();
                            IIi.IL1Iii iL1IiiM2061li112 = iIi.m2061li11();
                            iL1IiiM2061li112.ILil(null);
                            iL1IiiM2061li11.m2063ILl(iL1IiiM2061li112.I1I());
                            iIiProceed = iL1IiiM2061li11.I1I();
                        }
                        iIi = iIiProceed;
                        exchange = Internal.instance.exchange(iIi);
                        l1lFollowUpRequest = followUpRequest(iIi, exchange != null ? exchange.connection().route() : null);
                    } catch (RouteException e) {
                        if (!recover(e.getLastConnectException(), transmitter, false, l1lRequest)) {
                            throw e.getFirstConnectException();
                        }
                    }
                } catch (IOException e2) {
                    if (!recover(e2, transmitter, !(e2 instanceof ConnectionShutdownException), l1lRequest)) {
                        throw e2;
                    }
                }
                if (l1lFollowUpRequest == null) {
                    if (exchange != null && exchange.isDuplex()) {
                        transmitter.timeoutEarlyExit();
                    }
                    return iIi;
                }
                iILLl iilllIL1Iii = l1lFollowUpRequest.IL1Iii();
                if (iilllIL1Iii != null && iilllIL1Iii.isOneShot()) {
                    return iIi;
                }
                Util.closeQuietly(iIi.m2054IiL());
                if (transmitter.hasExchange()) {
                    exchange.detachWithViolence();
                }
                i++;
                if (i > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                l1lRequest = l1lFollowUpRequest;
            } finally {
                transmitter.exchangeDoneDueToException();
            }
        }
    }
}
