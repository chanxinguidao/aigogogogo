package p039IL;

import Ilil.I1I;
import Ilil.IL;
import Ilil.iILLL1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import okhttp3.internal.Util;

/* compiled from: MultipartBody.java */
/* renamed from: I丨L.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0146LLlI1 extends iILLl {

    /* renamed from: Ilil, reason: collision with root package name */
    public static final L111 f3822Ilil = L111.I1I("multipart/mixed");

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final byte[] f1277IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final byte[] f1278L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final byte[] f1279iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final L111 f1280lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    public final List<ILil> f3823I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f3824IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final L111 f3825ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public long f1281IL = -1;

    /* compiled from: MultipartBody.java */
    /* renamed from: I丨L.丨丨LLlI1$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final List<ILil> f3826I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final iILLL1 f3827IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public L111 f3828ILil;

        public IL1Iii() {
            this(UUID.randomUUID().toString());
        }

        public C0146LLlI1 I1I() {
            if (this.f3826I1I.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C0146LLlI1(this.f3827IL1Iii, this.f3828ILil, this.f3826I1I);
        }

        public IL1Iii IL1Iii(@Nullable LlLLL llLLL, iILLl iilll) {
            ILil(ILil.IL1Iii(llLLL, iilll));
            return this;
        }

        public IL1Iii ILil(ILil iLil) {
            Objects.requireNonNull(iLil, "part == null");
            this.f3826I1I.add(iLil);
            return this;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m2190IL(L111 l111) {
            Objects.requireNonNull(l111, "type == null");
            if (l111.Ilil().equals("multipart")) {
                this.f3828ILil = l111;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + l111);
        }

        public IL1Iii(String str) {
            this.f3828ILil = C0146LLlI1.f3822Ilil;
            this.f3826I1I = new ArrayList();
            this.f3827IL1Iii = iILLL1.encodeUtf8(str);
        }
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: I丨L.丨丨LLlI1$ILil */
    public static final class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        @Nullable
        public final LlLLL f3829IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final iILLl f3830ILil;

        public ILil(@Nullable LlLLL llLLL, iILLl iilll) {
            this.f3829IL1Iii = llLLL;
            this.f3830ILil = iilll;
        }

        public static ILil IL1Iii(@Nullable LlLLL llLLL, iILLl iilll) {
            Objects.requireNonNull(iilll, "body == null");
            if (llLLL != null && llLLL.I1I("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (llLLL == null || llLLL.I1I("Content-Length") == null) {
                return new ILil(llLLL, iilll);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    static {
        L111.I1I("multipart/alternative");
        L111.I1I("multipart/digest");
        L111.I1I("multipart/parallel");
        f1280lLi1LL = L111.I1I("multipart/form-data");
        f1279iILLL1 = new byte[]{58, 32};
        f1277IiL = new byte[]{13, 10};
        f1278L11I = new byte[]{45, 45};
    }

    public C0146LLlI1(iILLL1 iilll1, L111 l111, List<ILil> list) {
        this.f3824IL1Iii = iilll1;
        this.f3825ILil = L111.I1I(l111 + "; boundary=" + iilll1.utf8());
        this.f3823I1I = Util.immutableList(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IL1Iii(@Nullable IL il, boolean z) throws IOException {
        I1I i1i;
        if (z) {
            il = new I1I();
            i1i = il;
        } else {
            i1i = 0;
        }
        int size = this.f3823I1I.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            ILil iLil = this.f3823I1I.get(i);
            LlLLL llLLL = iLil.f3829IL1Iii;
            iILLl iilll = iLil.f3830ILil;
            il.mo2004lIII(f1278L11I);
            il.LL1IL(this.f3824IL1Iii);
            il.mo2004lIII(f1277IiL);
            if (llLLL != null) {
                int iM2092IiL = llLLL.m2092IiL();
                for (int i2 = 0; i2 < iM2092IiL; i2++) {
                    il.LlLI1(llLLL.Ilil(i2)).mo2004lIII(f1279iILLL1).LlLI1(llLLL.m2093L11I(i2)).mo2004lIII(f1277IiL);
                }
            }
            L111 l111ContentType = iilll.contentType();
            if (l111ContentType != null) {
                il.LlLI1("Content-Type: ").LlLI1(l111ContentType.toString()).mo2004lIII(f1277IiL);
            }
            long jContentLength = iilll.contentLength();
            if (jContentLength != -1) {
                il.LlLI1("Content-Length: ").mo2001l1IIi1(jContentLength).mo2004lIII(f1277IiL);
            } else if (z) {
                i1i.m2019();
                return -1L;
            }
            byte[] bArr = f1277IiL;
            il.mo2004lIII(bArr);
            if (z) {
                j += jContentLength;
            } else {
                iilll.writeTo(il);
            }
            il.mo2004lIII(bArr);
        }
        byte[] bArr2 = f1278L11I;
        il.mo2004lIII(bArr2);
        il.LL1IL(this.f3824IL1Iii);
        il.mo2004lIII(bArr2);
        il.mo2004lIII(f1277IiL);
        if (!z) {
            return j;
        }
        long jM1980I = j + i1i.m1980I();
        i1i.m2019();
        return jM1980I;
    }

    @Override // p039IL.iILLl
    public long contentLength() throws IOException {
        long j = this.f1281IL;
        if (j != -1) {
            return j;
        }
        long jIL1Iii = IL1Iii(null, true);
        this.f1281IL = jIL1Iii;
        return jIL1Iii;
    }

    @Override // p039IL.iILLl
    public L111 contentType() {
        return this.f3825ILil;
    }

    @Override // p039IL.iILLl
    public void writeTo(IL il) throws IOException {
        IL1Iii(il, false);
    }
}
