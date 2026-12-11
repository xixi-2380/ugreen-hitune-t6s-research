package io.mimi.sdk.core.util;

import com.squareup.moshi.k;
import com.squareup.moshi.z;
import io.mimi.sdk.core.model.group.MimiGroup;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f31660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f31661b;
    public final Lazy c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.util.PersistentListField$store$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final io.mimi.sdk.core.securestore.c invoke() {
            return (io.mimi.sdk.core.securestore.c) this.this$0.f31660a.invoke();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f31662d;

    public e(final io.mimi.sdk.core.securestore.c cVar, z zVar) {
        this.f31660a = new p051dc.a() { // from class: io.mimi.sdk.core.util.PersistentListField$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                return cVar;
            }
        };
        this.f31662d = zVar.b(new B7.c(null, List.class, MimiGroup.class), B7.e.f345a, null);
    }
}
