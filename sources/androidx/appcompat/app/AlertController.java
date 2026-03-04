package androidx.appcompat.app;

import ILil.ILil.ILL;
import ILil.p020IiL.p021ILl.iIlLiL;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class AlertController {
    public Button I11L;
    public Message I11li1;

    /* renamed from: I1I, reason: collision with root package name */
    public final Window f3854I1I;

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final Context f3855IL1Iii;
    public int ILL;

    /* renamed from: ILil, reason: collision with root package name */
    public final ILil.ILil.p013Ll1.IL f3856ILil;

    /* renamed from: Ilil, reason: collision with root package name */
    public CharSequence f3857Ilil;

    /* renamed from: I丨Ii, reason: contains not printable characters */
    public int f1290IIi;

    /* renamed from: I丨L, reason: contains not printable characters */
    public final int f1291IL;

    /* renamed from: I丨iL, reason: contains not printable characters */
    public View f1292IiL;

    /* renamed from: L11丨, reason: contains not printable characters */
    public int f1293L11;

    /* renamed from: L11丨丨丨1, reason: contains not printable characters */
    public ImageView f1294L111;

    /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int f1295LIll;
    public Drawable LL1IL;
    public Button Lil;

    /* renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f1296LlIl;
    public CharSequence LlLI1;

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public int f1297Ll1;

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f1299L11I;

    /* renamed from: L丨lLLL, reason: contains not printable characters */
    public NestedScrollView f1300LlLLL;
    public Button iIi1;
    public CharSequence iIlLiL;

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public ListView f1301iILLL1;

    /* renamed from: il丨l丨, reason: contains not printable characters */
    public int f1302ill;

    /* renamed from: l1IIi1丨, reason: contains not printable characters */
    public ListAdapter f1303l1IIi1;

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public int f1304lIiI;

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public Drawable f1306lIlii;
    public View llI;
    public CharSequence llliI;

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public Message f1307llL1ii;

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public CharSequence f1308lLi1LL;

    /* renamed from: l丨liiI1, reason: contains not printable characters */
    public Handler f1309lliiI1;

    /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int f1310iILLl;

    /* renamed from: 丨il, reason: contains not printable characters */
    public int f1311il;

    /* renamed from: 丨lL, reason: contains not printable characters */
    public Drawable f1312lL;

    /* renamed from: 丨l丨, reason: contains not printable characters */
    public Message f1313l;

    /* renamed from: 丨丨, reason: contains not printable characters */
    public TextView f1314;

    /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public TextView f1315LLlI1;

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Drawable f13161;

    /* renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1317;

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f1289ILl = false;

    /* renamed from: lI丨II, reason: contains not printable characters */
    public int f1305lIII = 0;

    /* renamed from: L丨1l, reason: contains not printable characters */
    public int f1298L1l = -1;

    /* renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f1288IIiI = 0;
    public final View.OnClickListener LLL = new IL1Iii();

    public class I1I implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3858I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3859ILil;

        public I1I(View view, View view2) {
            this.f3859ILil = view;
            this.f3858I1I = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m2199lLi1LL(AlertController.this.f1300LlLLL, this.f3859ILil, this.f3858I1I);
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.Lil || (message3 = alertController.f1307llL1ii) == null) ? (view != alertController.iIi1 || (message2 = alertController.I11li1) == null) ? (view != alertController.I11L || (message = alertController.f1313l) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f1309lliiI1.obtainMessage(1, alertController2.f3856ILil).sendToTarget();
        }
    }

    public class ILil implements NestedScrollView.ILil {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ View f3861IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3862ILil;

        public ILil(AlertController alertController, View view, View view2) {
            this.f3861IL1Iii = view;
            this.f3862ILil = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.ILil
        public void IL1Iii(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            AlertController.m2199lLi1LL(nestedScrollView, this.f3861IL1Iii, this.f3862ILil);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$I丨L, reason: invalid class name */
    public class IL implements AbsListView.OnScrollListener {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ View f3863IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3864ILil;

        public IL(AlertController alertController, View view, View view2) {
            this.f3863IL1Iii = view;
            this.f3864ILil = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AlertController.m2199lLi1LL(absListView, this.f3863IL1Iii, this.f3864ILil);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$I丨iL, reason: invalid class name */
    public static final class IiL extends Handler {

        /* renamed from: IL1Iii, reason: collision with root package name */
        public WeakReference<DialogInterface> f3865IL1Iii;

        public IiL(DialogInterface dialogInterface) {
            this.f3865IL1Iii = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f3865IL1Iii.get(), message.what);
            } else {
                if (i != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends ArrayAdapter<CharSequence> {
        public L11I(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public static class RecycleListView extends ListView {

        /* renamed from: I1I, reason: collision with root package name */
        public final int f3866I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final int f3867ILil;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public void IL1Iii(boolean z, boolean z2) {
            if (z2 && z) {
                return;
            }
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.f3867ILil, getPaddingRight(), z2 ? getPaddingBottom() : this.f3866I1I);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ILL.RecycleListView);
            this.f3866I1I = typedArrayObtainStyledAttributes.getDimensionPixelOffset(ILL.RecycleListView_paddingBottomNoButtons, -1);
            this.f3867ILil = typedArrayObtainStyledAttributes.getDimensionPixelOffset(ILL.RecycleListView_paddingTopNoTitle, -1);
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {
        public ListAdapter I11L;
        public DialogInterface.OnKeyListener I11li1;

        /* renamed from: IIi丨丨I, reason: contains not printable characters */
        public boolean f1319IIiI;

        /* renamed from: IL1Iii, reason: collision with root package name */
        public final Context f3869IL1Iii;
        public DialogInterface.OnClickListener ILL;

        /* renamed from: ILil, reason: collision with root package name */
        public final LayoutInflater f3870ILil;

        /* renamed from: IL丨丨l, reason: contains not printable characters */
        public DialogInterface.OnClickListener f1320ILl;

        /* renamed from: I丨Ii, reason: contains not printable characters */
        public Cursor f1321IIi;

        /* renamed from: I丨L, reason: contains not printable characters */
        public Drawable f1322IL;

        /* renamed from: I丨iL, reason: contains not printable characters */
        public CharSequence f1323IiL;

        /* renamed from: L11丨, reason: contains not printable characters */
        public AdapterView.OnItemSelectedListener f1324L11;

        /* renamed from: L11丨丨丨1, reason: contains not printable characters */
        public int f1325L111;

        /* renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public String f1326LIll;
        public int LL1IL;
        public CharSequence Lil;

        /* renamed from: LlIl丨, reason: contains not printable characters */
        public lLi1LL f1327LlIl;
        public Drawable LlLI1;

        /* renamed from: Ll丨1, reason: contains not printable characters */
        public CharSequence f1328Ll1;

        /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public CharSequence f1330L11I;

        /* renamed from: L丨lLLL, reason: contains not printable characters */
        public int f1331LlLLL;
        public DialogInterface.OnCancelListener iIi1;
        public DialogInterface.OnDismissListener iIlLiL;

        /* renamed from: iI丨LLL1, reason: contains not printable characters */
        public View f1332iILLL1;

        /* renamed from: il丨l丨, reason: contains not printable characters */
        public String f1333ill;

        /* renamed from: l1IIi1丨, reason: contains not printable characters */
        public boolean f1334l1IIi1;

        /* renamed from: lIi丨I, reason: contains not printable characters */
        public Drawable f1335lIiI;

        /* renamed from: lI丨II, reason: contains not printable characters */
        public int f1336lIII;
        public boolean llI;
        public DialogInterface.OnClickListener llliI;

        /* renamed from: ll丨L1ii, reason: contains not printable characters */
        public DialogInterface.OnClickListener f1338llL1ii;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        public CharSequence f1339lLi1LL;

        /* renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public DialogInterface.OnMultiChoiceClickListener f1340iILLl;

        /* renamed from: 丨il, reason: contains not printable characters */
        public Drawable f1341il;

        /* renamed from: 丨lL, reason: contains not printable characters */
        public CharSequence[] f1342lL;

        /* renamed from: 丨l丨, reason: contains not printable characters */
        public int f1343l;

        /* renamed from: 丨丨, reason: contains not printable characters */
        public boolean[] f1344;

        /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public View f13461;

        /* renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f1347;

        /* renamed from: I1I, reason: collision with root package name */
        public int f3868I1I = 0;

        /* renamed from: Ilil, reason: collision with root package name */
        public int f3871Ilil = 0;

        /* renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public boolean f1345LLlI1 = false;

        /* renamed from: L丨1l, reason: contains not printable characters */
        public int f1329L1l = -1;

        /* renamed from: lI丨lii, reason: contains not printable characters */
        public boolean f1337lIlii = true;

        /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1$I1I */
        public class I1I implements AdapterView.OnItemClickListener {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ AlertController f3873ILil;

            public I1I(AlertController alertController) {
                this.f3873ILil = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                iILLL1.this.llliI.onClick(this.f3873ILil.f3856ILil, i);
                if (iILLL1.this.f1334l1IIi1) {
                    return;
                }
                this.f3873ILil.f3856ILil.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1$IL1Iii */
        public class IL1Iii extends ArrayAdapter<CharSequence> {

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ RecycleListView f3875ILil;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IL1Iii(Context context, int i, int i2, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i, i2, charSequenceArr);
                this.f3875ILil = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                boolean[] zArr = iILLL1.this.f1344;
                if (zArr != null && zArr[i]) {
                    this.f3875ILil.setItemChecked(i, true);
                }
                return view2;
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1$ILil */
        public class ILil extends CursorAdapter {

            /* renamed from: I1I, reason: collision with root package name */
            public final int f3876I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public final int f3877ILil;

            /* renamed from: Ilil, reason: collision with root package name */
            public final /* synthetic */ AlertController f3878Ilil;

            /* renamed from: I丨L, reason: contains not printable characters */
            public final /* synthetic */ RecycleListView f1348IL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ILil(Context context, Cursor cursor, boolean z, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z);
                this.f1348IL = recycleListView;
                this.f3878Ilil = alertController;
                Cursor cursor2 = getCursor();
                this.f3877ILil = cursor2.getColumnIndexOrThrow(iILLL1.this.f1326LIll);
                this.f3876I1I = cursor2.getColumnIndexOrThrow(iILLL1.this.f1333ill);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f3877ILil));
                this.f1348IL.setItemChecked(cursor.getPosition(), cursor.getInt(this.f3876I1I) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return iILLL1.this.f3870ILil.inflate(this.f3878Ilil.f1302ill, viewGroup, false);
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1$I丨L, reason: invalid class name */
        public class IL implements AdapterView.OnItemClickListener {

            /* renamed from: I1I, reason: collision with root package name */
            public final /* synthetic */ AlertController f3879I1I;

            /* renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ RecycleListView f3880ILil;

            public IL(RecycleListView recycleListView, AlertController alertController) {
                this.f3880ILil = recycleListView;
                this.f3879I1I = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                boolean[] zArr = iILLL1.this.f1344;
                if (zArr != null) {
                    zArr[i] = this.f3880ILil.isItemChecked(i);
                }
                iILLL1.this.f1340iILLl.onClick(this.f3879I1I.f3856ILil, i, this.f3880ILil.isItemChecked(i));
            }
        }

        /* renamed from: androidx.appcompat.app.AlertController$iI丨LLL1$l丨Li1LL, reason: invalid class name */
        public interface lLi1LL {
            void IL1Iii(ListView listView);
        }

        public iILLL1(Context context) {
            this.f3869IL1Iii = context;
            this.f3870ILil = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void IL1Iii(AlertController alertController) {
            View view = this.f1332iILLL1;
            if (view != null) {
                alertController.m2204Ll1(view);
            } else {
                CharSequence charSequence = this.f1339lLi1LL;
                if (charSequence != null) {
                    alertController.m2209llL1ii(charSequence);
                }
                Drawable drawable = this.f1322IL;
                if (drawable != null) {
                    alertController.m2201ILl(drawable);
                }
                int i = this.f3868I1I;
                if (i != 0) {
                    alertController.m2207lIiI(i);
                }
                int i2 = this.f3871Ilil;
                if (i2 != 0) {
                    alertController.m2207lIiI(alertController.I1I(i2));
                }
            }
            CharSequence charSequence2 = this.f1323IiL;
            if (charSequence2 != null) {
                alertController.Lil(charSequence2);
            }
            CharSequence charSequence3 = this.f1330L11I;
            if (charSequence3 != null || this.f1341il != null) {
                alertController.ILL(-1, charSequence3, this.ILL, null, this.f1341il);
            }
            CharSequence charSequence4 = this.f1328Ll1;
            if (charSequence4 != null || this.f1335lIiI != null) {
                alertController.ILL(-2, charSequence4, this.f1320ILl, null, this.f1335lIiI);
            }
            CharSequence charSequence5 = this.Lil;
            if (charSequence5 != null || this.LlLI1 != null) {
                alertController.ILL(-3, charSequence5, this.f1338llL1ii, null, this.LlLI1);
            }
            if (this.f1342lL != null || this.f1321IIi != null || this.I11L != null) {
                ILil(alertController);
            }
            View view2 = this.f13461;
            if (view2 != null) {
                if (this.f1345LLlI1) {
                    alertController.iIlLiL(view2, this.f1331LlLLL, this.f1336lIII, this.LL1IL, this.f1325L111);
                    return;
                } else {
                    alertController.iIi1(view2);
                    return;
                }
            }
            int i3 = this.f1343l;
            if (i3 != 0) {
                alertController.m2208lIlii(i3);
            }
        }

        public final void ILil(AlertController alertController) {
            ListAdapter l11i;
            RecycleListView recycleListView = (RecycleListView) this.f3870ILil.inflate(alertController.f1295LIll, (ViewGroup) null);
            if (this.llI) {
                l11i = this.f1321IIi == null ? new IL1Iii(this.f3869IL1Iii, alertController.f1302ill, R.id.text1, this.f1342lL, recycleListView) : new ILil(this.f3869IL1Iii, this.f1321IIi, false, recycleListView, alertController);
            } else {
                int i = this.f1334l1IIi1 ? alertController.f1317 : alertController.f1293L11;
                if (this.f1321IIi != null) {
                    l11i = new SimpleCursorAdapter(this.f3869IL1Iii, i, this.f1321IIi, new String[]{this.f1326LIll}, new int[]{R.id.text1});
                } else {
                    l11i = this.I11L;
                    if (l11i == null) {
                        l11i = new L11I(this.f3869IL1Iii, i, R.id.text1, this.f1342lL);
                    }
                }
            }
            lLi1LL lli1ll = this.f1327LlIl;
            if (lli1ll != null) {
                lli1ll.IL1Iii(recycleListView);
            }
            alertController.f1303l1IIi1 = l11i;
            alertController.f1298L1l = this.f1329L1l;
            if (this.llliI != null) {
                recycleListView.setOnItemClickListener(new I1I(alertController));
            } else if (this.f1340iILLl != null) {
                recycleListView.setOnItemClickListener(new IL(recycleListView, alertController));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1324L11;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f1334l1IIi1) {
                recycleListView.setChoiceMode(1);
            } else if (this.llI) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f1301iILLL1 = recycleListView;
        }
    }

    /* renamed from: androidx.appcompat.app.AlertController$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {

        /* renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ View f3881I1I;

        /* renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ View f3882ILil;

        public lLi1LL(View view, View view2) {
            this.f3882ILil = view;
            this.f3881I1I = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.m2199lLi1LL(AlertController.this.f1301iILLL1, this.f3882ILil, this.f3881I1I);
        }
    }

    public AlertController(Context context, ILil.ILil.p013Ll1.IL il, Window window) {
        this.f3855IL1Iii = context;
        this.f3856ILil = il;
        this.f3854I1I = window;
        this.f1309lliiI1 = new IiL(il);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, ILL.AlertDialog, ILil.ILil.IL1Iii.alertDialogStyle, 0);
        this.f1310iILLl = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_android_layout, 0);
        this.f1290IIi = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_buttonPanelSideLayout, 0);
        this.f1295LIll = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_listLayout, 0);
        this.f1302ill = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_multiChoiceItemLayout, 0);
        this.f1317 = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_singleChoiceItemLayout, 0);
        this.f1293L11 = typedArrayObtainStyledAttributes.getResourceId(ILL.AlertDialog_listItemLayout, 0);
        this.f1296LlIl = typedArrayObtainStyledAttributes.getBoolean(ILL.AlertDialog_showTitle, true);
        this.f1291IL = typedArrayObtainStyledAttributes.getDimensionPixelSize(ILL.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        il.supportRequestWindowFeature(1);
    }

    public static boolean IL1Iii(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (IL1Iii(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2199lLi1LL(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static boolean m22001(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(ILil.ILil.IL1Iii.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public final void I11L(ViewGroup viewGroup) {
        View viewInflate = this.f1292IiL;
        if (viewInflate == null) {
            viewInflate = this.f1299L11I != 0 ? LayoutInflater.from(this.f3855IL1Iii).inflate(this.f1299L11I, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !IL1Iii(viewInflate)) {
            this.f3854I1I.setFlags(131072, 131072);
        }
        if (!z) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f3854I1I.findViewById(ILil.ILil.iILLL1.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f1289ILl) {
            frameLayout.setPadding(this.f1311il, this.ILL, this.f1297Ll1, this.f1304lIiI);
        }
        if (this.f1301iILLL1 != null) {
            ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams()).f3983IL1Iii = 0.0f;
        }
    }

    public final void I11li1(ViewGroup viewGroup) {
        int i;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.Lil = button;
        button.setOnClickListener(this.LLL);
        if (TextUtils.isEmpty(this.LlLI1) && this.f1306lIlii == null) {
            this.Lil.setVisibility(8);
            i = 0;
        } else {
            this.Lil.setText(this.LlLI1);
            Drawable drawable = this.f1306lIlii;
            if (drawable != null) {
                int i2 = this.f1291IL;
                drawable.setBounds(0, 0, i2, i2);
                this.Lil.setCompoundDrawables(this.f1306lIlii, null, null, null);
            }
            this.Lil.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.iIi1 = button2;
        button2.setOnClickListener(this.LLL);
        if (TextUtils.isEmpty(this.iIlLiL) && this.f1312lL == null) {
            this.iIi1.setVisibility(8);
        } else {
            this.iIi1.setText(this.iIlLiL);
            Drawable drawable2 = this.f1312lL;
            if (drawable2 != null) {
                int i3 = this.f1291IL;
                drawable2.setBounds(0, 0, i3, i3);
                this.iIi1.setCompoundDrawables(this.f1312lL, null, null, null);
            }
            this.iIi1.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.I11L = button3;
        button3.setOnClickListener(this.LLL);
        if (TextUtils.isEmpty(this.llliI) && this.f13161 == null) {
            this.I11L.setVisibility(8);
        } else {
            this.I11L.setText(this.llliI);
            Drawable drawable3 = this.f1306lIlii;
            if (drawable3 != null) {
                int i4 = this.f1291IL;
                drawable3.setBounds(0, 0, i4, i4);
                this.Lil.setCompoundDrawables(this.f1306lIlii, null, null, null);
            }
            this.I11L.setVisibility(0);
            i |= 4;
        }
        if (m22001(this.f3855IL1Iii)) {
            if (i == 1) {
                ILil(this.Lil);
            } else if (i == 2) {
                ILil(this.iIi1);
            } else if (i == 4) {
                ILil(this.I11L);
            }
        }
        if (i != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public int I1I(int i) {
        TypedValue typedValue = new TypedValue();
        this.f3855IL1Iii.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public void ILL(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f1309lliiI1.obtainMessage(i, onClickListener);
        }
        if (i == -3) {
            this.llliI = charSequence;
            this.f1313l = message;
            this.f13161 = drawable;
        } else if (i == -2) {
            this.iIlLiL = charSequence;
            this.I11li1 = message;
            this.f1312lL = drawable;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.LlLI1 = charSequence;
            this.f1307llL1ii = message;
            this.f1306lIlii = drawable;
        }
    }

    public final void ILil(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2201ILl(Drawable drawable) {
        this.LL1IL = drawable;
        this.f1305lIII = 0;
        ImageView imageView = this.f1294L111;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1294L111.setImageDrawable(drawable);
            }
        }
    }

    public void Ilil() {
        this.f3856ILil.setContentView(m2210il());
        m2212l();
    }

    /* renamed from: I丨L, reason: contains not printable characters */
    public ListView m2202IL() {
        return this.f1301iILLL1;
    }

    /* renamed from: I丨iL, reason: contains not printable characters */
    public boolean m2203IiL(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1300LlLLL;
        return nestedScrollView != null && nestedScrollView.ILL(keyEvent);
    }

    public void Lil(CharSequence charSequence) {
        this.f1308lLi1LL = charSequence;
        TextView textView = this.f1314;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void LlLI1(ViewGroup viewGroup, View view, int i, int i2) {
        View viewFindViewById = this.f3854I1I.findViewById(ILil.ILil.iILLL1.scrollIndicatorUp);
        View viewFindViewById2 = this.f3854I1I.findViewById(ILil.ILil.iILLL1.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT >= 23) {
            iIlLiL.ILI1Ll(view, i, i2);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        if (viewFindViewById != null && (i & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 != null && (i & 2) == 0) {
            viewGroup.removeView(viewFindViewById2);
            viewFindViewById2 = null;
        }
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (this.f1308lLi1LL != null) {
            this.f1300LlLLL.setOnScrollChangeListener(new ILil(this, viewFindViewById, viewFindViewById2));
            this.f1300LlLLL.post(new I1I(viewFindViewById, viewFindViewById2));
            return;
        }
        ListView listView = this.f1301iILLL1;
        if (listView != null) {
            listView.setOnScrollListener(new IL(this, viewFindViewById, viewFindViewById2));
            this.f1301iILLL1.post(new lLi1LL(viewFindViewById, viewFindViewById2));
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* renamed from: Ll丨1, reason: contains not printable characters */
    public void m2204Ll1(View view) {
        this.llI = view;
    }

    /* renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ViewGroup m2205L11I(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void iIi1(View view) {
        this.f1292IiL = view;
        this.f1299L11I = 0;
        this.f1289ILl = false;
    }

    public void iIlLiL(View view, int i, int i2, int i3, int i4) {
        this.f1292IiL = view;
        this.f1299L11I = 0;
        this.f1289ILl = true;
        this.f1311il = i;
        this.ILL = i2;
        this.f1297Ll1 = i3;
        this.f1304lIiI = i4;
    }

    /* renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2206iILLL1(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1300LlLLL;
        return nestedScrollView != null && nestedScrollView.ILL(keyEvent);
    }

    /* renamed from: lIi丨I, reason: contains not printable characters */
    public void m2207lIiI(int i) {
        this.LL1IL = null;
        this.f1305lIII = i;
        ImageView imageView = this.f1294L111;
        if (imageView != null) {
            if (i == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1294L111.setImageResource(this.f1305lIII);
            }
        }
    }

    /* renamed from: lI丨lii, reason: contains not printable characters */
    public void m2208lIlii(int i) {
        this.f1292IiL = null;
        this.f1299L11I = i;
        this.f1289ILl = false;
    }

    public final void llliI(ViewGroup viewGroup) {
        if (this.llI != null) {
            viewGroup.addView(this.llI, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f3854I1I.findViewById(ILil.ILil.iILLL1.title_template).setVisibility(8);
            return;
        }
        this.f1294L111 = (ImageView) this.f3854I1I.findViewById(R.id.icon);
        if (!(!TextUtils.isEmpty(this.f3857Ilil)) || !this.f1296LlIl) {
            this.f3854I1I.findViewById(ILil.ILil.iILLL1.title_template).setVisibility(8);
            this.f1294L111.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f3854I1I.findViewById(ILil.ILil.iILLL1.alertTitle);
        this.f1315LLlI1 = textView;
        textView.setText(this.f3857Ilil);
        int i = this.f1305lIII;
        if (i != 0) {
            this.f1294L111.setImageResource(i);
            return;
        }
        Drawable drawable = this.LL1IL;
        if (drawable != null) {
            this.f1294L111.setImageDrawable(drawable);
        } else {
            this.f1315LLlI1.setPadding(this.f1294L111.getPaddingLeft(), this.f1294L111.getPaddingTop(), this.f1294L111.getPaddingRight(), this.f1294L111.getPaddingBottom());
            this.f1294L111.setVisibility(8);
        }
    }

    /* renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2209llL1ii(CharSequence charSequence) {
        this.f3857Ilil = charSequence;
        TextView textView = this.f1315LLlI1;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: 丨il, reason: contains not printable characters */
    public final int m2210il() {
        int i = this.f1290IIi;
        return i == 0 ? this.f1310iILLl : this.f1288IIiI == 1 ? i : this.f1310iILLl;
    }

    /* renamed from: 丨lL, reason: contains not printable characters */
    public final void m2211lL(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f3854I1I.findViewById(ILil.ILil.iILLL1.scrollView);
        this.f1300LlLLL = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f1300LlLLL.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f1314 = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f1308lLi1LL;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f1300LlLLL.removeView(this.f1314);
        if (this.f1301iILLL1 == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f1300LlLLL.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f1300LlLLL);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f1301iILLL1, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: 丨l丨, reason: contains not printable characters */
    public final void m2212l() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f3854I1I.findViewById(ILil.ILil.iILLL1.parentPanel);
        int i = ILil.ILil.iILLL1.topPanel;
        View viewFindViewById4 = viewFindViewById3.findViewById(i);
        int i2 = ILil.ILil.iILLL1.contentPanel;
        View viewFindViewById5 = viewFindViewById3.findViewById(i2);
        int i3 = ILil.ILil.iILLL1.buttonPanel;
        View viewFindViewById6 = viewFindViewById3.findViewById(i3);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(ILil.ILil.iILLL1.customPanel);
        I11L(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i);
        View viewFindViewById8 = viewGroup.findViewById(i2);
        View viewFindViewById9 = viewGroup.findViewById(i3);
        ViewGroup viewGroupM2205L11I = m2205L11I(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM2205L11I2 = m2205L11I(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM2205L11I3 = m2205L11I(viewFindViewById9, viewFindViewById6);
        m2211lL(viewGroupM2205L11I2);
        I11li1(viewGroupM2205L11I3);
        llliI(viewGroupM2205L11I);
        boolean z = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        boolean z2 = (viewGroupM2205L11I == null || viewGroupM2205L11I.getVisibility() == 8) ? 0 : 1;
        boolean z3 = (viewGroupM2205L11I3 == null || viewGroupM2205L11I3.getVisibility() == 8) ? false : true;
        if (!z3 && viewGroupM2205L11I2 != null && (viewFindViewById2 = viewGroupM2205L11I2.findViewById(ILil.ILil.iILLL1.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z2 != 0) {
            NestedScrollView nestedScrollView = this.f1300LlLLL;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f1308lLi1LL == null && this.f1301iILLL1 == null) ? null : viewGroupM2205L11I.findViewById(ILil.ILil.iILLL1.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM2205L11I2 != null && (viewFindViewById = viewGroupM2205L11I2.findViewById(ILil.ILil.iILLL1.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f1301iILLL1;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).IL1Iii(z2, z3);
        }
        if (!z) {
            View view = this.f1301iILLL1;
            if (view == null) {
                view = this.f1300LlLLL;
            }
            if (view != null) {
                LlLI1(viewGroupM2205L11I2, view, z2 | (z3 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f1301iILLL1;
        if (listView2 == null || (listAdapter = this.f1303l1IIi1) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i4 = this.f1298L1l;
        if (i4 > -1) {
            listView2.setItemChecked(i4, true);
            listView2.setSelection(i4);
        }
    }
}
