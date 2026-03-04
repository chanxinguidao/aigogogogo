package p039IL;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.Util;

/* compiled from: ConnectionSpec.java */
/* renamed from: I丨L.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIlii {

    /* renamed from: Ilil, reason: collision with root package name */
    public static final Lil[] f3780Ilil;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final lIlii f1219IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final lIlii f1220iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Lil[] f1221lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    @Nullable
    public final String[] f3781I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f3782IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final boolean f3783ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    @Nullable
    public final String[] f1222IL;

    static {
        Lil lil = Lil.f1191llL1ii;
        Lil lil2 = Lil.f1190lIlii;
        Lil lil3 = Lil.iIi1;
        Lil lil4 = Lil.ILL;
        Lil lil5 = Lil.f1189lIiI;
        Lil lil6 = Lil.f1186Ll1;
        Lil lil7 = Lil.f1183ILl;
        Lil lil8 = Lil.LlLI1;
        Lil lil9 = Lil.Lil;
        Lil[] lilArr = {lil, lil2, lil3, lil4, lil5, lil6, lil7, lil8, lil9};
        f3780Ilil = lilArr;
        Lil[] lilArr2 = {lil, lil2, lil3, lil4, lil5, lil6, lil7, lil8, lil9, Lil.f1187L11I, Lil.f1193il, Lil.f1188iILLL1, Lil.f1185IiL, Lil.f3739Ilil, Lil.f1192lLi1LL, Lil.f1184IL};
        f1221lLi1LL = lilArr2;
        IL1Iii iL1Iii = new IL1Iii(true);
        iL1Iii.I1I(lilArr);
        EnumC0075 enumC0075 = EnumC0075.TLS_1_3;
        EnumC0075 enumC00752 = EnumC0075.TLS_1_2;
        iL1Iii.m2145lLi1LL(enumC0075, enumC00752);
        iL1Iii.m2144IL(true);
        iL1Iii.IL1Iii();
        IL1Iii iL1Iii2 = new IL1Iii(true);
        iL1Iii2.I1I(lilArr2);
        iL1Iii2.m2145lLi1LL(enumC0075, enumC00752);
        iL1Iii2.m2144IL(true);
        f1220iILLL1 = iL1Iii2.IL1Iii();
        IL1Iii iL1Iii3 = new IL1Iii(true);
        iL1Iii3.I1I(lilArr2);
        iL1Iii3.m2145lLi1LL(enumC0075, enumC00752, EnumC0075.TLS_1_1, EnumC0075.TLS_1_0);
        iL1Iii3.m2144IL(true);
        iL1Iii3.IL1Iii();
        f1219IiL = new IL1Iii(false).IL1Iii();
    }

    public lIlii(IL1Iii iL1Iii) {
        this.f3782IL1Iii = iL1Iii.f3785IL1Iii;
        this.f3781I1I = iL1Iii.f3786ILil;
        this.f1222IL = iL1Iii.f3784I1I;
        this.f3783ILil = iL1Iii.f1223IL;
    }

    public boolean I1I(SSLSocket sSLSocket) {
        if (!this.f3782IL1Iii) {
            return false;
        }
        String[] strArr = this.f1222IL;
        if (strArr != null && !Util.nonEmptyIntersection(Util.NATURAL_ORDER, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f3781I1I;
        return strArr2 == null || Util.nonEmptyIntersection(Lil.f3738ILil, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public void IL1Iii(SSLSocket sSLSocket, boolean z) {
        lIlii liliiIlil = Ilil(sSLSocket, z);
        String[] strArr = liliiIlil.f1222IL;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = liliiIlil.f3781I1I;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    @Nullable
    public List<Lil> ILil() {
        String[] strArr = this.f3781I1I;
        if (strArr != null) {
            return Lil.ILil(strArr);
        }
        return null;
    }

    public final lIlii Ilil(SSLSocket sSLSocket, boolean z) {
        String[] strArrIntersect = this.f3781I1I != null ? Util.intersect(Lil.f3738ILil, sSLSocket.getEnabledCipherSuites(), this.f3781I1I) : sSLSocket.getEnabledCipherSuites();
        String[] strArrIntersect2 = this.f1222IL != null ? Util.intersect(Util.NATURAL_ORDER, sSLSocket.getEnabledProtocols(), this.f1222IL) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iIndexOf = Util.indexOf(Lil.f3738ILil, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iIndexOf != -1) {
            strArrIntersect = Util.concat(strArrIntersect, supportedCipherSuites[iIndexOf]);
        }
        IL1Iii iL1Iii = new IL1Iii(this);
        iL1Iii.ILil(strArrIntersect);
        iL1Iii.Ilil(strArrIntersect2);
        return iL1Iii.IL1Iii();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m2141IL() {
        return this.f3782IL1Iii;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof lIlii)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        lIlii lilii = (lIlii) obj;
        boolean z = this.f3782IL1Iii;
        if (z != lilii.f3782IL1Iii) {
            return false;
        }
        return !z || (Arrays.equals(this.f3781I1I, lilii.f3781I1I) && Arrays.equals(this.f1222IL, lilii.f1222IL) && this.f3783ILil == lilii.f3783ILil);
    }

    public int hashCode() {
        if (this.f3782IL1Iii) {
            return ((((527 + Arrays.hashCode(this.f3781I1I)) * 31) + Arrays.hashCode(this.f1222IL)) * 31) + (!this.f3783ILil ? 1 : 0);
        }
        return 17;
    }

    @Nullable
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List<EnumC0075> m2142iILLL1() {
        String[] strArr = this.f1222IL;
        if (strArr != null) {
            return EnumC0075.forJavaNames(strArr);
        }
        return null;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2143lLi1LL() {
        return this.f3783ILil;
    }

    public String toString() {
        if (!this.f3782IL1Iii) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(ILil(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m2142iILLL1(), "[all enabled]") + ", supportsTlsExtensions=" + this.f3783ILil + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* renamed from: I丨L.lI丨lii$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        @Nullable
        public String[] f3784I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3785IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        @Nullable
        public String[] f3786ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f1223IL;

        public IL1Iii(boolean z) {
            this.f3785IL1Iii = z;
        }

        public IL1Iii I1I(Lil... lilArr) {
            if (!this.f3785IL1Iii) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[lilArr.length];
            for (int i = 0; i < lilArr.length; i++) {
                strArr[i] = lilArr[i].f3740IL1Iii;
            }
            ILil(strArr);
            return this;
        }

        public lIlii IL1Iii() {
            return new lIlii(this);
        }

        public IL1Iii ILil(String... strArr) {
            if (!this.f3785IL1Iii) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f3786ILil = (String[]) strArr.clone();
            return this;
        }

        public IL1Iii Ilil(String... strArr) {
            if (!this.f3785IL1Iii) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f3784I1I = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m2144IL(boolean z) {
            if (!this.f3785IL1Iii) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f1223IL = z;
            return this;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m2145lLi1LL(EnumC0075... enumC0075Arr) {
            if (!this.f3785IL1Iii) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[enumC0075Arr.length];
            for (int i = 0; i < enumC0075Arr.length; i++) {
                strArr[i] = enumC0075Arr[i].javaName;
            }
            Ilil(strArr);
            return this;
        }

        public IL1Iii(lIlii lilii) {
            this.f3785IL1Iii = lilii.f3782IL1Iii;
            this.f3786ILil = lilii.f3781I1I;
            this.f3784I1I = lilii.f1222IL;
            this.f1223IL = lilii.f3783ILil;
        }
    }
}
