package androidx.appcompat.widget;

import ILil.ILil.p015lIlii.iIi1;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout implements iIi1 {

    /* renamed from: ILil, reason: collision with root package name */
    public iIi1.IL1Iii f3982ILil;

    public FitWindowsLinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        iIi1.IL1Iii iL1Iii = this.f3982ILil;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // ILil.ILil.p015lIlii.iIi1
    public void setOnFitSystemWindowsListener(iIi1.IL1Iii iL1Iii) {
        this.f3982ILil = iL1Iii;
    }

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
