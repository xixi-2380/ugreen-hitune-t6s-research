import {
  _ as z,
  g as v,
  c as U,
  j as A,
  Q as w,
  S as G,
  o as S,
  a as C,
  b as n,
  t as N,
  bn as B,
  bB as _,
  F as j,
  r as O,
  m as V,
  d as F,
  ah as K
} from "./index-BoplerB3.js";
import {
  i as Y,
  d as H,
  m as J
} from "./migration-C6mgnMOT.js";
async function Q(x, y) {
  const E = {
      numUsers: 3,
      recordingsPerUser: 500,
      translationsPerUser: 500
    },
    g = typeof x == "function",
    c = g ? E : {
      ...E,
      ...x || {}
    },
    r = g ? x : y;
  try {
    const m = await Y(),
      f = Array.from({
        length: Math.max(1, c.numUsers | 0)
      }, (u, d) => "user".concat(String(d + 1).padStart(3, "0")));
    for (let u = 0; u < f.length; u++) {
      const d = f[u];
      r && r({
        type: "info",
        title: "生成用户 ".concat(d, " 的数据库 (").concat(u + 1, "/").concat(f.length, ")")
      });
      const T = new m.Database;
      T.run("\n        CREATE TABLE recordings (\n          id INTEGER PRIMARY KEY,\n          name TEXT NOT NULL,\n          type INTEGER,\n          nameIndex INTEGER,\n          startTime INTEGER,\n          duration INTEGER,\n          text TEXT,\n          textList TEXT,\n          summary TEXT,\n          filePath TEXT,\n          fileSize INTEGER,\n          inputLanguage TEXT,\n          outputLanguage TEXT,\n          device TEXT\n        )\n      "), T.run("\n        CREATE TABLE translation (\n          id INTEGER PRIMARY KEY,\n          recordingId INTEGER NOT NULL,\n          language TEXT NOT NULL,\n          text TEXT,\n          textList TEXT,\n          filePath TEXT,\n          fileSize INTEGER,\n          duration INTEGER\n        )\n      ");
      const L = T.prepare("\n        INSERT INTO recordings (\n          name, type, nameIndex, startTime, duration, text, textList,\n          summary, filePath, fileSize, inputLanguage, outputLanguage, device\n        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\n      "),
        o = Math.max(0, c.recordingsPerUser | 0);
      for (let a = 1; a <= o; a++) {
        const p = a % 3 + 1,
          s = ["", "现场录音", "会议录音", "同声传译"][p],
          e = Date.now() - (o - a) * 36e5,
          t = 6e4 + Math.floor(Math.random() * 3e5),
          i = JSON.stringify([{
            time: 0,
            text: "这是第".concat(a, "条录音的第一段文本")
          }, {
            time: 3e4,
            text: "这是第".concat(a, "条录音的第二段文本")
          }, {
            time: 6e4,
            text: "这是第".concat(a, "条录音的第三段文本")
          }]),
          l = JSON.stringify({
            name: "T6",
            mac: "24:00:".concat((a % 256).toString(16).padStart(2, "0"), ":...")
          });
        L.run(["".concat(s).concat(a), p, a, e, t, "这是用户".concat(d, "的第").concat(a, "条录音的完整文本内容，包含了很多详细信息。"), i, "录音".concat(a, "的摘要内容"), "/storage/recordings/".concat(d, "/").concat(a, ".wav"), Math.floor(Math.random() * 5e6) + 1e6, p === 2 ? "zh" : null, p === 2 ? "en" : null, l]), a % 100 === 0 && await Promise.resolve()
      }
      L.free(), r && r({
        type: "data",
        title: "插入录音数据 (".concat(d, ")"),
        content: "共 ".concat(o, " 条"),
        addCount: o
      });
      const D = T.prepare("\n        INSERT INTO translation (\n          recordingId, language, text, textList, filePath, fileSize, duration\n        ) VALUES (?, ?, ?, ?, ?, ?, ?)\n      "),
        h = Math.max(0, c.translationsPerUser | 0);
      for (let a = 1; a <= h; a++) {
        const p = ["en", "ja", "ko", "es"][a % 4],
          s = JSON.stringify([{
            time: 0,
            text: "Translation text ".concat(a, " part 1")
          }, {
            time: 3e4,
            text: "Translation text ".concat(a, " part 2")
          }, {
            time: 6e4,
            text: "Translation text ".concat(a, " part 3")
          }]);
        D.run([a, p, "This is the translated text for recording ".concat(a, " by ").concat(d, "."), s, null, null, null]), a % 100 === 0 && await Promise.resolve()
      }
      D.free(), r && r({
        type: "data",
        title: "插入翻译数据 (".concat(d, ")"),
        content: "共 ".concat(h, " 条"),
        addCount: h
      });
      const b = T.export();
      T.close();
      const I = "recordingDb-".concat(d);
      await q(I, b);
      const M = (b == null ? void 0 : b.byteLength) || 0;
      r && r({
        type: "success",
        title: "用户 ".concat(d, " 数据生成完成"),
        content: "数据库: ".concat(I),
        addBytes: M
      })
    }
  } catch (m) {
    throw r && r({
      type: "error",
      title: "生成模拟数据失败",
      content: m.message
    }), m
  }
}

function q(x, y) {
  return new Promise((E, g) => {
    const c = indexedDB.open(x),
      r = "sqliteStore",
      m = "recordingDb";
    c.onerror = () => g(new Error("打开数据库失败")), c.onsuccess = () => {
      const u = c.result.transaction(r, "readwrite");
      u.objectStore(r).put(y, m), u.oncomplete = () => E(), u.onerror = () => g(new Error("保存数据失败"))
    }, c.onupgradeneeded = () => {
      c.result.createObjectStore(r)
    }
  })
}
const W = {
    class: "database-migration-debug"
  },
  Z = {
    class: "container"
  },
  tt = {
    class: "stats"
  },
  et = {
    class: "stat-card blue"
  },
  st = {
    class: "stat-value"
  },
  nt = {
    class: "stat-card green"
  },
  ot = {
    class: "stat-value"
  },
  at = {
    class: "stat-card orange"
  },
  rt = {
    class: "stat-value"
  },
  it = {
    class: "mock-panel"
  },
  lt = {
    class: "inputs"
  },
  ut = {
    class: "input-item"
  },
  ct = {
    class: "input-item"
  },
  dt = {
    class: "input-item"
  },
  mt = {
    class: "log-time"
  },
  gt = ["innerHTML"],
  pt = {
    __name: "DebugUI",
    setup(x) {
      const y = v([]),
        E = v(null),
        g = v(0),
        c = v(0),
        r = v(0),
        m = v(3),
        f = v(200),
        u = v(100),
        d = U(() => g.value || "0"),
        T = U(() => h(c.value)),
        L = U(() => r.value || "0");

      function o(s, e, t) {
        const i = new Date().toLocaleTimeString("zh-CN", {
          hour12: !1
        });
        y.value.push({
          type: s,
          title: e,
          content: t ? t.replace(/\n/g, "<br>") : "",
          time: i
        }), K(() => {
          const l = E.value;
          l && (l.scrollTop = l.scrollHeight)
        })
      }

      function D() {
        y.value = [], o("info", "日志已清空")
      }

      function h(s) {
        return !s || s <= 0 ? "0 KB" : s < 1024 ? s + " B" : s < 1024 * 1024 ? (s / 1024).toFixed(1) + " KB" : (s / 1024 / 1024).toFixed(2) + " MB"
      }
      async function b() {
        o("info", "正在查询数据库...");
        try {
          const s = await indexedDB.databases(),
            e = s.filter(t => t.name && t.name.startsWith("recordingDb-"));
          if (g.value = e.length, e.length === 0) o("info", "查询结果", "未找到任何录音数据库");
          else {
            const t = e.map(i => "- ".concat(i.name, " (版本: ").concat(i.version || "N/A", ")")).join("\n");
            o("success", "找到 ".concat(e.length, " 个数据库"), t)
          }
          if (s.length > e.length) {
            const t = s.filter(l => !l.name || !l.name.startsWith("recordingDb-")),
              i = t.map(l => "- ".concat(l.name || "(未命名)")).join("\n");
            o("info", "其他数据库 (".concat(t.length, " 个)"), i)
          }
        } catch (s) {
          o("error", "查询失败", s.message)
        }
      }
      async function I() {
        o("info", "开始迁移流程", "正在加载迁移模块..."), g.value = 0, c.value = 0, r.value = 0;
        try {
          await J((s, e, t) => {
            o("info", "迁移状态", "".concat(e).concat(t ? "<br>" + t : ""))
          }), o("success", "数据迁移完成"), w.emit("recording-db-migration-complete")
        } catch (s) {
          console.error("【数据迁移】迁移失败", s), o("error", "迁移失败", s.message)
        }
      }
      async function M() {
        o("info", "开始生成模拟数据", "这可能需要几秒钟..."), r.value = 0;
        try {
          let s = 0;
          await Q({
            numUsers: m.value,
            recordingsPerUser: f.value,
            translationsPerUser: u.value
          }, e => {
            e != null && e.addBytes && (s += e.addBytes), e != null && e.addCount && (r.value += e.addCount), e != null && e.title && o(e.type || "info", e.title, e.content || "")
          }), c.value = s, o("success", "所有模拟数据生成完成", "共生成 ".concat(m.value, " 个数据库，每个包含 ").concat(f.value, " 条录音和 ").concat(u.value, " 条翻译")), setTimeout(b, 500)
        } catch (s) {
          o("error", "生成模拟数据失败", s.message)
        }
      }

      function a(s) {
        var i, l, R, k, P, X;
        const e = s == null ? void 0 : s.data;
        if (!e || e.type !== "recording-db-migration") return;
        const t = e.data;
        if (t)
          if (t.type === "summary") g.value = t.dbCount || 0, o("info", "迁移开始", "找到 ".concat(t.dbCount, " 个数据库"));
          else if (t.type === "recordings") {
          const $ = ((i = t.list) == null ? void 0 : i.length) || 0;
          r.value += $, o("data", "接收录音记录", "用户: ".concat(t.userId, "<br>") + "页码: ".concat(t.page, "/").concat(t.totalPages, "<br>") + "记录数: ".concat($, " 条 (总计: ").concat(t.total, ")<br>") + "进度: ".concat((l = t.progress) == null ? void 0 : l.currentDb, "/").concat((R = t.progress) == null ? void 0 : R.totalDbs))
        } else if (t.type === "translations") {
          const $ = ((k = t.list) == null ? void 0 : k.length) || 0;
          r.value += $, o("data", "接收翻译记录", "用户: ".concat(t.userId, "<br>") + "页码: ".concat(t.page, "/").concat(t.totalPages, "<br>") + "记录数: ".concat($, " 条 (总计: ").concat(t.total, ")<br>") + "进度: ".concat((P = t.progress) == null ? void 0 : P.currentDb, "/").concat((X = t.progress) == null ? void 0 : X.totalDbs))
        } else if (t.type === "db-empty") o("info", "空数据库", "用户: ".concat(t.userId, "<br>") + "原因: ".concat(t.reason));
        else if (t.type === "db-error") o("error", "数据库迁移失败", "用户: ".concat(t.userId, "<br>") + "错误: ".concat(t.error));
        else if (t.type === "complete") o("success", "迁移完成", "总数据库: ".concat(t.totalDbs, " 个<br>") + "成功迁移: ".concat(t.successCount, " 个<br>") + "空数据库: ".concat(t.emptyCount, " 个<br>") + "迁移失败: ".concat(t.errorCount, " 个<br>") + "数据库删除由 index.vue 统一处理"), setTimeout(b, 1500);
        else if (t.type === "db-delete-complete") {
          const $ = t.results || {
            success: [],
            failed: []
          };
          o("info", "数据库删除完成", "成功删除: ".concat($.success.length, " 个<br>") + "删除失败: ".concat($.failed.length, " 个"))
        } else t.type === "error" && o("error", "迁移失败", t.error)
      }
      let p = null;
      return A(async () => {
        var e;
        const s = window;
        if (s) {
          const t = s.uni || (s.uni = {}),
            i = (e = t.postMessage) == null ? void 0 : e.bind(t);
          t.postMessage = function(l) {
            a(l), i && i(l)
          }, p = () => {
            i && (t.postMessage = i)
          }
        }
        o("info", "调试工具已就绪", "点击上方按钮开始测试..."), setTimeout(b, 500), w.on("recording-db-migration-complete", H)
      }), G(() => {
        w.off("recording-db-migration-complete"), p && p()
      }), (s, e) => (S(), C("div", W, [n("div", Z, [e[10] || (e[10] = n("h1", null, "📦 数据库迁移调试工具", -1)), e[11] || (e[11] = n("p", {
        class: "warning"
      }, "⚠️ 此界面仅用于开发调试，生产环境不会显示", -1)), n("div", tt, [n("div", et, [e[3] || (e[3] = n("div", {
        class: "stat-label"
      }, "数据库数量", -1)), n("div", st, N(d.value), 1)]), n("div", nt, [e[4] || (e[4] = n("div", {
        class: "stat-label"
      }, "总大小（估算）", -1)), n("div", ot, N(T.value), 1)]), n("div", at, [e[5] || (e[5] = n("div", {
        class: "stat-label"
      }, "总记录数", -1)), n("div", rt, N(L.value), 1)])]), n("div", {
        class: "controls"
      }, [n("div", {
        class: "buttons"
      }, [n("button", {
        onClick: I
      }, "🚀 开始迁移"), n("button", {
        class: "secondary",
        onClick: b
      }, "📋 查看数据库"), n("button", {
        class: "danger",
        onClick: D
      }, "🗑️ 清空日志")])]), n("div", it, [e[9] || (e[9] = n("div", {
        class: "mock-header"
      }, [n("h3", null, "模拟数据生成")], -1)), n("div", lt, [n("label", ut, [e[6] || (e[6] = n("span", null, "用户数量", -1)), B(n("input", {
        type: "number",
        min: "1",
        max: "10",
        "onUpdate:modelValue": e[0] || (e[0] = t => m.value = t)
      }, null, 512), [
        [_, m.value, void 0, {
          number: !0
        }]
      ])]), n("label", ct, [e[7] || (e[7] = n("span", null, "录音表记录数", -1)), B(n("input", {
        type: "number",
        min: "0",
        max: "1000",
        "onUpdate:modelValue": e[1] || (e[1] = t => f.value = t)
      }, null, 512), [
        [_, f.value, void 0, {
          number: !0
        }]
      ])]), n("label", dt, [e[8] || (e[8] = n("span", null, "翻译表记录数", -1)), B(n("input", {
        type: "number",
        min: "0",
        max: "1000",
        "onUpdate:modelValue": e[2] || (e[2] = t => u.value = t)
      }, null, 512), [
        [_, u.value, void 0, {
          number: !0
        }]
      ])])]), n("div", {
        class: "buttons"
      }, [n("button", {
        class: "secondary",
        onClick: M
      }, "🎲 生成模拟数据")])]), e[12] || (e[12] = n("h3", {
        class: "logs-title"
      }, "📝 执行日志", -1)), n("div", {
        class: "logs",
        ref_key: "logsContainer",
        ref: E
      }, [(S(!0), C(j, null, O(y.value, (t, i) => (S(), C("div", {
        key: i,
        class: V(["log-entry", t.type])
      }, [n("span", mt, "[" + N(t.time) + "]", 1), n("strong", null, N(t.title), 1), t.content ? (S(), C("div", {
        key: 0,
        class: "log-content",
        innerHTML: t.content
      }, null, 8, gt)) : F("", !0)], 2))), 128))], 512)])]))
    }
  },
  Tt = z(pt, [
    ["__scopeId", "data-v-317284a8"]
  ]);
export {
  Tt as
  default
};