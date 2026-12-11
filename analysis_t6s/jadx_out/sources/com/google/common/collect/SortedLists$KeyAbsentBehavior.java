package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum SortedLists$KeyAbsentBehavior {
    NEXT_LOWER { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.1
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i3) {
            return i3 - 1;
        }
    },
    NEXT_HIGHER { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.2
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i3) {
            return i3;
        }
    },
    INVERTED_INSERTION_INDEX { // from class: com.google.common.collect.SortedLists$KeyAbsentBehavior.3
        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i3) {
            return ~i3;
        }
    };

    public abstract int resultIndex(int i3);
}
