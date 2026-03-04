package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class k {
    private static int d = 5;
    private static int e = 1;
    private static final String[] f = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    private boolean C;
    private Context g;
    private String h;
    private String i;
    private String j;
    private File k;
    private long l;
    private boolean o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private HttpURLConnection t;
    private String u;
    private final TbsLogReport.TbsLogInfo v;
    private String w;
    private int x;
    private boolean y;
    private Handler z;
    private boolean c = false;
    private int m = 30000;
    private int n = 20000;
    private boolean A = false;
    private int B = d;
    public String[] a = null;
    public int b = 0;

    public k(Context context) throws NullPointerException {
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        this.v = TbsLogReport.getInstance(applicationContext).tbsLogInfo();
        this.u = "tbs_downloading_" + this.g.getPackageName();
        File fileO = m.o(this.g);
        this.k = fileO;
        Objects.requireNonNull(fileO, "TbsCorePrivateDir is null!");
        f();
        this.w = null;
        this.x = -1;
    }

    private long a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.v.setDownConsumeTime(jCurrentTimeMillis - j);
        this.v.setDownloadSize(j2);
        return jCurrentTimeMillis;
    }

    private String a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    private void a(int i, String str, boolean z) {
        if (z || this.p > this.B) {
            this.v.setErrorCode(i);
            this.v.setFailDetail(str);
        }
    }

    private void a(long j) throws InterruptedException {
        this.p++;
        if (j <= 0) {
            try {
                j = m();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    public static void a(Context context) {
        try {
            TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld #00");
            File fileA = m.a().a(context, context.getDir("tbs_64", 0));
            FileUtil.b(fileA);
            if (fileA != null) {
                TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + fileA.getAbsolutePath());
            }
            File fileA2 = m.a().a(context, context.getDir("tbs", 0));
            FileUtil.b(fileA2);
            if (fileA2 != null) {
                TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + fileA2.getAbsolutePath());
            }
        } catch (Throwable th) {
            TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld stack is " + Log.getStackTraceString(th));
        }
    }

    private void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private void a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.t;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
        this.t = httpURLConnection2;
        httpURLConnection2.setRequestProperty("User-Agent", TbsDownloader.b(this.g));
        this.t.setRequestProperty("Accept-Encoding", "identity");
        this.t.setRequestMethod("GET");
        this.t.setInstanceFollowRedirects(false);
        this.t.setConnectTimeout(this.n);
        this.t.setReadTimeout(this.m);
    }

    public static void b(Context context) {
        try {
            m.a();
            File fileO = m.o(context);
            new File(fileO, "x5.tbs").delete();
            new File(fileO, "x5.tbs.temp").delete();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r10 != r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b(boolean r13, boolean r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.k.b(boolean, boolean):boolean");
    }

    private void c(boolean z) throws Throwable {
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
        Map<String, Object> map = tbsDownloadConfig.mSyncMap;
        Boolean bool = Boolean.FALSE;
        map.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, bool);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, bool);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        this.v.a = 100;
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        TbsDownloader.a(this.g);
        if (i == 5 || i == 3) {
            Bundle bundleA = a(i);
            if (bundleA == null) {
                TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess RESPONSECODE_TPATCH bundle is null ");
            } else {
                TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess RESPONSECODE_TPATCH bundle is " + bundleA);
                m.a().b(this.g, bundleA);
            }
        } else if (i > 10000) {
            b();
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, Boolean.TRUE);
            tbsDownloadConfig.commit();
        } else {
            m.a().a(this.g, new File(this.k, "x5.tbs").getAbsolutePath(), tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
        }
        a(this.g);
    }

    private boolean d(boolean z) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.k, "x5.tbs") : new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.b(file);
        }
        return true;
    }

    private void f() {
        this.p = 0;
        this.q = 0;
        this.l = -1L;
        this.j = null;
        this.o = false;
        this.r = false;
        this.s = false;
        this.y = false;
    }

    private void g() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.t;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.t = null;
        }
        int i = this.v.a;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest] download finish code: " + i);
        if (!this.r && this.y) {
            h();
        } else if (!this.c) {
            TbsDownloader.a = false;
        }
        TbsDownloadConfig.getInstance(this.g).saveDownloadInterruptCode();
        QbSdk.n.onDownloadFinish(i);
    }

    private void h() {
        this.v.setEventTime(System.currentTimeMillis());
        String apnInfo = Apn.getApnInfo(this.g);
        if (apnInfo == null) {
            apnInfo = BuildConfig.FLAVOR;
        }
        int apnType = Apn.getApnType(this.g);
        this.v.setApn(apnInfo);
        this.v.setNetworkType(apnType);
        if (apnType != this.x || !apnInfo.equals(this.w)) {
            this.v.setNetworkChange(0);
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.v;
        int i = tbsLogInfo.a;
        if ((i == 0 || i == 107) && tbsLogInfo.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.g) || !l())) {
            a(101, null, true);
        }
        TbsLogReport.getInstance(this.g).eventReport(TbsLogReport.EventType.TYPE_CDN_DOWNLOAD_STAT, this.v);
        this.v.resetArgs();
    }

    private void i() {
        int apnType = Apn.getApnType(this.g);
        String apnInfo = Apn.getApnInfo(this.g);
        String str = this.w;
        if (str != null || this.x != -1) {
            if (apnType == this.x && apnInfo.equals(str)) {
                return;
            } else {
                this.v.setNetworkChange(0);
            }
        }
        this.w = apnInfo;
        this.x = apnType;
    }

    private boolean j() {
        return new File(this.k, "x5.tbs.temp").exists();
    }

    private long k() {
        File file = new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    private boolean l() throws IOException {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream;
        boolean z = false;
        try {
            inputStream = Runtime.getRuntime().exec("ping www.qq.com").getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i = 0;
                    do {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains("TTL") || line.contains("ttl")) {
                                z = true;
                                break;
                            }
                            i++;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                return z;
                            } finally {
                                a(inputStream);
                                a(inputStreamReader);
                                a(bufferedReader);
                            }
                        }
                    } while (i < 5);
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            inputStream = null;
        }
        return z;
    }

    private long m() {
        int i = this.p;
        return (i == 1 || i == 2) ? i * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean n() {
        /*
            r8 = this;
            android.content.Context r0 = r8.g
            int r0 = com.tencent.smtt.utils.Apn.getApnType(r0)
            r1 = 1
            r2 = 0
            r3 = 3
            if (r0 != r3) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "TbsDownload"
            com.tencent.smtt.utils.TbsLog.i(r4, r3)
            r3 = 0
            if (r0 == 0) goto L80
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = "https://pms.mb.qq.com/rsp204"
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L6e
            java.net.URLConnection r0 = r0.openConnection()     // Catch: java.lang.Throwable -> L6e
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch: java.lang.Throwable -> L6e
            r0.setInstanceFollowRedirects(r2)     // Catch: java.lang.Throwable -> L6c
            r5 = 10000(0x2710, float:1.4013E-41)
            r0.setConnectTimeout(r5)     // Catch: java.lang.Throwable -> L6c
            r0.setReadTimeout(r5)     // Catch: java.lang.Throwable -> L6c
            r0.setUseCaches(r2)     // Catch: java.lang.Throwable -> L6c
            r0.getInputStream()     // Catch: java.lang.Throwable -> L6c
            int r5 = r0.getResponseCode()     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r6.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode="
            r6.append(r7)     // Catch: java.lang.Throwable -> L6c
            r6.append(r5)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L6c
            com.tencent.smtt.utils.TbsLog.i(r4, r6)     // Catch: java.lang.Throwable -> L6c
            r4 = 204(0xcc, float:2.86E-43)
            if (r5 != r4) goto L63
            r4 = 1
            goto L64
        L63:
            r4 = 0
        L64:
            if (r0 == 0) goto L81
            r0.disconnect()     // Catch: java.lang.Exception -> L6a
            goto L81
        L6a:
            goto L81
        L6c:
            r4 = move-exception
            goto L70
        L6e:
            r4 = move-exception
            r0 = r3
        L70:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L80
            r0.disconnect()     // Catch: java.lang.Exception -> L80
            goto L80
        L79:
            r1 = move-exception
            if (r0 == 0) goto L7f
            r0.disconnect()     // Catch: java.lang.Exception -> L7f
        L7f:
            throw r1
        L80:
            r4 = 0
        L81:
            if (r4 == 0) goto L86
            r8.A = r1
            goto L98
        L86:
            r8.A = r2
            android.os.Handler r0 = r8.z
            r1 = 150(0x96, float:2.1E-43)
            android.os.Message r0 = r0.obtainMessage(r1, r3)
            android.os.Handler r1 = r8.z
            r2 = 120000(0x1d4c0, double:5.9288E-319)
            r1.sendMessageDelayed(r0, r2)
        L98:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.k.n():boolean");
    }

    public Bundle a(int i) {
        File fileN = m.a().n(this.g);
        int iG = m.a().g(this.g);
        File file = new File(this.k, "x5.tbs");
        String absolutePath = file.exists() ? file.getAbsolutePath() : null;
        if (absolutePath == null) {
            TbsLog.i(TbsDownloader.LOGTAG, "getTpatchBundle tbsApkFile is " + file.getAbsolutePath());
            return null;
        }
        int i2 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        File fileE = m.a().e(this.g, 5);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", iG);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", fileN.getAbsolutePath());
        bundle.putString("new_apk_location", fileE.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        bundle.putString("core_type_tpatch", "not_stable");
        bundle.putInt("for_self_core", 1);
        return bundle;
    }

    public void a() {
        this.r = true;
        if (TbsShareManager.isThirdPartyApp(this.g)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.g).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            TbsLogReport.getInstance(this.g).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
    }

    public void a(boolean z) {
        a(z, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x04e2, code lost:
    
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-315);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04ed, code lost:
    
        if (r42 != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0581, code lost:
    
        a(113, "tbsApkFileSize=" + r8 + "  but contentLength=" + r41.l, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x05ae, code lost:
    
        a(101, "WifiNetworkUnAvailable", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-304);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x05c1, code lost:
    
        if (r42 != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0661, code lost:
    
        if (r41.a == null) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0668, code lost:
    
        if (b(true, r4) != false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x066a, code lost:
    
        if (r42 != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0670, code lost:
    
        if (b(false) == false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0672, code lost:
    
        r33 = r5;
        r27 = r9;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0679, code lost:
    
        r41.s = true;
        r33 = r5;
        r27 = r9;
        r5 = false;
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0685, code lost:
    
        r41.s = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x068a, code lost:
    
        if (r41.a == null) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x068c, code lost:
    
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x068e, code lost:
    
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-311);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0699, code lost:
    
        r33 = r5;
        r27 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x06c2, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, r26, true);
        r7 = new java.lang.StringBuilder();
        r7.append("downloadFlow=");
        r7.append(r5);
        r7.append(" downloadMaxflow=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x06d7, code lost:
    
        r8 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x06d9, code lost:
    
        r7.append(r8);
        a(112, r7.toString(), true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x06f1, code lost:
    
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x06f4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x06f5, code lost:
    
        r9 = r12;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x06fd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x06fe, code lost:
    
        r21 = r8;
        r9 = r12;
        r7 = r13;
        r13 = r31;
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0751, code lost:
    
        r33 = r5;
        r27 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0757, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0758, code lost:
    
        r8 = r0;
        r9 = r12;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x075d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x075e, code lost:
    
        r8 = r0;
        r9 = r12;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x08be, code lost:
    
        a(r12);
        a(r3);
        a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x08c9, code lost:
    
        if (r41.s != false) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x08cb, code lost:
    
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r41.g).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x08d6, code lost:
    
        if (r42 != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x096e, code lost:
    
        if (r42 == false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x098e, code lost:
    
        if (r42 != false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0145, code lost:
    
        r2.setDownloadInterruptCode(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:362:0x08ed A[Catch: all -> 0x0992, TryCatch #13 {all -> 0x0992, blocks: (B:360:0x08e6, B:362:0x08ed, B:366:0x08f5, B:368:0x08fd, B:373:0x0949, B:375:0x0952, B:376:0x0959, B:377:0x095d, B:383:0x0974), top: B:458:0x08e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x09a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x09fa A[EDGE_INSN: B:514:0x09fa->B:406:0x09fa BREAK  A[LOOP:0: B:37:0x0137->B:515:0x0137], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01df A[PHI: r5 r13 r16
  0x01df: PHI (r5v15 long) = 
  (r5v3 long)
  (r5v11 long)
  (r5v14 long)
  (r5v17 long)
  (r5v18 long)
  (r5v19 long)
  (r5v17 long)
  (r5v17 long)
  (r5v17 long)
  (r5v17 long)
  (r5v17 long)
  (r5v17 long)
  (r5v17 long)
 binds: [B:54:0x01dd, B:60:0x021a, B:407:0x0a05, B:105:0x0397, B:370:0x0943, B:352:0x08d6, B:210:0x05c3, B:144:0x044d, B:186:0x04ef, B:172:0x04c4, B:158:0x049b, B:136:0x0430, B:122:0x03d9] A[DONT_GENERATE, DONT_INLINE]
  0x01df: PHI (r13v3 java.lang.String) = 
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v2 java.lang.String)
  (r13v1 java.lang.String)
  (r13v5 java.lang.String)
  (r13v6 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
  (r13v1 java.lang.String)
 binds: [B:54:0x01dd, B:60:0x021a, B:407:0x0a05, B:105:0x0397, B:370:0x0943, B:352:0x08d6, B:210:0x05c3, B:144:0x044d, B:186:0x04ef, B:172:0x04c4, B:158:0x049b, B:136:0x0430, B:122:0x03d9] A[DONT_GENERATE, DONT_INLINE]
  0x01df: PHI (r16v7 boolean) = 
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v6 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v9 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
  (r16v2 boolean)
 binds: [B:54:0x01dd, B:60:0x021a, B:407:0x0a05, B:105:0x0397, B:370:0x0943, B:352:0x08d6, B:210:0x05c3, B:144:0x044d, B:186:0x04ef, B:172:0x04c4, B:158:0x049b, B:136:0x0430, B:122:0x03d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.tencent.smtt.sdk.TbsLogReport$TbsLogInfo] */
    /* JADX WARN: Type inference failed for: r41v0, types: [com.tencent.smtt.sdk.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 2842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.k.a(boolean, boolean):void");
    }

    public void b() {
        a();
        d(false);
        d(true);
    }

    public void b(int i) {
        if (m.a().p(this.g)) {
            m.a().c();
            try {
                File file = new File(this.k, "x5.tbs");
                int iA = com.tencent.smtt.utils.a.a(this.g, file);
                if (-1 == iA || (i > 0 && i == iA)) {
                    FileUtil.b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !n() && (!QbSdk.canDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.g))) || (strArr = this.a) == null || (i = this.b) < 0 || i >= strArr.length) {
            return false;
        }
        this.b = i + 1;
        this.j = strArr[i];
        this.p = 0;
        this.q = 0;
        this.l = -1L;
        this.o = false;
        this.r = false;
        this.s = false;
        this.y = false;
        return true;
    }

    public boolean c() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.C);
        return this.C;
    }

    public void d() {
        TbsLog.i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.c + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.c || !TbsDownloader.isDownloading()) {
            return;
        }
        a();
        this.c = true;
        this.y = false;
    }

    public void e() {
        TbsLog.i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.c + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.c && TbsDownloader.isDownloading()) {
            this.c = false;
            a(false);
        }
    }
}
