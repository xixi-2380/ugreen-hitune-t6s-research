package org.apache.commons.lang3.exception;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.j;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import p052dd.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class DefaultExceptionContext implements a, Serializable {
    private static final long serialVersionUID = 20110706;
    private final List<Pair<String, Object>> contextValues = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setContextValue$0(String str, Pair pair) {
        return j.c((CharSequence) pair.getKey(), str);
    }

    @Override // p052dd.a
    public List<Pair<String, Object>> getContextEntries() {
        return this.contextValues;
    }

    @Override // p052dd.a
    public Set<String> getContextLabels() {
        HashSet hashSet = new HashSet();
        Iterator<Pair<String, Object>> it = this.contextValues.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getKey());
        }
        return hashSet;
    }

    @Override // p052dd.a
    public List<Object> getContextValues(String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair<String, Object> pair : this.contextValues) {
            if (j.c(pair.getKey(), str)) {
                arrayList.add(pair.getValue());
            }
        }
        return arrayList;
    }

    @Override // p052dd.a
    public Object getFirstContextValue(String str) {
        for (Pair<String, Object> pair : this.contextValues) {
            if (j.c(pair.getKey(), str)) {
                return pair.getValue();
            }
        }
        return null;
    }

    @Override // p052dd.a
    public String getFormattedExceptionMessage(String str) {
        String string;
        StringBuilder sb2 = new StringBuilder(256);
        if (str != null) {
            sb2.append(str);
        }
        if (!this.contextValues.isEmpty()) {
            if (sb2.length() > 0) {
                sb2.append('\n');
            }
            sb2.append("Exception Context:\n");
            int i3 = 0;
            for (Pair<String, Object> pair : this.contextValues) {
                sb2.append("\t[");
                i3++;
                sb2.append(i3);
                sb2.append(':');
                sb2.append(pair.getKey());
                sb2.append("=");
                Object value = pair.getValue();
                if (value == null) {
                    sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
                } else {
                    try {
                        string = value.toString();
                    } catch (Exception e10) {
                        StringBuilder sb3 = new StringBuilder("Exception thrown on toString(): ");
                        StringWriter stringWriter = new StringWriter();
                        e10.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                        sb3.append(stringWriter.getBuffer().toString());
                        string = sb3.toString();
                    }
                    sb2.append(string);
                }
                sb2.append("]\n");
            }
            sb2.append("---------------------------------");
        }
        return sb2.toString();
    }

    @Override // p052dd.a
    public DefaultExceptionContext addContextValue(String str, Object obj) {
        this.contextValues.add(new ImmutablePair(str, obj));
        return this;
    }

    @Override // p052dd.a
    public DefaultExceptionContext setContextValue(String str, Object obj) {
        this.contextValues.removeIf(new N7.j(str, 4));
        addContextValue(str, obj);
        return this;
    }
}
