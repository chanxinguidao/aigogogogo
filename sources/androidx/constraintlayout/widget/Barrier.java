package androidx.constraintlayout.widget;

import ILil.p037lLi1LL.IL1Iii.ILL.ILil;
import ILil.p037lLi1LL.ILil.I1I;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public int f1574IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1575L11I;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ILil f1576il;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void ILil(AttributeSet attributeSet) throws IllegalAccessException, IllegalArgumentException {
        super.ILil(attributeSet);
        this.f1576il = new ILil();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, I1I.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == I1I.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == I1I.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f1576il.m1801iI1L1Ll(typedArrayObtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f4032Ilil = this.f1576il;
        m2350lLi1LL();
    }

    public int getType() {
        return this.f1574IiL;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f1576il.m1801iI1L1Ll(z);
    }

    public void setType(int i) {
        this.f1574IiL = i;
        this.f1575L11I = i;
        if (Build.VERSION.SDK_INT >= 17) {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i2 = this.f1574IiL;
                if (i2 == 5) {
                    this.f1575L11I = 1;
                } else if (i2 == 6) {
                    this.f1575L11I = 0;
                }
            } else {
                int i3 = this.f1574IiL;
                if (i3 == 5) {
                    this.f1575L11I = 0;
                } else if (i3 == 6) {
                    this.f1575L11I = 1;
                }
            }
        } else if (i == 5) {
            this.f1575L11I = 0;
        } else if (i == 6) {
            this.f1575L11I = 1;
        }
        this.f1576il.m1802iLiLI(this.f1575L11I);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }
}
