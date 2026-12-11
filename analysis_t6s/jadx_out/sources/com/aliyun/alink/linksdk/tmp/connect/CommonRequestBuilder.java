package com.aliyun.alink.linksdk.tmp.connect;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.devicemodel.Profile;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommonRequestBuilder<Builder, Payload> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15413a = "CommonRequestBuilder";
    protected Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f15415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f15416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f15417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f15418g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected Payload f15421l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f15419h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f15420i = 5000;
    protected RequestType j = RequestType.NORMAL;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Method f15414b = Method.GET;
    protected Builder k = this;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Method {
        UNKNOW(0),
        POST(1),
        GET(2),
        DELETE(3),
        PUT(4);

        protected int mValue;

        Method(int i3) {
            this.mValue = i3;
        }

        public int getValue() {
            return this.mValue;
        }

        public CommonRequest.METHOD toCRMethod() {
            CommonRequest.METHOD method = CommonRequest.METHOD.GET;
            int i3 = this.mValue;
            if (i3 == 1) {
                return CommonRequest.METHOD.POST;
            }
            if (i3 == 2) {
                return method;
            }
            if (i3 != 3) {
                return i3 != 4 ? method : CommonRequest.METHOD.PUT;
            }
            return CommonRequest.METHOD.DELETE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RequestType {
        NORMAL(1, "normal"),
        MULTIPLE_RESPONSE(2, "multiple_response"),
        RELEATE(3, "releate");

        protected String mDesc;
        protected int mType;

        RequestType(int i3, String str) {
            this.mType = i3;
            this.mDesc = str;
        }

        public String getDesc() {
            return this.mDesc;
        }

        public int getType() {
            return this.mType;
        }
    }

    public static String d(String str) {
        return D0.c.k(TmpConstant.PATH_GROUP_PRE, str);
    }

    public Builder a(boolean z10) {
        this.f15419h = z10;
        return this.k;
    }

    public Builder b(String str) {
        this.f15418g = str;
        return this.k;
    }

    public abstract d c();

    public Builder c(String str) {
        this.f15415d = str;
        return this.k;
    }

    public Builder a(Object obj) {
        this.c = obj;
        return this.k;
    }

    public Builder b(Payload payload) {
        this.f15421l = payload;
        return this.k;
    }

    public Builder a(String str) {
        this.f15416e = str;
        return this.k;
    }

    public Method b() {
        return this.f15414b;
    }

    public Builder a(long j) {
        this.f15420i = j;
        return this.k;
    }

    public Builder a(RequestType requestType) {
        this.j = requestType;
        return this.k;
    }

    public int a() {
        return this.f15417f;
    }

    public Builder a(int i3) {
        this.f15417f = i3;
        return this.k;
    }

    public void a(Method method) {
        this.f15414b = method;
    }

    public static String a(Profile profile, String str) {
        if (profile == null) {
            LogCat.e(f15413a, "formatPath error param null profile:" + profile + " method" + str);
            return str;
        }
        return a(profile.getProdKey(), profile.getName(), str, TmpConstant.URI_SYS_PATH_PRE);
    }

    public static String a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                LogCat.e(f15413a, "formatPath error param  method" + str3);
                StringBuilder sb2 = new StringBuilder("/");
                sb2.append(str4);
                return androidx.media3.common.d.k(sb2, "/", str, "/", str2);
            }
            StringBuilder sbO = androidx.media3.common.d.o("/", str4, "/", str, "/");
            sbO.append(str2);
            sbO.append("/");
            sbO.append(str3.replace(".", "/"));
            return sbO.toString();
        }
        StringBuilder sbO2 = androidx.media3.common.d.o("formatPath error param null productKey:", str, " deviceName:", str2, " method");
        sbO2.append(str3);
        LogCat.e(f15413a, sbO2.toString());
        return str3;
    }
}
