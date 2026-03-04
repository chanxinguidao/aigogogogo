package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.FileLock;

/* loaded from: classes.dex */
public abstract class X5Downloader implements ProgressListener {
    private final Context a;
    private final QbSdk.PrivateCDNMode b;
    private String c;
    private String d;
    private File e;
    private File f;
    private long g;
    private String h;
    private int i;
    private DownloadDelegate l;
    private FileLock n;
    private FileOutputStream o;
    private HttpURLConnection t;
    private int v;
    private String w;
    private int j = 4;
    private int k = 10000;
    private volatile boolean m = false;
    private int p = 0;
    private int q = 0;
    private int r = 30000;
    private boolean s = false;
    private long u = -1;
    private boolean x = false;
    private boolean y = false;
    private final StringBuilder z = new StringBuilder();
    private int A = 0;
    private String B = BuildConfig.FLAVOR;

    public interface DownloadDelegate {
        void download(X5Downloader x5Downloader, String str, File file);
    }

    public X5Downloader(Context context) {
        throw new com.tencent.smtt.utils.a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02ca, code lost:
    
        b(r11, "user cancel download");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0189, code lost:
    
        b(r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x019f, code lost:
    
        b(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        r3 = -1;
        r0 = "other http code come up: " + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        r2.append(r3);
        b(r0, r2.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0363 A[Catch: all -> 0x03a9, TryCatch #5 {all -> 0x03a9, blocks: (B:164:0x035f, B:166:0x0363, B:169:0x0368, B:171:0x0370, B:178:0x038a, B:183:0x039b), top: B:194:0x035f }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.X5Downloader.a():void");
    }

    private void a(int i, String str) {
        this.A = i;
        this.B = str;
    }

    private void a(long j) throws InterruptedException {
        int i = this.p + 1;
        this.p = i;
        if (j <= 0) {
            j = (i == 1 || i == 2) ? 5000 * i : (i == 3 || i == 4) ? 25000L : 50000L;
        }
        try {
            Thread.sleep(j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(QbSdk.PrivateCDNMode privateCDNMode) {
        if (this.b == privateCDNMode) {
            return;
        }
        throw new UnsupportedOperationException("you are expected use " + privateCDNMode.name() + ".Current mode is " + privateCDNMode.name() + ". Plz check QbSdk.usePrivateCDN(PrivateCDNMode)");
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
                TbsLog.e("X5Downloader", "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
        this.t = httpURLConnection2;
        httpURLConnection2.setRequestProperty("User-Agent", TbsDownloader.b(this.a));
        this.t.setRequestProperty("Accept-Encoding", "identity");
        this.t.setRequestMethod("GET");
        this.t.setInstanceFollowRedirects(false);
        this.t.setConnectTimeout(this.k);
        this.t.setReadTimeout(this.r);
    }

    private boolean a(boolean z) {
        boolean zRenameTo;
        File file = z ? this.f : this.e;
        if (this.e == null || !file.exists()) {
            a(-14, "target file not exist.");
            return false;
        }
        String strA = com.tencent.smtt.utils.a.a(file);
        String str = this.h;
        if (str == null || !str.equals(strA)) {
            a(-11, "md5 not match");
            return false;
        }
        long j = this.g;
        if (j == 0 || j != file.length()) {
            a(-12, "size not match. current: " + file.length());
            return false;
        }
        int i = this.i;
        if (i == 0 || i != com.tencent.smtt.utils.a.a(this.a, file)) {
            a(-15, "core version not match");
            return false;
        }
        if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(com.tencent.smtt.utils.b.a(this.a, false, file))) {
            a(-13, "core sig invalid.");
            return false;
        }
        if (!z) {
            Exception e = null;
            try {
                zRenameTo = this.e.renameTo(this.f);
            } catch (Exception e2) {
                e = e2;
                zRenameTo = false;
            }
            if (!zRenameTo) {
                a(-17, "reason: " + e);
                return false;
            }
        }
        i();
        return true;
    }

    private long b() {
        File file = this.e;
        if (file == null || !file.exists()) {
            return 0L;
        }
        return this.e.length();
    }

    private void b(int i, String str) {
        h();
        TbsLog.i("X5Downloader", "innerOnFailed, code: " + i + ", msg: " + str);
        onFailed(i, str);
    }

    private void c() {
        int apnType = Apn.getApnType(this.a);
        String apnInfo = Apn.getApnInfo(this.a);
        String str = this.w;
        if (!(str == null && this.v == -1) && apnType == this.v && apnInfo.equals(str)) {
            return;
        }
        this.w = apnInfo;
        this.v = apnType;
    }

    private boolean d() throws IOException {
        int i;
        String str;
        FileOutputStream fileOutputStreamB = FileUtil.b(this.a, true, "x5dl.lock");
        this.o = fileOutputStreamB;
        if (fileOutputStreamB != null) {
            FileLock fileLockA = FileUtil.a(this.a, fileOutputStreamB);
            this.n = fileLockA;
            if (fileLockA != null) {
                return true;
            }
            i = -2;
            str = "Other Process Downloading";
        } else {
            i = -1;
            str = "lock fos is null";
        }
        b(i, str);
        return false;
    }

    private void e() throws IOException {
        FileUtil.a(this.n, this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(this.a).mPreferences;
        if (sharedPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWLOAD_FLOWCTR, 0) == 1) {
            this.c = BuildConfig.FLAVOR;
            b(-20, "meet flow control.");
            return;
        }
        String string = sharedPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, BuildConfig.FLAVOR);
        this.c = string;
        if (BuildConfig.FLAVOR.equals(string)) {
            b(-20, "meet flow control.");
        } else {
            TbsLog.i("X5Downloader", "start delegate download progress...");
            this.l.download(this, this.c, this.f);
        }
    }

    private void g() {
        File file = this.e;
        if (file == null || !file.exists()) {
            return;
        }
        FileUtil.b(file);
    }

    private void h() {
        this.y = false;
        this.m = false;
        this.x = false;
        this.p = 0;
        this.q = 0;
        this.r = 30000;
        this.s = false;
        this.t = null;
        this.u = -1L;
    }

    private void i() {
        TbsDownloadConfig.getInstance(this.a).mPreferences.edit().putString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, BuildConfig.FLAVOR).apply();
    }

    private void j() {
        h();
        TbsLog.i("X5Downloader", "download and verify x5 finished, prepare to install");
        if (this.f.exists()) {
            m.a().a(this.a, this.f.getAbsolutePath(), this.i);
        }
        TbsLog.i("X5Downloader", "download and install finished.");
        onFinished();
    }

    public final void notifyDownloadFinished() {
        a(QbSdk.PrivateCDNMode.SELF_IMPL);
        if (a(true)) {
            j();
        } else {
            b(this.A, this.B);
        }
    }

    @Override // com.tencent.smtt.sdk.ProgressListener
    public void onProgress(int i) {
    }

    public final X5Downloader setConnectTimesOut(int i) {
        if (i > 0) {
            this.k = i;
            return this;
        }
        throw new IllegalArgumentException("can not set ConnectTimesOut <= 0, input is: " + i);
    }

    public final X5Downloader setDownloadDelegate(DownloadDelegate downloadDelegate) {
        a(QbSdk.PrivateCDNMode.SELF_IMPL);
        this.l = downloadDelegate;
        return this;
    }

    public final X5Downloader setDownloadUrl(String str) {
        if (str.contains("imtt.qq.com")) {
            throw new IllegalArgumentException("you can't set TBS official domain");
        }
        a(QbSdk.PrivateCDNMode.OFFICIAL_IMPL);
        this.c = str;
        return this;
    }

    public final X5Downloader setMaxRetryTimes(int i) {
        if (i > 0) {
            this.j = i;
            return this;
        }
        throw new IllegalArgumentException("can not set MaxRetryTimes <= 0, input is: " + i);
    }

    public final void startDownload() {
        if (this.b == QbSdk.PrivateCDNMode.SELF_IMPL && this.l == null) {
            throw new IllegalStateException("is SELF_IMPL mode, but delegate is null. Please set setDownloadDelegate()");
        }
        String str = this.c;
        if (str == null || str.equals(BuildConfig.FLAVOR)) {
            b(-18, "url is empty, [OFFICIAL_IMPL] plz setDownloadUrl. [SELF_IMPL] Maybe flow control.");
            return;
        }
        if (this.i == 0) {
            b(-19, "No config version, please check whether TbsVersionController.checkVersion is call. Need more help please contact with x5tbs@tencent.com");
            return;
        }
        if (QbSdk.getTbsVersion(this.a) != this.i && !a(true)) {
            Thread thread = new Thread() { // from class: com.tencent.smtt.sdk.X5Downloader.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws InterruptedException, IOException {
                    if (X5Downloader.this.b == QbSdk.PrivateCDNMode.SELF_IMPL) {
                        X5Downloader.this.f();
                    } else {
                        TbsLog.i("X5Downloader", "Delegate is null, try to start default download.");
                        X5Downloader.this.a();
                    }
                }
            };
            thread.setName("thread-x5dl");
            thread.start();
        } else {
            j();
            TbsLog.i("X5Downloader", "local version match, no need to download: " + this.i);
        }
    }
}
