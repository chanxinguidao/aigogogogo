package androidx.transition;

import ILil.Ilil.Lil;
import ILil.Ilil.Ll1;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import ILil.p036llL1ii.I1L11L;
import ILil.p036llL1ii.IIi;
import ILil.p036llL1ii.LlLLL;
import ILil.p036llL1ii.llliI;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.google.android.flexbox.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    public static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private ArrayList<C1> mEndValuesList;
    private iILLL1 mEpicenterCallback;
    private Ll1<String, String> mNameOverrides;
    public llliI mPropagation;
    private ArrayList<C1> mStartValuesList;
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final PathMotion STRAIGHT_PATH_MOTION = new IL1Iii();
    private static ThreadLocal<Ll1<Animator, IL>> sRunningAnimators = new ThreadLocal<>();
    private String mName = getClass().getName();
    private long mStartDelay = -1;
    public long mDuration = -1;
    private TimeInterpolator mInterpolator = null;
    public ArrayList<Integer> mTargetIds = new ArrayList<>();
    public ArrayList<View> mTargets = new ArrayList<>();
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private LlLLL mStartValues = new LlLLL();
    private LlLLL mEndValues = new LlLLL();
    public TransitionSet mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    private ViewGroup mSceneRoot = null;
    public boolean mCanRemoveViews = false;
    public ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private int mNumInstances = 0;
    private boolean mPaused = false;
    private boolean mEnded = false;
    private ArrayList<IiL> mListeners = null;
    private ArrayList<Animator> mAnimators = new ArrayList<>();
    private PathMotion mPathMotion = STRAIGHT_PATH_MOTION;

    public class I1I extends AnimatorListenerAdapter {
        public I1I() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.end();
            animator.removeListener(this);
        }
    }

    public static class IL1Iii extends PathMotion {
        @Override // androidx.transition.PathMotion
        public Path IL1Iii(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public class ILil extends AnimatorListenerAdapter {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Ll1 f4291IL1Iii;

        public ILil(Ll1 ll1) {
            this.f4291IL1Iii = ll1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f4291IL1Iii.remove(animator);
            Transition.this.mCurrentAnimators.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.mCurrentAnimators.add(animator);
        }
    }

    /* renamed from: androidx.transition.Transition$I丨L, reason: invalid class name */
    public static class IL {

        /* renamed from: I1I, reason: collision with root package name */
        public C1 f4293I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public View f4294IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public String f4295ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public Transition f4296Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public I1L11L f1876IL;

        public IL(View view, String str, Transition transition, I1L11L i1l11l, C1 c1) {
            this.f4294IL1Iii = view;
            this.f4295ILil = str;
            this.f4293I1I = c1;
            this.f1876IL = i1l11l;
            this.f4296Ilil = transition;
        }
    }

    /* renamed from: androidx.transition.Transition$I丨iL, reason: invalid class name */
    public interface IiL {
        void I1I(Transition transition);

        void IL1Iii(Transition transition);

        void ILil(Transition transition);

        void Ilil(Transition transition);

        /* renamed from: I丨L */
        void mo1772IL(Transition transition);
    }

    /* renamed from: androidx.transition.Transition$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 {
        public abstract Rect IL1Iii(Transition transition);
    }

    /* renamed from: androidx.transition.Transition$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {
        public static <T> ArrayList<T> IL1Iii(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        public static <T> ArrayList<T> ILil(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public Transition() {
    }

    private void addUnmatched(Ll1<View, C1> ll1, Ll1<View, C1> ll12) {
        for (int i = 0; i < ll1.size(); i++) {
            C1 c1M1164lIiI = ll1.m1164lIiI(i);
            if (isValidTarget(c1M1164lIiI.f3582ILil)) {
                this.mStartValuesList.add(c1M1164lIiI);
                this.mEndValuesList.add(null);
            }
        }
        for (int i2 = 0; i2 < ll12.size(); i2++) {
            C1 c1M1164lIiI2 = ll12.m1164lIiI(i2);
            if (isValidTarget(c1M1164lIiI2.f3582ILil)) {
                this.mEndValuesList.add(c1M1164lIiI2);
                this.mStartValuesList.add(null);
            }
        }
    }

    private static void addViewValues(LlLLL llLLL, View view, C1 c1) {
        llLLL.f3537IL1Iii.put(view, c1);
        int id = view.getId();
        if (id >= 0) {
            if (llLLL.f3538ILil.indexOfKey(id) >= 0) {
                llLLL.f3538ILil.put(id, null);
            } else {
                llLLL.f3538ILil.put(id, view);
            }
        }
        String strLlI = iIlLiL.llI(view);
        if (strLlI != null) {
            if (llLLL.f944IL.containsKey(strLlI)) {
                llLLL.f944IL.put(strLlI, null);
            } else {
                llLLL.f944IL.put(strLlI, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (llLLL.f3536I1I.m1133L11I(itemIdAtPosition) < 0) {
                    iIlLiL.Liil1L1l(view, true);
                    llLLL.f3536I1I.ILL(itemIdAtPosition, view);
                    return;
                }
                View viewM1136lLi1LL = llLLL.f3536I1I.m1136lLi1LL(itemIdAtPosition);
                if (viewM1136lLi1LL != null) {
                    iIlLiL.Liil1L1l(viewM1136lLi1LL, false);
                    llLLL.f3536I1I.ILL(itemIdAtPosition, null);
                }
            }
        }
    }

    private static boolean alreadyContains(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void captureHierarchy(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.mTargetExcludes;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C1 c1 = new C1(view);
                    if (z) {
                        captureStartValues(c1);
                    } else {
                        captureEndValues(c1);
                    }
                    c1.f3580I1I.add(this);
                    capturePropagationValues(c1);
                    if (z) {
                        addViewValues(this.mStartValues, view, c1);
                    } else {
                        addViewValues(this.mEndValues, view, c1);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.mTargetTypeChildExcludes.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                captureHierarchy(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    private ArrayList<Integer> excludeId(ArrayList<Integer> arrayList, int i, boolean z) {
        return i > 0 ? z ? lLi1LL.IL1Iii(arrayList, Integer.valueOf(i)) : lLi1LL.ILil(arrayList, Integer.valueOf(i)) : arrayList;
    }

    private static <T> ArrayList<T> excludeObject(ArrayList<T> arrayList, T t, boolean z) {
        return t != null ? z ? lLi1LL.IL1Iii(arrayList, t) : lLi1LL.ILil(arrayList, t) : arrayList;
    }

    private ArrayList<Class<?>> excludeType(ArrayList<Class<?>> arrayList, Class<?> cls, boolean z) {
        return cls != null ? z ? lLi1LL.IL1Iii(arrayList, cls) : lLi1LL.ILil(arrayList, cls) : arrayList;
    }

    private ArrayList<View> excludeView(ArrayList<View> arrayList, View view, boolean z) {
        return view != null ? z ? lLi1LL.IL1Iii(arrayList, view) : lLi1LL.ILil(arrayList, view) : arrayList;
    }

    private static Ll1<Animator, IL> getRunningAnimators() {
        Ll1<Animator, IL> ll1 = sRunningAnimators.get();
        if (ll1 != null) {
            return ll1;
        }
        Ll1<Animator, IL> ll12 = new Ll1<>();
        sRunningAnimators.set(ll12);
        return ll12;
    }

    private static boolean isValidMatch(int i) {
        return i >= 1 && i <= 4;
    }

    private static boolean isValueChanged(C1 c1, C1 c12, String str) {
        Object obj = c1.f3581IL1Iii.get(str);
        Object obj2 = c12.f3581IL1Iii.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void matchIds(Ll1<View, C1> ll1, Ll1<View, C1> ll12, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && isValidTarget(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && isValidTarget(view)) {
                C1 c1 = ll1.get(viewValueAt);
                C1 c12 = ll12.get(view);
                if (c1 != null && c12 != null) {
                    this.mStartValuesList.add(c1);
                    this.mEndValuesList.add(c12);
                    ll1.remove(viewValueAt);
                    ll12.remove(view);
                }
            }
        }
    }

    private void matchInstances(Ll1<View, C1> ll1, Ll1<View, C1> ll12) {
        C1 c1Remove;
        for (int size = ll1.size() - 1; size >= 0; size--) {
            View viewM1162L11I = ll1.m1162L11I(size);
            if (viewM1162L11I != null && isValidTarget(viewM1162L11I) && (c1Remove = ll12.remove(viewM1162L11I)) != null && isValidTarget(c1Remove.f3582ILil)) {
                this.mStartValuesList.add(ll1.ILL(size));
                this.mEndValuesList.add(c1Remove);
            }
        }
    }

    private void matchItemIds(Ll1<View, C1> ll1, Ll1<View, C1> ll12, Lil<View> lil, Lil<View> lil2) {
        View viewM1136lLi1LL;
        int iM1130ILl = lil.m1130ILl();
        for (int i = 0; i < iM1130ILl; i++) {
            View viewLil = lil.Lil(i);
            if (viewLil != null && isValidTarget(viewLil) && (viewM1136lLi1LL = lil2.m1136lLi1LL(lil.m1137il(i))) != null && isValidTarget(viewM1136lLi1LL)) {
                C1 c1 = ll1.get(viewLil);
                C1 c12 = ll12.get(viewM1136lLi1LL);
                if (c1 != null && c12 != null) {
                    this.mStartValuesList.add(c1);
                    this.mEndValuesList.add(c12);
                    ll1.remove(viewLil);
                    ll12.remove(viewM1136lLi1LL);
                }
            }
        }
    }

    private void matchNames(Ll1<View, C1> ll1, Ll1<View, C1> ll12, Ll1<String, View> ll13, Ll1<String, View> ll14) {
        View view;
        int size = ll13.size();
        for (int i = 0; i < size; i++) {
            View viewM1164lIiI = ll13.m1164lIiI(i);
            if (viewM1164lIiI != null && isValidTarget(viewM1164lIiI) && (view = ll14.get(ll13.m1162L11I(i))) != null && isValidTarget(view)) {
                C1 c1 = ll1.get(viewM1164lIiI);
                C1 c12 = ll12.get(view);
                if (c1 != null && c12 != null) {
                    this.mStartValuesList.add(c1);
                    this.mEndValuesList.add(c12);
                    ll1.remove(viewM1164lIiI);
                    ll12.remove(view);
                }
            }
        }
    }

    private void matchStartAndEnd(LlLLL llLLL, LlLLL llLLL2) {
        Ll1<View, C1> ll1 = new Ll1<>(llLLL.f3537IL1Iii);
        Ll1<View, C1> ll12 = new Ll1<>(llLLL2.f3537IL1Iii);
        int i = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i >= iArr.length) {
                addUnmatched(ll1, ll12);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                matchInstances(ll1, ll12);
            } else if (i2 == 2) {
                matchNames(ll1, ll12, llLLL.f944IL, llLLL2.f944IL);
            } else if (i2 == 3) {
                matchIds(ll1, ll12, llLLL.f3538ILil, llLLL2.f3538ILil);
            } else if (i2 == 4) {
                matchItemIds(ll1, ll12, llLLL.f3536I1I, llLLL2.f3536I1I);
            }
            i++;
        }
    }

    private static int[] parseMatchOrder(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if (MATCH_ID_STR.equalsIgnoreCase(strTrim)) {
                iArr[i] = 3;
            } else if (MATCH_INSTANCE_STR.equalsIgnoreCase(strTrim)) {
                iArr[i] = 1;
            } else if (MATCH_NAME_STR.equalsIgnoreCase(strTrim)) {
                iArr[i] = 2;
            } else if (MATCH_ITEM_ID_STR.equalsIgnoreCase(strTrim)) {
                iArr[i] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            }
            i++;
        }
        return iArr;
    }

    private void runAnimator(Animator animator, Ll1<Animator, IL> ll1) {
        if (animator != null) {
            animator.addListener(new ILil(ll1));
            animate(animator);
        }
    }

    public Transition addListener(IiL iiL) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(iiL);
        return this;
    }

    public Transition addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay() + animator.getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new I1I());
        animator.start();
    }

    public void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).cancel();
        }
        ArrayList<IiL> arrayList = this.mListeners;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((IiL) arrayList2.get(i)).mo1772IL(this);
        }
    }

    public abstract void captureEndValues(C1 c1);

    public void capturePropagationValues(C1 c1) {
        String[] strArrILil;
        if (this.mPropagation == null || c1.f3581IL1Iii.isEmpty() || (strArrILil = this.mPropagation.ILil()) == null) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= strArrILil.length) {
                z = true;
                break;
            } else if (!c1.f3581IL1Iii.containsKey(strArrILil[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        this.mPropagation.IL1Iii(c1);
    }

    public abstract void captureStartValues(C1 c1);

    public void captureValues(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        Ll1<String, String> ll1;
        clearValues(z);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.mTargetIds.get(i).intValue());
                if (viewFindViewById != null) {
                    C1 c1 = new C1(viewFindViewById);
                    if (z) {
                        captureStartValues(c1);
                    } else {
                        captureEndValues(c1);
                    }
                    c1.f3580I1I.add(this);
                    capturePropagationValues(c1);
                    if (z) {
                        addViewValues(this.mStartValues, viewFindViewById, c1);
                    } else {
                        addViewValues(this.mEndValues, viewFindViewById, c1);
                    }
                }
            }
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                View view = this.mTargets.get(i2);
                C1 c12 = new C1(view);
                if (z) {
                    captureStartValues(c12);
                } else {
                    captureEndValues(c12);
                }
                c12.f3580I1I.add(this);
                capturePropagationValues(c12);
                if (z) {
                    addViewValues(this.mStartValues, view, c12);
                } else {
                    addViewValues(this.mEndValues, view, c12);
                }
            }
        } else {
            captureHierarchy(viewGroup, z);
        }
        if (z || (ll1 = this.mNameOverrides) == null) {
            return;
        }
        int size = ll1.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.mStartValues.f944IL.remove(this.mNameOverrides.m1162L11I(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.mStartValues.f944IL.put(this.mNameOverrides.m1164lIiI(i4), view2);
            }
        }
    }

    public void clearValues(boolean z) {
        if (z) {
            this.mStartValues.f3537IL1Iii.clear();
            this.mStartValues.f3538ILil.clear();
            this.mStartValues.f3536I1I.ILil();
        } else {
            this.mEndValues.f3537IL1Iii.clear();
            this.mEndValues.f3538ILil.clear();
            this.mEndValues.f3536I1I.ILil();
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, C1 c1, C1 c12) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void createAnimators(android.view.ViewGroup r21, ILil.p036llL1ii.LlLLL r22, ILil.p036llL1ii.LlLLL r23, java.util.ArrayList<ILil.p036llL1ii.C1> r24, java.util.ArrayList<ILil.p036llL1ii.C1> r25) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.createAnimators(android.view.ViewGroup, ILil.ll丨L1ii.L丨lLLL, ILil.ll丨L1ii.L丨lLLL, java.util.ArrayList, java.util.ArrayList):void");
    }

    public void end() {
        int i = this.mNumInstances - 1;
        this.mNumInstances = i;
        if (i == 0) {
            ArrayList<IiL> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((IiL) arrayList2.get(i2)).I1I(this);
                }
            }
            for (int i3 = 0; i3 < this.mStartValues.f3536I1I.m1130ILl(); i3++) {
                View viewLil = this.mStartValues.f3536I1I.Lil(i3);
                if (viewLil != null) {
                    iIlLiL.Liil1L1l(viewLil, false);
                }
            }
            for (int i4 = 0; i4 < this.mEndValues.f3536I1I.m1130ILl(); i4++) {
                View viewLil2 = this.mEndValues.f3536I1I.Lil(i4);
                if (viewLil2 != null) {
                    iIlLiL.Liil1L1l(viewLil2, false);
                }
            }
            this.mEnded = true;
        }
    }

    public Transition excludeChildren(View view, boolean z) {
        this.mTargetChildExcludes = excludeView(this.mTargetChildExcludes, view, z);
        return this;
    }

    public Transition excludeTarget(View view, boolean z) {
        this.mTargetExcludes = excludeView(this.mTargetExcludes, view, z);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void forceToEnd(ViewGroup viewGroup) {
        Ll1<Animator, IL> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        I1L11L i1l11lM1752IL = IIi.m1752IL(viewGroup);
        Ll1 ll1 = new Ll1(runningAnimators);
        runningAnimators.clear();
        for (int i = size - 1; i >= 0; i--) {
            IL il = (IL) ll1.m1164lIiI(i);
            if (il.f4294IL1Iii != null && i1l11lM1752IL != null && i1l11lM1752IL.equals(il.f1876IL)) {
                ((Animator) ll1.m1162L11I(i)).end();
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        iILLL1 iilll1 = this.mEpicenterCallback;
        if (iilll1 == null) {
            return null;
        }
        return iilll1.IL1Iii(this);
    }

    public iILLL1 getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        if (r3 < 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r8 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
    
        r7 = r6.mEndValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
    
        r7 = r6.mStartValuesList;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        return r7.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ILil.p036llL1ii.C1 getMatchedTransitionValues(android.view.View r7, boolean r8) {
        /*
            r6 = this;
            androidx.transition.TransitionSet r0 = r6.mParent
            if (r0 == 0) goto L9
            ILil.ll丨L1ii.丨丨丨1丨 r7 = r0.getMatchedTransitionValues(r7, r8)
            return r7
        L9:
            if (r8 == 0) goto Le
            java.util.ArrayList<ILil.ll丨L1ii.丨丨丨1丨> r0 = r6.mStartValuesList
            goto L10
        Le:
            java.util.ArrayList<ILil.ll丨L1ii.丨丨丨1丨> r0 = r6.mEndValuesList
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = -1
            r4 = 0
        L1a:
            if (r4 >= r2) goto L2e
            java.lang.Object r5 = r0.get(r4)
            ILil.ll丨L1ii.丨丨丨1丨 r5 = (ILil.p036llL1ii.C1) r5
            if (r5 != 0) goto L25
            return r1
        L25:
            android.view.View r5 = r5.f3582ILil
            if (r5 != r7) goto L2b
            r3 = r4
            goto L2e
        L2b:
            int r4 = r4 + 1
            goto L1a
        L2e:
            if (r3 < 0) goto L3e
            if (r8 == 0) goto L35
            java.util.ArrayList<ILil.ll丨L1ii.丨丨丨1丨> r7 = r6.mEndValuesList
            goto L37
        L35:
            java.util.ArrayList<ILil.ll丨L1ii.丨丨丨1丨> r7 = r6.mStartValuesList
        L37:
            java.lang.Object r7 = r7.get(r3)
            r1 = r7
            ILil.ll丨L1ii.丨丨丨1丨 r1 = (ILil.p036llL1ii.C1) r1
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.getMatchedTransitionValues(android.view.View, boolean):ILil.ll丨L1ii.丨丨丨1丨");
    }

    public String getName() {
        return this.mName;
    }

    public PathMotion getPathMotion() {
        return this.mPathMotion;
    }

    public llliI getPropagation() {
        return this.mPropagation;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public C1 getTransitionValues(View view, boolean z) {
        TransitionSet transitionSet = this.mParent;
        if (transitionSet != null) {
            return transitionSet.getTransitionValues(view, z);
        }
        return (z ? this.mStartValues : this.mEndValues).f3537IL1Iii.get(view);
    }

    public boolean isTransitionRequired(C1 c1, C1 c12) {
        if (c1 == null || c12 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator<String> it = c1.f3581IL1Iii.keySet().iterator();
            while (it.hasNext()) {
                if (isValueChanged(c1, c12, it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!isValueChanged(c1, c12, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null && iIlLiL.llI(view) != null && this.mTargetNameExcludes.contains(iIlLiL.llI(view))) {
            return false;
        }
        if ((this.mTargetIds.size() == 0 && this.mTargets.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || this.mTargetIds.contains(Integer.valueOf(id)) || this.mTargets.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.mTargetNames;
        if (arrayList6 != null && arrayList6.contains(iIlLiL.llI(view))) {
            return true;
        }
        if (this.mTargetTypes != null) {
            for (int i2 = 0; i2 < this.mTargetTypes.size(); i2++) {
                if (this.mTargetTypes.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void pause(View view) {
        if (this.mEnded) {
            return;
        }
        Ll1<Animator, IL> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        I1L11L i1l11lM1752IL = IIi.m1752IL(view);
        for (int i = size - 1; i >= 0; i--) {
            IL ilM1164lIiI = runningAnimators.m1164lIiI(i);
            if (ilM1164lIiI.f4294IL1Iii != null && i1l11lM1752IL.equals(ilM1164lIiI.f1876IL)) {
                ILil.p036llL1ii.IL1Iii.ILil(runningAnimators.m1162L11I(i));
            }
        }
        ArrayList<IiL> arrayList = this.mListeners;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((IiL) arrayList2.get(i2)).ILil(this);
            }
        }
        this.mPaused = true;
    }

    public void playTransition(ViewGroup viewGroup) {
        IL il;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        matchStartAndEnd(this.mStartValues, this.mEndValues);
        Ll1<Animator, IL> runningAnimators = getRunningAnimators();
        int size = runningAnimators.size();
        I1L11L i1l11lM1752IL = IIi.m1752IL(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorM1162L11I = runningAnimators.m1162L11I(i);
            if (animatorM1162L11I != null && (il = runningAnimators.get(animatorM1162L11I)) != null && il.f4294IL1Iii != null && i1l11lM1752IL.equals(il.f1876IL)) {
                C1 c1 = il.f4293I1I;
                View view = il.f4294IL1Iii;
                C1 transitionValues = getTransitionValues(view, true);
                C1 matchedTransitionValues = getMatchedTransitionValues(view, true);
                if (transitionValues == null && matchedTransitionValues == null) {
                    matchedTransitionValues = this.mEndValues.f3537IL1Iii.get(view);
                }
                if (!(transitionValues == null && matchedTransitionValues == null) && il.f4296Ilil.isTransitionRequired(c1, matchedTransitionValues)) {
                    if (animatorM1162L11I.isRunning() || animatorM1162L11I.isStarted()) {
                        animatorM1162L11I.cancel();
                    } else {
                        runningAnimators.remove(animatorM1162L11I);
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        runAnimators();
    }

    public Transition removeListener(IiL iiL) {
        ArrayList<IiL> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(iiL);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public Transition removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                Ll1<Animator, IL> runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                I1L11L i1l11lM1752IL = IIi.m1752IL(view);
                for (int i = size - 1; i >= 0; i--) {
                    IL ilM1164lIiI = runningAnimators.m1164lIiI(i);
                    if (ilM1164lIiI.f4294IL1Iii != null && i1l11lM1752IL.equals(ilM1164lIiI.f1876IL)) {
                        ILil.p036llL1ii.IL1Iii.I1I(runningAnimators.m1162L11I(i));
                    }
                }
                ArrayList<IiL> arrayList = this.mListeners;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((IiL) arrayList2.get(i2)).Ilil(this);
                    }
                }
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        Ll1<Animator, IL> runningAnimators = getRunningAnimators();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (runningAnimators.containsKey(next)) {
                start();
                runAnimator(next, runningAnimators);
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    public Transition setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(iILLL1 iilll1) {
        this.mEpicenterCallback = iilll1;
    }

    public Transition setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!isValidMatch(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (alreadyContains(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = pathMotion;
        }
    }

    public void setPropagation(llliI lllii) {
        this.mPropagation = lllii;
    }

    public Transition setSceneRoot(ViewGroup viewGroup) {
        this.mSceneRoot = viewGroup;
        return this;
    }

    public Transition setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            ArrayList<IiL> arrayList = this.mListeners;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.mListeners.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((IiL) arrayList2.get(i)).IL1Iii(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString() {
        return toString(BuildConfig.FLAVOR);
    }

    public Transition addTarget(int i) {
        if (i != 0) {
            this.mTargetIds.add(Integer.valueOf(i));
        }
        return this;
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Transition mo2588clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.mAnimators = new ArrayList<>();
            transition.mStartValues = new LlLLL();
            transition.mEndValues = new LlLLL();
            transition.mStartValuesList = null;
            transition.mEndValuesList = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Transition excludeChildren(int i, boolean z) {
        this.mTargetIdChildExcludes = excludeId(this.mTargetIdChildExcludes, i, z);
        return this;
    }

    public Transition excludeTarget(int i, boolean z) {
        this.mTargetIdExcludes = excludeId(this.mTargetIdExcludes, i, z);
        return this;
    }

    public Transition removeTarget(int i) {
        if (i != 0) {
            this.mTargetIds.remove(Integer.valueOf(i));
        }
        return this;
    }

    public String toString(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.mDuration != -1) {
            str2 = str2 + "dur(" + this.mDuration + ") ";
        }
        if (this.mStartDelay != -1) {
            str2 = str2 + "dly(" + this.mStartDelay + ") ";
        }
        if (this.mInterpolator != null) {
            str2 = str2 + "interp(" + this.mInterpolator + ") ";
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.mTargetIds.size() > 0) {
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.mTargetIds.get(i);
            }
        }
        if (this.mTargets.size() > 0) {
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.mTargets.get(i2);
            }
        }
        return str3 + ")";
    }

    public Transition addTarget(String str) {
        if (this.mTargetNames == null) {
            this.mTargetNames = new ArrayList<>();
        }
        this.mTargetNames.add(str);
        return this;
    }

    public Transition excludeChildren(Class<?> cls, boolean z) {
        this.mTargetTypeChildExcludes = excludeType(this.mTargetTypeChildExcludes, cls, z);
        return this;
    }

    public Transition excludeTarget(String str, boolean z) {
        this.mTargetNameExcludes = excludeObject(this.mTargetNameExcludes, str, z);
        return this;
    }

    public Transition removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public Transition excludeTarget(Class<?> cls, boolean z) {
        this.mTargetTypeExcludes = excludeType(this.mTargetTypeExcludes, cls, z);
        return this;
    }

    public Transition removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public Transition addTarget(Class<?> cls) {
        if (this.mTargetTypes == null) {
            this.mTargetTypes = new ArrayList<>();
        }
        this.mTargetTypes.add(cls);
        return this;
    }

    @SuppressLint({"RestrictedApi"})
    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f3506IL1Iii);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jM1513iILLL1 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jM1513iILLL1 >= 0) {
            setDuration(jM1513iILLL1);
        }
        long jM1513iILLL12 = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1513iILLL1(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (jM1513iILLL12 > 0) {
            setStartDelay(jM1513iILLL12);
        }
        int iM1510IiL = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1510IiL(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iM1510IiL > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, iM1510IiL));
        }
        String strM1512L11I = ILil.p020IiL.p027lLi1LL.I1I.IiL.m1512L11I(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strM1512L11I != null) {
            setMatchOrder(parseMatchOrder(strM1512L11I));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
