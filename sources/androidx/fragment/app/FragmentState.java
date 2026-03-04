package androidx.fragment.app;

import ILil.ILL.IL1Iii.L11I;
import ILil.ILL.IL1Iii.lLi1LL;
import ILil.p034lIiI.IL;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new IL1Iii();

    /* renamed from: I1I, reason: collision with root package name */
    public final String f4122I1I;
    public final Bundle ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final String f4123ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public Bundle f1746ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f4124Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final boolean f1747IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f1748IiL;
    public Fragment Lil;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f1749Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f1750L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f1751iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public final int f1752lIiI;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f1753lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public final boolean f1754il;

    public static class IL1Iii implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i) {
            return new FragmentState[i];
        }
    }

    public FragmentState(Fragment fragment) {
        this.f4123ILil = fragment.getClass().getName();
        this.f4122I1I = fragment.mWho;
        this.f1747IL = fragment.mFromLayout;
        this.f4124Ilil = fragment.mFragmentId;
        this.f1753lLi1LL = fragment.mContainerId;
        this.f1751iILLL1 = fragment.mTag;
        this.f1748IiL = fragment.mRetainInstance;
        this.f1750L11I = fragment.mRemoving;
        this.f1754il = fragment.mDetached;
        this.ILL = fragment.mArguments;
        this.f1749Ll1 = fragment.mHidden;
        this.f1752lIiI = fragment.mMaxState.ordinal();
    }

    public Fragment IL1Iii(ClassLoader classLoader, lLi1LL lli1ll) {
        if (this.Lil == null) {
            Bundle bundle = this.ILL;
            if (bundle != null) {
                bundle.setClassLoader(classLoader);
            }
            Fragment fragmentIL1Iii = lli1ll.IL1Iii(classLoader, this.f4123ILil);
            this.Lil = fragmentIL1Iii;
            fragmentIL1Iii.setArguments(this.ILL);
            Bundle bundle2 = this.f1746ILl;
            if (bundle2 != null) {
                bundle2.setClassLoader(classLoader);
                this.Lil.mSavedFragmentState = this.f1746ILl;
            } else {
                this.Lil.mSavedFragmentState = new Bundle();
            }
            Fragment fragment = this.Lil;
            fragment.mWho = this.f4122I1I;
            fragment.mFromLayout = this.f1747IL;
            fragment.mRestored = true;
            fragment.mFragmentId = this.f4124Ilil;
            fragment.mContainerId = this.f1753lLi1LL;
            fragment.mTag = this.f1751iILLL1;
            fragment.mRetainInstance = this.f1748IiL;
            fragment.mRemoving = this.f1750L11I;
            fragment.mDetached = this.f1754il;
            fragment.mHidden = this.f1749Ll1;
            fragment.mMaxState = IL.ILil.values()[this.f1752lIiI];
            if (L11I.f320L1l) {
                Log.v("FragmentManager", "Instantiated fragment " + this.Lil);
            }
        }
        return this.Lil;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f4123ILil);
        sb.append(" (");
        sb.append(this.f4122I1I);
        sb.append(")}:");
        if (this.f1747IL) {
            sb.append(" fromLayout");
        }
        if (this.f1753lLi1LL != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f1753lLi1LL));
        }
        String str = this.f1751iILLL1;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f1751iILLL1);
        }
        if (this.f1748IiL) {
            sb.append(" retainInstance");
        }
        if (this.f1750L11I) {
            sb.append(" removing");
        }
        if (this.f1754il) {
            sb.append(" detached");
        }
        if (this.f1749Ll1) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4123ILil);
        parcel.writeString(this.f4122I1I);
        parcel.writeInt(this.f1747IL ? 1 : 0);
        parcel.writeInt(this.f4124Ilil);
        parcel.writeInt(this.f1753lLi1LL);
        parcel.writeString(this.f1751iILLL1);
        parcel.writeInt(this.f1748IiL ? 1 : 0);
        parcel.writeInt(this.f1750L11I ? 1 : 0);
        parcel.writeInt(this.f1754il ? 1 : 0);
        parcel.writeBundle(this.ILL);
        parcel.writeInt(this.f1749Ll1 ? 1 : 0);
        parcel.writeBundle(this.f1746ILl);
        parcel.writeInt(this.f1752lIiI);
    }

    public FragmentState(Parcel parcel) {
        this.f4123ILil = parcel.readString();
        this.f4122I1I = parcel.readString();
        this.f1747IL = parcel.readInt() != 0;
        this.f4124Ilil = parcel.readInt();
        this.f1753lLi1LL = parcel.readInt();
        this.f1751iILLL1 = parcel.readString();
        this.f1748IiL = parcel.readInt() != 0;
        this.f1750L11I = parcel.readInt() != 0;
        this.f1754il = parcel.readInt() != 0;
        this.ILL = parcel.readBundle();
        this.f1749Ll1 = parcel.readInt() != 0;
        this.f1746ILl = parcel.readBundle();
        this.f1752lIiI = parcel.readInt();
    }
}
