package ILil.ILL.IL1Iii;

import ILil.ILL.IL1Iii.IiL;
import ILil.p020IiL.p021ILl.llL1ii;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.iIi1;
import ILil.p034lIiI.lIlii;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: FragmentManagerImpl.java */
/* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public final class L11I extends ILil.ILL.IL1Iii.IiL implements LayoutInflater.Factory2 {

    /* renamed from: L丨1l, reason: contains not printable characters */
    public static boolean f320L1l = false;
    public boolean I11L;
    public Fragment I11li1;
    public OnBackPressedDispatcher ILL;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ArrayList<Integer> f322ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f2761Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ArrayList<Ll1> f323IL;
    public ArrayList<Fragment> LL1IL;
    public ArrayList<IiL.ILil> Lil;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ArrayList<ILil.ILL.IL1Iii.IL1Iii> f327L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public ArrayList<ILil.ILL.IL1Iii.IL1Iii> f328LlLLL;
    public ILil.ILL.IL1Iii.I1I iIi1;
    public Fragment iIlLiL;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public ArrayList<ILil.ILL.IL1Iii.IL1Iii> f331lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public ArrayList<Boolean> f332lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public ILil.ILL.IL1Iii.iILLL1 f333lIlii;
    public C0108il llI;
    public boolean llliI;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ArrayList<Fragment> f336il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f337lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public boolean f338l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public ArrayList<C0106ILl> f339;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f3411;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static final Interpolator f321iILLl = new DecelerateInterpolator(2.5f);

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public static final Interpolator f319IIi = new DecelerateInterpolator(1.5f);

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f335lLi1LL = 0;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ArrayList<Fragment> f329iILLL1 = new ArrayList<>();

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final HashMap<String, Fragment> f324IiL = new HashMap<>();

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final ILil.IL1Iii.ILil f326Ll1 = new IL1Iii(false);
    public final CopyOnWriteArrayList<C0107il> LlLI1 = new CopyOnWriteArrayList<>();

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f334llL1ii = 0;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Bundle f325L111 = null;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public SparseArray<Parcelable> f340LLlI1 = null;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public Runnable f330l1IIi1 = new ILil();

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$I1I */
    public class I1I implements Animation.AnimationListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f2763IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Fragment f2764ILil;

        /* compiled from: FragmentManagerImpl.java */
        /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$I1I$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                if (I1I.this.f2764ILil.getAnimatingAway() != null) {
                    I1I.this.f2764ILil.setAnimatingAway(null);
                    I1I i1i = I1I.this;
                    L11I l11i = L11I.this;
                    Fragment fragment = i1i.f2764ILil;
                    l11i.m709IL11L(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
                }
            }
        }

        public I1I(ViewGroup viewGroup, Fragment fragment) {
            this.f2763IL1Iii = viewGroup;
            this.f2764ILil = fragment;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2763IL1Iii.post(new IL1Iii());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends ILil.IL1Iii.ILil {
        public IL1Iii(boolean z) {
            super(z);
        }

        @Override // ILil.IL1Iii.ILil
        public void ILil() throws Resources.NotFoundException {
            L11I.this.LIlLi();
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$ILL */
    public static class ILL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public static final int[] f2767IL1Iii = {R.attr.name, R.attr.id, R.attr.tag};
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$ILil */
    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            L11I.this.I1IILIIL();
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C0106ILl implements Fragment.iILLL1 {

        /* renamed from: I1I, reason: collision with root package name */
        public int f2769I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f2770IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final ILil.ILL.IL1Iii.IL1Iii f2771ILil;

        public C0106ILl(ILil.ILL.IL1Iii.IL1Iii iL1Iii, boolean z) {
            this.f2770IL1Iii = z;
            this.f2771ILil = iL1Iii;
        }

        public void I1I() throws Resources.NotFoundException {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = this.f2771ILil;
            iL1Iii.f283lIlii.m763lL(iL1Iii, this.f2770IL1Iii, false, false);
        }

        @Override // androidx.fragment.app.Fragment.iILLL1
        public void IL1Iii() {
            this.f2769I1I++;
        }

        @Override // androidx.fragment.app.Fragment.iILLL1
        public void ILil() {
            int i = this.f2769I1I - 1;
            this.f2769I1I = i;
            if (i != 0) {
                return;
            }
            this.f2771ILil.f283lIlii.m769l1L();
        }

        public boolean Ilil() {
            return this.f2769I1I == 0;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m772IL() throws Resources.NotFoundException {
            boolean z = this.f2769I1I > 0;
            L11I l11i = this.f2771ILil.f283lIlii;
            int size = l11i.f329iILLL1.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = l11i.f329iILLL1.get(i);
                fragment.setOnStartEnterTransitionListener(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = this.f2771ILil;
            iL1Iii.f283lIlii.m763lL(iL1Iii, this.f2770IL1Iii, !z, true);
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$I丨L, reason: invalid class name */
    public class IL extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Fragment f2772I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f2773IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f2774ILil;

        public IL(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f2773IL1Iii = viewGroup;
            this.f2774ILil = view;
            this.f2772I1I = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
            this.f2773IL1Iii.endViewTransition(this.f2774ILil);
            Animator animator2 = this.f2772I1I.getAnimator();
            this.f2772I1I.setAnimator(null);
            if (animator2 == null || this.f2773IL1Iii.indexOfChild(this.f2774ILil) >= 0) {
                return;
            }
            L11I l11i = L11I.this;
            Fragment fragment = this.f2772I1I;
            l11i.m709IL11L(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$Ll丨1, reason: invalid class name */
    public interface Ll1 {
        boolean IL1Iii(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends ILil.ILL.IL1Iii.lLi1LL {
        public iILLL1() {
        }

        @Override // ILil.ILL.IL1Iii.lLi1LL
        public Fragment IL1Iii(ClassLoader classLoader, String str) {
            ILil.ILL.IL1Iii.iILLL1 iilll1 = L11I.this.f333lIlii;
            return iilll1.IL1Iii(iilll1.m781lLi1LL(), str, null);
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$lIi丨I, reason: invalid class name */
    public class lIiI implements Ll1 {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f2781I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final String f2782IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f2783ILil;

        public lIiI(String str, int i, int i2) {
            this.f2782IL1Iii = str;
            this.f2783ILil = i;
            this.f2781I1I = i2;
        }

        @Override // ILil.ILL.IL1Iii.L11I.Ll1
        public boolean IL1Iii(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = L11I.this.I11li1;
            if (fragment == null || this.f2783ILil >= 0 || this.f2782IL1Iii != null || !fragment.getChildFragmentManager().mo672IiL()) {
                return L11I.this.m706I11IIi(arrayList, arrayList2, this.f2782IL1Iii, this.f2783ILil, this.f2781I1I);
            }
            return false;
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AnimatorListenerAdapter {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Fragment f2784I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f2785IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f2786ILil;

        public lLi1LL(L11I l11i, ViewGroup viewGroup, View view, Fragment fragment) {
            this.f2785IL1Iii = viewGroup;
            this.f2786ILil = view;
            this.f2784I1I = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2785IL1Iii.endViewTransition(this.f2786ILil);
            animator.removeListener(this);
            Fragment fragment = this.f2784I1I;
            View view = fragment.mView;
            if (view == null || !fragment.mHidden) {
                return;
            }
            view.setVisibility(8);
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C0107il {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final IiL.IL1Iii f2787IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final boolean f2788ILil;
    }

    /* renamed from: Il丨iLL1i, reason: contains not printable characters */
    public static int m702IliLL1i(int i, boolean z) {
        if (i == 4097) {
            return z ? 1 : 2;
        }
        if (i == 4099) {
            return z ? 5 : 6;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    /* renamed from: Li1丨IL1, reason: contains not printable characters */
    public static IiL m703Li1IL1(float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f321iILLl);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f319IIi);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new IiL(animationSet);
    }

    public static int Ll1(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i != 4099) {
            return i != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    /* renamed from: iLiLI丨, reason: contains not printable characters */
    public static IiL m704iLiLI(float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f319IIi);
        alphaAnimation.setDuration(220L);
        return new IiL(alphaAnimation);
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static void m705lIIiIlL(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = arrayList.get(i);
            if (arrayList2.get(i).booleanValue()) {
                iL1Iii.Lil(-1);
                iL1Iii.iIlLiL(i == i2 + (-1));
            } else {
                iL1Iii.Lil(1);
                iL1Iii.iIi1();
            }
            i++;
        }
    }

    public void I1() throws Resources.NotFoundException {
        if (this.f3411) {
            this.f3411 = false;
            Li();
        }
    }

    /* renamed from: I11II丨i, reason: contains not printable characters */
    public boolean m706I11IIi(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList3 = this.f327L11I;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f327L11I.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    ILil.ILL.IL1Iii.IL1Iii iL1Iii = this.f327L11I.get(size2);
                    if ((str != null && str.equals(iL1Iii.m637lL())) || (i >= 0 && i == iL1Iii.iIlLiL)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        ILil.ILL.IL1Iii.IL1Iii iL1Iii2 = this.f327L11I.get(size2);
                        if (str == null || !str.equals(iL1Iii2.m637lL())) {
                            if (i < 0 || i != iL1Iii2.iIlLiL) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            } else {
                i3 = -1;
            }
            if (i3 == this.f327L11I.size() - 1) {
                return false;
            }
            for (int size3 = this.f327L11I.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f327L11I.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void I11L(Fragment fragment) throws Resources.NotFoundException {
        Animator animator;
        if (fragment.mView != null) {
            IiL iiLLLIL1 = lLIL1(fragment, fragment.getNextTransition(), !fragment.mHidden, fragment.getNextTransitionStyle());
            if (iiLLLIL1 == null || (animator = iiLLLIL1.f2776ILil) == null) {
                if (iiLLLIL1 != null) {
                    fragment.mView.startAnimation(iiLLLIL1.f2775IL1Iii);
                    iiLLLIL1.f2775IL1Iii.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                animator.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    ViewGroup viewGroup = fragment.mContainer;
                    View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    iiLLLIL1.f2776ILil.addListener(new lLi1LL(this, viewGroup, view, fragment));
                }
                iiLLLIL1.f2776ILil.start();
            }
        }
        if (fragment.mAdded && m753IillIi(fragment)) {
            this.f337lL = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    public final void I11li1() {
        this.f2761Ilil = false;
        this.f332lIII.clear();
        this.f328LlLLL.clear();
    }

    @Override // ILil.ILL.IL1Iii.IiL
    public boolean I1I() throws Resources.NotFoundException {
        boolean zI1IILIIL = I1IILIIL();
        LL();
        return zI1IILIIL;
    }

    public boolean I1IILIIL() throws Resources.NotFoundException {
        lL(true);
        boolean z = false;
        while (m730iI1LI(this.f328LlLLL, this.f332lIII)) {
            this.f2761Ilil = true;
            try {
                lI11lLL(this.f328LlLLL, this.f332lIII);
                I11li1();
                z = true;
            } catch (Throwable th) {
                I11li1();
                throw th;
            }
        }
        m755L();
        I1();
        m743lIlii();
        return z;
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public void m707I1L11L(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m707I1L11L(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m676ILl(this, fragment);
            }
        }
    }

    public void IIi1II(Fragment fragment) throws Resources.NotFoundException {
        if (fragment == null) {
            return;
        }
        if (!this.f324IiL.containsKey(fragment.mWho)) {
            if (f320L1l) {
                Log.v("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f334llL1ii + "since it is not added to " + this);
                return;
            }
            return;
        }
        int iMin = this.f334llL1ii;
        if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, 0);
        }
        m709IL11L(fragment, iMin, fragment.getNextTransition(), fragment.getNextTransitionStyle(), false);
        if (fragment.mView != null) {
            Fragment fragmentLiil1L1l = Liil1L1l(fragment);
            if (fragmentLiil1L1l != null) {
                View view = fragmentLiil1L1l.mView;
                ViewGroup viewGroup = fragment.mContainer;
                int iIndexOfChild = viewGroup.indexOfChild(view);
                int iIndexOfChild2 = viewGroup.indexOfChild(fragment.mView);
                if (iIndexOfChild2 < iIndexOfChild) {
                    viewGroup.removeViewAt(iIndexOfChild2);
                    viewGroup.addView(fragment.mView, iIndexOfChild);
                }
            }
            if (fragment.mIsNewlyAdded && fragment.mContainer != null) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    fragment.mView.setAlpha(f);
                }
                fragment.mPostponedAlpha = 0.0f;
                fragment.mIsNewlyAdded = false;
                IiL iiLLLIL1 = lLIL1(fragment, fragment.getNextTransition(), true, fragment.getNextTransitionStyle());
                if (iiLLLIL1 != null) {
                    Animation animation = iiLLLIL1.f2775IL1Iii;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        iiLLLIL1.f2776ILil.setTarget(fragment.mView);
                        iiLLLIL1.f2776ILil.start();
                    }
                }
            }
        }
        if (fragment.mHiddenChanged) {
            I11L(fragment);
        }
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m708IIiI(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m708IIiI(fragment, bundle, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m684il(this, fragment, bundle);
            }
        }
    }

    public void IL1(Parcelable parcelable) throws Resources.NotFoundException {
        FragmentState next;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f4120ILil == null) {
            return;
        }
        for (Fragment fragment : this.llI.m787IiL()) {
            if (f320L1l) {
                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
            }
            Iterator<FragmentState> it = fragmentManagerState.f4120ILil.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.f4122I1I.equals(fragment.mWho)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next == null) {
                if (f320L1l) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f4120ILil);
                }
                m709IL11L(fragment, 1, 0, 0, false);
                fragment.mRemoving = true;
                m709IL11L(fragment, 0, 0, 0, false);
            } else {
                next.Lil = fragment;
                fragment.mSavedViewState = null;
                fragment.mBackStackNesting = 0;
                fragment.mInLayout = false;
                fragment.mAdded = false;
                Fragment fragment2 = fragment.mTarget;
                fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
                fragment.mTarget = null;
                Bundle bundle = next.f1746ILl;
                if (bundle != null) {
                    bundle.setClassLoader(this.f333lIlii.m781lLi1LL().getClassLoader());
                    fragment.mSavedViewState = next.f1746ILl.getSparseParcelableArray("android:view_state");
                    fragment.mSavedFragmentState = next.f1746ILl;
                }
            }
        }
        this.f324IiL.clear();
        Iterator<FragmentState> it2 = fragmentManagerState.f4120ILil.iterator();
        while (it2.hasNext()) {
            FragmentState next2 = it2.next();
            if (next2 != null) {
                Fragment fragmentIL1Iii = next2.IL1Iii(this.f333lIlii.m781lLi1LL().getClassLoader(), Ilil());
                fragmentIL1Iii.mFragmentManager = this;
                if (f320L1l) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentIL1Iii.mWho + "): " + fragmentIL1Iii);
                }
                this.f324IiL.put(fragmentIL1Iii.mWho, fragmentIL1Iii);
                next2.Lil = null;
            }
        }
        this.f329iILLL1.clear();
        ArrayList<String> arrayList = fragmentManagerState.f4119I1I;
        if (arrayList != null) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String next3 = it3.next();
                Fragment fragment3 = this.f324IiL.get(next3);
                if (fragment3 == null) {
                    m716LIIlL(new IllegalStateException("No instantiated fragment for (" + next3 + ")"));
                    throw null;
                }
                fragment3.mAdded = true;
                if (f320L1l) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + next3 + "): " + fragment3);
                }
                if (this.f329iILLL1.contains(fragment3)) {
                    throw new IllegalStateException("Already added " + fragment3);
                }
                synchronized (this.f329iILLL1) {
                    this.f329iILLL1.add(fragment3);
                }
            }
        }
        if (fragmentManagerState.f1744IL != null) {
            this.f327L11I = new ArrayList<>(fragmentManagerState.f1744IL.length);
            int i = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.f1744IL;
                if (i >= backStackStateArr.length) {
                    break;
                }
                ILil.ILL.IL1Iii.IL1Iii IL1Iii2 = backStackStateArr[i].IL1Iii(this);
                if (f320L1l) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + IL1Iii2.iIlLiL + "): " + IL1Iii2);
                    PrintWriter printWriter = new PrintWriter(new ILil.p020IiL.p026lIiI.ILil("FragmentManager"));
                    IL1Iii2.m634lIlii("  ", printWriter, false);
                    printWriter.close();
                }
                this.f327L11I.add(IL1Iii2);
                int i2 = IL1Iii2.iIlLiL;
                if (i2 >= 0) {
                    m719LLil(i2, IL1Iii2);
                }
                i++;
            }
        } else {
            this.f327L11I = null;
        }
        String str = fragmentManagerState.f4121Ilil;
        if (str != null) {
            Fragment fragment4 = this.f324IiL.get(str);
            this.I11li1 = fragment4;
            iIilII1(fragment4);
        }
        this.f335lLi1LL = fragmentManagerState.f1745lLi1LL;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* renamed from: IL11L丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m709IL11L(androidx.fragment.app.Fragment r19, int r20, int r21, int r22, boolean r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.ILL.IL1Iii.L11I.m709IL11L(androidx.fragment.app.Fragment, int, int, int, boolean):void");
    }

    @Override // ILil.ILL.IL1Iii.IiL
    public ILil.ILL.IL1Iii.ILL IL1Iii() {
        return new ILil.ILL.IL1Iii.IL1Iii(this);
    }

    public Fragment ILI1Ll(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragment = this.f324IiL.get(string);
        if (fragment != null) {
            return fragment;
        }
        m716LIIlL(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        throw null;
    }

    public void ILL(ILil.ILL.IL1Iii.IL1Iii iL1Iii) {
        if (this.f327L11I == null) {
            this.f327L11I = new ArrayList<>();
        }
        this.f327L11I.add(iL1Iii);
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean m710ILLIi(MenuItem menuItem) {
        if (this.f334llL1ii < 1) {
            return false;
        }
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @Override // ILil.ILL.IL1Iii.IiL
    public void ILil(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String str2 = str + "    ";
        if (!this.f324IiL.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.f324IiL.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.f329iILLL1.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size5; i++) {
                Fragment fragment2 = this.f329iILLL1.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f336il;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size4; i2++) {
                Fragment fragment3 = this.f336il.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList2 = this.f327L11I;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ILil.ILL.IL1Iii.IL1Iii iL1Iii = this.f327L11I.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(iL1Iii.toString());
                iL1Iii.m635llL1ii(str2, printWriter);
            }
        }
        synchronized (this) {
            ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList3 = this.f331lIiI;
            if (arrayList3 != null && (size2 = arrayList3.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj = (ILil.ILL.IL1Iii.IL1Iii) this.f331lIiI.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
            ArrayList<Integer> arrayList4 = this.f322ILl;
            if (arrayList4 != null && arrayList4.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f322ILl.toArray()));
            }
        }
        ArrayList<Ll1> arrayList5 = this.f323IL;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i5 = 0; i5 < size; i5++) {
                Object obj2 = (Ll1) this.f323IL.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(obj2);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f333lIlii);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.iIi1);
        if (this.iIlLiL != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.iIlLiL);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f334llL1ii);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I11L);
        printWriter.print(" mStopped=");
        printWriter.print(this.llliI);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f338l);
        if (this.f337lL) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f337lL);
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public int m711ILl(ILil.ILL.IL1Iii.IL1Iii iL1Iii) {
        synchronized (this) {
            ArrayList<Integer> arrayList = this.f322ILl;
            if (arrayList != null && arrayList.size() > 0) {
                int iIntValue = this.f322ILl.remove(r0.size() - 1).intValue();
                if (f320L1l) {
                    Log.v("FragmentManager", "Adding back stack index " + iIntValue + " with " + iL1Iii);
                }
                this.f331lIiI.set(iIntValue, iL1Iii);
                return iIntValue;
            }
            if (this.f331lIiI == null) {
                this.f331lIiI = new ArrayList<>();
            }
            int size = this.f331lIiI.size();
            if (f320L1l) {
                Log.v("FragmentManager", "Setting back stack index " + size + " to " + iL1Iii);
            }
            this.f331lIiI.add(iL1Iii);
            return size;
        }
    }

    @Override // ILil.ILL.IL1Iii.IiL
    public ILil.ILL.IL1Iii.lLi1LL Ilil() {
        if (super.Ilil() == ILil.ILL.IL1Iii.IiL.f2741I1I) {
            Fragment fragment = this.iIlLiL;
            if (fragment != null) {
                return fragment.mFragmentManager.Ilil();
            }
            m673L11I(new iILLL1());
        }
        return super.Ilil();
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public void m712I() throws Resources.NotFoundException {
        this.I11L = false;
        this.llliI = false;
        m732iiIIi11(3);
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public void m713IIi(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m713IIi(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m677IL(this, fragment);
            }
        }
    }

    @Override // ILil.ILL.IL1Iii.IiL
    /* renamed from: I丨L */
    public Fragment mo671IL(String str) {
        if (str != null) {
            for (int size = this.f329iILLL1.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f329iILLL1.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.f324IiL.values()) {
            if (fragment2 != null && str.equals(fragment2.mTag)) {
                return fragment2;
            }
        }
        return null;
    }

    @Override // ILil.ILL.IL1Iii.IiL
    /* renamed from: I丨iL */
    public boolean mo672IiL() {
        iIlLiL();
        return m765llI11I(null, -1, 0);
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m714L11(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m714L11(fragment, bundle, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m678IiL(this, fragment, bundle);
            }
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m715L111() throws Resources.NotFoundException {
        this.f338l = true;
        I1IILIIL();
        m732iiIIi11(0);
        this.f333lIlii = null;
        this.iIi1 = null;
        this.iIlLiL = null;
        if (this.ILL != null) {
            this.f326Ll1.m624IL();
            this.ILL = null;
        }
    }

    public void L1iI1(Ll1 ll1, boolean z) {
        if (!z) {
            iIlLiL();
        }
        synchronized (this) {
            if (!this.f338l && this.f333lIlii != null) {
                if (this.f323IL == null) {
                    this.f323IL = new ArrayList<>();
                }
                this.f323IL.add(ll1);
                m769l1L();
                return;
            }
            if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    public void L1ii1() {
        this.I11L = false;
        this.llliI = false;
        int size = this.f329iILLL1.size();
        for (int i = 0; i < size; i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void L1li1(Fragment fragment) throws Resources.NotFoundException {
        m709IL11L(fragment, this.f334llL1ii, 0, 0, false);
    }

    public Fragment LI11(int i) {
        for (int size = this.f329iILLL1.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f329iILLL1.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.f324IiL.values()) {
            if (fragment2 != null && fragment2.mFragmentId == i) {
                return fragment2;
            }
        }
        return null;
    }

    public lIlii LII(Fragment fragment) {
        return this.llI.m789L11I(fragment);
    }

    /* renamed from: LIIl丨丨L, reason: contains not printable characters */
    public final void m716LIIlL(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ILil.p020IiL.p026lIiI.ILil("FragmentManager"));
        ILil.ILL.IL1Iii.iILLL1 iilll1 = this.f333lIlii;
        if (iilll1 != null) {
            try {
                iilll1.mo776L11I("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            ILil("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public Parcelable LIiiILi() throws Resources.NotFoundException {
        ArrayList<String> arrayList;
        int size;
        LL();
        m757i11i();
        I1IILIIL();
        this.I11L = true;
        BackStackState[] backStackStateArr = null;
        if (this.f324IiL.isEmpty()) {
            return null;
        }
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(this.f324IiL.size());
        boolean z = false;
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null) {
                if (fragment.mFragmentManager != this) {
                    m716LIIlL(new IllegalStateException("Failure saving state: active " + fragment + " was removed from the FragmentManager"));
                    throw null;
                }
                FragmentState fragmentState = new FragmentState(fragment);
                arrayList2.add(fragmentState);
                if (fragment.mState <= 0 || fragmentState.f1746ILl != null) {
                    fragmentState.f1746ILl = fragment.mSavedFragmentState;
                } else {
                    fragmentState.f1746ILl = lIlIl(fragment);
                    String str = fragment.mTargetWho;
                    if (str != null) {
                        Fragment fragment2 = this.f324IiL.get(str);
                        if (fragment2 == null) {
                            m716LIIlL(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.mTargetWho));
                            throw null;
                        }
                        if (fragmentState.f1746ILl == null) {
                            fragmentState.f1746ILl = new Bundle();
                        }
                        m750IL1iLI(fragmentState.f1746ILl, "android:target_state", fragment2);
                        int i = fragment.mTargetRequestCode;
                        if (i != 0) {
                            fragmentState.f1746ILl.putInt("android:target_req_state", i);
                        }
                    }
                }
                if (f320L1l) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragmentState.f1746ILl);
                }
                z = true;
            }
        }
        if (!z) {
            if (f320L1l) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        int size2 = this.f329iILLL1.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            Iterator<Fragment> it = this.f329iILLL1.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (next.mFragmentManager != this) {
                    m716LIIlL(new IllegalStateException("Failure saving state: active " + next + " was removed from the FragmentManager"));
                    throw null;
                }
                if (f320L1l) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList3 = this.f327L11I;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i2 = 0; i2 < size; i2++) {
                backStackStateArr[i2] = new BackStackState(this.f327L11I.get(i2));
                if (f320L1l) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f327L11I.get(i2));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f4120ILil = arrayList2;
        fragmentManagerState.f4119I1I = arrayList;
        fragmentManagerState.f1744IL = backStackStateArr;
        Fragment fragment3 = this.I11li1;
        if (fragment3 != null) {
            fragmentManagerState.f4121Ilil = fragment3.mWho;
        }
        fragmentManagerState.f1745lLi1LL = this.f335lLi1LL;
        return fragmentManagerState;
    }

    public void LIlLi() throws Resources.NotFoundException {
        I1IILIIL();
        if (this.f326Ll1.I1I()) {
            mo672IiL();
        } else {
            this.ILL.I1I();
        }
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public boolean m717LIl(Menu menu) {
        if (this.f334llL1ii < 1) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m718LIll(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m718LIll(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.Ilil(this, fragment);
            }
        }
    }

    public final void LL() throws Resources.NotFoundException {
        if (this.f339 != null) {
            while (!this.f339.isEmpty()) {
                this.f339.remove(0).m772IL();
            }
        }
    }

    public boolean LL1IL(Menu menu, MenuInflater menuInflater) {
        if (this.f334llL1ii < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f336il != null) {
            for (int i2 = 0; i2 < this.f336il.size(); i2++) {
                Fragment fragment2 = this.f336il.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f336il = arrayList;
        return z;
    }

    public void LLL(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).LLL(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m679Ll1(this, fragment);
            }
        }
    }

    /* renamed from: LLi丨l, reason: contains not printable characters */
    public void m719LLil(int i, ILil.ILL.IL1Iii.IL1Iii iL1Iii) {
        synchronized (this) {
            if (this.f331lIiI == null) {
                this.f331lIiI = new ArrayList<>();
            }
            int size = this.f331lIiI.size();
            if (i < size) {
                if (f320L1l) {
                    Log.v("FragmentManager", "Setting back stack index " + i + " to " + iL1Iii);
                }
                this.f331lIiI.set(i, iL1Iii);
            } else {
                while (size < i) {
                    this.f331lIiI.add(null);
                    if (this.f322ILl == null) {
                        this.f322ILl = new ArrayList<>();
                    }
                    if (f320L1l) {
                        Log.v("FragmentManager", "Adding available back stack index " + size);
                    }
                    this.f322ILl.add(Integer.valueOf(size));
                    size++;
                }
                if (f320L1l) {
                    Log.v("FragmentManager", "Adding back stack index " + i + " with " + iL1Iii);
                }
                this.f331lIiI.add(iL1Iii);
            }
        }
    }

    /* renamed from: LL丨, reason: contains not printable characters */
    public final int m720LL(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, ILil.Ilil.lIiI<Fragment> liii) throws Resources.NotFoundException {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = arrayList.get(i4);
            boolean zBooleanValue = arrayList2.get(i4).booleanValue();
            if (iL1Iii.m6381() && !iL1Iii.llliI(arrayList, i4 + 1, i2)) {
                if (this.f339 == null) {
                    this.f339 = new ArrayList<>();
                }
                C0106ILl c0106ILl = new C0106ILl(iL1Iii, zBooleanValue);
                this.f339.add(c0106ILl);
                iL1Iii.m633lIII(c0106ILl);
                if (zBooleanValue) {
                    iL1Iii.iIi1();
                } else {
                    iL1Iii.iIlLiL(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, iL1Iii);
                }
                m761il(liii);
            }
        }
        return i3;
    }

    public void Li() throws Resources.NotFoundException {
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null) {
                Li1l(fragment);
            }
        }
    }

    public void Li1l(Fragment fragment) throws Resources.NotFoundException {
        if (fragment.mDeferStart) {
            if (this.f2761Ilil) {
                this.f3411 = true;
            } else {
                fragment.mDeferStart = false;
                m709IL11L(fragment, this.f334llL1ii, 0, 0, false);
            }
        }
    }

    public Fragment LiL1(String str) {
        Fragment fragmentFindFragmentByWho;
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null && (fragmentFindFragmentByWho = fragment.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final Fragment Liil1L1l(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup != null && view != null) {
            for (int iIndexOf = this.f329iILLL1.indexOf(fragment) - 1; iIndexOf >= 0; iIndexOf--) {
                Fragment fragment2 = this.f329iILLL1.get(iIndexOf);
                if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void Lil(Fragment fragment, IiL iiL, int i) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        fragment.setStateAfterAnimating(i);
        if (iiL.f2775IL1Iii != null) {
            RunnableC0029L11I runnableC0029L11I = new RunnableC0029L11I(iiL.f2775IL1Iii, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            runnableC0029L11I.setAnimationListener(new I1I(viewGroup, fragment));
            fragment.mView.startAnimation(runnableC0029L11I);
            return;
        }
        Animator animator = iiL.f2776ILil;
        fragment.setAnimator(animator);
        animator.addListener(new IL(viewGroup, view, fragment));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public void m721LlIl(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m721LlIl(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m680L11I(this, fragment);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LlLI1(ILil.ILL.IL1Iii.iILLL1 iilll1, ILil.ILL.IL1Iii.I1I i1i, Fragment fragment) {
        if (this.f333lIlii != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f333lIlii = iilll1;
        this.iIi1 = i1i;
        this.iIlLiL = fragment;
        if (fragment != null) {
            m755L();
        }
        if (iilll1 instanceof ILil.IL1Iii.I1I) {
            ILil.IL1Iii.I1I i1i2 = (ILil.IL1Iii.I1I) iilll1;
            OnBackPressedDispatcher onBackPressedDispatcherILil = i1i2.ILil();
            this.ILL = onBackPressedDispatcherILil;
            ILil.p034lIiI.IiL iiL = i1i2;
            if (fragment != null) {
                iiL = fragment;
            }
            onBackPressedDispatcherILil.IL1Iii(iiL, this.f326Ll1);
        }
        if (fragment != null) {
            this.llI = fragment.mFragmentManager.m738iILiiLl(fragment);
        } else if (iilll1 instanceof iIi1) {
            this.llI = C0108il.m785iILLL1(((iIi1) iilll1).getViewModelStore());
        } else {
            this.llI = new C0108il(false);
        }
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m722LlLiLL() throws Resources.NotFoundException {
        this.I11L = false;
        this.llliI = false;
        m732iiIIi11(4);
    }

    public void Lli(Fragment fragment) {
        if (fragment == null || (this.f324IiL.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this))) {
            Fragment fragment2 = this.I11li1;
            this.I11li1 = fragment;
            iIilII1(fragment2);
            iIilII1(this.I11li1);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: Lll丨I11, reason: contains not printable characters */
    public void m723LllI11() {
        if (this.Lil != null) {
            for (int i = 0; i < this.Lil.size(); i++) {
                this.Lil.get(i).IL1Iii();
            }
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m724Ll1(Fragment fragment, boolean z) throws Resources.NotFoundException {
        if (f320L1l) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        m727iI1L1Ll(fragment);
        if (fragment.mDetached) {
            return;
        }
        if (this.f329iILLL1.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f329iILLL1) {
            this.f329iILLL1.add(fragment);
        }
        fragment.mAdded = true;
        fragment.mRemoving = false;
        if (fragment.mView == null) {
            fragment.mHiddenChanged = false;
        }
        if (m753IillIi(fragment)) {
            this.f337lL = true;
        }
        if (z) {
            L1li1(fragment);
        }
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m725L1l(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m725L1l(fragment, context, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.ILil(this, fragment, context);
            }
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean m726LlLLL(MenuItem menuItem) {
        if (this.f334llL1ii < 1) {
            return false;
        }
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i1() throws Resources.NotFoundException {
        m732iiIIi11(3);
    }

    public void iI() {
        m755L();
        iIilII1(this.I11li1);
    }

    /* renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void m727iI1L1Ll(Fragment fragment) {
        if (this.f324IiL.get(fragment.mWho) != null) {
            return;
        }
        this.f324IiL.put(fragment.mWho, fragment);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                m741lIiI(fragment);
            } else {
                m739iLI(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (f320L1l) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public void m728iI1iI(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m728iI1iI(fragment, view, bundle, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m682lIiI(this, fragment, view, bundle);
            }
        }
    }

    public boolean iIi1() {
        boolean zM753IillIi = false;
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null) {
                zM753IillIi = m753IillIi(fragment);
            }
            if (zM753IillIi) {
                return true;
            }
        }
        return false;
    }

    public final void iIilII1(Fragment fragment) {
        if (fragment == null || this.f324IiL.get(fragment.mWho) != fragment) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public final void m729iIl1il(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2) throws Resources.NotFoundException {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<C0106ILl> arrayList3 = this.f339;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0106ILl c0106ILl = this.f339.get(i);
            if (arrayList != null && !c0106ILl.f2770IL1Iii && (iIndexOf2 = arrayList.indexOf(c0106ILl.f2771ILil)) != -1 && arrayList2.get(iIndexOf2).booleanValue()) {
                this.f339.remove(i);
                i--;
                size--;
                c0106ILl.I1I();
            } else if (c0106ILl.Ilil() || (arrayList != null && c0106ILl.f2771ILil.llliI(arrayList, 0, arrayList.size()))) {
                this.f339.remove(i);
                i--;
                size--;
                if (arrayList == null || c0106ILl.f2770IL1Iii || (iIndexOf = arrayList.indexOf(c0106ILl.f2771ILil)) == -1 || !arrayList2.get(iIndexOf).booleanValue()) {
                    c0106ILl.m772IL();
                } else {
                    c0106ILl.I1I();
                }
            }
            i++;
        }
    }

    public boolean iIlL1(int i) {
        return this.f334llL1ii >= i;
    }

    public final void iIlLiL() {
        if (m751ILI()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* renamed from: iI丨1LI, reason: contains not printable characters */
    public final boolean m730iI1LI(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            ArrayList<Ll1> arrayList3 = this.f323IL;
            if (arrayList3 != null && arrayList3.size() != 0) {
                int size = this.f323IL.size();
                boolean zIL1Iii = false;
                for (int i = 0; i < size; i++) {
                    zIL1Iii |= this.f323IL.get(i).IL1Iii(arrayList, arrayList2);
                }
                this.f323IL.clear();
                this.f333lIlii.m777iILLL1().removeCallbacks(this.f330l1IIi1);
                return zIL1Iii;
            }
            return false;
        }
    }

    @Override // ILil.ILL.IL1Iii.IiL
    /* renamed from: iI丨LLL1 */
    public void mo674iILLL1(int i, int i2) {
        if (i >= 0) {
            L1iI1(new lIiI(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m731iILilI() throws Resources.NotFoundException {
        this.llliI = true;
        m732iiIIi11(2);
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m732iiIIi11(int i) throws Resources.NotFoundException {
        try {
            this.f2761Ilil = true;
            m756i(i, false);
            this.f2761Ilil = false;
            I1IILIIL();
        } catch (Throwable th) {
            this.f2761Ilil = false;
            throw th;
        }
    }

    /* renamed from: iil1丨, reason: contains not printable characters */
    public boolean m733iil1(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        L11I l11i = fragment.mFragmentManager;
        return fragment == l11i.m7491iIl() && m733iil1(l11i.iIlLiL);
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public void m734ili11(boolean z) {
        for (int size = this.f329iILLL1.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f329iILLL1.get(size);
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
            }
        }
    }

    public void ill1LI1l(Ll1 ll1, boolean z) throws Resources.NotFoundException {
        if (z && (this.f333lIlii == null || this.f338l)) {
            return;
        }
        lL(z);
        if (ll1.IL1Iii(this.f328LlLLL, this.f332lIII)) {
            this.f2761Ilil = true;
            try {
                lI11lLL(this.f328LlLLL, this.f332lIII);
            } finally {
                I11li1();
            }
        }
        m755L();
        I1();
        m743lIlii();
    }

    /* renamed from: il丨iiL丨, reason: contains not printable characters */
    public final void m735iliiL(ILil.Ilil.lIiI<Fragment> liii) {
        int size = liii.size();
        for (int i = 0; i < size; i++) {
            Fragment fragmentM1156IiL = liii.m1156IiL(i);
            if (!fragmentM1156IiL.mAdded) {
                View viewRequireView = fragmentM1156IiL.requireView();
                fragmentM1156IiL.mPostponedAlpha = viewRequireView.getAlpha();
                viewRequireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public void m736ill(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m736ill(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m683lLi1LL(this, fragment);
            }
        }
    }

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m737i1I1I1l(int i) {
        synchronized (this) {
            this.f331lIiI.set(i, null);
            if (this.f322ILl == null) {
                this.f322ILl = new ArrayList<>();
            }
            if (f320L1l) {
                Log.v("FragmentManager", "Freeing back stack index " + i);
            }
            this.f322ILl.add(Integer.valueOf(i));
        }
    }

    /* renamed from: i丨ILiiLl, reason: contains not printable characters */
    public C0108il m738iILiiLl(Fragment fragment) {
        return this.llI.m790lLi1LL(fragment);
    }

    /* renamed from: i丨LI, reason: contains not printable characters */
    public void m739iLI(Fragment fragment) {
        if (m751ILI()) {
            if (f320L1l) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.llI.ILL(fragment) && f320L1l) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m740l1IIi1(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m740l1IIi1(fragment, bundle, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.IL1Iii(this, fragment, bundle);
            }
        }
    }

    public void l1Lll(Fragment fragment) {
        if (!fragment.mFromLayout || fragment.mPerformedCreateView) {
            return;
        }
        fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
        View view = fragment.mView;
        if (view == null) {
            fragment.mInnerView = null;
            return;
        }
        fragment.mInnerView = view;
        view.setSaveFromParentEnabled(false);
        if (fragment.mHidden) {
            fragment.mView.setVisibility(8);
        }
        fragment.onViewCreated(fragment.mView, fragment.mSavedFragmentState);
        m728iI1iI(fragment, fragment.mView, fragment.mSavedFragmentState, false);
    }

    public final void lI11lLL(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2) throws Resources.NotFoundException {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        m729iIl1il(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).LlLI1) {
                if (i2 != i) {
                    m758i11LL(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).LlLI1) {
                        i2++;
                    }
                }
                m758i11LL(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m758i11LL(arrayList, arrayList2, i2, size);
        }
    }

    public void lI1I1(Fragment fragment) {
        if (f320L1l) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m741lIiI(Fragment fragment) {
        if (m751ILI()) {
            if (f320L1l) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.llI.m786IL(fragment) && f320L1l) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public Bundle lIlIl(Fragment fragment) {
        if (this.f325L111 == null) {
            this.f325L111 = new Bundle();
        }
        fragment.performSaveInstanceState(this.f325L111);
        m708IIiI(fragment, this.f325L111, false);
        Bundle bundle = null;
        if (!this.f325L111.isEmpty()) {
            Bundle bundle2 = this.f325L111;
            this.f325L111 = null;
            bundle = bundle2;
        }
        if (fragment.mView != null) {
            m759iIIi1(fragment);
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
        }
        return bundle;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public void m742lIII() throws Resources.NotFoundException {
        this.I11L = false;
        this.llliI = false;
        m732iiIIi11(1);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final void m743lIlii() {
        this.f324IiL.values().removeAll(Collections.singleton(null));
    }

    public final void lL(boolean z) {
        if (this.f2761Ilil) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f333lIlii == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        }
        if (Looper.myLooper() != this.f333lIlii.m777iILLL1().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            iIlLiL();
        }
        if (this.f328LlLLL == null) {
            this.f328LlLLL = new ArrayList<>();
            this.f332lIII = new ArrayList<>();
        }
        this.f2761Ilil = true;
        try {
            m729iIl1il(null, null);
        } finally {
            this.f2761Ilil = false;
        }
    }

    public IiL lLIL1(Fragment fragment, int i, boolean z, int i2) throws Resources.NotFoundException {
        int iM702IliLL1i;
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(i, z, nextAnim);
        if (animationOnCreateAnimation != null) {
            return new IiL(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(i, z, nextAnim);
        if (animatorOnCreateAnimator != null) {
            return new IiL(animatorOnCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean zEquals = "anim".equals(this.f333lIlii.m781lLi1LL().getResources().getResourceTypeName(nextAnim));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f333lIlii.m781lLi1LL(), nextAnim);
                    if (animationLoadAnimation != null) {
                        return new IiL(animationLoadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this.f333lIlii.m781lLi1LL(), nextAnim);
                    if (animatorLoadAnimator != null) {
                        return new IiL(animatorLoadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (zEquals) {
                        throw e2;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f333lIlii.m781lLi1LL(), nextAnim);
                    if (animationLoadAnimation2 != null) {
                        return new IiL(animationLoadAnimation2);
                    }
                }
            }
        }
        if (i == 0 || (iM702IliLL1i = m702IliLL1i(i, z)) < 0) {
            return null;
        }
        switch (iM702IliLL1i) {
            case 1:
                return m703Li1IL1(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return m703Li1IL1(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return m703Li1IL1(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return m703Li1IL1(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return m704iLiLI(0.0f, 1.0f);
            case 6:
                return m704iLiLI(1.0f, 0.0f);
            default:
                if (i2 == 0 && this.f333lIlii.mo778lIiI()) {
                    i2 = this.f333lIlii.mo775Ll1();
                }
                if (i2 == 0) {
                }
                return null;
        }
    }

    public boolean li() {
        return this.f338l;
    }

    public void llI(boolean z) {
        for (int size = this.f329iILLL1.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f329iILLL1.get(size);
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    public void llliI(Fragment fragment) {
        if (f320L1l) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (f320L1l) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            synchronized (this.f329iILLL1) {
                this.f329iILLL1.remove(fragment);
            }
            if (m753IillIi(fragment)) {
                this.f337lL = true;
            }
            fragment.mAdded = false;
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m744llL1ii(Fragment fragment) {
        if (f320L1l) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            if (this.f329iILLL1.contains(fragment)) {
                throw new IllegalStateException("Fragment already added: " + fragment);
            }
            if (f320L1l) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            synchronized (this.f329iILLL1) {
                this.f329iILLL1.add(fragment);
            }
            fragment.mAdded = true;
            if (m753IillIi(fragment)) {
                this.f337lL = true;
            }
        }
    }

    /* renamed from: l丨, reason: contains not printable characters */
    public LayoutInflater.Factory2 m745l() {
        return this;
    }

    @Override // ILil.ILL.IL1Iii.IiL
    /* renamed from: l丨Li1LL */
    public List<Fragment> mo675lLi1LL() {
        List<Fragment> list;
        if (this.f329iILLL1.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f329iILLL1) {
            list = (List) this.f329iILLL1.clone();
        }
        return list;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public void m746lliiI1(Fragment fragment, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m746lliiI1(fragment, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.ILL(this, fragment);
            }
        }
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public void m747li11(Menu menu) {
        if (this.f334llL1ii < 1) {
            return;
        }
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILL.f2767IL1Iii);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        String str2 = attributeValue;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (str2 == null || !ILil.ILL.IL1Iii.lLi1LL.ILil(context.getClassLoader(), str2)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + str2);
        }
        Fragment fragmentLI11 = resourceId != -1 ? LI11(resourceId) : null;
        if (fragmentLI11 == null && string != null) {
            fragmentLI11 = mo671IL(string);
        }
        if (fragmentLI11 == null && id != -1) {
            fragmentLI11 = LI11(id);
        }
        if (f320L1l) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + str2 + " existing=" + fragmentLI11);
        }
        if (fragmentLI11 == null) {
            fragmentLI11 = Ilil().IL1Iii(context.getClassLoader(), str2);
            fragmentLI11.mFromLayout = true;
            fragmentLI11.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentLI11.mContainerId = id;
            fragmentLI11.mTag = string;
            fragmentLI11.mInLayout = true;
            fragmentLI11.mFragmentManager = this;
            ILil.ILL.IL1Iii.iILLL1 iilll1 = this.f333lIlii;
            fragmentLI11.mHost = iilll1;
            fragmentLI11.onInflate(iilll1.m781lLi1LL(), attributeSet, fragmentLI11.mSavedFragmentState);
            m724Ll1(fragmentLI11, true);
        } else {
            if (fragmentLI11.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + str2);
            }
            fragmentLI11.mInLayout = true;
            ILil.ILL.IL1Iii.iILLL1 iilll12 = this.f333lIlii;
            fragmentLI11.mHost = iilll12;
            fragmentLI11.onInflate(iilll12.m781lLi1LL(), attributeSet, fragmentLI11.mSavedFragmentState);
        }
        Fragment fragment = fragmentLI11;
        if (this.f334llL1ii >= 1 || !fragment.mFromLayout) {
            L1li1(fragment);
        } else {
            m709IL11L(fragment, 1, 0, 0, false);
        }
        View view2 = fragment.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragment.mView.getTag() == null) {
                fragment.mView.setTag(string);
            }
            return fragment.mView;
        }
        throw new IllegalStateException("Fragment " + str2 + " did not create a view.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.iIlLiL;
        if (fragment != null) {
            ILil.p020IiL.p026lIiI.IL1Iii.IL1Iii(fragment, sb);
        } else {
            ILil.p020IiL.p026lIiI.IL1Iii.IL1Iii(this.f333lIlii, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: 丨1, reason: contains not printable characters */
    public int m7481() {
        ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList = this.f327L11I;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: 丨1丨iIl, reason: contains not printable characters */
    public Fragment m7491iIl() {
        return this.I11li1;
    }

    /* renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public void m750IL1iLI(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
            return;
        }
        m716LIIlL(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    /* renamed from: 丨ILI, reason: contains not printable characters */
    public boolean m751ILI() {
        return this.I11L || this.llliI;
    }

    /* renamed from: 丨IiIi, reason: contains not printable characters */
    public void m752IiIi(Fragment fragment) {
        if (f320L1l) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: 丨IillIi, reason: contains not printable characters */
    public final boolean m753IillIi(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.iIi1();
    }

    /* renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public void m754IlL1ll1(Fragment fragment, IL.ILil iLil) {
        if (this.f324IiL.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this)) {
            fragment.mMaxState = iLil;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: 丨L, reason: contains not printable characters */
    public final void m755L() {
        ArrayList<Ll1> arrayList = this.f323IL;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f326Ll1.m625lLi1LL(m7481() > 0 && m733iil1(this.iIlLiL));
        } else {
            this.f326Ll1.m625lLi1LL(true);
        }
    }

    /* renamed from: 丨i, reason: contains not printable characters */
    public void m756i(int i, boolean z) throws Resources.NotFoundException {
        ILil.ILL.IL1Iii.iILLL1 iilll1;
        if (this.f333lIlii == null && i != 0) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.f334llL1ii) {
            this.f334llL1ii = i;
            int size = this.f329iILLL1.size();
            for (int i2 = 0; i2 < size; i2++) {
                IIi1II(this.f329iILLL1.get(i2));
            }
            for (Fragment fragment : this.f324IiL.values()) {
                if (fragment != null && (fragment.mRemoving || fragment.mDetached)) {
                    if (!fragment.mIsNewlyAdded) {
                        IIi1II(fragment);
                    }
                }
            }
            Li();
            if (this.f337lL && (iilll1 = this.f333lIlii) != null && this.f334llL1ii == 4) {
                iilll1.iIi1();
                this.f337lL = false;
            }
        }
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final void m757i11i() throws Resources.NotFoundException {
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null) {
                if (fragment.getAnimatingAway() != null) {
                    int stateAfterAnimating = fragment.getStateAfterAnimating();
                    View animatingAway = fragment.getAnimatingAway();
                    Animation animation = animatingAway.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        animatingAway.clearAnimation();
                    }
                    fragment.setAnimatingAway(null);
                    m709IL11L(fragment, stateAfterAnimating, 0, 0, false);
                } else if (fragment.getAnimator() != null) {
                    fragment.getAnimator().end();
                }
            }
        }
    }

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final void m758i11LL(ArrayList<ILil.ILL.IL1Iii.IL1Iii> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) throws Resources.NotFoundException {
        int i3;
        int i4;
        int i5 = i;
        boolean z = arrayList.get(i5).LlLI1;
        ArrayList<Fragment> arrayList3 = this.LL1IL;
        if (arrayList3 == null) {
            this.LL1IL = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.LL1IL.addAll(this.f329iILLL1);
        Fragment fragmentM7491iIl = m7491iIl();
        boolean z2 = false;
        for (int i6 = i5; i6 < i2; i6++) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii = arrayList.get(i6);
            fragmentM7491iIl = !arrayList2.get(i6).booleanValue() ? iL1Iii.I11li1(this.LL1IL, fragmentM7491iIl) : iL1Iii.LL1IL(this.LL1IL, fragmentM7491iIl);
            z2 = z2 || iL1Iii.f286IiL;
        }
        this.LL1IL.clear();
        if (!z) {
            ILil.ILL.IL1Iii.Ll1.LL1IL(this, arrayList, arrayList2, i, i2, false);
        }
        m705lIIiIlL(arrayList, arrayList2, i, i2);
        if (z) {
            ILil.Ilil.lIiI<Fragment> liii = new ILil.Ilil.lIiI<>();
            m761il(liii);
            int iM720LL = m720LL(arrayList, arrayList2, i, i2, liii);
            m735iliiL(liii);
            i3 = iM720LL;
        } else {
            i3 = i2;
        }
        if (i3 != i5 && z) {
            ILil.ILL.IL1Iii.Ll1.LL1IL(this, arrayList, arrayList2, i, i3, true);
            m756i(this.f334llL1ii, true);
        }
        while (i5 < i2) {
            ILil.ILL.IL1Iii.IL1Iii iL1Iii2 = arrayList.get(i5);
            if (arrayList2.get(i5).booleanValue() && (i4 = iL1Iii2.iIlLiL) >= 0) {
                m737i1I1I1l(i4);
                iL1Iii2.iIlLiL = -1;
            }
            iL1Iii2.m631LlLLL();
            i5++;
        }
        if (z2) {
            m723LllI11();
        }
    }

    /* renamed from: 丨iI丨Ii丨1, reason: contains not printable characters */
    public void m759iIIi1(Fragment fragment) {
        if (fragment.mInnerView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = this.f340LLlI1;
        if (sparseArray == null) {
            this.f340LLlI1 = new SparseArray<>();
        } else {
            sparseArray.clear();
        }
        fragment.mInnerView.saveHierarchyState(this.f340LLlI1);
        if (this.f340LLlI1.size() > 0) {
            fragment.mSavedViewState = this.f340LLlI1;
            this.f340LLlI1 = null;
        }
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m760iILLl(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m760iILLl(fragment, bundle, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.I1I(this, fragment, bundle);
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m761il(ILil.Ilil.lIiI<Fragment> liii) throws Resources.NotFoundException {
        int i = this.f334llL1ii;
        if (i < 1) {
            return;
        }
        int iMin = Math.min(i, 3);
        int size = this.f329iILLL1.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f329iILLL1.get(i2);
            if (fragment.mState < iMin) {
                m709IL11L(fragment, iMin, fragment.getNextAnim(), fragment.getNextTransition(), false);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    liii.add(fragment);
                }
            }
        }
    }

    /* renamed from: 丨ili丨, reason: contains not printable characters */
    public void m762ili(Fragment fragment) {
        if (this.f324IiL.get(fragment.mWho) == null) {
            return;
        }
        if (f320L1l) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
        for (Fragment fragment2 : this.f324IiL.values()) {
            if (fragment2 != null && fragment.mWho.equals(fragment2.mTargetWho)) {
                fragment2.mTarget = fragment;
                fragment2.mTargetWho = null;
            }
        }
        this.f324IiL.put(fragment.mWho, null);
        m739iLI(fragment);
        String str = fragment.mTargetWho;
        if (str != null) {
            fragment.mTarget = this.f324IiL.get(str);
        }
        fragment.initState();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m763lL(ILil.ILL.IL1Iii.IL1Iii iL1Iii, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        if (z) {
            iL1Iii.iIlLiL(z3);
        } else {
            iL1Iii.iIi1();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(iL1Iii);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            ILil.ILL.IL1Iii.Ll1.LL1IL(this, arrayList, arrayList2, 0, 1, true);
        }
        if (z3) {
            m756i(this.f334llL1ii, true);
        }
        for (Fragment fragment : this.f324IiL.values()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && iL1Iii.I11L(fragment.mContainerId)) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    fragment.mView.setAlpha(f);
                }
                if (z3) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    /* renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public void m764li1Ii1i(Fragment fragment) {
        if (f320L1l) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            synchronized (this.f329iILLL1) {
                this.f329iILLL1.remove(fragment);
            }
            if (m753IillIi(fragment)) {
                this.f337lL = true;
            }
            fragment.mAdded = false;
            fragment.mRemoving = true;
        }
    }

    /* renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final boolean m765llI11I(String str, int i, int i2) throws Resources.NotFoundException {
        I1IILIIL();
        lL(true);
        Fragment fragment = this.I11li1;
        if (fragment != null && i < 0 && str == null && fragment.getChildFragmentManager().mo672IiL()) {
            return true;
        }
        boolean zM706I11IIi = m706I11IIi(this.f328LlLLL, this.f332lIII, str, i, i2);
        if (zM706I11IIi) {
            this.f2761Ilil = true;
            try {
                lI11lLL(this.f328LlLLL, this.f332lIII);
            } finally {
                I11li1();
            }
        }
        m755L();
        I1();
        m743lIlii();
        return zM706I11IIi;
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m766l() throws Resources.NotFoundException {
        this.I11L = false;
        this.llliI = false;
        m732iiIIi11(2);
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public void m767() {
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m768LLlI1() throws Resources.NotFoundException {
        m732iiIIi11(1);
    }

    /* renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public void m769l1L() {
        synchronized (this) {
            ArrayList<C0106ILl> arrayList = this.f339;
            boolean z = false;
            boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            ArrayList<Ll1> arrayList2 = this.f323IL;
            if (arrayList2 != null && arrayList2.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f333lIlii.m777iILLL1().removeCallbacks(this.f330l1IIi1);
                this.f333lIlii.m777iILLL1().post(this.f330l1IIi1);
                m755L();
            }
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m7701(Configuration configuration) {
        for (int i = 0; i < this.f329iILLL1.size(); i++) {
            Fragment fragment = this.f329iILLL1.get(i);
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m771(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.iIlLiL;
        if (fragment2 != null) {
            ILil.ILL.IL1Iii.IiL fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof L11I) {
                ((L11I) fragmentManager).m771(fragment, context, true);
            }
        }
        Iterator<C0107il> it = this.LlLI1.iterator();
        while (it.hasNext()) {
            C0107il next = it.next();
            if (!z || next.f2788ILil) {
                next.f2787IL1Iii.m681iILLL1(this, fragment, context);
            }
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$I丨iL, reason: invalid class name */
    public static class IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Animation f2775IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Animator f2776ILil;

        public IiL(Animation animation) {
            this.f2775IL1Iii = animation;
            this.f2776ILil = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public IiL(Animator animator) {
            this.f2775IL1Iii = null;
            this.f2776ILil = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: ILil.ILL.IL1Iii.L丨1丨1丨I$L丨1丨1丨I, reason: invalid class name and collision with other inner class name */
    public static class RunnableC0029L11I extends AnimationSet implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final View f2777I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final ViewGroup f2778ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public boolean f2779Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean f343IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f344lLi1LL;

        public RunnableC0029L11I(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f344lLi1LL = true;
            this.f2778ILil = viewGroup;
            this.f2777I1I = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f344lLi1LL = true;
            if (this.f343IL) {
                return !this.f2779Ilil;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f343IL = true;
                llL1ii.IL1Iii(this.f2778ILil, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f343IL || !this.f344lLi1LL) {
                this.f2778ILil.endViewTransition(this.f2777I1I);
                this.f2779Ilil = true;
            } else {
                this.f344lLi1LL = false;
                this.f2778ILil.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f344lLi1LL = true;
            if (this.f343IL) {
                return !this.f2779Ilil;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f343IL = true;
                llL1ii.IL1Iii(this.f2778ILil, this);
            }
            return true;
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
