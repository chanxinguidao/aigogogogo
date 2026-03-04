package p043lLi1LL.ILil.IL1Iii;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PendingPost.java */
/* loaded from: classes.dex */
public final class ILL {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final List<ILL> f2152IL = new ArrayList();

    /* renamed from: I1I, reason: collision with root package name */
    public ILL f4656I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Object f4657IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public lIlii f4658ILil;

    public ILL(Object obj, lIlii lilii) {
        this.f4657IL1Iii = obj;
        this.f4658ILil = lilii;
    }

    public static ILL IL1Iii(lIlii lilii, Object obj) {
        List<ILL> list = f2152IL;
        synchronized (list) {
            int size = list.size();
            if (size <= 0) {
                return new ILL(obj, lilii);
            }
            ILL illRemove = list.remove(size - 1);
            illRemove.f4657IL1Iii = obj;
            illRemove.f4658ILil = lilii;
            illRemove.f4656I1I = null;
            return illRemove;
        }
    }

    public static void ILil(ILL ill) {
        ill.f4657IL1Iii = null;
        ill.f4658ILil = null;
        ill.f4656I1I = null;
        List<ILL> list = f2152IL;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(ill);
            }
        }
    }
}
