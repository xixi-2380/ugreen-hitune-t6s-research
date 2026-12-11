package com.alibaba.fastjson.util;

import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    public boolean f14777kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        int i3 = 0;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i10 = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i10] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i10++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i10] = (FieldInfo) it.next();
                i10++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f14777kotlin = zIsKotlin;
            if (!zIsKotlin) {
                if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                    while (true) {
                        Type[] typeArr = this.creatorConstructorParameterTypes;
                        if (i3 >= typeArr.length) {
                            return;
                        }
                        if (typeArr[i3] == this.fields[i3].fieldClass) {
                            i3++;
                        }
                    }
                }
                this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
                return;
            }
            this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
            try {
                this.kotlinDefaultConstructor = cls.getConstructor(null);
            } catch (Throwable unused) {
            }
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
            for (int i11 = 0; i11 < this.creatorConstructorParameters.length && i11 < parameterAnnotations.length; i11++) {
                Annotation[] annotationArr = parameterAnnotations[i11];
                int length = annotationArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        jSONField = null;
                        break;
                    }
                    Annotation annotation = annotationArr[i12];
                    if (annotation instanceof JSONField) {
                        jSONField = (JSONField) annotation;
                        break;
                    }
                    i12++;
                }
                if (jSONField != null) {
                    String strName = jSONField.name();
                    if (strName.length() > 0) {
                        this.creatorConstructorParameters[i11] = strName;
                    }
                }
            }
        }
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i3])) {
                        map.put(typeParameters[i3], map.get(actualTypeArguments[i3]));
                    } else {
                        map.put(typeParameters[i3], actualTypeArguments[i3]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:1: B:20:0x0053->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        Iterator<FieldInfo> it;
        String name;
        JSONField jSONField;
        int i3;
        int i10;
        int i11;
        int i12;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i13 = 0;
        while (i13 < length) {
            Field field = fieldArr[i13];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) != 0) {
                i12 = i13;
                break;
                break;
            }
            if ((modifiers & 16) == 0) {
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        name = field.getName();
                        jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                        if (jSONField != null) {
                            i3 = 0;
                            i10 = 0;
                            i11 = 0;
                        } else if (!jSONField.deserialize()) {
                            int iOrdinal = jSONField.ordinal();
                            int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                            int iOf2 = Feature.of(jSONField.parseFeatures());
                            if (jSONField.name().length() != 0) {
                                name = jSONField.name();
                            }
                            i3 = iOrdinal;
                            i10 = iOf;
                            i11 = iOf2;
                        }
                        if (propertyNamingStrategy != null) {
                            name = propertyNamingStrategy.translate(name);
                        }
                        i12 = i13;
                        add(list, new FieldInfo(name, null, field, cls, type, i3, i10, i11, null, jSONField, null, mapBuildGenericInfo));
                        break;
                        break;
                    }
                    if (it.next().name.equals(field.getName())) {
                    }
                    i12 = i13;
                    break;
                    break;
                }
            }
            Class<?> type2 = field.getType();
            if (!Map.class.isAssignableFrom(type2) && !Collection.class.isAssignableFrom(type2) && !AtomicLong.class.equals(type2) && !AtomicInteger.class.equals(type2) && !AtomicBoolean.class.equals(type2)) {
                i12 = i13;
                break;
                break;
            }
            it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    name = field.getName();
                    jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                    if (jSONField != null) {
                        i3 = 0;
                        i10 = 0;
                        i11 = 0;
                    } else if (!jSONField.deserialize()) {
                        int iOrdinal2 = jSONField.ordinal();
                        int iOf3 = SerializerFeature.of(jSONField.serialzeFeatures());
                        int iOf4 = Feature.of(jSONField.parseFeatures());
                        if (jSONField.name().length() != 0) {
                            name = jSONField.name();
                        }
                        i3 = iOrdinal2;
                        i10 = iOf3;
                        i11 = iOf4;
                    }
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    i12 = i13;
                    add(list, new FieldInfo(name, null, field, cls, type, i3, i10, i11, null, jSONField, null, mapBuildGenericInfo));
                    break;
                }
                if (it.next().name.equals(field.getName())) {
                }
                i12 = i13;
                break;
            }
            i13 = i12 + 1;
        }
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        if (constructor != null) {
                            throw new JSONException("multi-JSONCreator");
                        }
                        constructor = constructor3;
                        break;
                    }
                    Annotation[] annotationArr = parameterAnnotations[i3];
                    int length2 = annotationArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        }
                        if (annotationArr[i10] instanceof JSONField) {
                            break;
                        }
                        i10++;
                    }
                    i3++;
                }
            }
        }
        return constructor;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        for (Constructor<?> constructor2 : constructorArr) {
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
        }
        if (constructor == null && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            for (Constructor<?> constructor3 : constructorArr) {
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    return constructor3;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z10) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method == null && z10) {
            for (Method method3 : methodArr) {
                if (TypeUtils.isJacksonCreator(method3)) {
                    return method3;
                }
            }
        }
        return method;
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        Field field;
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str) || ((field = fieldInfo.field) != null && fieldInfo.getAnnotation() != null && field.getName().equals(str))) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z10, boolean z11) {
        return build(cls, type, propertyNamingStrategy, z10, z11, false);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0358  */
    /* JADX WARN: Code duplicated, block: B:182:0x035d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0497  */
    /* JADX WARN: Code duplicated, block: B:304:0x0687  */
    /* JADX WARN: Code duplicated, block: B:338:0x079a  */
    /* JADX WARN: Code duplicated, block: B:340:0x079f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:346:0x07af  */
    /* JADX WARN: Code duplicated, block: B:347:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:350:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:352:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:353:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:354:0x07ee A[PHI: r6 r7 r27
  0x07ee: PHI (r6v7 int) = (r6v6 int), (r6v11 int) binds: [B:346:0x07af, B:353:0x07ec] A[DONT_GENERATE, DONT_INLINE]
  0x07ee: PHI (r7v13 int) = (r7v12 int), (r7v17 int) binds: [B:346:0x07af, B:353:0x07ec] A[DONT_GENERATE, DONT_INLINE]
  0x07ee: PHI (r27v1 int) = (r27v0 int), (r27v2 int) binds: [B:346:0x07af, B:353:0x07ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:356:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:358:0x07f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:362:0x0802  */
    /* JADX WARN: Code duplicated, block: B:365:0x080d  */
    /* JADX WARN: Code duplicated, block: B:367:0x0819  */
    /* JADX WARN: Code duplicated, block: B:369:0x0825  */
    /* JADX WARN: Code duplicated, block: B:372:0x0833  */
    /* JADX WARN: Code duplicated, block: B:374:0x0837  */
    /* JADX WARN: Code duplicated, block: B:403:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:404:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:406:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:407:0x0901  */
    /* JADX WARN: Code duplicated, block: B:409:0x0908  */
    /* JADX WARN: Code duplicated, block: B:412:0x090f  */
    /* JADX WARN: Code duplicated, block: B:415:0x0936  */
    /* JADX WARN: Code duplicated, block: B:417:0x0939  */
    /* JADX WARN: Code duplicated, block: B:419:0x0943  */
    /* JADX WARN: Code duplicated, block: B:421:0x0949  */
    /* JADX WARN: Code duplicated, block: B:422:0x095a  */
    /* JADX WARN: Code duplicated, block: B:424:0x0978  */
    /* JADX WARN: Code duplicated, block: B:425:0x099e  */
    /* JADX WARN: Code duplicated, block: B:426:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:427:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:430:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:485:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:534:0x0822 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:403:0x08dd, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [com.alibaba.fastjson.annotation.JSONField] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z10, boolean z11, boolean z12) {
        Constructor<?> defaultConstructor;
        Class<?> cls2;
        Class<Collection> cls3;
        Class<JSONField> cls4;
        Map<TypeVariable, Type> map;
        int i3;
        Class<?> cls5;
        Class<String> cls6;
        Constructor<?> constructor;
        Class<JSONField> cls7;
        Class<String> cls8;
        Class<?> cls9;
        Field[] fieldArr;
        Method[] methodArr;
        Map<TypeVariable, Type> map2;
        Class<Collection> cls10;
        String str;
        ArrayList arrayList;
        Field field;
        String str2;
        Class<Collection> cls11;
        JSONField jSONField;
        String propertyNameByMethodName;
        Method[] methodArr2;
        Field[] fieldArr2;
        Field field2;
        Class<?> cls12;
        int i10;
        char cCharAt;
        ?? arrayList2;
        Field[] fieldArr3;
        String propertyNameByMethodName2;
        Field field3;
        boolean z13;
        int i11;
        ?? r10;
        PropertyNamingStrategy propertyNamingStrategy2;
        Class<JSONField> cls13;
        JSONField jSONField2;
        int iOf;
        int i12;
        int iOf2;
        Method method;
        int i13;
        int iOrdinal;
        int i14;
        int i15;
        String str3;
        StringBuilder sb2;
        StringBuilder sb3;
        String str4;
        char cCharAt2;
        Constructor<?> creatorConstructor;
        Method method2;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        Class<?>[] parameterTypes;
        Class<?>[] clsArr;
        JSONField jSONField3;
        Class<JSONField> cls14;
        int iOrdinal2;
        int iOf3;
        int i16;
        JSONField jSONField4;
        int i17;
        int iOf4;
        int iOf5;
        String strName;
        String[] strArrLookupParameterNames3;
        JSONField jSONField5;
        String strName2;
        Field field4;
        int iOrdinal3;
        int iOf6;
        int iOf7;
        Constructor<?> creatorConstructor2;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls15 = cls;
        JSONType jSONType = (JSONType) TypeUtils.getAnnotation(cls15, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy3 = (jSONType == null || (propertyNamingStrategyNaming = jSONType.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls15, jSONType);
        Field[] declaredFields = cls15.getDeclaredFields();
        Method[] methods = cls15.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls15);
        boolean zIsKotlin = TypeUtils.isKotlin(cls15);
        Constructor<?>[] declaredConstructors = cls15.getDeclaredConstructors();
        if (zIsKotlin && declaredConstructors.length != 1) {
            defaultConstructor = null;
        } else if (builderClass == null) {
            defaultConstructor = getDefaultConstructor(cls15, declaredConstructors);
        } else {
            defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
        }
        ArrayList arrayList3 = new ArrayList();
        if (z10) {
            for (Class<?> superclass = cls15; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls15, type, propertyNamingStrategy3, arrayList3, superclass.getDeclaredFields());
            }
            if (defaultConstructor != null) {
                TypeUtils.setAccessible(defaultConstructor);
            }
            return new JavaBeanInfo(cls, builderClass, defaultConstructor, null, null, null, jSONType, arrayList3);
        }
        Class<?> cls16 = builderClass;
        Constructor<?> constructor2 = defaultConstructor;
        Method method3 = null;
        Method method4 = null;
        boolean z14 = cls15.isInterface() || Modifier.isAbstract(cls15.getModifiers());
        Class<Collection> cls17 = Collection.class;
        Class<?> cls18 = Object.class;
        Class<String> cls19 = String.class;
        Class<JSONField> cls20 = JSONField.class;
        PropertyNamingStrategy propertyNamingStrategy4 = propertyNamingStrategy3;
        if ((constructor2 == null && cls16 == null) || z14) {
            Type mixInAnnotations = JSON.getMixInAnnotations(cls15);
            if (!(mixInAnnotations instanceof Class) || (creatorConstructor2 = getCreatorConstructor(((Class) mixInAnnotations).getConstructors())) == null) {
                creatorConstructor = null;
            } else {
                try {
                    creatorConstructor = cls15.getConstructor(creatorConstructor2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    creatorConstructor = null;
                }
            }
            if (creatorConstructor == null) {
                creatorConstructor = getCreatorConstructor(declaredConstructors);
            }
            constructor = creatorConstructor;
            if (constructor != null && !z14) {
                TypeUtils.setAccessible(constructor);
                Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                if (parameterTypes2.length > 0) {
                    Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor);
                    int i18 = 0;
                    String[] strArr = null;
                    while (i18 < parameterTypes2.length && i18 < parameterAnnotations.length) {
                        Annotation[] annotationArr = parameterAnnotations[i18];
                        int length = annotationArr.length;
                        Annotation[][] annotationArr2 = parameterAnnotations;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= length) {
                                strArrLookupParameterNames3 = strArr;
                                jSONField5 = null;
                                break;
                            }
                            int i20 = i19;
                            Annotation annotation = annotationArr[i20];
                            strArrLookupParameterNames3 = strArr;
                            if (annotation instanceof JSONField) {
                                jSONField5 = (JSONField) annotation;
                                break;
                            }
                            i19 = i20 + 1;
                            strArr = strArrLookupParameterNames3;
                        }
                        Class<?> cls21 = parameterTypes2[i18];
                        Type type2 = constructor.getGenericParameterTypes()[i18];
                        if (jSONField5 != null) {
                            field4 = TypeUtils.getField(cls15, jSONField5.name(), declaredFields);
                            iOrdinal3 = jSONField5.ordinal();
                            iOf6 = SerializerFeature.of(jSONField5.serialzeFeatures());
                            iOf7 = Feature.of(jSONField5.parseFeatures());
                            strName2 = jSONField5.name();
                        } else {
                            strName2 = null;
                            field4 = null;
                            iOrdinal3 = 0;
                            iOf6 = 0;
                            iOf7 = 0;
                        }
                        if (strName2 == null || strName2.length() == 0) {
                            if (strArrLookupParameterNames3 == null) {
                                strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                            }
                            strName2 = strArrLookupParameterNames3[i18];
                        }
                        if (field4 == null) {
                            if (strArrLookupParameterNames3 == null) {
                                if (zIsKotlin) {
                                    strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls15);
                                } else {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                                }
                            }
                            String[] strArr2 = strArrLookupParameterNames3;
                            if (strArr2.length > i18) {
                                field4 = TypeUtils.getField(cls15, strArr2[i18], declaredFields);
                            }
                            strArrLookupParameterNames3 = strArr2;
                        }
                        Class<Collection> cls22 = cls17;
                        Field field5 = field4;
                        ArrayList arrayList4 = arrayList3;
                        Class<?> cls23 = cls15;
                        cls15 = cls23;
                        add(arrayList4, new FieldInfo(strName2, cls23, cls21, type2, field5, iOrdinal3, iOf6, iOf7));
                        i18++;
                        cls19 = cls19;
                        cls18 = cls18;
                        arrayList3 = arrayList4;
                        parameterAnnotations = annotationArr2;
                        strArr = strArrLookupParameterNames3;
                        mapBuildGenericInfo = mapBuildGenericInfo;
                        cls20 = cls20;
                        cls17 = cls22;
                    }
                }
                cls3 = cls17;
                Class<JSONField> cls24 = cls20;
                map = mapBuildGenericInfo;
                i3 = 0;
                cls5 = cls18;
                cls6 = cls19;
                cls2 = cls15;
                arrayList3 = arrayList3;
                cls16 = cls16;
                cls4 = cls24;
            } else {
                cls3 = cls17;
                arrayList3 = arrayList3;
                Class<JSONField> cls25 = cls20;
                map = mapBuildGenericInfo;
                boolean z15 = true;
                i3 = 0;
                cls5 = cls18;
                cls6 = cls19;
                Method factoryMethod = getFactoryMethod(cls15, methods, z12);
                if (factoryMethod != null) {
                    TypeUtils.setAccessible(factoryMethod);
                    Class<?>[] parameterTypes3 = factoryMethod.getParameterTypes();
                    if (parameterTypes3.length > 0) {
                        Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                        int i21 = 0;
                        String[] strArrLookupParameterNames4 = null;
                        while (i21 < parameterTypes3.length) {
                            Annotation[] annotationArr3 = parameterAnnotations2[i21];
                            int length2 = annotationArr3.length;
                            int i22 = 0;
                            while (true) {
                                if (i22 >= length2) {
                                    jSONField4 = null;
                                    break;
                                }
                                Annotation annotation2 = annotationArr3[i22];
                                if (annotation2 instanceof JSONField) {
                                    jSONField4 = (JSONField) annotation2;
                                    break;
                                }
                                i22++;
                            }
                            if (jSONField4 == null && (!z12 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                throw new JSONException("illegal json creator");
                            }
                            if (jSONField4 != null) {
                                strName = jSONField4.name();
                                int iOrdinal4 = jSONField4.ordinal();
                                iOf4 = SerializerFeature.of(jSONField4.serialzeFeatures());
                                iOf5 = Feature.of(jSONField4.parseFeatures());
                                i17 = iOrdinal4;
                            } else {
                                i17 = 0;
                                iOf4 = 0;
                                iOf5 = 0;
                                strName = null;
                            }
                            if (strName == null || strName.length() == 0) {
                                if (strArrLookupParameterNames4 == null) {
                                    strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                }
                                strName = strArrLookupParameterNames4[i21];
                            }
                            String[] strArr3 = strArrLookupParameterNames4;
                            String str5 = strName;
                            add(arrayList3, new FieldInfo(str5, cls15, parameterTypes3[i21], factoryMethod.getGenericParameterTypes()[i21], TypeUtils.getField(cls15, str5, declaredFields), i17, iOf4, iOf5));
                            i21++;
                            cls15 = cls;
                            strArrLookupParameterNames4 = strArr3;
                            parameterTypes3 = parameterTypes3;
                        }
                        return new JavaBeanInfo(cls, cls16, null, null, factoryMethod, null, jSONType, arrayList3);
                    }
                    method2 = factoryMethod;
                } else {
                    method2 = factoryMethod;
                    if (!z14) {
                        String name = cls15.getName();
                        if (zIsKotlin && declaredConstructors.length > 0) {
                            String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls15);
                            Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, koltinConstructorParameters);
                            TypeUtils.setAccessible(kotlinConstructor);
                            constructor = kotlinConstructor;
                            strArrLookupParameterNames = koltinConstructorParameters;
                        } else {
                            int length3 = declaredConstructors.length;
                            int i23 = 0;
                            String[] strArr4 = null;
                            while (true) {
                                if (i23 >= length3) {
                                    strArrLookupParameterNames = strArr4;
                                    break;
                                }
                                Constructor<?> constructor3 = declaredConstructors[i23];
                                Class<?>[] parameterTypes4 = constructor3.getParameterTypes();
                                if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                    boolean z16 = z15;
                                    if (parameterTypes4.length == 2) {
                                        if (parameterTypes4[0] == cls6 && parameterTypes4[z16 ? 1 : 0] == cls6) {
                                            constructor3.setAccessible(z16);
                                            strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor3);
                                            constructor = constructor3;
                                        }
                                    }
                                } else if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                    if (parameterTypes4.length == 3 && parameterTypes4[0] == cls5 && parameterTypes4[1] == cls5) {
                                        Class<Collection> cls26 = cls3;
                                        if (parameterTypes4[2] == cls26) {
                                            constructor3.setAccessible(true);
                                            constructor = constructor3;
                                            cls3 = cls26;
                                            strArrLookupParameterNames = new String[]{"principal", "credentials", "authorities"};
                                            break;
                                        }
                                        cls3 = cls26;
                                    }
                                } else {
                                    Class<Collection> cls27 = cls3;
                                    if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                        cls3 = cls27;
                                        if (parameterTypes4.length == 1 && parameterTypes4[0] == cls6) {
                                            strArrLookupParameterNames = new String[]{"authority"};
                                            constructor = constructor3;
                                            break;
                                        }
                                    } else {
                                        cls3 = cls27;
                                        if ((constructor3.getModifiers() & 1) != 0 && (strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor3)) != null && strArrLookupParameterNames2.length != 0 && (constructor == null || strArr4 == null || strArrLookupParameterNames2.length > strArr4.length)) {
                                            constructor = constructor3;
                                            strArr4 = strArrLookupParameterNames2;
                                        }
                                    }
                                }
                                i23++;
                                z15 = true;
                            }
                            if (strArrLookupParameterNames != null) {
                                parameterTypes = constructor.getParameterTypes();
                            } else {
                                parameterTypes = null;
                            }
                            if (strArrLookupParameterNames == null && parameterTypes.length == strArrLookupParameterNames.length) {
                                Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor);
                                int i24 = 0;
                                while (i24 < parameterTypes.length) {
                                    Annotation[] annotationArr4 = parameterAnnotations3[i24];
                                    String str6 = strArrLookupParameterNames[i24];
                                    int length4 = annotationArr4.length;
                                    int i25 = 0;
                                    while (true) {
                                        if (i25 >= length4) {
                                            clsArr = parameterTypes;
                                            jSONField3 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr4[i25];
                                        clsArr = parameterTypes;
                                        if (annotation3 instanceof JSONField) {
                                            jSONField3 = (JSONField) annotation3;
                                            break;
                                        }
                                        i25++;
                                        parameterTypes = clsArr;
                                    }
                                    Class<?> cls28 = clsArr[i24];
                                    Type type3 = constructor.getGenericParameterTypes()[i24];
                                    Field field6 = TypeUtils.getField(cls15, str6, declaredFields);
                                    if (field6 == null || jSONField3 != null) {
                                        cls14 = cls25;
                                    } else {
                                        cls14 = cls25;
                                        jSONField3 = (JSONField) TypeUtils.getAnnotation(field6, cls14);
                                    }
                                    if (jSONField3 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name) && "password".equals(str6)) {
                                            iOf3 = Feature.InitStringFieldAsEmpty.mask;
                                            i16 = 0;
                                            iOrdinal2 = 0;
                                        } else {
                                            i16 = 0;
                                            iOf3 = 0;
                                            iOrdinal2 = 0;
                                        }
                                    } else {
                                        String strName3 = jSONField3.name();
                                        if (strName3.length() != 0) {
                                            str6 = strName3;
                                        }
                                        iOrdinal2 = jSONField3.ordinal();
                                        int iOf8 = SerializerFeature.of(jSONField3.serialzeFeatures());
                                        iOf3 = Feature.of(jSONField3.parseFeatures());
                                        i16 = iOf8;
                                    }
                                    add(arrayList3, new FieldInfo(str6, cls, cls28, type3, field6, iOrdinal2, i16, iOf3));
                                    i24++;
                                    cls15 = cls;
                                    cls25 = cls14;
                                    name = name;
                                    parameterTypes = clsArr;
                                    strArrLookupParameterNames = strArrLookupParameterNames;
                                }
                                cls4 = cls25;
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, cls16, null, constructor, null, null, jSONType, arrayList3);
                                }
                                cls2 = cls;
                                constructor = constructor;
                            } else {
                                throw new JSONException(o.k(cls15, "default constructor not found. "));
                            }
                        }
                        if (strArrLookupParameterNames != null) {
                            parameterTypes = constructor.getParameterTypes();
                        } else {
                            parameterTypes = null;
                        }
                        if (strArrLookupParameterNames == null) {
                        }
                        throw new JSONException(o.k(cls15, "default constructor not found. "));
                    }
                    method3 = method2;
                }
                cls2 = cls15;
                cls4 = cls25;
                method3 = method2;
            }
        } else {
            cls2 = cls15;
            cls3 = cls17;
            cls4 = cls20;
            map = mapBuildGenericInfo;
            cls16 = cls16;
            i3 = 0;
            cls5 = cls18;
            cls6 = cls19;
            constructor = null;
        }
        if (constructor2 != null) {
            TypeUtils.setAccessible(constructor2);
        }
        String str7 = TmpConstant.PROPERTY_IDENTIFIER_SET;
        if (cls16 == null) {
            cls7 = cls4;
            cls8 = cls6;
            cls9 = cls5;
            fieldArr = declaredFields;
            methodArr = methods;
            map2 = map;
            cls10 = cls3;
            str = TmpConstant.PROPERTY_IDENTIFIER_SET;
            arrayList = arrayList3;
            field = null;
        } else {
            Class<JSONPOJOBuilder> cls29 = JSONPOJOBuilder.class;
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls16, cls29);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            Method[] methods2 = cls16.getMethods();
            int length5 = methods2.length;
            int i26 = i3;
            while (i26 < length5) {
                Class<JSONPOJOBuilder> cls30 = cls29;
                Method method5 = methods2[i26];
                if (!Modifier.isStatic(method5.getModifiers()) && method5.getReturnType().equals(cls16)) {
                    JSONField superMethodAnnotation = (JSONField) TypeUtils.getAnnotation(method5, cls4);
                    if (superMethodAnnotation == null) {
                        superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls2, method5);
                    }
                    if (superMethodAnnotation == null) {
                        i13 = i26;
                        iOrdinal = i3;
                        i14 = iOrdinal;
                        i15 = i14;
                    } else if (superMethodAnnotation.deserialize()) {
                        int i27 = i26;
                        iOrdinal = superMethodAnnotation.ordinal();
                        int iOf9 = SerializerFeature.of(superMethodAnnotation.serialzeFeatures());
                        int iOf10 = Feature.of(superMethodAnnotation.parseFeatures());
                        if (superMethodAnnotation.name().length() != 0) {
                            str4 = strWithPrefix;
                            length5 = length5;
                            cls30 = cls30;
                            cls5 = cls5;
                            declaredFields = declaredFields;
                            methods = methods;
                            map = map;
                            str7 = str7;
                            cls3 = cls3;
                            cls4 = cls4;
                            cls6 = cls6;
                            arrayList3 = arrayList3;
                            i13 = i27;
                            methods2 = methods2;
                            add(arrayList3, new FieldInfo(superMethodAnnotation.name(), method5, null, cls, type, iOrdinal, iOf9, iOf10, superMethodAnnotation, null, null, map));
                        } else {
                            i14 = iOf9;
                            i13 = i27;
                            i15 = iOf10;
                        }
                    } else {
                        str4 = strWithPrefix;
                        methods2 = methods2;
                        length5 = length5;
                        i13 = i26;
                        cls30 = cls30;
                        cls4 = cls4;
                        cls6 = cls6;
                        cls5 = cls5;
                        declaredFields = declaredFields;
                        methods = methods;
                        map = map;
                        cls3 = cls3;
                        str7 = str7;
                        arrayList3 = arrayList3;
                    }
                    String name2 = method5.getName();
                    if (name2.startsWith(str7) && name2.length() > 3) {
                        sb3 = new StringBuilder(name2.substring(3));
                    } else {
                        if (strWithPrefix.length() == 0) {
                            sb3 = new StringBuilder(name2);
                        } else {
                            str3 = strWithPrefix;
                            if (name2.startsWith(str3) && name2.length() > str3.length()) {
                                sb2 = new StringBuilder(name2.substring(str3.length()));
                                cCharAt2 = sb2.charAt(i3);
                                if (str3.length() != 0 || Character.isUpperCase(cCharAt2)) {
                                    sb2.setCharAt(i3, Character.toLowerCase(cCharAt2));
                                    str4 = str3;
                                    add(arrayList3, new FieldInfo(sb2.toString(), method5, null, cls, type, iOrdinal, i14, i15, superMethodAnnotation, null, null, map));
                                }
                            }
                        }
                        str4 = str3;
                    }
                    sb2 = sb3;
                    str3 = strWithPrefix;
                    cCharAt2 = sb2.charAt(i3);
                    if (str3.length() != 0) {
                    }
                    sb2.setCharAt(i3, Character.toLowerCase(cCharAt2));
                    str4 = str3;
                    add(arrayList3, new FieldInfo(sb2.toString(), method5, null, cls, type, iOrdinal, i14, i15, superMethodAnnotation, null, null, map));
                } else {
                    str4 = strWithPrefix;
                    methods2 = methods2;
                    length5 = length5;
                    i13 = i26;
                    cls30 = cls30;
                    cls4 = cls4;
                    cls6 = cls6;
                    cls5 = cls5;
                    declaredFields = declaredFields;
                    methods = methods;
                    map = map;
                    cls3 = cls3;
                    str7 = str7;
                    arrayList3 = arrayList3;
                }
                i26 = i13 + 1;
                cls2 = cls;
                map = map;
                arrayList3 = arrayList3;
                str7 = str7;
                methods2 = methods2;
                length5 = length5;
                strWithPrefix = str4;
                declaredFields = declaredFields;
                cls29 = cls30;
                cls3 = cls3;
                cls5 = cls5;
                cls6 = cls6;
                cls4 = cls4;
                i3 = 0;
                methods = methods;
            }
            cls7 = cls4;
            cls8 = cls6;
            cls9 = cls5;
            fieldArr = declaredFields;
            methodArr = methods;
            map2 = map;
            cls10 = cls3;
            str = str7;
            arrayList = arrayList3;
            JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls16, cls29);
            String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
            if (strBuildMethod == null || strBuildMethod.length() == 0) {
                strBuildMethod = "build";
            }
            field = null;
            try {
                method = cls16.getMethod(strBuildMethod, null);
            } catch (NoSuchMethodException | SecurityException unused2) {
                method = null;
            }
            if (method == null) {
                try {
                    method = cls16.getMethod("create", null);
                } catch (NoSuchMethodException | SecurityException unused3) {
                }
            }
            if (method != null) {
                TypeUtils.setAccessible(method);
                method4 = method;
            } else {
                throw new JSONException("buildMethod not found.");
            }
        }
        Method[] methodArr3 = methodArr;
        int length6 = methodArr3.length;
        int i28 = 0;
        while (true) {
            str2 = TmpConstant.PROPERTY_IDENTIFIER_GET;
            if (i28 >= length6) {
                break;
            }
            int i29 = length6;
            Method method6 = methodArr3[i28];
            String name3 = method6.getName();
            if (!Modifier.isStatic(method6.getModifiers())) {
                Class<?> returnType = method6.getReturnType();
                if (returnType.equals(Void.TYPE) || returnType.equals(method6.getDeclaringClass())) {
                    cls9 = cls9;
                    if (method6.getDeclaringClass() != cls9) {
                        Class<?>[] parameterTypes5 = method6.getParameterTypes();
                        if (parameterTypes5.length != 0) {
                            if (parameterTypes5.length > 2) {
                                field = field;
                                methodArr3 = methodArr3;
                                i28 = i28;
                                i29 = i29;
                                cls9 = cls9;
                            } else {
                                Class<JSONField> cls31 = cls7;
                                JSONField superMethodAnnotation2 = (JSONField) TypeUtils.getAnnotation(method6, cls31);
                                i29 = i29;
                                int iOrdinal5 = 0;
                                int iOf11 = 0;
                                int i30 = 0;
                                if (superMethodAnnotation2 != null) {
                                    if (parameterTypes5.length == 2) {
                                        i28 = i28;
                                        Class<String> cls32 = cls8;
                                        if (parameterTypes5[0] != cls32) {
                                            field = null;
                                            cls8 = cls32;
                                        } else if (parameterTypes5[1] == cls9) {
                                            cls8 = cls32;
                                            cls9 = cls9;
                                            cls16 = cls16;
                                            cls31 = cls31;
                                            field = null;
                                            methodArr3 = methodArr3;
                                            add(arrayList, new FieldInfo("", method6, null, cls, type, 0, 0, 0, superMethodAnnotation2, null, null, map2));
                                        } else {
                                            field = null;
                                            cls8 = cls32;
                                            cls9 = cls9;
                                            cls31 = cls31;
                                            cls16 = cls16;
                                            superMethodAnnotation2 = superMethodAnnotation2;
                                            i10 = 1;
                                        }
                                        str = str;
                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                        cls7 = cls31;
                                    } else {
                                        i28 = i28;
                                        cls9 = cls9;
                                        cls31 = cls31;
                                        cls16 = cls16;
                                        superMethodAnnotation2 = superMethodAnnotation2;
                                        cls8 = cls8;
                                        i10 = 1;
                                        field = null;
                                    }
                                    methodArr3 = methodArr3;
                                    if (parameterTypes5.length == i10) {
                                        if (superMethodAnnotation2 == null) {
                                            superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method6);
                                        }
                                        if (superMethodAnnotation2 != null && name3.length() < 4) {
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                            cls7 = cls31;
                                        } else if (superMethodAnnotation2 != null) {
                                            if (superMethodAnnotation2.deserialize()) {
                                                iOrdinal5 = superMethodAnnotation2.ordinal();
                                                iOf11 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                                                iOf2 = Feature.of(superMethodAnnotation2.parseFeatures());
                                                if (superMethodAnnotation2.name().length() != 0) {
                                                    add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method6, null, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation2, null, null, map2));
                                                } else {
                                                    i30 = iOf2;
                                                    if (superMethodAnnotation2 == null) {
                                                        cCharAt = name3.charAt(3);
                                                        if (zIsKotlin) {
                                                            arrayList2 = new ArrayList();
                                                            methodArr3 = methodArr3;
                                                            for (i12 = 0; i12 < methodArr3.length; i12++) {
                                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                    arrayList2.add(methodArr3[i12].getName());
                                                                }
                                                            }
                                                        } else {
                                                            methodArr3 = methodArr3;
                                                            arrayList2 = field;
                                                        }
                                                        if (Character.isUpperCase(cCharAt)) {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                } else {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        } else {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        }
                                                    } else {
                                                        cCharAt = name3.charAt(3);
                                                        if (zIsKotlin) {
                                                            arrayList2 = new ArrayList();
                                                            methodArr3 = methodArr3;
                                                            while (i12 < methodArr3.length) {
                                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                    arrayList2.add(methodArr3[i12].getName());
                                                                }
                                                            }
                                                        } else {
                                                            methodArr3 = methodArr3;
                                                            arrayList2 = field;
                                                        }
                                                        if (Character.isUpperCase(cCharAt)) {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        } else {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        }
                                                    }
                                                }
                                            }
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                            cls7 = cls31;
                                        } else if ((superMethodAnnotation2 == null || name3.startsWith(str)) && cls16 == null) {
                                            cCharAt = name3.charAt(3);
                                            if (zIsKotlin) {
                                                arrayList2 = new ArrayList();
                                                methodArr3 = methodArr3;
                                                while (i12 < methodArr3.length) {
                                                    if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                        arrayList2.add(methodArr3[i12].getName());
                                                    }
                                                }
                                            } else {
                                                methodArr3 = methodArr3;
                                                arrayList2 = field;
                                            }
                                            if (!Character.isUpperCase(cCharAt) || cCharAt > 512) {
                                                fieldArr3 = fieldArr;
                                                if (zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                            } else {
                                                if (cCharAt != '_') {
                                                    fieldArr3 = fieldArr;
                                                    if (cCharAt == 'f') {
                                                        propertyNameByMethodName2 = name3.substring(3);
                                                    } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                        propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                    } else {
                                                        propertyNameByMethodName2 = name3.substring(3);
                                                        Field field7 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                        if (field7 == null) {
                                                            methodArr3 = methodArr3;
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                            cls7 = cls31;
                                                        } else {
                                                            field3 = field7;
                                                        }
                                                    }
                                                } else if (zIsKotlin) {
                                                    propertyNameByMethodName2 = arrayList2.contains("g" + name3.substring(1)) ? name3.substring(3) : az.f24049ae + name3.substring(3);
                                                    fieldArr3 = fieldArr;
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                } else {
                                                    fieldArr3 = fieldArr;
                                                    String strSubstring = name3.substring(4);
                                                    field3 = TypeUtils.getField(cls, strSubstring, fieldArr3);
                                                    if (field3 != null || (field3 = TypeUtils.getField(cls, (propertyNameByMethodName2 = name3.substring(3)), fieldArr3)) == null) {
                                                        propertyNameByMethodName2 = strSubstring;
                                                    }
                                                }
                                                if (field3 == null) {
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                }
                                                if (field3 == null || parameterTypes5[0] != Boolean.TYPE) {
                                                    z13 = true;
                                                } else {
                                                    StringBuilder sb4 = new StringBuilder(az.f24049ae);
                                                    sb4.append(Character.toUpperCase(propertyNameByMethodName2.charAt(0)));
                                                    z13 = true;
                                                    sb4.append(propertyNameByMethodName2.substring(1));
                                                    field3 = TypeUtils.getField(cls, sb4.toString(), fieldArr3);
                                                }
                                                if (field3 != null) {
                                                    cls13 = cls31;
                                                    jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                    if (jSONField2 != null) {
                                                        cls7 = cls13;
                                                        i11 = i30;
                                                        r10 = jSONField2;
                                                    } else if (jSONField2.deserialize()) {
                                                        methodArr3 = methodArr3;
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        cls7 = cls13;
                                                    } else {
                                                        iOrdinal5 = jSONField2.ordinal();
                                                        iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                        iOf = Feature.of(jSONField2.parseFeatures());
                                                        if (jSONField2.name().length() != 0) {
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            cls7 = cls13;
                                                            methodArr3 = methodArr3;
                                                            add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        } else {
                                                            cls7 = cls13;
                                                            i11 = iOf;
                                                            r10 = jSONField2;
                                                        }
                                                    }
                                                } else {
                                                    cls7 = cls31;
                                                    i11 = i30;
                                                    r10 = field;
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                if (propertyNamingStrategy4 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr = fieldArr3;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                            }
                                            field3 = field;
                                            if (field3 == null) {
                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                            }
                                            if (field3 == null) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            if (field3 != null) {
                                                cls13 = cls31;
                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                if (jSONField2 != null) {
                                                    cls7 = cls13;
                                                    i11 = i30;
                                                    r10 = jSONField2;
                                                } else if (jSONField2.deserialize()) {
                                                    methodArr3 = methodArr3;
                                                    fieldArr = fieldArr3;
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    cls7 = cls13;
                                                } else {
                                                    iOrdinal5 = jSONField2.ordinal();
                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                    if (jSONField2.name().length() != 0) {
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        cls7 = cls13;
                                                        methodArr3 = methodArr3;
                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    } else {
                                                        cls7 = cls13;
                                                        i11 = iOf;
                                                        r10 = jSONField2;
                                                    }
                                                }
                                            } else {
                                                cls7 = cls31;
                                                i11 = i30;
                                                r10 = field;
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            if (propertyNamingStrategy4 != null) {
                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                            }
                                            fieldArr = fieldArr3;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                        } else {
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                            cls7 = cls31;
                                        }
                                    } else {
                                        str = str;
                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                        cls7 = cls31;
                                    }
                                } else {
                                    field = field;
                                    i28 = i28;
                                    cls8 = cls8;
                                }
                                i10 = 1;
                                methodArr3 = methodArr3;
                                if (parameterTypes5.length == i10) {
                                    if (superMethodAnnotation2 == null) {
                                        superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method6);
                                    }
                                    if (superMethodAnnotation2 != null) {
                                        if (superMethodAnnotation2 != null) {
                                            if (superMethodAnnotation2.deserialize()) {
                                                iOrdinal5 = superMethodAnnotation2.ordinal();
                                                iOf11 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                                                iOf2 = Feature.of(superMethodAnnotation2.parseFeatures());
                                                if (superMethodAnnotation2.name().length() != 0) {
                                                    add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method6, null, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation2, null, null, map2));
                                                } else {
                                                    i30 = iOf2;
                                                    if (superMethodAnnotation2 == null) {
                                                        cCharAt = name3.charAt(3);
                                                        if (zIsKotlin) {
                                                            arrayList2 = new ArrayList();
                                                            methodArr3 = methodArr3;
                                                            while (i12 < methodArr3.length) {
                                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                    arrayList2.add(methodArr3[i12].getName());
                                                                }
                                                            }
                                                        } else {
                                                            methodArr3 = methodArr3;
                                                            arrayList2 = field;
                                                        }
                                                        if (Character.isUpperCase(cCharAt)) {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        } else {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        }
                                                    } else {
                                                        cCharAt = name3.charAt(3);
                                                        if (zIsKotlin) {
                                                            arrayList2 = new ArrayList();
                                                            methodArr3 = methodArr3;
                                                            while (i12 < methodArr3.length) {
                                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                    arrayList2.add(methodArr3[i12].getName());
                                                                }
                                                            }
                                                        } else {
                                                            methodArr3 = methodArr3;
                                                            arrayList2 = field;
                                                        }
                                                        if (Character.isUpperCase(cCharAt)) {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        } else {
                                                            fieldArr3 = fieldArr;
                                                            if (zIsKotlin) {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                            }
                                                            field3 = field;
                                                            if (field3 == null) {
                                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                            }
                                                            if (field3 == null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = true;
                                                            }
                                                            if (field3 != null) {
                                                                cls13 = cls31;
                                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                                if (jSONField2 != null) {
                                                                    cls7 = cls13;
                                                                    i11 = i30;
                                                                    r10 = jSONField2;
                                                                } else if (jSONField2.deserialize()) {
                                                                    methodArr3 = methodArr3;
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    cls7 = cls13;
                                                                } else {
                                                                    iOrdinal5 = jSONField2.ordinal();
                                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                                    if (jSONField2.name().length() != 0) {
                                                                        fieldArr = fieldArr3;
                                                                        str = str;
                                                                        cls7 = cls13;
                                                                        methodArr3 = methodArr3;
                                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                    } else {
                                                                        cls7 = cls13;
                                                                        i11 = iOf;
                                                                        r10 = jSONField2;
                                                                    }
                                                                }
                                                            } else {
                                                                cls7 = cls31;
                                                                i11 = i30;
                                                                r10 = field;
                                                            }
                                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                                            if (propertyNamingStrategy4 != null) {
                                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                            }
                                                            fieldArr = fieldArr3;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                        }
                                                    }
                                                }
                                            }
                                            str = str;
                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                            cls7 = cls31;
                                        } else if (superMethodAnnotation2 == null) {
                                            cCharAt = name3.charAt(3);
                                            if (zIsKotlin) {
                                                arrayList2 = new ArrayList();
                                                methodArr3 = methodArr3;
                                                while (i12 < methodArr3.length) {
                                                    if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                        arrayList2.add(methodArr3[i12].getName());
                                                    }
                                                }
                                            } else {
                                                methodArr3 = methodArr3;
                                                arrayList2 = field;
                                            }
                                            if (Character.isUpperCase(cCharAt)) {
                                                fieldArr3 = fieldArr;
                                                if (zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                                field3 = field;
                                                if (field3 == null) {
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                }
                                                if (field3 == null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                                if (field3 != null) {
                                                    cls13 = cls31;
                                                    jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                    if (jSONField2 != null) {
                                                        cls7 = cls13;
                                                        i11 = i30;
                                                        r10 = jSONField2;
                                                    } else if (jSONField2.deserialize()) {
                                                        methodArr3 = methodArr3;
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        cls7 = cls13;
                                                    } else {
                                                        iOrdinal5 = jSONField2.ordinal();
                                                        iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                        iOf = Feature.of(jSONField2.parseFeatures());
                                                        if (jSONField2.name().length() != 0) {
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            cls7 = cls13;
                                                            methodArr3 = methodArr3;
                                                            add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        } else {
                                                            cls7 = cls13;
                                                            i11 = iOf;
                                                            r10 = jSONField2;
                                                        }
                                                    }
                                                } else {
                                                    cls7 = cls31;
                                                    i11 = i30;
                                                    r10 = field;
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                if (propertyNamingStrategy4 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr = fieldArr3;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                            } else {
                                                fieldArr3 = fieldArr;
                                                if (zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                                field3 = field;
                                                if (field3 == null) {
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                }
                                                if (field3 == null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                                if (field3 != null) {
                                                    cls13 = cls31;
                                                    jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                    if (jSONField2 != null) {
                                                        cls7 = cls13;
                                                        i11 = i30;
                                                        r10 = jSONField2;
                                                    } else if (jSONField2.deserialize()) {
                                                        methodArr3 = methodArr3;
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        cls7 = cls13;
                                                    } else {
                                                        iOrdinal5 = jSONField2.ordinal();
                                                        iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                        iOf = Feature.of(jSONField2.parseFeatures());
                                                        if (jSONField2.name().length() != 0) {
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            cls7 = cls13;
                                                            methodArr3 = methodArr3;
                                                            add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        } else {
                                                            cls7 = cls13;
                                                            i11 = iOf;
                                                            r10 = jSONField2;
                                                        }
                                                    }
                                                } else {
                                                    cls7 = cls31;
                                                    i11 = i30;
                                                    r10 = field;
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                if (propertyNamingStrategy4 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr = fieldArr3;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                            }
                                        } else {
                                            cCharAt = name3.charAt(3);
                                            if (zIsKotlin) {
                                                arrayList2 = new ArrayList();
                                                methodArr3 = methodArr3;
                                                while (i12 < methodArr3.length) {
                                                    if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                        arrayList2.add(methodArr3[i12].getName());
                                                    }
                                                }
                                            } else {
                                                methodArr3 = methodArr3;
                                                arrayList2 = field;
                                            }
                                            if (Character.isUpperCase(cCharAt)) {
                                                fieldArr3 = fieldArr;
                                                if (zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                                field3 = field;
                                                if (field3 == null) {
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                }
                                                if (field3 == null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                                if (field3 != null) {
                                                    cls13 = cls31;
                                                    jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                    if (jSONField2 != null) {
                                                        cls7 = cls13;
                                                        i11 = i30;
                                                        r10 = jSONField2;
                                                    } else if (jSONField2.deserialize()) {
                                                        methodArr3 = methodArr3;
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        cls7 = cls13;
                                                    } else {
                                                        iOrdinal5 = jSONField2.ordinal();
                                                        iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                        iOf = Feature.of(jSONField2.parseFeatures());
                                                        if (jSONField2.name().length() != 0) {
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            cls7 = cls13;
                                                            methodArr3 = methodArr3;
                                                            add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        } else {
                                                            cls7 = cls13;
                                                            i11 = iOf;
                                                            r10 = jSONField2;
                                                        }
                                                    }
                                                } else {
                                                    cls7 = cls31;
                                                    i11 = i30;
                                                    r10 = field;
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                if (propertyNamingStrategy4 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr = fieldArr3;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                            } else {
                                                fieldArr3 = fieldArr;
                                                if (zIsKotlin) {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                } else if (TypeUtils.compatibleWithJavaBean) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                }
                                                field3 = field;
                                                if (field3 == null) {
                                                    field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                }
                                                if (field3 == null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = true;
                                                }
                                                if (field3 != null) {
                                                    cls13 = cls31;
                                                    jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                    if (jSONField2 != null) {
                                                        cls7 = cls13;
                                                        i11 = i30;
                                                        r10 = jSONField2;
                                                    } else if (jSONField2.deserialize()) {
                                                        methodArr3 = methodArr3;
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        cls7 = cls13;
                                                    } else {
                                                        iOrdinal5 = jSONField2.ordinal();
                                                        iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                        iOf = Feature.of(jSONField2.parseFeatures());
                                                        if (jSONField2.name().length() != 0) {
                                                            fieldArr = fieldArr3;
                                                            str = str;
                                                            cls7 = cls13;
                                                            methodArr3 = methodArr3;
                                                            add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                            propertyNamingStrategy4 = propertyNamingStrategy4;
                                                        } else {
                                                            cls7 = cls13;
                                                            i11 = iOf;
                                                            r10 = jSONField2;
                                                        }
                                                    }
                                                } else {
                                                    cls7 = cls31;
                                                    i11 = i30;
                                                    r10 = field;
                                                }
                                                propertyNamingStrategy2 = propertyNamingStrategy4;
                                                if (propertyNamingStrategy4 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr = fieldArr3;
                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                            }
                                        }
                                    } else if (superMethodAnnotation2 != null) {
                                        if (superMethodAnnotation2.deserialize()) {
                                            iOrdinal5 = superMethodAnnotation2.ordinal();
                                            iOf11 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                                            iOf2 = Feature.of(superMethodAnnotation2.parseFeatures());
                                            if (superMethodAnnotation2.name().length() != 0) {
                                                add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method6, null, cls, type, iOrdinal5, iOf11, iOf2, superMethodAnnotation2, null, null, map2));
                                            } else {
                                                i30 = iOf2;
                                                if (superMethodAnnotation2 == null) {
                                                    cCharAt = name3.charAt(3);
                                                    if (zIsKotlin) {
                                                        arrayList2 = new ArrayList();
                                                        methodArr3 = methodArr3;
                                                        while (i12 < methodArr3.length) {
                                                            if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                arrayList2.add(methodArr3[i12].getName());
                                                            }
                                                        }
                                                    } else {
                                                        methodArr3 = methodArr3;
                                                        arrayList2 = field;
                                                    }
                                                    if (Character.isUpperCase(cCharAt)) {
                                                        fieldArr3 = fieldArr;
                                                        if (zIsKotlin) {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                        }
                                                        field3 = field;
                                                        if (field3 == null) {
                                                            field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                        }
                                                        if (field3 == null) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        if (field3 != null) {
                                                            cls13 = cls31;
                                                            jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                            if (jSONField2 != null) {
                                                                cls7 = cls13;
                                                                i11 = i30;
                                                                r10 = jSONField2;
                                                            } else if (jSONField2.deserialize()) {
                                                                methodArr3 = methodArr3;
                                                                fieldArr = fieldArr3;
                                                                str = str;
                                                                propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                cls7 = cls13;
                                                            } else {
                                                                iOrdinal5 = jSONField2.ordinal();
                                                                iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                iOf = Feature.of(jSONField2.parseFeatures());
                                                                if (jSONField2.name().length() != 0) {
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    cls7 = cls13;
                                                                    methodArr3 = methodArr3;
                                                                    add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                } else {
                                                                    cls7 = cls13;
                                                                    i11 = iOf;
                                                                    r10 = jSONField2;
                                                                }
                                                            }
                                                        } else {
                                                            cls7 = cls31;
                                                            i11 = i30;
                                                            r10 = field;
                                                        }
                                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                                        if (propertyNamingStrategy4 != null) {
                                                            propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                        }
                                                        fieldArr = fieldArr3;
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                    } else {
                                                        fieldArr3 = fieldArr;
                                                        if (zIsKotlin) {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                        }
                                                        field3 = field;
                                                        if (field3 == null) {
                                                            field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                        }
                                                        if (field3 == null) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        if (field3 != null) {
                                                            cls13 = cls31;
                                                            jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                            if (jSONField2 != null) {
                                                                cls7 = cls13;
                                                                i11 = i30;
                                                                r10 = jSONField2;
                                                            } else if (jSONField2.deserialize()) {
                                                                methodArr3 = methodArr3;
                                                                fieldArr = fieldArr3;
                                                                str = str;
                                                                propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                cls7 = cls13;
                                                            } else {
                                                                iOrdinal5 = jSONField2.ordinal();
                                                                iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                iOf = Feature.of(jSONField2.parseFeatures());
                                                                if (jSONField2.name().length() != 0) {
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    cls7 = cls13;
                                                                    methodArr3 = methodArr3;
                                                                    add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                } else {
                                                                    cls7 = cls13;
                                                                    i11 = iOf;
                                                                    r10 = jSONField2;
                                                                }
                                                            }
                                                        } else {
                                                            cls7 = cls31;
                                                            i11 = i30;
                                                            r10 = field;
                                                        }
                                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                                        if (propertyNamingStrategy4 != null) {
                                                            propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                        }
                                                        fieldArr = fieldArr3;
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                    }
                                                } else {
                                                    cCharAt = name3.charAt(3);
                                                    if (zIsKotlin) {
                                                        arrayList2 = new ArrayList();
                                                        methodArr3 = methodArr3;
                                                        while (i12 < methodArr3.length) {
                                                            if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                                arrayList2.add(methodArr3[i12].getName());
                                                            }
                                                        }
                                                    } else {
                                                        methodArr3 = methodArr3;
                                                        arrayList2 = field;
                                                    }
                                                    if (Character.isUpperCase(cCharAt)) {
                                                        fieldArr3 = fieldArr;
                                                        if (zIsKotlin) {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                        }
                                                        field3 = field;
                                                        if (field3 == null) {
                                                            field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                        }
                                                        if (field3 == null) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        if (field3 != null) {
                                                            cls13 = cls31;
                                                            jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                            if (jSONField2 != null) {
                                                                cls7 = cls13;
                                                                i11 = i30;
                                                                r10 = jSONField2;
                                                            } else if (jSONField2.deserialize()) {
                                                                methodArr3 = methodArr3;
                                                                fieldArr = fieldArr3;
                                                                str = str;
                                                                propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                cls7 = cls13;
                                                            } else {
                                                                iOrdinal5 = jSONField2.ordinal();
                                                                iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                iOf = Feature.of(jSONField2.parseFeatures());
                                                                if (jSONField2.name().length() != 0) {
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    cls7 = cls13;
                                                                    methodArr3 = methodArr3;
                                                                    add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                } else {
                                                                    cls7 = cls13;
                                                                    i11 = iOf;
                                                                    r10 = jSONField2;
                                                                }
                                                            }
                                                        } else {
                                                            cls7 = cls31;
                                                            i11 = i30;
                                                            r10 = field;
                                                        }
                                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                                        if (propertyNamingStrategy4 != null) {
                                                            propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                        }
                                                        fieldArr = fieldArr3;
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                    } else {
                                                        fieldArr3 = fieldArr;
                                                        if (zIsKotlin) {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                        }
                                                        field3 = field;
                                                        if (field3 == null) {
                                                            field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                                        }
                                                        if (field3 == null) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        if (field3 != null) {
                                                            cls13 = cls31;
                                                            jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                            if (jSONField2 != null) {
                                                                cls7 = cls13;
                                                                i11 = i30;
                                                                r10 = jSONField2;
                                                            } else if (jSONField2.deserialize()) {
                                                                methodArr3 = methodArr3;
                                                                fieldArr = fieldArr3;
                                                                str = str;
                                                                propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                cls7 = cls13;
                                                            } else {
                                                                iOrdinal5 = jSONField2.ordinal();
                                                                iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                                iOf = Feature.of(jSONField2.parseFeatures());
                                                                if (jSONField2.name().length() != 0) {
                                                                    fieldArr = fieldArr3;
                                                                    str = str;
                                                                    cls7 = cls13;
                                                                    methodArr3 = methodArr3;
                                                                    add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                                } else {
                                                                    cls7 = cls13;
                                                                    i11 = iOf;
                                                                    r10 = jSONField2;
                                                                }
                                                            }
                                                        } else {
                                                            cls7 = cls31;
                                                            i11 = i30;
                                                            r10 = field;
                                                        }
                                                        propertyNamingStrategy2 = propertyNamingStrategy4;
                                                        if (propertyNamingStrategy4 != null) {
                                                            propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                        }
                                                        fieldArr = fieldArr3;
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                                    }
                                                }
                                            }
                                        }
                                        str = str;
                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                        cls7 = cls31;
                                    } else if (superMethodAnnotation2 == null) {
                                        cCharAt = name3.charAt(3);
                                        if (zIsKotlin) {
                                            arrayList2 = new ArrayList();
                                            methodArr3 = methodArr3;
                                            while (i12 < methodArr3.length) {
                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                    arrayList2.add(methodArr3[i12].getName());
                                                }
                                            }
                                        } else {
                                            methodArr3 = methodArr3;
                                            arrayList2 = field;
                                        }
                                        if (Character.isUpperCase(cCharAt)) {
                                            fieldArr3 = fieldArr;
                                            if (zIsKotlin) {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                            } else {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                            }
                                            field3 = field;
                                            if (field3 == null) {
                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                            }
                                            if (field3 == null) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            if (field3 != null) {
                                                cls13 = cls31;
                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                if (jSONField2 != null) {
                                                    cls7 = cls13;
                                                    i11 = i30;
                                                    r10 = jSONField2;
                                                } else if (jSONField2.deserialize()) {
                                                    methodArr3 = methodArr3;
                                                    fieldArr = fieldArr3;
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    cls7 = cls13;
                                                } else {
                                                    iOrdinal5 = jSONField2.ordinal();
                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                    if (jSONField2.name().length() != 0) {
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        cls7 = cls13;
                                                        methodArr3 = methodArr3;
                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    } else {
                                                        cls7 = cls13;
                                                        i11 = iOf;
                                                        r10 = jSONField2;
                                                    }
                                                }
                                            } else {
                                                cls7 = cls31;
                                                i11 = i30;
                                                r10 = field;
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            if (propertyNamingStrategy4 != null) {
                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                            }
                                            fieldArr = fieldArr3;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                        } else {
                                            fieldArr3 = fieldArr;
                                            if (zIsKotlin) {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                            } else {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                            }
                                            field3 = field;
                                            if (field3 == null) {
                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                            }
                                            if (field3 == null) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            if (field3 != null) {
                                                cls13 = cls31;
                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                if (jSONField2 != null) {
                                                    cls7 = cls13;
                                                    i11 = i30;
                                                    r10 = jSONField2;
                                                } else if (jSONField2.deserialize()) {
                                                    methodArr3 = methodArr3;
                                                    fieldArr = fieldArr3;
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    cls7 = cls13;
                                                } else {
                                                    iOrdinal5 = jSONField2.ordinal();
                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                    if (jSONField2.name().length() != 0) {
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        cls7 = cls13;
                                                        methodArr3 = methodArr3;
                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    } else {
                                                        cls7 = cls13;
                                                        i11 = iOf;
                                                        r10 = jSONField2;
                                                    }
                                                }
                                            } else {
                                                cls7 = cls31;
                                                i11 = i30;
                                                r10 = field;
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            if (propertyNamingStrategy4 != null) {
                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                            }
                                            fieldArr = fieldArr3;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                        }
                                    } else {
                                        cCharAt = name3.charAt(3);
                                        if (zIsKotlin) {
                                            arrayList2 = new ArrayList();
                                            methodArr3 = methodArr3;
                                            while (i12 < methodArr3.length) {
                                                if (methodArr3[i12].getName().startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                                    arrayList2.add(methodArr3[i12].getName());
                                                }
                                            }
                                        } else {
                                            methodArr3 = methodArr3;
                                            arrayList2 = field;
                                        }
                                        if (Character.isUpperCase(cCharAt)) {
                                            fieldArr3 = fieldArr;
                                            if (zIsKotlin) {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                            } else {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                            }
                                            field3 = field;
                                            if (field3 == null) {
                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                            }
                                            if (field3 == null) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            if (field3 != null) {
                                                cls13 = cls31;
                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                if (jSONField2 != null) {
                                                    cls7 = cls13;
                                                    i11 = i30;
                                                    r10 = jSONField2;
                                                } else if (jSONField2.deserialize()) {
                                                    methodArr3 = methodArr3;
                                                    fieldArr = fieldArr3;
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    cls7 = cls13;
                                                } else {
                                                    iOrdinal5 = jSONField2.ordinal();
                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                    if (jSONField2.name().length() != 0) {
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        cls7 = cls13;
                                                        methodArr3 = methodArr3;
                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    } else {
                                                        cls7 = cls13;
                                                        i11 = iOf;
                                                        r10 = jSONField2;
                                                    }
                                                }
                                            } else {
                                                cls7 = cls31;
                                                i11 = i30;
                                                r10 = field;
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            if (propertyNamingStrategy4 != null) {
                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                            }
                                            fieldArr = fieldArr3;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                        } else {
                                            fieldArr3 = fieldArr;
                                            if (zIsKotlin) {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                            } else {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                            }
                                            field3 = field;
                                            if (field3 == null) {
                                                field3 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr3);
                                            }
                                            if (field3 == null) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                            if (field3 != null) {
                                                cls13 = cls31;
                                                jSONField2 = (JSONField) TypeUtils.getAnnotation(field3, cls13);
                                                if (jSONField2 != null) {
                                                    cls7 = cls13;
                                                    i11 = i30;
                                                    r10 = jSONField2;
                                                } else if (jSONField2.deserialize()) {
                                                    methodArr3 = methodArr3;
                                                    fieldArr = fieldArr3;
                                                    str = str;
                                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    cls7 = cls13;
                                                } else {
                                                    iOrdinal5 = jSONField2.ordinal();
                                                    iOf11 = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                    iOf = Feature.of(jSONField2.parseFeatures());
                                                    if (jSONField2.name().length() != 0) {
                                                        fieldArr = fieldArr3;
                                                        str = str;
                                                        cls7 = cls13;
                                                        methodArr3 = methodArr3;
                                                        add(arrayList, new FieldInfo(jSONField2.name(), method6, field3, cls, type, iOrdinal5, iOf11, iOf, superMethodAnnotation2, jSONField2, null, map2));
                                                        propertyNamingStrategy4 = propertyNamingStrategy4;
                                                    } else {
                                                        cls7 = cls13;
                                                        i11 = iOf;
                                                        r10 = jSONField2;
                                                    }
                                                }
                                            } else {
                                                cls7 = cls31;
                                                i11 = i30;
                                                r10 = field;
                                            }
                                            propertyNamingStrategy2 = propertyNamingStrategy4;
                                            if (propertyNamingStrategy4 != null) {
                                                propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                            }
                                            fieldArr = fieldArr3;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field3, cls, type, iOrdinal5, iOf11, i11, superMethodAnnotation2, r10, null, map2));
                                        }
                                    }
                                } else {
                                    str = str;
                                    propertyNamingStrategy4 = propertyNamingStrategy4;
                                    cls7 = cls31;
                                }
                            }
                        }
                    }
                    cls9 = cls9;
                }
            }
            i28++;
            propertyNamingStrategy4 = propertyNamingStrategy4;
            cls7 = cls7;
            methodArr3 = methodArr3;
            length6 = i29;
            field = field;
            str = str;
            cls8 = cls8;
            cls16 = cls16;
        }
        Class<?> cls33 = cls;
        Field field8 = field;
        Class<?> cls34 = cls16;
        PropertyNamingStrategy propertyNamingStrategy5 = propertyNamingStrategy4;
        Class<JSONField> cls35 = cls7;
        computeFields(cls33, type, propertyNamingStrategy5, arrayList, cls33.getFields());
        Method[] methods3 = cls33.getMethods();
        int length7 = methods3.length;
        int i31 = 0;
        while (i31 < length7) {
            int i32 = length7;
            Method method7 = methods3[i31];
            String name4 = method7.getName();
            if (name4.length() >= 4 && !Modifier.isStatic(method7.getModifiers()) && cls34 == null && name4.startsWith(str2)) {
                if (Character.isUpperCase(name4.charAt(3)) && method7.getParameterTypes().length == 0) {
                    Class<Collection> cls36 = cls10;
                    if ((cls36.isAssignableFrom(method7.getReturnType()) || Map.class.isAssignableFrom(method7.getReturnType()) || AtomicBoolean.class == method7.getReturnType() || AtomicInteger.class == method7.getReturnType() || AtomicLong.class == method7.getReturnType()) && ((jSONField = (JSONField) TypeUtils.getAnnotation(method7, cls35)) == null || !jSONField.deserialize())) {
                        if (jSONField != null && jSONField.name().length() > 0) {
                            propertyNameByMethodName = jSONField.name();
                            methodArr2 = methods3;
                            field2 = field8;
                            fieldArr2 = fieldArr;
                        } else {
                            propertyNameByMethodName = TypeUtils.getPropertyNameByMethodName(name4);
                            methodArr2 = methods3;
                            fieldArr2 = fieldArr;
                            Field field9 = TypeUtils.getField(cls33, propertyNameByMethodName, fieldArr2);
                            if (field9 == null) {
                                field2 = field8;
                            } else {
                                JSONField jSONField6 = (JSONField) TypeUtils.getAnnotation(field9, cls35);
                                if (jSONField6 != null && !jSONField6.deserialize()) {
                                    methods3 = methodArr2;
                                    i31 = i31;
                                } else if (cls36.isAssignableFrom(method7.getReturnType()) || Map.class.isAssignableFrom(method7.getReturnType())) {
                                    field2 = field9;
                                } else {
                                    field2 = field8;
                                }
                            }
                            str2 = str2;
                            i32 = i32;
                            cls11 = cls36;
                            cls35 = cls35;
                            cls12 = cls33;
                            fieldArr = fieldArr2;
                        }
                        if (propertyNamingStrategy5 != null) {
                            propertyNameByMethodName = propertyNamingStrategy5.translate(propertyNameByMethodName);
                        }
                        if (getField(arrayList, propertyNameByMethodName) != null) {
                            methods3 = methodArr2;
                            str2 = str2;
                            i32 = i32;
                            cls11 = cls36;
                            cls35 = cls35;
                            cls12 = cls33;
                            fieldArr = fieldArr2;
                        } else {
                            cls11 = cls36;
                            str2 = str2;
                            cls35 = cls35;
                            i32 = i32;
                            fieldArr = fieldArr2;
                            cls12 = cls;
                            methods3 = methodArr2;
                            add(arrayList, new FieldInfo(propertyNameByMethodName, method7, field2, cls12, type, 0, 0, 0, jSONField, null, null, map2));
                        }
                    } else {
                        cls11 = cls36;
                    }
                } else {
                    methods3 = methods3;
                    i31 = i31;
                    str2 = str2;
                    i32 = i32;
                    cls35 = cls35;
                    fieldArr = fieldArr;
                    cls11 = cls10;
                    cls12 = cls33;
                }
                i31++;
                cls33 = cls12;
                fieldArr = fieldArr;
                methods3 = methods3;
                length7 = i32;
                str2 = str2;
                cls35 = cls35;
                cls10 = cls11;
            } else {
                cls11 = cls10;
            }
            cls12 = cls33;
            i31++;
            cls33 = cls12;
            fieldArr = fieldArr;
            methods3 = methods3;
            length7 = i32;
            str2 = str2;
            cls35 = cls35;
            cls10 = cls11;
        }
        Class<?> cls37 = cls33;
        Field[] fieldArr4 = fieldArr;
        if (arrayList.size() == 0) {
            if (TypeUtils.isXmlField(cls37) ? true : z10) {
                for (Class<?> superclass2 = cls37; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    computeFields(cls37, type, propertyNamingStrategy5, arrayList, fieldArr4);
                }
            }
        }
        return new JavaBeanInfo(cls37, cls34, constructor2, constructor, method3, method4, jSONType, arrayList);
    }
}
