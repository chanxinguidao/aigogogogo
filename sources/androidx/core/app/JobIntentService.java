package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static final HashMap<ComponentName, L11I> f1650IiL = new HashMap<>();

    /* renamed from: I1I, reason: collision with root package name */
    public L11I f4053I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public ILil f4054ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii f1651IL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ArrayList<IL> f1652iILLL1;

    /* renamed from: Ilil, reason: collision with root package name */
    public boolean f4055Ilil = false;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f1653lLi1LL = false;

    public static final class I1I extends L11I {

        /* renamed from: Ilil, reason: collision with root package name */
        public final PowerManager.WakeLock f4056Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final PowerManager.WakeLock f1654IL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f1655iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1656lLi1LL;

        public I1I(Context context, ComponentName componentName) {
            super(componentName);
            context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f1654IL = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f4056Ilil = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.L11I
        public void I1I() {
            synchronized (this) {
                if (!this.f1655iILLL1) {
                    this.f1655iILLL1 = true;
                    this.f4056Ilil.acquire(600000L);
                    this.f1654IL.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.L11I
        public void ILil() {
            synchronized (this) {
                if (this.f1655iILLL1) {
                    if (this.f1656lLi1LL) {
                        this.f1654IL.acquire(60000L);
                    }
                    this.f1655iILLL1 = false;
                    this.f4056Ilil.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.L11I
        /* renamed from: I丨L, reason: contains not printable characters */
        public void mo2374IL() {
            synchronized (this) {
                this.f1656lLi1LL = false;
            }
        }
    }

    public final class IL1Iii extends AsyncTask<Void, Void, Void> {
        public IL1Iii() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r1) {
            JobIntentService.this.m2372iILLL1();
        }

        @Override // android.os.AsyncTask
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                lLi1LL lli1llIL1Iii = JobIntentService.this.IL1Iii();
                if (lli1llIL1Iii == null) {
                    return null;
                }
                JobIntentService.this.Ilil(lli1llIL1Iii.getIntent());
                lli1llIL1Iii.IL1Iii();
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r1) {
            JobIntentService.this.m2372iILLL1();
        }
    }

    public interface ILil {
        IBinder IL1Iii();

        lLi1LL ILil();
    }

    /* renamed from: androidx.core.app.JobIntentService$I丨L, reason: invalid class name */
    public final class IL implements lLi1LL {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Intent f4059IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f4060ILil;

        public IL(Intent intent, int i) {
            this.f4059IL1Iii = intent;
            this.f4060ILil = i;
        }

        @Override // androidx.core.app.JobIntentService.lLi1LL
        public void IL1Iii() {
            JobIntentService.this.stopSelf(this.f4060ILil);
        }

        @Override // androidx.core.app.JobIntentService.lLi1LL
        public Intent getIntent() {
            return this.f4059IL1Iii;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$I丨iL, reason: invalid class name */
    public static final class IiL extends L11I {
        public IiL(Context context, ComponentName componentName, int i) {
            super(componentName);
            IL1Iii(i);
            new JobInfo.Builder(i, this.f4062IL1Iii).setOverrideDeadline(0L).build();
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$L丨1丨1丨I, reason: invalid class name */
    public static abstract class L11I {

        /* renamed from: I1I, reason: collision with root package name */
        public int f4061I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ComponentName f4062IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public boolean f4063ILil;

        public L11I(ComponentName componentName) {
            this.f4062IL1Iii = componentName;
        }

        public void I1I() {
        }

        public void IL1Iii(int i) {
            if (!this.f4063ILil) {
                this.f4063ILil = true;
                this.f4061I1I = i;
            } else {
                if (this.f4061I1I == i) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.f4061I1I);
            }
        }

        public void ILil() {
        }

        /* renamed from: I丨L */
        public void mo2374IL() {
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends JobServiceEngine implements ILil {

        /* renamed from: I1I, reason: collision with root package name */
        public JobParameters f4064I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final JobIntentService f4065IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Object f4066ILil;

        /* renamed from: androidx.core.app.JobIntentService$iI丨LLL1$IL1Iii */
        public final class IL1Iii implements lLi1LL {

            /* renamed from: IL1Iii, reason: collision with root package name */
            public final JobWorkItem f4067IL1Iii;

            public IL1Iii(JobWorkItem jobWorkItem) {
                this.f4067IL1Iii = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.lLi1LL
            public void IL1Iii() {
                synchronized (iILLL1.this.f4066ILil) {
                    JobParameters jobParameters = iILLL1.this.f4064I1I;
                    if (jobParameters != null) {
                        jobParameters.completeWork(this.f4067IL1Iii);
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.lLi1LL
            public Intent getIntent() {
                return this.f4067IL1Iii.getIntent();
            }
        }

        public iILLL1(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f4066ILil = new Object();
            this.f4065IL1Iii = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.ILil
        public IBinder IL1Iii() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.ILil
        public lLi1LL ILil() {
            synchronized (this.f4066ILil) {
                JobParameters jobParameters = this.f4064I1I;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f4065IL1Iii.getClassLoader());
                return new IL1Iii(jobWorkItemDequeueWork);
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f4064I1I = jobParameters;
            this.f4065IL1Iii.I1I(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zILil = this.f4065IL1Iii.ILil();
            synchronized (this.f4066ILil) {
                this.f4064I1I = null;
            }
            return zILil;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        void IL1Iii();

        Intent getIntent();
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1652iILLL1 = null;
        } else {
            this.f1652iILLL1 = new ArrayList<>();
        }
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static L11I m2371IL(Context context, ComponentName componentName, boolean z, int i) {
        L11I i1i;
        HashMap<ComponentName, L11I> map = f1650IiL;
        L11I l11i = map.get(componentName);
        if (l11i != null) {
            return l11i;
        }
        if (Build.VERSION.SDK_INT < 26) {
            i1i = new I1I(context, componentName);
        } else {
            if (!z) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            i1i = new IiL(context, componentName, i);
        }
        L11I l11i2 = i1i;
        map.put(componentName, l11i2);
        return l11i2;
    }

    public void I1I(boolean z) {
        if (this.f1651IL == null) {
            this.f1651IL = new IL1Iii();
            L11I l11i = this.f4053I1I;
            if (l11i != null && z) {
                l11i.I1I();
            }
            this.f1651IL.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public lLi1LL IL1Iii() {
        ILil iLil = this.f4054ILil;
        if (iLil != null) {
            return iLil.ILil();
        }
        synchronized (this.f1652iILLL1) {
            if (this.f1652iILLL1.size() <= 0) {
                return null;
            }
            return this.f1652iILLL1.remove(0);
        }
    }

    public boolean ILil() {
        IL1Iii iL1Iii = this.f1651IL;
        if (iL1Iii != null) {
            iL1Iii.cancel(this.f4055Ilil);
        }
        return m2373lLi1LL();
    }

    public abstract void Ilil(Intent intent);

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2372iILLL1() {
        ArrayList<IL> arrayList = this.f1652iILLL1;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1651IL = null;
                ArrayList<IL> arrayList2 = this.f1652iILLL1;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    I1I(false);
                } else if (!this.f1653lLi1LL) {
                    this.f4053I1I.ILil();
                }
            }
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m2373lLi1LL() {
        return true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ILil iLil = this.f4054ILil;
        if (iLil != null) {
            return iLil.IL1Iii();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4054ILil = new iILLL1(this);
            this.f4053I1I = null;
        } else {
            this.f4054ILil = null;
            this.f4053I1I = m2371IL(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<IL> arrayList = this.f1652iILLL1;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1653lLi1LL = true;
                this.f4053I1I.ILil();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (this.f1652iILLL1 == null) {
            return 2;
        }
        this.f4053I1I.mo2374IL();
        synchronized (this.f1652iILLL1) {
            ArrayList<IL> arrayList = this.f1652iILLL1;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new IL(intent, i2));
            I1I(true);
        }
        return 3;
    }
}
