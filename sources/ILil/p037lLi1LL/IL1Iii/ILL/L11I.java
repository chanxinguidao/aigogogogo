package ILil.p037lLi1LL.IL1Iii.ILL;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: ConstraintWidgetGroup.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public int f3606I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public List<iILLL1> f3607IL1Iii;
    public List<iILLL1> ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public int f3608ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int[] f3609Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f993IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public HashSet<iILLL1> f994IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public HashSet<iILLL1> f995L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public List<iILLL1> f996iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public List<iILLL1> f997lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public List<iILLL1> f998il;

    public L11I(List<iILLL1> list) {
        this.f3608ILil = -1;
        this.f3606I1I = -1;
        this.f993IL = false;
        this.f3609Ilil = new int[]{-1, -1};
        this.f997lLi1LL = new ArrayList();
        this.f996iILLL1 = new ArrayList();
        this.f994IiL = new HashSet<>();
        this.f995L11I = new HashSet<>();
        this.f998il = new ArrayList();
        this.ILL = new ArrayList();
        this.f3607IL1Iii = list;
    }

    public Set<iILLL1> I1I(int i) {
        if (i == 0) {
            return this.f994IiL;
        }
        if (i == 1) {
            return this.f995L11I;
        }
        return null;
    }

    public void IL1Iii(iILLL1 iilll1, int i) {
        if (i == 0) {
            this.f994IiL.add(iilll1);
        } else if (i == 1) {
            this.f995L11I.add(iilll1);
        }
    }

    public List<iILLL1> ILil(int i) {
        if (i == 0) {
            return this.f997lLi1LL;
        }
        if (i == 1) {
            return this.f996iILLL1;
        }
        return null;
    }

    public final void Ilil(ArrayList<iILLL1> arrayList, iILLL1 iilll1) {
        if (iilll1.f1003I) {
            return;
        }
        arrayList.add(iilll1);
        iilll1.f1003I = true;
        if (iilll1.m1832LIll()) {
            return;
        }
        if (iilll1 instanceof ILL) {
            ILL ill = (ILL) iilll1;
            int i = ill.I1IILIIL;
            for (int i2 = 0; i2 < i; i2++) {
                Ilil(arrayList, ill.l1Lll[i2]);
            }
        }
        int length = iilll1.f1016LlLLL.length;
        for (int i3 = 0; i3 < length; i3++) {
            lLi1LL lli1ll = iilll1.f1016LlLLL[i3].f1048IL;
            if (lli1ll != null) {
                iILLL1 iilll12 = lli1ll.f3621ILil;
                if (lli1ll != null && iilll12 != iilll1.I11li1()) {
                    Ilil(arrayList, iilll12);
                }
            }
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public List<iILLL1> m1821IL() {
        if (!this.f998il.isEmpty()) {
            return this.f998il;
        }
        int size = this.f3607IL1Iii.size();
        for (int i = 0; i < size; i++) {
            iILLL1 iilll1 = this.f3607IL1Iii.get(i);
            if (!iilll1.iI) {
                Ilil((ArrayList) this.f998il, iilll1);
            }
        }
        this.ILL.clear();
        this.ILL.addAll(this.f3607IL1Iii);
        this.ILL.removeAll(this.f998il);
        return this.f998il;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1822iILLL1() {
        int size = this.ILL.size();
        for (int i = 0; i < size; i++) {
            m1823lLi1LL(this.ILL.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1823lLi1LL(ILil.p037lLi1LL.IL1Iii.ILL.iILLL1 r7) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p037lLi1LL.IL1Iii.ILL.L11I.m1823lLi1LL(ILil.l丨Li1LL.IL1Iii.ILL.iI丨LLL1):void");
    }

    public L11I(List<iILLL1> list, boolean z) {
        this.f3608ILil = -1;
        this.f3606I1I = -1;
        this.f993IL = false;
        this.f3609Ilil = new int[]{-1, -1};
        this.f997lLi1LL = new ArrayList();
        this.f996iILLL1 = new ArrayList();
        this.f994IiL = new HashSet<>();
        this.f995L11I = new HashSet<>();
        this.f998il = new ArrayList();
        this.ILL = new ArrayList();
        this.f3607IL1Iii = list;
        this.f993IL = z;
    }
}
