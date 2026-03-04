package androidx.core.app;

import ILil.iIi1.IL1Iii;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(IL1Iii iL1Iii) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f4071IL1Iii = (IconCompat) iL1Iii.m1672lL(remoteActionCompat.f4071IL1Iii, 1);
        remoteActionCompat.f4072ILil = iL1Iii.m1658Ll1(remoteActionCompat.f4072ILil, 2);
        remoteActionCompat.f4070I1I = iL1Iii.m1658Ll1(remoteActionCompat.f4070I1I, 3);
        remoteActionCompat.f1657IL = (PendingIntent) iL1Iii.m1667lIlii(remoteActionCompat.f1657IL, 4);
        remoteActionCompat.f4073Ilil = iL1Iii.m1655IiL(remoteActionCompat.f4073Ilil, 5);
        remoteActionCompat.f1658lLi1LL = iL1Iii.m1655IiL(remoteActionCompat.f1658lLi1LL, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, IL1Iii iL1Iii) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        iL1Iii.llliI(false, false);
        iL1Iii.m1663ill(remoteActionCompat.f4071IL1Iii, 1);
        iL1Iii.m1656L111(remoteActionCompat.f4072ILil, 2);
        iL1Iii.m1656L111(remoteActionCompat.f4070I1I, 3);
        iL1Iii.m1664l1IIi1(remoteActionCompat.f1657IL, 4);
        iL1Iii.m16761(remoteActionCompat.f4073Ilil, 5);
        iL1Iii.m16761(remoteActionCompat.f1658lLi1LL, 6);
    }
}
