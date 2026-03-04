package ILil.ILL.IL1Iii;

import ILil.p020IiL.p026lIiI.L11I;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: FragmentHostCallback.java */
/* renamed from: ILil.ILL.IL1Iii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class iILLL1<E> extends I1I {

    /* renamed from: I1I, reason: collision with root package name */
    public final Context f2789I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final Activity f2790ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public final int f2791Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final Handler f346IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public final L11I f347lLi1LL;

    public iILLL1(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Override // ILil.ILL.IL1Iii.I1I
    public View I1I(int i) {
        return null;
    }

    public LayoutInflater ILL() {
        return LayoutInflater.from(this.f2789I1I);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo773ILl(Fragment fragment, String[] strArr, int i) {
    }

    public Activity Ilil() {
        return this.f2790ILil;
    }

    @Override // ILil.ILL.IL1Iii.I1I
    /* renamed from: I丨L */
    public boolean mo626IL() {
        return true;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void mo774IiL(Fragment fragment) {
    }

    public boolean Lil(Fragment fragment) {
        return true;
    }

    public boolean LlLI1(String str) {
        return false;
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int mo775Ll1() {
        return this.f2791Ilil;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo776L11I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void iIi1() {
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public Handler m777iILLL1() {
        return this.f346IL;
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo778lIiI() {
        return true;
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void mo779lIlii(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        ILil.p020IiL.Ilil.IL1Iii.m1361ILl(this.f2790ILil, intentSender, i, intent, i2, i3, i4, bundle);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void mo780llL1ii(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        this.f2789I1I.startActivity(intent);
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public Context m781lLi1LL() {
        return this.f2789I1I;
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public abstract E mo782il();

    public iILLL1(Activity activity, Context context, Handler handler, int i) {
        this.f347lLi1LL = new L11I();
        this.f2790ILil = activity;
        L11I.Ilil(context, "context == null");
        this.f2789I1I = context;
        L11I.Ilil(handler, "handler == null");
        this.f346IL = handler;
        this.f2791Ilil = i;
    }
}
