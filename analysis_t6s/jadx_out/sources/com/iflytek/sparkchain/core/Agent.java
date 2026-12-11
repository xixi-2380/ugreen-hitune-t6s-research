package com.iflytek.sparkchain.core;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Agent {
    private static String TAG = "SparkChain";
    private static AtomicInteger runningCount;
    private AgentType agentType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f22523id;
    private LLM llm;
    private Memory memory;
    private Tools tools;
    private b baseOutput = new b();
    private e result = new e();
    private d event = new d();
    private c error = new c();
    private f syncOutput = new f(this, null);
    private AtomicInteger runningStatus = new AtomicInteger(0);
    private AgentCallbacks agentCallbacks = null;
    private PluginCallbacks pluginCallbacks = null;
    private Object usrContext = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22524a;

        public a(String str) {
            this.f22524a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Agent.this.agentRun(this.f22524a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b implements AgentBaseOutput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22526a = "";

        public b() {
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return this.f22526a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c implements AgentError {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22528a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22529b = "";

        public c() {
        }

        public c a(int i3) {
            this.f22528a = i3;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public int getErrCode() {
            return this.f22528a;
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public String getErrMsg() {
            return this.f22529b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        public c a(String str) {
            this.f22529b = str;
            return this;
        }

        public void a() {
            this.f22528a = 0;
            this.f22529b = "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class d implements AgentEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22530a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22531b = "";

        public d() {
        }

        public d a(int i3) {
            this.f22530a = i3;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AgentEvent
        public int getEventID() {
            return this.f22530a;
        }

        @Override // com.iflytek.sparkchain.core.AgentEvent
        public String getEventMsg() {
            return this.f22531b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        public d a(String str) {
            this.f22531b = str;
            return this;
        }

        public void a() {
            this.f22530a = 0;
            this.f22531b = "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class e implements AgentResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22532a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22533b = "";

        public e() {
        }

        public e a(String str) {
            this.f22532a = str;
            return this;
        }

        public e b(String str) {
            this.f22533b = str;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getRequest() {
            return this.f22532a;
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getResponse() {
            return this.f22533b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        public void a() {
            this.f22532a = "";
            this.f22533b = "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class f implements AgentSyncOutput {
        private f() {
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public int getErrCode() {
            return Agent.this.error.getErrCode();
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public String getErrMsg() {
            return Agent.this.error.getErrMsg();
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getRequest() {
            return Agent.this.result.getRequest();
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getResponse() {
            return Agent.this.result.getResponse();
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        public /* synthetic */ f(Agent agent, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class g implements PluginResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22535a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22536b = "";
        private String c = "";

        public g() {
        }

        public g a(String str) {
            this.f22535a = str;
            return this;
        }

        public g b(String str) {
            this.f22536b = str;
            return this;
        }

        public g c(String str) {
            this.c = str;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getName() {
            return this.f22535a;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getRequest() {
            return this.f22536b;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getResponse() {
            return this.c;
        }
    }

    static {
        try {
            System.loadLibrary("SparkChain");
            Log.v(TAG, "loadLibrary: success");
        } catch (Exception e10) {
            Log.e(TAG, "loadLibrary:" + e10.toString());
        }
        runningCount = new AtomicInteger(0);
    }

    public Agent(AgentType agentType, LLM llm, Tools tools) {
        this.agentType = agentType;
        this.llm = llm;
        this.tools = tools;
        String string = tools.toString();
        Log.v(TAG, "Plugin Info:" + string);
        Log.v(TAG, "Plugin Info  domain:" + this.llm.getParams().getDomain());
        this.f22523id = agentInit(string, this.agentType.getValue(), this.llm.getParams().getDomain());
    }

    public native int agentInit(String str, int i3, String str2);

    public native String agentRun(String str);

    public native int agentUnInit();

    public int arun(String str) {
        return arun(str, null, null);
    }

    public void finalize() throws Throwable {
        super.finalize();
        agentUnInit();
    }

    public void onAgentError(int i3, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            c cVar = new c();
            cVar.a(i3);
            cVar.a(str);
            this.agentCallbacks.onAgentError(cVar, this.usrContext);
        }
        this.runningStatus.set(0);
        runningCount.decrementAndGet();
    }

    public void onAgentEvent(int i3, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            d dVar = new d();
            dVar.a(i3);
            dVar.a(str);
            this.agentCallbacks.onAgentEvent(dVar, this.usrContext);
        }
        if (i3 == 2) {
            this.runningStatus.set(0);
            runningCount.decrementAndGet();
        }
    }

    public void onAgentResult(String str, String str2) {
        if (this.agentCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        e eVar = new e();
        eVar.a(str);
        eVar.b(str2);
        this.agentCallbacks.onAgentResult(eVar, this.usrContext);
    }

    public void onPluginOutput(String str, String str2, String str3) {
        if (this.pluginCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        g gVar = new g();
        gVar.a(str);
        gVar.b(str2);
        gVar.c(str3);
        this.pluginCallbacks.onPluginOutput(gVar, this.usrContext);
    }

    public String pluginRun(String str, String str2) {
        Log.i(TAG, "agent plugin called start: " + str);
        if (this.tools == null) {
            Log.e(TAG, "tools is null");
        }
        this.tools.getPlugin(str);
        Log.e(TAG, "plugin not found");
        return "plugin not found";
    }

    public void registerAgentCallbacks(AgentCallbacks agentCallbacks) {
        this.agentCallbacks = agentCallbacks;
    }

    public void registerPluginCallbacks(PluginCallbacks pluginCallbacks) {
        this.pluginCallbacks = pluginCallbacks;
    }

    public AgentSyncOutput run(String str) {
        return run(str, null);
    }

    public int arun(String str, Memory memory) {
        return arun(str, null, memory);
    }

    public AgentSyncOutput run(String str, Memory memory) {
        String str2;
        c cVar;
        int i3;
        if (memory != null) {
            this.memory = memory;
        }
        this.result.a();
        this.event.a();
        this.error.a();
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            this.error.a(initCode);
            this.error.a("SparkChain not init");
        } else {
            if (this.runningStatus.get() != 0) {
                str2 = "llm inst is running";
                Log.e(TAG, "llm inst is running");
                cVar = this.error;
                i3 = 20107;
            } else if (runningCount.get() >= 2) {
                str2 = "llm concurrent overflow";
                Log.e(TAG, "llm concurrent overflow");
                cVar = this.error;
                i3 = 20108;
            } else {
                this.runningStatus.set(1);
                runningCount.incrementAndGet();
                String strAgentRun = agentRun(str);
                Log.d(TAG, "agentRun ret:" + strAgentRun);
                String[] strArrSplit = strAgentRun.split(";");
                int i10 = Integer.parseInt(strArrSplit[0]);
                String str3 = strArrSplit[1];
                if (i10 != 0) {
                    this.error.a(i10);
                    this.error.a(str3);
                } else {
                    this.result.a(str);
                    this.result.b(str3);
                }
                this.runningStatus.set(0);
                runningCount.decrementAndGet();
            }
            cVar.a(i3);
            this.error.a(str2);
        }
        return this.syncOutput;
    }

    public int arun(String str, Object obj) {
        return arun(str, obj, null);
    }

    public int arun(String str, Object obj, Memory memory) {
        if (obj != null) {
            this.usrContext = obj;
        }
        if (memory != null) {
            this.memory = memory;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        if (this.runningStatus.get() != 0) {
            return 20107;
        }
        if (runningCount.get() >= 2) {
            return 20108;
        }
        this.runningStatus.set(2);
        runningCount.incrementAndGet();
        new Thread(new a(str)).start();
        return 0;
    }
}
