package ILil.IL1Iii;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: OnBackPressedCallback.java */
/* loaded from: classes.dex */
public abstract class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f2722IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public CopyOnWriteArrayList<IL1Iii> f2723ILil = new CopyOnWriteArrayList<>();

    public ILil(boolean z) {
        this.f2722IL1Iii = z;
    }

    public final boolean I1I() {
        return this.f2722IL1Iii;
    }

    public void IL1Iii(IL1Iii iL1Iii) {
        this.f2723ILil.add(iL1Iii);
    }

    public abstract void ILil();

    public void Ilil(IL1Iii iL1Iii) {
        this.f2723ILil.remove(iL1Iii);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m624IL() {
        Iterator<IL1Iii> it = this.f2723ILil.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m625lLi1LL(boolean z) {
        this.f2722IL1Iii = z;
    }
}
