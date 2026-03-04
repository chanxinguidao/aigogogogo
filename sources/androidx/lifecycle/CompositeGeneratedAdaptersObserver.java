package androidx.lifecycle;

import ILil.p034lIiI.I1I;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.Ll1;
import ILil.p034lIiI.lLi1LL;

/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final I1I[] f4132IL1Iii;

    public CompositeGeneratedAdaptersObserver(I1I[] i1iArr) {
        this.f4132IL1Iii = i1iArr;
    }

    @Override // ILil.p034lIiI.lLi1LL
    public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
        Ll1 ll1 = new Ll1();
        for (I1I i1i : this.f4132IL1Iii) {
            i1i.IL1Iii(iiL, iL1Iii, false, ll1);
        }
        for (I1I i1i2 : this.f4132IL1Iii) {
            i1i2.IL1Iii(iiL, iL1Iii, true, ll1);
        }
    }
}
