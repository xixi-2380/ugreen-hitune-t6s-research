package com.squareup.moshi;

import java.io.IOException;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {
    public abstract Object a(n nVar);

    public final Object b(String str) {
        o oVar = new o(new Buffer().writeUtf8(str));
        Object objA = a(oVar);
        if (c() || oVar.B() == JsonReader$Token.END_DOCUMENT) {
            return objA;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    public boolean c() {
        return this instanceof i;
    }

    public final B7.a d() {
        return this instanceof B7.a ? (B7.a) this : new B7.a(this);
    }

    public final String e(Object obj) {
        Buffer buffer = new Buffer();
        try {
            f(new q(buffer), obj);
            return buffer.readUtf8();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract void f(r rVar, Object obj);
}
