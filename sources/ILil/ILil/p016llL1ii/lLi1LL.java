package ILil.ILil.p016llL1ii;

import ILil.ILil.p016llL1ii.ILL.IiL;
import ILil.ILil.p016llL1ii.ILil;
import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: StandaloneActionMode.java */
/* renamed from: ILil.ILil.ll丨L1ii.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public class lLi1LL extends ILil implements IiL.IL1Iii {

    /* renamed from: Ilil, reason: collision with root package name */
    public ActionBarContextView f3056Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Context f633IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean f634IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IiL f635L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public WeakReference<View> f636iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil.IL1Iii f637lLi1LL;

    public lLi1LL(Context context, ActionBarContextView actionBarContextView, ILil.IL1Iii iL1Iii, boolean z) {
        this.f633IL = context;
        this.f3056Ilil = actionBarContextView;
        this.f637lLi1LL = iL1Iii;
        IiL defaultShowAsAction = new IiL(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.f635L11I = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public Menu I1I() {
        return this.f635L11I;
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public void IL1Iii() {
        if (this.f634IiL) {
            return;
        }
        this.f634IiL = true;
        this.f3056Ilil.sendAccessibilityEvent(32);
        this.f637lLi1LL.IL1Iii(this);
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public void ILL(View view) {
        this.f3056Ilil.setCustomView(view);
        this.f636iILLL1 = view != null ? new WeakReference<>(view) : null;
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public View ILil() {
        WeakReference<View> weakReference = this.f636iILLL1;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public CharSequence Ilil() {
        return this.f3056Ilil.getSubtitle();
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: I丨L */
    public MenuInflater mo866IL() {
        return new IiL(this.f3056Ilil.getContext());
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public void Lil(int i) {
        LlLI1(this.f633IL.getString(i));
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    public void LlLI1(CharSequence charSequence) {
        this.f3056Ilil.setTitle(charSequence);
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: Ll丨1 */
    public void mo867Ll1(int i) {
        mo870lIiI(this.f633IL.getString(i));
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: L丨1丨1丨I */
    public void mo868L11I() {
        this.f637lLi1LL.I1I(this, this.f635L11I);
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: iI丨LLL1 */
    public CharSequence mo869iILLL1() {
        return this.f3056Ilil.getTitle();
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: lIi丨I */
    public void mo870lIiI(CharSequence charSequence) {
        this.f3056Ilil.setSubtitle(charSequence);
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: ll丨L1ii */
    public void mo872llL1ii(boolean z) {
        super.mo872llL1ii(z);
        this.f3056Ilil.setTitleOptional(z);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
    public boolean onMenuItemSelected(IiL iiL, MenuItem menuItem) {
        return this.f637lLi1LL.mo1107IL(this, menuItem);
    }

    @Override // ILil.ILil.p016llL1ii.ILL.IiL.IL1Iii
    public void onMenuModeChange(IiL iiL) {
        mo868L11I();
        this.f3056Ilil.m2260Ll1();
    }

    @Override // ILil.ILil.p016llL1ii.ILil
    /* renamed from: 丨il */
    public boolean mo873il() {
        return this.f3056Ilil.m2263il();
    }
}
