package p043lLi1LL.I1I.p049lIiI;

import com.google.android.flexbox.BuildConfig;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: HandshakedataImpl1.java */
/* renamed from: l丨Li1LL.I1I.lIi丨I.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL implements I1I {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public byte[] f4579IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public TreeMap<String, String> f4580ILil = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // p043lLi1LL.I1I.p049lIiI.I1I
    public void I1I(String str, String str2) {
        this.f4580ILil.put(str, str2);
    }

    @Override // p043lLi1LL.I1I.p049lIiI.iILLL1
    public Iterator<String> ILil() {
        return Collections.unmodifiableSet(this.f4580ILil.keySet()).iterator();
    }

    @Override // p043lLi1LL.I1I.p049lIiI.iILLL1
    public boolean Ilil(String str) {
        return this.f4580ILil.containsKey(str);
    }

    @Override // p043lLi1LL.I1I.p049lIiI.iILLL1
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String mo2821L11I(String str) {
        String str2 = this.f4580ILil.get(str);
        return str2 == null ? BuildConfig.FLAVOR : str2;
    }

    @Override // p043lLi1LL.I1I.p049lIiI.iILLL1
    public byte[] getContent() {
        return this.f4579IL1Iii;
    }
}
