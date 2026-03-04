package ILil.p037lLi1LL.IL1Iii.ILL;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ResolutionNode.java */
/* loaded from: classes.dex */
public class Lil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public HashSet<Lil> f3595IL1Iii = new HashSet<>(2);

    /* renamed from: ILil, reason: collision with root package name */
    public int f3596ILil = 0;

    public void I1I() {
        this.f3596ILil = 0;
        Iterator<Lil> it = this.f3595IL1Iii.iterator();
        while (it.hasNext()) {
            it.next().I1I();
        }
    }

    public void IL1Iii(Lil lil) {
        this.f3595IL1Iii.add(lil);
    }

    public void ILil() {
        this.f3596ILil = 1;
        Iterator<Lil> it = this.f3595IL1Iii.iterator();
        while (it.hasNext()) {
            it.next().mo1819lLi1LL();
        }
    }

    public void Ilil() {
        this.f3596ILil = 0;
        this.f3595IL1Iii.clear();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1818IL() {
        return this.f3596ILil == 1;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo1819lLi1LL() {
    }
}
