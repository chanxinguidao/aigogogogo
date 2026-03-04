package p043lLi1LL.IL1Iii.ILil.IL1Iii;

/* compiled from: UnrecognizedExtraField.java */
/* renamed from: l丨Li1LL.IL1Iii.ILil.IL1Iii.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0164ILl implements I1I {

    /* renamed from: I1I, reason: collision with root package name */
    public byte[] f4595I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public l f4596ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public byte[] f2115IL;

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public void I1I(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        m2848il(bArr2);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l IL1Iii() {
        return this.f4596ILil;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public l ILil() {
        return new l(this.f4595I1I.length);
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    public byte[] Ilil() {
        byte[] bArr = this.f2115IL;
        return bArr != null ? C1.ILil(bArr) : mo2834IL();
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: I丨L */
    public byte[] mo2834IL() {
        return C1.ILil(this.f4595I1I);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m2846IiL(byte[] bArr) {
        this.f2115IL = C1.ILil(bArr);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m2847L11I(l lVar) {
        this.f4596ILil = lVar;
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I1I
    /* renamed from: iI丨LLL1 */
    public void mo2836iILLL1(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        m2846IiL(bArr2);
        if (this.f4595I1I == null) {
            m2848il(bArr2);
        }
    }

    @Override // p043lLi1LL.IL1Iii.ILil.IL1Iii.I11li1
    /* renamed from: l丨Li1LL */
    public l mo2835lLi1LL() {
        byte[] bArr = this.f2115IL;
        return bArr != null ? new l(bArr.length) : ILil();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m2848il(byte[] bArr) {
        this.f4595I1I = C1.ILil(bArr);
    }
}
