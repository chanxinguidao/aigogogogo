package com.tencent.smtt.utils;

import android.content.Context;
import com.google.android.flexbox.BuildConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class r {
    private static r a;
    private boolean c = false;
    private Map<String, Long> b = new HashMap();

    private r() {
    }

    public static r a() {
        if (a == null) {
            synchronized (TbsLogReport.class) {
                if (a == null) {
                    a = new r();
                }
            }
        }
        return a;
    }

    private boolean a(long j) {
        return j <= 100000 && j > 0;
    }

    private long b(String str) {
        Long l = this.b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public void a(Context context) {
        if (this.c) {
            return;
        }
        TbsLog.i("TbsTimeRecorder", b());
        this.c = true;
        TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
        tbsLogReport.eventReport(TbsLogReport.EventType.TYPE_CORE_LOAD_PERFORMANCE, tbsLogReport.tbsLogInfo());
    }

    public void a(String str) {
        this.b.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public String b() {
        long jB = b("init_tbs_end") - b("init_tbs_Start");
        long jB2 = b("preinit_finish") - b("preinit_start");
        long jB3 = b("create_webview_end") - b("create_webview_start");
        long jB4 = b("core_load_end") - b("core_load_start");
        StringBuilder sb = new StringBuilder();
        sb.append(BuildConfig.FLAVOR);
        sb.append("initX5Environment: ");
        if (!a(jB)) {
            jB = -1;
        }
        sb.append(jB);
        sb.append(",");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append("preInit: ");
        if (!a(jB2)) {
            jB2 = -1;
        }
        sb2.append(jB2);
        sb2.append(",");
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string2);
        sb3.append("webview: ");
        if (!a(jB3)) {
            jB3 = -1;
        }
        sb3.append(jB3);
        sb3.append(",");
        String string3 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(string3);
        sb4.append("coreLoadCost: ");
        if (!a(jB4)) {
            jB4 = -1;
        }
        sb4.append(jB4);
        return sb4.toString();
    }
}
