package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends AbstractList implements RandomAccess, u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M f34545b = new M(new t());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34546a;

    public t() {
        this.f34546a = new ArrayList();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        this.f34546a.add(i3, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f34546a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f34546a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        ArrayList arrayList = this.f34546a;
        Object obj = arrayList.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1998d) {
            AbstractC1998d abstractC1998d = (AbstractC1998d) obj;
            String strP = abstractC1998d.p();
            if (abstractC1998d.h()) {
                arrayList.set(i3, strP);
            }
            return strP;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = s.f34544a;
        try {
            String str = new String(bArr, "UTF-8");
            if (H.c(bArr, 0, bArr.length) == 0) {
                arrayList.set(i3, str);
            }
            return str;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final AbstractC1998d getByteString(int i3) {
        AbstractC1998d wVar;
        ArrayList arrayList = this.f34546a;
        Object obj = arrayList.get(i3);
        if (obj instanceof AbstractC1998d) {
            wVar = (AbstractC1998d) obj;
        } else if (obj instanceof String) {
            try {
                wVar = new w(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            wVar = new w(bArr2);
        }
        if (wVar != obj) {
            arrayList.set(i3, wVar);
        }
        return wVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f34546a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final M getUnmodifiableView() {
        return new M(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final void l(w wVar) {
        this.f34546a.add(wVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        Object objRemove = this.f34546a.remove(i3);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof AbstractC1998d) {
            return ((AbstractC1998d) objRemove).p();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = s.f34544a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        Object obj2 = this.f34546a.set(i3, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC1998d) {
            return ((AbstractC1998d) obj2).p();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = s.f34544a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f34546a.size();
    }

    public t(u uVar) {
        this.f34546a = new ArrayList(uVar.size());
        addAll(uVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        if (collection instanceof u) {
            collection = ((u) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f34546a.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
