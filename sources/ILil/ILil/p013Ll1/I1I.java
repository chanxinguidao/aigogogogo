package ILil.ILil.p013Ll1;

import ILil.Ilil.lIiI;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: AppCompatDelegate.java */
/* loaded from: classes.dex */
public abstract class I1I {

    /* renamed from: ILil, reason: collision with root package name */
    public static int f2822ILil = -100;

    /* renamed from: I1I, reason: collision with root package name */
    public static final lIiI<WeakReference<I1I>> f2821I1I = new lIiI<>();

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final Object f390IL = new Object();

    public static I1I I1I(Activity activity, ILil iLil) {
        return new AppCompatDelegateImpl(activity, iLil);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public static I1I m825IL(Dialog dialog, ILil iLil) {
        return new AppCompatDelegateImpl(dialog, iLil);
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public static void m826Ll1(I1I i1i) {
        synchronized (f390IL) {
            m829lL(i1i);
            f2821I1I.add(new WeakReference<>(i1i));
        }
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public static void m827lIiI(I1I i1i) {
        synchronized (f390IL) {
            m829lL(i1i);
        }
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m828lLi1LL() {
        return f2822ILil;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public static void m829lL(I1I i1i) {
        synchronized (f390IL) {
            Iterator<WeakReference<I1I>> it = f2821I1I.iterator();
            while (it.hasNext()) {
                I1I i1i2 = it.next().get();
                if (i1i2 == i1i || i1i2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract boolean I11L(int i);

    public abstract void I11li1();

    public abstract void IL1Iii(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void ILL();

    public void ILil(Context context) {
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract void mo830ILl(Configuration configuration);

    public abstract <T extends View> T Ilil(int i);

    /* renamed from: I丨iL, reason: contains not printable characters */
    public abstract MenuInflater mo831IiL();

    public abstract void Lil(Bundle bundle);

    public abstract void LlLI1();

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract ActionBar mo832L11I();

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public void mo833LlLLL(int i) {
    }

    public abstract void iIi1(Bundle bundle);

    public abstract void iIlLiL();

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public int mo834iILLL1() {
        return -100;
    }

    /* renamed from: lI丨II, reason: contains not printable characters */
    public abstract void mo835lIII(CharSequence charSequence);

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public abstract void mo836lIlii();

    public abstract void llliI(int i);

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract void mo837llL1ii(Bundle bundle);

    /* renamed from: 丨il, reason: contains not printable characters */
    public abstract void mo838il();

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public abstract void mo839l(View view);

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public abstract void mo8401(View view, ViewGroup.LayoutParams layoutParams);
}
