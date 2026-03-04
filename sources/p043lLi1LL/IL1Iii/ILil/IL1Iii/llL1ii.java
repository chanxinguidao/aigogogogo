package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import java.math.BigInteger;

/* compiled from: ZipEightByteInteger.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public final class llL1ii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final BigInteger f4625IL1Iii;

    static {
        new llL1ii(0L);
    }

    public llL1ii(long j) {
        this(BigInteger.valueOf(j));
    }

    public static byte[] ILil(BigInteger bigInteger) {
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((16711680 & jLongValue) >> 16), (byte) ((4278190080L & jLongValue) >> 24), (byte) ((1095216660480L & jLongValue) >> 32), (byte) ((280375465082880L & jLongValue) >> 40), (byte) ((71776119061217280L & jLongValue) >> 48), (byte) ((jLongValue & 9151314442816847872L) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | (-128));
        }
        return bArr;
    }

    public static long Ilil(byte[] bArr, int i) {
        return m2870iILLL1(bArr, i).longValue();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static long m2869IL(byte[] bArr) {
        return Ilil(bArr, 0);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static BigInteger m2870iILLL1(byte[] bArr, int i) {
        int i2 = i + 7;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(((bArr[i2] << 56) & 9151314442816847872L) + ((bArr[i + 6] << 48) & 71776119061217280L) + ((bArr[i + 5] << 40) & 280375465082880L) + ((bArr[i + 4] << 32) & 1095216660480L) + ((bArr[i + 3] << 24) & 4278190080L) + ((bArr[i + 2] << 16) & 16711680) + ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255));
        return (bArr[i2] & (-128)) == -128 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public long I1I() {
        return this.f4625IL1Iii.longValue();
    }

    public byte[] IL1Iii() {
        return ILil(this.f4625IL1Iii);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof llL1ii)) {
            return false;
        }
        return this.f4625IL1Iii.equals(((llL1ii) obj).m2871lLi1LL());
    }

    public int hashCode() {
        return this.f4625IL1Iii.hashCode();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public BigInteger m2871lLi1LL() {
        return this.f4625IL1Iii;
    }

    public String toString() {
        return "ZipEightByteInteger value: " + this.f4625IL1Iii;
    }

    public llL1ii(BigInteger bigInteger) {
        this.f4625IL1Iii = bigInteger;
    }

    public llL1ii(byte[] bArr, int i) {
        this.f4625IL1Iii = m2870iILLL1(bArr, i);
    }
}
