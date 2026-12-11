package com.topstep.fitcloud.sdk.v2.utils;

import H8.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SleepCalculateHelper$d extends Lambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SleepCalculateHelper$d f26944a = new SleepCalculateHelper$d();

    public SleepCalculateHelper$d() {
        super(2);
    }

    public final Integer a(b o3, b o5) {
        h.g(o3, "o1");
        h.g(o5, "o2");
        return Integer.valueOf((int) (o3.a() - o5.a()));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        if (obj2 == null) {
            return a(null, null);
        }
        throw new ClassCastException();
    }
}
