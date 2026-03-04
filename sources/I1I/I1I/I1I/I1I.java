package I1I.I1I.I1I;

import I1I.I1I.I1I.ILil;
import I1I.I1I.p000IL.lIlii;
import android.app.DownloadManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.main.app.Native;
import com.main.request.CheckRequest;
import com.main.request.CheckResponse;
import com.xjfz.R;
import java.io.File;
import java.util.HashMap;
import p039IL.C0074;
import retrofit2.Response;

/* compiled from: HxApi.java */
/* loaded from: classes.dex */
public class I1I {

    /* renamed from: Ilil, reason: collision with root package name */
    public static volatile I1I f2176Ilil;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f2179ILil;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public boolean f2178IL1Iii = false;

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f2177I1I = false;

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean f0IL = false;

    /* compiled from: HxApi.java */
    public class IL1Iii implements Runnable {

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ILil f2181ILil;

        public IL1Iii(ILil iLil) {
            this.f2181ILil = iLil;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0248  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0430 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1159
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.I1I.I1I.IL1Iii.run():void");
        }
    }

    /* compiled from: HxApi.java */
    public interface ILil {
        void IL1Iii();

        void ILil(Bitmap bitmap, String str, String str2, String str3);
    }

    static {
        I1I.IL1Iii.IL1Iii(new byte[]{15, 69, 102, 4, 80, 109, 8, 82, 64}, I1I.IL1Iii.IL1Iii(new byte[]{6, 6, 93, 82, 4, 83}, "e1d70a"));
    }

    public I1I(Context context) {
        new C0074();
        this.f2179ILil = context.getApplicationContext();
    }

    public static I1I Ilil(Context context) {
        if (f2176Ilil == null) {
            synchronized (I1I.class) {
                if (f2176Ilil == null) {
                    f2176Ilil = new I1I(context);
                }
            }
        }
        return f2176Ilil;
    }

    public synchronized boolean I1I(boolean z) {
        if (lIlii.Ll1(this.f2179ILil)) {
            return lIlii.m370I11(this.f2179ILil);
        }
        ILil.IL1Iii iL1Iii = (ILil.IL1Iii) I1I.I1I.I1I.ILil.IL1Iii().create(ILil.IL1Iii.class);
        String packageName = this.f2179ILil.getPackageName();
        String string = this.f2179ILil.getResources().getString(R.string.hashcode);
        String strM345lliiI1 = lIlii.m345lliiI1(this.f2179ILil);
        if (TextUtils.isEmpty(strM345lliiI1)) {
            strM345lliiI1 = I1I.IL1Iii.IL1Iii(new byte[]{87, 77, 10, 95}, I1I.IL1Iii.IL1Iii(new byte[]{88, 14, 86, 82, 86, 80}, "a60ab6"));
        }
        try {
            Response<CheckResponse> responseExecute = iL1Iii.ILil(new CheckRequest(packageName, string, strM345lliiI1)).execute();
            if (responseExecute != null) {
                CheckResponse checkResponseBody = responseExecute.body();
                if (checkResponseBody.getCode() != 200) {
                    return false;
                }
                CheckResponse.IL1Iii data = checkResponseBody.getData();
                String result = Native.getResult(data.I1I(), data.ILil(), data.IL1Iii());
                if (!TextUtils.isEmpty(result)) {
                    byte b = 90;
                    String[] strArrSplit = result.split(I1I.IL1Iii.IL1Iii(new byte[]{30, 21}, I1I.IL1Iii.IL1Iii(new byte[]{90, 5, 92, 82, 3, 1}, "b69e43")));
                    HashMap map = new HashMap();
                    int length = strArrSplit.length;
                    int i = 0;
                    while (i < length) {
                        String[] strArrSplit2 = strArrSplit[i].split(I1I.IL1Iii.IL1Iii(new byte[]{4}, I1I.IL1Iii.IL1Iii(new byte[]{b, 81, 80, 7, 2, 15}, "cea736")));
                        if (strArrSplit2.length == 2) {
                            map.put(strArrSplit2[0], strArrSplit2[1]);
                        }
                        i++;
                        b = 90;
                    }
                    if (map.get(I1I.IL1Iii.IL1Iii(new byte[]{21, 16, 85, 21, 65, 22}, I1I.IL1Iii.IL1Iii(new byte[]{86, 85, 86, 85, 80, 93}, "01b4d8"))) != null && ((String) map.get(I1I.IL1Iii.IL1Iii(new byte[]{65, 69, 2, 68, 77, 23}, I1I.IL1Iii.IL1Iii(new byte[]{86, 2, 2, 84, 11, 7}, "d3ad3c")))).compareTo(I1I.IL1Iii.IL1Iii(new byte[]{84}, I1I.IL1Iii.IL1Iii(new byte[]{84, 15, 0, 89, 82, 6}, "19d8c4"))) == 0) {
                        this.f0IL = true;
                        this.f2177I1I = true;
                        return true;
                    }
                    if (map.get(I1I.IL1Iii.IL1Iii(new byte[]{16, 22, 84, 22, 69, 16}, I1I.IL1Iii.IL1Iii(new byte[]{85, 91, 84, 85, 86, 87}, "69a7f4"))) != null && ((String) map.get(I1I.IL1Iii.IL1Iii(new byte[]{74, 68, 86, 70, 69, 18}, I1I.IL1Iii.IL1Iii(new byte[]{88, 82, 5, 1, 2, 80}, "ab2321")))).compareTo(I1I.IL1Iii.IL1Iii(new byte[]{86}, I1I.IL1Iii.IL1Iii(new byte[]{82, 87, 82, 87, 86, 82}, "4cdeb4"))) == 0) {
                        this.f0IL = true;
                        this.f2177I1I = false;
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f0IL) {
            return this.f2177I1I;
        }
        return true;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m0IL(String str, String str2, String str3) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setAllowedNetworkTypes(3);
        request.setNotificationVisibility(1);
        String str4 = System.currentTimeMillis() + str2 + I1I.IL1Iii.IL1Iii(new byte[]{31, 89, 64, 82}, I1I.IL1Iii.IL1Iii(new byte[]{1, 9, 1, 11, 80, 80}, "011233"));
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        Uri uriFromFile = Uri.fromFile(new File(externalStoragePublicDirectory, str4));
        request.setDestinationUri(uriFromFile);
        Log.i(I1I.IL1Iii.IL1Iii(new byte[]{123, 110}, I1I.IL1Iii.IL1Iii(new byte[]{13, 4, 85, 1, 0, 82}, "82f987")), uriFromFile.toString());
        request.setTitle(str2);
        request.setDescription(str3);
        request.setMimeType(I1I.IL1Iii.IL1Iii(new byte[]{85, 69, 71, 90, 95, 86, 85, 65, 94, 89, 88, 26, 66, 91, 83, 24, 87, 91, 80, 71, 88, 95, 82, 27, 68, 84, 84, 93, 87, 82, 81, 24, 86, 68, 85, 93, 93, 67, 82}, I1I.IL1Iii.IL1Iii(new byte[]{4, 83, 4, 85, 2, 7}, "0f3c42")));
        long jEnqueue = ((DownloadManager) this.f2179ILil.getSystemService(I1I.IL1Iii.IL1Iii(new byte[]{87, 14, 66, 10, 13, 9, 82, 5}, I1I.IL1Iii.IL1Iii(new byte[]{10, 85, 84, 1, 84, 2}, "94ae5d")))).enqueue(request.setVisibleInDownloadsUi(false));
        lIlii.lILi1lLl(this.f2179ILil, I1I.IL1Iii.IL1Iii(new byte[]{-47, -89, -67, -128, -23, -121, -48, -113, -72, -115, -37, -118, -48, -113, -98, 73, -127, -67, -126, -47, -77, -28, -128, -105, -69, -46, -68, -54, -126, -116, -111, -47, -84, -64, -127, -85, -65, -45, -117, -18, -114, -118, -119, -33, -116, -2, -125, -115, -110}, I1I.IL1Iii.IL1Iii(new byte[]{6, 85, 10, 86, 2, 7}, "2b93d0")));
        SharedPreferences.Editor editorEdit = this.f2179ILil.getSharedPreferences(I1I.IL1Iii.IL1Iii(new byte[]{84, 65, 92, 81, 84, 87}, I1I.IL1Iii.IL1Iii(new byte[]{1, 86, 10, 3, 84, 7}, "9e21f7")), 0).edit();
        editorEdit.putLong(I1I.IL1Iii.IL1Iii(new byte[]{83, 72, 15, 43, 7}, I1I.IL1Iii.IL1Iii(new byte[]{5, 14, 6, 7, 87, 80}, "76be44")), jEnqueue);
        editorEdit.putString(I1I.IL1Iii.IL1Iii(new byte[]{87, 69, 15, 40, 13, 83, 82, 96, 22, 8}, I1I.IL1Iii.IL1Iii(new byte[]{7, 7, 2, 80, 80, 3}, "12f421")), str4);
        editorEdit.commit();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1iILLL1(ILil iLil) {
        new Thread(new IL1Iii(iLil)).start();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2lLi1LL() {
        this.f2178IL1Iii = true;
    }
}
