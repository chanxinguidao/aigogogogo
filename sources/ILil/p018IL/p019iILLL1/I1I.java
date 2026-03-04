package ILil.p018IL.p019iILLL1;

import ILil.p018IL.p019iILLL1.IiL;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: CardViewBaseImpl.java */
/* loaded from: classes.dex */
public class I1I implements lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final RectF f3094IL1Iii = new RectF();

    /* compiled from: CardViewBaseImpl.java */
    public class IL1Iii implements IiL.IL1Iii {
        public IL1Iii() {
        }

        @Override // ILil.p018IL.p019iILLL1.IiL.IL1Iii
        public void IL1Iii(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float fWidth = (rectF.width() - f2) - 1.0f;
            float fHeight = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                I1I.this.f3094IL1Iii.set(f4, f4, f3, f3);
                int iSave = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(I1I.this.f3094IL1Iii, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(I1I.this.f3094IL1Iii, 180.0f, 90.0f, true, paint);
                canvas.translate(fHeight, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(I1I.this.f3094IL1Iii, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(I1I.this.f3094IL1Iii, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(iSave);
                float f5 = (rectF.left + f3) - 1.0f;
                float f6 = rectF.top;
                canvas.drawRect(f5, f6, (rectF.right - f3) + 1.0f, f6 + f3, paint);
                float f7 = (rectF.left + f3) - 1.0f;
                float f8 = rectF.bottom;
                canvas.drawRect(f7, f8 - f3, (rectF.right - f3) + 1.0f, f8, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public float I1I(IL il) {
        return m1180llL1ii(il).m1188Ll1();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void IL1Iii(IL il, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        IiL iiLLlLI1 = LlLI1(context, colorStateList, f, f2, f3);
        iiLLlLI1.m1191lIiI(il.I1I());
        il.ILil(iiLLlLI1);
        mo1177L11I(il);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public float ILL(IL il) {
        return m1180llL1ii(il).m1195il();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void ILil(IL il, float f) {
        m1180llL1ii(il).LlLI1(f);
        mo1177L11I(il);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo1173ILl(IL il, ColorStateList colorStateList) {
        m1180llL1ii(il).Lil(colorStateList);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void Ilil(IL il) {
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: I丨L, reason: contains not printable characters */
    public float mo1174IL(IL il) {
        return m1180llL1ii(il).m1190iILLL1();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: I丨iL, reason: contains not printable characters */
    public ColorStateList mo1175IiL(IL il) {
        return m1180llL1ii(il).m1194lLi1LL();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void Lil(IL il, float f) {
        m1180llL1ii(il).m1193llL1ii(f);
        mo1177L11I(il);
    }

    public final IiL LlLI1(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new IiL(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: Ll丨1, reason: contains not printable characters */
    public float mo1176Ll1(IL il) {
        return m1180llL1ii(il).ILL();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo1177L11I(IL il) {
        Rect rect = new Rect();
        m1180llL1ii(il).m1187IiL(rect);
        il.IL1Iii((int) Math.ceil(mo1176Ll1(il)), (int) Math.ceil(ILL(il)));
        il.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public float mo1178iILLL1(IL il) {
        return m1180llL1ii(il).m1189L11I();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void mo1179lIiI(IL il) {
        m1180llL1ii(il).m1191lIiI(il.I1I());
        mo1177L11I(il);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public final IiL m1180llL1ii(IL il) {
        return (IiL) il.Ilil();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo1181lLi1LL(IL il, float f) {
        m1180llL1ii(il).m1192lIlii(f);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: 丨il, reason: contains not printable characters */
    public void mo1182il() {
        IiL.f666lIlii = new IL1Iii();
    }
}
