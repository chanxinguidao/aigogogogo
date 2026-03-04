package ILil.ILil.p013Ll1;

/* compiled from: TwilightCalculator.java */
/* renamed from: ILil.ILil.Ll丨1.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static IiL f391IL;

    /* renamed from: I1I, reason: collision with root package name */
    public int f2825I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public long f2826IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public long f2827ILil;

    public static IiL ILil() {
        if (f391IL == null) {
            f391IL = new IiL();
        }
        return f391IL;
    }

    public void IL1Iii(long j, double d, double d2) {
        double d3 = (0.01720197f * ((j - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(d3) * 0.03341960161924362d) + d3 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = Math.round((r3 - 9.0E-4f) - r9) + 9.0E-4f + ((-d2) / 360.0d) + (Math.sin(d3) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d4 = 0.01745329238474369d * d;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d4) * Math.sin(dAsin))) / (Math.cos(d4) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f2825I1I = 1;
            this.f2826IL1Iii = -1L;
            this.f2827ILil = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f2825I1I = 0;
                this.f2826IL1Iii = -1L;
                this.f2827ILil = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f2826IL1Iii = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f2827ILil = jRound;
            if (jRound >= j || this.f2826IL1Iii <= j) {
                this.f2825I1I = 1;
            } else {
                this.f2825I1I = 0;
            }
        }
    }
}
