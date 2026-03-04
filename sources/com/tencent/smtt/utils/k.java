package com.tencent.smtt.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.flexbox.BuildConfig;
import com.mysql.jdbc.StatementImpl;
import com.tencent.smtt.sdk.TbsPrivacyAccess;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* loaded from: classes.dex */
public class k {
    private static SharedPreferences a;
    private static SharedPreferences.Editor b;

    private static String a() {
        return Build.FINGERPRINT + new Random().nextInt(2147483646);
    }

    public static String a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("tsui", 0);
        a = sharedPreferences;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("tsui", BuildConfig.FLAVOR);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        StringBuilder sb = new StringBuilder();
        String strA = a();
        String strG = b.g(context);
        String strC = c(context);
        String strReplace = b(context).replace("-", BuildConfig.FLAVOR);
        if (strA != null && strA.length() > 0) {
            sb.append(strA);
            sb.append("|");
        }
        if (strG != null && strG.length() > 0) {
            sb.append(strG);
            sb.append("|");
        }
        if (strC != null && strC.length() > 0) {
            sb.append(strC);
            sb.append("|");
        }
        if (strReplace != null && strReplace.length() > 0) {
            sb.append(strReplace);
        }
        if (sb.length() > 0) {
            String strA2 = a(sb.toString());
            if (!TextUtils.isEmpty(strA2)) {
                a(context, "tsui", strA2);
                return strA2;
            }
        }
        String strReplace2 = UUID.randomUUID().toString().replace("-", BuildConfig.FLAVOR);
        a(context, "tsui", strReplace2);
        return strReplace2;
    }

    public static String a(String str) {
        try {
            String strA = a(b(str));
            return strA.length() > 0 ? strA : BuildConfig.FLAVOR;
        } catch (Exception e) {
            TbsLog.w("SDKUID", "encrypt sdkuid failed, origin is " + str + "reason: " + e);
            return BuildConfig.FLAVOR;
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & StatementImpl.USES_VARIABLES_UNKNOWN);
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
        }
        return sb.toString().toUpperCase(Locale.CHINA);
    }

    private static void a(Context context, String str, String str2) {
        if (a == null) {
            a = context.getApplicationContext().getSharedPreferences("tsui", 0);
        }
        SharedPreferences.Editor editorEdit = a.edit();
        b = editorEdit;
        editorEdit.putString(str, str2);
        b.commit();
    }

    private static String b(Context context) {
        try {
            String strA = s.a(context);
            int iNextInt = new Random().nextInt(2147483646);
            return new UUID((BuildConfig.FLAVOR + iNextInt + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.DEVICE.length() % 10) + (Build.HARDWARE.length() % 10) + (Build.ID.length() % 10) + (strA.length() % 10) + (Build.PRODUCT.length() % 10) + (c(context).length() % 10)).hashCode(), c(context).hashCode()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    private static byte[] b(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        } catch (Exception unused) {
            return BuildConfig.FLAVOR.getBytes();
        }
    }

    private static String c(Context context) {
        try {
            String configurePrivacy = TbsPrivacyAccess.getConfigurePrivacy(context, TbsPrivacyAccess.ConfigurablePrivacy.SERIAL, BuildConfig.FLAVOR);
            if (!TextUtils.isEmpty(configurePrivacy) && !configurePrivacy.contains("unknown")) {
                return configurePrivacy;
            }
            return a();
        } catch (Exception unused) {
            return "unknown";
        }
    }
}
