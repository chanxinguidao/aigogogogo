package p039IL;

import Ilil.I1I;
import Ilil.IL;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.internal.Util;

/* compiled from: FormBody.java */
/* renamed from: I丨L.丨l丨, reason: invalid class name */
/* loaded from: classes.dex */
public final class l extends iILLl {

    /* renamed from: I1I, reason: collision with root package name */
    public static final L111 f3809I1I = L111.I1I("application/x-www-form-urlencoded");

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final List<String> f3810IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final List<String> f3811ILil;

    /* compiled from: FormBody.java */
    /* renamed from: I丨L.丨l丨$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        @Nullable
        public final Charset f3812I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final List<String> f3813IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final List<String> f3814ILil;

        public IL1Iii() {
            this(null);
        }

        public l I1I() {
            return new l(this.f3813IL1Iii, this.f3814ILil);
        }

        public IL1Iii IL1Iii(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.f3813IL1Iii.add(C0144lIII.I1I(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f3812I1I));
            this.f3814ILil.add(C0144lIII.I1I(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f3812I1I));
            return this;
        }

        public IL1Iii ILil(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.f3813IL1Iii.add(C0144lIII.I1I(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f3812I1I));
            this.f3814ILil.add(C0144lIII.I1I(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f3812I1I));
            return this;
        }

        public IL1Iii(@Nullable Charset charset) {
            this.f3813IL1Iii = new ArrayList();
            this.f3814ILil = new ArrayList();
            this.f3812I1I = charset;
        }
    }

    public l(List<String> list, List<String> list2) {
        this.f3810IL1Iii = Util.immutableList(list);
        this.f3811ILil = Util.immutableList(list2);
    }

    public final long IL1Iii(@Nullable IL il, boolean z) {
        I1I i1i = z ? new I1I() : il.IL1Iii();
        int size = this.f3810IL1Iii.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                i1i.l1Lll(38);
            }
            i1i.Liil1L1l(this.f3810IL1Iii.get(i));
            i1i.l1Lll(61);
            i1i.Liil1L1l(this.f3811ILil.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jM1980I = i1i.m1980I();
        i1i.m2019();
        return jM1980I;
    }

    @Override // p039IL.iILLl
    public long contentLength() {
        return IL1Iii(null, true);
    }

    @Override // p039IL.iILLl
    public L111 contentType() {
        return f3809I1I;
    }

    @Override // p039IL.iILLl
    public void writeTo(IL il) throws IOException {
        IL1Iii(il, false);
    }
}
