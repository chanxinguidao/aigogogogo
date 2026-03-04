package ILil.p020IiL.Ilil;

import ILil.p020IiL.Ilil.iILLL1;
import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: NotificationCompatJellybean.java */
/* renamed from: ILil.I丨iL.Ilil.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3213I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final Object f3214IL1Iii = new Object();

    /* renamed from: ILil, reason: collision with root package name */
    public static Field f3215ILil;

    public static Bundle I1I(Notification notification) {
        synchronized (f3214IL1Iii) {
            if (f3213I1I) {
                return null;
            }
            try {
                if (f3215ILil == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f3213I1I = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f3215ILil = declaredField;
                }
                Bundle bundle = (Bundle) f3215ILil.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f3215ILil.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e("NotificationCompat", "Unable to access notification extras", e);
                f3213I1I = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e("NotificationCompat", "Unable to access notification extras", e2);
                f3213I1I = true;
                return null;
            }
        }
    }

    public static SparseArray<Bundle> IL1Iii(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle ILil(iILLL1.IL1Iii iL1Iii) {
        Bundle bundle = new Bundle();
        bundle.putInt("icon", iL1Iii.Ilil());
        bundle.putCharSequence("title", iL1Iii.m1382L11I());
        bundle.putParcelable("actionIntent", iL1Iii.IL1Iii());
        Bundle bundle2 = iL1Iii.m1380IL() != null ? new Bundle(iL1Iii.m1380IL()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", iL1Iii.ILil());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", Ilil(iL1Iii.m1384lLi1LL()));
        bundle.putBoolean("showsUserInterface", iL1Iii.m1381IiL());
        bundle.putInt("semanticAction", iL1Iii.m1383iILLL1());
        return bundle;
    }

    public static Bundle[] Ilil(C0123il[] c0123ilArr) {
        if (c0123ilArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c0123ilArr.length];
        for (int i = 0; i < c0123ilArr.length; i++) {
            bundleArr[i] = m1377IL(c0123ilArr[i]);
        }
        return bundleArr;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Bundle m1377IL(C0123il c0123il) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", c0123il.m1392IiL());
        bundle.putCharSequence("label", c0123il.m1393iILLL1());
        bundle.putCharSequenceArray("choices", c0123il.Ilil());
        bundle.putBoolean("allowFreeFormInput", c0123il.I1I());
        bundle.putBundle("extras", c0123il.m1394lLi1LL());
        Set<String> setM1391IL = c0123il.m1391IL();
        if (setM1391IL != null && !setM1391IL.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM1391IL.size());
            Iterator<String> it = setM1391IL.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Bundle m1378lLi1LL(Notification.Builder builder, iILLL1.IL1Iii iL1Iii) {
        builder.addAction(iL1Iii.Ilil(), iL1Iii.m1382L11I(), iL1Iii.IL1Iii());
        Bundle bundle = new Bundle(iL1Iii.m1380IL());
        if (iL1Iii.m1384lLi1LL() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", Ilil(iL1Iii.m1384lLi1LL()));
        }
        if (iL1Iii.I1I() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", Ilil(iL1Iii.I1I()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", iL1Iii.ILil());
        return bundle;
    }
}
