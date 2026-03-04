package ILil.p036llL1ii;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* compiled from: SidePropagation.java */
/* loaded from: classes.dex */
public class iIlLiL extends lliiI1 {

    /* renamed from: ILil, reason: collision with root package name */
    public float f3543ILil = 3.0f;

    /* renamed from: I1I, reason: collision with root package name */
    public int f3542I1I = 80;

    @Override // ILil.p036llL1ii.llliI
    public long I1I(ViewGroup viewGroup, Transition transition, C1 c1, C1 c12) {
        int i;
        int iCenterX;
        int iCenterY;
        C1 c13 = c1;
        if (c13 == null && c12 == null) {
            return 0L;
        }
        Rect epicenter = transition.getEpicenter();
        if (c12 == null || Ilil(c13) == 0) {
            i = -1;
        } else {
            c13 = c12;
            i = 1;
        }
        int iM1776lLi1LL = m1776lLi1LL(c13);
        int iM1775iILLL1 = m1775iILLL1(c13);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fM1765IiL = m1765IiL(viewGroup, iM1776lLi1LL, iM1775iILLL1, iCenterX, iCenterY, iRound, iRound2, width, height) / m1766L11I(viewGroup);
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * i) / this.f3543ILil) * fM1765IiL);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /* renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1765IiL(android.view.View r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        /*
            r6 = this;
            int r0 = r6.f3542I1I
            r1 = 5
            r2 = 3
            r3 = 0
            r4 = 1
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 != r5) goto L19
            int r7 = ILil.p020IiL.p021ILl.iIlLiL.m1330l(r7)
            if (r7 != r4) goto L12
            goto L13
        L12:
            r4 = 0
        L13:
            if (r4 == 0) goto L17
        L15:
            r0 = 5
            goto L29
        L17:
            r0 = 3
            goto L29
        L19:
            r5 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r5) goto L29
            int r7 = ILil.p020IiL.p021ILl.iIlLiL.m1330l(r7)
            if (r7 != r4) goto L25
            goto L26
        L25:
            r4 = 0
        L26:
            if (r4 == 0) goto L15
            goto L17
        L29:
            if (r0 == r2) goto L51
            if (r0 == r1) goto L48
            r7 = 48
            if (r0 == r7) goto L3f
            r7 = 80
            if (r0 == r7) goto L36
            goto L59
        L36:
            int r9 = r9 - r13
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r3 = r9 + r7
            goto L59
        L3f:
            int r15 = r15 - r9
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r3 = r15 + r7
            goto L59
        L48:
            int r8 = r8 - r12
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r3 = r8 + r7
            goto L59
        L51:
            int r14 = r14 - r8
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r3 = r14 + r7
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ILil.p036llL1ii.iIlLiL.m1765IiL(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m1766L11I(ViewGroup viewGroup) {
        int i = this.f3542I1I;
        return (i == 3 || i == 5 || i == 8388611 || i == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m1767il(int i) {
        this.f3542I1I = i;
    }
}
