package ILil.p036llL1ii;

import ILil.Ilil.Ll1;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* loaded from: classes.dex */
public class I11L {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Transition f3499IL1Iii = new AutoTransition();

    /* renamed from: ILil, reason: collision with root package name */
    public static ThreadLocal<WeakReference<Ll1<ViewGroup, ArrayList<Transition>>>> f3500ILil = new ThreadLocal<>();

    /* renamed from: I1I, reason: collision with root package name */
    public static ArrayList<ViewGroup> f3498I1I = new ArrayList<>();

    /* compiled from: TransitionManager.java */
    public static class IL1Iii implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: I1I, reason: collision with root package name */
        public ViewGroup f3501I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public Transition f3502ILil;

        /* compiled from: TransitionManager.java */
        /* renamed from: ILil.ll丨L1ii.I11L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0064IL1Iii extends lL {

            /* renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ Ll1 f3503IL1Iii;

            public C0064IL1Iii(Ll1 ll1) {
                this.f3503IL1Iii = ll1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.Transition.IiL
            public void I1I(Transition transition) {
                ((ArrayList) this.f3503IL1Iii.get(IL1Iii.this.f3501I1I)).remove(transition);
                transition.removeListener(this);
            }
        }

        public IL1Iii(Transition transition, ViewGroup viewGroup) {
            this.f3502ILil = transition;
            this.f3501I1I = viewGroup;
        }

        public final void IL1Iii() {
            this.f3501I1I.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f3501I1I.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            IL1Iii();
            if (!I11L.f3498I1I.remove(this.f3501I1I)) {
                return true;
            }
            Ll1<ViewGroup, ArrayList<Transition>> ll1ILil = I11L.ILil();
            ArrayList<Transition> arrayList = ll1ILil.get(this.f3501I1I);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                ll1ILil.put(this.f3501I1I, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f3502ILil);
            this.f3502ILil.addListener(new C0064IL1Iii(ll1ILil));
            this.f3502ILil.captureValues(this.f3501I1I, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.f3501I1I);
                }
            }
            this.f3502ILil.playTransition(this.f3501I1I);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            IL1Iii();
            I11L.f3498I1I.remove(this.f3501I1I);
            ArrayList<Transition> arrayList = I11L.ILil().get(this.f3501I1I);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().resume(this.f3501I1I);
                }
            }
            this.f3502ILil.clearValues(true);
        }
    }

    public static void I1I(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        IL1Iii iL1Iii = new IL1Iii(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(iL1Iii);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(iL1Iii);
    }

    public static void IL1Iii(ViewGroup viewGroup, Transition transition) {
        if (f3498I1I.contains(viewGroup) || !iIlLiL.m1297LlIl(viewGroup)) {
            return;
        }
        f3498I1I.add(viewGroup);
        if (transition == null) {
            transition = f3499IL1Iii;
        }
        Transition transitionMo2588clone = transition.mo2588clone();
        m1744IL(viewGroup, transitionMo2588clone);
        iIi1.I1I(viewGroup, null);
        I1I(viewGroup, transitionMo2588clone);
    }

    public static Ll1<ViewGroup, ArrayList<Transition>> ILil() {
        Ll1<ViewGroup, ArrayList<Transition>> ll1;
        WeakReference<Ll1<ViewGroup, ArrayList<Transition>>> weakReference = f3500ILil.get();
        if (weakReference != null && (ll1 = weakReference.get()) != null) {
            return ll1;
        }
        Ll1<ViewGroup, ArrayList<Transition>> ll12 = new Ll1<>();
        f3500ILil.set(new WeakReference<>(ll12));
        return ll12;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m1744IL(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = ILil().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().pause(viewGroup);
            }
        }
        if (transition != null) {
            transition.captureValues(viewGroup, true);
        }
        iIi1 iii1ILil = iIi1.ILil(viewGroup);
        if (iii1ILil != null) {
            iii1ILil.IL1Iii();
        }
    }
}
