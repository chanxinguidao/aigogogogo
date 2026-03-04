package androidx.fragment.app;

import ILil.ILL.IL1Iii.ILL;
import ILil.ILL.IL1Iii.L11I;
import ILil.p034lIiI.IL;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new IL1Iii();

    /* renamed from: I1I, reason: collision with root package name */
    public final ArrayList<String> f4107I1I;
    public final CharSequence ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final int[] f4108ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public final ArrayList<String> f1716ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int[] f4109Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int[] f1717IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final String f1718IiL;
    public final ArrayList<String> Lil;
    public final boolean LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final int f1719Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f1720L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f1721iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final CharSequence f1722lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f1723lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int f1724il;

    public static class IL1Iii implements Parcelable.Creator<BackStackState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    }

    public BackStackState(ILil.ILL.IL1Iii.IL1Iii iL1Iii) {
        int size = iL1Iii.f2725IL1Iii.size();
        this.f4108ILil = new int[size * 5];
        if (!iL1Iii.f286IiL) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f4107I1I = new ArrayList<>(size);
        this.f1717IL = new int[size];
        this.f4109Ilil = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            ILL.IL1Iii iL1Iii2 = iL1Iii.f2725IL1Iii.get(i);
            int i3 = i2 + 1;
            this.f4108ILil[i2] = iL1Iii2.f2729IL1Iii;
            ArrayList<String> arrayList = this.f4107I1I;
            Fragment fragment = iL1Iii2.f2730ILil;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f4108ILil;
            int i4 = i3 + 1;
            iArr[i3] = iL1Iii2.f2728I1I;
            int i5 = i4 + 1;
            iArr[i4] = iL1Iii2.f294IL;
            int i6 = i5 + 1;
            iArr[i5] = iL1Iii2.f2731Ilil;
            iArr[i6] = iL1Iii2.f297lLi1LL;
            this.f1717IL[i] = iL1Iii2.f296iILLL1.ordinal();
            this.f4109Ilil[i] = iL1Iii2.f295IiL.ordinal();
            i++;
            i2 = i6 + 1;
        }
        this.f1723lLi1LL = iL1Iii.f292lLi1LL;
        this.f1721iILLL1 = iL1Iii.f289iILLL1;
        this.f1718IiL = iL1Iii.f288L11I;
        this.f1720L11I = iL1Iii.iIlLiL;
        this.f1724il = iL1Iii.f293il;
        this.ILL = iL1Iii.ILL;
        this.f1719Ll1 = iL1Iii.f287Ll1;
        this.f1722lIiI = iL1Iii.f290lIiI;
        this.f1716ILl = iL1Iii.f284ILl;
        this.Lil = iL1Iii.Lil;
        this.LlLI1 = iL1Iii.LlLI1;
    }

    public ILil.ILL.IL1Iii.IL1Iii IL1Iii(L11I l11i) {
        ILil.ILL.IL1Iii.IL1Iii iL1Iii = new ILil.ILL.IL1Iii.IL1Iii(l11i);
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.f4108ILil;
            if (i >= iArr.length) {
                iL1Iii.f292lLi1LL = this.f1723lLi1LL;
                iL1Iii.f289iILLL1 = this.f1721iILLL1;
                iL1Iii.f288L11I = this.f1718IiL;
                iL1Iii.iIlLiL = this.f1720L11I;
                iL1Iii.f286IiL = true;
                iL1Iii.f293il = this.f1724il;
                iL1Iii.ILL = this.ILL;
                iL1Iii.f287Ll1 = this.f1719Ll1;
                iL1Iii.f290lIiI = this.f1722lIiI;
                iL1Iii.f284ILl = this.f1716ILl;
                iL1Iii.Lil = this.Lil;
                iL1Iii.LlLI1 = this.LlLI1;
                iL1Iii.Lil(1);
                return iL1Iii;
            }
            ILL.IL1Iii iL1Iii2 = new ILL.IL1Iii();
            int i3 = i + 1;
            iL1Iii2.f2729IL1Iii = iArr[i];
            if (L11I.f320L1l) {
                Log.v("FragmentManager", "Instantiate " + iL1Iii + " op #" + i2 + " base fragment #" + this.f4108ILil[i3]);
            }
            String str = this.f4107I1I.get(i2);
            if (str != null) {
                iL1Iii2.f2730ILil = l11i.f324IiL.get(str);
            } else {
                iL1Iii2.f2730ILil = null;
            }
            iL1Iii2.f296iILLL1 = IL.ILil.values()[this.f1717IL[i2]];
            iL1Iii2.f295IiL = IL.ILil.values()[this.f4109Ilil[i2]];
            int[] iArr2 = this.f4108ILil;
            int i4 = i3 + 1;
            int i5 = iArr2[i3];
            iL1Iii2.f2728I1I = i5;
            int i6 = i4 + 1;
            int i7 = iArr2[i4];
            iL1Iii2.f294IL = i7;
            int i8 = i6 + 1;
            int i9 = iArr2[i6];
            iL1Iii2.f2731Ilil = i9;
            int i10 = iArr2[i8];
            iL1Iii2.f297lLi1LL = i10;
            iL1Iii.f2726ILil = i5;
            iL1Iii.f2724I1I = i7;
            iL1Iii.f285IL = i9;
            iL1Iii.f2727Ilil = i10;
            iL1Iii.m640IL(iL1Iii2);
            i2++;
            i = i8 + 1;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f4108ILil);
        parcel.writeStringList(this.f4107I1I);
        parcel.writeIntArray(this.f1717IL);
        parcel.writeIntArray(this.f4109Ilil);
        parcel.writeInt(this.f1723lLi1LL);
        parcel.writeInt(this.f1721iILLL1);
        parcel.writeString(this.f1718IiL);
        parcel.writeInt(this.f1720L11I);
        parcel.writeInt(this.f1724il);
        TextUtils.writeToParcel(this.ILL, parcel, 0);
        parcel.writeInt(this.f1719Ll1);
        TextUtils.writeToParcel(this.f1722lIiI, parcel, 0);
        parcel.writeStringList(this.f1716ILl);
        parcel.writeStringList(this.Lil);
        parcel.writeInt(this.LlLI1 ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f4108ILil = parcel.createIntArray();
        this.f4107I1I = parcel.createStringArrayList();
        this.f1717IL = parcel.createIntArray();
        this.f4109Ilil = parcel.createIntArray();
        this.f1723lLi1LL = parcel.readInt();
        this.f1721iILLL1 = parcel.readInt();
        this.f1718IiL = parcel.readString();
        this.f1720L11I = parcel.readInt();
        this.f1724il = parcel.readInt();
        this.ILL = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1719Ll1 = parcel.readInt();
        this.f1722lIiI = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1716ILl = parcel.createStringArrayList();
        this.Lil = parcel.createStringArrayList();
        this.LlLI1 = parcel.readInt() != 0;
    }
}
