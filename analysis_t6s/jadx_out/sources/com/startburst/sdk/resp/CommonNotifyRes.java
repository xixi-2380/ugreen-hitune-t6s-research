package com.startburst.sdk.resp;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CommonNotifyRes {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f26051id;
    private String method;
    private Object params;
    private String version;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ParamsDTO {
        private Integer code;
        private String content;
        private String msg;
        private String name;
        private String traceId;

        public Integer getCode() {
            return this.code;
        }

        public String getContent() {
            return this.content;
        }

        public String getMsg() {
            return this.msg;
        }

        public String getName() {
            return this.name;
        }

        public String getTraceId() {
            return this.traceId;
        }

        public void setCode(Integer num) {
            this.code = num;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTraceId(String str) {
            this.traceId = str;
        }
    }

    public String getId() {
        return this.f26051id;
    }

    public String getMethod() {
        return this.method;
    }

    public Object getParams() {
        return this.params;
    }

    public String getVersion() {
        return this.version;
    }

    public void setId(String str) {
        this.f26051id = str;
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
