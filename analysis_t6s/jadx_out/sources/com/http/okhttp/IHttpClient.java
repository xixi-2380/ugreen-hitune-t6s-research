package com.http.okhttp;

import com.http.helper.HttpCallback;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IHttpClient {
    void getAsync(String str, Map<String, String> map, HttpCallback<IOException, String> httpCallback) throws IOException;

    String getSync(String str, Map<String, String> map) throws IOException;

    void postAsync(String str, Map<String, String> map, String str2, HttpCallback<IOException, String> httpCallback) throws IOException;

    String postSync(String str, Map<String, String> map, String str2) throws IOException;
}
