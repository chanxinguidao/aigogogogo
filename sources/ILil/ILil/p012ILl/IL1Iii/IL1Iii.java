package ILil.ILil.p012ILl.IL1Iii;

import ILil.ILil.p012ILl.IL1Iii.IL;
import ILil.ILil.p012ILl.IL1Iii.ILil;
import ILil.ILil.p015lIlii.I11L;
import ILil.Ilil.Lil;
import ILil.Ilil.iIi1;
import ILil.p035lIlii.IL1Iii.IL1Iii.L11I;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatedStateListDrawableCompat.java */
@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public class IL1Iii extends ILil.ILil.p012ILl.IL1Iii.IL implements ILil.p020IiL.p025iILLL1.ILL.ILil {
    public I1I LlLI1;
    public int iIi1;
    public boolean iIlLiL;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public int f355lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public IiL f356llL1ii;

    /* compiled from: AnimatedStateListDrawableCompat.java */
    public static class I1I extends IL.IL1Iii {

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public Lil<Long> f357IIi;

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public iIi1<Integer> f358LIll;

        public I1I(I1I i1i, IL1Iii iL1Iii, Resources resources) {
            super(i1i, iL1Iii, resources);
            if (i1i != null) {
                this.f357IIi = i1i.f357IIi;
                this.f358LIll = i1i.f358LIll;
            } else {
                this.f357IIi = new Lil<>();
                this.f358LIll = new iIi1<>();
            }
        }

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public static long m799L111(int i, int i2) {
            return i2 | (i << 32);
        }

        public int LL1IL(int i, int i2, Drawable drawable, boolean z) {
            int iIL1Iii = super.IL1Iii(drawable);
            long jM799L111 = m799L111(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iIL1Iii;
            this.f357IIi.IL1Iii(jM799L111, Long.valueOf(j2 | j));
            if (z) {
                this.f357IIi.IL1Iii(m799L111(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iIL1Iii;
        }

        /* renamed from: L丨1l, reason: contains not printable characters */
        public boolean m800L1l(int i, int i2) {
            return (this.f357IIi.m1134iILLL1(m799L111(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public boolean m801l1IIi1(int i, int i2) {
            return (this.f357IIi.m1134iILLL1(m799L111(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        /* renamed from: lI丨II, reason: contains not printable characters */
        public int m802lIII(int[] iArr, Drawable drawable, int i) {
            int iM8241 = super.m8241(iArr, drawable);
            this.f358LIll.ILL(iM8241, Integer.valueOf(i));
            return iM8241;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL.IL1Iii, ILil.ILil.IL丨丨l.IL1Iii.ILil.I1I
        /* renamed from: lI丨lii, reason: contains not printable characters */
        public void mo803lIlii() {
            this.f357IIi = this.f357IIi.clone();
            this.f358LIll = this.f358LIll.clone();
        }

        public int llI(int i, int i2) {
            return (int) this.f357IIi.m1134iILLL1(m799L111(i, i2), -1L).longValue();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL.IL1Iii, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new IL1Iii(this, null);
        }

        /* renamed from: 丨丨, reason: contains not printable characters */
        public int m804(int[] iArr) {
            int iM823LlLLL = super.m823LlLLL(iArr);
            return iM823LlLLL >= 0 ? iM823LlLLL : super.m823LlLLL(StateSet.WILD_CARD);
        }

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public int m805LLlI1(int i) {
            if (i < 0) {
                return 0;
            }
            return this.f358LIll.m1153lLi1LL(i, 0).intValue();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL.IL1Iii, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new IL1Iii(this, resources);
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    public static class ILil extends IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Animatable f2804IL1Iii;

        public ILil(Animatable animatable) {
            super();
            this.f2804IL1Iii = animatable;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        public void I1I() {
            this.f2804IL1Iii.start();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        /* renamed from: I丨L, reason: contains not printable characters */
        public void mo806IL() {
            this.f2804IL1Iii.stop();
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: ILil.ILil.IL丨丨l.IL1Iii.IL1Iii$I丨L, reason: invalid class name */
    public static class IL extends IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ILil.p035lIlii.IL1Iii.IL1Iii.ILil f2805IL1Iii;

        public IL(ILil.p035lIlii.IL1Iii.IL1Iii.ILil iLil) {
            super();
            this.f2805IL1Iii = iLil;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        public void I1I() {
            this.f2805IL1Iii.start();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        /* renamed from: I丨L */
        public void mo806IL() {
            this.f2805IL1Iii.stop();
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: ILil.ILil.IL丨丨l.IL1Iii.IL1Iii$I丨iL, reason: invalid class name */
    public static abstract class IiL {
        public IiL() {
        }

        public abstract void I1I();

        public boolean IL1Iii() {
            return false;
        }

        public void ILil() {
        }

        /* renamed from: I丨L */
        public abstract void mo806IL();
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: ILil.ILil.IL丨丨l.IL1Iii.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 implements TimeInterpolator {

        /* renamed from: I1I, reason: collision with root package name */
        public int f2806I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int[] f2807IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f2808ILil;

        public iILLL1(AnimationDrawable animationDrawable, boolean z) {
            ILil(animationDrawable, z);
        }

        public int IL1Iii() {
            return this.f2806I1I;
        }

        public int ILil(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2808ILil = numberOfFrames;
            int[] iArr = this.f2807IL1Iii;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2807IL1Iii = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2807IL1Iii;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.f2806I1I = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.f2806I1I) + 0.5f);
            int i2 = this.f2808ILil;
            int[] iArr = this.f2807IL1Iii;
            int i3 = 0;
            while (i3 < i2 && i >= iArr[i3]) {
                i -= iArr[i3];
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.f2806I1I : 0.0f);
        }
    }

    /* compiled from: AnimatedStateListDrawableCompat.java */
    /* renamed from: ILil.ILil.IL丨丨l.IL1Iii.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ObjectAnimator f2809IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final boolean f2810ILil;

        public lLi1LL(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            iILLL1 iilll1 = new iILLL1(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                objectAnimatorOfInt.setAutoCancel(true);
            }
            objectAnimatorOfInt.setDuration(iilll1.IL1Iii());
            objectAnimatorOfInt.setInterpolator(iilll1);
            this.f2810ILil = z2;
            this.f2809IL1Iii = objectAnimatorOfInt;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        public void I1I() {
            this.f2809IL1Iii.start();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        public boolean IL1Iii() {
            return this.f2810ILil;
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        public void ILil() {
            this.f2809IL1Iii.reverse();
        }

        @Override // ILil.ILil.p012ILl.IL1Iii.IL1Iii.IiL
        /* renamed from: I丨L */
        public void mo806IL() {
            this.f2809IL1Iii.cancel();
        }
    }

    public IL1Iii() {
        this(null, null);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static IL1Iii m792lIiI(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            IL1Iii iL1Iii = new IL1Iii();
            iL1Iii.m793ILl(context, resources, xmlPullParser, attributeSet, theme);
            return iL1Iii;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m793ILl(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat);
        setVisible(typedArrayILL.getBoolean(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_visible, true), true);
        iIlLiL(typedArrayILL);
        m809L11I(resources);
        typedArrayILL.recycle();
        Lil(context, resources, xmlPullParser, attributeSet, theme);
        LlLI1();
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.IL, ILil.ILil.p012ILl.IL1Iii.ILil
    /* renamed from: I丨iL, reason: contains not printable characters */
    public void mo794IiL(ILil.I1I i1i) {
        super.mo794IiL(i1i);
        if (i1i instanceof I1I) {
            this.LlLI1 = (I1I) i1i;
        }
    }

    public final void Lil(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m797llL1ii(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m796lIlii(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    public final void LlLI1() {
        onStateChange(getState());
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.IL
    /* renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public I1I ILil() {
        return new I1I(this.LlLI1, this, null);
    }

    public final boolean iIi1(int i) {
        int iI1I;
        int iLlI;
        IiL iLil;
        IiL iiL = this.f356llL1ii;
        if (iiL == null) {
            iI1I = I1I();
        } else {
            if (i == this.f355lIlii) {
                return true;
            }
            if (i == this.iIi1 && iiL.IL1Iii()) {
                iiL.ILil();
                this.f355lIlii = this.iIi1;
                this.iIi1 = i;
                return true;
            }
            iI1I = this.f355lIlii;
            iiL.mo806IL();
        }
        this.f356llL1ii = null;
        this.iIi1 = -1;
        this.f355lIlii = -1;
        I1I i1i = this.LlLI1;
        int iM805LLlI1 = i1i.m805LLlI1(iI1I);
        int iM805LLlI12 = i1i.m805LLlI1(i);
        if (iM805LLlI12 == 0 || iM805LLlI1 == 0 || (iLlI = i1i.llI(iM805LLlI1, iM805LLlI12)) < 0) {
            return false;
        }
        boolean zM800L1l = i1i.m800L1l(iM805LLlI1, iM805LLlI12);
        m810iILLL1(iLlI);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            iLil = new lLi1LL((AnimationDrawable) current, i1i.m801l1IIi1(iM805LLlI1, iM805LLlI12), zM800L1l);
        } else {
            if (!(current instanceof ILil.p035lIlii.IL1Iii.IL1Iii.ILil)) {
                if (current instanceof Animatable) {
                    iLil = new ILil((Animatable) current);
                }
                return false;
            }
            iLil = new IL((ILil.p035lIlii.IL1Iii.IL1Iii.ILil) current);
        }
        iLil.I1I();
        this.f356llL1ii = iLil;
        this.iIi1 = iI1I;
        this.f355lIlii = i;
        return true;
    }

    public final void iIlLiL(TypedArray typedArray) {
        I1I i1i = this.LlLI1;
        if (Build.VERSION.SDK_INT >= 21) {
            i1i.f368IL |= typedArray.getChangingConfigurations();
        }
        i1i.llliI(typedArray.getBoolean(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_variablePadding, i1i.f373L11I));
        i1i.iIlLiL(typedArray.getBoolean(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_constantSize, i1i.f371Ll1));
        i1i.I11li1(typedArray.getInt(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_enterFadeDuration, i1i.f374LlLLL));
        i1i.m821lL(typedArray.getInt(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_exitFadeDuration, i1i.f378lIII));
        setDither(typedArray.getBoolean(ILil.ILil.Lil.ILil.AnimatedStateListDrawableCompat_android_dither, i1i.llliI));
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.IL, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.ILil, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        IiL iiL = this.f356llL1ii;
        if (iiL != null) {
            iiL.mo806IL();
            this.f356llL1ii = null;
            m810iILLL1(this.f355lIlii);
            this.f355lIlii = -1;
            this.iIi1 = -1;
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final int m796lIlii(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.ILil.Lil.ILil.AnimatedStateListDrawableTransition);
        int resourceId = typedArrayILL.getResourceId(ILil.ILil.Lil.ILil.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = typedArrayILL.getResourceId(ILil.ILil.Lil.ILil.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = typedArrayILL.getResourceId(ILil.ILil.Lil.ILil.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable drawableM887il = resourceId3 > 0 ? I11L.m877IiL().m887il(context, resourceId3) : null;
        boolean z = typedArrayILL.getBoolean(ILil.ILil.Lil.ILil.AnimatedStateListDrawableTransition_android_reversible, false);
        typedArrayILL.recycle();
        if (drawableM887il == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM887il = xmlPullParser.getName().equals("animated-vector") ? ILil.p035lIlii.IL1Iii.IL1Iii.ILil.IL1Iii(context, resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (drawableM887il == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.LlLI1.LL1IL(resourceId, resourceId2, drawableM887il, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m797llL1ii(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayILL = ILil.p020IiL.p027lLi1LL.I1I.IiL.ILL(resources, theme, attributeSet, ILil.ILil.Lil.ILil.AnimatedStateListDrawableItem);
        int resourceId = typedArrayILL.getResourceId(ILil.ILil.Lil.ILil.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = typedArrayILL.getResourceId(ILil.ILil.Lil.ILil.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable drawableM887il = resourceId2 > 0 ? I11L.m877IiL().m887il(context, resourceId2) : null;
        typedArrayILL.recycle();
        int[] iArrILL = ILL(attributeSet);
        if (drawableM887il == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM887il = xmlPullParser.getName().equals("vector") ? L11I.I1I(resources, xmlPullParser, attributeSet, theme) : Build.VERSION.SDK_INT >= 21 ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
        }
        if (drawableM887il != null) {
            return this.LlLI1.m802lIII(iArrILL, drawableM887il, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.IL, ILil.ILil.p012ILl.IL1Iii.ILil, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.iIlLiL) {
            super.mutate();
            if (this == this) {
                this.LlLI1.mo803lIlii();
                this.iIlLiL = true;
            }
        }
        return this;
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.IL, ILil.ILil.p012ILl.IL1Iii.ILil, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int iM804 = this.LlLI1.m804(iArr);
        boolean z = iM804 != I1I() && (iIi1(iM804) || m810iILLL1(iM804));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // ILil.ILil.p012ILl.IL1Iii.ILil, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        IiL iiL = this.f356llL1ii;
        if (iiL != null && (visible || z2)) {
            if (z) {
                iiL.I1I();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public IL1Iii(I1I i1i, Resources resources) {
        super(null);
        this.f355lIlii = -1;
        this.iIi1 = -1;
        mo794IiL(new I1I(i1i, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
