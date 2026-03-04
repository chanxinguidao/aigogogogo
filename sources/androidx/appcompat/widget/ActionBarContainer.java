package androidx.appcompat.widget;

import ILil.ILil.ILL;
import ILil.ILil.iILLL1;
import ILil.ILil.p015lIlii.C1;
import ILil.ILil.p015lIlii.ILil;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.opencv.calib3d.Calib3d;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: I1I, reason: collision with root package name */
    public View f3920I1I;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f3921ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public View f3922Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public View f1427IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Drawable f1428IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f1429L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Drawable f1430iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Drawable f1431lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1432il;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public final int IL1Iii(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final boolean ILil(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1431lLi1LL;
        if (drawable != null && drawable.isStateful()) {
            this.f1431lLi1LL.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1430iILLL1;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1430iILLL1.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1428IiL;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1428IiL.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f3920I1I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1431lLi1LL;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1430iILLL1;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1428IiL;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1427IL = findViewById(iILLL1.action_bar);
        this.f3922Ilil = findViewById(iILLL1.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3921ILil || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f3920I1I;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i5 = layoutParams.bottomMargin;
            view.layout(i, measuredHeight2 - i5, i3, measuredHeight - i5);
        }
        if (this.f1429L11I) {
            Drawable drawable2 = this.f1428IiL;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f1431lLi1LL != null) {
                if (this.f1427IL.getVisibility() == 0) {
                    this.f1431lLi1LL.setBounds(this.f1427IL.getLeft(), this.f1427IL.getTop(), this.f1427IL.getRight(), this.f1427IL.getBottom());
                } else {
                    View view2 = this.f3922Ilil;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1431lLi1LL.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1431lLi1LL.setBounds(this.f3922Ilil.getLeft(), this.f3922Ilil.getTop(), this.f3922Ilil.getRight(), this.f3922Ilil.getBottom());
                    }
                }
                z3 = true;
            }
            this.f1432il = z4;
            if (!z4 || (drawable = this.f1430iILLL1) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (this.f1427IL == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.ILL) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f1427IL == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.f3920I1I;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!ILil(this.f1427IL) ? IL1Iii(this.f1427IL) : !ILil(this.f3922Ilil) ? IL1Iii(this.f3922Ilil) : 0) + IL1Iii(this.f3920I1I), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1431lLi1LL;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1431lLi1LL);
        }
        this.f1431lLi1LL = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1427IL;
            if (view != null) {
                this.f1431lLi1LL.setBounds(view.getLeft(), this.f1427IL.getTop(), this.f1427IL.getRight(), this.f1427IL.getBottom());
            }
        }
        boolean z = true;
        if (!this.f1429L11I ? this.f1431lLi1LL != null || this.f1430iILLL1 != null : this.f1428IiL != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1428IiL;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1428IiL);
        }
        this.f1428IiL = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1429L11I && (drawable2 = this.f1428IiL) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1429L11I ? !(this.f1431lLi1LL != null || this.f1430iILLL1 != null) : this.f1428IiL == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1430iILLL1;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1430iILLL1);
        }
        this.f1430iILLL1 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1432il && (drawable2 = this.f1430iILLL1) != null) {
                drawable2.setBounds(this.f3920I1I.getLeft(), this.f3920I1I.getTop(), this.f3920I1I.getRight(), this.f3920I1I.getBottom());
            }
        }
        boolean z = true;
        if (!this.f1429L11I ? this.f1431lLi1LL != null || this.f1430iILLL1 != null : this.f1428IiL != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setTabContainer(C1 c1) {
        View view = this.f3920I1I;
        if (view != null) {
            removeView(view);
        }
        this.f3920I1I = c1;
        if (c1 != null) {
            addView(c1);
            ViewGroup.LayoutParams layoutParams = c1.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c1.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.f3921ILil = z;
        setDescendantFocusability(z ? 393216 : Calib3d.CALIB_TILTED_MODEL);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1431lLi1LL;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f1430iILLL1;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f1428IiL;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f1431lLi1LL && !this.f1429L11I) || (drawable == this.f1430iILLL1 && this.f1432il) || ((drawable == this.f1428IiL && this.f1429L11I) || super.verifyDrawable(drawable));
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        iIlLiL.ill1LI1l(this, new ILil(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILL.ActionBar);
        this.f1431lLi1LL = typedArrayObtainStyledAttributes.getDrawable(ILL.ActionBar_background);
        this.f1430iILLL1 = typedArrayObtainStyledAttributes.getDrawable(ILL.ActionBar_backgroundStacked);
        this.ILL = typedArrayObtainStyledAttributes.getDimensionPixelSize(ILL.ActionBar_height, -1);
        boolean z = true;
        if (getId() == iILLL1.split_action_bar) {
            this.f1429L11I = true;
            this.f1428IiL = typedArrayObtainStyledAttributes.getDrawable(ILL.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1429L11I ? this.f1431lLi1LL != null || this.f1430iILLL1 != null : this.f1428IiL != null) {
            z = false;
        }
        setWillNotDraw(z);
    }
}
