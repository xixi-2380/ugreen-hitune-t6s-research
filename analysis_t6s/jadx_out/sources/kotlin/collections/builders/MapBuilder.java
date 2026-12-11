package kotlin.collections.builders;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.az;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractC1936f;
import kotlin.collections.C1933c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000b\b\u0000\u0018\u0000 \u0093\u0001*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\t\u0094\u0001\u0095\u0001GKO\u0096\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u0019\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u001a\u0010\u001f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\u00020$2\u0014\u0010#\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010 J\u000f\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010\u0011J\u001a\u0010+\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010)H\u0096\u0002¢\u0006\u0004\b+\u0010\u001cJ\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u00020$H\u0000¢\u0006\u0004\b1\u0010\u0011J\u0017\u00105\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0004\b6\u0010\u001cJ#\u0010<\u001a\u00020\u00172\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0000¢\u0006\u0004\b:\u0010;J\u001b\u0010A\u001a\u00020\u00172\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=H\u0000¢\u0006\u0004\b?\u0010@J#\u0010C\u001a\u00020\u00172\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0000¢\u0006\u0004\bB\u0010;J\u0017\u0010F\u001a\u00020\u00172\u0006\u0010D\u001a\u00028\u0001H\u0000¢\u0006\u0004\bE\u0010\u001cJ\u001b\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010GH\u0000¢\u0006\u0004\bH\u0010IJ\u001b\u0010N\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010KH\u0000¢\u0006\u0004\bL\u0010MJ\u001b\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010OH\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020)H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020$H\u0002¢\u0006\u0004\bU\u0010\u0011J\u0017\u0010W\u001a\u00020$2\u0006\u0010V\u001a\u00020\fH\u0002¢\u0006\u0004\bW\u0010\u0013J\u0017\u0010Y\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\fH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020$2\u0006\u0010[\u001a\u00020\fH\u0002¢\u0006\u0004\b\\\u0010\u0013J\u0015\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b_\u00104J\u0017\u0010a\u001a\u00020$2\u0006\u0010`\u001a\u00020\u0017H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020$2\u0006\u0010c\u001a\u00020\fH\u0002¢\u0006\u0004\bd\u0010\u0013J\u0017\u0010f\u001a\u00020\u00172\u0006\u0010e\u001a\u00020\fH\u0002¢\u0006\u0004\bf\u0010ZJ\u0017\u0010g\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bg\u00104J\u0017\u0010h\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00028\u0001H\u0002¢\u0006\u0004\bh\u00104J\u0017\u0010j\u001a\u00020$2\u0006\u0010i\u001a\u00020\fH\u0002¢\u0006\u0004\bj\u0010\u0013J\u0017\u0010l\u001a\u00020$2\u0006\u0010k\u001a\u00020\fH\u0002¢\u0006\u0004\bl\u0010\u0013J\u001f\u0010m\u001a\u00020\u00172\u000e\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0014H\u0002¢\u0006\u0004\bm\u0010nJ#\u0010o\u001a\u00020\u00172\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0002¢\u0006\u0004\bo\u0010;J)\u0010p\u001a\u00020\u00172\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001080=H\u0002¢\u0006\u0004\bp\u0010@R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010qR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010qR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010rR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010rR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010sR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010sR\u0016\u0010t\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010sR\u0016\u0010u\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010sR$\u0010v\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bv\u0010s\u001a\u0004\bw\u0010-R\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u001e\u0010|\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R%\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u0081\u0001\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00178\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010\u0019R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0088\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R+\u0010\u008e\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008c\u00010\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u0086\u0001R\u0016\u0010\u0090\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010-R\u0016\u0010\u0092\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010-¨\u0006\u0097\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "", "build", "()Ljava/util/Map;", "", "isEmpty", "()Z", "key", "containsKey", "(Ljava/lang/Object;)Z", TmpConstant.PROPERTY_VALUE, "containsValue", TmpConstant.PROPERTY_IDENTIFIER_GET, "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "from", "Lkotlin/m;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "checkIsMutable$kotlin_stdlib", "checkIsMutable", "addKey$kotlin_stdlib", "(Ljava/lang/Object;)I", "addKey", "removeKey$kotlin_stdlib", "removeKey", "", "entry", "containsEntry$kotlin_stdlib", "(Ljava/util/Map$Entry;)Z", "containsEntry", "", "m", "containsAllEntries$kotlin_stdlib", "(Ljava/util/Collection;)Z", "containsAllEntries", "removeEntry$kotlin_stdlib", "removeEntry", "element", "removeValue$kotlin_stdlib", "removeValue", "Lkotlin/collections/builders/f;", "keysIterator$kotlin_stdlib", "()Lkotlin/collections/builders/f;", "keysIterator", "Lkotlin/collections/builders/g;", "valuesIterator$kotlin_stdlib", "()Lkotlin/collections/builders/g;", "valuesIterator", "Lkotlin/collections/builders/d;", "entriesIterator$kotlin_stdlib", "()Lkotlin/collections/builders/d;", "entriesIterator", "writeReplace", "()Ljava/lang/Object;", "registerModification", "n", "ensureExtraCapacity", "extraCapacity", "shouldCompact", "(I)Z", "minCapacity", "ensureCapacity", "allocateValuesArray", "()[Ljava/lang/Object;", "hash", "updateHashArray", "compact", "(Z)V", "newHashSize", "rehash", az.aC, "putRehash", "findKey", "findValue", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "removeEntryAt", "removedHash", "removeHashAt", "contentEquals", "(Ljava/util/Map;)Z", "putEntry", "putAllEntries", "[Ljava/lang/Object;", "[I", "I", "hashShift", "modCount", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "getSize", "Lkotlin/collections/builders/i;", "keysView", "Lkotlin/collections/builders/i;", "Lkotlin/collections/builders/j;", "valuesView", "Lkotlin/collections/builders/j;", "Lkotlin/collections/builders/h;", "entriesView", "Lkotlin/collections/builders/h;", "isReadOnly", "Z", "isReadOnly$kotlin_stdlib", "", "getKeys", "()Ljava/util/Set;", "keys", "", "getValues", "()Ljava/util/Collection;", "values", "", "getEntries", "entries", "getCapacity$kotlin_stdlib", "capacity", "getHashSize", "hashSize", "Companion", "kotlin/collections/builders/c", "androidx/core/view/T", "kotlin/collections/builders/e", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, p065ec.e {
    public static final c Companion = new c();
    private static final MapBuilder Empty;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;
    private h entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private K[] keysArray;
    private i keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private V[] valuesArray;
    private j valuesView;

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        Empty = mapBuilder;
    }

    private MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i3, int i10) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i3;
        this.length = i10;
        c cVar = Companion;
        int hashSize = getHashSize();
        cVar.getClass();
        this.hashShift = Integer.numberOfLeadingZeros(hashSize) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V[] allocateValuesArray() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        if (capacity$kotlin_stdlib < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        V[] vArr2 = (V[]) new Object[capacity$kotlin_stdlib];
        this.valuesArray = vArr2;
        return vArr2;
    }

    private final void compact(boolean updateHashArray) {
        int i3;
        V[] vArr = this.valuesArray;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i3 = this.length;
            if (i10 >= i3) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i12 = iArr[i10];
            if (i12 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i11] = kArr[i10];
                if (vArr != null) {
                    vArr[i11] = vArr[i10];
                }
                if (updateHashArray) {
                    iArr[i11] = i12;
                    this.hashArray[i12] = i11 + 1;
                }
                i11++;
            }
            i10++;
        }
        F0.a.Y(this.keysArray, i11, i3);
        if (vArr != null) {
            F0.a.Y(vArr, i11, this.length);
        }
        this.length = i11;
    }

    private final boolean contentEquals(Map<?, ?> other) {
        return size() == other.size() && containsAllEntries$kotlin_stdlib(other.entrySet());
    }

    private final void ensureCapacity(int minCapacity) {
        V[] vArr;
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > getCapacity$kotlin_stdlib()) {
            C1933c c1933c = AbstractC1936f.Companion;
            int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
            c1933c.getClass();
            int iE = C1933c.e(capacity$kotlin_stdlib, minCapacity);
            K[] kArr = this.keysArray;
            kotlin.jvm.internal.h.g(kArr, "<this>");
            K[] kArr2 = (K[]) Arrays.copyOf(kArr, iE);
            kotlin.jvm.internal.h.f(kArr2, "copyOf(...)");
            this.keysArray = kArr2;
            V[] vArr2 = this.valuesArray;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, iE);
                kotlin.jvm.internal.h.f(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.valuesArray = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iE);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            Companion.getClass();
            if (iE < 1) {
                iE = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(iE * 3);
            if (iHighestOneBit > getHashSize()) {
                rehash(iHighestOneBit);
            }
        }
    }

    private final void ensureExtraCapacity(int n6) {
        if (shouldCompact(n6)) {
            compact(true);
        } else {
            ensureCapacity(this.length + n6);
        }
    }

    private final int findKey(K key) {
        int iHash = hash(key);
        int i3 = this.maxProbeDistance;
        while (true) {
            int i10 = this.hashArray[iHash];
            if (i10 == 0) {
                return -1;
            }
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (kotlin.jvm.internal.h.b(this.keysArray[i11], key)) {
                    return i11;
                }
            }
            i3--;
            if (i3 < 0) {
                return -1;
            }
            iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
        }
    }

    private final int findValue(V value) {
        int i3 = this.length;
        while (true) {
            i3--;
            if (i3 < 0) {
                return -1;
            }
            if (this.presenceArray[i3] >= 0) {
                V[] vArr = this.valuesArray;
                kotlin.jvm.internal.h.d(vArr);
                if (kotlin.jvm.internal.h.b(vArr[i3], value)) {
                    return i3;
                }
            }
        }
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    private final int hash(K key) {
        return ((key != null ? key.hashCode() : 0) * MAGIC) >>> this.hashShift;
    }

    private final boolean putAllEntries(Collection<? extends Map.Entry<? extends K, ? extends V>> from) {
        boolean z10 = false;
        if (from.isEmpty()) {
            return false;
        }
        ensureExtraCapacity(from.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = from.iterator();
        while (it.hasNext()) {
            if (putEntry(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean putEntry(Map.Entry<? extends K, ? extends V> entry) {
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
        V[] vArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib >= 0) {
            vArrAllocateValuesArray[iAddKey$kotlin_stdlib] = entry.getValue();
            return true;
        }
        int i3 = (-iAddKey$kotlin_stdlib) - 1;
        if (kotlin.jvm.internal.h.b(entry.getValue(), vArrAllocateValuesArray[i3])) {
            return false;
        }
        vArrAllocateValuesArray[i3] = entry.getValue();
        return true;
    }

    private final boolean putRehash(int i3) {
        int iHash = hash(this.keysArray[i3]);
        int i10 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iHash] == 0) {
                iArr[iHash] = i3 + 1;
                this.presenceArray[i3] = iHash;
                return true;
            }
            i10--;
            if (i10 < 0) {
                return false;
            }
            iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
        }
    }

    private final void registerModification() {
        this.modCount++;
    }

    private final void rehash(int newHashSize) {
        registerModification();
        int i3 = 0;
        if (this.length > size()) {
            compact(false);
        }
        this.hashArray = new int[newHashSize];
        Companion.getClass();
        this.hashShift = Integer.numberOfLeadingZeros(newHashSize) + 1;
        while (i3 < this.length) {
            int i10 = i3 + 1;
            if (!putRehash(i3)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i3 = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeEntryAt(int index) {
        K[] kArr = this.keysArray;
        kotlin.jvm.internal.h.g(kArr, "<this>");
        kArr[index] = null;
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            vArr[index] = null;
        }
        removeHashAt(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = size() - 1;
        registerModification();
    }

    private final void removeHashAt(int removedHash) {
        int i3 = this.maxProbeDistance * 2;
        int hashSize = getHashSize() / 2;
        if (i3 > hashSize) {
            i3 = hashSize;
        }
        int i10 = i3;
        int i11 = 0;
        int i12 = removedHash;
        do {
            removedHash = removedHash == 0 ? getHashSize() - 1 : removedHash - 1;
            i11++;
            if (i11 > this.maxProbeDistance) {
                this.hashArray[i12] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i13 = iArr[removedHash];
            if (i13 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i13 < 0) {
                iArr[i12] = -1;
            } else {
                int i14 = i13 - 1;
                if (((hash(this.keysArray[i14]) - removedHash) & (getHashSize() - 1)) >= i11) {
                    this.hashArray[i12] = i13;
                    this.presenceArray[i14] = i12;
                }
                i10--;
            }
            i12 = removedHash;
            i11 = 0;
            i10--;
        } while (i10 >= 0);
        this.hashArray[i12] = -1;
    }

    private final boolean shouldCompact(int extraCapacity) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i3 = this.length;
        int i10 = capacity$kotlin_stdlib - i3;
        int size = i3 - size();
        return i10 < extraCapacity && i10 + size >= extraCapacity && size >= getCapacity$kotlin_stdlib() / 4;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int addKey$kotlin_stdlib(K key) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iHash = hash(key);
            int i3 = this.maxProbeDistance * 2;
            int hashSize = getHashSize() / 2;
            if (i3 > hashSize) {
                i3 = hashSize;
            }
            int i10 = 0;
            while (true) {
                int i11 = this.hashArray[iHash];
                if (i11 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        ensureExtraCapacity(1);
                        break;
                    }
                    int i12 = this.length;
                    int i13 = i12 + 1;
                    this.length = i13;
                    this.keysArray[i12] = key;
                    this.presenceArray[i12] = iHash;
                    this.hashArray[iHash] = i13;
                    this.size = size() + 1;
                    registerModification();
                    if (i10 > this.maxProbeDistance) {
                        this.maxProbeDistance = i10;
                    }
                    return i12;
                }
                if (kotlin.jvm.internal.h.b(this.keysArray[i11 - 1], key)) {
                    return -i11;
                }
                i10++;
                if (i10 > i3) {
                    rehash(getHashSize() * 2);
                    break;
                }
                iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
            }
        }
    }

    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = Empty;
        kotlin.jvm.internal.h.e(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i3 = this.length - 1;
        if (i3 >= 0) {
            int i10 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    this.hashArray[i11] = 0;
                    iArr[i10] = -1;
                }
                if (i10 == i3) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        F0.a.Y(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            F0.a.Y(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        registerModification();
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> m2) {
        kotlin.jvm.internal.h.g(m2, "m");
        for (Object obj : m2) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.h.g(entry, "entry");
        int iFindKey = findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.h.d(vArr);
        return kotlin.jvm.internal.h.b(vArr[iFindKey], entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return findKey(key) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return findValue(value) >= 0;
    }

    public final d entriesIterator$kotlin_stdlib() {
        return new d(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (other != this) {
            return (other instanceof Map) && contentEquals((Map) other);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object key) {
        int iFindKey = findKey(key);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.h.d(vArr);
        return vArr[iFindKey];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set<Map.Entry<K, V>> getEntries() {
        h hVar = this.entriesView;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this);
        this.entriesView = hVar2;
        return hVar2;
    }

    public Set<K> getKeys() {
        i iVar = this.keysView;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.keysView = iVar2;
        return iVar2;
    }

    public int getSize() {
        return this.size;
    }

    public Collection<V> getValues() {
        j jVar = this.valuesView;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this);
        this.valuesView = jVar2;
        return jVar2;
    }

    @Override // java.util.Map
    public int hashCode() {
        d dVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i3 = 0;
        while (dVarEntriesIterator$kotlin_stdlib.hasNext()) {
            int i10 = dVarEntriesIterator$kotlin_stdlib.f12729a;
            MapBuilder mapBuilder = (MapBuilder) dVarEntriesIterator$kotlin_stdlib.f12731d;
            if (i10 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i11 = dVarEntriesIterator$kotlin_stdlib.f12729a;
            dVarEntriesIterator$kotlin_stdlib.f12729a = i11 + 1;
            dVarEntriesIterator$kotlin_stdlib.f12730b = i11;
            Object obj = mapBuilder.keysArray[dVarEntriesIterator$kotlin_stdlib.f12730b];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mapBuilder.valuesArray;
            kotlin.jvm.internal.h.d(objArr);
            Object obj2 = objArr[dVarEntriesIterator$kotlin_stdlib.f12730b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dVarEntriesIterator$kotlin_stdlib.f();
            i3 += iHashCode ^ iHashCode2;
        }
        return i3;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: isReadOnly$kotlin_stdlib, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    public final f keysIterator$kotlin_stdlib() {
        return new f(this);
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(key);
        V[] vArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib >= 0) {
            vArrAllocateValuesArray[iAddKey$kotlin_stdlib] = value;
            return null;
        }
        int i3 = (-iAddKey$kotlin_stdlib) - 1;
        V v3 = vArrAllocateValuesArray[i3];
        vArrAllocateValuesArray[i3] = value;
        return v3;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        kotlin.jvm.internal.h.g(from, "from");
        checkIsMutable$kotlin_stdlib();
        putAllEntries(from.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object key) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(key);
        if (iFindKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.h.d(vArr);
        V v3 = vArr[iFindKey];
        removeEntryAt(iFindKey);
        return v3;
    }

    public final boolean removeEntry$kotlin_stdlib(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.h.g(entry, "entry");
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        kotlin.jvm.internal.h.d(vArr);
        if (!kotlin.jvm.internal.h.b(vArr[iFindKey], entry.getValue())) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    public final boolean removeKey$kotlin_stdlib(K key) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(key);
        if (iFindKey < 0) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V element) {
        checkIsMutable$kotlin_stdlib();
        int iFindValue = findValue(element);
        if (iFindValue < 0) {
            return false;
        }
        removeEntryAt(iFindValue);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        d dVarEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i3 = 0;
        while (dVarEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i3 > 0) {
                sb2.append(", ");
            }
            int i10 = dVarEntriesIterator$kotlin_stdlib.f12729a;
            MapBuilder mapBuilder = (MapBuilder) dVarEntriesIterator$kotlin_stdlib.f12731d;
            if (i10 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            int i11 = dVarEntriesIterator$kotlin_stdlib.f12729a;
            dVarEntriesIterator$kotlin_stdlib.f12729a = i11 + 1;
            dVarEntriesIterator$kotlin_stdlib.f12730b = i11;
            Object obj = mapBuilder.keysArray[dVarEntriesIterator$kotlin_stdlib.f12730b];
            if (obj == mapBuilder) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = mapBuilder.valuesArray;
            kotlin.jvm.internal.h.d(objArr);
            Object obj2 = objArr[dVarEntriesIterator$kotlin_stdlib.f12730b];
            if (obj2 == mapBuilder) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            dVarEntriesIterator$kotlin_stdlib.f();
            i3++;
        }
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    public final g valuesIterator$kotlin_stdlib() {
        return new g(this);
    }

    public MapBuilder() {
        this(8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MapBuilder(int i3) {
        if (i3 >= 0) {
            Object[] objArr = new Object[i3];
            int[] iArr = new int[i3];
            Companion.getClass();
            this(objArr, null, iArr, new int[Integer.highestOneBit((i3 < 1 ? 1 : i3) * 3)], 2, 0);
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
