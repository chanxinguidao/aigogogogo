package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new IL1Iii();

    /* renamed from: I1I, reason: collision with root package name */
    public ArrayList<String> f4119I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public ArrayList<FragmentState> f4120ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public String f4121Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public BackStackState[] f1744IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f1745lLi1LL;

    public static class IL1Iii implements Parcelable.Creator<FragmentManagerState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i) {
            return new FragmentManagerState[i];
        }
    }

    public FragmentManagerState() {
        this.f4121Ilil = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f4120ILil);
        parcel.writeStringList(this.f4119I1I);
        parcel.writeTypedArray(this.f1744IL, i);
        parcel.writeString(this.f4121Ilil);
        parcel.writeInt(this.f1745lLi1LL);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f4121Ilil = null;
        this.f4120ILil = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f4119I1I = parcel.createStringArrayList();
        this.f1744IL = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f4121Ilil = parcel.readString();
        this.f1745lLi1LL = parcel.readInt();
    }
}
