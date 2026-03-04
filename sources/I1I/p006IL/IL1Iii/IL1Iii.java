package I1I.p006IL.IL1Iii;

import I1I.p006IL.IL1Iii.p007IiL.IL1Iii;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.maning.mndialoglibrary.view.MNHudProgressWheel;

/* compiled from: MProgressDialog.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public static RelativeLayout f2681I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static I1I.p006IL.IL1Iii.p009iILLL1.IL1Iii f2682IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static I1I.p006IL.IL1Iii.p007IiL.IL1Iii f2683ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public static MNHudProgressWheel f2684Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static RelativeLayout f246IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static TextView f247lLi1LL;

    /* compiled from: MProgressDialog.java */
    /* renamed from: I1I.I丨L.IL1Iii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class DialogInterfaceOnCancelListenerC0024IL1Iii implements DialogInterface.OnCancelListener {
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (IL1Iii.f2683ILil != null && IL1Iii.f2683ILil.LlLI1 != null) {
                IL1Iii.f2683ILil.LlLI1.onDismiss();
                IL1Iii.f2683ILil.LlLI1 = null;
            }
            IL1Iii.m606iILLL1();
        }
    }

    /* compiled from: MProgressDialog.java */
    public static class ILil implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IL1Iii.f2683ILil == null || !IL1Iii.f2683ILil.f2687ILil) {
                return;
            }
            IL1Iii.Ilil();
        }
    }

    public static void I1I() {
        if (f2683ILil == null) {
            f2683ILil = new IL1Iii.ILil().IL1Iii();
        }
    }

    public static void Ilil() {
        I1I.p006IL.IL1Iii.p008L11I.IL1Iii iL1Iii;
        try {
            try {
                I1I.p006IL.IL1Iii.p009iILLL1.IL1Iii iL1Iii2 = f2682IL1Iii;
                if (iL1Iii2 != null && iL1Iii2.isShowing()) {
                    I1I.p006IL.IL1Iii.p007IiL.IL1Iii iL1Iii3 = f2683ILil;
                    if (iL1Iii3 != null && (iL1Iii = iL1Iii3.LlLI1) != null) {
                        iL1Iii.onDismiss();
                        f2683ILil.LlLI1 = null;
                    }
                    f2682IL1Iii.dismiss();
                }
            } catch (Exception e) {
                Log.e(">>>MProgressDialog>>>", "MProgressDialog-dismissProgress异常:" + e.toString());
            }
        } finally {
            m606iILLL1();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m603IL(Context context) {
        I1I.p006IL.IL1Iii.p007IiL.IL1Iii iL1Iii = f2683ILil;
        if (iL1Iii != null && iL1Iii.f256llL1ii != 0 && f2682IL1Iii.getWindow() != null) {
            f2682IL1Iii.getWindow().setWindowAnimations(f2683ILil.f256llL1ii);
        }
        f2682IL1Iii.setCanceledOnTouchOutside(f2683ILil.f2687ILil);
        f2682IL1Iii.setCancelable(f2683ILil.f2685I1I);
        f2681I1I.setBackgroundColor(f2683ILil.f249IL);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(f2683ILil.f2688Ilil);
        gradientDrawable.setStroke(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.f250IiL), f2683ILil.f257lLi1LL);
        gradientDrawable.setCornerRadius(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.f253iILLL1));
        if (Build.VERSION.SDK_INT >= 16) {
            f246IL.setBackground(gradientDrawable);
        } else {
            f246IL.setBackgroundDrawable(gradientDrawable);
        }
        f246IL.setPadding(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.f255lIlii), I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.iIi1), I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.iIlLiL), I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.I11li1));
        I1I.p006IL.IL1Iii.p007IiL.IL1Iii iL1Iii2 = f2683ILil;
        int i = iL1Iii2.f259lL;
        if (i > 0 && iL1Iii2.I11L > 0) {
            f246IL.setMinimumWidth(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, i));
            f246IL.setMinimumHeight(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.I11L));
        }
        f2684Ilil.setBarColor(f2683ILil.f252L11I);
        f2684Ilil.setBarWidth(I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.f258il));
        f2684Ilil.setRimColor(f2683ILil.f251Ll1);
        f2684Ilil.setRimWidth(f2683ILil.f254lIiI);
        ViewGroup.LayoutParams layoutParams = f2684Ilil.getLayoutParams();
        layoutParams.width = I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.ILL);
        layoutParams.height = I1I.p006IL.IL1Iii.p010il.IL1Iii.IL1Iii(context, f2683ILil.ILL);
        f2684Ilil.setLayoutParams(layoutParams);
        f247lLi1LL.setTextColor(f2683ILil.f248ILl);
        f247lLi1LL.setTextSize(f2683ILil.Lil);
        f2681I1I.setOnClickListener(new ILil());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m604IiL(Context context, CharSequence charSequence) {
        m605L11I(context, charSequence, null);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m605L11I(Context context, CharSequence charSequence, I1I.p006IL.IL1Iii.p007IiL.IL1Iii iL1Iii) {
        Ilil();
        if (iL1Iii == null) {
            try {
                iL1Iii = new IL1Iii.ILil().IL1Iii();
            } catch (Exception e) {
                Log.e(">>>MProgressDialog>>>", "MProgressDialog-showProgress异常:" + e.toString());
                return;
            }
        }
        f2683ILil = iL1Iii;
        m607lLi1LL(context);
        if (f2682IL1Iii == null || f247lLi1LL == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            f247lLi1LL.setVisibility(8);
        } else {
            f247lLi1LL.setVisibility(0);
            f247lLi1LL.setText(charSequence);
        }
        f2682IL1Iii.show();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m606iILLL1() {
        f2683ILil = null;
        f2682IL1Iii = null;
        f2681I1I = null;
        f246IL = null;
        f2684Ilil = null;
        f247lLi1LL = null;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m607lLi1LL(Context context) {
        I1I();
        try {
            View viewInflate = LayoutInflater.from(context).inflate(I1I.mn_progress_dialog_layout, (ViewGroup) null);
            I1I.p006IL.IL1Iii.p009iILLL1.IL1Iii iL1Iii = new I1I.p006IL.IL1Iii.p009iILLL1.IL1Iii(context, IL.MNCustomDialog);
            f2682IL1Iii = iL1Iii;
            iL1Iii.setContentView(viewInflate);
            f2682IL1Iii.ILil(f2683ILil.f2686IL1Iii);
            f2682IL1Iii.setOnCancelListener(new DialogInterfaceOnCancelListenerC0024IL1Iii());
            f2681I1I = (RelativeLayout) viewInflate.findViewById(I1I.p006IL.IL1Iii.ILil.dialog_window_background);
            f246IL = (RelativeLayout) viewInflate.findViewById(I1I.p006IL.IL1Iii.ILil.dialog_view_bg);
            f2684Ilil = (MNHudProgressWheel) viewInflate.findViewById(I1I.p006IL.IL1Iii.ILil.progress_wheel);
            f247lLi1LL = (TextView) viewInflate.findViewById(I1I.p006IL.IL1Iii.ILil.tv_show);
            f2684Ilil.m2716iILLL1();
            m603IL(context);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(">>>MProgressDialog>>>", "MProgressDialog-initDialog异常:" + e.toString());
        }
    }
}
