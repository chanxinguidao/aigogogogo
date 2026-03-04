package ILil.ILL.IL1Iii;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.llL1ii;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: FragmentTransition.java */
/* renamed from: ILil.ILL.IL1Iii.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1 {

    /* renamed from: I1I, reason: collision with root package name */
    public static final AbstractC0105ILl f2744I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final int[] f2745IL1Iii = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: ILil, reason: collision with root package name */
    public static final AbstractC0105ILl f2746ILil;

    /* compiled from: FragmentTransition.java */
    /* renamed from: ILil.ILL.IL1Iii.Ll丨1$I1I */
    public static class I1I implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Fragment f2747I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Fragment f2748ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ ILil.Ilil.Ll1 f2749Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ boolean f300IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ Rect f301IiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ AbstractC0105ILl f302iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ View f303lLi1LL;

        public I1I(Fragment fragment, Fragment fragment2, boolean z, ILil.Ilil.Ll1 ll1, View view, AbstractC0105ILl abstractC0105ILl, Rect rect) {
            this.f2748ILil = fragment;
            this.f2747I1I = fragment2;
            this.f300IL = z;
            this.f2749Ilil = ll1;
            this.f303lLi1LL = view;
            this.f302iILLL1 = abstractC0105ILl;
            this.f301IiL = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            Ll1.m697lLi1LL(this.f2748ILil, this.f2747I1I, this.f300IL, this.f2749Ilil, false);
            View view = this.f303lLi1LL;
            if (view != null) {
                this.f302iILLL1.ILL(view, this.f301IiL);
            }
        }
    }

    /* compiled from: FragmentTransition.java */
    /* renamed from: ILil.ILL.IL1Iii.Ll丨1$IL1Iii */
    public static class IL1Iii implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2750ILil;

        public IL1Iii(ArrayList arrayList) {
            this.f2750ILil = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Ll1.m694lIII(this.f2750ILil, 4);
        }
    }

    /* compiled from: FragmentTransition.java */
    /* renamed from: ILil.ILL.IL1Iii.Ll丨1$ILil */
    public static class ILil implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ AbstractC0105ILl f2751I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Object f2752ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ Fragment f2753Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ View f304IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f305IiL;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ Object f306L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f307iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f308lLi1LL;

        public ILil(Object obj, AbstractC0105ILl abstractC0105ILl, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f2752ILil = obj;
            this.f2751I1I = abstractC0105ILl;
            this.f304IL = view;
            this.f2753Ilil = fragment;
            this.f308lLi1LL = arrayList;
            this.f307iILLL1 = arrayList2;
            this.f305IiL = arrayList3;
            this.f306L11I = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f2752ILil;
            if (obj != null) {
                this.f2751I1I.LlLI1(obj, this.f304IL);
                this.f307iILLL1.addAll(Ll1.ILL(this.f2751I1I, this.f2752ILil, this.f2753Ilil, this.f308lLi1LL, this.f304IL));
            }
            if (this.f305IiL != null) {
                if (this.f306L11I != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f304IL);
                    this.f2751I1I.mo652llL1ii(this.f306L11I, this.f305IiL, arrayList);
                }
                this.f305IiL.clear();
                this.f305IiL.add(this.f304IL);
            }
        }
    }

    /* compiled from: FragmentTransition.java */
    /* renamed from: ILil.ILL.IL1Iii.Ll丨1$I丨L, reason: invalid class name */
    public static class IL implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ ILil.Ilil.Ll1 f2754I1I;
        public final /* synthetic */ ArrayList ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AbstractC0105ILl f2755ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ lLi1LL f2756Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ Object f309IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ Fragment f310IiL;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final /* synthetic */ Object f311Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ Fragment f312L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ View f313iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public final /* synthetic */ Rect f314lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f315lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ boolean f316il;

        public IL(AbstractC0105ILl abstractC0105ILl, ILil.Ilil.Ll1 ll1, Object obj, lLi1LL lli1ll, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f2755ILil = abstractC0105ILl;
            this.f2754I1I = ll1;
            this.f309IL = obj;
            this.f2756Ilil = lli1ll;
            this.f315lLi1LL = arrayList;
            this.f313iILLL1 = view;
            this.f310IiL = fragment;
            this.f312L11I = fragment2;
            this.f316il = z;
            this.ILL = arrayList2;
            this.f311Ll1 = obj2;
            this.f314lIiI = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.Ilil.Ll1<String, View> ll1M688IiL = Ll1.m688IiL(this.f2755ILil, this.f2754I1I, this.f309IL, this.f2756Ilil);
            if (ll1M688IiL != null) {
                this.f315lLi1LL.addAll(ll1M688IiL.values());
                this.f315lLi1LL.add(this.f313iILLL1);
            }
            Ll1.m697lLi1LL(this.f310IiL, this.f312L11I, this.f316il, ll1M688IiL, false);
            Object obj = this.f309IL;
            if (obj != null) {
                this.f2755ILil.mo6571(obj, this.ILL, this.f315lLi1LL);
                View viewIIlLiL = Ll1.iIlLiL(ll1M688IiL, this.f2756Ilil, this.f311Ll1, this.f316il);
                if (viewIIlLiL != null) {
                    this.f2755ILil.ILL(viewIIlLiL, this.f314lIiI);
                }
            }
        }
    }

    /* compiled from: FragmentTransition.java */
    /* renamed from: ILil.ILL.IL1Iii.Ll丨1$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* renamed from: I1I, reason: collision with root package name */
        public ILil.ILL.IL1Iii.IL1Iii f2757I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public Fragment f2758IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f2759ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f2760Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public Fragment f317IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil.ILL.IL1Iii.IL1Iii f318lLi1LL;
    }

    static {
        f2746ILil = Build.VERSION.SDK_INT >= 21 ? new lIiI() : null;
        f2744I1I = llliI();
    }

    public static void I11L(AbstractC0105ILl abstractC0105ILl, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            abstractC0105ILl.mo651lIlii(obj, fragment.getView(), arrayList);
            llL1ii.IL1Iii(fragment.mContainer, new IL1Iii(arrayList));
        }
    }

    public static Object I11li1(AbstractC0105ILl abstractC0105ILl, Fragment fragment, Fragment fragment2, boolean z) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return abstractC0105ILl.mo648LlLLL(abstractC0105ILl.mo649iILLL1(z ? fragment2.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition()));
    }

    public static void I1I(ILil.ILL.IL1Iii.IL1Iii iL1Iii, SparseArray<lLi1LL> sparseArray, boolean z) throws Resources.NotFoundException {
        int size = iL1Iii.f2725IL1Iii.size();
        for (int i = 0; i < size; i++) {
            ILil(iL1Iii, iL1Iii.f2725IL1Iii.get(i), sparseArray, false, z);
        }
    }

    public static void IL1Iii(ArrayList<View> arrayList, ILil.Ilil.Ll1<String, View> ll1, Collection<String> collection) {
        for (int size = ll1.size() - 1; size >= 0; size--) {
            View viewM1164lIiI = ll1.m1164lIiI(size);
            if (collection.contains(iIlLiL.llI(viewM1164lIiI))) {
                arrayList.add(viewM1164lIiI);
            }
        }
    }

    public static ArrayList<View> ILL(AbstractC0105ILl abstractC0105ILl, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            abstractC0105ILl.m653lLi1LL(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        abstractC0105ILl.ILil(obj, arrayList2);
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ILil(ILil.ILL.IL1Iii.IL1Iii r16, ILil.ILL.IL1Iii.ILL.IL1Iii r17, android.util.SparseArray<ILil.ILL.IL1Iii.Ll1.lLi1LL> r18, boolean r19, boolean r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILL.IL1Iii.Ll1.ILil(ILil.ILL.IL1Iii.IL1Iii, ILil.ILL.IL1Iii.ILL$IL1Iii, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m686ILl(L11I l11i, int i, lLi1LL lli1ll, View view, ILil.Ilil.Ll1<String, String> ll1) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0105ILl abstractC0105ILlM698il;
        Object obj;
        ViewGroup viewGroup = l11i.iIi1.mo626IL() ? (ViewGroup) l11i.iIi1.I1I(i) : null;
        if (viewGroup == null || (abstractC0105ILlM698il = m698il((fragment2 = lli1ll.f317IL), (fragment = lli1ll.f2758IL1Iii))) == null) {
            return;
        }
        boolean z = lli1ll.f2759ILil;
        boolean z2 = lli1ll.f2760Ilil;
        Object objM695lIlii = m695lIlii(abstractC0105ILlM698il, fragment, z);
        Object objIIi1 = iIi1(abstractC0105ILlM698il, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objM689Ll1 = m689Ll1(abstractC0105ILlM698il, viewGroup, view, ll1, lli1ll, arrayList, arrayList2, objM695lIlii, objIIi1);
        if (objM695lIlii == null && objM689Ll1 == null) {
            obj = objIIi1;
            if (obj == null) {
                return;
            }
        } else {
            obj = objIIi1;
        }
        ArrayList<View> arrayListILL = ILL(abstractC0105ILlM698il, obj, fragment2, arrayList, view);
        Object obj2 = (arrayListILL == null || arrayListILL.isEmpty()) ? null : obj;
        abstractC0105ILlM698il.IL1Iii(objM695lIlii, view);
        Object objM699lL = m699lL(abstractC0105ILlM698il, objM695lIlii, obj2, objM689Ll1, fragment, lli1ll.f2759ILil);
        if (objM699lL != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            abstractC0105ILlM698il.iIlLiL(objM699lL, objM695lIlii, arrayList3, obj2, arrayListILL, objM689Ll1, arrayList2);
            m7011(abstractC0105ILlM698il, viewGroup, fragment, view, arrayList2, objM695lIlii, arrayList3, obj2, arrayListILL);
            abstractC0105ILlM698il.I11L(viewGroup, arrayList2, ll1);
            abstractC0105ILlM698il.I1I(viewGroup, objM699lL);
            abstractC0105ILlM698il.iIi1(viewGroup, arrayList2, ll1);
        }
    }

    public static void Ilil(ILil.ILL.IL1Iii.IL1Iii iL1Iii, SparseArray<lLi1LL> sparseArray, boolean z) throws Resources.NotFoundException {
        if (iL1Iii.f283lIlii.iIi1.mo626IL()) {
            for (int size = iL1Iii.f2725IL1Iii.size() - 1; size >= 0; size--) {
                ILil(iL1Iii, iL1Iii.f2725IL1Iii.get(size), sparseArray, true, z);
            }
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static ILil.Ilil.Ll1<String, String> m687IL(int i, ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ILil.Ilil.Ll1<String, String> ll1 = new ILil.Ilil.Ll1<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = arrayList.get(i4);
            if (iL1Iii.I11L(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = iL1Iii.f284ILl;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = iL1Iii.f284ILl;
                        arrayList4 = iL1Iii.Lil;
                    } else {
                        ArrayList<String> arrayList6 = iL1Iii.f284ILl;
                        arrayList3 = iL1Iii.Lil;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String strRemove = ll1.remove(str2);
                        if (strRemove != null) {
                            ll1.put(str, strRemove);
                        } else {
                            ll1.put(str, str2);
                        }
                    }
                }
            }
        }
        return ll1;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static ILil.Ilil.Ll1<String, View> m688IiL(AbstractC0105ILl abstractC0105ILl, ILil.Ilil.Ll1<String, String> ll1, Object obj, lLi1LL lli1ll) {
        ILil.p020IiL.Ilil.ILL enterTransitionCallback;
        ArrayList<String> arrayList;
        String strM696llL1ii;
        Fragment fragment = lli1ll.f2758IL1Iii;
        View view = fragment.getView();
        if (ll1.isEmpty() || obj == null || view == null) {
            ll1.clear();
            return null;
        }
        ILil.Ilil.Ll1<String, View> ll12 = new ILil.Ilil.Ll1<>();
        abstractC0105ILl.m654il(ll12, view);
        ILil.ILL.IL1Iii.IL1Iii iL1Iii = lli1ll.f2757I1I;
        if (lli1ll.f2759ILil) {
            enterTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = iL1Iii.f284ILl;
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = iL1Iii.Lil;
        }
        if (arrayList != null) {
            ll12.Lil(arrayList);
            ll12.Lil(ll1.values());
        }
        if (enterTransitionCallback != null) {
            enterTransitionCallback.IL1Iii(arrayList, ll12);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = ll12.get(str);
                if (view2 == null) {
                    String strM696llL1ii2 = m696llL1ii(ll1, str);
                    if (strM696llL1ii2 != null) {
                        ll1.remove(strM696llL1ii2);
                    }
                } else if (!str.equals(iIlLiL.llI(view2)) && (strM696llL1ii = m696llL1ii(ll1, str)) != null) {
                    ll1.put(strM696llL1ii, iIlLiL.llI(view2));
                }
            }
        } else {
            m700l(ll1, ll12);
        }
        return ll12;
    }

    public static void LL1IL(L11I l11i, ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z) {
        if (l11i.f334llL1ii < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                Ilil(iL1Iii, sparseArray, z);
            } else {
                I1I(iL1Iii, sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(l11i.f333lIlii.m781lLi1LL());
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                ILil.Ilil.Ll1<String, String> ll1M687IL = m687IL(iKeyAt, arrayList, arrayList2, i, i2);
                lLi1LL lli1ll = (lLi1LL) sparseArray.valueAt(i4);
                if (z) {
                    Lil(l11i, iKeyAt, lli1ll, view, ll1M687IL);
                } else {
                    m686ILl(l11i, iKeyAt, lli1ll, view, ll1M687IL);
                }
            }
        }
    }

    public static void Lil(L11I l11i, int i, lLi1LL lli1ll, View view, ILil.Ilil.Ll1<String, String> ll1) {
        Fragment fragment;
        Fragment fragment2;
        AbstractC0105ILl abstractC0105ILlM698il;
        Object obj;
        ViewGroup viewGroup = l11i.iIi1.mo626IL() ? (ViewGroup) l11i.iIi1.I1I(i) : null;
        if (viewGroup == null || (abstractC0105ILlM698il = m698il((fragment2 = lli1ll.f317IL), (fragment = lli1ll.f2758IL1Iii))) == null) {
            return;
        }
        boolean z = lli1ll.f2759ILil;
        boolean z2 = lli1ll.f2760Ilil;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objM695lIlii = m695lIlii(abstractC0105ILlM698il, fragment, z);
        Object objIIi1 = iIi1(abstractC0105ILlM698il, fragment2, z2);
        Object objM693lIiI = m693lIiI(abstractC0105ILlM698il, viewGroup, view, ll1, lli1ll, arrayList2, arrayList, objM695lIlii, objIIi1);
        if (objM695lIlii == null && objM693lIiI == null) {
            obj = objIIi1;
            if (obj == null) {
                return;
            }
        } else {
            obj = objIIi1;
        }
        ArrayList<View> arrayListILL = ILL(abstractC0105ILlM698il, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListILL2 = ILL(abstractC0105ILlM698il, objM695lIlii, fragment, arrayList, view);
        m694lIII(arrayListILL2, 4);
        Object objM699lL = m699lL(abstractC0105ILlM698il, objM695lIlii, obj, objM693lIiI, fragment, z);
        if (objM699lL != null) {
            I11L(abstractC0105ILlM698il, obj, fragment2, arrayListILL);
            ArrayList<String> arrayListLil = abstractC0105ILlM698il.Lil(arrayList);
            abstractC0105ILlM698il.iIlLiL(objM699lL, objM695lIlii, arrayListILL2, obj, arrayListILL, objM693lIiI, arrayList);
            abstractC0105ILlM698il.I1I(viewGroup, objM699lL);
            abstractC0105ILlM698il.llliI(viewGroup, arrayList2, arrayList, arrayListLil, ll1);
            m694lIII(arrayListILL2, 0);
            abstractC0105ILlM698il.mo6571(objM693lIiI, arrayList2, arrayList);
        }
    }

    public static lLi1LL LlLI1(lLi1LL lli1ll, SparseArray<lLi1LL> sparseArray, int i) {
        if (lli1ll != null) {
            return lli1ll;
        }
        lLi1LL lli1ll2 = new lLi1LL();
        sparseArray.put(i, lli1ll2);
        return lli1ll2;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static Object m689Ll1(AbstractC0105ILl abstractC0105ILl, ViewGroup viewGroup, View view, ILil.Ilil.Ll1<String, String> ll1, lLi1LL lli1ll, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object objI11li1;
        ILil.Ilil.Ll1<String, String> ll12;
        Object obj3;
        Rect rect;
        Fragment fragment = lli1ll.f2758IL1Iii;
        Fragment fragment2 = lli1ll.f317IL;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = lli1ll.f2759ILil;
        if (ll1.isEmpty()) {
            ll12 = ll1;
            objI11li1 = null;
        } else {
            objI11li1 = I11li1(abstractC0105ILl, fragment, fragment2, z);
            ll12 = ll1;
        }
        ILil.Ilil.Ll1<String, View> ll1M690L11I = m690L11I(abstractC0105ILl, ll12, objI11li1, lli1ll);
        if (ll1.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(ll1M690L11I.values());
            obj3 = objI11li1;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m697lLi1LL(fragment, fragment2, z, ll1M690L11I, true);
        if (obj3 != null) {
            rect = new Rect();
            abstractC0105ILl.mo656l(obj3, view, arrayList);
            m691LlLLL(abstractC0105ILl, obj3, obj2, ll1M690L11I, lli1ll.f2760Ilil, lli1ll.f318lLi1LL);
            if (obj != null) {
                abstractC0105ILl.I11li1(obj, rect);
            }
        } else {
            rect = null;
        }
        llL1ii.IL1Iii(viewGroup, new IL(abstractC0105ILl, ll1, obj3, lli1ll, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj3;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static ILil.Ilil.Ll1<String, View> m690L11I(AbstractC0105ILl abstractC0105ILl, ILil.Ilil.Ll1<String, String> ll1, Object obj, lLi1LL lli1ll) {
        ILil.p020IiL.Ilil.ILL exitTransitionCallback;
        ArrayList<String> arrayList;
        if (ll1.isEmpty() || obj == null) {
            ll1.clear();
            return null;
        }
        Fragment fragment = lli1ll.f317IL;
        ILil.Ilil.Ll1<String, View> ll12 = new ILil.Ilil.Ll1<>();
        abstractC0105ILl.m654il(ll12, fragment.requireView());
        ILil.ILL.IL1Iii.IL1Iii iL1Iii = lli1ll.f318lLi1LL;
        if (lli1ll.f2760Ilil) {
            exitTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = iL1Iii.Lil;
        } else {
            exitTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = iL1Iii.f284ILl;
        }
        ll12.Lil(arrayList);
        if (exitTransitionCallback != null) {
            exitTransitionCallback.IL1Iii(arrayList, ll12);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = ll12.get(str);
                if (view == null) {
                    ll1.remove(str);
                } else if (!str.equals(iIlLiL.llI(view))) {
                    ll1.put(iIlLiL.llI(view), ll1.remove(str));
                }
            }
        } else {
            ll1.Lil(ll12.keySet());
        }
        return ll12;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m691LlLLL(AbstractC0105ILl abstractC0105ILl, Object obj, Object obj2, ILil.Ilil.Ll1<String, View> ll1, boolean z, ILil.ILL.IL1Iii.IL1Iii iL1Iii) {
        ArrayList<String> arrayList = iL1Iii.f284ILl;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = ll1.get(z ? iL1Iii.Lil.get(0) : iL1Iii.f284ILl.get(0));
        abstractC0105ILl.mo655lL(obj, view);
        if (obj2 != null) {
            abstractC0105ILl.mo655lL(obj2, view);
        }
    }

    public static Object iIi1(AbstractC0105ILl abstractC0105ILl, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0105ILl.mo649iILLL1(z ? fragment.getReturnTransition() : fragment.getExitTransition());
    }

    public static View iIlLiL(ILil.Ilil.Ll1<String, View> ll1, lLi1LL lli1ll, Object obj, boolean z) {
        ArrayList<String> arrayList;
        ILil.ILL.IL1Iii.IL1Iii iL1Iii = lli1ll.f2757I1I;
        if (obj == null || ll1 == null || (arrayList = iL1Iii.f284ILl) == null || arrayList.isEmpty()) {
            return null;
        }
        return ll1.get(z ? iL1Iii.f284ILl.get(0) : iL1Iii.Lil.get(0));
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m692iILLL1(AbstractC0105ILl abstractC0105ILl, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!abstractC0105ILl.Ilil(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static Object m693lIiI(AbstractC0105ILl abstractC0105ILl, ViewGroup viewGroup, View view, ILil.Ilil.Ll1<String, String> ll1, lLi1LL lli1ll, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = lli1ll.f2758IL1Iii;
        Fragment fragment2 = lli1ll.f317IL;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = lli1ll.f2759ILil;
        Object objI11li1 = ll1.isEmpty() ? null : I11li1(abstractC0105ILl, fragment, fragment2, z);
        ILil.Ilil.Ll1<String, View> ll1M690L11I = m690L11I(abstractC0105ILl, ll1, objI11li1, lli1ll);
        ILil.Ilil.Ll1<String, View> ll1M688IiL = m688IiL(abstractC0105ILl, ll1, objI11li1, lli1ll);
        if (ll1.isEmpty()) {
            if (ll1M690L11I != null) {
                ll1M690L11I.clear();
            }
            if (ll1M688IiL != null) {
                ll1M688IiL.clear();
            }
            obj3 = null;
        } else {
            IL1Iii(arrayList, ll1M690L11I, ll1.keySet());
            IL1Iii(arrayList2, ll1M688IiL, ll1.values());
            obj3 = objI11li1;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        m697lLi1LL(fragment, fragment2, z, ll1M690L11I, true);
        if (obj3 != null) {
            arrayList2.add(view);
            abstractC0105ILl.mo656l(obj3, view, arrayList);
            m691LlLLL(abstractC0105ILl, obj3, obj2, ll1M690L11I, lli1ll.f2760Ilil, lli1ll.f318lLi1LL);
            Rect rect2 = new Rect();
            View viewIIlLiL = iIlLiL(ll1M688IiL, lli1ll, obj, z);
            if (viewIIlLiL != null) {
                abstractC0105ILl.I11li1(obj, rect2);
            }
            rect = rect2;
            view2 = viewIIlLiL;
        } else {
            view2 = null;
            rect = null;
        }
        llL1ii.IL1Iii(viewGroup, new I1I(fragment, fragment2, z, ll1M688IiL, view2, abstractC0105ILl, rect));
        return obj3;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public static void m694lIII(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public static Object m695lIlii(AbstractC0105ILl abstractC0105ILl, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return abstractC0105ILl.mo649iILLL1(z ? fragment.getReenterTransition() : fragment.getEnterTransition());
    }

    public static AbstractC0105ILl llliI() {
        try {
            return (AbstractC0105ILl) Class.forName("ILil.ll丨L1ii.l丨Li1LL").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m696llL1ii(ILil.Ilil.Ll1<String, String> ll1, String str) {
        int size = ll1.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(ll1.m1164lIiI(i))) {
                return ll1.m1162L11I(i);
            }
        }
        return null;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m697lLi1LL(Fragment fragment, Fragment fragment2, boolean z, ILil.Ilil.Ll1<String, View> ll1, boolean z2) {
        ILil.p020IiL.Ilil.ILL enterTransitionCallback = z ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = ll1 == null ? 0 : ll1.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(ll1.m1162L11I(i));
                arrayList.add(ll1.m1164lIiI(i));
            }
            if (z2) {
                enterTransitionCallback.I1I(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.ILil(arrayList2, arrayList, null);
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public static AbstractC0105ILl m698il(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC0105ILl abstractC0105ILl = f2746ILil;
        if (abstractC0105ILl != null && m692iILLL1(abstractC0105ILl, arrayList)) {
            return abstractC0105ILl;
        }
        AbstractC0105ILl abstractC0105ILl2 = f2744I1I;
        if (abstractC0105ILl2 != null && m692iILLL1(abstractC0105ILl2, arrayList)) {
            return abstractC0105ILl2;
        }
        if (abstractC0105ILl == null && abstractC0105ILl2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public static Object m699lL(AbstractC0105ILl abstractC0105ILl, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        return (obj == null || obj2 == null || fragment == null) ? true : z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() ? abstractC0105ILl.mo647ILl(obj2, obj, obj3) : abstractC0105ILl.mo650lIiI(obj2, obj, obj3);
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public static void m700l(ILil.Ilil.Ll1<String, String> ll1, ILil.Ilil.Ll1<String, View> ll12) {
        for (int size = ll1.size() - 1; size >= 0; size--) {
            if (!ll12.containsKey(ll1.m1164lIiI(size))) {
                ll1.ILL(size);
            }
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m7011(AbstractC0105ILl abstractC0105ILl, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        llL1ii.IL1Iii(viewGroup, new ILil(obj, abstractC0105ILl, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }
}
