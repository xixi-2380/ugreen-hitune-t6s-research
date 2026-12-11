package com.quick.qt.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f24157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cv f24158b;
    private cj c;

    public bt() {
        this(new cd.a());
    }

    public byte[] a(bk bkVar) throws bq {
        this.f24157a.reset();
        bkVar.write(this.c);
        return this.f24157a.toByteArray();
    }

    public String b(bk bkVar) throws bq {
        return new String(a(bkVar));
    }

    public bt(cl clVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f24157a = byteArrayOutputStream;
        cv cvVar = new cv(byteArrayOutputStream);
        this.f24158b = cvVar;
        this.c = clVar.a(cvVar);
    }

    public String a(bk bkVar, String str) throws bq {
        try {
            return new String(a(bkVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new bq(D0.c.k("JVM DOES NOT SUPPORT ENCODING: ", str));
        }
    }
}
