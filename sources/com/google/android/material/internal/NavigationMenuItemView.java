package com.google.android.material.internal;

import ILil.ILil.p015lIlii.L1l;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.Lil;
import ILil.p020IiL.Lil.C0124il;
import ILil.p020IiL.p021ILl.IL1Iii;
import ILil.p020IiL.p021ILl.LL1IL.I1I;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p027lLi1LL.I1I.iILLL1;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements Lil.IL1Iii {
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private final IL1Iii accessibilityDelegate;
    private FrameLayout actionArea;
    public boolean checkable;
    private Drawable emptyDrawable;
    private boolean hasIconTintList;
    private int iconSize;
    private ColorStateList iconTintList;
    private C0116il itemData;
    private boolean needsEmptyIcon;
    private final CheckedTextView textView;

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void adjustAppearance() {
        if (shouldExpandActionArea()) {
            this.textView.setVisibility(8);
            FrameLayout frameLayout = this.actionArea;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                this.actionArea.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.textView.setVisibility(0);
        FrameLayout frameLayout2 = this.actionArea;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            this.actionArea.setLayoutParams(layoutParams2);
        }
    }

    private StateListDrawable createDefaultBackground() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(ILil.ILil.IL1Iii.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(CHECKED_STATE_SET, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.actionArea == null) {
                this.actionArea = (FrameLayout) ((ViewStub) findViewById(com.google.android.material.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.actionArea.removeAllViews();
            this.actionArea.addView(view);
        }
    }

    private boolean shouldExpandActionArea() {
        return this.itemData.getTitle() == null && this.itemData.getIcon() == null && this.itemData.getActionView() != null;
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public C0116il getItemData() {
        return this.itemData;
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public void initialize(C0116il c0116il, int i) throws Resources.NotFoundException {
        this.itemData = c0116il;
        setVisibility(c0116il.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            iIlLiL.ill1LI1l(this, createDefaultBackground());
        }
        setCheckable(c0116il.isCheckable());
        setChecked(c0116il.isChecked());
        setEnabled(c0116il.isEnabled());
        setTitle(c0116il.getTitle());
        setIcon(c0116il.getIcon());
        setActionView(c0116il.getActionView());
        setContentDescription(c0116il.getContentDescription());
        L1l.IL1Iii(this, c0116il.getTooltipText());
        adjustAppearance();
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0116il c0116il = this.itemData;
        if (c0116il != null && c0116il.isCheckable() && this.itemData.isChecked()) {
            ViewGroup.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout frameLayout = this.actionArea;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.textView.setCompoundDrawables(null, null, null, null);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.checkable != z) {
            this.checkable = z;
            this.accessibilityDelegate.sendAccessibilityEvent(this.textView, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.textView.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIcon(Drawable drawable) throws Resources.NotFoundException {
        if (drawable != null) {
            if (this.hasIconTintList) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = ILil.p020IiL.p025iILLL1.ILL.IL1Iii.m1453lIlii(drawable).mutate();
                ILil.p020IiL.p025iILLL1.ILL.IL1Iii.Lil(drawable, this.iconTintList);
            }
            int i = this.iconSize;
            drawable.setBounds(0, 0, i, i);
        } else if (this.needsEmptyIcon) {
            if (this.emptyDrawable == null) {
                Drawable drawableIL1Iii = iILLL1.IL1Iii(getResources(), com.google.android.material.R.drawable.navigation_empty_icon, getContext().getTheme());
                this.emptyDrawable = drawableIL1Iii;
                if (drawableIL1Iii != null) {
                    int i2 = this.iconSize;
                    drawableIL1Iii.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.emptyDrawable;
        }
        C0124il.m1420Ll1(this.textView, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.textView.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.iconSize = i;
    }

    public void setIconTintList(ColorStateList colorStateList) throws Resources.NotFoundException {
        this.iconTintList = colorStateList;
        this.hasIconTintList = colorStateList != null;
        C0116il c0116il = this.itemData;
        if (c0116il != null) {
            setIcon(c0116il.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.textView.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.needsEmptyIcon = z;
    }

    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearance(int i) {
        C0124il.m1425llL1ii(this.textView, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.textView.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.textView.setText(charSequence);
    }

    public boolean showsIcon() {
        return true;
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii iL1Iii = new IL1Iii() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // ILil.p020IiL.p021ILl.IL1Iii
            public void onInitializeAccessibilityNodeInfo(View view, I1I i1i) {
                super.onInitializeAccessibilityNodeInfo(view, i1i);
                i1i.i1(NavigationMenuItemView.this.checkable);
            }
        };
        this.accessibilityDelegate = iL1Iii;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.material.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.google.android.material.R.id.design_menu_item_text);
        this.textView = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        iIlLiL.lL(checkedTextView, iL1Iii);
    }
}
