package I1I.I1I.p000IL;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.flexbox.BuildConfig;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: MyTimerToast.java */
/* loaded from: classes.dex */
public class ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public Context f2431I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public TimerTask f2433ILil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Timer f2432IL1Iii = new Timer();

    /* renamed from: I丨L, reason: contains not printable characters */
    public String f144IL = BuildConfig.FLAVOR;

    /* compiled from: MyTimerToast.java */
    public class IL1Iii extends TimerTask {
        public IL1Iii() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ILL.this.I1I();
        }
    }

    public ILL(Context context) {
        this.f2431I1I = context;
    }

    public final synchronized void I1I() {
        if (!TextUtils.isEmpty(this.f144IL)) {
            lIlii.lILi1lLl(this.f2431I1I, this.f144IL);
        }
    }

    public synchronized void ILil(String str) {
        this.f144IL = str;
    }

    public synchronized void Ilil() {
        TimerTask timerTask = this.f2433ILil;
        if (timerTask != null) {
            timerTask.cancel();
            this.f2433ILil = null;
            this.f144IL = BuildConfig.FLAVOR;
            Ll1.m238IL(this.f2431I1I).Ilil();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m230IL(String str) {
        ILil(str);
        Ilil();
        IL1Iii iL1Iii = new IL1Iii();
        this.f2433ILil = iL1Iii;
        this.f2432IL1Iii.scheduleAtFixedRate(iL1Iii, 10L, 1000L);
    }
}
