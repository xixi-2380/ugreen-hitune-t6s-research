package io.mimi.sdk.core.internal.graph;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.internal.api.resolution.cache.PersistentBaseUrlStorageBroker;
import io.mimi.sdk.core.securestore.FittingKeyedPersistentUpDownPresetStore;
import io.mimi.sdk.core.securestore.PersistentAuthStore;
import io.mimi.sdk.core.securestore.PersistentGroupStore;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31406b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f31408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31410g;

    public e(Context context) {
        this.f31405a = context;
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31406b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.DataModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.securestore.c invoke() {
                int i3 = io.mimi.sdk.core.securestore.f.f31652b;
                SharedPreferences sharedPrefs = this.f31405a.getSharedPreferences("mimi_core", 0);
                kotlin.jvm.internal.h.f(sharedPrefs, "sharedPrefs");
                io.mimi.sdk.core.securestore.f fVar = new io.mimi.sdk.core.securestore.f(sharedPrefs);
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                String simpleName = io.mimi.sdk.core.securestore.c.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(fVar.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return fVar;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.DataModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final PersistentAuthStore invoke() {
                PersistentAuthStore persistentAuthStore = new PersistentAuthStore((io.mimi.sdk.core.securestore.c) this.f31406b.getValue());
                Object objValueOf = str;
                Qa.b bVar = bVarA2;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(persistentAuthStore.hashCode());
                }
                Qa.b.a(bVar, "Instance created: PersistentAuthStore (tag=" + objValueOf + ')');
                return persistentAuthStore;
            }
        });
        final Qa.b bVarA3 = aVar.a();
        this.f31407d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.DataModule$special$$inlined$lazyLogged$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final PersistentGroupStore invoke() {
                PersistentGroupStore persistentGroupStore = new PersistentGroupStore((io.mimi.sdk.core.securestore.c) this.f31406b.getValue(), io.mimi.sdk.core.j.f31635a);
                Object objValueOf = str;
                Qa.b bVar = bVarA3;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(persistentGroupStore.hashCode());
                }
                Qa.b.a(bVar, "Instance created: PersistentGroupStore (tag=" + objValueOf + ')');
                return persistentGroupStore;
            }
        });
        this.f31408e = new Function1() { // from class: io.mimi.sdk.core.internal.graph.DataModule$fittingKeyPersistentStoreFactory$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final FittingKeyedPersistentUpDownPresetStore invoke(p151lb.a fitting) {
                kotlin.jvm.internal.h.g(fitting, "fitting");
                return new FittingKeyedPersistentUpDownPresetStore(fitting, (io.mimi.sdk.core.securestore.c) this.this$0.f31406b.getValue());
            }
        };
        final Qa.b bVarA4 = aVar.a();
        this.f31409f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.DataModule$special$$inlined$lazyLogged$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.processing.basic.persistence.b invoke() {
                SharedPreferences sharedPreferences = this.f31405a.getSharedPreferences("mimi_processing_cache", 0);
                if (sharedPreferences == null) {
                    throw new IllegalStateException("PreferencesFactory not yet set up");
                }
                io.mimi.sdk.core.internal.processing.basic.persistence.b bVar = new io.mimi.sdk.core.internal.processing.basic.persistence.b(sharedPreferences);
                Object objValueOf = str;
                Qa.b bVar2 = bVarA4;
                String simpleName = io.mimi.sdk.core.internal.processing.basic.persistence.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
        final Qa.b bVarA5 = aVar.a();
        this.f31410g = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.DataModule$special$$inlined$lazyLogged$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final PersistentBaseUrlStorageBroker invoke() {
                PersistentBaseUrlStorageBroker persistentBaseUrlStorageBroker = new PersistentBaseUrlStorageBroker((io.mimi.sdk.core.securestore.c) this.f31406b.getValue());
                Object objValueOf = str;
                Qa.b bVar = bVarA5;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(persistentBaseUrlStorageBroker.hashCode());
                }
                Qa.b.a(bVar, "Instance created: PersistentBaseUrlStorageBroker (tag=" + objValueOf + ')');
                return persistentBaseUrlStorageBroker;
            }
        });
    }
}
