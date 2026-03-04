package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;
import p043lLi1LL.ILil.IL1Iii.I11li1.ILil;
import p043lLi1LL.ILil.IL1Iii.I1I;

/* loaded from: classes.dex */
public class ErrorDialogManager {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static ILil<?> f4712IL1Iii;

    @TargetApi(11)
    public static class HoneycombManagerFragment extends Fragment {

        /* renamed from: ILil, reason: collision with root package name */
        public I1I f4713ILil;

        @Override // android.app.Fragment
        public void onPause() {
            this.f4713ILil.m2896llL1ii(this);
            super.onPause();
        }

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            ErrorDialogManager.f4712IL1Iii.f4644IL1Iii.IL1Iii();
            throw null;
        }
    }
}
