import {
  _ as Y,
  c as M,
  o as l,
  a as d,
  b as r,
  n as Ie,
  u as i,
  d as p,
  F as w,
  r as X,
  e as y,
  t as f,
  f as ke,
  g as T,
  N as s,
  h as Ce,
  w as D,
  i as Ee,
  j as Te,
  k as qe,
  l as g,
  m as U,
  p as H,
  s as V,
  q as z,
  v as Ne,
  x as k,
  E as $e,
  y as De,
  z as Oe,
  W as F,
  H as J,
  A as Le,
  B as ie,
  C as oe,
  D as Ae,
  G as ae,
  I as Se,
  R as Me,
  J as we,
  K as Re,
  P as Be,
  L as Pe,
  M as xe
} from "./index-BoplerB3.js";
import {
  C as Ue
} from "./index-C2ykhS48.js";
const He = "" + new URL("../earbuds/lightning.svg", import.meta.url).href,
  Ve = {
    class: "battery-icon"
  },
  ze = {
    class: "battery-outer"
  },
  Fe = {
    class: "battery-inner-wrap"
  },
  Ge = ["src"],
  Qe = {
    __name: "BatteryIcon",
    props: {
      battery: {
        type: Number,
        required: !0
      },
      isCharging: Boolean
    },
    setup(O) {
      const R = O,
        q = M(() => R.battery > 50 ? "#36CF69" : R.battery > 20 ? "#FFEB3B" : "#FF4040");
      return (N, e) => (l(), d("div", Ve, [r("div", ze, [r("div", Fe, [r("div", {
        class: "battery-inner",
        style: Ie({
          width: O.battery + "%",
          backgroundColor: q.value
        })
      }, null, 4)]), O.isCharging ? (l(), d("img", {
        key: 0,
        src: i(He),
        alt: "",
        class: "lightning-icon"
      }, null, 8, Ge)) : p("", !0)]), e[0] || (e[0] = r("div", {
        class: "battery-cap"
      }, null, -1))]))
    }
  },
  Ke = Y(Qe, [
    ["__scopeId", "data-v-d5836842"]
  ]),
  je = {
    class: "battery-info"
  },
  We = {
    class: "battery-item-top"
  },
  Je = {
    class: "battery-item-top-text"
  },
  Xe = ["src"],
  Ye = {
    __name: "BatteryInfo",
    props: {
      batteryList: {
        type: Array,
        default: () => []
      }
    },
    setup(O) {
      return (R, q) => (l(), d("div", je, [(l(!0), d(w, null, X(O.batteryList, (N, e) => (l(), d("div", {
        key: e,
        class: "battery-item"
      }, [r("div", We, [y(Ke, {
        battery: N.battery,
        isCharging: N.isCharging
      }, null, 8, ["battery", "isCharging"]), r("span", Je, f(N.battery) + "%", 1)]), N.iconVisible ? (l(), d("img", {
        key: 0,
        src: N.icon,
        class: "battery-item-icon",
        alt: "Battery Icon"
      }, null, 8, Xe)) : p("", !0)]))), 128))]))
    }
  },
  Ze = Y(Ye, [
    ["__scopeId", "data-v-0a106221"]
  ]),
  et = {
    class: "box"
  },
  tt = {
    class: "device-img"
  },
  nt = ["src"],
  it = {
    class: "card content-battery"
  },
  ot = {
    key: 1,
    class: "content-status"
  },
  at = {
    class: "title"
  },
  st = {
    class: "mode"
  },
  lt = {
    key: 0,
    class: "mode-item"
  },
  rt = ["src", "alt", "onClick"],
  ct = {
    key: 0,
    class: "modeType"
  },
  ut = {
    class: "anc_method"
  },
  dt = {
    class: "anc_method"
  },
  pt = {
    key: 0,
    class: "card card3 EQ"
  },
  _t = {
    class: "arrow"
  },
  ft = {
    class: "rich-text"
  },
  vt = {
    key: 1,
    class: "card card3 game-mode"
  },
  mt = {
    class: "arrow"
  },
  ht = {
    class: "rich-text"
  },
  gt = {
    __name: "equipment",
    setup(O) {
      const {
        clickLeft: R,
        write: q,
        WRITE_GAME_MODE: N,
        earphoneStore: e,
        uniappConfig: c,
        isMagic: yt,
        router: B,
        t: o
      } = ke();

      function G() {
        return c.locale_name === "UGREEN HiTune H6 Pro" || c.locale_name === "UGREEN HiTune T3 Pro"
      }
      const {
        proxy: b
      } = Pe(), Z = [{
        label: o("earphone.equipment.light"),
        value: "light",
        describe: "轻度降噪描述",
        level: 193
      }, {
        label: o("earphone.equipment.medium"),
        value: "medium",
        describe: "中度降噪描述",
        level: 177
      }, {
        label: o("earphone.equipment.deep"),
        value: "deep",
        describe: "深度降噪描述",
        level: 161
      }], I = {
        off: {
          default: k.detail_off,
          selected: k.detail_off_sel
        },
        reduction: {
          default: k.detail_reduction,
          selected: k.detail_reduction_sel
        },
        transparent: {
          default: k.detail_transparent,
          selected: k.detail_transparent_sel
        }
      }, se = T(!1), _ = T(), C = T(o("earphone.equipment.deep")), E = T("true"), $ = T(!1), L = T(e.noise_level), le = Object.values(s.CLOSE), re = Object.values(s.PENETRATE), A = T(null), P = M(() => ({
        "parent-element": !(e.is_classic_bluetooth_state == 2 && c.ble_link_state && (e.deviceInfo.battery !== 255 || e.deviceInfo.right_battery !== 255 || e.deviceInfo.box_battery !== 255))
      })), ee = M(() => e.is_classic_bluetooth_state == 2 && c.ble_link_state && e.batteryLoaded), ce = () => {
        if ($e.includes(c == null ? void 0 : c.locale_name)) {
          const n = De.LIST().find(u => u.MODE === e.deviceInfo.EQ_mode);
          return n ? n.NAME : o("earphone.equipment.equalizer_classic")
        } else {
          const n = Oe.LIST().find(u => u.MODE === e.deviceInfo.EQ_mode);
          return n ? n.NAME : o("earphone.equipment.equilibrium_1")
        }
      }, ue = M(() => [{
        key: "off",
        imageKey: "off",
        alt: "Off",
        label: o("earphone.equipment.noise_control_denoise"),
        show: !0,
        action: () => {
          e.config.protocol_type === 2 ? (q(F, {
            type: "ANCType",
            value: "adaptive"
          }), e.setDeviceInfo({
            noise_mode: "adaptive"
          })) : G() ? b.$keyVoiceStatusChange(s.INSTRUCTION, J.DEPTHList[e.deviceInfo.noise_mode]) : b.$keyVoiceStatusChange(s.INSTRUCTION, s.DEPTHList[e.deviceInfo.noise_mode])
        }
      }, {
        key: "reduction",
        imageKey: "reduction",
        alt: "Reduction",
        label: o("earphone.equipment.noise_close"),
        show: !0,
        action: () => {
          e.config.protocol_type === 2 ? (q(F, {
            type: "ANCType",
            value: "off"
          }), e.setDeviceInfo({
            noise_mode: "off"
          })) : G() ? b.$keyVoiceStatusChange(s.INSTRUCTION, J.CLOSE[e.deviceInfo.noise_mode]) : b.$keyVoiceStatusChange(s.INSTRUCTION, s.CLOSE[e.deviceInfo.noise_mode])
        }
      }, {
        key: "transparent",
        imageKey: "transparent",
        alt: "Transparent",
        label: o("earphone.equipment.noise_control_transparent"),
        show: e.config.is_ambient_sound_effect,
        action: () => {
          e.config.protocol_type === 2 ? (q(F, {
            type: "ANCType",
            value: "transparent"
          }), e.setDeviceInfo({
            noise_mode: "transparent"
          })) : G() ? b.$keyVoiceStatusChange(s.INSTRUCTION, J.PENETRATE[e.deviceInfo.noise_mode]) : b.$keyVoiceStatusChange(s.INSTRUCTION, s.PENETRATE[e.deviceInfo.noise_mode])
        }
      }]), te = T([{
        title: o("earphone.equipment.noise_control_denoise_auto"),
        label: "",
        level: s.AUTO,
        isEnabled: e.config.is_outo_noise_cancelling_enabled
      }, {
        title: o("earphone.equipment.light"),
        label: o("earphone.equipment.anc_light_hint"),
        level: s.MILD,
        isEnabled: !0
      }, {
        title: o("earphone.equipment.medium"),
        label: o("earphone.equipment.anc_medium_hint"),
        level: s.MODERATE,
        isEnabled: !0
      }, {
        title: o("earphone.equipment.deep"),
        label: o("earphone.equipment.anc_deep_hint"),
        level: s.DEPTH,
        isEnabled: !0
      }]), x = Ce({
        off: I.off.default,
        reduction: I.reduction.default,
        transparent: I.transparent.default
      }), de = c.platform !== "ios" ? 3e3 : 1800, pe = Le(t => {
        if (!(e.config.protocol_type === 2 && !e.deviceInfo.maxPacketLength)) {
          if (e.deviceInfo.ai_control_state && e.config.is_ai_noise_cancelling_conflict) {
            V({
              message: o("earphone.equipment.ai_assistant_tip1"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          console.info("currentMode.value=", _.value), console.info("mode.key=", t.key), _.value !== t.key && (t.action(), he(t.key))
        }
      }, de), _e = t => {
        if (c.platform === "ios") {
          if (t === 0) {
            e.setClassicBluetoothState(1);
            const u = {
              type: "connectBluetoothDevice"
            };
            uni.postMessage({
              data: u
            })
          }
          return
        }
        if (!(e.is_classic_bluetooth_state == 2 && c.ble_link_state)) {
          e.setClassicBluetoothState(1), e.bumpConnectAttemptId();
          const u = {
            type: "connectBluetoothDevice"
          };
          uni.postMessage({
            data: u
          })
        }
      }, fe = () => {
        e.deviceInfo.maxPacketLength || xe(["maxPacketLength", "battery", "firmwareVersion", "ANCType", "ANCDepth", "equalizer", "gameMode", "deviceName", "boxMac", "windNoise", 254, "highQualityDecoding", "inBox", "connectedDeviceInfo", "controlInfo"])
      }, ve = M(() => {
        let {
          battery: t,
          right_battery: n,
          box_battery: u
        } = e.deviceInfo;
        const K = [{
            type: "left",
            battery: t,
            icon: k.detail_left
          }, {
            type: "right",
            battery: n,
            icon: k.detail_right
          }, {
            type: "box",
            battery: u,
            icon: k.detail_box
          }],
          v = [];
        return K.forEach(({
          type: S,
          battery: h,
          icon: j
        }) => {
          if (h !== 255 && h !== 0 && (S !== "box" || !e.config.is_box)) {
            const a = S === "box" ? h > 100 : !1;
            c.locale_name === "UGREEN HiTune T6" && S !== "box" && h > 100 && (h = 100), v.push({
              isCharging: a,
              battery: S === "box" && a ? h - 128 : h,
              icon: j,
              iconVisible: !e.config.is_head_phones
            })
          }
        }), v
      }), ne = t => {
        e.config.protocol_type === 2 ? t === "transparent" ? (_.value = "transparent", E.value = !1) : t === "off" ? (_.value = "reduction", E.value = !1) : t === "adaptive" && (E.value = !0, _.value = "off", Z.filter(n => n.value === e.deviceInfo.ANCDepth).forEach(n => {
          C.value = n.label, L.value = n.level, e.setNoiseLevel(n.level)
        })) : le.includes(t) ? (_.value = "reduction", E.value = !1) : re.includes(t) ? (_.value = "transparent", E.value = !1) : (E.value = !0, _.value = "off", t === s.DEPTH && (C.value = o("earphone.equipment.deep")), t === s.MODERATE && (C.value = o("earphone.equipment.medium")), t === s.MILD && (C.value = o("earphone.equipment.light")), t === s.AUTO && (C.value = o("earphone.equipment.noise_control_denoise_auto")), L.value = t, e.setNoiseLevel(t))
      };
      ne(e.deviceInfo.noise_mode);
      const Q = () => {
        x.off = _.value === "off" ? I.reduction.selected : I.reduction.default, x.reduction = _.value === "reduction" ? I.off.selected : I.off.default, x.transparent = _.value === "transparent" ? I.transparent.selected : I.transparent.default
      };
      D(() => e.deviceInfo.ANCDepth, t => {
        Z.filter(n => n.value === t).forEach(n => {
          C.value = n.label, L.value = n.level, e.setNoiseLevel(n.level)
        })
      }, {
        deep: !0
      }), D(ee, t => {
        !t && $.value && ($.value = !1)
      }), D(() => e.deviceInfo.noise_mode, (t, n) => {
        ne(t), console.log("newValue=", t), console.log("currentMode=", _.value), Q()
      }, {
        immediate: !0
      }), D(() => e.is_classic_bluetooth_state == 2 && c.ble_link_state, async (t, n) => {
        t && A.value && clearTimeout(A.value)
      }, {
        immediate: !0
      }), D(() => c.ble_link_state, async (t, n) => {
        t && c.platform == "ios" ? (e.config.protocol_type === 2 ? (await ie(1e3), fe()) : (await ie(1e3), b.$keyVoiceStatusChange(oe.INSTRUCTION, oe.CMD_DATA)), A.value && clearTimeout(A.value)) : t && c.platform !== "ios" ? se.value = !1 : e.setDeviceInfo({
          maxPacketLength: null
        })
      }, {
        immediate: !0
      }), D(() => c.BTSwitch, t => {
        !t && $.value && ($.value = !1)
      });
      const m = (t, n, u) => {
        if (t === "ai-switch" && c.isVisitor) {
          Ae(c, B, o);
          return
        }
        if (u) {
          ae({
            title: o("earphone.common.tip"),
            message: o("earphone.equipment.ai_assistant_tip1"),
            theme: "round-button",
            showConfirmButton: !1,
            closeOnClickOverlay: !0
          });
          return
        }
        if (n) {
          ae({
            title: o("earphone.common.tip"),
            message: o("earphone.equipment.audio_sharing_available_tip1"),
            theme: "round-button",
            showConfirmButton: !1,
            closeOnClickOverlay: !0
          });
          return
        }
        B.push({
          name: t
        })
      };

      function me() {
        e.deviceInfo.boxMac ? c.readUserGuide ? B.push({
          name: "earphone-case"
        }) : B.push({
          name: "box-userguide",
          query: {
            from: "userguide"
          }
        }) : V({
          message: o("earphone.magic.link_error"),
          className: "particulars-detail-popup",
          duration: 2e3
        })
      }
      const he = t => {
          e.config.protocol_type === 2 && (_.value = t, E.value = t === "off")
        },
        ge = (t, n) => {
          e.config.protocol_type === 2 ? q(F, {
            type: t,
            value: n
          }) : b.$keyVoiceStatusChange(s.INSTRUCTION, n)
        },
        ye = t => {
          if (e.deviceInfo.ai_control_state && e.config.is_ai_noise_cancelling_conflict) {
            V({
              message: o("earphone.equipment.ai_assistant_tip1"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          _.value = "off", L.value = t;
          const n = {
            [s.DEPTH]: o("earphone.equipment.deep"),
            [s.MODERATE]: o("earphone.equipment.medium"),
            [s.MILD]: o("earphone.equipment.light"),
            [s.AUTO]: o("earphone.equipment.auto")
          };
          if (C.value = n[t] || o("earphone.equipment.auto"), e.config.protocol_type === 2) {
            const u = {
              [s.DEPTH]: "deep",
              [s.MODERATE]: "medium",
              [s.MILD]: "light"
            };
            ge("ANCDepth", u[t]), e.setDeviceInfo({
              ANCDepth: u[t]
            })
          } else b.$keyVoiceStatusChange(s.INSTRUCTION, t);
          e.setNoiseLevel(t)
        };
      return D(() => e.config.is_outo_noise_cancelling_enabled, async (t, n) => {
        t && (te.value[0] = {
          title: o("earphone.equipment.noise_control_denoise_auto"),
          label: "",
          level: s.AUTO,
          isEnabled: e.config.is_outo_noise_cancelling_enabled
        })
      }), Ee(() => {
        Q()
      }), Te(() => {
        Q(), A.value && clearTimeout(A.value)
      }), (t, n) => {
        const u = Se,
          K = Me,
          v = we,
          S = Ue,
          h = Re,
          j = Be;
        return l(), d("div", et, [r("div", tt, [r("img", {
          src: i(qe)(i(c).locale_name),
          alt: "",
          srcset: "",
          loading: "lazy"
        }, null, 8, nt)]), r("div", it, [ee.value ? (l(), g(Ze, {
          key: 0,
          class: U(P.value),
          batteryList: ve.value
        }, null, 8, ["class", "batteryList"])) : (l(), d("div", ot, [H(f(t.$t("earphone.equipment.device_offline")), 1), r("span", {
          class: "link",
          onClick: n[0] || (n[0] = a => _e(i(e).is_classic_bluetooth_state))
        }, f(i(e).is_classic_bluetooth_state == 0 ? t.$t("earphone.equipment.connect") : t.$t("earphone.equipment.connect_ing")), 1)]))]), i(e).config.is_box ? (l(), d("div", {
          key: 0,
          class: "card ear-box",
          onClick: n[1] || (n[1] = a => me())
        }, [H(f(t.$t("earphone.equipment.charging_box_settings")), 1), r("span", null, [y(u, {
          class: "icon",
          name: "arrow",
          size: "16"
        })])])) : p("", !0), i(e).config.is_noise_cancelling_enabled ? (l(), d("div", {
          key: 1,
          class: U(["card noise-reduction", [P.value, {
            "noise-disabled": i(e).deviceInfo.ai_control_state && i(e).config.is_ai_noise_cancelling_conflict
          }]])
        }, [r("div", at, f(t.$t("earphone.equipment.noise_control")), 1), r("div", st, [(l(!0), d(w, null, X(ue.value, (a, W) => (l(), d(w, {
          key: W
        }, [a.show ? (l(), d("div", lt, [r("img", {
          src: x[a.imageKey],
          alt: a.alt,
          onClick: be => i(pe)(a)
        }, null, 8, rt), r("span", null, f(a.label), 1)])) : p("", !0)], 64))), 128))]), E.value && i(e).config.is_deep_noise_cancelling_enabled ? (l(), d("div", ct, [r("span", ut, f(t.$t("earphone.equipment.anc_method")), 1), r("span", {
          onClick: n[2] || (n[2] = a => i(e).deviceInfo.ai_control_state && i(e).config.is_ai_noise_cancelling_conflict ? i(V)({
            message: t.$t("earphone.equipment.ai_assistant_tip1"),
            className: "particulars-detail-popup",
            duration: 2e3
          }) : $.value = !0)
        }, [H(f(C.value) + " ", 1), y(u, {
          name: "arrow",
          size: "12"
        })])])) : p("", !0), y(j, {
          show: $.value,
          "onUpdate:show": n[4] || (n[4] = a => $.value = a),
          round: "",
          position: "bottom"
        }, {
          default: z(() => [y(h, {
            modelValue: L.value,
            "onUpdate:modelValue": n[3] || (n[3] = a => L.value = a)
          }, {
            default: z(() => [y(S, {
              inset: ""
            }, {
              default: z(() => [(l(!0), d(w, null, X(te.value, (a, W) => (l(), d(w, null, [a.isEnabled ? (l(), g(v, {
                key: W,
                title: a.title,
                label: a.label,
                clickable: "",
                class: "cell",
                onClick: be => ye(a.level)
              }, {
                "right-icon": z(() => [y(K, {
                  name: a.level
                }, null, 8, ["name"])]),
                _: 2
              }, 1032, ["title", "label", "onClick"])) : p("", !0)], 64))), 256))]),
              _: 1
            })]),
            _: 1
          }, 8, ["modelValue"])]),
          _: 1
        }, 8, ["show"]), i(e).config.is_windNoise ? (l(), d("div", {
          key: 1,
          class: "modeType",
          onClick: n[5] || (n[5] = a => m("wind-noise", i(e).deviceInfo.audio_sharing, i(e).deviceInfo.ai_control_state))
        }, [r("span", dt, f(t.$t("earphone.equipment.wind_noise_mode")), 1), r("span", null, [H(f(t.$t("earphone.equipment.".concat(i(e).deviceInfo.windNoise ? "open" : "close"))) + " ", 1), y(u, {
          name: "arrow",
          size: "12"
        })])])) : p("", !0)], 2)) : p("", !0), r("div", {
          class: U(["card2", P.value])
        }, [i(e).config.is_equalizer_enabled ? (l(), d("div", pt, [r("div", {
          class: "title",
          onClick: n[6] || (n[6] = a => m("eq-mode", i(e).deviceInfo.audio_sharing, !1))
        }, [r("span", null, f(t.$t("earphone.equipment.equalizer")), 1), r("span", _t, [y(u, {
          size: "16",
          name: "arrow"
        })])]), r("div", ft, f(ce()), 1)])) : p("", !0), i(e).config.is_game_mode ? (l(), d("div", vt, [r("div", {
          class: "title",
          onClick: n[7] || (n[7] = a => m("game-mode", i(e).deviceInfo.audio_sharing, !1))
        }, [r("span", null, f(t.$t("earphone.equipment.game_mode")), 1), r("span", mt, [y(u, {
          size: "16",
          name: "arrow"
        })])]), r("div", ht, f(i(e).deviceInfo.game_mode ? t.$t("earphone.equipment.open") : t.$t("earphone.equipment.close")), 1)])) : p("", !0)], 2), r("div", {
          class: U(["card device-attributes", P.value])
        }, [i(e).config.is_pairing_settings ? (l(), g(v, {
          key: 0,
          title: t.$t("earphone.speaker.pairing_settings"),
          "is-link": "",
          onClick: n[8] || (n[8] = a => m("pairing-settings"))
        }, null, 8, ["title"])) : p("", !0), !i(Ne)() && i(e).config.is_ai_assistant ? (l(), g(v, {
          key: 1,
          title: i(e).config.is_max6 ? t.$t("earphone.equipment.ai_assistant") : t.$t("earphone.equipment.ai_assistant1"),
          "is-link": "",
          onClick: n[9] || (n[9] = a => m("ai-switch", i(e).deviceInfo.audio_sharing))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_spatial_audio_enabled ? (l(), g(v, {
          key: 2,
          title: t.$t("earphone.equipment.space_sound"),
          "is-link": "",
          onClick: n[10] || (n[10] = a => m("space-acoustics", i(e).deviceInfo.audio_sharing, i(e).deviceInfo.ai_control_state))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_dual_device_pairing_enabled ? (l(), g(v, {
          key: 3,
          title: t.$t("earphone.equipment.earbuds_dual"),
          "is-link": "",
          onClick: n[11] || (n[11] = a => m("double-link", i(e).deviceInfo.audio_sharing, i(e).deviceInfo.ai_control_state))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_headphone_finder_enabled ? (l(), g(v, {
          key: 4,
          title: t.$t("earphone.equipment.find_earbuds"),
          "is-link": "",
          onClick: n[12] || (n[12] = a => m("headphone-finder"))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_high_quality_decoding_enabled && i(c).platform !== "ios" ? (l(), g(v, {
          key: 5,
          title: t.$t("earphone.equipment.audio_decoder"),
          "is-link": "",
          onClick: n[13] || (n[13] = a => m("acoustics-code", i(e).deviceInfo.audio_sharing, i(e).deviceInfo.ai_control_state))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_wear_detection_enabled ? (l(), g(v, {
          key: 6,
          title: t.$t("earphone.equipment.wear_detection"),
          "is-link": "",
          onClick: n[14] || (n[14] = a => m("wear-detection"))
        }, null, 8, ["title"])) : p("", !0), i(e).config.is_audio_sharing_available ? (l(), g(v, {
          key: 7,
          title: t.$t("earphone.equipment.audio_sharing_available"),
          "is-link": "",
          onClick: n[15] || (n[15] = a => m("audio-share", null, i(e).deviceInfo.ai_control_state))
        }, null, 8, ["title"])) : p("", !0)], 2)])
      }
    }
  },
  kt = Y(gt, [
    ["__scopeId", "data-v-f10c9564"]
  ]);
export {
  kt as
  default
};