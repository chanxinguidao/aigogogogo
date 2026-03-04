package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import com.google.android.flexbox.BuildConfig;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* compiled from: AsiExtraField.java */
/* loaded from: classes.dex */
public class ILil implements I11li1, Cloneable {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final l f2111IiL = new l(30062);

    /* renamed from: ILil, reason: collision with root package name */
    public int f4593ILil = 0;

    /* renamed from: I1I, reason: collision with root package name */
    public int f4592I1I = 0;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f2112IL = 0;

    /* renamed from: Ilil, reason: collision with root package name */
    public String f4594Ilil = BuildConfig.FLAVOR;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f2114lLi1LL = false;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public CRC32 f2113iILLL1 = new CRC32();

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public void I1I(byte[] bArr, int i, int i2) throws ZipException {
        long jIlil = I11L.Ilil(bArr, i);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i + 4, bArr2, 0, i3);
        this.f2113iILLL1.reset();
        this.f2113iILLL1.update(bArr2);
        long value = this.f2113iILLL1.getValue();
        if (jIlil != value) {
            throw new ZipException("bad CRC checksum " + Long.toHexString(jIlil) + " instead of " + Long.toHexString(value));
        }
        int iIlil = l.Ilil(bArr2, 0);
        int iIlil2 = (int) I11L.Ilil(bArr2, 2);
        byte[] bArr3 = new byte[iIlil2];
        this.f4592I1I = l.Ilil(bArr2, 6);
        this.f2112IL = l.Ilil(bArr2, 8);
        if (iIlil2 == 0) {
            this.f4594Ilil = BuildConfig.FLAVOR;
        } else {
            System.arraycopy(bArr2, 10, bArr3, 0, iIlil2);
            this.f4594Ilil = new String(bArr3);
        }
        LlLI1((iIlil & 16384) != 0);
        m2844llL1ii(iIlil);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l IL1Iii() {
        return f2111IiL;
    }

    public int ILL() {
        return this.f4593ILil;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l ILil() {
        return new l(m2845il().getBytes().length + 14);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m2840ILl() {
        return this.f2114lLi1LL && !Lil();
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public byte[] Ilil() {
        return mo2834IL();
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: I丨L */
    public byte[] mo2834IL() {
        int iI1I = ILil().I1I() - 4;
        byte[] bArr = new byte[iI1I];
        System.arraycopy(l.ILil(ILL()), 0, bArr, 0, 2);
        byte[] bytes = m2845il().getBytes();
        System.arraycopy(I11L.ILil(bytes.length), 0, bArr, 2, 4);
        System.arraycopy(l.ILil(m2843lIiI()), 0, bArr, 6, 2);
        System.arraycopy(l.ILil(m2842L11I()), 0, bArr, 8, 2);
        System.arraycopy(bytes, 0, bArr, 10, bytes.length);
        this.f2113iILLL1.reset();
        this.f2113iILLL1.update(bArr);
        byte[] bArr2 = new byte[iI1I + 4];
        System.arraycopy(I11L.ILil(this.f2113iILLL1.getValue()), 0, bArr2, 0, 4);
        System.arraycopy(bArr, 0, bArr2, 4, iI1I);
        return bArr2;
    }

    public boolean Lil() {
        return m2845il().length() != 0;
    }

    public void LlLI1(boolean z) {
        this.f2114lLi1LL = z;
        this.f4593ILil = m2841Ll1(this.f4593ILil);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int m2841Ll1(int i) {
        return (i & 4095) | (Lil() ? 40960 : m2840ILl() ? 16384 : 32768);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m2842L11I() {
        return this.f2112IL;
    }

    public Object clone() {
        try {
            ILil iLil = (ILil) super.clone();
            iLil.f2113iILLL1 = new CRC32();
            return iLil;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int m2843lIiI() {
        return this.f4592I1I;
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2844llL1ii(int i) {
        this.f4593ILil = m2841Ll1(i);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: l丨Li1LL */
    public l mo2835lLi1LL() {
        return ILil();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public String m2845il() {
        return this.f4594Ilil;
    }
}
