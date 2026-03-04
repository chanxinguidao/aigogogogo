package p043lLi1LL.ILil.IL1Iii;

import java.lang.reflect.InvocationTargetException;

/* compiled from: AsyncPoster.java */
/* loaded from: classes.dex */
public class IL1Iii implements Runnable, lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public final I1I f4654I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Ll1 f4655ILil = new Ll1();

    public IL1Iii(I1I i1i) {
        this.f4654I1I = i1i;
    }

    @Override // p043lLi1LL.ILil.IL1Iii.lIiI
    public void IL1Iii(lIlii lilii, Object obj) {
        this.f4655ILil.IL1Iii(ILL.IL1Iii(lilii, obj));
        this.f4654I1I.m2889IL().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ILL illILil = this.f4655ILil.ILil();
        if (illILil == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f4654I1I.m2893iILLL1(illILil);
    }
}
