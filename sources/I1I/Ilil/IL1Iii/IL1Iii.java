package I1I.Ilil.IL1Iii;

import I1I.I1I.ILil.l1IIi1;
import I1I.I1I.p000IL.C0097il;
import I1I.I1I.p000IL.lIlii;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.WindowManager;
import android.widget.TextView;
import com.main.app.UIState;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Semaphore;

/* compiled from: HudMgr.java */
/* loaded from: classes.dex */
public class IL1Iii {

    /* renamed from: Ilil, reason: collision with root package name */
    public static IL1Iii f2549Ilil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Context f2551IL1Iii = null;

    /* renamed from: ILil, reason: collision with root package name */
    public Handler f2552ILil = null;

    /* renamed from: I1I, reason: collision with root package name */
    public Map<Integer, TextView> f2550I1I = new HashMap();

    /* renamed from: I丨L, reason: contains not printable characters */
    public WindowManager f180IL = null;

    /* compiled from: HudMgr.java */
    public class I1I implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2554ILil;

        public I1I(int i) {
            this.f2554ILil = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            UIState.getInstance().hideHud(this.f2554ILil);
            if (IL1Iii.this.f2550I1I.containsKey(Integer.valueOf(this.f2554ILil))) {
                TextView textView = (TextView) IL1Iii.this.f2550I1I.get(Integer.valueOf(this.f2554ILil));
                IL1Iii.this.f2550I1I.remove(Integer.valueOf(this.f2554ILil));
                try {
                    if (textView.getParent() != null) {
                        IL1Iii.this.f180IL.removeView(textView);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: HudMgr.java */
    /* renamed from: I1I.Ilil.IL1Iii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class CallableC0016IL1Iii implements Callable<Integer> {
        public CallableC0016IL1Iii() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            int baseId = UIState.getInstance().getBaseId();
            try {
                TextView textView = new TextView(IL1Iii.this.f2551IL1Iii);
                textView.setGravity(17);
                IL1Iii.this.m418Ll1(textView);
                IL1Iii.this.f2550I1I.put(Integer.valueOf(baseId), textView);
                UIState.getInstance().createHud(baseId);
            } catch (Exception unused) {
            }
            return Integer.valueOf(baseId);
        }
    }

    /* compiled from: HudMgr.java */
    public class ILil implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f2556I1I;
        public final /* synthetic */ int ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2557ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public final /* synthetic */ int f181ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ String f2558Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f182IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ int f183IiL;
        public final /* synthetic */ int Lil;
        public final /* synthetic */ int LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public final /* synthetic */ int f184Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ int f185L11I;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ int f186iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public final /* synthetic */ int f187lIiI;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ String f189lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ int f190il;

        public ILil(int i, String str, int i2, String str2, String str3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            this.f2557ILil = i;
            this.f2556I1I = str;
            this.f182IL = i2;
            this.f2558Ilil = str2;
            this.f189lLi1LL = str3;
            this.f186iILLL1 = i3;
            this.f183IiL = i4;
            this.f185L11I = i5;
            this.f190il = i6;
            this.ILL = i7;
            this.f184Ll1 = i8;
            this.f187lIiI = i9;
            this.f181ILl = i10;
            this.Lil = i11;
            this.LlLI1 = i12;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (IL1Iii.this.f2550I1I.containsKey(Integer.valueOf(this.f2557ILil))) {
                UIState.getInstance().showHUD(this.f2557ILil, this.f2556I1I, this.f182IL, this.f2558Ilil, this.f189lLi1LL, this.f186iILLL1, this.f183IiL, this.f185L11I, this.f190il, this.ILL, this.f184Ll1, this.f187lIiI, this.f181ILl, this.Lil, this.LlLI1);
                try {
                    TextView textView = (TextView) IL1Iii.this.f2550I1I.get(Integer.valueOf(this.f2557ILil));
                    textView.setTextSize(2, this.f182IL);
                    int i = this.LlLI1;
                    if (i == 0) {
                        textView.setGravity(51);
                    } else if (i == 1) {
                        textView.setGravity(17);
                    } else if (i == 2) {
                        textView.setGravity(49);
                    } else if (i == 3) {
                        textView.setGravity(19);
                    } else if (i == 4) {
                        textView.setGravity(83);
                    } else if (i == 5) {
                        textView.setGravity(53);
                    } else if (i == 6) {
                        textView.setGravity(21);
                    } else if (i == 7) {
                        textView.setGravity(85);
                    } else if (i == 8) {
                        textView.setGravity(81);
                    }
                    l1IIi1.I1I().m180ILl(textView, this.f2558Ilil);
                    l1IIi1.I1I().m186lIiI(textView, this.f189lLi1LL);
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) textView.getTag();
                    int i2 = this.f183IiL;
                    int i3 = this.f185L11I;
                    int i4 = this.f190il;
                    if (i4 <= 0 && this.ILL <= 0) {
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                    } else if (i4 <= 0 || this.ILL > 0) {
                        int i5 = this.ILL;
                        if (i5 > 0 && i4 <= 0) {
                            layoutParams.height = i5;
                            layoutParams.width = -2;
                        } else if (i4 > 0 && i5 > 0) {
                            layoutParams.width = i4;
                            layoutParams.height = i5;
                        }
                    } else {
                        layoutParams.width = i4;
                        layoutParams.height = -2;
                    }
                    int i6 = this.f186iILLL1;
                    if (i6 == 0) {
                        layoutParams.x = i2;
                        layoutParams.y = i3;
                        layoutParams.gravity = 51;
                    } else if (i6 == 1) {
                        layoutParams.x = i2;
                        layoutParams.y = i3;
                        layoutParams.gravity = 17;
                    } else if (i6 == 2) {
                        layoutParams.x = i2;
                        layoutParams.y = i3;
                        layoutParams.gravity = 49;
                    } else if (i6 == 3) {
                        layoutParams.x = i2;
                        layoutParams.y = i3;
                        layoutParams.gravity = 19;
                    } else {
                        layoutParams.x = 0;
                        layoutParams.y = (int) (lIlii.m291IIi(lIlii.LL1IL()).y * 0.1f);
                        layoutParams.gravity = 81;
                    }
                    textView.setText(this.f2556I1I);
                    lIlii.m284ILl(IL1Iii.this.f2551IL1Iii, this.f184Ll1);
                    lIlii.m284ILl(IL1Iii.this.f2551IL1Iii, this.f187lIiI);
                    lIlii.m284ILl(IL1Iii.this.f2551IL1Iii, this.f181ILl);
                    lIlii.m284ILl(IL1Iii.this.f2551IL1Iii, this.Lil);
                    textView.setPadding(this.f184Ll1, this.f187lIiI, this.f181ILl, this.Lil);
                    textView.setVisibility(0);
                    if (textView.getParent() != null) {
                        IL1Iii.this.f180IL.updateViewLayout(textView, layoutParams);
                    } else {
                        IL1Iii.this.f180IL.addView(textView, layoutParams);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public IL1Iii() {
        new Semaphore(0);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static IL1Iii m417IiL() {
        if (f2549Ilil == null) {
            f2549Ilil = new IL1Iii();
        }
        return f2549Ilil;
    }

    public void ILL(Map<Integer, UIState.I1I> map) {
        IL1Iii iL1Iii = this;
        for (Map.Entry<Integer, UIState.I1I> entry : map.entrySet()) {
            try {
                Integer key = entry.getKey();
                UIState.I1I value = entry.getValue();
                TextView textView = new TextView(iL1Iii.f2551IL1Iii);
                textView.setGravity(17);
                iL1Iii.m418Ll1(textView);
                iL1Iii.f2550I1I.put(key, textView);
                if (value.state == 1) {
                    m421lIiI(key.intValue(), value.text, value.size, value.color, value.bg, value.pos, value.x, value.y, value.width, value.height, value.paddleft, value.paddingtop, value.paddingright, value.paddingbottom, value.align);
                }
            } catch (Exception e) {
                Log.i(I1I.IL1Iii.IL1Iii(new byte[]{118, 58}, I1I.IL1Iii.IL1Iii(new byte[]{94, 82, 86, 2, 81, 0}, I1I.IL1Iii.IL1Iii(new byte[]{81, 0, 4, 87, 2, 5}, "70a4ad"))), I1I.IL1Iii.IL1Iii(new byte[]{82, 20, 17, 11, 15, 12, 9}, I1I.IL1Iii.IL1Iii(new byte[]{1, 85, 83, 83, 11, 4}, I1I.IL1Iii.IL1Iii(new byte[]{1, 86, 0, 84, 1, 83}, "7e018f"))) + e.toString());
                e.printStackTrace();
            }
            iL1Iii = this;
        }
    }

    public synchronized void Ilil() {
        this.f2550I1I.clear();
        UIState.getInstance().clearHud();
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final void m418Ll1(TextView textView) {
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2002;
            }
            layoutParams.flags = 408;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.x = 0;
            layoutParams.y = 0;
            textView.setTag(layoutParams);
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{47, 110}, I1I.IL1Iii.IL1Iii(new byte[]{82, 84, 11, 6, 90, 85}, I1I.IL1Iii.IL1Iii(new byte[]{0, 86, 5, 1, 10, 95}, "346339"))), I1I.IL1Iii.IL1Iii(new byte[]{3, 81, 86, 21, 82, 74, 16, 15}, I1I.IL1Iii.IL1Iii(new byte[]{82, 1, 84, 87, 86, 1}, I1I.IL1Iii.IL1Iii(new byte[]{86, 80, 84, 80, 82, 93}, "fd223d"))) + e.toString());
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized int m419L11I(int i) {
        this.f2552ILil.post(new I1I(i));
        return 0;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m420iILLL1() {
        Iterator<Map.Entry<Integer, TextView>> it = this.f2550I1I.entrySet().iterator();
        while (it.hasNext()) {
            TextView value = it.next().getValue();
            try {
                if (value.getParent() != null) {
                    this.f180IL.removeView(value);
                }
            } catch (Exception unused) {
            }
            it.remove();
        }
        UIState.getInstance().clearHud();
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public synchronized int m421lIiI(int i, String str, int i2, String str2, String str3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.f2552ILil.post(new ILil(i, str, i2, str2, str3, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12));
        return 0;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized int m422lLi1LL() {
        return ((Integer) new C0097il().ILil(new CallableC0016IL1Iii())).intValue();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m423il(Context context) {
        this.f2551IL1Iii = context;
        this.f2552ILil = new Handler(Looper.getMainLooper());
        this.f180IL = (WindowManager) this.f2551IL1Iii.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{67, 12, 13, 83, 86, 22}, I1I.IL1Iii.IL1Iii(new byte[]{85, 6, 0, 81, 93, 5}, I1I.IL1Iii.IL1Iii(new byte[]{3, 82, 5, 4, 92, 2}, "b1fb8f"))));
    }
}
