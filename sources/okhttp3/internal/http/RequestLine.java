package okhttp3.internal.http;

import java.net.Proxy;
import p039IL.C0144lIII;
import p039IL.L1l;

/* loaded from: classes.dex */
public final class RequestLine {
    private RequestLine() {
    }

    public static String get(L1l l1l, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(l1l.m2081iILLL1());
        sb.append(' ');
        if (includeAuthorityInRequestLine(l1l, type)) {
            sb.append(l1l.m2083il());
        } else {
            sb.append(requestPath(l1l.m2083il()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean includeAuthorityInRequestLine(L1l l1l, Proxy.Type type) {
        return !l1l.m2082lLi1LL() && type == Proxy.Type.HTTP;
    }

    public static String requestPath(C0144lIII c0144lIII) {
        String strM2115IiL = c0144lIII.m2115IiL();
        String strM2124il = c0144lIII.m2124il();
        if (strM2124il == null) {
            return strM2115IiL;
        }
        return strM2115IiL + '?' + strM2124il;
    }
}
