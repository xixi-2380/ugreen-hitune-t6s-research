package io.mimi.sdk.core.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import io.mimi.sdk.core.securestore.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lio/mimi/sdk/core/securestore/c;", "invoke", "()Lio/mimi/sdk/core/securestore/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PersistentListField$2 extends Lambda implements p051dc.a {
    final /* synthetic */ Context $ctx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersistentListField$2(Context context) {
        super(0);
        this.$ctx = context;
    }

    @Override // p051dc.a
    public final io.mimi.sdk.core.securestore.c invoke() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.$ctx);
        h.f(defaultSharedPreferences, "getDefaultSharedPreferences(ctx)");
        return new f(defaultSharedPreferences);
    }
}
