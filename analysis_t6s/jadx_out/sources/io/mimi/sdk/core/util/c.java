package io.mimi.sdk.core.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import io.mimi.sdk.core.j;
import io.mimi.sdk.core.securestore.f;
import kotlin.Lazy;
import kotlin.collections.s;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f31657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31658b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31659d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(p051dc.a aVar, Object obj) {
        this.f31657a = (Lambda) aVar;
        this.f31658b = obj;
        this.f31659d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.util.PersistentField$store$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [dc.a, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                return (io.mimi.sdk.core.securestore.c) this.this$0.f31657a.invoke();
            }
        });
    }

    public final Object a(y property) {
        Object objB;
        h.g(property, "property");
        if (this.c == null) {
            io.mimi.sdk.core.securestore.c cVar = (io.mimi.sdk.core.securestore.c) this.f31659d.getValue();
            Object objC0 = s.C0(property.getAnnotations());
            h.e(objC0, "null cannot be cast to non-null type io.mimi.sdk.core.util.PersistentField.Key");
            String key = ((b) objC0).name();
            f fVar = (f) cVar;
            fVar.getClass();
            h.g(key, "key");
            String string = fVar.f31653a.getString(key, null);
            if (string == null || (objB = j.f31635a.a(ve.a.C(kotlin.reflect.jvm.a.e(property.getReturnType()))).b(string)) == null) {
                objB = this.f31658b;
            }
            this.c = objB;
        }
        return this.c;
    }

    public final void b(Object obj, y property) {
        h.g(property, "property");
        this.c = obj;
        Object objC0 = s.C0(property.getAnnotations());
        h.e(objC0, "null cannot be cast to non-null type io.mimi.sdk.core.util.PersistentField.Key");
        String strName = ((b) objC0).name();
        Lazy lazy = this.f31659d;
        if (obj == null) {
            ((f) ((io.mimi.sdk.core.securestore.c) lazy.getValue())).a(strName);
            return;
        }
        io.mimi.sdk.core.securestore.c cVar = (io.mimi.sdk.core.securestore.c) lazy.getValue();
        String strE = j.f31635a.a(ve.a.C(kotlin.reflect.jvm.a.e(property.getReturnType()))).e(this.c);
        h.f(strE, "jsonAdapter<T>(property).toJson(field)");
        ((f) cVar).b(strName, strE);
    }

    public c(final io.mimi.sdk.core.securestore.c cVar) {
        this(new p051dc.a() { // from class: io.mimi.sdk.core.util.PersistentField$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                return cVar;
            }
        }, (Object) null);
    }

    public c(final Context context, Boolean bool) {
        this(new p051dc.a() { // from class: io.mimi.sdk.core.util.PersistentField$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                h.f(defaultSharedPreferences, "getDefaultSharedPreferences(ctx)");
                return new f(defaultSharedPreferences);
            }
        }, bool);
    }
}
