package okhttp3.internal.http;

import Ilil.I1I;
import Ilil.iILLL1;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.internal.Util;
import p039IL.C0142ILl;
import p039IL.C0144lIII;
import p039IL.IIi;
import p039IL.L1l;
import p039IL.LlLLL;
import p039IL.iIi1;
import p039IL.iIlLiL;

/* loaded from: classes.dex */
public final class HttpHeaders {
    private static final iILLL1 QUOTED_STRING_DELIMITERS = iILLL1.encodeUtf8("\"\\");
    private static final iILLL1 TOKEN_DELIMITERS = iILLL1.encodeUtf8("\t ,=");

    private HttpHeaders() {
    }

    public static long contentLength(IIi iIi) {
        return contentLength(iIi.LLL());
    }

    public static boolean hasBody(IIi iIi) {
        if (iIi.m2056LIl().m2081iILLL1().equals("HEAD")) {
            return false;
        }
        int iM2055L11 = iIi.m2055L11();
        return (((iM2055L11 >= 100 && iM2055L11 < 200) || iM2055L11 == 204 || iM2055L11 == 304) && contentLength(iIi) == -1 && !"chunked".equalsIgnoreCase(iIi.m2052IIiI("Transfer-Encoding"))) ? false : true;
    }

    public static boolean hasVaryAll(IIi iIi) {
        return hasVaryAll(iIi.LLL());
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void parseChallengeHeader(java.util.List<p039IL.C0142ILl> r8, Ilil.I1I r9) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            skipWhitespaceAndCommas(r9)
            java.lang.String r1 = readToken(r9)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = skipWhitespaceAndCommas(r9)
            java.lang.String r3 = readToken(r9)
            if (r3 != 0) goto L2c
            boolean r9 = r9.ILL()
            if (r9 != 0) goto L1f
            return
        L1f:
            I丨L.IL丨丨l r9 = new I丨L.IL丨丨l
            java.util.Map r0 = java.util.Collections.emptyMap()
            r9.<init>(r1, r0)
            r8.add(r9)
            return
        L2c:
            r4 = 61
            int r5 = skipAll(r9, r4)
            boolean r6 = skipWhitespaceAndCommas(r9)
            if (r2 != 0) goto L60
            if (r6 != 0) goto L40
            boolean r2 = r9.ILL()
            if (r2 == 0) goto L60
        L40:
            I丨L.IL丨丨l r2 = new I丨L.IL丨丨l
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r3 = repeat(r4, r5)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L60:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = skipAll(r9, r4)
            int r5 = r5 + r6
        L6a:
            if (r3 != 0) goto L7b
            java.lang.String r3 = readToken(r9)
            boolean r5 = skipWhitespaceAndCommas(r9)
            if (r5 == 0) goto L77
            goto L7d
        L77:
            int r5 = skipAll(r9, r4)
        L7b:
            if (r5 != 0) goto L88
        L7d:
            I丨L.IL丨丨l r4 = new I丨L.IL丨丨l
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L88:
            r6 = 1
            if (r5 <= r6) goto L8c
            return
        L8c:
            boolean r6 = skipWhitespaceAndCommas(r9)
            if (r6 == 0) goto L93
            return
        L93:
            boolean r6 = r9.ILL()
            if (r6 != 0) goto La8
            r6 = 0
            byte r6 = r9.LLL(r6)
            r7 = 34
            if (r6 != r7) goto La8
            java.lang.String r6 = readQuotedString(r9)
            goto Lac
        La8:
            java.lang.String r6 = readToken(r9)
        Lac:
            if (r6 != 0) goto Laf
            return
        Laf:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lb8
            return
        Lb8:
            boolean r3 = skipWhitespaceAndCommas(r9)
            if (r3 != 0) goto Lc5
            boolean r3 = r9.ILL()
            if (r3 != 0) goto Lc5
            return
        Lc5:
            r3 = r0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpHeaders.parseChallengeHeader(java.util.List, Ilil.I1I):void");
    }

    public static List<C0142ILl> parseChallenges(LlLLL llLLL, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < llLLL.m2092IiL(); i++) {
            if (str.equalsIgnoreCase(llLLL.Ilil(i))) {
                I1I i1i = new I1I();
                i1i.Liil1L1l(llLLL.m2093L11I(i));
                parseChallengeHeader(arrayList, i1i);
            }
        }
        return arrayList;
    }

    public static int parseSeconds(String str, int i) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private static String readQuotedString(I1I i1i) {
        if (i1i.mo2005lIlii() != 34) {
            throw new IllegalArgumentException();
        }
        I1I i1i2 = new I1I();
        while (true) {
            long jM1976I1L11L = i1i.m1976I1L11L(QUOTED_STRING_DELIMITERS);
            if (jM1976I1L11L == -1) {
                return null;
            }
            if (i1i.LLL(jM1976I1L11L) == 34) {
                i1i2.write(i1i, jM1976I1L11L);
                i1i.mo2005lIlii();
                return i1i2.mo1992LlLLL();
            }
            if (i1i.m1980I() == jM1976I1L11L + 1) {
                return null;
            }
            i1i2.write(i1i, jM1976I1L11L);
            i1i.mo2005lIlii();
            i1i2.write(i1i, 1L);
        }
    }

    private static String readToken(I1I i1i) {
        try {
            long jM1976I1L11L = i1i.m1976I1L11L(TOKEN_DELIMITERS);
            if (jM1976I1L11L == -1) {
                jM1976I1L11L = i1i.m1980I();
            }
            if (jM1976I1L11L != 0) {
                return i1i.m1985LIl(jM1976I1L11L);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static void receiveHeaders(iIlLiL iillil, C0144lIII c0144lIII, LlLLL llLLL) {
        if (iillil == iIlLiL.f3756IL1Iii) {
            return;
        }
        List<iIi1> listM2103lLi1LL = iIi1.m2103lLi1LL(c0144lIII, llLLL);
        if (listM2103lLi1LL.isEmpty()) {
            return;
        }
        iillil.IL1Iii(c0144lIII, listM2103lLi1LL);
    }

    private static String repeat(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    private static int skipAll(I1I i1i, byte b) {
        int i = 0;
        while (!i1i.ILL() && i1i.LLL(0L) == b) {
            i++;
            i1i.mo2005lIlii();
        }
        return i;
    }

    public static int skipUntil(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int skipWhitespace(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    private static boolean skipWhitespaceAndCommas(I1I i1i) {
        boolean z = false;
        while (!i1i.ILL()) {
            byte bLLL = i1i.LLL(0L);
            if (bLLL != 44) {
                if (bLLL != 32 && bLLL != 9) {
                    break;
                }
                i1i.mo2005lIlii();
            } else {
                i1i.mo2005lIlii();
                z = true;
            }
        }
        return z;
    }

    private static long stringToLong(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static Set<String> varyFields(IIi iIi) {
        return varyFields(iIi.LLL());
    }

    public static LlLLL varyHeaders(IIi iIi) {
        return varyHeaders(iIi.m2053ILLIi().m2056LIl().Ilil(), iIi.LLL());
    }

    public static boolean varyMatches(IIi iIi, LlLLL llLLL, L1l l1l) {
        for (String str : varyFields(iIi)) {
            if (!Objects.equals(llLLL.m2095il(str), l1l.m2078IL(str))) {
                return false;
            }
        }
        return true;
    }

    public static long contentLength(LlLLL llLLL) {
        return stringToLong(llLLL.I1I("Content-Length"));
    }

    public static boolean hasVaryAll(LlLLL llLLL) {
        return varyFields(llLLL).contains("*");
    }

    public static Set<String> varyFields(LlLLL llLLL) {
        Set<String> setEmptySet = Collections.emptySet();
        int iM2092IiL = llLLL.m2092IiL();
        for (int i = 0; i < iM2092IiL; i++) {
            if ("Vary".equalsIgnoreCase(llLLL.Ilil(i))) {
                String strM2093L11I = llLLL.m2093L11I(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM2093L11I.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static LlLLL varyHeaders(LlLLL llLLL, LlLLL llLLL2) {
        Set<String> setVaryFields = varyFields(llLLL2);
        if (setVaryFields.isEmpty()) {
            return Util.EMPTY_HEADERS;
        }
        LlLLL.IL1Iii iL1Iii = new LlLLL.IL1Iii();
        int iM2092IiL = llLLL.m2092IiL();
        for (int i = 0; i < iM2092IiL; i++) {
            String strIlil = llLLL.Ilil(i);
            if (setVaryFields.contains(strIlil)) {
                iL1Iii.IL1Iii(strIlil, llLLL.m2093L11I(i));
            }
        }
        return iL1Iii.Ilil();
    }
}
