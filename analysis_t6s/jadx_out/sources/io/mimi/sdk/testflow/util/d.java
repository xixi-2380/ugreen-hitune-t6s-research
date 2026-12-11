package io.mimi.sdk.testflow.util;

import androidx.fragment.app.M;
import com.squareup.moshi.z;
import com.ugreen.iot.R;
import io.mimi.hte.EarSideType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.E;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f32536a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.util.ExtensionsKt$mapAdapter$2
        @Override // p051dc.a
        public final com.squareup.moshi.k invoke() {
            z zVar = io.mimi.sdk.core.j.f31635a;
            zVar.getClass();
            return zVar.b(Map.class, B7.e.f345a, null);
        }
    });

    public static final String a(EarSideType earSideType, M m2) {
        int i3;
        kotlin.jvm.internal.h.g(earSideType, "<this>");
        int i10 = c.f32535a[earSideType.ordinal()];
        if (i10 == 1) {
            i3 = R.string.mimi_generic_ear_left;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            i3 = R.string.mimi_generic_ear_right;
        }
        String string = m2.getString(i3);
        kotlin.jvm.internal.h.f(string, "when (this) {\n        Ea…    }.let(ctx::getString)");
        return string;
    }

    public static final EarSideType b(EarSideType earSideType) {
        kotlin.jvm.internal.h.g(earSideType, "<this>");
        int i3 = c.f32535a[earSideType.ordinal()];
        if (i3 == 1) {
            return EarSideType.RIGHT;
        }
        if (i3 == 2) {
            return EarSideType.LEFT;
        }
        throw new IllegalArgumentException();
    }

    public static final Map c(JSONObject jSONObject) {
        kotlin.jvm.internal.h.g(jSONObject, "<this>");
        Object value = f32536a.getValue();
        kotlin.jvm.internal.h.f(value, "<get-mapAdapter>(...)");
        Map map = (Map) ((com.squareup.moshi.k) value).b(jSONObject.toString());
        return map == null ? E.J() : map;
    }
}
