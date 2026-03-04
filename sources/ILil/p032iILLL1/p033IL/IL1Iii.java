package ILil.p032iILLL1.p033IL;

import ILil.Ilil.lIlii;
import ILil.p020IiL.p026lIiI.iILLL1;
import ILil.p020IiL.p026lIiI.lLi1LL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: DirectedAcyclicGraph.java */
/* loaded from: classes.dex */
public final class IL1Iii<T> {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL<ArrayList<T>> f3436IL1Iii = new iILLL1(10);

    /* renamed from: ILil, reason: collision with root package name */
    public final lIlii<T, ArrayList<T>> f3437ILil = new lIlii<>();

    /* renamed from: I1I, reason: collision with root package name */
    public final ArrayList<T> f3435I1I = new ArrayList<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public final HashSet<T> f877IL = new HashSet<>();

    public void I1I() {
        int size = this.f3437ILil.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM1164lIiI = this.f3437ILil.m1164lIiI(i);
            if (arrayListM1164lIiI != null) {
                ILL(arrayListM1164lIiI);
            }
        }
        this.f3437ILil.clear();
    }

    public void IL1Iii(T t, T t2) {
        if (!this.f3437ILil.containsKey(t) || !this.f3437ILil.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListM1691lLi1LL = this.f3437ILil.get(t);
        if (arrayListM1691lLi1LL == null) {
            arrayListM1691lLi1LL = m1691lLi1LL();
            this.f3437ILil.put(t, arrayListM1691lLi1LL);
        }
        arrayListM1691lLi1LL.add(t2);
    }

    public final void ILL(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f3436IL1Iii.IL1Iii(arrayList);
    }

    public void ILil(T t) {
        if (this.f3437ILil.containsKey(t)) {
            return;
        }
        this.f3437ILil.put(t, null);
    }

    public final void Ilil(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.f3437ILil.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                Ilil(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m1687IL(T t) {
        return this.f3437ILil.containsKey(t);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public List<T> m1688IiL(T t) {
        int size = this.f3437ILil.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM1164lIiI = this.f3437ILil.m1164lIiI(i);
            if (arrayListM1164lIiI != null && arrayListM1164lIiI.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f3437ILil.m1162L11I(i));
            }
        }
        return arrayList;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ArrayList<T> m1689L11I() {
        this.f3435I1I.clear();
        this.f877IL.clear();
        int size = this.f3437ILil.size();
        for (int i = 0; i < size; i++) {
            Ilil(this.f3437ILil.m1162L11I(i), this.f3435I1I, this.f877IL);
        }
        return this.f3435I1I;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m1690iILLL1(T t) {
        return this.f3437ILil.get(t);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ArrayList<T> m1691lLi1LL() {
        ArrayList<T> arrayListILil = this.f3436IL1Iii.ILil();
        return arrayListILil == null ? new ArrayList<>() : arrayListILil;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean m1692il(T t) {
        int size = this.f3437ILil.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM1164lIiI = this.f3437ILil.m1164lIiI(i);
            if (arrayListM1164lIiI != null && arrayListM1164lIiI.contains(t)) {
                return true;
            }
        }
        return false;
    }
}
