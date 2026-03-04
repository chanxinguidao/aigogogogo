package p039IL;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* compiled from: Dns.java */
/* loaded from: classes.dex */
public interface I11L {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final I11L f3704IL1Iii = new I11L() { // from class: I丨L.I1I
        @Override // p039IL.I11L
        public final List IL1Iii(String str) {
            return lL.IL1Iii(str);
        }
    };

    List<InetAddress> IL1Iii(String str) throws UnknownHostException;
}
