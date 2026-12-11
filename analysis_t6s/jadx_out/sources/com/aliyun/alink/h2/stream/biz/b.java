package com.aliyun.alink.h2.stream.biz;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.h2.entity.Http2Response;
import com.aliyun.alink.h2.stream.utils.StreamUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends Http2Response {
    public b(Http2Response http2Response) {
        super(http2Response.getHeaders(), http2Response.getContent());
    }

    public String a() {
        return StreamUtil.getDataStreamId(this.headers);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.headers);
        sb2.append(", content:[");
        return d1.p(new String(this.content), "]", sb2);
    }
}
