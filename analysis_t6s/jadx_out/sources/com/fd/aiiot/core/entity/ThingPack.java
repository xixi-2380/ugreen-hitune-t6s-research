package com.fd.aiiot.core.entity;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ThingPack implements Serializable {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f20457id;
    private String method;
    private Object params;
    private String version;

    public long getId() {
        return this.f20457id;
    }

    public String getMethod() {
        return this.method;
    }

    public String getParams() {
        return this.params.toString();
    }

    public String getVersion() {
        return this.version;
    }

    public void setId(long j) {
        this.f20457id = j;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(Object obj) {
        this.params = obj;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
