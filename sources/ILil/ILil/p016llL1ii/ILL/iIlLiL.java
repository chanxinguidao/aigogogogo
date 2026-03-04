package ILil.ILil.p016llL1ii.ILL;

import ILil.p020IiL.p022IiL.IL1Iii.I1I;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: SubMenuWrapperICS.java */
/* loaded from: classes.dex */
public class iIlLiL extends LlLI1 implements SubMenu {

    /* renamed from: Ilil, reason: collision with root package name */
    public final I1I f3004Ilil;

    public iIlLiL(Context context, I1I i1i) {
        super(context, i1i);
        this.f3004Ilil = i1i;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f3004Ilil.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return I1I(this.f3004Ilil.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        this.f3004Ilil.setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        this.f3004Ilil.setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f3004Ilil.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.f3004Ilil.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f3004Ilil.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f3004Ilil.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f3004Ilil.setIcon(drawable);
        return this;
    }
}
