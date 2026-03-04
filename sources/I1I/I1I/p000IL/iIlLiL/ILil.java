package I1I.I1I.p000IL.iIlLiL;

import I1I.IL1Iii;
import android.util.Log;
import com.main.utils.zip.ZipEntry;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Map;

/* compiled from: Zip.java */
/* loaded from: classes.dex */
public class ILil {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r3 = new java.io.File(r19);
        r3.createNewFile();
        r0 = new java.io.FileOutputStream(r3);
        r3 = new byte[1024];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        r5 = r4.read(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (r5 == (-1)) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r0.write(r3, 0, r5);
        r0.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r4.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean IL1Iii(java.lang.String r17, java.lang.String r18, java.lang.String r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.I1I.p000IL.iIlLiL.ILil.IL1Iii(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean ILil(String str, Map<String, String> map) throws Exception {
        I1I i1i = null;
        try {
            try {
                I1I i1i2 = new I1I(new FileInputStream(str));
                while (true) {
                    try {
                        ZipEntry zipEntryLLL = i1i2.LLL();
                        if (zipEntryLLL != null) {
                            String strIL1Iii = zipEntryLLL.IL1Iii();
                            if (!zipEntryLLL.ILil() && map.containsKey(strIL1Iii)) {
                                File file = new File(map.get(strIL1Iii));
                                if (!file.getParentFile().exists()) {
                                    file.getParentFile().mkdirs();
                                }
                                if (file.exists()) {
                                    file.delete();
                                }
                                file.createNewFile();
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = i1i2.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i);
                                    fileOutputStream.flush();
                                }
                                fileOutputStream.close();
                            }
                        } else {
                            try {
                                break;
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        i1i = i1i2;
                        Log.i(IL1Iii.IL1Iii(new byte[]{119, 110}, IL1Iii.IL1Iii(new byte[]{10, 6, 87, 2, 4, 10}, IL1Iii.IL1Iii(new byte[]{0, 6, 91, 6, 3, 0}, "369432"))), IL1Iii.IL1Iii(new byte[]{65, 8, 74, 15, 64, 25, 81, 20, 66, 92}, IL1Iii.IL1Iii(new byte[]{82, 82, 9, 83, 8, 91}, IL1Iii.IL1Iii(new byte[]{80, 80, 15, 84, 12, 80}, "6d6a42"))) + e.toString());
                        try {
                            i1i.close();
                        } catch (Exception unused2) {
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        i1i = i1i2;
                        try {
                            i1i.close();
                        } catch (Exception unused3) {
                        }
                        throw th;
                    }
                }
                i1i2.close();
                return true;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
