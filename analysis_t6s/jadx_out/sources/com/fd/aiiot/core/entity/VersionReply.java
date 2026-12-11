package com.fd.aiiot.core.entity;

import Ub.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class VersionReply {
    private String method;
    private ParamsBean params;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f20458id = String.valueOf(a.f5269a.incrementAndGet());
    private String version = "1.0.0";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ParamsBean {
        private String AppSdkVersion;

        public ParamsBean(String str) {
            this.AppSdkVersion = str;
        }

        public String getAppSdkVersion() {
            return this.AppSdkVersion;
        }

        public void setAppSdkVersion(String str) {
            this.AppSdkVersion = str;
        }
    }

    public String getId() {
        return this.f20458id;
    }

    public String getMethod() {
        return this.method;
    }

    public ParamsBean getParams() {
        return this.params;
    }

    public String getVersion() {
        return this.version;
    }

    public void setId(String str) {
        this.f20458id = str;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(ParamsBean paramsBean) {
        this.params = paramsBean;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
