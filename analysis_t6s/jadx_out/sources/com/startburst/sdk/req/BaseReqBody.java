package com.startburst.sdk.req;

import androidx.appcompat.widget.d1;
import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BaseReqBody {
    private String content;
    private String name;
    private String traceId;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        private String content;
        private String name;
        private String traceId;

        public BaseReqBody build() {
            return new BaseReqBody(this);
        }

        public Builder withContent(String str) {
            this.content = str;
            return this;
        }

        public Builder withName(String str) {
            this.name = str;
            return this;
        }

        public Builder withTraceId(String str) {
            this.traceId = str;
            return this;
        }
    }

    private BaseReqBody(Builder builder) {
        this.traceId = builder.traceId;
        this.name = builder.name;
        this.content = builder.content;
    }

    public String getContent() {
        return this.content;
    }

    public String getName() {
        return this.name;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public String toJson() {
        return new Gson().toJson(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BaseReqBody{traceId='");
        sb2.append(this.traceId);
        sb2.append("', name='");
        sb2.append(this.name);
        sb2.append("', content='");
        return d1.p(this.content, "'}", sb2);
    }
}
