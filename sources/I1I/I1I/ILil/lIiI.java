package I1I.I1I.ILil;

import I1I.I1I.ILil.l;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DataTaskProxy.java */
/* renamed from: I1I.I1I.ILil.lIi丨I, reason: invalid class name */
/* loaded from: classes.dex */
public class lIiI extends l.IL1Iii {

    /* renamed from: Ilil, reason: collision with root package name */
    public static lIiI f2366Ilil;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Long f115lLi1LL = new Long(0);

    /* renamed from: I1I, reason: collision with root package name */
    public Map<Long, ILil> f2367I1I = new ConcurrentHashMap();

    /* renamed from: I丨L, reason: contains not printable characters */
    public I1I f116IL;

    /* compiled from: DataTaskProxy.java */
    /* renamed from: I1I.I1I.ILil.lIi丨I$I1I */
    public interface I1I {
        byte[] IL1Iii(int i);
    }

    /* compiled from: DataTaskProxy.java */
    /* renamed from: I1I.I1I.ILil.lIi丨I$ILil */
    public class ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public byte[] f2368IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public int f2369ILil;

        public ILil(lIiI liii) {
        }
    }

    public lIiI(I1I i1i) {
        this.f116IL = i1i;
        f2366Ilil = this;
    }

    public static lIiI Ilil() {
        return f2366Ilil;
    }

    @Override // I1I.I1I.ILil.l
    public Bundle I1I(int i, long j) throws RemoteException {
        ILil iLil = this.f2367I1I.get(Long.valueOf(j));
        I1I i1i = this.f116IL;
        byte[] bArr = null;
        byte b = 0;
        if (i1i == null) {
            return null;
        }
        boolean z = false;
        if (iLil == null) {
            byte[] bArrIL1Iii = i1i.IL1Iii(i);
            if (bArrIL1Iii == null) {
                return null;
            }
            iLil = new ILil();
            iLil.f2368IL1Iii = bArrIL1Iii;
            iLil.f2369ILil = 0;
            this.f2367I1I.put(Long.valueOf(j), iLil);
        }
        int i2 = iLil.f2369ILil;
        int i3 = i2 + 10240;
        byte[] bArr2 = iLil.f2368IL1Iii;
        if (i3 <= bArr2.length) {
            bArr = new byte[10240];
            System.arraycopy(bArr2, i2, bArr, 0, 10240);
            iLil.f2369ILil += 10240;
        } else if (bArr2.length - i2 > 0) {
            bArr = new byte[bArr2.length - i2];
            System.arraycopy(bArr2, i2, bArr, 0, bArr2.length - i2);
            iLil.f2369ILil = iLil.f2368IL1Iii.length;
        } else {
            z = true;
            this.f2367I1I.remove(Long.valueOf(j));
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray(I1I.IL1Iii.IL1Iii(new byte[]{80, 84, 16, 4, 114, 10, 65, 91, 15}, I1I.IL1Iii.IL1Iii(new byte[]{81, 2, 83, 7, 83, 91}, I1I.IL1Iii.IL1Iii(new byte[]{85, 2, 3, 91, 4, 93}, "0549fd"))), bArr);
        bundle.putBoolean(I1I.IL1Iii.IL1Iii(new byte[]{88, 67, 109, 83, 16, 95, 114, 95, 84, 66, 15, 81, 69, 85}, I1I.IL1Iii.IL1Iii(new byte[]{5, 83, 9, 10, 84, 12}, I1I.IL1Iii.IL1Iii(new byte[]{13, 5, 0, 1, 82, 12}, "9f09e4"))), z);
        return bundle;
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m189IL() {
        this.f2367I1I.clear();
    }

    @Override // I1I.I1I.ILil.l
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public long mo190iILLL1() {
        long j;
        synchronized (f115lLi1LL) {
            j = 1;
            long jLongValue = f115lLi1LL.longValue() + 1;
            if (jLongValue != RecyclerView.FOREVER_NS) {
                j = jLongValue;
            }
            f115lLi1LL = Long.valueOf(j);
        }
        return j;
    }
}
