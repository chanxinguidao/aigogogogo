package com.tencent.smtt.sdk;

import I1I.p011lLi1LL.IL1Iii.IL1Iii.IL1Iii.IL1Iii;
import I1I.p011lLi1LL.IL1Iii.IL1Iii.IL1Iii.ILil;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class p {
    private static p e;
    public r a;
    public Context b;
    public ILil c;
    public IL1Iii d;

    private p(Context context) {
        this.a = null;
        this.b = context.getApplicationContext();
        this.a = new r(this.b);
    }

    public static synchronized p a(Context context) {
        if (e == null) {
            e = new p(context);
        }
        return e;
    }

    public void a(int i, int i2, Intent intent) {
        ILil iLil = this.c;
        if (iLil != null) {
            iLil.ILil(i, i2, intent);
        }
    }

    public void a(Activity activity, int i) {
        this.a.a(activity, i);
    }

    public boolean a() {
        this.a.a();
        return this.a.b();
    }

    public boolean a(String str, Bundle bundle, ILil iLil) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("videoUrl", str);
        }
        if (iLil != null) {
            this.a.a();
            if (!this.a.b()) {
                return false;
            }
            this.c = iLil;
            IL1Iii iL1Iii = new IL1Iii() { // from class: com.tencent.smtt.sdk.p.1
                public void onUserStateChanged() {
                    p.this.a.c();
                }
            };
            this.d = iL1Iii;
            this.c.IL1Iii(iL1Iii);
            bundle.putInt("callMode", 3);
        } else {
            bundle.putInt("callMode", 1);
        }
        this.a.a(bundle, iLil == null ? null : this);
        return true;
    }
}
