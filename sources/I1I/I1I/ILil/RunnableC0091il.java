package I1I.I1I.ILil;

import I1I.I1I.p000IL.lIlii;
import android.app.INXCoreNative;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.main.engine.BinderContainer;
import com.main.engine.RotateMgr;
import com.main.engine.ScriptMain;
import com.main.engine.SharedMem;
import com.main.engine.TsEventNative;
import com.main.engine.UiAutoMain;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CoreService.java */
/* renamed from: I1I.I1I.ILil.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class RunnableC0091il extends lIlii implements Runnable {
    public RotateMgr ILL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ILL f132IiL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public SharedMem f133Ll1;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f135iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f139lLi1LL;

    /* renamed from: I丨L, reason: contains not printable characters */
    public String f131IL = RunnableC0091il.class.getName();

    /* renamed from: Ilil, reason: collision with root package name */
    public Handler f2409Ilil = null;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Process f134L11I = null;

    /* renamed from: 丨il, reason: contains not printable characters */
    public Process f140il = null;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f136lIiI = false;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public Process f130ILl = null;
    public Thread Lil = null;
    public boolean LlLI1 = false;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public Object f138llL1ii = new Object();

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public final Object f137lIlii = new Object();
    public boolean iIi1 = false;

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$I1I */
    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC0091il.this.I11li1();
            RunnableC0091il runnableC0091il = RunnableC0091il.this;
            if (runnableC0091il.m219l(runnableC0091il, I1I.IL1Iii.IL1Iii(new byte[]{94, 87, 85, 91, 14}, I1I.IL1Iii.IL1Iii(new byte[]{82, 83, 14, 86, 89, 87}, I1I.IL1Iii.IL1Iii(new byte[]{1, 86, 84, 81, 15, 2}, "e7c07d"))))) {
                return;
            }
            RunnableC0091il.this.f2409Ilil.postDelayed(this, 300L);
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC0091il.this.m218lL();
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$ILil */
    public class ILil implements RotateMgr.IL1Iii {
        public ILil(RunnableC0091il runnableC0091il) {
        }

        @Override // com.main.engine.RotateMgr.IL1Iii
        public void IL1Iii(int i) {
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$I丨L, reason: invalid class name */
    public class IL implements IBinder.DeathRecipient {
        public IL() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            RunnableC0091il.this.llliI();
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public IiL(RunnableC0091il runnableC0091il) {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2414ILil;

        public iILLL1(String str) {
            this.f2414ILil = str;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            RunnableC0091il.this.m216LlLLL(this.f2414ILil);
        }
    }

    /* compiled from: CoreService.java */
    /* renamed from: I1I.I1I.ILil.丨il$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {
        public lLi1LL() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (RunnableC0091il.this.LlLI1) {
                RunnableC0091il.this.LL1IL();
                try {
                    Thread.sleep(1000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    public RunnableC0091il(int i) {
        this.f135iILLL1 = i;
        TsEventNative.start();
    }

    public final void I11L() {
        int i;
        try {
            LlLiLL.IL1Iii().ILil();
        } catch (Exception unused) {
        }
        i1.Ilil();
        this.ILL = RotateMgr.m2708IL();
        Context contextLI1I1 = lIlii.lI1I1();
        try {
            File file = new File(new File(lIlii.m340lIII()).getParentFile(), I1I.IL1Iii.IL1Iii(new byte[]{17, 81, 82, 19, 7, 88, 7, 84}, I1I.IL1Iii.IL1Iii(new byte[]{1, 1, 80, 3, 85, 3}, I1I.IL1Iii.IL1Iii(new byte[]{82, 10, 6, 81, 2, 84}, "12e35b"))));
            C0085ILl c0085ILlIL1Iii = i1.Ilil().I1I().IL1Iii(0);
            int iILil = c0085ILlIL1Iii.ILil().ILil();
            int iIL1Iii = c0085ILlIL1Iii.ILil().IL1Iii();
            Point pointM350ILI = lIlii.m350ILI();
            int i2 = pointM350ILI.x;
            if (i2 > 0 && (i = pointM350ILI.y) > 0) {
                iILil = i2 < 16 ? 16 : i2;
                iIL1Iii = i < 16 ? 16 : i;
            }
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{125, 61}, I1I.IL1Iii.IL1Iii(new byte[]{2, 85, 85, 2, 0, 86}, I1I.IL1Iii.IL1Iii(new byte[]{87, 1, 82, 3, 1, 6}, "f1f66d"))), I1I.IL1Iii.IL1Iii(new byte[]{21, 8, 74, 0, 94}, I1I.IL1Iii.IL1Iii(new byte[]{2, 88, 6, 92, 80, 87}, I1I.IL1Iii.IL1Iii(new byte[]{84, 11, 6, 14, 5, 4}, "020712"))) + iILil + I1I.IL1Iii.IL1Iii(new byte[]{29}, I1I.IL1Iii.IL1Iii(new byte[]{8, 87, 0, 91, 6, 12}, I1I.IL1Iii.IL1Iii(new byte[]{10, 85, 80, 89, 2, 1}, "3dbaa4"))) + iIL1Iii);
            SharedMem sharedMem = new SharedMem(file.getAbsolutePath(), (long) (iILil * iIL1Iii * 5));
            this.f133Ll1 = sharedMem;
            sharedMem.m2709IL();
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{40, 60}, I1I.IL1Iii.IL1Iii(new byte[]{83, 93, 0, 4, 87, 4}, I1I.IL1Iii.IL1Iii(new byte[]{2, 0, 82, 5, 6, 1}, "79b432"))), I1I.IL1Iii.IL1Iii(new byte[]{3, 71, 88, 65, 84, 70, 16, 13}, I1I.IL1Iii.IL1Iii(new byte[]{80, 15, 87, 89, 85, 4}, I1I.IL1Iii.IL1Iii(new byte[]{80, 10, 87, 90, 1, 5}, "b23be5"))) + e.toString());
        }
        I1L11L.m12lLi1LL().m17il();
        this.ILL.Ilil(new ILil(this));
        try {
            C0092lL.IL1Iii(contextLI1I1, lIlii.LiL1(), 3, C0092lL.ILil(0));
            m219l(this, I1I.IL1Iii.IL1Iii(new byte[]{92, 1, 13, 95, 14}, I1I.IL1Iii.IL1Iii(new byte[]{87, 6, 2, 86, 7, 8}, I1I.IL1Iii.IL1Iii(new byte[]{0, 4, 82, 93, 4, 90}, "cf18bb"))));
        } catch (Throwable th) {
            I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, String.format(I1I.IL1Iii.IL1Iii(new byte[]{77, 87, 87, 7, 94, 83, 24, 77, 89, 69, 65, 66, 89, 75, 66, 69, 65, 83, 74, 79, 95, 6, 87, 22, 29, 74, 22}, I1I.IL1Iii.IL1Iii(new byte[]{11, 92, 15, 85, 10, 4}, I1I.IL1Iii.IL1Iii(new byte[]{85, 92, 11, 0, 14, 7}, "f92065"))) + th.toString(), lIlii.LiL1()));
        }
    }

    public final void I11li1() {
        try {
            boolean zM201lLi1LL = i1.Ilil().IL1Iii().m201lLi1LL(String.format(I1I.IL1Iii.IL1Iii(new byte[]{21, 68, 23, 91, 93, 90, 30, 90, 89, 81, 92, 25, 81, 71, 72, 22, 127, 86, 89, 89, 107, 93, 64, 65, 89, 84, 93}, I1I.IL1Iii.IL1Iii(new byte[]{1, 0, 10, 0, 1, 86}, I1I.IL1Iii.IL1Iii(new byte[]{4, 7, 87, 12, 81, 3}, "50e4bb"))), lIlii.LiL1()));
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{124, 107}, I1I.IL1Iii.IL1Iii(new byte[]{5, 10, 8, 80, 82, 87}, I1I.IL1Iii.IL1Iii(new byte[]{7, 95, 92, 7, 90, 84}, "0fdc80"))), I1I.IL1Iii.IL1Iii(new byte[]{90, 92, 1, 22, 95, 91, 71, 92, 89, 88}, I1I.IL1Iii.IL1Iii(new byte[]{1, 8, 82, 7, 11, 83}, I1I.IL1Iii.IL1Iii(new byte[]{9, 8, 15, 83, 93, 5}, "9992ed"))) + zM201lLi1LL);
        } catch (Exception unused) {
        }
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m215L111() {
        try {
            Process process = this.f140il;
            if (process != null) {
                process.destroy();
                this.f140il = null;
            }
        } catch (Exception unused) {
        }
        try {
            Process process2 = this.f134L11I;
            if (process2 != null) {
                process2.destroy();
                this.f134L11I = null;
            }
        } catch (Exception e) {
            I1I.I1I.p000IL.IiL.I1I(I1I.IL1Iii.IL1Iii(new byte[]{43, 58}, I1I.IL1Iii.IL1Iii(new byte[]{86, 0, 82, 0, 86, 3}, I1I.IL1Iii.IL1Iii(new byte[]{82, 86, 87, 8, 85, 7}, "a4f91f"))), I1I.IL1Iii.IL1Iii(new byte[]{22, 64, 94, 70, 50, 87, 23, 93, 65, 66, 65, 81, 23, 70, 11}, I1I.IL1Iii.IL1Iii(new byte[]{84, 86, 6, 7, 86, 4}, I1I.IL1Iii.IL1Iii(new byte[]{9, 84, 84, 80, 81, 83}, "86cafc"))) + e.toString());
        }
    }

    public final void LL1IL() {
        String[] strArr;
        Process processStart;
        synchronized (this.f137lIlii) {
            if (this.iIi1) {
                return;
            }
            this.iIi1 = true;
            try {
                try {
                    String strIL1Iii = (lIlii.m361iILLl() == 1 || lIlii.m361iILLl() == 3) ? I1I.IL1Iii.IL1Iii(new byte[]{5, 4}, I1I.IL1Iii.IL1Iii(new byte[]{84, 1, 13, 3, 6, 5}, I1I.IL1Iii.IL1Iii(new byte[]{82, 86, 82, 80, 82, 0}, "0af216"))) : I1I.IL1Iii.IL1Iii(new byte[]{14, 1}, I1I.IL1Iii.IL1Iii(new byte[]{8, 81, 1, 84, 6, 80}, I1I.IL1Iii.IL1Iii(new byte[]{5, 92, 81, 80, 6, 83}, "58a15b")));
                    if (lIlii.m376l1L()) {
                        strArr = new String[]{I1I.IL1Iii.IL1Iii(new byte[]{89, 19, 20, 105, 68, 23, 87, 0, 1, 69, 71}, I1I.IL1Iii.IL1Iii(new byte[]{91, 84, 85, 7, 80, 83}, I1I.IL1Iii.IL1Iii(new byte[]{6, 83, 0, 4, 2, 14}, "ed15f8"))) + strIL1Iii, lIlii.lLIL1(), I1I.IL1Iii.IL1Iii(new byte[]{21, 97, 89, 93, 86, 86, 64, 11, 88, 83, 70}, I1I.IL1Iii.IL1Iii(new byte[]{90, 9, 85, 81, 87, 10}, I1I.IL1Iii.IL1Iii(new byte[]{90, 6, 91, 82, 1, 11}, "8691d2"))), UiAutoMain.class.getName(), lIlii.m361iILLl() + BuildConfig.FLAVOR, lIlii.LiL1(), lIlii.m340lIII()};
                    } else {
                        strArr = new String[]{I1I.IL1Iii.IL1Iii(new byte[]{0, 19, 69, 102, 19, 23, 14, 0, 80, 74, 16}, I1I.IL1Iii.IL1Iii(new byte[]{0, 83, 86, 12, 2, 6}, I1I.IL1Iii.IL1Iii(new byte[]{83, 1, 86, 2, 89, 7}, "21578d"))) + strIL1Iii, lIlii.lLIL1(), UiAutoMain.class.getName(), lIlii.m361iILLl() + BuildConfig.FLAVOR, lIlii.LiL1(), lIlii.m340lIII()};
                    }
                    ProcessBuilder processBuilder = new ProcessBuilder(strArr);
                    Point pointM350ILI = lIlii.m350ILI();
                    Point pointILI1Ll = lIlii.ILI1Ll();
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{33, 45, 116, 98, 50, 54, 35, 53, 125}, I1I.IL1Iii.IL1Iii(new byte[]{1, 81, 3, 5, 81, 83}, I1I.IL1Iii.IL1Iii(new byte[]{80, 3, 85, 80, 8, 86}, "33cd8c"))), lIlii.m340lIII());
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{54, 115, 113}, I1I.IL1Iii.IL1Iii(new byte[]{3, 8, 3, 92, 5, 81}, I1I.IL1Iii.IL1Iii(new byte[]{7, 83, 80, 87, 3, 2}, "bce200"))), lIlii.LiL1());
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{50, 40, 99, 62, 98}, I1I.IL1Iii.IL1Iii(new byte[]{80, 3, 0, 81, 1, 87}, I1I.IL1Iii.IL1Iii(new byte[]{82, 6, 0, 86, 6, 4}, "fd1f2e"))), pointM350ILI.x + BuildConfig.FLAVOR);
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{111, 120, 49, 107, 43}, I1I.IL1Iii.IL1Iii(new byte[]{0, 2, 5, 87, 83, 82}, I1I.IL1Iii.IL1Iii(new byte[]{15, 7, 86, 85, 3, 2}, "640635"))), pointM350ILI.y + BuildConfig.FLAVOR);
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{112, 112, 100, 53, 103, 52}, I1I.IL1Iii.IL1Iii(new byte[]{1, 9, 84, 83, 92, 91}, I1I.IL1Iii.IL1Iii(new byte[]{87, 81, 91, 82, 87, 93}, "ba8d3e"))), pointILI1Ll.x + BuildConfig.FLAVOR);
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{119, 45, 55, 104, 102, 122}, I1I.IL1Iii.IL1Iii(new byte[]{2, 6, 87, 94, 9, 1}, I1I.IL1Iii.IL1Iii(new byte[]{1, 0, 81, 95, 82, 86}, "0bb9be"))), pointILI1Ll.y + BuildConfig.FLAVOR);
                    synchronized (this.f138llL1ii) {
                        processStart = processBuilder.start();
                        this.f130ILl = processStart;
                    }
                    processStart.waitFor();
                    synchronized (this.f137lIlii) {
                        this.iIi1 = false;
                    }
                } catch (Exception e) {
                    Log.i(I1I.IL1Iii.IL1Iii(new byte[]{119, 104}, I1I.IL1Iii.IL1Iii(new byte[]{10, 86, 5, 87, 82, 11}, I1I.IL1Iii.IL1Iii(new byte[]{7, 94, 0, 86, 4, 11}, "487502"))), I1I.IL1Iii.IL1Iii(new byte[]{20, 88, 4, 69, 64, 11, 65, 84, 23, 66, 14}, I1I.IL1Iii.IL1Iii(new byte[]{84, 6, 92, 85, 82, 84}, I1I.IL1Iii.IL1Iii(new byte[]{0, 4, 8, 93, 2, 81}, "5318da"))) + e.toString());
                    synchronized (this.f137lIlii) {
                        this.iIi1 = false;
                    }
                }
            } catch (Throwable th) {
                synchronized (this.f137lIlii) {
                    this.iIi1 = false;
                    throw th;
                }
            }
        }
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m216LlLLL(String str) throws InterruptedException, IOException {
        String[] strArr;
        m215L111();
        try {
            String strIL1Iii = TextUtils.isEmpty(str) ? I1I.IL1Iii.IL1Iii(new byte[]{17, 83}, I1I.IL1Iii.IL1Iii(new byte[]{87, 84, 87, 82, 94, 4}, I1I.IL1Iii.IL1Iii(new byte[]{87, 1, 83, 7, 0, 2}, "beea84"))) : str;
            String strIL1Iii2 = (lIlii.m361iILLl() == 1 || lIlii.m361iILLl() == 3) ? I1I.IL1Iii.IL1Iii(new byte[]{81, 6}, I1I.IL1Iii.IL1Iii(new byte[]{90, 13, 0, 10, 1, 87}, I1I.IL1Iii.IL1Iii(new byte[]{12, 8, 91, 93, 13, 0}, "418e8f"))) : I1I.IL1Iii.IL1Iii(new byte[]{84, 2}, I1I.IL1Iii.IL1Iii(new byte[]{84, 7, 82, 5, 86, 83}, I1I.IL1Iii.IL1Iii(new byte[]{85, 0, 5, 6, 87, 6}, "c14ee1")));
            if (lIlii.m376l1L()) {
                strArr = new String[]{I1I.IL1Iii.IL1Iii(new byte[]{5, 73, 17, 108, 70, 16, 11, 90, 4, 64, 69}, I1I.IL1Iii.IL1Iii(new byte[]{86, 13, 84, 7, 85, 91}, I1I.IL1Iii.IL1Iii(new byte[]{81, 13, 4, 80, 90, 10}, "c91d93"))) + strIL1Iii2, I1I.IL1Iii.IL1Iii(new byte[]{78, 107, 88, 87, 84, 87, 27, 1, 89, 89, 68}, I1I.IL1Iii.IL1Iii(new byte[]{0, 81, 3, 10, 5, 0}, I1I.IL1Iii.IL1Iii(new byte[]{81, 84, 12, 80, 6, 80}, "269b3b"))), lIlii.lLIL1(), ScriptMain.class.getName(), I1I.IL1Iii.IL1Iii(new byte[]{80}, I1I.IL1Iii.IL1Iii(new byte[]{81, 90, 3, 86, 85, 11}, I1I.IL1Iii.IL1Iii(new byte[]{7, 86, 4, 85, 83, 83}, "75246a"))), lIlii.m361iILLl() + BuildConfig.FLAVOR, I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{85, 8, 7, 86, 86, 81}, I1I.IL1Iii.IL1Iii(new byte[]{83, 0, 3, 82, 92, 86}, "29409a"))), lIlii.LiL1(), lIlii.m340lIII(), strIL1Iii};
            } else {
                strArr = new String[]{I1I.IL1Iii.IL1Iii(new byte[]{85, 19, 22, 61, 19, 66, 91, 0, 3, 17, 16}, I1I.IL1Iii.IL1Iii(new byte[]{4, 87, 95, 3, 5, 7}, I1I.IL1Iii.IL1Iii(new byte[]{3, 87, 0, 3, 87, 3}, "3c9b14"))) + strIL1Iii2, lIlii.lLIL1(), ScriptMain.class.getName(), I1I.IL1Iii.IL1Iii(new byte[]{7}, I1I.IL1Iii.IL1Iii(new byte[]{6, 5, 86, 5, 6, 4}, I1I.IL1Iii.IL1Iii(new byte[]{3, 3, 0, 85, 4, 87}, "32bd7a"))), lIlii.m361iILLl() + BuildConfig.FLAVOR, I1I.IL1Iii.IL1Iii(new byte[]{2}, I1I.IL1Iii.IL1Iii(new byte[]{3, 0, 7, 85, 2, 0}, I1I.IL1Iii.IL1Iii(new byte[]{1, 4, 80, 1, 85, 12}, "03c1e8"))), lIlii.LiL1(), lIlii.m340lIII(), strIL1Iii};
            }
            ProcessBuilder processBuilder = new ProcessBuilder(strArr);
            Map<String, String> map = System.getenv();
            if (map != null) {
                String str2 = map.get(I1I.IL1Iii.IL1Iii(new byte[]{125, 116, 109, 46, 44, 123, 99, 113, 96, 59, 58, 105, 112, 100, 122}, I1I.IL1Iii.IL1Iii(new byte[]{3, 84, 7, 6, 82, 14}, I1I.IL1Iii.IL1Iii(new byte[]{4, 85, 6, 93, 0, 84}, "61397c"))));
                if (!TextUtils.isEmpty(str2) && processBuilder.environment() != null) {
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{122, 34, 104, 124, 124, 118, 100, 39, 101, 105, 106, 100, 119, 50, 127}, I1I.IL1Iii.IL1Iii(new byte[]{7, 2, 5, 2, 5, 86}, I1I.IL1Iii.IL1Iii(new byte[]{8, 7, 80, 4, 85, 0}, "9cb6eb"))), str2);
                }
                String str3 = map.get(I1I.IL1Iii.IL1Iii(new byte[]{52, 124, 103, 110, 101}, I1I.IL1Iii.IL1Iii(new byte[]{90, 83, 5, 9, 1, 87}, I1I.IL1Iii.IL1Iii(new byte[]{1, 0, 4, 89, 1, 1}, "9f4a2d"))));
                String str4 = map.get(I1I.IL1Iii.IL1Iii(new byte[]{110, 126, 99, 103, 120}, I1I.IL1Iii.IL1Iii(new byte[]{93, 83, 4, 93, 3, 80}, I1I.IL1Iii.IL1Iii(new byte[]{7, 87, 4, 83, 11, 85}, "b3168d"))));
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{51, 40, 101, 107, 96}, I1I.IL1Iii.IL1Iii(new byte[]{1, 7, 81, 6, 15, 87}, I1I.IL1Iii.IL1Iii(new byte[]{0, 4, 87, 86, 14, 80}, "db1d62"))), str3);
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{48, 123, 49, 110, 43}, I1I.IL1Iii.IL1Iii(new byte[]{84, 86, 86, 85, 83, 4}, I1I.IL1Iii.IL1Iii(new byte[]{6, 83, 6, 86, 4, 81}, "473243"))), str4);
                }
                String str5 = map.get(I1I.IL1Iii.IL1Iii(new byte[]{118, 112, 100, 98, 109, 98}, I1I.IL1Iii.IL1Iii(new byte[]{5, 91, 15, 81, 7, 86}, I1I.IL1Iii.IL1Iii(new byte[]{81, 84, 14, 91, 84, 83}, "f668a0"))));
                String str6 = map.get(I1I.IL1Iii.IL1Iii(new byte[]{118, 127, 103, 49, 110, 124}, I1I.IL1Iii.IL1Iii(new byte[]{81, 14, 85, 4, 0, 2}, I1I.IL1Iii.IL1Iii(new byte[]{86, 10, 81, 80, 83, 2}, "5205b4"))));
                if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{37, 124, 53, 102, 107, 99}, I1I.IL1Iii.IL1Iii(new byte[]{80, 80, 7, 80, 13, 86}, I1I.IL1Iii.IL1Iii(new byte[]{83, 0, 88, 94, 11, 91}, "be9829"))), str5);
                    processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{115, 124, 102, 50, 103, 43}, I1I.IL1Iii.IL1Iii(new byte[]{81, 12, 6, 90, 1, 80}, I1I.IL1Iii.IL1Iii(new byte[]{85, 95, 11, 91, 9, 87}, "3f8c0d"))), str6);
                }
            }
            processBuilder.environment().put(I1I.IL1Iii.IL1Iii(new byte[]{37, 40, 116, 54, 103, 51, 39, 48, 125}, I1I.IL1Iii.IL1Iii(new byte[]{80, 92, 87, 85, 5, 2}, I1I.IL1Iii.IL1Iii(new byte[]{82, 1, 82, 82, 4, 0}, "d90b5a"))), lIlii.m340lIII());
            Process processStart = processBuilder.start();
            this.f134L11I = processStart;
            processStart.waitFor();
            try {
                ILL ill = this.f132IiL;
                if (ill != null) {
                    ill.iIlLiL(4);
                }
            } catch (Exception unused) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{124, 57}, I1I.IL1Iii.IL1Iii(new byte[]{10, 87, 86, 86, 1, 82}, I1I.IL1Iii.IL1Iii(new byte[]{94, 82, 6, 3, 85, 7}, "fdc4c4"))), e.toString());
        }
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public final synchronized String m217lIII() {
        m220();
        this.LlLI1 = true;
        if (this.Lil != null) {
            return null;
        }
        Thread thread = new Thread(new lLi1LL());
        this.Lil = thread;
        thread.start();
        return I1I.IL1Iii.IL1Iii(new byte[]{9}, I1I.IL1Iii.IL1Iii(new byte[]{14, 86, 7, 80, 2, 1}, I1I.IL1Iii.IL1Iii(new byte[]{87, 3, 7, 82, 85, 82}, "aa07d0")));
    }

    public final void llliI() {
        I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{73, 23, 11, 18, 81, 86, 92, 23, 68, 13, 75, 18, 87, 10, 16, 13, 94, 75, 122, 9, 13, 1, 86, 70, 125, 0, 5, 16, 80}, I1I.IL1Iii.IL1Iii(new byte[]{13, 85, 86, 83, 11, 10}, I1I.IL1Iii.IL1Iii(new byte[]{4, 5, 1, 4, 11, 9}, "053381"))));
        this.f2409Ilil.postDelayed(new I1I(), 300L);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c A[Catch: Exception -> 0x007b, PHI: r1 r2 r11
  0x006c: PHI (r1v11 int) = (r1v6 int), (r1v12 int) binds: [B:35:0x006a, B:40:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r2v7 int) = (r2v5 int), (r2v8 int) binds: [B:35:0x006a, B:40:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r11v20 int) = (r11v14 int), (r11v21 int) binds: [B:35:0x006a, B:40:0x0078] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x007b, blocks: (B:39:0x0074, B:36:0x006c, B:34:0x0066), top: B:51:0x002e }] */
    @Override // I1I.I1I.ILil.lIlii, android.app.INXCoreNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle obtainData(int r11) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.RunnableC0091il.obtainData(int):android.os.Bundle");
    }

    @Override // android.app.INXCoreNative
    public l obtainDataTask() {
        return null;
    }

    @Override // android.app.INXCoreNative
    public INXCoreNative obtainScriptProxy(int i) throws RemoteException {
        return null;
    }

    @Override // android.app.INXCoreNative
    public L111 obtainUiObjectProxy(int i) throws RemoteException {
        return null;
    }

    @Override // android.app.INXCoreNative
    public InterfaceC0093LLlI1 obtainUiSelectorProxy(int i) throws RemoteException {
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        new Thread(new IL1Iii()).start();
        Looper.prepare();
        this.f2409Ilil = new Handler();
        try {
            I11L();
        } catch (Exception unused) {
        }
        Looper.loop();
    }

    @Override // android.app.INXCoreNative
    public String sendCmd(int i, int i2, int i3, String str) throws Throwable {
        if (i == 1) {
            lIlii.m354L();
            return null;
        }
        if (i == 2) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{121, 111}, I1I.IL1Iii.IL1Iii(new byte[]{5, 14, 85, 9, 80, 5}, I1I.IL1Iii.IL1Iii(new byte[]{4, 9, 80, 91, 0, 0}, "605ba6"))), I1I.IL1Iii.IL1Iii(new byte[]{81, 81, 3, 85, 88, 96, 87, 75, 78}, I1I.IL1Iii.IL1Iii(new byte[]{1, 8, 87, 82, 82, 5}, I1I.IL1Iii.IL1Iii(new byte[]{1, 6, 7, 82, 86, 81}, "27667b"))) + i2 + I1I.IL1Iii.IL1Iii(new byte[]{30}, I1I.IL1Iii.IL1Iii(new byte[]{6, 93, 11, 2, 7, 5}, I1I.IL1Iii.IL1Iii(new byte[]{1, 9, 81, 1, 85, 0}, "50b572"))) + this.f135iILLL1 + I1I.IL1Iii.IL1Iii(new byte[]{30}, I1I.IL1Iii.IL1Iii(new byte[]{85, 87, 87, 85, 1, 1}, I1I.IL1Iii.IL1Iii(new byte[]{87, 1, 7, 0, 7, 2}, "5ec772"))));
            if (i2 == this.f135iILLL1) {
                return I1I.IL1Iii.IL1Iii(new byte[]{9, 95}, I1I.IL1Iii.IL1Iii(new byte[]{95, 12, 9, 1, 87, 92}, I1I.IL1Iii.IL1Iii(new byte[]{14, 8, 8, 85, 7, 94}, "701a5f")));
            }
            lIlii.m354L();
            return null;
        }
        if (i == 3) {
            m218lL();
            new Thread(new iILLL1(str)).start();
            return I1I.IL1Iii.IL1Iii(new byte[]{12, 92}, I1I.IL1Iii.IL1Iii(new byte[]{84, 86, 85, 86, 92, 3}, I1I.IL1Iii.IL1Iii(new byte[]{7, 0, 15, 86, 94, 86}, "0a95fa")));
        }
        if (i == 13) {
            m218lL();
            new Thread(new IiL(this)).start();
            return I1I.IL1Iii.IL1Iii(new byte[]{86, 88}, I1I.IL1Iii.IL1Iii(new byte[]{95, 3, 9, 4, 7, 82}, I1I.IL1Iii.IL1Iii(new byte[]{94, 4, 94, 6, 1, 3}, "84f412")));
        }
        if (i == 4) {
            m215L111();
            return null;
        }
        if (i == 6) {
            return null;
        }
        String string = BuildConfig.FLAVOR;
        if (i != 11) {
            if (i != 10) {
                if (i == 21) {
                    return m217lIII();
                }
                if (i != 22) {
                    return null;
                }
                m221LLlI1();
                return null;
            }
            if (i2 == 6) {
                StringBuilder sb = new StringBuilder();
                sb.append(BuildConfig.FLAVOR);
                sb.append(lIlii.L11LlL(i3 == 1));
                return sb.toString();
            }
            if (i2 == 7) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(BuildConfig.FLAVOR);
                sb2.append(lIlii.LLii1I(i3 == 1));
                return sb2.toString();
            }
            if (i2 != 5) {
                if (i2 == 9) {
                    return lIlii.m282IL11L(str);
                }
                return null;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(BuildConfig.FLAVOR);
            sb3.append(lIlii.m294IiILI(i3 == 1));
            return sb3.toString();
        }
        if (i2 == 7) {
            return lIlii.iIi1(str, 0L, i3 == 1);
        }
        if (i2 == 11) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string2 = jSONObject.has(I1I.IL1Iii.IL1Iii(new byte[]{66, 90, 83}, I1I.IL1Iii.IL1Iii(new byte[]{86, 85, 80, 1, 87, 95}, I1I.IL1Iii.IL1Iii(new byte[]{92, 5, 83, 2, 5, 87}, "8a76a1")))) ? jSONObject.getString(I1I.IL1Iii.IL1Iii(new byte[]{21, 90, 5}, I1I.IL1Iii.IL1Iii(new byte[]{82, 8, 1, 95, 5, 4}, I1I.IL1Iii.IL1Iii(new byte[]{82, 95, 86, 82, 87, 84}, "ef5432")))) : BuildConfig.FLAVOR;
                if (jSONObject.has(I1I.IL1Iii.IL1Iii(new byte[]{91, 9, 18}, I1I.IL1Iii.IL1Iii(new byte[]{9, 7, 4, 95, 85, 93}, I1I.IL1Iii.IL1Iii(new byte[]{1, 84, 83, 1, 85, 9}, "0668e0"))))) {
                    string = jSONObject.getString(I1I.IL1Iii.IL1Iii(new byte[]{68, 95, 5}, I1I.IL1Iii.IL1Iii(new byte[]{85, 7, 1, 80, 91, 4}, I1I.IL1Iii.IL1Iii(new byte[]{87, 4, 1, 84, 86, 4}, "67b64f"))));
                }
                if (i3 != 1) {
                    return I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{1, 11, 13, 86, 5, 6}, I1I.IL1Iii.IL1Iii(new byte[]{2, 88, 93, 7, 80, 14}, "6aebd9")));
                }
                if (string.length() > 0) {
                    lIlii.iIi1(I1I.IL1Iii.IL1Iii(new byte[]{81, 9, 23, 16, 77, 7, 66, 16, 23, 78, 87, 70}, I1I.IL1Iii.IL1Iii(new byte[]{0, 80, 5, 85, 15, 80}, I1I.IL1Iii.IL1Iii(new byte[]{84, 85, 1, 7, 85, 0}, "da31c6"))) + string2 + I1I.IL1Iii.IL1Iii(new byte[]{74}, I1I.IL1Iii.IL1Iii(new byte[]{85, 2, 90, 0, 4, 1}, I1I.IL1Iii.IL1Iii(new byte[]{82, 7, 91, 2, 87, 82}, "b39dec"))) + string, 5000L, true);
                } else {
                    lIlii.iIi1(I1I.IL1Iii.IL1Iii(new byte[]{18, 89, 90, 10, 95, 7, 75, 20, 24, 20, 20}, I1I.IL1Iii.IL1Iii(new byte[]{86, 81, 83, 7, 13, 1}, I1I.IL1Iii.IL1Iii(new byte[]{82, 1, 82, 84, 93, 91}, "6d47d8"))) + string2 + I1I.IL1Iii.IL1Iii(new byte[]{22, 30, 90, 20, 0, 94, 82, 65, 86, 93, 5, 30, 95, 93, 77, 81, 15, 68, 24, 80, 88, 64, 4, 87, 89, 65, 64, 26, 45, 113, 99, 125, 122, 124, 36, 98, 22, 2}, I1I.IL1Iii.IL1Iii(new byte[]{1, 7, 90, 6, 82, 8}, I1I.IL1Iii.IL1Iii(new byte[]{85, 13, 7, 1, 4, 8}, "b9d370"))), 5000L, true);
                }
                return I1I.IL1Iii.IL1Iii(new byte[]{80}, I1I.IL1Iii.IL1Iii(new byte[]{4, 13, 91, 6, 86, 86}, I1I.IL1Iii.IL1Iii(new byte[]{81, 83, 1, 84, 1, 1}, "4f8dec")));
            } catch (Exception unused) {
                return null;
            }
        }
        if (i2 == 12) {
            lIlii.iIi1(I1I.IL1Iii.IL1Iii(new byte[]{82, 93, 16, 80, 87, 67, 80, 85, 29, 69, 76, 94, 67, 16}, I1I.IL1Iii.IL1Iii(new byte[]{5, 1, 5, 7, 11, 82}, I1I.IL1Iii.IL1Iii(new byte[]{2, 2, 13, 0, 7, 91}, "438148"))) + str, 5000L, false);
            return I1I.IL1Iii.IL1Iii(new byte[]{82}, I1I.IL1Iii.IL1Iii(new byte[]{7, 86, 6, 8, 11, 7}, I1I.IL1Iii.IL1Iii(new byte[]{92, 2, 92, 84, 94, 7}, "869dfa")));
        }
        if (i2 == 15) {
            return lIlii.m308LlLiLL();
        }
        if (i2 == 16) {
            return lIlii.iI();
        }
        if (i2 == 17) {
            return BuildConfig.FLAVOR + lIlii.m334iLI(str);
        }
        if (i2 == 18) {
            return lIlii.llI();
        }
        if (i2 == 19) {
            if (i3 == 1) {
                I1I.I1I.ILil.I1I.ILil(str);
            } else {
                I1I.I1I.ILil.I1I.IL1Iii(str);
            }
            return I1I.IL1Iii.IL1Iii(new byte[]{5}, I1I.IL1Iii.IL1Iii(new byte[]{3, 80, 81, 87, 87, 84}, I1I.IL1Iii.IL1Iii(new byte[]{5, 83, 11, 86, 4, 3}, "229ef3")));
        }
        if (i2 != 39) {
            return null;
        }
        try {
            return lIlii.m286IiLi(i3 == 1) ? I1I.IL1Iii.IL1Iii(new byte[]{7}, I1I.IL1Iii.IL1Iii(new byte[]{6, 10, 83, 4, 2, 0}, I1I.IL1Iii.IL1Iii(new byte[]{82, 94, 82, 86, 8, 86}, "bf4a9a"))) : I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{13, 0, 7, 85, 86, 1}, I1I.IL1Iii.IL1Iii(new byte[]{93, 84, 2, 4, 86, 7}, "d52534")));
        } catch (Exception unused2) {
            return I1I.IL1Iii.IL1Iii(new byte[]{85}, I1I.IL1Iii.IL1Iii(new byte[]{93, 84, 0, 83, 83, 87}, I1I.IL1Iii.IL1Iii(new byte[]{12, 5, 86, 3, 82, 86}, "4cf440")));
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final synchronized void m218lL() {
        if (!this.f136lIiI) {
            this.f136lIiI = true;
            lIlii.L1ii1(null);
        }
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m219l(IBinder iBinder, String str) {
        I1I.I1I.ILil.IiL iiLIL1Iii;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f139lLi1LL);
        sb.append(I1I.IL1Iii.IL1Iii(new byte[]{79, 117, 94, 22, 6, 99, 19, 89, 71, 13, 7, 86, 19}, I1I.IL1Iii.IL1Iii(new byte[]{84, 3, 8, 6, 82, 82}, I1I.IL1Iii.IL1Iii(new byte[]{86, 4, 93, 7, 87, 88}, "c1def9"))));
        String string = sb.toString();
        Log.i(I1I.IL1Iii.IL1Iii(new byte[]{42, 110}, I1I.IL1Iii.IL1Iii(new byte[]{81, 85, 87, 7, 7, 0}, I1I.IL1Iii.IL1Iii(new byte[]{7, 84, 6, 5, 1, 1}, "27eae6"))), I1I.IL1Iii.IL1Iii(new byte[]{95, 85, 9, 86, 12}, I1I.IL1Iii.IL1Iii(new byte[]{2, 13, 82, 3, 87, 10}, I1I.IL1Iii.IL1Iii(new byte[]{2, 11, 2, 0, 5, 13}, "1240d5"))) + string);
        try {
            iiLIL1Iii = i1.Ilil().IL1Iii().IL1Iii(string, iBinder);
        } catch (Throwable unused) {
            iiLIL1Iii = null;
        }
        try {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{45, 110}, I1I.IL1Iii.IL1Iii(new byte[]{91, 82, 84, 0, 3, 13}, I1I.IL1Iii.IL1Iii(new byte[]{90, 7, 2, 3, 1, 12}, "bcc224"))), I1I.IL1Iii.IL1Iii(new byte[]{18, 74, 14, 18, 80, 87, 7, 74, 91}, I1I.IL1Iii.IL1Iii(new byte[]{82, 90, 83, 86, 93, 6}, I1I.IL1Iii.IL1Iii(new byte[]{5, 84, 10, 3, 85, 80}, "56811e"))) + iiLIL1Iii);
            if (iiLIL1Iii == null) {
                I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, String.format(I1I.IL1Iii.IL1Iii(new byte[]{73, 64, 95, 78, 89, 6, 92, 64, 16, 81, 67, 66, 87, 71, 92, 84, 16, 71, 74, 18, 21, 92}, I1I.IL1Iii.IL1Iii(new byte[]{92, 10, 82, 93, 5, 1}, I1I.IL1Iii.IL1Iii(new byte[]{93, 12, 86, 6, 0, 5}, "844c5f"))), string, 0));
                C0089ill c0089illM118lLi1LL = i1.Ilil().m118lLi1LL();
                if (c0089illM118lLi1LL != null && c0089illM118lLi1LL.IL1Iii(this.f139lLi1LL, 0, 0) == null) {
                    lIlii.m354L();
                }
                if (iiLIL1Iii != null) {
                    try {
                        i1.Ilil().IL1Iii().Ilil(string, null);
                    } catch (Throwable th) {
                        I1I.I1I.p000IL.IiL.I1I(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{66, 87, 84, 90, 23, 6, 115, 93, 87, 65, 4, 13, 68, 98, 75, 90, 23, 10, 84, 87, 75, 112, 25, 23, 85, 64, 87, 84, 13}, I1I.IL1Iii.IL1Iii(new byte[]{83, 3, 10, 3, 0, 1}, I1I.IL1Iii.IL1Iii(new byte[]{83, 7, 87, 5, 87, 80}, "06d362"))) + th.toString());
                    }
                }
                return false;
            }
            I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{65, 70, 12, 64, 94, 87, 84, 70, 67, 95, 68, 19}, I1I.IL1Iii.IL1Iii(new byte[]{8, 0, 83, 1, 4, 3}, I1I.IL1Iii.IL1Iii(new byte[]{8, 80, 7, 15, 5, 1}, "1d7861"))) + iiLIL1Iii);
            Bundle bundle = new Bundle();
            bundle.putParcelable(I1I.IL1Iii.IL1Iii(new byte[]{80, 13, 93, 77, 90, 75, 29, 1, 95, 17, 81, 29, 68, 16, 81, 19, 68, 86, 65, 17, 30, 10, 90, 71, 86, 12, 68, 77, 81, 75, 71, 16, 81, 77, 118, 122, 125, 38, 117, 49}, I1I.IL1Iii.IL1Iii(new byte[]{7, 85, 8, 6, 86, 10}, I1I.IL1Iii.IL1Iii(new byte[]{80, 3, 15, 81, 3, 91}, "d474ab"))), new BinderContainer(iBinder));
            bundle.putString(I1I.IL1Iii.IL1Iii(new byte[]{86, 87, 8, 31, 94, 26, 27, 91, 10, 67, 85, 76, 65, 87, 14, 84, 94}, I1I.IL1Iii.IL1Iii(new byte[]{5, 10, 81, 7, 86, 87}, I1I.IL1Iii.IL1Iii(new byte[]{3, 2, 80, 82, 85, 1}, "30dd34"))), str);
            Bundle bundleM55IiL = iiLIL1Iii.m55IiL(string, I1I.IL1Iii.IL1Iii(new byte[]{71, 1, 92, 81, 97, 64, 81, 22, 97, 80, 70, 69, 93, 7, 87}, I1I.IL1Iii.IL1Iii(new byte[]{81, 7, 7, 7, 4, 81}, I1I.IL1Iii.IL1Iii(new byte[]{93, 86, 83, 4, 6, 3}, "85f66a"))), null, bundle);
            I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{74, 83, 20, 91, 76, 17, 81, 69, 68}, I1I.IL1Iii.IL1Iii(new byte[]{9, 82, 86, 7, 83, 80}, I1I.IL1Iii.IL1Iii(new byte[]{83, 80, 80, 1, 4, 2}, "b4b1bc"))) + bundleM55IiL);
            if (bundleM55IiL == null) {
                if (iiLIL1Iii != null) {
                    try {
                        i1.Ilil().IL1Iii().Ilil(string, null);
                    } catch (Throwable th2) {
                        I1I.I1I.p000IL.IiL.I1I(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{17, 93, 88, 9, 64, 1, 32, 87, 91, 18, 83, 10, 23, 104, 71, 9, 64, 13, 7, 93, 71, 35, 78, 16, 6, 74, 91, 7, 90}, I1I.IL1Iii.IL1Iii(new byte[]{85, 91, 1, 7, 3, 86}, I1I.IL1Iii.IL1Iii(new byte[]{80, 84, 2, 87, 83, 3}, "f766f1"))) + th2.toString());
                    }
                }
                return false;
            }
            this.f132IiL = new ILL(null, bundleM55IiL, new IL());
            if (iiLIL1Iii != null) {
                try {
                    i1.Ilil().IL1Iii().Ilil(string, null);
                } catch (Throwable th3) {
                    I1I.I1I.p000IL.IiL.I1I(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{66, 93, 92, 12, 70, 4, 115, 87, 95, 23, 85, 15, 68, 104, 67, 12, 70, 8, 84, 93, 67, 38, 72, 21, 85, 74, 95, 2, 92}, I1I.IL1Iii.IL1Iii(new byte[]{9, 10, 6, 80, 83, 83}, I1I.IL1Iii.IL1Iii(new byte[]{1, 80, 5, 7, 82, 84}, "8b241f"))) + th3.toString());
                }
            }
            return true;
        } catch (Throwable unused2) {
            try {
                I1I.I1I.p000IL.IiL.IL1Iii(this.f131IL, String.format(I1I.IL1Iii.IL1Iii(new byte[]{3, 88, 80, 13, 84, 80, 69, 74, 92, 15, 85, 20, 7, 80, 87, 5, 84, 70, 69, 77, 86, 65, 20, 71, 69, 80, 87, 65, 68, 71, 0, 75, 25, 68, 85}, I1I.IL1Iii.IL1Iii(new byte[]{0, 10, 1, 84, 83, 1}, I1I.IL1Iii.IL1Iii(new byte[]{7, 87, 0, 13, 0, 86}, "bd88bc"))), string, 0));
                if (iiLIL1Iii != null) {
                    try {
                        i1.Ilil().IL1Iii().Ilil(string, null);
                    } catch (Throwable th4) {
                        I1I.I1I.p000IL.IiL.I1I(this.f131IL, I1I.IL1Iii.IL1Iii(new byte[]{71, 93, 84, 94, 20, 84, 118, 87, 87, 69, 7, 95, 65, 104, 75, 94, 20, 88, 81, 93, 75, 116, 26, 69, 80, 74, 87, 80, 14}, I1I.IL1Iii.IL1Iii(new byte[]{80, 10, 9, 83, 84, 82}, I1I.IL1Iii.IL1Iii(new byte[]{84, 83, 85, 3, 84, 1}, "1aeabb"))) + th4.toString());
                    }
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m220() {
        this.LlLI1 = false;
        try {
            synchronized (this.f138llL1ii) {
                Process process = this.f130ILl;
                if (process != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        process.destroyForcibly();
                    } else {
                        process.destroy();
                    }
                    this.f130ILl = null;
                }
            }
        } catch (Exception unused) {
        }
        try {
            Thread thread = this.Lil;
            if (thread != null && thread.isAlive()) {
                this.Lil.interrupt();
            }
        } catch (Exception unused2) {
        }
        try {
            synchronized (this.f138llL1ii) {
                Process process2 = this.f130ILl;
                if (process2 != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        process2.destroyForcibly();
                    } else {
                        process2.destroy();
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.Lil = null;
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final synchronized void m221LLlI1() {
        m220();
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m2221(String str) {
        this.f139lLi1LL = str;
        new Thread(this).start();
    }
}
