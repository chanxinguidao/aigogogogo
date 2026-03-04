package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.main.app.UIState;
import com.xjfz.R;

/* compiled from: FloatControlView.java */
/* loaded from: classes.dex */
public class iIlLiL extends LinearLayout implements View.OnClickListener {
    public View.OnTouchListener I11L;
    public boolean I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public WindowManager.LayoutParams f2334I1I;
    public TextView ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public WindowManager f2335ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public LinearLayout f93ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public LinearLayout f2336Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public LinearLayout f94IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ImageView f95IiL;
    public LinearLayout Lil;
    public LinearLayout LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public LinearLayout f96Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ImageView f97L11I;
    public boolean iIi1;
    public boolean iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public LinearLayout f98iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public LinearLayout f99lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public View.OnClickListener f100lIlii;
    public Runnable llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public LinearLayout f101llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ImageView f102lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public TextView f103il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public CountDownTimer f104lL;

    /* compiled from: FloatControlView.java */
    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iIlLiL.this.m166IiL();
        }
    }

    /* compiled from: FloatControlView.java */
    public class IL1Iii extends CountDownTimer {
        public IL1Iii(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (j > 3000 || j <= 2000) {
                return;
            }
            iIlLiL.this.f98iILLL1.setVisibility(8);
            if (iIlLiL.this.iIi1) {
                iIlLiL.this.m167Ll1();
            }
        }
    }

    /* compiled from: FloatControlView.java */
    public class ILil implements View.OnTouchListener {

        /* renamed from: I1I, reason: collision with root package name */
        public float f2339I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public float f2340ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public float f2341Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public float f105IL;

        public ILil() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f2340ILil = rawX;
                this.f2339I1I = rawY;
                this.f105IL = rawX;
                this.f2341Ilil = rawY;
                UIState.getInstance().setFloatWndPos(iIlLiL.this.f2334I1I.x, iIlLiL.this.f2334I1I.y);
                iIlLiL.this.m165ILl();
                return false;
            }
            if (action == 1) {
                float fLLL = (int) (lIlii.LLL(iIlLiL.this.getContext()) * 9.0f);
                if (Math.abs(rawX - this.f2340ILil) <= fLLL && Math.abs(rawY - this.f2339I1I) <= fLLL) {
                    iIlLiL.this.f104lL.cancel();
                    iIlLiL.this.ILL(rawX, rawY);
                }
                iIlLiL.this.f104lL.start();
                return false;
            }
            if (action != 2) {
                return false;
            }
            iIlLiL.this.f104lL.cancel();
            WindowManager.LayoutParams layoutParams = iIlLiL.this.f2334I1I;
            layoutParams.x = (int) ((layoutParams.x + rawX) - this.f105IL);
            int i = (int) ((iIlLiL.this.f2334I1I.y + rawY) - this.f2341Ilil);
            layoutParams.y = i;
            iIlLiL.this.Lil(layoutParams.x, i);
            this.f105IL = rawX;
            this.f2341Ilil = rawY;
            return false;
        }
    }

    public iIlLiL(Context context) {
        super(context);
        this.iIi1 = false;
        this.iIlLiL = false;
        this.I11li1 = false;
        this.f104lL = new IL1Iii(6000L, 1000L);
        this.I11L = new ILil();
        this.llliI = new I1I();
        m168L11I();
    }

    public final void ILL(float f, float f2) {
        if (this.f98iILLL1.getVisibility() == 0) {
            this.f98iILLL1.setVisibility(8);
            return;
        }
        this.f2336Ilil.getLocationOnScreen(new int[2]);
        if (r4[0] >= (lIlii.m343l(getContext()).x - f) / 2.0f) {
            this.f94IL.removeView(this.f98iILLL1);
            this.f94IL.addView(this.f98iILLL1, 0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2336Ilil.getLayoutParams();
            layoutParams.rightMargin = 1;
            layoutParams.leftMargin = 0;
            this.f2336Ilil.setLayoutParams(layoutParams);
        } else {
            this.f94IL.removeView(this.f98iILLL1);
            this.f94IL.addView(this.f98iILLL1, 1);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2336Ilil.getLayoutParams();
            layoutParams2.rightMargin = 0;
            layoutParams2.leftMargin = 1;
        }
        m169lIiI();
        this.f98iILLL1.setVisibility(0);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m165ILl() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2336Ilil.getLayoutParams();
        if (layoutParams.rightMargin < 0 || layoutParams.leftMargin < 0) {
            layoutParams.rightMargin = 0;
            layoutParams.leftMargin = 0;
            this.f2336Ilil.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final void m166IiL() {
        synchronized (this) {
            this.I11li1 = false;
        }
        if (this.f98iILLL1.getVisibility() != 8) {
            m167Ll1();
            return;
        }
        int width = getWidth();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        Point pointM291IIi = lIlii.m291IIi(getContext());
        if (width > 0) {
            int i3 = width / 2;
            if (i + i3 >= lIlii.m343l(getContext()).x / 2) {
                if (LlLI1(pointM291IIi.x - i3)) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2336Ilil.getLayoutParams();
                    layoutParams.rightMargin = (-getWidth()) / 2;
                    layoutParams.leftMargin = 0;
                    this.f2336Ilil.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
            if (LlLI1(0)) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2336Ilil.getLayoutParams();
                layoutParams2.rightMargin = 0;
                layoutParams2.leftMargin = (-getWidth()) / 2;
                this.f2336Ilil.setLayoutParams(layoutParams2);
            }
        }
    }

    public void Lil(int i, int i2) {
        if (getParent() != null) {
            WindowManager.LayoutParams layoutParams = this.f2334I1I;
            layoutParams.x = i;
            layoutParams.y = i2;
            this.f2335ILil.updateViewLayout(this, layoutParams);
        }
    }

    public boolean LlLI1(int i) {
        if (getParent() == null) {
            return false;
        }
        WindowManager.LayoutParams layoutParams = this.f2334I1I;
        layoutParams.x = i;
        this.f2335ILil.updateViewLayout(this, layoutParams);
        UIState uIState = UIState.getInstance();
        WindowManager.LayoutParams layoutParams2 = this.f2334I1I;
        uIState.setFloatWndPos(layoutParams2.x, layoutParams2.y);
        return true;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized void m167Ll1() {
        if (!this.I11li1) {
            this.I11li1 = true;
            postDelayed(this.llliI, 1000L);
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m168L11I() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_control, this);
        this.f94IL = (LinearLayout) findViewById(R.id.container);
        this.f102lLi1LL = (ImageView) findViewById(R.id.img_control);
        if (getContext().getResources().getInteger(R.integer.control_img_fill) != 0) {
            this.f102lLi1LL.setScaleX(0.9f);
            this.f102lLi1LL.setScaleY(0.9f);
        }
        m170il();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llcontrol);
        this.f2336Ilil = linearLayout;
        linearLayout.setOnClickListener(null);
        this.f2336Ilil.setOnTouchListener(this.I11L);
        this.Lil = (LinearLayout) findViewById(R.id.img_control_mask);
        this.f98iILLL1 = (LinearLayout) findViewById(R.id.toolbar);
        this.f95IiL = (ImageView) findViewById(R.id.img_run);
        this.f97L11I = (ImageView) findViewById(R.id.img_pause);
        this.f96Ll1 = (LinearLayout) findViewById(R.id.llrun);
        this.f99lIiI = (LinearLayout) findViewById(R.id.llpause);
        this.f93ILl = (LinearLayout) findViewById(R.id.llsettings);
        this.LlLI1 = (LinearLayout) findViewById(R.id.llexit);
        this.f101llL1ii = (LinearLayout) findViewById(R.id.lluserevent);
        if (getResources().getInteger(R.integer.is_add_settings) != 1) {
            this.f93ILl.setVisibility(8);
        }
        if (getResources().getInteger(R.integer.is_add_pause) != 1) {
            this.f99lIiI.setVisibility(8);
        }
        if (getResources().getInteger(R.integer.is_add_exit) != 1) {
            this.LlLI1.setVisibility(8);
        }
        if (getResources().getInteger(R.integer.is_add_userevent) != 1) {
            this.f101llL1ii.setVisibility(8);
        }
        this.f96Ll1.setOnClickListener(this);
        this.f99lIiI.setOnClickListener(this);
        this.f93ILl.setOnClickListener(this);
        this.LlLI1.setOnClickListener(this);
        this.f101llL1ii.setOnClickListener(this);
        this.f103il = (TextView) findViewById(R.id.tvrun_or_stop);
        this.ILL = (TextView) findViewById(R.id.tv_pause);
    }

    public boolean getPauseState() {
        return this.iIlLiL;
    }

    public boolean getRunState() {
        return this.iIi1;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final synchronized void m169lIiI() {
        if (this.I11li1) {
            this.I11li1 = false;
            try {
                removeCallbacks(this.llliI);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f100lIlii;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m165ILl();
        m167Ll1();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f100lIlii = onClickListener;
    }

    public void setPauseState(boolean z) {
        this.iIlLiL = z;
        if (z) {
            this.f97L11I.setImageResource(R.mipmap.img_continue);
            this.ILL.setText(I1I.IL1Iii.IL1Iii(new byte[]{-48, -120, -59, -124, -115, -98}, I1I.IL1Iii.IL1Iii(new byte[]{14, 2, 80, 80, 1, 81}, I1I.IL1Iii.IL1Iii(new byte[]{1, 5, 10, 0, 6, 3}, "84831a"))));
        } else {
            this.f97L11I.setImageResource(R.mipmap.img_pause);
            this.ILL.setText(I1I.IL1Iii.IL1Iii(new byte[]{-46, -87, -32, -44, -28, -83}, I1I.IL1Iii.IL1Iii(new byte[]{7, 3, 82, 3, 92, 84}, I1I.IL1Iii.IL1Iii(new byte[]{1, 3, 86, 1, 93, 0}, "23f3de"))));
        }
    }

    public void setRunState(boolean z) {
        this.iIi1 = z;
        if (z) {
            this.f102lLi1LL.setAlpha(0.6f);
            this.Lil.setAlpha(1.0f);
            this.f95IiL.setImageResource(R.mipmap.img_close);
            this.f103il.setText(I1I.IL1Iii.IL1Iii(new byte[]{-47, -78, -83, -124, -101, -107}, I1I.IL1Iii.IL1Iii(new byte[]{85, 5, 85, 3, 14, 3}, I1I.IL1Iii.IL1Iii(new byte[]{5, 85, 84, 87, 1, 3}, "dc0697"))));
            m167Ll1();
            this.Lil.setBackgroundResource(R.drawable.floatview_imglightview);
            return;
        }
        this.f102lLi1LL.setAlpha(1.0f);
        this.Lil.setAlpha(1.0f);
        this.Lil.setBackgroundResource(R.drawable.floatview_imgview);
        this.f95IiL.setImageResource(R.mipmap.img_start);
        this.f103il.setText(I1I.IL1Iii.IL1Iii(new byte[]{-41, -89, -101, -46, -68, -98}, I1I.IL1Iii.IL1Iii(new byte[]{81, 2, 81, 6, 84, 3}, I1I.IL1Iii.IL1Iii(new byte[]{83, 3, 1, 83, 86, 13}, "06db48"))));
        setPauseState(false);
        m169lIiI();
        m165ILl();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final void m170il() {
        this.f2335ILil = (WindowManager) getContext().getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{22, 95, 91, 80, 12, 68}, I1I.IL1Iii.IL1Iii(new byte[]{89, 6, 0, 13, 81, 5}, I1I.IL1Iii.IL1Iii(new byte[]{11, 83, 83, 13, 2, 87}, "3cf40a"))));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f2334I1I = layoutParams;
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.format = 1;
        layoutParams.flags = 262184;
        layoutParams.gravity = 51;
        layoutParams.x = lIlii.m343l(getContext()).x - this.f94IL.getLayoutParams().width;
        this.f2334I1I.y = lIlii.m343l(getContext()).y / 2;
        this.f2334I1I.width = this.f94IL.getLayoutParams().width;
        this.f2334I1I.height = this.f94IL.getLayoutParams().height;
    }

    @Override // android.view.View
    public WindowManager.LayoutParams getLayoutParams() {
        return this.f2334I1I;
    }
}
