package p039IL;

import com.google.android.flexbox.BuildConfig;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: CacheControl.java */
/* renamed from: I丨L.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0145il {

    /* renamed from: I1I, reason: collision with root package name */
    public final int f3801I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f3802IL1Iii;
    public final boolean ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final boolean f3803ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final boolean f3804Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f1231IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final int f1232IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f1233Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f1234L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f1235iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    @Nullable
    public String f1236lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f1237lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean f1238il;

    /* compiled from: CacheControl.java */
    /* renamed from: I丨L.丨il$IL1Iii */
    public static final class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3806IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f3807ILil;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean f1240IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f1241iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1242lLi1LL;

        /* renamed from: I1I, reason: collision with root package name */
        public int f3805I1I = -1;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1239IL = -1;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3808Ilil = -1;

        public IL1Iii I1I() {
            this.f3806IL1Iii = true;
            return this;
        }

        public C0145il IL1Iii() {
            return new C0145il(this);
        }

        public IL1Iii ILil(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f1239IL = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m2171IL() {
            this.f1242lLi1LL = true;
            return this;
        }
    }

    static {
        IL1Iii iL1Iii = new IL1Iii();
        iL1Iii.I1I();
        iL1Iii.IL1Iii();
        IL1Iii iL1Iii2 = new IL1Iii();
        iL1Iii2.m2171IL();
        iL1Iii2.ILil(Integer.MAX_VALUE, TimeUnit.SECONDS);
        iL1Iii2.IL1Iii();
    }

    public C0145il(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.f3802IL1Iii = z;
        this.f3803ILil = z2;
        this.f3801I1I = i;
        this.f1231IL = i2;
        this.f3804Ilil = z3;
        this.f1237lLi1LL = z4;
        this.f1235iILLL1 = z5;
        this.f1232IiL = i3;
        this.f1234L11I = i4;
        this.f1238il = z6;
        this.ILL = z7;
        this.f1233Ll1 = z8;
        this.f1236lIiI = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p039IL.C0145il ILL(p039IL.LlLLL r22) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p039IL.C0145il.ILL(I丨L.L丨lLLL):I丨L.丨il");
    }

    public boolean I1I() {
        return this.f1237lLi1LL;
    }

    public final String IL1Iii() {
        StringBuilder sb = new StringBuilder();
        if (this.f3802IL1Iii) {
            sb.append("no-cache, ");
        }
        if (this.f3803ILil) {
            sb.append("no-store, ");
        }
        if (this.f3801I1I != -1) {
            sb.append("max-age=");
            sb.append(this.f3801I1I);
            sb.append(", ");
        }
        if (this.f1231IL != -1) {
            sb.append("s-maxage=");
            sb.append(this.f1231IL);
            sb.append(", ");
        }
        if (this.f3804Ilil) {
            sb.append("private, ");
        }
        if (this.f1237lLi1LL) {
            sb.append("public, ");
        }
        if (this.f1235iILLL1) {
            sb.append("must-revalidate, ");
        }
        if (this.f1232IiL != -1) {
            sb.append("max-stale=");
            sb.append(this.f1232IiL);
            sb.append(", ");
        }
        if (this.f1234L11I != -1) {
            sb.append("min-fresh=");
            sb.append(this.f1234L11I);
            sb.append(", ");
        }
        if (this.f1238il) {
            sb.append("only-if-cached, ");
        }
        if (this.ILL) {
            sb.append("no-transform, ");
        }
        if (this.f1233Ll1) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public boolean ILil() {
        return this.f3804Ilil;
    }

    public int Ilil() {
        return this.f1232IiL;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public int m2165IL() {
        return this.f3801I1I;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m2166IiL() {
        return this.f3802IL1Iii;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m2167L11I() {
        return this.f3803ILil;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2168iILLL1() {
        return this.f1235iILLL1;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m2169lLi1LL() {
        return this.f1234L11I;
    }

    public String toString() {
        String str = this.f1236lIiI;
        if (str != null) {
            return str;
        }
        String strIL1Iii = IL1Iii();
        this.f1236lIiI = strIL1Iii;
        return strIL1Iii;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m2170il() {
        return this.f1238il;
    }

    public C0145il(IL1Iii iL1Iii) {
        this.f3802IL1Iii = iL1Iii.f3806IL1Iii;
        this.f3803ILil = iL1Iii.f3807ILil;
        this.f3801I1I = iL1Iii.f3805I1I;
        this.f1231IL = -1;
        this.f3804Ilil = false;
        this.f1237lLi1LL = false;
        this.f1235iILLL1 = false;
        this.f1232IiL = iL1Iii.f1239IL;
        this.f1234L11I = iL1Iii.f3808Ilil;
        this.f1238il = iL1Iii.f1242lLi1LL;
        this.ILL = iL1Iii.f1241iILLL1;
        this.f1233Ll1 = iL1Iii.f1240IiL;
    }
}
