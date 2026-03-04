package p039IL;

import Ilil.I11li1;
import Ilil.IL;
import Ilil.iILLL1;
import Ilil.lIiI;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.internal.Util;

/* compiled from: RequestBody.java */
/* renamed from: I丨L.丨iI丨丨LLl, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class iILLl {

    /* compiled from: RequestBody.java */
    /* renamed from: I丨L.丨iI丨丨LLl$I1I */
    public class I1I extends iILLl {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ L111 f3794IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ File f3795ILil;

        public I1I(L111 l111, File file) {
            this.f3794IL1Iii = l111;
            this.f3795ILil = file;
        }

        @Override // p039IL.iILLl
        public long contentLength() {
            return this.f3795ILil.length();
        }

        @Override // p039IL.iILLl
        @Nullable
        public L111 contentType() {
            return this.f3794IL1Iii;
        }

        @Override // p039IL.iILLl
        public void writeTo(IL il) throws IOException {
            I11li1 i11li1M2041il = lIiI.m2041il(this.f3795ILil);
            try {
                il.I11li1(i11li1M2041il);
                if (i11li1M2041il != null) {
                    i11li1M2041il.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (i11li1M2041il != null) {
                        try {
                            i11li1M2041il.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
    }

    /* compiled from: RequestBody.java */
    /* renamed from: I丨L.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii extends iILLl {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ L111 f3796IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ iILLL1 f3797ILil;

        public IL1Iii(L111 l111, iILLL1 iilll1) {
            this.f3796IL1Iii = l111;
            this.f3797ILil = iilll1;
        }

        @Override // p039IL.iILLl
        public long contentLength() throws IOException {
            return this.f3797ILil.size();
        }

        @Override // p039IL.iILLl
        @Nullable
        public L111 contentType() {
            return this.f3796IL1Iii;
        }

        @Override // p039IL.iILLl
        public void writeTo(IL il) throws IOException {
            il.LL1IL(this.f3797ILil);
        }
    }

    /* compiled from: RequestBody.java */
    /* renamed from: I丨L.丨iI丨丨LLl$ILil */
    public class ILil extends iILLl {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ byte[] f3798I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ L111 f3799IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f3800ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f1230IL;

        public ILil(L111 l111, int i, byte[] bArr, int i2) {
            this.f3799IL1Iii = l111;
            this.f3800ILil = i;
            this.f3798I1I = bArr;
            this.f1230IL = i2;
        }

        @Override // p039IL.iILLl
        public long contentLength() {
            return this.f3800ILil;
        }

        @Override // p039IL.iILLl
        @Nullable
        public L111 contentType() {
            return this.f3799IL1Iii;
        }

        @Override // p039IL.iILLl
        public void writeTo(IL il) throws IOException {
            il.iIi1(this.f3798I1I, this.f1230IL, this.f3800ILil);
        }
    }

    public static iILLl create(@Nullable L111 l111, String str) {
        Charset charsetIL1Iii = StandardCharsets.UTF_8;
        if (l111 != null && (charsetIL1Iii = l111.IL1Iii()) == null) {
            charsetIL1Iii = StandardCharsets.UTF_8;
            l111 = L111.m2074IL(l111 + "; charset=utf-8");
        }
        return create(l111, str.getBytes(charsetIL1Iii));
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract L111 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(IL il) throws IOException;

    public static iILLl create(@Nullable L111 l111, iILLL1 iilll1) {
        return new IL1Iii(l111, iilll1);
    }

    public static iILLl create(@Nullable L111 l111, byte[] bArr) {
        return create(l111, bArr, 0, bArr.length);
    }

    public static iILLl create(@Nullable L111 l111, byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr, "content == null");
        Util.checkOffsetAndCount(bArr.length, i, i2);
        return new ILil(l111, i2, bArr, i);
    }

    public static iILLl create(@Nullable L111 l111, File file) {
        Objects.requireNonNull(file, "file == null");
        return new I1I(l111, file);
    }
}
