package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.ILL.lLi1LL;
import java.util.ArrayList;

/* compiled from: Snapshot.java */
/* loaded from: classes.dex */
public class LlLI1 {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3597I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public int f3598IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3599ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public ArrayList<IL1Iii> f3600Ilil = new ArrayList<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f991IL;

    /* compiled from: Snapshot.java */
    public static class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3601I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public lLi1LL f3602IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public lLi1LL f3603ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3604Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public lLi1LL.I1I f992IL;

        public IL1Iii(lLi1LL lli1ll) {
            this.f3602IL1Iii = lli1ll;
            this.f3603ILil = lli1ll.m1888L11I();
            this.f3601I1I = lli1ll.m1885IL();
            this.f992IL = lli1ll.m1886IiL();
            this.f3604Ilil = lli1ll.I1I();
        }

        public void IL1Iii(iILLL1 iilll1) {
            iilll1.mo1828IiL(this.f3602IL1Iii.m1892il()).ILil(this.f3603ILil, this.f3601I1I, this.f992IL, this.f3604Ilil);
        }

        public void ILil(iILLL1 iilll1) {
            lLi1LL lli1llMo1828IiL = iilll1.mo1828IiL(this.f3602IL1Iii.m1892il());
            this.f3602IL1Iii = lli1llMo1828IiL;
            if (lli1llMo1828IiL != null) {
                this.f3603ILil = lli1llMo1828IiL.m1888L11I();
                this.f3601I1I = this.f3602IL1Iii.m1885IL();
                this.f992IL = this.f3602IL1Iii.m1886IiL();
                this.f3604Ilil = this.f3602IL1Iii.I1I();
                return;
            }
            this.f3603ILil = null;
            this.f3601I1I = 0;
            this.f992IL = lLi1LL.I1I.STRONG;
            this.f3604Ilil = 0;
        }
    }

    public LlLI1(iILLL1 iilll1) {
        this.f3598IL1Iii = iilll1.llI();
        this.f3599ILil = iilll1.m1850l1IIi1();
        this.f3597I1I = iilll1.m1830L111();
        this.f991IL = iilll1.m1854lIlii();
        ArrayList<lLi1LL> arrayListMo1837L11I = iilll1.mo1837L11I();
        int size = arrayListMo1837L11I.size();
        for (int i = 0; i < size; i++) {
            this.f3600Ilil.add(new IL1Iii(arrayListMo1837L11I.get(i)));
        }
    }

    public void IL1Iii(iILLL1 iilll1) {
        iilll1.LIlLi(this.f3598IL1Iii);
        iilll1.lI1I1(this.f3599ILil);
        iilll1.ILI1Ll(this.f3597I1I);
        iilll1.iI(this.f991IL);
        int size = this.f3600Ilil.size();
        for (int i = 0; i < size; i++) {
            this.f3600Ilil.get(i).IL1Iii(iilll1);
        }
    }

    public void ILil(iILLL1 iilll1) {
        this.f3598IL1Iii = iilll1.llI();
        this.f3599ILil = iilll1.m1850l1IIi1();
        this.f3597I1I = iilll1.m1830L111();
        this.f991IL = iilll1.m1854lIlii();
        int size = this.f3600Ilil.size();
        for (int i = 0; i < size; i++) {
            this.f3600Ilil.get(i).ILil(iilll1);
        }
    }
}
