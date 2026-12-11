package com.google.common.collect;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum SortedLists$KeyPresentBehavior {
    ANY_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.1
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3) {
            return i3;
        }
    },
    LAST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3) {
            int size = list.size() - 1;
            while (i3 < size) {
                int i10 = ((i3 + size) + 1) >>> 1;
                if (comparator.compare(list.get(i10), e10) > 0) {
                    size = i10 - 1;
                } else {
                    i3 = i10;
                }
            }
            return i3;
        }
    },
    FIRST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.3
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3) {
            int i10 = 0;
            while (i10 < i3) {
                int i11 = (i10 + i3) >>> 1;
                if (comparator.compare(list.get(i11), e10) < 0) {
                    i10 = i11 + 1;
                } else {
                    i3 = i11;
                }
            }
            return i10;
        }
    },
    FIRST_AFTER { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.4
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3) {
            return SortedLists$KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator, e10, list, i3) + 1;
        }
    },
    LAST_BEFORE { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.5
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3) {
            return SortedLists$KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator, e10, list, i3) - 1;
        }
    };

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i3);
}
