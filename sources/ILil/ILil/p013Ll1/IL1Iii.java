package ILil.ILil.p013Ll1;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;

/* compiled from: AlertDialog.java */
/* loaded from: classes.dex */
public class IL1Iii extends IL implements DialogInterface {

    /* renamed from: ILil, reason: collision with root package name */
    public final AlertController f2823ILil;

    /* compiled from: AlertDialog.java */
    /* renamed from: ILil.ILil.Ll丨1.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0032IL1Iii {
        private final AlertController.iILLL1 P;
        private final int mTheme;

        public C0032IL1Iii(Context context) {
            this(context, IL1Iii.ILil(context, 0));
        }

        public IL1Iii create() {
            IL1Iii iL1Iii = new IL1Iii(this.P.f3869IL1Iii, this.mTheme);
            this.P.IL1Iii(iL1Iii.f2823ILil);
            iL1Iii.setCancelable(this.P.f1337lIlii);
            if (this.P.f1337lIlii) {
                iL1Iii.setCanceledOnTouchOutside(true);
            }
            iL1Iii.setOnCancelListener(this.P.iIi1);
            iL1Iii.setOnDismissListener(this.P.iIlLiL);
            DialogInterface.OnKeyListener onKeyListener = this.P.I11li1;
            if (onKeyListener != null) {
                iL1Iii.setOnKeyListener(onKeyListener);
            }
            return iL1Iii;
        }

        public Context getContext() {
            return this.P.f3869IL1Iii;
        }

        public C0032IL1Iii setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.I11L = listAdapter;
            iilll1.llliI = onClickListener;
            return this;
        }

        public C0032IL1Iii setCancelable(boolean z) {
            this.P.f1337lIlii = z;
            return this;
        }

        public C0032IL1Iii setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1321IIi = cursor;
            iilll1.f1326LIll = str;
            iilll1.llliI = onClickListener;
            return this;
        }

        public C0032IL1Iii setCustomTitle(View view) {
            this.P.f1332iILLL1 = view;
            return this;
        }

        public C0032IL1Iii setIcon(int i) {
            this.P.f3868I1I = i;
            return this;
        }

        public C0032IL1Iii setIconAttribute(int i) {
            TypedValue typedValue = new TypedValue();
            this.P.f3869IL1Iii.getTheme().resolveAttribute(i, typedValue, true);
            this.P.f3868I1I = typedValue.resourceId;
            return this;
        }

        @Deprecated
        public C0032IL1Iii setInverseBackgroundForced(boolean z) {
            this.P.f1347 = z;
            return this;
        }

        public C0032IL1Iii setItems(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = iilll1.f3869IL1Iii.getResources().getTextArray(i);
            this.P.llliI = onClickListener;
            return this;
        }

        public C0032IL1Iii setMessage(int i) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1323IiL = iilll1.f3869IL1Iii.getText(i);
            return this;
        }

        public C0032IL1Iii setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = iilll1.f3869IL1Iii.getResources().getTextArray(i);
            AlertController.iILLL1 iilll12 = this.P;
            iilll12.f1340iILLl = onMultiChoiceClickListener;
            iilll12.f1344 = zArr;
            iilll12.llI = true;
            return this;
        }

        public C0032IL1Iii setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1328Ll1 = iilll1.f3869IL1Iii.getText(i);
            this.P.f1320ILl = onClickListener;
            return this;
        }

        public C0032IL1Iii setNegativeButtonIcon(Drawable drawable) {
            this.P.f1335lIiI = drawable;
            return this;
        }

        public C0032IL1Iii setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.Lil = iilll1.f3869IL1Iii.getText(i);
            this.P.f1338llL1ii = onClickListener;
            return this;
        }

        public C0032IL1Iii setNeutralButtonIcon(Drawable drawable) {
            this.P.LlLI1 = drawable;
            return this;
        }

        public C0032IL1Iii setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.P.iIi1 = onCancelListener;
            return this;
        }

        public C0032IL1Iii setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.P.iIlLiL = onDismissListener;
            return this;
        }

        public C0032IL1Iii setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.P.f1324L11 = onItemSelectedListener;
            return this;
        }

        public C0032IL1Iii setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.P.I11li1 = onKeyListener;
            return this;
        }

        public C0032IL1Iii setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1330L11I = iilll1.f3869IL1Iii.getText(i);
            this.P.ILL = onClickListener;
            return this;
        }

        public C0032IL1Iii setPositiveButtonIcon(Drawable drawable) {
            this.P.f1341il = drawable;
            return this;
        }

        public C0032IL1Iii setRecycleOnMeasureEnabled(boolean z) {
            this.P.f1319IIiI = z;
            return this;
        }

        public C0032IL1Iii setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = iilll1.f3869IL1Iii.getResources().getTextArray(i);
            AlertController.iILLL1 iilll12 = this.P;
            iilll12.llliI = onClickListener;
            iilll12.f1329L1l = i2;
            iilll12.f1334l1IIi1 = true;
            return this;
        }

        public C0032IL1Iii setTitle(int i) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1339lLi1LL = iilll1.f3869IL1Iii.getText(i);
            return this;
        }

        public C0032IL1Iii setView(int i) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f13461 = null;
            iilll1.f1343l = i;
            iilll1.f1345LLlI1 = false;
            return this;
        }

        public IL1Iii show() {
            IL1Iii iL1IiiCreate = create();
            iL1IiiCreate.show();
            return iL1IiiCreate;
        }

        public C0032IL1Iii(Context context, int i) {
            this.P = new AlertController.iILLL1(new ContextThemeWrapper(context, IL1Iii.ILil(context, i)));
            this.mTheme = i;
        }

        public C0032IL1Iii setIcon(Drawable drawable) {
            this.P.f1322IL = drawable;
            return this;
        }

        public C0032IL1Iii setMessage(CharSequence charSequence) {
            this.P.f1323IiL = charSequence;
            return this;
        }

        public C0032IL1Iii setTitle(CharSequence charSequence) {
            this.P.f1339lLi1LL = charSequence;
            return this;
        }

        public C0032IL1Iii setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = charSequenceArr;
            iilll1.llliI = onClickListener;
            return this;
        }

        public C0032IL1Iii setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1328Ll1 = charSequence;
            iilll1.f1320ILl = onClickListener;
            return this;
        }

        public C0032IL1Iii setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.Lil = charSequence;
            iilll1.f1338llL1ii = onClickListener;
            return this;
        }

        public C0032IL1Iii setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1330L11I = charSequence;
            iilll1.ILL = onClickListener;
            return this;
        }

        public C0032IL1Iii setView(View view) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f13461 = view;
            iilll1.f1343l = 0;
            iilll1.f1345LLlI1 = false;
            return this;
        }

        public C0032IL1Iii setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = charSequenceArr;
            iilll1.f1340iILLl = onMultiChoiceClickListener;
            iilll1.f1344 = zArr;
            iilll1.llI = true;
            return this;
        }

        public C0032IL1Iii setSingleChoiceItems(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1321IIi = cursor;
            iilll1.llliI = onClickListener;
            iilll1.f1329L1l = i;
            iilll1.f1326LIll = str;
            iilll1.f1334l1IIi1 = true;
            return this;
        }

        @Deprecated
        public C0032IL1Iii setView(View view, int i, int i2, int i3, int i4) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f13461 = view;
            iilll1.f1343l = 0;
            iilll1.f1345LLlI1 = true;
            iilll1.f1331LlLLL = i;
            iilll1.f1336lIII = i2;
            iilll1.LL1IL = i3;
            iilll1.f1325L111 = i4;
            return this;
        }

        public C0032IL1Iii setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1321IIi = cursor;
            iilll1.f1340iILLl = onMultiChoiceClickListener;
            iilll1.f1333ill = str;
            iilll1.f1326LIll = str2;
            iilll1.llI = true;
            return this;
        }

        public C0032IL1Iii setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.f1342lL = charSequenceArr;
            iilll1.llliI = onClickListener;
            iilll1.f1329L1l = i;
            iilll1.f1334l1IIi1 = true;
            return this;
        }

        public C0032IL1Iii setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.iILLL1 iilll1 = this.P;
            iilll1.I11L = listAdapter;
            iilll1.llliI = onClickListener;
            iilll1.f1329L1l = i;
            iilll1.f1334l1IIi1 = true;
            return this;
        }
    }

    public IL1Iii(Context context, int i) {
        super(context, ILil(context, i));
        this.f2823ILil = new AlertController(getContext(), this, getWindow());
    }

    public static int ILil(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(ILil.ILil.IL1Iii.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView IL1Iii() {
        return this.f2823ILil.m2202IL();
    }

    @Override // ILil.ILil.p013Ll1.IL, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2823ILil.Ilil();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f2823ILil.m2206iILLL1(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f2823ILil.m2203IiL(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // ILil.ILil.p013Ll1.IL, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f2823ILil.m2209llL1ii(charSequence);
    }
}
