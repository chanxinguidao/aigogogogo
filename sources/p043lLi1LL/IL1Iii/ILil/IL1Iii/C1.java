package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import java.io.IOException;
import java.util.Calendar;
import java.util.zip.CRC32;
import p043lLi1LL.IL1Iii.ILil.IL1Iii.Lil;

/* compiled from: ZipUtil.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.丨丨丨1丨, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C1 {
    static {
        I11L.ILil(8448L);
    }

    public static long I1I(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        return calendar.getTime().getTime();
    }

    public static void IL1Iii(iIlLiL iillil) throws Lil {
        if (!m2886lLi1LL(iillil)) {
            throw new Lil(Lil.IL1Iii.f4603ILil, iillil);
        }
        if (!m2885iILLL1(iillil)) {
            throw new Lil(Lil.IL1Iii.f4602I1I, iillil);
        }
    }

    public static byte[] ILil(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static void Ilil(iIlLiL iillil, byte[] bArr, byte[] bArr2) {
        String strM2884IL;
        Ll1 ll1 = (Ll1) iillil.m2857IL(Ll1.f4608Ilil);
        String name = iillil.getName();
        String strM2884IL2 = m2884IL(ll1, bArr);
        if (strM2884IL2 != null && !name.equals(strM2884IL2)) {
            iillil.m2862lIlii(strM2884IL2);
        }
        if (bArr2 == null || bArr2.length <= 0 || (strM2884IL = m2884IL((ILL) iillil.m2857IL(ILL.f4591Ilil), bArr2)) == null) {
            return;
        }
        iillil.setComment(strM2884IL);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static String m2884IL(IL1Iii iL1Iii, byte[] bArr) {
        if (iL1Iii != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == iL1Iii.m2838L11I()) {
                try {
                    return iIi1.f4611ILil.IL1Iii(iL1Iii.m2839il());
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m2885iILLL1(iIlLiL iillil) {
        return iillil.getMethod() == 0 || iillil.getMethod() == 8;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m2886lLi1LL(iIlLiL iillil) {
        return !iillil.m2864lLi1LL().m2868lLi1LL();
    }
}
