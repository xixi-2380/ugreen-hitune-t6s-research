package com.aliyun.alink.linksdk.tmp.connect.b.a;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.cmp.api.CommonRequest;
import com.aliyun.alink.linksdk.tmp.data.device.Option;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i extends com.aliyun.alink.linksdk.tmp.connect.d<CommonRequest> {
    public i(CommonRequest commonRequest) {
        super(commonRequest);
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.d
    public boolean a() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.d
    public String d() {
        return ((CommonRequest) this.f15482a).topic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Option option) {
        T t3 = this.f15482a;
        if (t3 == 0) {
            return;
        }
        if (option == null) {
            ((CommonRequest) t3).type = AlcsCoAPConstant.Type.CON;
            ((CommonRequest) t3).rspType = 0;
        } else {
            ((CommonRequest) t3).type = AlcsCoAPConstant.Type.valueOf(option.getQoSLevel().getValue());
            ((CommonRequest) this.f15482a).rspType = Integer.valueOf(!option.isNeedRsp() ? 1 : 0);
        }
    }
}
