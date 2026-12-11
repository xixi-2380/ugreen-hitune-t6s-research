package io.mimi.sdk.core.securestore;

import android.content.SharedPreferences;
import io.mimi.sdk.core.j;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31652b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f31653a;

    static {
        Charset charset = kotlin.text.c.f35000a;
    }

    public f(SharedPreferences sharedPreferences) {
        this.f31653a = sharedPreferences;
    }

    public final void a(final String key) {
        h.g(key, "key");
        j.a(this.f31653a, new Function1() { // from class: io.mimi.sdk.core.securestore.SharedPreferencesDataStore$delete$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SharedPreferences.Editor) obj);
                return m.f33901a;
            }

            public final void invoke(SharedPreferences.Editor change) {
                h.g(change, "$this$change");
                change.remove(key);
            }
        });
    }

    public final void b(final String key, final String str) {
        h.g(key, "key");
        j.a(this.f31653a, new Function1() { // from class: io.mimi.sdk.core.securestore.SharedPreferencesDataStore$set$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SharedPreferences.Editor) obj);
                return m.f33901a;
            }

            public final void invoke(SharedPreferences.Editor change) {
                h.g(change, "$this$change");
                change.putString(key, str);
            }
        });
    }
}
