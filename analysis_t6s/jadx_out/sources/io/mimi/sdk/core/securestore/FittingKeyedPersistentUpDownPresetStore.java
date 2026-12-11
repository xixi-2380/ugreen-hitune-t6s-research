package io.mimi.sdk.core.securestore;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.internal.personalization.updownpreset.persistence.UpDownPresetPersistentDto;
import io.mimi.sdk.core.j;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR/\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018*\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lio/mimi/sdk/core/securestore/FittingKeyedPersistentUpDownPresetStore;", "Lio/mimi/sdk/core/securestore/b;", "Llb/a;", "fitting", "Lio/mimi/sdk/core/securestore/c;", "store", "<init>", "(Llb/a;Lio/mimi/sdk/core/securestore/c;)V", "", "toKey", "(Llb/a;)Ljava/lang/String;", "safeSegment", "(Ljava/lang/String;)Ljava/lang/String;", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;", "<set-?>", "upDownPresets$delegate", "Lio/mimi/sdk/core/util/a;", "getUpDownPresets", "()Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;", "setUpDownPresets", "(Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;)V", "upDownPresets", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/securestore/FittingKeyedPersistentUpDownPresetStore;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FittingKeyedPersistentUpDownPresetStore extends b {
    static final /* synthetic */ y[] $$delegatedProperties;

    /* JADX INFO: renamed from: upDownPresets$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.a upDownPresets;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FittingKeyedPersistentUpDownPresetStore.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0);
        l lVar = k.f33897a;
        $$delegatedProperties = new y[]{lVar.h(propertyReference1Impl), o.y(FittingKeyedPersistentUpDownPresetStore.class, "upDownPresets", "getUpDownPresets()Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;", 0, lVar)};
    }

    public FittingKeyedPersistentUpDownPresetStore(p151lb.a fitting, c store) {
        h.g(fitting, "fitting");
        h.g(store, "store");
        p031c5.e eVar = Qa.b.f4319b;
        Qa.b.a(getLog(), "FittingKeyedPersistentUpDownPresetStore instance created for fitting: " + fitting);
        this.upDownPresets = new io.mimi.sdk.core.util.a(toKey(fitting), store);
    }

    private final Qa.b getLog() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, $$delegatedProperties[0]);
    }

    private final String safeSegment(String str) {
        if (str == null || q.N0(str)) {
            str = null;
        }
        return str == null ? "" : str;
    }

    private final String toKey(p151lb.a aVar) {
        return "UPDOWN_PRESETS/" + aVar.f35674a + '/' + safeSegment(aVar.f35675b) + '/' + safeSegment(aVar.c);
    }

    @Override // io.mimi.sdk.core.securestore.b
    public UpDownPresetPersistentDto getUpDownPresets() {
        Object objB;
        io.mimi.sdk.core.util.a aVar = this.upDownPresets;
        y property = $$delegatedProperties[1];
        aVar.getClass();
        h.g(property, "property");
        if (aVar.c == null) {
            c cVar = (c) aVar.f31656d.getValue();
            String key = aVar.f31654a;
            f fVar = (f) cVar;
            fVar.getClass();
            h.g(key, "key");
            Object obj = null;
            String string = fVar.f31653a.getString(key, null);
            if (string != null && (objB = j.f31635a.a(ve.a.C(kotlin.reflect.jvm.a.e(property.getReturnType()))).b(string)) != null) {
                obj = objB;
            }
            aVar.c = obj;
        }
        return (UpDownPresetPersistentDto) aVar.c;
    }

    @Override // io.mimi.sdk.core.securestore.b
    public void setUpDownPresets(UpDownPresetPersistentDto upDownPresetPersistentDto) {
        io.mimi.sdk.core.util.a aVar = this.upDownPresets;
        y property = $$delegatedProperties[1];
        String str = aVar.f31654a;
        Lazy lazy = aVar.f31656d;
        h.g(property, "property");
        aVar.c = upDownPresetPersistentDto;
        if (upDownPresetPersistentDto == null) {
            ((f) ((c) lazy.getValue())).a(str);
            return;
        }
        c cVar = (c) lazy.getValue();
        String strE = j.f31635a.a(ve.a.C(kotlin.reflect.jvm.a.e(property.getReturnType()))).e(aVar.c);
        h.f(strE, "jsonAdapter<T>(property).toJson(field)");
        ((f) cVar).b(str, strE);
    }
}
