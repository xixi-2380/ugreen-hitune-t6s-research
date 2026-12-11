package com.ugreen.care.domain.model.languagepack;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import p048d9.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/ugreen/care/domain/model/languagepack/TransitLanguage;", "", "", TmpConstant.PAYLOAD_CODE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "Companion", "d9/c", "CHINESE", "ENGLISH", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TransitLanguage {
    CHINESE("cn"),
    ENGLISH("en");

    private static final List<String> ALL_CODES;
    private final String code;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final c Companion = new c();

    static {
        EnumEntries entries = getEntries();
        ArrayList arrayList = new ArrayList(u.h0(entries));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((TransitLanguage) it.next()).code);
        }
        ALL_CODES = arrayList;
    }

    TransitLanguage(String str) {
        this.code = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }
}
