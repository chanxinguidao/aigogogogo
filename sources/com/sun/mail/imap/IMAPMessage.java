package com.sun.mail.imap;

import com.sun.mail.iap.CommandFailedException;
import com.sun.mail.iap.ConnectionException;
import com.sun.mail.iap.ProtocolException;
import com.sun.mail.iap.Response;
import com.sun.mail.imap.IMAPFolder;
import com.sun.mail.imap.Utility;
import com.sun.mail.imap.protocol.BODY;
import com.sun.mail.imap.protocol.BODYSTRUCTURE;
import com.sun.mail.imap.protocol.ENVELOPE;
import com.sun.mail.imap.protocol.FetchResponse;
import com.sun.mail.imap.protocol.IMAPProtocol;
import com.sun.mail.imap.protocol.INTERNALDATE;
import com.sun.mail.imap.protocol.Item;
import com.sun.mail.imap.protocol.MessageSet;
import com.sun.mail.imap.protocol.RFC822DATA;
import com.sun.mail.imap.protocol.RFC822SIZE;
import com.sun.mail.imap.protocol.UID;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Vector;
import javax.activation.DataHandler;
import javax.mail.Address;
import javax.mail.FetchProfile;
import javax.mail.Flags;
import javax.mail.FolderClosedException;
import javax.mail.Header;
import javax.mail.IllegalWriteException;
import javax.mail.Message;
import javax.mail.MessageRemovedException;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.UIDFolder;
import javax.mail.internet.ContentType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.InternetHeaders;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeUtility;
import javax.mail.internet.ParameterList;
import okhttp3.internal.cache.DiskLruCache;

/* loaded from: classes.dex */
public class IMAPMessage extends MimeMessage {
    private static String EnvelopeCmd = "ENVELOPE INTERNALDATE RFC822.SIZE";
    public BODYSTRUCTURE bs;
    private String description;
    public ENVELOPE envelope;
    private boolean headersLoaded;
    private Hashtable loadedHeaders;
    private boolean peek;
    private Date receivedDate;
    public String sectionId;
    private int seqnum;
    private int size;
    private String subject;
    private String type;
    private long uid;

    public IMAPMessage(IMAPFolder iMAPFolder, int i, int i2) {
        super(iMAPFolder, i);
        this.size = -1;
        this.uid = -1L;
        this.headersLoaded = false;
        this.seqnum = i2;
        this.flags = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BODYSTRUCTURE _getBodyStructure() {
        return this.bs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ENVELOPE _getEnvelope() {
        return this.envelope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Flags _getFlags() {
        return this.flags;
    }

    private InternetAddress[] aaclone(InternetAddress[] internetAddressArr) {
        if (internetAddressArr == null) {
            return null;
        }
        return (InternetAddress[]) internetAddressArr.clone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean areHeadersLoaded() {
        return this.headersLoaded;
    }

    private static String craftHeaderCmd(IMAPProtocol iMAPProtocol, String[] strArr) {
        StringBuffer stringBuffer = iMAPProtocol.isREV1() ? new StringBuffer("BODY.PEEK[HEADER.FIELDS (") : new StringBuffer("RFC822.HEADER.LINES (");
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(" ");
            }
            stringBuffer.append(strArr[i]);
        }
        if (iMAPProtocol.isREV1()) {
            stringBuffer.append(")]");
        } else {
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }

    public static void fetch(IMAPFolder iMAPFolder, Message[] messageArr, FetchProfile fetchProfile) throws MessagingException {
        boolean z;
        boolean z2;
        String[] headerNames;
        int i;
        FetchResponse fetchResponse;
        StringBuffer stringBuffer = new StringBuffer();
        if (fetchProfile.contains(FetchProfile.Item.ENVELOPE)) {
            stringBuffer.append(EnvelopeCmd);
            z = false;
        } else {
            z = true;
        }
        if (fetchProfile.contains(FetchProfile.Item.FLAGS)) {
            stringBuffer.append(z ? "FLAGS" : " FLAGS");
            z = false;
        }
        if (fetchProfile.contains(FetchProfile.Item.CONTENT_INFO)) {
            stringBuffer.append(z ? "BODYSTRUCTURE" : " BODYSTRUCTURE");
            z = false;
        }
        if (fetchProfile.contains(UIDFolder.FetchProfileItem.UID)) {
            stringBuffer.append(z ? "UID" : " UID");
            z = false;
        }
        if (fetchProfile.contains(IMAPFolder.FetchProfileItem.HEADERS)) {
            if (iMAPFolder.protocol.isREV1()) {
                stringBuffer.append(z ? "BODY.PEEK[HEADER]" : " BODY.PEEK[HEADER]");
            } else {
                stringBuffer.append(z ? "RFC822.HEADER" : " RFC822.HEADER");
            }
            z = false;
            z2 = true;
        } else {
            z2 = false;
        }
        if (fetchProfile.contains(IMAPFolder.FetchProfileItem.SIZE)) {
            stringBuffer.append(z ? "RFC822.SIZE" : " RFC822.SIZE");
            z = false;
        }
        Response[] responseArrFetch = null;
        if (z2) {
            headerNames = null;
        } else {
            headerNames = fetchProfile.getHeaderNames();
            if (headerNames.length > 0) {
                if (!z) {
                    stringBuffer.append(" ");
                }
                stringBuffer.append(craftHeaderCmd(iMAPFolder.protocol, headerNames));
            }
        }
        Utility.Condition condition = new Utility.Condition(fetchProfile) { // from class: com.sun.mail.imap.IMAPMessage.1FetchProfileCondition
            private String[] hdrs;
            private boolean needBodyStructure;
            private boolean needEnvelope;
            private boolean needFlags;
            private boolean needHeaders;
            private boolean needSize;
            private boolean needUID;

            {
                this.needEnvelope = false;
                this.needFlags = false;
                this.needBodyStructure = false;
                this.needUID = false;
                this.needHeaders = false;
                this.needSize = false;
                this.hdrs = null;
                if (fetchProfile.contains(FetchProfile.Item.ENVELOPE)) {
                    this.needEnvelope = true;
                }
                if (fetchProfile.contains(FetchProfile.Item.FLAGS)) {
                    this.needFlags = true;
                }
                if (fetchProfile.contains(FetchProfile.Item.CONTENT_INFO)) {
                    this.needBodyStructure = true;
                }
                if (fetchProfile.contains(UIDFolder.FetchProfileItem.UID)) {
                    this.needUID = true;
                }
                if (fetchProfile.contains(IMAPFolder.FetchProfileItem.HEADERS)) {
                    this.needHeaders = true;
                }
                if (fetchProfile.contains(IMAPFolder.FetchProfileItem.SIZE)) {
                    this.needSize = true;
                }
                this.hdrs = fetchProfile.getHeaderNames();
            }

            @Override // com.sun.mail.imap.Utility.Condition
            public boolean test(IMAPMessage iMAPMessage) {
                if (this.needEnvelope && iMAPMessage._getEnvelope() == null) {
                    return true;
                }
                if (this.needFlags && iMAPMessage._getFlags() == null) {
                    return true;
                }
                if (this.needBodyStructure && iMAPMessage._getBodyStructure() == null) {
                    return true;
                }
                if (this.needUID && iMAPMessage.getUID() == -1) {
                    return true;
                }
                if (this.needHeaders && !iMAPMessage.areHeadersLoaded()) {
                    return true;
                }
                if (this.needSize && iMAPMessage.size == -1) {
                    return true;
                }
                int i2 = 0;
                while (true) {
                    String[] strArr = this.hdrs;
                    if (i2 >= strArr.length) {
                        return false;
                    }
                    if (!iMAPMessage.isHeaderLoaded(strArr[i2])) {
                        return true;
                    }
                    i2++;
                }
            }
        };
        synchronized (iMAPFolder.messageCacheLock) {
            MessageSet[] messageSet = Utility.toMessageSet(messageArr, condition);
            if (messageSet == null) {
                return;
            }
            Vector vector = new Vector();
            try {
                try {
                    responseArrFetch = iMAPFolder.protocol.fetch(messageSet, stringBuffer.toString());
                } catch (CommandFailedException unused) {
                } catch (ConnectionException e) {
                    throw new FolderClosedException(iMAPFolder, e.getMessage());
                }
                if (responseArrFetch == null) {
                    return;
                }
                int i2 = 0;
                while (i2 < responseArrFetch.length) {
                    if (responseArrFetch[i2] != null) {
                        if (responseArrFetch[i2] instanceof FetchResponse) {
                            FetchResponse fetchResponse2 = (FetchResponse) responseArrFetch[i2];
                            IMAPMessage messageBySeqNumber = iMAPFolder.getMessageBySeqNumber(fetchResponse2.getNumber());
                            int itemCount = fetchResponse2.getItemCount();
                            int i3 = 0;
                            boolean z3 = false;
                            while (i3 < itemCount) {
                                Object item = fetchResponse2.getItem(i3);
                                if (item instanceof Flags) {
                                    if (fetchProfile.contains(FetchProfile.Item.FLAGS) && messageBySeqNumber != null) {
                                        messageBySeqNumber.flags = (Flags) item;
                                        i = i2;
                                        fetchResponse = fetchResponse2;
                                    }
                                    i = i2;
                                    fetchResponse = fetchResponse2;
                                    z3 = true;
                                    i3++;
                                    i2 = i;
                                    fetchResponse2 = fetchResponse;
                                } else {
                                    if (item instanceof ENVELOPE) {
                                        messageBySeqNumber.envelope = (ENVELOPE) item;
                                    } else if (item instanceof INTERNALDATE) {
                                        messageBySeqNumber.receivedDate = ((INTERNALDATE) item).getDate();
                                    } else if (item instanceof RFC822SIZE) {
                                        messageBySeqNumber.size = ((RFC822SIZE) item).size;
                                    } else if (item instanceof BODYSTRUCTURE) {
                                        messageBySeqNumber.bs = (BODYSTRUCTURE) item;
                                    } else if (item instanceof UID) {
                                        UID uid = (UID) item;
                                        messageBySeqNumber.uid = uid.uid;
                                        if (iMAPFolder.uidTable == null) {
                                            iMAPFolder.uidTable = new Hashtable();
                                        }
                                        i = i2;
                                        fetchResponse = fetchResponse2;
                                        iMAPFolder.uidTable.put(new Long(uid.uid), messageBySeqNumber);
                                    } else {
                                        i = i2;
                                        fetchResponse = fetchResponse2;
                                        if ((item instanceof RFC822DATA) || (item instanceof BODY)) {
                                            ByteArrayInputStream byteArrayInputStream = item instanceof RFC822DATA ? ((RFC822DATA) item).getByteArrayInputStream() : ((BODY) item).getByteArrayInputStream();
                                            InternetHeaders internetHeaders = new InternetHeaders();
                                            internetHeaders.load(byteArrayInputStream);
                                            if (messageBySeqNumber.headers == null || z2) {
                                                messageBySeqNumber.headers = internetHeaders;
                                            } else {
                                                Enumeration allHeaders = internetHeaders.getAllHeaders();
                                                while (allHeaders.hasMoreElements()) {
                                                    Header header = (Header) allHeaders.nextElement();
                                                    if (!messageBySeqNumber.isHeaderLoaded(header.getName())) {
                                                        messageBySeqNumber.headers.addHeader(header.getName(), header.getValue());
                                                    }
                                                }
                                            }
                                            if (z2) {
                                                messageBySeqNumber.setHeadersLoaded(true);
                                            } else {
                                                for (String str : headerNames) {
                                                    messageBySeqNumber.setHeaderLoaded(str);
                                                }
                                            }
                                        }
                                        i3++;
                                        i2 = i;
                                        fetchResponse2 = fetchResponse;
                                    }
                                    i = i2;
                                    fetchResponse = fetchResponse2;
                                }
                                i3++;
                                i2 = i;
                                fetchResponse2 = fetchResponse;
                            }
                            if (z3) {
                                vector.addElement(fetchResponse2);
                            }
                        } else {
                            vector.addElement(responseArrFetch[i2]);
                        }
                    }
                    i2++;
                }
                int size = vector.size();
                if (size != 0) {
                    Response[] responseArr = new Response[size];
                    vector.copyInto(responseArr);
                    iMAPFolder.handleResponses(responseArr);
                }
            } catch (ProtocolException e2) {
                throw new MessagingException(e2.getMessage(), e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean isHeaderLoaded(String str) {
        if (this.headersLoaded) {
            return true;
        }
        Hashtable hashtable = this.loadedHeaders;
        return hashtable != null ? hashtable.containsKey(str.toUpperCase(Locale.ENGLISH)) : false;
    }

    private synchronized void loadBODYSTRUCTURE() throws MessagingException {
        if (this.bs != null) {
            return;
        }
        synchronized (getMessageCacheLock()) {
            try {
                try {
                    IMAPProtocol protocol = getProtocol();
                    checkExpunged();
                    BODYSTRUCTURE bodystructureFetchBodyStructure = protocol.fetchBodyStructure(getSequenceNumber());
                    this.bs = bodystructureFetchBodyStructure;
                    if (bodystructureFetchBodyStructure == null) {
                        forceCheckExpunged();
                        throw new MessagingException("Unable to load BODYSTRUCTURE");
                    }
                } catch (ConnectionException e) {
                    throw new FolderClosedException(this.folder, e.getMessage());
                } catch (ProtocolException e2) {
                    forceCheckExpunged();
                    throw new MessagingException(e2.getMessage(), e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void loadEnvelope() throws MessagingException {
        if (this.envelope != null) {
            return;
        }
        synchronized (getMessageCacheLock()) {
            try {
                IMAPProtocol protocol = getProtocol();
                checkExpunged();
                int sequenceNumber = getSequenceNumber();
                Response[] responseArrFetch = protocol.fetch(sequenceNumber, EnvelopeCmd);
                for (int i = 0; i < responseArrFetch.length; i++) {
                    if (responseArrFetch[i] != null && (responseArrFetch[i] instanceof FetchResponse) && ((FetchResponse) responseArrFetch[i]).getNumber() == sequenceNumber) {
                        FetchResponse fetchResponse = (FetchResponse) responseArrFetch[i];
                        int itemCount = fetchResponse.getItemCount();
                        for (int i2 = 0; i2 < itemCount; i2++) {
                            Item item = fetchResponse.getItem(i2);
                            if (item instanceof ENVELOPE) {
                                this.envelope = (ENVELOPE) item;
                            } else if (item instanceof INTERNALDATE) {
                                this.receivedDate = ((INTERNALDATE) item).getDate();
                            } else if (item instanceof RFC822SIZE) {
                                this.size = ((RFC822SIZE) item).size;
                            }
                        }
                    }
                }
                protocol.notifyResponseHandlers(responseArrFetch);
                protocol.handleResult(responseArrFetch[responseArrFetch.length - 1]);
            } catch (ConnectionException e) {
                throw new FolderClosedException(this.folder, e.getMessage());
            } catch (ProtocolException e2) {
                forceCheckExpunged();
                throw new MessagingException(e2.getMessage(), e2);
            }
        }
        if (this.envelope == null) {
            throw new MessagingException("Failed to load IMAP envelope");
        }
    }

    private synchronized void loadFlags() throws MessagingException {
        if (this.flags != null) {
            return;
        }
        synchronized (getMessageCacheLock()) {
            try {
                try {
                    IMAPProtocol protocol = getProtocol();
                    checkExpunged();
                    this.flags = protocol.fetchFlags(getSequenceNumber());
                } catch (ProtocolException e) {
                    forceCheckExpunged();
                    throw new MessagingException(e.getMessage(), e);
                }
            } catch (ConnectionException e2) {
                throw new FolderClosedException(this.folder, e2.getMessage());
            }
        }
    }

    private synchronized void loadHeaders() throws MessagingException {
        if (this.headersLoaded) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = null;
        synchronized (getMessageCacheLock()) {
            try {
                IMAPProtocol protocol = getProtocol();
                checkExpunged();
                if (protocol.isREV1()) {
                    BODY bodyPeekBody = protocol.peekBody(getSequenceNumber(), toSection("HEADER"));
                    if (bodyPeekBody != null) {
                        byteArrayInputStream = bodyPeekBody.getByteArrayInputStream();
                    }
                } else {
                    RFC822DATA rfc822dataFetchRFC822 = protocol.fetchRFC822(getSequenceNumber(), "HEADER");
                    if (rfc822dataFetchRFC822 != null) {
                        byteArrayInputStream = rfc822dataFetchRFC822.getByteArrayInputStream();
                    }
                }
            } catch (ConnectionException e) {
                throw new FolderClosedException(this.folder, e.getMessage());
            } catch (ProtocolException e2) {
                forceCheckExpunged();
                throw new MessagingException(e2.getMessage(), e2);
            }
        }
        if (byteArrayInputStream == null) {
            throw new MessagingException("Cannot load header");
        }
        this.headers = new InternetHeaders(byteArrayInputStream);
        this.headersLoaded = true;
    }

    private synchronized void setHeaderLoaded(String str) {
        if (this.loadedHeaders == null) {
            this.loadedHeaders = new Hashtable(1);
        }
        this.loadedHeaders.put(str.toUpperCase(Locale.ENGLISH), str);
    }

    private synchronized void setHeadersLoaded(boolean z) {
        this.headersLoaded = z;
    }

    private String toSection(String str) {
        String str2 = this.sectionId;
        if (str2 == null) {
            return str;
        }
        return String.valueOf(str2) + "." + str;
    }

    public Session _getSession() {
        return this.session;
    }

    public void _setFlags(Flags flags) {
        this.flags = flags;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void addFrom(Address[] addressArr) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void addHeader(String str, String str2) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public void addHeaderLine(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void addRecipients(Message.RecipientType recipientType, Address[] addressArr) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    public void checkExpunged() throws MessageRemovedException {
        if (this.expunged) {
            throw new MessageRemovedException();
        }
    }

    public void forceCheckExpunged() throws FolderClosedException, MessageRemovedException {
        synchronized (getMessageCacheLock()) {
            try {
                getProtocol().noop();
            } catch (ConnectionException e) {
                throw new FolderClosedException(this.folder, e.getMessage());
            } catch (ProtocolException unused) {
            }
        }
        if (this.expunged) {
            throw new MessageRemovedException();
        }
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public Enumeration getAllHeaderLines() throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getAllHeaderLines();
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public Enumeration getAllHeaders() throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getAllHeaders();
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public String getContentID() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        return this.bs.id;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public String[] getContentLanguage() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        String[] strArr = this.bs.language;
        if (strArr != null) {
            return (String[]) strArr.clone();
        }
        return null;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public String getContentMD5() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        return this.bs.md5;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // javax.mail.internet.MimeMessage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.InputStream getContentStream() throws javax.mail.MessagingException {
        /*
            r6 = this;
            boolean r0 = r6.getPeek()
            java.lang.Object r1 = r6.getMessageCacheLock()
            monitor-enter(r1)
            com.sun.mail.imap.protocol.IMAPProtocol r2 = r6.getProtocol()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            r6.checkExpunged()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            boolean r3 = r2.isREV1()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            if (r3 == 0) goto L30
            int r3 = r6.getFetchBlockSize()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            r4 = -1
            if (r3 == r4) goto L30
            com.sun.mail.imap.IMAPInputStream r2 = new com.sun.mail.imap.IMAPInputStream     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            java.lang.String r3 = "TEXT"
            java.lang.String r3 = r6.toSection(r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            com.sun.mail.imap.protocol.BODYSTRUCTURE r5 = r6.bs     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            if (r5 == 0) goto L2b
            int r4 = r5.size     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
        L2b:
            r2.<init>(r6, r3, r4, r0)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            return r2
        L30:
            boolean r3 = r2.isREV1()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            if (r3 == 0) goto L5c
            if (r0 == 0) goto L47
            int r0 = r6.getSequenceNumber()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            java.lang.String r3 = "TEXT"
            java.lang.String r3 = r6.toSection(r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            com.sun.mail.imap.protocol.BODY r0 = r2.peekBody(r0, r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            goto L55
        L47:
            int r0 = r6.getSequenceNumber()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            java.lang.String r3 = "TEXT"
            java.lang.String r3 = r6.toSection(r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            com.sun.mail.imap.protocol.BODY r0 = r2.fetchBody(r0, r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
        L55:
            if (r0 == 0) goto L6d
            java.io.ByteArrayInputStream r0 = r0.getByteArrayInputStream()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            goto L6e
        L5c:
            int r0 = r6.getSequenceNumber()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            java.lang.String r3 = "TEXT"
            com.sun.mail.imap.protocol.RFC822DATA r0 = r2.fetchRFC822(r0, r3)     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            if (r0 == 0) goto L6d
            java.io.ByteArrayInputStream r0 = r0.getByteArrayInputStream()     // Catch: java.lang.Throwable -> L7a com.sun.mail.iap.ProtocolException -> L7c com.sun.mail.iap.ConnectionException -> L8a
            goto L6e
        L6d:
            r0 = 0
        L6e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L72
            return r0
        L72:
            javax.mail.MessagingException r0 = new javax.mail.MessagingException
            java.lang.String r1 = "No content"
            r0.<init>(r1)
            throw r0
        L7a:
            r0 = move-exception
            goto L97
        L7c:
            r0 = move-exception
            r6.forceCheckExpunged()     // Catch: java.lang.Throwable -> L7a
            javax.mail.MessagingException r2 = new javax.mail.MessagingException     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = r0.getMessage()     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L7a
            throw r2     // Catch: java.lang.Throwable -> L7a
        L8a:
            r0 = move-exception
            javax.mail.FolderClosedException r2 = new javax.mail.FolderClosedException     // Catch: java.lang.Throwable -> L7a
            javax.mail.Folder r3 = r6.folder     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L7a
            throw r2     // Catch: java.lang.Throwable -> L7a
        L97:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.imap.IMAPMessage.getContentStream():java.io.InputStream");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public String getContentType() throws MessagingException {
        checkExpunged();
        if (this.type == null) {
            loadBODYSTRUCTURE();
            BODYSTRUCTURE bodystructure = this.bs;
            this.type = new ContentType(bodystructure.type, bodystructure.subtype, bodystructure.cParams).toString();
        }
        return this.type;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public synchronized DataHandler getDataHandler() throws MessagingException {
        String str;
        checkExpunged();
        if (this.dh == null) {
            loadBODYSTRUCTURE();
            if (this.type == null) {
                BODYSTRUCTURE bodystructure = this.bs;
                this.type = new ContentType(bodystructure.type, bodystructure.subtype, bodystructure.cParams).toString();
            }
            if (this.bs.isMulti()) {
                this.dh = new DataHandler(new IMAPMultipartDataSource(this, this.bs.bodies, this.sectionId, this));
            } else if (this.bs.isNested() && isREV1()) {
                BODYSTRUCTURE bodystructure2 = this.bs;
                BODYSTRUCTURE bodystructure3 = bodystructure2.bodies[0];
                ENVELOPE envelope = bodystructure2.envelope;
                String str2 = this.sectionId;
                if (str2 == null) {
                    str = DiskLruCache.VERSION_1;
                } else {
                    str = String.valueOf(str2) + ".1";
                }
                this.dh = new DataHandler(new IMAPNestedMessage(this, bodystructure3, envelope, str), this.type);
            }
        }
        return super.getDataHandler();
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public String getDescription() throws MessagingException {
        checkExpunged();
        String str = this.description;
        if (str != null) {
            return str;
        }
        loadBODYSTRUCTURE();
        String str2 = this.bs.description;
        if (str2 == null) {
            return null;
        }
        try {
            this.description = MimeUtility.decodeText(str2);
        } catch (UnsupportedEncodingException unused) {
            this.description = this.bs.description;
        }
        return this.description;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public String getDisposition() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        return this.bs.disposition;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public String getEncoding() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        return this.bs.encoding;
    }

    public int getFetchBlockSize() {
        return ((IMAPStore) this.folder.getStore()).getFetchBlockSize();
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public String getFileName() throws MessagingException {
        ParameterList parameterList;
        checkExpunged();
        loadBODYSTRUCTURE();
        ParameterList parameterList2 = this.bs.dParams;
        String str = parameterList2 != null ? parameterList2.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME) : null;
        return (str != null || (parameterList = this.bs.cParams) == null) ? str : parameterList.get("name");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public synchronized Flags getFlags() throws MessagingException {
        checkExpunged();
        loadFlags();
        return super.getFlags();
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public Address[] getFrom() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        return aaclone(this.envelope.from);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] getHeader(java.lang.String r7) throws javax.mail.MessagingException {
        /*
            r6 = this;
            r6.checkExpunged()
            boolean r0 = r6.isHeaderLoaded(r7)
            if (r0 == 0) goto L10
            javax.mail.internet.InternetHeaders r0 = r6.headers
            java.lang.String[] r7 = r0.getHeader(r7)
            return r7
        L10:
            java.lang.Object r0 = r6.getMessageCacheLock()
            monitor-enter(r0)
            com.sun.mail.imap.protocol.IMAPProtocol r1 = r6.getProtocol()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            r6.checkExpunged()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            boolean r2 = r1.isREV1()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            r3 = 0
            if (r2 == 0) goto L49
            int r2 = r6.getSequenceNumber()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r5 = "HEADER.FIELDS ("
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            r4.append(r7)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r5 = ")"
            r4.append(r5)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r4 = r6.toSection(r4)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            com.sun.mail.imap.protocol.BODY r1 = r1.peekBody(r2, r4)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            if (r1 == 0) goto L6b
            java.io.ByteArrayInputStream r1 = r1.getByteArrayInputStream()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            goto L6c
        L49:
            int r2 = r6.getSequenceNumber()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r5 = "HEADER.LINES ("
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            r4.append(r7)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r5 = ")"
            r4.append(r5)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            com.sun.mail.imap.protocol.RFC822DATA r1 = r1.fetchRFC822(r2, r4)     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            if (r1 == 0) goto L6b
            java.io.ByteArrayInputStream r1 = r1.getByteArrayInputStream()     // Catch: java.lang.Throwable -> L8a com.sun.mail.iap.ProtocolException -> L8c com.sun.mail.iap.ConnectionException -> L9a
            goto L6c
        L6b:
            r1 = r3
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8a
            if (r1 != 0) goto L70
            return r3
        L70:
            javax.mail.internet.InternetHeaders r0 = r6.headers
            if (r0 != 0) goto L7b
            javax.mail.internet.InternetHeaders r0 = new javax.mail.internet.InternetHeaders
            r0.<init>()
            r6.headers = r0
        L7b:
            javax.mail.internet.InternetHeaders r0 = r6.headers
            r0.load(r1)
            r6.setHeaderLoaded(r7)
            javax.mail.internet.InternetHeaders r0 = r6.headers
            java.lang.String[] r7 = r0.getHeader(r7)
            return r7
        L8a:
            r7 = move-exception
            goto La7
        L8c:
            r7 = move-exception
            r6.forceCheckExpunged()     // Catch: java.lang.Throwable -> L8a
            javax.mail.MessagingException r1 = new javax.mail.MessagingException     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = r7.getMessage()     // Catch: java.lang.Throwable -> L8a
            r1.<init>(r2, r7)     // Catch: java.lang.Throwable -> L8a
            throw r1     // Catch: java.lang.Throwable -> L8a
        L9a:
            r7 = move-exception
            javax.mail.FolderClosedException r1 = new javax.mail.FolderClosedException     // Catch: java.lang.Throwable -> L8a
            javax.mail.Folder r2 = r6.folder     // Catch: java.lang.Throwable -> L8a
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L8a
            r1.<init>(r2, r7)     // Catch: java.lang.Throwable -> L8a
            throw r1     // Catch: java.lang.Throwable -> L8a
        La7:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.imap.IMAPMessage.getHeader(java.lang.String):java.lang.String[]");
    }

    public String getInReplyTo() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        return this.envelope.inReplyTo;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public int getLineCount() throws MessagingException {
        checkExpunged();
        loadBODYSTRUCTURE();
        return this.bs.lines;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public Enumeration getMatchingHeaderLines(String[] strArr) throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getMatchingHeaderLines(strArr);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public Enumeration getMatchingHeaders(String[] strArr) throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getMatchingHeaders(strArr);
    }

    public Object getMessageCacheLock() {
        return ((IMAPFolder) this.folder).messageCacheLock;
    }

    @Override // javax.mail.internet.MimeMessage
    public String getMessageID() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        return this.envelope.messageId;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public Enumeration getNonMatchingHeaderLines(String[] strArr) throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getNonMatchingHeaderLines(strArr);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public Enumeration getNonMatchingHeaders(String[] strArr) throws MessagingException {
        checkExpunged();
        loadHeaders();
        return super.getNonMatchingHeaders(strArr);
    }

    public synchronized boolean getPeek() {
        return this.peek;
    }

    public IMAPProtocol getProtocol() throws ProtocolException, FolderClosedException, InterruptedException {
        ((IMAPFolder) this.folder).waitIfIdle();
        IMAPProtocol iMAPProtocol = ((IMAPFolder) this.folder).protocol;
        if (iMAPProtocol != null) {
            return iMAPProtocol;
        }
        throw new FolderClosedException(this.folder);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public Date getReceivedDate() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        if (this.receivedDate == null) {
            return null;
        }
        return new Date(this.receivedDate.getTime());
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public Address[] getRecipients(Message.RecipientType recipientType) throws MessagingException {
        checkExpunged();
        loadEnvelope();
        return recipientType == Message.RecipientType.TO ? aaclone(this.envelope.to) : recipientType == Message.RecipientType.CC ? aaclone(this.envelope.cc) : recipientType == Message.RecipientType.BCC ? aaclone(this.envelope.bcc) : super.getRecipients(recipientType);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public Address[] getReplyTo() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        return aaclone(this.envelope.replyTo);
    }

    @Override // javax.mail.internet.MimeMessage
    public Address getSender() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        InternetAddress[] internetAddressArr = this.envelope.sender;
        if (internetAddressArr != null) {
            return internetAddressArr[0];
        }
        return null;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public Date getSentDate() throws MessagingException {
        checkExpunged();
        loadEnvelope();
        if (this.envelope.date == null) {
            return null;
        }
        return new Date(this.envelope.date.getTime());
    }

    public int getSequenceNumber() {
        return this.seqnum;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public int getSize() throws MessagingException {
        checkExpunged();
        if (this.size == -1) {
            loadEnvelope();
        }
        return this.size;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public String getSubject() throws MessagingException {
        checkExpunged();
        String str = this.subject;
        if (str != null) {
            return str;
        }
        loadEnvelope();
        String str2 = this.envelope.subject;
        if (str2 == null) {
            return null;
        }
        try {
            this.subject = MimeUtility.decodeText(str2);
        } catch (UnsupportedEncodingException unused) {
            this.subject = this.envelope.subject;
        }
        return this.subject;
    }

    public long getUID() {
        return this.uid;
    }

    public synchronized void invalidateHeaders() {
        this.headersLoaded = false;
        this.loadedHeaders = null;
        this.envelope = null;
        this.bs = null;
        this.receivedDate = null;
        this.size = -1;
        this.type = null;
        this.subject = null;
        this.description = null;
    }

    public boolean isREV1() throws FolderClosedException {
        IMAPProtocol iMAPProtocol = ((IMAPFolder) this.folder).protocol;
        if (iMAPProtocol != null) {
            return iMAPProtocol.isREV1();
        }
        throw new FolderClosedException(this.folder);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public synchronized boolean isSet(Flags.Flag flag) throws MessagingException {
        checkExpunged();
        loadFlags();
        return super.isSet(flag);
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void removeHeader(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage
    public void setContentID(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public void setContentLanguage(String[] strArr) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public void setContentMD5(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void setDataHandler(DataHandler dataHandler) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage
    public void setDescription(String str, String str2) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void setDisposition(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.Message
    public void setExpunged(boolean z) {
        super.setExpunged(z);
        this.seqnum = -1;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void setFileName(String str) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public synchronized void setFlags(Flags flags, boolean z) throws MessagingException {
        synchronized (getMessageCacheLock()) {
            try {
                IMAPProtocol protocol = getProtocol();
                checkExpunged();
                protocol.storeFlags(getSequenceNumber(), flags, z);
            } catch (ConnectionException e) {
                throw new FolderClosedException(this.folder, e.getMessage());
            } catch (ProtocolException e2) {
                throw new MessagingException(e2.getMessage(), e2);
            }
        }
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void setFrom(Address address) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void setHeader(String str, String str2) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.Message
    public void setMessageNumber(int i) {
        super.setMessageNumber(i);
    }

    public synchronized void setPeek(boolean z) {
        this.peek = z;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void setRecipients(Message.RecipientType recipientType, Address[] addressArr) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void setReplyTo(Address[] addressArr) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage
    public void setSender(Address address) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Message
    public void setSentDate(Date date) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    public void setSequenceNumber(int i) {
        this.seqnum = i;
    }

    @Override // javax.mail.internet.MimeMessage
    public void setSubject(String str, String str2) throws MessagingException {
        throw new IllegalWriteException("IMAPMessage is read-only");
    }

    public void setUID(long j) {
        this.uid = j;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.Part
    public void writeTo(OutputStream outputStream) throws MessagingException, IOException {
        ByteArrayInputStream byteArrayInputStream;
        boolean peek = getPeek();
        synchronized (getMessageCacheLock()) {
            try {
                IMAPProtocol protocol = getProtocol();
                checkExpunged();
                byteArrayInputStream = null;
                if (protocol.isREV1()) {
                    BODY bodyPeekBody = peek ? protocol.peekBody(getSequenceNumber(), this.sectionId) : protocol.fetchBody(getSequenceNumber(), this.sectionId);
                    if (bodyPeekBody != null) {
                        byteArrayInputStream = bodyPeekBody.getByteArrayInputStream();
                    }
                } else {
                    RFC822DATA rfc822dataFetchRFC822 = protocol.fetchRFC822(getSequenceNumber(), null);
                    if (rfc822dataFetchRFC822 != null) {
                        byteArrayInputStream = rfc822dataFetchRFC822.getByteArrayInputStream();
                    }
                }
            } catch (ConnectionException e) {
                throw new FolderClosedException(this.folder, e.getMessage());
            } catch (ProtocolException e2) {
                forceCheckExpunged();
                throw new MessagingException(e2.getMessage(), e2);
            }
        }
        if (byteArrayInputStream == null) {
            throw new MessagingException("No content");
        }
        byte[] bArr = new byte[1024];
        while (true) {
            int i = byteArrayInputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public IMAPMessage(Session session) {
        super(session);
        this.size = -1;
        this.uid = -1L;
        this.headersLoaded = false;
    }

    @Override // javax.mail.internet.MimeMessage, javax.mail.internet.MimePart
    public String getHeader(String str, String str2) throws MessagingException {
        checkExpunged();
        if (getHeader(str) == null) {
            return null;
        }
        return this.headers.getHeader(str, str2);
    }
}
