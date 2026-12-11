package Ac;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KotlinClassHeader$Kind f151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.f f152b;
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f156g;

    public b(KotlinClassHeader$Kind kind, Fc.f fVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i3) {
        h.g(kind, "kind");
        this.f151a = kind;
        this.f152b = fVar;
        this.c = strArr;
        this.f153d = strArr2;
        this.f154e = strArr3;
        this.f155f = str;
        this.f156g = i3;
    }

    public final String toString() {
        return this.f151a + " version=" + this.f152b;
    }
}
