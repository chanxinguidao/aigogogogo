package p039IL;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.Util;
import p039IL.C0144lIII;

/* compiled from: Address.java */
/* renamed from: I丨L.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class lLi1LL {

    /* renamed from: I1I, reason: collision with root package name */
    public final SocketFactory f3790I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final C0144lIII f3791IL1Iii;

    @Nullable
    public final lIiI ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final I11L f3792ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final List<llI> f3793Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final IiL f1224IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    @Nullable
    public final Proxy f1225IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    @Nullable
    public final SSLSocketFactory f1226L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ProxySelector f1227iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List<lIlii> f1228lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    @Nullable
    public final HostnameVerifier f1229il;

    public lLi1LL(String str, int i, I11L i11l, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable lIiI liii, IiL iiL, @Nullable Proxy proxy, List<llI> list, List<lIlii> list2, ProxySelector proxySelector) {
        C0144lIII.IL1Iii iL1Iii = new C0144lIII.IL1Iii();
        iL1Iii.iIi1(sSLSocketFactory != null ? "https" : "http");
        iL1Iii.m2134iILLL1(str);
        iL1Iii.m2130ILl(i);
        this.f3791IL1Iii = iL1Iii.I1I();
        Objects.requireNonNull(i11l, "dns == null");
        this.f3792ILil = i11l;
        Objects.requireNonNull(socketFactory, "socketFactory == null");
        this.f3790I1I = socketFactory;
        Objects.requireNonNull(iiL, "proxyAuthenticator == null");
        this.f1224IL = iiL;
        Objects.requireNonNull(list, "protocols == null");
        this.f3793Ilil = Util.immutableList(list);
        Objects.requireNonNull(list2, "connectionSpecs == null");
        this.f1228lLi1LL = Util.immutableList(list2);
        Objects.requireNonNull(proxySelector, "proxySelector == null");
        this.f1227iILLL1 = proxySelector;
        this.f1225IiL = proxy;
        this.f1226L11I = sSLSocketFactory;
        this.f1229il = hostnameVerifier;
        this.ILL = liii;
    }

    public I11L I1I() {
        return this.f3792ILil;
    }

    @Nullable
    public lIiI IL1Iii() {
        return this.ILL;
    }

    @Nullable
    public SSLSocketFactory ILL() {
        return this.f1226L11I;
    }

    public List<lIlii> ILil() {
        return this.f1228lLi1LL;
    }

    @Nullable
    public HostnameVerifier Ilil() {
        return this.f1229il;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m2158IL(lLi1LL lli1ll) {
        return this.f3792ILil.equals(lli1ll.f3792ILil) && this.f1224IL.equals(lli1ll.f1224IL) && this.f3793Ilil.equals(lli1ll.f3793Ilil) && this.f1228lLi1LL.equals(lli1ll.f1228lLi1LL) && this.f1227iILLL1.equals(lli1ll.f1227iILLL1) && Objects.equals(this.f1225IiL, lli1ll.f1225IiL) && Objects.equals(this.f1226L11I, lli1ll.f1226L11I) && Objects.equals(this.f1229il, lli1ll.f1229il) && Objects.equals(this.ILL, lli1ll.ILL) && m2160Ll1().m2126l() == lli1ll.m2160Ll1().m2126l();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public IiL m2159IiL() {
        return this.f1224IL;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public C0144lIII m2160Ll1() {
        return this.f3791IL1Iii;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ProxySelector m2161L11I() {
        return this.f1227iILLL1;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof lLi1LL) {
            lLi1LL lli1ll = (lLi1LL) obj;
            if (this.f3791IL1Iii.equals(lli1ll.f3791IL1Iii) && m2158IL(lli1ll)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f3791IL1Iii.hashCode()) * 31) + this.f3792ILil.hashCode()) * 31) + this.f1224IL.hashCode()) * 31) + this.f3793Ilil.hashCode()) * 31) + this.f1228lLi1LL.hashCode()) * 31) + this.f1227iILLL1.hashCode()) * 31) + Objects.hashCode(this.f1225IiL)) * 31) + Objects.hashCode(this.f1226L11I)) * 31) + Objects.hashCode(this.f1229il)) * 31) + Objects.hashCode(this.ILL);
    }

    @Nullable
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Proxy m2162iILLL1() {
        return this.f1225IiL;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public List<llI> m2163lLi1LL() {
        return this.f3793Ilil;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f3791IL1Iii.m2119lIiI());
        sb.append(":");
        sb.append(this.f3791IL1Iii.m2126l());
        if (this.f1225IiL != null) {
            sb.append(", proxy=");
            sb.append(this.f1225IiL);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f1227iILLL1);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public SocketFactory m2164il() {
        return this.f3790I1I;
    }
}
