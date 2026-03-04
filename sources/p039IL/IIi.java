package p039IL;

import java.io.Closeable;
import javax.annotation.Nullable;
import okhttp3.internal.connection.Exchange;
import p039IL.LlLLL;

/* compiled from: Response.java */
/* renamed from: I丨L.I丨Ii, reason: invalid class name */
/* loaded from: classes.dex */
public final class IIi implements Closeable {

    /* renamed from: I1I, reason: collision with root package name */
    public final llI f3719I1I;

    @Nullable
    public final IIi ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final L1l f3720ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    @Nullable
    public final Exchange f1163ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final String f3721Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f1164IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    @Nullable
    public final LIll f1165IiL;

    @Nullable
    public volatile C0145il Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final long f1166Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    @Nullable
    public final IIi f1167L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final LlLLL f1168iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final long f1169lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    @Nullable
    public final C1 f1170lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    @Nullable
    public final IIi f1171il;

    public IIi(IL1Iii iL1Iii) {
        this.f3720ILil = iL1Iii.f3723IL1Iii;
        this.f3719I1I = iL1Iii.f3724ILil;
        this.f1164IL = iL1Iii.f3722I1I;
        this.f3721Ilil = iL1Iii.f1172IL;
        this.f1170lLi1LL = iL1Iii.f3725Ilil;
        this.f1168iILLL1 = iL1Iii.f1178lLi1LL.Ilil();
        this.f1165IiL = iL1Iii.f1176iILLL1;
        this.f1167L11I = iL1Iii.f1173IiL;
        this.f1171il = iL1Iii.f1175L11I;
        this.ILL = iL1Iii.f1179il;
        this.f1166Ll1 = iL1Iii.ILL;
        this.f1169lIiI = iL1Iii.f1174Ll1;
        this.f1163ILl = iL1Iii.f1177lIiI;
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public String m2051I1L11L() {
        return this.f3721Ilil;
    }

    @Nullable
    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public String m2052IIiI(String str) {
        return m2060lliiI1(str, null);
    }

    @Nullable
    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public IIi m2053ILLIi() {
        return this.f1167L11I;
    }

    @Nullable
    /* renamed from: I丨iL, reason: contains not printable characters */
    public LIll m2054IiL() {
        return this.f1165IiL;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public int m2055L11() {
        return this.f1164IL;
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public L1l m2056LIl() {
        return this.f3720ILil;
    }

    public LlLLL LLL() {
        return this.f1168iILLL1;
    }

    @Nullable
    /* renamed from: LlIl丨, reason: contains not printable characters */
    public C1 m2057LlIl() {
        return this.f1170lLi1LL;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        LIll lIll = this.f1165IiL;
        if (lIll == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        lIll.close();
    }

    public llI i1() {
        return this.f3719I1I;
    }

    public long iI() {
        return this.f1166Ll1;
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean m2058iI1iI() {
        int i = this.f1164IL;
        return i >= 200 && i < 300;
    }

    @Nullable
    public IIi iIilII1() {
        return this.ILL;
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public long m2059ili11() {
        return this.f1169lIiI;
    }

    @Nullable
    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public String m2060lliiI1(String str, @Nullable String str2) {
        String strI1I = this.f1168iILLL1.I1I(str);
        return strI1I != null ? strI1I : str2;
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public IL1Iii m2061li11() {
        return new IL1Iii(this);
    }

    public String toString() {
        return "Response{protocol=" + this.f3719I1I + ", code=" + this.f1164IL + ", message=" + this.f3721Ilil + ", url=" + this.f3720ILil.m2083il() + '}';
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public C0145il m2062() {
        C0145il c0145il = this.Lil;
        if (c0145il != null) {
            return c0145il;
        }
        C0145il c0145ilILL = C0145il.ILL(this.f1168iILLL1);
        this.Lil = c0145ilILL;
        return c0145ilILL;
    }

    /* compiled from: Response.java */
    /* renamed from: I丨L.I丨Ii$IL1Iii */
    public static class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3722I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        @Nullable
        public L1l f3723IL1Iii;
        public long ILL;

        /* renamed from: ILil, reason: collision with root package name */
        @Nullable
        public llI f3724ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        @Nullable
        public C1 f3725Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public String f1172IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        @Nullable
        public IIi f1173IiL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public long f1174Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        @Nullable
        public IIi f1175L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        @Nullable
        public LIll f1176iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        @Nullable
        public Exchange f1177lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public LlLLL.IL1Iii f1178lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        @Nullable
        public IIi f1179il;

        public IL1Iii() {
            this.f3722I1I = -1;
            this.f1178lLi1LL = new LlLLL.IL1Iii();
        }

        public IIi I1I() {
            if (this.f3723IL1Iii == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f3724ILil == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f3722I1I >= 0) {
                if (this.f1172IL != null) {
                    return new IIi(this);
                }
                throw new IllegalStateException("message == null");
            }
            throw new IllegalStateException("code < 0: " + this.f3722I1I);
        }

        public IL1Iii IL1Iii(String str, String str2) {
            this.f1178lLi1LL.IL1Iii(str, str2);
            return this;
        }

        public void ILL(Exchange exchange) {
            this.f1177lIiI = exchange;
        }

        public IL1Iii ILil(@Nullable LIll lIll) {
            this.f1176iILLL1 = lIll;
            return this;
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public IL1Iii m2063ILl(@Nullable IIi iIi) {
            if (iIi != null) {
                Ilil(iIi);
            }
            this.f1179il = iIi;
            return this;
        }

        public final void Ilil(IIi iIi) {
            if (iIi.f1165IiL != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m2064IL(@Nullable IIi iIi) {
            if (iIi != null) {
                m2072lLi1LL("cacheResponse", iIi);
            }
            this.f1175L11I = iIi;
            return this;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public IL1Iii m2065IiL(@Nullable C1 c1) {
            this.f3725Ilil = c1;
            return this;
        }

        public IL1Iii Lil(llI lli) {
            this.f3724ILil = lli;
            return this;
        }

        public IL1Iii LlLI1(long j) {
            this.f1174Ll1 = j;
            return this;
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m2066Ll1(String str) {
            this.f1172IL = str;
            return this;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL1Iii m2067L11I(String str, String str2) {
            this.f1178lLi1LL.m2097iILLL1(str, str2);
            return this;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m2068iILLL1(int i) {
            this.f3722I1I = i;
            return this;
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public IL1Iii m2069lIiI(@Nullable IIi iIi) {
            if (iIi != null) {
                m2072lLi1LL("networkResponse", iIi);
            }
            this.f1173IiL = iIi;
            return this;
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public IL1Iii m2070lIlii(long j) {
            this.ILL = j;
            return this;
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public IL1Iii m2071llL1ii(L1l l1l) {
            this.f3723IL1Iii = l1l;
            return this;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m2072lLi1LL(String str, IIi iIi) {
            if (iIi.f1165IiL != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (iIi.f1167L11I != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (iIi.f1171il != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (iIi.ILL == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m2073il(LlLLL llLLL) {
            this.f1178lLi1LL = llLLL.m2094lLi1LL();
            return this;
        }

        public IL1Iii(IIi iIi) {
            this.f3722I1I = -1;
            this.f3723IL1Iii = iIi.f3720ILil;
            this.f3724ILil = iIi.f3719I1I;
            this.f3722I1I = iIi.f1164IL;
            this.f1172IL = iIi.f3721Ilil;
            this.f3725Ilil = iIi.f1170lLi1LL;
            this.f1178lLi1LL = iIi.f1168iILLL1.m2094lLi1LL();
            this.f1176iILLL1 = iIi.f1165IiL;
            this.f1173IiL = iIi.f1167L11I;
            this.f1175L11I = iIi.f1171il;
            this.f1179il = iIi.ILL;
            this.ILL = iIi.f1166Ll1;
            this.f1174Ll1 = iIi.f1169lIiI;
            this.f1177lIiI = iIi.f1163ILl;
        }
    }
}
