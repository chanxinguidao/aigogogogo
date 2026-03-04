package androidx.viewpager2.adapter;

import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;
import android.os.Handler;

/* loaded from: classes.dex */
public class FragmentStateAdapter$5 implements lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Handler f4344IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Runnable f4345ILil;

    @Override // ILil.p034lIiI.lLi1LL
    public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
        if (iL1Iii == IL.IL1Iii.ON_DESTROY) {
            this.f4344IL1Iii.removeCallbacks(this.f4345ILil);
            iiL.getLifecycle().I1I(this);
        }
    }
}
