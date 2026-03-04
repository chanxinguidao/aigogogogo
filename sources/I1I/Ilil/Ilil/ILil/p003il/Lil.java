package I1I.Ilil.Ilil.ILil.p003il;

import I1I.IL1Iii;
import I1I.Ilil.Ilil.ILil.lLi1LL;
import com.google.android.flexbox.BuildConfig;

/* compiled from: StringEqualsFilter.java */
/* loaded from: classes.dex */
public class Lil extends iILLL1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public String f2667IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public InterfaceC0104il f2668ILil;

    public Lil(String str, InterfaceC0104il interfaceC0104il) {
        this.f2667IL1Iii = str;
        this.f2668ILil = interfaceC0104il;
    }

    @Override // I1I.Ilil.Ilil.ILil.p003il.iILLL1
    public boolean ILil(lLi1LL lli1ll) {
        String strIL1Iii = this.f2668ILil.IL1Iii(lli1ll);
        if (strIL1Iii == null) {
            strIL1Iii = BuildConfig.FLAVOR;
        }
        if (strIL1Iii != null) {
            return strIL1Iii.equals(this.f2667IL1Iii);
        }
        return false;
    }

    public String toString() {
        return this.f2668ILil.toString() + IL1Iii.IL1Iii(new byte[]{30, 71}, IL1Iii.IL1Iii(new byte[]{14, 84, 87, 85, 7, 9}, IL1Iii.IL1Iii(new byte[]{9, 8, 85, 80, 83, 86}, "194cef"))) + this.f2667IL1Iii + IL1Iii.IL1Iii(new byte[]{64, 77}, IL1Iii.IL1Iii(new byte[]{90, 84, 92, 82, 86, 90}, IL1Iii.IL1Iii(new byte[]{9, 81, 9, 80, 2, 6}, "1a0f0d")));
    }
}
