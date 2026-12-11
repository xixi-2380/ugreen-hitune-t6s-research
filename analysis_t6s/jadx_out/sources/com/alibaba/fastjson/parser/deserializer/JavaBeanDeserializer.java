package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONValidator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.StringUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    private final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
    public final JavaBeanInfo beanInfo;
    protected final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private Map<String, FieldDeserializer> fieldDeserializerMap;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] hashArray;
    private transient short[] hashArrayMapping;
    private transient long[] smartMatchHashArray;
    private transient short[] smartMatchHashArrayMapping;
    protected final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        return this.beanInfo.factoryMethod.invoke(null, obj);
    }

    public static JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public static boolean isSetFlag(int i3, int[] iArr) {
        int i10;
        if (iArr != null && (i10 = i3 / 32) < iArr.length) {
            if (((1 << (i3 % 32)) & iArr[i10]) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i3 = jSONLexerBase.token();
        if (i3 == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i3 != 14) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i10 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i10)));
            i10++;
            if (jSONLexerBase.token() != 16) {
                break;
            }
            if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i11 = jSONLexerBase.token();
        if (i11 != 15) {
            defaultJSONParser.throwException(i11);
        }
        if (jSONLexerBase.getCurrent() != ',') {
            jSONLexerBase.nextToken(16);
        } else {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
        }
    }

    public void check(JSONLexer jSONLexer, int i3) {
        if (jSONLexer.token() != i3) {
            throw new JSONException("syntax error");
        }
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        Object objNewInstance;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor = javaBeanInfo.defaultConstructor;
        Object obj = null;
        if (constructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        Method method = javaBeanInfo.factoryMethod;
        if (method != null && javaBeanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            if (javaBeanInfo.defaultConstructorParameterSize == 0) {
                objNewInstance = constructor != null ? constructor.newInstance(null) : method.invoke(null, null);
            } else {
                ParseContext context = defaultJSONParser.getContext();
                if (context == null || context.object == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                if (!(type instanceof Class)) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                String name = ((Class) type).getName();
                String strSubstring = name.substring(0, name.lastIndexOf(36));
                Object obj2 = context.object;
                String name2 = obj2.getClass().getName();
                if (!name2.equals(strSubstring)) {
                    ParseContext parseContext = context.parent;
                    if (parseContext == null || parseContext.object == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                        obj = obj2;
                    } else if (parseContext.object.getClass().getName().equals(strSubstring)) {
                        obj = parseContext.object;
                    }
                    obj2 = obj;
                }
                if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                objNewInstance = constructor.newInstance(obj2);
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(objNewInstance, "");
                        } catch (Exception e10) {
                            throw new JSONException("create instance error, class ".concat(this.clazz.getName()), e10);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (JSONException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new JSONException("create instance error, class ".concat(this.clazz.getName()), e12);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        Enum<?> enumScanEnum;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() != 14) {
            throw new JSONException(j.ai);
        }
        String strScanTypeName = jSONLexer.scanTypeName(defaultJSONParser.symbolTable);
        if (strScanTypeName != null) {
            ObjectDeserializer seeAlso = getSeeAlso(defaultJSONParser.getConfig(), this.beanInfo, strScanTypeName);
            if (seeAlso == null) {
                seeAlso = defaultJSONParser.getConfig().getDeserializer(defaultJSONParser.getConfig().checkAutoType(strScanTypeName, TypeUtils.getClass(type), jSONLexer.getFeatures()));
            }
            if (seeAlso instanceof JavaBeanDeserializer) {
                return (T) ((JavaBeanDeserializer) seeAlso).deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
            }
        }
        T t3 = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            char c = i3 == length + (-1) ? ']' : StringUtil.COMMA;
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i3];
            Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
            if (cls == Integer.TYPE) {
                fieldDeserializer.setValue((Object) t3, jSONLexer.scanInt(c));
            } else if (cls == String.class) {
                fieldDeserializer.setValue((Object) t3, jSONLexer.scanString(c));
            } else if (cls == Long.TYPE) {
                fieldDeserializer.setValue(t3, jSONLexer.scanLong(c));
            } else if (cls.isEnum()) {
                char current = jSONLexer.getCurrent();
                if (current == '\"' || current == 'n') {
                    enumScanEnum = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c);
                } else if (current < '0' || current > '9') {
                    enumScanEnum = scanEnum(jSONLexer, c);
                } else {
                    enumScanEnum = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c));
                }
                fieldDeserializer.setValue(t3, enumScanEnum);
            } else if (cls == Boolean.TYPE) {
                fieldDeserializer.setValue(t3, jSONLexer.scanBoolean(c));
            } else if (cls == Float.TYPE) {
                fieldDeserializer.setValue(t3, Float.valueOf(jSONLexer.scanFloat(c)));
            } else if (cls == Double.TYPE) {
                fieldDeserializer.setValue(t3, Double.valueOf(jSONLexer.scanDouble(c)));
            } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                fieldDeserializer.setValue(t3, new Date(jSONLexer.scanLong(c)));
            } else if (cls == BigDecimal.class) {
                fieldDeserializer.setValue(t3, jSONLexer.scanDecimal(c));
            } else {
                jSONLexer.nextToken(14);
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                fieldDeserializer.setValue(t3, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                if (jSONLexer.token() == 15) {
                    break;
                }
                check(jSONLexer, c == ']' ? 15 : 16);
            }
            i3++;
        }
        jSONLexer.nextToken(16);
        return t3;
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public Type getFieldType(int i3) {
        return this.sortedFieldDeserializers[i3].fieldInfo.fieldType;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i3) {
        return parseRest(defaultJSONParser, type, obj, obj2, i3, new int[0]);
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c) {
        throw new JSONException("illegal enum. " + jSONLexer.info());
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i3) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i3, null);
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int length = this.sortedFieldDeserializers.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i10 = (i3 + length) >>> 1;
            int iCompareTo = this.sortedFieldDeserializers[i10].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i3 = i10 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (isSetFlag(i10, iArr)) {
                        return null;
                    }
                    return this.sortedFieldDeserializers[i10];
                }
                length = i10 - 1;
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:0x01df  */
    /* JADX WARN: Code duplicated, block: B:114:0x0201  */
    /* JADX WARN: Code duplicated, block: B:117:0x0208  */
    /* JADX WARN: Code duplicated, block: B:120:0x020e A[LOOP:3: B:115:0x0203->B:120:0x020e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0235  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ca A[EDGE_INSN: B:145:0x01ca->B:105:0x01ca BREAK  A[LOOP:2: B:63:0x0120->B:104:0x01c6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x020c A[EDGE_INSN: B:153:0x020c->B:119:0x020c BREAK  A[LOOP:3: B:115:0x0203->B:120:0x020e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:60:0x0115  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x01df, please report this as an issue */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        boolean z10;
        FieldDeserializer fieldDeserializer2;
        ?? r17;
        int i3;
        FieldDeserializer[] fieldDeserializerArr;
        int i10;
        int i11;
        FieldDeserializer[] fieldDeserializerArr2;
        FieldInfo fieldInfo;
        String str2;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i12 = Feature.DisableFieldSmartMatch.mask;
        int i13 = Feature.InitStringFieldAsEmpty.mask;
        FieldDeserializer fieldDeserializer3 = (jSONLexer.isEnabled(i12) || (i12 & this.beanInfo.parserFeatures) != 0) ? getFieldDeserializer(str) : (jSONLexer.isEnabled(i13) || (this.beanInfo.parserFeatures & i13) != 0) ? smartMatch(str) : smartMatch(str, iArr);
        int i14 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer3 == null && (jSONLexer.isEnabled(i14) || (i14 & this.beanInfo.parserFeatures) != 0)) {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i15 = 0;
                    while (i15 < length) {
                        Field field = declaredFields[i15];
                        String name = field.getName();
                        if (getFieldDeserializer(name) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField != null) {
                                    String strName = jSONField.name();
                                    if (!"".equals(strName)) {
                                        str2 = strName;
                                    }
                                    concurrentHashMap.put(str2, field);
                                }
                                str2 = name;
                                concurrentHashMap.put(str2, field);
                            }
                        }
                        i15++;
                        fieldDeserializer3 = fieldDeserializer3;
                    }
                }
                fieldDeserializer = fieldDeserializer3;
                this.extraFieldDeserializers = concurrentHashMap;
            } else {
                fieldDeserializer = fieldDeserializer3;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 == null) {
                z10 = true;
            } else if (obj2 instanceof FieldDeserializer) {
                fieldDeserializer2 = (FieldDeserializer) obj2;
                r17 = 1;
            } else {
                Field field2 = (Field) obj2;
                field2.setAccessible(true);
                r17 = 1;
                DefaultFieldDeserializer defaultFieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                this.extraFieldDeserializers.put(str, defaultFieldDeserializer);
                fieldDeserializer2 = defaultFieldDeserializer;
            }
            if (fieldDeserializer2 == null) {
                i3 = 0;
                while (true) {
                    fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i3 < fieldDeserializerArr.length) {
                        i3 = -1;
                        break;
                    }
                    if (fieldDeserializerArr[i3] == fieldDeserializer2) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1 && iArr != null && str.startsWith("_") && isSetFlag(i3, iArr)) {
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                }
                jSONLexer.nextTokenWithColon(fieldDeserializer2.getFastMatchToken());
                fieldDeserializer2.parseField(defaultJSONParser, obj, type, map);
                if (iArr != null) {
                    int i16 = i3 / 32;
                    iArr[i16] = iArr[i16] | (r17 << (i3 % 32));
                }
                return r17;
            }
            if (jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
            }
            i10 = 0;
            i11 = -1;
            while (true) {
                fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i10 < fieldDeserializerArr2.length) {
                    break;
                }
                FieldDeserializer fieldDeserializer4 = fieldDeserializerArr2[i10];
                fieldInfo = fieldDeserializer4.fieldInfo;
                if (!fieldInfo.unwrapped && (fieldDeserializer4 instanceof DefaultFieldDeserializer)) {
                    if (fieldInfo.field != null) {
                        DefaultFieldDeserializer defaultFieldDeserializer2 = (DefaultFieldDeserializer) fieldDeserializer4;
                        ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer2.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                        if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                            FieldDeserializer fieldDeserializer5 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                            if (fieldDeserializer5 != null) {
                                try {
                                    Object objCreateInstance = fieldInfo.field.get(obj);
                                    if (objCreateInstance == null) {
                                        objCreateInstance = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                        fieldDeserializer4.setValue(obj, objCreateInstance);
                                    }
                                    jSONLexer.nextTokenWithColon(defaultFieldDeserializer2.getFastMatchToken());
                                    fieldDeserializer5.parseField(defaultJSONParser, objCreateInstance, type, map);
                                    i11 = i10;
                                } catch (Exception e10) {
                                    throw new JSONException("parse unwrapped field error.", e10);
                                }
                            } else {
                                continue;
                            }
                        } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                            MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                            try {
                                Map<Object, Object> mapCreateMap = (Map) fieldInfo.field.get(obj);
                                if (mapCreateMap == null) {
                                    mapCreateMap = mapDeserializer.createMap(fieldInfo.fieldType);
                                    fieldDeserializer4.setValue(obj, mapCreateMap);
                                }
                                jSONLexer.nextTokenWithColon();
                                mapCreateMap.put(str, defaultJSONParser.parse(str));
                                i11 = i10;
                            } catch (Exception e11) {
                                throw new JSONException("parse unwrapped field error.", e11);
                            }
                        } else {
                            continue;
                        }
                    } else if (fieldInfo.method.getParameterTypes().length == 2) {
                        jSONLexer.nextTokenWithColon();
                        try {
                            fieldInfo.method.invoke(obj, str, defaultJSONParser.parse(str));
                            i11 = i10;
                        } catch (Exception e12) {
                            throw new JSONException("parse unwrapped field error.", e12);
                        }
                    } else {
                        continue;
                    }
                }
                i10++;
            }
            if (i11 != -1) {
                defaultJSONParser.parseExtra(obj, str);
                return false;
            }
            if (iArr != null) {
                int i17 = i11 / 32;
                iArr[i17] = iArr[i17] | (r17 << (i11 % 32));
            }
            return r17;
        }
        fieldDeserializer = fieldDeserializer3;
        z10 = true;
        fieldDeserializer2 = fieldDeserializer;
        r17 = z10;
        if (fieldDeserializer2 == null) {
            i3 = 0;
            while (true) {
                fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i3 < fieldDeserializerArr.length) {
                    i3 = -1;
                    break;
                }
                if (fieldDeserializerArr[i3] == fieldDeserializer2) {
                    break;
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
            }
            jSONLexer.nextTokenWithColon(fieldDeserializer2.getFastMatchToken());
            fieldDeserializer2.parseField(defaultJSONParser, obj, type, map);
            if (iArr != null) {
                int i18 = i3 / 32;
                iArr[i18] = iArr[i18] | (r17 << (i3 % 32));
            }
            return r17;
        }
        if (jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
            throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
        }
        i10 = 0;
        i11 = -1;
        while (true) {
            fieldDeserializerArr2 = this.sortedFieldDeserializers;
            if (i10 < fieldDeserializerArr2.length) {
                break;
                break;
            }
            FieldDeserializer fieldDeserializer6 = fieldDeserializerArr2[i10];
            fieldInfo = fieldDeserializer6.fieldInfo;
            if (!fieldInfo.unwrapped) {
            }
            i10++;
        }
        if (i11 != -1) {
            defaultJSONParser.parseExtra(obj, str);
            return false;
        }
        if (iArr != null) {
            int i19 = i11 / 32;
            iArr[i19] = iArr[i19] | (r17 << (i11 % 32));
        }
        return r17;
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i3, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i3, iArr);
    }

    public Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer = objectDeserializer instanceof EnumDeserializer ? (EnumDeserializer) objectDeserializer : null;
        if (enumDeserializer == null) {
            jSONLexerBase.matchStat = -1;
            return null;
        }
        long jScanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
        if (jSONLexerBase.matchStat <= 0) {
            return null;
        }
        Enum enumByHashCode = enumDeserializer.getEnumByHashCode(jScanEnumSymbol);
        if (enumByHashCode == null) {
            if (jScanEnumSymbol == TypeUtils.fnv1a_64_magic_hashcode) {
                return null;
            }
            if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException("not match enum value, " + enumDeserializer.enumClass);
            }
        }
        return enumByHashCode;
    }

    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str, iArr);
        if (fieldDeserializer == null) {
            int i3 = 0;
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i10 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i10 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i10] = fieldDeserializerArr[i10].fieldInfo.nameHashCode;
                    i10++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str));
            if (iBinarySearch < 0) {
                iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str));
            }
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith(az.f24049ae);
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.smartMatchHashArrayMapping == null) {
                    short[] sArr = new short[this.smartMatchHashArray.length];
                    Arrays.fill(sArr, (short) -1);
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i3 >= fieldDeserializerArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, fieldDeserializerArr2[i3].fieldInfo.nameHashCode);
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i3;
                        }
                        i3++;
                    }
                    this.smartMatchHashArrayMapping = sArr;
                }
                short s10 = this.smartMatchHashArrayMapping[iBinarySearch];
                if (s10 != -1 && !isSetFlag(s10, iArr)) {
                    fieldDeserializer = this.sortedFieldDeserializers[s10];
                }
            }
            if (fieldDeserializer != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return fieldDeserializer;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 26721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r43, java.lang.reflect.Type r44, java.lang.Object r45, java.lang.Object r46, int r47, int[] r48) {
        /*
            Method dump skipped, instruction units count: 2672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        ParserConfig.AutoTypeCheckHandler autoTypeCheckHandlerNewInstance;
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        JSONType jSONType = javaBeanInfo.jsonType;
        HashMap map = null;
        if (jSONType == null || jSONType.autoTypeCheckHandler() == ParserConfig.AutoTypeCheckHandler.class) {
            autoTypeCheckHandlerNewInstance = null;
        } else {
            try {
                autoTypeCheckHandlerNewInstance = javaBeanInfo.jsonType.autoTypeCheckHandler().newInstance();
            } catch (Exception unused) {
                autoTypeCheckHandlerNewInstance = null;
            }
        }
        this.autoTypeCheckHandler = autoTypeCheckHandlerNewInstance;
        FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
        int length = fieldInfoArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i3];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
            this.sortedFieldDeserializers[i3] = fieldDeserializerCreateFieldDeserializer;
            if (length > 128) {
                if (this.fieldDeserializerMap == null) {
                    this.fieldDeserializerMap = new HashMap();
                }
                this.fieldDeserializerMap.put(fieldInfo.name, fieldDeserializerCreateFieldDeserializer);
            }
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
        int length2 = fieldInfoArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            this.fieldDeserializers[i10] = getFieldDeserializer(javaBeanInfo.fields[i10].name);
        }
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i3 = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i10 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i10 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i10] = TypeUtils.fnv1a_64(fieldDeserializerArr[i10].fieldInfo.name);
                i10++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int iBinarySearch = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i3 >= fieldDeserializerArr2.length) {
                    break;
                }
                int iBinarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i3].fieldInfo.name));
                if (iBinarySearch2 >= 0) {
                    sArr[iBinarySearch2] = (short) i3;
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s10 = this.hashArrayMapping[iBinarySearch];
        if (s10 != -1) {
            return this.sortedFieldDeserializers[s10];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01da  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:85:0x014d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0151  */
    /* JADX WARN: Code duplicated, block: B:88:0x0158  */
    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z10;
        Constructor<?> constructor;
        FieldInfo[] fieldInfoArr;
        Integer num;
        FieldInfo[] fieldInfoArr2;
        String str;
        Object objCast;
        double d10;
        float f10;
        String jSONString;
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor2 = javaBeanInfo.creatorConstructor;
        Class<?> cls = Double.TYPE;
        Class<?> cls2 = Float.TYPE;
        Class<?> cls3 = Long.TYPE;
        Class<?> cls4 = Integer.TYPE;
        Class<?> cls5 = Boolean.TYPE;
        if (constructor2 == null && javaBeanInfo.factoryMethod == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                FieldDeserializer fieldDeserializerSmartMatch = smartMatch(key);
                if (fieldDeserializerSmartMatch != null) {
                    FieldInfo fieldInfo = fieldDeserializerSmartMatch.fieldInfo;
                    Field field = fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    Class<?> cls6 = fieldInfo.fieldClass;
                    JSONField annotation = fieldInfo.getAnnotation();
                    if (fieldInfo.declaringClass != null && (!cls6.isInstance(value) || (annotation != null && annotation.deserializeUsing() != Void.class))) {
                        if (value instanceof String) {
                            jSONString = (String) value;
                            if (!JSONValidator.from(jSONString).validate()) {
                                jSONString = JSON.toJSONString(value);
                            }
                        } else {
                            jSONString = JSON.toJSONString(value);
                        }
                        fieldDeserializerSmartMatch.parseField(new DefaultJSONParser(jSONString), objCreateInstance, type, null);
                    } else if (field != null && fieldInfo.method == null) {
                        Class<?> type2 = field.getType();
                        if (type2 == cls5) {
                            if (value == Boolean.FALSE) {
                                field.setBoolean(objCreateInstance, false);
                            } else if (value == Boolean.TRUE) {
                                field.setBoolean(objCreateInstance, true);
                            } else {
                                str = fieldInfo.format;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                        } else {
                                            objCast = TypeUtils.cast(value, type, parserConfig);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                                fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                            }
                        } else if (type2 == cls4) {
                            if (value instanceof Number) {
                                field.setInt(objCreateInstance, ((Number) value).intValue());
                            } else {
                                str = fieldInfo.format;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                        } else {
                                            objCast = TypeUtils.cast(value, type, parserConfig);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                                fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                            }
                        } else if (type2 == cls3) {
                            if (value instanceof Number) {
                                field.setLong(objCreateInstance, ((Number) value).longValue());
                            } else {
                                str = fieldInfo.format;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                        } else {
                                            objCast = TypeUtils.cast(value, type, parserConfig);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                                fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                            }
                        } else if (type2 == cls2) {
                            if (value instanceof Number) {
                                field.setFloat(objCreateInstance, ((Number) value).floatValue());
                            } else if (value instanceof String) {
                                String str2 = (String) value;
                                if (str2.length() <= 10) {
                                    f10 = TypeUtils.parseFloat(str2);
                                } else {
                                    f10 = Float.parseFloat(str2);
                                }
                                field.setFloat(objCreateInstance, f10);
                            } else {
                                str = fieldInfo.format;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                        } else {
                                            objCast = TypeUtils.cast(value, type, parserConfig);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                                fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                            }
                        } else if (type2 == cls) {
                            if (value instanceof Number) {
                                field.setDouble(objCreateInstance, ((Number) value).doubleValue());
                            } else if (value instanceof String) {
                                String str3 = (String) value;
                                if (str3.length() <= 10) {
                                    d10 = TypeUtils.parseDouble(str3);
                                } else {
                                    d10 = Double.parseDouble(str3);
                                }
                                field.setDouble(objCreateInstance, d10);
                            } else {
                                str = fieldInfo.format;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                        } else {
                                            objCast = TypeUtils.cast(value, type, parserConfig);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                                fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                            }
                        } else if (value != null && type == value.getClass()) {
                            field.set(objCreateInstance, value);
                        } else {
                            str = fieldInfo.format;
                            if (str == null) {
                                if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                    } else {
                                        objCast = TypeUtils.cast(value, type, parserConfig);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                            } else if (str == null) {
                                if (type instanceof ParameterizedType) {
                                    objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                                } else {
                                    objCast = TypeUtils.cast(value, type, parserConfig);
                                }
                            } else if (type instanceof ParameterizedType) {
                                objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                            } else {
                                objCast = TypeUtils.cast(value, type, parserConfig);
                            }
                            fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                        }
                    } else {
                        str = fieldInfo.format;
                        if (str == null && type == Date.class) {
                            objCast = TypeUtils.castToDate(value, str);
                        } else if (str == null && (type instanceof Class) && ((Class) type).getName().equals("j$.time.LocalDateTime")) {
                            objCast = Jdk8DateCodec.castToLocalDateTime(value, str);
                        } else if (type instanceof ParameterizedType) {
                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                        } else {
                            objCast = TypeUtils.cast(value, type, parserConfig);
                        }
                        fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                    }
                }
            }
            Method method = this.beanInfo.buildMethod;
            if (method == null) {
                return objCreateInstance;
            }
            try {
                return method.invoke(objCreateInstance, null);
            } catch (Exception e10) {
                throw new JSONException("build object error", e10);
            }
        }
        FieldInfo[] fieldInfoArr3 = javaBeanInfo.fields;
        int length = fieldInfoArr3.length;
        Object[] objArr = new Object[length];
        int i3 = 0;
        HashMap map2 = null;
        while (i3 < length) {
            FieldInfo fieldInfo2 = fieldInfoArr3[i3];
            Object objValueOf = map.get(fieldInfo2.name);
            if (objValueOf == null) {
                Class<?> cls7 = fieldInfo2.fieldClass;
                if (cls7 == cls4) {
                    objValueOf = 0;
                } else {
                    if (cls7 == cls3) {
                        objValueOf = 0L;
                    } else {
                        fieldInfoArr2 = fieldInfoArr3;
                        if (cls7 == Short.TYPE) {
                            objValueOf = (short) 0;
                        } else if (cls7 == Byte.TYPE) {
                            objValueOf = (byte) 0;
                        } else if (cls7 == cls2) {
                            objValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                        } else if (cls7 == cls) {
                            objValueOf = Double.valueOf(0.0d);
                        } else if (cls7 == Character.TYPE) {
                            objValueOf = '0';
                        } else if (cls7 == cls5) {
                            objValueOf = Boolean.FALSE;
                        }
                    }
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(fieldInfo2.name, Integer.valueOf(i3));
                }
                fieldInfoArr2 = fieldInfoArr3;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(fieldInfo2.name, Integer.valueOf(i3));
            } else {
                fieldInfoArr2 = fieldInfoArr3;
            }
            objArr[i3] = objValueOf;
            i3++;
            fieldInfoArr3 = fieldInfoArr2;
        }
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                FieldDeserializer fieldDeserializerSmartMatch2 = smartMatch(key2);
                if (fieldDeserializerSmartMatch2 != null && (num = (Integer) map2.get(fieldDeserializerSmartMatch2.fieldInfo.name)) != null) {
                    objArr[num.intValue()] = value2;
                }
            }
        }
        JavaBeanInfo javaBeanInfo2 = this.beanInfo;
        if (javaBeanInfo2.creatorConstructor != null) {
            if (javaBeanInfo2.f14777kotlin) {
                boolean z11 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    Object obj = objArr[i10];
                    if (obj == null) {
                        FieldInfo[] fieldInfoArr4 = this.beanInfo.fields;
                        if (fieldInfoArr4 != null && i10 < fieldInfoArr4.length && fieldInfoArr4[i10].fieldClass == String.class) {
                            z11 = true;
                        }
                    } else {
                        Class<?> cls8 = obj.getClass();
                        Class<?> cls9 = this.beanInfo.fields[i10].fieldClass;
                        if (cls8 != cls9) {
                            objArr[i10] = TypeUtils.cast(obj, (Class) cls9, parserConfig);
                        }
                    }
                }
                z10 = z11;
            } else {
                z10 = false;
            }
            if (z10 && (constructor = this.beanInfo.kotlinDefaultConstructor) != null) {
                try {
                    Object objNewInstance = constructor.newInstance(null);
                    for (int i11 = 0; i11 < length; i11++) {
                        Object obj2 = objArr[i11];
                        if (obj2 != null && (fieldInfoArr = this.beanInfo.fields) != null && i11 < fieldInfoArr.length) {
                            fieldInfoArr[i11].set(objNewInstance, obj2);
                        }
                    }
                    return objNewInstance;
                } catch (Exception e11) {
                    throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e11);
                }
            }
            try {
                return this.beanInfo.creatorConstructor.newInstance(objArr);
            } catch (Exception e12) {
                throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e12);
            }
        }
        Method method2 = javaBeanInfo2.factoryMethod;
        if (method2 == null) {
            return null;
        }
        try {
            return method2.invoke(null, objArr);
        } catch (Exception e13) {
            throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e13);
        }
    }
}
