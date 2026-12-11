package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.W;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
enum TypeIntersector$ResultNullability {
    START { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability.START
        @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector$ResultNullability combine(W nextType) {
            kotlin.jvm.internal.h.g(nextType, "nextType");
            return getResultNullability(nextType);
        }
    },
    ACCEPT_NULL { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability.ACCEPT_NULL
        @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector$ResultNullability combine(W nextType) {
            kotlin.jvm.internal.h.g(nextType, "nextType");
            return getResultNullability(nextType);
        }
    },
    UNKNOWN { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability.UNKNOWN
        @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public TypeIntersector$ResultNullability combine(W nextType) {
            kotlin.jvm.internal.h.g(nextType, "nextType");
            TypeIntersector$ResultNullability resultNullability = getResultNullability(nextType);
            return resultNullability == TypeIntersector$ResultNullability.ACCEPT_NULL ? this : resultNullability;
        }
    },
    NOT_NULL { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability.NOT_NULL
        @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$ResultNullability
        public NOT_NULL combine(W nextType) {
            kotlin.jvm.internal.h.g(nextType, "nextType");
            return this;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    /* synthetic */ TypeIntersector$ResultNullability(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract TypeIntersector$ResultNullability combine(W w);

    public final TypeIntersector$ResultNullability getResultNullability(W w) {
        kotlin.jvm.internal.h.g(w, "<this>");
        if (w.t()) {
            return ACCEPT_NULL;
        }
        if (w instanceof C2028m) {
        }
        return AbstractC2018c.g(h.l(false, null, 24), AbstractC2018c.l(w), I.f34827b) ? NOT_NULL : UNKNOWN;
    }
}
