package com.google.common.collect;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.common.collect.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1253n3 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static AbstractC1253n3 allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static AbstractC1253n3 arbitrary() {
        return AbstractC1248m3.f21922a;
    }

    public static <T> AbstractC1253n3 explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    public static <T> AbstractC1253n3 from(Comparator<T> comparator) {
        return comparator instanceof AbstractC1253n3 ? (AbstractC1253n3) comparator : new ComparatorOrdering(comparator);
    }

    public static <C extends Comparable> AbstractC1253n3 natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static AbstractC1253n3 usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    public <U> AbstractC1253n3 compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new CompoundOrdering(this, comparator);
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i3) {
        return reverse().leastOf(iterable, i3);
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i3) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i3) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i3) {
                    array = Arrays.copyOf(array, i3);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i3);
    }

    public <S> AbstractC1253n3 lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S> AbstractC1253n3 nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S> AbstractC1253n3 nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2> AbstractC1253n3 onKeys() {
        return onResultOf(Maps$EntryFunction.KEY);
    }

    public <F> AbstractC1253n3 onResultOf(com.google.common.base.p pVar) {
        return new ByFunctionOrdering(pVar, this);
    }

    public <S> AbstractC1253n3 reverse() {
        return new ReverseOrdering(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : AbstractC1187a2.O(iterable.iterator())).toArray();
        Arrays.sort(array, this);
        return AbstractC1187a2.N(Arrays.asList(array));
    }

    public static <T> AbstractC1253n3 explicit(T t3, T... tArr) {
        return explicit(new Lists$OnePlusArrayList(t3, tArr));
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i3) {
        return reverse().leastOf(it, i3);
    }

    public static <T> AbstractC1253n3 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    @Deprecated
    public static <T> AbstractC1253n3 from(AbstractC1253n3 abstractC1253n3) {
        abstractC1253n3.getClass();
        return abstractC1253n3;
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e10, E e11) {
        return compare(e10, e11) >= 0 ? e10 : e11;
    }

    public <E> E min(E e10, E e11) {
        return compare(e10, e11) <= 0 ? e10 : e11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e10, E e11, E e12, E... eArr) {
        E e13 = (E) max(max(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) max(e13, e14);
        }
        return e13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e10, E e11, E e12, E... eArr) {
        E e13 = (E) min(min(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) min(e13, e14);
        }
        return e13;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[LOOP:1: B:61:0x0101->B:113:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
    /* JADX WARN: Code duplicated, block: B:64:0x0111  */
    /* JADX WARN: Code duplicated, block: B:66:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:78:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0156  */
    public <E> List<E> leastOf(Iterator<E> it, int i3) {
        int iNumberOfLeadingZeros;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Object obj;
        int i15;
        int i16;
        it.getClass();
        AbstractC1187a2.o(i3, "k");
        if (i3 == 0 || !it.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i3 >= 1073741823) {
            ArrayList arrayListO = AbstractC1187a2.O(it);
            Collections.sort(arrayListO, this);
            if (arrayListO.size() > i3) {
                arrayListO.subList(i3, arrayListO.size()).clear();
            }
            arrayListO.trimToSize();
            return Collections.unmodifiableList(arrayListO);
        }
        B5.b bVar = new B5.b();
        com.google.common.base.y.e(i3, "k (%s) must be >= 0", i3 >= 0);
        com.google.common.base.y.e(i3, "k (%s) must be <= Integer.MAX_VALUE / 2", i3 <= 1073741823);
        long j = ((long) i3) * ((long) 2);
        int i17 = (int) j;
        p289y3.a.k(i3, 2, "checkedMultiply", j == ((long) i17));
        bVar.f320b = new Object[i17];
        bVar.f319a = 0;
        bVar.c = null;
        Object[] objArr = (Object[]) bVar.f320b;
        while (true) {
            int iMax = 0;
            if (it.hasNext()) {
                E next = it.next();
                if (i3 != 0) {
                    int i18 = bVar.f319a;
                    if (i18 == 0) {
                        objArr[0] = next;
                        bVar.c = next;
                        bVar.f319a = 1;
                    } else if (i18 < i3) {
                        bVar.f319a = i18 + 1;
                        objArr[i18] = next;
                        if (compare(next, bVar.c) > 0) {
                            bVar.c = next;
                        }
                    } else if (compare(next, bVar.c) < 0) {
                        int i19 = bVar.f319a;
                        int i20 = i19 + 1;
                        bVar.f319a = i20;
                        objArr[i19] = next;
                        int i21 = i3 * 2;
                        if (i20 == i21) {
                            int i22 = i21 - 1;
                            RoundingMode roundingMode = RoundingMode.CEILING;
                            if (i22 > 0) {
                                switch (com.google.common.math.c.f22029a[roundingMode.ordinal()]) {
                                    case 1:
                                        p289y3.a.o((((i21 + (-2)) & i22) == 0) & (i22 > 0));
                                    case 2:
                                    case 3:
                                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i22);
                                        i10 = iNumberOfLeadingZeros * 3;
                                        i11 = 0;
                                        i12 = i22;
                                        i13 = 0;
                                        while (iMax < i12) {
                                            int i23 = ((iMax + i12) + 1) >>> 1;
                                            obj = objArr[i23];
                                            objArr[i23] = objArr[i12];
                                            i15 = iMax;
                                            i16 = i15;
                                            while (i15 < i12) {
                                                if (compare(objArr[i15], obj) < 0) {
                                                    Object obj2 = objArr[i16];
                                                    objArr[i16] = objArr[i15];
                                                    objArr[i15] = obj2;
                                                    i16++;
                                                }
                                                i15++;
                                            }
                                            objArr[i12] = objArr[i16];
                                            objArr[i16] = obj;
                                            if (i16 <= i3) {
                                                if (i16 < i3) {
                                                    iMax = Math.max(i16, iMax + 1);
                                                    i11 = i16;
                                                }
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                for (i14 = i11 + 1; i14 < i3; i14++) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                            } else {
                                                i12 = i16 - 1;
                                            }
                                            i13++;
                                            if (i13 >= i10) {
                                                Arrays.sort(objArr, iMax, i12 + 1, this);
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                while (i14 < i3) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        bVar.f319a = i3;
                                        bVar.c = objArr[i11];
                                        while (i14 < i3) {
                                            if (compare(objArr[i14], bVar.c) > 0) {
                                                bVar.c = objArr[i14];
                                            }
                                        }
                                        break;
                                    case 4:
                                    case 5:
                                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(i21 - 2);
                                        i10 = iNumberOfLeadingZeros * 3;
                                        i11 = 0;
                                        i12 = i22;
                                        i13 = 0;
                                        while (iMax < i12) {
                                            int i24 = ((iMax + i12) + 1) >>> 1;
                                            obj = objArr[i24];
                                            objArr[i24] = objArr[i12];
                                            i15 = iMax;
                                            i16 = i15;
                                            while (i15 < i12) {
                                                if (compare(objArr[i15], obj) < 0) {
                                                    Object obj3 = objArr[i16];
                                                    objArr[i16] = objArr[i15];
                                                    objArr[i15] = obj3;
                                                    i16++;
                                                }
                                                i15++;
                                            }
                                            objArr[i12] = objArr[i16];
                                            objArr[i16] = obj;
                                            if (i16 <= i3) {
                                                if (i16 < i3) {
                                                    iMax = Math.max(i16, iMax + 1);
                                                    i11 = i16;
                                                }
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                while (i14 < i3) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                            } else {
                                                i12 = i16 - 1;
                                            }
                                            i13++;
                                            if (i13 >= i10) {
                                                Arrays.sort(objArr, iMax, i12 + 1, this);
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                while (i14 < i3) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        bVar.f319a = i3;
                                        bVar.c = objArr[i11];
                                        while (i14 < i3) {
                                            if (compare(objArr[i14], bVar.c) > 0) {
                                                bVar.c = objArr[i14];
                                            }
                                        }
                                        break;
                                    case 6:
                                    case 7:
                                    case 8:
                                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i22);
                                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros2) - i22))) >>> 31);
                                        i10 = iNumberOfLeadingZeros * 3;
                                        i11 = 0;
                                        i12 = i22;
                                        i13 = 0;
                                        while (iMax < i12) {
                                            int i25 = ((iMax + i12) + 1) >>> 1;
                                            obj = objArr[i25];
                                            objArr[i25] = objArr[i12];
                                            i15 = iMax;
                                            i16 = i15;
                                            while (i15 < i12) {
                                                if (compare(objArr[i15], obj) < 0) {
                                                    Object obj4 = objArr[i16];
                                                    objArr[i16] = objArr[i15];
                                                    objArr[i15] = obj4;
                                                    i16++;
                                                }
                                                i15++;
                                            }
                                            objArr[i12] = objArr[i16];
                                            objArr[i16] = obj;
                                            if (i16 <= i3) {
                                                if (i16 < i3) {
                                                    iMax = Math.max(i16, iMax + 1);
                                                    i11 = i16;
                                                }
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                while (i14 < i3) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                            } else {
                                                i12 = i16 - 1;
                                            }
                                            i13++;
                                            if (i13 >= i10) {
                                                Arrays.sort(objArr, iMax, i12 + 1, this);
                                                bVar.f319a = i3;
                                                bVar.c = objArr[i11];
                                                while (i14 < i3) {
                                                    if (compare(objArr[i14], bVar.c) > 0) {
                                                        bVar.c = objArr[i14];
                                                    }
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        bVar.f319a = i3;
                                        bVar.c = objArr[i11];
                                        while (i14 < i3) {
                                            if (compare(objArr[i14], bVar.c) > 0) {
                                                bVar.c = objArr[i14];
                                            }
                                        }
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            } else {
                                throw new IllegalArgumentException(androidx.appcompat.widget.d1.m(i22, "x (", ") must be > 0"));
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                Arrays.sort(objArr, 0, bVar.f319a, this);
                if (bVar.f319a > i3) {
                    Arrays.fill(objArr, i3, objArr.length, (Object) null);
                    bVar.f319a = i3;
                    bVar.c = objArr[i3 - 1];
                }
                return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, bVar.f319a)));
            }
        }
    }
}
