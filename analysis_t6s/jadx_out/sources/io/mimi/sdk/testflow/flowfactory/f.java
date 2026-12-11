package io.mimi.sdk.testflow.flowfactory;

import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f32069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Headphone f32070b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MimiSubmitHearingTestResponse f32071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f32072e;

    public f(Headphone headphone, int i3) {
        headphone = (i3 & 2) != 0 ? null : headphone;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f32069a = null;
        this.f32070b = headphone;
        this.c = linkedHashMap;
        this.f32071d = null;
        this.f32072e = null;
    }
}
