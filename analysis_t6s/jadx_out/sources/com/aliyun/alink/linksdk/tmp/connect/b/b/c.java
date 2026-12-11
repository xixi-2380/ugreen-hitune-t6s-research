package com.aliyun.alink.linksdk.tmp.connect.b.b;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.connect.f;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends f implements PalMsgListener {
    public c(com.aliyun.alink.linksdk.tmp.connect.c cVar, d dVar) {
        super(cVar, dVar);
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
    public void onLoad(PalRspMessage palRspMessage) {
        if (palRspMessage == null || palRspMessage.code != 1) {
            super.a(this.f15490d, new ErrorInfo(300, "errror"));
        } else {
            super.a(this.f15490d, new b((PalGroupRspMessage) palRspMessage));
        }
    }
}
