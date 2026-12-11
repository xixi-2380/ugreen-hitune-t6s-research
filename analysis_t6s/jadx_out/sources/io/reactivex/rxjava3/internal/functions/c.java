package io.reactivex.rxjava3.internal.functions;

import p045d6.h;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f32731a = new h(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M5.b f32732b = new M5.b(6);
    public static final a c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p183o6.a f32733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f32734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p206q2.a f32735f;

    static {
        int i3 = 23;
        f32733d = new p183o6.a(i3);
        f32734e = new d(i3);
        f32735f = new p206q2.a(i3);
    }

    public static void a(int i3, String str) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(D0.c.j(i3, str, " > 0 required but it was "));
        }
    }
}
