package p039IL;

import Ilil.I1I;
import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.StatementImpl;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.internal.Util;

/* compiled from: HttpUrl.java */
/* renamed from: I丨L.lI丨II, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144lIII {

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final char[] f1209il = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: I1I, reason: collision with root package name */
    public final String f3772I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f3773IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f3774ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f3775Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final String f1210IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    @Nullable
    public final String f1211IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f1212L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    @Nullable
    public final List<String> f1213iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List<String> f1214lLi1LL;

    /* compiled from: HttpUrl.java */
    /* renamed from: I丨L.lI丨II$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        @Nullable
        public String f3777IL1Iii;

        /* renamed from: I丨L, reason: contains not printable characters */
        @Nullable
        public String f1215IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        @Nullable
        public String f1216IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        @Nullable
        public List<String> f1217iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final List<String> f1218lLi1LL;

        /* renamed from: ILil, reason: collision with root package name */
        public String f3778ILil = BuildConfig.FLAVOR;

        /* renamed from: I1I, reason: collision with root package name */
        public String f3776I1I = BuildConfig.FLAVOR;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3779Ilil = -1;

        public IL1Iii() {
            ArrayList arrayList = new ArrayList();
            this.f1218lLi1LL = arrayList;
            arrayList.add(BuildConfig.FLAVOR);
        }

        public static int I11li1(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public static int ILL(String str, int i, int i2) throws NumberFormatException {
            int i3;
            try {
                i3 = Integer.parseInt(C0144lIII.IL1Iii(str, i, i2, BuildConfig.FLAVOR, false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        @Nullable
        /* renamed from: I丨L, reason: contains not printable characters */
        public static String m2129IL(String str, int i, int i2) {
            return Util.canonicalizeHost(C0144lIII.iIlLiL(str, i, i2, false));
        }

        public static int Lil(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        public static int iIlLiL(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public C0144lIII I1I() {
            if (this.f3777IL1Iii == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f1215IL != null) {
                return new C0144lIII(this);
            }
            throw new IllegalStateException("host == null");
        }

        public IL1Iii IL1Iii(String str, @Nullable String str2) {
            Objects.requireNonNull(str, "encodedName == null");
            if (this.f1217iILLL1 == null) {
                this.f1217iILLL1 = new ArrayList();
            }
            this.f1217iILLL1.add(C0144lIII.ILil(str, " \"'<>#&=", true, false, true, true));
            this.f1217iILLL1.add(str2 != null ? C0144lIII.ILil(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public IL1Iii ILil(String str, @Nullable String str2) {
            Objects.requireNonNull(str, "name == null");
            if (this.f1217iILLL1 == null) {
                this.f1217iILLL1 = new ArrayList();
            }
            this.f1217iILLL1.add(C0144lIII.ILil(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.f1217iILLL1.add(str2 != null ? C0144lIII.ILil(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public IL1Iii m2130ILl(int i) {
            if (i > 0 && i <= 65535) {
                this.f3779Ilil = i;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i);
        }

        public int Ilil() {
            int i = this.f3779Ilil;
            return i != -1 ? i : C0144lIII.Ilil(this.f3777IL1Iii);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final boolean m2131IiL(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public final void LlLI1(String str, int i, int i2, boolean z, boolean z2) {
            String strIL1Iii = C0144lIII.IL1Iii(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (m2131IiL(strIL1Iii)) {
                return;
            }
            if (m2133L11I(strIL1Iii)) {
                m2135lIiI();
                return;
            }
            if (this.f1218lLi1LL.get(r11.size() - 1).isEmpty()) {
                this.f1218lLi1LL.set(r11.size() - 1, strIL1Iii);
            } else {
                this.f1218lLi1LL.add(strIL1Iii);
            }
            if (z) {
                this.f1218lLi1LL.add(BuildConfig.FLAVOR);
            }
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m2132Ll1(String str) {
            Objects.requireNonNull(str, "password == null");
            this.f3776I1I = C0144lIII.ILil(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean m2133L11I(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public IL1Iii iIi1(String str) {
            Objects.requireNonNull(str, "scheme == null");
            if (str.equalsIgnoreCase("http")) {
                this.f3777IL1Iii = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.f3777IL1Iii = "https";
            }
            return this;
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m2134iILLL1(String str) {
            Objects.requireNonNull(str, "host == null");
            String strM2129IL = m2129IL(str, 0, str.length());
            if (strM2129IL != null) {
                this.f1215IL = strM2129IL;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public final void m2135lIiI() {
            if (!this.f1218lLi1LL.remove(r0.size() - 1).isEmpty() || this.f1218lLi1LL.isEmpty()) {
                this.f1218lLi1LL.add(BuildConfig.FLAVOR);
            } else {
                this.f1218lLi1LL.set(r0.size() - 1, BuildConfig.FLAVOR);
            }
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public final void m2136lIlii(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f1218lLi1LL.clear();
                this.f1218lLi1LL.add(BuildConfig.FLAVOR);
                i++;
            } else {
                List<String> list = this.f1218lLi1LL;
                list.set(list.size() - 1, BuildConfig.FLAVOR);
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = Util.delimiterOffset(str, i3, i2, "/\\");
                boolean z = i < i2;
                LlLI1(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public IL1Iii m2137llL1ii() {
            int size = this.f1218lLi1LL.size();
            for (int i = 0; i < size; i++) {
                this.f1218lLi1LL.set(i, C0144lIII.ILil(this.f1218lLi1LL.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.f1217iILLL1;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.f1217iILLL1.get(i2);
                    if (str != null) {
                        this.f1217iILLL1.set(i2, C0144lIII.ILil(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f1216IiL;
            if (str2 != null) {
                this.f1216IiL = C0144lIII.ILil(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m2138lLi1LL(@Nullable String str) {
            this.f1217iILLL1 = str != null ? C0144lIII.m2113LlLLL(C0144lIII.ILil(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f3777IL1Iii;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f3778ILil.isEmpty() || !this.f3776I1I.isEmpty()) {
                sb.append(this.f3778ILil);
                if (!this.f3776I1I.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f3776I1I);
                }
                sb.append('@');
            }
            String str2 = this.f1215IL;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f1215IL);
                    sb.append(']');
                } else {
                    sb.append(this.f1215IL);
                }
            }
            if (this.f3779Ilil != -1 || this.f3777IL1Iii != null) {
                int iIlil = Ilil();
                String str3 = this.f3777IL1Iii;
                if (str3 == null || iIlil != C0144lIII.Ilil(str3)) {
                    sb.append(':');
                    sb.append(iIlil);
                }
            }
            C0144lIII.iIi1(sb, this.f1218lLi1LL);
            if (this.f1217iILLL1 != null) {
                sb.append('?');
                C0144lIII.Lil(sb, this.f1217iILLL1);
            }
            if (this.f1216IiL != null) {
                sb.append('#');
                sb.append(this.f1216IiL);
            }
            return sb.toString();
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m2139il(@Nullable C0144lIII c0144lIII, String str) throws NumberFormatException {
            int iDelimiterOffset;
            int i;
            int iSkipLeadingAsciiWhitespace = Util.skipLeadingAsciiWhitespace(str, 0, str.length());
            int iSkipTrailingAsciiWhitespace = Util.skipTrailingAsciiWhitespace(str, iSkipLeadingAsciiWhitespace, str.length());
            int iIIlLiL = iIlLiL(str, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace);
            if (iIIlLiL != -1) {
                if (str.regionMatches(true, iSkipLeadingAsciiWhitespace, "https:", 0, 6)) {
                    this.f3777IL1Iii = "https";
                    iSkipLeadingAsciiWhitespace += 6;
                } else {
                    if (!str.regionMatches(true, iSkipLeadingAsciiWhitespace, "http:", 0, 5)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, iIIlLiL) + "'");
                    }
                    this.f3777IL1Iii = "http";
                    iSkipLeadingAsciiWhitespace += 5;
                }
            } else {
                if (c0144lIII == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f3777IL1Iii = c0144lIII.f3773IL1Iii;
            }
            int iI11li1 = I11li1(str, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace);
            char c = '?';
            char c2 = '#';
            if (iI11li1 >= 2 || c0144lIII == null || !c0144lIII.f3773IL1Iii.equals(this.f3777IL1Iii)) {
                int i2 = iSkipLeadingAsciiWhitespace + iI11li1;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iDelimiterOffset = Util.delimiterOffset(str, i2, iSkipTrailingAsciiWhitespace, "@/\\?#");
                    char cCharAt = iDelimiterOffset != iSkipTrailingAsciiWhitespace ? str.charAt(iDelimiterOffset) : (char) 65535;
                    if (cCharAt == 65535 || cCharAt == c2 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z) {
                            i = iDelimiterOffset;
                            this.f3776I1I += "%40" + C0144lIII.IL1Iii(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        } else {
                            int iDelimiterOffset2 = Util.delimiterOffset(str, i2, iDelimiterOffset, ':');
                            i = iDelimiterOffset;
                            String strIL1Iii = C0144lIII.IL1Iii(str, i2, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strIL1Iii = this.f3778ILil + "%40" + strIL1Iii;
                            }
                            this.f3778ILil = strIL1Iii;
                            if (iDelimiterOffset2 != i) {
                                this.f3776I1I = C0144lIII.IL1Iii(str, iDelimiterOffset2 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        }
                        i2 = i + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int iLil = Lil(str, i2, iDelimiterOffset);
                int i3 = iLil + 1;
                if (i3 < iDelimiterOffset) {
                    this.f1215IL = m2129IL(str, i2, iLil);
                    int iILL = ILL(str, i3, iDelimiterOffset);
                    this.f3779Ilil = iILL;
                    if (iILL == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, iDelimiterOffset) + '\"');
                    }
                } else {
                    this.f1215IL = m2129IL(str, i2, iLil);
                    this.f3779Ilil = C0144lIII.Ilil(this.f3777IL1Iii);
                }
                if (this.f1215IL == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, iLil) + '\"');
                }
                iSkipLeadingAsciiWhitespace = iDelimiterOffset;
            } else {
                this.f3778ILil = c0144lIII.ILL();
                this.f3776I1I = c0144lIII.m2118iILLL1();
                this.f1215IL = c0144lIII.f1210IL;
                this.f3779Ilil = c0144lIII.f3775Ilil;
                this.f1218lLi1LL.clear();
                this.f1218lLi1LL.addAll(c0144lIII.m2117L11I());
                if (iSkipLeadingAsciiWhitespace == iSkipTrailingAsciiWhitespace || str.charAt(iSkipLeadingAsciiWhitespace) == '#') {
                    m2138lLi1LL(c0144lIII.m2124il());
                }
            }
            int iDelimiterOffset3 = Util.delimiterOffset(str, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace, "?#");
            m2136lIlii(str, iSkipLeadingAsciiWhitespace, iDelimiterOffset3);
            if (iDelimiterOffset3 < iSkipTrailingAsciiWhitespace && str.charAt(iDelimiterOffset3) == '?') {
                int iDelimiterOffset4 = Util.delimiterOffset(str, iDelimiterOffset3, iSkipTrailingAsciiWhitespace, '#');
                this.f1217iILLL1 = C0144lIII.m2113LlLLL(C0144lIII.IL1Iii(str, iDelimiterOffset3 + 1, iDelimiterOffset4, " \"'<>#", true, false, true, true, null));
                iDelimiterOffset3 = iDelimiterOffset4;
            }
            if (iDelimiterOffset3 < iSkipTrailingAsciiWhitespace && str.charAt(iDelimiterOffset3) == '#') {
                this.f1216IiL = C0144lIII.IL1Iii(str, 1 + iDelimiterOffset3, iSkipTrailingAsciiWhitespace, BuildConfig.FLAVOR, true, false, false, false, null);
            }
            return this;
        }

        /* renamed from: 丨lL, reason: contains not printable characters */
        public IL1Iii m2140lL(String str) {
            Objects.requireNonNull(str, "username == null");
            this.f3778ILil = C0144lIII.ILil(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }
    }

    public C0144lIII(IL1Iii iL1Iii) {
        this.f3773IL1Iii = iL1Iii.f3777IL1Iii;
        this.f3774ILil = I11li1(iL1Iii.f3778ILil, false);
        this.f3772I1I = I11li1(iL1Iii.f3776I1I, false);
        this.f1210IL = iL1Iii.f1215IL;
        this.f3775Ilil = iL1Iii.Ilil();
        this.f1214lLi1LL = m2125lL(iL1Iii.f1218lLi1LL, false);
        List<String> list = iL1Iii.f1217iILLL1;
        this.f1213iILLL1 = list != null ? m2125lL(list, true) : null;
        String str = iL1Iii.f1216IiL;
        this.f1211IiL = str != null ? I11li1(str, false) : null;
        this.f1212L11I = iL1Iii.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void I11L(Ilil.I1I r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = okhttp3.internal.Util.decodeHexDigit(r2)
            char r3 = r6.charAt(r1)
            int r3 = okhttp3.internal.Util.decodeHexDigit(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.l1Lll(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.l1Lll(r1)
            goto L3c
        L39:
            r5.m2000i1I1I1l(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p039IL.C0144lIII.I11L(Ilil.I1I, java.lang.String, int, int, boolean):void");
    }

    public static String I11li1(String str, boolean z) {
        return iIlLiL(str, 0, str.length(), z);
    }

    public static String I1I(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        return IL1Iii(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    public static String IL1Iii(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || (iCodePointAt >= 128 && z4)) {
                I1I i1i = new I1I();
                i1i.LL(str, i, iCharCount);
                m2111IL(i1i, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return i1i.mo1992LlLLL();
            }
            if (str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z || (z2 && !llliI(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3))) {
                I1I i1i2 = new I1I();
                i1i2.LL(str, i, iCharCount);
                m2111IL(i1i2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return i1i2.mo1992LlLLL();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    public static String ILil(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return IL1Iii(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public static int Ilil(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m2111IL(I1I i1i, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        I1I i1i2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    i1i.Liil1L1l(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !llliI(str, i, i2)))))) {
                    if (i1i2 == null) {
                        i1i2 = new I1I();
                    }
                    if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                        i1i2.m2000i1I1I1l(iCodePointAt);
                    } else {
                        i1i2.LI11(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!i1i2.ILL()) {
                        int iMo2005lIlii = i1i2.mo2005lIlii() & StatementImpl.USES_VARIABLES_UNKNOWN;
                        i1i.l1Lll(37);
                        char[] cArr = f1209il;
                        i1i.l1Lll(cArr[(iMo2005lIlii >> 4) & 15]);
                        i1i.l1Lll(cArr[iMo2005lIlii & 15]);
                    }
                } else {
                    i1i.m2000i1I1I1l(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static void Lil(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static C0144lIII m2112Ll1(String str) throws NumberFormatException {
        IL1Iii iL1Iii = new IL1Iii();
        iL1Iii.m2139il(null, str);
        return iL1Iii.I1I();
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public static List<String> m2113LlLLL(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static void iIi1(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static String iIlLiL(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                I1I i1i = new I1I();
                i1i.LL(str, i, i3);
                I11L(i1i, str, i3, i2, z);
                return i1i.mo1992LlLLL();
            }
        }
        return str.substring(i, i2);
    }

    public static boolean llliI(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && Util.decodeHexDigit(str.charAt(i + 1)) != -1 && Util.decodeHexDigit(str.charAt(i3)) != -1;
    }

    public String ILL() {
        if (this.f3774ILil.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        int length = this.f3773IL1Iii.length() + 3;
        String str = this.f1212L11I;
        return this.f1212L11I.substring(length, Util.delimiterOffset(str, length, str.length(), ":@"));
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m2114ILl() {
        return this.f3773IL1Iii.equals("https");
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public String m2115IiL() {
        int iIndexOf = this.f1212L11I.indexOf(47, this.f3773IL1Iii.length() + 3);
        String str = this.f1212L11I;
        return this.f1212L11I.substring(iIndexOf, Util.delimiterOffset(str, iIndexOf, str.length(), "?#"));
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public String m2116L111() {
        return this.f3773IL1Iii;
    }

    @Nullable
    public C0144lIII LL1IL(String str) {
        IL1Iii iL1IiiM2122llL1ii = m2122llL1ii(str);
        if (iL1IiiM2122llL1ii != null) {
            return iL1IiiM2122llL1ii.I1I();
        }
        return null;
    }

    public IL1Iii LlLI1() {
        IL1Iii iL1Iii = new IL1Iii();
        iL1Iii.f3777IL1Iii = this.f3773IL1Iii;
        iL1Iii.f3778ILil = ILL();
        iL1Iii.f3776I1I = m2118iILLL1();
        iL1Iii.f1215IL = this.f1210IL;
        iL1Iii.f3779Ilil = this.f3775Ilil != Ilil(this.f3773IL1Iii) ? this.f3775Ilil : -1;
        iL1Iii.f1218lLi1LL.clear();
        iL1Iii.f1218lLi1LL.addAll(m2117L11I());
        iL1Iii.m2138lLi1LL(m2124il());
        iL1Iii.f1216IiL = m2123lLi1LL();
        return iL1Iii;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List<String> m2117L11I() {
        int iIndexOf = this.f1212L11I.indexOf(47, this.f3773IL1Iii.length() + 3);
        String str = this.f1212L11I;
        int iDelimiterOffset = Util.delimiterOffset(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iDelimiterOffset) {
            int i = iIndexOf + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(this.f1212L11I, i, iDelimiterOffset, '/');
            arrayList.add(this.f1212L11I.substring(i, iDelimiterOffset2));
            iIndexOf = iDelimiterOffset2;
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C0144lIII) && ((C0144lIII) obj).f1212L11I.equals(this.f1212L11I);
    }

    public int hashCode() {
        return this.f1212L11I.hashCode();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m2118iILLL1() {
        if (this.f3772I1I.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        return this.f1212L11I.substring(this.f1212L11I.indexOf(58, this.f3773IL1Iii.length() + 3) + 1, this.f1212L11I.indexOf(64));
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public String m2119lIiI() {
        return this.f1210IL;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public String m2120lIII() {
        IL1Iii iL1IiiM2122llL1ii = m2122llL1ii("/...");
        iL1IiiM2122llL1ii.m2140lL(BuildConfig.FLAVOR);
        iL1IiiM2122llL1ii.m2132Ll1(BuildConfig.FLAVOR);
        return iL1IiiM2122llL1ii.I1I().toString();
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public List<String> m2121lIlii() {
        return this.f1214lLi1LL;
    }

    @Nullable
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii m2122llL1ii(String str) {
        try {
            IL1Iii iL1Iii = new IL1Iii();
            iL1Iii.m2139il(this, str);
            return iL1Iii;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m2123lLi1LL() {
        if (this.f1211IiL == null) {
            return null;
        }
        return this.f1212L11I.substring(this.f1212L11I.indexOf(35) + 1);
    }

    public String toString() {
        return this.f1212L11I;
    }

    @Nullable
    /* renamed from: 丨il, reason: contains not printable characters */
    public String m2124il() {
        if (this.f1213iILLL1 == null) {
            return null;
        }
        int iIndexOf = this.f1212L11I.indexOf(63) + 1;
        String str = this.f1212L11I;
        return this.f1212L11I.substring(iIndexOf, Util.delimiterOffset(str, iIndexOf, str.length(), '#'));
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final List<String> m2125lL(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? I11li1(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public int m2126l() {
        return this.f3775Ilil;
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public URI m2127LLlI1() {
        IL1Iii iL1IiiLlLI1 = LlLI1();
        iL1IiiLlLI1.m2137llL1ii();
        String string = iL1IiiLlLI1.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", BuildConfig.FLAVOR));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    @Nullable
    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String m21281() {
        if (this.f1213iILLL1 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Lil(sb, this.f1213iILLL1);
        return sb.toString();
    }
}
