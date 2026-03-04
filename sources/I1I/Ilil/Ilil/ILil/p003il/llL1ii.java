package I1I.Ilil.Ilil.ILil.p003il;

import I1I.IL1Iii;
import I1I.Ilil.Ilil.ILil.lLi1LL;
import com.google.android.flexbox.BuildConfig;

/* compiled from: StringStartsWithFilter.java */
/* renamed from: I1I.Ilil.Ilil.ILil.丨il.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii extends iILLL1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f2678IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final InterfaceC0104il f2679ILil;

    public llL1ii(String str, InterfaceC0104il interfaceC0104il) {
        this.f2678IL1Iii = str;
        this.f2679ILil = interfaceC0104il;
    }

    @Override // I1I.Ilil.Ilil.ILil.p003il.iILLL1
    public boolean ILil(lLi1LL lli1ll) {
        String strIL1Iii = this.f2679ILil.IL1Iii(lli1ll);
        if (strIL1Iii == null) {
            strIL1Iii = BuildConfig.FLAVOR;
        }
        return strIL1Iii != null && strIL1Iii.startsWith(this.f2678IL1Iii);
    }

    public String toString() {
        return this.f2679ILil.toString() + IL1Iii.IL1Iii(new byte[]{55, 77, 81, 71, 69, 66, 51, 80, 68, 93, 25, 19}, IL1Iii.IL1Iii(new byte[]{84, 8, 6, 84, 0, 83}, IL1Iii.IL1Iii(new byte[]{86, 2, 2, 4, 4, 86}, "f34e54"))) + this.f2678IL1Iii + IL1Iii.IL1Iii(new byte[]{70, 24}, IL1Iii.IL1Iii(new byte[]{80, 3, 80, 7, 9, 2}, IL1Iii.IL1Iii(new byte[]{81, 80, 80, 5, 1, 4}, "eba103")));
    }
}
