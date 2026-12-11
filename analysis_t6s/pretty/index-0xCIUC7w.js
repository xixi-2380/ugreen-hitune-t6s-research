import {
  d as c,
  p as i,
  m as d
} from "./migration-C6mgnMOT.js";
import {
  _ as l,
  g as u,
  j as m,
  Q as a,
  bA as p,
  S as _,
  o as f,
  a as g,
  b as s,
  t as v
} from "./index-BoplerB3.js";
const b = {
    class: "database-migration-entry"
  },
  y = {
    class: "auto-migration-mode"
  },
  x = {
    class: "status-text"
  },
  h = {
    __name: "index",
    setup(B) {
      const e = u("正在初始化...");
      async function n() {
        try {
          console.info("【数据迁移】开始自动迁移"), e.value = "正在查找数据库...", await d((o, t, r) => {
            console.info("【数据迁移】".concat(t), r || ""), e.value = t
          }), e.value = "数据迁移完成", console.info("【数据迁移】自动迁移完成")
        } catch (o) {
          console.error("【数据迁移】自动迁移失败", o), e.value = "数据迁移失败: " + o.message
        }
      }
      return m(async () => {
        if (a.on("recording-db-migration-complete", c), console.info("【数据迁移】自动迁移模式启动"), p()) {
          i({
            data: {
              type: "recording-db-migration",
              data: {
                type: "complete",
                totalDbs: 0,
                successCount: 0,
                emptyCount: 0,
                errorCount: 0
              }
            }
          }), console.info("【数据迁移】当前手机系统版本不支持AI功能，无需迁移");
          return
        }
        await n()
      }), _(() => {
        a.off("recording-db-migration-complete")
      }), (o, t) => (f(), g("div", b, [s("div", y, [s("p", x, v(e.value), 1)])]))
    }
  },
  M = l(h, [
    ["__scopeId", "data-v-ec3f4091"]
  ]);
export {
  M as
  default
};