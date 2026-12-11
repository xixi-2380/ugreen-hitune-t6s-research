package io.mimi.sdk.ux.util;

import R3.m;
import Y5.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.widget.TextView;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f32615a;

    static {
        Pattern patternCompile = Pattern.compile("((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,})");
        h.f(patternCompile, "compile(\n            (\"(…*[A-Z]).{8,})\")\n        )");
        f32615a = patternCompile;
    }

    public static void a(View view, p051dc.a aVar) {
        h.g(view, "<this>");
        view.setOnClickListener(new J7.b(aVar, 25));
    }

    public static void b(View view, m mVar, p051dc.a action) {
        h.g(view, "<this>");
        h.g(action, "action");
        view.setOnClickListener(new k(11, mVar, action));
    }

    public static void c(View view, p051dc.a action) {
        h.g(view, "<this>");
        h.g(action, "action");
        b(view, new m(), action);
    }

    public static void d(TextView textView, int i3) {
        Context context = textView.getContext();
        h.f(context, "context");
        textView.setTextAppearance(((Number) f.d(context, i3, new Function2() { // from class: io.mimi.sdk.ux.util.UiUtilsKt$resourceIdForAttribute$1
            public final Integer invoke(TypedArray valForAttr, int i10) {
                h.g(valForAttr, "$this$valForAttr");
                return Integer.valueOf(valForAttr.getResourceId(i10, 0));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((TypedArray) obj, ((Number) obj2).intValue());
            }
        })).intValue());
    }
}
