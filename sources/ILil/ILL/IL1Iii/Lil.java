package ILil.ILL.IL1Iii;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.L11I;

/* compiled from: FragmentViewLifecycleOwner.java */
/* loaded from: classes.dex */
public class Lil implements IiL {

    /* renamed from: ILil, reason: collision with root package name */
    public L11I f2743ILil = null;

    public void I1I() {
        if (this.f2743ILil == null) {
            this.f2743ILil = new L11I(this);
        }
    }

    public void IL1Iii(IL.IL1Iii iL1Iii) {
        this.f2743ILil.m1706L11I(iL1Iii);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m685IL() {
        return this.f2743ILil != null;
    }

    @Override // ILil.p034lIiI.IiL
    public IL getLifecycle() {
        I1I();
        return this.f2743ILil;
    }
}
