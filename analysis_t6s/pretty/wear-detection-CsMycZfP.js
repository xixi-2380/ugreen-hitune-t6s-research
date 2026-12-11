import {
  _ as w,
  ae as C,
  af as b,
  g as y,
  w as S,
  o as n,
  a as s,
  e as c,
  b as d,
  F as x,
  r as I,
  t as N,
  q as R,
  u as p,
  n as V,
  ak as B,
  bj as E,
  ao as L,
  R as D,
  K as T,
  L as $
} from "./index-BoplerB3.js";
const U = {
    class: "card"
  },
  q = ["onClick"],
  z = {
    class: "name"
  },
  F = {
    __name: "wear-detection",
    setup(O) {
      const {
        proxy: u
      } = $(), r = B(), a = C(), i = b(), t = y(a.deviceInfo.wear_detection_type), f = e => {
        t.value = e, u.$keyVoiceStatusChange(E.INSTRUCTION, e)
      }, m = () => {
        r.back()
      };
      return S(() => a.is_classic_bluetooth_state, e => {
        e != 2 && (i.setBleLinkState(!1), r.back())
      }), (e, l) => {
        const v = L,
          h = D,
          g = T;
        return n(), s("div", {
          class: "page",
          style: V({
            height: "calc(100vh - ".concat(p(i).statusbar, "px)")
          })
        }, [c(v, {
          title: e.$t("earphone.equipment.wear_detection"),
          border: !1,
          "left-arrow": "",
          onClickLeft: m
        }, null, 8, ["title"]), d("div", U, [(n(!0), s(x, null, I(p(a).config.wear_detection_options, (o, k) => (n(), s("div", {
          class: "card-item",
          key: k,
          onClick: _ => f(o.type)
        }, [d("div", z, N(o.label), 1), c(g, {
          modelValue: t.value,
          "onUpdate:modelValue": l[0] || (l[0] = _ => t.value = _)
        }, {
          default: R(() => [c(h, {
            name: o.type,
            "icon-size": "20px"
          }, null, 8, ["name"])]),
          _: 2
        }, 1032, ["modelValue"])], 8, q))), 128))])], 4)
      }
    }
  },
  A = w(F, [
    ["__scopeId", "data-v-f82e91af"]
  ]);
export {
  A as
  default
};