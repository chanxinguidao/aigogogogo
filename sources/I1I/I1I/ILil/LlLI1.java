package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.content.Context;

/* compiled from: EngineManager.java */
/* loaded from: classes.dex */
public class LlLI1 {

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final LlLI1 f43lLi1LL = new LlLI1();

    /* renamed from: I1I, reason: collision with root package name */
    public I11li1 f2265I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public lliiI1 f2266IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public IL f2267ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public LLL f2268Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public iIilII1 f44IL;

    /* compiled from: EngineManager.java */
    public enum IL1Iii {
        ROOT,
        ACC,
        HANDLE
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static LlLI1 m87IL() {
        return f43lLi1LL;
    }

    public synchronized C1 I1I(Context context) {
        IL1Iii iL1IiiM328ili11 = lIlii.m328ili11(context);
        if (iL1IiiM328ili11 == IL1Iii.ROOT) {
            return Ilil();
        }
        if (iL1IiiM328ili11 == IL1Iii.ACC) {
            return IL1Iii();
        }
        return ILil();
    }

    public synchronized C1 IL1Iii() {
        if (this.f2267ILil == null) {
            this.f2267ILil = new IL();
        }
        return this.f2267ILil;
    }

    public synchronized C1 ILil() {
        if (this.f2265I1I == null) {
            this.f2265I1I = new I11li1();
        }
        return this.f2265I1I;
    }

    public synchronized C1 Ilil() {
        if (this.f2266IL1Iii == null) {
            this.f2266IL1Iii = new lliiI1();
        }
        return this.f2266IL1Iii;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized LLL m88iILLL1() {
        if (this.f2268Ilil == null) {
            this.f2268Ilil = LLL.ILL();
        }
        return this.f2268Ilil;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized C1 m89lLi1LL() {
        if (this.f44IL == null) {
            this.f44IL = iIilII1.LLL();
        }
        return this.f44IL;
    }
}
