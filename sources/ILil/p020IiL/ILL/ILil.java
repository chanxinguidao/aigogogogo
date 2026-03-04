package ILil.p020IiL.ILL;

import ILil.Ilil.LlLI1;
import ILil.Ilil.lIlii;
import ILil.p020IiL.ILL.I1I;
import ILil.p020IiL.p025iILLL1.C0125il;
import ILil.p020IiL.p026lIiI.L11I;
import ILil.p020IiL.p027lLi1LL.I1I.iILLL1;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: FontsContractCompat.java */
/* loaded from: classes.dex */
public class ILil {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static final LlLI1<String, Typeface> f3121IL1Iii = new LlLI1<>(16);

    /* renamed from: ILil, reason: collision with root package name */
    public static final ILil.p020IiL.ILL.I1I f3122ILil = new ILil.p020IiL.ILL.I1I("fonts", 10, 10000);

    /* renamed from: I1I, reason: collision with root package name */
    public static final Object f3120I1I = new Object();

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final lIlii<String, ArrayList<I1I.IL<IiL>>> f692IL = new lIlii<>();

    /* renamed from: Ilil, reason: collision with root package name */
    public static final Comparator<byte[]> f3123Ilil = new IL();

    /* compiled from: FontsContractCompat.java */
    public static class I1I implements I1I.IL<IiL> {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f3124IL1Iii;

        public I1I(String str) {
            this.f3124IL1Iii = str;
        }

        @Override // ILil.p020IiL.ILL.I1I.IL
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(IiL iiL) {
            synchronized (ILil.f3120I1I) {
                lIlii<String, ArrayList<I1I.IL<IiL>>> lilii = ILil.f692IL;
                ArrayList<I1I.IL<IiL>> arrayList = lilii.get(this.f3124IL1Iii);
                if (arrayList == null) {
                    return;
                }
                lilii.remove(this.f3124IL1Iii);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).IL1Iii(iiL);
                }
            }
        }
    }

    /* compiled from: FontsContractCompat.java */
    public static class IL1Iii implements Callable<IiL> {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f3125I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f3126IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ILil.p020IiL.ILL.IL1Iii f3127ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ String f693IL;

        public IL1Iii(Context context, ILil.p020IiL.ILL.IL1Iii iL1Iii, int i, String str) {
            this.f3126IL1Iii = context;
            this.f3127ILil = iL1Iii;
            this.f3125I1I = i;
            this.f693IL = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public IiL call() throws Exception {
            IiL iiLM1208lLi1LL = ILil.m1208lLi1LL(this.f3126IL1Iii, this.f3127ILil, this.f3125I1I);
            Typeface typeface = iiLM1208lLi1LL.f3130IL1Iii;
            if (typeface != null) {
                ILil.f3121IL1Iii.m1138IL(this.f693IL, typeface);
            }
            return iiLM1208lLi1LL;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: ILil.I丨iL.ILL.ILil$ILil, reason: collision with other inner class name */
    public static class C0042ILil implements I1I.IL<IiL> {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ iILLL1.IL1Iii f3128IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Handler f3129ILil;

        public C0042ILil(iILLL1.IL1Iii iL1Iii, Handler handler) {
            this.f3128IL1Iii = iL1Iii;
            this.f3129ILil = handler;
        }

        @Override // ILil.p020IiL.ILL.I1I.IL
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(IiL iiL) {
            if (iiL == null) {
                this.f3128IL1Iii.callbackFailAsync(1, this.f3129ILil);
                return;
            }
            int i = iiL.f3131ILil;
            if (i == 0) {
                this.f3128IL1Iii.callbackSuccessAsync(iiL.f3130IL1Iii, this.f3129ILil);
            } else {
                this.f3128IL1Iii.callbackFailAsync(i, this.f3129ILil);
            }
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: ILil.I丨iL.ILL.ILil$I丨L, reason: invalid class name */
    public static class IL implements Comparator<byte[]> {
        @Override // java.util.Comparator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            int length;
            int length2;
            if (bArr.length == bArr2.length) {
                for (int i = 0; i < bArr.length; i++) {
                    if (bArr[i] != bArr2[i]) {
                        length = bArr[i];
                        length2 = bArr2[i];
                    }
                }
                return 0;
            }
            length = bArr.length;
            length2 = bArr2.length;
            return length - length2;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: ILil.I丨iL.ILL.ILil$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Typeface f3130IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f3131ILil;

        public IiL(Typeface typeface, int i) {
            this.f3130IL1Iii = typeface;
            this.f3131ILil = i;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: ILil.I丨iL.ILL.ILil$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3132I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Uri f3133IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f3134ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public final int f3135Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final boolean f694IL;

        public iILLL1(Uri uri, int i, int i2, boolean z, int i3) {
            L11I.m1492IL(uri);
            this.f3133IL1Iii = uri;
            this.f3134ILil = i;
            this.f3132I1I = i2;
            this.f694IL = z;
            this.f3135Ilil = i3;
        }

        public Uri I1I() {
            return this.f3133IL1Iii;
        }

        public int IL1Iii() {
            return this.f3135Ilil;
        }

        public int ILil() {
            return this.f3134ILil;
        }

        public boolean Ilil() {
            return this.f694IL;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public int m1209IL() {
            return this.f3132I1I;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: ILil.I丨iL.ILL.ILil$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final int f3136IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final iILLL1[] f3137ILil;

        public lLi1LL(int i, iILLL1[] iilll1Arr) {
            this.f3136IL1Iii = i;
            this.f3137ILil = iilll1Arr;
        }

        public iILLL1[] IL1Iii() {
            return this.f3137ILil;
        }

        public int ILil() {
            return this.f3136IL1Iii;
        }
    }

    public static lLi1LL I1I(Context context, CancellationSignal cancellationSignal, ILil.p020IiL.ILL.IL1Iii iL1Iii) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM1205IiL = m1205IiL(context.getPackageManager(), iL1Iii, context.getResources());
        return providerInfoM1205IiL == null ? new lLi1LL(1, null) : new lLi1LL(0, Ilil(context, iL1Iii, providerInfoM1205IiL.authority, cancellationSignal));
    }

    public static List<byte[]> IL1Iii(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    public static boolean ILil(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static iILLL1[] Ilil(Context context, ILil.p020IiL.ILL.IL1Iii iL1Iii, String str, CancellationSignal cancellationSignal) {
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursorQuery = null;
        try {
            cursorQuery = Build.VERSION.SDK_INT > 16 ? context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{iL1Iii.m1203lLi1LL()}, null, cancellationSignal) : context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{iL1Iii.m1203lLi1LL()}, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    int i = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                    arrayList2.add(new iILLL1(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (iILLL1[]) arrayList.toArray(new iILLL1[0]);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static List<List<byte[]>> m1204IL(ILil.p020IiL.ILL.IL1Iii iL1Iii, Resources resources) {
        return iL1Iii.IL1Iii() != null ? iL1Iii.IL1Iii() : ILil.p020IiL.p027lLi1LL.I1I.I1I.I1I(resources, iL1Iii.ILil());
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static ProviderInfo m1205IiL(PackageManager packageManager, ILil.p020IiL.ILL.IL1Iii iL1Iii, Resources resources) throws PackageManager.NameNotFoundException {
        String strM1202IL = iL1Iii.m1202IL();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM1202IL, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM1202IL);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(iL1Iii.Ilil())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM1202IL + ", but package was not " + iL1Iii.Ilil());
        }
        List<byte[]> listIL1Iii = IL1Iii(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listIL1Iii, f3123Ilil);
        List<List<byte[]>> listM1204IL = m1204IL(iL1Iii, resources);
        for (int i = 0; i < listM1204IL.size(); i++) {
            ArrayList arrayList = new ArrayList(listM1204IL.get(i));
            Collections.sort(arrayList, f3123Ilil);
            if (ILil(listIL1Iii, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Map<Uri, ByteBuffer> m1206L11I(Context context, iILLL1[] iilll1Arr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (iILLL1 iilll1 : iilll1Arr) {
            if (iilll1.IL1Iii() == 0) {
                Uri uriI1I = iilll1.I1I();
                if (!map.containsKey(uriI1I)) {
                    map.put(uriI1I, C0125il.m1490lLi1LL(context, cancellationSignal, uriI1I));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Typeface m1207iILLL1(Context context, ILil.p020IiL.ILL.IL1Iii iL1Iii, iILLL1.IL1Iii iL1Iii2, Handler handler, boolean z, int i, int i2) {
        String str = iL1Iii.I1I() + "-" + i2;
        Typeface typefaceI1I = f3121IL1Iii.I1I(str);
        if (typefaceI1I != null) {
            if (iL1Iii2 != null) {
                iL1Iii2.onFontRetrieved(typefaceI1I);
            }
            return typefaceI1I;
        }
        if (z && i == -1) {
            IiL iiLM1208lLi1LL = m1208lLi1LL(context, iL1Iii, i2);
            if (iL1Iii2 != null) {
                int i3 = iiLM1208lLi1LL.f3131ILil;
                if (i3 == 0) {
                    iL1Iii2.callbackSuccessAsync(iiLM1208lLi1LL.f3130IL1Iii, handler);
                } else {
                    iL1Iii2.callbackFailAsync(i3, handler);
                }
            }
            return iiLM1208lLi1LL.f3130IL1Iii;
        }
        IL1Iii iL1Iii3 = new IL1Iii(context, iL1Iii, i2, str);
        if (z) {
            try {
                return ((IiL) f3122ILil.Ilil(iL1Iii3, i)).f3130IL1Iii;
            } catch (InterruptedException unused) {
                return null;
            }
        }
        C0042ILil c0042ILil = iL1Iii2 == null ? null : new C0042ILil(iL1Iii2, handler);
        synchronized (f3120I1I) {
            lIlii<String, ArrayList<I1I.IL<IiL>>> lilii = f692IL;
            ArrayList<I1I.IL<IiL>> arrayList = lilii.get(str);
            if (arrayList != null) {
                if (c0042ILil != null) {
                    arrayList.add(c0042ILil);
                }
                return null;
            }
            if (c0042ILil != null) {
                ArrayList<I1I.IL<IiL>> arrayList2 = new ArrayList<>();
                arrayList2.add(c0042ILil);
                lilii.put(str, arrayList2);
            }
            f3122ILil.m1201IL(iL1Iii3, new I1I(str));
            return null;
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IiL m1208lLi1LL(Context context, ILil.p020IiL.ILL.IL1Iii iL1Iii, int i) {
        try {
            lLi1LL lli1llI1I = I1I(context, null, iL1Iii);
            if (lli1llI1I.ILil() != 0) {
                return new IiL(null, lli1llI1I.ILil() == 1 ? -2 : -3);
            }
            Typeface typefaceILil = ILil.p020IiL.p025iILLL1.I1I.ILil(context, null, lli1llI1I.IL1Iii(), i);
            return new IiL(typefaceILil, typefaceILil != null ? 0 : -3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new IiL(null, -1);
        }
    }
}
