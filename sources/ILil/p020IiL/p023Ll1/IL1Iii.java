package ILil.p020IiL.p023Ll1;

import android.text.SpannableStringBuilder;
import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.util.Locale;

/* compiled from: BidiFormatter.java */
/* loaded from: classes.dex */
public final class IL1Iii {

    /* renamed from: Ilil, reason: collision with root package name */
    public static final String f3254Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final IL f784IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final IL1Iii f785IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f786iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String f787lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    public final IL f3255I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f3256IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final int f3257ILil;

    /* compiled from: BidiFormatter.java */
    /* renamed from: ILil.I丨iL.Ll丨1.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0051IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public IL f3258I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f3259IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3260ILil;

        public C0051IL1Iii() {
            I1I(IL1Iii.Ilil(Locale.getDefault()));
        }

        public static IL1Iii ILil(boolean z) {
            return z ? IL1Iii.f785IiL : IL1Iii.f786iILLL1;
        }

        public final void I1I(boolean z) {
            this.f3259IL1Iii = z;
            this.f3258I1I = IL1Iii.f784IL;
            this.f3260ILil = 2;
        }

        public IL1Iii IL1Iii() {
            return (this.f3260ILil == 2 && this.f3258I1I == IL1Iii.f784IL) ? ILil(this.f3259IL1Iii) : new IL1Iii(this.f3259IL1Iii, this.f3260ILil, this.f3258I1I);
        }
    }

    /* compiled from: BidiFormatter.java */
    public static class ILil {

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final byte[] f788lLi1LL = new byte[MysqlErrorNumbers.ER_CANT_EXECUTE_IN_READ_ONLY_TRANSACTION];

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3261I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final CharSequence f3262IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final boolean f3263ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public char f3264Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f789IL;

        static {
            for (int i = 0; i < 1792; i++) {
                f788lLi1LL[i] = Character.getDirectionality(i);
            }
        }

        public ILil(CharSequence charSequence, boolean z) {
            this.f3262IL1Iii = charSequence;
            this.f3263ILil = z;
            this.f3261I1I = charSequence.length();
        }

        public static byte I1I(char c) {
            return c < 1792 ? f788lLi1LL[c] : Character.getDirectionality(c);
        }

        public byte IL1Iii() {
            char cCharAt = this.f3262IL1Iii.charAt(this.f789IL - 1);
            this.f3264Ilil = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f3262IL1Iii, this.f789IL);
                this.f789IL -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f789IL--;
            byte bI1I = I1I(this.f3264Ilil);
            if (!this.f3263ILil) {
                return bI1I;
            }
            char c = this.f3264Ilil;
            return c == '>' ? m1438IiL() : c == ';' ? m1441lLi1LL() : bI1I;
        }

        public byte ILil() {
            char cCharAt = this.f3262IL1Iii.charAt(this.f789IL);
            this.f3264Ilil = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f3262IL1Iii, this.f789IL);
                this.f789IL += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f789IL++;
            byte bI1I = I1I(this.f3264Ilil);
            if (!this.f3263ILil) {
                return bI1I;
            }
            char c = this.f3264Ilil;
            return c == '<' ? m1439L11I() : c == '&' ? m1440iILLL1() : bI1I;
        }

        public int Ilil() {
            this.f789IL = this.f3261I1I;
            int i = 0;
            int i2 = 0;
            while (this.f789IL > 0) {
                byte bIL1Iii = IL1Iii();
                if (bIL1Iii != 0) {
                    if (bIL1Iii == 1 || bIL1Iii == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            i2 = i;
                        }
                    } else if (bIL1Iii != 9) {
                        switch (bIL1Iii) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                i--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    i2 = i;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                }
            }
            return 0;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public int m1437IL() {
            this.f789IL = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f789IL < this.f3261I1I && i == 0) {
                byte bILil = ILil();
                if (bILil != 0) {
                    if (bILil == 1 || bILil == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (bILil != 9) {
                        switch (bILil) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f789IL > 0) {
                switch (IL1Iii()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
            return 0;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final byte m1438IiL() {
            char cCharAt;
            int i = this.f789IL;
            while (true) {
                int i2 = this.f789IL;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3262IL1Iii;
                int i3 = i2 - 1;
                this.f789IL = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f3264Ilil = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.f789IL;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f3262IL1Iii;
                            int i5 = i4 - 1;
                            this.f789IL = i5;
                            cCharAt = charSequence2.charAt(i5);
                            this.f3264Ilil = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f789IL = i;
            this.f3264Ilil = '>';
            return (byte) 13;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final byte m1439L11I() {
            char cCharAt;
            int i = this.f789IL;
            while (true) {
                int i2 = this.f789IL;
                if (i2 >= this.f3261I1I) {
                    this.f789IL = i;
                    this.f3264Ilil = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f3262IL1Iii;
                this.f789IL = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.f3264Ilil = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.f789IL;
                        if (i3 < this.f3261I1I) {
                            CharSequence charSequence2 = this.f3262IL1Iii;
                            this.f789IL = i3 + 1;
                            cCharAt = charSequence2.charAt(i3);
                            this.f3264Ilil = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final byte m1440iILLL1() {
            char cCharAt;
            do {
                int i = this.f789IL;
                if (i >= this.f3261I1I) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3262IL1Iii;
                this.f789IL = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f3264Ilil = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final byte m1441lLi1LL() {
            char cCharAt;
            int i = this.f789IL;
            do {
                int i2 = this.f789IL;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3262IL1Iii;
                int i3 = i2 - 1;
                this.f789IL = i3;
                cCharAt = charSequence.charAt(i3);
                this.f3264Ilil = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f789IL = i;
            this.f3264Ilil = ';';
            return (byte) 13;
        }
    }

    static {
        IL il = lLi1LL.f3268I1I;
        f784IL = il;
        f3254Ilil = Character.toString((char) 8206);
        f787lLi1LL = Character.toString((char) 8207);
        f786iILLL1 = new IL1Iii(false, 2, il);
        f785IiL = new IL1Iii(true, 2, il);
    }

    public IL1Iii(boolean z, int i, IL il) {
        this.f3256IL1Iii = z;
        this.f3257ILil = i;
        this.f3255I1I = il;
    }

    public static IL1Iii I1I() {
        return new C0051IL1Iii().IL1Iii();
    }

    public static int IL1Iii(CharSequence charSequence) {
        return new ILil(charSequence, false).m1437IL();
    }

    public static int ILil(CharSequence charSequence) {
        return new ILil(charSequence, false).Ilil();
    }

    public static boolean Ilil(Locale locale) {
        return iILLL1.ILil(locale) == 1;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1432IL() {
        return (this.f3257ILil & 2) != 0;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public CharSequence m1433IiL(CharSequence charSequence) {
        return m1434L11I(charSequence, this.f3255I1I, true);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public CharSequence m1434L11I(CharSequence charSequence, IL il, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zIL1Iii = il.IL1Iii(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m1432IL() && z) {
            spannableStringBuilder.append((CharSequence) m1435iILLL1(charSequence, zIL1Iii ? lLi1LL.f3270ILil : lLi1LL.f3269IL1Iii));
        }
        if (zIL1Iii != this.f3256IL1Iii) {
            spannableStringBuilder.append(zIL1Iii ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m1436lLi1LL(charSequence, zIL1Iii ? lLi1LL.f3270ILil : lLi1LL.f3269IL1Iii));
        }
        return spannableStringBuilder;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m1435iILLL1(CharSequence charSequence, IL il) {
        boolean zIL1Iii = il.IL1Iii(charSequence, 0, charSequence.length());
        return (this.f3256IL1Iii || !(zIL1Iii || IL1Iii(charSequence) == 1)) ? this.f3256IL1Iii ? (!zIL1Iii || IL1Iii(charSequence) == -1) ? f787lLi1LL : BuildConfig.FLAVOR : BuildConfig.FLAVOR : f3254Ilil;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m1436lLi1LL(CharSequence charSequence, IL il) {
        boolean zIL1Iii = il.IL1Iii(charSequence, 0, charSequence.length());
        return (this.f3256IL1Iii || !(zIL1Iii || ILil(charSequence) == 1)) ? this.f3256IL1Iii ? (!zIL1Iii || ILil(charSequence) == -1) ? f787lLi1LL : BuildConfig.FLAVOR : BuildConfig.FLAVOR : f3254Ilil;
    }
}
