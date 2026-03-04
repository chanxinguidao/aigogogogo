package I1I.Ilil.IL1Iii.I1I;

import android.content.Context;
import com.nx.assist.lua.ApkLoader;
import java.io.File;
import java.util.Hashtable;
import java.util.Map;

/* compiled from: PluginManager.java */
/* renamed from: I1I.Ilil.IL1Iii.I1I.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static Context f2547IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static Map<String, ApkLoader> f2548ILil = new Hashtable();

    /* renamed from: I1I, reason: collision with root package name */
    public static String f2546I1I = null;

    public static void IL1Iii(Context context) {
        f2547IL1Iii = context;
        File filesDir = context.getFilesDir();
        filesDir.mkdir();
        File file = new File(filesDir, I1I.IL1Iii.IL1Iii(new byte[]{68, 14, 69, 86, 11, 89, 85, 18, 91}, I1I.IL1Iii.IL1Iii(new byte[]{1, 0, 3, 84, 82, 0}, I1I.IL1Iii.IL1Iii(new byte[]{6, 85, 5, 82, 4, 84}, "37674c"))));
        file.mkdir();
        f2546I1I = file.getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0599 A[Catch: Exception -> 0x0629, TryCatch #4 {Exception -> 0x0629, blocks: (B:60:0x0593, B:62:0x0599, B:63:0x059d, B:66:0x05a9, B:67:0x0603, B:68:0x0607), top: B:82:0x0593 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0651 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.nx.assist.lua.ApkLoader ILil(java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: I1I.Ilil.IL1Iii.I1I.lLi1LL.ILil(java.lang.String):com.nx.assist.lua.ApkLoader");
    }
}
