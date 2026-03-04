package androidx.transition;

import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import ILil.p036llL1ii.C1;
import ILil.p036llL1ii.I11li1;
import ILil.p036llL1ii.LlLLL;
import ILil.p036llL1ii.lL;
import ILil.p036llL1ii.llliI;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f4297I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public ArrayList<Transition> f4298ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4299Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int f1877IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1878lLi1LL;

    public class IL1Iii extends lL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Transition f4300IL1Iii;

        public IL1Iii(TransitionSet transitionSet, Transition transition) {
            this.f4300IL1Iii = transition;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            this.f4300IL1Iii.runAnimators();
            transition.removeListener(this);
        }
    }

    public static class ILil extends lL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public TransitionSet f4301IL1Iii;

        public ILil(TransitionSet transitionSet) {
            this.f4301IL1Iii = transitionSet;
        }

        @Override // androidx.transition.Transition.IiL
        public void I1I(Transition transition) {
            TransitionSet transitionSet = this.f4301IL1Iii;
            int i = transitionSet.f1877IL - 1;
            transitionSet.f1877IL = i;
            if (i == 0) {
                transitionSet.f4299Ilil = false;
                transitionSet.end();
            }
            transition.removeListener(this);
        }

        @Override // ILil.p036llL1ii.lL, androidx.transition.Transition.IiL
        public void IL1Iii(Transition transition) {
            TransitionSet transitionSet = this.f4301IL1Iii;
            if (transitionSet.f4299Ilil) {
                return;
            }
            transitionSet.start();
            this.f4301IL1Iii.f4299Ilil = true;
        }
    }

    public TransitionSet() {
        this.f4298ILil = new ArrayList<>();
        this.f4297I1I = true;
        this.f4299Ilil = false;
        this.f1878lLi1LL = 0;
    }

    public final void I11li1() {
        ILil iLil = new ILil(this);
        Iterator<Transition> it = this.f4298ILil.iterator();
        while (it.hasNext()) {
            it.next().addListener(iLil);
        }
        this.f1877IL = this.f4298ILil.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public TransitionSet addTarget(View view) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).addTarget(view);
        }
        return (TransitionSet) super.addTarget(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public TransitionSet addListener(Transition.IiL iiL) {
        return (TransitionSet) super.addListener(iiL);
    }

    @Override // androidx.transition.Transition
    /* renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public TransitionSet removeListener(Transition.IiL iiL) {
        return (TransitionSet) super.removeListener(iiL);
    }

    @Override // androidx.transition.Transition
    /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public TransitionSet addTarget(int i) {
        for (int i2 = 0; i2 < this.f4298ILil.size(); i2++) {
            this.f4298ILil.get(i2).addTarget(i);
        }
        return (TransitionSet) super.addTarget(i);
    }

    @Override // androidx.transition.Transition
    /* renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet removeTarget(Class<?> cls) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).removeTarget(cls);
        }
        return (TransitionSet) super.removeTarget(cls);
    }

    @Override // androidx.transition.Transition
    /* renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public TransitionSet addTarget(String str) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).addTarget(str);
        }
        return (TransitionSet) super.addTarget(str);
    }

    @Override // androidx.transition.Transition
    /* renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet addTarget(Class<?> cls) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).addTarget(cls);
        }
        return (TransitionSet) super.addTarget(cls);
    }

    @Override // androidx.transition.Transition
    /* renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public TransitionSet removeTarget(String str) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).removeTarget(str);
        }
        return (TransitionSet) super.removeTarget(str);
    }

    public TransitionSet LlLI1(long j) {
        ArrayList<Transition> arrayList;
        super.setDuration(j);
        if (this.mDuration >= 0 && (arrayList = this.f4298ILil) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f4298ILil.get(i).setDuration(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet removeTarget(int i) {
        for (int i2 = 0; i2 < this.f4298ILil.size(); i2++) {
            this.f4298ILil.get(i2).removeTarget(i);
        }
        return (TransitionSet) super.removeTarget(i);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Transition m2592L11I(int i) {
        if (i < 0 || i >= this.f4298ILil.size()) {
            return null;
        }
        return this.f4298ILil.get(i);
    }

    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).cancel();
        }
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(C1 c1) {
        if (isValidTarget(c1.f3582ILil)) {
            Iterator<Transition> it = this.f4298ILil.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.isValidTarget(c1.f3582ILil)) {
                    next.captureEndValues(c1);
                    c1.f3580I1I.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public void capturePropagationValues(C1 c1) {
        super.capturePropagationValues(c1);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).capturePropagationValues(c1);
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(C1 c1) {
        if (isValidTarget(c1.f3582ILil)) {
            Iterator<Transition> it = this.f4298ILil.iterator();
            while (it.hasNext()) {
                Transition next = it.next();
                if (next.isValidTarget(c1.f3582ILil)) {
                    next.captureStartValues(c1);
                    c1.f3580I1I.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public void createAnimators(ViewGroup viewGroup, LlLLL llLLL, LlLLL llLLL2, ArrayList<C1> arrayList, ArrayList<C1> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.f4298ILil.get(i);
            if (startDelay > 0 && (this.f4297I1I || i == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.setStartDelay(startDelay2 + startDelay);
                } else {
                    transition.setStartDelay(startDelay);
                }
            }
            transition.createAnimators(viewGroup, llLLL, llLLL2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(View view, boolean z) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).excludeTarget(view, z);
        }
        return super.excludeTarget(view, z);
    }

    @Override // androidx.transition.Transition
    public void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).forceToEnd(viewGroup);
        }
    }

    public TransitionSet iIi1(ViewGroup viewGroup) {
        super.setSceneRoot(viewGroup);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).setSceneRoot(viewGroup);
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
    public TransitionSet setStartDelay(long j) {
        return (TransitionSet) super.setStartDelay(j);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2593iILLL1(Transition transition) {
        this.f4298ILil.add(transition);
        transition.mParent = this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet removeTarget(View view) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).removeTarget(view);
        }
        return (TransitionSet) super.removeTarget(view);
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public TransitionSet m2595lIlii(int i) {
        if (i == 0) {
            this.f4297I1I = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.f4297I1I = false;
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TransitionSet setInterpolator(TimeInterpolator timeInterpolator) {
        this.f1878lLi1LL |= 1;
        ArrayList<Transition> arrayList = this.f4298ILil;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f4298ILil.get(i).setInterpolator(timeInterpolator);
            }
        }
        return (TransitionSet) super.setInterpolator(timeInterpolator);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public TransitionSet m2597lLi1LL(Transition transition) {
        m2593iILLL1(transition);
        long j = this.mDuration;
        if (j >= 0) {
            transition.setDuration(j);
        }
        if ((this.f1878lLi1LL & 1) != 0) {
            transition.setInterpolator(getInterpolator());
        }
        if ((this.f1878lLi1LL & 2) != 0) {
            transition.setPropagation(getPropagation());
        }
        if ((this.f1878lLi1LL & 4) != 0) {
            transition.setPathMotion(getPathMotion());
        }
        if ((this.f1878lLi1LL & 8) != 0) {
            transition.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public void pause(View view) {
        super.pause(view);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).pause(view);
        }
    }

    @Override // androidx.transition.Transition
    public void resume(View view) {
        super.resume(view);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).resume(view);
        }
    }

    @Override // androidx.transition.Transition
    public void runAnimators() {
        if (this.f4298ILil.isEmpty()) {
            start();
            end();
            return;
        }
        I11li1();
        if (this.f4297I1I) {
            Iterator<Transition> it = this.f4298ILil.iterator();
            while (it.hasNext()) {
                it.next().runAnimators();
            }
            return;
        }
        for (int i = 1; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i - 1).addListener(new IL1Iii(this, this.f4298ILil.get(i)));
        }
        Transition transition = this.f4298ILil.get(0);
        if (transition != null) {
            transition.runAnimators();
        }
    }

    @Override // androidx.transition.Transition
    public void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).setCanRemoveViews(z);
        }
    }

    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ Transition setDuration(long j) {
        LlLI1(j);
        return this;
    }

    @Override // androidx.transition.Transition
    public void setEpicenterCallback(Transition.iILLL1 iilll1) {
        super.setEpicenterCallback(iilll1);
        this.f1878lLi1LL |= 8;
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).setEpicenterCallback(iilll1);
        }
    }

    @Override // androidx.transition.Transition
    public void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f1878lLi1LL |= 4;
        if (this.f4298ILil != null) {
            for (int i = 0; i < this.f4298ILil.size(); i++) {
                this.f4298ILil.get(i).setPathMotion(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    public void setPropagation(llliI lllii) {
        super.setPropagation(lllii);
        this.f1878lLi1LL |= 2;
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            this.f4298ILil.get(i).setPropagation(lllii);
        }
    }

    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ Transition setSceneRoot(ViewGroup viewGroup) {
        iIi1(viewGroup);
        return this;
    }

    @Override // androidx.transition.Transition
    public String toString(String str) {
        String string = super.toString(str);
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("\n");
            sb.append(this.f4298ILil.get(i).toString(str + "  "));
            string = sb.toString();
        }
        return string;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public int m2598il() {
        return this.f4298ILil.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: clone */
    public Transition mo2588clone() {
        TransitionSet transitionSet = (TransitionSet) super.mo2588clone();
        transitionSet.f4298ILil = new ArrayList<>();
        int size = this.f4298ILil.size();
        for (int i = 0; i < size; i++) {
            transitionSet.m2593iILLL1(this.f4298ILil.get(i).mo2588clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(String str, boolean z) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).excludeTarget(str, z);
        }
        return super.excludeTarget(str, z);
    }

    @SuppressLint({"RestrictedApi"})
    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4298ILil = new ArrayList<>();
        this.f4297I1I = true;
        this.f4299Ilil = false;
        this.f1878lLi1LL = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I11li1.f934iILLL1);
        m2595lIlii(IiL.m1513iILLL1(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(int i, boolean z) {
        for (int i2 = 0; i2 < this.f4298ILil.size(); i2++) {
            this.f4298ILil.get(i2).excludeTarget(i, z);
        }
        return super.excludeTarget(i, z);
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(Class<?> cls, boolean z) {
        for (int i = 0; i < this.f4298ILil.size(); i++) {
            this.f4298ILil.get(i).excludeTarget(cls, z);
        }
        return super.excludeTarget(cls, z);
    }
}
