package p043lLi1LL.IL1Iii.ILil.IL1Iii;

import java.util.zip.ZipException;

/* compiled from: AbstractUnicodeExtraField.java */
/* loaded from: classes.dex */
public abstract class IL1Iii implements I11li1 {

    /* renamed from: I1I, reason: collision with root package name */
    public byte[] f4589I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public long f4590ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public byte[] f2110IL;

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public void I1I(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b = bArr[i];
        if (b != 1) {
            throw new ZipException("Unsupported version [" + ((int) b) + "] for UniCode path extra data.");
        }
        this.f4590ILil = I11L.Ilil(bArr, i + 1);
        int i3 = i2 - 5;
        byte[] bArr2 = new byte[i3];
        this.f4589I1I = bArr2;
        System.arraycopy(bArr, i + 5, bArr2, 0, i3);
        this.f2110IL = null;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l ILil() {
        return mo2835lLi1LL();
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public byte[] Ilil() {
        if (this.f2110IL == null) {
            m2837IiL();
        }
        byte[] bArr = this.f2110IL;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: I丨L */
    public byte[] mo2834IL() {
        return Ilil();
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m2837IiL() {
        byte[] bArr = this.f4589I1I;
        if (bArr == null) {
            return;
        }
        byte[] bArr2 = new byte[bArr.length + 5];
        this.f2110IL = bArr2;
        bArr2[0] = 1;
        System.arraycopy(I11L.ILil(this.f4590ILil), 0, this.f2110IL, 1, 4);
        byte[] bArr3 = this.f4589I1I;
        System.arraycopy(bArr3, 0, this.f2110IL, 5, bArr3.length);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long m2838L11I() {
        return this.f4590ILil;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: l丨Li1LL */
    public l mo2835lLi1LL() {
        if (this.f2110IL == null) {
            m2837IiL();
        }
        return new l(this.f2110IL.length);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public byte[] m2839il() {
        byte[] bArr = this.f4589I1I;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
