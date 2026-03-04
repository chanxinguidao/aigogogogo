package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* loaded from: classes.dex */
public class TbsHandlerThread extends HandlerThread {
    private static TbsHandlerThread a;

    public TbsHandlerThread(String str) {
        super(str);
    }

    public static synchronized TbsHandlerThread getInstance() {
        if (a == null) {
            TbsHandlerThread tbsHandlerThread = new TbsHandlerThread("TbsHandlerThread");
            a = tbsHandlerThread;
            tbsHandlerThread.start();
        }
        return a;
    }
}
