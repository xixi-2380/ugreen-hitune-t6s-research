package com.aliyun.alink.dm.coap.a;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPRequest;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<IAlcsCoAPResHandler> implements IAlcsCoAPResHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlcsCoAPResponse f14825b = null;

    @Override // com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler
    public void onRecRequest(AlcsCoAPContext alcsCoAPContext, AlcsCoAPRequest alcsCoAPRequest) {
        StringBuilder sb2 = new StringBuilder("onRecRequest request=");
        sb2.append(alcsCoAPRequest != null ? alcsCoAPRequest.getPayloadString() : TmpConstant.GROUP_ROLE_UNKNOWN);
        com.aliyun.alink.dm.k.a.a("CoAPNotifyDeliver", sb2.toString());
        ArrayList<T> arrayList = this.f14823a;
        if (arrayList == 0 || arrayList.size() == 0) {
            com.aliyun.alink.dm.k.a.a("CoAPNotifyDeliver", "onRecRequest chainList empty. to handle cache.");
            return;
        }
        for (int i3 = 0; i3 < this.f14823a.size(); i3++) {
            ArrayList<T> arrayList2 = this.f14823a;
            if (arrayList2 != 0 && arrayList2.get(i3) != null) {
                ((IAlcsCoAPResHandler) this.f14823a.get(i3)).onRecRequest(alcsCoAPContext, alcsCoAPRequest);
            }
        }
    }
}
