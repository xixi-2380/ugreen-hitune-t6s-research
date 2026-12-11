package com.google.common.reflect;

import java.lang.reflect.ParameterizedType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Types$ClassOwnership {
    OWNED_BY_ENCLOSING_CLASS { // from class: com.google.common.reflect.Types$ClassOwnership.1
        @Override // com.google.common.reflect.Types$ClassOwnership
        public Class<?> getOwnerType(Class<?> cls) {
            return cls.getEnclosingClass();
        }
    },
    LOCAL_CLASS_HAS_NO_OWNER { // from class: com.google.common.reflect.Types$ClassOwnership.2
        @Override // com.google.common.reflect.Types$ClassOwnership
        public Class<?> getOwnerType(Class<?> cls) {
            if (cls.isLocalClass()) {
                return null;
            }
            return cls.getEnclosingClass();
        }
    };

    static final Types$ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();

    private static Types$ClassOwnership detectJvmBehavior() {
        ParameterizedType parameterizedType = (ParameterizedType) t.class.getGenericSuperclass();
        Objects.requireNonNull(parameterizedType);
        ParameterizedType parameterizedType2 = parameterizedType;
        for (Types$ClassOwnership types$ClassOwnership : values()) {
            if (types$ClassOwnership.getOwnerType(t.class) == parameterizedType2.getOwnerType()) {
                return types$ClassOwnership;
            }
        }
        throw new AssertionError();
    }

    public abstract Class<?> getOwnerType(Class<?> cls);

    /* synthetic */ Types$ClassOwnership(s sVar) {
        this();
    }
}
