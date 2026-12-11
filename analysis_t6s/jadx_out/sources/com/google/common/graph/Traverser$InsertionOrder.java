package com.google.common.graph;

import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Traverser$InsertionOrder {
    FRONT { // from class: com.google.common.graph.Traverser$InsertionOrder.1
        @Override // com.google.common.graph.Traverser$InsertionOrder
        public <T> void insertInto(Deque<T> deque, T t3) {
            deque.addFirst(t3);
        }
    },
    BACK { // from class: com.google.common.graph.Traverser$InsertionOrder.2
        @Override // com.google.common.graph.Traverser$InsertionOrder
        public <T> void insertInto(Deque<T> deque, T t3) {
            deque.addLast(t3);
        }
    };

    public abstract <T> void insertInto(Deque<T> deque, T t3);

    /* synthetic */ Traverser$InsertionOrder(a aVar) {
        this();
    }
}
