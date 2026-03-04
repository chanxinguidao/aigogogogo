package androidx.appcompat.app;

import ILil.ILil.C0118il;
import ILil.ILil.p013Ll1.C0109il;
import ILil.ILil.p015lIlii.C0111ill;
import ILil.ILil.p015lIlii.LIll;
import ILil.ILil.p015lIlii.iIi1;
import ILil.ILil.p015lIlii.llI;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl;
import ILil.ILil.p016llL1ii.ILil;
import ILil.ILil.p016llL1ii.WindowCallbackC0117il;
import ILil.ILil.p016llL1ii.iILLL1;
import ILil.p020IiL.p021ILl.C0121lIII;
import ILil.p020IiL.p021ILl.C1;
import ILil.p020IiL.p021ILl.IL;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.llliI;
import ILil.p034lIiI.IL;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import com.mysql.jdbc.MysqlErrorNumbers;
import java.lang.Thread;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends ILil.ILil.p013Ll1.I1I implements IiL.IL1Iii, LayoutInflater.Factory2 {

    /* renamed from: I丨, reason: contains not printable characters */
    public static final int[] f1353I;

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final boolean f1354LlLiLL;
    public static final Map<Class<?>, Integer> iI = new ILil.Ilil.Ll1();

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final boolean f1355iILilI;

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public static boolean f1356iiIIi11;
    public ViewGroup I11L;
    public boolean I11li1;

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f1357I1L11L;

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f1358IIiI;
    public MenuInflater ILL;

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f1359ILLIi;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public L11I f1360ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public final Object f3883Ilil;

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public boolean f1361IIi;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public ILL f1362IiL;

    /* renamed from: L11丨, reason: contains not printable characters */
    public int f1363L11;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f1364L111;

    /* renamed from: LI丨l, reason: contains not printable characters */
    public AppCompatViewInflater f1365LIl;

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean f1366LIll;
    public boolean LL1IL;
    public lIiI LLL;
    public LlLI1 Lil;

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public int f1367LlIl;
    public ILil.ILil.p016llL1ii.ILil LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public CharSequence f1368Ll1;

    /* renamed from: L丨1l, reason: contains not printable characters */
    public PanelFeatureState f1369L1l;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ILil.ILil.p013Ll1.ILil f1370L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public boolean f1371LlLLL;
    public Rect i1;

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public lIiI f1372iI1iI;
    public Runnable iIi1;
    public boolean iIilII1;
    public llliI iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Window f1373iILLL1;

    /* renamed from: ili丨11, reason: contains not printable characters */
    public Rect f1374ili11;

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f1375ill;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public PanelFeatureState[] f1376l1IIi1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public ILil.ILil.p015lIlii.Lil f1377lIiI;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public boolean f1378lIII;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public PopupWindow f1379lIlii;
    public boolean llI;
    public TextView llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public ActionBarContextView f1380llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Context f1381lLi1LL;

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f1382lliiI1;

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public final Runnable f1383li11;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean f1384iILLl;

    /* renamed from: 丨il, reason: contains not printable characters */
    public ActionBar f1385il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public boolean f1386lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public View f1387l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public boolean f1388;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean f1389LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean f13901;

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f1391;

    public class I1I implements ILil.p020IiL.p021ILl.LlLI1 {
        public I1I() {
        }

        @Override // ILil.p020IiL.p021ILl.LlLI1
        public C0121lIII onApplyWindowInsets(View view, C0121lIII c0121lIII) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            int iIlil = c0121lIII.Ilil();
            int iM2235iil1 = AppCompatDelegateImpl.this.m2235iil1(iIlil);
            if (iIlil != iM2235iil1) {
                c0121lIII = c0121lIII.m1352IiL(c0121lIII.I1I(), iM2235iil1, c0121lIII.m1351IL(), c0121lIII.ILil());
            }
            return iIlLiL.m1322li11(view, c0121lIII);
        }
    }

    public static class IL1Iii implements Thread.UncaughtExceptionHandler {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f3885IL1Iii;

        public IL1Iii(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f3885IL1Iii = uncaughtExceptionHandler;
        }

        public final boolean IL1Iii(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!IL1Iii(th)) {
                this.f3885IL1Iii.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f3885IL1Iii.uncaughtException(thread, notFoundException);
        }
    }

    public class ILil implements Runnable {
        public ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f1359ILLIi & 1) != 0) {
                appCompatDelegateImpl.m2219IIiI(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f1359ILLIi & 4096) != 0) {
                appCompatDelegateImpl2.m2219IIiI(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f1357I1L11L = false;
            appCompatDelegateImpl3.f1359ILLIi = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C0147ILl extends lIiI {

        /* renamed from: I1I, reason: collision with root package name */
        public final ILil.ILil.p013Ll1.L11I f3888I1I;

        public C0147ILl(ILil.ILil.p013Ll1.L11I l11i) {
            super();
            this.f3888I1I = l11i;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        public int I1I() {
            return this.f3888I1I.m842IL() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        public IntentFilter ILil() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        /* renamed from: I丨L, reason: contains not printable characters */
        public void mo2254IL() {
            AppCompatDelegateImpl.this.LL1IL();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$I丨L, reason: invalid class name */
    public class IL implements iIi1.IL1Iii {
        public IL() {
        }

        @Override // ILil.ILil.lI丨lii.iIi1.IL1Iii
        public void IL1Iii(Rect rect) {
            rect.top = AppCompatDelegateImpl.this.m2235iil1(rect.top);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$I丨iL, reason: invalid class name */
    public class IiL extends C1 {
        public IiL() {
        }

        @Override // ILil.p020IiL.p021ILl.C1, ILil.p020IiL.p021ILl.l
        public void I1I(View view) {
            AppCompatDelegateImpl.this.f1380llL1ii.setVisibility(0);
            AppCompatDelegateImpl.this.f1380llL1ii.sendAccessibilityEvent(32);
            if (AppCompatDelegateImpl.this.f1380llL1ii.getParent() instanceof View) {
                iIlLiL.I1((View) AppCompatDelegateImpl.this.f1380llL1ii.getParent());
            }
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            AppCompatDelegateImpl.this.f1380llL1ii.setAlpha(1.0f);
            AppCompatDelegateImpl.this.iIlLiL.m1359lLi1LL(null);
            AppCompatDelegateImpl.this.iIlLiL = null;
        }
    }

    public class Lil extends ContentFrameLayout {
        public Lil(Context context) {
            super(context);
        }

        public final boolean I1I(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m2227LlIl(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !I1I((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m2222IIi(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(ILil.ILil.p014lIiI.IL1Iii.IL1Iii.m874IL(getContext(), i));
        }
    }

    public final class LlLI1 implements InterfaceC0115ILl.IL1Iii {
        public LlLI1() {
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public boolean IL1Iii(ILil.ILil.p016llL1ii.ILL.IiL iiL) {
            Window.Callback callbackM2225LIl;
            if (iiL != null) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f1378lIII || (callbackM2225LIl = appCompatDelegateImpl.m2225LIl()) == null || AppCompatDelegateImpl.this.f1391) {
                return true;
            }
            callbackM2225LIl.onMenuOpened(108, iiL);
            return true;
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public void onCloseMenu(ILil.ILil.p016llL1ii.ILL.IiL iiL, boolean z) {
            ILil.ILil.p016llL1ii.ILL.IiL rootMenu = iiL.getRootMenu();
            boolean z2 = rootMenu != iiL;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                iiL = rootMenu;
            }
            PanelFeatureState panelFeatureStateM2218I1L11L = appCompatDelegateImpl.m2218I1L11L(iiL);
            if (panelFeatureStateM2218I1L11L != null) {
                if (!z2) {
                    AppCompatDelegateImpl.this.m2226LIll(panelFeatureStateM2218I1L11L, z);
                } else {
                    AppCompatDelegateImpl.this.m2240l1IIi1(panelFeatureStateM2218I1L11L.f3895IL1Iii, panelFeatureStateM2218I1L11L, rootMenu);
                    AppCompatDelegateImpl.this.m2226LIll(panelFeatureStateM2218I1L11L, true);
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$Ll丨1, reason: invalid class name */
    public class Ll1 extends lIiI {

        /* renamed from: I1I, reason: collision with root package name */
        public final PowerManager f3892I1I;

        public Ll1(Context context) {
            super();
            this.f3892I1I = (PowerManager) context.getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        public int I1I() {
            return (Build.VERSION.SDK_INT < 21 || !this.f3892I1I.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        public IntentFilter ILil() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.lIiI
        /* renamed from: I丨L */
        public void mo2254IL() {
            AppCompatDelegateImpl.this.LL1IL();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$L丨1丨1丨I, reason: invalid class name */
    public final class L11I implements InterfaceC0115ILl.IL1Iii {
        public L11I() {
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public boolean IL1Iii(ILil.ILil.p016llL1ii.ILL.IiL iiL) {
            Window.Callback callbackM2225LIl = AppCompatDelegateImpl.this.m2225LIl();
            if (callbackM2225LIl == null) {
                return true;
            }
            callbackM2225LIl.onMenuOpened(108, iiL);
            return true;
        }

        @Override // ILil.ILil.p016llL1ii.ILL.InterfaceC0115ILl.IL1Iii
        public void onCloseMenu(ILil.ILil.p016llL1ii.ILL.IiL iiL, boolean z) {
            AppCompatDelegateImpl.this.m2229L1l(iiL);
        }
    }

    public static final class PanelFeatureState {

        /* renamed from: I1I, reason: collision with root package name */
        public int f3894I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public int f3895IL1Iii;
        public ILil.ILil.p016llL1ii.ILL.lLi1LL ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3896ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public boolean f1395ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3897Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f1396IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public View f1397IiL;
        public boolean Lil;
        public boolean LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public Context f1398Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public View f1399L11I;
        public Bundle iIi1;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public ViewGroup f1400iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public boolean f1401lIiI;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public boolean f1402lIlii;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public boolean f1403llL1ii = false;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1404lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public ILil.ILil.p016llL1ii.ILL.IiL f1405il;

        @SuppressLint({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

            /* renamed from: I1I, reason: collision with root package name */
            public boolean f3898I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public int f3899ILil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public Bundle f1406IL;

            public static class IL1Iii implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: I1I, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.IL1Iii(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: ILil, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.IL1Iii(parcel, classLoader);
                }
            }

            public static SavedState IL1Iii(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f3899ILil = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.f3898I1I = z;
                if (z) {
                    savedState.f1406IL = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f3899ILil);
                parcel.writeInt(this.f3898I1I ? 1 : 0);
                if (this.f3898I1I) {
                    parcel.writeBundle(this.f1406IL);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.f3895IL1Iii = i;
        }

        public void I1I(ILil.ILil.p016llL1ii.ILL.IiL iiL) {
            ILil.ILil.p016llL1ii.ILL.lLi1LL lli1ll;
            ILil.ILil.p016llL1ii.ILL.IiL iiL2 = this.f1405il;
            if (iiL == iiL2) {
                return;
            }
            if (iiL2 != null) {
                iiL2.removeMenuPresenter(this.ILL);
            }
            this.f1405il = iiL;
            if (iiL == null || (lli1ll = this.ILL) == null) {
                return;
            }
            iiL.addMenuPresenter(lli1ll);
        }

        public ILil.ILil.p016llL1ii.ILL.Lil IL1Iii(InterfaceC0115ILl.IL1Iii iL1Iii) {
            if (this.f1405il == null) {
                return null;
            }
            if (this.ILL == null) {
                ILil.ILil.p016llL1ii.ILL.lLi1LL lli1ll = new ILil.ILil.p016llL1ii.ILL.lLi1LL(this.f1398Ll1, ILil.ILil.IiL.abc_list_menu_item_layout);
                this.ILL = lli1ll;
                lli1ll.setCallback(iL1Iii);
                this.f1405il.addMenuPresenter(this.ILL);
            }
            return this.ILL.ILil(this.f1400iILLL1);
        }

        public boolean ILil() {
            if (this.f1397IiL == null) {
                return false;
            }
            return this.f1399L11I != null || this.ILL.IL1Iii().getCount() > 0;
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public void m2255IL(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(ILil.ILil.IL1Iii.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(ILil.ILil.IL1Iii.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(C0118il.Theme_AppCompat_CompactMenu, true);
            }
            ILil.ILil.p016llL1ii.IL il = new ILil.ILil.p016llL1ii.IL(context, 0);
            il.getTheme().setTo(themeNewTheme);
            this.f1398Ll1 = il;
            TypedArray typedArrayObtainStyledAttributes = il.obtainStyledAttributes(ILil.ILil.ILL.AppCompatTheme);
            this.f3896ILil = typedArrayObtainStyledAttributes.getResourceId(ILil.ILil.ILL.AppCompatTheme_panelBackground, 0);
            this.f1404lLi1LL = typedArrayObtainStyledAttributes.getResourceId(ILil.ILil.ILL.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$iI丨LLL1$IL1Iii */
        public class IL1Iii extends C1 {
            public IL1Iii() {
            }

            @Override // ILil.p020IiL.p021ILl.C1, ILil.p020IiL.p021ILl.l
            public void I1I(View view) {
                AppCompatDelegateImpl.this.f1380llL1ii.setVisibility(0);
            }

            @Override // ILil.p020IiL.p021ILl.l
            public void ILil(View view) {
                AppCompatDelegateImpl.this.f1380llL1ii.setAlpha(1.0f);
                AppCompatDelegateImpl.this.iIlLiL.m1359lLi1LL(null);
                AppCompatDelegateImpl.this.iIlLiL = null;
            }
        }

        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f1379lIlii.showAtLocation(appCompatDelegateImpl.f1380llL1ii, 55, 0, 0);
            AppCompatDelegateImpl.this.m2243lliiI1();
            if (!AppCompatDelegateImpl.this.ILI1Ll()) {
                AppCompatDelegateImpl.this.f1380llL1ii.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f1380llL1ii.setVisibility(0);
                return;
            }
            AppCompatDelegateImpl.this.f1380llL1ii.setAlpha(0.0f);
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            llliI llliiI1I = iIlLiL.I1I(appCompatDelegateImpl2.f1380llL1ii);
            llliiI1I.IL1Iii(1.0f);
            appCompatDelegateImpl2.iIlLiL = llliiI1I;
            AppCompatDelegateImpl.this.iIlLiL.m1359lLi1LL(new IL1Iii());
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$lIi丨I, reason: invalid class name */
    public abstract class lIiI {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public BroadcastReceiver f3902IL1Iii;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$lIi丨I$IL1Iii */
        public class IL1Iii extends BroadcastReceiver {
            public IL1Iii() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                lIiI.this.mo2254IL();
            }
        }

        public lIiI() {
        }

        public abstract int I1I();

        public void IL1Iii() {
            BroadcastReceiver broadcastReceiver = this.f3902IL1Iii;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f1381lLi1LL.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f3902IL1Iii = null;
            }
        }

        public abstract IntentFilter ILil();

        public void Ilil() {
            IL1Iii();
            IntentFilter intentFilterILil = ILil();
            if (intentFilterILil == null || intentFilterILil.countActions() == 0) {
                return;
            }
            if (this.f3902IL1Iii == null) {
                this.f3902IL1Iii = new IL1Iii();
            }
            AppCompatDelegateImpl.this.f1381lLi1LL.registerReceiver(this.f3902IL1Iii, intentFilterILil);
        }

        /* renamed from: I丨L */
        public abstract void mo2254IL();
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements ContentFrameLayout.IL1Iii {
        public lLi1LL() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.IL1Iii
        public void IL1Iii() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.IL1Iii
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m2223L11();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$丨il, reason: invalid class name and case insensitive filesystem */
    public class C0148il implements ILil.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public ILil.IL1Iii f3906IL1Iii;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$丨il$IL1Iii */
        public class IL1Iii extends C1 {
            public IL1Iii() {
            }

            @Override // ILil.p020IiL.p021ILl.l
            public void ILil(View view) {
                AppCompatDelegateImpl.this.f1380llL1ii.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f1379lIlii;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f1380llL1ii.getParent() instanceof View) {
                    iIlLiL.I1((View) AppCompatDelegateImpl.this.f1380llL1ii.getParent());
                }
                AppCompatDelegateImpl.this.f1380llL1ii.removeAllViews();
                AppCompatDelegateImpl.this.iIlLiL.m1359lLi1LL(null);
                AppCompatDelegateImpl.this.iIlLiL = null;
            }
        }

        public C0148il(ILil.IL1Iii iL1Iii) {
            this.f3906IL1Iii = iL1Iii;
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public boolean I1I(ILil.ILil.p016llL1ii.ILil iLil, Menu menu) {
            return this.f3906IL1Iii.I1I(iLil, menu);
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public void IL1Iii(ILil.ILil.p016llL1ii.ILil iLil) {
            this.f3906IL1Iii.IL1Iii(iLil);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f1379lIlii != null) {
                appCompatDelegateImpl.f1373iILLL1.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.iIi1);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f1380llL1ii != null) {
                appCompatDelegateImpl2.m2243lliiI1();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                llliI llliiI1I = iIlLiL.I1I(appCompatDelegateImpl3.f1380llL1ii);
                llliiI1I.IL1Iii(0.0f);
                appCompatDelegateImpl3.iIlLiL = llliiI1I;
                AppCompatDelegateImpl.this.iIlLiL.m1359lLi1LL(new IL1Iii());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            ILil.ILil.p013Ll1.ILil iLil2 = appCompatDelegateImpl4.f1370L11I;
            if (iLil2 != null) {
                iLil2.onSupportActionModeFinished(appCompatDelegateImpl4.LlLI1);
            }
            AppCompatDelegateImpl.this.LlLI1 = null;
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public boolean ILil(ILil.ILil.p016llL1ii.ILil iLil, Menu menu) {
            return this.f3906IL1Iii.ILil(iLil, menu);
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        /* renamed from: I丨L */
        public boolean mo1107IL(ILil.ILil.p016llL1ii.ILil iLil, MenuItem menuItem) {
            return this.f3906IL1Iii.mo1107IL(iLil, menuItem);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        boolean z2 = i < 21;
        f1354LlLiLL = z2;
        f1353I = new int[]{R.attr.windowBackground};
        if (i >= 21 && i <= 25) {
            z = true;
        }
        f1355iILilI = z;
        if (!z2 || f1356iiIIi11) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new IL1Iii(Thread.getDefaultUncaughtExceptionHandler()));
        f1356iiIIi11 = true;
    }

    public AppCompatDelegateImpl(Activity activity, ILil.ILil.p013Ll1.ILil iLil) {
        this(activity, null, iLil, activity);
    }

    public final boolean I1() throws PackageManager.NameNotFoundException {
        if (!this.f1382lliiI1 && (this.f3883Ilil instanceof Activity)) {
            PackageManager packageManager = this.f1381lLi1LL.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f1381lLi1LL, this.f3883Ilil.getClass()), 0);
                this.f1358IIiI = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f1358IIiI = false;
            }
        }
        this.f1382lliiI1 = true;
        return this.f1358IIiI;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public boolean I11L(int i) {
        int iM2239iILiiLl = m2239iILiiLl(i);
        if (this.f1388 && iM2239iILiiLl == 108) {
            return false;
        }
        if (this.f1378lIII && iM2239iILiiLl == 1) {
            this.f1378lIII = false;
        }
        if (iM2239iILiiLl == 1) {
            LIlLi();
            this.f1388 = true;
            return true;
        }
        if (iM2239iILiiLl == 2) {
            LIlLi();
            this.f13901 = true;
            return true;
        }
        if (iM2239iILiiLl == 5) {
            LIlLi();
            this.f1371LlLLL = true;
            return true;
        }
        if (iM2239iILiiLl == 10) {
            LIlLi();
            this.f1364L111 = true;
            return true;
        }
        if (iM2239iILiiLl == 108) {
            LIlLi();
            this.f1378lIII = true;
            return true;
        }
        if (iM2239iILiiLl != 109) {
            return this.f1373iILLL1.requestFeature(iM2239iILiiLl);
        }
        LIlLi();
        this.LL1IL = true;
        return true;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void I11li1() {
        this.f1375ill = false;
        ILil.ILil.p013Ll1.I1I.m827lIiI(this);
        ActionBar actionBarMo832L11I = mo832L11I();
        if (actionBarMo832L11I != null) {
            actionBarMo832L11I.iIi1(false);
        }
        if (this.f3883Ilil instanceof Dialog) {
            m2250iILLl();
        }
    }

    public final boolean I1IILIIL(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateI1 = i1(i, true);
        if (panelFeatureStateI1.Lil) {
            return false;
        }
        return m2232iI1LI(panelFeatureStateI1, keyEvent);
    }

    /* renamed from: I1L丨11L, reason: contains not printable characters */
    public PanelFeatureState m2218I1L11L(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f1376l1IIi1;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.f1405il == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m2219IIiI(int i) {
        PanelFeatureState panelFeatureStateI1;
        PanelFeatureState panelFeatureStateI12 = i1(i, true);
        if (panelFeatureStateI12.f1405il != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateI12.f1405il.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateI12.iIi1 = bundle;
            }
            panelFeatureStateI12.f1405il.stopDispatchingItemsChanged();
            panelFeatureStateI12.f1405il.clear();
        }
        panelFeatureStateI12.f1402lIlii = true;
        panelFeatureStateI12.f1403llL1ii = true;
        if ((i != 108 && i != 0) || this.f1377lIiI == null || (panelFeatureStateI1 = i1(0, false)) == null) {
            return;
        }
        panelFeatureStateI1.f1401lIiI = false;
        m2232iI1LI(panelFeatureStateI1, null);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void IL1Iii(View view, ViewGroup.LayoutParams layoutParams) {
        LLL();
        ((ViewGroup) this.I11L.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1362IiL.IL1Iii().onContentChanged();
    }

    public final boolean ILI1Ll() {
        ViewGroup viewGroup;
        return this.f1386lL && (viewGroup = this.I11L) != null && iIlLiL.m1297LlIl(viewGroup);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void ILL() {
        ActionBar actionBarMo832L11I = mo832L11I();
        if (actionBarMo832L11I == null || !actionBarMo832L11I.m2195Ll1()) {
            m2233iILilI(0);
        }
    }

    /* renamed from: ILL丨Ii, reason: contains not printable characters */
    public final Context m2220ILLIi() {
        ActionBar actionBarMo832L11I = mo832L11I();
        Context contextILL = actionBarMo832L11I != null ? actionBarMo832L11I.ILL() : null;
        return contextILL == null ? this.f1381lLi1LL : contextILL;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void ILil(Context context) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        m2224L111(false);
        this.f1361IIi = true;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: IL丨丨l */
    public void mo830ILl(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        ActionBar actionBarMo832L11I;
        if (this.f1378lIII && this.f1386lL && (actionBarMo832L11I = mo832L11I()) != null) {
            actionBarMo832L11I.mo855lIiI(configuration);
        }
        ILil.ILil.p015lIlii.iILLL1.ILil().m971iILLL1(this.f1381lLi1LL);
        m2224L111(false);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public <T extends View> T Ilil(int i) {
        LLL();
        return (T) this.f1373iILLL1.findViewById(i);
    }

    /* renamed from: I丨, reason: contains not printable characters */
    public final boolean m2221I(PanelFeatureState panelFeatureState) {
        panelFeatureState.m2255IL(m2220ILLIi());
        panelFeatureState.f1400iILLL1 = new Lil(panelFeatureState.f1398Ll1);
        panelFeatureState.f3894I1I = 81;
        return true;
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public void m2222IIi(int i) {
        m2226LIll(i1(i, true), true);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: I丨iL */
    public MenuInflater mo831IiL() {
        if (this.ILL == null) {
            iI();
            ActionBar actionBar = this.f1385il;
            this.ILL = new ILil.ILil.p016llL1ii.IiL(actionBar != null ? actionBar.ILL() : this.f1381lLi1LL);
        }
        return this.ILL;
    }

    /* renamed from: L11丨, reason: contains not printable characters */
    public void m2223L11() {
        ILil.ILil.p016llL1ii.ILL.IiL iiL;
        ILil.ILil.p015lIlii.Lil lil = this.f1377lIiI;
        if (lil != null) {
            lil.mo930L11I();
        }
        if (this.f1379lIlii != null) {
            this.f1373iILLL1.getDecorView().removeCallbacks(this.iIi1);
            if (this.f1379lIlii.isShowing()) {
                try {
                    this.f1379lIlii.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f1379lIlii = null;
        }
        m2243lliiI1();
        PanelFeatureState panelFeatureStateI1 = i1(0, false);
        if (panelFeatureStateI1 == null || (iiL = panelFeatureStateI1.f1405il) == null) {
            return;
        }
        iiL.close();
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m2224L111(boolean z) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        if (this.f1391) {
            return false;
        }
        int iLlI = llI();
        boolean zLi = li(L1iI1(iLlI), z);
        if (iLlI == 0) {
            iIilII1().Ilil();
        } else {
            lIiI liii = this.LLL;
            if (liii != null) {
                liii.IL1Iii();
            }
        }
        if (iLlI == 3) {
            m2244li11().Ilil();
        } else {
            lIiI liii2 = this.f1372iI1iI;
            if (liii2 != null) {
                liii2.IL1Iii();
            }
        }
        return zLi;
    }

    public int L1iI1(int i) {
        if (i == -100) {
            return -1;
        }
        if (i == -1) {
            return i;
        }
        if (i == 0) {
            if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) this.f1381lLi1LL.getSystemService(UiModeManager.class)).getNightMode() != 0) {
                return iIilII1().I1I();
            }
            return -1;
        }
        if (i == 1 || i == 2) {
            return i;
        }
        if (i == 3) {
            return m2244li11().I1I();
        }
        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
    }

    public void LI11(int i) {
        if (i == 108) {
            ActionBar actionBarMo832L11I = mo832L11I();
            if (actionBarMo832L11I != null) {
                actionBarMo832L11I.mo851L11I(false);
                return;
            }
            return;
        }
        if (i == 0) {
            PanelFeatureState panelFeatureStateI1 = i1(i, true);
            if (panelFeatureStateI1.Lil) {
                m2226LIll(panelFeatureStateI1, false);
            }
        }
    }

    public ILil.ILil.p016llL1ii.ILil LII(ILil.IL1Iii iL1Iii) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ILil.ILil.p016llL1ii.ILil iLilOnWindowStartingSupportActionMode;
        Context il;
        ILil.ILil.p013Ll1.ILil iLil;
        m2243lliiI1();
        ILil.ILil.p016llL1ii.ILil iLil2 = this.LlLI1;
        if (iLil2 != null) {
            iLil2.IL1Iii();
        }
        if (!(iL1Iii instanceof C0148il)) {
            iL1Iii = new C0148il(iL1Iii);
        }
        ILil.ILil.p013Ll1.ILil iLil3 = this.f1370L11I;
        if (iLil3 == null || this.f1391) {
            iLilOnWindowStartingSupportActionMode = null;
        } else {
            try {
                iLilOnWindowStartingSupportActionMode = iLil3.onWindowStartingSupportActionMode(iL1Iii);
            } catch (AbstractMethodError unused) {
            }
        }
        if (iLilOnWindowStartingSupportActionMode != null) {
            this.LlLI1 = iLilOnWindowStartingSupportActionMode;
        } else {
            if (this.f1380llL1ii == null) {
                if (this.f1389LLlI1) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1381lLi1LL.getTheme();
                    theme.resolveAttribute(ILil.ILil.IL1Iii.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f1381lLi1LL.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        il = new ILil.ILil.p016llL1ii.IL(this.f1381lLi1LL, 0);
                        il.getTheme().setTo(themeNewTheme);
                    } else {
                        il = this.f1381lLi1LL;
                    }
                    this.f1380llL1ii = new ActionBarContextView(il);
                    PopupWindow popupWindow = new PopupWindow(il, (AttributeSet) null, ILil.ILil.IL1Iii.actionModePopupWindowStyle);
                    this.f1379lIlii = popupWindow;
                    ILil.p020IiL.Lil.L11I.ILil(popupWindow, 2);
                    this.f1379lIlii.setContentView(this.f1380llL1ii);
                    this.f1379lIlii.setWidth(-1);
                    il.getTheme().resolveAttribute(ILil.ILil.IL1Iii.actionBarSize, typedValue, true);
                    this.f1380llL1ii.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, il.getResources().getDisplayMetrics()));
                    this.f1379lIlii.setHeight(-2);
                    this.iIi1 = new iILLL1();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.I11L.findViewById(ILil.ILil.iILLL1.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m2220ILLIi()));
                        this.f1380llL1ii = (ActionBarContextView) viewStubCompat.IL1Iii();
                    }
                }
            }
            if (this.f1380llL1ii != null) {
                m2243lliiI1();
                this.f1380llL1ii.ILL();
                ILil.ILil.p016llL1ii.lLi1LL lli1ll = new ILil.ILil.p016llL1ii.lLi1LL(this.f1380llL1ii.getContext(), this.f1380llL1ii, iL1Iii, this.f1379lIlii == null);
                if (iL1Iii.ILil(lli1ll, lli1ll.I1I())) {
                    lli1ll.mo868L11I();
                    this.f1380llL1ii.m2259IiL(lli1ll);
                    this.LlLI1 = lli1ll;
                    if (ILI1Ll()) {
                        this.f1380llL1ii.setAlpha(0.0f);
                        llliI llliiI1I = iIlLiL.I1I(this.f1380llL1ii);
                        llliiI1I.IL1Iii(1.0f);
                        this.iIlLiL = llliiI1I;
                        llliiI1I.m1359lLi1LL(new IiL());
                    } else {
                        this.f1380llL1ii.setAlpha(1.0f);
                        this.f1380llL1ii.setVisibility(0);
                        this.f1380llL1ii.sendAccessibilityEvent(32);
                        if (this.f1380llL1ii.getParent() instanceof View) {
                            iIlLiL.I1((View) this.f1380llL1ii.getParent());
                        }
                    }
                    if (this.f1379lIlii != null) {
                        this.f1373iILLL1.getDecorView().post(this.iIi1);
                    }
                } else {
                    this.LlLI1 = null;
                }
            }
        }
        ILil.ILil.p016llL1ii.ILil iLil4 = this.LlLI1;
        if (iLil4 != null && (iLil = this.f1370L11I) != null) {
            iLil.onSupportActionModeStarted(iLil4);
        }
        return this.LlLI1;
    }

    public final void LIlLi() {
        if (this.f1386lL) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: LI丨l, reason: contains not printable characters */
    public final Window.Callback m2225LIl() {
        return this.f1373iILLL1.getCallback();
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m2226LIll(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        ILil.ILil.p015lIlii.Lil lil;
        if (z && panelFeatureState.f3895IL1Iii == 0 && (lil = this.f1377lIiI) != null && lil.ILil()) {
            m2229L1l(panelFeatureState.f1405il);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1381lLi1LL.getSystemService("window");
        if (windowManager != null && panelFeatureState.Lil && (viewGroup = panelFeatureState.f1400iILLL1) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                m2240l1IIi1(panelFeatureState.f3895IL1Iii, panelFeatureState, null);
            }
        }
        panelFeatureState.f1401lIiI = false;
        panelFeatureState.f1395ILl = false;
        panelFeatureState.Lil = false;
        panelFeatureState.f1397IiL = null;
        panelFeatureState.f1403llL1ii = true;
        if (this.f1369L1l == panelFeatureState) {
            this.f1369L1l = null;
        }
    }

    public final ActionBar LL() {
        return this.f1385il;
    }

    public boolean LL1IL() {
        return m2224L111(true);
    }

    public final void LLL() {
        if (this.f1386lL) {
            return;
        }
        this.I11L = m2237ill();
        CharSequence charSequenceM2236ili11 = m2236ili11();
        if (!TextUtils.isEmpty(charSequenceM2236ili11)) {
            ILil.ILil.p015lIlii.Lil lil = this.f1377lIiI;
            if (lil != null) {
                lil.setWindowTitle(charSequenceM2236ili11);
            } else if (LL() != null) {
                LL().iIlLiL(charSequenceM2236ili11);
            } else {
                TextView textView = this.llliI;
                if (textView != null) {
                    textView.setText(charSequenceM2236ili11);
                }
            }
        }
        m2252LLlI1();
        LiL1(this.I11L);
        this.f1386lL = true;
        PanelFeatureState panelFeatureStateI1 = i1(0, false);
        if (this.f1391) {
            return;
        }
        if (panelFeatureStateI1 == null || panelFeatureStateI1.f1405il == null) {
            m2233iILilI(108);
        }
    }

    public void LiL1(ViewGroup viewGroup) {
    }

    public final void Liil1L1l(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.Lil || this.f1391) {
            return;
        }
        if (panelFeatureState.f3895IL1Iii == 0) {
            if ((this.f1381lLi1LL.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackM2225LIl = m2225LIl();
        if (callbackM2225LIl != null && !callbackM2225LIl.onMenuOpened(panelFeatureState.f3895IL1Iii, panelFeatureState.f1405il)) {
            m2226LIll(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1381lLi1LL.getSystemService("window");
        if (windowManager != null && m2232iI1LI(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f1400iILLL1;
            if (viewGroup != null && !panelFeatureState.f1403llL1ii) {
                View view = panelFeatureState.f1399L11I;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                panelFeatureState.f1395ILl = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f1396IL, panelFeatureState.f3897Ilil, MysqlErrorNumbers.ER_NO, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.f3894I1I;
                layoutParams2.windowAnimations = panelFeatureState.f1404lLi1LL;
                windowManager.addView(panelFeatureState.f1400iILLL1, layoutParams2);
                panelFeatureState.Lil = true;
            }
            if (viewGroup == null) {
                if (!m2221I(panelFeatureState) || panelFeatureState.f1400iILLL1 == null) {
                    return;
                }
            } else if (panelFeatureState.f1403llL1ii && viewGroup.getChildCount() > 0) {
                panelFeatureState.f1400iILLL1.removeAllViews();
            }
            if (!m2228LlLiLL(panelFeatureState) || !panelFeatureState.ILil()) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f1397IiL.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.f1400iILLL1.setBackgroundResource(panelFeatureState.f3896ILil);
            ViewParent parent = panelFeatureState.f1397IiL.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.f1397IiL);
            }
            panelFeatureState.f1400iILLL1.addView(panelFeatureState.f1397IiL, layoutParams3);
            if (!panelFeatureState.f1397IiL.hasFocus()) {
                panelFeatureState.f1397IiL.requestFocus();
            }
            i = -2;
            panelFeatureState.f1395ILl = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f1396IL, panelFeatureState.f3897Ilil, MysqlErrorNumbers.ER_NO, 8519680, -3);
            layoutParams22.gravity = panelFeatureState.f3894I1I;
            layoutParams22.windowAnimations = panelFeatureState.f1404lLi1LL;
            windowManager.addView(panelFeatureState.f1400iILLL1, layoutParams22);
            panelFeatureState.Lil = true;
        }
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void Lil(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        this.f1361IIi = true;
        m2224L111(false);
        m2230iI1iI();
        Object obj = this.f3883Ilil;
        if (obj instanceof Activity) {
            String strI1I = null;
            try {
                strI1I = ILil.p020IiL.Ilil.IL.I1I((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (strI1I != null) {
                ActionBar actionBarLL = LL();
                if (actionBarLL == null) {
                    this.iIilII1 = true;
                } else {
                    actionBarLL.mo857lIlii(true);
                }
            }
        }
        this.f1366LIll = true;
    }

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m2227LlIl(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f3883Ilil;
        if (((obj instanceof IL.IL1Iii) || (obj instanceof ILil.ILil.p013Ll1.IL)) && (decorView = this.f1373iILLL1.getDecorView()) != null && ILil.p020IiL.p021ILl.IL.m1228IL(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1362IiL.IL1Iii().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? l1Lll(keyCode, keyEvent) : m2241lIIiIlL(keyCode, keyEvent);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void LlLI1() {
        ILil.ILil.p013Ll1.I1I.m827lIiI(this);
        if (this.f1357I1L11L) {
            this.f1373iILLL1.getDecorView().removeCallbacks(this.f1383li11);
        }
        this.f1375ill = false;
        this.f1391 = true;
        ActionBar actionBar = this.f1385il;
        if (actionBar != null) {
            actionBar.m2194ILl();
        }
        m2250iILLl();
    }

    /* renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final boolean m2228LlLiLL(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f1399L11I;
        if (view != null) {
            panelFeatureState.f1397IiL = view;
            return true;
        }
        if (panelFeatureState.f1405il == null) {
            return false;
        }
        if (this.Lil == null) {
            this.Lil = new LlLI1();
        }
        View view2 = (View) panelFeatureState.IL1Iii(this.Lil);
        panelFeatureState.f1397IiL = view2;
        return view2 != null;
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m2229L1l(ILil.ILil.p016llL1ii.ILL.IiL iiL) {
        if (this.llI) {
            return;
        }
        this.llI = true;
        this.f1377lIiI.mo930L11I();
        Window.Callback callbackM2225LIl = m2225LIl();
        if (callbackM2225LIl != null && !this.f1391) {
            callbackM2225LIl.onPanelClosed(108, iiL);
        }
        this.llI = false;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: L丨1丨1丨I */
    public ActionBar mo832L11I() {
        iI();
        return this.f1385il;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: L丨lLLL */
    public void mo833LlLLL(int i) {
        this.f1367LlIl = i;
    }

    public PanelFeatureState i1(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.f1376l1IIi1;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f1376l1IIi1 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    public final void iI() {
        LLL();
        if (this.f1378lIII && this.f1385il == null) {
            Object obj = this.f3883Ilil;
            if (obj instanceof Activity) {
                this.f1385il = new C0109il((Activity) this.f3883Ilil, this.LL1IL);
            } else if (obj instanceof Dialog) {
                this.f1385il = new C0109il((Dialog) this.f3883Ilil);
            }
            ActionBar actionBar = this.f1385il;
            if (actionBar != null) {
                actionBar.mo857lIlii(this.iIilII1);
            }
        }
    }

    /* renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m2230iI1iI() {
        if (this.f1373iILLL1 == null) {
            Object obj = this.f3883Ilil;
            if (obj instanceof Activity) {
                m2251(((Activity) obj).getWindow());
            }
        }
        if (this.f1373iILLL1 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void iIi1(Bundle bundle) {
        if (this.f1363L11 != -100) {
            iI.put(this.f3883Ilil.getClass(), Integer.valueOf(this.f1363L11));
        }
    }

    public final lIiI iIilII1() {
        if (this.LLL == null) {
            this.LLL = new C0147ILl(ILil.ILil.p013Ll1.L11I.IL1Iii(this.f1381lLi1LL));
        }
        return this.LLL;
    }

    /* renamed from: iIl1il丨, reason: contains not printable characters */
    public void m2231iIl1il(int i) {
        ActionBar actionBarMo832L11I;
        if (i != 108 || (actionBarMo832L11I = mo832L11I()) == null) {
            return;
        }
        actionBarMo832L11I.mo851L11I(true);
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void iIlLiL() {
        this.f1375ill = true;
        LL1IL();
        ILil.ILil.p013Ll1.I1I.m826Ll1(this);
    }

    /* renamed from: iI丨1LI, reason: contains not printable characters */
    public final boolean m2232iI1LI(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        ILil.ILil.p015lIlii.Lil lil;
        ILil.ILil.p015lIlii.Lil lil2;
        ILil.ILil.p015lIlii.Lil lil3;
        ILil.ILil.p015lIlii.Lil lil4;
        if (this.f1391) {
            return false;
        }
        if (panelFeatureState.f1401lIiI) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f1369L1l;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m2226LIll(panelFeatureState2, false);
        }
        Window.Callback callbackM2225LIl = m2225LIl();
        if (callbackM2225LIl != null) {
            panelFeatureState.f1399L11I = callbackM2225LIl.onCreatePanelView(panelFeatureState.f3895IL1Iii);
        }
        int i = panelFeatureState.f3895IL1Iii;
        boolean z = i == 0 || i == 108;
        if (z && (lil4 = this.f1377lIiI) != null) {
            lil4.I1I();
        }
        if (panelFeatureState.f1399L11I == null) {
            if (z) {
                LL();
            }
            ILil.ILil.p016llL1ii.ILL.IiL iiL = panelFeatureState.f1405il;
            if (iiL == null || panelFeatureState.f1402lIlii) {
                if (iiL == null && (!m2234iiIIi11(panelFeatureState) || panelFeatureState.f1405il == null)) {
                    return false;
                }
                if (z && (lil2 = this.f1377lIiI) != null) {
                    if (this.f1360ILl == null) {
                        this.f1360ILl = new L11I();
                    }
                    lil2.IL1Iii(panelFeatureState.f1405il, this.f1360ILl);
                }
                panelFeatureState.f1405il.stopDispatchingItemsChanged();
                if (!callbackM2225LIl.onCreatePanelMenu(panelFeatureState.f3895IL1Iii, panelFeatureState.f1405il)) {
                    panelFeatureState.I1I(null);
                    if (z && (lil = this.f1377lIiI) != null) {
                        lil.IL1Iii(null, this.f1360ILl);
                    }
                    return false;
                }
                panelFeatureState.f1402lIlii = false;
            }
            panelFeatureState.f1405il.stopDispatchingItemsChanged();
            Bundle bundle = panelFeatureState.iIi1;
            if (bundle != null) {
                panelFeatureState.f1405il.restoreActionViewStates(bundle);
                panelFeatureState.iIi1 = null;
            }
            if (!callbackM2225LIl.onPreparePanel(0, panelFeatureState.f1399L11I, panelFeatureState.f1405il)) {
                if (z && (lil3 = this.f1377lIiI) != null) {
                    lil3.IL1Iii(null, this.f1360ILl);
                }
                panelFeatureState.f1405il.startDispatchingItemsChanged();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.LlLI1 = z2;
            panelFeatureState.f1405il.setQwertyMode(z2);
            panelFeatureState.f1405il.startDispatchingItemsChanged();
        }
        panelFeatureState.f1401lIiI = true;
        panelFeatureState.f1395ILl = false;
        this.f1369L1l = panelFeatureState;
        return true;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: iI丨LLL1 */
    public int mo834iILLL1() {
        return this.f1363L11;
    }

    /* renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final void m2233iILilI(int i) {
        this.f1359ILLIi = (1 << i) | this.f1359ILLIi;
        if (this.f1357I1L11L) {
            return;
        }
        iIlLiL.iI(this.f1373iILLL1.getDecorView(), this.f1383li11);
        this.f1357I1L11L = true;
    }

    /* renamed from: iiIIi丨11, reason: contains not printable characters */
    public final boolean m2234iiIIi11(PanelFeatureState panelFeatureState) {
        Context context = this.f1381lLi1LL;
        int i = panelFeatureState.f3895IL1Iii;
        if ((i == 0 || i == 108) && this.f1377lIiI != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(ILil.ILil.IL1Iii.actionBarTheme, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(ILil.ILil.IL1Iii.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(ILil.ILil.IL1Iii.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                ILil.ILil.p016llL1ii.IL il = new ILil.ILil.p016llL1ii.IL(context, 0);
                il.getTheme().setTo(themeNewTheme);
                context = il;
            }
        }
        ILil.ILil.p016llL1ii.ILL.IiL iiL = new ILil.ILil.p016llL1ii.ILL.IiL(context);
        iiL.setCallback(this);
        panelFeatureState.I1I(iiL);
        return true;
    }

    /* renamed from: iil1丨, reason: contains not printable characters */
    public int m2235iil1(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        boolean z2;
        ActionBarContextView actionBarContextView = this.f1380llL1ii;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1380llL1ii.getLayoutParams();
            if (this.f1380llL1ii.isShown()) {
                if (this.i1 == null) {
                    this.i1 = new Rect();
                    this.f1374ili11 = new Rect();
                }
                Rect rect = this.i1;
                Rect rect2 = this.f1374ili11;
                rect.set(0, i, 0, 0);
                C0111ill.IL1Iii(this.I11L, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i : 0)) {
                    marginLayoutParams.topMargin = i;
                    View view = this.f1387l;
                    if (view == null) {
                        View view2 = new View(this.f1381lLi1LL);
                        this.f1387l = view2;
                        view2.setBackgroundColor(this.f1381lLi1LL.getResources().getColor(ILil.ILil.I1I.abc_input_method_navigation_guard));
                        this.I11L.addView(this.f1387l, -1, new ViewGroup.LayoutParams(-1, i));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i) {
                            layoutParams.height = i;
                            this.f1387l.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = this.f1387l != null;
                if (!this.f1364L111 && z) {
                    i = 0;
                }
                boolean z3 = z;
                z = z2;
                z = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z = false;
            }
            if (z) {
                this.f1380llL1ii.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.f1387l;
        if (view3 != null) {
            view3.setVisibility(z ? 0 : 8);
        }
        return i;
    }

    /* renamed from: ili丨11, reason: contains not printable characters */
    public final CharSequence m2236ili11() {
        Object obj = this.f3883Ilil;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f1368Ll1;
    }

    public boolean ill1LI1l(int i, KeyEvent keyEvent) {
        ActionBar actionBarMo832L11I = mo832L11I();
        if (actionBarMo832L11I != null && actionBarMo832L11I.Lil(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f1369L1l;
        if (panelFeatureState != null && m2238i1I1I1l(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f1369L1l;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f1395ILl = true;
            }
            return true;
        }
        if (this.f1369L1l == null) {
            PanelFeatureState panelFeatureStateI1 = i1(0, true);
            m2232iI1LI(panelFeatureStateI1, keyEvent);
            boolean zM2238i1I1I1l = m2238i1I1I1l(panelFeatureStateI1, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateI1.f1401lIiI = false;
            if (zM2238i1I1I1l) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final ViewGroup m2237ill() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1381lLi1LL.obtainStyledAttributes(ILil.ILil.ILL.AppCompatTheme);
        int i = ILil.ILil.ILL.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.AppCompatTheme_windowNoTitle, false)) {
            I11L(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i, false)) {
            I11L(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.AppCompatTheme_windowActionBarOverlay, false)) {
            I11L(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.AppCompatTheme_windowActionModeOverlay, false)) {
            I11L(10);
        }
        this.f1389LLlI1 = typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        m2230iI1iI();
        this.f1373iILLL1.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1381lLi1LL);
        if (this.f1388) {
            viewGroup = this.f1364L111 ? (ViewGroup) layoutInflaterFrom.inflate(ILil.ILil.IiL.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(ILil.ILil.IiL.abc_screen_simple, (ViewGroup) null);
            if (Build.VERSION.SDK_INT >= 21) {
                iIlLiL.m1305iI1LI(viewGroup, new I1I());
            } else {
                ((iIi1) viewGroup).setOnFitSystemWindowsListener(new IL());
            }
        } else if (this.f1389LLlI1) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(ILil.ILil.IiL.abc_dialog_title_material, (ViewGroup) null);
            this.LL1IL = false;
            this.f1378lIII = false;
        } else if (this.f1378lIII) {
            TypedValue typedValue = new TypedValue();
            this.f1381lLi1LL.getTheme().resolveAttribute(ILil.ILil.IL1Iii.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ILil.ILil.p016llL1ii.IL(this.f1381lLi1LL, typedValue.resourceId) : this.f1381lLi1LL).inflate(ILil.ILil.IiL.abc_screen_toolbar, (ViewGroup) null);
            ILil.ILil.p015lIlii.Lil lil = (ILil.ILil.p015lIlii.Lil) viewGroup.findViewById(ILil.ILil.iILLL1.decor_content_parent);
            this.f1377lIiI = lil;
            lil.setWindowCallback(m2225LIl());
            if (this.LL1IL) {
                this.f1377lIiI.mo929IiL(109);
            }
            if (this.f13901) {
                this.f1377lIiI.mo929IiL(2);
            }
            if (this.f1371LlLLL) {
                this.f1377lIiI.mo929IiL(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f1378lIII + ", windowActionBarOverlay: " + this.LL1IL + ", android:windowIsFloating: " + this.f1389LLlI1 + ", windowActionModeOverlay: " + this.f1364L111 + ", windowNoTitle: " + this.f1388 + " }");
        }
        if (this.f1377lIiI == null) {
            this.llliI = (TextView) viewGroup.findViewById(ILil.ILil.iILLL1.title);
        }
        C0111ill.I1I(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(ILil.ILil.iILLL1.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f1373iILLL1.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1373iILLL1.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new lLi1LL());
        return viewGroup;
    }

    /* renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final boolean m2238i1I1I1l(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        ILil.ILil.p016llL1ii.ILL.IiL iiL;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f1401lIiI || m2232iI1LI(panelFeatureState, keyEvent)) && (iiL = panelFeatureState.f1405il) != null) {
            zPerformShortcut = iiL.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.f1377lIiI == null) {
            m2226LIll(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    /* renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final int m2239iILiiLl(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i != 9) {
            return i;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m2240l1IIi1(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f1376l1IIi1;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f1405il;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.Lil) && !this.f1391) {
            this.f1362IiL.IL1Iii().onPanelClosed(i, menu);
        }
    }

    public boolean l1Lll(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.f1384iILLl = (keyEvent.getFlags() & 128) != 0;
        } else if (i == 82) {
            I1IILIIL(0, keyEvent);
            return true;
        }
        return false;
    }

    public final AppCompatActivity lI1I1() {
        for (Context baseContext = this.f1381lLi1LL; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m2241lIIiIlL(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.f1384iILLl;
            this.f1384iILLl = false;
            PanelFeatureState panelFeatureStateI1 = i1(0, false);
            if (panelFeatureStateI1 != null && panelFeatureStateI1.Lil) {
                if (!z) {
                    m2226LIll(panelFeatureStateI1, true);
                }
                return true;
            }
            if (lL()) {
                return true;
            }
        } else if (i == 82) {
            m2249i11LL(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: lI丨II */
    public final void mo835lIII(CharSequence charSequence) {
        this.f1368Ll1 = charSequence;
        ILil.ILil.p015lIlii.Lil lil = this.f1377lIiI;
        if (lil != null) {
            lil.setWindowTitle(charSequence);
            return;
        }
        if (LL() != null) {
            LL().iIlLiL(charSequence);
            return;
        }
        TextView textView = this.llliI;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: lI丨lii */
    public void mo836lIlii() {
        ActionBar actionBarMo832L11I = mo832L11I();
        if (actionBarMo832L11I != null) {
            actionBarMo832L11I.iIi1(true);
        }
    }

    public boolean lL() {
        ILil.ILil.p016llL1ii.ILil iLil = this.LlLI1;
        if (iLil != null) {
            iLil.IL1Iii();
            return true;
        }
        ActionBar actionBarMo832L11I = mo832L11I();
        return actionBarMo832L11I != null && actionBarMo832L11I.mo847IiL();
    }

    public final boolean li(int i, boolean z) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, IllegalArgumentException {
        int i2 = this.f1381lLi1LL.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        boolean z2 = true;
        int i3 = i != 1 ? i != 2 ? i2 : 32 : 16;
        boolean zI1 = I1();
        boolean z3 = false;
        if ((f1355iILilI || i3 != i2) && !zI1 && Build.VERSION.SDK_INT >= 17 && !this.f1361IIi && (this.f3883Ilil instanceof ContextThemeWrapper)) {
            Configuration configuration = new Configuration();
            configuration.uiMode = (configuration.uiMode & (-49)) | i3;
            try {
                ((ContextThemeWrapper) this.f3883Ilil).applyOverrideConfiguration(configuration);
                z3 = true;
            } catch (IllegalStateException e) {
                Log.e("AppCompatDelegate", "updateForNightMode. Calling applyOverrideConfiguration() failed with an exception. Will fall back to using Resources.updateConfiguration()", e);
            }
        }
        int i4 = this.f1381lLi1LL.getResources().getConfiguration().uiMode & 48;
        if (!z3 && i4 != i3 && z && !zI1 && this.f1361IIi && (Build.VERSION.SDK_INT >= 17 || this.f1366LIll)) {
            Object obj = this.f3883Ilil;
            if (obj instanceof Activity) {
                ILil.p020IiL.Ilil.IL1Iii.m1366il((Activity) obj);
                z3 = true;
            }
        }
        if (z3 || i4 == i3) {
            z2 = z3;
        } else {
            m2247IillIi(i3, zI1);
        }
        if (z2) {
            Object obj2 = this.f3883Ilil;
            if (obj2 instanceof AppCompatActivity) {
                ((AppCompatActivity) obj2).I11L(i);
            }
        }
        return z2;
    }

    public final int llI() {
        int i = this.f1363L11;
        return i != -100 ? i : ILil.ILil.p013Ll1.I1I.m828lLi1LL();
    }

    @Override // ILil.ILil.p013Ll1.I1I
    public void llliI(int i) {
        LLL();
        ViewGroup viewGroup = (ViewGroup) this.I11L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1381lLi1LL).inflate(i, viewGroup);
        this.f1362IiL.IL1Iii().onContentChanged();
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: ll丨L1ii */
    public void mo837llL1ii(Bundle bundle) {
        LLL();
    }

    /* renamed from: l丨, reason: contains not printable characters */
    public final boolean m2242l(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1373iILLL1.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || iIlLiL.m1293L11((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public void m2243lliiI1() {
        llliI lllii = this.iIlLiL;
        if (lllii != null) {
            lllii.ILil();
        }
    }

    /* renamed from: l丨丨i11, reason: contains not printable characters */
    public final lIiI m2244li11() {
        if (this.f1372iI1iI == null) {
            this.f1372iI1iI = new Ll1(this.f1381lLi1LL);
        }
        return this.f1372iI1iI;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m2253(view, str, context, attributeSet);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
    public boolean onMenuItemSelected(ILil.ILil.p016llL1ii.ILL.IiL iiL, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM2218I1L11L;
        Window.Callback callbackM2225LIl = m2225LIl();
        if (callbackM2225LIl == null || this.f1391 || (panelFeatureStateM2218I1L11L = m2218I1L11L(iiL.getRootMenu())) == null) {
            return false;
        }
        return callbackM2225LIl.onMenuItemSelected(panelFeatureStateM2218I1L11L.f3895IL1Iii, menuItem);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
    public void onMenuModeChange(ILil.ILil.p016llL1ii.ILL.IiL iiL) {
        m22451(iiL, true);
    }

    /* renamed from: 丨1, reason: contains not printable characters */
    public final void m22451(ILil.ILil.p016llL1ii.ILL.IiL iiL, boolean z) {
        ILil.ILil.p015lIlii.Lil lil = this.f1377lIiI;
        if (lil == null || !lil.mo928IL() || (ViewConfiguration.get(this.f1381lLi1LL).hasPermanentMenuKey() && !this.f1377lIiI.Ilil())) {
            PanelFeatureState panelFeatureStateI1 = i1(0, true);
            panelFeatureStateI1.f1403llL1ii = true;
            m2226LIll(panelFeatureStateI1, false);
            Liil1L1l(panelFeatureStateI1, null);
            return;
        }
        Window.Callback callbackM2225LIl = m2225LIl();
        if (this.f1377lIiI.ILil() && z) {
            this.f1377lIiI.mo932lLi1LL();
            if (this.f1391) {
                return;
            }
            callbackM2225LIl.onPanelClosed(108, i1(0, true).f1405il);
            return;
        }
        if (callbackM2225LIl == null || this.f1391) {
            return;
        }
        if (this.f1357I1L11L && (this.f1359ILLIi & 1) != 0) {
            this.f1373iILLL1.getDecorView().removeCallbacks(this.f1383li11);
            this.f1383li11.run();
        }
        PanelFeatureState panelFeatureStateI12 = i1(0, true);
        ILil.ILil.p016llL1ii.ILL.IiL iiL2 = panelFeatureStateI12.f1405il;
        if (iiL2 == null || panelFeatureStateI12.f1402lIlii || !callbackM2225LIl.onPreparePanel(0, panelFeatureStateI12.f1399L11I, iiL2)) {
            return;
        }
        callbackM2225LIl.onMenuOpened(108, panelFeatureStateI12.f1405il);
        this.f1377lIiI.mo931iILLL1();
    }

    /* renamed from: 丨1丨iIl, reason: contains not printable characters */
    public ILil.ILil.p016llL1ii.ILil m22461iIl(ILil.IL1Iii iL1Iii) {
        ILil.ILil.p013Ll1.ILil iLil;
        if (iL1Iii == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        ILil.ILil.p016llL1ii.ILil iLil2 = this.LlLI1;
        if (iLil2 != null) {
            iLil2.IL1Iii();
        }
        C0148il c0148il = new C0148il(iL1Iii);
        ActionBar actionBarMo832L11I = mo832L11I();
        if (actionBarMo832L11I != null) {
            ILil.ILil.p016llL1ii.ILil iLilI11li1 = actionBarMo832L11I.I11li1(c0148il);
            this.LlLI1 = iLilI11li1;
            if (iLilI11li1 != null && (iLil = this.f1370L11I) != null) {
                iLil.onSupportActionModeStarted(iLilI11li1);
            }
        }
        if (this.LlLI1 == null) {
            this.LlLI1 = LII(c0148il);
        }
        return this.LlLI1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: 丨IillIi, reason: contains not printable characters */
    public final void m2247IillIi(int i, boolean z) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Resources resources = this.f1381lLi1LL.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        configuration.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            ILil.ILil.p013Ll1.iILLL1.IL1Iii(resources);
        }
        int i3 = this.f1367LlIl;
        if (i3 != 0) {
            this.f1381lLi1LL.setTheme(i3);
            if (i2 >= 23) {
                this.f1381lLi1LL.getTheme().applyStyle(this.f1367LlIl, true);
            }
        }
        if (z) {
            Object obj = this.f3883Ilil;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof ILil.p034lIiI.IiL) {
                    if (((ILil.p034lIiI.IiL) activity).getLifecycle().ILil().isAtLeast(IL.ILil.STARTED)) {
                        activity.onConfigurationChanged(configuration);
                    }
                } else if (this.f1375ill) {
                    activity.onConfigurationChanged(configuration);
                }
            }
        }
    }

    /* renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean m2248i11i() {
        return this.I11li1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2249i11LL(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            ILil.ILil.ll丨L1ii.ILil r0 = r4.LlLI1
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r4.i1(r5, r0)
            if (r5 != 0) goto L43
            ILil.ILil.lI丨lii.Lil r5 = r4.f1377lIiI
            if (r5 == 0) goto L43
            boolean r5 = r5.mo928IL()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f1381lLi1LL
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            ILil.ILil.lI丨lii.Lil r5 = r4.f1377lIiI
            boolean r5 = r5.ILil()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f1391
            if (r5 != 0) goto L62
            boolean r5 = r4.m2232iI1LI(r2, r6)
            if (r5 == 0) goto L62
            ILil.ILil.lI丨lii.Lil r5 = r4.f1377lIiI
            boolean r0 = r5.mo931iILLL1()
            goto L68
        L3c:
            ILil.ILil.lI丨lii.Lil r5 = r4.f1377lIiI
            boolean r0 = r5.mo932lLi1LL()
            goto L68
        L43:
            boolean r5 = r2.Lil
            if (r5 != 0) goto L64
            boolean r3 = r2.f1395ILl
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f1401lIiI
            if (r5 == 0) goto L62
            boolean r5 = r2.f1402lIlii
            if (r5 == 0) goto L5b
            r2.f1401lIiI = r1
            boolean r5 = r4.m2232iI1LI(r2, r6)
            goto L5c
        L5b:
            r5 = 1
        L5c:
            if (r5 == 0) goto L62
            r4.Liil1L1l(r2, r6)
            goto L68
        L62:
            r0 = 0
            goto L68
        L64:
            r4.m2226LIll(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L81
            android.content.Context r5 = r4.f1381lLi1LL
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7a
            r5.playSoundEffect(r1)
            goto L81
        L7a:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m2249i11LL(int, android.view.KeyEvent):boolean");
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m2250iILLl() {
        lIiI liii = this.LLL;
        if (liii != null) {
            liii.IL1Iii();
        }
        lIiI liii2 = this.f1372iI1iI;
        if (liii2 != null) {
            liii2.IL1Iii();
        }
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: 丨il */
    public void mo838il() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1381lLi1LL);
        if (layoutInflaterFrom.getFactory() == null) {
            ILil.p020IiL.p021ILl.lLi1LL.ILil(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: 丨l丨 */
    public void mo839l(View view) {
        LLL();
        ViewGroup viewGroup = (ViewGroup) this.I11L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1362IiL.IL1Iii().onContentChanged();
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public final void m2251(Window window) {
        if (this.f1373iILLL1 != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof ILL) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        ILL ill = new ILL(callback);
        this.f1362IiL = ill;
        window.setCallback(ill);
        llI lliIIlLiL = llI.iIlLiL(this.f1381lLi1LL, null, f1353I);
        Drawable drawableM1013IiL = lliIIlLiL.m1013IiL(0);
        if (drawableM1013IiL != null) {
            window.setBackgroundDrawable(drawableM1013IiL);
        }
        lliIIlLiL.m1022lL();
        this.f1373iILLL1 = window;
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m2252LLlI1() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.I11L.findViewById(R.id.content);
        View decorView = this.f1373iILLL1.getDecorView();
        contentFrameLayout.ILil(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1381lLi1LL.obtainStyledAttributes(ILil.ILil.ILL.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(ILil.ILil.ILL.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(ILil.ILil.ILL.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i = ILil.ILil.ILL.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.getValue(i, contentFrameLayout.getFixedWidthMajor());
        }
        int i2 = ILil.ILil.ILL.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMinor());
        }
        int i3 = ILil.ILil.ILL.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            typedArrayObtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedHeightMajor());
        }
        int i4 = ILil.ILil.ILL.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // ILil.ILil.p013Ll1.I1I
    /* renamed from: 丨丨丨1丨 */
    public void mo8401(View view, ViewGroup.LayoutParams layoutParams) {
        LLL();
        ViewGroup viewGroup = (ViewGroup) this.I11L.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1362IiL.IL1Iii().onContentChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View m2253(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        boolean zM2242l = false;
        if (this.f1365LIl == null) {
            String string = this.f1381lLi1LL.obtainStyledAttributes(ILil.ILil.ILL.AppCompatTheme).getString(ILil.ILil.ILL.AppCompatTheme_viewInflaterClass);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                this.f1365LIl = new AppCompatViewInflater();
            } else {
                try {
                    this.f1365LIl = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f1365LIl = new AppCompatViewInflater();
                }
            }
        }
        boolean z2 = f1354LlLiLL;
        if (z2) {
            if (!(attributeSet instanceof XmlPullParser)) {
                zM2242l = m2242l((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                zM2242l = true;
            }
            z = zM2242l;
        } else {
            z = false;
        }
        return this.f1365LIl.createView(view, str, context, attributeSet, z, z2, true, LIll.ILil());
    }

    public AppCompatDelegateImpl(Dialog dialog, ILil.ILil.p013Ll1.ILil iLil) {
        this(dialog.getContext(), dialog.getWindow(), iLil, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, ILil.ILil.p013Ll1.ILil iLil, Object obj) {
        Map<Class<?>, Integer> map;
        Integer num;
        AppCompatActivity appCompatActivityLI1I1;
        this.iIlLiL = null;
        this.I11li1 = true;
        this.f1363L11 = -100;
        this.f1383li11 = new ILil();
        this.f1381lLi1LL = context;
        this.f1370L11I = iLil;
        this.f3883Ilil = obj;
        if ((obj instanceof Dialog) && (appCompatActivityLI1I1 = lI1I1()) != null) {
            this.f1363L11 = appCompatActivityLI1I1.iIlLiL().mo834iILLL1();
        }
        if (this.f1363L11 == -100 && (num = (map = iI).get(obj.getClass())) != null) {
            this.f1363L11 = num.intValue();
            map.remove(obj.getClass());
        }
        if (window != null) {
            m2251(window);
        }
        ILil.ILil.p015lIlii.iILLL1.m968IiL();
    }

    public class ILL extends WindowCallbackC0117il {
        public ILL(Window.Callback callback) {
            super(callback);
        }

        public final ActionMode ILil(ActionMode.Callback callback) {
            iILLL1.IL1Iii iL1Iii = new iILLL1.IL1Iii(AppCompatDelegateImpl.this.f1381lLi1LL, callback);
            ILil.ILil.p016llL1ii.ILil iLilM22461iIl = AppCompatDelegateImpl.this.m22461iIl(iL1Iii);
            if (iLilM22461iIl != null) {
                return iL1Iii.Ilil(iLilM22461iIl);
            }
            return null;
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m2227LlIl(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.ill1LI1l(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof ILil.ILil.p016llL1ii.ILL.IiL)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m2231iIl1il(i);
            return true;
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            AppCompatDelegateImpl.this.LI11(i);
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            ILil.ILil.p016llL1ii.ILL.IiL iiL = menu instanceof ILil.ILil.p016llL1ii.ILL.IiL ? (ILil.ILil.p016llL1ii.ILL.IiL) menu : null;
            if (i == 0 && iiL == null) {
                return false;
            }
            if (iiL != null) {
                iiL.setOverrideVisibleItems(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (iiL != null) {
                iiL.setOverrideVisibleItems(false);
            }
            return zOnPreparePanel;
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            ILil.ILil.p016llL1ii.ILL.IiL iiL;
            PanelFeatureState panelFeatureStateI1 = AppCompatDelegateImpl.this.i1(0, true);
            if (panelFeatureStateI1 == null || (iiL = panelFeatureStateI1.f1405il) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, iiL, i);
            }
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.m2248i11i() ? ILil(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // ILil.ILil.p016llL1ii.WindowCallbackC0117il, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (AppCompatDelegateImpl.this.m2248i11i() && i == 0) {
                return ILil(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }
}
