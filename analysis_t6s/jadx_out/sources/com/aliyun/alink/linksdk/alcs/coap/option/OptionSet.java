package com.aliyun.alink.linksdk.alcs.coap.option;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.Utils;
import com.aliyun.alink.linksdk.tools.ALog;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OptionSet {
    private static final int MAX_OBSERVE_NO = 16777215;
    private static final String TAG = "OptionSet";
    private Integer accept;
    private BlockOption block1;
    private BlockOption block2;
    private Integer content_format;
    private List<byte[]> etag_list;
    private List<byte[]> if_match_list;
    private boolean if_none_match;
    private List<String> location_path_list;
    private List<String> location_query_list;
    private Long max_age;
    private Integer observe;
    private List<Option> others;
    private String proxy_scheme;
    private String proxy_uri;
    private Integer size1;
    private Integer size2;
    private String uri_host;
    private List<String> uri_path_list;
    private Integer uri_port;
    private List<String> uri_query_list;

    public OptionSet() {
        this.if_match_list = null;
        this.uri_host = null;
        this.etag_list = null;
        this.if_none_match = false;
        this.uri_port = null;
        this.location_path_list = null;
        this.uri_path_list = null;
        this.content_format = null;
        this.max_age = null;
        this.uri_query_list = null;
        this.accept = null;
        this.location_query_list = null;
        this.proxy_uri = null;
        this.proxy_scheme = null;
        this.block1 = null;
        this.block2 = null;
        this.size1 = null;
        this.size2 = null;
        this.observe = null;
        this.others = null;
    }

    private <T> List<T> copyList(List<T> list) {
        if (list == null) {
            return null;
        }
        return new LinkedList(list);
    }

    private List<Option> getOthersInternal() {
        synchronized (this) {
            try {
                if (this.others == null) {
                    this.others = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.others;
    }

    public static boolean isValidObserveOption(int i3) {
        return i3 >= 0 && i3 <= 16777215;
    }

    public OptionSet addETag(byte[] bArr) {
        if (bArr == null) {
            ALog.e(TAG, "ETag option must not be null");
            return this;
        }
        getETags().add(bArr);
        return this;
    }

    public OptionSet addIfMatch(byte[] bArr) {
        if (bArr == null) {
            ALog.e(TAG, "If-Match option must not be null");
            return this;
        }
        if (bArr.length <= 8) {
            getIfMatch().add(bArr);
            return this;
        }
        ALog.e(TAG, "If-Match option must be smaller or equal to 8 bytes: " + Utils.toHexString(bArr));
        return this;
    }

    public OptionSet addLocationPath(String str) {
        if (str == null) {
            ALog.e(TAG, "Location-Path option must not be null");
            return this;
        }
        if (str.getBytes(AlcsCoAPConstant.UTF8_CHARSET).length > 255) {
            ALog.e(TAG, "Location-Path option must be smaller or euqal to 255 bytes (UTF-8 encoded): ".concat(str));
            return this;
        }
        getLocationPath().add(str);
        return this;
    }

    public OptionSet addLocationQuery(String str) {
        if (str == null) {
            ALog.e(TAG, "Location-Query option must not be null");
            return this;
        }
        if (str.getBytes(AlcsCoAPConstant.UTF8_CHARSET).length > 255) {
            ALog.e(TAG, "Location-Query option must be smaller or euqal to 255 bytes (UTF-8 encoded): ".concat(str));
            return this;
        }
        getLocationQuery().add(str);
        return this;
    }

    public OptionSet addOption(Option option) {
        int number = option.getNumber();
        if (number == 1) {
            addIfMatch(option.getValue());
            return this;
        }
        if (number == 17) {
            setAccept(option.getIntegerValue());
            return this;
        }
        if (number == 20) {
            addLocationQuery(option.getStringValue());
            return this;
        }
        if (number == 23) {
            setBlock2(option.getValue());
            return this;
        }
        if (number == 35) {
            setProxyUri(option.getStringValue());
            return this;
        }
        if (number == 39) {
            setProxyScheme(option.getStringValue());
            return this;
        }
        if (number == 60) {
            setSize1(option.getIntegerValue());
            return this;
        }
        if (number == 11) {
            addUriPath(option.getStringValue());
            return this;
        }
        if (number == 12) {
            setContentFormat(option.getIntegerValue());
            return this;
        }
        if (number == 14) {
            setMaxAge(option.getLongValue());
            return this;
        }
        if (number == 15) {
            addUriQuery(option.getStringValue());
            return this;
        }
        if (number == 27) {
            setBlock1(option.getValue());
            return this;
        }
        if (number == 28) {
            setSize2(option.getIntegerValue());
            return this;
        }
        switch (number) {
            case 3:
                setUriHost(option.getStringValue());
                break;
            case 4:
                addETag(option.getValue());
                break;
            case 5:
                setIfNoneMatch(true);
                break;
            case 6:
                setObserve(option.getIntegerValue());
                break;
            case 7:
                setUriPort(option.getIntegerValue());
                break;
            case 8:
                addLocationPath(option.getStringValue());
                break;
            default:
                getOthersInternal().add(option);
                break;
        }
        return this;
    }

    public OptionSet addUriPath(String str) {
        if (str == null) {
            ALog.e(TAG, "segment empty");
            return this;
        }
        if (str.getBytes(AlcsCoAPConstant.UTF8_CHARSET).length > 255) {
            ALog.e(TAG, "Uri-Path option must be smaller or euqal to 255 bytes (UTF-8 encoded): ".concat(str));
            return this;
        }
        getUriPath().add(str);
        return this;
    }

    public OptionSet addUriQuery(String str) {
        if (str == null) {
            ALog.e(TAG, "Uri-Query option must not be null");
            return this;
        }
        if (str.getBytes(AlcsCoAPConstant.UTF8_CHARSET).length > 255) {
            ALog.e(TAG, "Uri-Query option must be smaller or euqal to 255 bytes (UTF-8 encoded): ".concat(str));
            return this;
        }
        getUriQuery().add(str);
        return this;
    }

    public List<Option> asSortedList() {
        ArrayList arrayList = new ArrayList();
        List<byte[]> list = this.if_match_list;
        if (list != null) {
            Iterator<byte[]> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Option(1, it.next()));
            }
        }
        if (hasUriHost()) {
            arrayList.add(new Option(3, getUriHost()));
        }
        List<byte[]> list2 = this.etag_list;
        if (list2 != null) {
            Iterator<byte[]> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(new Option(4, it2.next()));
            }
        }
        if (hasIfNoneMatch()) {
            arrayList.add(new Option(5));
        }
        if (hasUriPort()) {
            arrayList.add(new Option(7, getUriPort().intValue()));
        }
        List<String> list3 = this.location_path_list;
        if (list3 != null) {
            Iterator<String> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList.add(new Option(8, it3.next()));
            }
        }
        List<String> list4 = this.uri_path_list;
        if (list4 != null) {
            Iterator<String> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList.add(new Option(11, it4.next()));
            }
        }
        if (hasContentFormat()) {
            arrayList.add(new Option(12, getContentFormat()));
        }
        if (hasMaxAge()) {
            arrayList.add(new Option(14, getMaxAge().longValue()));
        }
        List<String> list5 = this.uri_query_list;
        if (list5 != null) {
            Iterator<String> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList.add(new Option(15, it5.next()));
            }
        }
        if (hasAccept()) {
            arrayList.add(new Option(17, getAccept()));
        }
        List<String> list6 = this.location_query_list;
        if (list6 != null) {
            Iterator<String> it6 = list6.iterator();
            while (it6.hasNext()) {
                arrayList.add(new Option(20, it6.next()));
            }
        }
        if (hasProxyUri()) {
            arrayList.add(new Option(35, getProxyUri()));
        }
        if (hasProxyScheme()) {
            arrayList.add(new Option(39, getProxyScheme()));
        }
        if (hasObserve()) {
            arrayList.add(new Option(6, getObserve().intValue()));
        }
        if (hasBlock1()) {
            arrayList.add(new Option(27, getBlock1().getValue()));
        }
        if (hasBlock2()) {
            arrayList.add(new Option(23, getBlock2().getValue()));
        }
        if (hasSize1()) {
            arrayList.add(new Option(60, getSize1().intValue()));
        }
        if (hasSize2()) {
            arrayList.add(new Option(28, getSize2().intValue()));
        }
        List<Option> list7 = this.others;
        if (list7 != null) {
            arrayList.addAll(list7);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public void clear() {
        List<byte[]> list = this.if_match_list;
        if (list != null) {
            list.clear();
        }
        this.uri_host = null;
        List<byte[]> list2 = this.etag_list;
        if (list2 != null) {
            list2.clear();
        }
        this.if_none_match = false;
        this.uri_port = null;
        List<String> list3 = this.location_path_list;
        if (list3 != null) {
            list3.clear();
        }
        List<String> list4 = this.uri_path_list;
        if (list4 != null) {
            list4.clear();
        }
        this.content_format = null;
        this.max_age = null;
        List<String> list5 = this.uri_query_list;
        if (list5 != null) {
            list5.clear();
        }
        this.accept = null;
        if (this.location_query_list != null) {
            this.location_path_list.clear();
        }
        this.proxy_uri = null;
        this.proxy_scheme = null;
        this.block1 = null;
        this.block2 = null;
        this.observe = null;
        List<Option> list6 = this.others;
        if (list6 != null) {
            list6.clear();
        }
    }

    public OptionSet clearETags() {
        getETags().clear();
        return this;
    }

    public OptionSet clearIfMatchs() {
        getIfMatch().clear();
        return this;
    }

    public OptionSet clearLocationPath() {
        getLocationPath().clear();
        return this;
    }

    public OptionSet clearLocationQuery() {
        getLocationQuery().clear();
        return this;
    }

    public OptionSet clearUriPath() {
        getUriPath().clear();
        return this;
    }

    public OptionSet clearUriQuery() {
        getUriQuery().clear();
        return this;
    }

    public boolean containsETag(byte[] bArr) {
        List<byte[]> list = this.etag_list;
        if (list == null) {
            return false;
        }
        Iterator<byte[]> it = list.iterator();
        while (it.hasNext()) {
            if (Arrays.equals(it.next(), bArr)) {
                return true;
            }
        }
        return false;
    }

    public int getAccept() {
        if (hasAccept()) {
            return this.accept.intValue();
        }
        return -1;
    }

    public BlockOption getBlock1() {
        return this.block1;
    }

    public BlockOption getBlock2() {
        return this.block2;
    }

    public int getContentFormat() {
        if (hasContentFormat()) {
            return this.content_format.intValue();
        }
        return -1;
    }

    public int getETagCount() {
        return getETags().size();
    }

    public List<byte[]> getETags() {
        synchronized (this) {
            try {
                if (this.etag_list == null) {
                    this.etag_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.etag_list;
    }

    public List<byte[]> getIfMatch() {
        synchronized (this) {
            try {
                if (this.if_match_list == null) {
                    this.if_match_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.if_match_list;
    }

    public int getIfMatchCount() {
        return getIfMatch().size();
    }

    public List<String> getLocationPath() {
        synchronized (this) {
            try {
                if (this.location_path_list == null) {
                    this.location_path_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.location_path_list;
    }

    public int getLocationPathCount() {
        return getLocationPath().size();
    }

    public String getLocationPathString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getLocationPath().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("/");
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    public List<String> getLocationQuery() {
        synchronized (this) {
            try {
                if (this.location_query_list == null) {
                    this.location_query_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.location_query_list;
    }

    public int getLocationQueryCount() {
        return getLocationQuery().size();
    }

    public String getLocationQueryString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getLocationQuery().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("&");
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    public String getLocationString() {
        StringBuilder sb2 = new StringBuilder("/");
        sb2.append(getLocationPathString());
        if (getLocationQueryCount() > 0) {
            sb2.append("?");
            sb2.append(getLocationQueryString());
        }
        return sb2.toString();
    }

    public Long getMaxAge() {
        Long l3 = this.max_age;
        return Long.valueOf(l3 != null ? l3.longValue() : 60L);
    }

    public Integer getObserve() {
        return this.observe;
    }

    public List<Option> getOthers() {
        List<Option> list = this.others;
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
    }

    public String getProxyScheme() {
        return this.proxy_scheme;
    }

    public String getProxyUri() {
        return this.proxy_uri;
    }

    public Integer getSize1() {
        return this.size1;
    }

    public Integer getSize2() {
        return this.size2;
    }

    public int getURIPathCount() {
        return getUriPath().size();
    }

    public int getURIQueryCount() {
        return getUriQuery().size();
    }

    public String getUriHost() {
        return this.uri_host;
    }

    public List<String> getUriPath() {
        synchronized (this) {
            try {
                if (this.uri_path_list == null) {
                    this.uri_path_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.uri_path_list;
    }

    public String getUriPathString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getUriPath().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("/");
        }
        return sb2.length() == 0 ? "" : sb2.substring(0, sb2.length() - 1);
    }

    public Integer getUriPort() {
        return this.uri_port;
    }

    public List<String> getUriQuery() {
        synchronized (this) {
            try {
                if (this.uri_query_list == null) {
                    this.uri_query_list = new LinkedList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.uri_query_list;
    }

    public String getUriQueryString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getUriQuery().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("&");
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    public boolean hasAccept() {
        return this.accept != null;
    }

    public boolean hasBlock1() {
        return this.block1 != null;
    }

    public boolean hasBlock2() {
        return this.block2 != null;
    }

    public boolean hasContentFormat() {
        return this.content_format != null;
    }

    public boolean hasIfNoneMatch() {
        return this.if_none_match;
    }

    public boolean hasMaxAge() {
        return this.max_age != null;
    }

    public boolean hasObserve() {
        return this.observe != null;
    }

    public boolean hasOption(int i3) {
        return Collections.binarySearch(asSortedList(), new Option(i3)) >= 0;
    }

    public boolean hasProxyScheme() {
        return this.proxy_scheme != null;
    }

    public boolean hasProxyUri() {
        return this.proxy_uri != null;
    }

    public boolean hasSize1() {
        return this.size1 != null;
    }

    public boolean hasSize2() {
        return this.size2 != null;
    }

    public boolean hasUriHost() {
        return this.uri_host != null;
    }

    public boolean hasUriPort() {
        return this.uri_port != null;
    }

    public boolean isAccept(int i3) {
        Integer num = this.accept;
        return num != null && num.intValue() == i3;
    }

    public boolean isContentFormat(int i3) {
        Integer num = this.content_format;
        return num != null && num.intValue() == i3;
    }

    public boolean isIfMatch(byte[] bArr) {
        List<byte[]> list = this.if_match_list;
        if (list == null) {
            return true;
        }
        for (byte[] bArr2 : list) {
            if (bArr2.length == 0 || Arrays.equals(bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public OptionSet removeAccept() {
        this.accept = null;
        return this;
    }

    public OptionSet removeBlock1() {
        this.block1 = null;
        return this;
    }

    public OptionSet removeBlock2() {
        this.block2 = null;
        return this;
    }

    public OptionSet removeContentFormat() {
        this.content_format = null;
        return this;
    }

    public OptionSet removeETag(byte[] bArr) {
        getETags().remove(bArr);
        return this;
    }

    public OptionSet removeIfMatch(byte[] bArr) {
        getIfMatch().remove(bArr);
        return this;
    }

    public OptionSet removeLocationQuery(String str) {
        getLocationQuery().remove(str);
        return this;
    }

    public OptionSet removeMaxAge() {
        this.max_age = null;
        return this;
    }

    public OptionSet removeObserve() {
        this.observe = null;
        return this;
    }

    public OptionSet removeProxyScheme() {
        this.proxy_scheme = null;
        return this;
    }

    public OptionSet removeProxyUri() {
        this.proxy_uri = null;
        return this;
    }

    public OptionSet removeSize1() {
        this.size1 = null;
        return this;
    }

    public OptionSet removeSize2() {
        this.size2 = null;
        return this;
    }

    public OptionSet removeUriHost() {
        this.uri_host = null;
        return this;
    }

    public OptionSet removeUriPort() {
        this.uri_port = null;
        return this;
    }

    public OptionSet removeUriQuery(String str) {
        getUriQuery().remove(str);
        return this;
    }

    public OptionSet setAccept(int i3) {
        if (i3 < 0 || i3 > 65535) {
            ALog.e(TAG, "Accept option must be between 0 and 65535 (2 bytes) inclusive");
            return this;
        }
        this.accept = Integer.valueOf(i3);
        return this;
    }

    public OptionSet setBlock1(int i3, boolean z10, int i10) {
        this.block1 = new BlockOption(i3, z10, i10);
        return this;
    }

    public OptionSet setBlock2(int i3, boolean z10, int i10) {
        this.block2 = new BlockOption(i3, z10, i10);
        return this;
    }

    public OptionSet setContentFormat(int i3) {
        if (i3 > -1) {
            this.content_format = Integer.valueOf(i3);
            return this;
        }
        this.content_format = null;
        return this;
    }

    public OptionSet setIfNoneMatch(boolean z10) {
        this.if_none_match = z10;
        return this;
    }

    public OptionSet setLocationPath(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        clearLocationPath();
        for (String str2 : str.split("/")) {
            addLocationPath(str2);
        }
        return this;
    }

    public OptionSet setLocationQuery(String str) {
        while (str.startsWith("?")) {
            str = str.substring(1);
        }
        clearLocationQuery();
        for (String str2 : str.split("&")) {
            if (!str2.isEmpty()) {
                addLocationQuery(str2);
            }
        }
        return this;
    }

    public OptionSet setMaxAge(long j) {
        if (j < 0 || 4294967295L < j) {
            ALog.e(TAG, "Max-Age option must be between 0 and 4294967295 (4 bytes) inclusive");
        }
        this.max_age = Long.valueOf(j);
        return this;
    }

    public OptionSet setObserve(int i3) {
        if (isValidObserveOption(i3)) {
            this.observe = Integer.valueOf(i3);
            return this;
        }
        ALog.e(TAG, "Observe option must be between 0 and 16777215 (3 bytes) inclusive");
        return this;
    }

    public OptionSet setProxyScheme(String str) {
        if (str == null) {
            ALog.e(TAG, "Proxy-Scheme option must not be null");
            return this;
        }
        Charset charset = AlcsCoAPConstant.UTF8_CHARSET;
        if (str.getBytes(charset).length < 1 || 255 < str.getBytes(charset).length) {
            ALog.e(TAG, "Proxy-Scheme option must be between 1 and 255 bytes inclusive (UTF-8 encoded): ".concat(str));
            return this;
        }
        this.proxy_scheme = str;
        return this;
    }

    public OptionSet setProxyUri(String str) {
        if (str == null) {
            ALog.e(TAG, "Proxy-Uri option must not be null");
            return this;
        }
        Charset charset = AlcsCoAPConstant.UTF8_CHARSET;
        if (str.getBytes(charset).length < 1 || 1034 < str.getBytes(charset).length) {
            ALog.e(TAG, "Proxy-Uri option must be between 1 and 1034 bytes inclusive (UTF-8 encoded): ".concat(str));
            return this;
        }
        this.proxy_uri = str;
        return this;
    }

    public OptionSet setSize1(int i3) {
        this.size1 = Integer.valueOf(i3);
        return this;
    }

    public OptionSet setSize2(int i3) {
        this.size2 = Integer.valueOf(i3);
        return this;
    }

    public OptionSet setUriHost(String str) {
        if (str == null) {
            ALog.e(TAG, "URI-Host must not be null");
            return this;
        }
        if (str.length() < 1 || 255 < str.length()) {
            ALog.e(TAG, "URI-Host option's length must be between 1 and 255 inclusive");
            return this;
        }
        this.uri_host = str;
        return this;
    }

    public OptionSet setUriPath(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        clearUriPath();
        for (String str2 : str.split("/")) {
            addUriPath(str2);
        }
        return this;
    }

    public OptionSet setUriPort(int i3) {
        if (i3 >= 0 && 65535 >= i3) {
            this.uri_port = Integer.valueOf(i3);
            return this;
        }
        ALog.e(TAG, "URI port option must be between 0 and 65535 (2 bytes) inclusive but was " + i3);
        return this;
    }

    public OptionSet setUriQuery(String str) {
        while (str.startsWith("?")) {
            str = str.substring(1);
        }
        clearUriQuery();
        for (String str2 : str.split("&")) {
            if (!str2.isEmpty()) {
                addUriQuery(str2);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder();
        int number = -1;
        boolean z10 = false;
        for (Option option : asSortedList()) {
            if (option.getNumber() != number) {
                if (number != -1) {
                    if (z10) {
                        sb3.append(']');
                    }
                    sb2.append(sb3.toString());
                    sb3 = new StringBuilder();
                    sb2.append(", ");
                }
                sb2.append(StringUtil.DOUBLE_QUOTE);
                sb2.append(OptionNumberRegistry.toString(option.getNumber()));
                sb2.append("\":");
                z10 = false;
            } else {
                if (!z10) {
                    sb3.insert(0, '[');
                }
                sb3.append(",");
                z10 = true;
            }
            sb3.append(option.toValueString());
            number = option.getNumber();
        }
        if (z10) {
            sb3.append(']');
        }
        sb2.append(sb3.toString());
        sb2.append('}');
        return sb2.toString();
    }

    public OptionSet setBlock1(byte[] bArr) {
        this.block1 = new BlockOption(bArr);
        return this;
    }

    public OptionSet setBlock2(byte[] bArr) {
        this.block2 = new BlockOption(bArr);
        return this;
    }

    public OptionSet setBlock1(BlockOption blockOption) {
        this.block1 = blockOption;
        return this;
    }

    public OptionSet setBlock2(BlockOption blockOption) {
        this.block2 = blockOption;
        return this;
    }

    public OptionSet(OptionSet optionSet) {
        if (optionSet == null) {
            ALog.e(TAG, "origin emtpy");
            return;
        }
        this.if_match_list = copyList(optionSet.if_match_list);
        this.uri_host = optionSet.uri_host;
        this.etag_list = copyList(optionSet.etag_list);
        this.if_none_match = optionSet.if_none_match;
        this.uri_port = optionSet.uri_port;
        this.location_path_list = copyList(optionSet.location_path_list);
        this.uri_path_list = copyList(optionSet.uri_path_list);
        this.content_format = optionSet.content_format;
        this.max_age = optionSet.max_age;
        this.uri_query_list = copyList(optionSet.uri_query_list);
        this.accept = optionSet.accept;
        this.location_query_list = copyList(optionSet.location_query_list);
        this.proxy_uri = optionSet.proxy_uri;
        this.proxy_scheme = optionSet.proxy_scheme;
        BlockOption blockOption = optionSet.block1;
        if (blockOption != null) {
            this.block1 = new BlockOption(blockOption);
        }
        BlockOption blockOption2 = optionSet.block2;
        if (blockOption2 != null) {
            this.block2 = new BlockOption(blockOption2);
        }
        this.observe = optionSet.observe;
        this.others = copyList(optionSet.others);
    }

    public void addOption(int i3, byte[] bArr) {
        addOption(new Option(i3, bArr));
    }
}
