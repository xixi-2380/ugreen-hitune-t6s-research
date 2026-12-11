package io.mimi.sdk.core;

import android.content.SharedPreferences;
import com.squareup.moshi.w;
import com.squareup.moshi.z;
import kotlin.jvm.functions.Function1;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f31635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f31636b;

    static {
        p016b2.b bVar = new p016b2.b(1, false);
        bVar.a(new w(new A7.e(0)));
        bVar.a(Ra.b.f4585a);
        bVar.a(Ra.a.f4584a);
        bVar.a(new C7.d(0));
        bVar.a(new C7.d(1));
        bVar.a(new C7.d(3));
        bVar.a(new C7.d(2));
        f31635a = new z(bVar);
        f31636b = (String) q.Y0("13.0.0", new String[]{"-"}).get(0);
    }

    public static final void a(SharedPreferences sharedPreferences, Function1 function1) {
        SharedPreferences.Editor change$lambda$0 = sharedPreferences.edit();
        kotlin.jvm.internal.h.f(change$lambda$0, "change$lambda$0");
        function1.invoke(change$lambda$0);
        change$lambda$0.apply();
    }
}
