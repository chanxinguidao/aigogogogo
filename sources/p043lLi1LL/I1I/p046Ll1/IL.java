package p043lLi1LL.I1I.p046Ll1;

import p043lLi1LL.I1I.p047L11I.I1I;
import p043lLi1LL.I1I.p050il.lLi1LL;

/* compiled from: ControlFrame.java */
/* renamed from: l丨Li1LL.I1I.Ll丨1.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class IL extends IiL {
    public IL(I1I i1i) {
        super(i1i);
    }

    @Override // p043lLi1LL.I1I.p046Ll1.IiL
    /* renamed from: I丨iL */
    public void mo2809IiL() throws p043lLi1LL.I1I.p050il.I1I {
        if (!Ilil()) {
            throw new lLi1LL("Control frame cant have fin==false set");
        }
        if (IL1Iii()) {
            throw new lLi1LL("Control frame cant have rsv1==true set");
        }
        if (ILil()) {
            throw new lLi1LL("Control frame cant have rsv2==true set");
        }
        if (mo2816IL()) {
            throw new lLi1LL("Control frame cant have rsv3==true set");
        }
    }
}
