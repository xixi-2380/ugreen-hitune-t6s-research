import {
  _ as b,
  f as g,
  g as n,
  w,
  j as y,
  ah as N,
  s as B,
  S as U,
  o as I,
  a as R,
  b as h,
  e as k,
  u as C,
  n as f,
  ao as T
} from "./index-BoplerB3.js";
const j = {
    class: "page"
  },
  L = ["src"],
  S = {
    __name: "instructions",
    setup(z) {
      const {
        clickLeft: d,
        write: E,
        WRITE_GAME_MODE: H,
        earphoneStore: r,
        uniappConfig: a,
        isMagic: M,
        router: V,
        t: l
      } = g(), i = n(null), m = n(null);
      n(.98), n(null);
      const c = n(null),
        s = n(null),
        u = a.browserVersion ? a.browserVersion.split(".")[0] : null,
        _ = e => new URL(e).search.substring(1);
      return w(() => r.booksUrl, async (e, p) => {
        if (e) {
          const t = new URL(e);
          let o = "".concat(t.protocol, "//").concat(t.host).concat(t.pathname);
          new URLSearchParams(t.search), _(e), r.contentType === 2 ? a.platform == "ios" ? u && u > 16 ? s.value = "./pdfjs-4.10.38-dist/web/viewer.html?file=" + encodeURIComponent(o) + "#toolbar=0" : s.value = "./pdf22228/web/viewer.html?file=" + encodeURIComponent(o) + "#toolbar=0" : a.browserName === "chrome" && u >= 110 ? s.value = "./pdfjs-4.10.38-dist/web/viewer.html?file=" + encodeURIComponent(o) + "#toolbar=0" : s.value = "./pdf22228/web/viewer.html?file=" + encodeURIComponent(o) + "#toolbar=0" : s.value = o
        }
      }, {
        immediate: !0
      }), y(async () => {
        const e = {
          type: "getInstructions"
        };
        uni.postMessage({
          data: e
        }), N(() => {
          var o;
          const t = (((o = m.value) == null ? void 0 : o.offsetHeight) || 0) + Number(a.statusbar);
          i.value = "calc(100vh - ".concat(t, "px)"), c.value = setTimeout(() => {
            if (!r.booksUrl) {
              const v = {
                zh: l("earphone.more.zh_instructions_tip"),
                "zh-Hans": l("earphone.more.zh_instructions_tip"),
                en: l("earphone.more.en_instructions_tip")
              };
              B({
                message: v[a.language],
                className: "particulars-detail-popup",
                duration: 2e3
              })
            }
          }, 1e3 * 15)
        })
      }), U(() => {
        c.value && clearTimeout(c.value)
      }), (e, p) => {
        const t = T;
        return I(), R("div", j, [h("div", {
          class: "top",
          ref_key: "topNavBar",
          ref: m
        }, [k(t, {
          title: e.$t("earphone.more.user_manual"),
          border: !1,
          "left-arrow": "",
          onClickLeft: C(d)
        }, null, 8, ["title", "onClickLeft"])], 512), h("div", {
          class: "content",
          style: f({
            height: i.value
          })
        }, [h("iframe", {
          id: "myIframe",
          src: s.value,
          width: "100%",
          style: f({
            height: i.value
          })
        }, null, 12, L)], 4)])
      }
    }
  },
  x = b(S, [
    ["__scopeId", "data-v-189bc861"]
  ]);
export {
  x as
  default
};