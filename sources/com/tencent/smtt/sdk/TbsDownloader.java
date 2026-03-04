package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.core.Core;

/* loaded from: classes.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
    public static boolean a = false;
    private static String b = null;
    private static Context c = null;
    private static Handler d = null;
    private static String e = null;
    private static final Object f = new byte[0];
    private static k g = null;
    private static HandlerThread h = null;
    private static int i = 0;
    private static boolean j = false;
    private static String k = "";
    private static String l = "";
    private static boolean m = false;
    private static boolean n = false;
    private static JSONObject o = null;
    private static JSONObject p = null;
    private static boolean q = false;
    private static int r = 0;
    private static int s = 0;
    private static JSONObject t = null;
    private static long u = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    private static String a(String str) {
        return str == null ? BuildConfig.FLAVOR : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02a6 A[Catch: Exception -> 0x02ab, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c6 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028e A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0292 A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029f A[Catch: Exception -> 0x02ab, TryCatch #0 {Exception -> 0x02ab, blocks: (B:16:0x006e, B:19:0x0082, B:22:0x008b, B:25:0x0095, B:27:0x00a5, B:28:0x00aa, B:30:0x00b7, B:51:0x0143, B:55:0x014d, B:57:0x0155, B:59:0x0176, B:60:0x017b, B:62:0x01c6, B:63:0x01cb, B:67:0x01e3, B:71:0x01ef, B:75:0x01fe, B:76:0x0201, B:80:0x023f, B:84:0x024a, B:85:0x0261, B:87:0x0276, B:89:0x0280, B:91:0x0284, B:94:0x028e, B:96:0x0292, B:97:0x0297, B:99:0x029f, B:101:0x02a6, B:32:0x00c5, B:35:0x00dc, B:37:0x00e8, B:39:0x00f9, B:41:0x0108, B:42:0x0112, B:44:0x0130, B:33:0x00d0, B:23:0x008f), top: B:105:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONObject a(boolean r17, boolean r18, boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(boolean, boolean, boolean):org.json.JSONObject");
    }

    private static void a(int i2) throws IOException {
        File file = new File(m.o(c), "tbs_switch_disable_" + i2);
        if (file.exists()) {
            return;
        }
        try {
            TbsLog.i(LOGTAG, "setTbsCoreDisabledBySwitch status: " + file.createNewFile());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void a(final Context context, final Runnable runnable) {
        Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.TbsDownloader.3
            /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() throws java.lang.Throwable {
                /*
                    r10 = this;
                    java.lang.String r0 = "release wait download lock"
                    java.lang.String r1 = "TbsDownload"
                    r2 = 0
                    com.tencent.smtt.utils.Timer r3 = com.tencent.smtt.sdk.QbSdk.c()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    android.content.Context r4 = r1     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    r5 = 1
                    java.lang.String r6 = "tbs_download_lock_file"
                    java.io.FileOutputStream r4 = com.tencent.smtt.utils.FileUtil.b(r4, r5, r6)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
                    if (r4 == 0) goto L41
                    if (r3 == 0) goto L41
                    java.nio.channels.FileChannel r5 = r4.getChannel()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3e
                    java.util.Timer r6 = new java.util.Timer     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    r6.<init>()     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    com.tencent.smtt.sdk.TbsDownloader$3$1 r7 = new com.tencent.smtt.sdk.TbsDownloader$3$1     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    r7.<init>()     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    int r3 = r3.timeOut     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    long r8 = (long) r3     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    r6.schedule(r7, r8)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    java.lang.String r3 = "start waiting other process Download finished"
                    com.tencent.smtt.utils.TbsLog.i(r1, r3)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    java.nio.channels.FileLock r2 = r5.lock()     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    java.lang.String r3 = "wait lock success"
                    com.tencent.smtt.utils.TbsLog.i(r1, r3)     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L77
                    goto L42
                L39:
                    r3 = move-exception
                    goto L56
                L3b:
                    r3 = move-exception
                    r5 = r2
                    goto L78
                L3e:
                    r3 = move-exception
                    r5 = r2
                    goto L56
                L41:
                    r5 = r2
                L42:
                    com.tencent.smtt.utils.FileUtil.a(r2, r4)
                    com.tencent.smtt.utils.TbsLog.i(r1, r0)
                    com.tencent.smtt.utils.FileUtil.a(r5)
                    com.tencent.smtt.utils.FileUtil.a(r4)
                    goto L6f
                L4f:
                    r3 = move-exception
                    r4 = r2
                    r5 = r4
                    goto L78
                L53:
                    r3 = move-exception
                    r4 = r2
                    r5 = r4
                L56:
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
                    r6.<init>()     // Catch: java.lang.Throwable -> L77
                    java.lang.String r7 = "MultiProcessSyncInit exception: "
                    r6.append(r7)     // Catch: java.lang.Throwable -> L77
                    java.lang.String r3 = android.util.Log.getStackTraceString(r3)     // Catch: java.lang.Throwable -> L77
                    r6.append(r3)     // Catch: java.lang.Throwable -> L77
                    java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L77
                    com.tencent.smtt.utils.TbsLog.w(r1, r3)     // Catch: java.lang.Throwable -> L77
                    goto L42
                L6f:
                    java.lang.Runnable r0 = r2
                    if (r0 == 0) goto L76
                    r0.run()
                L76:
                    return
                L77:
                    r3 = move-exception
                L78:
                    com.tencent.smtt.utils.FileUtil.a(r2, r4)
                    com.tencent.smtt.utils.TbsLog.i(r1, r0)
                    com.tencent.smtt.utils.FileUtil.a(r5)
                    com.tencent.smtt.utils.FileUtil.a(r4)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.AnonymousClass3.run():void");
            }
        };
        thread.setName("tbsSyncWaiter");
        thread.start();
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message messageObtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            messageObtain.obj = tbsDownloaderCallback;
        }
        messageObtain.arg1 = 0;
        messageObtain.arg1 = z ? 1 : 0;
        messageObtain.arg2 = z2 ? 1 : 0;
        messageObtain.sendToTarget();
    }

    public static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    public static boolean a(Context context, int i2) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i2 > 0 && i2 < 45114;
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i2 = -102;
        } else {
            String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
            e = string;
            if (TextUtils.isEmpty(string) || com.tencent.smtt.utils.b.a(e)) {
                return true;
            }
            TbsLog.e(LOGTAG, "can not support x86 devices!!");
            i2 = -104;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(android.content.Context r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(android.content.Context, boolean, boolean):boolean");
    }

    @TargetApi(11)
    private static boolean a(String str, int i2, boolean z, boolean z2, boolean z3) throws Exception {
        int i3;
        JSONObject jSONObject;
        String str2;
        boolean z4;
        Integer num;
        String str3;
        String str4;
        int tbsVersion;
        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + ";isNeedInstall=" + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (TextUtils.isEmpty(str)) {
            tbsDownloadConfig.setDownloadInterruptCode(-108);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject2 = new JSONObject(str);
        int i4 = jSONObject2.getInt("RET");
        if (i4 != 0) {
            tbsDownloadConfig.setDownloadInterruptCode(-109);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i4);
            return false;
        }
        int i5 = jSONObject2.getInt("RESPONSECODE");
        String string = jSONObject2.getString("DOWNLOADURL");
        String strOptString = jSONObject2.optString("URLLIST", BuildConfig.FLAVOR);
        int i6 = jSONObject2.getInt("TBSAPKSERVERVERSION");
        if (QbSdk.b(c, i6)) {
            tbsDownloadConfig.setDownloadInterruptCode(-126);
            return false;
        }
        int i7 = jSONObject2.getInt("DOWNLOADMAXFLOW") * 2;
        int i8 = jSONObject2.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i9 = jSONObject2.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i10 = jSONObject2.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j2 = jSONObject2.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j3 = jSONObject2.getLong("TBSAPKFILESIZE");
        long jOptLong = jSONObject2.optLong("RETRY_INTERVAL", 0L);
        int iOptInt = jSONObject2.optInt("FLOWCTR", -1);
        int iOptInt2 = jSONObject2.optInt("USEX5", 1);
        h();
        g();
        if (iOptInt2 == 0 && (tbsVersion = QbSdk.getTbsVersion(c)) != 0) {
            a(tbsVersion);
        }
        try {
            if (!TextUtils.isEmpty(string)) {
                string.contains(BuildConfig.FLAVOR + i6);
            }
            i3 = i10;
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            i3 = i10;
            sb.append("throwable is ");
            sb.append(Log.getStackTraceString(th));
            TbsLog.i(LOGTAG, sb.toString());
        }
        int iOptInt3 = jSONObject2.optInt("USEBBACKUPVER", 0);
        try {
            iOptInt3 = jSONObject2.getInt("USEBBACKUPVER");
        } catch (Exception unused) {
        }
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(iOptInt3));
        String strOptString2 = jSONObject2.optString("PKGMD5", null);
        int iOptInt4 = jSONObject2.optInt("RESETX5", 0);
        jSONObject2.optInt("UPLOADLOG", 0);
        jSONObject2.optInt("RESETDECOUPLECORE", 0);
        String strOptString3 = jSONObject2.optString("SETTOKEN", BuildConfig.FLAVOR);
        boolean z5 = jSONObject2.optInt("RESETTOKEN", 0) != 0;
        boolean z6 = jSONObject2.optInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT", 1) != 0;
        int iOptInt5 = jSONObject2.optInt("RESETTODECOUPLECORE", 0);
        synchronized (f) {
            if (z5) {
                jSONObject = jSONObject2;
                str2 = strOptString2;
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, BuildConfig.FLAVOR);
            } else {
                str2 = strOptString2;
                jSONObject = jSONObject2;
            }
            if (!TextUtils.isEmpty(strOptString3) && strOptString3.length() == 96) {
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, strOptString3 + "&" + com.tencent.smtt.utils.h.c());
            }
        }
        if (iOptInt4 == 1) {
            tbsDownloadConfig.setDownloadInterruptCode(-110);
            QbSdk.reset(c, iOptInt5 == 1);
            str3 = LOGTAG;
            str4 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
        } else {
            if (!z6) {
                tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z6);
            }
            long retryIntervalInSeconds = TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            if (iOptInt == 1) {
                if (jOptLong > 604800) {
                    jOptLong = 604800;
                }
                if (jOptLong > 0) {
                    retryIntervalInSeconds = jOptLong;
                }
                TbsLog.w(LOGTAG, "Download is Flowed, next download request is " + retryIntervalInSeconds + "s later");
                if (TbsShareManager.isThirdPartyApp(c)) {
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.FALSE);
                    tbsDownloadConfig.commit();
                    tbsDownloadConfig.setDownloadInterruptCode(TbsCommonCode.DOWNLOAD_FLOW_CANCEL);
                    return false;
                }
            }
            if (getRetryIntervalInSeconds() >= 0) {
                retryIntervalInSeconds = getRetryIntervalInSeconds();
            }
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
            if (TextUtils.isEmpty(string) && TbsShareManager.isThirdPartyApp(c)) {
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.FALSE);
                tbsDownloadConfig.commit();
                tbsDownloadConfig.setDownloadInterruptCode(-124);
                str3 = LOGTAG;
                str4 = "[TbsDownloader.readResponse] blank url,current app is third app...";
            } else {
                TbsLog.i(LOGTAG, "in response responseCode is " + i5);
                if (i5 == 0) {
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i5));
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.FALSE);
                    tbsDownloadConfig.setDownloadInterruptCode(-111);
                    tbsDownloadConfig.commit();
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #5,responseCode=0");
                    return false;
                }
                int i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                if (i11 > i6) {
                    g.b();
                    m.a().l(c);
                }
                if (TbsShareManager.isThirdPartyApp(c)) {
                    z4 = false;
                } else {
                    int iD = m.a().d(c, 0);
                    z4 = iD >= i6;
                    TbsLog.i(LOGTAG, "tmpCoreVersion is " + iD + " tbsDownloadVersion is" + i6);
                }
                if (i2 >= i6 || TextUtils.isEmpty(string) || z4) {
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.FALSE);
                    tbsDownloadConfig.commit();
                    tbsDownloadConfig.setDownloadInterruptCode(TextUtils.isEmpty(string) ? -124 : i6 <= 0 ? -125 : i2 >= i6 ? -127 : -112);
                    TbsLog.i(LOGTAG, "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i6 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string);
                    return false;
                }
                if (string.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                    num = 0;
                } else {
                    g.b();
                    num = 0;
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, null);
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, null);
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i6));
                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i6);
                if (i6 > 0) {
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, num);
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i5));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i7));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i8));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i9));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i3));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j2));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j3));
                tbsDownloadConfig.commit();
                if (str2 != null) {
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str2);
                }
                if (z2 || !z3 || !m.a().b(c, i6)) {
                    if (!z) {
                        tbsDownloadConfig.setDownloadInterruptCode(Core.GpuNotSupported);
                    }
                    Map<String, Object> map = tbsDownloadConfig.mSyncMap;
                    Boolean bool = Boolean.TRUE;
                    map.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, bool);
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                    if (jSONObject.optInt("stop_pre_oat", 0) == 1) {
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, bool);
                    }
                    tbsDownloadConfig.commit();
                    return true;
                }
                tbsDownloadConfig.setDownloadInterruptCode(Core.StsNotImplemented);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.FALSE);
                str3 = LOGTAG;
                str4 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
            }
        }
        TbsLog.i(str3, str4);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r7) {
        /*
            java.lang.String r0 = "ISO8859-1"
            java.lang.String r1 = "UTF-8"
            java.lang.String r2 = com.tencent.smtt.sdk.TbsDownloader.b
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lf
            java.lang.String r7 = com.tencent.smtt.sdk.TbsDownloader.b
            return r7
        Lf:
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L25
            byte[] r6 = r4.getBytes(r1)     // Catch: java.lang.Exception -> L25
            r5.<init>(r6, r0)     // Catch: java.lang.Exception -> L25
            r4 = r5
            goto L26
        L25:
        L26:
            java.lang.String r5 = "1.0"
            if (r4 != 0) goto L2e
        L2a:
            r3.append(r5)
            goto L37
        L2e:
            int r6 = r4.length()
            if (r6 <= 0) goto L2a
            r3.append(r4)
        L37:
            java.lang.String r4 = "; "
            r3.append(r4)
            java.lang.String r5 = r2.getLanguage()
            if (r5 == 0) goto L59
            java.lang.String r5 = r5.toLowerCase()
            r3.append(r5)
            java.lang.String r2 = r2.getCountry()
            if (r2 == 0) goto L5e
            java.lang.String r5 = "-"
            r3.append(r5)
            java.lang.String r2 = r2.toLowerCase()
            goto L5b
        L59:
            java.lang.String r2 = "en"
        L5b:
            r3.append(r2)
        L5e:
            java.lang.String r2 = android.os.Build.VERSION.CODENAME
            java.lang.String r5 = "REL"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L8a
            java.lang.String r7 = com.tencent.smtt.utils.s.a(r7)
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L77
            byte[] r1 = r7.getBytes(r1)     // Catch: java.lang.Exception -> L77
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L77
            r7 = r2
            goto L78
        L77:
        L78:
            if (r7 != 0) goto L7e
            r3.append(r4)
            goto L8a
        L7e:
            int r0 = r7.length()
            if (r0 <= 0) goto L8a
            r3.append(r4)
            r3.append(r7)
        L8a:
            java.lang.String r7 = android.os.Build.ID
            java.lang.String r0 = ""
            if (r7 != 0) goto L91
            r7 = r0
        L91:
            java.lang.String r1 = "[一-龥]"
            java.lang.String r7 = r7.replaceAll(r1, r0)
            java.lang.String r0 = " Build/"
            if (r7 != 0) goto La4
            r3.append(r0)
            java.lang.String r7 = "00"
        La0:
            r3.append(r7)
            goto Lae
        La4:
            int r1 = r7.length()
            if (r1 <= 0) goto Lae
            r3.append(r0)
            goto La0
        Lae:
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r0 = 0
            r7[r0] = r3
            java.lang.String r0 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1"
            java.lang.String r7 = java.lang.String.format(r0, r7)
            com.tencent.smtt.sdk.TbsDownloader.b = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.b(android.content.Context):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(final boolean z, boolean z2, boolean z3, boolean z4) throws JSONException {
        final TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        Map<String, Object> map = QbSdk.o;
        if (map != null && map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.o.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
            tbsDownloadConfig.setDownloadInterruptCode(-131);
            return false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (m.a().c(c)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
            tbsDownloadConfig.setDownloadInterruptCode(-132);
            return false;
        }
        if (e == null) {
            String strA = com.tencent.smtt.utils.b.a();
            e = strA;
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, strA);
            tbsDownloadConfig.commit();
        }
        if (!TextUtils.isEmpty(e) && !com.tencent.smtt.utils.b.a(e)) {
            tbsDownloadConfig.setDownloadInterruptCode(-104);
            TbsLog.i(LOGTAG, "TbsDownloader sendRequest cpu is invalid:" + e);
            return false;
        }
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
        tbsDownloadConfig.commit();
        JSONObject jSONObjectA = a(z, z2, z3);
        int iOptInt = jSONObjectA.optInt("TBSV", -1);
        if (iOptInt != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (TbsShareManager.isThirdPartyApp(c)) {
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(jCurrentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
            }
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(jCurrentTimeMillis));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, com.tencent.smtt.utils.b.a(c, TBS_METADATA));
            tbsDownloadConfig.commit();
        }
        if (iOptInt != -1 || z3) {
            try {
                String strD = com.tencent.smtt.utils.o.a(c).d();
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + strD);
                if (z) {
                    o = jSONObjectA;
                } else {
                    p = jSONObjectA;
                }
                if (z) {
                    return true;
                }
                try {
                    String strA2 = com.tencent.smtt.utils.g.a(strD, jSONObjectA.toString().getBytes("utf-8"), new g.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                        @Override // com.tencent.smtt.utils.g.a
                        public void a(int i2) {
                            TbsDownloadConfig tbsDownloadConfig2;
                            int i3;
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                            tbsDownloadConfig.commit();
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i2);
                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i2 == 200) {
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                tbsDownloadConfig.commit();
                            }
                            if (i2 >= 300) {
                                if (z) {
                                    tbsDownloadConfig2 = tbsDownloadConfig;
                                    i3 = -107;
                                } else {
                                    tbsDownloadConfig2 = tbsDownloadConfig;
                                    i3 = Core.StsBadPoint;
                                }
                                tbsDownloadConfig2.setDownloadInterruptCode(i3);
                            }
                        }
                    }, false);
                    if (!TextUtils.isEmpty(strA2) && strA2.contains("HttpError")) {
                        TbsLog.i(LOGTAG, "Cfg Request error: " + strA2);
                        TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                        tbsLogInfo.setErrorCode(-129);
                        tbsLogInfo.setFailDetail(strA2);
                        TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                    }
                    return a(strA2, iOptInt, z, z2, z4);
                } catch (Throwable th) {
                    th = th;
                    TbsLog.i(LOGTAG, "sendrequest return false " + Log.getStackTraceString(th));
                    th.printStackTrace();
                    tbsDownloadConfig.setDownloadInterruptCode(-106);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            tbsDownloadConfig.setDownloadInterruptCode(-113);
        }
        return false;
    }

    private static synchronized void c() {
        if (h == null) {
            h = TbsHandlerThread.getInstance();
            try {
                g = new k(c);
                d = new Handler(h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) throws JSONException, IOException {
                        int i2 = message.what;
                        if (i2 == 109) {
                            if (TbsDownloader.g != null) {
                                TbsDownloader.g.e();
                                return;
                            }
                            return;
                        }
                        if (i2 == 110) {
                            if (TbsDownloader.c != null) {
                                TbsDownloadConfig.getInstance(TbsDownloader.c).saveDownloadInterruptCode();
                                return;
                            }
                            return;
                        }
                        switch (i2) {
                            case 100:
                                boolean z = message.arg1 == 1;
                                boolean zB = TbsDownloader.b(true, false, false, message.arg2 == 1);
                                Object obj = message.obj;
                                if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + zB);
                                    String str = (TbsDownloader.c == null || TbsDownloader.c.getApplicationContext() == null || TbsDownloader.c.getApplicationContext().getApplicationInfo() == null) ? BuildConfig.FLAVOR : TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                                    if (!zB || z) {
                                        ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(zB, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    } else if (TbsConfig.APP_WX.equals(str) || TbsConfig.APP_QQ.equals(str)) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + zB);
                                        ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(zB, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    }
                                }
                                if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && zB) {
                                    TbsDownloader.startDownload(TbsDownloader.c);
                                    break;
                                }
                                break;
                            case 101:
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.c);
                                if (Apn.getApnType(TbsDownloader.c) != 3 && !QbSdk.canDownloadWithoutWifi()) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "not wifi,no need send request");
                                    tbsDownloadConfig.setDownloadInterruptCode(Core.OpenCLApiCallError);
                                    QbSdk.n.onDownloadFinish(111);
                                    QbSdk.n.onInstallFinish(243);
                                    break;
                                } else {
                                    TbsLog.i(TbsDownloader.LOGTAG, "---getting download file lock...");
                                    FileOutputStream fileOutputStreamB = FileUtil.b(TbsDownloader.c, true, "tbs_download_lock_file");
                                    if (fileOutputStreamB == null) {
                                        tbsDownloadConfig.setDownloadInterruptCode(Core.StsObjectNotFound);
                                        QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.STARTDOWNLOAD_LOCKED_IO_FAILED);
                                        QbSdk.n.onInstallFinish(243);
                                        TbsLog.w(TbsDownloader.LOGTAG, "download file-lock file io exception");
                                        break;
                                    } else {
                                        FileLock fileLockA = FileUtil.a(TbsDownloader.c, fileOutputStreamB);
                                        if (fileLockA == null) {
                                            TbsLog.i(TbsDownloader.LOGTAG, "download file-lock locked, core is downloading");
                                            tbsDownloadConfig.setDownloadInterruptCode(Core.StsInplaceNotSupported);
                                            FileUtil.a(fileOutputStreamB);
                                            if (QbSdk.c() == null) {
                                                QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
                                                QbSdk.n.onInstallFinish(243);
                                                break;
                                            } else {
                                                TbsDownloader.a(TbsDownloader.c, new Runnable() { // from class: com.tencent.smtt.sdk.TbsDownloader.1.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
                                                        QbSdk.n.onInstallFinish(243);
                                                    }
                                                });
                                                break;
                                            }
                                        } else {
                                            boolean z2 = message.arg1 == 1;
                                            if (TbsDownloader.b(false, z2, false, true)) {
                                                if (z2 && m.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "needStartDownload, but try local install core firstly");
                                                    QbSdk.n.onDownloadFinish(122);
                                                    QbSdk.n.onInstallFinish(243);
                                                    tbsDownloadConfig.setDownloadInterruptCode(Core.StsNotImplemented);
                                                } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                                    TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(Core.StsAssert);
                                                    TbsLog.i(TbsDownloader.LOGTAG, "start download in apk downloader...");
                                                    TbsDownloader.g.a(z2, false);
                                                } else {
                                                    tbsDownloadConfig.setDownloadInterruptCode(-133);
                                                    QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.STARTDOWNLOAD_NEEDDOWNLOAD_KEY_ERROR);
                                                }
                                                TbsLog.i(TbsDownloader.LOGTAG, "------freeDownloadFileLock...");
                                                FileUtil.a(fileLockA, fileOutputStreamB);
                                                break;
                                            } else {
                                                int currentDownloadInterruptCode = TbsDownloadConfig.getInstance(TbsDownloader.c).getCurrentDownloadInterruptCode();
                                                TbsLog.i(TbsDownloader.LOGTAG, "No need to download, code is " + currentDownloadInterruptCode);
                                                QbSdk.n.onDownloadFinish(currentDownloadInterruptCode);
                                            }
                                            QbSdk.n.onInstallFinish(243);
                                            TbsLog.i(TbsDownloader.LOGTAG, "------freeDownloadFileLock...");
                                            FileUtil.a(fileLockA, fileOutputStreamB);
                                        }
                                    }
                                }
                                break;
                            case 102:
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                int iK = m.a().k(TbsDownloader.c);
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + iK);
                                TbsDownloader.g.b(iK);
                                TbsLogReport.getInstance(TbsDownloader.c).dailyReport();
                                break;
                            case 103:
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                if (message.arg1 == 0) {
                                    m.a().a((Context) message.obj, true);
                                    break;
                                }
                                break;
                        }
                    }
                };
            } catch (Exception e2) {
                j = true;
                TbsLog.e(LOGTAG, "TbsApkDownloader init has Exception, " + Log.getStackTraceString(e2));
            }
        }
    }

    @TargetApi(11)
    public static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        k.b(context);
        int i2 = Build.VERSION.SDK_INT;
        (i2 >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (i2 >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    private static boolean d() {
        try {
            return TbsDownloadConfig.getInstance(c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, BuildConfig.FLAVOR).equals(e().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    private static JSONArray e() {
        if (!TbsShareManager.isThirdPartyApp(c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int tbsVersion = QbSdk.getTbsVersion(c);
        if (tbsVersion > 0) {
            jSONArray.put(tbsVersion);
        }
        return jSONArray;
    }

    private static boolean f() {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else {
            if (FileUtil.b(c)) {
                if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                    long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                    if (j2 >= tbsDownloadConfig.getDownloadMaxflow()) {
                        TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                        i2 = -120;
                    }
                }
                return true;
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    private static void g() {
        File fileO = m.o(c);
        if (fileO == null) {
            return;
        }
        File[] fileArrListFiles = fileO.listFiles();
        Pattern patternCompile = Pattern.compile("tbs_switch_disable_(.*)");
        for (File file : fileArrListFiles) {
            if (patternCompile.matcher(file.getName()).find() && file.isFile() && file.exists() && file.canRead()) {
                TbsLog.i(LOGTAG, "clearTbsCoreDisableFlagFiles: " + file.getName() + "; res: " + file.delete());
            }
        }
    }

    public static String getBackupFileName(boolean z) {
        return getBackupFileName(z, 0);
    }

    public static String getBackupFileName(boolean z, int i2) {
        boolean zC = i2 == 64 ? true : i2 == 32 ? false : com.tencent.smtt.utils.b.c();
        return z ? zC ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : zC ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return m.a().f(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return m.a().f(context);
    }

    public static int getNextPostInterval(Context context) {
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
        return Math.max((int) (((tbsDownloadConfig.getRetryInterval() * 1000) - (System.currentTimeMillis() - j2)) / 1000), 0);
    }

    public static synchronized boolean getOverSea(Context context) {
        if (!n) {
            n = true;
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                m = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + m);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + m);
        }
        return m;
    }

    public static long getRetryIntervalInSeconds() {
        return u;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static void h() throws IOException {
        File file = new File(m.o(c), "switch_disable_check");
        if (file.exists()) {
            return;
        }
        try {
            TbsLog.i(LOGTAG, "addSwitchDisableCheckFlag status: " + file.createNewFile());
        } catch (IOException e2) {
            TbsLog.i(LOGTAG, BuildConfig.FLAVOR + e2);
        }
    }

    private static void i() {
        Handler handler = d;
        if (handler != null) {
            handler.obtainMessage(110).sendToTarget();
        }
    }

    public static boolean isDownloadForeground() {
        k kVar = g;
        return kVar != null && kVar.c();
    }

    public static synchronized boolean isDownloading() {
        TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + a);
        return a;
    }

    public static boolean isTbsCoreDisabledBySwitch(Context context, int i2) {
        return new File(m.o(context), "tbs_switch_disable_" + i2).exists();
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        int i2;
        TbsShareManager.mHasQueried = true;
        Context applicationContext = context.getApplicationContext();
        c = applicationContext;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(applicationContext);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        TbsLog.initIfNeed(context);
        TbsLog.i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        m.a().b(context, f.a == 0);
        int iB = m.a().b(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + iB);
        if (iB != 0) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.a = 129;
            tbsLogInfo.setFailDetail("code=2" + iB);
        }
        if (iB < 0) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + iB);
            tbsDownloadConfig.setDownloadInterruptCode(-128);
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        if (m.a) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1 Static Installing, return false");
            tbsDownloadConfig.setDownloadInterruptCode(-130);
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2 Not shouldDoNeedDownload, return false");
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        c();
        if (j) {
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3 TbsApkDownloader init Exception, return false");
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean zA = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + zA);
        if (zA) {
            a(z2, tbsDownloaderCallback, z3);
            i2 = -114;
        } else {
            i2 = TbsCommonCode.DOWNLOAD_NO_NEED_REQUEST;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        boolean zContains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + zContains);
        boolean z4 = (zContains || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z4 + ",hasNeedDownloadKey=" + zContains);
        if (!z4) {
            int iK = m.a().k(c);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + iK + ",needSendRequest=" + zA);
            if (zA || iK <= 0) {
                d.removeMessages(103);
                if (iK <= 0 && !zA) {
                    Message.obtain(d, 103, 0, 0, c).sendToTarget();
                }
            }
        } else if (f()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] NEEDDOWNLOAD_WILL_STARTDOWNLOAD");
        } else {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z4 = false;
        }
        if (!zA && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(z4, 0);
        }
        i();
        return z4;
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != m.a().f(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
    }

    public static void pauseDownload() {
        TbsLog.i(LOGTAG, "called pauseDownload,downloader=" + g);
        k kVar = g;
        if (kVar != null) {
            kVar.d();
        }
    }

    public static void resumeDownload() {
        TbsLog.i(LOGTAG, "called resumeDownload,downloader=" + g);
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(109);
            d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        c = context.getApplicationContext();
    }

    public static void setRetryIntervalInSeconds(Context context, long j2) {
        if (context == null) {
            return;
        }
        if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
            u = j2;
        }
        TbsLog.i(LOGTAG, "mRetryIntervalInSeconds is " + u);
    }

    @Deprecated
    public static boolean startDecoupleCoreIfNeeded() {
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        int i2 = 1;
        if (TbsShareManager.isThirdPartyApp(context)) {
            int i3 = i + 1;
            i = i3;
            if (i3 > 1) {
                TbsLog.w(LOGTAG, "[Warning] for privacy security, TBS Only allow startDownload 1 times each process");
                QbSdk.n.onDownloadFinish(127);
                return;
            }
        }
        if (QbSdk.d()) {
            TbsLog.w(LOGTAG, "[warning] using private CDN mode, default downloader can not startDownload.");
            QbSdk.n.onDownloadFinish(135);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        c = applicationContext;
        TbsLog.initIfNeed(applicationContext);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        tbsDownloadConfig.setDownloadInterruptCode(-200);
        TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
        if (m.a) {
            tbsDownloadConfig.setDownloadInterruptCode(-130);
            QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.NEEDDOWNLOAD_STATIC_INSTALLING);
            return;
        }
        m.a().b(context, f.a == 0);
        int iB = m.a().b(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + iB);
        if (iB < 0) {
            tbsDownloadConfig.setDownloadInterruptCode(-128);
            QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.NEEDDOWNLOAD_TMPCORE_PREPARING);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + iB);
            return;
        }
        a = true;
        if (Build.VERSION.SDK_INT < 8) {
            tbsDownloadConfig.setDownloadInterruptCode(Core.StsBadSize);
            QbSdk.n.onDownloadFinish(TbsListener.ErrorCode.STARTDOWNLOAD_API_LEVEL_BELOW_FROYO);
            return;
        }
        c();
        if (j) {
            tbsDownloadConfig.setDownloadInterruptCode(Core.StsDivByZero);
            QbSdk.n.onDownloadFinish(121);
            return;
        }
        if (z) {
            stopDownload();
        }
        d.removeMessages(101);
        d.removeMessages(100);
        Message messageObtain = Message.obtain(d, 101, QbSdk.n);
        if (!z) {
            i2 = 0;
        }
        messageObtain.arg1 = i2;
        messageObtain.sendToTarget();
    }

    public static void stopDownload() {
        if (j) {
            return;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
        k kVar = g;
        if (kVar != null) {
            kVar.a();
        }
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(100);
            d.removeMessages(101);
            d.removeMessages(108);
        }
    }
}
