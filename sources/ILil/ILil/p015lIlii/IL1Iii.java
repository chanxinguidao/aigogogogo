package ILil.ILil.p015lIlii;

import ILil.ILil.ILL;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.l;
import ILil.p020IiL.p021ILl.llliI;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.ActionMenuView;

/* compiled from: AbsActionBarView.java */
/* loaded from: classes.dex */
public abstract class IL1Iii extends ViewGroup {

    /* renamed from: I1I, reason: collision with root package name */
    public final Context f2856I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final C0034IL1Iii f2857ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public ActionMenuPresenter f2858Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ActionMenuView f425IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f426IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f427L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public llliI f428iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f429lLi1LL;

    /* compiled from: AbsActionBarView.java */
    /* renamed from: ILil.ILil.lI丨lii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0034IL1Iii implements l {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f2860IL1Iii = false;

        /* renamed from: ILil, reason: collision with root package name */
        public int f2861ILil;

        public C0034IL1Iii() {
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void I1I(View view) {
            IL1Iii.super.setVisibility(0);
            this.f2860IL1Iii = false;
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void IL1Iii(View view) {
            this.f2860IL1Iii = true;
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            if (this.f2860IL1Iii) {
                return;
            }
            IL1Iii iL1Iii = IL1Iii.this;
            iL1Iii.f428iILLL1 = null;
            IL1Iii.super.setVisibility(this.f2861ILil);
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public C0034IL1Iii m897IL(llliI lllii, int i) {
            IL1Iii.this.f428iILLL1 = lllii;
            this.f2861ILil = i;
            return this;
        }
    }

    public IL1Iii(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static int m895IL(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public int I1I(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int Ilil(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public int getAnimatedVisibility() {
        return this.f428iILLL1 != null ? this.f2857ILil.f2861ILil : getVisibility();
    }

    public int getContentHeight() {
        return this.f429lLi1LL;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public llliI m896lLi1LL(int i, long j) {
        llliI lllii = this.f428iILLL1;
        if (lllii != null) {
            lllii.ILil();
        }
        if (i != 0) {
            llliI llliiI1I = iIlLiL.I1I(this);
            llliiI1I.IL1Iii(0.0f);
            llliiI1I.m1355IL(j);
            C0034IL1Iii c0034IL1Iii = this.f2857ILil;
            c0034IL1Iii.m897IL(llliiI1I, i);
            llliiI1I.m1359lLi1LL(c0034IL1Iii);
            return llliiI1I;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        llliI llliiI1I2 = iIlLiL.I1I(this);
        llliiI1I2.IL1Iii(1.0f);
        llliiI1I2.m1355IL(j);
        C0034IL1Iii c0034IL1Iii2 = this.f2857ILil;
        c0034IL1Iii2.m897IL(llliiI1I2, i);
        llliiI1I2.m1359lLi1LL(c0034IL1Iii2);
        return llliiI1I2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, ILL.ActionBar, ILil.ILil.IL1Iii.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(ILL.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2858Ilil;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.llliI(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f427L11I = false;
        }
        if (!this.f427L11I) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f427L11I = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f427L11I = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f426IiL = false;
        }
        if (!this.f426IiL) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f426IiL = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f426IiL = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            llliI lllii = this.f428iILLL1;
            if (lllii != null) {
                lllii.ILil();
            }
            super.setVisibility(i);
        }
    }

    public IL1Iii(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2857ILil = new C0034IL1Iii();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(ILil.ILil.IL1Iii.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f2856I1I = context;
        } else {
            this.f2856I1I = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
