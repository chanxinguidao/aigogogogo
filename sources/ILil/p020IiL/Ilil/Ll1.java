package ILil.p020IiL.Ilil;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import org.opencv.videoio.Videoio;

/* compiled from: TaskStackBuilder.java */
/* renamed from: ILil.I丨iL.Ilil.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public final class Ll1 implements Iterable<Intent> {

    /* renamed from: I1I, reason: collision with root package name */
    public final Context f3211I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final ArrayList<Intent> f3212ILil = new ArrayList<>();

    /* compiled from: TaskStackBuilder.java */
    /* renamed from: ILil.I丨iL.Ilil.Ll丨1$IL1Iii */
    public interface IL1Iii {
        Intent I1I();
    }

    public Ll1(Context context) {
        this.f3211I1I = context;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Ll1 m1375IL(Context context) {
        return new Ll1(context);
    }

    public Ll1 I1I(ComponentName componentName) {
        int size = this.f3212ILil.size();
        try {
            Intent intentILil = IL.ILil(this.f3211I1I, componentName);
            while (intentILil != null) {
                this.f3212ILil.add(size, intentILil);
                intentILil = IL.ILil(this.f3211I1I, intentILil.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public Ll1 IL1Iii(Intent intent) {
        this.f3212ILil.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Ll1 ILil(Activity activity) {
        Intent intentI1I = activity instanceof IL1Iii ? ((IL1Iii) activity).I1I() : null;
        if (intentI1I == null) {
            intentI1I = IL.IL1Iii(activity);
        }
        if (intentI1I != null) {
            ComponentName component = intentI1I.getComponent();
            if (component == null) {
                component = intentI1I.resolveActivity(this.f3211I1I.getPackageManager());
            }
            I1I(component);
            IL1Iii(intentI1I);
        }
        return this;
    }

    public void Ilil() {
        m1376lLi1LL(null);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f3212ILil.iterator();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1376lLi1LL(Bundle bundle) {
        if (this.f3212ILil.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        ArrayList<Intent> arrayList = this.f3212ILil;
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ILil.p020IiL.p027lLi1LL.IL1Iii.m1519iILLL1(this.f3211I1I, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(Videoio.CAP_INTELPERC_IMAGE_GENERATOR);
        this.f3211I1I.startActivity(intent);
    }
}
