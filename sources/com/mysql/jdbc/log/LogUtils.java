package com.mysql.jdbc.log;

import com.mysql.jdbc.Util;
import com.mysql.jdbc.profiler.ProfilerEvent;
import com.sun.mail.pop3.POP3Message;

/* loaded from: classes.dex */
public class LogUtils {
    public static final String CALLER_INFORMATION_NOT_AVAILABLE = "Caller information not available";
    private static final String LINE_SEPARATOR;
    private static final int LINE_SEPARATOR_LENGTH;

    static {
        String property = System.getProperty("line.separator");
        LINE_SEPARATOR = property;
        LINE_SEPARATOR_LENGTH = property.length();
    }

    public static Object expandProfilerEventIfNecessary(Object obj) {
        if (!(obj instanceof ProfilerEvent)) {
            return obj;
        }
        StringBuilder sb = new StringBuilder();
        ProfilerEvent profilerEvent = (ProfilerEvent) obj;
        String eventCreationPointAsString = profilerEvent.getEventCreationPointAsString();
        if (eventCreationPointAsString == null) {
            eventCreationPointAsString = Util.stackTraceToString(new Throwable());
        }
        sb.append("Profiler Event: [");
        switch (profilerEvent.getEventType()) {
            case 0:
                sb.append("WARN");
                break;
            case 1:
                sb.append("CONSTRUCT");
                break;
            case 2:
                sb.append("PREPARE");
                break;
            case 3:
                sb.append("QUERY");
                break;
            case 4:
                sb.append("EXECUTE");
                break;
            case 5:
                sb.append("FETCH");
                break;
            case 6:
                sb.append("SLOW QUERY");
                break;
            default:
                sb.append(POP3Message.UNKNOWN);
                break;
        }
        sb.append("] ");
        sb.append(eventCreationPointAsString);
        sb.append(" duration: ");
        sb.append(profilerEvent.getEventDuration());
        sb.append(" ");
        sb.append(profilerEvent.getDurationUnits());
        sb.append(", connection-id: ");
        sb.append(profilerEvent.getConnectionId());
        sb.append(", statement-id: ");
        sb.append(profilerEvent.getStatementId());
        sb.append(", resultset-id: ");
        sb.append(profilerEvent.getResultSetId());
        String message = profilerEvent.getMessage();
        if (message != null) {
            sb.append(", message: ");
            sb.append(message);
        }
        return sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String findCallingClassAndMethod(java.lang.Throwable r5) {
        /*
            java.lang.String r5 = com.mysql.jdbc.Util.stackTraceToString(r5)
            java.lang.String r0 = "com.mysql.jdbc"
            int r0 = r5.lastIndexOf(r0)
            r1 = -1
            if (r0 == r1) goto L39
            java.lang.String r2 = "com.mysql.jdbc.compliance"
            int r2 = r5.indexOf(r2, r0)
            if (r2 == r1) goto L19
            int r0 = com.mysql.jdbc.log.LogUtils.LINE_SEPARATOR_LENGTH
            int r2 = r2 - r0
            goto L1f
        L19:
            java.lang.String r2 = com.mysql.jdbc.log.LogUtils.LINE_SEPARATOR
            int r2 = r5.indexOf(r2, r0)
        L1f:
            if (r2 == r1) goto L39
            java.lang.String r0 = com.mysql.jdbc.log.LogUtils.LINE_SEPARATOR
            int r3 = com.mysql.jdbc.log.LogUtils.LINE_SEPARATOR_LENGTH
            int r4 = r2 + r3
            int r0 = r5.indexOf(r0, r4)
            if (r0 == r1) goto L33
            int r2 = r2 + r3
            java.lang.String r5 = r5.substring(r2, r0)
            goto L3b
        L33:
            int r2 = r2 + r3
            java.lang.String r5 = r5.substring(r2)
            goto L3b
        L39:
            java.lang.String r5 = "Caller information not available"
        L3b:
            java.lang.String r0 = "\tat "
            boolean r0 = r5.startsWith(r0)
            if (r0 != 0) goto L5a
            java.lang.String r0 = "at "
            boolean r1 = r5.startsWith(r0)
            if (r1 != 0) goto L5a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
        L5a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.log.LogUtils.findCallingClassAndMethod(java.lang.Throwable):java.lang.String");
    }
}
