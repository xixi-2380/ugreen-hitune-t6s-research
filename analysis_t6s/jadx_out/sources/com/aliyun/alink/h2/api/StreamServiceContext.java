package com.aliyun.alink.h2.api;

import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.entity.BaseHttpEntity;
import com.aliyun.alink.h2.utils.StreamUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StreamServiceContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Connection f14984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14985b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f14987e;

    public StreamServiceContext(Connection connection, BaseHttpEntity baseHttpEntity, String str) {
        this.f14984a = connection;
        this.f14987e = str;
        updateContext(baseHttpEntity);
    }

    public Connection getConnection() {
        return this.f14984a;
    }

    public String getDataStreamId() {
        return this.f14986d;
    }

    public String getRequestId() {
        return this.f14985b;
    }

    public String getRequestPath() {
        return this.c;
    }

    public String getServiceName() {
        return this.f14987e;
    }

    public void updateContext(BaseHttpEntity baseHttpEntity) {
        this.f14985b = baseHttpEntity.getRequestId();
        this.c = baseHttpEntity.getHeaders().path().toString();
        this.f14986d = StreamUtil.getDataStreamId(baseHttpEntity.getHeaders());
    }
}
