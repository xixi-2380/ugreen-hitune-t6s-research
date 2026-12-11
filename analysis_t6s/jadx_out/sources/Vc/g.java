package Vc;

import com.quick.qt.analytics.pro.az;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5391b;

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : 3];
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = az.av;
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i3 == 2 || i3 == 3) {
            objArr[1] = "iterator";
        } else if (i3 == 5 || i3 == 6 || i3 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6 && i3 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int i3 = this.f5390a;
        if (i3 == 0) {
            this.f5391b = obj;
        } else if (i3 == 1) {
            this.f5391b = new Object[]{this.f5391b, obj};
        } else {
            Object[] objArr = (Object[]) this.f5391b;
            int length = objArr.length;
            if (i3 >= length) {
                int i10 = ((length * 3) / 2) + 1;
                int i11 = i3 + 1;
                if (i10 < i11) {
                    i10 = i11;
                }
                Object[] objArr2 = new Object[i10];
                this.f5391b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f5390a] = obj;
        }
        this.f5390a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f5391b = null;
        this.f5390a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i10;
        if (i3 >= 0 && i3 < (i10 = this.f5390a)) {
            return i10 == 1 ? this.f5391b : ((Object[]) this.f5391b)[i3];
        }
        StringBuilder sbP = D0.c.p(i3, "Index: ", ", Size: ");
        sbP.append(this.f5390a);
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        int i3 = this.f5390a;
        if (i3 == 0) {
            return e.f5387a;
        }
        if (i3 == 1) {
            return new f(this);
        }
        Iterator it = super.iterator();
        if (it != null) {
            return it;
        }
        a(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        int i10;
        Object obj;
        if (i3 < 0 || i3 >= (i10 = this.f5390a)) {
            StringBuilder sbP = D0.c.p(i3, "Index: ", ", Size: ");
            sbP.append(this.f5390a);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 == 1) {
            obj = this.f5391b;
            this.f5391b = null;
        } else {
            Object[] objArr = (Object[]) this.f5391b;
            Object obj2 = objArr[i3];
            if (i10 == 2) {
                this.f5391b = objArr[1 - i3];
            } else {
                int i11 = (i10 - i3) - 1;
                if (i11 > 0) {
                    System.arraycopy(objArr, i3 + 1, objArr, i3, i11);
                }
                objArr[this.f5390a - 1] = null;
            }
            obj = obj2;
        }
        this.f5390a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int i10;
        if (i3 < 0 || i3 >= (i10 = this.f5390a)) {
            StringBuilder sbP = D0.c.p(i3, "Index: ", ", Size: ");
            sbP.append(this.f5390a);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 == 1) {
            Object obj2 = this.f5391b;
            this.f5391b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f5391b;
        Object obj3 = objArr[i3];
        objArr[i3] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5390a;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        int i3 = this.f5390a;
        if (i3 >= 2) {
            Arrays.sort((Object[]) this.f5391b, 0, i3, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            a(4);
            throw null;
        }
        int length = objArr.length;
        int i3 = this.f5390a;
        if (i3 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f5391b;
                return objArr2;
            }
            objArr[0] = this.f5391b;
        } else {
            if (length < i3) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f5391b, i3, objArr.getClass());
                if (objArrCopyOf != null) {
                    return objArrCopyOf;
                }
                a(6);
                throw null;
            }
            if (i3 != 0) {
                System.arraycopy(this.f5391b, 0, objArr, 0, i3);
            }
        }
        int i10 = this.f5390a;
        if (length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i10;
        if (i3 >= 0 && i3 <= (i10 = this.f5390a)) {
            if (i10 == 0) {
                this.f5391b = obj;
            } else if (i10 == 1 && i3 == 0) {
                this.f5391b = new Object[]{obj, this.f5391b};
            } else {
                Object[] objArr = new Object[i10 + 1];
                if (i10 == 1) {
                    objArr[0] = this.f5391b;
                } else {
                    Object[] objArr2 = (Object[]) this.f5391b;
                    System.arraycopy(objArr2, 0, objArr, 0, i3);
                    System.arraycopy(objArr2, i3, objArr, i3 + 1, this.f5390a - i3);
                }
                objArr[i3] = obj;
                this.f5391b = objArr;
            }
            this.f5390a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbP = D0.c.p(i3, "Index: ", ", Size: ");
        sbP.append(this.f5390a);
        throw new IndexOutOfBoundsException(sbP.toString());
    }
}
