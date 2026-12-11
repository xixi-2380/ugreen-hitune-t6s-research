package io.netty.util.internal;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.SpscLinkedAtomicQueue;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Deque;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class PlatformDependent {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_SIZE;
    public static final boolean BIG_ENDIAN_NATIVE_ORDER;
    private static final int BIT_MODE;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final boolean CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    private static final Cleaner CLEANER;
    private static final boolean DIRECT_BUFFER_PREFERRED;
    private static final AtomicLong DIRECT_MEMORY_COUNTER;
    private static final long DIRECT_MEMORY_LIMIT;
    private static final boolean IS_OSX;
    private static final boolean IS_WINDOWS;
    private static final int MAX_ALLOWED_MPSC_CAPACITY = 1073741824;
    private static final long MAX_DIRECT_MEMORY;
    private static final Pattern MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN;
    private static final boolean MAYBE_SUPER_USER;
    private static final int MIN_MAX_MPSC_CAPACITY = 2048;
    private static final int MPSC_CHUNK_SIZE = 1024;
    private static final Cleaner NOOP;
    private static final String NORMALIZED_ARCH;
    private static final String NORMALIZED_OS;
    private static final ThreadLocalRandomProvider RANDOM_PROVIDER;
    private static final File TMPDIR;
    private static final int UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final boolean USE_DIRECT_BUFFER_NO_CLEANER;
    private static final InternalLogger logger;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class AtomicLongCounter extends AtomicLong implements LongCounter {
        private static final long serialVersionUID = 4074772784610639305L;

        private AtomicLongCounter() {
        }

        @Override // io.netty.util.internal.LongCounter
        public void add(long j) {
            addAndGet(j);
        }

        @Override // io.netty.util.internal.LongCounter
        public void decrement() {
            decrementAndGet();
        }

        @Override // io.netty.util.internal.LongCounter
        public void increment() {
            incrementAndGet();
        }

        @Override // io.netty.util.internal.LongCounter
        public long value() {
            return get();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ThreadLocalRandomProvider {
        Random current();
    }

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) PlatformDependent.class);
        logger = internalLoggerFactory;
        MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN = Pattern.compile("\\s*-XX:MaxDirectMemorySize\\s*=\\s*([0-9]+)\\s*([kKmMgG]?)\\s*$");
        IS_WINDOWS = isWindows0();
        IS_OSX = isOsx0();
        CAN_ENABLE_TCP_NODELAY_BY_DEFAULT = !isAndroid();
        Throwable thUnsafeUnavailabilityCause0 = unsafeUnavailabilityCause0();
        UNSAFE_UNAVAILABILITY_CAUSE = thUnsafeUnavailabilityCause0;
        boolean z10 = thUnsafeUnavailabilityCause0 == null && !SystemPropertyUtil.getBoolean("io.netty.noPreferDirect", false);
        DIRECT_BUFFER_PREFERRED = z10;
        MAX_DIRECT_MEMORY = maxDirectMemory0();
        BYTE_ARRAY_BASE_OFFSET = byteArrayBaseOffset0();
        TMPDIR = tmpdir0();
        BIT_MODE = bitMode0();
        NORMALIZED_ARCH = normalizeArch(SystemPropertyUtil.get("os.arch", ""));
        NORMALIZED_OS = normalizeOs(SystemPropertyUtil.get("os.name", ""));
        ADDRESS_SIZE = addressSize0();
        BIG_ENDIAN_NATIVE_ORDER = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        Cleaner cleanerJava6 = new Cleaner() { // from class: io.netty.util.internal.PlatformDependent.1
            @Override // io.netty.util.internal.Cleaner
            public void freeDirectBuffer(ByteBuffer byteBuffer) {
            }
        };
        NOOP = cleanerJava6;
        if (javaVersion() >= 7) {
            RANDOM_PROVIDER = new ThreadLocalRandomProvider() { // from class: io.netty.util.internal.PlatformDependent.2
                @Override // io.netty.util.internal.PlatformDependent.ThreadLocalRandomProvider
                public Random current() {
                    return java.util.concurrent.ThreadLocalRandom.current();
                }
            };
        } else {
            RANDOM_PROVIDER = new ThreadLocalRandomProvider() { // from class: io.netty.util.internal.PlatformDependent.3
                @Override // io.netty.util.internal.PlatformDependent.ThreadLocalRandomProvider
                public Random current() {
                    return ThreadLocalRandom.current();
                }
            };
        }
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-Dio.netty.noPreferDirect: {}", Boolean.valueOf(!z10));
        }
        if (!hasUnsafe() && !isAndroid() && !PlatformDependent0.isExplicitNoUnsafe()) {
            internalLoggerFactory.info("Your platform does not provide complete low-level API for accessing direct buffers reliably. Unless explicitly requested, heap buffer will always be preferred to avoid potential system instability.");
        }
        long jMaxDirectMemory0 = SystemPropertyUtil.getLong("io.netty.maxDirectMemory", -1L);
        if (jMaxDirectMemory0 != 0 && hasUnsafe() && PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
            USE_DIRECT_BUFFER_NO_CLEANER = true;
            if (jMaxDirectMemory0 < 0) {
                jMaxDirectMemory0 = maxDirectMemory0();
                if (jMaxDirectMemory0 <= 0) {
                    DIRECT_MEMORY_COUNTER = null;
                } else {
                    DIRECT_MEMORY_COUNTER = new AtomicLong();
                }
            } else {
                DIRECT_MEMORY_COUNTER = new AtomicLong();
            }
        } else {
            USE_DIRECT_BUFFER_NO_CLEANER = false;
            DIRECT_MEMORY_COUNTER = null;
        }
        DIRECT_MEMORY_LIMIT = jMaxDirectMemory0;
        internalLoggerFactory.debug("-Dio.netty.maxDirectMemory: {} bytes", Long.valueOf(jMaxDirectMemory0));
        int i3 = SystemPropertyUtil.getInt("io.netty.uninitializedArrayAllocationThreshold", 1024);
        if (javaVersion() < 9 || !PlatformDependent0.hasAllocateArrayMethod()) {
            i3 = -1;
        }
        UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD = i3;
        internalLoggerFactory.debug("-Dio.netty.uninitializedArrayAllocationThreshold: {}", Integer.valueOf(i3));
        MAYBE_SUPER_USER = maybeSuperUser0();
        if (isAndroid() || !hasUnsafe()) {
            CLEANER = cleanerJava6;
            return;
        }
        if (javaVersion() >= 9) {
            if (CleanerJava9.isSupported()) {
                cleanerJava6 = new CleanerJava9();
            }
            CLEANER = cleanerJava6;
        } else {
            if (CleanerJava6.isSupported()) {
                cleanerJava6 = new CleanerJava6();
            }
            CLEANER = cleanerJava6;
        }
    }

    private PlatformDependent() {
    }

    public static int addressSize() {
        return ADDRESS_SIZE;
    }

    private static int addressSize0() {
        if (hasUnsafe()) {
            return PlatformDependent0.addressSize();
        }
        return -1;
    }

    public static ByteBuffer allocateDirectNoCleaner(int i3) {
        incrementMemoryCounter(i3);
        try {
            return PlatformDependent0.allocateDirectNoCleaner(i3);
        } catch (Throwable th) {
            decrementMemoryCounter(i3);
            throwException(th);
            return null;
        }
    }

    public static long allocateMemory(long j) {
        return PlatformDependent0.allocateMemory(j);
    }

    public static byte[] allocateUninitializedArray(int i3) {
        int i10 = UNINITIALIZED_ARRAY_ALLOCATION_THRESHOLD;
        return (i10 < 0 || i10 > i3) ? new byte[i3] : PlatformDependent0.allocateUninitializedArray(i3);
    }

    public static int bitMode() {
        return BIT_MODE;
    }

    private static int bitMode0() {
        int i3 = SystemPropertyUtil.getInt("io.netty.bitMode", 0);
        if (i3 > 0) {
            logger.debug("-Dio.netty.bitMode: {}", Integer.valueOf(i3));
            return i3;
        }
        int i10 = SystemPropertyUtil.getInt("sun.arch.data.model", 0);
        if (i10 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (sun.arch.data.model)", Integer.valueOf(i10));
            return i10;
        }
        int i11 = SystemPropertyUtil.getInt("com.ibm.vm.bitmode", 0);
        if (i11 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (com.ibm.vm.bitmode)", Integer.valueOf(i11));
            return i11;
        }
        String str = SystemPropertyUtil.get("os.arch", "");
        Locale locale = Locale.US;
        String strTrim = str.toLowerCase(locale).trim();
        if ("amd64".equals(strTrim) || "x86_64".equals(strTrim)) {
            i11 = 64;
        } else if ("i386".equals(strTrim) || "i486".equals(strTrim) || "i586".equals(strTrim) || "i686".equals(strTrim)) {
            i11 = 32;
        }
        if (i11 > 0) {
            logger.debug("-Dio.netty.bitMode: {} (os.arch: {})", Integer.valueOf(i11), strTrim);
        }
        Matcher matcher = Pattern.compile("([1-9][0-9]+)-?bit").matcher(SystemPropertyUtil.get("java.vm.name", "").toLowerCase(locale));
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 64;
    }

    private static long byteArrayBaseOffset0() {
        if (hasUnsafe()) {
            return PlatformDependent0.byteArrayBaseOffset();
        }
        return -1L;
    }

    public static boolean canEnableTcpNoDelayByDefault() {
        return CAN_ENABLE_TCP_NODELAY_BY_DEFAULT;
    }

    public static void copyMemory(long j, long j2, long j3) {
        PlatformDependent0.copyMemory(j, j2, j3);
    }

    private static void decrementMemoryCounter(int i3) {
        AtomicLong atomicLong = DIRECT_MEMORY_COUNTER;
        if (atomicLong != null) {
            atomicLong.addAndGet(-i3);
        }
    }

    public static ByteBuffer directBuffer(long j, int i3) {
        if (PlatformDependent0.hasDirectBufferNoCleanerConstructor()) {
            return PlatformDependent0.newDirectBuffer(j, i3);
        }
        throw new UnsupportedOperationException("sun.misc.Unsafe or java.nio.DirectByteBuffer.<init>(long, int) not available");
    }

    public static long directBufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent0.directBufferAddress(byteBuffer);
    }

    public static boolean directBufferPreferred() {
        return DIRECT_BUFFER_PREFERRED;
    }

    public static boolean equals(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.equals(bArr, i3, bArr2, i10, i11) : equalsSafe(bArr, i3, bArr2, i10, i11);
    }

    public static int equalsConstantTime(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.equalsConstantTime(bArr, i3, bArr2, i10, i11) : ConstantTimeUtils.equalsConstantTime(bArr, i3, bArr2, i10, i11);
    }

    private static boolean equalsSafe(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        int i12 = i11 + i3;
        while (i3 < i12) {
            if (bArr[i3] != bArr2[i10]) {
                return false;
            }
            i3++;
            i10++;
        }
        return true;
    }

    public static void freeDirectBuffer(ByteBuffer byteBuffer) {
        CLEANER.freeDirectBuffer(byteBuffer);
    }

    public static void freeDirectNoCleaner(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        PlatformDependent0.freeMemory(PlatformDependent0.directBufferAddress(byteBuffer));
        decrementMemoryCounter(iCapacity);
    }

    public static void freeMemory(long j) {
        PlatformDependent0.freeMemory(j);
    }

    public static byte getByte(long j) {
        return PlatformDependent0.getByte(j);
    }

    public static ClassLoader getClassLoader(Class<?> cls) {
        return PlatformDependent0.getClassLoader(cls);
    }

    public static ClassLoader getContextClassLoader() {
        return PlatformDependent0.getContextClassLoader();
    }

    public static int getInt(Object obj, long j) {
        return PlatformDependent0.getInt(obj, j);
    }

    private static int getIntSafe(byte[] bArr, int i3) {
        int i10;
        int i11;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            i10 = (bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
            i11 = bArr[i3 + 3] & 255;
        } else {
            i10 = (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
            i11 = bArr[i3 + 3] << BinaryMemcacheOpcodes.FLUSHQ;
        }
        return i11 | i10;
    }

    public static long getLong(long j) {
        return PlatformDependent0.getLong(j);
    }

    private static long getLongSafe(byte[] bArr, int i3) {
        long j;
        long j2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            j = ((((long) bArr[i3 + 6]) & 255) << 8) | ((((long) bArr[i3 + 1]) & 255) << 48) | (((long) bArr[i3]) << 56) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16);
            j2 = ((long) bArr[i3 + 7]) & 255;
        } else {
            j = ((((long) bArr[i3 + 1]) & 255) << 8) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
            j2 = ((long) bArr[i3 + 7]) << 56;
        }
        return j2 | j;
    }

    public static short getShort(long j) {
        return PlatformDependent0.getShort(j);
    }

    private static short getShortSafe(byte[] bArr, int i3) {
        int i10;
        int i11;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            i10 = bArr[i3] << 8;
            i11 = bArr[i3 + 1] & 255;
        } else {
            i10 = bArr[i3] & 255;
            i11 = bArr[i3 + 1] << 8;
        }
        return (short) (i11 | i10);
    }

    public static ClassLoader getSystemClassLoader() {
        return PlatformDependent0.getSystemClassLoader();
    }

    public static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    public static boolean hasDirectBufferNoCleanerConstructor() {
        return PlatformDependent0.hasDirectBufferNoCleanerConstructor();
    }

    public static boolean hasUnsafe() {
        return UNSAFE_UNAVAILABILITY_CAUSE == null;
    }

    public static int hashCodeAscii(byte[] bArr, int i3, int i10) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.hashCodeAscii(bArr, i3, i10) : hashCodeAsciiSafe(bArr, i3, i10);
    }

    private static int hashCodeAsciiCompute(CharSequence charSequence, int i3, int i10) {
        int iHashCodeAsciiSanitizeInt;
        int iHashCodeAsciiSanitizeInt2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            iHashCodeAsciiSanitizeInt = (hashCodeAsciiSanitizeInt(charSequence, i3 + 4) * 461845907) + (i10 * (-862048943));
            iHashCodeAsciiSanitizeInt2 = hashCodeAsciiSanitizeInt(charSequence, i3);
        } else {
            iHashCodeAsciiSanitizeInt = (hashCodeAsciiSanitizeInt(charSequence, i3) * 461845907) + (i10 * (-862048943));
            iHashCodeAsciiSanitizeInt2 = hashCodeAsciiSanitizeInt(charSequence, i3 + 4);
        }
        return iHashCodeAsciiSanitizeInt + iHashCodeAsciiSanitizeInt2;
    }

    public static int hashCodeAsciiSafe(byte[] bArr, int i3, int i10) {
        int iHashCodeAsciiSanitize;
        int iHashCodeAsciiSanitize2;
        int i11 = i10 & 7;
        int i12 = i3 + i11;
        int iHashCodeAsciiCompute = -1028477387;
        for (int i13 = (i3 - 8) + i10; i13 >= i12; i13 -= 8) {
            iHashCodeAsciiCompute = PlatformDependent0.hashCodeAsciiCompute(getLongSafe(bArr, i13), iHashCodeAsciiCompute);
        }
        switch (i11) {
            case 1:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(bArr[i3]);
                break;
            case 2:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i3));
                break;
            case 3:
                iHashCodeAsciiSanitize = ((iHashCodeAsciiCompute * (-862048943)) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i3])) * 461845907;
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i3 + 1));
                break;
            case 4:
                iHashCodeAsciiSanitize = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i3));
                break;
            case 5:
                iHashCodeAsciiSanitize = ((iHashCodeAsciiCompute * (-862048943)) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i3])) * 461845907;
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i3 + 1));
                break;
            case 6:
                iHashCodeAsciiSanitize = ((iHashCodeAsciiCompute * (-862048943)) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i3))) * 461845907;
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i3 + 2));
                break;
            case 7:
                iHashCodeAsciiSanitize = ((((iHashCodeAsciiCompute * (-862048943)) + PlatformDependent0.hashCodeAsciiSanitize(bArr[i3])) * 461845907) + PlatformDependent0.hashCodeAsciiSanitize(getShortSafe(bArr, i3 + 1))) * (-862048943);
                iHashCodeAsciiSanitize2 = PlatformDependent0.hashCodeAsciiSanitize(getIntSafe(bArr, i3 + 3));
                break;
            default:
                return iHashCodeAsciiCompute;
        }
        return iHashCodeAsciiSanitize + iHashCodeAsciiSanitize2;
    }

    private static int hashCodeAsciiSanitizeByte(char c) {
        return c & 31;
    }

    private static int hashCodeAsciiSanitizeInt(CharSequence charSequence, int i3) {
        int iCharAt;
        int iCharAt2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            iCharAt = (charSequence.charAt(i3 + 3) & 31) | ((charSequence.charAt(i3 + 2) & 31) << 8) | ((charSequence.charAt(i3 + 1) & 31) << 16);
            iCharAt2 = (charSequence.charAt(i3) & 31) << 24;
        } else {
            iCharAt = ((charSequence.charAt(i3 + 3) & 31) << 24) | ((charSequence.charAt(i3 + 2) & 31) << 16) | ((charSequence.charAt(i3 + 1) & 31) << 8);
            iCharAt2 = charSequence.charAt(i3) & 31;
        }
        return iCharAt2 | iCharAt;
    }

    private static int hashCodeAsciiSanitizeShort(CharSequence charSequence, int i3) {
        int iCharAt;
        int iCharAt2;
        if (BIG_ENDIAN_NATIVE_ORDER) {
            iCharAt = charSequence.charAt(i3 + 1) & 31;
            iCharAt2 = (charSequence.charAt(i3) & 31) << 8;
        } else {
            iCharAt = (charSequence.charAt(i3 + 1) & 31) << 8;
            iCharAt2 = charSequence.charAt(i3) & 31;
        }
        return iCharAt2 | iCharAt;
    }

    private static void incrementMemoryCounter(int i3) {
        AtomicLong atomicLong;
        long j;
        long j2;
        if (DIRECT_MEMORY_COUNTER != null) {
            do {
                atomicLong = DIRECT_MEMORY_COUNTER;
                j = atomicLong.get();
                j2 = ((long) i3) + j;
                long j3 = DIRECT_MEMORY_LIMIT;
                if (j2 > j3) {
                    throw new OutOfDirectMemoryError("failed to allocate " + i3 + " byte(s) of direct memory (used: " + j + ", max: " + j3 + ')');
                }
            } while (!atomicLong.compareAndSet(j, j2));
        }
    }

    public static boolean isAndroid() {
        return PlatformDependent0.isAndroid();
    }

    public static boolean isOsx() {
        return IS_OSX;
    }

    private static boolean isOsx0() {
        String strReplaceAll = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
        boolean z10 = strReplaceAll.startsWith("macosx") || strReplaceAll.startsWith("osx");
        if (z10) {
            logger.debug("Platform: MacOS");
        }
        return z10;
    }

    public static boolean isUnaligned() {
        return PlatformDependent0.isUnaligned();
    }

    public static boolean isWindows() {
        return IS_WINDOWS;
    }

    private static boolean isWindows0() {
        boolean zContains = SystemPropertyUtil.get("os.name", "").toLowerCase(Locale.US).contains("win");
        if (zContains) {
            logger.debug("Platform: Windows");
        }
        return zContains;
    }

    public static boolean isZero(byte[] bArr, int i3, int i10) {
        return (hasUnsafe() && PlatformDependent0.unalignedAccess()) ? PlatformDependent0.isZero(bArr, i3, i10) : isZeroSafe(bArr, i3, i10);
    }

    private static boolean isZeroSafe(byte[] bArr, int i3, int i10) {
        int i11 = i10 + i3;
        while (i3 < i11) {
            if (bArr[i3] != 0) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static int javaVersion() {
        return PlatformDependent0.javaVersion();
    }

    public static long maxDirectMemory() {
        return MAX_DIRECT_MEMORY;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if (r0 != 'm') goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long maxDirectMemory0() {
        /*
            r0 = 1
            r1 = 0
            r3 = 0
            java.lang.ClassLoader r4 = getSystemClassLoader()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r5 = "sun.misc.VM"
            java.lang.Class r5 = java.lang.Class.forName(r5, r0, r4)     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = "maxDirectMemory"
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r3)     // Catch: java.lang.Throwable -> L20
            java.lang.Object r5 = r5.invoke(r3, r3)     // Catch: java.lang.Throwable -> L20
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L20
            long r5 = r5.longValue()     // Catch: java.lang.Throwable -> L20
            goto L21
        L1f:
            r4 = r3
        L20:
            r5 = r1
        L21:
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 <= 0) goto L26
            return r5
        L26:
            java.lang.String r7 = "java.lang.management.ManagementFactory"
            java.lang.Class r7 = java.lang.Class.forName(r7, r0, r4)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r8 = "java.lang.management.RuntimeMXBean"
            java.lang.Class r4 = java.lang.Class.forName(r8, r0, r4)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r8 = "getRuntimeMXBean"
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r8, r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r7 = r7.invoke(r3, r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r8 = "getInputArguments"
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r8, r3)     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r3 = r4.invoke(r7, r3)     // Catch: java.lang.Throwable -> L9b
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L9b
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L9b
            int r4 = r4 - r0
        L4d:
            if (r4 < 0) goto L9b
            java.util.regex.Pattern r7 = io.netty.util.internal.PlatformDependent.MAX_DIRECT_MEMORY_SIZE_ARG_PATTERN     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r8 = r3.get(r4)     // Catch: java.lang.Throwable -> L9b
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L9b
            java.util.regex.Matcher r7 = r7.matcher(r8)     // Catch: java.lang.Throwable -> L9b
            boolean r8 = r7.matches()     // Catch: java.lang.Throwable -> L9b
            if (r8 != 0) goto L64
            int r4 = r4 + (-1)
            goto L4d
        L64:
            java.lang.String r0 = r7.group(r0)     // Catch: java.lang.Throwable -> L9b
            long r5 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L9b
            r0 = 2
            java.lang.String r0 = r7.group(r0)     // Catch: java.lang.Throwable -> L9b
            r3 = 0
            char r0 = r0.charAt(r3)     // Catch: java.lang.Throwable -> L9b
            r3 = 71
            if (r0 == r3) goto L97
            r3 = 75
            if (r0 == r3) goto L94
            r3 = 77
            if (r0 == r3) goto L8f
            r3 = 103(0x67, float:1.44E-43)
            if (r0 == r3) goto L97
            r3 = 107(0x6b, float:1.5E-43)
            if (r0 == r3) goto L94
            r3 = 109(0x6d, float:1.53E-43)
            if (r0 == r3) goto L8f
            goto L9b
        L8f:
            r3 = 1048576(0x100000, double:5.180654E-318)
        L92:
            long r5 = r5 * r3
            goto L9b
        L94:
            r3 = 1024(0x400, double:5.06E-321)
            goto L92
        L97:
            r3 = 1073741824(0x40000000, double:5.304989477E-315)
            goto L92
        L9b:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb3
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r5 = r0.maxMemory()
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.PlatformDependent.logger
            java.lang.String r1 = "maxDirectMemory: {} bytes (maybe)"
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r0.debug(r1, r2)
            goto Lbe
        Lb3:
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.PlatformDependent.logger
            java.lang.String r1 = "maxDirectMemory: {} bytes"
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r0.debug(r1, r2)
        Lbe:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.PlatformDependent.maxDirectMemory0():long");
    }

    public static boolean maybeSuperUser() {
        return MAYBE_SUPER_USER;
    }

    private static boolean maybeSuperUser0() {
        String str = SystemPropertyUtil.get("user.name");
        if (isWindows()) {
            return "Administrator".equals(str);
        }
        return "root".equals(str) || "toor".equals(str);
    }

    public static <C> Deque<C> newConcurrentDeque() {
        return javaVersion() < 7 ? new LinkedBlockingDeque() : new ConcurrentLinkedDeque();
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap() {
        return new ConcurrentHashMap();
    }

    public static <T> Queue<T> newFixedMpscQueue(int i3) {
        return hasUnsafe() ? new MpscArrayQueue(i3) : new MpscAtomicArrayQueue(i3);
    }

    public static LongCounter newLongCounter() {
        return javaVersion() >= 8 ? new LongAdderCounter() : new AtomicLongCounter();
    }

    public static <T> Queue<T> newMpscQueue() {
        return Mpsc.newMpscQueue();
    }

    public static <T> Queue<T> newSpscQueue() {
        return hasUnsafe() ? new SpscLinkedQueue() : new SpscLinkedAtomicQueue();
    }

    private static String normalize(String str) {
        return str.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }

    private static String normalizeArch(String str) {
        String strNormalize = normalize(str);
        if (strNormalize.matches("^(x8664|amd64|ia32e|em64t|x64)$")) {
            return "x86_64";
        }
        if (strNormalize.matches("^(x8632|x86|i[3-6]86|ia32|x32)$")) {
            return "x86_32";
        }
        if (strNormalize.matches("^(ia64|itanium64)$")) {
            return "itanium_64";
        }
        if (strNormalize.matches("^(sparc|sparc32)$")) {
            return "sparc_32";
        }
        if (strNormalize.matches("^(sparcv9|sparc64)$")) {
            return "sparc_64";
        }
        if (strNormalize.matches("^(arm|arm32)$")) {
            return "arm_32";
        }
        if ("aarch64".equals(strNormalize)) {
            return "aarch_64";
        }
        if (strNormalize.matches("^(ppc|ppc32)$")) {
            return "ppc_32";
        }
        if ("ppc64".equals(strNormalize)) {
            return "ppc_64";
        }
        if ("ppc64le".equals(strNormalize)) {
            return "ppcle_64";
        }
        if ("s390".equals(strNormalize)) {
            return "s390_32";
        }
        return "s390x".equals(strNormalize) ? "s390_64" : "unknown";
    }

    private static String normalizeOs(String str) {
        String strNormalize = normalize(str);
        if (strNormalize.startsWith("aix")) {
            return "aix";
        }
        if (strNormalize.startsWith("hpux")) {
            return "hpux";
        }
        if (strNormalize.startsWith("os400") && (strNormalize.length() <= 5 || !Character.isDigit(strNormalize.charAt(5)))) {
            return "os400";
        }
        if (strNormalize.startsWith("linux")) {
            return "linux";
        }
        String str2 = "osx";
        if (!strNormalize.startsWith("macosx") && !strNormalize.startsWith("osx")) {
            if (strNormalize.startsWith("freebsd")) {
                return "freebsd";
            }
            if (strNormalize.startsWith("openbsd")) {
                return "openbsd";
            }
            if (strNormalize.startsWith("netbsd")) {
                return "netbsd";
            }
            str2 = "sunos";
            if (!strNormalize.startsWith("solaris") && !strNormalize.startsWith("sunos")) {
                return strNormalize.startsWith("windows") ? "windows" : "unknown";
            }
        }
        return str2;
    }

    public static String normalizedArch() {
        return NORMALIZED_ARCH;
    }

    public static String normalizedOs() {
        return NORMALIZED_OS;
    }

    public static void putByte(long j, byte b10) {
        PlatformDependent0.putByte(j, b10);
    }

    public static void putInt(long j, int i3) {
        PlatformDependent0.putInt(j, i3);
    }

    public static void putLong(long j, long j2) {
        PlatformDependent0.putLong(j, j2);
    }

    public static void putShort(long j, short s10) {
        PlatformDependent0.putShort(j, s10);
    }

    public static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i3) {
        int iCapacity = i3 - byteBuffer.capacity();
        incrementMemoryCounter(iCapacity);
        try {
            return PlatformDependent0.reallocateDirectNoCleaner(byteBuffer, i3);
        } catch (Throwable th) {
            decrementMemoryCounter(iCapacity);
            throwException(th);
            return null;
        }
    }

    public static long reallocateMemory(long j, long j2) {
        return PlatformDependent0.reallocateMemory(j, j2);
    }

    public static void setMemory(byte[] bArr, int i3, long j, byte b10) {
        PlatformDependent0.setMemory(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), j, b10);
    }

    public static Random threadLocalRandom() {
        return RANDOM_PROVIDER.current();
    }

    public static void throwException(Throwable th) {
        if (hasUnsafe()) {
            PlatformDependent0.throwException(th);
        } else {
            throwException0(th);
        }
    }

    public static File tmpdir() {
        return TMPDIR;
    }

    private static File tmpdir0() {
        try {
            File directory = toDirectory(SystemPropertyUtil.get("io.netty.tmpdir"));
            if (directory != null) {
                logger.debug("-Dio.netty.tmpdir: {}", directory);
                return directory;
            }
            File directory2 = toDirectory(SystemPropertyUtil.get("java.io.tmpdir"));
            if (directory2 != null) {
                logger.debug("-Dio.netty.tmpdir: {} (java.io.tmpdir)", directory2);
                return directory2;
            }
            if (isWindows()) {
                File directory3 = toDirectory(System.getenv("TEMP"));
                if (directory3 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} (%TEMP%)", directory3);
                    return directory3;
                }
                String str = System.getenv("USERPROFILE");
                if (str != null) {
                    File directory4 = toDirectory(str.concat("\\AppData\\Local\\Temp"));
                    if (directory4 != null) {
                        logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\AppData\\Local\\Temp)", directory4);
                        return directory4;
                    }
                    File directory5 = toDirectory(str.concat("\\Local Settings\\Temp"));
                    if (directory5 != null) {
                        logger.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\Local Settings\\Temp)", directory5);
                        return directory5;
                    }
                }
            } else {
                File directory6 = toDirectory(System.getenv("TMPDIR"));
                if (directory6 != null) {
                    logger.debug("-Dio.netty.tmpdir: {} ($TMPDIR)", directory6);
                    return directory6;
                }
            }
            File file = isWindows() ? new File("C:\\Windows\\Temp") : new File("/tmp");
            logger.warn("Failed to get the temporary directory; falling back to: {}", file);
            return file;
        } catch (Throwable unused) {
        }
    }

    private static File toDirectory(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        file.mkdirs();
        if (!file.isDirectory()) {
            return null;
        }
        try {
            return file.getAbsoluteFile();
        } catch (Exception unused) {
            return file;
        }
    }

    private static Throwable unsafeUnavailabilityCause0() {
        if (isAndroid()) {
            logger.debug("sun.misc.Unsafe: unavailable (Android)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (Android)");
        }
        Throwable unsafeUnavailabilityCause = PlatformDependent0.getUnsafeUnavailabilityCause();
        if (unsafeUnavailabilityCause != null) {
            return unsafeUnavailabilityCause;
        }
        try {
            boolean zHasUnsafe = PlatformDependent0.hasUnsafe();
            logger.debug("sun.misc.Unsafe: {}", zHasUnsafe ? "available" : "unavailable");
            if (zHasUnsafe) {
                return null;
            }
            return PlatformDependent0.getUnsafeUnavailabilityCause();
        } catch (Throwable th) {
            logger.trace("Could not determine if Unsafe is available", th);
            return new UnsupportedOperationException("Could not determine if Unsafe is available", th);
        }
    }

    public static boolean useDirectBufferNoCleaner() {
        return USE_DIRECT_BUFFER_NO_CLEANER;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Mpsc {
        private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

        static {
            if ((PlatformDependent.hasUnsafe() ? AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent.Mpsc.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    return UnsafeAccess.UNSAFE;
                }
            }) : null) == null) {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
                USE_MPSC_CHUNKED_ARRAY_QUEUE = false;
            } else {
                PlatformDependent.logger.debug("org.jctools-core.MpscChunkedArrayQueue: available");
                USE_MPSC_CHUNKED_ARRAY_QUEUE = true;
            }
        }

        private Mpsc() {
        }

        public static <T> Queue<T> newMpscQueue(int i3) {
            int iMax = Math.max(Math.min(i3, 1073741824), 2048);
            return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscChunkedArrayQueue(1024, iMax) : new MpscGrowableAtomicArrayQueue(1024, iMax);
        }

        public static <T> Queue<T> newMpscQueue() {
            return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscUnboundedArrayQueue(1024) : new MpscUnboundedAtomicArrayQueue(1024);
        }
    }

    public static void copyMemory(byte[] bArr, int i3, long j, long j2) {
        PlatformDependent0.copyMemory(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), null, j, j2);
    }

    public static byte getByte(byte[] bArr, int i3) {
        return PlatformDependent0.getByte(bArr, i3);
    }

    public static int getInt(long j) {
        return PlatformDependent0.getInt(j);
    }

    public static long getLong(byte[] bArr, int i3) {
        return PlatformDependent0.getLong(bArr, i3);
    }

    public static short getShort(byte[] bArr, int i3) {
        return PlatformDependent0.getShort(bArr, i3);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i3) {
        return new ConcurrentHashMap(i3);
    }

    public static <T> Queue<T> newMpscQueue(int i3) {
        return Mpsc.newMpscQueue(i3);
    }

    public static void putByte(byte[] bArr, int i3, byte b10) {
        PlatformDependent0.putByte(bArr, i3, b10);
    }

    public static void putInt(byte[] bArr, int i3, int i10) {
        PlatformDependent0.putInt(bArr, i3, i10);
    }

    public static void putLong(byte[] bArr, int i3, long j) {
        PlatformDependent0.putLong(bArr, i3, j);
    }

    public static void putShort(byte[] bArr, int i3, short s10) {
        PlatformDependent0.putShort(bArr, i3, s10);
    }

    public static void setMemory(long j, long j2, byte b10) {
        PlatformDependent0.setMemory(j, j2, b10);
    }

    public static void copyMemory(long j, byte[] bArr, int i3, long j2) {
        PlatformDependent0.copyMemory(null, j, bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i3), j2);
    }

    public static int getInt(byte[] bArr, int i3) {
        return PlatformDependent0.getInt(bArr, i3);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i3, float f10) {
        return new ConcurrentHashMap(i3, f10);
    }

    public static int hashCodeAscii(CharSequence charSequence) {
        int iHashCodeAsciiSanitizeByte;
        int iHashCodeAsciiSanitizeByte2;
        int length = charSequence.length() & 7;
        int iHashCodeAsciiCompute = -1028477387;
        switch (charSequence.length()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387);
                break;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 16, hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387));
                break;
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, charSequence.length() - 24, hashCodeAsciiCompute(charSequence, charSequence.length() - 16, hashCodeAsciiCompute(charSequence, charSequence.length() - 8, -1028477387)));
                break;
            default:
                for (int length2 = charSequence.length() - 8; length2 >= length; length2 -= 8) {
                    iHashCodeAsciiCompute = hashCodeAsciiCompute(charSequence, length2, iHashCodeAsciiCompute);
                }
                break;
        }
        switch (length) {
            case 1:
                iHashCodeAsciiSanitizeByte = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeByte(charSequence.charAt(0));
                break;
            case 2:
                iHashCodeAsciiSanitizeByte = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeShort(charSequence, 0);
                break;
            case 3:
                iHashCodeAsciiSanitizeByte = ((iHashCodeAsciiCompute * (-862048943)) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * 461845907;
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeShort(charSequence, 1);
                break;
            case 4:
                iHashCodeAsciiSanitizeByte = iHashCodeAsciiCompute * (-862048943);
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeInt(charSequence, 0);
                break;
            case 5:
                iHashCodeAsciiSanitizeByte = ((iHashCodeAsciiCompute * (-862048943)) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * 461845907;
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeInt(charSequence, 1);
                break;
            case 6:
                iHashCodeAsciiSanitizeByte = ((iHashCodeAsciiCompute * (-862048943)) + hashCodeAsciiSanitizeShort(charSequence, 0)) * 461845907;
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeInt(charSequence, 2);
                break;
            case 7:
                iHashCodeAsciiSanitizeByte = ((((iHashCodeAsciiCompute * (-862048943)) + hashCodeAsciiSanitizeByte(charSequence.charAt(0))) * 461845907) + hashCodeAsciiSanitizeShort(charSequence, 1)) * (-862048943);
                iHashCodeAsciiSanitizeByte2 = hashCodeAsciiSanitizeInt(charSequence, 3);
                break;
            default:
                return iHashCodeAsciiCompute;
        }
        return iHashCodeAsciiSanitizeByte + iHashCodeAsciiSanitizeByte2;
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(int i3, float f10, int i10) {
        return new ConcurrentHashMap(i3, f10, i10);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentHashMap(Map<? extends K, ? extends V> map) {
        return new ConcurrentHashMap(map);
    }

    private static <E extends Throwable> void throwException0(Throwable th) throws Throwable {
        throw th;
    }
}
