package ILil.p035lIlii.IL1Iii.IL1Iii;

import ILil.Ilil.Ll1;
import ILil.p020IiL.p027lLi1LL.I1I.IiL;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatedVectorDrawableCompat.java */
/* loaded from: classes.dex */
public class ILil extends IiL implements Animatable {

    /* renamed from: I1I, reason: collision with root package name */
    public C0062ILil f3466I1I;

    /* renamed from: Ilil, reason: collision with root package name */
    public ArgbEvaluator f3467Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Context f888IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Drawable.Callback f889lLi1LL;

    /* compiled from: AnimatedVectorDrawableCompat.java */
    public class IL1Iii implements Drawable.Callback {
        public IL1Iii() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            ILil.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            ILil.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            ILil.this.unscheduleSelf(runnable);
        }
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    /* renamed from: ILil.lI丨lii.IL1Iii.IL1Iii.ILil$ILil, reason: collision with other inner class name */
    public static class C0062ILil extends Drawable.ConstantState {

        /* renamed from: I1I, reason: collision with root package name */
        public AnimatorSet f3470I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3471IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public L11I f3472ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public Ll1<Animator, String> f3473Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public ArrayList<Animator> f890IL;

        public C0062ILil(Context context, C0062ILil c0062ILil, Drawable.Callback callback, Resources resources) {
            if (c0062ILil != null) {
                this.f3471IL1Iii = c0062ILil.f3471IL1Iii;
                L11I l11i = c0062ILil.f3472ILil;
                if (l11i != null) {
                    Drawable.ConstantState constantState = l11i.getConstantState();
                    if (resources != null) {
                        this.f3472ILil = (L11I) constantState.newDrawable(resources);
                    } else {
                        this.f3472ILil = (L11I) constantState.newDrawable();
                    }
                    L11I l11i2 = this.f3472ILil;
                    l11i2.mutate();
                    L11I l11i3 = l11i2;
                    this.f3472ILil = l11i3;
                    l11i3.setCallback(callback);
                    this.f3472ILil.setBounds(c0062ILil.f3472ILil.getBounds());
                    this.f3472ILil.m1724IiL(false);
                }
                ArrayList<Animator> arrayList = c0062ILil.f890IL;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f890IL = new ArrayList<>(size);
                    this.f3473Ilil = new Ll1<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = c0062ILil.f890IL.get(i);
                        Animator animatorClone = animator.clone();
                        String str = c0062ILil.f3473Ilil.get(animator);
                        animatorClone.setTarget(this.f3472ILil.m1723IL(str));
                        this.f890IL.add(animatorClone);
                        this.f3473Ilil.put(animatorClone, str);
                    }
                    IL1Iii();
                }
            }
        }

        public void IL1Iii() {
            if (this.f3470I1I == null) {
                this.f3470I1I = new AnimatorSet();
            }
            this.f3470I1I.playTogether(this.f890IL);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3471IL1Iii;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public ILil() {
        this(null, null, null);
    }

    public static ILil IL1Iii(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        ILil iLil = new ILil(context);
        iLil.inflate(resources, xmlPullParser, attributeSet, theme);
        return iLil;
    }

    public final void I1I(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                I1I(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.f3467Ilil == null) {
                    this.f3467Ilil = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f3467Ilil);
            }
        }
    }

    public final void ILil(String str, Animator animator) {
        animator.setTarget(this.f3466I1I.f3472ILil.m1723IL(str));
        if (Build.VERSION.SDK_INT < 21) {
            I1I(animator);
        }
        C0062ILil c0062ILil = this.f3466I1I;
        if (c0062ILil.f890IL == null) {
            c0062ILil.f890IL = new ArrayList<>();
            this.f3466I1I.f3473Ilil = new Ll1<>();
        }
        this.f3466I1I.f890IL.add(animator);
        this.f3466I1I.f3473Ilil.put(animator, str);
    }

    @Override // ILil.p035lIlii.IL1Iii.IL1Iii.IiL, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.IL1Iii(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            return ILil.p020IiL.p025iILLL1.ILL.IL1Iii.ILil(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f3466I1I.f3472ILil.draw(canvas);
        if (this.f3466I1I.f3470I1I.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1447IL(drawable) : this.f3466I1I.f3472ILil.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3466I1I.f3471IL1Iii;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Ilil(drawable) : this.f3466I1I.f3472ILil.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3475ILil == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new I1I(this.f3475ILil.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f3466I1I.f3472ILil.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f3466I1I.f3472ILil.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.getOpacity() : this.f3466I1I.f3472ILil.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1451iILLL1(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayILL = IiL.ILL(resources, theme, attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f3465Ilil);
                    int resourceId = typedArrayILL.getResourceId(0, 0);
                    if (resourceId != 0) {
                        L11I l11iILil = L11I.ILil(resources, resourceId, theme);
                        l11iILil.m1724IiL(false);
                        l11iILil.setCallback(this.f889lLi1LL);
                        L11I l11i = this.f3466I1I.f3472ILil;
                        if (l11i != null) {
                            l11i.setCallback(null);
                        }
                        this.f3466I1I.f3472ILil = l11iILil;
                    }
                    typedArrayILL.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, ILil.p035lIlii.IL1Iii.IL1Iii.IL1Iii.f886lLi1LL);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f888IL;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        ILil(string, IL.m1715L11I(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f3466I1I.IL1Iii();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1448IiL(drawable) : this.f3466I1I.f3472ILil.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f3466I1I.f3470I1I.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.isStateful() : this.f3466I1I.f3472ILil.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f3466I1I.f3472ILil.setBounds(rect);
        }
    }

    @Override // ILil.p035lIlii.IL1Iii.IL1Iii.IiL, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.setLevel(i) : this.f3466I1I.f3472ILil.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3475ILil;
        return drawable != null ? drawable.setState(iArr) : this.f3466I1I.f3472ILil.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f3466I1I.f3472ILil.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1456il(drawable, z);
        } else {
            this.f3466I1I.f3472ILil.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f3466I1I.f3472ILil.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTint(int i) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1446ILl(drawable, i);
        } else {
            this.f3466I1I.f3472ILil.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawable, colorStateList);
        } else {
            this.f3466I1I.f3472ILil.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, ILil.p020IiL.p025iILLL1.ILL.ILil
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ILil.p020IiL.p025iILLL1.ILL.IL1Iii.LlLI1(drawable, mode);
        } else {
            this.f3466I1I.f3472ILil.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f3466I1I.f3472ILil.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f3466I1I.f3470I1I.isStarted()) {
                return;
            }
            this.f3466I1I.f3470I1I.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f3475ILil;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f3466I1I.f3470I1I.end();
        }
    }

    public ILil(Context context) {
        this(context, null, null);
    }

    /* compiled from: AnimatedVectorDrawableCompat.java */
    public static class I1I extends Drawable.ConstantState {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Drawable.ConstantState f3468IL1Iii;

        public I1I(Drawable.ConstantState constantState) {
            this.f3468IL1Iii = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3468IL1Iii.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3468IL1Iii.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            ILil iLil = new ILil();
            Drawable drawableNewDrawable = this.f3468IL1Iii.newDrawable();
            iLil.f3475ILil = drawableNewDrawable;
            drawableNewDrawable.setCallback(iLil.f889lLi1LL);
            return iLil;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            ILil iLil = new ILil();
            Drawable drawableNewDrawable = this.f3468IL1Iii.newDrawable(resources);
            iLil.f3475ILil = drawableNewDrawable;
            drawableNewDrawable.setCallback(iLil.f889lLi1LL);
            return iLil;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            ILil iLil = new ILil();
            Drawable drawableNewDrawable = this.f3468IL1Iii.newDrawable(resources, theme);
            iLil.f3475ILil = drawableNewDrawable;
            drawableNewDrawable.setCallback(iLil.f889lLi1LL);
            return iLil;
        }
    }

    public ILil(Context context, C0062ILil c0062ILil, Resources resources) {
        this.f3467Ilil = null;
        IL1Iii iL1Iii = new IL1Iii();
        this.f889lLi1LL = iL1Iii;
        this.f888IL = context;
        if (c0062ILil != null) {
            this.f3466I1I = c0062ILil;
        } else {
            this.f3466I1I = new C0062ILil(context, c0062ILil, iL1Iii, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, Resources.NotFoundException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
