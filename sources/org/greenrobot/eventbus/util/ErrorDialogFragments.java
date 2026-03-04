package org.greenrobot.eventbus.util;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes.dex */
public class ErrorDialogFragments {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public static int f4710IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public static Class<?> f4711ILil;

    @TargetApi(11)
    public static class Honeycomb extends DialogFragment implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) throws IllegalAccessException, InstantiationException {
            ErrorDialogFragments.ILil(dialogInterface, i, getActivity(), getArguments());
        }

        @Override // android.app.DialogFragment
        public Dialog onCreateDialog(Bundle bundle) {
            return ErrorDialogFragments.IL1Iii(getActivity(), getArguments(), this);
        }
    }

    public static Dialog IL1Iii(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(bundle.getString("de.greenrobot.eventbus.errordialog.title"));
        builder.setMessage(bundle.getString("de.greenrobot.eventbus.errordialog.message"));
        int i = f4710IL1Iii;
        if (i != 0) {
            builder.setIcon(i);
        }
        builder.setPositiveButton(R.string.ok, onClickListener);
        return builder.create();
    }

    public static void ILil(DialogInterface dialogInterface, int i, Activity activity, Bundle bundle) throws IllegalAccessException, InstantiationException {
        Class<?> cls = f4711ILil;
        if (cls == null) {
            if (!bundle.getBoolean("de.greenrobot.eventbus.errordialog.finish_after_dialog", false) || activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        try {
            cls.newInstance();
            ErrorDialogManager.f4712IL1Iii.f4644IL1Iii.IL1Iii();
            throw null;
        } catch (Exception e) {
            throw new RuntimeException("Event cannot be constructed", e);
        }
    }
}
