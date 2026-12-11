package com.airbnb.lottie.parser.moshi;

import A.j;
import androidx.compose.runtime.changelist.D;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new P0.a(8);
    Comparator<? super K> comparator;
    private e entrySet;
    final g header;
    private f keySet;
    int modCount;
    int size;
    g[] table;
    int threshold;

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        g[] gVarArrDoubleCapacity = doubleCapacity(this.table);
        this.table = gVarArrDoubleCapacity;
        this.threshold = (gVarArrDoubleCapacity.length / 4) + (gVarArrDoubleCapacity.length / 2);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(g gVar, boolean z10) {
        while (gVar != null) {
            g gVar2 = gVar.f14652b;
            g gVar3 = gVar.c;
            int i3 = gVar2 != null ? gVar2.f14658i : 0;
            int i10 = gVar3 != null ? gVar3.f14658i : 0;
            int i11 = i3 - i10;
            if (i11 == -2) {
                g gVar4 = gVar3.f14652b;
                g gVar5 = gVar3.c;
                int i12 = (gVar4 != null ? gVar4.f14658i : 0) - (gVar5 != null ? gVar5.f14658i : 0);
                if (i12 == -1 || (i12 == 0 && !z10)) {
                    rotateLeft(gVar);
                } else {
                    rotateRight(gVar3);
                    rotateLeft(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 2) {
                g gVar6 = gVar2.f14652b;
                g gVar7 = gVar2.c;
                int i13 = (gVar6 != null ? gVar6.f14658i : 0) - (gVar7 != null ? gVar7.f14658i : 0);
                if (i13 == 1 || (i13 == 0 && !z10)) {
                    rotateRight(gVar);
                } else {
                    rotateLeft(gVar2);
                    rotateRight(gVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 0) {
                gVar.f14658i = i3 + 1;
                if (z10) {
                    return;
                }
            } else {
                gVar.f14658i = Math.max(i3, i10) + 1;
                if (!z10) {
                    return;
                }
            }
            gVar = gVar.f14651a;
        }
    }

    private void replaceInParent(g gVar, g gVar2) {
        g gVar3 = gVar.f14651a;
        gVar.f14651a = null;
        if (gVar2 != null) {
            gVar2.f14651a = gVar3;
        }
        if (gVar3 == null) {
            int i3 = gVar.f14656g;
            g[] gVarArr = this.table;
            gVarArr[i3 & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.f14652b == gVar) {
            gVar3.f14652b = gVar2;
        } else {
            gVar3.c = gVar2;
        }
    }

    private void rotateLeft(g gVar) {
        g gVar2 = gVar.f14652b;
        g gVar3 = gVar.c;
        g gVar4 = gVar3.f14652b;
        g gVar5 = gVar3.c;
        gVar.c = gVar4;
        if (gVar4 != null) {
            gVar4.f14651a = gVar;
        }
        replaceInParent(gVar, gVar3);
        gVar3.f14652b = gVar;
        gVar.f14651a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f14658i : 0, gVar4 != null ? gVar4.f14658i : 0) + 1;
        gVar.f14658i = iMax;
        gVar3.f14658i = Math.max(iMax, gVar5 != null ? gVar5.f14658i : 0) + 1;
    }

    private void rotateRight(g gVar) {
        g gVar2 = gVar.f14652b;
        g gVar3 = gVar.c;
        g gVar4 = gVar2.f14652b;
        g gVar5 = gVar2.c;
        gVar.f14652b = gVar5;
        if (gVar5 != null) {
            gVar5.f14651a = gVar;
        }
        replaceInParent(gVar, gVar2);
        gVar2.c = gVar;
        gVar.f14651a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f14658i : 0, gVar5 != null ? gVar5.f14658i : 0) + 1;
        gVar.f14658i = iMax;
        gVar2.f14658i = Math.max(iMax, gVar4 != null ? gVar4.f14658i : 0) + 1;
    }

    private static int secondaryHash(int i3) {
        int i10 = i3 ^ ((i3 >>> 20) ^ (i3 >>> 12));
        return (i10 >>> 4) ^ ((i10 >>> 7) ^ i10);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        g gVar = this.header;
        g gVar2 = gVar.f14653d;
        while (gVar2 != gVar) {
            g gVar3 = gVar2.f14653d;
            gVar2.f14654e = null;
            gVar2.f14653d = null;
            gVar2 = gVar3;
        }
        gVar.f14654e = gVar;
        gVar.f14653d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        e eVar = this.entrySet;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.entrySet = eVar2;
        return eVar2;
    }

    public g find(K k, boolean z10) {
        int iCompareTo;
        g gVar;
        Comparator<? super K> comparator = this.comparator;
        g[] gVarArr = this.table;
        int iSecondaryHash = secondaryHash(k.hashCode());
        int length = (gVarArr.length - 1) & iSecondaryHash;
        g gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k : null;
            while (true) {
                j jVar = (Object) gVar2.f14655f;
                iCompareTo = comparable != null ? comparable.compareTo(jVar) : comparator.compare(k, jVar);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g gVar3 = iCompareTo < 0 ? gVar2.f14652b : gVar2.c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i3 = iCompareTo;
        if (!z10) {
            return null;
        }
        g gVar4 = this.header;
        if (gVar2 != null) {
            g gVar5 = gVar2;
            gVar = new g(gVar5, k, iSecondaryHash, gVar4, gVar4.f14654e);
            if (i3 < 0) {
                gVar5.f14652b = gVar;
            } else {
                gVar5.c = gVar;
            }
            rebalance(gVar5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
            }
            gVar = new g(gVar2, k, iSecondaryHash, gVar4, gVar4.f14654e);
            gVarArr[length] = gVar;
        }
        int i10 = this.size;
        this.size = i10 + 1;
        if (i10 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return gVar;
    }

    public g findByEntry(Map.Entry<?, ?> entry) {
        g gVarFindByObject = findByObject(entry.getKey());
        if (gVarFindByObject == null || !equal(gVarFindByObject.f14657h, entry.getValue())) {
            return null;
        }
        return gVarFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            return (V) gVarFindByObject.f14657h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        f fVar = this.keySet;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        this.keySet = fVar2;
        return fVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v3) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        g gVarFind = find(k, true);
        V v8 = (V) gVarFind.f14657h;
        gVarFind.f14657h = v3;
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g gVarRemoveInternalByKey = removeInternalByKey(obj);
        if (gVarRemoveInternalByKey != null) {
            return (V) gVarRemoveInternalByKey.f14657h;
        }
        return null;
    }

    public void removeInternal(g gVar, boolean z10) {
        g gVar2;
        g gVar3;
        int i3;
        if (z10) {
            g gVar4 = gVar.f14654e;
            gVar4.f14653d = gVar.f14653d;
            gVar.f14653d.f14654e = gVar4;
            gVar.f14654e = null;
            gVar.f14653d = null;
        }
        g gVar5 = gVar.f14652b;
        g gVar6 = gVar.c;
        g gVar7 = gVar.f14651a;
        int i10 = 0;
        if (gVar5 == null || gVar6 == null) {
            if (gVar5 != null) {
                replaceInParent(gVar, gVar5);
                gVar.f14652b = null;
            } else if (gVar6 != null) {
                replaceInParent(gVar, gVar6);
                gVar.c = null;
            } else {
                replaceInParent(gVar, null);
            }
            rebalance(gVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (gVar5.f14658i > gVar6.f14658i) {
            g gVar8 = gVar5.c;
            while (true) {
                g gVar9 = gVar8;
                gVar3 = gVar5;
                gVar5 = gVar9;
                if (gVar5 == null) {
                    break;
                } else {
                    gVar8 = gVar5.c;
                }
            }
        } else {
            g gVar10 = gVar6.f14652b;
            while (true) {
                gVar2 = gVar6;
                gVar6 = gVar10;
                if (gVar6 == null) {
                    break;
                } else {
                    gVar10 = gVar6.f14652b;
                }
            }
            gVar3 = gVar2;
        }
        removeInternal(gVar3, false);
        g gVar11 = gVar.f14652b;
        if (gVar11 != null) {
            i3 = gVar11.f14658i;
            gVar3.f14652b = gVar11;
            gVar11.f14651a = gVar3;
            gVar.f14652b = null;
        } else {
            i3 = 0;
        }
        g gVar12 = gVar.c;
        if (gVar12 != null) {
            i10 = gVar12.f14658i;
            gVar3.c = gVar12;
            gVar12.f14651a = gVar3;
            gVar.c = null;
        }
        gVar3.f14658i = Math.max(i3, i10) + 1;
        replaceInParent(gVar, gVar3);
    }

    public g removeInternalByKey(Object obj) {
        g gVarFindByObject = findByObject(obj);
        if (gVarFindByObject != null) {
            removeInternal(gVarFindByObject, true);
        }
        return gVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new g();
        this.table = new g[16];
        this.threshold = 12;
    }

    public static <K, V> g[] doubleCapacity(g[] gVarArr) {
        g gVar;
        g gVar2;
        g gVar3;
        int length = gVarArr.length;
        g[] gVarArr2 = new g[length * 2];
        D d10 = new D();
        D d11 = new D();
        for (int i3 = 0; i3 < length; i3++) {
            g gVar4 = gVarArr[i3];
            if (gVar4 != null) {
                g gVar5 = null;
                g gVar6 = null;
                for (g gVar7 = gVar4; gVar7 != null; gVar7 = gVar7.f14652b) {
                    gVar7.f14651a = gVar6;
                    gVar6 = gVar7;
                }
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (gVar6 != null) {
                        g gVar8 = gVar6.f14651a;
                        gVar6.f14651a = null;
                        g gVar9 = gVar6.c;
                        while (true) {
                            g gVar10 = gVar9;
                            gVar = gVar8;
                            gVar8 = gVar10;
                            if (gVar8 == null) {
                                break;
                            }
                            gVar8.f14651a = gVar;
                            gVar9 = gVar8.f14652b;
                        }
                    } else {
                        gVar = gVar6;
                        gVar6 = null;
                    }
                    if (gVar6 == null) {
                        break;
                    }
                    if ((gVar6.f14656g & length) == 0) {
                        i10++;
                    } else {
                        i11++;
                    }
                    gVar6 = gVar;
                }
                d10.f10688a = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
                d10.c = 0;
                d10.f10689b = 0;
                d10.f10690d = null;
                d11.f10688a = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
                d11.c = 0;
                d11.f10689b = 0;
                d11.f10690d = null;
                g gVar11 = null;
                while (gVar4 != null) {
                    gVar4.f14651a = gVar11;
                    gVar11 = gVar4;
                    gVar4 = gVar4.f14652b;
                }
                while (true) {
                    if (gVar11 != null) {
                        g gVar12 = gVar11.f14651a;
                        gVar11.f14651a = null;
                        g gVar13 = gVar11.c;
                        while (true) {
                            g gVar14 = gVar13;
                            gVar2 = gVar12;
                            gVar12 = gVar14;
                            if (gVar12 == null) {
                                break;
                            }
                            gVar12.f14651a = gVar2;
                            gVar13 = gVar12.f14652b;
                        }
                    } else {
                        gVar2 = gVar11;
                        gVar11 = null;
                    }
                    if (gVar11 == null) {
                        break;
                    }
                    if ((gVar11.f14656g & length) == 0) {
                        d10.a(gVar11);
                    } else {
                        d11.a(gVar11);
                    }
                    gVar11 = gVar2;
                }
                if (i10 > 0) {
                    gVar3 = (g) d10.f10690d;
                    if (gVar3.f14651a != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    gVar3 = null;
                }
                gVarArr2[i3] = gVar3;
                int i12 = i3 + length;
                if (i11 > 0) {
                    gVar5 = (g) d11.f10690d;
                    if (gVar5.f14651a != null) {
                        throw new IllegalStateException();
                    }
                }
                gVarArr2[i12] = gVar5;
            }
        }
        return gVarArr2;
    }
}
