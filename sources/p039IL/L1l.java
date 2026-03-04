package p039IL;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import p039IL.LlLLL;

/* compiled from: Request.java */
/* renamed from: I丨L.L丨1l, reason: invalid class name */
/* loaded from: classes.dex */
public final class L1l {

    /* renamed from: I1I, reason: collision with root package name */
    public final LlLLL f3741I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final C0144lIII f3742IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f3743ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Map<Class<?>, Object> f3744Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    @Nullable
    public final iILLl f1194IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    @Nullable
    public volatile C0145il f1195lLi1LL;

    public L1l(IL1Iii iL1Iii) {
        this.f3742IL1Iii = iL1Iii.f3746IL1Iii;
        this.f3743ILil = iL1Iii.f3747ILil;
        this.f3741I1I = iL1Iii.f3745I1I.Ilil();
        this.f1194IL = iL1Iii.f1196IL;
        this.f3744Ilil = Util.immutableMap(iL1Iii.f3748Ilil);
    }

    @Nullable
    public String I1I(String str) {
        return this.f3741I1I.I1I(str);
    }

    @Nullable
    public iILLl IL1Iii() {
        return this.f1194IL;
    }

    public C0145il ILil() {
        C0145il c0145il = this.f1195lLi1LL;
        if (c0145il != null) {
            return c0145il;
        }
        C0145il c0145ilILL = C0145il.ILL(this.f3741I1I);
        this.f1195lLi1LL = c0145ilILL;
        return c0145ilILL;
    }

    public LlLLL Ilil() {
        return this.f3741I1I;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public List<String> m2078IL(String str) {
        return this.f3741I1I.m2095il(str);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public IL1Iii m2079IiL() {
        return new IL1Iii(this);
    }

    @Nullable
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public <T> T m2080L11I(Class<? extends T> cls) {
        return cls.cast(this.f3744Ilil.get(cls));
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m2081iILLL1() {
        return this.f3743ILil;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2082lLi1LL() {
        return this.f3742IL1Iii.m2114ILl();
    }

    public String toString() {
        return "Request{method=" + this.f3743ILil + ", url=" + this.f3742IL1Iii + ", tags=" + this.f3744Ilil + '}';
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public C0144lIII m2083il() {
        return this.f3742IL1Iii;
    }

    /* compiled from: Request.java */
    /* renamed from: I丨L.L丨1l$IL1Iii */
    public static class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public LlLLL.IL1Iii f3745I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        @Nullable
        public C0144lIII f3746IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public String f3747ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public Map<Class<?>, Object> f3748Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        @Nullable
        public iILLl f1196IL;

        public IL1Iii() {
            this.f3748Ilil = Collections.emptyMap();
            this.f3747ILil = "GET";
            this.f3745I1I = new LlLLL.IL1Iii();
        }

        public IL1Iii I1I(String str, String str2) {
            this.f3745I1I.m2097iILLL1(str, str2);
            return this;
        }

        public IL1Iii IL1Iii(String str, String str2) {
            this.f3745I1I.IL1Iii(str, str2);
            return this;
        }

        public L1l ILil() {
            if (this.f3746IL1Iii != null) {
                return new L1l(this);
            }
            throw new IllegalStateException("url == null");
        }

        public IL1Iii Ilil(String str, @Nullable iILLl iilll) {
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (iilll != null && !HttpMethod.permitsRequestBody(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (iilll != null || !HttpMethod.requiresRequestBody(str)) {
                this.f3747ILil = str;
                this.f1196IL = iilll;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m2084IL(LlLLL llLLL) {
            this.f3745I1I = llLLL.m2094lLi1LL();
            return this;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public <T> IL1Iii m2085IiL(Class<? super T> cls, @Nullable T t) {
            Objects.requireNonNull(cls, "type == null");
            if (t == null) {
                this.f3748Ilil.remove(cls);
            } else {
                if (this.f3748Ilil.isEmpty()) {
                    this.f3748Ilil = new LinkedHashMap();
                }
                this.f3748Ilil.put(cls, cls.cast(t));
            }
            return this;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL1Iii m2086L11I(String str) {
            Objects.requireNonNull(str, "url == null");
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            m2089il(C0144lIII.m2112Ll1(str));
            return this;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m2087iILLL1(String str) {
            this.f3745I1I.m2098lLi1LL(str);
            return this;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m2088lLi1LL(iILLl iilll) {
            Ilil("POST", iilll);
            return this;
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m2089il(C0144lIII c0144lIII) {
            Objects.requireNonNull(c0144lIII, "url == null");
            this.f3746IL1Iii = c0144lIII;
            return this;
        }

        public IL1Iii(L1l l1l) {
            Map<Class<?>, Object> linkedHashMap;
            this.f3748Ilil = Collections.emptyMap();
            this.f3746IL1Iii = l1l.f3742IL1Iii;
            this.f3747ILil = l1l.f3743ILil;
            this.f1196IL = l1l.f1194IL;
            if (l1l.f3744Ilil.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(l1l.f3744Ilil);
            }
            this.f3748Ilil = linkedHashMap;
            this.f3745I1I = l1l.f3741I1I.m2094lLi1LL();
        }
    }
}
