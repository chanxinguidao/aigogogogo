package ILil.p031L11I.IL1Iii;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ResourceCursorAdapter.java */
/* loaded from: classes.dex */
public abstract class I1I extends IL1Iii {
    public int ILL;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public LayoutInflater f864Ll1;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f865il;

    @Deprecated
    public I1I(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.ILL = i;
        this.f865il = i;
        this.f864Ll1 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // ILil.p031L11I.IL1Iii.IL1Iii
    /* renamed from: I丨iL */
    public View mo952IiL(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f864Ll1.inflate(this.f865il, viewGroup, false);
    }

    @Override // ILil.p031L11I.IL1Iii.IL1Iii
    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public View mo1648iILLL1(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f864Ll1.inflate(this.ILL, viewGroup, false);
    }
}
