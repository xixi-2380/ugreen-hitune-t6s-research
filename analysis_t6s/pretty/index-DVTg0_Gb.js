import {
  X as se,
  Y as ie,
  Z as re,
  bE as ue,
  e as c,
  a1 as de,
  a0 as q,
  b3 as ce,
  bF as ge,
  a6 as ve,
  Q as J,
  _ as fe,
  g as M,
  c as z,
  S as me,
  j as pe,
  o as N,
  a as U,
  b as r,
  m as O,
  t as L,
  q as P,
  p as T,
  d as ye,
  bG as we,
  s,
  G as be,
  bi as ke,
  aB as xe
} from "./index-BoplerB3.js";
const [Ie, Ve] = se("form"), Me = {
  colon: Boolean,
  disabled: Boolean,
  readonly: Boolean,
  required: [Boolean, String],
  showError: Boolean,
  labelWidth: de,
  labelAlign: String,
  inputAlign: String,
  scrollToError: Boolean,
  scrollToErrorPosition: String,
  validateFirst: Boolean,
  submitOnEnter: q,
  showErrorMessage: q,
  errorMessageAlign: String,
  validateTrigger: {
    type: [String, Array],
    default: "onBlur"
  }
};
var Pe = ie({
  name: Ie,
  props: Me,
  emits: ["submit", "failed"],
  setup(V, {
    emit: t,
    slots: h
  }) {
    const {
      children: p,
      linkChildren: k
    } = re(ge), f = u => u ? p.filter(o => u.includes(o.name)) : p, n = u => new Promise((o, v) => {
      const x = [];
      f(u).reduce((E, F) => E.then(() => {
        if (!x.length) return F.validate().then(C => {
          C && x.push(C)
        })
      }), Promise.resolve()).then(() => {
        x.length ? v(x) : o()
      })
    }), l = u => new Promise((o, v) => {
      const x = f(u);
      Promise.all(x.map(R => R.validate())).then(R => {
        R = R.filter(Boolean), R.length ? v(R) : o()
      })
    }), i = u => {
      const o = p.find(v => v.name === u);
      return o ? new Promise((v, x) => {
        o.validate().then(R => {
          R ? x(R) : v()
        })
      }) : Promise.reject()
    }, m = u => typeof u == "string" ? i(u) : V.validateFirst ? n(u) : l(u), D = u => {
      typeof u == "string" && (u = [u]), f(u).forEach(v => {
        v.resetValidation()
      })
    }, b = () => p.reduce((u, o) => (u[o.name] = o.getValidationStatus(), u), {}), $ = (u, o) => {
      p.some(v => v.name === u ? (v.$el.scrollIntoView(o), !0) : !1)
    }, S = () => p.reduce((u, o) => (o.name !== void 0 && (u[o.name] = o.formValue.value), u), {}), I = () => {
      const u = S();
      m().then(() => t("submit", u)).catch(o => {
        t("failed", {
          values: u,
          errors: o
        });
        const {
          scrollToError: v,
          scrollToErrorPosition: x
        } = V;
        v && o[0].name && $(o[0].name, x ? {
          block: x
        } : void 0)
      })
    }, A = u => {
      ce(u), I()
    };
    return k({
      props: V
    }), ue({
      submit: I,
      validate: m,
      getValues: S,
      scrollToField: $,
      resetValidation: D,
      getValidationStatus: b
    }), () => {
      var u;
      return c("form", {
        class: Ve(),
        onSubmit: A
      }, [(u = h.default) == null ? void 0 : u.call(h)])
    }
  }
});
const he = ve(Pe),
  g = {
    recordings: [],
    translation: [],
    nextRecordingId: 1,
    nextTranslationId: 1
  };

function Te(V) {
  const t = V.data.data,
    {
      requestId: h,
      operation: p,
      table: k
    } = t;
  console.log("【Mock APP】收到请求:", {
    requestId: h,
    operation: p,
    table: k,
    requestData: t
  });
  try {
    let f = null;
    switch (p) {
      case "init":
        console.log("【Mock APP】初始化数据库"), f = {
          success: !0
        };
        break;
      case "insert":
        if (k === "recordings") {
          const n = g.nextRecordingId++;
          g.recordings.push({
            id: n,
            ...t.data
          }), f = {
            id: n
          }, console.log("【Mock APP】插入录音:", n, t.data)
        } else if (k === "translation") {
          const n = g.nextTranslationId++,
            l = {
              id: n,
              ...t.data
            };
          g.translation.push(l), f = {
            id: n
          }, console.log("【Mock APP】插入翻译:", n, "数据:", l)
        }
        break;
      case "delete":
        if (k === "recordings") {
          const n = g.recordings.length;
          g.recordings = g.recordings.filter(l => l.id !== t.where.id), g.translation = g.translation.filter(l => l.recordingId !== t.where.id), console.log("【Mock APP】删除录音:", t.where.id, "删除数量:", n - g.recordings.length)
        } else if (k === "translation") {
          const n = g.translation.length;
          g.translation = g.translation.filter(l => t.where.id ? l.id !== t.where.id : t.where.recordingId ? l.recordingId !== t.where.recordingId : !0), console.log("【Mock APP】删除翻译，删除数量:", n - g.translation.length)
        }
        f = {};
        break;
      case "query":
        if (k === "recordings") {
          let n = [...g.recordings];
          const l = t.params || {};
          if (l.type && (n = n.filter(i => i.type === l.type)), l.keyword) {
            const i = l.keyword.toLowerCase();
            n = n.filter(m => {
              const D = (m.name || "").toLowerCase(),
                b = (m.text || "").toLowerCase();
              return D.includes(i) || b.includes(i)
            })
          }
          if (n.sort((i, m) => m.startTime - i.startTime), l.page && l.limit) {
            const i = (l.page - 1) * l.limit;
            n = n.slice(i, i + l.limit)
          } else l.limit && (n = n.slice(0, l.limit));
          n.forEach(i => {
            i.textList && typeof i.textList != "string" && (i.textList = JSON.stringify(i.textList)), i.device && typeof i.device != "string" && (i.device = JSON.stringify(i.device))
          }), f = {
            list: n
          }, console.log("【Mock APP】查询录音，返回:", n.length, "条")
        } else if (k === "translation") {
          const n = t.params || {};
          let l = null;
          n.recordingId && n.language ? l = g.translation.find(i => i.recordingId === n.recordingId && i.language === n.language) : n.recordingId && (l = g.translation.find(i => i.recordingId === n.recordingId)), l && l.textList && typeof l.textList != "string" && (console.warn("【Mock APP】textList 不是字符串，进行序列化:", l.textList), l.textList = JSON.stringify(l.textList)), f = {
            record: l || null
          }, console.log("【Mock APP】查询翻译:", l ? "找到" : "未找到", l)
        }
        break;
      case "queryFirst":
        if (k === "translation") {
          const n = t.params || {},
            l = g.translation.find(i => i.recordingId === n.recordingId);
          l && l.textList && typeof l.textList != "string" && (console.warn("【Mock APP】textList 不是字符串，进行序列化:", l.textList), l.textList = JSON.stringify(l.textList)), f = {
            record: l || null
          }, console.log("【Mock APP】查询第一条翻译:", l ? "找到" : "未找到", l)
        }
        break;
      case "detail":
        if (k === "recordings") {
          const n = g.recordings.find(l => l.id === t.id);
          n && (n.textList && typeof n.textList != "string" && (n.textList = JSON.stringify(n.textList)), n.device && typeof n.device != "string" && (n.device = JSON.stringify(n.device))), f = {
            record: n || null
          }, console.log("【Mock APP】获取录音详情:", t.id, n ? "找到" : "未找到")
        } else if (k === "translation") {
          const n = g.translation.find(l => l.id === t.id);
          n && n.textList && typeof n.textList != "string" && (n.textList = JSON.stringify(n.textList)), f = {
            record: n || null
          }, console.log("【Mock APP】获取翻译详情:", t.id, n ? "找到" : "未找到")
        }
        break;
      case "update":
        if (k === "recordings") {
          const n = g.recordings.find(l => l.id === t.where.id);
          n && (Object.assign(n, t.data), console.log("【Mock APP】更新录音:", t.where.id))
        } else if (k === "translation") {
          const n = g.translation.find(l => l.id === t.where.id);
          n && (Object.assign(n, t.data), console.log("【Mock APP】更新翻译:", t.where.id))
        }
        f = {};
        break;
      case "stats":
        if (k === "recordings") {
          const n = g.recordings.length,
            l = g.recordings.reduce((i, m) => i + (m.fileSize || 0), 0);
          f = {
            totalCount: n,
            totalSize: l
          }, console.log("【Mock APP】统计录音:", n, "条, 总大小:", l)
        }
        break;
      case "maxNameIndex":
        if (k === "recordings") {
          const n = g.recordings.filter(i => i.type === t.type),
            l = n.length > 0 ? Math.max(...n.map(i => i.nameIndex || 0)) : 0;
          f = {
            maxNameIndex: l
          }, console.log("【Mock APP】获取最大索引, 类型:", t.type, "最大值:", l)
        }
        break;
      default:
        throw new Error("未知操作: ".concat(p))
    }
    setTimeout(() => {
      J.emit("appDatabaseResponse", {
        requestId: h,
        success: !0,
        data: f
      }), console.log("【Mock APP】发送响应:", {
        requestId: h,
        success: !0
      })
    }, 100)
  } catch (f) {
    console.error("【Mock APP】处理请求失败:", f), setTimeout(() => {
      J.emit("appDatabaseResponse", {
        requestId: h,
        success: !1,
        error: f.message
      })
    }, 100)
  }
}

function _() {
  typeof window < "u" && (window.uni = window.uni || {}, window.uni.postMessageBackup = window.uni.postMessage, window.uni.postMessage = V => {
    var t;
    console.log("【Mock uni.postMessage】收到消息:", V), (V == null || (t = V.data) === null || t === void 0 ? void 0 : t.type) === "recording-db-operation" && Te(V)
  }, console.log("【Mock APP】已启用，可以在浏览器中测试数据库操作"))
}

function W() {
  var V;
  typeof window < "u" && (V = window.uni) !== null && V !== void 0 && V.postMessage && window.uni.postMessageBackup && (window.uni.postMessage = window.uni.postMessageBackup, console.log("【Mock APP】已禁用"))
}

function Re() {
  g.recordings = [], g.translation = [], g.nextRecordingId = 1, g.nextTranslationId = 1, console.log("【Mock APP】数据已清空")
}

function Ae() {
  return {
    recordings: [...g.recordings],
    translation: [...g.translation]
  }
}
const $e = {
    class: "database-test-page"
  },
  De = {
    class: "content-area"
  },
  Se = {
    class: "header"
  },
  Le = {
    class: "header-top"
  },
  Be = {
    class: "header-badges"
  },
  Ce = {
    key: 0,
    class: "env-tag browser"
  },
  Ne = {
    key: 1,
    class: "env-tag webview"
  },
  Ue = {
    class: "header-controls"
  },
  Ee = {
    class: "section"
  },
  Fe = {
    class: "section"
  },
  ze = {
    class: "operation-group"
  },
  Oe = {
    class: "operation-group"
  },
  qe = {
    class: "query-controls"
  },
  Je = {
    class: "operation-group"
  },
  _e = {
    class: "operation-group"
  },
  We = {
    class: "operation-group"
  },
  je = {
    class: "operation-group"
  },
  Ge = {
    class: "operation-group"
  },
  Qe = {
    class: "section"
  },
  Ye = {
    class: "operation-group"
  },
  Ke = {
    class: "operation-group"
  },
  Xe = {
    class: "operation-group"
  },
  Ze = {
    class: "window-header"
  },
  He = {
    class: "window-controls"
  },
  el = ["disabled"],
  ll = ["title"],
  tl = ["title"],
  al = {
    class: "window-content"
  },
  nl = {
    class: "result-box"
  },
  ol = {
    __name: "index",
    setup(V) {
      const t = M(null),
        h = M("disconnected"),
        p = M(!1),
        k = z(() => ({
          disconnected: "未连接",
          connecting: "连接中...",
          connected: "已连接",
          error: "连接失败"
        })[h.value] || "未知"),
        f = z(() => {
          if (typeof window > "u") return !1;
          const a = window.navigator.userAgent;
          return /Chrome\/[\d.]+|Firefox\/[\d.]+|Version\/[\d.]+ Safari|Edg\/[\d.]+/.test(a) ? !1 : /Mobile\/[\w]+/.test(a)
        }),
        n = z(() => !f.value),
        l = M({
          init: !1,
          addRecording: !1,
          query: !1,
          detail: !1,
          update: !1,
          delete: !1,
          stats: !1,
          maxIndex: !1,
          addTranslation: !1,
          getTranslation: !1,
          firstTranslation: !1
        }),
        i = M({
          name: "",
          type: "1",
          text: "这是一段测试录音的文本内容"
        }),
        m = M({
          type: "",
          keyword: "",
          page: "",
          limit: "10"
        }),
        D = M(""),
        b = M({
          id: "",
          name: "",
          summary: ""
        }),
        $ = M(""),
        S = M("1"),
        I = M({
          recordingId: "",
          language: "en",
          text: "This is a test translation"
        }),
        A = M({
          recordingId: "",
          language: "en"
        }),
        u = M(""),
        o = M("等待操作..."),
        v = M(!1),
        x = M(!1);

      function R() {
        v.value = !v.value, v.value && (x.value = !1)
      }

      function E() {
        x.value = !x.value
      }
      async function F() {
        l.value.init = !0, h.value = "connecting", o.value = "正在初始化数据库...", v.value = !1;
        try {
          if (console.log("【测试页面】开始创建数据库实例"), t.value = new we("test_user_123"), console.log("【测试页面】开始初始化数据库"), await t.value.init(), console.log("【测试页面】验证初始化结果:"), console.log("- appAdapter:", t.value.appAdapter), console.log("- tRecordings:", t.value.tRecordings), console.log("- tTranslation:", t.value.tTranslation), !t.value.tRecordings || !t.value.tTranslation) throw new Error("数据库表实例创建失败");
          h.value = "connected", o.value = "✅ 数据库初始化成功！\n\n详细信息：\n- appAdapter: 已创建\n- tRecordings: 已创建\n- tTranslation: 已创建", s("数据库初始化成功")
        } catch (a) {
          h.value = "error", o.value = "❌ 初始化失败：".concat(a.message, "\n\n请查看控制台获取详细信息"), s("初始化失败"), console.error("数据库初始化失败:", a), console.error("错误堆栈:", a.stack), t.value = null
        } finally {
          l.value.init = !1
        }
      }
      async function C() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        l.value.addRecording = !0, o.value = "正在添加录音...", v.value = !1;
        try {
          const a = parseInt(i.value.type) || 1;
          let e = i.value.name,
            w = 1;
          if (e) w = await t.value.tRecordings.getMaxNameIndex(a) + 1;
          else {
            const B = await t.value.tRecordings.generateRecordingNameAndIndex(a);
            e = B.name, w = B.nameIndex
          }
          const y = await t.value.tRecordings.addRecording({
            name: e,
            type: a,
            nameIndex: w,
            startTime: Date.now(),
            duration: 6e4,
            text: i.value.text || "这是测试录音",
            textList: [{
              time: 0,
              text: "第一段文本"
            }, {
              time: 5e3,
              text: "第二段文本"
            }],
            summary: "测试摘要",
            filePath: "/test/path/recording.mp3",
            fileSize: 1024e3,
            inputLanguage: null,
            outputLanguage: null,
            device: {
              name: "T6",
              mac: "24:00:12:34:56:78"
            }
          });
          o.value = "✅ 添加成功！\n录音ID: ".concat(y, "\n录音名称: ").concat(e, "\n索引: ").concat(w), s("添加成功"), i.value.name = ""
        } catch (a) {
          o.value = "❌ 添加失败：".concat(a.message), s("添加失败"), console.error("添加录音失败:", a)
        } finally {
          l.value.addRecording = !1
        }
      }
      async function j() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        l.value.query = !0, o.value = "正在查询录音列表...";
        try {
          const a = {
              type: m.value.type ? parseInt(m.value.type) : null,
              keyword: m.value.keyword || "",
              page: m.value.page ? parseInt(m.value.page) : null,
              limit: parseInt(m.value.limit) || 10
            },
            e = await t.value.tRecordings.queryRecordings(a);
          o.value = "✅ 查询成功！\n共找到 ".concat(e.length, " 条录音\n\n").concat(JSON.stringify(e, null, 2)), s("找到 ".concat(e.length, " 条录音"))
        } catch (a) {
          o.value = "❌ 查询失败：".concat(a.message), s("查询失败"), console.error("查询录音失败:", a)
        } finally {
          l.value.query = !1
        }
      }
      async function G() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        if (!D.value) {
          s("请输入录音ID");
          return
        }
        l.value.detail = !0, o.value = "正在获取录音详情...";
        try {
          const a = D.value,
            e = await t.value.tRecordings.getRecordingDetail(a);
          e ? (o.value = "✅ 获取成功！\n\n".concat(JSON.stringify(e, null, 2)), s("获取成功")) : (o.value = "❌ 未找到ID为 ".concat(a, " 的录音"), s("未找到录音"))
        } catch (a) {
          o.value = "❌ 获取失败：".concat(a.message), s("获取失败"), console.error("获取详情失败:", a)
        } finally {
          l.value.detail = !1
        }
      }
      async function Q() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        if (!b.value.id) {
          s("请输入录音ID");
          return
        }
        if (!b.value.name && !b.value.summary) {
          s("请至少填写一个要更新的字段");
          return
        }
        l.value.update = !0, o.value = "正在更新录音...";
        try {
          const a = b.value.id,
            e = {};
          b.value.name && (e.name = b.value.name), b.value.summary && (e.summary = b.value.summary), await t.value.tRecordings.updateRecording(a, e), o.value = "✅ 更新成功！\n录音ID: ".concat(a, "\n更新字段: ").concat(JSON.stringify(e, null, 2)), s("更新成功"), b.value = {
            id: "",
            name: "",
            summary: ""
          }
        } catch (a) {
          o.value = "❌ 更新失败：".concat(a.message), s("更新失败"), console.error("更新录音失败:", a)
        } finally {
          l.value.update = !1
        }
      }
      async function Y() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        if (!$.value) {
          s("请输入录音ID");
          return
        }
        if (await be({
            title: "确认删除",
            message: "确定要删除ID为 ".concat($.value, " 的录音吗？")
          }).catch(() => !1)) {
          l.value.delete = !0, o.value = "正在删除录音...";
          try {
            const e = $.value;
            await t.value.tRecordings.deleteRecording(e), o.value = "✅ 删除成功！\n已删除ID为 ".concat(e, " 的录音"), s("删除成功"), $.value = ""
          } catch (e) {
            o.value = "❌ 删除失败：".concat(e.message), s("删除失败"), console.error("删除录音失败:", e)
          } finally {
            l.value.delete = !1
          }
        }
      }
      async function K() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        l.value.stats = !0, o.value = "正在获取统计信息...";
        try {
          const a = await t.value.tRecordings.getRecordingStats();
          o.value = "✅ 获取成功！\n\n录音总数: ".concat(a.totalCount, "\n总大小: ").concat((a.totalSize / 1024 / 1024).toFixed(2), " MB (").concat(a.totalSize, " 字节)"), s("获取成功")
        } catch (a) {
          o.value = "❌ 获取失败：".concat(a.message), s("获取失败"), console.error("获取统计失败:", a)
        } finally {
          l.value.stats = !1
        }
      }
      async function X() {
        if (!t.value || !t.value.tRecordings) {
          s("请先初始化数据库");
          return
        }
        if (!S.value) {
          s("请输入录音类型");
          return
        }
        l.value.maxIndex = !0, o.value = "正在获取最大索引...";
        try {
          const a = parseInt(S.value),
            e = await t.value.tRecordings.getMaxNameIndex(a);
          o.value = "✅ 获取成功！\n\n类型 ".concat(a, " 的最大nameIndex: ").concat(e, "\n下一个索引将是: ").concat(e + 1), s("获取成功")
        } catch (a) {
          o.value = "❌ 获取失败：".concat(a.message), s("获取失败"), console.error("获取最大索引失败:", a)
        } finally {
          l.value.maxIndex = !1
        }
      }
      async function Z() {
        if (!t.value || !t.value.tTranslation) {
          s("请先初始化数据库");
          return
        }
        if (!I.value.recordingId || !I.value.language) {
          s("请填写录音ID和语言");
          return
        }
        l.value.addTranslation = !0, o.value = "正在添加翻译...";
        try {
          const a = await t.value.tTranslation.addTranslation({
            recordingId: I.value.recordingId,
            language: I.value.language,
            text: I.value.text || "Test translation",
            textList: [{
              time: 0,
              text: "First paragraph"
            }, {
              time: 5e3,
              text: "Second paragraph"
            }]
          });
          o.value = "✅ 添加成功！\n翻译ID: ".concat(a, "\n录音ID: ").concat(I.value.recordingId, "\n语言: ").concat(I.value.language), s("添加成功"), I.value = {
            recordingId: "",
            language: "en",
            text: "This is a test translation"
          }
        } catch (a) {
          o.value = "❌ 添加失败：".concat(a.message), s("添加失败"), console.error("添加翻译失败:", a)
        } finally {
          l.value.addTranslation = !1
        }
      }
      async function H() {
        if (!t.value || !t.value.tTranslation) {
          s("请先初始化数据库");
          return
        }
        if (!A.value.recordingId || !A.value.language) {
          s("请填写录音ID和语言");
          return
        }
        l.value.getTranslation = !0, o.value = "正在查询翻译...";
        try {
          const a = A.value.recordingId,
            e = await t.value.tTranslation.getTranslationByRecordingIdAndLanguage(a, A.value.language);
          e ? (o.value = "✅ 查询成功！\n\n".concat(JSON.stringify(e, null, 2)), s("查询成功")) : (o.value = "❌ 未找到录音ID ".concat(a, " 的 ").concat(A.value.language, " 翻译"), s("未找到翻译"))
        } catch (a) {
          o.value = "❌ 查询失败：".concat(a.message), s("查询失败"), console.error("查询翻译失败:", a)
        } finally {
          l.value.getTranslation = !1
        }
      }
      async function ee() {
        if (!t.value || !t.value.tTranslation) {
          s("请先初始化数据库");
          return
        }
        if (!u.value) {
          s("请输入录音ID");
          return
        }
        l.value.firstTranslation = !0, o.value = "正在查询第一条翻译...";
        try {
          const a = u.value,
            e = await t.value.tTranslation.getFirstTranslationByRecordingId(a);
          e ? (o.value = "✅ 查询成功！\n\n".concat(JSON.stringify(e, null, 2)), s("查询成功")) : (o.value = "❌ 未找到录音ID ".concat(a, " 的翻译"), s("未找到翻译"))
        } catch (a) {
          o.value = "❌ 查询失败：".concat(a.message), s("查询失败"), console.error("查询第一条翻译失败:", a)
        } finally {
          l.value.firstTranslation = !1
        }
      }

      function le() {
        o.value = "等待操作..."
      }
      me(() => {
        t.value && t.value.closeDB()
      });

      function te() {
        if (f.value && !p.value) {
          s("WebView 环境中建议使用真实 APP 存储");
          return
        }
        p.value = !p.value, p.value ? (_(), s("Mock 模式已启用"), o.value = '✅ Mock 模式已启用\n\n现在可以在浏览器中测试数据库操作了\n\n请点击"初始化数据库"开始') : (W(), s("Mock 模式已禁用"), o.value = "❌ Mock 模式已禁用\n\n现在将使用真实的 APP 存储", t.value && (t.value.closeDB(), t.value = null), h.value = "disconnected")
      }

      function ae() {
        if (console.log("【测试页面】========== 环境检测 =========="), console.log("【测试页面】UserAgent:", navigator.userAgent), console.log("【测试页面】检测结果:", f.value ? "APP WebView" : "浏览器"), console.log("【测试页面】================================"), n.value) {
          p.value = !0;
          try {
            _(), o.value = '🌐 浏览器环境\n\n✅ 已自动启用 Mock 模式\n数据存储在内存中，刷新后清空\n\n请点击"初始化数据库"开始测试'
          } catch (a) {
            console.error("【测试页面】启用 Mock 失败:", a), o.value = "❌ Mock 模式启动失败\n\n" + a.message
          }
        } else {
          p.value = !1;
          try {
            W(), o.value = '📱 APP WebView 环境\n\n✅ 使用真实 APP 存储\n数据将持久化保存\n\n请点击"初始化数据库"开始'
          } catch (a) {
            console.error("【测试页面】环境初始化失败:", a), o.value = "❌ 环境初始化失败\n\n" + a.message
          }
        }
      }

      function ne() {
        Re(), s("Mock 数据已清空"), o.value = "🗑️ Mock 数据已清空"
      }

      function oe() {
        const a = Ae();
        o.value = "📊 Mock 数据库内容：\n\n录音数量: ".concat(a.recordings.length, "\n翻译数量: ").concat(a.translation.length, "\n\n详细数据:\n").concat(JSON.stringify(a, null, 2))
      }
      return pe(() => {
        ae()
      }), (a, e) => {
        const w = ke,
          y = xe,
          B = he;
        return N(), U("div", $e, [r("div", De, [r("div", Se, [r("div", Le, [e[19] || (e[19] = r("h2", null, "录音数据库操作测试", -1)), r("div", Be, [n.value ? (N(), U("span", Ce, "🌐 浏览器")) : (N(), U("span", Ne, "📱 APP")), r("span", {
          class: O(["status-badge", h.value])
        }, L(k.value), 3), r("span", {
          class: O(["env-badge", {
            mock: p.value
          }])
        }, L(p.value ? "Mock 模式" : "APP 模式"), 3)])]), r("div", Ue, [c(w, {
          type: p.value ? "warning" : "default",
          onClick: te,
          size: "small"
        }, {
          default: P(() => [T(L(p.value ? "禁用 Mock" : "启用 Mock"), 1)]),
          _: 1
        }, 8, ["type"]), c(w, {
          type: "default",
          onClick: ne,
          size: "small",
          disabled: !p.value
        }, {
          default: P(() => e[20] || (e[20] = [T(" 清空数据 ")])),
          _: 1
        }, 8, ["disabled"]), c(w, {
          type: "default",
          onClick: oe,
          size: "small",
          disabled: !p.value
        }, {
          default: P(() => e[21] || (e[21] = [T(" 查看数据 ")])),
          _: 1
        }, 8, ["disabled"])])]), r("div", Ee, [e[23] || (e[23] = r("h3", null, "1. 初始化数据库", -1)), c(w, {
          type: "primary",
          onClick: F,
          loading: l.value.init
        }, {
          default: P(() => e[22] || (e[22] = [T(" 初始化数据库 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Fe, [e[38] || (e[38] = r("h3", null, "2. 录音操作", -1)), r("div", ze, [e[25] || (e[25] = r("h4", null, "2.1 添加录音", -1)), c(B, null, {
          default: P(() => [c(y, {
            modelValue: i.value.name,
            "onUpdate:modelValue": e[0] || (e[0] = d => i.value.name = d),
            label: "录音名称",
            placeholder: "留空自动生成"
          }, null, 8, ["modelValue"]), c(y, {
            modelValue: i.value.type,
            "onUpdate:modelValue": e[1] || (e[1] = d => i.value.type = d),
            label: "录音类型",
            type: "number",
            placeholder: "1-现场 2-通话 3-传译"
          }, null, 8, ["modelValue"]), c(y, {
            modelValue: i.value.text,
            "onUpdate:modelValue": e[2] || (e[2] = d => i.value.text = d),
            label: "录音文本",
            type: "textarea",
            rows: "2"
          }, null, 8, ["modelValue"])]),
          _: 1
        }), c(w, {
          type: "success",
          block: "",
          onClick: C,
          loading: l.value.addRecording
        }, {
          default: P(() => e[24] || (e[24] = [T(" 添加录音 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Oe, [e[27] || (e[27] = r("h4", null, "2.2 查询录音列表", -1)), r("div", qe, [c(y, {
          modelValue: m.value.type,
          "onUpdate:modelValue": e[3] || (e[3] = d => m.value.type = d),
          label: "类型筛选",
          type: "number",
          placeholder: "留空查询所有"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: m.value.keyword,
          "onUpdate:modelValue": e[4] || (e[4] = d => m.value.keyword = d),
          label: "搜索关键词",
          placeholder: "搜索名称或文本"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: m.value.page,
          "onUpdate:modelValue": e[5] || (e[5] = d => m.value.page = d),
          label: "页码",
          type: "number",
          placeholder: "留空不分页"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: m.value.limit,
          "onUpdate:modelValue": e[6] || (e[6] = d => m.value.limit = d),
          label: "每页数量",
          type: "number",
          placeholder: "默认10条"
        }, null, 8, ["modelValue"])]), c(w, {
          type: "primary",
          block: "",
          onClick: j,
          loading: l.value.query
        }, {
          default: P(() => e[26] || (e[26] = [T(" 查询录音列表 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Je, [e[29] || (e[29] = r("h4", null, "2.3 获取录音详情", -1)), c(y, {
          modelValue: D.value,
          "onUpdate:modelValue": e[7] || (e[7] = d => D.value = d),
          label: "录音ID",
          type: "text",
          placeholder: "输入录音ID"
        }, null, 8, ["modelValue"]), c(w, {
          type: "primary",
          block: "",
          onClick: G,
          loading: l.value.detail
        }, {
          default: P(() => e[28] || (e[28] = [T(" 获取详情 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", _e, [e[31] || (e[31] = r("h4", null, "2.4 更新录音", -1)), c(y, {
          modelValue: b.value.id,
          "onUpdate:modelValue": e[8] || (e[8] = d => b.value.id = d),
          label: "录音ID",
          type: "text",
          placeholder: "输入录音ID"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: b.value.name,
          "onUpdate:modelValue": e[9] || (e[9] = d => b.value.name = d),
          label: "新名称",
          placeholder: "修改名称"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: b.value.summary,
          "onUpdate:modelValue": e[10] || (e[10] = d => b.value.summary = d),
          label: "新摘要",
          type: "textarea",
          rows: "2"
        }, null, 8, ["modelValue"]), c(w, {
          type: "warning",
          block: "",
          onClick: Q,
          loading: l.value.update
        }, {
          default: P(() => e[30] || (e[30] = [T(" 更新录音 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", We, [e[33] || (e[33] = r("h4", null, "2.5 删除录音", -1)), c(y, {
          modelValue: $.value,
          "onUpdate:modelValue": e[11] || (e[11] = d => $.value = d),
          label: "录音ID",
          type: "text",
          placeholder: "输入要删除的录音ID"
        }, null, 8, ["modelValue"]), c(w, {
          type: "danger",
          block: "",
          onClick: Y,
          loading: l.value.delete
        }, {
          default: P(() => e[32] || (e[32] = [T(" 删除录音 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", je, [e[35] || (e[35] = r("h4", null, "2.6 统计信息", -1)), c(w, {
          type: "primary",
          block: "",
          onClick: K,
          loading: l.value.stats
        }, {
          default: P(() => e[34] || (e[34] = [T(" 获取统计信息 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Ge, [e[37] || (e[37] = r("h4", null, "2.7 获取最大nameIndex", -1)), c(y, {
          modelValue: S.value,
          "onUpdate:modelValue": e[12] || (e[12] = d => S.value = d),
          label: "录音类型",
          type: "number",
          placeholder: "1-现场 2-通话 3-传译"
        }, null, 8, ["modelValue"]), c(w, {
          type: "primary",
          block: "",
          onClick: X,
          loading: l.value.maxIndex
        }, {
          default: P(() => e[36] || (e[36] = [T(" 获取最大索引 ")])),
          _: 1
        }, 8, ["loading"])])]), r("div", Qe, [e[45] || (e[45] = r("h3", null, "3. 翻译操作", -1)), r("div", Ye, [e[40] || (e[40] = r("h4", null, "3.1 添加翻译", -1)), c(B, null, {
          default: P(() => [c(y, {
            modelValue: I.value.recordingId,
            "onUpdate:modelValue": e[13] || (e[13] = d => I.value.recordingId = d),
            label: "录音ID",
            type: "text"
          }, null, 8, ["modelValue"]), c(y, {
            modelValue: I.value.language,
            "onUpdate:modelValue": e[14] || (e[14] = d => I.value.language = d),
            label: "语言",
            placeholder: "如: en, zh"
          }, null, 8, ["modelValue"]), c(y, {
            modelValue: I.value.text,
            "onUpdate:modelValue": e[15] || (e[15] = d => I.value.text = d),
            label: "翻译文本",
            type: "textarea",
            rows: "2"
          }, null, 8, ["modelValue"])]),
          _: 1
        }), c(w, {
          type: "success",
          block: "",
          onClick: Z,
          loading: l.value.addTranslation
        }, {
          default: P(() => e[39] || (e[39] = [T(" 添加翻译 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Ke, [e[42] || (e[42] = r("h4", null, "3.2 查询翻译", -1)), c(y, {
          modelValue: A.value.recordingId,
          "onUpdate:modelValue": e[16] || (e[16] = d => A.value.recordingId = d),
          label: "录音ID",
          type: "text"
        }, null, 8, ["modelValue"]), c(y, {
          modelValue: A.value.language,
          "onUpdate:modelValue": e[17] || (e[17] = d => A.value.language = d),
          label: "语言",
          placeholder: "如: en, zh"
        }, null, 8, ["modelValue"]), c(w, {
          type: "primary",
          block: "",
          onClick: H,
          loading: l.value.getTranslation
        }, {
          default: P(() => e[41] || (e[41] = [T(" 查询翻译 ")])),
          _: 1
        }, 8, ["loading"])]), r("div", Xe, [e[44] || (e[44] = r("h4", null, "3.3 查询第一条翻译", -1)), c(y, {
          modelValue: u.value,
          "onUpdate:modelValue": e[18] || (e[18] = d => u.value = d),
          label: "录音ID",
          type: "text"
        }, null, 8, ["modelValue"]), c(w, {
          type: "primary",
          block: "",
          onClick: ee,
          loading: l.value.firstTranslation
        }, {
          default: P(() => e[43] || (e[43] = [T(" 查询第一条翻译 ")])),
          _: 1
        }, 8, ["loading"])])])]), r("div", {
          class: O(["result-floating-window", {
            minimized: v.value,
            maximized: x.value
          }])
        }, [r("div", Ze, [e[46] || (e[46] = r("span", {
          class: "window-title"
        }, "📊 操作结果", -1)), r("div", He, [r("button", {
          class: "icon-btn",
          onClick: le,
          disabled: v.value,
          title: "清空"
        }, " ❎ ", 8, el), v.value ? ye("", !0) : (N(), U("button", {
          key: 0,
          class: "icon-btn",
          onClick: E,
          title: x.value ? "还原" : "最大化"
        }, L(x.value ? "🔽" : "🔼"), 9, ll)), r("button", {
          class: "icon-btn",
          onClick: R,
          title: v.value ? "展开" : "最小化"
        }, L(v.value ? "⬆️" : "⬇️"), 9, tl)])]), r("div", al, [r("div", nl, [r("pre", null, L(o.value), 1)])])], 2)])
      }
    }
  },
  il = fe(ol, [
    ["__scopeId", "data-v-31c17f37"]
  ]);
export {
  il as
  default
};