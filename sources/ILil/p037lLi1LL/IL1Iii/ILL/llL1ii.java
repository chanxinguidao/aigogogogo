package ILil.p037lLi1LL.IL1Iii.ILL;

import ILil.p037lLi1LL.IL1Iii.I1I;
import java.util.ArrayList;

/* compiled from: WidgetContainer.java */
/* renamed from: ILil.l丨Li1LL.IL1Iii.ILL.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii extends iILLL1 {
    public ArrayList<iILLL1> l1Lll = new ArrayList<>();

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: IIi丨丨I */
    public void mo1806IIiI() {
        this.l1Lll.clear();
        super.mo1806IIiI();
    }

    /* renamed from: iI1L1丨Ll */
    public void mo1811iI1L1Ll() {
        mo1862IillIi();
        ArrayList<iILLL1> arrayList = this.l1Lll;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iILLL1 iilll1 = this.l1Lll.get(i);
            if (iilll1 instanceof llL1ii) {
                ((llL1ii) iilll1).mo1811iI1L1Ll();
            }
        }
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: iI1i丨I */
    public void mo1839iI1iI(I1I i1i) {
        super.mo1839iI1iI(i1i);
        int size = this.l1Lll.size();
        for (int i = 0; i < size; i++) {
            this.l1Lll.get(i).mo1839iI1iI(i1i);
        }
    }

    /* renamed from: iLiLI丨, reason: contains not printable characters */
    public void m1881iLiLI(iILLL1 iilll1) {
        this.l1Lll.remove(iilll1);
        iilll1.m1840iIl1il(null);
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: lIIiIlL丨 */
    public void mo1851lIIiIlL(int i, int i2) {
        super.mo1851lIIiIlL(i, i2);
        int size = this.l1Lll.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.l1Lll.get(i3).mo1851lIIiIlL(m18711(), m1838LlLLL());
        }
    }

    public IiL lLIL1() {
        iILLL1 iilll1I11li1 = I11li1();
        IiL iiL = this instanceof IiL ? (IiL) this : null;
        while (iilll1I11li1 != null) {
            iILLL1 iilll1I11li12 = iilll1I11li1.I11li1();
            if (iilll1I11li1 instanceof IiL) {
                iiL = (IiL) iilll1I11li1;
            }
            iilll1I11li1 = iilll1I11li12;
        }
        return iiL;
    }

    /* renamed from: 丨ILI, reason: contains not printable characters */
    public void m1882ILI(iILLL1 iilll1) {
        this.l1Lll.add(iilll1);
        if (iilll1.I11li1() != null) {
            ((llL1ii) iilll1.I11li1()).m1881iLiLI(iilll1);
        }
        iilll1.m1840iIl1il(this);
    }

    @Override // ILil.p037lLi1LL.IL1Iii.ILL.iILLL1
    /* renamed from: 丨IillIi */
    public void mo1862IillIi() {
        super.mo1862IillIi();
        ArrayList<iILLL1> arrayList = this.l1Lll;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iILLL1 iilll1 = this.l1Lll.get(i);
            iilll1.mo1851lIIiIlL(LlLI1(), m1855llL1ii());
            if (!(iilll1 instanceof IiL)) {
                iilll1.mo1862IillIi();
            }
        }
    }

    /* renamed from: 丨ili丨, reason: contains not printable characters */
    public void m1883ili() {
        this.l1Lll.clear();
    }
}
