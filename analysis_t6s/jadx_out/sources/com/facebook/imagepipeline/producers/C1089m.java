package com.facebook.imagepipeline.producers;

import android.net.Uri;
import android.util.Base64;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1089m extends M {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1089m(Executor executor, X1.b bVar, int i3) {
        super(executor, bVar);
        this.c = i3;
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final Z2.g d(com.facebook.imagepipeline.request.b imageRequest) {
        boolean zEquals;
        byte[] bytes;
        switch (this.c) {
            case 0:
                String string = imageRequest.getSourceUri().toString();
                if (!string.substring(0, 5).equals("data:")) {
                    throw new IllegalArgumentException();
                }
                int iIndexOf = string.indexOf(44);
                String strSubstring = string.substring(iIndexOf + 1, string.length());
                String strSubstring2 = string.substring(0, iIndexOf);
                if (strSubstring2.contains(";")) {
                    String[] strArrSplit = strSubstring2.split(";");
                    zEquals = strArrSplit[strArrSplit.length - 1].equals(HttpHeaders.Values.BASE64);
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    bytes = Base64.decode(strSubstring, 0);
                } else {
                    String strDecode = Uri.decode(strSubstring);
                    strDecode.getClass();
                    bytes = strDecode.getBytes();
                }
                return c(new ByteArrayInputStream(bytes), bytes.length);
            default:
                kotlin.jvm.internal.h.g(imageRequest, "imageRequest");
                return c(new FileInputStream(imageRequest.getSourceFile().toString()), (int) imageRequest.getSourceFile().length());
        }
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final String e() {
        switch (this.c) {
            case 0:
                return "DataFetchProducer";
            default:
                return "LocalFileFetchProducer";
        }
    }
}
