import {
  _ as E,
  ae as U,
  af as z,
  g as D,
  f as F,
  c as w,
  w as H,
  ai as L,
  o as l,
  a as d,
  e as i,
  u as t,
  bf as k,
  b as a,
  t as s,
  d as v,
  m as f,
  p as m,
  n as $,
  q as M,
  F as B,
  ak as R,
  s as q,
  ao as A,
  I as O,
  P as j
} from "./index-BoplerB3.js";
import {
  _ as G
} from "./BoxImage-CH9LqlbN.js";
const J = {
    class: "card-list-scroll-wrapper"
  },
  K = {
    class: "card-list"
  },
  Q = {
    key: 0,
    class: "connecting connect"
  },
  W = {
    key: 1,
    class: "connecterror connect"
  },
  X = {
    class: "flex_a"
  },
  Y = {
    class: "flex_a"
  },
  Z = ["src"],
  ee = {
    class: "content"
  },
  oe = {
    class: "tip"
  },
  ae = {
    class: "text"
  },
  ne = {
    class: "text text2"
  },
  se = {
    class: "text"
  },
  te = {
    class: "text text2"
  },
  ce = {
    class: "btn"
  },
  ie = {
    __name: "earphone-case",
    setup(re) {
      const g = R(),
        o = U(),
        p = z(),
        c = D(!1),
        y = [1, 2],
        {
          t: C
        } = F(),
        S = () => {
          g.back()
        },
        T = p.platform === "android",
        I = p.platform === "ios",
        b = () => {
          if (!p.BTSwitch && p.BTSwitch !== null) {
            q({
              message: C("bluetooth.disable"),
              className: "particulars-detail-popup",
              duration: 2e3
            }), c.value = !1;
            return
          }
          c.value = !1;
          const e = {
            type: "earphoneCaseChange",
            payload: {
              dataBuffer: "",
              type: "connected",
              deviceId: o.deviceInfo.boxMac
            }
          };
          uni.postMessage({
            data: e
          }), o.setHeadphoneBox({
            connected: 1
          })
        },
        _ = w(() => ({
          "parent-element": o.headphoneBox.connected !== 2
        }));
      (o.headphoneBox.connected === 0 || o.headphoneBox.connected === 1) && (console.info("初始进入界面仓未连接，重新发起连接"), b());
      const h = e => {
          g.push({
            name: e
          })
        },
        x = setTimeout(() => {
          o.headphoneBox.connected !== 2 && (c.value = !0, o.setHeadphoneBox({
            connected: 0
          }))
        }, 1e3 * 20);
      H(() => o.headphoneBox.connected, (e, n) => {
        console.info("earphoneStore.headphoneBox.connected", e, n), y.includes(o.headphoneBox.connected) || (c.value = !0, clearTimeout(x)), o.headphoneBox.connected === 2 && (c.value = !1)
      }), L(() => {
        clearTimeout(x)
      });
      const N = w(() => o.config.only_android_page_turner ? T && o.config.is_box : o.config.is_box);
      return (e, n) => {
        const V = A,
          u = O,
          P = j;
        return l(), d("div", {
          class: "page",
          style: $({
            height: "calc(100vh - ".concat(t(p).statusbar, "px)")
          })
        }, [i(V, {
          title: e.$t("earphone.magic.case_settings"),
          border: !1,
          "left-arrow": "",
          onClickLeft: S
        }, null, 8, ["title"]), i(G, {
          imgInfo: {
            headphone_box: t(o).config.is_h6_magic_box ? t(k).headphone_box_h6_m : t(k).headphone_box
          }
        }, null, 8, ["imgInfo"]), a("div", J, [a("div", K, [t(o).headphoneBox.connected == 1 ? (l(), d("div", Q, s(e.$t("earphone.magic.linking")), 1)) : v("", !0), t(o).headphoneBox.connected === 0 ? (l(), d("div", W, s(e.$t("earphone.magic.link_error")), 1)) : v("", !0), a("div", {
          class: f(["card", _.value]),
          onClick: n[0] || (n[0] = r => h("lyrics-color"))
        }, [m(s(e.$t("earphone.magic.lyrics_color")) + " ", 1), a("div", X, [a("div", {
          class: "lyricColor",
          style: $({
            background: t(o).headphoneBox.lyricColor
          })
        }, null, 4), i(u, {
          name: "arrow"
        })])], 2), a("div", {
          class: f(["card wallpaper-card", _.value]),
          onClick: n[1] || (n[1] = r => h("wallpaper-image"))
        }, [m(s(e.$t("earphone.magic.more_wallpapers")) + " ", 1), a("div", Y, [a("img", {
          src: t(o).headphoneBox.wallpaper,
          alt: "",
          srcset: "",
          class: "wallpaper"
        }, null, 8, Z), i(u, {
          name: "arrow"
        })])], 2), t(p).isVisitor ? v("", !0) : (l(), d("div", {
          key: 2,
          class: f(["card", _.value]),
          onClick: n[2] || (n[2] = r => h("box-ota"))
        }, [m(s(e.$t("earphone.magic.firmware_upgrade")) + " ", 1), i(u, {
          name: "arrow"
        })], 2)), N.value ? (l(), d("div", {
          key: 3,
          class: f([_.value, "card"]),
          onClick: n[3] || (n[3] = r => h("box-remote-control"))
        }, [m(s(e.$t("earphone.magic.page_turner")) + " ", 1), i(u, {
          name: "arrow"
        })], 2)) : v("", !0), a("div", {
          class: "card",
          onClick: n[4] || (n[4] = r => h("box-userhelp"))
        }, [m(s(e.$t("earphone.magic.user_help")) + " ", 1), i(u, {
          name: "arrow"
        })])])]), i(P, {
          class: "popup",
          position: "bottom",
          show: c.value,
          "onUpdate:show": n[6] || (n[6] = r => c.value = r),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: M(() => [a("div", ee, [a("div", oe, s(e.$t("earphone.magic.boxNotSuccess")), 1), I ? (l(), d(B, {
            key: 0
          }, [a("div", ae, s(e.$t("earphone.magic.ios_check_1")), 1), a("div", ne, s(e.$t("earphone.magic.ios_check_2")), 1)], 64)) : (l(), d(B, {
            key: 1
          }, [a("div", se, s(e.$t("earphone.magic.boxNotSuccessTip1")), 1), a("div", te, s(e.$t("earphone.magic.boxNotSuccessTip2")), 1)], 64)), a("div", ce, [a("div", {
            class: "cancel btn-cancel",
            onClick: n[5] || (n[5] = r => c.value = !1)
          }, s(e.$t("earphone.magic.cancel")), 1), a("div", {
            class: "confirm btn-confirm",
            onClick: b
          }, s(e.$t("earphone.magic.Reconnect")), 1)])])]),
          _: 1
        }, 8, ["show"])], 4)
      }
    }
  },
  pe = E(ie, [
    ["__scopeId", "data-v-8e77da72"]
  ]);
export {
  pe as
  default
};