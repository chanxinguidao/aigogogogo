package ILil.ILL.IL1Iii;

import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.lL;
import ILil.p020IiL.p021ILl.llL1ii;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: FragmentTransitionImpl.java */
@SuppressLint({"UnknownNullness"})
/* renamed from: ILil.ILL.IL1Iii.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0105ILl {

    /* compiled from: FragmentTransitionImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.IL丨丨l$I1I */
    public class I1I implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Map f2733I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2734ILil;

        public I1I(AbstractC0105ILl abstractC0105ILl, ArrayList arrayList, Map map) {
            this.f2734ILil = arrayList;
            this.f2733I1I = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2734ILil.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f2734ILil.get(i);
                iIlLiL.m1319l(view, (String) this.f2733I1I.get(iIlLiL.llI(view)));
            }
        }
    }

    /* compiled from: FragmentTransitionImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.IL丨丨l$IL1Iii */
    public class IL1Iii implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2735I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2736ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2737Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f298IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f299lLi1LL;

        public IL1Iii(AbstractC0105ILl abstractC0105ILl, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f2736ILil = i;
            this.f2735I1I = arrayList;
            this.f298IL = arrayList2;
            this.f2737Ilil = arrayList3;
            this.f299lLi1LL = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.f2736ILil; i++) {
                iIlLiL.m1319l((View) this.f2735I1I.get(i), (String) this.f298IL.get(i));
                iIlLiL.m1319l((View) this.f2737Ilil.get(i), (String) this.f299lLi1LL.get(i));
            }
        }
    }

    /* compiled from: FragmentTransitionImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.IL丨丨l$ILil */
    public class ILil implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Map f2738I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2739ILil;

        public ILil(AbstractC0105ILl abstractC0105ILl, ArrayList arrayList, Map map) {
            this.f2739ILil = arrayList;
            this.f2738I1I = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2739ILil.size();
            for (int i = 0; i < size; i++) {
                View view = (View) this.f2739ILil.get(i);
                String strLlI = iIlLiL.llI(view);
                if (strLlI != null) {
                    iIlLiL.m1319l(view, AbstractC0105ILl.m646L11I(this.f2738I1I, strLlI));
                }
            }
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m643IL(List<View> list, View view) {
        int size = list.size();
        if (m644IiL(list, view, size)) {
            return;
        }
        list.add(view);
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!m644IiL(list, childAt, size)) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m644IiL(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m645Ll1(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m646L11I(Map<String, String> map, String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    public void I11L(View view, ArrayList<View> arrayList, Map<String, String> map) {
        llL1ii.IL1Iii(view, new ILil(this, arrayList, map));
    }

    public abstract void I11li1(Object obj, Rect rect);

    public abstract void I1I(ViewGroup viewGroup, Object obj);

    public abstract void IL1Iii(Object obj, View view);

    public void ILL(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    public abstract void ILil(Object obj, ArrayList<View> arrayList);

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract Object mo647ILl(Object obj, Object obj2, Object obj3);

    public abstract boolean Ilil(Object obj);

    public ArrayList<String> Lil(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(iIlLiL.llI(view));
            iIlLiL.m1319l(view, null);
        }
        return arrayList2;
    }

    public abstract void LlLI1(Object obj, View view);

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public abstract Object mo648LlLLL(Object obj);

    public void iIi1(ViewGroup viewGroup, ArrayList<View> arrayList, Map<String, String> map) {
        llL1ii.IL1Iii(viewGroup, new I1I(this, arrayList, map));
    }

    public abstract void iIlLiL(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract Object mo649iILLL1(Object obj);

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public abstract Object mo650lIiI(Object obj, Object obj2, Object obj3);

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public abstract void mo651lIlii(Object obj, View view, ArrayList<View> arrayList);

    public void llliI(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String strLlI = iIlLiL.llI(view2);
            arrayList4.add(strLlI);
            if (strLlI != null) {
                iIlLiL.m1319l(view2, null);
                String str = map.get(strLlI);
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i2))) {
                        iIlLiL.m1319l(arrayList2.get(i2), strLlI);
                        break;
                    }
                    i2++;
                }
            }
        }
        llL1ii.IL1Iii(view, new IL1Iii(this, size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract void mo652llL1ii(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m653lLi1LL(ArrayList<View> arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (!(view instanceof ViewGroup)) {
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (lL.IL1Iii(viewGroup)) {
                arrayList.add(viewGroup);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m653lLi1LL(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m654il(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String strLlI = iIlLiL.llI(view);
            if (strLlI != null) {
                map.put(strLlI, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m654il(map, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public abstract void mo655lL(Object obj, View view);

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public abstract void mo656l(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public abstract void mo6571(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);
}
