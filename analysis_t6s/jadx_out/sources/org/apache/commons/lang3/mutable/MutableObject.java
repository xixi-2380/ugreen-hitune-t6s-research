package org.apache.commons.lang3.mutable;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MutableObject<T> implements Serializable {
    private static final long serialVersionUID = 86241875189L;
    private T value;

    public MutableObject() {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return this.value.equals(((MutableObject) obj).value);
        }
        return false;
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        T t3 = this.value;
        if (t3 == null) {
            return 0;
        }
        return t3.hashCode();
    }

    public void setValue(T t3) {
        this.value = t3;
    }

    public String toString() {
        T t3 = this.value;
        return t3 == null ? TmpConstant.GROUP_ROLE_UNKNOWN : t3.toString();
    }

    public MutableObject(T t3) {
        this.value = t3;
    }
}
