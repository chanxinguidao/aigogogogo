package I1I.I1I.ILil;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TaskManager.java */
/* loaded from: classes.dex */
public class iI {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicLong f2290IL1Iii = new AtomicLong();

    /* renamed from: ILil, reason: collision with root package name */
    public static final ConcurrentHashMap<Long, Bundle> f2291ILil = new ConcurrentHashMap<>();

    /* renamed from: I1I, reason: collision with root package name */
    public static final Object f2289I1I = new Object();

    public static void I1I() {
        Object obj = f2289I1I;
        synchronized (obj) {
            IL1Iii();
            f2291ILil.clear();
            obj.notifyAll();
        }
    }

    public static void IL1Iii() throws IOException {
        Iterator<Map.Entry<Long, Bundle>> it = f2291ILil.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, Bundle> next = it.next();
            next.getKey();
            Bundle value = next.getValue();
            if (value != null && value.getInt(I1I.IL1Iii.IL1Iii(new byte[]{5, 95, 82}, I1I.IL1Iii.IL1Iii(new byte[]{3, 84, 7, 84, 14, 5}, I1I.IL1Iii.IL1Iii(new byte[]{83, 7, 5, 83, 1, 82}, "6a4661")))) == 45 && value.getInt(I1I.IL1Iii.IL1Iii(new byte[]{17, 83, 16}, I1I.IL1Iii.IL1Iii(new byte[]{87, 0, 87, 1, 5, 9}, I1I.IL1Iii.IL1Iii(new byte[]{81, 80, 80, 11, 93, 88}, "efc29a")))) == 1) {
                try {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) value.getParcelable(I1I.IL1Iii.IL1Iii(new byte[]{81, 83}, I1I.IL1Iii.IL1Iii(new byte[]{1, 82, 84, 2, 4, 85}, I1I.IL1Iii.IL1Iii(new byte[]{4, 1, 83, 2, 86, 4}, "2d0640"))));
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                } catch (Exception unused) {
                }
                it.remove();
            }
        }
    }

    public static long ILil() {
        return f2290IL1Iii.incrementAndGet();
    }

    public static Bundle Ilil(int i, int i2, String str, long j) throws JSONException {
        long jILil = ILil();
        if (i == 45) {
            try {
                IL1Iii();
            } catch (Exception unused) {
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() > 0) {
            jSONObject.put(I1I.IL1Iii.IL1Iii(new byte[]{82, 65, 2}, I1I.IL1Iii.IL1Iii(new byte[]{2, 87, 81, 92, 95, 81}, I1I.IL1Iii.IL1Iii(new byte[]{6, 82, 80, 1, 91, 0}, "76ddbb"))), str);
        }
        jSONObject.put(I1I.IL1Iii.IL1Iii(new byte[]{21, 85, 64, 88, 120, 83}, I1I.IL1Iii.IL1Iii(new byte[]{87, 86, 0, 1, 82, 86}, I1I.IL1Iii.IL1Iii(new byte[]{14, 4, 2, 86, 86, 86}, "8f1d57"))), jILil);
        String strIlil = L11I.I11L().Ilil(19, i, i2, jSONObject.toString());
        if (strIlil == null || !strIlil.equals(I1I.IL1Iii.IL1Iii(new byte[]{10, 14}, I1I.IL1Iii.IL1Iii(new byte[]{83, 1, 6, 3, 85, 80}, I1I.IL1Iii.IL1Iii(new byte[]{82, 7, 82, 5, 5, 82}, "dce3f4"))))) {
            return null;
        }
        Bundle bundleM120lLi1LL = m120lLi1LL(jILil, j);
        if (bundleM120lLi1LL != null) {
            return bundleM120lLi1LL;
        }
        return null;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static void m119IL(int i, long j, Bundle bundle) {
        f2291ILil.put(Long.valueOf(j), bundle);
        Object obj = f2289I1I;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Bundle m120lLi1LL(long j, long j2) {
        Bundle bundleRemove;
        ConcurrentHashMap<Long, Bundle> concurrentHashMap;
        synchronized (f2289I1I) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jCurrentTimeMillis2 = 0;
                while (true) {
                    concurrentHashMap = f2291ILil;
                    if (concurrentHashMap.containsKey(Long.valueOf(j)) || jCurrentTimeMillis2 >= j2) {
                        break;
                    }
                    f2289I1I.wait(j2 - jCurrentTimeMillis2);
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                bundleRemove = concurrentHashMap.remove(Long.valueOf(j));
            } catch (InterruptedException e) {
                e.printStackTrace();
                bundleRemove = null;
            }
        }
        return bundleRemove;
    }
}
