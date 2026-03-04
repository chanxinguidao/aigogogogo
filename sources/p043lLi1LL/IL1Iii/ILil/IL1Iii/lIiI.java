package p043lLi1LL.IL1Iii.ILil.IL1Iii;

/* compiled from: UnparseableExtraFieldData.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIiI implements I1I {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final l f2128IL = new l(44225);

    /* renamed from: I1I, reason: collision with root package name */
    public byte[] f4620I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public byte[] f4621ILil;

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public void I1I(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f4621ILil = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l IL1Iii() {
        return f2128IL;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l ILil() {
        byte[] bArr = this.f4621ILil;
        return new l(bArr == null ? 0 : bArr.length);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public byte[] Ilil() {
        byte[] bArr = this.f4620I1I;
        return bArr == null ? mo2834IL() : C1.ILil(bArr);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: I丨L */
    public byte[] mo2834IL() {
        return C1.ILil(this.f4621ILil);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I1I
    /* renamed from: iI丨LLL1 */
    public void mo2836iILLL1(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.f4620I1I = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        if (this.f4621ILil == null) {
            I1I(bArr, i, i2);
        }
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: l丨Li1LL */
    public l mo2835lLi1LL() {
        byte[] bArr = this.f4620I1I;
        return bArr == null ? ILil() : new l(bArr.length);
    }
}
