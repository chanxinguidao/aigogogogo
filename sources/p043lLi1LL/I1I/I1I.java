package p043lLi1LL.I1I;

import p043lLi1LL.I1I.p046Ll1.C0161il;
import p043lLi1LL.I1I.p046Ll1.L11I;
import p043lLi1LL.I1I.p046Ll1.iILLL1;
import p043lLi1LL.I1I.p049lIiI.IL1Iii;
import p043lLi1LL.I1I.p049lIiI.InterfaceC0162il;
import p043lLi1LL.I1I.p049lIiI.lLi1LL;

/* compiled from: WebSocketAdapter.java */
/* loaded from: classes.dex */
public abstract class I1I implements lLi1LL {
    private L11I pingFrame;

    @Override // p043lLi1LL.I1I.lLi1LL
    public L11I onPreparePing(ILil iLil) {
        if (this.pingFrame == null) {
            this.pingFrame = new L11I();
        }
        return this.pingFrame;
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketHandshakeReceivedAsClient(ILil iLil, IL1Iii iL1Iii, p043lLi1LL.I1I.p049lIiI.L11I l11i) throws p043lLi1LL.I1I.p050il.I1I {
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public InterfaceC0162il onWebsocketHandshakeReceivedAsServer(ILil iLil, p043lLi1LL.I1I.p045IiL.IL1Iii iL1Iii, IL1Iii iL1Iii2) throws p043lLi1LL.I1I.p050il.I1I {
        return new lLi1LL();
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketHandshakeSentAsClient(ILil iLil, IL1Iii iL1Iii) throws p043lLi1LL.I1I.p050il.I1I {
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketPing(ILil iLil, iILLL1 iilll1) {
        iLil.sendFrame(new C0161il((L11I) iilll1));
    }

    @Override // p043lLi1LL.I1I.lLi1LL
    public void onWebsocketPong(ILil iLil, iILLL1 iilll1) {
    }
}
