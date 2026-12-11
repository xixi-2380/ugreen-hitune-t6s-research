package com.aliyun.alink.linksdk.tools.log;

import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Request<T> {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f15731id;
    public String method;
    public T params;
    public String version;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder<K> {
        private String method;
        private K params;
        private String version;

        public Request<K> build() {
            return new Request<>(this);
        }

        public Builder method(String str) {
            this.method = str;
            return this;
        }

        public Builder params(K k) {
            this.params = k;
            return this;
        }

        public Builder version(String str) {
            this.version = str;
            return this;
        }
    }

    public String toString() {
        return JSON.toJSONString(this);
    }

    private Request(Builder<T> builder) {
        this.f15731id = null;
        this.version = null;
        this.method = null;
        this.params = null;
        this.f15731id = String.valueOf(IDGenerater.generateId());
        this.version = ((Builder) builder).version;
        this.method = ((Builder) builder).method;
        this.params = (T) ((Builder) builder).params;
    }
}
