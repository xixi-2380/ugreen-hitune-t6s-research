package com.baidu.mapapi.http;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class a extends AsyncHttpClient.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ HttpClient.ProtoResultCallback f17293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f17294b;
    final /* synthetic */ AsyncHttpClient c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback, String str) {
        super(null);
        this.c = asyncHttpClient;
        this.f17293a = protoResultCallback;
        this.f17294b = str;
    }

    @Override // com.baidu.mapapi.http.AsyncHttpClient.a
    public void a() throws Throwable {
        HttpClient httpClient = new HttpClient("GET", this.f17293a);
        httpClient.setMaxTimeOut(this.c.f17285a);
        httpClient.setReadTimeOut(this.c.f17286b);
        httpClient.request(this.f17294b);
    }
}
