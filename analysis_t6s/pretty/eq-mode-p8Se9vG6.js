import {
  _ as y,
  f as S,
  c as b,
  h as M,
  w as p,
  y as N,
  z as f,
  o as n,
  a as l,
  e as c,
  u as v,
  b as m,
  F as x,
  r as D,
  p as T,
  t as q,
  d as R,
  q as w,
  m as z,
  n as B,
  E as U,
  aL as $,
  ao as A,
  R as G,
  K as O,
  L as F
} from "./index-BoplerB3.js";
const K = ["onClick"],
  W = {
    class: "name"
  },
  Z = ["src"],
  j = {
    __name: "eq-mode",
    setup(H) {
      const {
        clickLeft: E,
        write: I,
        earphoneStore: a,
        uniappConfig: r,
        isMagic: J,
        router: g,
        t: P,
        audioSharingTip: i
      } = S(), {
        proxy: h
      } = F(), t = b({
        get() {
          return a.deviceInfo.EQ_mode
        },
        set(e) {
          i() || a.setDeviceInfo({
            EQ_mode: e
          })
        }
      }), u = M({
        list: []
      }), d = () => U.includes(r.locale_name);
      p(() => a.deviceInfo.EQ_mode, (e, o) => {
        t.value = e
      }), u.list = d() ? N.LIST() : f.LIST();
      const C = (e, o) => {
        i() || (a.config.protocol_type === 2 ? (t.value = e, a.setDeviceInfo({
          EQ_mode: e
        }), I($, {
          value: o
        })) : (t.value = e, a.setDeviceInfo({
          EQ_mode: t.value
        }), h.$keyVoiceStatusChange(f.INSTRUCTION, t.value)))
      };
      return p(() => a.is_classic_bluetooth_state, e => {
        e != 2 && (r.setBleLinkState(!1), g.back())
      }), (e, o) => {
        const Q = A,
          k = G,
          L = O;
        return n(), l("div", {
          class: "page",
          style: B({
            height: "calc(100vh - ".concat(v(r).statusbar, "px)")
          })
        }, [c(Q, {
          title: e.$t("earphone.equipment.equalizer"),
          border: !1,
          "left-arrow": "",
          onClickLeft: v(E)
        }, null, 8, ["title", "onClickLeft"]), m("div", {
          class: z(["card-list", {
            EQ3: d()
          }])
        }, [(n(!0), l(x, null, D(u.list, (s, V) => (n(), l("div", {
          class: "card",
          key: V,
          onClick: _ => C(s.MODE, s.VALUE)
        }, [m("div", W, [T(q(s.NAME) + " ", 1), s.IMG ? (n(), l("img", {
          key: 0,
          src: s.IMG,
          alt: ""
        }, null, 8, Z)) : R("", !0)]), c(L, {
          modelValue: t.value,
          "onUpdate:modelValue": o[0] || (o[0] = _ => t.value = _)
        }, {
          default: w(() => [c(k, {
            name: s.MODE,
            "icon-size": "20px"
          }, null, 8, ["name"])]),
          _: 2
        }, 1032, ["modelValue"])], 8, K))), 128))], 2)], 4)
      }
    }
  },
  Y = y(j, [
    ["__scopeId", "data-v-b0ea9afa"]
  ]);
export {
  Y as
  default
};