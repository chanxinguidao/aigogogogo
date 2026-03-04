package p039IL;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.Util;

/* compiled from: Handshake.java */
/* renamed from: I丨L.丨丨丨1丨, reason: invalid class name */
/* loaded from: classes.dex */
public final class C1 {

    /* renamed from: I1I, reason: collision with root package name */
    public final List<Certificate> f3831I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final EnumC0075 f3832IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Lil f3833ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final List<Certificate> f1282IL;

    public C1(EnumC0075 enumC0075, Lil lil, List<Certificate> list, List<Certificate> list2) {
        this.f3832IL1Iii = enumC0075;
        this.f3833ILil = lil;
        this.f3831I1I = list;
        this.f1282IL = list2;
    }

    public static C1 ILil(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        Lil lilIL1Iii = Lil.IL1Iii(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC0075 enumC0075ForJavaName = EnumC0075.forJavaName(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listImmutableList = peerCertificates != null ? Util.immutableList(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new C1(enumC0075ForJavaName, lilIL1Iii, listImmutableList, localCertificates != null ? Util.immutableList(localCertificates) : Collections.emptyList());
    }

    public final List<String> I1I(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }

    public Lil IL1Iii() {
        return this.f3833ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public List<Certificate> m2191IL() {
        return this.f3831I1I;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C1)) {
            return false;
        }
        C1 c1 = (C1) obj;
        return this.f3832IL1Iii.equals(c1.f3832IL1Iii) && this.f3833ILil.equals(c1.f3833ILil) && this.f3831I1I.equals(c1.f3831I1I) && this.f1282IL.equals(c1.f1282IL);
    }

    public int hashCode() {
        return ((((((527 + this.f3832IL1Iii.hashCode()) * 31) + this.f3833ILil.hashCode()) * 31) + this.f3831I1I.hashCode()) * 31) + this.f1282IL.hashCode();
    }

    public String toString() {
        return "Handshake{tlsVersion=" + this.f3832IL1Iii + " cipherSuite=" + this.f3833ILil + " peerCertificates=" + I1I(this.f3831I1I) + " localCertificates=" + I1I(this.f1282IL) + '}';
    }
}
