package ILil.p036llL1ii;

import ILil.ILL.IL1Iii.AbstractC0105ILl;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FragmentTransitionSupport.java */
@SuppressLint({"RestrictedApi"})
/* renamed from: ILil.ll丨L1ii.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL extends AbstractC0105ILl {

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: ILil.ll丨L1ii.l丨Li1LL$I1I */
    public class I1I extends lL {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Object f3558I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Object f3559IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3560ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ Object f3561Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f956IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f958lLi1LL;

        public I1I(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3559IL1Iii = obj;
            this.f3560ILil = arrayList;
            this.f3558I1I = obj2;
            this.f956IL = arrayList2;
            this.f3561Ilil = obj3;
            this.f958lLi1LL = arrayList3;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            transition.removeListener(this);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void IL1Iii(Transition transition) {
            Object obj = this.f3559IL1Iii;
            if (obj != null) {
                lLi1LL.this.mo652llL1ii(obj, this.f3560ILil, null);
            }
            Object obj2 = this.f3558I1I;
            if (obj2 != null) {
                lLi1LL.this.mo652llL1ii(obj2, this.f956IL, null);
            }
            Object obj3 = this.f3561Ilil;
            if (obj3 != null) {
                lLi1LL.this.mo652llL1ii(obj3, this.f958lLi1LL, null);
            }
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: ILil.ll丨L1ii.l丨Li1LL$IL1Iii */
    public class IL1Iii extends Transition.iILLL1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Rect f3562IL1Iii;

        public IL1Iii(lLi1LL lli1ll, Rect rect) {
            this.f3562IL1Iii = rect;
        }

        @Override // androidx.transition.Transition.iILLL1
        public Rect IL1Iii(Transition transition) {
            return this.f3562IL1Iii;
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: ILil.ll丨L1ii.l丨Li1LL$ILil */
    public class ILil implements Transition.IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ View f3563IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3564ILil;

        public ILil(lLi1LL lli1ll, View view, ArrayList arrayList) {
            this.f3563IL1Iii = view;
            this.f3564ILil = arrayList;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            transition.removeListener(this);
            this.f3563IL1Iii.setVisibility(8);
            int size = this.f3564ILil.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f3564ILil.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.IiL
        public void IL1Iii(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        public void ILil(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        public void Ilil(Transition transition) {
        }

        @Override // androidx.transition.Transition.IiL
        /* renamed from: I丨L */
        public void mo1772IL(Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: ILil.ll丨L1ii.l丨Li1LL$I丨L, reason: invalid class name */
    public class IL extends Transition.iILLL1 {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Rect f3565IL1Iii;

        public IL(lLi1LL lli1ll, Rect rect) {
            this.f3565IL1Iii = rect;
        }

        @Override // androidx.transition.Transition.iILLL1
        public Rect IL1Iii(Transition transition) {
            Rect rect = this.f3565IL1Iii;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f3565IL1Iii;
        }
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m1773lIII(Transition transition) {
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
        I11L.IL1Iii(viewGroup, (Transition) obj);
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
            int iM2598il = transitionSet.m2598il();
            while (i < iM2598il) {
                ILil(transitionSet.m2592L11I(i), arrayList);
                i++;
            }
            return;
        }
        if (m1773lIII(transition) || !AbstractC0105ILl.m645Ll1(transition.getTargets())) {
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
            transitionSet.m2597lLi1LL((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m2597lLi1LL((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m2597lLi1LL((Transition) obj3);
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
        transitionSet.m2597lLi1LL((Transition) obj);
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
            return ((Transition) obj).mo2588clone();
        }
        return null;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: lIi丨I */
    public Object mo650lIiI(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.m2597lLi1LL(transition);
            transitionSet.m2597lLi1LL(transition2);
            transitionSet.m2595lIlii(1);
            transition = transitionSet;
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (transition != null) {
            transitionSet2.m2597lLi1LL(transition);
        }
        transitionSet2.m2597lLi1LL(transition3);
        return transitionSet2;
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: lI丨lii */
    public void mo651lIlii(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new ILil(this, view, arrayList));
    }

    @Override // ILil.ILL.IL1Iii.AbstractC0105ILl
    /* renamed from: ll丨L1ii */
    public void mo652llL1ii(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iM2598il = transitionSet.m2598il();
            while (i < iM2598il) {
                mo652llL1ii(transitionSet.m2592L11I(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (m1773lIII(transition)) {
            return;
        }
        List<View> targets = transition.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.addTarget(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget(arrayList.get(size2));
            }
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
