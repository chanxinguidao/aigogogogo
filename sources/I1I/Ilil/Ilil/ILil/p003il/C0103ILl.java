package I1I.Ilil.Ilil.ILil.p003il;

import I1I.IL1Iii;
import I1I.Ilil.Ilil.ILil.lLi1LL;
import com.google.android.flexbox.BuildConfig;

/* compiled from: StringEndsWithFilter.java */
/* renamed from: I1I.Ilil.Ilil.ILil.丨il.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0103ILl extends iILLL1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f2664IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final InterfaceC0104il f2665ILil;

    public C0103ILl(String str, InterfaceC0104il interfaceC0104il) {
        this.f2664IL1Iii = str;
        this.f2665ILil = interfaceC0104il;
    }

    @Override // I1I.Ilil.Ilil.ILil.p003il.iILLL1
    public boolean ILil(lLi1LL lli1ll) {
        String strIL1Iii = this.f2665ILil.IL1Iii(lli1ll);
        if (strIL1Iii == null) {
            strIL1Iii = BuildConfig.FLAVOR;
        }
        return strIL1Iii != null && strIL1Iii.endsWith(this.f2664IL1Iii);
    }

    public String toString() {
        return this.f2665ILil.toString() + IL1Iii.IL1Iii(new byte[]{114, 91, 6, 18, 110, 10, 67, 93, 74, 67}, IL1Iii.IL1Iii(new byte[]{15, 83, 80, 7, 15, 82}, IL1Iii.IL1Iii(new byte[]{13, 82, 7, 2, 83, 83}, "545deb"))) + this.f2664IL1Iii + IL1Iii.IL1Iii(new byte[]{71, 29}, IL1Iii.IL1Iii(new byte[]{4, 85, 87, 1, 9, 85}, IL1Iii.IL1Iii(new byte[]{85, 85, 5, 84, 7, 6}, "44d175")));
    }
}
