package p119ic;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f31145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f31146b;
    public final int c = 1;

    public a(char c, char c10) {
        this.f31145a = c;
        this.f31146b = (char) com.ugreen.unisdk.h6magic.custom.ota.a.I(c, c10, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f31145a, this.f31146b, this.c);
    }
}
