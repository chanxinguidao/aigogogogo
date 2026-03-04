package androidx.appcompat.widget;

import ILil.ILil.p015lIlii.iIi1;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class FitWindowsFrameLayout extends FrameLayout implements iIi1 {

    /* renamed from: ILil, reason: collision with root package name */
    public iIi1.IL1Iii f3981ILil;

    public FitWindowsFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        iIi1.IL1Iii iL1Iii = this.f3981ILil;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // ILil.ILil.p015lIlii.iIi1
    public void setOnFitSystemWindowsListener(iIi1.IL1Iii iL1Iii) {
        this.f3981ILil = iL1Iii;
    }

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
