package I1I.I1I.ILil;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: ITsEventListener.java */
/* loaded from: classes.dex */
public interface LL1IL extends IInterface {

    /* compiled from: ITsEventListener.java */
    public static abstract class IL1Iii extends Binder implements LL1IL {

        /* renamed from: ILil, reason: collision with root package name */
        public static final String f2255ILil = I1I.IL1Iii.IL1Iii(new byte[]{85, 13, 89, 26, 88, 7, 95, 12, 26, 81, 91, 1, 95, 12, 81, 26, 124, 50, 69, 39, 66, 81, 91, 18, 122, 11, 71, 64, 80, 8, 83, 16}, I1I.IL1Iii.IL1Iii(new byte[]{14, 82, 7, 5, 86, 85}, I1I.IL1Iii.IL1Iii(new byte[]{89, 85, 81, 0, 80, 82}, "aeb13a")));

        /* compiled from: ITsEventListener.java */
        /* renamed from: I1I.I1I.ILil.LL1IL$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0003IL1Iii implements LL1IL {

            /* renamed from: I1I, reason: collision with root package name */
            public static LL1IL f2256I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public IBinder f2257ILil;

            public C0003IL1Iii(IBinder iBinder) {
                this.f2257ILil = iBinder;
            }

            @Override // I1I.I1I.ILil.LL1IL
            /* renamed from: L丨1丨1丨I */
            public void mo79L11I(int i, int i2, int i3, int i4, int i5) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(I1I.IL1Iii.IL1Iii(new byte[]{85, 93, 85, 30, 15, 3, 95, 92, 22, 85, 12, 5, 95, 92, 93, 30, 43, 54, 69, 119, 78, 85, 12, 22, 122, 91, 75, 68, 7, 12, 83, 64}, I1I.IL1Iii.IL1Iii(new byte[]{4, 3, 15, 9, 87, 82}, I1I.IL1Iii.IL1Iii(new byte[]{0, 7, 6, 91, 84, 1}, "261ba1"))));
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (this.f2257ILil.transact(1, parcelObtain, null, 1) || IL1Iii.m80IL() == null) {
                        parcelObtain.recycle();
                    } else {
                        IL1Iii.m80IL().mo79L11I(i, i2, i3, i4, i5);
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2257ILil;
            }
        }

        public IL1Iii() {
            attachInterface(this, I1I.IL1Iii.IL1Iii(new byte[]{86, 92, 90, 72, 12, 82, 92, 93, 25, 3, 15, 84, 92, 93, 82, 72, 40, 103, 70, 118, 65, 3, 15, 71, 121, 90, 68, 18, 4, 93, 80, 65}, I1I.IL1Iii.IL1Iii(new byte[]{2, 80, 0, 94, 85, 4}, I1I.IL1Iii.IL1Iii(new byte[]{5, 0, 84, 93, 1, 2}, "2cce55"))));
        }

        public static LL1IL IL1Iii(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2255ILil);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof LL1IL)) ? new C0003IL1Iii(iBinder) : (LL1IL) iInterfaceQueryLocalInterface;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public static LL1IL m80IL() {
            return C0003IL1Iii.f2256I1I;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = f2255ILil;
            if (i == 1) {
                parcel.enforceInterface(str);
                mo79L11I(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            }
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(str);
            return true;
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    void mo79L11I(int i, int i2, int i3, int i4, int i5) throws RemoteException;
}
