package ILil.p031L11I.IL1Iii;

import ILil.p031L11I.IL1Iii.ILil;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* compiled from: CursorAdapter.java */
/* loaded from: classes.dex */
public abstract class IL1Iii extends BaseAdapter implements Filterable, ILil.IL1Iii {

    /* renamed from: I1I, reason: collision with root package name */
    public boolean f3423I1I;

    /* renamed from: ILil, reason: collision with root package name */
    public boolean f3424ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public Context f3425Ilil;

    /* renamed from: I丨L, reason: contains not printable characters */
    public Cursor f866IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public DataSetObserver f867IiL;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ILil.p031L11I.IL1Iii.ILil f868L11I;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public C0060IL1Iii f869iILLL1;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f870lLi1LL;

    /* compiled from: CursorAdapter.java */
    /* renamed from: ILil.L丨1丨1丨I.IL1Iii.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0060IL1Iii extends ContentObserver {
        public C0060IL1Iii() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            IL1Iii.this.m1649L11I();
        }
    }

    /* compiled from: CursorAdapter.java */
    public class ILil extends DataSetObserver {
        public ILil() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            IL1Iii iL1Iii = IL1Iii.this;
            iL1Iii.f3424ILil = true;
            iL1Iii.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            IL1Iii iL1Iii = IL1Iii.this;
            iL1Iii.f3424ILil = false;
            iL1Iii.notifyDataSetInvalidated();
        }
    }

    public IL1Iii(Context context, Cursor cursor, boolean z) {
        m1650lLi1LL(context, cursor, z ? 1 : 2);
    }

    public abstract CharSequence I1I(Cursor cursor);

    public void IL1Iii(Cursor cursor) {
        Cursor cursorM1651il = m1651il(cursor);
        if (cursorM1651il != null) {
            cursorM1651il.close();
        }
    }

    @Override // ILil.L丨1丨1丨I.IL1Iii.ILil.IL1Iii
    public Cursor ILil() {
        return this.f866IL;
    }

    public abstract void Ilil(View view, Context context, Cursor cursor);

    /* renamed from: I丨iL */
    public abstract View mo952IiL(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1649L11I() {
        Cursor cursor;
        if (!this.f3423I1I || (cursor = this.f866IL) == null || cursor.isClosed()) {
            return;
        }
        this.f3424ILil = this.f866IL.requery();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f3424ILil || (cursor = this.f866IL) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f3424ILil) {
            return null;
        }
        this.f866IL.moveToPosition(i);
        if (view == null) {
            view = mo1648iILLL1(this.f3425Ilil, this.f866IL, viewGroup);
        }
        Ilil(view, this.f3425Ilil, this.f866IL);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f868L11I == null) {
            this.f868L11I = new ILil.p031L11I.IL1Iii.ILil(this);
        }
        return this.f868L11I;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f3424ILil || (cursor = this.f866IL) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f866IL;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f3424ILil && (cursor = this.f866IL) != null && cursor.moveToPosition(i)) {
            return this.f866IL.getLong(this.f870lLi1LL);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f3424ILil) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f866IL.moveToPosition(i)) {
            if (view == null) {
                view = mo952IiL(this.f3425Ilil, this.f866IL, viewGroup);
            }
            Ilil(view, this.f3425Ilil, this.f866IL);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    /* renamed from: iI丨LLL1 */
    public abstract View mo1648iILLL1(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1650lLi1LL(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.f3423I1I = true;
        } else {
            this.f3423I1I = false;
        }
        boolean z = cursor != null;
        this.f866IL = cursor;
        this.f3424ILil = z;
        this.f3425Ilil = context;
        this.f870lLi1LL = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f869iILLL1 = new C0060IL1Iii();
            this.f867IiL = new ILil();
        } else {
            this.f869iILLL1 = null;
            this.f867IiL = null;
        }
        if (z) {
            C0060IL1Iii c0060IL1Iii = this.f869iILLL1;
            if (c0060IL1Iii != null) {
                cursor.registerContentObserver(c0060IL1Iii);
            }
            DataSetObserver dataSetObserver = this.f867IiL;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public Cursor m1651il(Cursor cursor) {
        Cursor cursor2 = this.f866IL;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0060IL1Iii c0060IL1Iii = this.f869iILLL1;
            if (c0060IL1Iii != null) {
                cursor2.unregisterContentObserver(c0060IL1Iii);
            }
            DataSetObserver dataSetObserver = this.f867IiL;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f866IL = cursor;
        if (cursor != null) {
            C0060IL1Iii c0060IL1Iii2 = this.f869iILLL1;
            if (c0060IL1Iii2 != null) {
                cursor.registerContentObserver(c0060IL1Iii2);
            }
            DataSetObserver dataSetObserver2 = this.f867IiL;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f870lLi1LL = cursor.getColumnIndexOrThrow("_id");
            this.f3424ILil = true;
            notifyDataSetChanged();
        } else {
            this.f870lLi1LL = -1;
            this.f3424ILil = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
