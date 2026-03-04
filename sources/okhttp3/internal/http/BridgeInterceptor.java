package okhttp3.internal.http;

import Ilil.ILL;
import Ilil.lIiI;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import p039IL.IIi;
import p039IL.L111;
import p039IL.L1l;
import p039IL.LL1IL;
import p039IL.LlLLL;
import p039IL.iILLl;
import p039IL.iIi1;
import p039IL.iIlLiL;

/* loaded from: classes.dex */
public final class BridgeInterceptor implements LL1IL {
    private final iIlLiL cookieJar;

    public BridgeInterceptor(iIlLiL iillil) {
        this.cookieJar = iillil;
    }

    private String cookieHeader(List<iIi1> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            iIi1 iii1 = list.get(i);
            sb.append(iii1.I1I());
            sb.append('=');
            sb.append(iii1.ILL());
        }
        return sb.toString();
    }

    @Override // p039IL.LL1IL
    public IIi intercept(LL1IL.IL1Iii iL1Iii) throws IOException {
        L1l l1lRequest = iL1Iii.request();
        L1l.IL1Iii iL1IiiM2079IiL = l1lRequest.m2079IiL();
        iILLl iilllIL1Iii = l1lRequest.IL1Iii();
        if (iilllIL1Iii != null) {
            L111 l111ContentType = iilllIL1Iii.contentType();
            if (l111ContentType != null) {
                iL1IiiM2079IiL.I1I("Content-Type", l111ContentType.toString());
            }
            long jContentLength = iilllIL1Iii.contentLength();
            if (jContentLength != -1) {
                iL1IiiM2079IiL.I1I("Content-Length", Long.toString(jContentLength));
                iL1IiiM2079IiL.m2087iILLL1("Transfer-Encoding");
            } else {
                iL1IiiM2079IiL.I1I("Transfer-Encoding", "chunked");
                iL1IiiM2079IiL.m2087iILLL1("Content-Length");
            }
        }
        boolean z = false;
        if (l1lRequest.I1I("Host") == null) {
            iL1IiiM2079IiL.I1I("Host", Util.hostHeader(l1lRequest.m2083il(), false));
        }
        if (l1lRequest.I1I("Connection") == null) {
            iL1IiiM2079IiL.I1I("Connection", "Keep-Alive");
        }
        if (l1lRequest.I1I("Accept-Encoding") == null && l1lRequest.I1I("Range") == null) {
            z = true;
            iL1IiiM2079IiL.I1I("Accept-Encoding", "gzip");
        }
        List<iIi1> listILil = this.cookieJar.ILil(l1lRequest.m2083il());
        if (!listILil.isEmpty()) {
            iL1IiiM2079IiL.I1I("Cookie", cookieHeader(listILil));
        }
        if (l1lRequest.I1I("User-Agent") == null) {
            iL1IiiM2079IiL.I1I("User-Agent", Version.userAgent());
        }
        IIi iIiProceed = iL1Iii.proceed(iL1IiiM2079IiL.ILil());
        HttpHeaders.receiveHeaders(this.cookieJar, l1lRequest.m2083il(), iIiProceed.LLL());
        IIi.IL1Iii iL1IiiM2061li11 = iIiProceed.m2061li11();
        iL1IiiM2061li11.m2071llL1ii(l1lRequest);
        if (z && "gzip".equalsIgnoreCase(iIiProceed.m2052IIiI("Content-Encoding")) && HttpHeaders.hasBody(iIiProceed)) {
            ILL ill = new ILL(iIiProceed.m2054IiL().source());
            LlLLL.IL1Iii iL1IiiM2094lLi1LL = iIiProceed.LLL().m2094lLi1LL();
            iL1IiiM2094lLi1LL.m2098lLi1LL("Content-Encoding");
            iL1IiiM2094lLi1LL.m2098lLi1LL("Content-Length");
            iL1IiiM2061li11.m2073il(iL1IiiM2094lLi1LL.Ilil());
            iL1IiiM2061li11.ILil(new RealResponseBody(iIiProceed.m2052IIiI("Content-Type"), -1L, lIiI.m2034IL(ill)));
        }
        return iL1IiiM2061li11.I1I();
    }
}
