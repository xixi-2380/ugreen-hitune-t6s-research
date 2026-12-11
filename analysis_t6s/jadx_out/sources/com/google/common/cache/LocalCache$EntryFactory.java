package com.google.common.cache;

import java.util.logging.Logger;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x005a: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v1 com.google.common.cache.LocalCache$EntryFactory)
  (r3v1 com.google.common.cache.LocalCache$EntryFactory)
  (r5v1 com.google.common.cache.LocalCache$EntryFactory)
  (r7v1 com.google.common.cache.LocalCache$EntryFactory)
  (r9v1 com.google.common.cache.LocalCache$EntryFactory)
  (r11v1 com.google.common.cache.LocalCache$EntryFactory)
  (r13v1 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] (LINE:91) elemType: com.google.common.cache.LocalCache$EntryFactory
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class LocalCache$EntryFactory {
    STRONG { // from class: com.google.common.cache.LocalCache$EntryFactory.1
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            return new A(k, i3, s10);
        }
    },
    STRONG_ACCESS { // from class: com.google.common.cache.LocalCache$EntryFactory.2
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            y yVar = new y(k, i3, s10, 0);
            yVar.f21628f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f21629g = localCache$NullEntry;
            yVar.f21630h = localCache$NullEntry;
            return yVar;
        }
    },
    STRONG_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.3
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            y yVar = new y(k, i3, s10, 1);
            yVar.f21628f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f21629g = localCache$NullEntry;
            yVar.f21630h = localCache$NullEntry;
            return yVar;
        }
    },
    STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.4
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            z zVar = new z(k, i3, s10);
            zVar.f21631e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            zVar.f21632f = localCache$NullEntry;
            zVar.f21633g = localCache$NullEntry;
            zVar.f21634h = Long.MAX_VALUE;
            zVar.f21635i = localCache$NullEntry;
            zVar.j = localCache$NullEntry;
            return zVar;
        }
    },
    WEAK { // from class: com.google.common.cache.LocalCache$EntryFactory.5
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            return new G(i3, s10, k, localCache$Segment.keyReferenceQueue);
        }
    },
    WEAK_ACCESS { // from class: com.google.common.cache.LocalCache$EntryFactory.6
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            E e10 = new E(localCache$Segment.keyReferenceQueue, k, i3, s10, 0);
            e10.f21538e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e10.f21539f = localCache$NullEntry;
            e10.f21540g = localCache$NullEntry;
            return e10;
        }
    },
    WEAK_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.7
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            E e10 = new E(localCache$Segment.keyReferenceQueue, k, i3, s10, 1);
            e10.f21538e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e10.f21539f = localCache$NullEntry;
            e10.f21540g = localCache$NullEntry;
            return e10;
        }
    },
    WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache$EntryFactory.8
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            F f10 = new F(i3, s10, k, localCache$Segment.keyReferenceQueue);
            f10.f21541d = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            f10.f21542e = localCache$NullEntry;
            f10.f21543f = localCache$NullEntry;
            f10.f21544g = Long.MAX_VALUE;
            f10.f21545h = localCache$NullEntry;
            f10.f21546i = localCache$NullEntry;
            return f10;
        }
    };

    static final int ACCESS_MASK = 1;
    static final int WEAK_MASK = 4;
    static final int WRITE_MASK = 2;
    static final LocalCache$EntryFactory[] factories = {new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.1
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            return new A(k, i3, s10);
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.2
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            y yVar = new y(k, i3, s10, 0);
            yVar.f21628f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f21629g = localCache$NullEntry;
            yVar.f21630h = localCache$NullEntry;
            return yVar;
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.3
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            y yVar = new y(k, i3, s10, 1);
            yVar.f21628f = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            yVar.f21629g = localCache$NullEntry;
            yVar.f21630h = localCache$NullEntry;
            return yVar;
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.4
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            z zVar = new z(k, i3, s10);
            zVar.f21631e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            zVar.f21632f = localCache$NullEntry;
            zVar.f21633g = localCache$NullEntry;
            zVar.f21634h = Long.MAX_VALUE;
            zVar.f21635i = localCache$NullEntry;
            zVar.j = localCache$NullEntry;
            return zVar;
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.5
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            return new G(i3, s10, k, localCache$Segment.keyReferenceQueue);
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.6
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            E e10 = new E(localCache$Segment.keyReferenceQueue, k, i3, s10, 0);
            e10.f21538e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e10.f21539f = localCache$NullEntry;
            e10.f21540g = localCache$NullEntry;
            return e10;
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.7
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            E e10 = new E(localCache$Segment.keyReferenceQueue, k, i3, s10, 1);
            e10.f21538e = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            e10.f21539f = localCache$NullEntry;
            e10.f21540g = localCache$NullEntry;
            return e10;
        }
    }, new LocalCache$EntryFactory() { // from class: com.google.common.cache.LocalCache$EntryFactory.8
        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
            S sCopyEntry = super.copyEntry(localCache$Segment, s10, s11, k);
            copyAccessEntry(s10, sCopyEntry);
            copyWriteEntry(s10, sCopyEntry);
            return sCopyEntry;
        }

        @Override // com.google.common.cache.LocalCache$EntryFactory
        public <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10) {
            F f10 = new F(i3, s10, k, localCache$Segment.keyReferenceQueue);
            f10.f21541d = Long.MAX_VALUE;
            LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
            f10.f21542e = localCache$NullEntry;
            f10.f21543f = localCache$NullEntry;
            f10.f21544g = Long.MAX_VALUE;
            f10.f21545h = localCache$NullEntry;
            f10.f21546i = localCache$NullEntry;
            return f10;
        }
    }};

    static {
    }

    private LocalCache$EntryFactory(String str, int i3) {
        super(str, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LocalCache$EntryFactory getFactory(LocalCache$Strength localCache$Strength, boolean z10, boolean z11) {
        return factories[((localCache$Strength == LocalCache$Strength.WEAK ? (char) 4 : (char) 0) | (z10 ? 1 : 0) ? 1 : 0) | (z11 ? 2 : 0)];
    }

    public static LocalCache$EntryFactory valueOf(String str) {
        return (LocalCache$EntryFactory) Enum.valueOf(LocalCache$EntryFactory.class, str);
    }

    public static LocalCache$EntryFactory[] values() {
        return (LocalCache$EntryFactory[]) $VALUES.clone();
    }

    public <K, V> void copyAccessEntry(S s10, S s11) {
        s11.setAccessTime(s10.getAccessTime());
        S previousInAccessQueue = s10.getPreviousInAccessQueue();
        Logger logger = M.f21555v;
        previousInAccessQueue.setNextInAccessQueue(s11);
        s11.setPreviousInAccessQueue(previousInAccessQueue);
        S nextInAccessQueue = s10.getNextInAccessQueue();
        s11.setNextInAccessQueue(nextInAccessQueue);
        nextInAccessQueue.setPreviousInAccessQueue(s11);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        s10.setNextInAccessQueue(localCache$NullEntry);
        s10.setPreviousInAccessQueue(localCache$NullEntry);
    }

    public <K, V> S copyEntry(LocalCache$Segment<K, V> localCache$Segment, S s10, S s11, K k) {
        return newEntry(localCache$Segment, k, s10.getHash(), s11);
    }

    public <K, V> void copyWriteEntry(S s10, S s11) {
        s11.setWriteTime(s10.getWriteTime());
        S previousInWriteQueue = s10.getPreviousInWriteQueue();
        Logger logger = M.f21555v;
        previousInWriteQueue.setNextInWriteQueue(s11);
        s11.setPreviousInWriteQueue(previousInWriteQueue);
        S nextInWriteQueue = s10.getNextInWriteQueue();
        s11.setNextInWriteQueue(nextInWriteQueue);
        nextInWriteQueue.setPreviousInWriteQueue(s11);
        LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
        s10.setNextInWriteQueue(localCache$NullEntry);
        s10.setPreviousInWriteQueue(localCache$NullEntry);
    }

    public abstract <K, V> S newEntry(LocalCache$Segment<K, V> localCache$Segment, K k, int i3, S s10);

    public /* synthetic */ LocalCache$EntryFactory(String str, int i3, C1174m c1174m) {
        this(str, i3);
    }
}
