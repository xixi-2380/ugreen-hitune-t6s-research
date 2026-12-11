package io.mimi.sdk.core.internal.processing.basic.persistence;

import android.content.SharedPreferences;
import io.mimi.sdk.core.j;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f31452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f31453b;

    public b(SharedPreferences sharedPreferences) {
        this.f31452a = sharedPreferences;
        l lVar = k.f33897a;
        List listB0 = t.b0(lVar.b(ProcessingParameterPersistentDto.IsEnabled.class), lVar.b(ProcessingParameterPersistentDto.Intensity.class), lVar.b(ProcessingParameterPersistentDto.Preset.class));
        int iM = E.M(u.h0(listB0));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM < 16 ? 16 : iM);
        for (Object obj : listB0) {
            linkedHashMap.put(obj, j.f31635a.a(ve.a.C((InterfaceC1944d) obj)));
        }
        this.f31453b = linkedHashMap;
    }

    public final ProcessingParameterPersistentDto a(InterfaceC1944d key) {
        h.g(key, "key");
        String string = this.f31452a.getString(key.w(), null);
        if (string == null) {
            return null;
        }
        com.squareup.moshi.k kVar = (com.squareup.moshi.k) this.f31453b.get(key);
        if (kVar != null) {
            Object objB = kVar.b(string);
            h.e(objB, "null cannot be cast to non-null type T of io.mimi.sdk.core.internal.processing.basic.persistence.SharedPrefsParamCache.get$lambda$1");
            return (ProcessingParameterPersistentDto) objB;
        }
        throw new IllegalStateException(("No JSON adapter found for class " + key.v()).toString());
    }

    public final void b(final InterfaceC1944d value) {
        h.g(value, "value");
        j.a(this.f31452a, new Function1() { // from class: io.mimi.sdk.core.internal.processing.basic.persistence.SharedPrefsParamCache$remove$1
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
                change.remove(value.w());
            }
        });
    }

    public final void c(final ProcessingParameterPersistentDto processingParameterPersistentDto) {
        j.a(this.f31452a, new Function1() { // from class: io.mimi.sdk.core.internal.processing.basic.persistence.SharedPrefsParamCache$set$1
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
                String strE;
                h.g(change, "$this$change");
                LinkedHashMap linkedHashMap = this.this$0.f31453b;
                Class<?> cls = processingParameterPersistentDto.getClass();
                l lVar = k.f33897a;
                com.squareup.moshi.k kVar = (com.squareup.moshi.k) linkedHashMap.get(lVar.b(cls));
                ProcessingParameterPersistentDto processingParameterPersistentDto2 = processingParameterPersistentDto;
                if (processingParameterPersistentDto2 instanceof ProcessingParameterPersistentDto.IsEnabled) {
                    h.e(kVar, "null cannot be cast to non-null type com.squareup.moshi.JsonAdapter<io.mimi.sdk.core.internal.processing.basic.persistence.ProcessingParameterPersistentDto.IsEnabled>");
                    strE = kVar.e(processingParameterPersistentDto);
                } else if (processingParameterPersistentDto2 instanceof ProcessingParameterPersistentDto.Intensity) {
                    h.e(kVar, "null cannot be cast to non-null type com.squareup.moshi.JsonAdapter<io.mimi.sdk.core.internal.processing.basic.persistence.ProcessingParameterPersistentDto.Intensity>");
                    strE = kVar.e(processingParameterPersistentDto);
                } else {
                    if (!(processingParameterPersistentDto2 instanceof ProcessingParameterPersistentDto.Preset)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    h.e(kVar, "null cannot be cast to non-null type com.squareup.moshi.JsonAdapter<io.mimi.sdk.core.internal.processing.basic.persistence.ProcessingParameterPersistentDto.Preset>");
                    strE = kVar.e(processingParameterPersistentDto);
                }
                if (strE != null) {
                    change.putString(lVar.b(processingParameterPersistentDto.getClass()).w(), strE);
                    return;
                }
                throw new IllegalArgumentException("No adapter for " + processingParameterPersistentDto + '.');
            }
        });
    }
}
