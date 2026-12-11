import {
  _ as D,
  f as q,
  o as a,
  a as c,
  b as S,
  u,
  k as K,
  m as g,
  ap as B,
  aq as H,
  d as f,
  ar as j,
  F as I,
  t as m,
  c as E,
  r as x,
  l as N,
  J as Q,
  T as W,
  q as U,
  e as M,
  R as X,
  K as J,
  P as Z,
  g as $,
  as as R,
  h as G,
  at as ee,
  w as te,
  au as oe,
  av as ne,
  aw as ie,
  ax as le,
  L as ae
} from "./index-BoplerB3.js";
import {
  C as se
} from "./index-C2ykhS48.js";
const re = {
    key: 0,
    class: "headphones-img"
  },
  ce = ["src"],
  ue = {
    key: 1,
    class: "device-img"
  },
  _e = ["src"],
  de = ["src"],
  pe = {
    __name: "DeviceImage",
    props: {
      isHeadPhones: {
        type: Boolean,
        required: !0
      },
      earPhones: {
        type: String,
        required: !0
      },
      localeName: {
        type: String,
        required: !0
      }
    },
    setup(t) {
      const {
        earphoneStore: _
      } = q();
      return (e, k) => t.isHeadPhones ? (a(), c("div", re, [S("img", {
        src: u(K)(t.localeName),
        alt: "Headphones",
        loading: "lazy"
      }, null, 8, ce)])) : (a(), c("div", ue, [t.earPhones === "left_ear_phone" ? (a(), c("img", {
        key: 0,
        class: g({
          "left-img": !t.isHeadPhones
        }),
        src: u(_).config.is_use_control_img ? u(B)(t.localeName).left : u(H)(t.localeName).right,
        alt: "Left earphone"
      }, null, 10, _e)) : f("", !0), t.earPhones === "right_ear_phone" ? (a(), c("img", {
        key: 1,
        class: g({
          "left-img": !t.isHeadPhones
        }),
        src: u(_).config.is_use_control_img ? u(B)(t.localeName).right : u(H)(t.localeName).left,
        alt: "Right earphone"
      }, null, 10, de)) : f("", !0)]))
    }
  },
  ge = D(pe, [
    ["__scopeId", "data-v-a342846e"]
  ]),
  ve = {
    __name: "ControlButtons",
    props: {
      isHeadPhones: {
        type: Boolean,
        required: !0
      },
      isMax2: {
        type: Boolean,
        required: !0
      },
      isMax6: {
        type: Boolean,
        required: !0
      },
      earPhones: {
        type: String,
        required: !0
      }
    },
    emits: ["update:ear-phones"],
    setup(t, {
      emit: _
    }) {
      j();
      const {
        earphoneStore: e
      } = q(), k = _, d = i => {
        console.info("updateEarPhones", i), k("update:ear-phones", i)
      };
      return (i, l) => (a(), c("div", {
        class: g([
          [t.isHeadPhones ? "ANC" : "head_phones", t.isMax2 ? "max2" : "", t.isMax6 ? "max6" : "", u(e).config.is_three_buttons ? "three_buttons" : ""], "control-button"
        ])
      }, [t.isMax2 ? (a(), c(I, {
        key: 0
      }, [S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "ANC"
        }]),
        onClick: l[0] || (l[0] = n => d("ANC"))
      }, m(i.$t("earphone.control.EQ_button")), 3), S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "volume_add_ear_phone"
        }]),
        onClick: l[1] || (l[1] = n => d("volume_add_ear_phone"))
      }, m(i.$t("earphone.control.volume_add")), 3), S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "volume_minus_ear_phone"
        }]),
        onClick: l[2] || (l[2] = n => d("volume_minus_ear_phone"))
      }, m(i.$t("earphone.control.volume_minus")), 3)], 64)) : t.isMax6 ? (a(), c(I, {
        key: 1
      }, [S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "ANC"
        }]),
        onClick: l[3] || (l[3] = n => d("ANC"))
      }, m(i.$t("earphone.control.anc_button")), 3), S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "volume_add_ear_phone"
        }]),
        onClick: l[4] || (l[4] = n => d("volume_add_ear_phone"))
      }, m(i.$t("earphone.control.volume_add")), 3), S("div", {
        class: g(["btn", {
          isActive: t.earPhones === "volume_minus_ear_phone"
        }]),
        onClick: l[5] || (l[5] = n => d("volume_minus_ear_phone"))
      }, m(i.$t("earphone.control.volume_minus")), 3), u(e).config.is_Ai_btn ? (a(), c("div", {
        key: 0,
        class: g(["btn", {
          isActive: t.earPhones === "touch_area"
        }]),
        onClick: l[6] || (l[6] = n => d("touch_area"))
      }, m(i.$t("earphone.control.touch_area")), 3)) : f("", !0)], 64)) : (a(), c(I, {
        key: 2
      }, [t.isHeadPhones ? (a(), c("div", {
        key: 0,
        class: g(["btn", {
          isActive: t.earPhones === "ANC"
        }]),
        onClick: l[7] || (l[7] = n => d("ANC"))
      }, m(i.$t("earphone.control.anc_button")), 3)) : f("", !0), t.isHeadPhones ? f("", !0) : (a(), c("div", {
        key: 1,
        class: g(["btn", {
          isActive: t.earPhones === "left_ear_phone"
        }]),
        onClick: l[8] || (l[8] = n => d("left_ear_phone"))
      }, m(i.$t("earphone.control.left_earphone")), 3)), t.isHeadPhones ? f("", !0) : (a(), c("div", {
        key: 2,
        class: g(["btn", {
          isActive: t.earPhones === "right_ear_phone"
        }]),
        onClick: l[9] || (l[9] = n => d("right_ear_phone"))
      }, m(i.$t("earphone.control.right_earphone")), 3)), u(e).config.is_volume_add_ear_phone ? (a(), c("div", {
        key: 3,
        class: g(["btn", {
          isActive: t.earPhones === "volume_add_ear_phone"
        }]),
        onClick: l[10] || (l[10] = n => d("volume_add_ear_phone"))
      }, m(i.$t("earphone.control.volume_add")), 3)) : f("", !0), u(e).config.is_volume_minus_ear_phone ? (a(), c("div", {
        key: 4,
        class: g(["btn", {
          isActive: t.earPhones === "volume_minus_ear_phone"
        }]),
        onClick: l[11] || (l[11] = n => d("volume_minus_ear_phone"))
      }, m(i.$t("earphone.control.volume_minus")), 3)) : f("", !0)], 64))], 2))
    }
  },
  he = D(ve, [
    ["__scopeId", "data-v-9f7a3b99"]
  ]),
  fe = {
    __name: "ControlCard",
    props: {
      earPhones: {
        type: String,
        required: !0
      },
      controlList: {
        type: Object,
        required: !0
      },
      mapping: {
        type: Object,
        required: !0
      },
      mappingMax2: {
        type: Object,
        required: !0
      },
      isDisabled: {
        type: Object,
        required: !0
      },
      isMax2: {
        type: Boolean,
        required: !0
      },
      isMax6: {
        type: Boolean,
        required: !0
      }
    },
    emits: ["control-click"],
    setup(t) {
      const {
        earphoneStore: _
      } = q(), e = t;
      console.log("earPhones", e.mapping);
      const k = E(() => e.controlList.left_list.filter((n, p) => i(p))),
        d = E(() => e.controlList.right_list.filter((n, p) => l(p)));

      function i(n) {
        switch (n) {
          case 0:
            return _.config.is_left_ear_single_tap;
          case 1:
            return _.config.is_left_ear_double_tap;
          case 2:
            return _.config.is_left_ear_triple_tap;
          case 3:
            return _.config.is_left_ear_long_press;
          default:
            return !1
        }
      }

      function l(n) {
        switch (n) {
          case 0:
            return _.config.is_right_ear_single_tap;
          case 1:
            return _.config.is_right_ear_double_tap;
          case 2:
            return _.config.is_right_ear_triple_tap;
          case 3:
            return _.config.is_right_ear_long_press;
          default:
            return !1
        }
      }
      return (n, p) => {
        const v = Q;
        return a(), c("div", {
          class: g(["card control-headset", t.isDisabled])
        }, [t.earPhones === "ANC" && !t.isMax2 ? (a(!0), c(I, {
          key: 0
        }, x(t.controlList.ANC_list, (o, s) => (a(), N(v, {
          key: s,
          class: "cell",
          title: o.title,
          "is-link": "",
          center: "",
          label: t.mapping[o.mode],
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "ANC" && t.isMax2 ? (a(!0), c(I, {
          key: 1
        }, x(t.controlList.EQ_list, (o, s) => (a(), N(v, {
          key: s,
          class: "cell",
          title: o.title,
          "is-link": "",
          label: t.mappingMax2[o.mode],
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "volume_add_ear_phone" && (t.isMax2 || t.isMax6 || u(_).config.is_volume_minus_ear_phone) ? (a(!0), c(I, {
          key: 2
        }, x(t.controlList.volume_add_list, (o, s) => (a(), N(v, {
          key: s,
          class: "cell",
          title: o.title,
          center: "",
          "is-link": "",
          label: t.mappingMax2[o.mode],
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "volume_minus_ear_phone" && (t.isMax2 || t.isMax6 || u(_).config.is_volume_minus_ear_phone) ? (a(!0), c(I, {
          key: 3
        }, x(t.controlList.volume_minus_list, (o, s) => (a(), N(v, {
          key: s,
          class: "cell",
          title: o.title,
          "is-link": "",
          center: "",
          label: t.mappingMax2[o.mode],
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "left_ear_phone" ? (a(!0), c(I, {
          key: 4
        }, x(k.value, (o, s) => (a(), N(v, {
          key: s,
          title: o.title,
          label: t.mapping[o.mode],
          center: "",
          class: "cell",
          "is-link": "",
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "right_ear_phone" ? (a(!0), c(I, {
          key: 5
        }, x(d.value, (o, s) => (a(), N(v, {
          key: s,
          title: o.title,
          "is-link": "",
          center: "",
          class: "cell",
          label: t.mapping[o.mode],
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0), t.earPhones === "touch_area" ? (a(!0), c(I, {
          key: 6
        }, x(t.controlList.AI_list, (o, s) => (a(), N(v, {
          key: s,
          title: o.title,
          label: t.mapping[o.mode],
          center: "",
          class: "cell",
          "is-link": "",
          onClick: b => n.$emit("control-click", o.type, o.mode, o.title, s)
        }, null, 8, ["title", "label", "onClick"]))), 128)) : f("", !0)], 2)
      }
    }
  },
  me = D(fe, [
    ["__scopeId", "data-v-150cb7d2"]
  ]),
  ke = {
    class: "popup-title"
  },
  be = {
    __name: "SettingsPopup",
    props: {
      show: {
        type: Boolean,
        required: !0
      },
      activeTitle: {
        type: String,
        default: ""
      },
      tapSelectList: {
        type: Object,
        required: !0
      },
      keySetting: {
        type: [Number, String, null],
        default: null
      }
    },
    emits: ["update:show", "update:key-setting", "setting-change"],
    setup(t, {
      emit: _
    }) {
      const {
        earphoneStore: e
      } = q(), k = t, d = _, i = E({
        get: () => k.show,
        set: p => d("update:show", p)
      }), l = E({
        get: () => k.keySetting,
        set: p => {
          d("update:key-setting", p)
        }
      }), n = E(() => W() ? k.tapSelectList.info : k.tapSelectList.info.filter(p => p.type != 14 || e.config.is_xf_ai));
      return (p, v) => {
        const o = X,
          s = Q,
          b = se,
          w = J,
          O = Z;
        return a(), N(O, {
          show: i.value,
          "onUpdate:show": v[1] || (v[1] = A => i.value = A),
          round: "",
          position: "bottom"
        }, {
          default: U(() => [S("div", ke, m(t.activeTitle), 1), M(w, {
            modelValue: l.value,
            "onUpdate:modelValue": v[0] || (v[0] = A => l.value = A)
          }, {
            default: U(() => [M(b, {
              class: "popup",
              inset: ""
            }, {
              default: U(() => [(a(!0), c(I, null, x(n.value, (A, T) => (a(), N(s, {
                title: A.label,
                key: T,
                clickable: "",
                onClick: y => p.$emit("setting-change", A)
              }, {
                "right-icon": U(() => [M(o, {
                  name: A.type
                }, null, 8, ["name"])]),
                _: 2
              }, 1032, ["title", "onClick"]))), 128))]),
              _: 1
            })]),
            _: 1
          }, 8, ["modelValue"])]),
          _: 1
        }, 8, ["show"])
      }
    }
  },
  ye = D(be, [
    ["__scopeId", "data-v-ec620d82"]
  ]),
  Ce = {
    __name: "control",
    setup(t) {
      const {
        write: _,
        earphoneStore: e,
        uniappConfig: k,
        isMagic: d
      } = q(), {
        t: i
      } = j(), {
        proxy: l
      } = ae(), n = $(e.config.is_head_phones ? "ANC" : "left_ear_phone"), p = $(null), v = $(!1), o = $(0), s = $(1), b = $(null), w = $(R.MAPPING()), O = $(R.MAPPINGMAX2()), A = E(() => ({
        "parent-element": !(e.is_classic_bluetooth_state == 2 && k.ble_link_state) || n.value === "left_ear_phone" && (e.deviceInfo.battery === 255 || e.deviceInfo.battery === 0) || n.value === "right_ear_phone" && (e.deviceInfo.right_battery === 255 || e.deviceInfo.right_battery === 0)
      })), T = () => ({
        ANC_list: [{
          title: i("earphone.control.single_click_anc"),
          type: 1,
          mode: e.deviceInfo.tap
        }, {
          title: i("earphone.control.double_click_anc"),
          type: 2,
          mode: e.deviceInfo.double_tap
        }, {
          title: i("earphone.control.long_press_anc"),
          type: 4,
          mode: e.deviceInfo.long_tap
        }],
        EQ_list: [{
          title: i("earphone.control.single_click_eq"),
          type: 1,
          mode: e.deviceInfo.tap
        }, {
          title: i("earphone.control.double_click_eq"),
          type: 2,
          mode: e.deviceInfo.double_tap
        }, {
          title: i("earphone.control.long_press_eq"),
          type: 4,
          mode: e.deviceInfo.long_tap
        }],
        volume_add_list: [{
          title: i("earphone.control.long_volume_add"),
          type: 1,
          mode: e.deviceInfo.volume_add
        }],
        volume_minus_list: [{
          title: i("earphone.control.long_volume_minus"),
          type: 1,
          mode: e.deviceInfo.volume_minus
        }],
        left_list: [{
          title: i("earphone.control.single_click_left"),
          type: 1,
          mode: e.deviceInfo.tap
        }, {
          title: i("earphone.control.double_click_left"),
          type: 2,
          mode: e.deviceInfo.double_tap
        }, {
          title: i("earphone.control.triple_click_left"),
          type: 3,
          mode: e.deviceInfo.triple_tap
        }, {
          title: i("earphone.control.long_press_left"),
          type: 4,
          mode: e.deviceInfo.long_tap
        }],
        right_list: [{
          title: i("earphone.control.single_click_right"),
          type: 5,
          mode: e.deviceInfo.right_tap
        }, {
          title: i("earphone.control.double_click_right"),
          type: 6,
          mode: e.deviceInfo.right_double_tap
        }, {
          title: i("earphone.control.triple_click_right"),
          type: 7,
          mode: e.deviceInfo.right_triple_tap
        }, {
          title: i("earphone.control.long_press_right"),
          type: 8,
          mode: e.deviceInfo.right_long_tap
        }],
        AI_list: [{
          title: i("earphone.control.triple_click"),
          type: 13,
          mode: e.deviceInfo.ai_triple_tap
        }]
      }), y = G(T()), h = G({
        info: []
      });
      e.config.protocol_type === 2 && (w.value = R.MAPPINGMAGIC(), _(ee, {
        list: ["controlInfo"]
      }));
      const F = r => {
          switch (s.value) {
            case 1:
              e.setDeviceInfo({
                tap: r
              });
              break;
            case 2:
              e.setDeviceInfo({
                double_tap: r
              });
              break;
            case 3:
              e.setDeviceInfo({
                triple_tap: r
              });
              break;
            case 4:
              e.setDeviceInfo({
                long_tap: r
              });
              break;
            case 5:
              e.setDeviceInfo({
                right_tap: r
              });
              break;
            case 6:
              e.setDeviceInfo({
                right_double_tap: r
              });
              break;
            case 7:
              e.setDeviceInfo({
                right_triple_tap: r
              });
              break;
            case 8:
              e.setDeviceInfo({
                right_long_tap: r
              });
              break;
            case 12:
              e.setDeviceInfo({
                ai_double_tap: r
              });
              break;
            case 13:
              e.setDeviceInfo({
                ai_triple_tap: r
              });
              break;
            case 14:
              e.setDeviceInfo({
                ai_long_tap: r
              });
              break
          }
        },
        Y = (r, C, P, L) => {
          if (o.value = L, s.value = r, p.value = C, b.value = P, v.value = !0, n.value === "volume_add_ear_phone") return h.info = e.config.is_volume_add_ear_single_tap_options;
          if (n.value === "volume_minus_ear_phone") return h.info = e.config.is_volume_minus_ear_single_tap_options;
          if (n.value === "touch_area") {
            switch (s.value) {
              case 12:
                h.info = e.config.is_AI_double_options;
                break;
              case 13:
                h.info = e.config.is_AI_triple_options;
                break;
              case 14:
                h.info = e.config.is_AI_long_options;
                break
            }
            return
          }
          switch (s.value) {
            case 1:
              h.info = e.config.is_ANC ? e.config.is_ANC_ear_single_tap_options : e.config.is_left_ear_single_tap_options;
              break;
            case 2:
              h.info = e.config.is_ANC ? e.config.is_ANC_ear_single_double_options : e.config.is_left_ear_single_double_options;
              break;
            case 3:
              h.info = e.config.is_ANC ? e.config.is_ANC_ear_single_triple_options : e.config.is_left_ear_single_triple_options;
              break;
            case 4:
              h.info = e.config.is_ANC ? e.config.is_ANC_ear_single_long_options : e.config.is_left_ear_single_long_options;
              break;
            case 5:
              h.info = e.config.is_right_ear_single_tap_options;
              break;
            case 6:
              h.info = e.config.is_right_ear_single_double_options;
              break;
            case 7:
              h.info = e.config.is_right_ear_single_triple_options;
              break;
            case 8:
              h.info = e.config.is_right_ear_single_long_options;
              break
          }
          console.log("===================================="), console.log(h.info), console.log("====================================")
        },
        z = r => {
          if (p.value = r.type, n.value === "volume_add_ear_phone") return y.volume_add_list[o.value].mode = r.type, l.$keyVoiceStatusChange(oe.INSTRUCTION, r.type);
          if (n.value === "volume_minus_ear_phone") return y.volume_minus_list[o.value].mode = r.type, l.$keyVoiceStatusChange(ne.INSTRUCTION, r.type);
          F(r.type);
          const C = [e.deviceInfo.tap, e.deviceInfo.double_tap, e.deviceInfo.triple_tap, e.deviceInfo.long_tap, e.deviceInfo.right_tap, e.deviceInfo.right_double_tap, e.deviceInfo.right_triple_tap, e.deviceInfo.right_long_tap];
          if (C[s.value - 1] = r.type, n.value === "touch_area") {
            const L = [e.deviceInfo.ai_tap, e.deviceInfo.ai_double_tap, e.deviceInfo.ai_triple_tap, e.deviceInfo.ai_long_tap];
            y.AI_list[o.value].mode = r.type;
            const V = new Uint8Array(L);
            l.$keyVoiceStatusChange(ie.INSTRUCTION, V);
            return
          }
          if (e.config.is_max2 ? y.EQ_list[o.value].mode = r.type : e.config.is_max6 || e.config.is_head_phones ? y.ANC_list[o.value].mode = r.type : s.value <= 4 ? y.left_list[s.value - 1].mode = r.type : y.right_list[s.value - 5].mode = r.type, e.config.protocol_type === 2) {
            const L = {
                0: "none",
                1: "callback",
                2: "voiceAssistant",
                3: "prevSong",
                4: "nextSong",
                5: "volumeUp",
                6: "volumeDown",
                7: "play-pause",
                8: "gameMode",
                9: "noiseReduction",
                14: "aiRecording"
              },
              V = ["left-singleClick", "left-doubleClick", "left-tripleClick", "left-longPress", "right-singleClick", "right-doubleClick", "right-tripleClick", "right-longPress"];
            _(le, {
              type: "".concat(V[s.value - 1]),
              value: L[r.type]
            });
            return
          }
          const P = new Uint8Array(C);
          l.$keyVoiceStatusChange(R.INSTRUCTION, P)
        };
      return te(() => ({
        volume_add: e.deviceInfo.volume_add,
        volume_minus: e.deviceInfo.volume_minus,
        tap: e.deviceInfo.tap,
        double_tap: e.deviceInfo.double_tap,
        triple_tap: e.deviceInfo.triple_tap,
        long_tap: e.deviceInfo.long_tap,
        right_tap: e.deviceInfo.right_tap,
        right_double_tap: e.deviceInfo.right_double_tap,
        right_triple_tap: e.deviceInfo.right_triple_tap,
        right_long_tap: e.deviceInfo.right_long_tap
      }), () => {
        Object.assign(y, T())
      }), (r, C) => (a(), c("div", {
        class: g(["box", [u(e).config.is_head_phones ? "ANCS" : ""]])
      }, [M(ge, {
        "is-head-phones": u(e).config.is_head_phones,
        "ear-phones": n.value,
        "locale-name": u(k).locale_name
      }, null, 8, ["is-head-phones", "ear-phones", "locale-name"]), M(he, {
        "is-head-phones": u(e).config.is_head_phones,
        "is-max2": u(e).config.is_max2,
        "is-max6": u(e).config.is_max6,
        "ear-phones": n.value,
        "onUpdate:earPhones": C[0] || (C[0] = P => n.value = P)
      }, null, 8, ["is-head-phones", "is-max2", "is-max6", "ear-phones"]), M(me, {
        "ear-phones": n.value,
        "control-list": y,
        mapping: w.value,
        "mapping-max2": O.value,
        "is-disabled": A.value,
        "is-max2": u(e).config.is_max2,
        "is-max6": u(e).config.is_max6,
        onControlClick: Y
      }, null, 8, ["ear-phones", "control-list", "mapping", "mapping-max2", "is-disabled", "is-max2", "is-max6"]), M(ye, {
        show: v.value,
        "onUpdate:show": C[1] || (C[1] = P => v.value = P),
        "active-title": b.value,
        "tap-select-list": h,
        "key-setting": p.value,
        "onUpdate:keySetting": C[2] || (C[2] = P => p.value = P),
        onSettingChange: z
      }, null, 8, ["show", "active-title", "tap-select-list", "key-setting"])], 2))
    }
  },
  Pe = D(Ce, [
    ["__scopeId", "data-v-1599ec3e"]
  ]);
export {
  Pe as
  default
};