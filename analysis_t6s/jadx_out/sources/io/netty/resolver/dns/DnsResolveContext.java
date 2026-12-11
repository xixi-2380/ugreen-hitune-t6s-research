package io.netty.resolver.dns;

import D0.c;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class DnsResolveContext<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final DnsRecord[] additionals;
    private int allowedQueries;
    private final int dnsClass;
    private final DnsRecordType[] expectedTypes;
    private List<T> finalResult;
    private final String hostname;
    private final int maxAllowedQueries;
    private final DnsServerAddressStream nameServerAddrs;
    final DnsNameResolver parent;
    private final Set<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> queriesInProgress = Collections.newSetFromMap(new IdentityHashMap());
    private boolean triedCNAME;
    private static final FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>> RELEASE_RESPONSE = new FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>>() { // from class: io.netty.resolver.dns.DnsResolveContext.1
        @Override // io.netty.util.concurrent.GenericFutureListener
        public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
            if (future.isSuccess()) {
                future.getNow().release();
            }
        }
    };
    private static final RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("No answer found and NXDOMAIN response code returned"), DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("No matching CNAME record found"), DnsResolveContext.class, "onResponseCNAME(..)");
    private static final RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("No matching record type found"), DnsResolveContext.class, "onResponseAorAAAA(..)");
    private static final RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("Response type was unrecognized"), DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION = (RuntimeException) ThrowableUtil.unknownStackTrace(new RuntimeException("No name servers returned an answer"), DnsResolveContext.class, "tryToFinishResolve(..)");

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class AuthoritativeNameServer {
        final String domainName;
        final int dots;
        AuthoritativeNameServer next;
        final String nsName;
        boolean removed;

        public AuthoritativeNameServer(int i3, String str, String str2) {
            this.dots = i3;
            this.nsName = str2;
            this.domainName = str;
        }

        public String domainName() {
            return this.domainName;
        }

        public boolean isRootServer() {
            return this.dots == 1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class AuthoritativeNameServerList {
        private int count;
        private AuthoritativeNameServer head;
        private final String questionName;

        public AuthoritativeNameServerList(String str) {
            this.questionName = str.toLowerCase(Locale.US);
        }

        public void add(DnsRecord dnsRecord) {
            String strDecodeDomainName;
            int i3;
            if (dnsRecord.type() != DnsRecordType.NS || !(dnsRecord instanceof DnsRawRecord) || this.questionName.length() < dnsRecord.name().length()) {
                return;
            }
            String lowerCase = dnsRecord.name().toLowerCase(Locale.US);
            int length = lowerCase.length() - 1;
            int length2 = this.questionName.length() - 1;
            int i10 = 0;
            while (length >= 0) {
                char cCharAt = lowerCase.charAt(length);
                if (this.questionName.charAt(length2) != cCharAt) {
                    return;
                }
                if (cCharAt == '.') {
                    i10++;
                }
                length--;
                length2--;
            }
            AuthoritativeNameServer authoritativeNameServer = this.head;
            if ((authoritativeNameServer != null && authoritativeNameServer.dots > i10) || (strDecodeDomainName = DnsResolveContext.decodeDomainName(((ByteBufHolder) dnsRecord).content())) == null) {
                return;
            }
            AuthoritativeNameServer authoritativeNameServer2 = this.head;
            if (authoritativeNameServer2 == null || (i3 = authoritativeNameServer2.dots) < i10) {
                this.count = 1;
                this.head = new AuthoritativeNameServer(i10, lowerCase, strDecodeDomainName);
            } else {
                if (i3 != i10) {
                    return;
                }
                while (true) {
                    AuthoritativeNameServer authoritativeNameServer3 = authoritativeNameServer2.next;
                    if (authoritativeNameServer3 == null) {
                        authoritativeNameServer2.next = new AuthoritativeNameServer(i10, lowerCase, strDecodeDomainName);
                        this.count++;
                        return;
                    }
                    authoritativeNameServer2 = authoritativeNameServer3;
                }
            }
        }

        public AuthoritativeNameServer remove(String str) {
            for (AuthoritativeNameServer authoritativeNameServer = this.head; authoritativeNameServer != null; authoritativeNameServer = authoritativeNameServer.next) {
                if (!authoritativeNameServer.removed && authoritativeNameServer.nsName.equalsIgnoreCase(str)) {
                    authoritativeNameServer.removed = true;
                    return authoritativeNameServer;
                }
            }
            return null;
        }

        public int size() {
            return this.count;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class DnsCacheIterable implements Iterable<InetSocketAddress> {
        private final List<? extends DnsCacheEntry> entries;

        public DnsCacheIterable(List<? extends DnsCacheEntry> list) {
            this.entries = list;
        }

        @Override // java.lang.Iterable
        public Iterator<InetSocketAddress> iterator() {
            return new Iterator<InetSocketAddress>() { // from class: io.netty.resolver.dns.DnsResolveContext.DnsCacheIterable.1
                Iterator<? extends DnsCacheEntry> entryIterator;

                {
                    this.entryIterator = DnsCacheIterable.this.entries.iterator();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.entryIterator.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    this.entryIterator.remove();
                }

                @Override // java.util.Iterator
                public InetSocketAddress next() {
                    InetAddress inetAddressAddress = this.entryIterator.next().address();
                    return new InetSocketAddress(inetAddressAddress, DnsResolveContext.this.parent.dnsRedirectPort(inetAddressAddress));
                }
            };
        }
    }

    public DnsResolveContext(DnsNameResolver dnsNameResolver, String str, int i3, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream) {
        this.parent = dnsNameResolver;
        this.hostname = str;
        this.dnsClass = i3;
        this.expectedTypes = dnsRecordTypeArr;
        this.additionals = dnsRecordArr;
        this.nameServerAddrs = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "nameServerAddrs");
        int iMaxQueriesPerResolve = dnsNameResolver.maxQueriesPerResolve();
        this.maxAllowedQueries = iMaxQueriesPerResolve;
        this.allowedQueries = iMaxQueriesPerResolve;
    }

    private void addNameServerToCache(AuthoritativeNameServer authoritativeNameServer, InetAddress inetAddress, long j) {
        if (authoritativeNameServer.isRootServer()) {
            return;
        }
        this.parent.authoritativeDnsServerCache().cache(authoritativeNameServer.domainName(), this.additionals, inetAddress, j, this.parent.ch.eventLoop());
    }

    private static Map<String, String> buildAliasMap(DnsResponse dnsResponse) {
        String strDecodeDomainName;
        int iCount = dnsResponse.count(DnsSection.ANSWER);
        HashMap map = null;
        for (int i3 = 0; i3 < iCount; i3++) {
            DnsRecord dnsRecordRecordAt = dnsResponse.recordAt(DnsSection.ANSWER, i3);
            if (dnsRecordRecordAt.type() == DnsRecordType.CNAME && (dnsRecordRecordAt instanceof DnsRawRecord) && (strDecodeDomainName = decodeDomainName(((ByteBufHolder) dnsRecordRecordAt).content())) != null) {
                if (map == null) {
                    map = new HashMap(Math.min(8, iCount));
                }
                String strName = dnsRecordRecordAt.name();
                Locale locale = Locale.US;
                map.put(strName.toLowerCase(locale), strDecodeDomainName.toLowerCase(locale));
            }
        }
        return map != null ? map : Collections.EMPTY_MAP;
    }

    public static String decodeDomainName(ByteBuf byteBuf) {
        byteBuf.markReaderIndex();
        try {
            return DefaultDnsRecordDecoder.decodeName(byteBuf);
        } catch (CorruptedFrameException unused) {
            return null;
        } finally {
            byteBuf.resetReaderIndex();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSearchDomainQuery(String str, FutureListener<List<T>> futureListener) {
        DnsResolveContext<T> dnsResolveContextNewResolverContext = newResolverContext(this.parent, str, this.dnsClass, this.expectedTypes, this.additionals, this.nameServerAddrs);
        Promise<List<T>> promiseNewPromise = this.parent.executor().newPromise();
        dnsResolveContextNewResolverContext.internalResolve(promiseNewPromise);
        promiseNewPromise.addListener((GenericFutureListener<? extends Future<? super List<T>>>) futureListener);
    }

    private static AuthoritativeNameServerList extractAuthoritativeNameServers(String str, DnsResponse dnsResponse) {
        int iCount = dnsResponse.count(DnsSection.AUTHORITY);
        if (iCount == 0) {
            return null;
        }
        AuthoritativeNameServerList authoritativeNameServerList = new AuthoritativeNameServerList(str);
        for (int i3 = 0; i3 < iCount; i3++) {
            authoritativeNameServerList.add(dnsResponse.recordAt(DnsSection.AUTHORITY, i3));
        }
        return authoritativeNameServerList;
    }

    private void finishResolve(Promise<List<T>> promise, Throwable th) {
        if (!this.queriesInProgress.isEmpty()) {
            Iterator<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> it = this.queriesInProgress.iterator();
            while (it.hasNext()) {
                Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> next = it.next();
                it.remove();
                if (!next.cancel(false)) {
                    next.addListener(RELEASE_RESPONSE);
                }
            }
        }
        List<T> list = this.finalResult;
        if (list != null) {
            DnsNameResolver.trySuccess(promise, list);
            return;
        }
        int i3 = this.maxAllowedQueries - this.allowedQueries;
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("failed to resolve '");
        sb2.append(this.hostname);
        sb2.append('\'');
        if (i3 > 1) {
            if (i3 < this.maxAllowedQueries) {
                sb2.append(" after ");
                sb2.append(i3);
                sb2.append(" queries ");
            } else {
                sb2.append(". Exceeded max queries per resolve ");
                sb2.append(this.maxAllowedQueries);
                sb2.append(' ');
            }
        }
        UnknownHostException unknownHostException = new UnknownHostException(sb2.toString());
        if (th == null) {
            cache(this.hostname, this.additionals, unknownHostException);
        } else {
            unknownHostException.initCause(th);
        }
        promise.tryFailure(unknownHostException);
    }

    private void followCname(DnsQuestion dnsQuestion, String str, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        DnsServerAddressStream nameServers = getNameServers(str);
        try {
            DnsQuestion dnsQuestionNewQuestion = newQuestion(str, dnsQuestion.type());
            query(nameServers, 0, dnsQuestionNewQuestion, dnsQueryLifecycleObserver.queryCNAMEd(dnsQuestionNewQuestion), promise, null);
        } catch (Throwable th) {
            dnsQueryLifecycleObserver.queryFailed(th);
            PlatformDependent.throwException(th);
        }
    }

    private DnsServerAddressStream getNameServers(String str) {
        DnsServerAddressStream nameServersFromCache = getNameServersFromCache(str);
        return nameServersFromCache == null ? this.nameServerAddrs.duplicate() : nameServersFromCache;
    }

    private DnsServerAddressStream getNameServersFromCache(String str) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (str.charAt(length - 1) != '.') {
            str = str.concat(".");
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == str.length() - 1) {
            return null;
        }
        while (true) {
            str = str.substring(iIndexOf + 1);
            iIndexOf = str.indexOf(46);
            if (iIndexOf <= 0 || iIndexOf == str.length() - 1) {
                return null;
            }
            List<? extends DnsCacheEntry> list = this.parent.authoritativeDnsServerCache().get(str, this.additionals);
            if (list != null && !list.isEmpty()) {
                return DnsServerAddresses.sequential(new DnsCacheIterable(list)).stream();
            }
        }
    }

    private boolean handleRedirect(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        AuthoritativeNameServerList authoritativeNameServerListExtractAuthoritativeNameServers;
        String strName;
        AuthoritativeNameServer authoritativeNameServerRemove;
        InetAddress inetAddressDecodeAddress;
        DnsResponse dnsResponseContent = addressedEnvelope.content();
        if (dnsResponseContent.count(DnsSection.ANSWER) == 0 && (authoritativeNameServerListExtractAuthoritativeNameServers = extractAuthoritativeNameServers(dnsQuestion.name(), dnsResponseContent)) != null) {
            ArrayList arrayList = new ArrayList(authoritativeNameServerListExtractAuthoritativeNameServers.size());
            int iCount = dnsResponseContent.count(DnsSection.ADDITIONAL);
            for (int i3 = 0; i3 < iCount; i3++) {
                DnsRecord dnsRecordRecordAt = dnsResponseContent.recordAt(DnsSection.ADDITIONAL, i3);
                if ((dnsRecordRecordAt.type() != DnsRecordType.f32652A || this.parent.supportsARecords()) && ((dnsRecordRecordAt.type() != DnsRecordType.AAAA || this.parent.supportsAAAARecords()) && (authoritativeNameServerRemove = authoritativeNameServerListExtractAuthoritativeNameServers.remove((strName = dnsRecordRecordAt.name()))) != null && (inetAddressDecodeAddress = DnsAddressDecoder.decodeAddress(dnsRecordRecordAt, strName, this.parent.isDecodeIdn())) != null)) {
                    arrayList.add(new InetSocketAddress(inetAddressDecodeAddress, this.parent.dnsRedirectPort(inetAddressDecodeAddress)));
                    addNameServerToCache(authoritativeNameServerRemove, inetAddressDecodeAddress, dnsRecordRecordAt.timeToLive());
                }
            }
            if (!arrayList.isEmpty()) {
                query(this.parent.uncachedRedirectDnsServerStream(arrayList), 0, dnsQuestion, dnsQueryLifecycleObserver.queryRedirected(Collections.unmodifiableList(arrayList)), promise, null);
                return true;
            }
        }
        return false;
    }

    private boolean hasNDots() {
        int i3 = 0;
        for (int length = this.hostname.length() - 1; length >= 0; length--) {
            if (this.hostname.charAt(length) == '.' && (i3 = i3 + 1) >= this.parent.ndots()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalResolve(Promise<List<T>> promise) {
        DnsServerAddressStream nameServers = getNameServers(this.hostname);
        int length = this.expectedTypes.length - 1;
        int i3 = 0;
        while (i3 < length) {
            Promise<List<T>> promise2 = promise;
            if (!query(this.hostname, this.expectedTypes[i3], nameServers.duplicate(), promise2, (Throwable) null)) {
                return;
            }
            i3++;
            promise = promise2;
        }
        query(this.hostname, this.expectedTypes[length], nameServers, promise, (Throwable) null);
    }

    private DnsQuestion newQuestion(String str, DnsRecordType dnsRecordType) {
        try {
            return new DefaultDnsQuestion(str, dnsRecordType, this.dnsClass);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084 A[EDGE_INSN: B:38:0x0084->B:24:0x0084 BREAK  A[LOOP:1: B:5:0x0023->B:23:0x0081], SYNTHETIC] */
    private void onExpectedResponse(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        T tConvertRecord;
        DnsResponse dnsResponseContent = addressedEnvelope.content();
        Map<String, String> mapBuildAliasMap = buildAliasMap(dnsResponseContent);
        int iCount = dnsResponseContent.count(DnsSection.ANSWER);
        boolean z10 = false;
        for (int i3 = 0; i3 < iCount; i3++) {
            DnsRecord dnsRecordRecordAt = dnsResponseContent.recordAt(DnsSection.ANSWER, i3);
            DnsRecordType dnsRecordTypeType = dnsRecordRecordAt.type();
            for (DnsRecordType dnsRecordType : this.expectedTypes) {
                if (dnsRecordTypeType == dnsRecordType) {
                    String strName = dnsQuestion.name();
                    Locale locale = Locale.US;
                    String lowerCase = strName.toLowerCase(locale);
                    String lowerCase2 = dnsRecordRecordAt.name().toLowerCase(locale);
                    if (!lowerCase2.equals(lowerCase)) {
                        do {
                            lowerCase = mapBuildAliasMap.get(lowerCase);
                            if (lowerCase2.equals(lowerCase)) {
                                break;
                            }
                        } while (lowerCase != null);
                        if (lowerCase != null) {
                            tConvertRecord = convertRecord(dnsRecordRecordAt, this.hostname, this.additionals, this.parent.ch.eventLoop());
                            if (tConvertRecord != null) {
                                break;
                            }
                            if (this.finalResult == null) {
                                this.finalResult = new ArrayList(8);
                            }
                            this.finalResult.add(tConvertRecord);
                            cache(this.hostname, this.additionals, dnsRecordRecordAt, tConvertRecord);
                            z10 = true;
                            break;
                        }
                        break;
                    }
                    tConvertRecord = convertRecord(dnsRecordRecordAt, this.hostname, this.additionals, this.parent.ch.eventLoop());
                    if (tConvertRecord != null) {
                        break;
                        break;
                    }
                    if (this.finalResult == null) {
                        this.finalResult = new ArrayList(8);
                    }
                    this.finalResult.add(tConvertRecord);
                    cache(this.hostname, this.additionals, dnsRecordRecordAt, tConvertRecord);
                    z10 = true;
                    break;
                    break;
                }
            }
        }
        if (z10) {
            dnsQueryLifecycleObserver.querySucceed();
        } else if (mapBuildAliasMap.isEmpty()) {
            dnsQueryLifecycleObserver.queryFailed(NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION);
        } else {
            onResponseCNAME(dnsQuestion, mapBuildAliasMap, dnsQueryLifecycleObserver, promise);
        }
    }

    private void onResponseCNAME(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        onResponseCNAME(dnsQuestion, buildAliasMap(addressedEnvelope.content()), dnsQueryLifecycleObserver, promise);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void query(DnsServerAddressStream dnsServerAddressStream, int i3, DnsQuestion dnsQuestion, Promise<List<T>> promise, Throwable th) {
        query(dnsServerAddressStream, i3, dnsQuestion, this.parent.dnsQueryLifecycleObserverFactory().newDnsQueryLifecycleObserver(dnsQuestion), promise, th);
    }

    public abstract void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, T t3);

    public abstract void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException);

    public abstract boolean containsExpectedResult(List<T> list);

    public abstract T convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop);

    public abstract DnsResolveContext<T> newResolverContext(DnsNameResolver dnsNameResolver, String str, int i3, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream);

    public void onResponse(DnsServerAddressStream dnsServerAddressStream, int i3, DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            DnsResponseCode dnsResponseCodeCode = addressedEnvelope.content().code();
            if (dnsResponseCodeCode != DnsResponseCode.NOERROR) {
                if (dnsResponseCodeCode != DnsResponseCode.NXDOMAIN) {
                    query(dnsServerAddressStream, i3 + 1, dnsQuestion, dnsQueryLifecycleObserver.queryNoAnswer(dnsResponseCodeCode), promise, null);
                } else {
                    dnsQueryLifecycleObserver.queryFailed(NXDOMAIN_QUERY_FAILED_EXCEPTION);
                }
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            if (handleRedirect(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise)) {
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            DnsRecordType dnsRecordTypeType = dnsQuestion.type();
            if (dnsRecordTypeType == DnsRecordType.CNAME) {
                onResponseCNAME(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise);
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            for (DnsRecordType dnsRecordType : this.expectedTypes) {
                if (dnsRecordTypeType == dnsRecordType) {
                    onExpectedResponse(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise);
                    ReferenceCountUtil.safeRelease(addressedEnvelope);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION);
            ReferenceCountUtil.safeRelease(addressedEnvelope);
        } catch (Throwable th) {
            ReferenceCountUtil.safeRelease(addressedEnvelope);
            throw th;
        }
    }

    public void resolve(Promise<List<T>> promise) {
        String str;
        String[] strArrSearchDomains = this.parent.searchDomains();
        if (strArrSearchDomains.length == 0 || this.parent.ndots() == 0 || StringUtil.endsWith(this.hostname, '.')) {
            internalResolve(promise);
            return;
        }
        boolean zHasNDots = hasNDots();
        if (zHasNDots) {
            str = this.hostname;
        } else {
            str = this.hostname + '.' + strArrSearchDomains[0];
        }
        doSearchDomainQuery(str, new FutureListener<List<T>>(!zHasNDots ? 1 : 0, promise, strArrSearchDomains, zHasNDots) { // from class: io.netty.resolver.dns.DnsResolveContext.2
            private int searchDomainIdx;
            final /* synthetic */ int val$initialSearchDomainIdx;
            final /* synthetic */ Promise val$promise;
            final /* synthetic */ String[] val$searchDomains;
            final /* synthetic */ boolean val$startWithoutSearchDomain;

            {
                this.val$initialSearchDomainIdx = i;
                this.val$promise = promise;
                this.val$searchDomains = strArrSearchDomains;
                this.val$startWithoutSearchDomain = zHasNDots;
                this.searchDomainIdx = i;
            }

            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(Future<List<T>> future) throws Exception {
                Throwable thCause = future.cause();
                if (thCause == null) {
                    this.val$promise.trySuccess(future.getNow());
                    return;
                }
                if (DnsNameResolver.isTransportOrTimeoutError(thCause)) {
                    this.val$promise.tryFailure(new SearchDomainUnknownHostException(thCause, DnsResolveContext.this.hostname));
                    return;
                }
                if (this.searchDomainIdx >= this.val$searchDomains.length) {
                    if (this.val$startWithoutSearchDomain) {
                        this.val$promise.tryFailure(new SearchDomainUnknownHostException(thCause, DnsResolveContext.this.hostname));
                        return;
                    } else {
                        DnsResolveContext.this.internalResolve(this.val$promise);
                        return;
                    }
                }
                DnsResolveContext dnsResolveContext = DnsResolveContext.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(DnsResolveContext.this.hostname);
                sb2.append('.');
                String[] strArr = this.val$searchDomains;
                int i3 = this.searchDomainIdx;
                this.searchDomainIdx = i3 + 1;
                sb2.append(strArr[i3]);
                dnsResolveContext.doSearchDomainQuery(sb2.toString(), this);
            }
        });
    }

    public void tryToFinishResolve(DnsServerAddressStream dnsServerAddressStream, int i3, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th) {
        if (!this.queriesInProgress.isEmpty()) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
            List<T> list = this.finalResult;
            if (list == null || !containsExpectedResult(list)) {
                return;
            }
            finishResolve(promise, th);
            return;
        }
        if (this.finalResult != null) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
        } else {
            if (i3 < dnsServerAddressStream.size()) {
                if (dnsQueryLifecycleObserver == NoopDnsQueryLifecycleObserver.INSTANCE) {
                    query(dnsServerAddressStream, i3 + 1, dnsQuestion, promise, th);
                    return;
                } else {
                    query(dnsServerAddressStream, i3 + 1, dnsQuestion, dnsQueryLifecycleObserver, promise, th);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(NAME_SERVERS_EXHAUSTED_EXCEPTION);
            if (th == null && !this.triedCNAME) {
                this.triedCNAME = true;
                String str = this.hostname;
                query(str, DnsRecordType.CNAME, getNameServers(str), promise, (Throwable) null);
                return;
            }
        }
        finishResolve(promise, th);
    }

    private void onResponseCNAME(DnsQuestion dnsQuestion, Map<String, String> map, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        String strRemove;
        String lowerCase = dnsQuestion.name().toLowerCase(Locale.US);
        boolean z10 = false;
        while (!map.isEmpty() && (strRemove = map.remove(lowerCase)) != null) {
            z10 = true;
            lowerCase = strRemove;
        }
        if (z10) {
            followCname(dnsQuestion, lowerCase, dnsQueryLifecycleObserver, promise);
        } else {
            dnsQueryLifecycleObserver.queryFailed(CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION);
        }
    }

    private void query(final DnsServerAddressStream dnsServerAddressStream, final int i3, final DnsQuestion dnsQuestion, final DnsQueryLifecycleObserver dnsQueryLifecycleObserver, final Promise<List<T>> promise, Throwable th) {
        if (i3 < dnsServerAddressStream.size() && this.allowedQueries != 0 && !promise.isCancelled()) {
            this.allowedQueries--;
            InetSocketAddress next = dnsServerAddressStream.next();
            ChannelPromise channelPromiseNewPromise = this.parent.ch.newPromise();
            DnsNameResolver dnsNameResolver = this.parent;
            Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> futureQuery0 = dnsNameResolver.query0(next, dnsQuestion, this.additionals, channelPromiseNewPromise, dnsNameResolver.ch.eventLoop().newPromise());
            this.queriesInProgress.add(futureQuery0);
            dnsQueryLifecycleObserver.queryWritten(next, channelPromiseNewPromise);
            futureQuery0.addListener(new FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>>() { // from class: io.netty.resolver.dns.DnsResolveContext.3
                @Override // io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) throws Throwable {
                    DnsResolveContext.this.queriesInProgress.remove(future);
                    if (promise.isDone() || future.isCancelled()) {
                        dnsQueryLifecycleObserver.queryCancelled(DnsResolveContext.this.allowedQueries);
                        AddressedEnvelope<DnsResponse, InetSocketAddress> now = future.getNow();
                        if (now != null) {
                            now.release();
                            return;
                        }
                        return;
                    }
                    Throwable thCause = future.cause();
                    try {
                        if (thCause == null) {
                            DnsResolveContext.this.onResponse(dnsServerAddressStream, i3, dnsQuestion, future.getNow(), dnsQueryLifecycleObserver, promise);
                        } else {
                            dnsQueryLifecycleObserver.queryFailed(thCause);
                            try {
                                DnsResolveContext.this.query(dnsServerAddressStream, i3 + 1, dnsQuestion, promise, thCause);
                                thCause = thCause;
                            } catch (Throwable th2) {
                                th = th2;
                                thCause = thCause;
                                Throwable th3 = th;
                                DnsResolveContext.this.tryToFinishResolve(dnsServerAddressStream, i3, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, promise, thCause);
                                throw th3;
                            }
                        }
                        DnsResolveContext.this.tryToFinishResolve(dnsServerAddressStream, i3, dnsQuestion, NoopDnsQueryLifecycleObserver.INSTANCE, promise, thCause);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            });
            return;
        }
        tryToFinishResolve(dnsServerAddressStream, i3, dnsQuestion, dnsQueryLifecycleObserver, promise, th);
    }

    private boolean query(String str, DnsRecordType dnsRecordType, DnsServerAddressStream dnsServerAddressStream, Promise<List<T>> promise, Throwable th) {
        DnsQuestion dnsQuestionNewQuestion = newQuestion(str, dnsRecordType);
        if (dnsQuestionNewQuestion == null) {
            return false;
        }
        query(dnsServerAddressStream, 0, dnsQuestionNewQuestion, promise, th);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SearchDomainUnknownHostException extends UnknownHostException {
        private static final long serialVersionUID = -8573510133644997085L;

        /* JADX WARN: Illegal instructions before constructor call */
        public SearchDomainUnknownHostException(Throwable th, String str) {
            StringBuilder sbS = c.s("Search domain query failed. Original hostname: '", str, "' ");
            sbS.append(th.getMessage());
            super(sbS.toString());
            setStackTrace(th.getStackTrace());
            initCause(th.getCause());
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
