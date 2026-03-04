package ILil.p031L11I.IL1Iii;

import android.database.Cursor;
import android.widget.Filter;

/* compiled from: CursorFilter.java */
/* loaded from: classes.dex */
public class ILil extends Filter {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f3428IL1Iii;

    /* compiled from: CursorFilter.java */
    public interface IL1Iii {
        CharSequence I1I(Cursor cursor);

        void IL1Iii(Cursor cursor);

        Cursor ILil();

        /* renamed from: I丨L */
        Cursor mo951IL(CharSequence charSequence);
    }

    public ILil(IL1Iii iL1Iii) {
        this.f3428IL1Iii = iL1Iii;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f3428IL1Iii.I1I((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo951IL = this.f3428IL1Iii.mo951IL(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo951IL != null) {
            filterResults.count = cursorMo951IL.getCount();
            filterResults.values = cursorMo951IL;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorILil = this.f3428IL1Iii.ILil();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorILil) {
            return;
        }
        this.f3428IL1Iii.IL1Iii((Cursor) obj);
    }
}
