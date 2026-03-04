package org.apache.harmony.awt.internal.nls;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes.dex */
public class Messages {
    private static ResourceBundle bundle;

    static {
        try {
            bundle = setLocale(Locale.getDefault(), "org.apache.harmony.awt.internal.nls.messages");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String format(java.lang.String r9, java.lang.Object[] r10) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r9.length()
            int r2 = r10.length
            int r2 = r2 * 20
            int r1 = r1 + r2
            r0.<init>(r1)
            int r1 = r10.length
            java.lang.String[] r2 = new java.lang.String[r1]
            r3 = 0
            r4 = 0
        L12:
            int r5 = r10.length
            if (r4 < r5) goto La3
            r5 = 123(0x7b, float:1.72E-43)
        L17:
            int r10 = r9.indexOf(r5, r3)
            if (r10 >= 0) goto L33
            int r10 = r9.length()
            if (r3 >= r10) goto L2e
            int r10 = r9.length()
            java.lang.String r9 = r9.substring(r3, r10)
            r0.append(r9)
        L2e:
            java.lang.String r9 = r0.toString()
            return r9
        L33:
            if (r10 == 0) goto L4f
            int r4 = r10 + (-1)
            char r6 = r9.charAt(r4)
            r7 = 92
            if (r6 != r7) goto L4f
            r6 = 1
            if (r10 == r6) goto L49
            java.lang.String r3 = r9.substring(r3, r4)
            r0.append(r3)
        L49:
            r0.append(r5)
            int r10 = r10 + 1
            goto L66
        L4f:
            int r4 = r9.length()
            int r4 = r4 + (-3)
            if (r10 <= r4) goto L68
            int r10 = r9.length()
            java.lang.String r10 = r9.substring(r3, r10)
            r0.append(r10)
            int r10 = r9.length()
        L66:
            r3 = r10
            goto L17
        L68:
            int r4 = r10 + 1
            char r6 = r9.charAt(r4)
            r7 = 10
            int r6 = java.lang.Character.digit(r6, r7)
            byte r6 = (byte) r6
            if (r6 < 0) goto L99
            int r7 = r10 + 2
            char r7 = r9.charAt(r7)
            r8 = 125(0x7d, float:1.75E-43)
            if (r7 == r8) goto L82
            goto L99
        L82:
            java.lang.String r3 = r9.substring(r3, r10)
            r0.append(r3)
            if (r6 < r1) goto L91
            java.lang.String r3 = "<missing argument>"
            r0.append(r3)
            goto L96
        L91:
            r3 = r2[r6]
            r0.append(r3)
        L96:
            int r10 = r10 + 3
            goto L66
        L99:
            java.lang.String r10 = r9.substring(r3, r4)
            r0.append(r10)
            r3 = r4
            goto L17
        La3:
            r5 = r10[r4]
            if (r5 != 0) goto Lac
            java.lang.String r5 = "<null>"
            r2[r4] = r5
            goto Lb4
        Lac:
            r5 = r10[r4]
            java.lang.String r5 = r5.toString()
            r2[r4] = r5
        Lb4:
            int r4 = r4 + 1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.harmony.awt.internal.nls.Messages.format(java.lang.String, java.lang.Object[]):java.lang.String");
    }

    public static String getString(String str) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return "Missing message: " + str;
        }
    }

    public static ResourceBundle setLocale(final Locale locale, final String str) {
        final ClassLoader classLoader = null;
        try {
            return (ResourceBundle) AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: org.apache.harmony.awt.internal.nls.Messages.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    String str2 = str;
                    Locale locale2 = locale;
                    ClassLoader systemClassLoader = classLoader;
                    if (systemClassLoader == null) {
                        systemClassLoader = ClassLoader.getSystemClassLoader();
                    }
                    return ResourceBundle.getBundle(str2, locale2, systemClassLoader);
                }
            });
        } catch (MissingResourceException unused) {
            return null;
        }
    }

    public static String getString(String str, Object obj) {
        return getString(str, new Object[]{obj});
    }

    public static String getString(String str, int i) {
        return getString(str, new Object[]{Integer.toString(i)});
    }

    public static String getString(String str, char c) {
        return getString(str, new Object[]{String.valueOf(c)});
    }

    public static String getString(String str, Object obj, Object obj2) {
        return getString(str, new Object[]{obj, obj2});
    }

    public static String getString(String str, Object[] objArr) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle != null) {
            try {
                str = resourceBundle.getString(str);
            } catch (MissingResourceException unused) {
            }
        }
        return format(str, objArr);
    }
}
