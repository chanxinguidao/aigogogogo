package ILil.ILil.p015lIlii;

import ILil.ILil.C0118il;
import ILil.ILil.IL;
import ILil.ILil.IiL;
import ILil.ILil.iILLL1;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.mysql.jdbc.MysqlErrorNumbers;

/* compiled from: TooltipPopup.java */
/* renamed from: ILil.ILil.lI丨lii.I丨Ii, reason: invalid class name */
/* loaded from: classes.dex */
public class IIi {

    /* renamed from: I1I, reason: collision with root package name */
    public final TextView f2868I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f2869IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final View f2870ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Rect f2871Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final WindowManager.LayoutParams f443IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int[] f444iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int[] f445lLi1LL;

    public IIi(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f443IL = layoutParams;
        this.f2871Ilil = new Rect();
        this.f445lLi1LL = new int[2];
        this.f444iILLL1 = new int[2];
        this.f2869IL1Iii = context;
        View viewInflate = LayoutInflater.from(context).inflate(IiL.abc_tooltip, (ViewGroup) null);
        this.f2870ILil = viewInflate;
        this.f2868I1I = (TextView) viewInflate.findViewById(iILLL1.message);
        layoutParams.setTitle(IIi.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = MysqlErrorNumbers.ER_NO;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C0118il.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public static View ILil(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    public void I1I() {
        if (m921IL()) {
            ((WindowManager) this.f2869IL1Iii.getSystemService("window")).removeView(this.f2870ILil);
        }
    }

    public final void IL1Iii(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) throws Resources.NotFoundException {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f2869IL1Iii.getResources().getDimensionPixelOffset(IL.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f2869IL1Iii.getResources().getDimensionPixelOffset(IL.tooltip_precise_anchor_extra_offset);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f2869IL1Iii.getResources().getDimensionPixelOffset(z ? IL.tooltip_y_offset_touch : IL.tooltip_y_offset_non_touch);
        View viewILil = ILil(view);
        if (viewILil == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewILil.getWindowVisibleDisplayFrame(this.f2871Ilil);
        Rect rect = this.f2871Ilil;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f2869IL1Iii.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f2871Ilil.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewILil.getLocationOnScreen(this.f444iILLL1);
        view.getLocationOnScreen(this.f445lLi1LL);
        int[] iArr = this.f445lLi1LL;
        int i4 = iArr[0];
        int[] iArr2 = this.f444iILLL1;
        iArr[0] = i4 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (viewILil.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f2870ILil.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f2870ILil.getMeasuredHeight();
        int[] iArr3 = this.f445lLi1LL;
        int i5 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i6 = iArr3[1] + height + dimensionPixelOffset3;
        if (z) {
            if (i5 >= 0) {
                layoutParams.y = i5;
                return;
            } else {
                layoutParams.y = i6;
                return;
            }
        }
        if (measuredHeight + i6 <= this.f2871Ilil.height()) {
            layoutParams.y = i6;
        } else {
            layoutParams.y = i5;
        }
    }

    public void Ilil(View view, int i, int i2, boolean z, CharSequence charSequence) throws Resources.NotFoundException {
        if (m921IL()) {
            I1I();
        }
        this.f2868I1I.setText(charSequence);
        IL1Iii(view, i, i2, z, this.f443IL);
        ((WindowManager) this.f2869IL1Iii.getSystemService("window")).addView(this.f2870ILil, this.f443IL);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m921IL() {
        return this.f2870ILil.getParent() != null;
    }
}
