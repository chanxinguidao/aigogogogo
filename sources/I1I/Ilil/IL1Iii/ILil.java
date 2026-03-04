package I1I.Ilil.IL1Iii;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xjfz.R;

/* compiled from: ToastUtil.java */
/* loaded from: classes.dex */
public class ILil {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static ILil f191IiL;

    /* renamed from: I1I, reason: collision with root package name */
    public Context f2559I1I;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Handler f194lLi1LL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public TextView f2560IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public RelativeLayout f2561ILil = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public WindowManager f192IL = null;

    /* renamed from: Ilil, reason: collision with root package name */
    public WindowManager.LayoutParams f2562Ilil = null;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Runnable f193iILLL1 = new IL1Iii();

    /* compiled from: ToastUtil.java */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ILil.this.f2561ILil.getParent() != null) {
                ILil.this.f192IL.removeView(ILil.this.f2561ILil);
            }
        }
    }

    public ILil(Context context) {
        this.f2559I1I = null;
        this.f194lLi1LL = null;
        this.f2559I1I = context;
        this.f194lLi1LL = new Handler(Looper.getMainLooper());
        m428lLi1LL();
    }

    public static Point I1I(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static ILil m424IL(Context context) {
        if (f191IiL == null) {
            f191IiL = new ILil(context);
        }
        return f191IiL;
    }

    public void Ilil() {
        this.f194lLi1LL.post(this.f193iILLL1);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m425IiL(String str, int i, int i2, int i3) {
        m426L11I(str, i, i2, i3);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m426L11I(String str, int i, int i2, int i3) {
        try {
            this.f194lLi1LL.removeCallbacks(this.f193iILLL1);
        } catch (Exception unused) {
        }
        if (i3 > 0) {
            this.f2560IL1Iii.setTextSize(2, i3);
        } else {
            this.f2560IL1Iii.setTextSize(2, 12.0f);
        }
        if (i > 0 || i2 > 0) {
            WindowManager.LayoutParams layoutParams = this.f2562Ilil;
            layoutParams.gravity = 51;
            layoutParams.x = i;
            layoutParams.y = i2;
        } else {
            WindowManager.LayoutParams layoutParams2 = this.f2562Ilil;
            layoutParams2.gravity = 81;
            layoutParams2.y = (int) (I1I(this.f2559I1I).y * 0.1f);
        }
        this.f2560IL1Iii.setText(str);
        if (this.f2561ILil.getParent() == null) {
            this.f192IL.addView(this.f2561ILil, this.f2562Ilil);
        } else {
            this.f192IL.updateViewLayout(this.f2561ILil, this.f2562Ilil);
        }
        this.f2560IL1Iii.setVisibility(0);
        this.f194lLi1LL.postDelayed(this.f193iILLL1, 3000L);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m427iILLL1() {
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f2562Ilil = layoutParams;
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2002;
            }
            layoutParams.flags = 408;
            layoutParams.format = -3;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.x = 0;
            layoutParams.y = 0;
        } catch (Exception unused) {
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m428lLi1LL() {
        this.f192IL = (WindowManager) this.f2559I1I.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{68, 94, 12, 86, 89, 18}, I1I.IL1Iii.IL1Iii(new byte[]{4, 0, 1, 81, 83, 92}, I1I.IL1Iii.IL1Iii(new byte[]{5, 86, 6, 84, 3, 15}, "2ae7f6"))));
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this.f2559I1I).inflate(R.layout.toast, (ViewGroup) null);
        this.f2561ILil = relativeLayout;
        TextView textView = (TextView) relativeLayout.findViewById(R.id.tvText);
        this.f2560IL1Iii = textView;
        textView.setVisibility(8);
        m427iILLL1();
    }
}
