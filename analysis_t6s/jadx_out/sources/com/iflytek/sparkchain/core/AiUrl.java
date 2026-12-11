package com.iflytek.sparkchain.core;

import android.annotation.SuppressLint;
import com.facebook.hermes.intl.Constants;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiUrl {
    boolean ssl;
    String url;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        String url;
        boolean ssl = false;
        int port = 0;

        public AiUrl build() {
            return new AiUrl(this);
        }

        public Builder port(int i3) {
            this.port = i3;
            return this;
        }

        public Builder ssl(boolean z10) {
            this.ssl = z10;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }
    }

    private AiUrl(Builder builder) {
        this.url = builder.url;
        this.ssl = builder.ssl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSsl() {
        return this.ssl;
    }

    @SuppressLint({"DefaultLocale"})
    public String toJson(String str) throws MalformedURLException {
        URL url = new URL(this.url);
        StringBuilder sb2 = new StringBuilder("{\"");
        String str2 = String.format("{\"host\":\"%s\",\"path\":\"%s\",\"ssl\":%s,\"port\":%d}", url.getHost(), url.getPath(), url.getProtocol().equals("https") ? "true" : Constants.CASEFIRST_FALSE, Integer.valueOf(url.getPort() > 0 ? url.getPort() : url.getDefaultPort()));
        sb2.append(str);
        sb2.append("\":");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
