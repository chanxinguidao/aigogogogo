package androidx.fragment.app;

import ILil.ILL.IL1Iii.ILL;
import ILil.ILL.IL1Iii.IiL;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TabHost;
import java.util.ArrayList;

@Deprecated
/* loaded from: classes.dex */
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: I1I, reason: collision with root package name */
    public Context f4125I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final ArrayList<IL1Iii> f4126ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public int f4127Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public IiL f1755IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f1756IiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii f1757iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public TabHost.OnTabChangeListener f1758lLi1LL;

    public static final class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        public final Bundle f4128I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final String f4129IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Class<?> f4130ILil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public Fragment f1759IL;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* renamed from: ILil, reason: collision with root package name */
        public String f4131ILil;

        public static class IL1Iii implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f4131ILil + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f4131ILil);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f4131ILil = parcel.readString();
        }
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        this.f4126ILil = new ArrayList<>();
        I1I(context, null);
    }

    public final void I1I(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.f4127Ilil = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    public final ILL IL1Iii(String str, ILL ill) {
        Fragment fragment;
        IL1Iii iL1IiiILil = ILil(str);
        if (this.f1757iILLL1 != iL1IiiILil) {
            if (ill == null) {
                ill = this.f1755IL.IL1Iii();
            }
            IL1Iii iL1Iii = this.f1757iILLL1;
            if (iL1Iii != null && (fragment = iL1Iii.f1759IL) != null) {
                ill.mo630L11I(fragment);
            }
            if (iL1IiiILil != null) {
                Fragment fragment2 = iL1IiiILil.f1759IL;
                if (fragment2 == null) {
                    Fragment fragmentIL1Iii = this.f1755IL.Ilil().IL1Iii(this.f4125I1I.getClassLoader(), iL1IiiILil.f4130ILil.getName());
                    iL1IiiILil.f1759IL = fragmentIL1Iii;
                    fragmentIL1Iii.setArguments(iL1IiiILil.f4128I1I);
                    ill.ILil(this.f4127Ilil, iL1IiiILil.f1759IL, iL1IiiILil.f4129IL1Iii);
                } else {
                    ill.Ilil(fragment2);
                }
            }
            this.f1757iILLL1 = iL1IiiILil;
        }
        return ill;
    }

    public final IL1Iii ILil(String str) {
        int size = this.f4126ILil.size();
        for (int i = 0; i < size; i++) {
            IL1Iii iL1Iii = this.f4126ILil.get(i);
            if (iL1Iii.f4129IL1Iii.equals(str)) {
                return iL1Iii;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f4126ILil.size();
        ILL illIL1Iii = null;
        for (int i = 0; i < size; i++) {
            IL1Iii iL1Iii = this.f4126ILil.get(i);
            Fragment fragmentMo671IL = this.f1755IL.mo671IL(iL1Iii.f4129IL1Iii);
            iL1Iii.f1759IL = fragmentMo671IL;
            if (fragmentMo671IL != null && !fragmentMo671IL.isDetached()) {
                if (iL1Iii.f4129IL1Iii.equals(currentTabTag)) {
                    this.f1757iILLL1 = iL1Iii;
                } else {
                    if (illIL1Iii == null) {
                        illIL1Iii = this.f1755IL.IL1Iii();
                    }
                    illIL1Iii.mo630L11I(iL1Iii.f1759IL);
                }
            }
        }
        this.f1756IiL = true;
        ILL illIL1Iii2 = IL1Iii(currentTabTag, illIL1Iii);
        if (illIL1Iii2 != null) {
            illIL1Iii2.mo636lLi1LL();
            this.f1755IL.I1I();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1756IiL = false;
    }

    @Override // android.view.View
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f4131ILil);
    }

    @Override // android.view.View
    @Deprecated
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4131ILil = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        ILL illIL1Iii;
        if (this.f1756IiL && (illIL1Iii = IL1Iii(str, null)) != null) {
            illIL1Iii.mo636lLi1LL();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f1758lLi1LL;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f1758lLi1LL = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4126ILil = new ArrayList<>();
        I1I(context, attributeSet);
    }
}
