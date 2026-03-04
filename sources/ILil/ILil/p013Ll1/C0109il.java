package ILil.ILil.p013Ll1;

import ILil.ILil.ILL;
import ILil.ILil.iILLL1;
import ILil.ILil.p015lIlii.C1;
import ILil.ILil.p015lIlii.LlLI1;
import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILil;
import ILil.ILil.p016llL1ii.L11I;
import ILil.p020IiL.p021ILl.LlLLL;
import ILil.p020IiL.p021ILl.iIlLiL;
import ILil.p020IiL.p021ILl.l;
import ILil.p020IiL.p021ILl.llliI;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: WindowDecorActionBar.java */
/* renamed from: ILil.ILil.Ll丨1.丨il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C0109il extends ActionBar implements ActionBarOverlayLayout.IL {
    public boolean I11L;
    public boolean I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public ActionBarOverlayLayout f2839I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public Context f2840IL1Iii;
    public ILil.ILil.p016llL1ii.ILil ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f2841ILil;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public ArrayList<ActionBar.IL1Iii> f400ILl;

    /* renamed from: Ilil, reason: collision with root package name */
    public LlLI1 f2842Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public ActionBarContainer f401IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public C1 f402IiL;
    public boolean Lil;
    public int LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public ILil.IL1Iii f403Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f404L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final LlLLL f405LlLLL;
    public boolean iIi1;
    public boolean iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public View f406iILLL1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f407lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f408lIlii;
    public boolean llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f409llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ActionBarContextView f410lLi1LL;

    /* renamed from: 丨il, reason: contains not printable characters */
    public IL f411il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public L11I f412lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final l f413l;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final l f4141;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public static final Interpolator f399lIII = new AccelerateInterpolator();
    public static final Interpolator LL1IL = new DecelerateInterpolator();

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: ILil.ILil.Ll丨1.丨il$I1I */
    public class I1I implements LlLLL {
        public I1I() {
        }

        @Override // ILil.p020IiL.p021ILl.LlLLL
        public void IL1Iii(View view) {
            ((View) C0109il.this.f401IL.getParent()).invalidate();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: ILil.ILil.Ll丨1.丨il$IL1Iii */
    public class IL1Iii extends ILil.p020IiL.p021ILl.C1 {
        public IL1Iii() {
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            View view2;
            C0109il c0109il = C0109il.this;
            if (c0109il.f409llL1ii && (view2 = c0109il.f406iILLL1) != null) {
                view2.setTranslationY(0.0f);
                C0109il.this.f401IL.setTranslationY(0.0f);
            }
            C0109il.this.f401IL.setVisibility(8);
            C0109il.this.f401IL.setTransitioning(false);
            C0109il c0109il2 = C0109il.this;
            c0109il2.f412lL = null;
            c0109il2.llliI();
            ActionBarOverlayLayout actionBarOverlayLayout = C0109il.this.f2839I1I;
            if (actionBarOverlayLayout != null) {
                iIlLiL.I1(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: ILil.ILil.Ll丨1.丨il$ILil */
    public class ILil extends ILil.p020IiL.p021ILl.C1 {
        public ILil() {
        }

        @Override // ILil.p020IiL.p021ILl.l
        public void ILil(View view) {
            C0109il c0109il = C0109il.this;
            c0109il.f412lL = null;
            c0109il.f401IL.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: ILil.ILil.Ll丨1.丨il$I丨L, reason: invalid class name */
    public class IL extends ILil.ILil.p016llL1ii.ILil implements IiL.IL1Iii {

        /* renamed from: Ilil, reason: collision with root package name */
        public final IiL f2846Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public final Context f415IL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public WeakReference<View> f417iILLL1;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil.IL1Iii f418lLi1LL;

        public IL(Context context, ILil.IL1Iii iL1Iii) {
            this.f415IL = context;
            this.f418lLi1LL = iL1Iii;
            IiL defaultShowAsAction = new IiL(context).setDefaultShowAsAction(1);
            this.f2846Ilil = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public Menu I1I() {
            return this.f2846Ilil;
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public void IL1Iii() {
            C0109il c0109il = C0109il.this;
            if (c0109il.f411il != this) {
                return;
            }
            if (C0109il.I11L(c0109il.f408lIlii, c0109il.iIi1, false)) {
                this.f418lLi1LL.IL1Iii(this);
            } else {
                C0109il c0109il2 = C0109il.this;
                c0109il2.ILL = this;
                c0109il2.f403Ll1 = this.f418lLi1LL;
            }
            this.f418lLi1LL = null;
            C0109il.this.m861lL(false);
            C0109il.this.f410lLi1LL.m2262iILLL1();
            C0109il.this.f2842Ilil.Lil().sendAccessibilityEvent(32);
            C0109il c0109il3 = C0109il.this;
            c0109il3.f2839I1I.setHideOnContentScrollEnabled(c0109il3.llliI);
            C0109il.this.f411il = null;
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public void ILL(View view) {
            C0109il.this.f410lLi1LL.setCustomView(view);
            this.f417iILLL1 = new WeakReference<>(view);
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public View ILil() {
            WeakReference<View> weakReference = this.f417iILLL1;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public CharSequence Ilil() {
            return C0109il.this.f410lLi1LL.getSubtitle();
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: I丨L, reason: contains not printable characters */
        public MenuInflater mo866IL() {
            return new ILil.ILil.p016llL1ii.IiL(this.f415IL);
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public void Lil(int i) {
            LlLI1(C0109il.this.f2840IL1Iii.getResources().getString(i));
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        public void LlLI1(CharSequence charSequence) {
            C0109il.this.f410lLi1LL.setTitle(charSequence);
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: Ll丨1, reason: contains not printable characters */
        public void mo867Ll1(int i) {
            mo870lIiI(C0109il.this.f2840IL1Iii.getResources().getString(i));
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void mo868L11I() {
            if (C0109il.this.f411il != this) {
                return;
            }
            this.f2846Ilil.stopDispatchingItemsChanged();
            try {
                this.f418lLi1LL.I1I(this, this.f2846Ilil);
            } finally {
                this.f2846Ilil.startDispatchingItemsChanged();
            }
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public CharSequence mo869iILLL1() {
            return C0109il.this.f410lLi1LL.getTitle();
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: lIi丨I, reason: contains not printable characters */
        public void mo870lIiI(CharSequence charSequence) {
            C0109il.this.f410lLi1LL.setSubtitle(charSequence);
        }

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public boolean m871lIlii() {
            this.f2846Ilil.stopDispatchingItemsChanged();
            try {
                return this.f418lLi1LL.ILil(this, this.f2846Ilil);
            } finally {
                this.f2846Ilil.startDispatchingItemsChanged();
            }
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public void mo872llL1ii(boolean z) {
            super.mo872llL1ii(z);
            C0109il.this.f410lLi1LL.setTitleOptional(z);
        }

        @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
        public boolean onMenuItemSelected(IiL iiL, MenuItem menuItem) {
            ILil.IL1Iii iL1Iii = this.f418lLi1LL;
            if (iL1Iii != null) {
                return iL1Iii.mo1107IL(this, menuItem);
            }
            return false;
        }

        @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
        public void onMenuModeChange(IiL iiL) {
            if (this.f418lLi1LL == null) {
                return;
            }
            mo868L11I();
            C0109il.this.f410lLi1LL.m2260Ll1();
        }

        @Override // ILil.ILil.p016llL1ii.ILil
        /* renamed from: 丨il, reason: contains not printable characters */
        public boolean mo873il() {
            return C0109il.this.f410lLi1LL.m2263il();
        }
    }

    public C0109il(Activity activity, boolean z) {
        new ArrayList();
        this.f400ILl = new ArrayList<>();
        this.LlLI1 = 0;
        this.f409llL1ii = true;
        this.I11li1 = true;
        this.f413l = new IL1Iii();
        this.f4141 = new ILil();
        this.f405LlLLL = new I1I();
        View decorView = activity.getWindow().getDecorView();
        m848L111(decorView);
        if (z) {
            return;
        }
        this.f406iILLL1 = decorView.findViewById(R.id.content);
    }

    public static boolean I11L(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public ILil.ILil.p016llL1ii.ILil I11li1(ILil.IL1Iii iL1Iii) {
        IL il = this.f411il;
        if (il != null) {
            il.IL1Iii();
        }
        this.f2839I1I.setHideOnContentScrollEnabled(false);
        this.f410lLi1LL.ILL();
        IL il2 = new IL(this.f410lLi1LL.getContext(), iL1Iii);
        if (!il2.m871lIlii()) {
            return null;
        }
        this.f411il = il2;
        il2.mo868L11I();
        this.f410lLi1LL.m2259IiL(il2);
        m861lL(true);
        this.f410lLi1LL.sendAccessibilityEvent(32);
        return il2;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    public void I1I(boolean z) {
        this.f409llL1ii = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    public void IL1Iii() {
        if (this.iIi1) {
            this.iIi1 = false;
            m853ill(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context ILL() {
        if (this.f2841ILil == null) {
            TypedValue typedValue = new TypedValue();
            this.f2840IL1Iii.getTheme().resolveAttribute(ILil.ILil.IL1Iii.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f2841ILil = new ContextThemeWrapper(this.f2840IL1Iii, i);
            } else {
                this.f2841ILil = this.f2840IL1Iii;
            }
        }
        return this.f2841ILil;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    public void ILil() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    public void Ilil() {
        L11I l11i = this.f412lL;
        if (l11i != null) {
            l11i.IL1Iii();
            this.f412lL = null;
        }
    }

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m845IIi() {
        return iIlLiL.m1297LlIl(this.f401IL);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    /* renamed from: I丨L, reason: contains not printable characters */
    public void mo846IL() {
        if (this.iIi1) {
            return;
        }
        this.iIi1 = true;
        m853ill(true);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo847IiL() {
        LlLI1 llLI1 = this.f2842Ilil;
        if (llLI1 == null || !llLI1.mo943il()) {
            return false;
        }
        this.f2842Ilil.collapseActionView();
        return true;
    }

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m848L111(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(iILLL1.decor_content_parent);
        this.f2839I1I = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f2842Ilil = m852LlLLL(view.findViewById(iILLL1.action_bar));
        this.f410lLi1LL = (ActionBarContextView) view.findViewById(iILLL1.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(iILLL1.action_bar_container);
        this.f401IL = actionBarContainer;
        LlLI1 llLI1 = this.f2842Ilil;
        if (llLI1 == null || this.f410lLi1LL == null || actionBarContainer == null) {
            throw new IllegalStateException(C0109il.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2840IL1Iii = llLI1.mo941llL1ii();
        boolean z = (this.f2842Ilil.mo940lIlii() & 4) != 0;
        if (z) {
            this.f404L11I = true;
        }
        ILil.ILil.p016llL1ii.IL1Iii iL1IiiILil = ILil.ILil.p016llL1ii.IL1Iii.ILil(this.f2840IL1Iii);
        m859iILLl(iL1IiiILil.IL1Iii() || z);
        m854l1IIi1(iL1IiiILil.m1046iILLL1());
        TypedArray typedArrayObtainStyledAttributes = this.f2840IL1Iii.obtainStyledAttributes(null, ILL.ActionBar, ILil.ILil.IL1Iii.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(ILL.ActionBar_hideOnContentScroll, false)) {
            m850L1l(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(ILL.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            llI(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m849LIll() {
        if (this.iIlLiL) {
            return;
        }
        this.iIlLiL = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2839I1I;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m853ill(false);
    }

    public final void LL1IL() {
        if (this.iIlLiL) {
            this.iIlLiL = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f2839I1I;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m853ill(false);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean Lil(int i, KeyEvent keyEvent) {
        Menu menuI1I;
        IL il = this.f411il;
        if (il == null || (menuI1I = il.I1I()) == null) {
            return false;
        }
        menuI1I.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuI1I.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: L丨1l, reason: contains not printable characters */
    public void m850L1l(boolean z) {
        if (z && !this.f2839I1I.m2268llL1ii()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.llliI = z;
        this.f2839I1I.setHideOnContentScrollEnabled(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo851L11I(boolean z) {
        if (z == this.f407lIiI) {
            return;
        }
        this.f407lIiI = z;
        int size = this.f400ILl.size();
        for (int i = 0; i < size; i++) {
            this.f400ILl.get(i).IL1Iii(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public final LlLI1 m852LlLLL(View view) {
        if (view instanceof LlLI1) {
            return (LlLI1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.appcompat.app.ActionBar
    public void iIi1(boolean z) {
        L11I l11i;
        this.I11L = z;
        if (z || (l11i = this.f412lL) == null) {
            return;
        }
        l11i.IL1Iii();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void iIlLiL(CharSequence charSequence) {
        this.f2842Ilil.setWindowTitle(charSequence);
    }

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public final void m853ill(boolean z) {
        if (I11L(this.f408lIlii, this.iIi1, this.iIlLiL)) {
            if (this.I11li1) {
                return;
            }
            this.I11li1 = true;
            m8651(z);
            return;
        }
        if (this.I11li1) {
            this.I11li1 = false;
            m862l(z);
        }
    }

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m854l1IIi1(boolean z) {
        this.Lil = z;
        if (z) {
            this.f401IL.setTabContainer(null);
            this.f2842Ilil.mo937L11I(this.f402IiL);
        } else {
            this.f2842Ilil.mo937L11I(null);
            this.f401IL.setTabContainer(this.f402IiL);
        }
        boolean z2 = m856lIII() == 2;
        C1 c1 = this.f402IiL;
        if (c1 != null) {
            if (z2) {
                c1.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f2839I1I;
                if (actionBarOverlayLayout != null) {
                    iIlLiL.I1(actionBarOverlayLayout);
                }
            } else {
                c1.setVisibility(8);
            }
        }
        this.f2842Ilil.I11li1(!this.Lil && z2);
        this.f2839I1I.setHasNonEmbeddedTabs(!this.Lil && z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void mo855lIiI(Configuration configuration) {
        m854l1IIi1(ILil.ILil.p016llL1ii.IL1Iii.ILil(this.f2840IL1Iii).m1046iILLL1());
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public int m856lIII() {
        return this.f2842Ilil.mo939lIiI();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void mo857lIlii(boolean z) {
        if (this.f404L11I) {
            return;
        }
        m864LLlI1(z);
    }

    public void llI(float f) {
        iIlLiL.LI11(this.f401IL, f);
    }

    public void llliI() {
        ILil.IL1Iii iL1Iii = this.f403Ll1;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(this.ILL);
            this.ILL = null;
            this.f403Ll1 = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.IL
    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo858lLi1LL(int i) {
        this.LlLI1 = i;
    }

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m859iILLl(boolean z) {
        this.f2842Ilil.LlLI1(z);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: 丨il, reason: contains not printable characters */
    public int mo860il() {
        return this.f2842Ilil.mo940lIlii();
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m861lL(boolean z) {
        llliI llliiMo933ILl;
        llliI llliiM896lLi1LL;
        if (z) {
            m849LIll();
        } else {
            LL1IL();
        }
        if (!m845IIi()) {
            if (z) {
                this.f2842Ilil.setVisibility(4);
                this.f410lLi1LL.setVisibility(0);
                return;
            } else {
                this.f2842Ilil.setVisibility(0);
                this.f410lLi1LL.setVisibility(8);
                return;
            }
        }
        if (z) {
            llliiM896lLi1LL = this.f2842Ilil.mo933ILl(4, 100L);
            llliiMo933ILl = this.f410lLi1LL.m896lLi1LL(0, 200L);
        } else {
            llliiMo933ILl = this.f2842Ilil.mo933ILl(0, 200L);
            llliiM896lLi1LL = this.f410lLi1LL.m896lLi1LL(8, 100L);
        }
        L11I l11i = new L11I();
        l11i.m1114IL(llliiM896lLi1LL, llliiMo933ILl);
        l11i.m1115IiL();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public void m862l(boolean z) {
        View view;
        L11I l11i = this.f412lL;
        if (l11i != null) {
            l11i.IL1Iii();
        }
        if (this.LlLI1 != 0 || (!this.I11L && !z)) {
            this.f413l.ILil(null);
            return;
        }
        this.f401IL.setAlpha(1.0f);
        this.f401IL.setTransitioning(true);
        L11I l11i2 = new L11I();
        float f = -this.f401IL.getHeight();
        if (z) {
            this.f401IL.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        llliI llliiI1I = iIlLiL.I1I(this.f401IL);
        llliiI1I.ILL(f);
        llliiI1I.m1357L11I(this.f405LlLLL);
        l11i2.I1I(llliiI1I);
        if (this.f409llL1ii && (view = this.f406iILLL1) != null) {
            llliI llliiI1I2 = iIlLiL.I1I(view);
            llliiI1I2.ILL(f);
            l11i2.I1I(llliiI1I2);
        }
        l11i2.m1117lLi1LL(f399lIII);
        l11i2.Ilil(250L);
        l11i2.m1116iILLL1(this.f413l);
        this.f412lL = l11i2;
        l11i2.m1115IiL();
    }

    /* renamed from: 丨丨, reason: contains not printable characters */
    public void m863(int i, int i2) {
        int iMo940lIlii = this.f2842Ilil.mo940lIlii();
        if ((i2 & 4) != 0) {
            this.f404L11I = true;
        }
        this.f2842Ilil.ILL((i & i2) | ((~i2) & iMo940lIlii));
    }

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m864LLlI1(boolean z) {
        m863(z ? 4 : 0, 4);
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m8651(boolean z) {
        View view;
        View view2;
        L11I l11i = this.f412lL;
        if (l11i != null) {
            l11i.IL1Iii();
        }
        this.f401IL.setVisibility(0);
        if (this.LlLI1 == 0 && (this.I11L || z)) {
            this.f401IL.setTranslationY(0.0f);
            float f = -this.f401IL.getHeight();
            if (z) {
                this.f401IL.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.f401IL.setTranslationY(f);
            L11I l11i2 = new L11I();
            llliI llliiI1I = iIlLiL.I1I(this.f401IL);
            llliiI1I.ILL(0.0f);
            llliiI1I.m1357L11I(this.f405LlLLL);
            l11i2.I1I(llliiI1I);
            if (this.f409llL1ii && (view2 = this.f406iILLL1) != null) {
                view2.setTranslationY(f);
                llliI llliiI1I2 = iIlLiL.I1I(this.f406iILLL1);
                llliiI1I2.ILL(0.0f);
                l11i2.I1I(llliiI1I2);
            }
            l11i2.m1117lLi1LL(LL1IL);
            l11i2.Ilil(250L);
            l11i2.m1116iILLL1(this.f4141);
            this.f412lL = l11i2;
            l11i2.m1115IiL();
        } else {
            this.f401IL.setAlpha(1.0f);
            this.f401IL.setTranslationY(0.0f);
            if (this.f409llL1ii && (view = this.f406iILLL1) != null) {
                view.setTranslationY(0.0f);
            }
            this.f4141.ILil(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f2839I1I;
        if (actionBarOverlayLayout != null) {
            iIlLiL.I1(actionBarOverlayLayout);
        }
    }

    public C0109il(Dialog dialog) {
        new ArrayList();
        this.f400ILl = new ArrayList<>();
        this.LlLI1 = 0;
        this.f409llL1ii = true;
        this.I11li1 = true;
        this.f413l = new IL1Iii();
        this.f4141 = new ILil();
        this.f405LlLLL = new I1I();
        m848L111(dialog.getWindow().getDecorView());
    }
}
