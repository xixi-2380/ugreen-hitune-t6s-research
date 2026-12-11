package com.google.common.collect;

import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: renamed from: com.google.common.collect.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1230j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collector f21886a = Collector.of(new C1210f0(2), new C1190b0(0), new Z(2), new C1185a0(2), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Collector f21887b = Collector.of(new C1210f0(3), new C1190b0(1), new Z(3), new C1185a0(3), new Collector.Characteristics[0]);
    public static final Collector c = Collector.of(new C1210f0(4), new C1190b0(2), new Z(1), new C1185a0(1), new Collector.Characteristics[0]);

    public static Collector a(Function function, ToIntFunction toIntFunction) {
        function.getClass();
        toIntFunction.getClass();
        return Collector.of(new C1210f0(5), new C1205e0(function, toIntFunction, 0), new Z(5), new C1185a0(5), new Collector.Characteristics[0]);
    }
}
