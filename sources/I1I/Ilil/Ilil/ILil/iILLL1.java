package I1I.Ilil.Ilil.ILil;

import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: UiObjectCollection.java */
/* renamed from: I1I.Ilil.Ilil.ILil.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 {

    /* renamed from: ILil, reason: collision with root package name */
    public static final iILLL1 f2651ILil = m549IL(Collections.emptyList());

    /* renamed from: IL1Iii, reason: collision with root package name */
    public List<lLi1LL> f2652IL1Iii;

    public iILLL1(List<lLi1LL> list) {
        this.f2652IL1Iii = list;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static iILLL1 m549IL(List<lLi1LL> list) {
        return new iILLL1(list);
    }

    public lLi1LL I1I(int i) {
        return this.f2652IL1Iii.get(i);
    }

    public final Bundle IL1Iii(ILil[] iLilArr) {
        Bundle bundle = new Bundle();
        for (ILil iLil : iLilArr) {
            iLil.IL1Iii(bundle);
        }
        return bundle;
    }

    public boolean ILil() {
        return m551lLi1LL() == 0;
    }

    public boolean Ilil(int i, ILil... iLilArr) {
        Bundle bundleIL1Iii = IL1Iii(iLilArr);
        Iterator<lLi1LL> it = this.f2652IL1Iii.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!it.next().i1(i, bundleIL1Iii)) {
                z = true;
            }
        }
        return !z;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL[] m550iILLL1() {
        List<lLi1LL> list = this.f2652IL1Iii;
        return (lLi1LL[]) list.toArray(new lLi1LL[list.size()]);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m551lLi1LL() {
        return this.f2652IL1Iii.size();
    }
}
