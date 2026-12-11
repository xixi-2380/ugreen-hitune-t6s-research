package io.mimi.sdk.core.securestore;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/SharedPreferences$Editor;", "Lkotlin/m;", "invoke", "(Landroid/content/SharedPreferences$Editor;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SharedPreferencesDataStore$setBytes$1 extends Lambda implements Function1 {
    final /* synthetic */ String $bytesString;
    final /* synthetic */ String $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesDataStore$setBytes$1(String str, String str2) {
        super(1);
        this.$key = str;
        this.$bytesString = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SharedPreferences.Editor) obj);
        return m.f33901a;
    }

    public final void invoke(SharedPreferences.Editor change) {
        h.g(change, "$this$change");
        change.putString(this.$key, this.$bytesString);
    }
}
