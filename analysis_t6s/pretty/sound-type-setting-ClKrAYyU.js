import {
  X as ne,
  Y as oe,
  g as x,
  aX as le,
  c as z,
  aY as re,
  aZ as se,
  a_ as ie,
  e as h,
  a2 as O,
  a1 as K,
  a$ as q,
  b0 as J,
  b1 as ce,
  b2 as ue,
  b3 as de,
  b4 as me,
  b5 as fe,
  a6 as ge,
  _ as ve,
  f as _e,
  h as be,
  b6 as E,
  w as he,
  o as k,
  a as I,
  u as X,
  b as D,
  q as Y,
  F as W,
  r as ye,
  l as Ce,
  m as Ve,
  d as Z,
  t as j,
  n as Se,
  b7 as Q,
  b8 as xe,
  b9 as Ne,
  ao as ke,
  R as Te,
  J as we,
  K as Ae,
  L as Be
} from "./index-BoplerB3.js"; /* empty css                                                 */
const [Ee, T] = ne("slider"), Ie = {
  min: O(0),
  max: O(100),
  step: O(1),
  range: Boolean,
  reverse: Boolean,
  disabled: Boolean,
  readonly: Boolean,
  vertical: Boolean,
  barHeight: K,
  buttonSize: K,
  activeColor: String,
  inactiveColor: String,
  modelValue: {
    type: [Number, Array],
    default: 0
  }
};
var De = oe({
  name: Ee,
  props: Ie,
  emits: ["change", "dragEnd", "dragStart", "update:modelValue"],
  setup(t, {
    emit: y,
    slots: l
  }) {
    let u, d, v;
    const N = x(),
      V = [x(), x()],
      m = x(),
      C = le(),
      f = z(() => Number(t.max) - Number(t.min)),
      S = z(() => {
        const e = t.vertical ? "width" : "height";
        return {
          background: t.inactiveColor,
          [e]: re(t.barHeight)
        }
      }),
      _ = e => t.range && Array.isArray(e),
      L = () => {
        const {
          modelValue: e,
          min: a
        } = t;
        return _(e) ? "".concat((e[1] - e[0]) * 100 / f.value, "%") : "".concat((e - Number(a)) * 100 / f.value, "%")
      },
      R = () => {
        const {
          modelValue: e,
          min: a
        } = t;
        return _(e) ? "".concat((e[0] - Number(a)) * 100 / f.value, "%") : "0%"
      },
      r = z(() => {
        const a = {
          [t.vertical ? "height" : "width"]: L(),
          background: t.activeColor
        };
        m.value && (a.transition = "none");
        const n = () => t.vertical ? t.reverse ? "bottom" : "top" : t.reverse ? "right" : "left";
        return a[n()] = R(), a
      }),
      i = e => {
        const a = +t.min,
          n = +t.max,
          s = +t.step;
        e = fe(e, a, n);
        const o = Math.round((e - a) / s) * s;
        return ue(a, o)
      },
      w = () => {
        const e = t.modelValue;
        _(e) ? v = e.map(i) : v = i(e)
      },
      $ = e => {
        var a, n;
        const s = (a = e[0]) != null ? a : Number(t.min),
          o = (n = e[1]) != null ? n : Number(t.max);
        return s > o ? [o, s] : [s, o]
      },
      b = (e, a) => {
        _(e) ? e = $(e).map(i) : e = i(e), q(e, t.modelValue) || y("update:modelValue", e), a && !q(e, v) && y("change", e)
      },
      M = e => {
        if (e.stopPropagation(), t.disabled || t.readonly) return;
        w();
        const {
          min: a,
          reverse: n,
          vertical: s,
          modelValue: o
        } = t, g = J(N), ee = () => s ? n ? g.bottom - e.clientY : e.clientY - g.top : n ? g.right - e.clientX : e.clientX - g.left, te = s ? g.height : g.width, B = Number(a) + ee() / te * f.value;
        if (_(o)) {
          const [G, H] = o, ae = (G + H) / 2;
          B <= ae ? b([B, H], !0) : b([G, B], !0)
        } else b(B, !0)
      },
      P = e => {
        t.disabled || t.readonly || (C.start(e), d = t.modelValue, w(), m.value = "start")
      },
      c = e => {
        if (t.disabled || t.readonly) return;
        m.value === "start" && y("dragStart", e), de(e, !0), C.move(e), m.value = "dragging";
        const a = J(N),
          n = t.vertical ? C.deltaY.value : C.deltaX.value,
          s = t.vertical ? a.height : a.width;
        let o = n / s * f.value;
        if (t.reverse && (o = -o), _(v)) {
          const g = t.reverse ? 1 - u : u;
          d[g] = v[g] + o
        } else d = v + o;
        b(d)
      },
      A = e => {
        t.disabled || t.readonly || (m.value === "dragging" && (b(d, !0), y("dragEnd", e)), m.value = "")
      },
      F = e => typeof e == "number" ? T("button-wrapper", ["left", "right"][e]) : T("button-wrapper", t.reverse ? "left" : "right"),
      p = (e, a) => {
        const n = m.value === "dragging";
        if (typeof a == "number") {
          const s = l[a === 0 ? "left-button" : "right-button"];
          let o;
          if (n && Array.isArray(d) && (o = d[0] > d[1] ? u ^ 1 : u), s) return s({
            value: e,
            dragging: n,
            dragIndex: o
          })
        }
        return l.button ? l.button({
          value: e,
          dragging: n
        }) : h("div", {
          class: T("button"),
          style: me(t.buttonSize)
        }, null)
      },
      U = e => {
        const a = typeof e == "number" ? t.modelValue[e] : t.modelValue;
        return h("div", {
          ref: V[e != null ? e : 0],
          role: "slider",
          class: F(e),
          tabindex: t.disabled ? void 0 : 0,
          "aria-valuemin": t.min,
          "aria-valuenow": a,
          "aria-valuemax": t.max,
          "aria-disabled": t.disabled || void 0,
          "aria-readonly": t.readonly || void 0,
          "aria-orientation": t.vertical ? "vertical" : "horizontal",
          onTouchstartPassive: n => {
            typeof e == "number" && (u = e), P(n)
          },
          onTouchend: A,
          onTouchcancel: A,
          onClick: ce
        }, [p(a, e)])
      };
    return b(t.modelValue), se(() => t.modelValue), V.forEach(e => {
      ie("touchmove", c, {
        target: e
      })
    }), () => h("div", {
      ref: N,
      style: S.value,
      class: T({
        vertical: t.vertical,
        disabled: t.disabled
      }),
      onClick: M
    }, [h("div", {
      class: T("bar"),
      style: r.value
    }, [t.range ? [U(0), U(1)] : U()])])
  }
});
const Le = ge(De),
  Re = {
    class: "card"
  },
  $e = {
    key: 0,
    class: "card1"
  },
  Me = {
    class: "silder"
  },
  Pe = {
    class: "custom-button"
  },
  Ue = {
    __name: "sound-type-setting",
    setup(t) {
      const {
        write: y,
        earphoneStore: l,
        uniappConfig: u,
        isMagic: d,
        router: v,
        clickLeft: N,
        t: V
      } = _e(), m = u.platform === "android", {
        proxy: C
      } = Be(), f = x(l.deviceInfo.sound_volume), S = x(l.deviceInfo.sound_type), _ = be([{
        type: V("earphone.more.Chinese"),
        mode: E.CMD_DATA1,
        show: l.config.is_sound_type_zh
      }, {
        type: V("earphone.more.English"),
        mode: E.CMD_DATA3,
        show: l.config.is_sound_type_en
      }, {
        type: V("earphone.more.ring"),
        mode: E.CMD_DATA2,
        show: l.config.is_sound_type_ring
      }]), L = r => {
        l.config.protocol_type === 2 ? (S.value = r.mode, y(Q, {
          type: "voice",
          value: {
            1: "chinese",
            0: "english",
            2: "ring"
          } [r.mode]
        })) : (S.value = r.mode, C.$keyVoiceStatusChange(E.INSTRUCTION, r.mode))
      }, R = r => {
        if (l.setDeviceInfo({
            sound_volume: r
          }), console.log(l.config.protocol_type, "xxxxxxxxx"), l.config.protocol_type === 2) y(Q, {
          type: "volume",
          value: r
        });
        else {
          let i = xe.decimalToHex(r);
          C.$keyVoiceStatusChange(Ne.INSTRUCTION, i)
        }
      };
      return he(() => l.is_classic_bluetooth_state, r => {
        r != 2 && (u.setBleLinkState(!1), v.go(-1))
      }), (r, i) => {
        const w = ke,
          $ = Te,
          b = we,
          M = Ae,
          P = Le;
        return k(), I("div", {
          class: "page",
          style: Se({
            height: "calc(100vh - ".concat(X(u).statusbar, "px)")
          })
        }, [h(w, {
          title: r.$t("earphone.more.broadcast_voice"),
          border: !1,
          "left-arrow": "",
          onClickLeft: X(N)
        }, null, 8, ["title", "onClickLeft"]), D("div", Re, [h(M, {
          modelValue: S.value,
          "onUpdate:modelValue": i[0] || (i[0] = c => S.value = c)
        }, {
          default: Y(() => [(k(!0), I(W, null, ye(_, (c, A) => (k(), I(W, {
            key: A
          }, [c.show ? (k(), Ce(b, {
            key: 0,
            title: c.type,
            class: Ve({
              "is-android": m
            }),
            clickable: "",
            onClick: F => L(c)
          }, {
            "right-icon": Y(() => [h($, {
              name: c.mode
            }, null, 8, ["name"])]),
            _: 2
          }, 1032, ["title", "class", "onClick"])) : Z("", !0)], 64))), 128))]),
          _: 1
        }, 8, ["modelValue"])]), X(l).config.is_voice_prompt_enabled ? (k(), I("div", $e, [D("div", null, j(r.$t("earphone.more.set_volume")), 1), D("div", Me, [h(P, {
          min: 1,
          max: 15,
          "active-color": "#17b34f",
          modelValue: f.value,
          "onUpdate:modelValue": i[1] || (i[1] = c => f.value = c),
          onChange: R
        }, {
          button: Y(() => [D("div", Pe, j(f.value), 1)]),
          _: 1
        }, 8, ["modelValue"])])])) : Z("", !0)], 4)
      }
    }
  },
  Xe = ve(Ue, [
    ["__scopeId", "data-v-d83c0146"]
  ]);
export {
  Xe as
  default
};