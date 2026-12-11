package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EnumDeserializer implements ObjectDeserializer {
    protected final Class<?> enumClass;
    protected long[] enumNameHashCodes;
    protected final Enum[] enums;
    protected final Enum[] ordinalEnums;

    public EnumDeserializer(Class<?> cls) {
        JSONField jSONField;
        this.enumClass = cls;
        this.ordinalEnums = (Enum[]) cls.getEnumConstants();
        HashMap map = new HashMap();
        int i3 = 0;
        while (true) {
            Enum[] enumArr = this.ordinalEnums;
            if (i3 >= enumArr.length) {
                break;
            }
            Enum r5 = enumArr[i3];
            String strName = r5.name();
            JSONField jSONField2 = null;
            try {
                jSONField = (JSONField) TypeUtils.getAnnotation(cls.getField(strName), JSONField.class);
                if (jSONField != null) {
                    try {
                        String strName2 = jSONField.name();
                        if (strName2 != null && strName2.length() > 0) {
                            strName = strName2;
                        }
                    } catch (Exception unused) {
                        jSONField2 = jSONField;
                        jSONField = jSONField2;
                    }
                }
            } catch (Exception unused2) {
            }
            int i10 = 0;
            long j = TypeUtils.fnv1a_64_magic_hashcode;
            long j2 = TypeUtils.fnv1a_64_magic_hashcode;
            while (i10 < strName.length()) {
                int iCharAt = strName.charAt(i10);
                int i11 = i3;
                long j3 = ((long) iCharAt) ^ j;
                if (iCharAt >= 65 && iCharAt <= 90) {
                    iCharAt += 32;
                }
                long j9 = j3 * TypeUtils.fnv1a_64_magic_prime;
                j2 = (((long) iCharAt) ^ j2) * TypeUtils.fnv1a_64_magic_prime;
                i10++;
                j = j9;
                i3 = i11;
            }
            int i12 = i3;
            map.put(Long.valueOf(j), r5);
            if (j != j2) {
                map.put(Long.valueOf(j2), r5);
            }
            if (jSONField != null) {
                for (String str : jSONField.alternateNames()) {
                    long jCharAt = TypeUtils.fnv1a_64_magic_hashcode;
                    for (int i13 = 0; i13 < str.length(); i13++) {
                        jCharAt = (jCharAt ^ ((long) str.charAt(i13))) * TypeUtils.fnv1a_64_magic_prime;
                    }
                    if (jCharAt != j && jCharAt != j2) {
                        map.put(Long.valueOf(jCharAt), r5);
                    }
                }
            }
            i3 = i12 + 1;
        }
        this.enumNameHashCodes = new long[map.size()];
        Iterator it = map.keySet().iterator();
        int i14 = 0;
        while (it.hasNext()) {
            this.enumNameHashCodes[i14] = ((Long) it.next()).longValue();
            i14++;
        }
        Arrays.sort(this.enumNameHashCodes);
        this.enums = new Enum[this.enumNameHashCodes.length];
        int i15 = 0;
        while (true) {
            long[] jArr = this.enumNameHashCodes;
            if (i15 >= jArr.length) {
                return;
            }
            this.enums[i15] = (Enum) map.get(Long.valueOf(jArr[i15]));
            i15++;
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        try {
            JSONLexer jSONLexer = defaultJSONParser.lexer;
            int i3 = jSONLexer.token();
            if (i3 == 2) {
                int iIntValue = jSONLexer.intValue();
                jSONLexer.nextToken(16);
                if (iIntValue >= 0) {
                    Object[] objArr = this.ordinalEnums;
                    if (iIntValue < objArr.length) {
                        return (T) objArr[iIntValue];
                    }
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + iIntValue);
            }
            if (i3 != 4) {
                if (i3 == 8) {
                    jSONLexer.nextToken(16);
                    return null;
                }
                throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + defaultJSONParser.parse());
            }
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken(16);
            if (strStringVal.length() == 0) {
                return null;
            }
            long j = TypeUtils.fnv1a_64_magic_hashcode;
            long j2 = -3750763034362895579L;
            for (int i10 = 0; i10 < strStringVal.length(); i10++) {
                int iCharAt = strStringVal.charAt(i10);
                long j3 = j ^ ((long) iCharAt);
                if (iCharAt >= 65 && iCharAt <= 90) {
                    iCharAt += 32;
                }
                j = j3 * TypeUtils.fnv1a_64_magic_prime;
                j2 = (j2 ^ ((long) iCharAt)) * TypeUtils.fnv1a_64_magic_prime;
            }
            T t3 = (T) getEnumByHashCode(j);
            if (t3 == null && j2 != j) {
                t3 = (T) getEnumByHashCode(j2);
            }
            if (t3 == null && jSONLexer.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException("not match enum value, " + this.enumClass.getName() + " : " + strStringVal);
            }
            return t3;
        } catch (JSONException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }

    public Enum getEnumByHashCode(long j) {
        int iBinarySearch;
        if (this.enums != null && (iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, j)) >= 0) {
            return this.enums[iBinarySearch];
        }
        return null;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    public Enum<?> valueOf(int i3) {
        return this.ordinalEnums[i3];
    }
}
