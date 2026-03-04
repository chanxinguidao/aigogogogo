package ILil.ILil.p015lIlii;

import ILil.p020IiL.p026lIiI.L11I;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* compiled from: AppCompatTextClassifierHelper.java */
/* renamed from: ILil.ILil.lI丨lii.Ll丨1, reason: invalid class name */
/* loaded from: classes.dex */
public final class Ll1 {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public TextView f2881IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public TextClassifier f2882ILil;

    public Ll1(TextView textView) {
        L11I.m1492IL(textView);
        this.f2881IL1Iii = textView;
    }

    public TextClassifier IL1Iii() {
        TextClassifier textClassifier = this.f2882ILil;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f2881IL1Iii.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void ILil(TextClassifier textClassifier) {
        this.f2882ILil = textClassifier;
    }
}
