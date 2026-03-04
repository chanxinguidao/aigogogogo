package p043lLi1LL.I1I.LlLI1;

import com.mysql.jdbc.StatementImpl;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* compiled from: Base64.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final byte[] f4557IL1Iii = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: ILil, reason: collision with root package name */
    public static final byte[] f4558ILil = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: I1I, reason: collision with root package name */
    public static final byte[] f4556I1I = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final byte[] f2094IL = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: Ilil, reason: collision with root package name */
    public static final byte[] f4559Ilil = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final byte[] f2095lLi1LL = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    public static final byte[] ILL(int i) {
        return (i & 16) == 16 ? f2094IL : (i & 32) == 32 ? f2095lLi1LL : f4558ILil;
    }

    public static /* synthetic */ byte[] ILil(byte[] bArr, byte[] bArr2, int i, int i2) {
        m2806lLi1LL(bArr, bArr2, i, i2);
        return bArr;
    }

    public static byte[] Ilil(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        byte[] bArrM2807il = m2807il(i4);
        int i5 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0) | (i2 > 2 ? (bArr[i + 2] << 24) >>> 24 : 0);
        if (i2 == 1) {
            bArr2[i3] = bArrM2807il[i5 >>> 18];
            bArr2[i3 + 1] = bArrM2807il[(i5 >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 == 2) {
            bArr2[i3] = bArrM2807il[i5 >>> 18];
            bArr2[i3 + 1] = bArrM2807il[(i5 >>> 12) & 63];
            bArr2[i3 + 2] = bArrM2807il[(i5 >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return bArr2;
        }
        if (i2 != 3) {
            return bArr2;
        }
        bArr2[i3] = bArrM2807il[i5 >>> 18];
        bArr2[i3 + 1] = bArrM2807il[(i5 >>> 12) & 63];
        bArr2[i3 + 2] = bArrM2807il[(i5 >>> 6) & 63];
        bArr2[i3 + 3] = bArrM2807il[i5 & 63];
        return bArr2;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m2802IL(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4;
        int i5;
        if (bArr == null) {
            throw new IllegalArgumentException("Source array was null.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Destination array was null.");
        }
        if (i < 0 || (i4 = i + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i)));
        }
        if (i2 < 0 || (i5 = i2 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i2)));
        }
        byte[] bArrILL = ILL(i3);
        int i6 = i + 2;
        if (bArr[i6] == 61) {
            bArr2[i2] = (byte) ((((bArrILL[bArr[i + 1]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 12) | ((bArrILL[bArr[i]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 18)) >>> 16);
            return 1;
        }
        if (bArr[i4] == 61) {
            int i7 = ((bArrILL[bArr[i6]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 6) | ((bArrILL[bArr[i + 1]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 12) | ((bArrILL[bArr[i]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 18);
            bArr2[i2] = (byte) (i7 >>> 16);
            bArr2[i2 + 1] = (byte) (i7 >>> 8);
            return 2;
        }
        int i8 = (bArrILL[bArr[i4]] & StatementImpl.USES_VARIABLES_UNKNOWN) | ((bArrILL[bArr[i + 1]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 12) | ((bArrILL[bArr[i]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 18) | ((bArrILL[bArr[i6]] & StatementImpl.USES_VARIABLES_UNKNOWN) << 6);
        bArr2[i2] = (byte) (i8 >> 16);
        bArr2[i2 + 1] = (byte) (i8 >> 8);
        bArr2[i5] = (byte) i8;
        return 3;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static String m2803IiL(byte[] bArr, int i, int i2, int i3) throws Throwable {
        byte[] bArrM2804L11I = m2804L11I(bArr, i, i2, i3);
        try {
            return new String(bArrM2804L11I, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrM2804L11I);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m2804L11I(byte[] r18, int r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p043lLi1LL.I1I.LlLI1.IL1Iii.m2804L11I(byte[], int, int, int):byte[]");
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m2805iILLL1(byte[] bArr) {
        try {
            return m2803IiL(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static byte[] m2806lLi1LL(byte[] bArr, byte[] bArr2, int i, int i2) {
        Ilil(bArr2, 0, i, bArr, 0, i2);
        return bArr;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static final byte[] m2807il(int i) {
        return (i & 16) == 16 ? f4556I1I : (i & 32) == 32 ? f4559Ilil : f4557IL1Iii;
    }

    /* compiled from: Base64.java */
    /* renamed from: l丨Li1LL.I1I.LlLI1.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0082IL1Iii extends FilterOutputStream {

        /* renamed from: I1I, reason: collision with root package name */
        public int f4560I1I;
        public byte[] ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4561ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f4562Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public byte[] f2096IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public byte[] f2097IiL;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f2098L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f2099iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f2100lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public int f2101il;

        public C0082IL1Iii(OutputStream outputStream, int i) {
            super(outputStream);
            this.f2099iILLL1 = (i & 8) != 0;
            boolean z = (i & 1) != 0;
            this.f4561ILil = z;
            int i2 = z ? 3 : 4;
            this.f4562Ilil = i2;
            this.f2096IL = new byte[i2];
            this.f4560I1I = 0;
            this.f2100lLi1LL = 0;
            this.f2098L11I = false;
            this.f2097IiL = new byte[4];
            this.f2101il = i;
            this.ILL = IL1Iii.ILL(i);
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m2808IiL() throws IOException {
            int i = this.f4560I1I;
            if (i > 0) {
                if (!this.f4561ILil) {
                    throw new IOException("Base64 input not properly padded.");
                }
                OutputStream outputStream = ((FilterOutputStream) this).out;
                byte[] bArr = this.f2097IiL;
                IL1Iii.ILil(bArr, this.f2096IL, i, this.f2101il);
                outputStream.write(bArr);
                this.f4560I1I = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            m2808IiL();
            super.close();
            this.f2096IL = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            if (this.f2098L11I) {
                ((FilterOutputStream) this).out.write(i);
                return;
            }
            if (!this.f4561ILil) {
                byte[] bArr = this.ILL;
                int i2 = i & 127;
                if (bArr[i2] <= -5) {
                    if (bArr[i2] != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr2 = this.f2096IL;
                int i3 = this.f4560I1I;
                int i4 = i3 + 1;
                this.f4560I1I = i4;
                bArr2[i3] = (byte) i;
                if (i4 >= this.f4562Ilil) {
                    ((FilterOutputStream) this).out.write(this.f2097IiL, 0, IL1Iii.m2802IL(bArr2, 0, this.f2097IiL, 0, this.f2101il));
                    this.f4560I1I = 0;
                    return;
                }
                return;
            }
            byte[] bArr3 = this.f2096IL;
            int i5 = this.f4560I1I;
            int i6 = i5 + 1;
            this.f4560I1I = i6;
            bArr3[i5] = (byte) i;
            int i7 = this.f4562Ilil;
            if (i6 >= i7) {
                OutputStream outputStream = ((FilterOutputStream) this).out;
                byte[] bArr4 = this.f2097IiL;
                IL1Iii.ILil(bArr4, bArr3, i7, this.f2101il);
                outputStream.write(bArr4);
                int i8 = this.f2100lLi1LL + 4;
                this.f2100lLi1LL = i8;
                if (this.f2099iILLL1 && i8 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f2100lLi1LL = 0;
                }
                this.f4560I1I = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.f2098L11I) {
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                return;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                write(bArr[i + i3]);
            }
        }
    }
}
