package ILil.p020IiL.p021ILl;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: KeyEventDispatcher.java */
/* renamed from: ILil.I丨iL.IL丨丨l.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: I1I, reason: collision with root package name */
    public static boolean f3146I1I = false;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f3147IL1Iii = false;

    /* renamed from: ILil, reason: collision with root package name */
    public static Method f3148ILil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public static Field f696IL;

    /* compiled from: KeyEventDispatcher.java */
    /* renamed from: ILil.I丨iL.IL丨丨l.I丨L$IL1Iii */
    public interface IL1Iii {
        /* renamed from: I丨L */
        boolean mo841IL(KeyEvent keyEvent);
    }

    public static boolean I1I(Dialog dialog, KeyEvent keyEvent) throws NoSuchFieldException {
        DialogInterface.OnKeyListener onKeyListenerM1229lLi1LL = m1229lLi1LL(dialog);
        if (onKeyListenerM1229lLi1LL != null && onKeyListenerM1229lLi1LL.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (iIlLiL.m1292IiL(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    public static boolean IL1Iii(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f3147IL1Iii) {
            try {
                f3148ILil = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f3147IL1Iii = true;
        }
        Method method = f3148ILil;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    public static boolean ILil(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && IL1Iii(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (iIlLiL.m1292IiL(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    public static boolean Ilil(IL1Iii iL1Iii, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (iL1Iii == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? iL1Iii.mo841IL(keyEvent) : callback instanceof Activity ? ILil((Activity) callback, keyEvent) : callback instanceof Dialog ? I1I((Dialog) callback, keyEvent) : (view != null && iIlLiL.m1292IiL(view, keyEvent)) || iL1Iii.mo841IL(keyEvent);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1228IL(View view, KeyEvent keyEvent) {
        return iIlLiL.m1301L11I(view, keyEvent);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static DialogInterface.OnKeyListener m1229lLi1LL(Dialog dialog) throws NoSuchFieldException {
        if (!f3146I1I) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f696IL = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3146I1I = true;
        }
        Field field = f696IL;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
