package com.aliyun.alink.linksdk.alcs.coap.resources;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tools.ALog;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LinkFormat {
    public static final int COAP_PERM_DELETE = 8;
    public static final int COAP_PERM_GET = 1;
    public static final int COAP_PERM_GET_POST = 3;
    public static final int COAP_PERM_NONE = 0;
    public static final int COAP_PERM_OBSERVE = 256;
    public static final int COAP_PERM_POST = 2;
    public static final int COAP_PERM_PUT = 4;
    public static final String CONTENT_TYPE = "ct";
    public static final String CONTEXT = "con";
    public static final String DOMAIN = "d";
    public static final String END_POINT = "ep";
    public static final String END_POINT_TYPE = "et";
    public static final String HOST = "h";
    public static final String INSTANCE = "ins";
    public static final String INTERFACE_DESCRIPTION = "if";
    public static final String LIFE_TIME = "lt";
    public static final String LINK = "href";
    public static final String MAX_SIZE_ESTIMATE = "sz";
    public static final String OBSERVABLE = "obs";
    public static final String RESOURCE_TYPE = "rt";
    private static final String TAG = "LinkFormat";
    public static final String TITLE = "title";
    public static final Pattern DELIMITER = Pattern.compile("\\s*,+\\s*");
    public static final Pattern SEPARATOR = Pattern.compile("\\s*;+\\s*");
    public static final Pattern WORD = Pattern.compile("\\w+");
    public static final Pattern QUOTED_STRING = Pattern.compile("\\G\".*?\"");
    public static final Pattern CARDINAL = Pattern.compile("\\G\\d+");

    public static boolean matches(Resource resource, List<String> list) {
        if (resource == null) {
            return false;
        }
        if (list == null || list.size() == 0) {
            return true;
        }
        ResourceAttributes attributes = resource.getAttributes();
        String str = resource.getPath() + resource.getName();
        for (String str2 : list) {
            int iIndexOf = str2.indexOf("=");
            if (iIndexOf != -1) {
                String strSubstring = str2.substring(0, iIndexOf);
                String strSubstring2 = str2.substring(iIndexOf + 1);
                if (strSubstring.equals(LINK)) {
                    return strSubstring2.endsWith(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD) ? str.startsWith(strSubstring2.substring(0, strSubstring2.length() - 1)) : str.equals(strSubstring2);
                }
                if (attributes.containsAttribute(strSubstring)) {
                    Iterator<String> it = attributes.getAttributeValues(strSubstring).iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        int iIndexOf2 = strSubstring2.indexOf(42);
                        if (iIndexOf2 >= 0 && iIndexOf2 < next.length()) {
                            strSubstring2 = strSubstring2.substring(0, iIndexOf2);
                            next = next.substring(0, iIndexOf2);
                        }
                        if (next.indexOf(" ") > -1) {
                            for (String str3 : next.split(" ")) {
                                if (str3.equals(strSubstring2)) {
                                    return true;
                                }
                            }
                        }
                        if (strSubstring2.equals(next)) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            } else if (attributes.getAttributeValues(str2).size() > 0) {
                return true;
            }
        }
        return false;
    }

    public static StringBuilder serializeAttribute(String str, List<String> list) {
        StringBuilder sbW = o.w(str);
        if (list == null) {
            ALog.e(TAG, "Values null");
            return sbW;
        }
        if (!list.isEmpty()) {
            boolean z10 = false;
            if (!list.get(0).equals("")) {
                sbW.append("=");
                if (list.size() > 1 || !list.get(0).matches("^[0-9]+$")) {
                    sbW.append(StringUtil.DOUBLE_QUOTE);
                    z10 = true;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    sbW.append(it.next());
                    if (it.hasNext()) {
                        sbW.append(' ');
                    }
                }
                if (z10) {
                    sbW.append(StringUtil.DOUBLE_QUOTE);
                }
            }
        }
        return sbW;
    }

    public static StringBuilder serializeAttributes(ResourceAttributes resourceAttributes) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList(resourceAttributes.getAttributeKeySet());
        Collections.sort(arrayList);
        for (String str : arrayList) {
            List<String> attributeValues = resourceAttributes.getAttributeValues(str);
            if (attributeValues != null) {
                sb2.append(";");
                sb2.append((CharSequence) serializeAttribute(str, new LinkedList(attributeValues)));
            }
        }
        return sb2;
    }

    public static StringBuilder serializeResource(Resource resource) {
        StringBuilder sbW = o.w("<");
        sbW.append(resource.getPath());
        sbW.append(resource.getName());
        sbW.append(">");
        sbW.append((CharSequence) serializeAttributes(resource.getAttributes()));
        sbW.append(",");
        return sbW;
    }

    public static String serializeTree(Resource resource) {
        StringBuilder sb2 = new StringBuilder();
        List list = Collections.EMPTY_LIST;
        Iterator<Resource> it = resource.getChildren().iterator();
        while (it.hasNext()) {
            serializeTree(it.next(), list, sb2);
        }
        if (sb2.length() > 1) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    public static void serializeTree(Resource resource, List<String> list, StringBuilder sb2) {
        if (resource.isVisible() && matches(resource, list)) {
            sb2.append((CharSequence) serializeResource(resource));
        }
        ArrayList arrayList = new ArrayList(resource.getChildren());
        Collections.sort(arrayList, new Comparator<Resource>() { // from class: com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat.1
            @Override // java.util.Comparator
            public int compare(Resource resource2, Resource resource3) {
                return resource2.getName().compareTo(resource3.getName());
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            serializeTree((Resource) it.next(), list, sb2);
        }
    }
}
