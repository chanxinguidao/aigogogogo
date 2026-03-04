package androidx.core.app;

import ILil.Ilil.lIlii;
import ILil.p020IiL.p021ILl.IL;
import ILil.p034lIiI.IL;
import ILil.p034lIiI.IiL;
import ILil.p034lIiI.L11I;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.ReportFragment;

/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements IiL, IL.IL1Iii {

    /* renamed from: ILil, reason: collision with root package name */
    public L11I f4052ILil;

    public ComponentActivity() {
        new lIlii();
        this.f4052ILil = new L11I(this);
    }

    @Override // ILil.p020IiL.p021ILl.IL.IL1Iii
    /* renamed from: I丨L */
    public boolean mo841IL(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !IL.m1228IL(decorView, keyEvent)) {
            return IL.Ilil(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !IL.m1228IL(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    public ILil.p034lIiI.IL getLifecycle() {
        return this.f4052ILil;
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.Ilil(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f4052ILil.ILL(IL.ILil.CREATED);
        super.onSaveInstanceState(bundle);
    }
}
