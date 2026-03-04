package ILil.ILil.p015lIlii;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: AppCompatHintHelper.java */
/* renamed from: ILil.ILil.lI丨lii.I丨iL, reason: invalid class name */
/* loaded from: classes.dex */
public class IiL {
    public static InputConnection IL1Iii(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (parent instanceof InterfaceC0037) {
                    editorInfo.hintText = ((InterfaceC0037) parent).IL1Iii();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return inputConnection;
    }
}
