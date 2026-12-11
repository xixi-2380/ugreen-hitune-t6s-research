package com.ugreen.rnmodule.ear.util;

import kotlin.jvm.internal.h;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static x0 a(B scope, long j, S8.a aVar) {
        h.g(scope, "scope");
        return D.A(scope, null, null, new TimeoutUtils$scheduleTimeout$1(j, aVar, null), 3);
    }
}
