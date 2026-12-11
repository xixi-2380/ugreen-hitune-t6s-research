package io.mimi.sdk.ux.util;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final int a(int i3, Context context) {
        h.g(context, "<this>");
        return ((Number) d(context, i3, new Function2() { // from class: io.mimi.sdk.ux.util.UiUtilsKt$colorForAttribute$1
            public final Integer invoke(TypedArray valForAttr, int i10) {
                h.g(valForAttr, "$this$valForAttr");
                return Integer.valueOf(valForAttr.getColor(i10, 0));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((TypedArray) obj, ((Number) obj2).intValue());
            }
        })).intValue();
    }

    public static final int b(int i3) {
        return (int) (i3 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final void c(Context context, p051dc.a aVar) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_EMAIL");
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    public static final Object d(Context context, int i3, Function2 function2) {
        TypedArray valForAttr$lambda$1 = context.obtainStyledAttributes(new TypedValue().data, new int[]{i3});
        h.f(valForAttr$lambda$1, "valForAttr$lambda$1");
        Object objInvoke = function2.invoke(valForAttr$lambda$1, 0);
        valForAttr$lambda$1.recycle();
        return objInvoke;
    }
}
