package p043lLi1LL.I1I;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import p043lLi1LL.I1I.p046Ll1.L11I;
import p043lLi1LL.I1I.p049lIiI.IL1Iii;
import p043lLi1LL.I1I.p049lIiI.InterfaceC0162il;
import p043lLi1LL.I1I.p049lIiI.iILLL1;
import p043lLi1LL.I1I.p050il.I1I;

/* compiled from: WebSocketListener.java */
/* renamed from: l丨Li1LL.I1I.l丨Li1LL, reason: invalid class name */
/* loaded from: classes.dex */
public interface lLi1LL {
    InetSocketAddress getLocalSocketAddress(ILil iLil);

    InetSocketAddress getRemoteSocketAddress(ILil iLil);

    L11I onPreparePing(ILil iLil);

    void onWebsocketClose(ILil iLil, int i, String str, boolean z);

    void onWebsocketCloseInitiated(ILil iLil, int i, String str);

    void onWebsocketClosing(ILil iLil, int i, String str, boolean z);

    void onWebsocketError(ILil iLil, Exception exc);

    void onWebsocketHandshakeReceivedAsClient(ILil iLil, IL1Iii iL1Iii, p043lLi1LL.I1I.p049lIiI.L11I l11i) throws I1I;

    InterfaceC0162il onWebsocketHandshakeReceivedAsServer(ILil iLil, p043lLi1LL.I1I.p045IiL.IL1Iii iL1Iii, IL1Iii iL1Iii2) throws I1I;

    void onWebsocketHandshakeSentAsClient(ILil iLil, IL1Iii iL1Iii) throws I1I;

    void onWebsocketMessage(ILil iLil, String str);

    void onWebsocketMessage(ILil iLil, ByteBuffer byteBuffer);

    void onWebsocketOpen(ILil iLil, iILLL1 iilll1);

    void onWebsocketPing(ILil iLil, p043lLi1LL.I1I.p046Ll1.iILLL1 iilll1);

    void onWebsocketPong(ILil iLil, p043lLi1LL.I1I.p046Ll1.iILLL1 iilll1);

    void onWriteDemand(ILil iLil);
}
