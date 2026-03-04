package ILil.ILil.p016llL1ii;

import ILil.ILil.p015lIlii.llI;
import ILil.ILil.p015lIlii.llL1ii;
import ILil.ILil.p016llL1ii.ILL.C0116il;
import ILil.ILil.p016llL1ii.ILL.ILL;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: SupportMenuInflater.java */
/* renamed from: ILil.ILil.ll丨L1ii.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL extends MenuInflater {

    /* renamed from: Ilil, reason: collision with root package name */
    public static final Class<?>[] f3033Ilil;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Class<?>[] f609lLi1LL;

    /* renamed from: I1I, reason: collision with root package name */
    public Context f3034I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Object[] f3035IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Object[] f3036ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Object f610IL;

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: ILil.ILil.ll丨L1ii.I丨iL$IL1Iii */
    public static class IL1Iii implements MenuItem.OnMenuItemClickListener {

        /* renamed from: I1I, reason: collision with root package name */
        public static final Class<?>[] f3037I1I = {MenuItem.class};

        /* renamed from: IL1Iii, reason: collision with root package name */
        public Object f3038IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public Method f3039ILil;

        public IL1Iii(Object obj, String str) {
            this.f3038IL1Iii = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3039ILil = cls.getMethod(str, f3037I1I);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.f3039ILil.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3039ILil.invoke(this.f3038IL1Iii, menuItem)).booleanValue();
                }
                this.f3039ILil.invoke(this.f3038IL1Iii, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: ILil.ILil.ll丨L1ii.I丨iL$ILil */
    public class ILil {
        public int I11L;
        public boolean I11li1;

        /* renamed from: I1I, reason: collision with root package name */
        public int f3040I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public Menu f3041IL1Iii;
        public CharSequence ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public int f3042ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public char f611ILl;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3043Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        public int f612IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public boolean f613IiL;
        public CharSequence LL1IL;
        public int Lil;
        public char LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public CharSequence f615Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f616L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public ILil.p020IiL.p021ILl.ILil f617LlLLL;
        public boolean iIi1;
        public boolean iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f618iILLL1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public int f619lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public CharSequence f620lIII;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public int f621lIlii;
        public String llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f622llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f623lLi1LL;

        /* renamed from: 丨il, reason: contains not printable characters */
        public int f624il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public int f625lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public String f626l;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public String f6291;

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public ColorStateList f614L111 = null;

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public PorterDuff.Mode f628LLlI1 = null;

        public ILil(Menu menu) {
            this.f3041IL1Iii = menu;
            m1110IiL();
        }

        public final char I1I(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        public void IL1Iii() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f613IiL = true;
            m1111L11I(this.f3041IL1Iii.add(this.f3042ILil, this.f616L11I, this.f624il, this.ILL));
        }

        public SubMenu ILil() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f613IiL = true;
            SubMenu subMenuAddSubMenu = this.f3041IL1Iii.addSubMenu(this.f3042ILil, this.f616L11I, this.f624il, this.ILL);
            m1111L11I(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final <T> T Ilil(String str, Class<?>[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = Class.forName(str, false, IiL.this.f3034I1I.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        /* renamed from: I丨L, reason: contains not printable characters */
        public boolean m1109IL() {
            return this.f613IiL;
        }

        /* renamed from: I丨iL, reason: contains not printable characters */
        public void m1110IiL() {
            this.f3042ILil = 0;
            this.f3040I1I = 0;
            this.f612IL = 0;
            this.f3043Ilil = 0;
            this.f623lLi1LL = true;
            this.f618iILLL1 = true;
        }

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void m1111L11I(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z = false;
            menuItem.setChecked(this.iIi1).setVisible(this.iIlLiL).setEnabled(this.I11li1).setCheckable(this.f621lIlii >= 1).setTitleCondensed(this.f615Ll1).setIcon(this.f619lIiI);
            int i = this.f625lL;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f6291 != null) {
                if (IiL.this.f3034I1I.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new IL1Iii(IiL.this.ILil(), this.f6291));
            }
            boolean z2 = menuItem instanceof C0116il;
            if (z2) {
            }
            if (this.f621lIlii >= 2) {
                if (z2) {
                    ((C0116il) menuItem).iIlLiL(true);
                } else if (menuItem instanceof ILL) {
                    ((ILL) menuItem).m1053IiL(true);
                }
            }
            String str = this.llliI;
            if (str != null) {
                menuItem.setActionView((View) Ilil(str, IiL.f3033Ilil, IiL.this.f3035IL1Iii));
                z = true;
            }
            int i2 = this.I11L;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            ILil.p020IiL.p021ILl.ILil iLil = this.f617LlLLL;
            if (iLil != null) {
                ILil.p020IiL.p021ILl.IiL.IL1Iii(menuItem, iLil);
            }
            ILil.p020IiL.p021ILl.IiL.I1I(menuItem, this.f620lIII);
            ILil.p020IiL.p021ILl.IiL.m1231iILLL1(menuItem, this.LL1IL);
            ILil.p020IiL.p021ILl.IiL.ILil(menuItem, this.f611ILl, this.Lil);
            ILil.p020IiL.p021ILl.IiL.m1232lLi1LL(menuItem, this.LlLI1, this.f622llL1ii);
            PorterDuff.Mode mode = this.f628LLlI1;
            if (mode != null) {
                ILil.p020IiL.p021ILl.IiL.Ilil(menuItem, mode);
            }
            ColorStateList colorStateList = this.f614L111;
            if (colorStateList != null) {
                ILil.p020IiL.p021ILl.IiL.m1230IL(menuItem, colorStateList);
            }
        }

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m1112iILLL1(AttributeSet attributeSet) {
            llI lliIIlLiL = llI.iIlLiL(IiL.this.f3034I1I, attributeSet, ILil.ILil.ILL.MenuItem);
            this.f616L11I = lliIIlLiL.m1011ILl(ILil.ILil.ILL.MenuItem_android_id, 0);
            this.f624il = (lliIIlLiL.ILL(ILil.ILil.ILL.MenuItem_android_menuCategory, this.f3040I1I) & (-65536)) | (lliIIlLiL.ILL(ILil.ILil.ILL.MenuItem_android_orderInCategory, this.f612IL) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.ILL = lliIIlLiL.LlLI1(ILil.ILil.ILL.MenuItem_android_title);
            this.f615Ll1 = lliIIlLiL.LlLI1(ILil.ILil.ILL.MenuItem_android_titleCondensed);
            this.f619lIiI = lliIIlLiL.m1011ILl(ILil.ILil.ILL.MenuItem_android_icon, 0);
            this.f611ILl = I1I(lliIIlLiL.Lil(ILil.ILil.ILL.MenuItem_android_alphabeticShortcut));
            this.Lil = lliIIlLiL.ILL(ILil.ILil.ILL.MenuItem_alphabeticModifiers, 4096);
            this.LlLI1 = I1I(lliIIlLiL.Lil(ILil.ILil.ILL.MenuItem_android_numericShortcut));
            this.f622llL1ii = lliIIlLiL.ILL(ILil.ILil.ILL.MenuItem_numericModifiers, 4096);
            int i = ILil.ILil.ILL.MenuItem_android_checkable;
            if (lliIIlLiL.m1018lIlii(i)) {
                this.f621lIlii = lliIIlLiL.IL1Iii(i, false) ? 1 : 0;
            } else {
                this.f621lIlii = this.f3043Ilil;
            }
            this.iIi1 = lliIIlLiL.IL1Iii(ILil.ILil.ILL.MenuItem_android_checked, false);
            this.iIlLiL = lliIIlLiL.IL1Iii(ILil.ILil.ILL.MenuItem_android_visible, this.f623lLi1LL);
            this.I11li1 = lliIIlLiL.IL1Iii(ILil.ILil.ILL.MenuItem_android_enabled, this.f618iILLL1);
            this.f625lL = lliIIlLiL.ILL(ILil.ILil.ILL.MenuItem_showAsAction, -1);
            this.f6291 = lliIIlLiL.Lil(ILil.ILil.ILL.MenuItem_android_onClick);
            this.I11L = lliIIlLiL.m1011ILl(ILil.ILil.ILL.MenuItem_actionLayout, 0);
            this.llliI = lliIIlLiL.Lil(ILil.ILil.ILL.MenuItem_actionViewClass);
            String strLil = lliIIlLiL.Lil(ILil.ILil.ILL.MenuItem_actionProviderClass);
            this.f626l = strLil;
            boolean z = strLil != null;
            if (z && this.I11L == 0 && this.llliI == null) {
                this.f617LlLLL = (ILil.p020IiL.p021ILl.ILil) Ilil(strLil, IiL.f609lLi1LL, IiL.this.f3036ILil);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f617LlLLL = null;
            }
            this.f620lIII = lliIIlLiL.LlLI1(ILil.ILil.ILL.MenuItem_contentDescription);
            this.LL1IL = lliIIlLiL.LlLI1(ILil.ILil.ILL.MenuItem_tooltipText);
            int i2 = ILil.ILil.ILL.MenuItem_iconTintMode;
            if (lliIIlLiL.m1018lIlii(i2)) {
                this.f628LLlI1 = llL1ii.Ilil(lliIIlLiL.ILL(i2, -1), this.f628LLlI1);
            } else {
                this.f628LLlI1 = null;
            }
            int i3 = ILil.ILil.ILL.MenuItem_iconTint;
            if (lliIIlLiL.m1018lIlii(i3)) {
                this.f614L111 = lliIIlLiL.I1I(i3);
            } else {
                this.f614L111 = null;
            }
            lliIIlLiL.m1022lL();
            this.f613IiL = false;
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1113lLi1LL(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = IiL.this.f3034I1I.obtainStyledAttributes(attributeSet, ILil.ILil.ILL.MenuGroup);
            this.f3042ILil = typedArrayObtainStyledAttributes.getResourceId(ILil.ILil.ILL.MenuGroup_android_id, 0);
            this.f3040I1I = typedArrayObtainStyledAttributes.getInt(ILil.ILil.ILL.MenuGroup_android_menuCategory, 0);
            this.f612IL = typedArrayObtainStyledAttributes.getInt(ILil.ILil.ILL.MenuGroup_android_orderInCategory, 0);
            this.f3043Ilil = typedArrayObtainStyledAttributes.getInt(ILil.ILil.ILL.MenuGroup_android_checkableBehavior, 0);
            this.f623lLi1LL = typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.MenuGroup_android_visible, true);
            this.f618iILLL1 = typedArrayObtainStyledAttributes.getBoolean(ILil.ILil.ILL.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f3033Ilil = clsArr;
        f609lLi1LL = clsArr;
    }

    public IiL(Context context) {
        super(context);
        this.f3034I1I = context;
        Object[] objArr = {context};
        this.f3035IL1Iii = objArr;
        this.f3036ILil = objArr;
    }

    public final void I1I(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ILil iLil = new ILil(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        iLil.m1110IiL();
                    } else if (name2.equals("item")) {
                        if (!iLil.m1109IL()) {
                            ILil.p020IiL.p021ILl.ILil iLil2 = iLil.f617LlLLL;
                            if (iLil2 == null || !iLil2.IL1Iii()) {
                                iLil.IL1Iii();
                            } else {
                                iLil.ILil();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    iLil.m1113lLi1LL(attributeSet);
                } else if (name3.equals("item")) {
                    iLil.m1112iILLL1(attributeSet);
                } else if (name3.equals("menu")) {
                    I1I(xmlPullParser, attributeSet, iLil.ILil());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    public final Object IL1Iii(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? IL1Iii(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public Object ILil() {
        if (this.f610IL == null) {
            this.f610IL = IL1Iii(this.f3034I1I);
        }
        return this.f610IL;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof ILil.p020IiL.p022IiL.IL1Iii.IL1Iii)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f3034I1I.getResources().getLayout(i);
                    I1I(layout, Xml.asAttributeSet(layout), menu);
                } catch (IOException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (layout != null) {
                layout.close();
            }
        }
    }
}
