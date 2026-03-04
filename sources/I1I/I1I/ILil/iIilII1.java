package I1I.I1I.ILil;

import I1I.I1I.ILil.InterfaceC0090lIII;
import I1I.I1I.ILil.L1l;
import I1I.I1I.ILil.LlLI1;
import I1I.I1I.ILil.lIiI;
import I1I.I1I.p000IL.C0097il;
import android.accessibilityservice.AccessibilityService;
import android.app.IAccessibServiceProxy;
import android.app.INXCoreNative;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.flexbox.BuildConfig;
import com.main.app.ImeInput;
import com.main.app.MainService;
import com.main.app.Native;
import com.main.app.NativeService;
import com.main.engine.BinderContainer;
import com.main.engine.SharedMem;
import com.nx.assist.UIMgr;
import com.nx.assist.log.Console;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: ScriptEngine.java */
/* loaded from: classes.dex */
public class iIilII1 extends I1I.I1I.ILil.lIlii implements C1, lIiI.I1I {
    public static final iIilII1 LL1IL = new iIilII1();
    public C1 llliI;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object f71IL = new Object();

    /* renamed from: Ilil, reason: collision with root package name */
    public I1I.I1I.ILil.ILL f2297Ilil = null;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public INXCoreNative f81lLi1LL = null;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public INXCoreNative f76iILLL1 = null;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public Intent f72IiL = null;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public L1iI1 f74L11I = null;

    /* renamed from: 丨il, reason: contains not printable characters */
    public InterfaceC0093LLlI1 f82il = null;
    public i11i ILL = null;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public I1I.I1I.ILil.lIiI f73Ll1 = null;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public I1I.I1I.ILil.IL1Iii f77lIiI = null;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public I1I.I1I.ILil.ILil f70ILl = null;
    public boolean Lil = false;
    public SharedMem LlLI1 = null;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public File f80llL1ii = null;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public String f79lIlii = BuildConfig.FLAVOR;
    public String iIi1 = BuildConfig.FLAVOR;
    public long iIlLiL = 0;
    public Map<Long, StringBuilder> I11li1 = new ConcurrentHashMap();

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f83lL = false;
    public boolean I11L = false;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public Handler f84l = null;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public InterfaceC0090lIII f851 = null;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public Context f75LlLLL = null;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public ServiceConnection f78lIII = null;

    /* compiled from: ScriptEngine.java */
    public class I1I implements LlLLL {
        public I1I(iIilII1 iiilii1) {
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void IL1Iii() {
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void ILil() {
        }
    }

    /* compiled from: ScriptEngine.java */
    public class IL1Iii implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f2298I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2299ILil;

        public IL1Iii(String str, int i) {
            this.f2299ILil = str;
            this.f2298I1I = i;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            String string;
            long j = 0;
            try {
                JSONObject jSONObject = new JSONObject(this.f2299ILil);
                j = jSONObject.getLong(I1I.IL1Iii.IL1Iii(new byte[]{70, 0, 70, 10, 120, 92}, I1I.IL1Iii.IL1Iii(new byte[]{2, 84, 5, 83, 3, 14}, "050226")));
                string = jSONObject.getString(I1I.IL1Iii.IL1Iii(new byte[]{7, 75, 84}, I1I.IL1Iii.IL1Iii(new byte[]{82, 15, 4, 80, 6, 14}, "4675c7")));
            } catch (Exception unused) {
                string = BuildConfig.FLAVOR;
            }
            boolean zDispatchGesture = iIilII1.this.f70ILl.dispatchGesture(string);
            Bundle bundle = new Bundle();
            bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{2, 8, 86}, I1I.IL1Iii.IL1Iii(new byte[]{3, 86, 3, 8, 7, 90}, "b311ac")), this.f2298I1I);
            if (zDispatchGesture) {
                bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{23, 81, 66}, I1I.IL1Iii.IL1Iii(new byte[]{86, 85, 6, 87, 1, 87}, "3a034e")), 1);
            } else {
                bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{69, 1, 17}, I1I.IL1Iii.IL1Iii(new byte[]{0, 82, 84, 82, 7, 82}, "761c73")), 0);
            }
            try {
                iIilII1.this.f2297Ilil.m35l(this.f2298I1I, j, bundle);
            } catch (Exception unused2) {
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    public class ILL implements ServiceConnection {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f2300I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f2301IL1Iii = false;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ C1 f2302ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ Context f87IL;

        public ILL(C1 c1, String str, Context context) {
            this.f2302ILil = c1;
            this.f2300I1I = str;
            this.f87IL = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC0090lIII interfaceC0090lIIIIL1Iii = InterfaceC0090lIII.IL1Iii.IL1Iii(iBinder);
            iIilII1.this.f851 = interfaceC0090lIIIIL1Iii;
            iIilII1.this.m146iIl1il();
            I1I.I1I.p000IL.lIlii.m316iIL(true, 0);
            try {
                C1 c1 = this.f2302ILil;
                int i = ((c1 instanceof I1I.I1I.ILil.IL) || (c1 instanceof I11li1)) ? 1 : 0;
                interfaceC0090lIIIIL1Iii.mo191IiL(iIilII1.this.f72IiL);
                interfaceC0090lIIIIL1Iii.mo192lLi1LL(i, this.f2300I1I);
            } catch (Exception e) {
                this.f2301IL1Iii = true;
                I1I.I1I.p000IL.lIlii.m316iIL(false, 6);
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-124, -92, -99, -44, -23, -112, -124, -68, -81, -44, -60, -77, -124, -72, -92, -44, -33, -70, -124, -116, -118, 11}, I1I.IL1Iii.IL1Iii(new byte[]{87, 4, 80, 2, 91, 93}, "60b38e")) + e.toString());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (!this.f2301IL1Iii) {
                this.f2301IL1Iii = true;
                I1I.I1I.p000IL.lIlii.m316iIL(false, 7);
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-114, -74, -1, -44, -8, -97, -128, -82, -24, -41, -18, -110, -127, -119, -10, -44, -7, -84, -128, -92, -56, -41, -40, -77}, I1I.IL1Iii.IL1Iii(new byte[]{84, 80, 85, 11, 84, 5}, "2b0906")));
            }
            try {
                this.f87IL.unbindService(this);
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    public class ILil implements I1I.I1I.IL1Iii.IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f2304I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f2305IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2306ILil;

        public ILil(iIilII1 iiilii1, int i, String str, int i2) {
            this.f2305IL1Iii = i;
            this.f2306ILil = str;
            this.f2304I1I = i2;
        }

        @Override // I1I.I1I.IL1Iii.IL1Iii
        public boolean IL1Iii(ImeInput imeInput, boolean z) throws NumberFormatException {
            int i = 0;
            if (imeInput == null) {
                return false;
            }
            int i2 = this.f2305IL1Iii;
            if (i2 == 37) {
                if (imeInput.m2666IL(this.f2306ILil)) {
                    return true;
                }
            } else {
                if (i2 == 40) {
                    return this.f2304I1I == 0 ? imeInput.IL1Iii() : imeInput.ILil();
                }
                if (i2 == 41) {
                    try {
                        i = Integer.parseInt(this.f2306ILil);
                    } catch (Exception unused) {
                    }
                    return imeInput.m2667lLi1LL(this.f2304I1I, i);
                }
            }
            return false;
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C0087ILl implements I1I.Ilil.Ilil.IL1Iii.ILil {
        public C0087ILl() {
        }

        @Override // I1I.Ilil.Ilil.IL1Iii.ILil
        public Set<Integer> I1I() {
            return null;
        }

        @Override // I1I.Ilil.Ilil.IL1Iii.ILil
        public boolean IL1Iii(AccessibilityService accessibilityService, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                if (accessibilityEvent.getEventType() != 64) {
                    return false;
                }
                return false;
            }
            CharSequence className = accessibilityEvent.getClassName();
            CharSequence packageName = accessibilityEvent.getPackageName();
            if (TextUtils.isEmpty(className) || TextUtils.isEmpty(packageName) || !iIilII1.this.m145iI1iI(packageName.toString(), className.toString())) {
                return false;
            }
            iIilII1.this.f79lIlii = packageName.toString();
            iIilII1.this.iIi1 = className.toString();
            return false;
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$I丨L, reason: invalid class name */
    public class IL implements Runnable {

        /* compiled from: ScriptEngine.java */
        /* renamed from: I1I.I1I.ILil.iIilII1$I丨L$IL1Iii */
        public class IL1Iii implements LlLLL {
            public IL1Iii() {
            }

            @Override // I1I.I1I.ILil.LlLLL
            public void IL1Iii() {
                I1I.I1I.p000IL.lIlii.lILi1lLl(iIilII1.this.f75LlLLL, I1I.IL1Iii.IL1Iii(new byte[]{-34, -91, -23, -128, -24, -107, -35, -87, -53, -128, -24, -100, -35, -99, -43, -115, -42, -111}, I1I.IL1Iii.IL1Iii(new byte[]{15, 1, 1, 1, 80, 6}, "78ed22")));
            }

            @Override // I1I.I1I.ILil.LlLLL
            public void ILil() {
                I1I.I1I.p000IL.lIlii.lILi1lLl(iIilII1.this.f75LlLLL, I1I.IL1Iii.IL1Iii(new byte[]{-41, -81, -17, -47, -77, -107, -44, -93, -51, -47, -77, -100, -41, -69, -14, -47, -77, -85}, I1I.IL1Iii.IL1Iii(new byte[]{3, 81, 80, 2, 14, 86}, "2b267b")));
            }
        }

        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            I1I.I1I.p000IL.lIlii.lILi1lLl(iIilII1.this.f75LlLLL, I1I.IL1Iii.IL1Iii(new byte[]{-47, -87, -69, -47, -20, -61, -47, -121, -105, -46, -6, -21, -46, -91, -103, -47, -20, -54, -40, -119, -70, -46, -53, -63, -46, -87, -98, -47, -10, -51, -46, -65, -98, -46, -6, -17, -46, -65, -105}, I1I.IL1Iii.IL1Iii(new byte[]{15, 7, 84, 87, 5, 81}, "82bcc3")));
            I1I.I1I.ILil.LlLI1.m87IL().I1I(iIilII1.this.f75LlLLL).ILL(iIilII1.this.f75LlLLL, new IL1Iii());
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$I丨iL, reason: invalid class name */
    public class IiL implements IBinder.DeathRecipient {
        public IiL() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            try {
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-115, -26, -1, -123, -88, -101, -115, -35, -2, -124, -100, -68, -125, -2, -24, -122, -66, -106, -126, -39, -10, -123, -87, -88, -127, -35, -60, -122, -69, -128}, I1I.IL1Iii.IL1Iii(new byte[]{1, 0, 0, 2, 13, 81}, "dbea9f")));
                try {
                    iIilII1.this.m195Ll1();
                    I1I.I1I.p000IL.lIlii.m316iIL(false, 8);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    public class Lil implements I1I.Ilil.Ilil.IL1Iii.IiL {
        public Lil() {
        }

        @Override // I1I.Ilil.Ilil.IL1Iii.IiL
        public void IL1Iii(com.nx.uiauto.accessibility.AccessibilityService accessibilityService) {
            try {
                if (iIilII1.this.f74L11I == null || iIilII1.this.f74L11I.m64Ll1() == null) {
                    return;
                }
                iIilII1.this.f74L11I.m64Ll1().mo21lLi1LL(-3);
            } catch (Exception unused) {
            }
        }

        @Override // I1I.Ilil.Ilil.IL1Iii.IiL
        public void ILil(com.nx.uiauto.accessibility.AccessibilityService accessibilityService) {
            try {
                if (iIilII1.this.f74L11I == null || iIilII1.this.f74L11I.m64Ll1() == null) {
                    return;
                }
                iIilII1.this.f74L11I.m64Ll1().mo21lLi1LL(-2);
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    public class LlLI1 implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2312ILil;

        public LlLI1(iIilII1 iiilii1, int i) {
            this.f2312ILil = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2312ILil == 1) {
                I1I.I1I.p000IL.LlLI1.ILil(I1I.I1I.p000IL.lIlii.LL1IL());
            } else {
                I1I.I1I.p000IL.LlLI1.IL1Iii(I1I.I1I.p000IL.lIlii.LL1IL());
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$Ll丨1, reason: invalid class name */
    public class Ll1 implements LlLLL {
        public Ll1(iIilII1 iiilii1) {
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void IL1Iii() {
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void ILil() {
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements LlLLL {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f2313I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f2314IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ C1 f2315ILil;

        public L11I(Context context, C1 c1, String str) {
            this.f2314IL1Iii = context;
            this.f2315ILil = c1;
            this.f2313I1I = str;
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void IL1Iii() {
            I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-35, -123, -12, -48, -15, -17, -33, -126, -14, -48, -1, -2, -35, -74, -20, -33, -60, -23}, I1I.IL1Iii.IL1Iii(new byte[]{8, 91, 84, 7, 3, 86}, "0b51a7")));
            I1I.I1I.p000IL.lIlii.m316iIL(false, 0);
        }

        @Override // I1I.I1I.ILil.LlLLL
        public void ILil() {
            iIilII1.this.m161(this.f2314IL1Iii, this.f2315ILil, this.f2313I1I);
        }
    }

    /* compiled from: ScriptEngine.java */
    public class iIi1 implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f2316I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2317ILil;

        public iIi1(String str, int i) {
            this.f2317ILil = str;
            this.f2316I1I = i;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            long j;
            try {
                j = new JSONObject(this.f2317ILil).getLong(I1I.IL1Iii.IL1Iii(new byte[]{21, 85, 22, 83, 126, 6}, I1I.IL1Iii.IL1Iii(new byte[]{80, 87, 0, 13, 83, 3}, "1ce5da")));
            } catch (Exception unused) {
                j = 0;
            }
            iIilII1.this.lL(this.f2316I1I, j);
        }
    }

    /* compiled from: ScriptEngine.java */
    public class iIlLiL implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f2318I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2319ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f90IL;

        public iIlLiL(String str, int i, int i2) {
            this.f2319ILil = str;
            this.f2318I1I = i;
            this.f90IL = i2;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, InterruptedException {
            long j;
            boolean zM148iILilI;
            try {
                j = new JSONObject(this.f2319ILil).getLong(I1I.IL1Iii.IL1Iii(new byte[]{23, 81, 74, 89, 127, 92}, I1I.IL1Iii.IL1Iii(new byte[]{90, 81, 10, 5, 83, 11}, "9a37e3")));
            } catch (Exception unused) {
                j = 0;
            }
            int i = this.f2318I1I;
            if (i <= 1) {
                zM148iILilI = iIilII1.this.m149iiIIi11(i == 1);
            } else {
                zM148iILilI = iIilII1.this.m148iILilI();
            }
            Bundle bundle = new Bundle();
            bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{80, 95, 1}, I1I.IL1Iii.IL1Iii(new byte[]{3, 86, 3, 5, 9, 0}, "0df210")), this.f90IL);
            if (zM148iILilI) {
                bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{23, 87, 71}, I1I.IL1Iii.IL1Iii(new byte[]{83, 80, 86, 87, 9, 86}, "6bef0c")), 1);
            } else {
                bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{70, 3, 69}, I1I.IL1Iii.IL1Iii(new byte[]{6, 3, 8, 4, 89, 3}, "2e9681")), 0);
            }
            try {
                iIilII1.this.f2297Ilil.m35l(this.f90IL, j, bundle);
            } catch (Exception unused2) {
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements IBinder.DeathRecipient {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ BinderContainer f2321IL1Iii;

        public iILLL1(BinderContainer binderContainer) {
            this.f2321IL1Iii = binderContainer;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f2321IL1Iii.binder.unlinkToDeath(this, 0);
            iIilII1.this.f76iILLL1 = null;
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$lIi丨I, reason: invalid class name */
    public class lIiI implements L1l.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f2323IL1Iii;

        public lIiI(Context context) {
            this.f2323IL1Iii = context;
        }

        @Override // I1I.I1I.ILil.L1l.IL1Iii
        public void IL1Iii() {
            iIilII1.this.m142LlIl(this.f2323IL1Iii);
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$lI丨lii, reason: invalid class name */
    public class lIlii implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f2325I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f2326ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ int f91IL;

        public lIlii(int i, String str, int i2) {
            this.f2326ILil = i;
            this.f2325I1I = str;
            this.f91IL = i2;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, InterruptedException {
            int i = this.f2326ILil;
            if (i == 43) {
                iIilII1.this.I1IILIIL(i, this.f2325I1I, this.f91IL, true);
            } else {
                iIilII1.this.I1IILIIL(i, this.f2325I1I, this.f91IL, false);
            }
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements Callable<String> {
        public llL1ii(iIilII1 iiilii1) {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            return I1I.IL1Iii.IL1Iii(new byte[]{88, 82}, I1I.IL1Iii.IL1Iii(new byte[]{5, 14, 10, 93, 8, 4}, "278e04"));
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements IBinder.DeathRecipient {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ BinderContainer f2328IL1Iii;

        public lLi1LL(BinderContainer binderContainer) {
            this.f2328IL1Iii = binderContainer;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f2328IL1Iii.binder.unlinkToDeath(this, 0);
            iIilII1.this.f81lLi1LL = null;
        }
    }

    /* compiled from: ScriptEngine.java */
    /* renamed from: I1I.I1I.ILil.iIilII1$丨il, reason: invalid class name and case insensitive filesystem */
    public class RunnableC0088il implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ C1 f2330I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Context f2331ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ String f92IL;

        /* compiled from: ScriptEngine.java */
        /* renamed from: I1I.I1I.ILil.iIilII1$丨il$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0088il runnableC0088il = RunnableC0088il.this;
                iIilII1.this.m151ill(runnableC0088il.f2331ILil, runnableC0088il.f2330I1I, runnableC0088il.f92IL);
            }
        }

        public RunnableC0088il(Context context, C1 c1, String str) {
            this.f2331ILil = context;
            this.f2330I1I = c1;
            this.f92IL = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!I1I.I1I.I1I.I1I.Ilil(this.f2331ILil).I1I(false)) {
                I1I.I1I.p000IL.lIlii.m316iIL(false, 2);
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-121, -91, -106, -46, -77, -53, -121, -67, -92, -46, -98, -24, -121, -71, -81, -46, -99, -46, -118, -127, -100}, I1I.IL1Iii.IL1Iii(new byte[]{80, 83, 12, 6, 12, 7}, "2f515d")));
                return;
            }
            if (I1I.I1I.p000IL.lIlii.Lli(this.f2331ILil) && (this.f2330I1I instanceof lliiI1)) {
                I1I.I1I.p000IL.lIlii.m316iIL(true, 0);
                if (iIilII1.this.m156li11(this.f2331ILil, this.f92IL)) {
                    Native.chmod(this.f92IL);
                    if (TextUtils.isEmpty(this.f2330I1I.Ilil(3, 0, 0, this.f92IL))) {
                        I1I.I1I.p000IL.lIlii.m316iIL(false, 4);
                        I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-46, -88, -98, -127, -17, -50, -46, -80, -84, -127, -62, -19, -46, -76, -89, -127, -63, -41, -33, -116, -108, 85}, I1I.IL1Iii.IL1Iii(new byte[]{14, 11, 4, 2, 85, 82}, "935f04")));
                        return;
                    }
                    return;
                }
                return;
            }
            C1 c1 = this.f2330I1I;
            if ((c1 instanceof lliiI1) && TextUtils.isEmpty(c1.Ilil(13, 0, 0, BuildConfig.FLAVOR))) {
                I1I.I1I.p000IL.lIlii.m316iIL(false, 5);
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-35, -95, -104, -128, -69, -112, -35, -71, -86, -128, -106, -77, -35, -67, -95, -128, -107, -119, -48, -123, -110, 87}, I1I.IL1Iii.IL1Iii(new byte[]{93, 85, 83, 3, 8, 91}, "eddf9c")));
                return;
            }
            if (iIilII1.this.f84l == null) {
                iIilII1.this.f84l = new Handler(this.f2331ILil.getMainLooper());
            }
            if (iIilII1.this.f84l != null) {
                iIilII1.this.f84l.post(new IL1Iii());
            }
        }
    }

    public static iIilII1 LLL() {
        return LL1IL;
    }

    public final void I1(String str) throws Throwable {
        Throwable th;
        StringBuilder sb;
        String strIL1Iii;
        IOException iOException;
        PrintStream printStream;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                if (this.f80llL1ii != null) {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(this.f80llL1ii, true));
                    try {
                        bufferedWriter2.write(str);
                        bufferedWriter2.newLine();
                        bufferedWriter = bufferedWriter2;
                    } catch (Exception e) {
                        e = e;
                        bufferedWriter = bufferedWriter2;
                        System.err.println(I1I.IL1Iii.IL1Iii(new byte[]{119, 19, 22, 94, 23, 22, 69, 19, 13, 69, 12, 88, 85, 65, 16, 94, 69, 90, 93, 6, 68, 87, 12, 90, 87, 91, 68}, I1I.IL1Iii.IL1Iii(new byte[]{3, 0, 83, 82, 83, 14}, "1a7c68")) + e.getMessage());
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                                return;
                            } catch (IOException e2) {
                                iOException = e2;
                                printStream = System.err;
                                sb = new StringBuilder();
                                strIL1Iii = I1I.IL1Iii.IL1Iii(new byte[]{38, 64, 23, 11, 67, 20, 0, 94, 10, 23, 88, 90, 4, 18, 9, 11, 86, 20, 5, 91, 9, 1, 11, 20}, I1I.IL1Iii.IL1Iii(new byte[]{87, 4, 81, 0, 84, 81}, "464dee"));
                                sb.append(strIL1Iii);
                                sb.append(iOException.getMessage());
                                printStream.println(sb.toString());
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter == null) {
                            throw th;
                        }
                        try {
                            bufferedWriter.close();
                            throw th;
                        } catch (IOException e3) {
                            System.err.println(I1I.IL1Iii.IL1Iii(new byte[]{124, 68, 20, 12, 64, 66, 90, 90, 9, 16, 91, 12, 94, 22, 10, 12, 85, 66, 95, 95, 10, 6, 8, 66}, I1I.IL1Iii.IL1Iii(new byte[]{13, 5, 2, 86, 3, 85}, "43d517")) + e3.getMessage());
                            throw th;
                        }
                    }
                }
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e4) {
                        iOException = e4;
                        printStream = System.err;
                        sb = new StringBuilder();
                        strIL1Iii = I1I.IL1Iii.IL1Iii(new byte[]{38, 16, 22, 94, 66, 66, 0, 14, 11, 66, 89, 12, 4, 66, 8, 94, 87, 66, 5, 11, 8, 84, 10, 66}, I1I.IL1Iii.IL1Iii(new byte[]{87, 86, 83, 84, 8, 3}, "447e8a"));
                        sb.append(strIL1Iii);
                        sb.append(iOException.getMessage());
                        printStream.println(sb.toString());
                    }
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean I1IILIIL(int r18, java.lang.String r19, int r20, boolean r21) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.iIilII1.I1IILIIL(int, java.lang.String, int, boolean):boolean");
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean m134I1L11L() {
        return this.f72IiL != null;
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String m135IIiI(String str, int i) {
        try {
            C1 c1 = this.llliI;
            if (c1 == null || !(c1 instanceof lliiI1)) {
                return null;
            }
            return c1.Ilil(11, 7, i, str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // I1I.I1I.ILil.lIiI.I1I
    public byte[] IL1Iii(int i) throws IOException {
        if (i == 1) {
            String strILL = this.f74L11I.ILL();
            if (strILL != null) {
                return strILL.getBytes();
            }
            return null;
        }
        if (i == 2) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    C0009 c0009ILL = ILLIi.m38lLi1LL().ILL();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(c0009ILL);
                    objectOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException e) {
                    e.printStackTrace();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    @Override // I1I.I1I.ILil.C1
    public void ILL(Context context, LlLLL llLLL) {
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m136ILLIi(Context context) {
        this.f75LlLLL = context;
        this.f74L11I = L1iI1.m62lIiI();
        this.ILL = i11i.ILL();
        this.f74L11I.m63ILl(context, new lIiI(context));
        this.f70ILl = new I1I.I1I.ILil.ILil(context);
        this.f73Ll1 = new I1I.I1I.ILil.lIiI(this);
        try {
            File file = new File(context.getFilesDir(), I1I.IL1Iii.IL1Iii(new byte[]{90, 85, 7, 86, 87, 22, 91, 89, 20, 84, 86}, I1I.IL1Iii.IL1Iii(new byte[]{4, 15, 0, 2, 86, 6}, "77f3dc")));
            Point pointM291IIi = I1I.I1I.p000IL.lIlii.m291IIi(context);
            SharedMem sharedMem = new SharedMem(file.getAbsolutePath(), pointM291IIi.x * pointM291IIi.y * 5);
            this.LlLI1 = sharedMem;
            sharedMem.m2709IL();
        } catch (Exception unused) {
        }
        com.nx.uiauto.accessibility.AccessibilityService.IL1Iii(0, new C0087ILl());
        com.nx.uiauto.accessibility.AccessibilityService.m2725IiL(new Lil());
        LL(context);
        this.f77lIiI = new I1I.I1I.ILil.IL1Iii(this.f74L11I.m64Ll1());
    }

    @Override // I1I.I1I.ILil.C1
    public String Ilil(int i, int i2, int i3, String str) {
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill != null) {
                return ill.I11L(i, i2, i3, str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public void m137I() {
        try {
            if (this.llliI != null) {
                Log.i(I1I.IL1Iii.IL1Iii(new byte[]{45, 108}, I1I.IL1Iii.IL1Iii(new byte[]{85, 80, 82, 12, 2, 87}, "6dd5db")), I1I.IL1Iii.IL1Iii(new byte[]{88, 88, 23, 65, 11, 20, 69, 4, 17, 65, 11, 9, 4, 17, 11, 71, 89, 89}, I1I.IL1Iii.IL1Iii(new byte[]{93, 0, 0, 7, 81, 84}, "8ed250")));
                this.llliI.Ilil(22, 0, 0, BuildConfig.FLAVOR);
            }
        } catch (Exception unused) {
        }
        try {
            INXCoreNative iNXCoreNative = this.f81lLi1LL;
            if (iNXCoreNative != null && iNXCoreNative.asBinder() != null && this.f81lLi1LL.asBinder().isBinderAlive()) {
                this.f81lLi1LL.sendCmd(1, 0, 0, BuildConfig.FLAVOR);
            }
        } catch (Exception unused2) {
        }
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill != null) {
                ill.iIlLiL(4);
            }
        } catch (Exception unused3) {
        }
        try {
            C1 c1 = this.llliI;
            if (c1 != null && (c1 instanceof lliiI1)) {
                c1.Ilil(4, 0, 0, BuildConfig.FLAVOR);
            }
        } catch (Exception unused4) {
        }
        m160iILLl();
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final void m138IIi(INXCoreNative iNXCoreNative) {
        if (iNXCoreNative != null) {
            try {
                if (iNXCoreNative.asBinder().isBinderAlive()) {
                    iNXCoreNative.sendCmd(1, 0, 0, BuildConfig.FLAVOR);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // I1I.I1I.ILil.C1
    /* renamed from: I丨L */
    public void mo10IL(Context context, Bundle bundle) {
        synchronized (this.f71IL) {
            this.f2297Ilil = new I1I.I1I.ILil.ILL(this, bundle, new IiL());
            m141LIll();
            Liil1L1l(context);
        }
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public String m139L11(int i) throws InterruptedException {
        lliiI1 lliii1 = (lliiI1) I1I.I1I.ILil.LlLI1.m87IL().Ilil();
        if (!I1I.I1I.p000IL.lIlii.m298LIIlL(this.f75LlLLL) || lliii1 == null || !lliii1.m204lIlii()) {
            L1iI1 l1iI1 = this.f74L11I;
            if (l1iI1 == null) {
                return null;
            }
            this.Lil = true;
            try {
                l1iI1.setMode(i);
                return this.f74L11I.ILL();
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            INXCoreNative iNXCoreNative = this.f76iILLL1;
            if (iNXCoreNative != null && iNXCoreNative.asBinder() != null && this.f76iILLL1.asBinder().isBinderAlive()) {
                if (iIilII1()) {
                    this.f82il.setMode(i);
                    return I1I.I1I.p000IL.lIlii.m335iLl(this.f82il.obtainXml());
                }
                InterfaceC0093LLlI1 interfaceC0093LLlI1ObtainUiSelectorProxy = this.f76iILLL1.obtainUiSelectorProxy(1);
                this.f82il = interfaceC0093LLlI1ObtainUiSelectorProxy;
                interfaceC0093LLlI1ObtainUiSelectorProxy.setMode(i);
                return I1I.I1I.p000IL.lIlii.m335iLl(this.f82il.obtainXml());
            }
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{119, 97}, I1I.IL1Iii.IL1Iii(new byte[]{0, 91, 14, 84, 82, 10}, "9b91f8")), I1I.IL1Iii.IL1Iii(new byte[]{95, 89, 64, 16, 89, 23, 22, 68, 82, 17, 76, 10, 15, 5, 71, 11, 74, 88, 95}, I1I.IL1Iii.IL1Iii(new byte[]{87, 1, 2, 87, 9, 85}, "5e1310")));
            lliii1.Ilil(21, 0, 0, BuildConfig.FLAVOR);
            for (int i2 = 0; i2 < 10; i2++) {
                INXCoreNative iNXCoreNative2 = this.f76iILLL1;
                if (iNXCoreNative2 != null && iNXCoreNative2.asBinder() != null && this.f76iILLL1.asBinder().isBinderAlive()) {
                    break;
                }
                Thread.sleep(1000L);
            }
            if (iIilII1()) {
                this.f82il.setMode(i);
                return I1I.I1I.p000IL.lIlii.m335iLl(this.f82il.obtainXml());
            }
            InterfaceC0093LLlI1 interfaceC0093LLlI1ObtainUiSelectorProxy2 = this.f76iILLL1.obtainUiSelectorProxy(1);
            this.f82il = interfaceC0093LLlI1ObtainUiSelectorProxy2;
            interfaceC0093LLlI1ObtainUiSelectorProxy2.setMode(i);
            return I1I.I1I.p000IL.lIlii.m335iLl(this.f82il.obtainXml());
        } catch (Exception unused2) {
            return BuildConfig.FLAVOR;
        }
    }

    public boolean L1iI1() {
        String strIIlLiL;
        try {
            if (this.f2297Ilil.m32lLi1LL() && (strIIlLiL = this.f2297Ilil.iIlLiL(25)) != null) {
                if (strIIlLiL.equals(I1I.IL1Iii.IL1Iii(new byte[]{84}, I1I.IL1Iii.IL1Iii(new byte[]{83, 90, 3, 80, 90, 0}, "6bb48b")))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public boolean LI11() {
        String strIIlLiL;
        try {
            if (this.f2297Ilil.m32lLi1LL() && (strIIlLiL = this.f2297Ilil.iIlLiL(16)) != null) {
                if (strIIlLiL.equals(I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{87, 84, 2, 90, 1, 81}, "b22b4f")))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public byte[] m140LIl(int i, int i2) throws Throwable {
        Bitmap bitmapM150ili11 = m150ili11(i, i2);
        if (bitmapM150ili11 != null) {
            return I1I.I1I.p000IL.lIlii.m374Lii(bitmapM150ili11, i, i2);
        }
        return null;
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m141LIll() {
        this.f83lL = true;
    }

    public void LL(Context context) {
        if (this.f83lL) {
            I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-121, -6, -24, -121, -69, -105, -124, -18, -8, -121, -106, -67, -124, -22, -13}, I1I.IL1Iii.IL1Iii(new byte[]{2, 87, 4, 83, 80, 80}, "c1a1af")));
        } else {
            I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-113, -76, -17, -123, -92, -128, -128, -112, -30, -123, -121, -69, -128, -81, -17, -122, -72, -111, -128, -85, -51, -122, -94, -106, -114, -116, -14, -117, -109, -68}, I1I.IL1Iii.IL1Iii(new byte[]{4, 0, 82, 90, 87, 1}, "b309e1")));
        }
        if (this.llliI == null) {
            this.llliI = I1I.I1I.ILil.LlLI1.m87IL().I1I(context);
        }
        C1 c1 = this.llliI;
        if (c1 != null) {
            if (!(c1 instanceof lliiI1)) {
                if (c1 instanceof I1I.I1I.ILil.IL) {
                    this.f83lL = false;
                    ((I1I.I1I.ILil.IL) c1).LlLI1();
                    return;
                }
                return;
            }
            this.f83lL = false;
            I1I.I1I.p000IL.IiL.I1I(I1I.IL1Iii.IL1Iii(new byte[]{119, 57}, I1I.IL1Iii.IL1Iii(new byte[]{14, 87, 84, 95, 86, 80}, "76a9ba")), I1I.IL1Iii.IL1Iii(new byte[]{65, 0, 90, 13, 91, 17, 18, 68, 18}, I1I.IL1Iii.IL1Iii(new byte[]{87, 84, 3, 2, 2, 81}, "d10a04")));
            lliiI1 lliii1 = (lliiI1) this.llliI;
            if (lliii1.m204lIlii()) {
                return;
            }
            lliii1.ILL(context, new Ll1(this));
        }
    }

    public synchronized void LiL1(Bundle bundle) {
        IBinder iBinder;
        try {
            bundle.setClassLoader(BinderContainer.class.getClassLoader());
            BinderContainer binderContainer = (BinderContainer) bundle.getParcelable(I1I.I1I.ILil.Ll1.f2274IL1Iii);
            if (binderContainer != null && (iBinder = binderContainer.binder) != null && iBinder.pingBinder()) {
                INXCoreNative iNXCoreNative = this.f76iILLL1;
                this.f76iILLL1 = INXCoreNative.Stub.asInterface(binderContainer.binder);
                if (iNXCoreNative != null) {
                    m138IIi(iNXCoreNative);
                }
                INXCoreNative iNXCoreNative2 = this.f76iILLL1;
                if (iNXCoreNative2 != null) {
                    try {
                        if (iNXCoreNative2.asBinder().isBinderAlive()) {
                            this.f76iILLL1.sendCmd(21, 0, 0, BuildConfig.FLAVOR);
                            Point pointILI1Ll = I1I.I1I.p000IL.lIlii.ILI1Ll();
                            if (pointILI1Ll != null) {
                                this.f76iILLL1.sendCmd(24, pointILI1Ll.x, pointILI1Ll.y, BuildConfig.FLAVOR);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                binderContainer.binder.linkToDeath(new iILLL1(binderContainer), 0);
            }
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{44, 57}, I1I.IL1Iii.IL1Iii(new byte[]{81, 7, 1, 10, 82, 85}, "3f1334")), I1I.IL1Iii.IL1Iii(new byte[]{83, 93, 87, 23, 71, 67, 69, 81, 77, 68, 86, 67, 66, 15, 7}, I1I.IL1Iii.IL1Iii(new byte[]{0, 11, 14, 85, 5, 1}, "097160")) + e.toString());
        }
    }

    public final void Liil1L1l(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainService.class);
        intent.setFlags(Videoio.CAP_INTELPERC_IMAGE_GENERATOR);
        intent.putExtra(I1I.IL1Iii.IL1Iii(new byte[]{85, 7, 64, 11, 90, 90}, I1I.IL1Iii.IL1Iii(new byte[]{12, 92, 85, 81, 83, 87}, "88a3fc")), I1I.IL1Iii.IL1Iii(new byte[]{18, 6, 75, 90, 65, 16}, I1I.IL1Iii.IL1Iii(new byte[]{87, 82, 92, 82, 82, 0}, "67eacd")));
        context.startService(intent);
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public final void m142LlIl(Context context) {
        C1 c1Ilil;
        if (this.Lil) {
            this.Lil = false;
            if (I1I.I1I.p000IL.lIlii.Ilil() || (c1Ilil = I1I.I1I.ILil.LlLI1.m87IL().Ilil()) == null || !(c1Ilil instanceof lliiI1)) {
                return;
            }
            try {
                ((lliiI1) c1Ilil).Ilil(11, 19, 1, context.getPackageName() + I1I.IL1Iii.IL1Iii(new byte[]{74}, I1I.IL1Iii.IL1Iii(new byte[]{0, 7, 93, 84, 0, 85}, "efd2d0")) + com.nx.uiauto.accessibility.AccessibilityService.class.getName());
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m143LlLiLL() {
        Point pointILI1Ll;
        try {
            INXCoreNative iNXCoreNative = this.f76iILLL1;
            if (iNXCoreNative != null && iNXCoreNative.asBinder().isBinderAlive()) {
                this.f76iILLL1.sendCmd(21, 0, 0, BuildConfig.FLAVOR);
                Point pointILI1Ll2 = I1I.I1I.p000IL.lIlii.ILI1Ll();
                if (pointILI1Ll2 != null) {
                    this.f76iILLL1.sendCmd(24, pointILI1Ll2.x, pointILI1Ll2.y, BuildConfig.FLAVOR);
                }
            }
        } catch (Exception unused) {
        }
        try {
            if (this.f2297Ilil == null || (pointILI1Ll = I1I.I1I.p000IL.lIlii.ILI1Ll()) == null) {
                return;
            }
            this.f2297Ilil.I11L(24, pointILI1Ll.x, pointILI1Ll.y, BuildConfig.FLAVOR);
        } catch (Exception unused2) {
        }
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public boolean m144L1l() {
        String strIIlLiL;
        try {
            if (this.f2297Ilil.m32lLi1LL() && (strIIlLiL = this.f2297Ilil.iIlLiL(17)) != null) {
                if (strIIlLiL.equals(I1I.IL1Iii.IL1Iii(new byte[]{82}, I1I.IL1Iii.IL1Iii(new byte[]{84, 5, 6, 9, 12, 8}, "74d050")))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public boolean i1() {
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill != null) {
                if (ill.iIlLiL(5).compareTo(I1I.IL1Iii.IL1Iii(new byte[]{17, 16, 17, 83}, I1I.IL1Iii.IL1Iii(new byte[]{1, 85, 85, 15, 81, 93}, "d71959"))) == 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public String iI(int i) {
        if (m153l1IIi1(true)) {
            return m139L11(i);
        }
        return null;
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public final boolean m145iI1iI(String str, String str2) {
        return this.f75LlLLL.getPackageManager().getActivityInfo(new ComponentName(str, str2), 0) != null;
    }

    public final boolean iIilII1() {
        try {
            InterfaceC0093LLlI1 interfaceC0093LLlI1 = this.f82il;
            if (interfaceC0093LLlI1 == null || interfaceC0093LLlI1.asBinder() == null) {
                return false;
            }
            return this.f82il.asBinder().isBinderAlive();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public final void m146iIl1il() {
        InterfaceC0090lIII interfaceC0090lIII;
        INXCoreNative iNXCoreNative = this.f81lLi1LL;
        if (iNXCoreNative == null || (interfaceC0090lIII = this.f851) == null) {
            return;
        }
        try {
            interfaceC0090lIII.ILil(iNXCoreNative);
        } catch (Exception unused) {
        }
    }

    /* renamed from: iI丨1LI, reason: contains not printable characters */
    public void m147iI1LI() {
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill != null) {
                ill.llliI(4, 0, 0, BuildConfig.FLAVOR);
                return;
            }
        } catch (Exception unused) {
        }
        try {
            InterfaceC0090lIII interfaceC0090lIII = this.f851;
            if (interfaceC0090lIII != null) {
                interfaceC0090lIII.mo193il(12);
            }
        } catch (Exception unused2) {
        }
        try {
            C1 c1 = this.llliI;
            if (c1 != null) {
                c1.Ilil(4, 0, 0, BuildConfig.FLAVOR);
            }
        } catch (Exception unused3) {
        }
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final boolean m148iILilI() {
        C1 c1ILil = I1I.I1I.ILil.LlLI1.m87IL().ILil();
        if (c1ILil == null || !(c1ILil instanceof I11li1)) {
            return false;
        }
        if (m134I1L11L()) {
            return true;
        }
        return ((I11li1) c1ILil).m9ILl(this.f75LlLLL, true);
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public final boolean m149iiIIi11(boolean z) throws InterruptedException {
        C1 c1Ilil = I1I.I1I.ILil.LlLI1.m87IL().Ilil();
        if (c1Ilil == null || !(c1Ilil instanceof lliiI1) || !((lliiI1) c1Ilil).m204lIlii()) {
            if (c1Ilil != null) {
                if (!I1I.I1I.p000IL.lIlii.Ilil() && z) {
                    return ((I11li1) I1I.I1I.ILil.LlLI1.m87IL().ILil()).m11lIiI(this.f75LlLLL, true);
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
        if (I1I.I1I.p000IL.lIlii.Ilil()) {
            ((lliiI1) c1Ilil).Ilil(11, 19, 0, this.f75LlLLL.getPackageName() + I1I.IL1Iii.IL1Iii(new byte[]{77}, I1I.IL1Iii.IL1Iii(new byte[]{90, 13, 84, 80, 81, 4}, "88f4a5")) + com.nx.uiauto.accessibility.AccessibilityService.class.getName());
            return true;
        }
        if (!z) {
            return true;
        }
        ((lliiI1) c1Ilil).Ilil(11, 19, 1, this.f75LlLLL.getPackageName() + I1I.IL1Iii.IL1Iii(new byte[]{28}, I1I.IL1Iii.IL1Iii(new byte[]{80, 85, 3, 86, 12, 14}, "c7b287")) + com.nx.uiauto.accessibility.AccessibilityService.class.getName());
        for (int i = 0; i < 10; i++) {
            if (I1I.I1I.p000IL.lIlii.Ilil()) {
                return true;
            }
            Thread.sleep(500L);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139 A[EXC_TOP_SPLITTER, PHI: r3 r4
  0x0139: PHI (r3v9 com.main.engine.SharedMem) = (r3v8 com.main.engine.SharedMem), (r3v12 com.main.engine.SharedMem) binds: [B:30:0x0171, B:21:0x0137] A[DONT_GENERATE, DONT_INLINE]
  0x0139: PHI (r4v3 android.graphics.Bitmap) = (r4v2 android.graphics.Bitmap), (r4v6 android.graphics.Bitmap) binds: [B:30:0x0171, B:21:0x0137] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: ili丨11, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap m150ili11(int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.iIilII1.m150ili11(int, int):android.graphics.Bitmap");
    }

    public void ill1LI1l(Intent intent) {
        this.f72IiL = intent;
        try {
            ILLIi.m38lLi1LL().m45llL1ii(intent);
            InterfaceC0090lIII interfaceC0090lIII = this.f851;
            if (interfaceC0090lIII == null || interfaceC0090lIII.asBinder() == null || !this.f851.asBinder().isBinderAlive()) {
                return;
            }
            this.f851.mo191IiL(this.f72IiL);
        } catch (Exception unused) {
        }
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final void m151ill(Context context, C1 c1, String str) {
        this.f78lIII = new ILL(c1, str, context);
        context.bindService(new Intent(context, (Class<?>) NativeService.class), this.f78lIII, 3);
    }

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m152i1I1I1l(Context context, String str) {
        this.Lil = true;
        C1 c1I1I = I1I.I1I.ILil.LlLI1.m87IL().I1I(context);
        if (c1I1I != null) {
            this.f80llL1ii = I1I.I1I.p000IL.lIlii.m367l(context);
            c1I1I.Ilil(6, 0, 0, BuildConfig.FLAVOR);
            this.llliI = c1I1I;
            c1I1I.ILL(context, new L11I(context, c1I1I, str));
        }
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m153l1IIi1(boolean z) {
        lliiI1 lliii1 = (lliiI1) I1I.I1I.ILil.LlLI1.m87IL().Ilil();
        if (lliii1 != null && lliii1.m204lIlii()) {
            return true;
        }
        I1I.I1I.ILil.IL il = (I1I.I1I.ILil.IL) I1I.I1I.ILil.LlLI1.m87IL().IL1Iii();
        if (il != null && il.LlLI1() && this.f72IiL != null) {
            return true;
        }
        if (I1I.I1I.p000IL.lIlii.m328ili11(this.f75LlLLL) != LlLI1.IL1Iii.HANDLE) {
            I1I.I1I.p000IL.lIlii.LIlIlIL(new IL());
            return false;
        }
        I11li1 i11li1 = (I11li1) I1I.I1I.ILil.LlLI1.m87IL().ILil();
        if (z) {
            if (z) {
                if (I1I.I1I.p000IL.lIlii.Ilil()) {
                    return true;
                }
                i11li1.m11lIiI(this.f75LlLLL, false);
            }
        } else {
            if (this.f72IiL != null) {
                return true;
            }
            i11li1.m9ILl(this.f75LlLLL, false);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x03e0, code lost:
    
        r8 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l1Lll(I1I.I1I.IL1Iii.IL1Iii r31, boolean r32) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.iIilII1.l1Lll(I1I.I1I.IL1Iii.IL1Iii, boolean):boolean");
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m154lIIiIlL(Bundle bundle) throws RemoteException {
        IBinder iBinder;
        try {
            bundle.setClassLoader(BinderContainer.class.getClassLoader());
            BinderContainer binderContainer = (BinderContainer) bundle.getParcelable(I1I.I1I.ILil.Ll1.f2274IL1Iii);
            if (binderContainer == null || (iBinder = binderContainer.binder) == null || !iBinder.pingBinder()) {
                return;
            }
            this.f81lLi1LL = INXCoreNative.Stub.asInterface(binderContainer.binder);
            binderContainer.binder.linkToDeath(new lLi1LL(binderContainer), 0);
            m146iIl1il();
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{123, 61}, I1I.IL1Iii.IL1Iii(new byte[]{83, 81, 2, 2, 84, 1}, "f4d70d")), I1I.IL1Iii.IL1Iii(new byte[]{82, 94, 89, 23, 76, 75, 68, 82, 67, 68, 93, 75, 67, 12, 9}, I1I.IL1Iii.IL1Iii(new byte[]{5, 3, 14, 82, 94, 93}, "4296fd")) + e.toString());
        }
    }

    public final void lL(int i, long j) {
        L1iI1 l1iI1 = this.f74L11I;
        try {
            this.f2297Ilil.m35l(45, j, l1iI1 != null ? l1iI1.obtainXml() : null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m155lliiI1(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainService.class);
        intent.setFlags(Videoio.CAP_INTELPERC_IMAGE_GENERATOR);
        intent.putExtra(I1I.IL1Iii.IL1Iii(new byte[]{89, 83, 21, 89, 88, 94}, I1I.IL1Iii.IL1Iii(new byte[]{10, 81, 5, 86, 15, 6}, "2adf86")), I1I.IL1Iii.IL1Iii(new byte[]{0, 29, 93, 16}, I1I.IL1Iii.IL1Iii(new byte[]{3, 82, 2, 86, 84, 3}, "f762c7")));
        context.startService(intent);
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public synchronized boolean m156li11(Context context, String str) {
        long jILil = I1I.I1I.ILil.llL1ii.IL1Iii().ILil(context);
        if (jILil != 0 && jILil == this.iIlLiL) {
            return true;
        }
        File fileM182IiL = l1IIi1.I1I().m182IiL();
        try {
            if (fileM182IiL.exists()) {
                I1I.I1I.p000IL.lIlii.m310Ll1(fileM182IiL);
            }
        } catch (Exception unused) {
        }
        if (!fileM182IiL.exists()) {
            fileM182IiL.mkdirs();
        }
        try {
            if (Native.unZip(str, fileM182IiL.getAbsolutePath()) != 0) {
                throw new Exception(I1I.IL1Iii.IL1Iii(new byte[]{71, 10, 27, 94, 67, 21}, I1I.IL1Iii.IL1Iii(new byte[]{84, 6, 86, 15, 2, 1}, "fb7814")) + str + I1I.IL1Iii.IL1Iii(new byte[]{17, 5, 2, 89, 88, 3, 85}, I1I.IL1Iii.IL1Iii(new byte[]{8, 7, 5, 6, 86, 94}, "9df6b8")));
            }
            File file = new File(fileM182IiL, new JSONObject(I1I.I1I.p000IL.lIlii.l11(new File(fileM182IiL, I1I.IL1Iii.IL1Iii(new byte[]{0, 89, 16, 69, 31, 29, 15, 68, 11, 89}, I1I.IL1Iii.IL1Iii(new byte[]{92, 2, 7, 81, 87, 85}, "95cf1f"))))).getString(I1I.IL1Iii.IL1Iii(new byte[]{22, 6, 62, 85, 94, 64, 22, 28}, I1I.IL1Iii.IL1Iii(new byte[]{85, 4, 81, 3, 85, 12}, "1a03e8"))));
            if (Native.unZip(file.getAbsolutePath(), file.getParentFile().getAbsolutePath()) == 0) {
                this.iIlLiL = jILil;
                return true;
            }
            throw new Exception(I1I.IL1Iii.IL1Iii(new byte[]{67, 87, 24, 93, 18, 68, 68, 90, 66}, I1I.IL1Iii.IL1Iii(new byte[]{1, 1, 80, 81, 81, 82}, "782e36")) + str + I1I.IL1Iii.IL1Iii(new byte[]{95, 83, 12, 85, 3, 1}, I1I.IL1Iii.IL1Iii(new byte[]{13, 11, 85, 95, 82, 1}, "490f4d")));
        } catch (Exception e) {
            e.printStackTrace();
            I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-121, -103, -67, -48, -105, -25, -118, -77, -82, -34, -88, -50, -121, -117, -74, -35, -116, -38, 88}, I1I.IL1Iii.IL1Iii(new byte[]{84, 5, 5, 9, 85, 86}, "6211a4")) + e.toString());
            I1I.I1I.p000IL.lIlii.m316iIL(false, 3);
            return false;
        }
    }

    @Override // I1I.I1I.ILil.lIlii, android.app.INXCoreNative
    public llliI obtainAccessibityActionProxy() {
        return this.f70ILl;
    }

    @Override // I1I.I1I.ILil.lIlii, android.app.INXCoreNative
    public IAccessibServiceProxy obtainAccessibityService() {
        return this.f77lIiI;
    }

    @Override // I1I.I1I.ILil.lIlii, android.app.INXCoreNative
    public Bundle obtainData(int i) {
        C0009 c0009ILL;
        if (i != 1 || (c0009ILL = ILLIi.m38lLi1LL().ILL()) == null || this.LlLI1 == null) {
            return null;
        }
        int width = c0009ILL.getWidth();
        int height = c0009ILL.getHeight();
        int rowStride = c0009ILL.getRowStride();
        c0009ILL.copyPixelsToBuffer(this.LlLI1.I1I());
        Bundle bundle = new Bundle();
        bundle.putParcelable(I1I.IL1Iii.IL1Iii(new byte[]{89, 88, 2, 1, 6}, I1I.IL1Iii.IL1Iii(new byte[]{2, 80, 83, 94, 80, 12}, "2e0834")), this.LlLI1);
        bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{22, 15, 82, 70, 11}, I1I.IL1Iii.IL1Iii(new byte[]{86, 5, 14, 81, 83, 83}, "7c8c0d")), width);
        bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{91, 81, 8, 6, 81, 68}, I1I.IL1Iii.IL1Iii(new byte[]{3, 87, 86, 7, 13, 7}, "0c7f47")), height);
        bundle.putInt(I1I.IL1Iii.IL1Iii(new byte[]{69, 86, 21, 64, 23, 70, 94, 93, 7}, I1I.IL1Iii.IL1Iii(new byte[]{15, 91, 87, 86, 7, 4}, "8b5ed0")), rowStride);
        return bundle;
    }

    @Override // android.app.INXCoreNative
    public l obtainDataTask() {
        return this.f73Ll1;
    }

    @Override // android.app.INXCoreNative
    public INXCoreNative obtainScriptProxy(int i) throws RemoteException {
        if (i == 0) {
            return this.f81lLi1LL;
        }
        if (this.llliI == null && this.f75LlLLL != null) {
            this.llliI = I1I.I1I.ILil.LlLI1.m87IL().I1I(this.f75LlLLL);
        }
        C1 c1 = this.llliI;
        if (c1 == null) {
            return null;
        }
        if (c1 instanceof lliiI1) {
            lliiI1 lliii1 = (lliiI1) c1;
            if (!lliii1.m204lIlii()) {
                I1I.I1I.p000IL.lIlii.m299LII1(I1I.IL1Iii.IL1Iii(new byte[]{-47, -65, -21, -33, -12, -42, -48, -121, -10, -47, -61, -22, -34, -92, -21, -36, -24, -57}, I1I.IL1Iii.IL1Iii(new byte[]{1, 8, 80, 1, 0, 94}, "9068b8")));
                lliii1.ILL(this.f75LlLLL, new I1I(this));
            }
        }
        return ((INXCoreNative) this.llliI).obtainScriptProxy(1);
    }

    @Override // android.app.INXCoreNative
    public L111 obtainUiObjectProxy(int i) throws RemoteException {
        if (i != 1) {
            return this.ILL;
        }
        try {
            INXCoreNative iNXCoreNative = this.f76iILLL1;
            if (iNXCoreNative == null || !iNXCoreNative.asBinder().isBinderAlive()) {
                return null;
            }
            return this.f76iILLL1.obtainUiObjectProxy(0);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.INXCoreNative
    public InterfaceC0093LLlI1 obtainUiSelectorProxy(int i) throws RemoteException {
        if (i != 1) {
            return this.f74L11I;
        }
        try {
            INXCoreNative iNXCoreNative = this.f76iILLL1;
            if (iNXCoreNative == null || !iNXCoreNative.asBinder().isBinderAlive()) {
                return null;
            }
            return this.f76iILLL1.obtainUiSelectorProxy(0);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.INXCoreNative
    public String sendCmd(int i, int i2, int i3, String str) throws JSONException, InterruptedException, PendingIntent.CanceledException, RemoteException {
        boolean z;
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        String string = BuildConfig.FLAVOR;
        if (i == 8) {
            p043lLi1LL.ILil.IL1Iii.I1I.I1I().ILL(new IIi(99, str, BuildConfig.FLAVOR));
            return I1I.IL1Iii.IL1Iii(new byte[]{84}, I1I.IL1Iii.IL1Iii(new byte[]{4, 85, 6, 5, 0, 2}, "a0cd04"));
        }
        if (i != 11) {
            if (i != 10) {
                if (i == 14) {
                    try {
                        return I1I.I1I.p000IL.lIlii.LL1IL().getApplicationInfo().nativeLibraryDir;
                    } catch (Exception unused) {
                        return null;
                    }
                }
                if (i == 18) {
                    return Integer.toString(Process.myPid());
                }
                if (i == 2) {
                    return (String) new C0097il().ILil(new llL1ii(this));
                }
                if (i != 19) {
                    if (i == 20 && I1I.I1I.p000IL.lIlii.m298LIIlL(this.f75LlLLL)) {
                        return I1I.IL1Iii.IL1Iii(new byte[]{14, 14}, I1I.IL1Iii.IL1Iii(new byte[]{4, 7, 6, 85, 86, 95}, "ebc6ef"));
                    }
                    return null;
                }
                if (i2 == 37 || i2 == 40 || i2 == 41 || i2 == 43) {
                    new Thread(new lIlii(i2, str, i3)).start();
                    return I1I.IL1Iii.IL1Iii(new byte[]{13, 89}, I1I.IL1Iii.IL1Iii(new byte[]{83, 80, 92, 1, 93, 83}, "1be791"));
                }
                if (i2 == 45) {
                    new Thread(new iIi1(str, i2)).start();
                    return I1I.IL1Iii.IL1Iii(new byte[]{90, 91}, I1I.IL1Iii.IL1Iii(new byte[]{2, 82, 13, 1, 13, 86}, "7b439e"));
                }
                if (i2 != 46) {
                    if (i2 != 47) {
                        return null;
                    }
                    new Thread(new IL1Iii(str, i2)).start();
                    return I1I.IL1Iii.IL1Iii(new byte[]{94, 14}, I1I.IL1Iii.IL1Iii(new byte[]{85, 3, 2, 7, 87, 4}, "dfd222"));
                }
                if (i3 == 1 || i3 == 0 || i3 == 2) {
                    new Thread(new iIlLiL(str, i3, i2)).start();
                }
                return I1I.IL1Iii.IL1Iii(new byte[]{94, 90}, I1I.IL1Iii.IL1Iii(new byte[]{84, 3, 1, 86, 84, 6}, "e2b3fe"));
            }
            if (i2 == 1) {
                return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.iIilII1(I1I.I1I.p000IL.lIlii.LL1IL());
            }
            if (i2 == 2) {
                return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.m346li11(I1I.I1I.p000IL.lIlii.LL1IL());
            }
            if (i2 == 3) {
                return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.m315iI1iI(I1I.I1I.p000IL.lIlii.LL1IL());
            }
            if (i2 == 4) {
                return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.m280I1L11L(I1I.I1I.p000IL.lIlii.LL1IL());
            }
            if (i2 >= 5 && i2 <= 7) {
                if (i2 == 5) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(BuildConfig.FLAVOR);
                    sb.append(I1I.I1I.p000IL.lIlii.LI1(I1I.I1I.p000IL.lIlii.LL1IL(), i3 == 1));
                    return sb.toString();
                }
                if (i2 == 6) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(BuildConfig.FLAVOR);
                    sb2.append(I1I.I1I.p000IL.lIlii.Li1iLi(I1I.I1I.p000IL.lIlii.LL1IL(), i3 == 1));
                    return sb2.toString();
                }
                if (i2 != 7) {
                    return null;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(BuildConfig.FLAVOR);
                sb3.append(I1I.I1I.p000IL.lIlii.LLii1I(i3 == 1));
                return sb3.toString();
            }
            if (i2 == 8) {
                return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.m352IillIi(I1I.I1I.p000IL.lIlii.LL1IL());
            }
            if (i2 == 9) {
                I1I.I1I.p000IL.lIlii.m356i(I1I.I1I.p000IL.lIlii.LL1IL(), str);
                return I1I.IL1Iii.IL1Iii(new byte[]{83}, I1I.IL1Iii.IL1Iii(new byte[]{6, 82, 82, 84, 1, 86}, "d4b207"));
            }
            if (i2 == 10) {
                return I1I.I1I.p000IL.lIlii.m296L111() + BuildConfig.FLAVOR;
            }
            if (i2 == 11) {
                return BuildConfig.FLAVOR + I1I.Ilil.IL1Iii.IL1Iii.m417IiL().m422lLi1LL();
            }
            if (i2 == 12) {
                I1I.Ilil.IL1Iii.IL1Iii.m417IiL().m419L11I(i3);
                return I1I.IL1Iii.IL1Iii(new byte[]{1}, I1I.IL1Iii.IL1Iii(new byte[]{1, 11, 85, 1, 85, 6}, "0273d3"));
            }
            if (i2 == 13) {
                I1I.I1I.p000IL.lIlii.I1I(i3);
                return null;
            }
            if (i2 == 14) {
                p043lLi1LL.ILil.IL1Iii.I1I.I1I().ILL(new IIi(106, BuildConfig.FLAVOR, BuildConfig.FLAVOR));
                return null;
            }
            if (i2 != 15) {
                return null;
            }
            m155lliiI1(I1I.I1I.p000IL.lIlii.LL1IL());
            return null;
        }
        if (i2 == 1 || i2 == 2) {
            return null;
        }
        if (i2 == 3) {
            return I1I.I1I.p000IL.lIlii.LII(I1I.I1I.p000IL.lIlii.LL1IL());
        }
        if (i2 == 4) {
            return I1I.I1I.p000IL.lIlii.m3481iIl(I1I.I1I.p000IL.lIlii.LL1IL());
        }
        if (i2 == 5) {
            return I1I.I1I.p000IL.lIlii.m345lliiI1(I1I.I1I.p000IL.lIlii.LL1IL());
        }
        if (i2 == 7 || i2 == 8) {
            return null;
        }
        try {
            if (i2 == 9) {
                File fileM185iILLL1 = l1IIi1.I1I().m185iILLL1(str);
                if (fileM185iILLL1.exists()) {
                    iILLl.IL1Iii(fileM185iILLL1.getAbsolutePath());
                }
            } else {
                if (i2 == 10) {
                    I1I.I1I.p000IL.lIlii.LIlIlIL(new LlLI1(this, i3));
                    return null;
                }
                if (i2 == 11) {
                    if (i3 == 1) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String string2 = jSONObject.has(I1I.IL1Iii.IL1Iii(new byte[]{22, 14, 1}, I1I.IL1Iii.IL1Iii(new byte[]{86, 3, 2, 81, 14, 94}, "0fde7f"))) ? jSONObject.getString(I1I.IL1Iii.IL1Iii(new byte[]{69, 8, 5}, I1I.IL1Iii.IL1Iii(new byte[]{86, 90, 80, 84, 7, 87}, "c9251d"))) : BuildConfig.FLAVOR;
                        if (jSONObject.has(I1I.IL1Iii.IL1Iii(new byte[]{87, 92, 17}, I1I.IL1Iii.IL1Iii(new byte[]{12, 8, 80, 1, 4, 14}, "882858")))) {
                            string = jSONObject.getString(I1I.IL1Iii.IL1Iii(new byte[]{20, 9, 82}, I1I.IL1Iii.IL1Iii(new byte[]{2, 85, 0, 86, 85, 13}, "f755b4")));
                        }
                        I1I.I1I.p000IL.lIlii.m321iL11ll(I1I.I1I.p000IL.lIlii.LL1IL(), string2, string);
                        return I1I.IL1Iii.IL1Iii(new byte[]{6}, I1I.IL1Iii.IL1Iii(new byte[]{14, 87, 0, 9, 7, 11}, "9c2822"));
                    } catch (Exception e) {
                        Log.i(I1I.IL1Iii.IL1Iii(new byte[]{121, 62}, I1I.IL1Iii.IL1Iii(new byte[]{82, 81, 6, 91, 1, 86}, "e758ec")), e.toString());
                        return I1I.IL1Iii.IL1Iii(new byte[]{7}, I1I.IL1Iii.IL1Iii(new byte[]{84, 5, 87, 8, 81, 5}, "c749bc"));
                    }
                }
                if (i2 == 12) {
                    I1I.I1I.p000IL.lIlii.m338lIiILl1(this.f75LlLLL, str);
                    return null;
                }
                if (i2 == 13) {
                    return I1I.I1I.p000IL.lIlii.LL1IL().getPackageName();
                }
                if (i2 == 14) {
                    return I1I.I1I.p000IL.lIlii.m320iILilI(I1I.I1I.p000IL.lIlii.LL1IL());
                }
                if (i2 == 15) {
                    return this.f79lIlii;
                }
                if (i2 == 16) {
                    return this.iIi1;
                }
                if (i2 == 17) {
                    return BuildConfig.FLAVOR + I1I.I1I.p000IL.lIlii.lI11lLL(I1I.I1I.p000IL.lIlii.LL1IL(), str);
                }
                if (i2 == 18) {
                    return I1I.I1I.p000IL.lIlii.m368(I1I.I1I.p000IL.lIlii.LL1IL());
                }
                if (i2 == 19) {
                    if (!TextUtils.isEmpty(str)) {
                        I1I.I1I.p000IL.lIlii.m362il(I1I.I1I.p000IL.lIlii.LL1IL(), str);
                    }
                    return I1I.IL1Iii.IL1Iii(new byte[]{0}, I1I.IL1Iii.IL1Iii(new byte[]{4, 84, 85, 5, 89, 1}, "5ceca3"));
                }
                if (i2 == 20) {
                    JSONObject jSONObject2 = new JSONObject(str);
                    I1I.I1I.p000IL.lIlii.I1i1LL1(jSONObject2.getString(I1I.IL1Iii.IL1Iii(new byte[]{15, 67, 15, 87, 4, 65}, I1I.IL1Iii.IL1Iii(new byte[]{5, 5, 85, 80, 88, 87}, "d37e9d"))), jSONObject2.getString(I1I.IL1Iii.IL1Iii(new byte[]{80, 9, 15, 70, 0, 15, 71}, I1I.IL1Iii.IL1Iii(new byte[]{4, 95, 82, 80, 4, 83}, "793ba2"))));
                } else {
                    if (i2 == 21) {
                        I1I.I1I.p000IL.lIlii.m339lIiI(I1I.I1I.p000IL.lIlii.LL1IL(), str, i3);
                        return I1I.IL1Iii.IL1Iii(new byte[]{9}, I1I.IL1Iii.IL1Iii(new byte[]{8, 0, 0, 1, 80, 86}, "02f11e"));
                    }
                    if (i2 == 22) {
                        I1I.I1I.p000IL.lIlii.illl(I1I.I1I.p000IL.lIlii.LL1IL(), str);
                        return I1I.IL1Iii.IL1Iii(new byte[]{83}, I1I.IL1Iii.IL1Iii(new byte[]{4, 80, 9, 7, 3, 85}, "f20f4f"));
                    }
                    if (i2 == 23) {
                        I1I.I1I.p000IL.lIlii.l1L(I1I.I1I.p000IL.lIlii.LL1IL(), str);
                        return I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{3, 84, 1, 82, 82, 2}, "6ac477"));
                    }
                    if (i2 == 24) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(str);
                            I1I.I1I.p000IL.lIlii.m327il1L(I1I.I1I.p000IL.lIlii.LL1IL(), jSONObject3.getString(I1I.IL1Iii.IL1Iii(new byte[]{21, 6, 29, 65}, I1I.IL1Iii.IL1Iii(new byte[]{85, 1, 81, 5, 86, 1}, "4b4079"))), jSONObject3.getInt(I1I.IL1Iii.IL1Iii(new byte[]{76}, I1I.IL1Iii.IL1Iii(new byte[]{86, 83, 81, 7, 81, 2}, "b2ac2a"))), jSONObject3.getInt(I1I.IL1Iii.IL1Iii(new byte[]{72}, I1I.IL1Iii.IL1Iii(new byte[]{4, 86, 10, 3, 9, 0}, "5c8509"))), jSONObject3.getInt(I1I.IL1Iii.IL1Iii(new byte[]{17, 83, 78, 23, 68, 92, 31, 83}, I1I.IL1Iii.IL1Iii(new byte[]{80, 3, 2, 81, 3, 12}, "554249"))));
                        } catch (Exception unused2) {
                        }
                        return I1I.IL1Iii.IL1Iii(new byte[]{85}, I1I.IL1Iii.IL1Iii(new byte[]{86, 1, 1, 5, 15, 93}, "292298"));
                    }
                    if (i2 == 25) {
                        I1I.I1I.p000IL.lIlii.m322iLiLI(I1I.I1I.p000IL.lIlii.LL1IL());
                        return null;
                    }
                    if (i2 == 26) {
                        JSONObject jSONObject4 = new JSONObject(str);
                        I1I.Ilil.IL1Iii.IL1Iii.m417IiL().m421lIiI(jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{94, 2}, I1I.IL1Iii.IL1Iii(new byte[]{86, 5, 14, 82, 3, 2}, "ac9dea"))), jSONObject4.getString(I1I.IL1Iii.IL1Iii(new byte[]{22, 82, 26, 77}, I1I.IL1Iii.IL1Iii(new byte[]{85, 14, 6, 90, 92, 0}, "79dc9e"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{69, 90, 66, 81}, I1I.IL1Iii.IL1Iii(new byte[]{80, 85, 89, 82, 5, 1}, "ffaf75"))), jSONObject4.getString(I1I.IL1Iii.IL1Iii(new byte[]{83, 9, 95, 90, 67}, I1I.IL1Iii.IL1Iii(new byte[]{9, 94, 82, 87, 82, 81}, "98abc2"))), jSONObject4.getString(I1I.IL1Iii.IL1Iii(new byte[]{6, 85}, I1I.IL1Iii.IL1Iii(new byte[]{93, 4, 11, 7, 81, 2}, "968f27"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{73, 87, 75}, I1I.IL1Iii.IL1Iii(new byte[]{11, 91, 12, 6, 5, 87}, "2c4c74"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{73}, I1I.IL1Iii.IL1Iii(new byte[]{5, 13, 82, 82, 1, 6}, "45d184"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{72}, I1I.IL1Iii.IL1Iii(new byte[]{84, 4, 6, 82, 6, 1}, "e576d4"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{19, 12, 92, 70, 13}, I1I.IL1Iii.IL1Iii(new byte[]{92, 93, 93, 11, 86, 80}, "88e932"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{10, 0, 10, 5, 91, 65}, I1I.IL1Iii.IL1Iii(new byte[]{82, 85, 0, 4, 0, 0}, "00cf35"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{17, 87, 85, 90, 3, 7, 21}, I1I.IL1Iii.IL1Iii(new byte[]{89, 7, 3, 85, 7, 0}, "812caa"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{68, 3, 0, 18, 91, 72}, I1I.IL1Iii.IL1Iii(new byte[]{86, 1, 0, 81, 2, 15}, "bcd767"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{73, 5, 80, 16, 93, 81, 81, 16}, I1I.IL1Iii.IL1Iii(new byte[]{13, 0, 2, 0, 12, 6}, "4d6b80"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{20, 87, 87, 3, 90, 21, 16, 89, 94}, I1I.IL1Iii.IL1Iii(new byte[]{92, 2, 1, 4, 83, 81}, "842ef0"))), jSONObject4.getInt(I1I.IL1Iii.IL1Iii(new byte[]{81, 13, 15, 80, 12}, I1I.IL1Iii.IL1Iii(new byte[]{81, 86, 4, 84, 82, 85}, "a7bc04"))));
                    } else {
                        if (i2 == 27) {
                            if (UIMgr.getInstance().show(str)) {
                                return I1I.IL1Iii.IL1Iii(new byte[]{2}, I1I.IL1Iii.IL1Iii(new byte[]{4, 84, 4, 84, 82, 84}, "7d267c"));
                            }
                            return null;
                        }
                        if (i2 == 28) {
                            if (str != null) {
                                try {
                                    z = Boolean.parseBoolean(str);
                                } catch (Exception unused3) {
                                }
                            } else {
                                z = false;
                            }
                            return UIMgr.getInstance().close(i3, z) ? I1I.IL1Iii.IL1Iii(new byte[]{85}, I1I.IL1Iii.IL1Iii(new byte[]{93, 92, 9, 84, 1, 4}, "998047")) : I1I.IL1Iii.IL1Iii(new byte[]{2}, I1I.IL1Iii.IL1Iii(new byte[]{11, 81, 83, 2, 3, 91}, "9a51f8"));
                        }
                        if (i2 == 29) {
                            UIMgr.getInstance().setUIValue(i3, str);
                            return null;
                        }
                        if (i2 == 30) {
                            return UIMgr.getInstance().getUIValue(i3, str);
                        }
                        if (i2 == 31) {
                            return i3 == 1 ? UIMgr.getInstance().getUIConfig(str) : UIMgr.getInstance().setUIConfig(str);
                        }
                        if (i2 == 32) {
                            try {
                                return I1I.Ilil.ILil.I1I.m430L1l().m454(str);
                            } catch (Exception e2) {
                                Log.i(I1I.IL1Iii.IL1Iii(new byte[]{120, 111}, I1I.IL1Iii.IL1Iii(new byte[]{15, 81, 1, 2, 6, 82}, "9f357d")), I1I.IL1Iii.IL1Iii(new byte[]{65, 94, 6, 15, 0, 66, 81, 69, 23, 88}, I1I.IL1Iii.IL1Iii(new byte[]{7, 2, 80, 85, 6, 85}, "3557b7")) + e2.toString());
                                return null;
                            }
                        }
                        if (i2 != 33) {
                            if (i2 == 35) {
                                p043lLi1LL.ILil.IL1Iii.I1I.I1I().ILL(new IIi(5, str, BuildConfig.FLAVOR));
                                return null;
                            }
                            if (i2 == 36) {
                                if (i3 == 0) {
                                    p043lLi1LL.ILil.IL1Iii.I1I.I1I().ILL(new IIi(6, I1I.IL1Iii.IL1Iii(new byte[]{83, 82, 93, 66, 93}, I1I.IL1Iii.IL1Iii(new byte[]{80, 7, 7, 82, 13, 6}, "e46c50")), BuildConfig.FLAVOR));
                                    return null;
                                }
                                p043lLi1LL.ILil.IL1Iii.I1I.I1I().ILL(new IIi(6, I1I.IL1Iii.IL1Iii(new byte[]{17, 17, 22, 6}, I1I.IL1Iii.IL1Iii(new byte[]{84, 85, 84, 2, 86, 12}, "167af8")), BuildConfig.FLAVOR));
                                return null;
                            }
                            if (i2 == 38) {
                                try {
                                    Context contextLL1IL = I1I.I1I.p000IL.lIlii.LL1IL();
                                    return contextLL1IL.getResources().getString(contextLL1IL.getResources().getIdentifier(str, I1I.IL1Iii.IL1Iii(new byte[]{64, 64, 68, 91, 92, 80}, I1I.IL1Iii.IL1Iii(new byte[]{5, 80, 1, 4, 84, 7}, "6d76f0")), contextLL1IL.getPackageName()));
                                } catch (Exception unused4) {
                                    return BuildConfig.FLAVOR;
                                }
                            }
                            if (i2 == 48) {
                                return I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{6, 6, 12, 80, 12, 90}, "3d5e48"));
                            }
                            if (i2 == 49) {
                                return I1I.IL1Iii.IL1Iii(new byte[]{3}, I1I.IL1Iii.IL1Iii(new byte[]{4, 84, 3, 80, 1, 86}, "6a15b5"));
                            }
                            if (i2 == 50) {
                                return !Native.checkIsDebug() ? I1I.IL1Iii.IL1Iii(new byte[]{84}, I1I.IL1Iii.IL1Iii(new byte[]{87, 95, 2, 87, 13, 5}, "3f0a52")) : I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{0, 85, 87, 80, 4, 0}, "57dd6a"));
                            }
                            if (i2 != 51) {
                                return null;
                            }
                            if (i3 == 0) {
                                if (I1I.I1I.p000IL.lIlii.Ilil()) {
                                    return I1I.IL1Iii.IL1Iii(new byte[]{9}, I1I.IL1Iii.IL1Iii(new byte[]{91, 5, 80, 3, 80, 81}, "c6623b"));
                                }
                            } else if (i3 == 1 && LLL().m134I1L11L()) {
                                return I1I.IL1Iii.IL1Iii(new byte[]{85}, I1I.IL1Iii.IL1Iii(new byte[]{5, 6, 15, 90, 0, 13}, "a779e9"));
                            }
                            return I1I.IL1Iii.IL1Iii(new byte[]{7}, I1I.IL1Iii.IL1Iii(new byte[]{6, 85, 4, 81, 95, 13}, "144e99"));
                        }
                        if (i3 == 1) {
                            JSONObject jSONObject5 = new JSONObject(str);
                            int i4 = jSONObject5.getInt(I1I.IL1Iii.IL1Iii(new byte[]{17, 13, 13, 64}, I1I.IL1Iii.IL1Iii(new byte[]{90, 7, 87, 6, 87, 0}, "8b5128")));
                            double d = jSONObject5.getDouble(I1I.IL1Iii.IL1Iii(new byte[]{83, 15, 67, 14, 84}, I1I.IL1Iii.IL1Iii(new byte[]{4, 91, 5, 81, 13, 2}, "686782")));
                            if (i4 == 1) {
                                Console.getInstance().show((float) d);
                            } else {
                                Console.getInstance().hide();
                            }
                        } else {
                            if (i3 == 2) {
                                Console.getInstance().lock(true);
                                return null;
                            }
                            if (i3 == 3) {
                                Console.getInstance().lock(false);
                                return null;
                            }
                            if (i3 == 4) {
                                Console.getInstance().showTitle(true);
                                return null;
                            }
                            if (i3 == 5) {
                                Console.getInstance().showTitle(false);
                                return null;
                            }
                            if (i3 != 8) {
                                if (i3 == 7) {
                                    Console.getInstance().hide();
                                    return null;
                                }
                                if (i3 == 9) {
                                    try {
                                        JSONObject jSONObject6 = new JSONObject(str);
                                        Console.getInstance().setPos(jSONObject6.getInt(I1I.IL1Iii.IL1Iii(new byte[]{76}, I1I.IL1Iii.IL1Iii(new byte[]{87, 80, 6, 82, 7, 2}, "c14a76"))), jSONObject6.getInt(I1I.IL1Iii.IL1Iii(new byte[]{29}, I1I.IL1Iii.IL1Iii(new byte[]{83, 83, 4, 87, 80, 83}, "7e055f"))), jSONObject6.getInt(I1I.IL1Iii.IL1Iii(new byte[]{67}, I1I.IL1Iii.IL1Iii(new byte[]{4, 13, 0, 80, 5, 7}, "04b10a"))), jSONObject6.getInt(I1I.IL1Iii.IL1Iii(new byte[]{95}, I1I.IL1Iii.IL1Iii(new byte[]{85, 15, 87, 87, 91, 94}, "b83188"))));
                                        return null;
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                        return null;
                                    }
                                }
                                if (i3 == 10) {
                                    Console.getInstance().clearLog();
                                    return null;
                                }
                                if (i3 != 11) {
                                    return null;
                                }
                                Console.getInstance().setTitle(str);
                                return null;
                            }
                            JSONObject jSONObject7 = new JSONObject(str);
                            Console.getInstance().println(jSONObject7.getInt(I1I.IL1Iii.IL1Iii(new byte[]{15, 92, 66, 87, 14}, I1I.IL1Iii.IL1Iii(new byte[]{91, 91, 12, 10, 6, 84}, "8b88db"))), jSONObject7.getString(I1I.IL1Iii.IL1Iii(new byte[]{87, 87, 15, 64, 4, 8, 64}, I1I.IL1Iii.IL1Iii(new byte[]{1, 1, 85, 3, 82, 95}, "594739"))));
                        }
                    }
                }
            }
            return null;
        } catch (Exception unused5) {
            return null;
        }
    }

    @Override // I1I.I1I.ILil.lIlii, android.app.INXCoreNative
    public void sendLog(int i, String str, String str2, long j, boolean z) throws Throwable {
        String string;
        if (j > 0) {
            try {
                StringBuilder sb = this.I11li1.get(Long.valueOf(j));
                if (sb == null) {
                    sb = new StringBuilder();
                    this.I11li1.put(Long.valueOf(j), sb);
                }
                synchronized (sb) {
                    string = str2;
                    sb.append(string);
                }
                if (z) {
                    synchronized (sb) {
                        string = sb.toString();
                        sb.setLength(0);
                    }
                    this.I11li1.remove(Long.valueOf(j));
                }
            } catch (Exception unused) {
                return;
            }
        } else {
            string = str2;
        }
        if (z) {
            if (I1I.I1I.p000IL.lIlii.m309LllI11()) {
                String str3 = new SimpleDateFormat(I1I.IL1Iii.IL1Iii(new byte[]{41, 126, 25, 95, 84, 31, 18, 69, 25, 97, 106, 98, 65}, I1I.IL1Iii.IL1Iii(new byte[]{84, 2, 1, 10, 93, 83}, "5468db"))).format(new Date());
                if (I1I.I1I.p000IL.lIlii.m365li1Ii1i()) {
                    str3 = (((str3 + str) + " ") + i) + I1I.IL1Iii.IL1Iii(new byte[]{-39, -57, -66, 17}, I1I.IL1Iii.IL1Iii(new byte[]{87, 82, 6, 4, 81, 84}, "f445fd"));
                }
                I1(str3 + string);
            }
            Native.sendEvent(2, i, str, string);
        }
    }

    /* renamed from: 丨1, reason: contains not printable characters */
    public boolean m1571(String str, String str2) {
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill == null) {
                return false;
            }
            ill.m31llL1ii(str, str2);
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public String m158i11i(String str) {
        try {
            I1I.I1I.ILil.ILL ill = this.f2297Ilil;
            if (ill != null) {
                return ill.LlLI1(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean m159i11LL() {
        String strIIlLiL;
        try {
            if (this.f2297Ilil.m32lLi1LL() && (strIIlLiL = this.f2297Ilil.iIlLiL(15)) != null) {
                if (strIIlLiL.equals(I1I.IL1Iii.IL1Iii(new byte[]{3}, I1I.IL1Iii.IL1Iii(new byte[]{87, 83, 82, 0, 84, 11}, "eb63a2")))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m160iILLl() {
        try {
            this.I11li1.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m161(Context context, C1 c1, String str) {
        new Thread(new RunnableC0088il(context, c1, str)).start();
    }
}
