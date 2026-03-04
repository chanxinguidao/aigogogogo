package androidx.appcompat.widget;

import ILil.ILil.p014lIiI.IL1Iii.IL1Iii;
import ILil.ILil.p015lIlii.IiL;
import ILil.ILil.p015lIlii.L111;
import ILil.ILil.p015lIlii.lIiI;
import ILil.ILil.p015lIlii.llI;
import ILil.p020IiL.Lil.C0124il;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: I1I, reason: collision with root package name */
    public static final int[] f3954I1I = {R.attr.checkMark};

    /* renamed from: ILil, reason: collision with root package name */
    public final lIiI f3955ILil;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        lIiI liii = this.f3955ILil;
        if (liii != null) {
            liii.ILil();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        IiL.IL1Iii(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(IL1Iii.m874IL(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0124il.iIi1(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        lIiI liii = this.f3955ILil;
        if (liii != null) {
            liii.LlLI1(context, i);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(L111.ILil(context), attributeSet, i);
        lIiI liii = new lIiI(this);
        this.f3955ILil = liii;
        liii.m995lIiI(attributeSet, i);
        liii.ILil();
        llI lliI11li1 = llI.I11li1(getContext(), attributeSet, f3954I1I, i, 0);
        setCheckMarkDrawable(lliI11li1.m1016iILLL1(0));
        lliI11li1.m1022lL();
    }
}
