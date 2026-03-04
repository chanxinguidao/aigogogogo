package Ilil;

import javax.annotation.Nullable;

/* compiled from: SegmentPool.java */
/* renamed from: Ilil.lI丨lii, reason: invalid class name */
/* loaded from: classes.dex */
public final class lIlii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    @Nullable
    public static llL1ii f3697IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static long f3698ILil;

    public static void IL1Iii(llL1ii lll1ii) {
        if (lll1ii.f1159lLi1LL != null || lll1ii.f1158iILLL1 != null) {
            throw new IllegalArgumentException();
        }
        if (lll1ii.f1157IL) {
            return;
        }
        synchronized (lIlii.class) {
            long j = f3698ILil;
            if (j + 8192 > 65536) {
                return;
            }
            f3698ILil = j + 8192;
            lll1ii.f1159lLi1LL = f3697IL1Iii;
            lll1ii.f3699I1I = 0;
            lll1ii.f3701ILil = 0;
            f3697IL1Iii = lll1ii;
        }
    }

    public static llL1ii ILil() {
        synchronized (lIlii.class) {
            llL1ii lll1ii = f3697IL1Iii;
            if (lll1ii == null) {
                return new llL1ii();
            }
            f3697IL1Iii = lll1ii.f1159lLi1LL;
            lll1ii.f1159lLi1LL = null;
            f3698ILil -= 8192;
            return lll1ii;
        }
    }
}
