package com.alibaba.fastjson.util;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.EnumDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.CalendarCodec;
import com.alibaba.fastjson.serializer.SerializeBeanInfo;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.LocationClientOption;
import com.facebook.hermes.intl.Constants;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.autotrack.r;
import com.quick.qt.analytics.pro.az;
import com.tencent.bugly.BuglyStrategy;
import com.yalantis.ucrop.view.CropImageView;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Clob;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Currency;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.jvm.internal.A;
import kotlin.reflect.p;
import p119ic.c;
import p119ic.e;
import p119ic.i;
import p119ic.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TypeUtils {
    private static Object OPTIONAL_EMPTY = null;
    private static boolean OPTIONAL_ERROR = false;
    private static Function<Map<String, Class<?>>, Void> addBaseClassMappingsFunction = null;
    private static BiFunction<Object, Class, Object> castFunction = null;
    private static Function<Object, Object> castToSqlDateFunction = null;
    private static Function<Object, Object> castToSqlTimeFunction = null;
    public static Function<Object, Object> castToTimestampFunction = null;
    private static Class class_deque = null;
    public static boolean compatibleWithFieldName = false;
    public static boolean compatibleWithJavaBean = false;
    public static final long fnv1a_64_magic_hashcode = -3750763034362895579L;
    public static final long fnv1a_64_magic_prime = 1099511628211L;
    private static Function<Class, Boolean> isClobFunction;
    private static final Set<String> isProxyClassNames;
    private static volatile Map<Class, String[]> kotlinIgnores;
    private static volatile boolean kotlinIgnores_error;
    private static volatile boolean kotlin_class_klass_error;
    private static volatile boolean kotlin_error;
    private static volatile Constructor kotlin_kclass_constructor;
    private static volatile Method kotlin_kclass_getConstructors;
    private static volatile Method kotlin_kfunction_getParameters;
    private static volatile Method kotlin_kparameter_getName;
    private static volatile Class kotlin_metadata;
    private static volatile boolean kotlin_metadata_error;
    private static Class<?> optionalClass;
    private static Method oracleDateMethod;
    private static Method oracleTimestampMethod;
    private static Class<?> pathClass;
    private static final Map primitiveTypeMap;
    private static Class<? extends Annotation> transientClass;
    private static final Pattern NUMBER_WITH_TRAILING_ZEROS_PATTERN = Pattern.compile("\\.0*$");
    private static boolean setAccessibleEnable = true;
    private static boolean oracleTimestampMethodInited = false;
    private static boolean oracleDateMethodInited = false;
    private static boolean optionalClassInited = false;
    private static boolean transientClassInited = false;
    private static Class<? extends Annotation> class_OneToMany = null;
    private static boolean class_OneToMany_error = false;
    private static Class<? extends Annotation> class_ManyToMany = null;
    private static boolean class_ManyToMany_error = false;
    private static Method method_HibernateIsInitialized = null;
    private static boolean method_HibernateIsInitialized_error = false;
    private static ConcurrentMap<String, Class<?>> mappings = new ConcurrentHashMap(256, 0.75f, 1);
    private static boolean pathClass_error = false;
    private static Class<? extends Annotation> class_JacksonCreator = null;
    private static boolean class_JacksonCreator_error = false;
    private static volatile Class class_XmlAccessType = null;
    private static volatile Class class_XmlAccessorType = null;
    private static volatile boolean classXmlAccessorType_error = false;
    private static volatile Method method_XmlAccessorType_value = null;
    private static volatile Field field_XmlAccessType_FIELD = null;
    private static volatile Object field_XmlAccessType_FIELD_VALUE = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class MethodInheritanceComparator implements Comparator<Method> {
        @Override // java.util.Comparator
        public int compare(Method method, Method method2) {
            int iCompareTo = method.getName().compareTo(method2.getName());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            Class<?> returnType = method.getReturnType();
            Class<?> returnType2 = method2.getReturnType();
            if (returnType.equals(returnType2)) {
                return 0;
            }
            if (returnType.isAssignableFrom(returnType2)) {
                return -1;
            }
            return returnType2.isAssignableFrom(returnType) ? 1 : 0;
        }
    }

    static {
        compatibleWithJavaBean = false;
        compatibleWithFieldName = false;
        class_deque = null;
        try {
            compatibleWithJavaBean = "true".equals(IOUtils.getStringProperty(IOUtils.FASTJSON_COMPATIBLEWITHJAVABEAN));
            compatibleWithFieldName = "true".equals(IOUtils.getStringProperty(IOUtils.FASTJSON_COMPATIBLEWITHFIELDNAME));
        } catch (Throwable unused) {
        }
        try {
            class_deque = Deque.class;
        } catch (Throwable unused2) {
        }
        isClobFunction = new Function<Class, Boolean>() { // from class: com.alibaba.fastjson.util.TypeUtils.1
            @Override // com.alibaba.fastjson.util.Function
            public Boolean apply(Class cls) {
                return Boolean.valueOf(Clob.class.isAssignableFrom(cls));
            }
        };
        castToSqlDateFunction = new Function<Object, Object>() { // from class: com.alibaba.fastjson.util.TypeUtils.2
            @Override // com.alibaba.fastjson.util.Function
            public Object apply(Object obj) {
                long jLongValue;
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Date) {
                    return (Date) obj;
                }
                if (obj instanceof java.util.Date) {
                    return new Date(((java.util.Date) obj).getTime());
                }
                if (obj instanceof Calendar) {
                    return new Date(((Calendar) obj).getTimeInMillis());
                }
                if (obj instanceof BigDecimal) {
                    jLongValue = TypeUtils.longValue((BigDecimal) obj);
                } else {
                    jLongValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
                }
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
                        return null;
                    }
                    if (TypeUtils.isNumber(str)) {
                        jLongValue = Long.parseLong(str);
                    } else {
                        JSONScanner jSONScanner = new JSONScanner(str);
                        if (!jSONScanner.scanISO8601DateIfMatch(false)) {
                            throw new JSONException("can not cast to Timestamp, value : ".concat(str));
                        }
                        jLongValue = jSONScanner.getCalendar().getTime().getTime();
                    }
                }
                if (jLongValue > 0) {
                    return new Date(jLongValue);
                }
                throw new JSONException(d.f(obj, "can not cast to Date, value : "));
            }
        };
        castToSqlTimeFunction = new Function<Object, Object>() { // from class: com.alibaba.fastjson.util.TypeUtils.3
            @Override // com.alibaba.fastjson.util.Function
            public Object apply(Object obj) {
                long jLongValue;
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Time) {
                    return (Time) obj;
                }
                if (obj instanceof java.util.Date) {
                    return new Time(((java.util.Date) obj).getTime());
                }
                if (obj instanceof Calendar) {
                    return new Time(((Calendar) obj).getTimeInMillis());
                }
                if (obj instanceof BigDecimal) {
                    jLongValue = TypeUtils.longValue((BigDecimal) obj);
                } else {
                    jLongValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
                }
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equalsIgnoreCase(str)) {
                        return null;
                    }
                    if (TypeUtils.isNumber(str)) {
                        jLongValue = Long.parseLong(str);
                    } else {
                        if (str.length() == 8 && str.charAt(2) == ':' && str.charAt(5) == ':') {
                            return Time.valueOf(str);
                        }
                        JSONScanner jSONScanner = new JSONScanner(str);
                        if (!jSONScanner.scanISO8601DateIfMatch(false)) {
                            throw new JSONException("can not cast to Timestamp, value : ".concat(str));
                        }
                        jLongValue = jSONScanner.getCalendar().getTime().getTime();
                    }
                }
                if (jLongValue > 0) {
                    return new Time(jLongValue);
                }
                throw new JSONException(d.f(obj, "can not cast to Date, value : "));
            }
        };
        castToTimestampFunction = new Function<Object, Object>() { // from class: com.alibaba.fastjson.util.TypeUtils.4
            @Override // com.alibaba.fastjson.util.Function
            public Object apply(Object obj) {
                long jLongValue;
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Calendar) {
                    return new Timestamp(((Calendar) obj).getTimeInMillis());
                }
                if (obj instanceof Timestamp) {
                    return (Timestamp) obj;
                }
                if (obj instanceof java.util.Date) {
                    return new Timestamp(((java.util.Date) obj).getTime());
                }
                if (obj instanceof BigDecimal) {
                    jLongValue = TypeUtils.longValue((BigDecimal) obj);
                } else {
                    jLongValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
                }
                if (obj instanceof String) {
                    String strL = (String) obj;
                    if (strL.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(strL) || "NULL".equals(strL)) {
                        return null;
                    }
                    if (strL.endsWith(".000000000")) {
                        strL = AbstractC1141j.l(10, 0, strL);
                    } else if (strL.endsWith(".000000")) {
                        strL = AbstractC1141j.l(7, 0, strL);
                    }
                    if (strL.length() == 29 && strL.charAt(4) == '-' && strL.charAt(7) == '-' && strL.charAt(10) == ' ' && strL.charAt(13) == ':' && strL.charAt(16) == ':' && strL.charAt(19) == '.') {
                        return new Timestamp(TypeUtils.num(strL.charAt(0), strL.charAt(1), strL.charAt(2), strL.charAt(3)) - 1900, TypeUtils.num(strL.charAt(5), strL.charAt(6)) - 1, TypeUtils.num(strL.charAt(8), strL.charAt(9)), TypeUtils.num(strL.charAt(11), strL.charAt(12)), TypeUtils.num(strL.charAt(14), strL.charAt(15)), TypeUtils.num(strL.charAt(17), strL.charAt(18)), TypeUtils.num(strL.charAt(20), strL.charAt(21), strL.charAt(22), strL.charAt(23), strL.charAt(24), strL.charAt(25), strL.charAt(26), strL.charAt(27), strL.charAt(28)));
                    }
                    if (TypeUtils.isNumber(strL)) {
                        jLongValue = Long.parseLong(strL);
                    } else {
                        JSONScanner jSONScanner = new JSONScanner(strL);
                        if (!jSONScanner.scanISO8601DateIfMatch(false)) {
                            throw new JSONException("can not cast to Timestamp, value : ".concat(strL));
                        }
                        jLongValue = jSONScanner.getCalendar().getTime().getTime();
                    }
                }
                return new Timestamp(jLongValue);
            }
        };
        castFunction = new BiFunction<Object, Class, Object>() { // from class: com.alibaba.fastjson.util.TypeUtils.5
            @Override // com.alibaba.fastjson.util.BiFunction
            public Object apply(Object obj, Class cls) {
                if (cls == Date.class) {
                    return TypeUtils.castToSqlDate(obj);
                }
                if (cls == Time.class) {
                    return TypeUtils.castToSqlTime(obj);
                }
                if (cls == Timestamp.class) {
                    return TypeUtils.castToTimestamp(obj);
                }
                return null;
            }
        };
        addBaseClassMappingsFunction = new Function<Map<String, Class<?>>, Void>() { // from class: com.alibaba.fastjson.util.TypeUtils.6
            @Override // com.alibaba.fastjson.util.Function
            public Void apply(Map<String, Class<?>> map) {
                Class<?>[] clsArr = {Time.class, Date.class, Timestamp.class};
                for (int i3 = 0; i3 < 3; i3++) {
                    Class<?> cls = clsArr[i3];
                    if (cls != null) {
                        map.put(cls.getName(), cls);
                    }
                }
                return null;
            }
        };
        addBaseClassMappings();
        primitiveTypeMap = new HashMap<Class, String>(8) { // from class: com.alibaba.fastjson.util.TypeUtils.7
            {
                put(Boolean.TYPE, "Z");
                put(Character.TYPE, "C");
                put(Byte.TYPE, "B");
                put(Short.TYPE, "S");
                put(Integer.TYPE, "I");
                put(Long.TYPE, "J");
                put(Float.TYPE, "F");
                put(Double.TYPE, "D");
            }
        };
        isProxyClassNames = new HashSet<String>(6) { // from class: com.alibaba.fastjson.util.TypeUtils.8
            {
                add("net.sf.cglib.proxy.Factory");
                add("org.springframework.cglib.proxy.Factory");
                add("javassist.util.proxy.ProxyObject");
                add("org.apache.ibatis.javassist.util.proxy.ProxyObject");
                add("org.hibernate.proxy.HibernateProxy");
                add("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration");
            }
        };
        OPTIONAL_ERROR = false;
    }

    private static void addBaseClassMappings() {
        mappings.put("byte", Byte.TYPE);
        mappings.put("short", Short.TYPE);
        mappings.put("int", Integer.TYPE);
        mappings.put("long", Long.TYPE);
        mappings.put("float", Float.TYPE);
        mappings.put(TmpConstant.TYPE_VALUE_DOUBLE, Double.TYPE);
        mappings.put("boolean", Boolean.TYPE);
        mappings.put("char", Character.TYPE);
        mappings.put("[byte", byte[].class);
        mappings.put("[short", short[].class);
        mappings.put("[int", int[].class);
        mappings.put("[long", long[].class);
        mappings.put("[float", float[].class);
        mappings.put("[double", double[].class);
        mappings.put("[boolean", boolean[].class);
        mappings.put("[char", char[].class);
        mappings.put("[B", byte[].class);
        mappings.put("[S", short[].class);
        mappings.put("[I", int[].class);
        mappings.put("[J", long[].class);
        mappings.put("[F", float[].class);
        mappings.put("[D", double[].class);
        mappings.put("[C", char[].class);
        mappings.put("[Z", boolean[].class);
        Class<?>[] clsArr = {Object.class, Cloneable.class, loadClass("java.lang.AutoCloseable"), Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, HashMap.class, LinkedHashMap.class, Hashtable.class, TreeMap.class, java.util.IdentityHashMap.class, WeakHashMap.class, LinkedHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, ArrayList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, java.util.Date.class, Locale.class, UUID.class, SimpleDateFormat.class, JSONObject.class, JSONPObject.class, JSONArray.class};
        for (int i3 = 0; i3 < 69; i3++) {
            Class<?> cls = clsArr[i3];
            if (cls != null) {
                mappings.put(cls.getName(), cls);
            }
        }
        ModuleUtil.callWhenHasJavaSql(addBaseClassMappingsFunction, mappings);
    }

    public static void addMapping(String str, Class<?> cls) {
        mappings.put(str, cls);
    }

    public static SerializeBeanInfo buildBeanInfo(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy) {
        return buildBeanInfo(cls, map, propertyNamingStrategy, false);
    }

    public static byte byteValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (byte) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj, Class<T> cls, ParserConfig parserConfig) {
        Object obj2;
        Class<T> cls2 = Boolean.TYPE;
        Class<T> cls3 = Double.TYPE;
        Class<T> cls4 = Float.TYPE;
        Class<T> cls5 = Byte.TYPE;
        Class<T> cls6 = Short.TYPE;
        Class<T> cls7 = Long.TYPE;
        Class<T> cls8 = Integer.TYPE;
        int i3 = 0;
        if (obj == 0) {
            if (cls == cls8) {
                return (T) 0;
            }
            if (cls == cls7) {
                return (T) 0L;
            }
            if (cls == cls6) {
                return (T) (short) 0;
            }
            if (cls == cls5) {
                return (T) (byte) 0;
            }
            if (cls == cls4) {
                return (T) Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            if (cls == cls3) {
                return (T) Double.valueOf(0.0d);
            }
            if (cls == cls2) {
                return (T) Boolean.FALSE;
            }
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        }
        if (cls != obj.getClass()) {
            if (!(obj instanceof Map)) {
                if (cls.isArray()) {
                    if (obj instanceof Collection) {
                        Collection collection = (Collection) obj;
                        T t3 = (T) Array.newInstance(cls.getComponentType(), collection.size());
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            Array.set(t3, i3, cast(it.next(), (Class) cls.getComponentType(), parserConfig));
                            i3++;
                        }
                        return t3;
                    }
                    if (cls == byte[].class) {
                        return (T) castToBytes(obj);
                    }
                }
                if (!cls.isAssignableFrom(obj.getClass())) {
                    if (cls == cls2 || cls == Boolean.class) {
                        return (T) castToBoolean(obj);
                    }
                    if (cls == cls5 || cls == Byte.class) {
                        return (T) castToByte(obj);
                    }
                    if (cls == Character.TYPE || cls == Character.class) {
                        return (T) castToChar(obj);
                    }
                    if (cls == cls6 || cls == Short.class) {
                        return (T) castToShort(obj);
                    }
                    if (cls == cls8 || cls == Integer.class) {
                        return (T) castToInt(obj);
                    }
                    if (cls == cls7 || cls == Long.class) {
                        return (T) castToLong(obj);
                    }
                    if (cls == cls4 || cls == Float.class) {
                        return (T) castToFloat(obj);
                    }
                    if (cls == cls3 || cls == Double.class) {
                        return (T) castToDouble(obj);
                    }
                    if (cls == String.class) {
                        return (T) castToString(obj);
                    }
                    if (cls == BigDecimal.class) {
                        return (T) castToBigDecimal(obj);
                    }
                    if (cls == BigInteger.class) {
                        return (T) castToBigInteger(obj);
                    }
                    if (cls == java.util.Date.class) {
                        return (T) castToDate(obj);
                    }
                    T t8 = (T) ModuleUtil.callWhenHasJavaSql(castFunction, obj, cls);
                    if (t8 != null) {
                        return t8;
                    }
                    if (cls.isEnum()) {
                        return (T) castToEnum(obj, cls, parserConfig);
                    }
                    if (Calendar.class.isAssignableFrom(cls)) {
                        java.util.Date dateCastToDate = castToDate(obj);
                        if (cls == Calendar.class) {
                            obj2 = (T) Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                        } else {
                            try {
                                obj2 = (T) ((Calendar) cls.newInstance());
                            } catch (Exception e10) {
                                throw new JSONException("can not cast to : ".concat(cls.getName()), e10);
                            }
                        }
                        ((Calendar) obj2).setTime(dateCastToDate);
                        return (T) obj2;
                    }
                    String name = cls.getName();
                    if (name.equals("javax.xml.datatype.XMLGregorianCalendar")) {
                        java.util.Date dateCastToDate2 = castToDate(obj);
                        Calendar calendar = Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                        calendar.setTime(dateCastToDate2);
                        return (T) CalendarCodec.instance.createXMLGregorianCalendar(calendar);
                    }
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
                            return null;
                        }
                        if (cls == Currency.class) {
                            return (T) Currency.getInstance(str);
                        }
                        if (cls == Locale.class) {
                            return (T) toLocale(str);
                        }
                        if (name.startsWith("java.time.")) {
                            return (T) JSON.parseObject(JSON.toJSONString(str), cls);
                        }
                    }
                    if (parserConfig.get(cls) != null) {
                        return (T) JSON.parseObject(JSON.toJSONString(obj), cls);
                    }
                    throw new JSONException("can not cast to : ".concat(cls.getName()));
                }
            } else if (cls != Map.class) {
                Map map = (Map) obj;
                if (cls != Object.class || map.containsKey(JSON.DEFAULT_TYPE_KEY)) {
                    return (T) castToJavaBean(map, cls, parserConfig);
                }
            }
        }
        return obj;
    }

    public static BigDecimal castToBigDecimal(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            Float f10 = (Float) obj;
            if (Float.isNaN(f10.floatValue()) || Float.isInfinite(f10.floatValue())) {
                return null;
            }
        } else if (obj instanceof Double) {
            Double d10 = (Double) obj;
            if (Double.isNaN(d10.doubleValue()) || Double.isInfinite(d10.doubleValue())) {
                return null;
            }
        } else {
            if (obj instanceof BigDecimal) {
                return (BigDecimal) obj;
            }
            if (obj instanceof BigInteger) {
                return new BigDecimal((BigInteger) obj);
            }
            if ((obj instanceof Map) && ((Map) obj).size() == 0) {
                return null;
            }
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase(TmpConstant.GROUP_ROLE_UNKNOWN)) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigDecimal(string);
        }
        throw new JSONException("decimal overflow");
    }

    public static BigInteger castToBigInteger(Object obj) {
        BigDecimal bigDecimal;
        int iScale;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            Float f10 = (Float) obj;
            if (Float.isNaN(f10.floatValue()) || Float.isInfinite(f10.floatValue())) {
                return null;
            }
            return BigInteger.valueOf(f10.longValue());
        }
        if (obj instanceof Double) {
            Double d10 = (Double) obj;
            if (Double.isNaN(d10.doubleValue()) || Double.isInfinite(d10.doubleValue())) {
                return null;
            }
            return BigInteger.valueOf(d10.longValue());
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof BigDecimal) && (iScale = (bigDecimal = (BigDecimal) obj).scale()) > -1000 && iScale < 1000) {
            return bigDecimal.toBigInteger();
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase(TmpConstant.GROUP_ROLE_UNKNOWN)) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigInteger(string);
        }
        throw new JSONException("decimal overflow");
    }

    public static Boolean castToBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof BigDecimal) {
            return Boolean.valueOf(intValue((BigDecimal) obj) == 1);
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if (Constants.CASEFIRST_FALSE.equalsIgnoreCase(str) || "0".equals(str)) {
                return Boolean.FALSE;
            }
            if ("Y".equalsIgnoreCase(str) || "T".equals(str)) {
                return Boolean.TRUE;
            }
            if ("F".equalsIgnoreCase(str) || "N".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException(d.f(obj, "can not cast to boolean, value : "));
    }

    public static Byte castToByte(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Byte.valueOf(byteValue((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
            }
            throw new JSONException(d.f(obj, "can not cast to byte, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    public static byte[] castToBytes(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return IOUtils.decodeBase64((String) obj);
        }
        throw new JSONException(d.f(obj, "can not cast to byte[], value : "));
    }

    public static Character castToChar(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new JSONException(d.f(obj, "can not cast to char, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new JSONException(d.f(obj, "can not cast to char, value : "));
    }

    public static java.util.Date castToDate(Object obj) {
        return castToDate(obj, null);
    }

    public static Double castToDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
            }
            throw new JSONException(d.f(obj, "can not cast to double, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Double.valueOf(Double.parseDouble(string));
    }

    public static <T> T castToEnum(Object obj, Class<T> cls, ParserConfig parserConfig) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                if (parserConfig == null) {
                    parserConfig = ParserConfig.getGlobalInstance();
                }
                ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
                return deserializer instanceof EnumDeserializer ? (T) ((EnumDeserializer) deserializer).getEnumByHashCode(fnv1a_64(str)) : (T) Enum.valueOf(cls, str);
            }
            if (obj instanceof BigDecimal) {
                int iIntValue = intValue((BigDecimal) obj);
                T[] enumConstants = cls.getEnumConstants();
                if (iIntValue < enumConstants.length) {
                    return enumConstants[iIntValue];
                }
            }
            if (obj instanceof Number) {
                int iIntValue2 = ((Number) obj).intValue();
                T[] enumConstants2 = cls.getEnumConstants();
                if (iIntValue2 < enumConstants2.length) {
                    return enumConstants2[iIntValue2];
                }
            }
            throw new JSONException("can not cast to : ".concat(cls.getName()));
        } catch (Exception e10) {
            throw new JSONException("can not cast to : ".concat(cls.getName()), e10);
        }
    }

    public static Float castToFloat(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
            }
            throw new JSONException(d.f(obj, "can not cast to float, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Float.valueOf(Float.parseFloat(string));
    }

    public static Integer castToInt(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof BigDecimal) {
            return Integer.valueOf(intValue((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            Matcher matcher = NUMBER_WITH_TRAILING_ZEROS_PATTERN.matcher(strReplaceAll);
            if (matcher.find()) {
                strReplaceAll = matcher.replaceAll("");
            }
            return Integer.valueOf(Integer.parseInt(strReplaceAll));
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return castToInt(it.next());
            }
        }
        throw new JSONException(d.f(obj, "can not cast to int, value : "));
    }

    public static <T> T castToJavaBean(Object obj, Class<T> cls) {
        return (T) cast(obj, (Class) cls, ParserConfig.getGlobalInstance());
    }

    public static Long castToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Long.valueOf(longValue((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            try {
                return Long.valueOf(Long.parseLong(strReplaceAll));
            } catch (NumberFormatException unused) {
                JSONScanner jSONScanner = new JSONScanner(strReplaceAll);
                Calendar calendar = jSONScanner.scanISO8601DateIfMatch(false) ? jSONScanner.getCalendar() : null;
                jSONScanner.close();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return castToLong(it.next());
            }
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        throw new JSONException(d.f(obj, "can not cast to long, value : "));
    }

    public static Short castToShort(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Short.valueOf(shortValue((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Short.valueOf(((Boolean) obj).booleanValue() ? (short) 1 : (short) 0);
            }
            throw new JSONException(d.f(obj, "can not cast to short, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    public static Object castToSqlDate(Object obj) {
        return ModuleUtil.callWhenHasJavaSql(castToSqlDateFunction, obj);
    }

    public static Object castToSqlTime(Object obj) {
        return ModuleUtil.callWhenHasJavaSql(castToSqlTimeFunction, obj);
    }

    public static String castToString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static Object castToTimestamp(Object obj) {
        return ModuleUtil.callWhenHasJavaSql(castToTimestampFunction, obj);
    }

    public static Type checkPrimitiveArray(GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        String strM = "[";
        while (genericComponentType instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            strM = o.m(strM, strM);
        }
        if (!(genericComponentType instanceof Class)) {
            return genericArrayType;
        }
        Class cls = (Class) genericComponentType;
        if (!cls.isPrimitive()) {
            return genericArrayType;
        }
        try {
            String str = (String) primitiveTypeMap.get(cls);
            if (str == null) {
                return genericArrayType;
            }
            return Class.forName(strM + str);
        } catch (ClassNotFoundException unused) {
            return genericArrayType;
        }
    }

    public static void clearClassMapping() {
        mappings.clear();
        addBaseClassMappings();
    }

    private static void computeFields(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy, Map<String, FieldInfo> map2, Field[] fieldArr) {
        int i3;
        int i10;
        int i11;
        String strLabel;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                JSONField jSONField = (JSONField) getAnnotation(field, JSONField.class);
                String name = field.getName();
                if (jSONField == null) {
                    i3 = 0;
                    i10 = 0;
                    i11 = 0;
                    strLabel = null;
                } else if (jSONField.serialize()) {
                    int iOrdinal = jSONField.ordinal();
                    int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                    int iOf2 = Feature.of(jSONField.parseFeatures());
                    if (jSONField.name().length() != 0) {
                        name = jSONField.name();
                    }
                    strLabel = jSONField.label().length() != 0 ? jSONField.label() : null;
                    i3 = iOrdinal;
                    i10 = iOf;
                    i11 = iOf2;
                }
                if (map == null || (name = map.get(name)) != null) {
                    if (propertyNamingStrategy != null) {
                        name = propertyNamingStrategy.translate(name);
                    }
                    String str = name;
                    if (!map2.containsKey(str)) {
                        map2.put(str, new FieldInfo(str, null, field, cls, null, i3, i10, i11, null, jSONField, strLabel));
                    }
                }
            }
        }
    }

    public static List<FieldInfo> computeGetters(Class<?> cls, Map<String, String> map) {
        return computeGetters(cls, map, true);
    }

    public static List<FieldInfo> computeGettersWithFieldBase(Class<?> cls, Map<String, String> map, boolean z10, PropertyNamingStrategy propertyNamingStrategy) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            computeFields(superclass, map, propertyNamingStrategy, linkedHashMap, superclass.getDeclaredFields());
        }
        return getFieldInfos(cls, z10, linkedHashMap);
    }

    private static Map<TypeVariable, Type> createActualTypeMap(TypeVariable[] typeVariableArr, Type[] typeArr) {
        int length = typeVariableArr.length;
        HashMap map = new HashMap(length);
        for (int i3 = 0; i3 < length; i3++) {
            map.put(typeVariableArr[i3], typeArr[i3]);
        }
        return map;
    }

    public static Collection createCollection(Type type) {
        Class<?> cls;
        Class<?> rawClass = getRawClass(type);
        if (rawClass == AbstractCollection.class || rawClass == Collection.class) {
            return new ArrayList();
        }
        if (rawClass.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (rawClass.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (rawClass.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (rawClass.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (rawClass.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        }
        if (rawClass.isAssignableFrom(Queue.class) || ((cls = class_deque) != null && rawClass.isAssignableFrom(cls))) {
            return new LinkedList();
        }
        try {
            return (Collection) rawClass.newInstance();
        } catch (Exception unused) {
            throw new JSONException("create instance error, class ".concat(rawClass.getName()));
        }
    }

    public static Set createSet(Type type) {
        Class<?> rawClass = getRawClass(type);
        if (rawClass == AbstractCollection.class || rawClass == Collection.class) {
            return new HashSet();
        }
        if (rawClass.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (rawClass.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (rawClass.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (rawClass.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        }
        try {
            return (Set) rawClass.newInstance();
        } catch (Exception unused) {
            throw new JSONException("create instance error, class ".concat(rawClass.getName()));
        }
    }

    public static String decapitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static long fnv1a_64(String str) {
        long jCharAt = fnv1a_64_magic_hashcode;
        for (int i3 = 0; i3 < str.length(); i3++) {
            jCharAt = (jCharAt ^ ((long) str.charAt(i3))) * fnv1a_64_magic_prime;
        }
        return jCharAt;
    }

    public static long fnv1a_64_extract(String str) {
        long j = fnv1a_64_magic_hashcode;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j = (j ^ ((long) cCharAt)) * fnv1a_64_magic_prime;
            }
        }
        return j;
    }

    public static long fnv1a_64_lower(String str) {
        long j = fnv1a_64_magic_hashcode;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + ' ');
            }
            j = (j ^ ((long) cCharAt)) * fnv1a_64_magic_prime;
        }
        return j;
    }

    private static Type getActualType(Type type, Map<TypeVariable, Type> map) {
        if (type instanceof TypeVariable) {
            return map.get(type);
        }
        if (type instanceof ParameterizedType) {
            return makeParameterizedType(getRawClass(type), ((ParameterizedType) type).getActualTypeArguments(), map);
        }
        return type instanceof GenericArrayType ? new GenericArrayTypeImpl(getActualType(((GenericArrayType) type).getGenericComponentType(), map)) : type;
    }

    public static <A extends Annotation> A getAnnotation(Class<?> cls, Class<A> cls2) {
        A a2 = (A) cls.getAnnotation(cls2);
        Type mixInAnnotations = JSON.getMixInAnnotations(cls);
        Class cls3 = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (cls3 != null) {
            A a10 = (A) cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (a10 == null && annotations.length > 0) {
                for (Annotation annotation : annotations) {
                    a10 = (A) annotation.annotationType().getAnnotation(cls2);
                    if (a10 != null) {
                        break;
                    }
                }
            }
            if (a10 != null) {
                return a10;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (a2 == null && annotations2.length > 0) {
            for (Annotation annotation2 : annotations2) {
                a2 = (A) annotation2.annotationType().getAnnotation(cls2);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return a2;
    }

    public static Class<?> getClass(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getClass(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : getClass(type2);
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length == 1 ? getClass(upperBounds[0]) : Object.class;
    }

    public static Class<?> getClassFromMapping(String str) {
        return mappings.get(str);
    }

    public static Class<?> getCollectionItemClass(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        if (!(type2 instanceof Class)) {
            throw new JSONException("can not create ASMParser");
        }
        Class<?> cls = (Class) type2;
        if (Modifier.isPublic(cls.getModifiers())) {
            return cls;
        }
        throw new JSONException("can not create ASMParser");
    }

    public static Type getCollectionItemType(Type type) {
        if (type instanceof ParameterizedType) {
            return getCollectionItemType((ParameterizedType) type);
        }
        return type instanceof Class ? getCollectionItemType((Class<?>) type) : Object.class;
    }

    private static Type getCollectionSuperType(Class<?> cls) {
        Type type = null;
        for (Type type2 : cls.getGenericInterfaces()) {
            Class<?> rawClass = getRawClass(type2);
            if (rawClass == Collection.class) {
                return type2;
            }
            if (Collection.class.isAssignableFrom(rawClass)) {
                type = type2;
            }
        }
        return type == null ? cls.getGenericSuperclass() : type;
    }

    public static Field getField(Class<?> cls, String str, Field[] fieldArr) {
        char cCharAt;
        char cCharAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name) || (str.length() > 2 && (cCharAt = str.charAt(0)) >= 'a' && cCharAt <= 'z' && (cCharAt2 = str.charAt(1)) >= 'A' && cCharAt2 <= 'Z' && str.equalsIgnoreCase(name))) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        return getField(superclass, str, superclass.getDeclaredFields());
    }

    private static List<FieldInfo> getFieldInfos(Class<?> cls, boolean z10, Map<String, FieldInfo> map) {
        ArrayList arrayList = new ArrayList();
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        String[] strArrOrders = jSONType != null ? jSONType.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(map.values());
            if (z10) {
                Collections.sort(arrayList);
            }
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (FieldInfo fieldInfo : map.values()) {
            linkedHashMap.put(fieldInfo.name, fieldInfo);
        }
        for (String str : strArrOrders) {
            FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
            if (fieldInfo2 != null) {
                arrayList.add(fieldInfo2);
                linkedHashMap.remove(str);
            }
        }
        arrayList.addAll(linkedHashMap.values());
        return arrayList;
    }

    public static Type getGenericParamType(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? getGenericParamType(((Class) type).getGenericSuperclass()) : type;
    }

    public static String[] getKoltinConstructorParameters(Class cls) {
        if (kotlin_kclass_constructor == null && !kotlin_class_klass_error) {
            try {
                int i3 = A.f33918d;
                kotlin_kclass_constructor = A.class.getConstructor(Class.class);
            } catch (Throwable unused) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kclass_constructor == null) {
            return null;
        }
        if (kotlin_kclass_getConstructors == null && !kotlin_class_klass_error) {
            try {
                int i10 = A.f33918d;
                kotlin_kclass_getConstructors = A.class.getMethod("getConstructors", null);
            } catch (Throwable unused2) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kfunction_getParameters == null && !kotlin_class_klass_error) {
            try {
                kotlin_kfunction_getParameters = InterfaceC1947g.class.getMethod("getParameters", null);
            } catch (Throwable unused3) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kparameter_getName == null && !kotlin_class_klass_error) {
            try {
                kotlin_kparameter_getName = p.class.getMethod("getName", null);
            } catch (Throwable unused4) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_error) {
            return null;
        }
        try {
            Iterator it = ((Iterable) kotlin_kclass_getConstructors.invoke(kotlin_kclass_constructor.newInstance(cls), null)).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) kotlin_kfunction_getParameters.invoke(next, null);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) kotlin_kfunction_getParameters.invoke(obj, null);
            String[] strArr = new String[list2.size()];
            for (int i11 = 0; i11 < list2.size(); i11++) {
                strArr[i11] = (String) kotlin_kparameter_getName.invoke(list2.get(i11), null);
            }
            return strArr;
        } catch (Throwable th) {
            th.printStackTrace();
            kotlin_error = true;
            return null;
        }
    }

    public static Constructor getKotlinConstructor(Constructor[] constructorArr) {
        return getKotlinConstructor(constructorArr, null);
    }

    public static Annotation[][] getParameterAnnotations(Method method) {
        Annotation[][] parameterAnnotations;
        Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
        Type mixInAnnotations = JSON.getMixInAnnotations(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (parameterAnnotations = declaredMethod.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static int getParserFeatures(Class<?> cls) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        if (jSONType == null) {
            return 0;
        }
        return Feature.of(jSONType.parseFeatures());
    }

    private static String getPropertyNameByCompatibleFieldName(Map<String, Field> map, String str, String str2, int i3) {
        if (compatibleWithFieldName && !map.containsKey(str2)) {
            String strSubstring = str.substring(i3);
            if (map.containsKey(strSubstring)) {
                return strSubstring;
            }
        }
        return str2;
    }

    public static String getPropertyNameByMethodName(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    public static Class<?> getRawClass(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getRawClass(((ParameterizedType) type).getRawType());
        }
        if (!(type instanceof WildcardType)) {
            throw new JSONException("TODO");
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        if (upperBounds.length == 1) {
            return getRawClass(upperBounds[0]);
        }
        throw new JSONException("TODO");
    }

    public static int getSerializeFeatures(Class<?> cls) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        if (jSONType == null) {
            return 0;
        }
        return SerializerFeature.of(jSONType.serialzeFeatures());
    }

    public static JSONField getSuperMethodAnnotation(Class<?> cls, Method method) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= parameterTypes.length) {
                                JSONField jSONField = (JSONField) getAnnotation(method2, JSONField.class);
                                if (jSONField == null) {
                                    break;
                                }
                                return jSONField;
                            }
                            if (!parameterTypes2[i3].equals(parameterTypes[i3])) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= parameterTypes3.length) {
                            JSONField jSONField2 = (JSONField) getAnnotation(method3, JSONField.class);
                            if (jSONField2 == null) {
                                break;
                            }
                            return jSONField2;
                        }
                        if (!parameterTypes4[i10].equals(parameterTypes3[i10])) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return null;
    }

    private static Type getWildcardTypeUpperBounds(Type type) {
        if (!(type instanceof WildcardType)) {
            return type;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length > 0 ? upperBounds[0] : Object.class;
    }

    public static Annotation getXmlAccessorType(Class cls) {
        if (class_XmlAccessorType == null && !classXmlAccessorType_error) {
            try {
                class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
            } catch (Throwable unused) {
                classXmlAccessorType_error = true;
            }
        }
        if (class_XmlAccessorType == null) {
            return null;
        }
        return getAnnotation((Class<?>) cls, class_XmlAccessorType);
    }

    public static int intValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    public static boolean isAnnotationPresentManyToMany(Method method) {
        if (method == null) {
            return false;
        }
        if (class_ManyToMany == null && !class_ManyToMany_error) {
            try {
                class_ManyToMany = Class.forName("javax.persistence.ManyToMany");
            } catch (Throwable unused) {
                class_ManyToMany_error = true;
            }
        }
        if (class_ManyToMany != null) {
            return method.isAnnotationPresent(class_OneToMany) || method.isAnnotationPresent(class_ManyToMany);
        }
        return false;
    }

    public static boolean isAnnotationPresentOneToMany(Method method) {
        if (method == null) {
            return false;
        }
        if (class_OneToMany == null && !class_OneToMany_error) {
            try {
                class_OneToMany = Class.forName("javax.persistence.OneToMany");
            } catch (Throwable unused) {
                class_OneToMany_error = true;
            }
        }
        Class<? extends Annotation> cls = class_OneToMany;
        return cls != null && method.isAnnotationPresent(cls);
    }

    public static boolean isClob(Class cls) {
        Boolean bool = (Boolean) ModuleUtil.callWhenHasJavaSql(isClobFunction, cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean isGenericParamType(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && isGenericParamType(genericSuperclass);
    }

    public static boolean isHibernateInitialized(Object obj) {
        if (obj == null) {
            return false;
        }
        if (method_HibernateIsInitialized == null && !method_HibernateIsInitialized_error) {
            try {
                method_HibernateIsInitialized = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", Object.class);
            } catch (Throwable unused) {
                method_HibernateIsInitialized_error = true;
            }
        }
        Method method = method_HibernateIsInitialized;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(null, obj)).booleanValue();
            } catch (Throwable unused2) {
            }
        }
        return true;
    }

    private static boolean isJSONTypeIgnore(Class<?> cls, String str) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        if (jSONType != null) {
            String[] strArrIncludes = jSONType.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : jSONType.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return isJSONTypeIgnore(cls.getSuperclass(), str);
    }

    public static boolean isJacksonCreator(Method method) {
        if (method == null) {
            return false;
        }
        if (class_JacksonCreator == null && !class_JacksonCreator_error) {
            try {
                class_JacksonCreator = Class.forName("com.fasterxml.jackson.annotation.JsonCreator");
            } catch (Throwable unused) {
                class_JacksonCreator_error = true;
            }
        }
        Class<? extends Annotation> cls = class_JacksonCreator;
        return cls != null && method.isAnnotationPresent(cls);
    }

    public static boolean isKotlin(Class cls) {
        if (kotlin_metadata == null && !kotlin_metadata_error) {
            try {
                kotlin_metadata = Metadata.class;
            } catch (Throwable unused) {
                kotlin_metadata_error = true;
            }
        }
        return kotlin_metadata != null && cls.isAnnotationPresent(kotlin_metadata);
    }

    private static boolean isKotlinIgnore(Class cls, String str) {
        if (kotlinIgnores == null && !kotlinIgnores_error) {
            try {
                HashMap map = new HashMap();
                int i3 = c.f31150d;
                map.put(c.class, new String[]{"getEndInclusive", "isEmpty"});
                i iVar = i.f31158d;
                map.put(i.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(k.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(e.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(p119ic.d.class, new String[]{"getEndInclusive", "isEmpty"});
                kotlinIgnores = map;
            } catch (Throwable unused) {
                kotlinIgnores_error = true;
            }
        }
        if (kotlinIgnores == null) {
            return false;
        }
        String[] strArr = kotlinIgnores.get(cls);
        return strArr != null && Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean isNumber(String str) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i3 != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean isPath(Class<?> cls) {
        if (pathClass == null && !pathClass_error) {
            try {
                pathClass = Class.forName("java.nio.file.Path");
            } catch (Throwable unused) {
                pathClass_error = true;
            }
        }
        Class<?> cls2 = pathClass;
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        return false;
    }

    public static boolean isProxy(Class<?> cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (isProxyClassNames.contains(cls2.getName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isTransient(Method method) {
        if (method == null) {
            return false;
        }
        if (!transientClassInited) {
            try {
                transientClass = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } finally {
                transientClassInited = true;
            }
        }
        Class<? extends Annotation> cls = transientClass;
        return (cls == null || getAnnotation(method, cls) == null) ? false : true;
    }

    public static boolean isXmlField(Class cls) {
        Annotation annotation;
        Object objInvoke;
        if (class_XmlAccessorType == null && !classXmlAccessorType_error) {
            try {
                class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
            } catch (Throwable unused) {
                classXmlAccessorType_error = true;
            }
        }
        if (class_XmlAccessorType == null || (annotation = getAnnotation((Class<?>) cls, (Class<Annotation>) class_XmlAccessorType)) == null) {
            return false;
        }
        if (method_XmlAccessorType_value == null && !classXmlAccessorType_error) {
            try {
                method_XmlAccessorType_value = class_XmlAccessorType.getMethod(TmpConstant.PROPERTY_VALUE, null);
            } catch (Throwable unused2) {
                classXmlAccessorType_error = true;
            }
        }
        if (method_XmlAccessorType_value == null) {
            return false;
        }
        if (classXmlAccessorType_error) {
            objInvoke = null;
        } else {
            try {
                objInvoke = method_XmlAccessorType_value.invoke(annotation, null);
            } catch (Throwable unused3) {
                classXmlAccessorType_error = true;
                objInvoke = null;
            }
        }
        if (objInvoke == null) {
            return false;
        }
        if (class_XmlAccessType == null && !classXmlAccessorType_error) {
            try {
                class_XmlAccessType = Class.forName("javax.xml.bind.annotation.XmlAccessType");
                field_XmlAccessType_FIELD = class_XmlAccessType.getField("FIELD");
                field_XmlAccessType_FIELD_VALUE = field_XmlAccessType_FIELD.get(null);
            } catch (Throwable unused4) {
                classXmlAccessorType_error = true;
            }
        }
        return objInvoke == field_XmlAccessType_FIELD_VALUE;
    }

    public static Class<?> loadClass(String str) {
        return loadClass(str, null);
    }

    public static long longExtractValue(Number number) {
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    public static long longValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    private static ParameterizedType makeParameterizedType(Class<?> cls, Type[] typeArr, Map<TypeVariable, Type> map) {
        int length = typeArr.length;
        Type[] typeArr2 = new Type[length];
        for (int i3 = 0; i3 < length; i3++) {
            typeArr2[i3] = getActualType(typeArr[i3], map);
        }
        return new ParameterizedTypeImpl(typeArr2, null, cls);
    }

    public static int num(char c, char c10) {
        if (c < '0' || c > '9' || c10 < '0' || c10 > '9') {
            return -1;
        }
        return (c10 - '0') + ((c - '0') * 10);
    }

    public static Object optionalEmpty(Type type) {
        Class<?> cls;
        if (OPTIONAL_ERROR || (cls = getClass(type)) == null) {
            return null;
        }
        String name = cls.getName();
        if (!"java.util.Optional".equals(name)) {
            return null;
        }
        if (OPTIONAL_EMPTY == null) {
            try {
                OPTIONAL_EMPTY = Class.forName(name).getMethod("empty", null).invoke(null, null);
            } catch (Throwable unused) {
                OPTIONAL_ERROR = true;
            }
        }
        return OPTIONAL_EMPTY;
    }

    public static double parseDouble(String str) {
        double d10;
        double d11;
        int length = str.length();
        if (length > 10) {
            return Double.parseDouble(str);
        }
        long j = 0;
        boolean z10 = false;
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '-' && i10 == 0) {
                z10 = true;
            } else if (cCharAt == '.') {
                if (i3 != 0) {
                    return Double.parseDouble(str);
                }
                i3 = (length - i10) - 1;
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    return Double.parseDouble(str);
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
            }
        }
        if (z10) {
            j = -j;
        }
        switch (i3) {
            case 0:
                return j;
            case 1:
                d10 = j;
                d11 = 10.0d;
                break;
            case 2:
                d10 = j;
                d11 = 100.0d;
                break;
            case 3:
                d10 = j;
                d11 = 1000.0d;
                break;
            case 4:
                d10 = j;
                d11 = 10000.0d;
                break;
            case 5:
                d10 = j;
                d11 = 100000.0d;
                break;
            case 6:
                d10 = j;
                d11 = 1000000.0d;
                break;
            case 7:
                d10 = j;
                d11 = 1.0E7d;
                break;
            case 8:
                d10 = j;
                d11 = 1.0E8d;
                break;
            case 9:
                d10 = j;
                d11 = 1.0E9d;
                break;
            default:
                return Double.parseDouble(str);
        }
        return d10 / d11;
    }

    public static float parseFloat(String str) {
        float f10;
        float f11;
        int length = str.length();
        if (length >= 10) {
            return Float.parseFloat(str);
        }
        long j = 0;
        boolean z10 = false;
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '-' && i10 == 0) {
                z10 = true;
            } else if (cCharAt == '.') {
                if (i3 != 0) {
                    return Float.parseFloat(str);
                }
                i3 = (length - i10) - 1;
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    return Float.parseFloat(str);
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
            }
        }
        if (z10) {
            j = -j;
        }
        switch (i3) {
            case 0:
                return j;
            case 1:
                f10 = j;
                f11 = 10.0f;
                break;
            case 2:
                f10 = j;
                f11 = 100.0f;
                break;
            case 3:
                f10 = j;
                f11 = 1000.0f;
                break;
            case 4:
                f10 = j;
                f11 = 10000.0f;
                break;
            case 5:
                f10 = j;
                f11 = 100000.0f;
                break;
            case 6:
                f10 = j;
                f11 = 1000000.0f;
                break;
            case 7:
                f10 = j;
                f11 = 1.0E7f;
                break;
            case 8:
                f10 = j;
                f11 = 1.0E8f;
                break;
            case 9:
                f10 = j;
                f11 = 1.0E9f;
                break;
            default:
                return Float.parseFloat(str);
        }
        return f10 / f11;
    }

    public static void setAccessible(AccessibleObject accessibleObject) {
        if (setAccessibleEnable && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable unused) {
                setAccessibleEnable = false;
            }
        }
    }

    public static short shortValue(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (short) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue();
    }

    public static Locale toLocale(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length == 1) {
            return new Locale(strArrSplit[0]);
        }
        return strArrSplit.length == 2 ? new Locale(strArrSplit[0], strArrSplit[1]) : new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
    }

    public static Type unwrapOptional(Type type) {
        if (!optionalClassInited) {
            try {
                optionalClass = Class.forName("java.util.Optional");
            } catch (Exception unused) {
            } finally {
                optionalClassInited = true;
            }
        }
        if (!(type instanceof ParameterizedType)) {
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        return parameterizedType.getRawType() == optionalClass ? parameterizedType.getActualTypeArguments()[0] : type;
    }

    public static SerializeBeanInfo buildBeanInfo(Class<?> cls, Map<String, String> map, PropertyNamingStrategy propertyNamingStrategy, boolean z10) {
        PropertyNamingStrategy propertyNamingStrategy2;
        int i3;
        String[] strArr;
        String str;
        String str2;
        Class<?> cls2;
        Map<String, String> map2;
        List<FieldInfo> listComputeGetters;
        List arrayList;
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        if (jSONType != null) {
            String[] strArrOrders = jSONType.orders();
            String strTypeName = jSONType.typeName();
            if (strTypeName.length() == 0) {
                strTypeName = null;
            }
            PropertyNamingStrategy propertyNamingStrategyNaming = jSONType.naming();
            if (propertyNamingStrategyNaming != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
                propertyNamingStrategy = propertyNamingStrategyNaming;
            }
            int iOf = SerializerFeature.of(jSONType.serialzeFeatures());
            String strTypeKey = null;
            for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                JSONType jSONType2 = (JSONType) getAnnotation(superclass, JSONType.class);
                if (jSONType2 == null) {
                    break;
                }
                strTypeKey = jSONType2.typeKey();
                if (strTypeKey.length() != 0) {
                    break;
                }
            }
            for (Class<?> cls3 : cls.getInterfaces()) {
                JSONType jSONType3 = (JSONType) getAnnotation(cls3, JSONType.class);
                if (jSONType3 != null) {
                    strTypeKey = jSONType3.typeKey();
                    if (strTypeKey.length() != 0) {
                        break;
                    }
                }
            }
            propertyNamingStrategy2 = propertyNamingStrategy;
            str2 = (strTypeKey == null || strTypeKey.length() != 0) ? strTypeKey : null;
            strArr = strArrOrders;
            str = strTypeName;
            i3 = iOf;
        } else {
            propertyNamingStrategy2 = propertyNamingStrategy;
            i3 = 0;
            strArr = null;
            str = null;
            str2 = null;
        }
        HashMap map3 = new HashMap();
        ParserConfig.parserAllFieldToCache(cls, map3);
        if (z10) {
            listComputeGetters = computeGettersWithFieldBase(cls, map, false, propertyNamingStrategy2);
            cls2 = cls;
            map2 = map;
        } else {
            cls2 = cls;
            map2 = map;
            listComputeGetters = computeGetters(cls2, jSONType, map2, map3, false, propertyNamingStrategy2);
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[listComputeGetters.size()];
        listComputeGetters.toArray(fieldInfoArr);
        if (strArr == null || strArr.length == 0) {
            arrayList = new ArrayList(listComputeGetters);
            Collections.sort(arrayList);
        } else {
            arrayList = z10 ? computeGettersWithFieldBase(cls2, map2, true, propertyNamingStrategy2) : computeGetters(cls2, jSONType, map2, map3, true, propertyNamingStrategy2);
        }
        FieldInfo[] fieldInfoArr2 = new FieldInfo[arrayList.size()];
        arrayList.toArray(fieldInfoArr2);
        if (Arrays.equals(fieldInfoArr2, fieldInfoArr)) {
            fieldInfoArr2 = fieldInfoArr;
        }
        return new SerializeBeanInfo(cls2, jSONType, str, str2, i3, fieldInfoArr, fieldInfoArr2);
    }

    public static java.util.Date castToDate(Object obj, String str) {
        long j;
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.util.Date) {
            return (java.util.Date) obj;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof BigDecimal) {
            return new java.util.Date(longValue((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if ("unixtime".equals(str)) {
                jLongValue *= 1000;
            }
            return new java.util.Date(jLongValue);
        }
        if (obj instanceof String) {
            String strL = (String) obj;
            JSONScanner jSONScanner = new JSONScanner(strL);
            try {
                if (jSONScanner.scanISO8601DateIfMatch(false)) {
                    java.util.Date time = jSONScanner.getCalendar().getTime();
                    jSONScanner.close();
                    return time;
                }
                jSONScanner.close();
                if (strL.startsWith("/Date(") && strL.endsWith(")/")) {
                    strL = AbstractC1141j.l(2, 6, strL);
                }
                if (strL.indexOf(45) > 0 || strL.indexOf(43) > 0 || str != null) {
                    if (str == null) {
                        int length = strL.length();
                        if (length == JSON.DEFFAULT_DATE_FORMAT.length() || (length == 22 && JSON.DEFFAULT_DATE_FORMAT.equals("yyyyMMddHHmmssSSSZ"))) {
                            str = JSON.DEFFAULT_DATE_FORMAT;
                        } else if (length == 10) {
                            str = r.f23798a;
                        } else if (length == 19) {
                            str = r.c;
                        } else if (length == 29 && strL.charAt(26) == ':' && strL.charAt(28) == '0') {
                            str = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
                        } else {
                            str = (length == 23 && strL.charAt(19) == ',') ? "yyyy-MM-dd HH:mm:ss,SSS" : r.f23799b;
                        }
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, JSON.defaultLocale);
                    simpleDateFormat.setTimeZone(JSON.defaultTimeZone);
                    try {
                        return simpleDateFormat.parse(strL);
                    } catch (ParseException unused) {
                        throw new JSONException("can not cast to Date, value : ".concat(strL));
                    }
                }
                if (strL.length() == 0) {
                    return null;
                }
                j = Long.parseLong(strL);
            } catch (Throwable th) {
                jSONScanner.close();
                throw th;
            }
        } else {
            j = -1;
        }
        if (j != -1) {
            return new java.util.Date(j);
        }
        Class<?> cls = obj.getClass();
        if ("oracle.sql.TIMESTAMP".equals(cls.getName())) {
            if (oracleTimestampMethod == null && !oracleTimestampMethodInited) {
                try {
                    oracleTimestampMethod = cls.getMethod("toJdbc", null);
                } catch (NoSuchMethodException unused2) {
                } finally {
                    oracleTimestampMethodInited = true;
                }
            }
            try {
                return (java.util.Date) oracleTimestampMethod.invoke(obj, null);
            } catch (Exception e10) {
                throw new JSONException("can not cast oracle.sql.TIMESTAMP to Date", e10);
            }
        }
        if (!"oracle.sql.DATE".equals(cls.getName())) {
            throw new JSONException(d.f(obj, "can not cast to Date, value : "));
        }
        if (oracleDateMethod == null && !oracleDateMethodInited) {
            try {
                oracleDateMethod = cls.getMethod("toJdbc", null);
            } catch (NoSuchMethodException unused3) {
            } finally {
                oracleDateMethodInited = true;
            }
        }
        try {
            return (java.util.Date) oracleDateMethod.invoke(obj, null);
        } catch (Exception e11) {
            throw new JSONException("can not cast oracle.sql.DATE to Date", e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T castToJavaBean(Map<String, Object> map, Class<T> cls, ParserConfig parserConfig) {
        int iIntValueExact;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number == null) {
                    iIntValueExact = 0;
                } else {
                    iIntValueExact = number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, iIntValueExact);
            }
            Object obj = map.get(JSON.DEFAULT_TYPE_KEY);
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (parserConfig == null) {
                    parserConfig = ParserConfig.global;
                }
                Class<?> clsCheckAutoType = parserConfig.checkAutoType(str4, null);
                if (clsCheckAutoType == null) {
                    throw new ClassNotFoundException(str4.concat(" not found"));
                }
                if (!clsCheckAutoType.equals(cls)) {
                    return (T) castToJavaBean(map, clsCheckAutoType, parserConfig);
                }
            }
            if (cls.isInterface()) {
                JSONObject jSONObject = map instanceof JSONObject ? (JSONObject) map : new JSONObject(map);
                if (parserConfig == null) {
                    parserConfig = ParserConfig.getGlobalInstance();
                }
                return parserConfig.get(cls) != null ? (T) JSON.parseObject(JSON.toJSONString(jSONObject), cls) : (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, jSONObject);
            }
            if (cls == Locale.class) {
                Object obj2 = map.get(az.f24034N);
                Object obj3 = map.get(az.f24035O);
                if (obj2 instanceof String) {
                    String str5 = (String) obj2;
                    if (obj3 instanceof String) {
                        return (T) new Locale(str5, (String) obj3);
                    }
                    if (obj3 == null) {
                        return (T) new Locale(str5);
                    }
                }
            }
            if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            }
            if (cls == JSON.class && (map instanceof JSONObject)) {
                return map;
            }
            if (cls == LinkedHashMap.class && (map instanceof JSONObject)) {
                T t3 = (T) ((JSONObject) map).getInnerMap();
                if (t3 instanceof LinkedHashMap) {
                    return t3;
                }
            }
            if (cls.isInstance(map)) {
                return map;
            }
            if (cls == JSONObject.class) {
                return (T) new JSONObject(map);
            }
            if (parserConfig == null) {
                parserConfig = ParserConfig.getGlobalInstance();
            }
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
            if (javaBeanDeserializer != null) {
                return (T) javaBeanDeserializer.createInstance(map, parserConfig);
            }
            throw new JSONException("can not get javaBeanDeserializer. ".concat(cls.getName()));
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    public static List<FieldInfo> computeGetters(Class<?> cls, Map<String, String> map, boolean z10) {
        JSONType jSONType = (JSONType) getAnnotation(cls, JSONType.class);
        HashMap map2 = new HashMap();
        ParserConfig.parserAllFieldToCache(cls, map2);
        return computeGetters(cls, jSONType, map, map2, z10, PropertyNamingStrategy.CamelCase);
    }

    public static Constructor getKotlinConstructor(Constructor[] constructorArr, String[] strArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if ((strArr == null || parameterTypes.length == strArr.length) && ((parameterTypes.length <= 0 || !parameterTypes[parameterTypes.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker")) && (constructor == null || constructor.getParameterTypes().length < parameterTypes.length))) {
                constructor = constructor2;
            }
        }
        return constructor;
    }

    public static Class<?> loadClass(String str, ClassLoader classLoader) {
        return loadClass(str, classLoader, false);
    }

    public static int num(char c, char c10, char c11, char c12) {
        if (c < '0' || c > '9' || c10 < '0' || c10 > '9' || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            return -1;
        }
        return (c12 - '0') + AbstractC1141j.a(c11, 48, 10, AbstractC1141j.a(c10, 48, 100, (c - '0') * 1000));
    }

    public static Class<?> loadClass(String str, ClassLoader classLoader, boolean z10) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() <= 198) {
            Class<?> clsLoadClass = mappings.get(str);
            if (clsLoadClass != null) {
                return clsLoadClass;
            }
            if (str.charAt(0) == '[') {
                return Array.newInstance(loadClass(str.substring(1), classLoader), 0).getClass();
            }
            if (str.startsWith("L") && str.endsWith(";")) {
                return loadClass(str.substring(1, str.length() - 1), classLoader);
            }
            if (classLoader != null) {
                try {
                    clsLoadClass = classLoader.loadClass(str);
                    if (!z10) {
                        return clsLoadClass;
                    }
                    mappings.put(str, clsLoadClass);
                    return clsLoadClass;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null && contextClassLoader != classLoader) {
                clsLoadClass = contextClassLoader.loadClass(str);
                if (z10) {
                    mappings.put(str, clsLoadClass);
                }
                return clsLoadClass;
            }
            try {
                clsLoadClass = Class.forName(str);
                if (z10) {
                    mappings.put(str, clsLoadClass);
                }
            } catch (Throwable unused) {
            }
            return clsLoadClass;
        }
        throw new JSONException("illegal className : ".concat(str));
    }

    public static int num(char c, char c10, char c11, char c12, char c13, char c14, char c15, char c16, char c17) {
        if (c < '0' || c > '9' || c10 < '0' || c10 > '9' || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            return -1;
        }
        return (c17 - '0') + AbstractC1141j.a(c16, 48, 10, AbstractC1141j.a(c15, 48, 100, AbstractC1141j.a(c14, 48, 1000, AbstractC1141j.a(c13, 48, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, AbstractC1141j.a(c12, 48, BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH, AbstractC1141j.a(c11, 48, 1000000, AbstractC1141j.a(c10, 48, 10000000, (c - '0') * 100000000)))))));
    }

    /* JADX WARN: Code duplicated, block: B:147:0x029f  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:175:0x031d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0325  */
    /* JADX WARN: Code duplicated, block: B:181:0x0335  */
    /* JADX WARN: Code duplicated, block: B:184:0x0341  */
    /* JADX WARN: Code duplicated, block: B:186:0x0349  */
    /* JADX WARN: Code duplicated, block: B:188:0x034e  */
    /* JADX WARN: Code duplicated, block: B:192:0x035a  */
    /* JADX WARN: Code duplicated, block: B:229:0x040d A[PHI: r12
  0x040d: PHI (r12v7 java.util.Map<java.lang.String, java.lang.reflect.Field>) = 
  (r12v6 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
  (r12v8 java.util.Map<java.lang.String, java.lang.reflect.Field>)
 binds: [B:228:0x040b, B:231:0x0414, B:241:0x0433] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x0417 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0419  */
    /* JADX WARN: Code duplicated, block: B:236:0x041f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0425  */
    /* JADX WARN: Code duplicated, block: B:240:0x042f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0436  */
    /* JADX WARN: Code duplicated, block: B:245:0x0454  */
    /* JADX WARN: Code duplicated, block: B:247:0x045a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0466 A[PHI: r0
  0x0466: PHI (r0v29 java.lang.String) = (r0v19 java.lang.String), (r0v31 java.lang.String) binds: [B:244:0x0452, B:246:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:253:0x0472  */
    /* JADX WARN: Code duplicated, block: B:255:0x0478  */
    /* JADX WARN: Code duplicated, block: B:256:0x047b  */
    /* JADX WARN: Code duplicated, block: B:263:0x048e  */
    /* JADX WARN: Code duplicated, block: B:267:0x049a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[PHI: r6 r8 r21
  0x0101: PHI (r6v14 java.lang.String[]) = (r6v1 java.lang.String[]), (r6v1 java.lang.String[]), (r6v16 java.lang.String[]) binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r8v14 java.lang.annotation.Annotation[][]) = 
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v1 java.lang.annotation.Annotation[][])
  (r8v16 java.lang.annotation.Annotation[][])
 binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r21v2 java.lang.reflect.Constructor<?>[]) = 
  (r21v0 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
  (r21v7 java.lang.reflect.Constructor<?>[])
 binds: [B:44:0x00c5, B:46:0x00cf, B:48:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    public static List<FieldInfo> computeGetters(Class<?> cls, JSONType jSONType, Map<String, String> map, Map<String, Field> map2, boolean z10, PropertyNamingStrategy propertyNamingStrategy) {
        Method[] methodArr;
        Method[] methodArr2;
        int iOrdinal;
        int iOf;
        int iOf2;
        Class cls2;
        int i3;
        Map<String, Field> map3;
        String strSubstring;
        Field fieldFromCache;
        JSONField jSONField;
        String str;
        JSONField jSONField2;
        String propertyNameByMethodName;
        String propertyNameByCompatibleFieldName;
        Field fieldFromCache2;
        Method method;
        Field fieldFromCache3;
        JSONField jSONField3;
        Boolean bool;
        String strName;
        char cCharAt;
        int i10;
        Field fieldFromCache4;
        Constructor kotlinConstructor;
        Class<?> cls3 = cls;
        Map<String, String> map4 = map;
        Map<String, Field> map5 = map2;
        PropertyNamingStrategy propertyNamingStrategy2 = propertyNamingStrategy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zIsKotlin = isKotlin(cls3);
        Method[] methods = cls3.getMethods();
        try {
            Arrays.sort(methods, new MethodInheritanceComparator());
        } catch (Throwable unused) {
        }
        int length = methods.length;
        Constructor<?>[] declaredConstructors = null;
        String[] koltinConstructorParameters = null;
        short[] sArr = null;
        Annotation[][] parameterAnnotations = null;
        int i11 = 0;
        while (i11 < length) {
            Method method2 = methods[i11];
            String name = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                map3 = map5;
                methodArr2 = methods;
            } else {
                Class<?> returnType = method2.getReturnType();
                if (returnType.equals(Void.TYPE) || method2.getParameterTypes().length != 0 || returnType == ClassLoader.class || returnType == InputStream.class || returnType == Reader.class) {
                    map3 = map5;
                    methodArr2 = methods;
                } else {
                    if (name.equals("getMetaClass")) {
                        methodArr = methods;
                        if (!returnType.getName().equals("groovy.lang.MetaClass")) {
                        }
                        map3 = map5;
                        methodArr2 = methodArr;
                    } else {
                        methodArr = methods;
                    }
                    if ((name.equals("getSuppressed") && method2.getDeclaringClass() == Throwable.class) || (zIsKotlin && isKotlinIgnore(cls3, name))) {
                        map3 = map5;
                        methodArr2 = methodArr;
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        JSONField superMethodAnnotation = (JSONField) getAnnotation(method2, JSONField.class);
                        if (superMethodAnnotation == null) {
                            superMethodAnnotation = getSuperMethodAnnotation(cls3, method2);
                        }
                        declaredConstructors = declaredConstructors;
                        if (superMethodAnnotation == null && zIsKotlin) {
                            if (declaredConstructors == null && (kotlinConstructor = getKotlinConstructor((declaredConstructors = cls3.getDeclaredConstructors()))) != null) {
                                parameterAnnotations = getParameterAnnotations(kotlinConstructor);
                                koltinConstructorParameters = getKoltinConstructorParameters(cls3);
                                if (koltinConstructorParameters != null) {
                                    String[] strArr = new String[koltinConstructorParameters.length];
                                    System.arraycopy(koltinConstructorParameters, 0, strArr, 0, koltinConstructorParameters.length);
                                    Arrays.sort(strArr);
                                    short[] sArr2 = new short[koltinConstructorParameters.length];
                                    for (short s10 = 0; s10 < koltinConstructorParameters.length; s10 = (short) (s10 + 1)) {
                                        sArr2[Arrays.binarySearch(strArr, koltinConstructorParameters[s10])] = s10;
                                    }
                                    koltinConstructorParameters = strArr;
                                    sArr = sArr2;
                                }
                            }
                            Constructor<?>[] constructorArr = declaredConstructors;
                            if (koltinConstructorParameters != null && sArr != null && name.startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                                String strDecapitalize = decapitalize(name.substring(3));
                                int iBinarySearch = Arrays.binarySearch(koltinConstructorParameters, strDecapitalize);
                                if (iBinarySearch >= 0) {
                                    i10 = iBinarySearch;
                                    break;
                                }
                                i10 = 0;
                                while (true) {
                                    if (i10 >= koltinConstructorParameters.length) {
                                        i10 = iBinarySearch;
                                        break;
                                    }
                                    if (strDecapitalize.equalsIgnoreCase(koltinConstructorParameters[i10])) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (i10 >= 0) {
                                    Annotation[] annotationArr = parameterAnnotations[sArr[i10]];
                                    if (annotationArr != null) {
                                        int length2 = annotationArr.length;
                                        int i12 = 0;
                                        while (i12 < length2) {
                                            int i13 = i12;
                                            Annotation annotation = annotationArr[i13];
                                            int i14 = length2;
                                            if (annotation instanceof JSONField) {
                                                superMethodAnnotation = (JSONField) annotation;
                                                break;
                                            }
                                            i12 = i13 + 1;
                                            length2 = i14;
                                        }
                                    }
                                    if (superMethodAnnotation == null && (fieldFromCache4 = ParserConfig.getFieldFromCache(strDecapitalize, map5)) != null) {
                                        superMethodAnnotation = (JSONField) getAnnotation(fieldFromCache4, JSONField.class);
                                    }
                                }
                            }
                            declaredConstructors = constructorArr;
                        } else {
                            length = length;
                            i11 = i11;
                        }
                        short[] sArr3 = sArr;
                        Annotation[][] annotationArr2 = parameterAnnotations;
                        Method method3 = method2;
                        JSONField jSONField4 = superMethodAnnotation;
                        String[] strArr2 = koltinConstructorParameters;
                        String strLabel = null;
                        if (jSONField4 != null) {
                            if (jSONField4.serialize()) {
                                iOrdinal = jSONField4.ordinal();
                                iOf = SerializerFeature.of(jSONField4.serialzeFeatures());
                                iOf2 = Feature.of(jSONField4.parseFeatures());
                                if (jSONField4.name().length() != 0) {
                                    String strName2 = jSONField4.name();
                                    if (map4 == null || (strName2 = map4.get(strName2)) != null) {
                                        String str2 = strName2;
                                        cls3 = cls;
                                        i11 = i11;
                                        length = length;
                                        methodArr2 = methodArr;
                                        linkedHashMap.put(str2, new FieldInfo(str2, method3, null, cls3, null, iOrdinal, iOf, iOf2, jSONField4, null, null));
                                    }
                                    koltinConstructorParameters = strArr2;
                                    sArr = sArr3;
                                    parameterAnnotations = annotationArr2;
                                } else {
                                    cls3 = cls;
                                    i11 = i11;
                                    length = length;
                                    methodArr2 = methodArr;
                                    if (jSONField4.label().length() != 0) {
                                        strLabel = jSONField4.label();
                                    }
                                }
                                Map<String, Field> map6 = map5;
                                map4 = map4;
                                map3 = map6;
                                koltinConstructorParameters = strArr2;
                                sArr = sArr3;
                                parameterAnnotations = annotationArr2;
                            }
                            Map<String, Field> map7 = map5;
                            map4 = map4;
                            map3 = map7;
                            cls3 = cls;
                            i11 = i11;
                            length = length;
                            methodArr2 = methodArr;
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            cls3 = cls;
                            i11 = i11;
                            length = length;
                            methodArr2 = methodArr;
                            iOrdinal = 0;
                            iOf = 0;
                            iOf2 = 0;
                        }
                        if (name.startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                            if (name.length() >= 4 && !name.equals("getClass") && (!name.equals("getDeclaringClass") || !cls3.isEnum())) {
                                int i15 = 3;
                                char cCharAt2 = name.charAt(3);
                                if (Character.isUpperCase(cCharAt2)) {
                                    if (compatibleWithJavaBean) {
                                        propertyNameByMethodName = decapitalize(name.substring(i15));
                                    } else {
                                        propertyNameByMethodName = getPropertyNameByMethodName(name);
                                    }
                                    propertyNameByCompatibleFieldName = getPropertyNameByCompatibleFieldName(map5, name, propertyNameByMethodName, i15);
                                    fieldFromCache2 = null;
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1 && (cCharAt = propertyNameByCompatibleFieldName.charAt(1)) >= 'A' && cCharAt <= 'Z') {
                                                fieldFromCache3 = ParserConfig.getFieldFromCache(decapitalize(name.substring(3)), map5);
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool3 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null || (strName = map4.get(strName)) != null) {
                                                                propertyNameByCompatibleFieldName = strName;
                                                                bool = bool3;
                                                            }
                                                            koltinConstructorParameters = strArr2;
                                                            sArr = sArr3;
                                                            parameterAnnotations = annotationArr2;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null || (propertyNameByCompatibleFieldName = map4.get(propertyNameByCompatibleFieldName)) != null) {
                                                    if (propertyNamingStrategy2 != null && !bool.booleanValue()) {
                                                        propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                    }
                                                    String str3 = propertyNameByCompatibleFieldName;
                                                    cls2 = JSONField.class;
                                                    i3 = 3;
                                                    Field field2 = fieldFromCache3;
                                                    method3 = method;
                                                    linkedHashMap.put(str3, new FieldInfo(str3, method3, field2, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                                }
                                                koltinConstructorParameters = strArr2;
                                                sArr = sArr3;
                                                parameterAnnotations = annotationArr2;
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str4 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field3 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str4, new FieldInfo(str4, method3, field3, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool4 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool4;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str5 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field4 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str5, new FieldInfo(str5, method3, field4, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str6 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i3 = 3;
                                        Field field5 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str6, new FieldInfo(str6, method3, field5, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                } else if (cCharAt2 > 512) {
                                    i15 = 3;
                                    if (compatibleWithJavaBean) {
                                        propertyNameByMethodName = decapitalize(name.substring(i15));
                                    } else {
                                        propertyNameByMethodName = getPropertyNameByMethodName(name);
                                    }
                                    propertyNameByCompatibleFieldName = getPropertyNameByCompatibleFieldName(map5, name, propertyNameByMethodName, i15);
                                    fieldFromCache2 = null;
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field6 = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1) {
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool5 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null) {
                                                            }
                                                            propertyNameByCompatibleFieldName = strName;
                                                            bool = bool5;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null) {
                                                }
                                                if (propertyNamingStrategy2 != null) {
                                                    propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                }
                                                String str7 = propertyNameByCompatibleFieldName;
                                                cls2 = JSONField.class;
                                                i3 = 3;
                                                Field field7 = fieldFromCache3;
                                                method3 = method;
                                                linkedHashMap.put(str7, new FieldInfo(str7, method3, field7, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str8 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field8 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str8, new FieldInfo(str8, method3, field8, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field6;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool6 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool6;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str9 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field9 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str9, new FieldInfo(str9, method3, field9, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str10 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i3 = 3;
                                        Field field10 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str10, new FieldInfo(str10, method3, field10, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                } else {
                                    if (cCharAt2 == '_') {
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                        fieldFromCache2 = map5.get(propertyNameByCompatibleFieldName);
                                        if (fieldFromCache2 == null) {
                                            String strSubstring2 = name.substring(4);
                                            Field fieldFromCache5 = ParserConfig.getFieldFromCache(strSubstring2, map5);
                                            if (fieldFromCache5 != null) {
                                                propertyNameByCompatibleFieldName = strSubstring2;
                                            }
                                            fieldFromCache2 = fieldFromCache5;
                                        }
                                    } else if (cCharAt2 == 'f') {
                                        fieldFromCache2 = null;
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                    } else if (name.length() >= 5 && Character.isUpperCase(name.charAt(4))) {
                                        propertyNameByCompatibleFieldName = decapitalize(name.substring(3));
                                        fieldFromCache2 = null;
                                    } else {
                                        propertyNameByCompatibleFieldName = name.substring(3);
                                        Field fieldFromCache6 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        if (fieldFromCache6 != null) {
                                            fieldFromCache2 = fieldFromCache6;
                                        }
                                        koltinConstructorParameters = strArr2;
                                        sArr = sArr3;
                                        parameterAnnotations = annotationArr2;
                                    }
                                    if (!isJSONTypeIgnore(cls3, propertyNameByCompatibleFieldName)) {
                                        if (fieldFromCache2 == null) {
                                            fieldFromCache2 = ParserConfig.getFieldFromCache(propertyNameByCompatibleFieldName, map5);
                                        }
                                        Field field11 = fieldFromCache2;
                                        if (fieldFromCache2 == null) {
                                            method = method3;
                                            if (propertyNameByCompatibleFieldName.length() <= 1) {
                                            }
                                            if (fieldFromCache3 != null) {
                                                jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                                if (jSONField3 != null) {
                                                    if (jSONField3.serialize()) {
                                                        iOrdinal = jSONField3.ordinal();
                                                        iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                        iOf2 = Feature.of(jSONField3.parseFeatures());
                                                        if (jSONField3.name().length() != 0) {
                                                            Boolean bool7 = Boolean.TRUE;
                                                            strName = jSONField3.name();
                                                            if (map4 != null) {
                                                            }
                                                            propertyNameByCompatibleFieldName = strName;
                                                            bool = bool7;
                                                        } else {
                                                            bool = bool2;
                                                        }
                                                        if (jSONField3.label().length() != 0) {
                                                            strLabel = jSONField3.label();
                                                        }
                                                    }
                                                }
                                                if (map4 != null) {
                                                }
                                                if (propertyNamingStrategy2 != null) {
                                                    propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                                }
                                                String str11 = propertyNameByCompatibleFieldName;
                                                cls2 = JSONField.class;
                                                i3 = 3;
                                                Field field12 = fieldFromCache3;
                                                method3 = method;
                                                linkedHashMap.put(str11, new FieldInfo(str11, method3, field12, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                            } else {
                                                jSONField3 = null;
                                            }
                                            bool = bool2;
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str12 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field13 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str12, new FieldInfo(str12, method3, field13, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            method = method3;
                                        }
                                        fieldFromCache3 = field11;
                                        if (fieldFromCache3 != null) {
                                            jSONField3 = (JSONField) getAnnotation(fieldFromCache3, r2);
                                            if (jSONField3 != null) {
                                                if (jSONField3.serialize()) {
                                                    iOrdinal = jSONField3.ordinal();
                                                    iOf = SerializerFeature.of(jSONField3.serialzeFeatures());
                                                    iOf2 = Feature.of(jSONField3.parseFeatures());
                                                    if (jSONField3.name().length() != 0) {
                                                        Boolean bool8 = Boolean.TRUE;
                                                        strName = jSONField3.name();
                                                        if (map4 != null) {
                                                        }
                                                        propertyNameByCompatibleFieldName = strName;
                                                        bool = bool8;
                                                    } else {
                                                        bool = bool2;
                                                    }
                                                    if (jSONField3.label().length() != 0) {
                                                        strLabel = jSONField3.label();
                                                    }
                                                }
                                            }
                                            if (map4 != null) {
                                            }
                                            if (propertyNamingStrategy2 != null) {
                                                propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                            }
                                            String str13 = propertyNameByCompatibleFieldName;
                                            cls2 = JSONField.class;
                                            i3 = 3;
                                            Field field14 = fieldFromCache3;
                                            method3 = method;
                                            linkedHashMap.put(str13, new FieldInfo(str13, method3, field14, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                        } else {
                                            jSONField3 = null;
                                        }
                                        bool = bool2;
                                        if (map4 != null) {
                                        }
                                        if (propertyNamingStrategy2 != null) {
                                            propertyNameByCompatibleFieldName = propertyNamingStrategy2.translate(propertyNameByCompatibleFieldName);
                                        }
                                        String str14 = propertyNameByCompatibleFieldName;
                                        cls2 = JSONField.class;
                                        i3 = 3;
                                        Field field15 = fieldFromCache3;
                                        method3 = method;
                                        linkedHashMap.put(str14, new FieldInfo(str14, method3, field15, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField3, strLabel));
                                    }
                                }
                            }
                            Map<String, Field> map8 = map5;
                            map4 = map4;
                            map3 = map8;
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            cls2 = r2;
                            i3 = 3;
                        }
                        if (name.startsWith(az.f24049ae) && name.length() >= i3 && (r3 == Boolean.TYPE || returnType == Boolean.class)) {
                            char cCharAt3 = name.charAt(2);
                            if (Character.isUpperCase(cCharAt3)) {
                                map3 = map2;
                                strSubstring = getPropertyNameByCompatibleFieldName(map3, name, compatibleWithJavaBean ? decapitalize(name.substring(2)) : Character.toLowerCase(name.charAt(2)) + name.substring(i3), 2);
                            } else {
                                map3 = map2;
                                if (cCharAt3 == '_') {
                                    String strSubstring3 = name.substring(i3);
                                    fieldFromCache = map3.get(strSubstring3);
                                    if (fieldFromCache != null || (fieldFromCache = ParserConfig.getFieldFromCache((strSubstring = name.substring(2)), map3)) == null) {
                                        strSubstring = strSubstring3;
                                    }
                                } else {
                                    if (cCharAt3 == 'f') {
                                        strSubstring = name.substring(2);
                                    } else {
                                        strSubstring = name.substring(2);
                                        fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                        if (fieldFromCache == null) {
                                        }
                                        koltinConstructorParameters = strArr2;
                                        sArr = sArr3;
                                        parameterAnnotations = annotationArr2;
                                    }
                                    map4 = map;
                                }
                                if (isJSONTypeIgnore(cls3, strSubstring)) {
                                    map4 = map;
                                } else {
                                    if (fieldFromCache == null) {
                                        fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                    }
                                    if (fieldFromCache == null) {
                                        fieldFromCache = ParserConfig.getFieldFromCache(name, map3);
                                    }
                                    if (fieldFromCache != null) {
                                        jSONField2 = (JSONField) getAnnotation(fieldFromCache, cls2);
                                        if (jSONField2 != null) {
                                            map4 = map;
                                        } else if (jSONField2.serialize()) {
                                            iOrdinal = jSONField2.ordinal();
                                            iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                            iOf2 = Feature.of(jSONField2.parseFeatures());
                                            if (jSONField2.name().length() != 0) {
                                                strSubstring = jSONField2.name();
                                                if (map != null) {
                                                    map4 = map;
                                                    strSubstring = map4.get(strSubstring);
                                                    if (strSubstring == null) {
                                                    }
                                                } else {
                                                    map4 = map;
                                                }
                                                if (jSONField2.label().length() != 0) {
                                                    strLabel = jSONField2.label();
                                                }
                                            } else {
                                                map4 = map;
                                                if (jSONField2.label().length() != 0) {
                                                    strLabel = jSONField2.label();
                                                }
                                            }
                                        } else {
                                            map4 = map;
                                        }
                                        jSONField = jSONField2;
                                    } else {
                                        map4 = map;
                                        jSONField = null;
                                    }
                                    if (map4 != null || (strSubstring = map4.get(strSubstring)) != null) {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                        if (propertyNamingStrategy != null) {
                                            strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                        }
                                        str = strSubstring;
                                        if (!linkedHashMap.containsKey(str)) {
                                            linkedHashMap.put(str, new FieldInfo(str, method3, fieldFromCache, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField, strLabel));
                                        }
                                    }
                                }
                                koltinConstructorParameters = strArr2;
                                sArr = sArr3;
                                parameterAnnotations = annotationArr2;
                            }
                            fieldFromCache = null;
                            if (isJSONTypeIgnore(cls3, strSubstring)) {
                                if (fieldFromCache == null) {
                                    fieldFromCache = ParserConfig.getFieldFromCache(strSubstring, map3);
                                }
                                if (fieldFromCache == null) {
                                    fieldFromCache = ParserConfig.getFieldFromCache(name, map3);
                                }
                                if (fieldFromCache != null) {
                                    jSONField2 = (JSONField) getAnnotation(fieldFromCache, cls2);
                                    if (jSONField2 != null) {
                                        map4 = map;
                                    } else if (jSONField2.serialize()) {
                                        map4 = map;
                                    } else {
                                        iOrdinal = jSONField2.ordinal();
                                        iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                        iOf2 = Feature.of(jSONField2.parseFeatures());
                                        if (jSONField2.name().length() != 0) {
                                            strSubstring = jSONField2.name();
                                            if (map != null) {
                                                map4 = map;
                                                strSubstring = map4.get(strSubstring);
                                                if (strSubstring == null) {
                                                }
                                            } else {
                                                map4 = map;
                                            }
                                            if (jSONField2.label().length() != 0) {
                                                strLabel = jSONField2.label();
                                            }
                                        } else {
                                            map4 = map;
                                            if (jSONField2.label().length() != 0) {
                                                strLabel = jSONField2.label();
                                            }
                                        }
                                    }
                                    jSONField = jSONField2;
                                } else {
                                    map4 = map;
                                    jSONField = null;
                                }
                                if (map4 != null) {
                                }
                                propertyNamingStrategy2 = propertyNamingStrategy;
                                if (propertyNamingStrategy != null) {
                                    strSubstring = propertyNamingStrategy2.translate(strSubstring);
                                }
                                str = strSubstring;
                                if (!linkedHashMap.containsKey(str)) {
                                    linkedHashMap.put(str, new FieldInfo(str, method3, fieldFromCache, cls3, null, iOrdinal, iOf, iOf2, jSONField4, jSONField, strLabel));
                                }
                            } else {
                                map4 = map;
                            }
                            koltinConstructorParameters = strArr2;
                            sArr = sArr3;
                            parameterAnnotations = annotationArr2;
                        } else {
                            map4 = map;
                            map3 = map2;
                        }
                        propertyNamingStrategy2 = propertyNamingStrategy;
                        koltinConstructorParameters = strArr2;
                        sArr = sArr3;
                        parameterAnnotations = annotationArr2;
                    }
                }
            }
            declaredConstructors = declaredConstructors;
            i11++;
            Map<String, String> map9 = map4;
            map5 = map3;
            map4 = map9;
            methods = methodArr2;
            length = length;
        }
        computeFields(cls3, map4, propertyNamingStrategy2, linkedHashMap, cls3.getFields());
        return getFieldInfos(cls3, z10, linkedHashMap);
    }

    private static Type getCollectionItemType(Class<?> cls) {
        return cls.getName().startsWith("java.") ? Object.class : getCollectionItemType(getCollectionSuperType(cls));
    }

    private static Type getCollectionItemType(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (rawType == Collection.class) {
            return getWildcardTypeUpperBounds(actualTypeArguments[0]);
        }
        Class cls = (Class) rawType;
        Map<TypeVariable, Type> mapCreateActualTypeMap = createActualTypeMap(cls.getTypeParameters(), actualTypeArguments);
        Type collectionSuperType = getCollectionSuperType(cls);
        if (collectionSuperType instanceof ParameterizedType) {
            Class<?> rawClass = getRawClass(collectionSuperType);
            Type[] actualTypeArguments2 = ((ParameterizedType) collectionSuperType).getActualTypeArguments();
            if (actualTypeArguments2.length > 0) {
                return getCollectionItemType(makeParameterizedType(rawClass, actualTypeArguments2, mapCreateActualTypeMap));
            }
            return getCollectionItemType(rawClass);
        }
        return getCollectionItemType((Class<?>) collectionSuperType);
    }

    public static Annotation[][] getParameterAnnotations(Constructor constructor) {
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type mixInAnnotations = JSON.getMixInAnnotations(constructor.getDeclaringClass());
        Constructor constructor2 = null;
        Class cls = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (cls != null) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ArrayList arrayList = new ArrayList(2);
            for (Class<?> enclosingClass = cls.getEnclosingClass(); enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
                arrayList.add(enclosingClass);
            }
            int size = arrayList.size();
            for (Class superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                try {
                    if (size != 0) {
                        Class<?>[] clsArr = new Class[parameterTypes.length + size];
                        System.arraycopy(parameterTypes, 0, clsArr, size, parameterTypes.length);
                        for (int i3 = size; i3 > 0; i3--) {
                            int i10 = i3 - 1;
                            clsArr[i10] = (Class) arrayList.get(i10);
                        }
                        declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    } else {
                        declaredConstructor = cls.getDeclaredConstructor(parameterTypes);
                    }
                    constructor2 = declaredConstructor;
                    break;
                } catch (NoSuchMethodException unused) {
                    size--;
                }
            }
            if (constructor2 != null && (parameterAnnotations = constructor2.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static <A extends Annotation> A getAnnotation(Field field, Class<A> cls) {
        A a2;
        A a10 = (A) field.getAnnotation(cls);
        Type mixInAnnotations = JSON.getMixInAnnotations(field.getDeclaringClass());
        Field declaredField = null;
        Class superclass = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (superclass != null) {
            String name = field.getName();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredField = superclass.getDeclaredField(name);
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null && (a2 = (A) declaredField.getAnnotation(cls)) != null) {
                return a2;
            }
        }
        return a10;
    }

    public static <A extends Annotation> A getAnnotation(Method method, Class<A> cls) {
        A a2;
        A a10 = (A) method.getAnnotation(cls);
        Type mixInAnnotations = JSON.getMixInAnnotations(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = mixInAnnotations instanceof Class ? (Class) mixInAnnotations : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (a2 = (A) declaredMethod.getAnnotation(cls)) != null) {
                return a2;
            }
        }
        return a10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj, Type type, ParserConfig parserConfig) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) cast(obj, (Class) type, parserConfig);
        }
        if (type instanceof ParameterizedType) {
            return (T) cast(obj, (ParameterizedType) type, parserConfig);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || TmpConstant.GROUP_ROLE_UNKNOWN.equals(str) || "NULL".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException(d.j("can not cast to : ", type));
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r9v14, types: [T, java.util.Map$Entry] */
    public static <T> T cast(Object obj, ParameterizedType parameterizedType, ParserConfig parserConfig) {
        Object objCast;
        T t3;
        Object objCast2;
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ?? r10 = (T) new ArrayList(list.size());
                for (Object obj2 : list) {
                    if (type instanceof Class) {
                        if (obj2 != null && obj2.getClass() == JSONObject.class) {
                            objCast = ((JSONObject) obj2).toJavaObject((Class) type, parserConfig, 0);
                        } else {
                            objCast = cast(obj2, (Class<Object>) type, parserConfig);
                        }
                    } else {
                        objCast = cast(obj2, type, parserConfig);
                    }
                    r10.add(objCast);
                }
                return r10;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                if (rawType != Set.class && rawType != HashSet.class) {
                    if (rawType == TreeSet.class) {
                        t3 = (T) new TreeSet();
                    } else {
                        t3 = (T) new ArrayList();
                    }
                } else {
                    t3 = (T) new HashSet();
                }
                for (T t8 : (Iterable) obj) {
                    if (type2 instanceof Class) {
                        if (t8 != null && t8.getClass() == JSONObject.class) {
                            objCast2 = ((JSONObject) t8).toJavaObject((Class) type2, parserConfig, 0);
                        } else {
                            objCast2 = cast((Object) t8, (Class<Object>) type2, parserConfig);
                        }
                    } else {
                        objCast2 = cast(t8, type2, parserConfig);
                    }
                    ((Collection) t3).add(objCast2);
                }
                return t3;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r11 = (T) new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    r11.put(cast(entry.getKey(), type3, parserConfig), cast(entry.getValue(), type4, parserConfig));
                }
                return r11;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) cast(obj, rawType, parserConfig);
        }
        if (rawType == Map.Entry.class && (obj instanceof Map)) {
            Map map = (Map) obj;
            if (map.size() == 1) {
                ?? r12 = (T) ((Map.Entry) map.entrySet().iterator().next());
                Object value = r12.getValue();
                if (actualTypeArguments.length == 2 && (value instanceof Map)) {
                    r12.setValue(cast(value, actualTypeArguments[1], parserConfig));
                }
                return r12;
            }
        }
        if (rawType instanceof Class) {
            if (parserConfig == null) {
                parserConfig = ParserConfig.global;
            }
            ObjectDeserializer deserializer = parserConfig.getDeserializer(rawType);
            if (deserializer != null) {
                return (T) deserializer.deserialze(new DefaultJSONParser(JSON.toJSONString(obj), parserConfig), parameterizedType, null);
            }
        }
        throw new JSONException("can not cast to : " + parameterizedType);
    }
}
