package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Maps$EntryFunction implements com.google.common.base.p {
    KEY { // from class: com.google.common.collect.Maps$EntryFunction.1
        @Override // com.google.common.collect.Maps$EntryFunction, com.google.common.base.p
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getKey();
        }
    },
    VALUE { // from class: com.google.common.collect.Maps$EntryFunction.2
        @Override // com.google.common.collect.Maps$EntryFunction, com.google.common.base.p
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getValue();
        }
    };

    @Override // com.google.common.base.p
    public abstract /* synthetic */ Object apply(Object obj);

    /* synthetic */ Maps$EntryFunction(H2 h10) {
        this();
    }
}
