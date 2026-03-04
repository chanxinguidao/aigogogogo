package p039IL;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpDate;

/* compiled from: Cookie.java */
/* loaded from: classes.dex */
public final class iIi1 {

    /* renamed from: I1I, reason: collision with root package name */
    public final long f3752I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f3753IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f3754ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final String f3755Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final String f1200IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f1201IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f1202L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f1203iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f1204lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final Pattern f1199il = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern ILL = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static final Pattern f1197Ll1 = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static final Pattern f1198lIiI = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public iIi1(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f3753IL1Iii = str;
        this.f3754ILil = str2;
        this.f3752I1I = j;
        this.f1200IL = str3;
        this.f3755Ilil = str4;
        this.f1204lLi1LL = z;
        this.f1203iILLL1 = z2;
        this.f1202L11I = z3;
        this.f1201IiL = z4;
    }

    public static int IL1Iii(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static boolean ILil(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.verifyAsIpAddress(str);
    }

    @Nullable
    public static iIi1 Ilil(C0144lIII c0144lIII, String str) {
        return m2099IL(System.currentTimeMillis(), c0144lIII, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[PHI: r0
  0x00c0: PHI (r0v15 long) = (r0v2 long), (r0v5 long) binds: [B:42:0x00be, B:53:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    @javax.annotation.Nullable
    /* renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p039IL.iIi1 m2099IL(long r23, p039IL.C0144lIII r25, java.lang.String r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p039IL.iIi1.m2099IL(long, I丨L.lI丨II, java.lang.String):I丨L.iIi1");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m2100IiL(java.lang.String r12, int r13, int r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p039IL.iIi1.m2100IiL(java.lang.String, int, int):long");
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static long m2101L11I(String str) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (!str.matches("-?\\d+")) {
                throw e;
            }
            if (str.startsWith("-")) {
                return Long.MIN_VALUE;
            }
            return RecyclerView.FOREVER_NS;
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m2102iILLL1(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strCanonicalizeHost = Util.canonicalizeHost(str);
        if (strCanonicalizeHost != null) {
            return strCanonicalizeHost;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static List<iIi1> m2103lLi1LL(C0144lIII c0144lIII, LlLLL llLLL) {
        List<String> listM2095il = llLLL.m2095il("Set-Cookie");
        int size = listM2095il.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            iIi1 iii1Ilil = Ilil(c0144lIII, listM2095il.get(i));
            if (iii1Ilil != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(iii1Ilil);
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public String I1I() {
        return this.f3753IL1Iii;
    }

    public String ILL() {
        return this.f3754ILil;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof iIi1)) {
            return false;
        }
        iIi1 iii1 = (iIi1) obj;
        return iii1.f3753IL1Iii.equals(this.f3753IL1Iii) && iii1.f3754ILil.equals(this.f3754ILil) && iii1.f1200IL.equals(this.f1200IL) && iii1.f3755Ilil.equals(this.f3755Ilil) && iii1.f3752I1I == this.f3752I1I && iii1.f1204lLi1LL == this.f1204lLi1LL && iii1.f1203iILLL1 == this.f1203iILLL1 && iii1.f1201IiL == this.f1201IiL && iii1.f1202L11I == this.f1202L11I;
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.f3753IL1Iii.hashCode()) * 31) + this.f3754ILil.hashCode()) * 31) + this.f1200IL.hashCode()) * 31) + this.f3755Ilil.hashCode()) * 31;
        long j = this.f3752I1I;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f1204lLi1LL ? 1 : 0)) * 31) + (!this.f1203iILLL1 ? 1 : 0)) * 31) + (!this.f1201IiL ? 1 : 0)) * 31) + (!this.f1202L11I ? 1 : 0);
    }

    public String toString() {
        return m2104il(false);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public String m2104il(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3753IL1Iii);
        sb.append('=');
        sb.append(this.f3754ILil);
        if (this.f1201IiL) {
            if (this.f3752I1I == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.format(new Date(this.f3752I1I)));
            }
        }
        if (!this.f1202L11I) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f1200IL);
        }
        sb.append("; path=");
        sb.append(this.f3755Ilil);
        if (this.f1204lLi1LL) {
            sb.append("; secure");
        }
        if (this.f1203iILLL1) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
