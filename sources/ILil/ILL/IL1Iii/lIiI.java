package ILil.ILL.IL1Iii;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FragmentTransitionCompat21.java */
/* renamed from: ILil.ILL.IL1Iii.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI extends AbstractC0105ILl {

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: ILil.ILL.IL1Iii.lIi丨I$I1I */
    public class I1I implements Transition.TransitionListener {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Object f2792I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Object f2793IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2794ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ Object f2795Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f348IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f350lLi1LL;

        public I1I(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f2793IL1Iii = obj;
            this.f2794ILil = arrayList;
            this.f2792I1I = obj2;
            this.f348IL = arrayList2;
            this.f2795Ilil = obj3;
            this.f350lLi1LL = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f2793IL1Iii;
            if (obj != null) {
                lIiI.this.mo652llL1ii(obj, this.f2794ILil, null);
            }
            Object obj2 = this.f2792I1I;
            if (obj2 != null) {
                lIiI.this.mo652llL1ii(obj2, this.f348IL, null);
            }
            Object obj3 = this.f2795Ilil;
            if (obj3 != null) {
                lIiI.this.mo652llL1ii(obj3, this.f350lLi1LL, null);
            }
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: ILil.ILL.IL1Iii.lIi丨I$IL1Iii */
    public class IL1Iii extends Transition.EpicenterCallback {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Rect f2796IL1Iii;

        public IL1Iii(lIiI liii, Rect rect) {
            this.f2796IL1Iii = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f2796IL1Iii;
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: ILil.ILL.IL1Iii.lIi丨I$ILil */
    public class ILil implements Transition.TransitionListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ View f2797IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2798ILil;

        public ILil(lIiI liii, View view, ArrayList arrayList) {
            this.f2797IL1Iii = view;
            this.f2798ILil = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f2797IL1Iii.setVisibility(8);
            int size = this.f2798ILil.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f2798ILil.get(i)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: ILil.ILL.IL1Iii.lIi丨I$I丨L, reason: invalid class name */
    public class IL extends Transition.EpicenterCallback {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Rect f2799IL1Iii;

        public IL(lIiI liii, Rect rect) {
            this.f2799IL1Iii = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f2799IL1Iii;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f2799IL1Iii;
        }
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m783lIII(Transition transition) {
        return (AbstractC0105ILl.m645Ll1(transition.getTargetIds()) && AbstractC0105ILl.m645Ll1(transition.getTargetNames()) && AbstractC0105ILl.m645Ll1(transition.getTargetTypes())) ? false : true;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void I11li1(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new IL(this, rect));
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void I1I(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void IL1Iii(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void ILil(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                ILil(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (m783lIII(transition) || !AbstractC0105ILl.m645Ll1(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget(arrayList.get(i));
            i++;
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: IL丨丨l */
    public Object mo647ILl(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public boolean Ilil(Object obj) {
        return obj instanceof Transition;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void LlLI1(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: L丨lLLL */
    public Object mo648LlLLL(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    public void iIlLiL(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new I1I(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: iI丨LLL1 */
    public Object mo649iILLL1(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: lIi丨I */
    public Object mo650lIiI(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: lI丨lii */
    public void mo651lIlii(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new ILil(this, view, arrayList));
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: ll丨L1ii */
    public void mo652llL1ii(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo652llL1ii(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m783lIII(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            transition.addTarget(arrayList2.get(i));
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: 丨lL */
    public void mo655lL(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            ILL(view, rect);
            ((Transition) obj).setEpicenterCallback(new IL1Iii(this, rect));
        }
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: 丨l丨 */
    public void mo656l(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0105ILl.m643IL(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        ILil(transitionSet, arrayList);
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: 丨丨丨1丨 */
    public void mo6571(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            mo652llL1ii(transitionSet, arrayList, arrayList2);
        }
    }
}
