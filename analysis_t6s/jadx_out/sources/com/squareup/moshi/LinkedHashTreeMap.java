package com.squareup.moshi;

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
/* JADX INFO: loaded from: classes4.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new P0.a(13);
    Comparator<? super K> comparator;
    private t entrySet;
    final v header;
    private u keySet;
    int modCount;
    int size;
    v[] table;
    int threshold;

    public LinkedHashTreeMap() {
        this(null);
    }

    private void doubleCapacity() {
        v[] vVarArrDoubleCapacity = doubleCapacity(this.table);
        this.table = vVarArrDoubleCapacity;
        this.threshold = (vVarArrDoubleCapacity.length / 4) + (vVarArrDoubleCapacity.length / 2);
    }

    private boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void rebalance(v vVar, boolean z10) {
        while (vVar != null) {
            v vVar2 = vVar.f26022b;
            v vVar3 = vVar.c;
            int i3 = vVar2 != null ? vVar2.f26028i : 0;
            int i10 = vVar3 != null ? vVar3.f26028i : 0;
            int i11 = i3 - i10;
            if (i11 == -2) {
                v vVar4 = vVar3.f26022b;
                v vVar5 = vVar3.c;
                int i12 = (vVar4 != null ? vVar4.f26028i : 0) - (vVar5 != null ? vVar5.f26028i : 0);
                if (i12 == -1 || (i12 == 0 && !z10)) {
                    rotateLeft(vVar);
                } else {
                    rotateRight(vVar3);
                    rotateLeft(vVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 2) {
                v vVar6 = vVar2.f26022b;
                v vVar7 = vVar2.c;
                int i13 = (vVar6 != null ? vVar6.f26028i : 0) - (vVar7 != null ? vVar7.f26028i : 0);
                if (i13 == 1 || (i13 == 0 && !z10)) {
                    rotateRight(vVar);
                } else {
                    rotateLeft(vVar2);
                    rotateRight(vVar);
                }
                if (z10) {
                    return;
                }
            } else if (i11 == 0) {
                vVar.f26028i = i3 + 1;
                if (z10) {
                    return;
                }
            } else {
                vVar.f26028i = Math.max(i3, i10) + 1;
                if (!z10) {
                    return;
                }
            }
            vVar = vVar.f26021a;
        }
    }

    private void replaceInParent(v vVar, v vVar2) {
        v vVar3 = vVar.f26021a;
        vVar.f26021a = null;
        if (vVar2 != null) {
            vVar2.f26021a = vVar3;
        }
        if (vVar3 == null) {
            int i3 = vVar.f26026g;
            v[] vVarArr = this.table;
            vVarArr[i3 & (vVarArr.length - 1)] = vVar2;
        } else if (vVar3.f26022b == vVar) {
            vVar3.f26022b = vVar2;
        } else {
            vVar3.c = vVar2;
        }
    }

    private void rotateLeft(v vVar) {
        v vVar2 = vVar.f26022b;
        v vVar3 = vVar.c;
        v vVar4 = vVar3.f26022b;
        v vVar5 = vVar3.c;
        vVar.c = vVar4;
        if (vVar4 != null) {
            vVar4.f26021a = vVar;
        }
        replaceInParent(vVar, vVar3);
        vVar3.f26022b = vVar;
        vVar.f26021a = vVar3;
        int iMax = Math.max(vVar2 != null ? vVar2.f26028i : 0, vVar4 != null ? vVar4.f26028i : 0) + 1;
        vVar.f26028i = iMax;
        vVar3.f26028i = Math.max(iMax, vVar5 != null ? vVar5.f26028i : 0) + 1;
    }

    private void rotateRight(v vVar) {
        v vVar2 = vVar.f26022b;
        v vVar3 = vVar.c;
        v vVar4 = vVar2.f26022b;
        v vVar5 = vVar2.c;
        vVar.f26022b = vVar5;
        if (vVar5 != null) {
            vVar5.f26021a = vVar;
        }
        replaceInParent(vVar, vVar2);
        vVar2.c = vVar;
        vVar.f26021a = vVar2;
        int iMax = Math.max(vVar3 != null ? vVar3.f26028i : 0, vVar5 != null ? vVar5.f26028i : 0) + 1;
        vVar.f26028i = iMax;
        vVar2.f26028i = Math.max(iMax, vVar4 != null ? vVar4.f26028i : 0) + 1;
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
        v vVar = this.header;
        v vVar2 = vVar.f26023d;
        while (vVar2 != vVar) {
            v vVar3 = vVar2.f26023d;
            vVar2.f26024e = null;
            vVar2.f26023d = null;
            vVar2 = vVar3;
        }
        vVar.f26024e = vVar;
        vVar.f26023d = vVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        t tVar = this.entrySet;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this);
        this.entrySet = tVar2;
        return tVar2;
    }

    public v find(K k, boolean z10) {
        int iCompareTo;
        v vVar;
        Comparator<? super K> comparator = this.comparator;
        v[] vVarArr = this.table;
        int iSecondaryHash = secondaryHash(k.hashCode());
        int length = (vVarArr.length - 1) & iSecondaryHash;
        v vVar2 = vVarArr[length];
        if (vVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k : null;
            while (true) {
                A.j jVar = (Object) vVar2.f26025f;
                iCompareTo = comparable != null ? comparable.compareTo(jVar) : comparator.compare(k, jVar);
                if (iCompareTo == 0) {
                    return vVar2;
                }
                v vVar3 = iCompareTo < 0 ? vVar2.f26022b : vVar2.c;
                if (vVar3 == null) {
                    break;
                }
                vVar2 = vVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i3 = iCompareTo;
        if (!z10) {
            return null;
        }
        v vVar4 = this.header;
        if (vVar2 != null) {
            v vVar5 = vVar2;
            vVar = new v(vVar5, k, iSecondaryHash, vVar4, vVar4.f26024e);
            if (i3 < 0) {
                vVar5.f26022b = vVar;
            } else {
                vVar5.c = vVar;
            }
            rebalance(vVar5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
            }
            vVar = new v(vVar2, k, iSecondaryHash, vVar4, vVar4.f26024e);
            vVarArr[length] = vVar;
        }
        int i10 = this.size;
        this.size = i10 + 1;
        if (i10 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return vVar;
    }

    public v findByEntry(Map.Entry<?, ?> entry) {
        v vVarFindByObject = findByObject(entry.getKey());
        if (vVarFindByObject == null || !equal(vVarFindByObject.f26027h, entry.getValue())) {
            return null;
        }
        return vVarFindByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v findByObject(Object obj) {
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
        v vVarFindByObject = findByObject(obj);
        if (vVarFindByObject != null) {
            return (V) vVarFindByObject.f26027h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        u uVar = this.keySet;
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(this);
        this.keySet = uVar2;
        return uVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v3) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        v vVarFind = find(k, true);
        V v8 = (V) vVarFind.f26027h;
        vVarFind.f26027h = v3;
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        v vVarRemoveInternalByKey = removeInternalByKey(obj);
        if (vVarRemoveInternalByKey != null) {
            return (V) vVarRemoveInternalByKey.f26027h;
        }
        return null;
    }

    public void removeInternal(v vVar, boolean z10) {
        v vVar2;
        v vVar3;
        int i3;
        if (z10) {
            v vVar4 = vVar.f26024e;
            vVar4.f26023d = vVar.f26023d;
            vVar.f26023d.f26024e = vVar4;
            vVar.f26024e = null;
            vVar.f26023d = null;
        }
        v vVar5 = vVar.f26022b;
        v vVar6 = vVar.c;
        v vVar7 = vVar.f26021a;
        int i10 = 0;
        if (vVar5 == null || vVar6 == null) {
            if (vVar5 != null) {
                replaceInParent(vVar, vVar5);
                vVar.f26022b = null;
            } else if (vVar6 != null) {
                replaceInParent(vVar, vVar6);
                vVar.c = null;
            } else {
                replaceInParent(vVar, null);
            }
            rebalance(vVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (vVar5.f26028i > vVar6.f26028i) {
            v vVar8 = vVar5.c;
            while (true) {
                v vVar9 = vVar8;
                vVar3 = vVar5;
                vVar5 = vVar9;
                if (vVar5 == null) {
                    break;
                } else {
                    vVar8 = vVar5.c;
                }
            }
        } else {
            v vVar10 = vVar6.f26022b;
            while (true) {
                vVar2 = vVar6;
                vVar6 = vVar10;
                if (vVar6 == null) {
                    break;
                } else {
                    vVar10 = vVar6.f26022b;
                }
            }
            vVar3 = vVar2;
        }
        removeInternal(vVar3, false);
        v vVar11 = vVar.f26022b;
        if (vVar11 != null) {
            i3 = vVar11.f26028i;
            vVar3.f26022b = vVar11;
            vVar11.f26021a = vVar3;
            vVar.f26022b = null;
        } else {
            i3 = 0;
        }
        v vVar12 = vVar.c;
        if (vVar12 != null) {
            i10 = vVar12.f26028i;
            vVar3.c = vVar12;
            vVar12.f26021a = vVar3;
            vVar.c = null;
        }
        vVar3.f26028i = Math.max(i3, i10) + 1;
        replaceInParent(vVar, vVar3);
    }

    public v removeInternalByKey(Object obj) {
        v vVarFindByObject = findByObject(obj);
        if (vVarFindByObject != null) {
            removeInternal(vVarFindByObject, true);
        }
        return vVarFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.header = new v();
        this.table = new v[16];
        this.threshold = 12;
    }

    public static <K, V> v[] doubleCapacity(v[] vVarArr) {
        v vVar;
        v vVar2;
        v vVar3;
        int length = vVarArr.length;
        v[] vVarArr2 = new v[length * 2];
        D d10 = new D();
        D d11 = new D();
        for (int i3 = 0; i3 < length; i3++) {
            v vVar4 = vVarArr[i3];
            if (vVar4 != null) {
                v vVar5 = null;
                v vVar6 = null;
                for (v vVar7 = vVar4; vVar7 != null; vVar7 = vVar7.f26022b) {
                    vVar7.f26021a = vVar6;
                    vVar6 = vVar7;
                }
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (vVar6 != null) {
                        v vVar8 = vVar6.f26021a;
                        vVar6.f26021a = null;
                        v vVar9 = vVar6.c;
                        while (true) {
                            v vVar10 = vVar9;
                            vVar = vVar8;
                            vVar8 = vVar10;
                            if (vVar8 == null) {
                                break;
                            }
                            vVar8.f26021a = vVar;
                            vVar9 = vVar8.f26022b;
                        }
                    } else {
                        vVar = vVar6;
                        vVar6 = null;
                    }
                    if (vVar6 == null) {
                        break;
                    }
                    if ((vVar6.f26026g & length) == 0) {
                        i10++;
                    } else {
                        i11++;
                    }
                    vVar6 = vVar;
                }
                d10.f10688a = ((Integer.highestOneBit(i10) * 2) - 1) - i10;
                d10.c = 0;
                d10.f10689b = 0;
                d10.f10690d = null;
                d11.f10688a = ((Integer.highestOneBit(i11) * 2) - 1) - i11;
                d11.c = 0;
                d11.f10689b = 0;
                d11.f10690d = null;
                v vVar11 = null;
                while (vVar4 != null) {
                    vVar4.f26021a = vVar11;
                    vVar11 = vVar4;
                    vVar4 = vVar4.f26022b;
                }
                while (true) {
                    if (vVar11 != null) {
                        v vVar12 = vVar11.f26021a;
                        vVar11.f26021a = null;
                        v vVar13 = vVar11.c;
                        while (true) {
                            v vVar14 = vVar13;
                            vVar2 = vVar12;
                            vVar12 = vVar14;
                            if (vVar12 == null) {
                                break;
                            }
                            vVar12.f26021a = vVar2;
                            vVar13 = vVar12.f26022b;
                        }
                    } else {
                        vVar2 = vVar11;
                        vVar11 = null;
                    }
                    if (vVar11 == null) {
                        break;
                    }
                    if ((vVar11.f26026g & length) == 0) {
                        d10.b(vVar11);
                    } else {
                        d11.b(vVar11);
                    }
                    vVar11 = vVar2;
                }
                if (i10 > 0) {
                    vVar3 = (v) d10.f10690d;
                    if (vVar3.f26021a != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    vVar3 = null;
                }
                vVarArr2[i3] = vVar3;
                int i12 = i3 + length;
                if (i11 > 0) {
                    vVar5 = (v) d11.f10690d;
                    if (vVar5.f26021a != null) {
                        throw new IllegalStateException();
                    }
                }
                vVarArr2[i12] = vVar5;
            }
        }
        return vVarArr2;
    }
}
