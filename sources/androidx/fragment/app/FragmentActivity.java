package androidx.fragment.app;

import ILil.IL1Iii.I1I;
import ILil.ILL.IL1Iii.IL;
import ILil.ILL.IL1Iii.IiL;
import ILil.ILL.IL1Iii.iILLL1;
import ILil.Ilil.iIi1;
import ILil.p020IiL.Ilil.IL1Iii;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.L11I;
import ILil.p034lIiI.lIlii;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import okhttp3.internal.http2.Settings;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements IL1Iii.ILil, IL1Iii.IL {
    public boolean ILL;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1736ILl;
    public boolean Lil;
    public int LlLI1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f1740lIiI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public iIi1<String> f1741llL1ii;

    /* renamed from: 丨il, reason: contains not printable characters */
    public boolean f1742il;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public final IL f1737IiL = IL.ILil(new IL1Iii());

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final L11I f1739L11I = new L11I(this);

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f1738Ll1 = true;

    public class IL1Iii extends iILLL1<FragmentActivity> implements ILil.p034lIiI.iIi1, I1I {
        public IL1Iii() {
            super(FragmentActivity.this);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1, ILil.ILL.IL1Iii.I1I
        public View I1I(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        public LayoutInflater ILL() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // ILil.IL1Iii.I1I
        public OnBackPressedDispatcher ILil() {
            return FragmentActivity.this.ILil();
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: IL丨丨l */
        public void mo773ILl(Fragment fragment, String[] strArr, int i) {
            FragmentActivity.this.LlLI1(fragment, strArr, i);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1, ILil.ILL.IL1Iii.I1I
        /* renamed from: I丨L */
        public boolean mo626IL() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: I丨iL */
        public void mo774IiL(Fragment fragment) {
            FragmentActivity.this.m2439lIiI(fragment);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        public boolean Lil(Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        public boolean LlLI1(String str) {
            return ILil.p020IiL.Ilil.IL1Iii.m1363Ll1(FragmentActivity.this, str);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: Ll丨1 */
        public int mo775Ll1() {
            Window window = FragmentActivity.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: L丨1丨1丨I */
        public void mo776L11I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // ILil.p034lIiI.IiL
        public ILil.p034lIiI.IL getLifecycle() {
            return FragmentActivity.this.f1739L11I;
        }

        @Override // ILil.p034lIiI.iIi1
        public lIlii getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        public void iIi1() {
            FragmentActivity.this.iIi1();
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
        public FragmentActivity mo782il() {
            return FragmentActivity.this;
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: lIi丨I */
        public boolean mo778lIiI() {
            return FragmentActivity.this.getWindow() != null;
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: lI丨lii */
        public void mo779lIlii(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
            FragmentActivity.this.m2440lIlii(fragment, intentSender, i, intent, i2, i3, i4, bundle);
        }

        @Override // ILil.ILL.IL1Iii.iILLL1
        /* renamed from: ll丨L1ii */
        public void mo780llL1ii(Fragment fragment, Intent intent, int i, Bundle bundle) {
            FragmentActivity.this.m2441llL1ii(fragment, intent, i, bundle);
        }
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public static void m2434IiL(int i) {
        if ((i & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m2435Ll1(IiL iiL, IL.ILil iLil) {
        boolean zM2435Ll1 = false;
        for (Fragment fragment : iiL.mo675lLi1LL()) {
            if (fragment != null) {
                if (fragment.getLifecycle().ILil().isAtLeast(IL.ILil.STARTED)) {
                    fragment.mLifecycleRegistry.LlLI1(iLil);
                    zM2435Ll1 = true;
                }
                if (fragment.getHost() != null) {
                    zM2435Ll1 |= m2435Ll1(fragment.getChildFragmentManager(), iLil);
                }
            }
        }
        return zM2435Ll1;
    }

    @Override // ILil.p020IiL.Ilil.IL1Iii.IL
    public final void IL1Iii(int i) {
        if (this.f1740lIiI || i == -1) {
            return;
        }
        m2434IiL(i);
    }

    public final void ILL() {
        while (m2435Ll1(m2442il(), IL.ILil.CREATED)) {
        }
    }

    @Deprecated
    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m2436ILl(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    public void Lil() {
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_RESUME);
        this.f1737IiL.LlLI1();
    }

    public void LlLI1(Fragment fragment, String[] strArr, int i) {
        if (i == -1) {
            ILil.p020IiL.Ilil.IL1Iii.ILL(this, strArr, i);
            return;
        }
        m2434IiL(i);
        try {
            this.f1740lIiI = true;
            ILil.p020IiL.Ilil.IL1Iii.ILL(this, strArr, ((m2438iILLL1(fragment) + 1) << 16) + (i & Settings.DEFAULT_INITIAL_WINDOW_SIZE));
        } finally {
            this.f1740lIiI = false;
        }
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final View m2437L11I(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f1737IiL.I11L(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f1742il);
        printWriter.print(" mResumed=");
        printWriter.print(this.ILL);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1738Ll1);
        if (getApplication() != null) {
            ILil.p017ILl.IL1Iii.IL1Iii.ILil(this).IL1Iii(str2, fileDescriptor, printWriter, strArr);
        }
        this.f1737IiL.I11li1().ILil(str, fileDescriptor, printWriter, strArr);
    }

    @Deprecated
    public void iIi1() {
        invalidateOptionsMenu();
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m2438iILLL1(Fragment fragment) {
        if (this.f1741llL1ii.m1152lIiI() >= 65534) {
            throw new IllegalStateException("Too many pending Fragment activity results.");
        }
        while (this.f1741llL1ii.m1151iILLL1(this.LlLI1) >= 0) {
            this.LlLI1 = (this.LlLI1 + 1) % 65534;
        }
        int i = this.LlLI1;
        this.f1741llL1ii.ILL(i, fragment.mWho);
        this.LlLI1 = (this.LlLI1 + 1) % 65534;
        return i;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2439lIiI(Fragment fragment) {
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m2440lIlii(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        this.f1736ILl = true;
        try {
            if (i == -1) {
                ILil.p020IiL.Ilil.IL1Iii.m1361ILl(this, intentSender, i, intent, i2, i3, i4, bundle);
            } else {
                m2434IiL(i);
                ILil.p020IiL.Ilil.IL1Iii.m1361ILl(this, intentSender, ((m2438iILLL1(fragment) + 1) << 16) + (i & Settings.DEFAULT_INITIAL_WINDOW_SIZE), intent, i2, i3, i4, bundle);
            }
        } finally {
            this.f1736ILl = false;
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2441llL1ii(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        this.Lil = true;
        try {
            if (i == -1) {
                ILil.p020IiL.Ilil.IL1Iii.m1365lIiI(this, intent, -1, bundle);
            } else {
                m2434IiL(i);
                ILil.p020IiL.Ilil.IL1Iii.m1365lIiI(this, intent, ((m2438iILLL1(fragment) + 1) << 16) + (i & Settings.DEFAULT_INITIAL_WINDOW_SIZE), bundle);
            }
        } finally {
            this.Lil = false;
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f1737IiL.m669lL();
        int i3 = i >> 16;
        if (i3 == 0) {
            IL1Iii.I1I i1iM1364L11I = ILil.p020IiL.Ilil.IL1Iii.m1364L11I();
            if (i1iM1364L11I == null || !i1iM1364L11I.IL1Iii(this, i, i2, intent)) {
                super.onActivityResult(i, i2, intent);
                return;
            }
            return;
        }
        int i4 = i3 - 1;
        String strIlil = this.f1741llL1ii.Ilil(i4);
        this.f1741llL1ii.m1149Ll1(i4);
        if (strIlil == null) {
            Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            return;
        }
        Fragment fragmentIIlLiL = this.f1737IiL.iIlLiL(strIlil);
        if (fragmentIIlLiL != null) {
            fragmentIIlLiL.onActivityResult(i & Settings.DEFAULT_INITIAL_WINDOW_SIZE, i2, intent);
            return;
        }
        Log.w("FragmentActivity", "Activity result no fragment exists for who: " + strIlil);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1737IiL.m669lL();
        this.f1737IiL.m659IL(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f1737IiL.IL1Iii(null);
        if (bundle != null) {
            this.f1737IiL.llliI(bundle.getParcelable("android:support:fragments"));
            if (bundle.containsKey("android:support:next_request_index")) {
                this.LlLI1 = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.f1741llL1ii = new iIi1<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.f1741llL1ii.ILL(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.f1741llL1ii == null) {
            this.f1741llL1ii = new iIi1<>();
            this.LlLI1 = 0;
        }
        super.onCreate(bundle);
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_CREATE);
        this.f1737IiL.m667lLi1LL();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return i == 0 ? super.onCreatePanelMenu(i, menu) | this.f1737IiL.m663iILLL1(menu, getMenuInflater()) : super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewM2437L11I = m2437L11I(view, str, context, attributeSet);
        return viewM2437L11I == null ? super.onCreateView(view, str, context, attributeSet) : viewM2437L11I;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f1737IiL.m660IiL();
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f1737IiL.m662L11I();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f1737IiL.ILL(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.f1737IiL.Ilil(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.f1737IiL.m668il(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f1737IiL.m669lL();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f1737IiL.m661Ll1(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.ILL = false;
        this.f1737IiL.m664lIiI();
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.f1737IiL.m658ILl(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        Lil();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? m2436ILl(view, menu) | this.f1737IiL.Lil(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, ILil.I丨iL.Ilil.IL1Iii.ILil
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f1737IiL.m669lL();
        int i2 = (i >> 16) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String strIlil = this.f1741llL1ii.Ilil(i3);
            this.f1741llL1ii.m1149Ll1(i3);
            if (strIlil == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment fragmentIIlLiL = this.f1737IiL.iIlLiL(strIlil);
            if (fragmentIIlLiL != null) {
                fragmentIIlLiL.onRequestPermissionsResult(i & Settings.DEFAULT_INITIAL_WINDOW_SIZE, strArr, iArr);
                return;
            }
            Log.w("FragmentActivity", "Activity result no fragment exists for who: " + strIlil);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.ILL = true;
        this.f1737IiL.m669lL();
        this.f1737IiL.iIi1();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ILL();
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_STOP);
        Parcelable parcelableM670l = this.f1737IiL.m670l();
        if (parcelableM670l != null) {
            bundle.putParcelable("android:support:fragments", parcelableM670l);
        }
        if (this.f1741llL1ii.m1152lIiI() > 0) {
            bundle.putInt("android:support:next_request_index", this.LlLI1);
            int[] iArr = new int[this.f1741llL1ii.m1152lIiI()];
            String[] strArr = new String[this.f1741llL1ii.m1152lIiI()];
            for (int i = 0; i < this.f1741llL1ii.m1152lIiI(); i++) {
                iArr[i] = this.f1741llL1ii.m1154il(i);
                strArr[i] = this.f1741llL1ii.m1147ILl(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f1738Ll1 = false;
        if (!this.f1742il) {
            this.f1742il = true;
            this.f1737IiL.I1I();
        }
        this.f1737IiL.m669lL();
        this.f1737IiL.iIi1();
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_START);
        this.f1737IiL.m666llL1ii();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f1737IiL.m669lL();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f1738Ll1 = true;
        ILL();
        this.f1737IiL.m665lIlii();
        this.f1739L11I.m1706L11I(IL.IL1Iii.ON_STOP);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.Lil && i != -1) {
            m2434IiL(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        if (!this.f1736ILl && i != -1) {
            m2434IiL(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public IiL m2442il() {
        return this.f1737IiL.I11li1();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewM2437L11I = m2437L11I(null, str, context, attributeSet);
        return viewM2437L11I == null ? super.onCreateView(str, context, attributeSet) : viewM2437L11I;
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.Lil && i != -1) {
            m2434IiL(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (!this.f1736ILl && i != -1) {
            m2434IiL(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
