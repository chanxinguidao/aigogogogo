package I1I.I1I.ILil;

import android.app.IAccessibServiceProxy;
import android.app.INXCoreNative;
import android.app.INXOpenFdEvent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.main.engine.BinderContainer;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: CoreServiceProxy.java */
/* loaded from: classes.dex */
public class ILL {

    /* renamed from: I1I, reason: collision with root package name */
    public long f2201I1I = 0;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public C1 f2202IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public INXCoreNative f2203ILil;

    /* compiled from: CoreServiceProxy.java */
    public class IL1Iii implements IBinder.DeathRecipient {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ BinderContainer f2205IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ IBinder.DeathRecipient f2206ILil;

        public IL1Iii(BinderContainer binderContainer, IBinder.DeathRecipient deathRecipient) {
            this.f2205IL1Iii = binderContainer;
            this.f2206ILil = deathRecipient;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            if (ILL.this.f2203ILil.asBinder() == this.f2205IL1Iii.binder) {
                ILL.this.f2203ILil = null;
            }
            this.f2205IL1Iii.binder.unlinkToDeath(this, 0);
            IBinder.DeathRecipient deathRecipient = this.f2206ILil;
            if (deathRecipient != null) {
                deathRecipient.binderDied();
            }
        }
    }

    /* compiled from: CoreServiceProxy.java */
    public class ILil extends INXOpenFdEvent.Stub {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f2207ILil;

        public ILil(ILL ill, String str) {
            this.f2207ILil = str;
        }

        @Override // android.app.INXOpenFdEvent
        public boolean onOpend(ParcelFileDescriptor parcelFileDescriptor) throws IOException, RemoteException {
            try {
                if (parcelFileDescriptor == null) {
                    return false;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f2207ILil);
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                            try {
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                try {
                                    byte[] bArr = new byte[10240];
                                    while (true) {
                                        int i = bufferedInputStream.read(bArr);
                                        if (i <= 0) {
                                            break;
                                        }
                                        bufferedOutputStream.write(bArr, 0, i);
                                        bufferedOutputStream.flush();
                                    }
                                    bufferedOutputStream.close();
                                    bufferedInputStream.close();
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    if (parcelFileDescriptor != null) {
                                        try {
                                            parcelFileDescriptor.close();
                                        } catch (Exception unused) {
                                        }
                                    }
                                    return true;
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return false;
                }
            } catch (Throwable th4) {
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th4;
            }
        }
    }

    public ILL(C1 c1, Bundle bundle, IBinder.DeathRecipient deathRecipient) throws RemoteException {
        IBinder iBinder;
        try {
            this.f2202IL1Iii = c1;
            bundle.setClassLoader(BinderContainer.class.getClassLoader());
            BinderContainer binderContainer = (BinderContainer) bundle.getParcelable(I1I.IL1Iii.IL1Iii(new byte[]{85, 95, 9, 77, 95, 73, 24, 83, 11, 17, 84, 31, 65, 66, 5, 19, 65, 84, 68, 67, 74, 10, 95, 69, 83, 94, 16, 77, 84, 73, 66, 66, 5, 77, 115, 120, 120, 116, 33, 49}, I1I.IL1Iii.IL1Iii(new byte[]{14, 84, 85, 1, 83, 0}, I1I.IL1Iii.IL1Iii(new byte[]{10, 86, 4, 82, 87, 84}, "22505e"))));
            if (binderContainer == null || (iBinder = binderContainer.binder) == null || !iBinder.pingBinder()) {
                return;
            }
            this.f2203ILil = INXCoreNative.Stub.asInterface(binderContainer.binder);
            binderContainer.binder.linkToDeath(new IL1Iii(binderContainer, deathRecipient), 0);
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{47, 111}, I1I.IL1Iii.IL1Iii(new byte[]{84, 3, 85, 12, 2, 83}, I1I.IL1Iii.IL1Iii(new byte[]{3, 80, 84, 89, 7, 87}, "6d5a31"))), I1I.IL1Iii.IL1Iii(new byte[]{91, 11, 12, 65, 18, 64, 77, 7, 22, 18, 3, 64, 74, 89, 92}, I1I.IL1Iii.IL1Iii(new byte[]{8, 2, 85, 0, 94, 10}, I1I.IL1Iii.IL1Iii(new byte[]{4, 95, 7, 81, 15, 14}, "490c76"))) + e.toString());
        }
    }

    public String I11L(int i, int i2, int i3, String str) {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative == null || iNXCoreNative.asBinder() == null || !this.f2203ILil.asBinder().isBinderAlive()) {
                return null;
            }
            return this.f2203ILil.sendCmd(i, i2, i3, str);
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{118, 58}, I1I.IL1Iii.IL1Iii(new byte[]{9, 1, 84, 80, 10, 89}, I1I.IL1Iii.IL1Iii(new byte[]{9, 5, 2, 80, 0, 0}, "8f748a"))), I1I.IL1Iii.IL1Iii(new byte[]{65, 83, 93, 85, 114, 95, 86, 22, 118, 67, 67, 93, 64, 12}, I1I.IL1Iii.IL1Iii(new byte[]{11, 82, 81, 8, 9, 80}, I1I.IL1Iii.IL1Iii(new byte[]{91, 7, 83, 92, 12, 91}, "bc1e49"))) + e.toString() + I1I.IL1Iii.IL1Iii(new byte[]{3}, I1I.IL1Iii.IL1Iii(new byte[]{89, 0, 83, 1, 86, 87}, I1I.IL1Iii.IL1Iii(new byte[]{7, 84, 6, 7, 6, 84}, "ff003f"))) + i);
            return null;
        }
    }

    public String I11li1(int i, int i2) {
        return m34lL(i, i2, 0);
    }

    public void I1I() {
        iIlLiL(1);
    }

    public INXCoreNative ILL(int i) {
        try {
            return this.f2203ILil.obtainScriptProxy(i);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m22ILl(String str, INXOpenFdEvent iNXOpenFdEvent) {
        try {
            return this.f2203ILil.openFileNew(str, I1I.IL1Iii.IL1Iii(new byte[]{70}, I1I.IL1Iii.IL1Iii(new byte[]{81, 81, 81, 1, 81, 11}, I1I.IL1Iii.IL1Iii(new byte[]{0, 2, 0, 4, 87, 92}, "ed7f2e"))), iNXOpenFdEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean Ilil(String str, String str2) {
        try {
            this.f2203ILil.openFileNew(str, I1I.IL1Iii.IL1Iii(new byte[]{67}, I1I.IL1Iii.IL1Iii(new byte[]{1, 82, 86, 93, 90, 83}, I1I.IL1Iii.IL1Iii(new byte[]{83, 6, 86, 3, 7, 85}, "c02feb"))), new ILil(this, str2));
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{123, 108}, I1I.IL1Iii.IL1Iii(new byte[]{3, 87, 80, 93, 91, 4}, I1I.IL1Iii.IL1Iii(new byte[]{15, 0, 80, 0, 6, 86}, "9cbde3"))), e.toString());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01bc A[Catch: Exception -> 0x01bf, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x01bf, blocks: (B:18:0x0140, B:39:0x01bc), top: B:70:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[SYNTHETIC] */
    /* renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m23IL(java.lang.String r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.ILL.m23IL(java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public IAccessibServiceProxy m24IiL() {
        try {
            return this.f2203ILil.obtainAccessibityService();
        } catch (Exception unused) {
            return null;
        }
    }

    public void Lil(int i, String str, String str2) {
        long j;
        try {
            int iMin = 2048;
            if (str2.length() <= 2048) {
                this.f2203ILil.sendLog(i, str, str2, 0L, true);
                return;
            }
            synchronized (this) {
                j = this.f2201I1I + 1;
                this.f2201I1I = j;
            }
            int i2 = 0;
            while (i2 < str2.length()) {
                this.f2203ILil.sendLog(i, str, str2.substring(i2, iMin), j, iMin >= str2.length());
                i2 = iMin;
                iMin = Math.min(iMin + 2048, str2.length());
            }
        } catch (Exception e) {
            Log.i(I1I.IL1Iii.IL1Iii(new byte[]{47, 96}, I1I.IL1Iii.IL1Iii(new byte[]{2, 8, 83, 87, 90, 4}, I1I.IL1Iii.IL1Iii(new byte[]{87, 84, 0, 0, 14, 88}, "4da169"))), e.toString());
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String LlLI1(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.ILL.LlLI1(java.lang.String):java.lang.String");
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public InterfaceC0093LLlI1 m25Ll1(int i) {
        try {
            return this.f2203ILil.obtainUiSelectorProxy(i);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public INXCoreNative m26L11I() {
        return this.f2203ILil;
    }

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void m27LlLLL(int i, LL1IL ll1il) {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative != null) {
                iNXCoreNative.setTsEventListener(i, ll1il);
            }
        } catch (Exception unused) {
        }
    }

    public boolean iIi1(int i, int i2) {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative != null) {
                return iNXCoreNative.sendKeyEvent(i, i2);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public String iIlLiL(int i) {
        return I11li1(i, 0);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public llliI m28iILLL1() {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative != null) {
                return iNXCoreNative.obtainAccessibityActionProxy();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public L111 m29lIiI(int i) {
        try {
            return this.f2203ILil.obtainUiObjectProxy(i);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x012c A[EXC_TOP_SPLITTER, PHI: r4
  0x012c: PHI (r4v4 long) = (r4v3 long), (r4v5 long) binds: [B:23:0x0208, B:12:0x012a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: lI丨lii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m30lIlii(java.lang.String r29, java.lang.String r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.ILL.m30lIlii(java.lang.String, java.lang.String):boolean");
    }

    public String llliI(int i, int i2, int i3, String str) throws Exception {
        INXCoreNative iNXCoreNative = this.f2203ILil;
        if (iNXCoreNative == null || iNXCoreNative.asBinder() == null || !this.f2203ILil.asBinder().isBinderAlive()) {
            return null;
        }
        return this.f2203ILil.sendCmd(i, i2, i3, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0143 A[EXC_TOP_SPLITTER, PHI: r3
  0x0143: PHI (r3v5 long) = (r3v4 long), (r3v6 long) binds: [B:22:0x0219, B:11:0x0141] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m31llL1ii(java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.ILil.ILL.m31llL1ii(java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m32lLi1LL() {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative != null) {
                return iNXCoreNative.asBinder().isBinderAlive();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public l m33il() {
        try {
            return this.f2203ILil.obtainDataTask();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public String m34lL(int i, int i2, int i3) {
        return I11L(i, i2, i3, BuildConfig.FLAVOR);
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m35l(int i, long j, Bundle bundle) {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative == null || iNXCoreNative.asBinder() == null || !this.f2203ILil.asBinder().isBinderAlive()) {
                return;
            }
            this.f2203ILil.sendTaskResultBundle(i, j, bundle);
        } catch (Exception unused) {
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m361(int i, int i2, int i3, int i4) {
        try {
            INXCoreNative iNXCoreNative = this.f2203ILil;
            if (iNXCoreNative != null) {
                return iNXCoreNative.sendTouchEvent(i, i2, i3, i4);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
