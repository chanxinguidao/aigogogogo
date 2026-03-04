package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import com.mysql.jdbc.StatementImpl;

/* compiled from: ZipLong.java */
/* loaded from: classes.dex */
public final class I11L implements Cloneable {

    /* renamed from: ILil, reason: collision with root package name */
    public final long f4588ILil;

    /* renamed from: I1I, reason: collision with root package name */
    public static final I11L f4586I1I = new I11L(33639248);

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final I11L f2109IL = new I11L(67324752);

    /* renamed from: Ilil, reason: collision with root package name */
    public static final I11L f4587Ilil = new I11L(134695760);

    public I11L(long j) {
        this.f4588ILil = j;
    }

    public static byte[] ILil(long j) {
        return new byte[]{(byte) (255 & j), (byte) ((65280 & j) >> 8), (byte) ((16711680 & j) >> 16), (byte) ((j & 4278190080L) >> 24)};
    }

    public static long Ilil(byte[] bArr, int i) {
        return ((bArr[i + 3] << 24) & 4278190080L) + ((bArr[i + 2] << 16) & 16711680) + ((bArr[i + 1] << 8) & 65280) + (bArr[i] & StatementImpl.USES_VARIABLES_UNKNOWN);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static long m2833IL(byte[] bArr) {
        return Ilil(bArr, 0);
    }

    public long I1I() {
        return this.f4588ILil;
    }

    public byte[] IL1Iii() {
        return ILil(this.f4588ILil);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof I11L) && this.f4588ILil == ((I11L) obj).I1I();
    }

    public int hashCode() {
        return (int) this.f4588ILil;
    }

    public String toString() {
        return "ZipLong value: " + this.f4588ILil;
    }

    public I11L(byte[] bArr, int i) {
        this.f4588ILil = Ilil(bArr, i);
    }
}
