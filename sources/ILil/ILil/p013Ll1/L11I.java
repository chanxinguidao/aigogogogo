package ILil.ILil.p013Ll1;

import ILil.p020IiL.p027lLi1LL.ILil;
import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: TwilightManager.java */
/* renamed from: ILil.ILil.Ll丨1.L丨1丨1丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class L11I {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static L11I f392IL;

    /* renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f2828I1I = new IL1Iii();

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f2829IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final LocationManager f2830ILil;

    /* compiled from: TwilightManager.java */
    /* renamed from: ILil.ILil.Ll丨1.L丨1丨1丨I$IL1Iii */
    public static class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public long f2831I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public boolean f2832IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public long f2833ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        public long f2834Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public long f393IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f394lLi1LL;
    }

    public L11I(Context context, LocationManager locationManager) {
        this.f2829IL1Iii = context;
        this.f2830ILil = locationManager;
    }

    public static L11I IL1Iii(Context context) {
        if (f392IL == null) {
            Context applicationContext = context.getApplicationContext();
            f392IL = new L11I(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f392IL;
    }

    public final Location I1I(String str) {
        try {
            if (this.f2830ILil.isProviderEnabled(str)) {
                return this.f2830ILil.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public final Location ILil() {
        Location locationI1I = ILil.ILil(this.f2829IL1Iii, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? I1I("network") : null;
        Location locationI1I2 = ILil.ILil(this.f2829IL1Iii, "android.permission.ACCESS_FINE_LOCATION") == 0 ? I1I("gps") : null;
        return (locationI1I2 == null || locationI1I == null) ? locationI1I2 != null ? locationI1I2 : locationI1I : locationI1I2.getTime() > locationI1I.getTime() ? locationI1I2 : locationI1I;
    }

    public final boolean Ilil() {
        return this.f2828I1I.f394lLi1LL > System.currentTimeMillis();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public boolean m842IL() {
        IL1Iii iL1Iii = this.f2828I1I;
        if (Ilil()) {
            return iL1Iii.f2832IL1Iii;
        }
        Location locationILil = ILil();
        if (locationILil != null) {
            m843lLi1LL(locationILil);
            return iL1Iii.f2832IL1Iii;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m843lLi1LL(Location location) {
        long j;
        IL1Iii iL1Iii = this.f2828I1I;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IiL iiLILil = IiL.ILil();
        iiLILil.IL1Iii(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = iiLILil.f2826IL1Iii;
        iiLILil.IL1Iii(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = iiLILil.f2825I1I == 1;
        long j3 = iiLILil.f2827ILil;
        long j4 = iiLILil.f2826IL1Iii;
        boolean z2 = z;
        iiLILil.IL1Iii(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = iiLILil.f2827ILil;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            j = (jCurrentTimeMillis > j4 ? 0 + j5 : jCurrentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        iL1Iii.f2832IL1Iii = z2;
        iL1Iii.f2833ILil = j2;
        iL1Iii.f2831I1I = j3;
        iL1Iii.f393IL = j4;
        iL1Iii.f2834Ilil = j5;
        iL1Iii.f394lLi1LL = j;
    }
}
