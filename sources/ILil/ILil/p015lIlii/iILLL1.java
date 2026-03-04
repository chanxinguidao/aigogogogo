package ILil.ILil.p015lIlii;

import ILil.ILil.I1I;
import ILil.ILil.lLi1LL;
import ILil.ILil.p015lIlii.I11L;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: AppCompatDrawableManager.java */
/* renamed from: ILil.ILil.lI丨lii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public final class iILLL1 {

    /* renamed from: I1I, reason: collision with root package name */
    public static iILLL1 f2895I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public static final PorterDuff.Mode f2896ILil = PorterDuff.Mode.SRC_IN;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public I11L f2897IL1Iii;

    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: ILil.ILil.lI丨lii.iI丨LLL1$IL1Iii */
    public static class IL1Iii implements I11L.lLi1LL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int[] f2899IL1Iii = {lLi1LL.abc_textfield_search_default_mtrl_alpha, lLi1LL.abc_textfield_default_mtrl_alpha, lLi1LL.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: ILil, reason: collision with root package name */
        public final int[] f2900ILil = {lLi1LL.abc_ic_commit_search_api_mtrl_alpha, lLi1LL.abc_seekbar_tick_mark_material, lLi1LL.abc_ic_menu_share_mtrl_alpha, lLi1LL.abc_ic_menu_copy_mtrl_am_alpha, lLi1LL.abc_ic_menu_cut_mtrl_alpha, lLi1LL.abc_ic_menu_selectall_mtrl_alpha, lLi1LL.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: I1I, reason: collision with root package name */
        public final int[] f2898I1I = {lLi1LL.abc_textfield_activated_mtrl_alpha, lLi1LL.abc_textfield_search_activated_mtrl_alpha, lLi1LL.abc_cab_background_top_mtrl_alpha, lLi1LL.abc_text_cursor_material, lLi1LL.abc_text_select_handle_left_mtrl_dark, lLi1LL.abc_text_select_handle_middle_mtrl_dark, lLi1LL.abc_text_select_handle_right_mtrl_dark, lLi1LL.abc_text_select_handle_left_mtrl_light, lLi1LL.abc_text_select_handle_middle_mtrl_light, lLi1LL.abc_text_select_handle_right_mtrl_light};

        /* renamed from: I丨L, reason: contains not printable characters */
        public final int[] f464IL = {lLi1LL.abc_popup_background_mtrl_mult, lLi1LL.abc_cab_background_internal_bg, lLi1LL.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: Ilil, reason: collision with root package name */
        public final int[] f2901Ilil = {lLi1LL.abc_tab_indicator_material, lLi1LL.abc_textfield_search_material};

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int[] f465lLi1LL = {lLi1LL.abc_btn_check_material, lLi1LL.abc_btn_radio_material, lLi1LL.abc_btn_check_material_anim, lLi1LL.abc_btn_radio_material_anim};

        @Override // ILil.ILil.p015lIlii.I11L.lLi1LL
        public Drawable I1I(I11L i11l, Context context, int i) {
            if (i == lLi1LL.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{i11l.m887il(context, lLi1LL.abc_cab_background_internal_bg), i11l.m887il(context, lLi1LL.abc_cab_background_top_mtrl_alpha)});
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[RETURN] */
        @Override // ILil.ILil.p015lIlii.I11L.lLi1LL
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean IL1Iii(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = ILil.ILil.p015lIlii.iILLL1.IL1Iii()
                int[] r1 = r6.f2899IL1Iii
                boolean r1 = r6.m977lLi1LL(r1, r8)
                r2 = 16842801(0x1010031, float:2.3693695E-38)
                r3 = -1
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L17
                int r2 = ILil.ILil.IL1Iii.colorControlNormal
            L14:
                r8 = -1
            L15:
                r1 = 1
                goto L44
            L17:
                int[] r1 = r6.f2898I1I
                boolean r1 = r6.m977lLi1LL(r1, r8)
                if (r1 == 0) goto L22
                int r2 = ILil.ILil.IL1Iii.colorControlActivated
                goto L14
            L22:
                int[] r1 = r6.f464IL
                boolean r1 = r6.m977lLi1LL(r1, r8)
                if (r1 == 0) goto L2d
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L14
            L2d:
                int r1 = ILil.ILil.lLi1LL.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L3c
                r2 = 16842800(0x1010030, float:2.3693693E-38)
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                goto L15
            L3c:
                int r1 = ILil.ILil.lLi1LL.abc_dialog_material_background
                if (r8 != r1) goto L41
                goto L14
            L41:
                r8 = -1
                r1 = 0
                r2 = 0
            L44:
                if (r1 == 0) goto L61
                boolean r1 = ILil.ILil.p015lIlii.llL1ii.IL1Iii(r9)
                if (r1 == 0) goto L50
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L50:
                int r7 = ILil.ILil.p015lIlii.C0112lIII.ILil(r7, r2)
                android.graphics.PorterDuffColorFilter r7 = ILil.ILil.p015lIlii.iILLL1.Ilil(r7, r0)
                r9.setColorFilter(r7)
                if (r8 == r3) goto L60
                r9.setAlpha(r8)
            L60:
                return r5
            L61:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ILil.ILil.p015lIlii.iILLL1.IL1Iii.IL1Iii(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        public final ColorStateList ILL(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = ILil.ILil.IL1Iii.colorSwitchThumbNormal;
            ColorStateList colorStateListM1004IL = C0112lIII.m1004IL(context, i);
            if (colorStateListM1004IL == null || !colorStateListM1004IL.isStateful()) {
                iArr[0] = C0112lIII.f2923ILil;
                iArr2[0] = C0112lIII.IL1Iii(context, i);
                iArr[1] = C0112lIII.f2924Ilil;
                iArr2[1] = C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorControlActivated);
                iArr[2] = C0112lIII.f486lLi1LL;
                iArr2[2] = C0112lIII.ILil(context, i);
            } else {
                iArr[0] = C0112lIII.f2923ILil;
                iArr2[0] = colorStateListM1004IL.getColorForState(iArr[0], 0);
                iArr[1] = C0112lIII.f2924Ilil;
                iArr2[1] = C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorControlActivated);
                iArr[2] = C0112lIII.f486lLi1LL;
                iArr2[2] = colorStateListM1004IL.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        @Override // ILil.ILil.p015lIlii.I11L.lLi1LL
        public PorterDuff.Mode ILil(int i) {
            if (i == lLi1LL.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // ILil.ILil.p015lIlii.I11L.lLi1LL
        public boolean Ilil(Context context, int i, Drawable drawable) {
            if (i == lLi1LL.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = ILil.ILil.IL1Iii.colorControlNormal;
                m974Ll1(drawableFindDrawableByLayerId, C0112lIII.ILil(context, i2), iILLL1.f2896ILil);
                m974Ll1(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C0112lIII.ILil(context, i2), iILLL1.f2896ILil);
                m974Ll1(layerDrawable.findDrawableByLayerId(R.id.progress), C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorControlActivated), iILLL1.f2896ILil);
                return true;
            }
            if (i != lLi1LL.abc_ratingbar_material && i != lLi1LL.abc_ratingbar_indicator_material && i != lLi1LL.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m974Ll1(layerDrawable2.findDrawableByLayerId(R.id.background), C0112lIII.IL1Iii(context, ILil.ILil.IL1Iii.colorControlNormal), iILLL1.f2896ILil);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = ILil.ILil.IL1Iii.colorControlActivated;
            m974Ll1(drawableFindDrawableByLayerId2, C0112lIII.ILil(context, i3), iILLL1.f2896ILil);
            m974Ll1(layerDrawable2.findDrawableByLayerId(R.id.progress), C0112lIII.ILil(context, i3), iILLL1.f2896ILil);
            return true;
        }

        @Override // ILil.ILil.p015lIlii.I11L.lLi1LL
        /* renamed from: I丨L */
        public ColorStateList mo892IL(Context context, int i) {
            if (i == lLi1LL.abc_edit_text_material) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_edittext);
            }
            if (i == lLi1LL.abc_switch_track_mtrl_alpha) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_switch_track);
            }
            if (i == lLi1LL.abc_switch_thumb_material) {
                return ILL(context);
            }
            if (i == lLi1LL.abc_btn_default_mtrl_shape) {
                return m978il(context);
            }
            if (i == lLi1LL.abc_btn_borderless_material) {
                return m976iILLL1(context);
            }
            if (i == lLi1LL.abc_btn_colored_material) {
                return m975L11I(context);
            }
            if (i == lLi1LL.abc_spinner_mtrl_am_alpha || i == lLi1LL.abc_spinner_textfield_background_material) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_spinner);
            }
            if (m977lLi1LL(this.f2900ILil, i)) {
                return C0112lIII.m1004IL(context, ILil.ILil.IL1Iii.colorControlNormal);
            }
            if (m977lLi1LL(this.f2901Ilil, i)) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_default);
            }
            if (m977lLi1LL(this.f465lLi1LL, i)) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_btn_checkable);
            }
            if (i == lLi1LL.abc_seekbar_thumb_material) {
                return ILil.ILil.p014lIiI.IL1Iii.IL1Iii.I1I(context, I1I.abc_tint_seek_thumb);
            }
            return null;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final ColorStateList m973IiL(Context context, int i) {
            int iILil = C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorControlHighlight);
            return new ColorStateList(new int[][]{C0112lIII.f2923ILil, C0112lIII.f484IL, C0112lIII.f2921I1I, C0112lIII.f486lLi1LL}, new int[]{C0112lIII.IL1Iii(context, ILil.ILil.IL1Iii.colorButtonNormal), ILil.p020IiL.p025iILLL1.IL1Iii.ILil(iILil, i), ILil.p020IiL.p025iILLL1.IL1Iii.ILil(iILil, i), i});
        }

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final void m974Ll1(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (llL1ii.IL1Iii(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = iILLL1.f2896ILil;
            }
            drawable.setColorFilter(iILLL1.Ilil(i, mode));
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final ColorStateList m975L11I(Context context) {
            return m973IiL(context, C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorAccent));
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final ColorStateList m976iILLL1(Context context) {
            return m973IiL(context, 0);
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final boolean m977lLi1LL(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: 丨il, reason: contains not printable characters */
        public final ColorStateList m978il(Context context) {
            return m973IiL(context, C0112lIII.ILil(context, ILil.ILil.IL1Iii.colorButtonNormal));
        }
    }

    public static synchronized iILLL1 ILil() {
        if (f2895I1I == null) {
            m968IiL();
        }
        return f2895I1I;
    }

    public static synchronized PorterDuffColorFilter Ilil(int i, PorterDuff.Mode mode) {
        return I11L.m878Ll1(i, mode);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static synchronized void m968IiL() {
        if (f2895I1I == null) {
            iILLL1 iilll1 = new iILLL1();
            f2895I1I = iilll1;
            iilll1.f2897IL1Iii = I11L.m877IiL();
            f2895I1I.f2897IL1Iii.I11li1(new IL1Iii());
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m969L11I(Drawable drawable, C0114LLlI1 c0114LLlI1, int[] iArr) {
        I11L.I11L(drawable, c0114LLlI1, iArr);
    }

    public synchronized Drawable I1I(Context context, int i) {
        return this.f2897IL1Iii.m887il(context, i);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public synchronized Drawable m970IL(Context context, int i, boolean z) {
        return this.f2897IL1Iii.ILL(context, i, z);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m971iILLL1(Context context) {
        this.f2897IL1Iii.iIi1(context);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized ColorStateList m972lLi1LL(Context context, int i) {
        return this.f2897IL1Iii.m884lIiI(context, i);
    }
}
