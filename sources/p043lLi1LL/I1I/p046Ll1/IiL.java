package p043lLi1LL.I1I.p046Ll1;

import java.nio.ByteBuffer;
import p043lLi1LL.I1I.LlLI1.ILil;
import p043lLi1LL.I1I.p047L11I.I1I;

/* compiled from: FramedataImpl1.java */
/* renamed from: l丨Li1LL.I1I.Ll丨1.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IiL implements iILLL1 {

    /* renamed from: ILil, reason: collision with root package name */
    public I1I f4568ILil;

    /* renamed from: I1I, reason: collision with root package name */
    public ByteBuffer f4566I1I = ILil.IL1Iii();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f4567IL1Iii = true;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f2104IL = false;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4569Ilil = false;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f2106lLi1LL = false;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f2105iILLL1 = false;

    /* compiled from: FramedataImpl1.java */
    /* renamed from: l丨Li1LL.I1I.Ll丨1.I丨iL$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f4570IL1Iii;

        static {
            int[] iArr = new int[I1I.values().length];
            f4570IL1Iii = iArr;
            try {
                iArr[I1I.PING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4570IL1Iii[I1I.PONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4570IL1Iii[I1I.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4570IL1Iii[I1I.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4570IL1Iii[I1I.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4570IL1Iii[I1I.CONTINUOUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public IiL(I1I i1i) {
        this.f4568ILil = i1i;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static IiL m2814iILLL1(I1I i1i) {
        if (i1i == null) {
            throw new IllegalArgumentException("Supplied opcode cannot be null");
        }
        switch (IL1Iii.f4570IL1Iii[i1i.ordinal()]) {
            case 1:
                return new L11I();
            case 2:
                return new C0161il();
            case 3:
                return new ILL();
            case 4:
                return new p043lLi1LL.I1I.p046Ll1.IL1Iii();
            case 5:
                return new ILil();
            case 6:
                return new I1I();
            default:
                throw new IllegalArgumentException("Supplied opcode is invalid");
        }
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    public I1I I1I() {
        return this.f4568ILil;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    public boolean IL1Iii() {
        return this.f4569Ilil;
    }

    public void ILL(boolean z) {
        this.f4569Ilil = z;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    public boolean ILil() {
        return this.f2106lLi1LL;
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2815ILl(boolean z) {
        this.f2104IL = z;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    public boolean Ilil() {
        return this.f4567IL1Iii;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean mo2816IL() {
        return this.f2105iILLL1;
    }

    /* renamed from: I丨iL */
    public abstract void mo2809IiL() throws p043lLi1LL.I1I.p050il.I1I;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m2817Ll1(boolean z) {
        this.f2106lLi1LL = z;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m2818L11I(boolean z) {
        this.f4567IL1Iii = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IiL iiL = (IiL) obj;
        if (this.f4567IL1Iii != iiL.f4567IL1Iii || this.f2104IL != iiL.f2104IL || this.f4569Ilil != iiL.f4569Ilil || this.f2106lLi1LL != iiL.f2106lLi1LL || this.f2105iILLL1 != iiL.f2105iILLL1 || this.f4568ILil != iiL.f4568ILil) {
            return false;
        }
        ByteBuffer byteBuffer = this.f4566I1I;
        ByteBuffer byteBuffer2 = iiL.f4566I1I;
        return byteBuffer != null ? byteBuffer.equals(byteBuffer2) : byteBuffer2 == null;
    }

    public int hashCode() {
        int iHashCode = (((this.f4567IL1Iii ? 1 : 0) * 31) + this.f4568ILil.hashCode()) * 31;
        ByteBuffer byteBuffer = this.f4566I1I;
        return ((((((((iHashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.f2104IL ? 1 : 0)) * 31) + (this.f4569Ilil ? 1 : 0)) * 31) + (this.f2106lLi1LL ? 1 : 0)) * 31) + (this.f2105iILLL1 ? 1 : 0);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2819lIiI(boolean z) {
        this.f2105iILLL1 = z;
    }

    @Override // p043lLi1LL.I1I.p046Ll1.iILLL1
    /* renamed from: l丨Li1LL */
    public ByteBuffer mo2812lLi1LL() {
        return this.f4566I1I;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Framedata{ optcode:");
        sb.append(I1I());
        sb.append(", fin:");
        sb.append(Ilil());
        sb.append(", rsv1:");
        sb.append(IL1Iii());
        sb.append(", rsv2:");
        sb.append(ILil());
        sb.append(", rsv3:");
        sb.append(mo2816IL());
        sb.append(", payloadlength:[pos:");
        sb.append(this.f4566I1I.position());
        sb.append(", len:");
        sb.append(this.f4566I1I.remaining());
        sb.append("], payload:");
        sb.append(this.f4566I1I.remaining() > 1000 ? "(too big to display)" : new String(this.f4566I1I.array()));
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: 丨il */
    public void mo2813il(ByteBuffer byteBuffer) {
        this.f4566I1I = byteBuffer;
    }
}
