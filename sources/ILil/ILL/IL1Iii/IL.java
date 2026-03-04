package ILil.ILL.IL1Iii;

import ILil.p020IiL.p026lIiI.L11I;
import ILil.p034lIiI.iIi1;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;

/* compiled from: FragmentController.java */
/* renamed from: ILil.ILL.IL1Iii.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1<?> f2740IL1Iii;

    public IL(iILLL1<?> iilll1) {
        this.f2740IL1Iii = iilll1;
    }

    public static IL ILil(iILLL1<?> iilll1) {
        L11I.Ilil(iilll1, "callbacks == null");
        return new IL(iilll1);
    }

    public View I11L(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2740IL1Iii.f347lLi1LL.onCreateView(view, str, context, attributeSet);
    }

    public IiL I11li1() {
        return this.f2740IL1Iii.f347lLi1LL;
    }

    public void I1I() {
        this.f2740IL1Iii.f347lLi1LL.m766l();
    }

    public void IL1Iii(Fragment fragment) {
        iILLL1<?> iilll1 = this.f2740IL1Iii;
        iilll1.f347lLi1LL.LlLI1(iilll1, iilll1, fragment);
    }

    public boolean ILL(MenuItem menuItem) {
        return this.f2740IL1Iii.f347lLi1LL.m710ILLIi(menuItem);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m658ILl(boolean z) {
        this.f2740IL1Iii.f347lLi1LL.m734ili11(z);
    }

    public boolean Ilil(MenuItem menuItem) {
        return this.f2740IL1Iii.f347lLi1LL.m726LlLLL(menuItem);
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public void m659IL(Configuration configuration) {
        this.f2740IL1Iii.f347lLi1LL.m7701(configuration);
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public void m660IiL() {
        this.f2740IL1Iii.f347lLi1LL.m715L111();
    }

    public boolean Lil(Menu menu) {
        return this.f2740IL1Iii.f347lLi1LL.m717LIl(menu);
    }

    public void LlLI1() {
        this.f2740IL1Iii.f347lLi1LL.m722LlLiLL();
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m661Ll1(Menu menu) {
        this.f2740IL1Iii.f347lLi1LL.m747li11(menu);
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m662L11I() {
        this.f2740IL1Iii.f347lLi1LL.m767();
    }

    public boolean iIi1() {
        return this.f2740IL1Iii.f347lLi1LL.I1IILIIL();
    }

    public Fragment iIlLiL(String str) {
        return this.f2740IL1Iii.f347lLi1LL.LiL1(str);
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m663iILLL1(Menu menu, MenuInflater menuInflater) {
        return this.f2740IL1Iii.f347lLi1LL.LL1IL(menu, menuInflater);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m664lIiI() {
        this.f2740IL1Iii.f347lLi1LL.i1();
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m665lIlii() {
        this.f2740IL1Iii.f347lLi1LL.m731iILilI();
    }

    public void llliI(Parcelable parcelable) {
        iILLL1<?> iilll1 = this.f2740IL1Iii;
        if (!(iilll1 instanceof iIi1)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        iilll1.f347lLi1LL.IL1(parcelable);
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m666llL1ii() {
        this.f2740IL1Iii.f347lLi1LL.m712I();
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m667lLi1LL() {
        this.f2740IL1Iii.f347lLi1LL.m742lIII();
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public void m668il(boolean z) {
        this.f2740IL1Iii.f347lLi1LL.llI(z);
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public void m669lL() {
        this.f2740IL1Iii.f347lLi1LL.L1ii1();
    }

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public Parcelable m670l() {
        return this.f2740IL1Iii.f347lLi1LL.LIiiILi();
    }
}
