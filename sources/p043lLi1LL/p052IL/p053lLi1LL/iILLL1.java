package p043lLi1LL.p052IL.p053lLi1LL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p043lLi1LL.p052IL.IL1Iii;
import p043lLi1LL.p052IL.ILil;
import p043lLi1LL.p052IL.Ilil.IL;

/* compiled from: SubstituteLoggerFactory.java */
/* renamed from: l丨Li1LL.I丨L.l丨Li1LL.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 implements IL1Iii {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f4705IL1Iii = false;

    /* renamed from: ILil, reason: collision with root package name */
    public final Map<String, lLi1LL> f4706ILil = new HashMap();

    /* renamed from: I1I, reason: collision with root package name */
    public final LinkedBlockingQueue<IL> f4704I1I = new LinkedBlockingQueue<>();

    public LinkedBlockingQueue<IL> I1I() {
        return this.f4704I1I;
    }

    @Override // p043lLi1LL.p052IL.IL1Iii
    public synchronized ILil IL1Iii(String str) {
        lLi1LL lli1ll;
        lli1ll = this.f4706ILil.get(str);
        if (lli1ll == null) {
            lli1ll = new lLi1LL(str, this.f4704I1I, this.f4705IL1Iii);
            this.f4706ILil.put(str, lli1ll);
        }
        return lli1ll;
    }

    public void ILil() {
        this.f4706ILil.clear();
        this.f4704I1I.clear();
    }

    public void Ilil() {
        this.f4705IL1Iii = true;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public List<lLi1LL> m2923IL() {
        return new ArrayList(this.f4706ILil.values());
    }
}
