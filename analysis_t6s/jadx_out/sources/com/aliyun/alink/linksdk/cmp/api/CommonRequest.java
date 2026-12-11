package com.aliyun.alink.linksdk.cmp.api;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.cmp.core.base.ARequest;
import com.aliyun.iot.aep.sdk.apiclient.emuns.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CommonRequest extends ARequest {
    public String alinkIdForTracker;
    public Object context;
    public String iotId;
    public String ip;
    public boolean isSecurity;
    public METHOD mothod = null;
    public Map<String, Object> params;
    public Object payload;
    public int port;
    public Object rspType;
    public String tgMeshType;
    public String topic;
    public String traceId;
    public Object type;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.cmp.api.CommonRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD;

        static {
            int[] iArr = new int[METHOD.values().length];
            $SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD = iArr;
            try {
                iArr[METHOD.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD[METHOD.GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD[METHOD.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD[METHOD.PUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum METHOD {
        POST,
        GET,
        DELETE,
        PUT;

        public Method toApiGwMethod() {
            int i3 = AnonymousClass1.$SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD[ordinal()];
            if (i3 == 1) {
                return Method.POST;
            }
            if (i3 == 2) {
                return Method.GET;
            }
            if (i3 == 3) {
                return Method.DELETE;
            }
            if (i3 != 4) {
                return null;
            }
            return Method.PUT;
        }

        public AlcsCoAPConstant.Code toCoapCode() {
            int i3 = AnonymousClass1.$SwitchMap$com$aliyun$alink$linksdk$cmp$api$CommonRequest$METHOD[ordinal()];
            if (i3 == 1) {
                return AlcsCoAPConstant.Code.POST;
            }
            if (i3 == 2) {
                return AlcsCoAPConstant.Code.GET;
            }
            if (i3 == 3) {
                return AlcsCoAPConstant.Code.DELETE;
            }
            if (i3 != 4) {
                return null;
            }
            return AlcsCoAPConstant.Code.PUT;
        }
    }

    public String getSpecificTopic(boolean z10) {
        return this.topic;
    }
}
