package I1I.I1I.ILil;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* compiled from: FileChangeMgr.java */
/* renamed from: I1I.I1I.ILil.ll丨L1ii, reason: invalid class name */
/* loaded from: classes.dex */
public class llL1ii {

    /* renamed from: I1I, reason: collision with root package name */
    public static llL1ii f2388I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public static final String f2390ILil = I1I.IL1Iii.IL1Iii(new byte[]{80, 94, 92, 83, 108, 80, 94, 86, 94, 81, 86, 108, 68, 82, 83, 89, 65, 87, 24, 68, 85, 68}, I1I.IL1Iii.IL1Iii(new byte[]{0, 4, 2, 5, 5, 7}, I1I.IL1Iii.IL1Iii(new byte[]{15, 5, 87, 81, 87, 7}, "96eba3")));

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final String f2389IL1Iii = llL1ii.class.getSimpleName();

    public static synchronized llL1ii IL1Iii() {
        if (f2388I1I == null) {
            f2388I1I = new llL1ii();
        }
        return f2388I1I;
    }

    public final long I1I(Context context) throws IOException {
        File file = new File(context.getFilesDir(), f2390ILil);
        if (!file.exists()) {
            return 0L;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    long j = objectInputStream.readLong();
                    objectInputStream.close();
                    fileInputStream.close();
                    return j;
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.e(f2389IL1Iii, I1I.IL1Iii.IL1Iii(new byte[]{127, 3, 11, 91, 4, 5, 25, 22, 13, 23, 19, 4, 88, 6, 66, 69, 4, 2, 86, 16, 6, 23, 7, 8, 85, 7, 88, 23}, I1I.IL1Iii.IL1Iii(new byte[]{9, 86, 4, 85, 88, 88}, I1I.IL1Iii.IL1Iii(new byte[]{5, 4, 80, 82, 95, 9}, "5060f0"))) + e.getMessage());
            return 0L;
        }
    }

    public long ILil(Context context) {
        return I1I(context);
    }

    public void Ilil(long j, Context context) throws IOException {
        m199IL(context, System.currentTimeMillis());
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public final void m199IL(Context context, long j) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), f2390ILil));
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream.writeLong(j);
                    objectOutputStream.flush();
                    objectOutputStream.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.e(f2389IL1Iii, I1I.IL1Iii.IL1Iii(new byte[]{35, 4, 89, 84, 7, 81, 69, 17, 95, 24, 17, 84, 19, 0, 16, 74, 7, 86, 10, 23, 84, 24, 4, 92, 9, 0, 10, 24}, I1I.IL1Iii.IL1Iii(new byte[]{82, 7, 2, 91, 87, 3}, I1I.IL1Iii.IL1Iii(new byte[]{1, 81, 10, 91, 4, 82}, "63881d"))) + e.getMessage());
        }
    }
}
