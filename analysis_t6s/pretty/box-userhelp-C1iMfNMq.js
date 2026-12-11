import {
  _ as b,
  ae as k,
  af as y,
  g as $,
  o as m,
  a as f,
  e as s,
  b as o,
  p as t,
  t as r,
  d as C,
  u as i,
  n as w,
  ak as N,
  ao as S,
  I as x
} from "./index-BoplerB3.js";
const z = {
    class: "card-list"
  },
  B = {
    __name: "box-userhelp",
    setup(L) {
      const l = N(),
        c = k(),
        p = y(),
        _ = $(p.platform === "ios"),
        v = () => {
          l.back()
        },
        g = e => {
          l.push({
            name: e,
            params: {
              from: "userhelp"
            },
            query: {
              from: "userhelp"
            }
          })
        };

      function u(e) {
        const a = {
          type: "openURL",
          payload: {
            url: e
          }
        };
        uni.postMessage({
          data: a
        })
      }
      return (e, a) => {
        const h = S,
          n = x;
        return m(), f("div", {
          class: "page",
          style: w({
            height: "calc(100vh - ".concat(i(p).statusbar, "px)")
          })
        }, [s(h, {
          title: e.$t("earphone.magic.user_help"),
          border: !1,
          "left-arrow": "",
          onClickLeft: v
        }, null, 8, ["title"]), o("div", z, [_.value ? (m(), f("div", {
          key: 0,
          class: "card",
          onClick: a[0] || (a[0] = d => g("box-userguide"))
        }, [t(r(e.$t("earphone.magic.ios_help_tip")) + " ", 1), o("div", null, [s(n, {
          class: "icon",
          name: "arrow",
          size: "16"
        })])])) : C("", !0), o("div", {
          class: "card",
          onClick: a[1] || (a[1] = d => u(i(c).config.faq_url))
        }, [t(r(e.$t("earphone.magic.help_faq")) + " ", 1), o("div", null, [s(n, {
          class: "icon",
          name: "arrow",
          size: "16"
        })])]), o("div", {
          class: "card",
          onClick: a[2] || (a[2] = d => u(i(c).config.compatibility_url))
        }, [t(r(e.$t("earphone.magic.compatibility_instructions")) + " ", 1), o("div", null, [s(n, {
          class: "icon",
          name: "arrow",
          size: "16"
        })])])])], 4)
      }
    }
  },
  q = b(B, [
    ["__scopeId", "data-v-113dd2b4"]
  ]);
export {
  q as
  default
};