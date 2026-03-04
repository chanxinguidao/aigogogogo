package androidx.activity;

import ILil.IL1Iii.ILil;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.lLi1LL;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Runnable f3846IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final ArrayDeque<ILil> f3847ILil = new ArrayDeque<>();

    public class IL1Iii implements ILil.IL1Iii.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ILil f3848IL1Iii;

        public IL1Iii(ILil iLil) {
            this.f3848IL1Iii = iLil;
        }

        @Override // ILil.IL1Iii.IL1Iii
        public void cancel() {
            OnBackPressedDispatcher.this.f3847ILil.remove(this.f3848IL1Iii);
            this.f3848IL1Iii.Ilil(this);
        }
    }

    public class LifecycleOnBackPressedCancellable implements lLi1LL, ILil.IL1Iii.IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public ILil.IL1Iii.IL1Iii f3850I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final IL f3851IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final ILil f3852ILil;

        public LifecycleOnBackPressedCancellable(IL il, ILil iLil) {
            this.f3851IL1Iii = il;
            this.f3852ILil = iLil;
            il.IL1Iii(this);
        }

        @Override // ILil.p034lIiI.lLi1LL
        public void I1I(IiL iiL, IL.IL1Iii iL1Iii) {
            if (iL1Iii == IL.IL1Iii.ON_START) {
                this.f3850I1I = OnBackPressedDispatcher.this.ILil(this.f3852ILil);
                return;
            }
            if (iL1Iii != IL.IL1Iii.ON_STOP) {
                if (iL1Iii == IL.IL1Iii.ON_DESTROY) {
                    cancel();
                }
            } else {
                ILil.IL1Iii.IL1Iii iL1Iii2 = this.f3850I1I;
                if (iL1Iii2 != null) {
                    iL1Iii2.cancel();
                }
            }
        }

        @Override // ILil.IL1Iii.IL1Iii
        public void cancel() {
            this.f3851IL1Iii.I1I(this);
            this.f3852ILil.Ilil(this);
            ILil.IL1Iii.IL1Iii iL1Iii = this.f3850I1I;
            if (iL1Iii != null) {
                iL1Iii.cancel();
                this.f3850I1I = null;
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f3846IL1Iii = runnable;
    }

    public void I1I() {
        Iterator<ILil> itDescendingIterator = this.f3847ILil.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            ILil next = itDescendingIterator.next();
            if (next.I1I()) {
                next.ILil();
                return;
            }
        }
        Runnable runnable = this.f3846IL1Iii;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void IL1Iii(IiL iiL, ILil iLil) {
        IL lifecycle = iiL.getLifecycle();
        if (lifecycle.ILil() == IL.ILil.DESTROYED) {
            return;
        }
        iLil.IL1Iii(new LifecycleOnBackPressedCancellable(lifecycle, iLil));
    }

    public ILil.IL1Iii.IL1Iii ILil(ILil iLil) {
        this.f3847ILil.add(iLil);
        IL1Iii iL1Iii = new IL1Iii(iLil);
        iLil.IL1Iii(iL1Iii);
        return iL1Iii;
    }
}
