package androidx.lifecycle;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.IL1Iii;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object f4145IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final IL1Iii.C0061IL1Iii f4146ILil;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f4145IL1Iii = obj;
        this.f4146ILil = IL1Iii.f3440I1I.I1I(obj.getClass());
    }

    @Override // ILil.p034lIiI.lLi1LL
    public void I1I(IiL iiL, IL.IL1Iii iL1Iii) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f4146ILil.IL1Iii(iiL, iL1Iii, this.f4145IL1Iii);
    }
}
