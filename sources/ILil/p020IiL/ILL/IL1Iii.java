package ILil.p020IiL.ILL;

import ILil.p020IiL.p026lIiI.L11I;
import android.util.Base64;
import java.util.List;

/* compiled from: FontRequest.java */
/* loaded from: classes.dex */
public final class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public final String f3116I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f3117IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f3118ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f3119Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final List<List<byte[]>> f690IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f691lLi1LL;

    public IL1Iii(String str, String str2, String str3, List<List<byte[]>> list) {
        L11I.m1492IL(str);
        String str4 = str;
        this.f3117IL1Iii = str4;
        L11I.m1492IL(str2);
        String str5 = str2;
        this.f3118ILil = str5;
        L11I.m1492IL(str3);
        String str6 = str3;
        this.f3116I1I = str6;
        L11I.m1492IL(list);
        this.f690IL = list;
        this.f3119Ilil = 0;
        this.f691lLi1LL = str4 + "-" + str5 + "-" + str6;
    }

    public String I1I() {
        return this.f691lLi1LL;
    }

    public List<List<byte[]>> IL1Iii() {
        return this.f690IL;
    }

    public int ILil() {
        return this.f3119Ilil;
    }

    public String Ilil() {
        return this.f3118ILil;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public String m1202IL() {
        return this.f3117IL1Iii;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m1203lLi1LL() {
        return this.f3116I1I;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3117IL1Iii + ", mProviderPackage: " + this.f3118ILil + ", mQuery: " + this.f3116I1I + ", mCertificates:");
        for (int i = 0; i < this.f690IL.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f690IL.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f3119Ilil);
        return sb.toString();
    }
}
