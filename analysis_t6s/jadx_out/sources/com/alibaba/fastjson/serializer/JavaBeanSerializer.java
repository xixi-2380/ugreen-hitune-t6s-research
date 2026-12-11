package com.alibaba.fastjson.serializer;

import D0.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.StringUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected final SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            Iterator<LabelFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }

    public BeanContext getBeanContext(int i3) {
        return this.sortedGetters[i3].fieldContext;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i10 = (i3 + length) >>> 1;
            int iCompareTo = this.sortedGetters[i10].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i3 = i10 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i10];
                }
                length = i10 - 1;
            }
        }
        return null;
    }

    public Type getFieldType(int i3) {
        return this.sortedGetters[i3].fieldInfo.fieldType;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException(c.k("field not found. ", str));
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e10) {
            throw new JSONException(c.k("getFieldValue error.", str), e10);
        } catch (InvocationTargetException e11) {
            throw new JSONException(c.k("getFieldValue error.", str), e11);
        }
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                if (fieldInfo.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public JSONType getJSONType() {
        return this.beanInfo.jsonType;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i3 = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i3++;
            }
        }
        return i3;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3, false);
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            Iterator<AfterFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            Iterator<AfterFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3);
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            Iterator<BeforeFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            Iterator<BeforeFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3, false);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i3) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i10 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i10) != 0 || (i3 & i10) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i3) {
        int i10 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i10) == 0 && !jSONSerializer.out.beanToArray && (i3 & i10) == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0184  */
    /* JADX WARN: Code duplicated, block: B:113:0x0194 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x019f  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a3 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01af A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01bb A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01da  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e0 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01e4 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x020f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0223 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x022b A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0246  */
    /* JADX WARN: Code duplicated, block: B:174:0x025a A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0262 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x027e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0284 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0287 A[Catch: all -> 0x0059, Exception -> 0x00f9, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0294  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:204:0x02b2 A[Catch: all -> 0x036d, Exception -> 0x0372, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x036d, blocks: (B:59:0x00c7, B:73:0x0103, B:81:0x0118, B:94:0x013f, B:107:0x0170, B:204:0x02b2, B:213:0x02d1, B:91:0x0134), top: B:423:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x02b6 A[Catch: all -> 0x0059, Exception -> 0x00f9, TRY_ENTER, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x02c2 A[Catch: all -> 0x0059, Exception -> 0x00f9, TRY_LEAVE, TryCatch #6 {Exception -> 0x00f9, blocks: (B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e), top: B:420:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:217:0x02d9 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x02f4 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x0379 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x037d A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x0399 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x039d  */
    /* JADX WARN: Code duplicated, block: B:286:0x03a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x03a3 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:291:0x03af  */
    /* JADX WARN: Code duplicated, block: B:293:0x03b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x03b4 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x03bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x03bd A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x03c9 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:306:0x03de A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x03e8 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x03f0 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:314:0x03f5 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x03fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:320:0x0406  */
    /* JADX WARN: Code duplicated, block: B:340:0x0450 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x0464 A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x046c A[Catch: all -> 0x02e8, Exception -> 0x02ed, TryCatch #3 {Exception -> 0x02ed, blocks: (B:215:0x02d5, B:217:0x02d9, B:219:0x02dd, B:227:0x02f4, B:229:0x02f8, B:231:0x02fc, B:234:0x0306, B:236:0x030a, B:238:0x030e, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:255:0x0344, B:257:0x0348, B:259:0x034c, B:262:0x035a, B:264:0x035e, B:266:0x0362, B:274:0x0379, B:276:0x037d, B:278:0x0381, B:281:0x038c, B:283:0x0399, B:287:0x03a3, B:289:0x03a9, B:347:0x0468, B:349:0x046c, B:351:0x0470, B:354:0x0479, B:356:0x0481, B:357:0x0489, B:359:0x048f, B:294:0x03b4, B:295:0x03b7, B:297:0x03bd, B:299:0x03c9, B:306:0x03de, B:311:0x03e8, B:312:0x03f0, B:314:0x03f5, B:317:0x03fd, B:322:0x040a, B:324:0x0412, B:325:0x041b, B:327:0x0424, B:329:0x042b, B:330:0x0430, B:332:0x0433, B:333:0x0438, B:334:0x043d, B:336:0x0442, B:337:0x0447, B:338:0x044c, B:340:0x0450, B:342:0x0454, B:345:0x0460, B:346:0x0464, B:375:0x04c4, B:377:0x04cc, B:379:0x04d4), top: B:414:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:361:0x0495  */
    /* JADX WARN: Code duplicated, block: B:387:0x0505 A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:388:0x051a  */
    /* JADX WARN: Code duplicated, block: B:389:0x051c A[Catch: all -> 0x0059, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:393:0x0524 A[Catch: all -> 0x0059, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:394:0x053f A[Catch: all -> 0x0059, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:397:0x055b A[Catch: all -> 0x0059, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:400:0x0577 A[Catch: all -> 0x0059, TryCatch #8 {all -> 0x0059, blocks: (B:26:0x0055, B:31:0x0061, B:33:0x0064, B:35:0x006c, B:36:0x0072, B:38:0x007f, B:40:0x0083, B:51:0x00a5, B:55:0x00b3, B:57:0x00c4, B:65:0x00f4, B:75:0x0109, B:83:0x0122, B:100:0x0154, B:103:0x0162, B:111:0x0186, B:113:0x0194, B:116:0x01a3, B:118:0x01af, B:206:0x02b6, B:208:0x02c2, B:384:0x04e3, B:387:0x0505, B:395:0x0555, B:397:0x055b, B:398:0x0573, B:400:0x0577, B:404:0x0580, B:405:0x0585, B:389:0x051c, B:391:0x0520, B:393:0x0524, B:394:0x053f, B:122:0x01bb, B:124:0x01c9, B:126:0x01cd, B:131:0x01dc, B:133:0x01e0, B:134:0x01e4, B:136:0x01ea, B:138:0x01ee, B:140:0x01f4, B:142:0x0202, B:144:0x0206, B:148:0x0211, B:151:0x0218, B:153:0x021e, B:156:0x0223, B:158:0x022b, B:160:0x0239, B:162:0x023d, B:166:0x0248, B:169:0x024f, B:171:0x0255, B:174:0x025a, B:176:0x0262, B:178:0x0270, B:180:0x0274, B:184:0x0280, B:186:0x0284, B:187:0x0287, B:189:0x028d, B:191:0x0291, B:193:0x0296, B:195:0x029a, B:197:0x02a4, B:88:0x012e, B:42:0x0089, B:44:0x008f, B:46:0x0093, B:49:0x009b), top: B:416:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:402:0x057d  */
    /* JADX WARN: Code duplicated, block: B:403:0x057e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145 A[PHI: r21
  0x0145: PHI (r21v10 com.alibaba.fastjson.serializer.FieldSerializer) = 
  (r21v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r21v6 com.alibaba.fastjson.serializer.FieldSerializer)
  (r21v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r21v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r21v1 com.alibaba.fastjson.serializer.FieldSerializer)
 binds: [B:79:0x0114, B:95:0x0143, B:84:0x0126, B:71:0x0100, B:66:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:387:0x0505, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:393:0x0524, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:394:0x053f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:397:0x055b, please report this as an issue */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3, boolean z10) throws Throwable {
        FieldSerializer fieldSerializer;
        Throwable th;
        String str;
        FieldInfo fieldInfo;
        Throwable cause;
        char c;
        SerialContext serialContext;
        boolean z11;
        Object propertyValueDirect;
        Object obj3;
        Object objTrim;
        String strProcessKey;
        char c10;
        Object objProcessValue;
        Object obj4;
        Object objDefaultValue;
        char c11;
        Class<?> cls;
        int i10;
        int i11;
        int i12;
        JSONField annotation;
        JSONType jSONType;
        int iOf;
        SerializerFeature serializerFeature;
        int i13;
        int i14;
        int i15;
        int i16;
        Type type2 = type;
        int i17 = i3;
        Integer num = 0;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer, obj, i17)) {
            return;
        }
        FieldSerializer[] fieldSerializerArr = serializeWriter.sortField ? this.sortedGetters : this.getters;
        SerialContext serialContext2 = jSONSerializer.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext2, obj, obj2, this.beanInfo.features, i17);
        }
        SerialContext serialContext3 = serialContext2;
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer, i17);
        char c12 = zIsWriteAsArray ? '[' : '{';
        char c13 = zIsWriteAsArray ? ']' : '}';
        if (!z10) {
            try {
                try {
                    serializeWriter.append(c12);
                } catch (Exception e10) {
                    e = e10;
                    fieldSerializer = null;
                    str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                    if (obj2 != null) {
                        str = str + ", fieldName : " + obj2;
                    } else if (fieldSerializer != null) {
                        if (fieldInfo.method != null) {
                            str = str + ", method : " + fieldInfo.method.getName();
                        } else {
                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                        }
                    }
                    if (e.getMessage() != null) {
                        str = str + ", " + e.getMessage();
                    }
                    cause = e instanceof InvocationTargetException ? e.getCause() : null;
                    if (cause == null) {
                        e = cause;
                    }
                    throw new JSONException(str, e);
                }
            } catch (Throwable th2) {
                th = th2;
                jSONSerializer.context = serialContext3;
                throw th;
            }
        }
        if (fieldSerializerArr.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            jSONSerializer.incrementIndent();
            jSONSerializer.println();
        }
        int i18 = this.beanInfo.features;
        SerializerFeature serializerFeature2 = SerializerFeature.WriteClassName;
        int i19 = serializerFeature2.mask;
        int i20 = i18 & i19;
        char c14 = StringUtil.COMMA;
        if (i20 == 0 && (i17 & i19) == 0 && !jSONSerializer.isWriteClassName(type2, obj)) {
            c = 0;
        } else {
            Class<?> cls2 = obj.getClass();
            if (cls2 != ((cls2 == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type2))) {
                writeClassName(jSONSerializer, this.beanInfo.typeKey, obj);
                c = ',';
            } else {
                c = 0;
            }
        }
        boolean zIsEnabled = serializeWriter.isEnabled(serializerFeature2);
        boolean z12 = true;
        boolean z13 = writeBefore(jSONSerializer, obj, c) == ',';
        boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
        boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
        boolean z14 = z13;
        FieldSerializer fieldSerializer2 = null;
        int i21 = 0;
        while (i21 < fieldSerializerArr.length) {
            try {
                try {
                    try {
                        fieldSerializer = fieldSerializerArr[i21];
                        Integer num2 = num;
                        FieldInfo fieldInfo2 = fieldSerializer.fieldInfo;
                        Field field = fieldInfo2.field;
                        boolean z15 = z12;
                        String str2 = fieldInfo2.name;
                        boolean z16 = zIsWriteAsArray;
                        Class<?> cls3 = fieldInfo2.fieldClass;
                        char c15 = c13;
                        int i22 = i21;
                        boolean zIsEnabled4 = SerializerFeature.isEnabled(serializeWriter.features, fieldInfo2.serialzeFeatures, SerializerFeature.UseSingleQuotes);
                        boolean z17 = (!serializeWriter.quoteFieldNames || zIsEnabled4) ? false : z15;
                        if ((zIsEnabled2 && fieldInfo2.fieldTransient) || (zIsEnabled3 && field == null)) {
                            serialContext = serialContext3;
                            z12 = z15;
                            c10 = c15;
                            c11 = StringUtil.COMMA;
                        } else {
                            if (applyName(jSONSerializer, obj, str2) && applyLabel(jSONSerializer, fieldInfo2.label)) {
                                z11 = false;
                            } else {
                                if (z16) {
                                    z11 = z15;
                                } else {
                                    serialContext = serialContext3;
                                    z12 = z15;
                                    c10 = c15;
                                }
                                c11 = StringUtil.COMMA;
                            }
                            if (str2.equals(this.beanInfo.typeKey) && jSONSerializer.isWriteClassName(type2, obj)) {
                                serialContext = serialContext3;
                                z12 = z15;
                                c10 = c15;
                                c11 = StringUtil.COMMA;
                            } else {
                                if (z11) {
                                    propertyValueDirect = null;
                                } else {
                                    try {
                                        propertyValueDirect = fieldSerializer.getPropertyValueDirect(obj);
                                    } catch (InvocationTargetException e11) {
                                        try {
                                            if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                serialContext = serialContext3;
                                                try {
                                                    throw e11;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    serialContext3 = serialContext;
                                                    str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                    if (obj2 != null) {
                                                        str = str + ", fieldName : " + obj2;
                                                    } else if (fieldSerializer != null) {
                                                        if (fieldInfo.method != null) {
                                                            str = str + ", method : " + fieldInfo.method.getName();
                                                        } else {
                                                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                        }
                                                    }
                                                    if (e.getMessage() != null) {
                                                        str = str + ", " + e.getMessage();
                                                    }
                                                    if (e instanceof InvocationTargetException) {
                                                    }
                                                    if (cause == null) {
                                                        e = cause;
                                                    }
                                                    throw new JSONException(str, e);
                                                }
                                            }
                                            fieldSerializer2 = fieldSerializer;
                                            propertyValueDirect = null;
                                        } catch (Exception e13) {
                                            e = e13;
                                            str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                            if (obj2 != null) {
                                                str = str + ", fieldName : " + obj2;
                                            } else if (fieldSerializer != null) {
                                                if (fieldInfo.method != null) {
                                                    str = str + ", method : " + fieldInfo.method.getName();
                                                } else {
                                                    str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                }
                                            }
                                            if (e.getMessage() != null) {
                                                str = str + ", " + e.getMessage();
                                            }
                                            if (e instanceof InvocationTargetException) {
                                            }
                                            if (cause == null) {
                                                e = cause;
                                            }
                                            throw new JSONException(str, e);
                                        }
                                    }
                                }
                                if (apply(jSONSerializer, obj, str2, propertyValueDirect)) {
                                    if (cls3 == String.class) {
                                        obj3 = propertyValueDirect;
                                        if ("trim".equals(fieldInfo2.format) && obj3 != null) {
                                            objTrim = ((String) obj3).trim();
                                        }
                                        strProcessKey = processKey(jSONSerializer, obj, str2, objTrim);
                                        c10 = c15;
                                        objProcessValue = processValue(jSONSerializer, fieldSerializer.fieldContext, obj, str2, objTrim, i17);
                                        if (objProcessValue == null) {
                                            obj4 = objProcessValue;
                                            i12 = fieldInfo2.serialzeFeatures;
                                            annotation = fieldInfo2.getAnnotation();
                                            jSONType = this.beanInfo.jsonType;
                                            if (jSONType != null) {
                                                iOf = i12 | SerializerFeature.of(jSONType.serialzeFeatures());
                                            }
                                            if (annotation != null) {
                                                iOf = i12;
                                                if (!"".equals(annotation.defaultValue())) {
                                                    objDefaultValue = annotation.defaultValue();
                                                }
                                                if (objDefaultValue != null) {
                                                    serialContext = serialContext3;
                                                    if (!z14) {
                                                        c11 = StringUtil.COMMA;
                                                    } else if (fieldInfo2.unwrapped || !(objDefaultValue instanceof Map) || ((Map) objDefaultValue).size() != 0) {
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    }
                                                    if (strProcessKey == str2) {
                                                        if (z16) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        } else {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom = Map.class.isAssignableFrom(cls3);
                                                                boolean z18 = (cls3.isPrimitive() && !cls3.getName().startsWith("java.")) || cls3 == Object.class;
                                                                if (zIsEnabled || !fieldInfo2.unwrapped || (!zIsAssignableFrom && !z18)) {
                                                                    if (z17) {
                                                                        char[] cArr = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr, 0, cArr.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                }
                                                            }
                                                            if (z16) {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                JSONField annotation2 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class || !(annotation2 == null || annotation2.serializeUsing() == Void.class)) {
                                                                    if (!fieldInfo2.unwrapped && (objDefaultValue instanceof Map) && ((Map) objDefaultValue).size() == 0) {
                                                                        z14 = false;
                                                                    } else {
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                } else if (objDefaultValue == null) {
                                                                    int iOf2 = fieldSerializer.features;
                                                                    JSONType jSONType2 = this.beanInfo.jsonType;
                                                                    if (jSONType2 != null) {
                                                                        iOf2 |= SerializerFeature.of(jSONType2.serialzeFeatures());
                                                                    }
                                                                    int i23 = serializeWriter.features;
                                                                    int i24 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                    if (((i23 & i24) == 0 || (SerializerFeature.WriteMapNullValue.mask & iOf2) != 0) && (iOf2 & i24) == 0) {
                                                                        serializeWriter.writeNull();
                                                                    } else {
                                                                        serializeWriter.writeString("");
                                                                    }
                                                                } else {
                                                                    String str3 = (String) objDefaultValue;
                                                                    if (zIsEnabled4) {
                                                                        serializeWriter.writeStringWithSingleQuote(str3);
                                                                    } else {
                                                                        serializeWriter.writeStringWithDoubleQuote(str3, (char) 0);
                                                                    }
                                                                }
                                                            }
                                                            if (!fieldInfo2.unwrapped || !(objDefaultValue instanceof Map)) {
                                                                z14 = z12;
                                                                break;
                                                            }
                                                            Map map = (Map) objDefaultValue;
                                                            if (map.size() != 0) {
                                                                if (jSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                }
                                                                Iterator it = map.values().iterator();
                                                                while (it.hasNext()) {
                                                                    if (it.next() != null) {
                                                                        z14 = z12;
                                                                        break;
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!serializeWriter.notWriteDefaultValue) {
                                                            i10 = fieldInfo2.serialzeFeatures;
                                                            i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                            if ((i10 & i11) != 0 && (this.beanInfo.features & i11) == 0) {
                                                                serialContext = serialContext3;
                                                            }
                                                            if (!z14) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c11 = StringUtil.COMMA;
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c11 = StringUtil.COMMA;
                                                            }
                                                            if (strProcessKey == str2) {
                                                                z12 = true;
                                                                if (objTrim == objDefaultValue) {
                                                                    if (!z16) {
                                                                        boolean zIsAssignableFrom2 = Map.class.isAssignableFrom(cls3);
                                                                        if (cls3.isPrimitive()) {
                                                                        }
                                                                        if (zIsEnabled) {
                                                                            if (z17) {
                                                                                char[] cArr2 = fieldInfo2.name_chars;
                                                                                serializeWriter.write(cArr2, 0, cArr2.length);
                                                                            } else {
                                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                                            }
                                                                        } else if (z17) {
                                                                            char[] cArr3 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr3, 0, cArr3.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    }
                                                                    if (z16) {
                                                                        JSONField annotation3 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                    if (!fieldInfo2.unwrapped) {
                                                                        z14 = z12;
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        z14 = z12;
                                                                        break;
                                                                        break;
                                                                    }
                                                                }
                                                                if (!z16) {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objDefaultValue);
                                                            } else {
                                                                if (z16) {
                                                                    z12 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z12 = true;
                                                                }
                                                                jSONSerializer.write(objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if ((cls != Byte.TYPE || !(objDefaultValue instanceof Byte) || ((Byte) objDefaultValue).byteValue() != 0) && ((cls != Short.TYPE || !(objDefaultValue instanceof Short) || ((Short) objDefaultValue).shortValue() != 0) && ((cls != Integer.TYPE || !(objDefaultValue instanceof Integer) || ((Integer) objDefaultValue).intValue() != 0) && ((cls != Long.TYPE || !(objDefaultValue instanceof Long) || ((Long) objDefaultValue).longValue() != 0) && ((cls != Float.TYPE || !(objDefaultValue instanceof Float) || ((Float) objDefaultValue).floatValue() != CropImageView.DEFAULT_ASPECT_RATIO) && ((cls != Double.TYPE || !(objDefaultValue instanceof Double) || ((Double) objDefaultValue).doubleValue() != 0.0d) && (cls != Boolean.TYPE || !(objDefaultValue instanceof Boolean) || ((Boolean) objDefaultValue).booleanValue()))))))) {
                                                            if (!z14) {
                                                                if (fieldInfo2.unwrapped) {
                                                                }
                                                                c11 = StringUtil.COMMA;
                                                                serializeWriter.write(44);
                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                    jSONSerializer.println();
                                                                }
                                                            } else {
                                                                c11 = StringUtil.COMMA;
                                                            }
                                                            if (strProcessKey == str2) {
                                                                z12 = true;
                                                                if (objTrim == objDefaultValue) {
                                                                    if (!z16) {
                                                                        boolean zIsAssignableFrom3 = Map.class.isAssignableFrom(cls3);
                                                                        if (cls3.isPrimitive()) {
                                                                        }
                                                                        if (zIsEnabled) {
                                                                            if (z17) {
                                                                                char[] cArr4 = fieldInfo2.name_chars;
                                                                                serializeWriter.write(cArr4, 0, cArr4.length);
                                                                            } else {
                                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                                            }
                                                                        } else if (z17) {
                                                                            char[] cArr5 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr5, 0, cArr5.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    }
                                                                    if (z16) {
                                                                        JSONField annotation4 = fieldInfo2.getAnnotation();
                                                                        if (cls3 == String.class) {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                        } else {
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                        }
                                                                    } else {
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                    if (!fieldInfo2.unwrapped) {
                                                                        z14 = z12;
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        z14 = z12;
                                                                        break;
                                                                        break;
                                                                    }
                                                                }
                                                                if (!z16) {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                                jSONSerializer.write(objDefaultValue);
                                                            } else {
                                                                if (z16) {
                                                                    z12 = true;
                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                } else {
                                                                    z12 = true;
                                                                }
                                                                jSONSerializer.write(objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        fieldSerializer = fieldSerializer2;
                                                        serialContext3 = serialContext;
                                                        str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                        if (obj2 != null) {
                                                            str = str + ", fieldName : " + obj2;
                                                        } else if (fieldSerializer != null) {
                                                            if (fieldInfo.method != null) {
                                                                str = str + ", method : " + fieldInfo.method.getName();
                                                            } else {
                                                                str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                            }
                                                        }
                                                        if (e.getMessage() != null) {
                                                            str = str + ", " + e.getMessage();
                                                        }
                                                        if (e instanceof InvocationTargetException) {
                                                        }
                                                        if (cause == null) {
                                                            e = cause;
                                                        }
                                                        throw new JSONException(str, e);
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    serialContext3 = serialContext;
                                                    jSONSerializer.context = serialContext3;
                                                    throw th;
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                z12 = true;
                                            } else {
                                                iOf = i12;
                                            }
                                            if (cls3 == Boolean.class) {
                                                i16 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                int i25 = SerializerFeature.WriteMapNullValue.mask;
                                                int i26 = i16 | i25;
                                                if (z16 && (iOf & i26) == 0) {
                                                    if ((serializeWriter.features & i26) == 0) {
                                                        serialContext = serialContext3;
                                                    }
                                                    z12 = true;
                                                }
                                                if ((iOf & i16) != 0) {
                                                    objDefaultValue = Boolean.FALSE;
                                                } else if ((serializeWriter.features & i16) == 0 && (iOf & i25) == 0) {
                                                    objDefaultValue = Boolean.FALSE;
                                                }
                                                if (objDefaultValue != null) {
                                                    if (!serializeWriter.notWriteDefaultValue) {
                                                        i10 = fieldInfo2.serialzeFeatures;
                                                        i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                        if ((i10 & i11) != 0) {
                                                        }
                                                    }
                                                    cls = fieldInfo2.fieldClass;
                                                    serialContext = serialContext3;
                                                    if (cls != Byte.TYPE) {
                                                        if (!z14) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c11 = StringUtil.COMMA;
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c11 = StringUtil.COMMA;
                                                        }
                                                        if (strProcessKey == str2) {
                                                            z12 = true;
                                                            if (objTrim == objDefaultValue) {
                                                                if (!z16) {
                                                                    boolean zIsAssignableFrom4 = Map.class.isAssignableFrom(cls3);
                                                                    if (cls3.isPrimitive()) {
                                                                    }
                                                                    if (zIsEnabled) {
                                                                        if (z17) {
                                                                            char[] cArr6 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr6, 0, cArr6.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    } else if (z17) {
                                                                        char[] cArr7 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr7, 0, cArr7.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                }
                                                                if (z16) {
                                                                    JSONField annotation5 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                                if (!fieldInfo2.unwrapped) {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                            if (!z16) {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        } else {
                                                            if (z16) {
                                                                z12 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z12 = true;
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom5 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr8 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr8, 0, cArr8.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr9 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr9, 0, cArr9.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation6 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                serialContext = serialContext3;
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom6 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr10 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr10, 0, cArr10.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr11 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr11, 0, cArr11.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation7 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                                z12 = true;
                                            } else if (cls3 == String.class) {
                                                i15 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                int i27 = SerializerFeature.WriteMapNullValue.mask;
                                                int i28 = i15 | i27;
                                                if (z16 && (iOf & i28) == 0) {
                                                    if ((serializeWriter.features & i28) == 0) {
                                                        serialContext = serialContext3;
                                                        z12 = true;
                                                    }
                                                }
                                                if ((iOf & i15) != 0 || ((serializeWriter.features & i15) != 0 && (iOf & i27) == 0)) {
                                                    objDefaultValue = "";
                                                }
                                                if (objDefaultValue != null) {
                                                    if (!serializeWriter.notWriteDefaultValue) {
                                                        i10 = fieldInfo2.serialzeFeatures;
                                                        i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                        if ((i10 & i11) != 0) {
                                                        }
                                                    }
                                                    cls = fieldInfo2.fieldClass;
                                                    serialContext = serialContext3;
                                                    if (cls != Byte.TYPE) {
                                                        if (!z14) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c11 = StringUtil.COMMA;
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c11 = StringUtil.COMMA;
                                                        }
                                                        if (strProcessKey == str2) {
                                                            z12 = true;
                                                            if (objTrim == objDefaultValue) {
                                                                if (!z16) {
                                                                    boolean zIsAssignableFrom7 = Map.class.isAssignableFrom(cls3);
                                                                    if (cls3.isPrimitive()) {
                                                                    }
                                                                    if (zIsEnabled) {
                                                                        if (z17) {
                                                                            char[] cArr12 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr12, 0, cArr12.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    } else if (z17) {
                                                                        char[] cArr13 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr13, 0, cArr13.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                }
                                                                if (z16) {
                                                                    JSONField annotation8 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                                if (!fieldInfo2.unwrapped) {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                            if (!z16) {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        } else {
                                                            if (z16) {
                                                                z12 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z12 = true;
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom8 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr14 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr14, 0, cArr14.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr15 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr15, 0, cArr15.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation9 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                serialContext = serialContext3;
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom9 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr16 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr16, 0, cArr16.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr17 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr17, 0, cArr17.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation10 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                                z12 = true;
                                            } else if (Number.class.isAssignableFrom(cls3)) {
                                                i14 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                int i29 = SerializerFeature.WriteMapNullValue.mask;
                                                int i30 = i14 | i29;
                                                if (z16 && (iOf & i30) == 0) {
                                                    if ((serializeWriter.features & i30) == 0) {
                                                        serialContext = serialContext3;
                                                        z12 = true;
                                                    }
                                                }
                                                if ((iOf & i14) != 0 || ((serializeWriter.features & i14) != 0 && (iOf & i29) == 0)) {
                                                    objDefaultValue = num2;
                                                }
                                                if (objDefaultValue != null) {
                                                    if (!serializeWriter.notWriteDefaultValue) {
                                                        i10 = fieldInfo2.serialzeFeatures;
                                                        i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                        if ((i10 & i11) != 0) {
                                                        }
                                                    }
                                                    cls = fieldInfo2.fieldClass;
                                                    serialContext = serialContext3;
                                                    if (cls != Byte.TYPE) {
                                                        if (!z14) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c11 = StringUtil.COMMA;
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c11 = StringUtil.COMMA;
                                                        }
                                                        if (strProcessKey == str2) {
                                                            z12 = true;
                                                            if (objTrim == objDefaultValue) {
                                                                if (!z16) {
                                                                    boolean zIsAssignableFrom10 = Map.class.isAssignableFrom(cls3);
                                                                    if (cls3.isPrimitive()) {
                                                                    }
                                                                    if (zIsEnabled) {
                                                                        if (z17) {
                                                                            char[] cArr18 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr18, 0, cArr18.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    } else if (z17) {
                                                                        char[] cArr19 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr19, 0, cArr19.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                }
                                                                if (z16) {
                                                                    JSONField annotation11 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                                if (!fieldInfo2.unwrapped) {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                            if (!z16) {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        } else {
                                                            if (z16) {
                                                                z12 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z12 = true;
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom11 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr110 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr110, 0, cArr110.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr111 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr111, 0, cArr111.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation12 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                serialContext = serialContext3;
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom12 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr112 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr112, 0, cArr112.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr113 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr113, 0, cArr113.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation13 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                                z12 = true;
                                            } else if (Collection.class.isAssignableFrom(cls3)) {
                                                i13 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                int i31 = SerializerFeature.WriteMapNullValue.mask;
                                                int i32 = i13 | i31;
                                                if (z16 && (iOf & i32) == 0) {
                                                    if ((serializeWriter.features & i32) == 0) {
                                                        serialContext = serialContext3;
                                                        z12 = true;
                                                    }
                                                }
                                                if ((iOf & i13) != 0) {
                                                    objDefaultValue = Collections.EMPTY_LIST;
                                                } else if ((serializeWriter.features & i13) == 0 && (iOf & i31) == 0) {
                                                    objDefaultValue = Collections.EMPTY_LIST;
                                                }
                                                if (objDefaultValue != null) {
                                                    if (!serializeWriter.notWriteDefaultValue) {
                                                        i10 = fieldInfo2.serialzeFeatures;
                                                        i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                        if ((i10 & i11) != 0) {
                                                        }
                                                    }
                                                    cls = fieldInfo2.fieldClass;
                                                    serialContext = serialContext3;
                                                    if (cls != Byte.TYPE) {
                                                        if (!z14) {
                                                            if (fieldInfo2.unwrapped) {
                                                            }
                                                            c11 = StringUtil.COMMA;
                                                            serializeWriter.write(44);
                                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                jSONSerializer.println();
                                                            }
                                                        } else {
                                                            c11 = StringUtil.COMMA;
                                                        }
                                                        if (strProcessKey == str2) {
                                                            z12 = true;
                                                            if (objTrim == objDefaultValue) {
                                                                if (!z16) {
                                                                    boolean zIsAssignableFrom13 = Map.class.isAssignableFrom(cls3);
                                                                    if (cls3.isPrimitive()) {
                                                                    }
                                                                    if (zIsEnabled) {
                                                                        if (z17) {
                                                                            char[] cArr114 = fieldInfo2.name_chars;
                                                                            serializeWriter.write(cArr114, 0, cArr114.length);
                                                                        } else {
                                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                                        }
                                                                    } else if (z17) {
                                                                        char[] cArr115 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr115, 0, cArr115.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                }
                                                                if (z16) {
                                                                    JSONField annotation14 = fieldInfo2.getAnnotation();
                                                                    if (cls3 == String.class) {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    } else {
                                                                        if (!fieldInfo2.unwrapped) {
                                                                        }
                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                    }
                                                                } else {
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                                if (!fieldInfo2.unwrapped) {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    z14 = z12;
                                                                    break;
                                                                    break;
                                                                }
                                                            }
                                                            if (!z16) {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        } else {
                                                            if (z16) {
                                                                z12 = true;
                                                                serializeWriter.writeFieldName(strProcessKey, true);
                                                            } else {
                                                                z12 = true;
                                                            }
                                                            jSONSerializer.write(objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom14 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr116 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr116, 0, cArr116.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr117 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr117, 0, cArr117.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation15 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                serialContext = serialContext3;
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom15 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr118 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr118, 0, cArr118.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr119 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr119, 0, cArr119.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation16 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                                z12 = true;
                                            } else if (!z16 && !fieldSerializer.writeNull) {
                                                serializerFeature = SerializerFeature.WriteMapNullValue;
                                                if (serializeWriter.isEnabled(serializerFeature.mask) && (iOf & serializerFeature.mask) == 0) {
                                                    serialContext = serialContext3;
                                                }
                                                z12 = true;
                                            }
                                        } else {
                                            obj4 = objProcessValue;
                                        }
                                        objDefaultValue = obj4;
                                        if (objDefaultValue != null) {
                                            if (!serializeWriter.notWriteDefaultValue) {
                                                i10 = fieldInfo2.serialzeFeatures;
                                                i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                if ((i10 & i11) != 0) {
                                                }
                                            }
                                            cls = fieldInfo2.fieldClass;
                                            serialContext = serialContext3;
                                            if (cls != Byte.TYPE) {
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom16 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr1110 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr1110, 0, cArr1110.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr1111 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1111, 0, cArr1111.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation17 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom17 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr1112 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1112, 0, cArr1112.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr1113 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr1113, 0, cArr1113.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation18 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                        }
                                        serialContext = serialContext3;
                                        if (!z14) {
                                            if (fieldInfo2.unwrapped) {
                                            }
                                            c11 = StringUtil.COMMA;
                                            serializeWriter.write(44);
                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                jSONSerializer.println();
                                            }
                                        } else {
                                            c11 = StringUtil.COMMA;
                                        }
                                        if (strProcessKey == str2) {
                                            z12 = true;
                                            if (objTrim == objDefaultValue) {
                                                if (!z16) {
                                                    boolean zIsAssignableFrom18 = Map.class.isAssignableFrom(cls3);
                                                    if (cls3.isPrimitive()) {
                                                    }
                                                    if (zIsEnabled) {
                                                        if (z17) {
                                                            char[] cArr1114 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr1114, 0, cArr1114.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    } else if (z17) {
                                                        char[] cArr1115 = fieldInfo2.name_chars;
                                                        serializeWriter.write(cArr1115, 0, cArr1115.length);
                                                    } else {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                }
                                                if (z16) {
                                                    JSONField annotation19 = fieldInfo2.getAnnotation();
                                                    if (cls3 == String.class) {
                                                        if (!fieldInfo2.unwrapped) {
                                                        }
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    } else {
                                                        if (!fieldInfo2.unwrapped) {
                                                        }
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                } else {
                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if (!z16) {
                                                fieldSerializer.writePrefix(jSONSerializer);
                                            }
                                            jSONSerializer.write(objDefaultValue);
                                        } else {
                                            if (z16) {
                                                z12 = true;
                                                serializeWriter.writeFieldName(strProcessKey, true);
                                            } else {
                                                z12 = true;
                                            }
                                            jSONSerializer.write(objDefaultValue);
                                        }
                                        if (!fieldInfo2.unwrapped) {
                                            z14 = z12;
                                            break;
                                            break;
                                        } else {
                                            z14 = z12;
                                            break;
                                            break;
                                        }
                                        z12 = true;
                                    } else {
                                        obj3 = propertyValueDirect;
                                    }
                                    objTrim = obj3;
                                    strProcessKey = processKey(jSONSerializer, obj, str2, objTrim);
                                    c10 = c15;
                                    objProcessValue = processValue(jSONSerializer, fieldSerializer.fieldContext, obj, str2, objTrim, i17);
                                    if (objProcessValue == null) {
                                        obj4 = objProcessValue;
                                        i12 = fieldInfo2.serialzeFeatures;
                                        annotation = fieldInfo2.getAnnotation();
                                        jSONType = this.beanInfo.jsonType;
                                        if (jSONType != null) {
                                            iOf = i12 | SerializerFeature.of(jSONType.serialzeFeatures());
                                        }
                                        if (annotation != null) {
                                            iOf = i12;
                                            if (!"".equals(annotation.defaultValue())) {
                                                objDefaultValue = annotation.defaultValue();
                                            }
                                            if (objDefaultValue != null) {
                                                if (!serializeWriter.notWriteDefaultValue) {
                                                    i10 = fieldInfo2.serialzeFeatures;
                                                    i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                    if ((i10 & i11) != 0) {
                                                    }
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                if (cls != Byte.TYPE) {
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom19 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr1116 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr1116, 0, cArr1116.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr1117 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr1117, 0, cArr1117.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation110 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom110 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr1118 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr1118, 0, cArr1118.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr1119 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1119, 0, cArr1119.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation111 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            serialContext = serialContext3;
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom111 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr11110 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr11110, 0, cArr11110.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr11111 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr11111, 0, cArr11111.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation112 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                            z12 = true;
                                        } else {
                                            iOf = i12;
                                        }
                                        if (cls3 == Boolean.class) {
                                            i16 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                            int i210 = SerializerFeature.WriteMapNullValue.mask;
                                            int i211 = i16 | i210;
                                            if (z16) {
                                            }
                                            if ((iOf & i16) != 0) {
                                                objDefaultValue = Boolean.FALSE;
                                            } else if ((serializeWriter.features & i16) == 0) {
                                            }
                                            if (objDefaultValue != null) {
                                                if (!serializeWriter.notWriteDefaultValue) {
                                                    i10 = fieldInfo2.serialzeFeatures;
                                                    i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                    if ((i10 & i11) != 0) {
                                                    }
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                if (cls != Byte.TYPE) {
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom112 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr11112 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr11112, 0, cArr11112.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr11113 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr11113, 0, cArr11113.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation113 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom113 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr11114 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr11114, 0, cArr11114.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr11115 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr11115, 0, cArr11115.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation114 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            serialContext = serialContext3;
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom114 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr11116 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr11116, 0, cArr11116.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr11117 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr11117, 0, cArr11117.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation115 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                            z12 = true;
                                        } else if (cls3 == String.class) {
                                            i15 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                            int i212 = SerializerFeature.WriteMapNullValue.mask;
                                            int i213 = i15 | i212;
                                            if (z16) {
                                            }
                                            if ((iOf & i15) != 0) {
                                            }
                                            objDefaultValue = "";
                                            if (objDefaultValue != null) {
                                                if (!serializeWriter.notWriteDefaultValue) {
                                                    i10 = fieldInfo2.serialzeFeatures;
                                                    i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                    if ((i10 & i11) != 0) {
                                                    }
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                if (cls != Byte.TYPE) {
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom115 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr11118 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr11118, 0, cArr11118.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr11119 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr11119, 0, cArr11119.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation116 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom116 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr111110 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr111110, 0, cArr111110.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr111111 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr111111, 0, cArr111111.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation117 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            serialContext = serialContext3;
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom117 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr111112 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr111112, 0, cArr111112.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr111113 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr111113, 0, cArr111113.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation118 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                            z12 = true;
                                        } else if (Number.class.isAssignableFrom(cls3)) {
                                            i14 = SerializerFeature.WriteNullNumberAsZero.mask;
                                            int i214 = SerializerFeature.WriteMapNullValue.mask;
                                            int i33 = i14 | i214;
                                            if (z16) {
                                            }
                                            if ((iOf & i14) != 0) {
                                            }
                                            objDefaultValue = num2;
                                            if (objDefaultValue != null) {
                                                if (!serializeWriter.notWriteDefaultValue) {
                                                    i10 = fieldInfo2.serialzeFeatures;
                                                    i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                    if ((i10 & i11) != 0) {
                                                    }
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                if (cls != Byte.TYPE) {
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom118 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr111114 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr111114, 0, cArr111114.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr111115 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr111115, 0, cArr111115.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation119 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom119 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr111116 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr111116, 0, cArr111116.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr111117 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr111117, 0, cArr111117.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation1110 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            serialContext = serialContext3;
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom1110 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr111118 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr111118, 0, cArr111118.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr111119 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr111119, 0, cArr111119.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation1111 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                            z12 = true;
                                        } else if (Collection.class.isAssignableFrom(cls3)) {
                                            i13 = SerializerFeature.WriteNullListAsEmpty.mask;
                                            int i34 = SerializerFeature.WriteMapNullValue.mask;
                                            int i35 = i13 | i34;
                                            if (z16) {
                                            }
                                            if ((iOf & i13) != 0) {
                                                objDefaultValue = Collections.EMPTY_LIST;
                                            } else if ((serializeWriter.features & i13) == 0) {
                                            }
                                            if (objDefaultValue != null) {
                                                if (!serializeWriter.notWriteDefaultValue) {
                                                    i10 = fieldInfo2.serialzeFeatures;
                                                    i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                                    if ((i10 & i11) != 0) {
                                                    }
                                                }
                                                cls = fieldInfo2.fieldClass;
                                                serialContext = serialContext3;
                                                if (cls != Byte.TYPE) {
                                                    if (!z14) {
                                                        if (fieldInfo2.unwrapped) {
                                                        }
                                                        c11 = StringUtil.COMMA;
                                                        serializeWriter.write(44);
                                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                            jSONSerializer.println();
                                                        }
                                                    } else {
                                                        c11 = StringUtil.COMMA;
                                                    }
                                                    if (strProcessKey == str2) {
                                                        z12 = true;
                                                        if (objTrim == objDefaultValue) {
                                                            if (!z16) {
                                                                boolean zIsAssignableFrom1111 = Map.class.isAssignableFrom(cls3);
                                                                if (cls3.isPrimitive()) {
                                                                }
                                                                if (zIsEnabled) {
                                                                    if (z17) {
                                                                        char[] cArr1111110 = fieldInfo2.name_chars;
                                                                        serializeWriter.write(cArr1111110, 0, cArr1111110.length);
                                                                    } else {
                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                    }
                                                                } else if (z17) {
                                                                    char[] cArr1111111 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr1111111, 0, cArr1111111.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            }
                                                            if (z16) {
                                                                JSONField annotation1112 = fieldInfo2.getAnnotation();
                                                                if (cls3 == String.class) {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                } else {
                                                                    if (!fieldInfo2.unwrapped) {
                                                                    }
                                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                }
                                                            } else {
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                            if (!fieldInfo2.unwrapped) {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            } else {
                                                                z14 = z12;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        if (!z16) {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    } else {
                                                        if (z16) {
                                                            z12 = true;
                                                            serializeWriter.writeFieldName(strProcessKey, true);
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        jSONSerializer.write(objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z14) {
                                                    if (fieldInfo2.unwrapped) {
                                                    }
                                                    c11 = StringUtil.COMMA;
                                                    serializeWriter.write(44);
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer.println();
                                                    }
                                                } else {
                                                    c11 = StringUtil.COMMA;
                                                }
                                                if (strProcessKey == str2) {
                                                    z12 = true;
                                                    if (objTrim == objDefaultValue) {
                                                        if (!z16) {
                                                            boolean zIsAssignableFrom1112 = Map.class.isAssignableFrom(cls3);
                                                            if (cls3.isPrimitive()) {
                                                            }
                                                            if (zIsEnabled) {
                                                                if (z17) {
                                                                    char[] cArr1111112 = fieldInfo2.name_chars;
                                                                    serializeWriter.write(cArr1111112, 0, cArr1111112.length);
                                                                } else {
                                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                                }
                                                            } else if (z17) {
                                                                char[] cArr1111113 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1111113, 0, cArr1111113.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        }
                                                        if (z16) {
                                                            JSONField annotation1113 = fieldInfo2.getAnnotation();
                                                            if (cls3 == String.class) {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            } else {
                                                                if (!fieldInfo2.unwrapped) {
                                                                }
                                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                            }
                                                        } else {
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                        if (!fieldInfo2.unwrapped) {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        } else {
                                                            z14 = z12;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (!z16) {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                } else {
                                                    if (z16) {
                                                        z12 = true;
                                                        serializeWriter.writeFieldName(strProcessKey, true);
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    jSONSerializer.write(objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            serialContext = serialContext3;
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom1113 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr1111114 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1111114, 0, cArr1111114.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr1111115 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr1111115, 0, cArr1111115.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation1114 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                            z12 = true;
                                        } else if (!z16) {
                                            serializerFeature = SerializerFeature.WriteMapNullValue;
                                            if (serializeWriter.isEnabled(serializerFeature.mask)) {
                                            }
                                        }
                                    } else {
                                        obj4 = objProcessValue;
                                    }
                                    objDefaultValue = obj4;
                                    if (objDefaultValue != null) {
                                        if (!serializeWriter.notWriteDefaultValue) {
                                            i10 = fieldInfo2.serialzeFeatures;
                                            i11 = SerializerFeature.NotWriteDefaultValue.mask;
                                            if ((i10 & i11) != 0) {
                                            }
                                        }
                                        cls = fieldInfo2.fieldClass;
                                        serialContext = serialContext3;
                                        if (cls != Byte.TYPE) {
                                            if (!z14) {
                                                if (fieldInfo2.unwrapped) {
                                                }
                                                c11 = StringUtil.COMMA;
                                                serializeWriter.write(44);
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer.println();
                                                }
                                            } else {
                                                c11 = StringUtil.COMMA;
                                            }
                                            if (strProcessKey == str2) {
                                                z12 = true;
                                                if (objTrim == objDefaultValue) {
                                                    if (!z16) {
                                                        boolean zIsAssignableFrom1114 = Map.class.isAssignableFrom(cls3);
                                                        if (cls3.isPrimitive()) {
                                                        }
                                                        if (zIsEnabled) {
                                                            if (z17) {
                                                                char[] cArr1111116 = fieldInfo2.name_chars;
                                                                serializeWriter.write(cArr1111116, 0, cArr1111116.length);
                                                            } else {
                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                            }
                                                        } else if (z17) {
                                                            char[] cArr1111117 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr1111117, 0, cArr1111117.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    }
                                                    if (z16) {
                                                        JSONField annotation1115 = fieldInfo2.getAnnotation();
                                                        if (cls3 == String.class) {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        } else {
                                                            if (!fieldInfo2.unwrapped) {
                                                            }
                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                        }
                                                    } else {
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                    if (!fieldInfo2.unwrapped) {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    } else {
                                                        z14 = z12;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (!z16) {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            } else {
                                                if (z16) {
                                                    z12 = true;
                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                } else {
                                                    z12 = true;
                                                }
                                                jSONSerializer.write(objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                        }
                                        if (!z14) {
                                            if (fieldInfo2.unwrapped) {
                                            }
                                            c11 = StringUtil.COMMA;
                                            serializeWriter.write(44);
                                            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                jSONSerializer.println();
                                            }
                                        } else {
                                            c11 = StringUtil.COMMA;
                                        }
                                        if (strProcessKey == str2) {
                                            z12 = true;
                                            if (objTrim == objDefaultValue) {
                                                if (!z16) {
                                                    boolean zIsAssignableFrom1115 = Map.class.isAssignableFrom(cls3);
                                                    if (cls3.isPrimitive()) {
                                                    }
                                                    if (zIsEnabled) {
                                                        if (z17) {
                                                            char[] cArr1111118 = fieldInfo2.name_chars;
                                                            serializeWriter.write(cArr1111118, 0, cArr1111118.length);
                                                        } else {
                                                            fieldSerializer.writePrefix(jSONSerializer);
                                                        }
                                                    } else if (z17) {
                                                        char[] cArr1111119 = fieldInfo2.name_chars;
                                                        serializeWriter.write(cArr1111119, 0, cArr1111119.length);
                                                    } else {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                }
                                                if (z16) {
                                                    JSONField annotation1116 = fieldInfo2.getAnnotation();
                                                    if (cls3 == String.class) {
                                                        if (!fieldInfo2.unwrapped) {
                                                        }
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    } else {
                                                        if (!fieldInfo2.unwrapped) {
                                                        }
                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                    }
                                                } else {
                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                }
                                                if (!fieldInfo2.unwrapped) {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                } else {
                                                    z14 = z12;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if (!z16) {
                                                fieldSerializer.writePrefix(jSONSerializer);
                                            }
                                            jSONSerializer.write(objDefaultValue);
                                        } else {
                                            if (z16) {
                                                z12 = true;
                                                serializeWriter.writeFieldName(strProcessKey, true);
                                            } else {
                                                z12 = true;
                                            }
                                            jSONSerializer.write(objDefaultValue);
                                        }
                                        if (!fieldInfo2.unwrapped) {
                                            z14 = z12;
                                            break;
                                            break;
                                        } else {
                                            z14 = z12;
                                            break;
                                            break;
                                        }
                                    }
                                    serialContext = serialContext3;
                                    if (!z14) {
                                        if (fieldInfo2.unwrapped) {
                                        }
                                        c11 = StringUtil.COMMA;
                                        serializeWriter.write(44);
                                        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                            jSONSerializer.println();
                                        }
                                    } else {
                                        c11 = StringUtil.COMMA;
                                    }
                                    if (strProcessKey == str2) {
                                        z12 = true;
                                        if (objTrim == objDefaultValue) {
                                            if (!z16) {
                                                boolean zIsAssignableFrom1116 = Map.class.isAssignableFrom(cls3);
                                                if (cls3.isPrimitive()) {
                                                }
                                                if (zIsEnabled) {
                                                    if (z17) {
                                                        char[] cArr11111110 = fieldInfo2.name_chars;
                                                        serializeWriter.write(cArr11111110, 0, cArr11111110.length);
                                                    } else {
                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                    }
                                                } else if (z17) {
                                                    char[] cArr11111111 = fieldInfo2.name_chars;
                                                    serializeWriter.write(cArr11111111, 0, cArr11111111.length);
                                                } else {
                                                    fieldSerializer.writePrefix(jSONSerializer);
                                                }
                                            }
                                            if (z16) {
                                                JSONField annotation1117 = fieldInfo2.getAnnotation();
                                                if (cls3 == String.class) {
                                                    if (!fieldInfo2.unwrapped) {
                                                    }
                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                } else {
                                                    if (!fieldInfo2.unwrapped) {
                                                    }
                                                    fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                }
                                            } else {
                                                fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                            }
                                            if (!fieldInfo2.unwrapped) {
                                                z14 = z12;
                                                break;
                                                break;
                                            } else {
                                                z14 = z12;
                                                break;
                                                break;
                                            }
                                        }
                                        if (!z16) {
                                            fieldSerializer.writePrefix(jSONSerializer);
                                        }
                                        jSONSerializer.write(objDefaultValue);
                                    } else {
                                        if (z16) {
                                            z12 = true;
                                            serializeWriter.writeFieldName(strProcessKey, true);
                                        } else {
                                            z12 = true;
                                        }
                                        jSONSerializer.write(objDefaultValue);
                                    }
                                    if (!fieldInfo2.unwrapped) {
                                        z14 = z12;
                                        break;
                                        break;
                                    } else {
                                        z14 = z12;
                                        break;
                                        break;
                                    }
                                    z12 = true;
                                } else {
                                    serialContext = serialContext3;
                                    z12 = z15;
                                    c10 = c15;
                                }
                                c11 = StringUtil.COMMA;
                            }
                        }
                        i21 = i22 + 1;
                        type2 = type;
                        i17 = i3;
                        c14 = c11;
                        num = num2;
                        zIsWriteAsArray = z16;
                        serialContext3 = serialContext;
                        c13 = c10;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e15) {
                    e = e15;
                    fieldSerializer = fieldSerializer2;
                    str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                    if (obj2 != null) {
                        str = str + ", fieldName : " + obj2;
                    } else if (fieldSerializer != null) {
                        if (fieldInfo.method != null) {
                            str = str + ", method : " + fieldInfo.method.getName();
                        } else {
                            str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                        }
                    }
                    if (e.getMessage() != null) {
                        str = str + ", " + e.getMessage();
                    }
                    if (e instanceof InvocationTargetException) {
                    }
                    if (cause == null) {
                        e = cause;
                    }
                    throw new JSONException(str, e);
                }
            } catch (Exception e16) {
                e = e16;
            }
        }
        char c16 = c13;
        serialContext = serialContext3;
        try {
            writeAfter(jSONSerializer, obj, z14 ? c14 : (char) 0);
            if (fieldSerializerArr.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                jSONSerializer.decrementIdent();
                jSONSerializer.println();
            }
            if (!z10) {
                serializeWriter.append(c16);
            }
            jSONSerializer.context = serialContext;
        } catch (Exception e17) {
            e = e17;
            serialContext3 = serialContext;
            fieldSerializer = fieldSerializer2;
            str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
            if (obj2 != null) {
                str = str + ", fieldName : " + obj2;
            } else if (fieldSerializer != null && (fieldInfo = fieldSerializer.fieldInfo) != null) {
                if (fieldInfo.method != null) {
                    str = str + ", method : " + fieldInfo.method.getName();
                } else {
                    str = str + ", fieldName : " + fieldSerializer.fieldInfo.name;
                }
            }
            if (e.getMessage() != null) {
                str = str + ", " + e.getMessage();
            }
            if (e instanceof InvocationTargetException) {
            }
            if (cause == null) {
                e = cause;
            }
            throw new JSONException(str, e);
        }
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        FieldSerializer[] fieldSerializerArr;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i3 = 0;
        while (true) {
            fieldSerializerArr = this.sortedGetters;
            if (i3 >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i3] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i3]);
            i3++;
        }
        FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
        if (fieldInfoArr == serializeBeanInfo.sortedFields) {
            this.getters = fieldSerializerArr;
        } else {
            this.getters = new FieldSerializer[fieldInfoArr.length];
            for (int i10 = 0; i10 < this.getters.length; i10++) {
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i10].name);
                if (fieldSerializer == null) {
                    FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                    System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
                    break;
                }
                this.getters[i10] = fieldSerializer;
            }
        }
        JSONType jSONType = serializeBeanInfo.jsonType;
        if (jSONType != null) {
            for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(null).newInstance(null));
                } catch (Exception unused) {
                }
            }
        }
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i3 = 0;
            int i10 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i3 >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i3].fieldInfo.name;
                jArr[i10] = TypeUtils.fnv1a_64(str);
                i10++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i10] = TypeUtils.fnv1a_64(strTranslate);
                        i10++;
                    }
                }
                i3++;
            }
            Arrays.sort(jArr, 0, i10);
            this.hashArray = new long[i10];
            System.arraycopy(jArr, 0, this.hashArray, 0, i10);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i11 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i11 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i11].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i11;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i11;
                    }
                }
                i11++;
            }
            this.hashArrayMapping = sArr;
        }
        short s10 = this.hashArrayMapping[iBinarySearch2];
        if (s10 != -1) {
            return this.sortedGetters[s10];
        }
        return null;
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z10) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (z10) {
                throw new JSONException(c.k("field not found. ", str));
            }
            return null;
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e10) {
            throw new JSONException(c.k("getFieldValue error.", str), e10);
        } catch (InvocationTargetException e11) {
            throw new JSONException(c.k("getFieldValue error.", str), e11);
        }
    }
}
