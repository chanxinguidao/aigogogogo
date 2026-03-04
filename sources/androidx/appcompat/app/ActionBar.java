package androidx.appcompat.app;

import ILil.ILil.ILL;
import ILil.ILil.p016llL1ii.ILil;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class ActionBar {

    public interface IL1Iii {
        void IL1Iii(boolean z);
    }

    @Deprecated
    public static abstract class ILil {
        public abstract Drawable I1I();

        public abstract CharSequence IL1Iii();

        public abstract View ILil();

        public abstract void Ilil();

        /* renamed from: I丨L, reason: contains not printable characters */
        public abstract CharSequence m2198IL();
    }

    public abstract ILil.ILil.p016llL1ii.ILil I11li1(ILil.IL1Iii iL1Iii);

    public abstract Context ILL();

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2194ILl() {
    }

    /* renamed from: I丨iL */
    public abstract boolean mo847IiL();

    public abstract boolean Lil(int i, KeyEvent keyEvent);

    public boolean LlLI1(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m2195Ll1() {
        return false;
    }

    /* renamed from: L丨1丨1丨I */
    public abstract void mo851L11I(boolean z);

    public abstract void iIi1(boolean z);

    public abstract void iIlLiL(CharSequence charSequence);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2196iILLL1() {
        return false;
    }

    /* renamed from: lIi丨I */
    public abstract void mo855lIiI(Configuration configuration);

    /* renamed from: lI丨lii */
    public abstract void mo857lIlii(boolean z);

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m2197llL1ii() {
        return false;
    }

    /* renamed from: 丨il */
    public abstract int mo860il();

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3853IL1Iii;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3853IL1Iii = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILL.ActionBarLayout);
            this.f3853IL1Iii = typedArrayObtainStyledAttributes.getInt(ILL.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f3853IL1Iii = 0;
            this.f3853IL1Iii = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f3853IL1Iii = 0;
            this.f3853IL1Iii = layoutParams.f3853IL1Iii;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3853IL1Iii = 0;
        }
    }
}
