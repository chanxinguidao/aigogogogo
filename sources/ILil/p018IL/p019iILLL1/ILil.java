package ILil.p018IL.p019iILLL1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* compiled from: CardViewApi21Impl.java */
/* loaded from: classes.dex */
public class ILil implements lLi1LL {
    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public float I1I(IL il) {
        return il.mo1184lLi1LL().getElevation();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void IL1Iii(IL il, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        il.ILil(new iILLL1(colorStateList, f));
        View viewMo1184lLi1LL = il.mo1184lLi1LL();
        viewMo1184lLi1LL.setClipToOutline(true);
        viewMo1184lLi1LL.setElevation(f2);
        Lil(il, f3);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public float ILL(IL il) {
        return mo1174IL(il) * 2.0f;
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void ILil(IL il, float f) {
        LlLI1(il).m1197IiL(f);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: IL丨丨l */
    public void mo1173ILl(IL il, ColorStateList colorStateList) {
        LlLI1(il).m1200lLi1LL(colorStateList);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void Ilil(IL il) {
        Lil(il, mo1178iILLL1(il));
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: I丨L */
    public float mo1174IL(IL il) {
        return LlLI1(il).m1196IL();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: I丨iL */
    public ColorStateList mo1175IiL(IL il) {
        return LlLI1(il).ILil();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    public void Lil(IL il, float f) {
        LlLI1(il).m1199iILLL1(f, il.mo1183IL(), il.I1I());
        mo1177L11I(il);
    }

    public final iILLL1 LlLI1(IL il) {
        return (iILLL1) il.Ilil();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: Ll丨1 */
    public float mo1176Ll1(IL il) {
        return mo1174IL(il) * 2.0f;
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: L丨1丨1丨I */
    public void mo1177L11I(IL il) {
        if (!il.mo1183IL()) {
            il.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float fMo1178iILLL1 = mo1178iILLL1(il);
        float fMo1174IL = mo1174IL(il);
        int iCeil = (int) Math.ceil(IiL.I1I(fMo1178iILLL1, fMo1174IL, il.I1I()));
        int iCeil2 = (int) Math.ceil(IiL.m1185IL(fMo1178iILLL1, fMo1174IL, il.I1I()));
        il.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: iI丨LLL1 */
    public float mo1178iILLL1(IL il) {
        return LlLI1(il).I1I();
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: lIi丨I */
    public void mo1179lIiI(IL il) {
        Lil(il, mo1178iILLL1(il));
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: l丨Li1LL */
    public void mo1181lLi1LL(IL il, float f) {
        il.mo1184lLi1LL().setElevation(f);
    }

    @Override // ILil.p018IL.p019iILLL1.lLi1LL
    /* renamed from: 丨il */
    public void mo1182il() {
    }
}
