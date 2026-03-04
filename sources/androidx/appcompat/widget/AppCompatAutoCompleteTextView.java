package androidx.appcompat.widget;

import ILil.ILil.p014lIiI.IL1Iii.IL1Iii;
import ILil.ILil.p015lIlii.IL;
import ILil.ILil.p015lIlii.IiL;
import ILil.ILil.p015lIlii.L111;
import ILil.ILil.p015lIlii.lIiI;
import ILil.ILil.p015lIlii.llI;
import ILil.p020IiL.Lil.C0124il;
import ILil.p020IiL.p021ILl.iIi1;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView implements iIi1 {

    /* renamed from: I丨L, reason: contains not printable characters */
    public static final int[] f1495IL = {R.attr.popupBackground};

    /* renamed from: I1I, reason: collision with root package name */
    public final lIiI f3952I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public final IL f3953ILil;

    public AppCompatAutoCompleteTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        IL il = this.f3953ILil;
        if (il != null) {
            il.ILil();
        }
        lIiI liii = this.f3952I1I;
        if (liii != null) {
            liii.ILil();
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public ColorStateList getSupportBackgroundTintList() {
        IL il = this.f3953ILil;
        if (il != null) {
            return il.I1I();
        }
        return null;
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        IL il = this.f3953ILil;
        if (il != null) {
            return il.m922IL();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        IiL.IL1Iii(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        IL il = this.f3953ILil;
        if (il != null) {
            il.m926lLi1LL(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        IL il = this.f3953ILil;
        if (il != null) {
            il.m925iILLL1(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0124il.iIi1(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(IL1Iii.m874IL(getContext(), i));
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        IL il = this.f3953ILil;
        if (il != null) {
            il.m924L11I(colorStateList);
        }
    }

    @Override // ILil.p020IiL.p021ILl.iIi1
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        IL il = this.f3953ILil;
        if (il != null) {
            il.m927il(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        lIiI liii = this.f3952I1I;
        if (liii != null) {
            liii.LlLI1(context, i);
        }
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ILil.ILil.IL1Iii.autoCompleteTextViewStyle);
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(L111.ILil(context), attributeSet, i);
        llI lliI11li1 = llI.I11li1(getContext(), attributeSet, f1495IL, i, 0);
        if (lliI11li1.m1018lIlii(0)) {
            setDropDownBackgroundDrawable(lliI11li1.m1016iILLL1(0));
        }
        lliI11li1.m1022lL();
        IL il = new IL(this);
        this.f3953ILil = il;
        il.Ilil(attributeSet, i);
        lIiI liii = new lIiI(this);
        this.f3952I1I = liii;
        liii.m995lIiI(attributeSet, i);
        liii.ILil();
    }
}
