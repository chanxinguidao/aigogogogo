package ILil.ILil.p016llL1ii;

import ILil.ILil.p016llL1ii.ILL.ILL;
import ILil.ILil.p016llL1ii.ILL.LlLI1;
import ILil.ILil.p016llL1ii.ILil;
import ILil.Ilil.lIlii;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* compiled from: SupportActionModeWrapper.java */
/* renamed from: ILil.ILil.ll丨L1ii.iI丨LLL1, reason: invalid class name */
/* loaded from: classes.dex */
public class iILLL1 extends ActionMode {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f3051IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final ILil f3052ILil;

    /* compiled from: SupportActionModeWrapper.java */
    /* renamed from: ILil.ILil.ll丨L1ii.iI丨LLL1$IL1Iii */
    public static class IL1Iii implements ILil.IL1Iii {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final ActionMode.Callback f3054IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final Context f3055ILil;

        /* renamed from: I1I, reason: collision with root package name */
        public final ArrayList<iILLL1> f3053I1I = new ArrayList<>();

        /* renamed from: I丨L, reason: contains not printable characters */
        public final lIlii<Menu, Menu> f632IL = new lIlii<>();

        public IL1Iii(Context context, ActionMode.Callback callback) {
            this.f3055ILil = context;
            this.f3054IL1Iii = callback;
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public boolean I1I(ILil iLil, Menu menu) {
            return this.f3054IL1Iii.onPrepareActionMode(Ilil(iLil), m1119lLi1LL(menu));
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public void IL1Iii(ILil iLil) {
            this.f3054IL1Iii.onDestroyActionMode(Ilil(iLil));
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        public boolean ILil(ILil iLil, Menu menu) {
            return this.f3054IL1Iii.onCreateActionMode(Ilil(iLil), m1119lLi1LL(menu));
        }

        public ActionMode Ilil(ILil iLil) {
            int size = this.f3053I1I.size();
            for (int i = 0; i < size; i++) {
                iILLL1 iilll1 = this.f3053I1I.get(i);
                if (iilll1 != null && iilll1.f3052ILil == iLil) {
                    return iilll1;
                }
            }
            iILLL1 iilll12 = new iILLL1(this.f3055ILil, iLil);
            this.f3053I1I.add(iilll12);
            return iilll12;
        }

        @Override // ILil.ILil.ll丨L1ii.ILil.IL1Iii
        /* renamed from: I丨L */
        public boolean mo1107IL(ILil iLil, MenuItem menuItem) {
            return this.f3054IL1Iii.onActionItemClicked(Ilil(iLil), new ILL(this.f3055ILil, (ILil.p020IiL.p022IiL.IL1Iii.ILil) menuItem));
        }

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Menu m1119lLi1LL(Menu menu) {
            Menu menu2 = this.f632IL.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            LlLI1 llLI1 = new LlLI1(this.f3055ILil, (ILil.p020IiL.p022IiL.IL1Iii.IL1Iii) menu);
            this.f632IL.put(menu, llLI1);
            return llLI1;
        }
    }

    public iILLL1(Context context, ILil iLil) {
        this.f3051IL1Iii = context;
        this.f3052ILil = iLil;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f3052ILil.IL1Iii();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f3052ILil.ILil();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new LlLI1(this.f3051IL1Iii, (ILil.p020IiL.p022IiL.IL1Iii.IL1Iii) this.f3052ILil.I1I());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f3052ILil.mo866IL();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f3052ILil.Ilil();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f3052ILil.m1106lLi1LL();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f3052ILil.mo869iILLL1();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f3052ILil.m1105IiL();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f3052ILil.mo868L11I();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f3052ILil.mo873il();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f3052ILil.ILL(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f3052ILil.mo870lIiI(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f3052ILil.m1104ILl(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f3052ILil.LlLI1(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f3052ILil.mo872llL1ii(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f3052ILil.mo867Ll1(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f3052ILil.Lil(i);
    }
}
