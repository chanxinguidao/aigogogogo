package javax.mail;

import java.net.UnknownHostException;
import java.util.Vector;
import javax.mail.event.ConnectionEvent;
import javax.mail.event.ConnectionListener;
import javax.mail.event.MailEvent;

/* loaded from: classes.dex */
public abstract class Service {
    public boolean debug;
    private EventQueue q;
    public Session session;
    public URLName url;
    private boolean connected = false;
    private Vector connectionListeners = null;
    private Object qLock = new Object();

    public static class TerminatorEvent extends MailEvent {
        private static final long serialVersionUID = 5542172141759168416L;

        public TerminatorEvent() {
            super(new Object());
        }

        @Override // javax.mail.event.MailEvent
        public void dispatch(Object obj) {
            Thread.currentThread().interrupt();
        }
    }

    public Service(Session session, URLName uRLName) {
        this.url = null;
        this.debug = false;
        this.session = session;
        this.url = uRLName;
        this.debug = session.getDebug();
    }

    private void terminateQueue() {
        synchronized (this.qLock) {
            if (this.q != null) {
                Vector vector = new Vector();
                vector.setSize(1);
                this.q.enqueue(new TerminatorEvent(), vector);
                this.q = null;
            }
        }
    }

    public synchronized void addConnectionListener(ConnectionListener connectionListener) {
        if (this.connectionListeners == null) {
            this.connectionListeners = new Vector();
        }
        this.connectionListeners.addElement(connectionListener);
    }

    public synchronized void close() throws MessagingException {
        setConnected(false);
        notifyConnectionListeners(3);
    }

    public void connect() throws MessagingException {
        connect(null, null, null);
    }

    public void finalize() throws Throwable {
        super.finalize();
        terminateQueue();
    }

    public synchronized URLName getURLName() {
        URLName uRLName = this.url;
        if (uRLName == null || (uRLName.getPassword() == null && this.url.getFile() == null)) {
            return this.url;
        }
        return new URLName(this.url.getProtocol(), this.url.getHost(), this.url.getPort(), null, this.url.getUsername(), null);
    }

    public synchronized boolean isConnected() {
        return this.connected;
    }

    public synchronized void notifyConnectionListeners(int i) {
        if (this.connectionListeners != null) {
            queueEvent(new ConnectionEvent(this, i), this.connectionListeners);
        }
        if (i == 3) {
            terminateQueue();
        }
    }

    public boolean protocolConnect(String str, int i, String str2, String str3) throws MessagingException {
        return false;
    }

    public void queueEvent(MailEvent mailEvent, Vector vector) {
        synchronized (this.qLock) {
            if (this.q == null) {
                this.q = new EventQueue();
            }
        }
        this.q.enqueue(mailEvent, (Vector) vector.clone());
    }

    public synchronized void removeConnectionListener(ConnectionListener connectionListener) {
        Vector vector = this.connectionListeners;
        if (vector != null) {
            vector.removeElement(connectionListener);
        }
    }

    public synchronized void setConnected(boolean z) {
        this.connected = z;
    }

    public synchronized void setURLName(URLName uRLName) {
        this.url = uRLName;
    }

    public String toString() {
        URLName uRLName = getURLName();
        return uRLName != null ? uRLName.toString() : super.toString();
    }

    public void connect(String str, String str2, String str3) throws MessagingException, UnknownHostException {
        connect(str, -1, str2, str3);
    }

    public void connect(String str, String str2) throws MessagingException, UnknownHostException {
        connect(null, str, str2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:6|(7:8|(1:10)(1:11)|12|(1:14)(1:15)|(3:17|(1:19)(1:24)|25)(2:(0)(1:23)|25)|83|85)(1:26)|(2:(1:29)|(1:31))|(1:33)|(1:35)|36|(2:91|38)|44|(1:57)(2:48|(1:(1:51)(2:52|(1:54)))(6:56|88|59|60|(5:86|64|65|67|(1:69))|(1:(1:72)(2:73|74))(4:75|(1:77)|78|79)))|58|88|59|60|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011d, code lost:
    
        r16 = r0;
        r0 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[PHI: r0
  0x0051: PHI (r0v24 java.lang.String) = (r0v0 java.lang.String), (r0v0 java.lang.String), (r0v27 java.lang.String) binds: [B:20:0x003c, B:22:0x0048, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014c A[Catch: all -> 0x017b, TryCatch #2 {, blocks: (B:4:0x0005, B:6:0x000b, B:8:0x000f, B:10:0x0015, B:14:0x0023, B:17:0x002d, B:19:0x0035, B:25:0x0053, B:29:0x006b, B:31:0x0086, B:33:0x00a1, B:35:0x00ab, B:38:0x00b6, B:46:0x00cf, B:48:0x00d3, B:51:0x00f5, B:59:0x0115, B:64:0x0122, B:67:0x0129, B:69:0x0135, B:72:0x0145, B:73:0x0146, B:74:0x014b, B:75:0x014c, B:77:0x015d, B:78:0x016b, B:52:0x00fe, B:54:0x0108, B:41:0x00be, B:43:0x00c2, B:21:0x003e, B:23:0x004a, B:81:0x0173, B:82:0x017a), top: B:90:0x0005, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void connect(java.lang.String r18, int r19, java.lang.String r20, java.lang.String r21) throws javax.mail.MessagingException, java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.Service.connect(java.lang.String, int, java.lang.String, java.lang.String):void");
    }
}
