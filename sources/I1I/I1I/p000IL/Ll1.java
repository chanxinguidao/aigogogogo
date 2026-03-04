package I1I.I1I.p000IL;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xjfz.R;

/* compiled from: MyToast.java */
/* renamed from: I1I.I1I.I丨L.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public class Ll1 {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static Ll1 f148IiL;

    /* renamed from: I1I, reason: collision with root package name */
    public Context f2442I1I;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Handler f151lLi1LL;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public TextView f2443IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public LinearLayout f2444ILil = null;

    /* renamed from: I丨L, reason: contains not printable characters */
    public WindowManager f149IL = null;

    /* renamed from: Ilil, reason: collision with root package name */
    public WindowManager.LayoutParams f2445Ilil = null;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Runnable f150iILLL1 = new IL1Iii();

    /* compiled from: MyToast.java */
    /* renamed from: I1I.I1I.I丨L.Ll丨1$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Ll1.this.f2444ILil.getParent() != null) {
                Ll1.this.f149IL.removeView(Ll1.this.f2444ILil);
            }
        }
    }

    public Ll1(Context context) {
        this.f2442I1I = null;
        this.f151lLi1LL = null;
        this.f2442I1I = context;
        this.f151lLi1LL = new Handler(Looper.getMainLooper());
        m241lLi1LL();
    }

    public static Point I1I(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Ll1 m238IL(Context context) {
        if (f148IiL == null) {
            f148IiL = new Ll1(context);
        }
        return f148IiL;
    }

    public void Ilil() {
        this.f151lLi1LL.post(this.f150iILLL1);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m239IiL(String str) {
        try {
            this.f151lLi1LL.removeCallbacks(this.f150iILLL1);
        } catch (Exception unused) {
        }
        try {
            WindowManager.LayoutParams layoutParams = this.f2445Ilil;
            layoutParams.gravity = 81;
            layoutParams.y = (int) (I1I(this.f2442I1I).y * 0.1f);
            this.f2443IL1Iii.setText(str);
            if (this.f2444ILil.getParent() == null) {
                this.f149IL.addView(this.f2444ILil, this.f2445Ilil);
            } else {
                this.f149IL.updateViewLayout(this.f2444ILil, this.f2445Ilil);
            }
            this.f2443IL1Iii.setVisibility(0);
            this.f151lLi1LL.postDelayed(this.f150iILLL1, 3000L);
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{42, 106}, I1I.IL1Iii.IL1Iii(new byte[]{86, 3, 90, 9, 7, 13}, I1I.IL1Iii.IL1Iii(new byte[]{11, 6, 90, 80, 7, 91}, "979a0b"))), e.toString());
        }
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m240iILLL1() {
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f2445Ilil = layoutParams;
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
    public final void m241lLi1LL() {
        this.f149IL = (WindowManager) this.f2442I1I.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{22, 11, 89, 7, 89, 18}, I1I.IL1Iii.IL1Iii(new byte[]{3, 7, 7, 6, 15, 81}, I1I.IL1Iii.IL1Iii(new byte[]{6, 83, 9, 0, 13, 0}, "d69e44"))));
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.f2442I1I).inflate(R.layout.mytoast, (ViewGroup) null);
        this.f2444ILil = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.tvText);
        this.f2443IL1Iii = textView;
        textView.setVisibility(8);
        m240iILLL1();
    }
}
