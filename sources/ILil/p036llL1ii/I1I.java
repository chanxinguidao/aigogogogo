package ILil.p036llL1ii;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: CircularPropagation.java */
/* loaded from: classes.dex */
public class I1I extends lliiI1 {

    /* renamed from: ILil, reason: collision with root package name */
    public float f3509ILil = 3.0f;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static float m1745IiL(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Override // ILil.p036llL1ii.llliI
    public long I1I(ViewGroup viewGroup, Transition transition, C1 c1, C1 c12) {
        int i;
        int iRound;
        int iCenterX;
        if (c1 == null && c12 == null) {
            return 0L;
        }
        if (c12 == null || Ilil(c1) == 0) {
            i = -1;
        } else {
            c1 = c12;
            i = 1;
        }
        int iM1776lLi1LL = m1776lLi1LL(c1);
        int iM1775iILLL1 = m1775iILLL1(c1);
        Rect epicenter = transition.getEpicenter();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iRound = epicenter.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int iRound2 = Math.round(r5[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(r5[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fM1745IiL = m1745IiL(iM1776lLi1LL, iM1775iILLL1, iCenterX, iRound) / m1745IiL(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * i) / this.f3509ILil) * fM1745IiL);
    }
}
