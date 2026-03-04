package com.tencent.smtt.sdk.stat;

import IL1Iii.IL1Iii;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.StatementImpl;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsCoreLoadStat;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.h;
import com.tencent.smtt.utils.o;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    public static byte[] a;
    private static IL1Iii b;
    private static Map<String, String> c;

    static {
        try {
            a = "65dRa93L".getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(android.content.Context r2) {
        /*
            r2 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L18
            r0.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = "cpuabi"
            boolean r1 = com.tencent.smtt.utils.b.c()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L11
            java.lang.String r1 = "64"
            goto L13
        L11:
            java.lang.String r1 = "32"
        L13:
            r0.put(r2, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r2 = r0
        L18:
            r0 = r2
        L19:
            if (r0 != 0) goto L1e
            java.lang.String r2 = ""
            goto L22
        L1e:
            java.lang.String r2 = r0.toString()
        L22:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:70|3|(14:(1:12)|74|14|15|83|16|(2:17|(1:19)(1:84))|20|(1:22)(1:(1:24)(2:25|26))|72|27|(2:32|78)|54|55)(1:7)|8|74|14|15|83|16|(3:17|(0)(0)|19)|20|(0)(0)|72|27|(0)|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        r2 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        r2 = r7;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a3, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
    
        if (r2 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b0, code lost:
    
        if (r3 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        r3.close();
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        if (r2 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d5, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d9, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00da, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00dd, code lost:
    
        if (r3 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00df, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e3, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e4, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e7, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        throw r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[Catch: all -> 0x0094, Exception -> 0x0098, LOOP:0: B:17:0x003d->B:19:0x0044, LOOP_END, TryCatch #11 {Exception -> 0x0098, all -> 0x0094, blocks: (B:16:0x003b, B:17:0x003d, B:19:0x0044, B:20:0x005d, B:24:0x0068, B:25:0x0077), top: B:83:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b A[Catch: IOException -> 0x008f, TRY_ENTER, TRY_LEAVE, TryCatch #7 {IOException -> 0x008f, blocks: (B:32:0x008b, B:53:0x00b2), top: B:79:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x005d A[EDGE_INSN: B:84:0x005d->B:20:0x005d BREAK  A[LOOP:0: B:17:0x003d->B:19:0x0044], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.net.HttpURLConnection r7, java.lang.String r8, boolean r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(java.net.HttpURLConnection, java.lang.String, boolean):java.lang.String");
    }

    public static void a(IL1Iii iL1Iii, Context context) throws ProtocolException {
        String strSubstring;
        String strSubstring2;
        StringBuilder sb;
        String str;
        String string;
        String str2;
        com.tencent.smtt.utils.b.b(context, iL1Iii.f269lLi1LL);
        iL1Iii.f263Ll1 = com.tencent.smtt.utils.b.a();
        if (Build.VERSION.SDK_INT < 8) {
            return;
        }
        JSONObject jSONObjectB = null;
        if (a == null) {
            try {
                a = "65dRa93L".getBytes("utf-8");
            } catch (UnsupportedEncodingException unused) {
                a = null;
                TbsLog.e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
            }
        }
        if (a == null) {
            string = "Post failed -- POST_DATA_KEY is null!";
        } else {
            String string2 = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, BuildConfig.FLAVOR);
            if (TextUtils.isEmpty(string2)) {
                strSubstring = BuildConfig.FLAVOR;
                strSubstring2 = strSubstring;
            } else {
                strSubstring2 = string2.substring(0, string2.indexOf("&"));
                strSubstring = string2.substring(string2.indexOf("&") + 1, string2.length());
            }
            boolean z = TextUtils.isEmpty(strSubstring2) || strSubstring2.length() != 96 || TextUtils.isEmpty(strSubstring) || strSubstring.length() != 24;
            try {
                o oVarA = o.a();
                if (z) {
                    str2 = oVarA.b() + h.a().b();
                } else {
                    str2 = oVarA.e() + strSubstring2;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(20000);
                if (Build.VERSION.SDK_INT > 13) {
                    httpURLConnection.setRequestProperty("Connection", "close");
                }
                try {
                    jSONObjectB = b(iL1Iii, context);
                } catch (Exception e) {
                    TbsLog.i(e);
                }
                if (jSONObjectB != null) {
                    try {
                        TbsLog.i("sdkreport", "Post jsonData.toString() is " + jSONObjectB.toString());
                        byte[] bytes = jSONObjectB.toString().getBytes("utf-8");
                        byte[] bArrA = z ? h.a().a(bytes) : h.a(bytes, strSubstring);
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArrA.length));
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(bArrA);
                            outputStream.flush();
                            if (httpURLConnection.getResponseCode() == 200) {
                                TbsLog.i("SDKPVReport", "Post successful!");
                                a(context, a(httpURLConnection, strSubstring, z));
                            } else {
                                TbsLog.e("SDKPVReport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail(BuildConfig.FLAVOR + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_PV_UPLOAD_STAT, tbsLogInfo);
                            }
                            return;
                        } catch (Throwable th) {
                            TbsLog.e("SDKPVReport", "Post failed -- exceptions:" + th.getMessage());
                            TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                            tbsLogInfo2.setErrorCode(126);
                            tbsLogInfo2.setFailDetail(th);
                            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_PV_UPLOAD_STAT, tbsLogInfo2);
                            return;
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                string = "post -- jsonData is null!";
            } catch (IOException e2) {
                e = e2;
                sb = new StringBuilder();
                str = "Post failed -- IOException:";
                sb.append(str);
                sb.append(e);
                string = sb.toString();
                TbsLog.e("sdkreport", string);
            } catch (AssertionError e3) {
                e = e3;
                sb = new StringBuilder();
                str = "Post failed -- AssertionError:";
                sb.append(str);
                sb.append(e);
                string = sb.toString();
                TbsLog.e("sdkreport", string);
            } catch (Exception e4) {
                e = e4;
                sb = new StringBuilder();
                str = "Post failed -- Exception:";
                sb.append(str);
                sb.append(e);
                string = sb.toString();
                TbsLog.e("sdkreport", string);
            } catch (NoClassDefFoundError e5) {
                e = e5;
                sb = new StringBuilder();
                str = "Post failed -- NoClassDefFoundError:";
                sb.append(str);
                sb.append(e);
                string = sb.toString();
                TbsLog.e("sdkreport", string);
            }
        }
        TbsLog.e("sdkreport", string);
    }

    private static void a(Context context, int i) {
        TbsLog.i("HttpUtils", "updatePVConfig command is " + i);
        if (i == 1) {
            TbsPVConfig.getInstance(context).clear();
        }
        if (i == 2) {
            TbsPVConfig.getInstance(context).update(c);
        }
    }

    private static void a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                a(context, 1);
                return;
            }
            c = new HashMap();
            for (String str2 : str.split("\\|")) {
                try {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length == 2) {
                        a(context, strArrSplit[0], strArrSplit[1]);
                    }
                } catch (Exception e) {
                    TbsLog.i(e);
                }
            }
            int iC = c(context);
            TbsLog.i("HttpUtils", "readResponse, after processSwitchKeyValue mMapFromResponse is " + c.toString() + " commandForUpdatePVC is " + iC);
            a(context, iC);
        } catch (Exception e2) {
            TbsLog.i(e2);
        }
    }

    private static void a(Context context, String str, String str2) {
        TbsLog.i("HttpUtils", "PV Config Receive. Key: " + str + ", value: " + str2);
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if ("resetCfg24".equals(str) && "true".equals(str2)) {
            d(context);
        } else {
            c.put(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7 A[Catch: all -> 0x013b, TryCatch #2 {all -> 0x013b, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c6, B:33:0x00da, B:35:0x00e0, B:37:0x00e4, B:39:0x00ea, B:40:0x00ec, B:42:0x00f2, B:44:0x00f6, B:46:0x00fc, B:47:0x00fe, B:50:0x010b, B:52:0x010f, B:60:0x011f, B:62:0x0129, B:63:0x0131, B:53:0x0112, B:56:0x0118, B:30:0x00c0), top: B:72:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd A[Catch: all -> 0x013b, TryCatch #2 {all -> 0x013b, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c6, B:33:0x00da, B:35:0x00e0, B:37:0x00e4, B:39:0x00ea, B:40:0x00ec, B:42:0x00f2, B:44:0x00f6, B:46:0x00fc, B:47:0x00fe, B:50:0x010b, B:52:0x010f, B:60:0x011f, B:62:0x0129, B:63:0x0131, B:53:0x0112, B:56:0x0118, B:30:0x00c0), top: B:72:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0 A[Catch: all -> 0x013b, TryCatch #2 {all -> 0x013b, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c6, B:33:0x00da, B:35:0x00e0, B:37:0x00e4, B:39:0x00ea, B:40:0x00ec, B:42:0x00f2, B:44:0x00f6, B:46:0x00fc, B:47:0x00fe, B:50:0x010b, B:52:0x010f, B:60:0x011f, B:62:0x0129, B:63:0x0131, B:53:0x0112, B:56:0x0118, B:30:0x00c0), top: B:72:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2 A[Catch: all -> 0x013b, TryCatch #2 {all -> 0x013b, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c6, B:33:0x00da, B:35:0x00e0, B:37:0x00e4, B:39:0x00ea, B:40:0x00ec, B:42:0x00f2, B:44:0x00f6, B:46:0x00fc, B:47:0x00fe, B:50:0x010b, B:52:0x010f, B:60:0x011f, B:62:0x0129, B:63:0x0131, B:53:0x0112, B:56:0x0118, B:30:0x00c0), top: B:72:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129 A[Catch: all -> 0x013b, TryCatch #2 {all -> 0x013b, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c6, B:33:0x00da, B:35:0x00e0, B:37:0x00e4, B:39:0x00ea, B:40:0x00ec, B:42:0x00f2, B:44:0x00f6, B:46:0x00fc, B:47:0x00fe, B:50:0x010b, B:52:0x010f, B:60:0x011f, B:62:0x0129, B:63:0x0131, B:53:0x0112, B:56:0x0118, B:30:0x00c0), top: B:72:0x0073 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, boolean r11, long r12, boolean r14) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }

    private static boolean a(Map<String, String> map, Map<String, String> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            String str = BuildConfig.FLAVOR;
            String value2 = value == null ? BuildConfig.FLAVOR : entry.getValue();
            if (map2.get(entry.getKey()) != null) {
                str = map2.get(entry.getKey());
            }
            if (!value2.equals(str)) {
                return false;
            }
        }
        return true;
    }

    private static String b(Context context) throws NoSuchAlgorithmException {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                byte[] bArrDigest = messageDigest.digest();
                if (bArrDigest != null) {
                    StringBuilder sb = new StringBuilder(BuildConfig.FLAVOR);
                    if (bArrDigest != null && bArrDigest.length > 0) {
                        for (int i = 0; i < bArrDigest.length; i++) {
                            String upperCase = Integer.toHexString(bArrDigest[i] & StatementImpl.USES_VARIABLES_UNKNOWN).toUpperCase();
                            if (i > 0) {
                                sb.append(":");
                            }
                            if (upperCase.length() < 2) {
                                sb.append(0);
                            }
                            sb.append(upperCase);
                        }
                        return sb.toString();
                    }
                    return null;
                }
            }
        } catch (Exception e) {
            TbsLog.i(e);
        }
        return null;
    }

    private static JSONObject b(IL1Iii iL1Iii, Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("APPNAME", iL1Iii.f2691ILil);
            jSONObject.put("TIME", iL1Iii.f2690I1I);
            jSONObject.put("QUA2", iL1Iii.f261IL);
            jSONObject.put("LC", iL1Iii.f2692Ilil);
            jSONObject.put("GUID", iL1Iii.f269lLi1LL);
            jSONObject.put("IMEI", iL1Iii.f265iILLL1);
            jSONObject.put("IMSI", iL1Iii.f262IiL);
            jSONObject.put("MAC", iL1Iii.f264L11I);
            jSONObject.put("PV", iL1Iii.f266lIiI);
            jSONObject.put("CORETYPE", iL1Iii.f260ILl);
            jSONObject.put("APPVN", iL1Iii.Lil);
            jSONObject.put("APPMETADATA", iL1Iii.f270il);
            jSONObject.put("VERSION_CODE", iL1Iii.ILL);
            jSONObject.put("CPU", iL1Iii.f263Ll1);
            String str = iL1Iii.LlLI1;
            if (str == null) {
                str = "0";
            }
            jSONObject.put("SIGNATURE", str);
            String strA = a(context);
            TbsLog.i("sdkreport", "addInfo is " + strA);
            if (!TextUtils.isEmpty(strA)) {
                jSONObject.put("EXT_INFO", strA);
            }
            jSONObject.put("PROTOCOL_VERSION", 3);
            jSONObject.put("ANDROID_ID", iL1Iii.f268llL1ii);
            jSONObject.put("HOST_COREVERSION", 0);
            jSONObject.put("DECOUPLE_COREVERSION", 0);
            jSONObject.put("WIFICONNECTEDTIME", iL1Iii.f267lIlii);
            jSONObject.put("CORE_EXIST", iL1Iii.iIi1);
            int loadErrorCode = TbsCoreLoadStat.getLoadErrorCode();
            if (iL1Iii.iIi1 <= 0) {
                jSONObject.put("TBS_ERROR_CODE", TbsDownloadConfig.getInstance(context).getDownloadInterruptCode());
            } else {
                jSONObject.put("TBS_ERROR_CODE", loadErrorCode);
            }
            if (loadErrorCode == -1) {
                TbsLog.e("sdkreport", "ATTENTION: Load errorCode missed!");
            }
            try {
                if (QbSdk.getTID() != null && (iL1Iii.f2691ILil.equals(TbsConfig.APP_QQ) || iL1Iii.f2691ILil.equals(TbsConfig.APP_WX))) {
                    String tid = QbSdk.getTID();
                    jSONObject.put("TID", tid);
                    jSONObject.put("TIDTYPE", 0);
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            TbsLog.e("sdkreport", "getPostData exception!");
            return null;
        }
    }

    private static int c(Context context) {
        Map<String, String> map = c;
        if (map == null || map.size() == 0) {
            return 1;
        }
        Map<String, String> pVCLocal = TbsPVConfig.getInstance(context).getPVCLocal();
        TbsLog.i("HttpUtils", "getCommandForUpdatePVC, mMapPVCLocal is " + pVCLocal.toString());
        return (pVCLocal == null || pVCLocal.size() == 0 || !a(c, pVCLocal)) ? 2 : 0;
    }

    private static void d(Context context) {
        SharedPreferences.Editor editorEdit = TbsDownloadConfig.getInstance(context).mPreferences.edit();
        editorEdit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
        editorEdit.apply();
    }
}
