package com.aliyun.alink.h2.stream.api;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AError {
    public int code;
    public Object extra;
    public String message;
    public int subCode;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {
        private int code;
        private Object extra;
        private String message;
        private int subCode;

        public AError build() {
            return new AError(this);
        }

        public Builder code(int i3) {
            this.code = i3;
            return this;
        }

        public Builder extra(Object obj) {
            this.extra = obj;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder subCode(int i3) {
            this.subCode = i3;
            return this;
        }
    }

    private AError(Builder builder) {
        this.code = 0;
        this.subCode = 0;
        this.message = null;
        this.extra = null;
        this.code = builder.code;
        this.subCode = builder.subCode;
        this.message = builder.message;
        this.extra = builder.extra;
    }
}
