package androidx.appcompat.view.menu;

import ILil.ILil.IL1Iii;
import ILil.ILil.ILL;
import ILil.ILil.IiL;
import ILil.ILil.iILLL1;
import ILil.ILil.p015lIlii.llI;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.Lil;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements Lil.IL1Iii, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: I1I, reason: collision with root package name */
    public ImageView f3917I1I;
    public Drawable ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public C0116il f3918ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1416ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public TextView f3919Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public RadioButton f1417IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ImageView f1418IiL;
    public Drawable Lil;
    public boolean LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f1419Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ImageView f1420L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextView f1421iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public Context f1422lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f1423lIlii;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public LayoutInflater f1424llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public CheckBox f1425lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public LinearLayout f1426il;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, IL1Iii.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f1424llL1ii == null) {
            this.f1424llL1ii = LayoutInflater.from(getContext());
        }
        return this.f1424llL1ii;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f1418IiL;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void I1I() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(IiL.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f1425lLi1LL = checkBox;
        IL1Iii(checkBox);
    }

    public final void IL1Iii(View view) {
        ILil(view, -1);
    }

    public final void ILil(View view, int i) {
        LinearLayout linearLayout = this.f1426il;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    public final void Ilil() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(IiL.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f1417IL = radioButton;
        IL1Iii(radioButton);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m2257IL() {
        ImageView imageView = (ImageView) getInflater().inflate(IiL.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f3917I1I = imageView;
        ILil(imageView, 0);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1420L11I;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1420L11I.getLayoutParams();
        rect.top += this.f1420L11I.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public C0116il getItemData() {
        return this.f3918ILil;
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public void initialize(C0116il c0116il, int i) {
        this.f3918ILil = c0116il;
        setVisibility(c0116il.isVisible() ? 0 : 8);
        setTitle(c0116il.m1092L11I(this));
        setCheckable(c0116il.isCheckable());
        m2258lLi1LL(c0116il.m1093LlLLL(), c0116il.m1094iILLL1());
        setIcon(c0116il.getIcon());
        setEnabled(c0116il.isEnabled());
        setSubMenuArrowVisible(c0116il.hasSubMenu());
        setContentDescription(c0116il.getContentDescription());
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2258lLi1LL(boolean z, char c) {
        int i = (z && this.f3918ILil.m1093LlLLL()) ? 0 : 8;
        if (i == 0) {
            this.f1421iILLL1.setText(this.f3918ILil.m1090IiL());
        }
        if (this.f1421iILLL1.getVisibility() != i) {
            this.f1421iILLL1.setVisibility(i);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        iIlLiL.ill1LI1l(this, this.ILL);
        TextView textView = (TextView) findViewById(iILLL1.title);
        this.f3919Ilil = textView;
        int i = this.f1419Ll1;
        if (i != -1) {
            textView.setTextAppearance(this.f1422lIiI, i);
        }
        this.f1421iILLL1 = (TextView) findViewById(iILLL1.shortcut);
        ImageView imageView = (ImageView) findViewById(iILLL1.submenuarrow);
        this.f1418IiL = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.Lil);
        }
        this.f1420L11I = (ImageView) findViewById(iILLL1.group_divider);
        this.f1426il = (LinearLayout) findViewById(iILLL1.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f3917I1I != null && this.f1416ILl) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f3917I1I.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // ILil.ILil.ll丨L1ii.ILL.Lil.IL1Iii
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z && this.f1417IL == null && this.f1425lLi1LL == null) {
            return;
        }
        if (this.f3918ILil.m1095lIiI()) {
            if (this.f1417IL == null) {
                Ilil();
            }
            compoundButton = this.f1417IL;
            compoundButton2 = this.f1425lLi1LL;
        } else {
            if (this.f1425lLi1LL == null) {
                I1I();
            }
            compoundButton = this.f1425lLi1LL;
            compoundButton2 = this.f1417IL;
        }
        if (z) {
            compoundButton.setChecked(this.f3918ILil.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1425lLi1LL;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1417IL;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f3918ILil.m1095lIiI()) {
            if (this.f1417IL == null) {
                Ilil();
            }
            compoundButton = this.f1417IL;
        } else {
            if (this.f1425lLi1LL == null) {
                I1I();
            }
            compoundButton = this.f1425lLi1LL;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f1423lIlii = z;
        this.f1416ILl = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f1420L11I;
        if (imageView != null) {
            imageView.setVisibility((this.LlLI1 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f3918ILil.m11031() || this.f1423lIlii;
        if (z || this.f1416ILl) {
            ImageView imageView = this.f3917I1I;
            if (imageView == null && drawable == null && !this.f1416ILl) {
                return;
            }
            if (imageView == null) {
                m2257IL();
            }
            if (drawable == null && !this.f1416ILl) {
                this.f3917I1I.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f3917I1I;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f3917I1I.getVisibility() != 0) {
                this.f3917I1I.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f3919Ilil.getVisibility() != 8) {
                this.f3919Ilil.setVisibility(8);
            }
        } else {
            this.f3919Ilil.setText(charSequence);
            if (this.f3919Ilil.getVisibility() != 0) {
                this.f3919Ilil.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        llI lliI11li1 = llI.I11li1(getContext(), attributeSet, ILL.MenuView, i, 0);
        this.ILL = lliI11li1.m1016iILLL1(ILL.MenuView_android_itemBackground);
        this.f1419Ll1 = lliI11li1.m1011ILl(ILL.MenuView_android_itemTextAppearance, -1);
        this.f1416ILl = lliI11li1.IL1Iii(ILL.MenuView_preserveIconSpacing, false);
        this.f1422lIiI = context;
        this.Lil = lliI11li1.m1016iILLL1(ILL.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, IL1Iii.dropDownListViewStyle, 0);
        this.LlLI1 = typedArrayObtainStyledAttributes.hasValue(0);
        lliI11li1.m1022lL();
        typedArrayObtainStyledAttributes.recycle();
    }
}
