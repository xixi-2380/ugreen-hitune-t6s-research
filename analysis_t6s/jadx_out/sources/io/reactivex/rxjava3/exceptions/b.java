package io.reactivex.rxjava3.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32729b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f32728a = i3;
        this.f32729b = obj;
    }

    @Override // io.reactivex.rxjava3.exceptions.a
    public final a a(Serializable serializable) {
        switch (this.f32728a) {
            case 0:
                ((PrintStream) this.f32729b).print(serializable);
                break;
            default:
                ((PrintWriter) this.f32729b).print(serializable);
                break;
        }
        return this;
    }
}
