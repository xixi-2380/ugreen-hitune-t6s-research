package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class PlatformDependent0 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long ADDRESS_FIELD_OFFSET;
    private static final Method ALLOCATE_ARRAY_METHOD;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final Constructor<?> DIRECT_BUFFER_CONSTRUCTOR;
    private static final Throwable EXPLICIT_NO_UNSAFE_CAUSE;
    static final int HASH_CODE_ASCII_SEED = -1028477387;
    static final int HASH_CODE_C1 = -862048943;
    static final int HASH_CODE_C2 = 461845907;
    private static final Object INTERNAL_UNSAFE;
    private static final boolean IS_ANDROID;
    private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    private static final int JAVA_VERSION;
    private static final boolean UNALIGNED;
    static final Unsafe UNSAFE;
    private static final long UNSAFE_COPY_THRESHOLD = 1048576;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final InternalLogger logger;

    static {
        final ByteBuffer byteBufferAllocateDirect;
        final Unsafe unsafe;
        Field field;
        long jAllocateMemory;
        Constructor<?> constructor;
        boolean zMatches;
        Object obj;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) PlatformDependent0.class);
        logger = internalLoggerFactory;
        Throwable thExplicitNoUnsafeCause0 = explicitNoUnsafeCause0();
        EXPLICIT_NO_UNSAFE_CAUSE = thExplicitNoUnsafeCause0;
        JAVA_VERSION = javaVersion0();
        IS_ANDROID = isAndroid0();
        IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE = explicitTryReflectionSetAccessible0();
        Method method = null;
        if (thExplicitNoUnsafeCause0 != null) {
            byteBufferAllocateDirect = null;
            unsafe = null;
            field = null;
        } else {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    try {
                        Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                        Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredField, false);
                        return thTrySetAccessible != null ? thTrySetAccessible : declaredField.get(null);
                    } catch (IllegalAccessException | NoClassDefFoundError | NoSuchFieldException | SecurityException e10) {
                        return e10;
                    }
                }
            });
            if (objDoPrivileged instanceof Throwable) {
                thExplicitNoUnsafeCause0 = (Throwable) objDoPrivileged;
                internalLoggerFactory.debug("sun.misc.Unsafe.theUnsafe: unavailable", thExplicitNoUnsafeCause0);
                unsafe = null;
            } else {
                unsafe = (Unsafe) objDoPrivileged;
                internalLoggerFactory.debug("sun.misc.Unsafe.theUnsafe: available");
            }
            if (unsafe != null) {
                Object objDoPrivileged2 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.2
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Class<?> cls = unsafe.getClass();
                            Class cls2 = Long.TYPE;
                            cls.getDeclaredMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                            return null;
                        } catch (NoSuchMethodException | SecurityException e10) {
                            return e10;
                        }
                    }
                });
                if (objDoPrivileged2 == null) {
                    internalLoggerFactory.debug("sun.misc.Unsafe.copyMemory: available");
                } else {
                    thExplicitNoUnsafeCause0 = (Throwable) objDoPrivileged2;
                    internalLoggerFactory.debug("sun.misc.Unsafe.copyMemory: unavailable", thExplicitNoUnsafeCause0);
                    unsafe = null;
                }
            }
            if (unsafe != null) {
                Object objDoPrivileged3 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.3
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Field declaredField = Buffer.class.getDeclaredField("address");
                            if (unsafe.getLong(byteBufferAllocateDirect, unsafe.objectFieldOffset(declaredField)) == 0) {
                                return null;
                            }
                            return declaredField;
                        } catch (NoSuchFieldException | SecurityException e10) {
                            return e10;
                        }
                    }
                });
                if (objDoPrivileged3 instanceof Field) {
                    field = (Field) objDoPrivileged3;
                    internalLoggerFactory.debug("java.nio.Buffer.address: available");
                } else {
                    Throwable th = (Throwable) objDoPrivileged3;
                    internalLoggerFactory.debug("java.nio.Buffer.address: unavailable", th);
                    unsafe = null;
                    thExplicitNoUnsafeCause0 = th;
                    field = null;
                }
            } else {
                field = null;
            }
            if (unsafe != null) {
                long jArrayIndexScale = unsafe.arrayIndexScale(byte[].class);
                if (jArrayIndexScale != 1) {
                    internalLoggerFactory.debug("unsafe.arrayIndexScale is {} (expected: 1). Not using unsafe.", Long.valueOf(jArrayIndexScale));
                    thExplicitNoUnsafeCause0 = new UnsupportedOperationException("Unexpected unsafe.arrayIndexScale");
                    unsafe = null;
                }
            }
        }
        UNSAFE_UNAVAILABILITY_CAUSE = thExplicitNoUnsafeCause0;
        UNSAFE = unsafe;
        if (unsafe == null) {
            ADDRESS_FIELD_OFFSET = -1L;
            BYTE_ARRAY_BASE_OFFSET = -1L;
            UNALIGNED = false;
            DIRECT_BUFFER_CONSTRUCTOR = null;
            ALLOCATE_ARRAY_METHOD = null;
        } else {
            try {
                Object objDoPrivileged4 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.4
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Constructor<?> declaredConstructor = byteBufferAllocateDirect.getClass().getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredConstructor, true);
                            return thTrySetAccessible != null ? thTrySetAccessible : declaredConstructor;
                        } catch (NoSuchMethodException | SecurityException e10) {
                            return e10;
                        }
                    }
                });
                if (objDoPrivileged4 instanceof Constructor) {
                    jAllocateMemory = unsafe.allocateMemory(1L);
                    try {
                        ((Constructor) objDoPrivileged4).newInstance(Long.valueOf(jAllocateMemory), 1);
                        constructor = (Constructor) objDoPrivileged4;
                        internalLoggerFactory.debug("direct buffer constructor: available");
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        constructor = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (jAllocateMemory != -1) {
                            UNSAFE.freeMemory(jAllocateMemory);
                        }
                        throw th;
                    }
                } else {
                    internalLoggerFactory.debug("direct buffer constructor: unavailable", (Throwable) objDoPrivileged4);
                    constructor = null;
                    jAllocateMemory = -1;
                }
                if (jAllocateMemory != -1) {
                    UNSAFE.freeMemory(jAllocateMemory);
                }
                DIRECT_BUFFER_CONSTRUCTOR = constructor;
                ADDRESS_FIELD_OFFSET = objectFieldOffset(field);
                BYTE_ARRAY_BASE_OFFSET = UNSAFE.arrayBaseOffset(byte[].class);
                Object objDoPrivileged5 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.5
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Method declaredMethod = Class.forName("java.nio.Bits", false, PlatformDependent0.getSystemClassLoader()).getDeclaredMethod("unaligned", null);
                            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredMethod, true);
                            return thTrySetAccessible != null ? thTrySetAccessible : declaredMethod.invoke(null, null);
                        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | SecurityException | InvocationTargetException e10) {
                            return e10;
                        }
                    }
                });
                if (objDoPrivileged5 instanceof Boolean) {
                    Boolean bool = (Boolean) objDoPrivileged5;
                    zMatches = bool.booleanValue();
                    logger.debug("java.nio.Bits.unaligned: available, {}", bool);
                } else {
                    zMatches = SystemPropertyUtil.get("os.arch", "").matches("^(i[3-6]86|x86(_64)?|x64|amd64)$");
                    logger.debug("java.nio.Bits.unaligned: unavailable {}", Boolean.valueOf(zMatches), (Throwable) objDoPrivileged5);
                }
                UNALIGNED = zMatches;
                if (javaVersion() >= 9) {
                    final Object objDoPrivileged6 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.6
                        @Override // java.security.PrivilegedAction
                        public Object run() {
                            try {
                                return PlatformDependent0.getClassLoader(PlatformDependent0.class).loadClass("jdk.internal.misc.Unsafe").getDeclaredMethod("getUnsafe", null).invoke(null, null);
                            } catch (Throwable th3) {
                                return th3;
                            }
                        }
                    });
                    if (objDoPrivileged6 instanceof Throwable) {
                        obj = null;
                    } else {
                        Object e10 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.7
                            @Override // java.security.PrivilegedAction
                            public Object run() {
                                try {
                                    return objDoPrivileged6.getClass().getDeclaredMethod("allocateUninitializedArray", Class.class, Integer.TYPE);
                                } catch (NoSuchMethodException | SecurityException e11) {
                                    return e11;
                                }
                            }
                        });
                        if (e10 instanceof Method) {
                            try {
                                Method method2 = (Method) e10;
                                obj = objDoPrivileged6;
                                objDoPrivileged6 = e10;
                                method = method2;
                            } catch (IllegalAccessException e11) {
                                e10 = e11;
                                Object obj2 = e10;
                                obj = objDoPrivileged6;
                                objDoPrivileged6 = obj2;
                            } catch (InvocationTargetException e12) {
                                e10 = e12;
                                Object obj3 = e10;
                                obj = objDoPrivileged6;
                                objDoPrivileged6 = obj3;
                            }
                        } else {
                            Object obj4 = e10;
                            obj = objDoPrivileged6;
                            objDoPrivileged6 = obj4;
                        }
                    }
                    if (objDoPrivileged6 instanceof Throwable) {
                        logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable", (Throwable) objDoPrivileged6);
                    } else {
                        logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): available");
                    }
                } else {
                    logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable prior to Java9");
                    obj = null;
                }
                ALLOCATE_ARRAY_METHOD = method;
                method = obj;
            } catch (Throwable th3) {
                th = th3;
                jAllocateMemory = -1;
            }
        }
        INTERNAL_UNSAFE = method;
        logger.debug("java.nio.DirectByteBuffer.<init>(long, int): {}", DIRECT_BUFFER_CONSTRUCTOR != null ? "available" : "unavailable");
    }

    private PlatformDependent0() {
    }

    public static int addressSize() {
        return UNSAFE.addressSize();
    }

    public static ByteBuffer allocateDirectNoCleaner(int i3) {
        return newDirectBuffer(UNSAFE.allocateMemory(i3), i3);
    }

    public static long allocateMemory(long j) {
        return UNSAFE.allocateMemory(j);
    }

    public static byte[] allocateUninitializedArray(int i3) {
        try {
            return (byte[]) ALLOCATE_ARRAY_METHOD.invoke(INTERNAL_UNSAFE, Byte.TYPE, Integer.valueOf(i3));
        } catch (IllegalAccessException e10) {
            throw new Error(e10);
        } catch (InvocationTargetException e11) {
            throw new Error(e11);
        }
    }

    public static long byteArrayBaseOffset() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    public static void copyMemory(long j, long j2, long j3) {
        long j9 = j;
        long j10 = j2;
        while (j3 > 0) {
            long jMin = Math.min(j3, 1048576L);
            UNSAFE.copyMemory(j9, j10, jMin);
            j3 -= jMin;
            j9 += jMin;
            j10 += jMin;
        }
    }

    public static long directBufferAddress(ByteBuffer byteBuffer) {
        return getLong(byteBuffer, ADDRESS_FIELD_OFFSET);
    }

    public static boolean equals(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        if (i11 <= 0) {
            return true;
        }
        long j = BYTE_ARRAY_BASE_OFFSET;
        long j2 = ((long) i3) + j;
        long j3 = j + ((long) i10);
        int i12 = i11 & 7;
        long j9 = ((long) i12) + j2;
        long j10 = i11;
        long j11 = (j3 - 8) + j10;
        long j12 = (j2 - 8) + j10;
        long j13 = j11;
        while (j12 >= j9) {
            Unsafe unsafe = UNSAFE;
            if (unsafe.getLong(bArr, j12) != unsafe.getLong(bArr2, j13)) {
                return false;
            }
            j12 -= 8;
            j13 -= 8;
        }
        if (i12 >= 4) {
            i12 -= 4;
            Unsafe unsafe2 = UNSAFE;
            long j14 = i12;
            if (unsafe2.getInt(bArr, j2 + j14) != unsafe2.getInt(bArr2, j14 + j3)) {
                return false;
            }
        }
        if (i12 < 2) {
            return bArr[i3] == bArr2[i10];
        }
        Unsafe unsafe3 = UNSAFE;
        return unsafe3.getChar(bArr, j2) == unsafe3.getChar(bArr2, j3) && (i12 == 2 || bArr[i3 + 2] == bArr2[i10 + 2]);
    }

    public static int equalsConstantTime(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        long j = BYTE_ARRAY_BASE_OFFSET;
        long j2 = ((long) i3) + j;
        long j3 = j + ((long) i10);
        int i12 = i11 & 7;
        long j9 = ((long) i12) + j2;
        long j10 = i11;
        long j11 = (j2 - 8) + j10;
        long j12 = (j3 - 8) + j10;
        long j13 = 0;
        while (j11 >= j9) {
            Unsafe unsafe = UNSAFE;
            j13 |= unsafe.getLong(bArr, j11) ^ unsafe.getLong(bArr2, j12);
            j11 -= 8;
            j12 -= 8;
        }
        switch (i12) {
            case 1:
                Unsafe unsafe2 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe2.getByte(bArr, j2) ^ unsafe2.getByte(bArr2, j3))) | j13, 0L);
            case 2:
                Unsafe unsafe3 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe3.getChar(bArr, j2) ^ unsafe3.getChar(bArr2, j3))) | j13, 0L);
            case 3:
                Unsafe unsafe4 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe4.getByte(bArr, j2) ^ unsafe4.getByte(bArr2, j3))) | ((long) (unsafe4.getChar(bArr, j2 + 1) ^ unsafe4.getChar(bArr2, 1 + j3))) | j13, 0L);
            case 4:
                Unsafe unsafe5 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe5.getInt(bArr, j2) ^ unsafe5.getInt(bArr2, j3))) | j13, 0L);
            case 5:
                Unsafe unsafe6 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe6.getByte(bArr, j2) ^ unsafe6.getByte(bArr2, j3))) | ((long) (unsafe6.getInt(bArr, j2 + 1) ^ unsafe6.getInt(bArr2, 1 + j3))) | j13, 0L);
            case 6:
                Unsafe unsafe7 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe7.getChar(bArr, j2) ^ unsafe7.getChar(bArr2, j3))) | ((long) (unsafe7.getInt(bArr2, 2 + j3) ^ unsafe7.getInt(bArr, j2 + 2))) | j13, 0L);
            case 7:
                Unsafe unsafe8 = UNSAFE;
                return ConstantTimeUtils.equalsConstantTime(((long) (unsafe8.getByte(bArr, j2) ^ unsafe8.getByte(bArr2, j3))) | ((long) (unsafe8.getChar(bArr, j2 + 1) ^ unsafe8.getChar(bArr2, 1 + j3))) | ((long) (unsafe8.getInt(bArr, j2 + 3) ^ unsafe8.getInt(bArr2, 3 + j3))) | j13, 0L);
            default:
                return ConstantTimeUtils.equalsConstantTime(j13, 0L);
        }
    }

    private static Throwable explicitNoUnsafeCause0() {
        boolean z10 = SystemPropertyUtil.getBoolean("io.netty.noUnsafe", false);
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.noUnsafe: {}", Boolean.valueOf(z10));
        if (z10) {
            internalLogger.debug("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
        }
        String str = SystemPropertyUtil.contains("io.netty.tryUnsafe") ? "io.netty.tryUnsafe" : "org.jboss.netty.tryUnsafe";
        if (SystemPropertyUtil.getBoolean(str, true)) {
            return null;
        }
        String str2 = "sun.misc.Unsafe: unavailable (" + str + ")";
        internalLogger.debug(str2);
        return new UnsupportedOperationException(str2);
    }

    private static boolean explicitTryReflectionSetAccessible0() {
        return SystemPropertyUtil.getBoolean("io.netty.tryReflectionSetAccessible", javaVersion() < 9);
    }

    public static void freeMemory(long j) {
        UNSAFE.freeMemory(j);
    }

    public static byte getByte(long j) {
        return UNSAFE.getByte(j);
    }

    public static ClassLoader getClassLoader(final Class<?> cls) {
        return System.getSecurityManager() == null ? cls.getClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return cls.getClassLoader();
            }
        });
    }

    public static ClassLoader getContextClassLoader() {
        return System.getSecurityManager() == null ? Thread.currentThread().getContextClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return Thread.currentThread().getContextClassLoader();
            }
        });
    }

    public static int getInt(Object obj, long j) {
        return UNSAFE.getInt(obj, j);
    }

    private static long getLong(Object obj, long j) {
        return UNSAFE.getLong(obj, j);
    }

    public static Object getObject(Object obj, long j) {
        return UNSAFE.getObject(obj, j);
    }

    public static short getShort(long j) {
        return UNSAFE.getShort(j);
    }

    public static ClassLoader getSystemClassLoader() {
        return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return ClassLoader.getSystemClassLoader();
            }
        });
    }

    public static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    public static boolean hasAllocateArrayMethod() {
        return ALLOCATE_ARRAY_METHOD != null;
    }

    public static boolean hasDirectBufferNoCleanerConstructor() {
        return DIRECT_BUFFER_CONSTRUCTOR != null;
    }

    public static boolean hasUnsafe() {
        return UNSAFE != null;
    }

    public static int hashCodeAscii(byte[] bArr, int i3, int i10) {
        int iHashCodeAsciiSanitize;
        int iHashCodeAsciiSanitize2;
        long j = BYTE_ARRAY_BASE_OFFSET + ((long) i3);
        int i11 = i10 & 7;
        long j2 = ((long) i11) + j;
        int iHashCodeAsciiCompute = HASH_CODE_ASCII_SEED;
        for (long j3 = (j - 8) + ((long) i10); j3 >= j2; j3 -= 8) {
            iHashCodeAsciiCompute = hashCodeAsciiCompute(UNSAFE.getLong(bArr, j3), iHashCodeAsciiCompute);
        }
        switch (i11) {
            case 1:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * HASH_CODE_C1;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(UNSAFE.getByte(bArr, j));
                break;
            case 2:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * HASH_CODE_C1;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(UNSAFE.getShort(bArr, j));
                break;
            case 3:
                int i12 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe = UNSAFE;
                iHashCodeAsciiSanitize = (i12 + hashCodeAsciiSanitize(unsafe.getByte(bArr, j))) * HASH_CODE_C2;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(unsafe.getShort(bArr, j + 1));
                break;
            case 4:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * HASH_CODE_C1;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(UNSAFE.getInt(bArr, j));
                break;
            case 5:
                int i13 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe2 = UNSAFE;
                iHashCodeAsciiSanitize = (i13 + hashCodeAsciiSanitize(unsafe2.getByte(bArr, j))) * HASH_CODE_C2;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(unsafe2.getInt(bArr, j + 1));
                break;
            case 6:
                int i14 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe3 = UNSAFE;
                iHashCodeAsciiSanitize = (i14 + hashCodeAsciiSanitize(unsafe3.getShort(bArr, j))) * HASH_CODE_C2;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(unsafe3.getInt(bArr, j + 2));
                break;
            case 7:
                int i15 = iHashCodeAsciiCompute * HASH_CODE_C1;
                Unsafe unsafe4 = UNSAFE;
                iHashCodeAsciiSanitize = (((i15 + hashCodeAsciiSanitize(unsafe4.getByte(bArr, j))) * HASH_CODE_C2) + hashCodeAsciiSanitize(unsafe4.getShort(bArr, 1 + j))) * HASH_CODE_C1;
                iHashCodeAsciiSanitize2 = hashCodeAsciiSanitize(unsafe4.getInt(bArr, j + 3));
                break;
            default:
                return iHashCodeAsciiCompute;
        }
        return iHashCodeAsciiSanitize + iHashCodeAsciiSanitize2;
    }

    public static int hashCodeAsciiCompute(long j, int i3) {
        return (hashCodeAsciiSanitize((int) j) * HASH_CODE_C2) + (i3 * HASH_CODE_C1) + ((int) ((j & 2242545357458243584L) >>> 32));
    }

    public static int hashCodeAsciiSanitize(byte b10) {
        return b10 & 31;
    }

    public static boolean isAndroid() {
        return IS_ANDROID;
    }

    private static boolean isAndroid0() {
        boolean zEquals = "Dalvik".equals(SystemPropertyUtil.get("java.vm.name"));
        if (zEquals) {
            logger.debug("Platform: Android");
        }
        return zEquals;
    }

    public static boolean isExplicitNoUnsafe() {
        return EXPLICIT_NO_UNSAFE_CAUSE == null;
    }

    public static boolean isExplicitTryReflectionSetAccessible() {
        return IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    }

    public static boolean isUnaligned() {
        return UNALIGNED;
    }

    public static boolean isZero(byte[] bArr, int i3, int i10) {
        if (i10 <= 0) {
            return true;
        }
        long j = BYTE_ARRAY_BASE_OFFSET + ((long) i3);
        int i11 = i10 & 7;
        long j2 = ((long) i11) + j;
        for (long j3 = (j - 8) + ((long) i10); j3 >= j2; j3 -= 8) {
            if (UNSAFE.getLong(bArr, j3) != 0) {
                return false;
            }
        }
        if (i11 >= 4) {
            i11 -= 4;
            if (UNSAFE.getInt(bArr, ((long) i11) + j) != 0) {
                return false;
            }
        }
        if (i11 >= 2) {
            return UNSAFE.getChar(bArr, j) == 0 && (i11 == 2 || bArr[i3 + 2] == 0);
        }
        return bArr[i3] == 0;
    }

    public static int javaVersion() {
        return JAVA_VERSION;
    }

    private static int javaVersion0() {
        int iMajorVersionFromJavaSpecificationVersion = isAndroid0() ? 6 : majorVersionFromJavaSpecificationVersion();
        logger.debug("Java version: {}", Integer.valueOf(iMajorVersionFromJavaSpecificationVersion));
        return iMajorVersionFromJavaSpecificationVersion;
    }

    public static int majorVersion(String str) {
        String[] strArrSplit = str.split("\\.");
        int[] iArr = new int[strArrSplit.length];
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            iArr[i3] = Integer.parseInt(strArrSplit[i3]);
        }
        int i10 = iArr[0];
        return i10 == 1 ? iArr[1] : i10;
    }

    public static int majorVersionFromJavaSpecificationVersion() {
        return majorVersion(SystemPropertyUtil.get("java.specification.version", "1.6"));
    }

    public static ByteBuffer newDirectBuffer(long j, int i3) {
        ObjectUtil.checkPositiveOrZero(i3, "capacity");
        try {
            return (ByteBuffer) DIRECT_BUFFER_CONSTRUCTOR.newInstance(Long.valueOf(j), Integer.valueOf(i3));
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw th;
            }
            throw new Error(th);
        }
    }

    public static long objectFieldOffset(Field field) {
        return UNSAFE.objectFieldOffset(field);
    }

    public static void putByte(long j, byte b10) {
        UNSAFE.putByte(j, b10);
    }

    public static void putInt(long j, int i3) {
        UNSAFE.putInt(j, i3);
    }

    public static void putLong(long j, long j2) {
        UNSAFE.putLong(j, j2);
    }

    public static void putShort(long j, short s10) {
        UNSAFE.putShort(j, s10);
    }

    public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i3) {
        return newDirectBuffer(UNSAFE.reallocateMemory(directBufferAddress(byteBuffer), i3), i3);
    }

    public static long reallocateMemory(long j, long j2) {
        return UNSAFE.reallocateMemory(j, j2);
    }

    public static void setMemory(long j, long j2, byte b10) {
        UNSAFE.setMemory(j, j2, b10);
    }

    public static void throwException(Throwable th) {
        UNSAFE.throwException((Throwable) ObjectUtil.checkNotNull(th, "cause"));
    }

    public static boolean unalignedAccess() {
        return UNALIGNED;
    }

    public static byte getByte(byte[] bArr, int i3) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3));
    }

    public static int getInt(long j) {
        return UNSAFE.getInt(j);
    }

    public static long getLong(long j) {
        return UNSAFE.getLong(j);
    }

    public static short getShort(byte[] bArr, int i3) {
        return UNSAFE.getShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3));
    }

    public static int hashCodeAsciiSanitize(int i3) {
        return i3 & 522133279;
    }

    public static void putByte(byte[] bArr, int i3, byte b10) {
        UNSAFE.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), b10);
    }

    public static void putInt(byte[] bArr, int i3, int i10) {
        UNSAFE.putInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), i10);
    }

    public static void putLong(byte[] bArr, int i3, long j) {
        UNSAFE.putLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), j);
    }

    public static void putShort(byte[] bArr, int i3, short s10) {
        UNSAFE.putShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), s10);
    }

    public static void setMemory(Object obj, long j, long j2, byte b10) {
        UNSAFE.setMemory(obj, j, j2, b10);
    }

    public static void copyMemory(Object obj, long j, Object obj2, long j2, long j3) {
        long j9 = j;
        long j10 = j2;
        long j11 = j3;
        while (j11 > 0) {
            long jMin = Math.min(j11, 1048576L);
            UNSAFE.copyMemory(obj, j9, obj2, j10, jMin);
            j11 -= jMin;
            j9 += jMin;
            j10 += jMin;
        }
    }

    public static int getInt(byte[] bArr, int i3) {
        return UNSAFE.getInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3));
    }

    public static long getLong(byte[] bArr, int i3) {
        return UNSAFE.getLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3));
    }

    public static int hashCodeAsciiSanitize(short s10) {
        return s10 & 7967;
    }
}
