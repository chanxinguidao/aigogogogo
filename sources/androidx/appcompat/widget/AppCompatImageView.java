package androidx.appcompat.widget;

import ILil.ILil.p015lIlii.IL;
import ILil.ILil.p015lIlii.L111;
import ILil.ILil.p015lIlii.L11I;
import ILil.p020IiL.Lil.lIiI;
import ILil.p020IiL.p021ILl.iIi1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements iIi1, lIiI {

    /* renamed from: I1I, reason: collision with root package name */
    public final L11I f3956I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final IL f3957ILil;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        IL il = this.f3957ILil;
        if (il != null) {
            il.ILil();
        }
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.ILil();
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public ColorStateList getSupportBackgroundTintList() {
        IL il = this.f3957ILil;
        if (il != null) {
            return il.I1I();
        }
        return null;
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        IL il = this.f3957ILil;
        if (il != null) {
            return il.m922IL();
        }
        return null;
    }

    @Override // ILil.p020IiL.Lil.lIiI
    public ColorStateList getSupportImageTintList() {
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            return l11i.I1I();
        }
        return null;
    }

    @Override // ILil.p020IiL.Lil.lIiI
    public PorterDuff.Mode getSupportImageTintMode() {
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            return l11i.m944IL();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f3956I1I.Ilil() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        IL il = this.f3957ILil;
        if (il != null) {
            il.m926lLi1LL(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        IL il = this.f3957ILil;
        if (il != null) {
            il.m925iILLL1(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.ILil();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.ILil();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.m947iILLL1(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.ILil();
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        IL il = this.f3957ILil;
        if (il != null) {
            il.m924L11I(colorStateList);
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        IL il = this.f3957ILil;
        if (il != null) {
            il.m927il(mode);
        }
    }

    @Override // ILil.p020IiL.Lil.lIiI
    public void setSupportImageTintList(ColorStateList colorStateList) {
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.m945IiL(colorStateList);
        }
    }

    @Override // ILil.p020IiL.Lil.lIiI
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        L11I l11i = this.f3956I1I;
        if (l11i != null) {
            l11i.m946L11I(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(L111.ILil(context), attributeSet, i);
        IL il = new IL(this);
        this.f3957ILil = il;
        il.Ilil(attributeSet, i);
        L11I l11i = new L11I(this);
        this.f3956I1I = l11i;
        l11i.m948lLi1LL(attributeSet, i);
    }
}
