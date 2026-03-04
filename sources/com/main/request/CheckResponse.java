package com.main.request;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class CheckResponse {

    @SerializedName("code")
    private int code;

    @SerializedName("data")
    private IL1Iii data;

    @SerializedName("msg")
    private String msg;

    public class IL1Iii {

        /* renamed from: I1I, reason: collision with root package name */
        @SerializedName("pkid")
        private String f4465I1I;

        /* renamed from: IL1Iii, reason: collision with root package name */
        @SerializedName("timestamp")
        private long f4466IL1Iii;

        /* renamed from: ILil, reason: collision with root package name */
        @SerializedName("sign")
        private String f4467ILil;

        /* renamed from: Ilil, reason: collision with root package name */
        @SerializedName("encryptBizString")
        private String f4468Ilil;

        /* renamed from: I丨L, reason: contains not printable characters */
        @SerializedName("nonce")
        private String f1996IL;

        /* renamed from: l丨Li1LL, reason: contains not printable characters */
        @SerializedName("key")
        private String f1997lLi1LL;

        public String I1I() {
            return this.f4465I1I;
        }

        public String IL1Iii() {
            return this.f4468Ilil;
        }

        public String ILil() {
            return this.f1997lLi1LL;
        }
    }

    public int getCode() {
        return this.code;
    }

    public IL1Iii getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }
}
