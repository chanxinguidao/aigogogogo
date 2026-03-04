package com.mysql.jdbc;

import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;

/* loaded from: classes.dex */
public abstract class ResultSetRow {
    public ExceptionInterceptor exceptionInterceptor;
    public Field[] metadata;

    public ResultSetRow(ExceptionInterceptor exceptionInterceptor) {
        this.exceptionInterceptor = exceptionInterceptor;
    }

    public abstract void closeOpenStreams();

    public abstract InputStream getBinaryInputStream(int i) throws SQLException;

    public abstract int getBytesSize();

    public abstract byte[] getColumnValue(int i) throws SQLException;

    public abstract Date getDateFast(int i, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl, Calendar calendar) throws SQLException;

    public final Date getDateFast(int i, byte[] bArr, int i2, int i3, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl, Calendar calendar) throws SQLException, NumberFormatException {
        boolean z;
        Exception e;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = i3;
        if (bArr == null) {
            return null;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                z = false;
                break;
            }
            try {
                try {
                    if (bArr[i2 + i9] == 58) {
                        z = true;
                        break;
                    }
                    i9++;
                } catch (Exception e2) {
                    e = e2;
                    i8 = 2;
                    Object[] objArr = new Object[i8];
                    objArr[0] = StringUtils.toString(bArr);
                    objArr[1] = Integer.valueOf(i + 1);
                    SQLException sQLExceptionCreateSQLException = SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", objArr), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
                    sQLExceptionCreateSQLException.initCause(e);
                    throw sQLExceptionCreateSQLException;
                }
            } catch (SQLException e3) {
                throw e3;
            }
        }
        int i10 = 0;
        while (true) {
            if (i10 < i8) {
                byte b = bArr[i2 + i10];
                if (b == 32 || b == 45 || b == 47) {
                    z = false;
                }
                if (b != 48 && b != 32 && b != 58 && b != 45 && b != 47 && b != 46) {
                    z2 = false;
                    break;
                }
                i10++;
            } else {
                z2 = true;
                break;
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 >= i8) {
                i11 = -1;
                break;
            }
            if (bArr[i2 + i11] == 46) {
                break;
            }
            i11++;
        }
        if (i11 > -1) {
            i8 = i11;
        }
        if (!z && z2) {
            if (ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_CONVERT_TO_NULL.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                return null;
            }
            if (!ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_EXCEPTION.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                return resultSetImpl.fastDateCreate(calendar, 1, 1, 1);
            }
            throw SQLError.createSQLException("Value '" + StringUtils.toString(bArr) + "' can not be represented as java.sql.Date", SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
        }
        try {
            if (this.metadata[i].getMysqlType() != 7) {
                if (this.metadata[i].getMysqlType() == 13) {
                    if (i8 == 2 || i8 == 1) {
                        int i12 = StringUtils.getInt(bArr, i2, i8 + i2);
                        if (i12 <= 69) {
                            i12 += 100;
                        }
                        i7 = i12 + 1900;
                    } else {
                        i7 = StringUtils.getInt(bArr, i2 + 0, i2 + 4);
                    }
                    return resultSetImpl.fastDateCreate(calendar, i7, 1, 1);
                }
                if (this.metadata[i].getMysqlType() == 11) {
                    return resultSetImpl.fastDateCreate(calendar, 1970, 1, 1);
                }
                if (i8 < 10) {
                    if (i8 == 8) {
                        return resultSetImpl.fastDateCreate(calendar, 1970, 1, 1);
                    }
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = StringUtils.toString(bArr);
                    objArr2[1] = Integer.valueOf(i + 1);
                    throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", objArr2), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
                }
                if (i8 != 18) {
                    i4 = StringUtils.getInt(bArr, i2 + 0, i2 + 4);
                    i5 = StringUtils.getInt(bArr, i2 + 5, i2 + 7);
                    i6 = StringUtils.getInt(bArr, i2 + 8, i2 + 10);
                } else {
                    StringTokenizer stringTokenizer = new StringTokenizer(StringUtils.toString(bArr, i2, i8, "ISO8859_1"), "- ");
                    i4 = Integer.parseInt(stringTokenizer.nextToken());
                    int i13 = Integer.parseInt(stringTokenizer.nextToken());
                    int i14 = Integer.parseInt(stringTokenizer.nextToken());
                    i5 = i13;
                    i6 = i14;
                }
                return resultSetImpl.fastDateCreate(calendar, i4, i5, i6);
            }
            if (i8 == 2) {
                int i15 = StringUtils.getInt(bArr, i2 + 0, i2 + 2);
                if (i15 <= 69) {
                    i15 += 100;
                }
                return resultSetImpl.fastDateCreate(calendar, i15 + 1900, 1, 1);
            }
            if (i8 == 4) {
                int i16 = i2 + 4;
                int i17 = StringUtils.getInt(bArr, i2 + 0, i16);
                if (i17 <= 69) {
                    i17 += 100;
                }
                return resultSetImpl.fastDateCreate(calendar, i17 + 1900, StringUtils.getInt(bArr, i2 + 2, i16), 1);
            }
            if (i8 != 6) {
                if (i8 != 8) {
                    if (i8 != 10 && i8 != 12) {
                        if (i8 != 14) {
                            if (i8 == 19 || i8 == 21 || i8 == 29) {
                                return resultSetImpl.fastDateCreate(calendar, StringUtils.getInt(bArr, i2 + 0, i2 + 4), StringUtils.getInt(bArr, i2 + 5, i2 + 7), StringUtils.getInt(bArr, i2 + 8, i2 + 10));
                            }
                            Object[] objArr3 = new Object[2];
                            objArr3[0] = StringUtils.toString(bArr);
                            objArr3[1] = Integer.valueOf(i + 1);
                            throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", objArr3), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
                        }
                    }
                }
                int i18 = i2 + 4;
                int i19 = i2 + 6;
                return resultSetImpl.fastDateCreate(calendar, StringUtils.getInt(bArr, i2 + 0, i18), StringUtils.getInt(bArr, i18, i19), StringUtils.getInt(bArr, i19, i2 + 8));
            }
            int i20 = i2 + 2;
            int i21 = StringUtils.getInt(bArr, i2 + 0, i20);
            if (i21 <= 69) {
                i21 += 100;
            }
            int i22 = i2 + 4;
            return resultSetImpl.fastDateCreate(calendar, i21 + 1900, StringUtils.getInt(bArr, i20, i22), StringUtils.getInt(bArr, i22, i2 + 6));
        } catch (Exception e4) {
            e = e4;
            Object[] objArr4 = new Object[i8];
            objArr4[0] = StringUtils.toString(bArr);
            objArr4[1] = Integer.valueOf(i + 1);
            SQLException sQLExceptionCreateSQLException2 = SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Date", objArr4), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
            sQLExceptionCreateSQLException2.initCause(e);
            throw sQLExceptionCreateSQLException2;
        }
    }

    public abstract int getInt(int i) throws SQLException;

    public abstract long getLong(int i) throws SQLException;

    public abstract Date getNativeDate(int i, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl, Calendar calendar) throws SQLException;

    public Date getNativeDate(int i, byte[] bArr, int i2, int i3, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl, Calendar calendar) throws SQLException {
        int i4;
        int i5;
        int i6 = 0;
        if (i3 != 0) {
            i6 = (bArr[i2 + 0] & 255) | ((bArr[i2 + 1] & 255) << 8);
            i5 = bArr[i2 + 2];
            i4 = bArr[i2 + 3];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (i3 == 0 || (i6 == 0 && i5 == 0 && i4 == 0)) {
            if (ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_CONVERT_TO_NULL.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                return null;
            }
            if (ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_EXCEPTION.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                throw SQLError.createSQLException("Value '0000-00-00' can not be represented as java.sql.Date", SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
            }
            i6 = 1;
            i4 = 1;
            i5 = 1;
        }
        if (!resultSetImpl.useLegacyDatetimeCode) {
            return TimeUtil.fastDateCreate(i6, i5, i4, calendar);
        }
        if (calendar == null) {
            calendar = resultSetImpl.getCalendarInstanceForSessionOrNew();
        }
        return resultSetImpl.fastDateCreate(calendar, i6, i5, i4);
    }

    public abstract Object getNativeDateTimeValue(int i, Calendar calendar, int i2, int i3, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException;

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getNativeDateTimeValue(int r20, byte[] r21, int r22, int r23, java.util.Calendar r24, int r25, int r26, java.util.TimeZone r27, boolean r28, com.mysql.jdbc.MySQLConnection r29, com.mysql.jdbc.ResultSetImpl r30) throws java.sql.SQLException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.ResultSetRow.getNativeDateTimeValue(int, byte[], int, int, java.util.Calendar, int, int, java.util.TimeZone, boolean, com.mysql.jdbc.MySQLConnection, com.mysql.jdbc.ResultSetImpl):java.lang.Object");
    }

    public abstract double getNativeDouble(int i) throws SQLException;

    public double getNativeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(((bArr[i + 7] & StatementImpl.USES_VARIABLES_UNKNOWN) << 56) | (bArr[i + 0] & StatementImpl.USES_VARIABLES_UNKNOWN) | ((bArr[i + 1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | ((bArr[i + 2] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16) | ((bArr[i + 3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | ((bArr[i + 4] & StatementImpl.USES_VARIABLES_UNKNOWN) << 32) | ((bArr[i + 5] & StatementImpl.USES_VARIABLES_UNKNOWN) << 40) | ((bArr[i + 6] & StatementImpl.USES_VARIABLES_UNKNOWN) << 48));
    }

    public abstract float getNativeFloat(int i) throws SQLException;

    public float getNativeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(((bArr[i + 3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | (bArr[i + 0] & StatementImpl.USES_VARIABLES_UNKNOWN) | ((bArr[i + 1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | ((bArr[i + 2] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16));
    }

    public abstract int getNativeInt(int i) throws SQLException;

    public int getNativeInt(byte[] bArr, int i) {
        return ((bArr[i + 3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | (bArr[i + 0] & StatementImpl.USES_VARIABLES_UNKNOWN) | ((bArr[i + 1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | ((bArr[i + 2] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16);
    }

    public abstract long getNativeLong(int i) throws SQLException;

    public long getNativeLong(byte[] bArr, int i) {
        return ((bArr[i + 7] & StatementImpl.USES_VARIABLES_UNKNOWN) << 56) | (bArr[i + 0] & StatementImpl.USES_VARIABLES_UNKNOWN) | ((bArr[i + 1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | ((bArr[i + 2] & StatementImpl.USES_VARIABLES_UNKNOWN) << 16) | ((bArr[i + 3] & StatementImpl.USES_VARIABLES_UNKNOWN) << 24) | ((bArr[i + 4] & StatementImpl.USES_VARIABLES_UNKNOWN) << 32) | ((bArr[i + 5] & StatementImpl.USES_VARIABLES_UNKNOWN) << 40) | ((bArr[i + 6] & StatementImpl.USES_VARIABLES_UNKNOWN) << 48);
    }

    public abstract short getNativeShort(int i) throws SQLException;

    public short getNativeShort(byte[] bArr, int i) {
        return (short) (((bArr[i + 1] & StatementImpl.USES_VARIABLES_UNKNOWN) << 8) | (bArr[i + 0] & StatementImpl.USES_VARIABLES_UNKNOWN));
    }

    public abstract Time getNativeTime(int i, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException;

    public Time getNativeTime(int i, byte[] bArr, int i2, int i3, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException {
        ResultSetImpl resultSetImpl2;
        byte b;
        byte b2;
        byte b3 = 0;
        if (i3 != 0) {
            b3 = bArr[i2 + 5];
            b = bArr[i2 + 6];
            b2 = bArr[i2 + 7];
            resultSetImpl2 = resultSetImpl;
        } else {
            resultSetImpl2 = resultSetImpl;
            b = 0;
            b2 = 0;
        }
        if (!resultSetImpl2.useLegacyDatetimeCode) {
            return TimeUtil.fastTimeCreate(b3, b, b2, calendar, this.exceptionInterceptor);
        }
        Calendar calendarInstanceForSessionOrNew = resultSetImpl.getCalendarInstanceForSessionOrNew();
        return TimeUtil.changeTimezone(mySQLConnection, calendarInstanceForSessionOrNew, calendar, TimeUtil.fastTimeCreate(calendarInstanceForSessionOrNew, b3, b, b2, this.exceptionInterceptor), mySQLConnection.getServerTimezoneTZ(), timeZone, z);
    }

    public abstract Timestamp getNativeTimestamp(int i, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.sql.Timestamp getNativeTimestamp(byte[] r23, int r24, int r25, java.util.Calendar r26, java.util.TimeZone r27, boolean r28, com.mysql.jdbc.MySQLConnection r29, com.mysql.jdbc.ResultSetImpl r30) throws java.sql.SQLException {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.ResultSetRow.getNativeTimestamp(byte[], int, int, java.util.Calendar, java.util.TimeZone, boolean, com.mysql.jdbc.MySQLConnection, com.mysql.jdbc.ResultSetImpl):java.sql.Timestamp");
    }

    public abstract Reader getReader(int i) throws SQLException;

    public abstract String getString(int i, String str, MySQLConnection mySQLConnection) throws SQLException;

    public String getString(String str, MySQLConnection mySQLConnection, byte[] bArr, int i, int i2) throws SQLException {
        if (mySQLConnection == null || !mySQLConnection.getUseUnicode()) {
            return StringUtils.toAsciiString(bArr, i, i2);
        }
        try {
            if (str == null) {
                str = StringUtils.toString(bArr);
            } else {
                SingleByteCharsetConverter charsetConverter = mySQLConnection.getCharsetConverter(str);
                str = charsetConverter != null ? charsetConverter.toString(bArr, i, i2) : StringUtils.toString(bArr, i, i2, str);
            }
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw SQLError.createSQLException(Messages.getString("ResultSet.Unsupported_character_encoding____101") + str + "'.", "0S100", this.exceptionInterceptor);
        }
    }

    public abstract Time getTimeFast(int i, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException;

    public Time getTimeFast(int i, byte[] bArr, int i2, int i3, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl) throws SQLException {
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        if (bArr == null) {
            return null;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= i3) {
                z2 = false;
                break;
            }
            try {
                if (bArr[i2 + i7] == 58) {
                    z2 = true;
                    break;
                }
                i7++;
            } catch (RuntimeException e) {
                SQLException sQLExceptionCreateSQLException = SQLError.createSQLException(e.toString(), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
                sQLExceptionCreateSQLException.initCause(e);
                throw sQLExceptionCreateSQLException;
            }
        }
        int i8 = 0;
        while (true) {
            if (i8 >= i3) {
                i8 = -1;
                break;
            }
            if (bArr[i2 + i8] == 46) {
                break;
            }
            i8++;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= i3) {
                z3 = true;
                break;
            }
            byte b = bArr[i2 + i9];
            if (b == 32 || b == 45 || b == 47) {
                z2 = false;
            }
            if (b != 48 && b != 32 && b != 58 && b != 45 && b != 47) {
                if (b != 46) {
                    z3 = false;
                    break;
                }
            }
            i9++;
        }
        if (!z2 && z3) {
            if (ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_CONVERT_TO_NULL.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                return null;
            }
            if (!ConnectionPropertiesImpl.ZERO_DATETIME_BEHAVIOR_EXCEPTION.equals(mySQLConnection.getZeroDateTimeBehavior())) {
                return resultSetImpl.fastTimeCreate(calendar, 0, 0, 0);
            }
            throw SQLError.createSQLException("Value '" + StringUtils.toString(bArr) + "' can not be represented as java.sql.Time", SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
        }
        Field field = this.metadata[i];
        if (i8 == -1) {
            i8 = i3;
        } else {
            if (i8 + 2 > i3) {
                throw new IllegalArgumentException();
            }
            StringUtils.getInt(bArr, i2 + i8 + 1, i2 + i3);
            if (i3 - (i8 + 1) < 9) {
                Math.pow(10.0d, 9 - r3);
            }
        }
        if (field.getMysqlType() == 7) {
            if (i8 == 10) {
                int i10 = i2 + 8;
                int i11 = StringUtils.getInt(bArr, i2 + 6, i10);
                i4 = StringUtils.getInt(bArr, i10, i2 + 10);
                i6 = i11;
                i5 = 0;
            } else if (i8 == 12 || i8 == 14) {
                int i12 = i2 + i8;
                int i13 = i12 - 4;
                i6 = StringUtils.getInt(bArr, i12 - 6, i13);
                int i14 = i12 - 2;
                i4 = StringUtils.getInt(bArr, i13, i14);
                i5 = StringUtils.getInt(bArr, i14, i12);
            } else {
                if (i8 != 19) {
                    throw SQLError.createSQLException(Messages.getString("ResultSet.Timestamp_too_small_to_convert_to_Time_value_in_column__257") + (i + 1) + "(" + field + ").", SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
                }
                int i15 = i2 + i8;
                i6 = StringUtils.getInt(bArr, i15 - 8, i15 - 6);
                i4 = StringUtils.getInt(bArr, i15 - 5, i15 - 3);
                i5 = StringUtils.getInt(bArr, i15 - 2, i15);
            }
            new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_TIMESTAMP_to_Time_with_getTime()_on_column__261") + i + "(" + field + ").");
        } else if (field.getMysqlType() == 12) {
            i6 = StringUtils.getInt(bArr, i2 + 11, i2 + 13);
            int i16 = StringUtils.getInt(bArr, i2 + 14, i2 + 16);
            i5 = StringUtils.getInt(bArr, i2 + 17, i2 + 19);
            new SQLWarning(Messages.getString("ResultSet.Precision_lost_converting_DATETIME_to_Time_with_getTime()_on_column__264") + (i + 1) + "(" + field + ").");
            i4 = i16;
        } else {
            if (field.getMysqlType() == 10) {
                return resultSetImpl.fastTimeCreate(null, 0, 0, 0);
            }
            if (i8 != 5 && i8 != 8) {
                throw SQLError.createSQLException(Messages.getString("ResultSet.Bad_format_for_Time____267") + StringUtils.toString(bArr) + Messages.getString("ResultSet.___in_column__268") + (i + 1), SQLError.SQL_STATE_ILLEGAL_ARGUMENT, this.exceptionInterceptor);
            }
            int i17 = StringUtils.getInt(bArr, i2 + 0, i2 + 2);
            i4 = StringUtils.getInt(bArr, i2 + 3, i2 + 5);
            i5 = i8 == 5 ? 0 : StringUtils.getInt(bArr, i2 + 6, i2 + 8);
            i6 = i17;
        }
        Calendar calendarInstanceForSessionOrNew = resultSetImpl.getCalendarInstanceForSessionOrNew();
        if (resultSetImpl.useLegacyDatetimeCode) {
            return TimeUtil.changeTimezone(mySQLConnection, calendarInstanceForSessionOrNew, calendar, resultSetImpl.fastTimeCreate(calendarInstanceForSessionOrNew, i6, i4, i5), mySQLConnection.getServerTimezoneTZ(), timeZone, z);
        }
        return resultSetImpl.fastTimeCreate(calendar == null ? Calendar.getInstance(timeZone, Locale.US) : calendar, i6, i4, i5);
    }

    public abstract Timestamp getTimestampFast(int i, Calendar calendar, TimeZone timeZone, boolean z, MySQLConnection mySQLConnection, ResultSetImpl resultSetImpl, boolean z2, boolean z3) throws SQLException;

    /* JADX WARN: Removed duplicated region for block: B:138:0x0335 A[Catch: RuntimeException -> 0x0382, TryCatch #0 {RuntimeException -> 0x0382, blocks: (B:4:0x0010, B:6:0x0019, B:9:0x0024, B:17:0x0035, B:35:0x005e, B:39:0x006c, B:41:0x0078, B:43:0x007c, B:45:0x008a, B:47:0x009c, B:48:0x00bc, B:49:0x00bd, B:51:0x00ca, B:53:0x00ce, B:55:0x00e5, B:60:0x010f, B:65:0x011c, B:67:0x0122, B:93:0x0170, B:94:0x0173, B:95:0x019c, B:96:0x019d, B:145:0x034e, B:147:0x0352, B:149:0x0359, B:97:0x01db, B:99:0x020e, B:101:0x0218, B:102:0x021a, B:105:0x0245, B:110:0x0251, B:114:0x025e, B:116:0x0268, B:117:0x026a, B:118:0x028f, B:108:0x024d, B:121:0x02aa, B:127:0x02ba, B:128:0x02e1, B:124:0x02b4, B:130:0x02ff, B:132:0x0309, B:133:0x030b, B:134:0x031f, B:136:0x0329, B:137:0x032b, B:138:0x0335, B:140:0x033e, B:141:0x0340, B:69:0x0127, B:71:0x012b, B:73:0x013a, B:75:0x014a, B:76:0x014f, B:63:0x0118, B:31:0x0056, B:12:0x002c, B:5:0x0015), top: B:154:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0352 A[Catch: RuntimeException -> 0x0382, TryCatch #0 {RuntimeException -> 0x0382, blocks: (B:4:0x0010, B:6:0x0019, B:9:0x0024, B:17:0x0035, B:35:0x005e, B:39:0x006c, B:41:0x0078, B:43:0x007c, B:45:0x008a, B:47:0x009c, B:48:0x00bc, B:49:0x00bd, B:51:0x00ca, B:53:0x00ce, B:55:0x00e5, B:60:0x010f, B:65:0x011c, B:67:0x0122, B:93:0x0170, B:94:0x0173, B:95:0x019c, B:96:0x019d, B:145:0x034e, B:147:0x0352, B:149:0x0359, B:97:0x01db, B:99:0x020e, B:101:0x0218, B:102:0x021a, B:105:0x0245, B:110:0x0251, B:114:0x025e, B:116:0x0268, B:117:0x026a, B:118:0x028f, B:108:0x024d, B:121:0x02aa, B:127:0x02ba, B:128:0x02e1, B:124:0x02b4, B:130:0x02ff, B:132:0x0309, B:133:0x030b, B:134:0x031f, B:136:0x0329, B:137:0x032b, B:138:0x0335, B:140:0x033e, B:141:0x0340, B:69:0x0127, B:71:0x012b, B:73:0x013a, B:75:0x014a, B:76:0x014f, B:63:0x0118, B:31:0x0056, B:12:0x002c, B:5:0x0015), top: B:154:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0359 A[Catch: RuntimeException -> 0x0382, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0382, blocks: (B:4:0x0010, B:6:0x0019, B:9:0x0024, B:17:0x0035, B:35:0x005e, B:39:0x006c, B:41:0x0078, B:43:0x007c, B:45:0x008a, B:47:0x009c, B:48:0x00bc, B:49:0x00bd, B:51:0x00ca, B:53:0x00ce, B:55:0x00e5, B:60:0x010f, B:65:0x011c, B:67:0x0122, B:93:0x0170, B:94:0x0173, B:95:0x019c, B:96:0x019d, B:145:0x034e, B:147:0x0352, B:149:0x0359, B:97:0x01db, B:99:0x020e, B:101:0x0218, B:102:0x021a, B:105:0x0245, B:110:0x0251, B:114:0x025e, B:116:0x0268, B:117:0x026a, B:118:0x028f, B:108:0x024d, B:121:0x02aa, B:127:0x02ba, B:128:0x02e1, B:124:0x02b4, B:130:0x02ff, B:132:0x0309, B:133:0x030b, B:134:0x031f, B:136:0x0329, B:137:0x032b, B:138:0x0335, B:140:0x033e, B:141:0x0340, B:69:0x0127, B:71:0x012b, B:73:0x013a, B:75:0x014a, B:76:0x014f, B:63:0x0118, B:31:0x0056, B:12:0x002c, B:5:0x0015), top: B:154:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.sql.Timestamp getTimestampFast(int r31, byte[] r32, int r33, int r34, java.util.Calendar r35, java.util.TimeZone r36, boolean r37, com.mysql.jdbc.MySQLConnection r38, com.mysql.jdbc.ResultSetImpl r39, boolean r40, boolean r41) throws java.sql.SQLException {
        /*
            Method dump skipped, instructions count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mysql.jdbc.ResultSetRow.getTimestampFast(int, byte[], int, int, java.util.Calendar, java.util.TimeZone, boolean, com.mysql.jdbc.MySQLConnection, com.mysql.jdbc.ResultSetImpl, boolean, boolean):java.sql.Timestamp");
    }

    public abstract boolean isFloatingPointNumber(int i) throws SQLException;

    public abstract boolean isNull(int i) throws SQLException;

    public abstract long length(int i) throws SQLException;

    public abstract void setColumnValue(int i, byte[] bArr) throws SQLException;

    public ResultSetRow setMetadata(Field[] fieldArr) throws SQLException {
        this.metadata = fieldArr;
        return this;
    }
}
