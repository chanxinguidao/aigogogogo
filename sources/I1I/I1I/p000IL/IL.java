package I1I.I1I.p000IL;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.xjfz.R;

/* compiled from: CenterDialog.java */
/* renamed from: I1I.I1I.I丨L.I丨L, reason: invalid class name */
/* loaded from: classes.dex */
public class IL extends Dialog implements View.OnClickListener {

    /* renamed from: I1I, reason: collision with root package name */
    public int f2438I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public Context f2439ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public IL1Iii f2440Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public int[] f146IL;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil f147lLi1LL;

    /* compiled from: CenterDialog.java */
    /* renamed from: I1I.I1I.I丨L.I丨L$IL1Iii */
    public interface IL1Iii {
        void IL1Iii(Dialog dialog);
    }

    /* compiled from: CenterDialog.java */
    /* renamed from: I1I.I1I.I丨L.I丨L$ILil */
    public interface ILil {
        void IL1Iii(IL il, View view);
    }

    public IL(Context context, int i, int[] iArr, IL1Iii iL1Iii) {
        super(context, R.style.dialog_custom);
        this.f2440Ilil = null;
        this.f2440Ilil = iL1Iii;
        this.f2439ILil = context;
        this.f2438I1I = i;
        this.f146IL = iArr;
    }

    public void IL1Iii(ILil iLil) {
        this.f147lLi1LL = iLil;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
        ILil iLil = this.f147lLi1LL;
        if (iLil != null) {
            iLil.IL1Iii(this, view);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setGravity(17);
        setContentView(this.f2438I1I);
        Display defaultDisplay = ((Activity) this.f2439ILil).getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = (defaultDisplay.getWidth() * 4) / 5;
        getWindow().setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        for (int i : this.f146IL) {
            findViewById(i).setOnClickListener(this);
        }
        IL1Iii iL1Iii = this.f2440Ilil;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(this);
        }
    }
}
