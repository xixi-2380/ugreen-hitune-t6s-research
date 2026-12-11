import {
  _ as X,
  ar as Z,
  f as x,
  g as _,
  h as ee,
  at as te,
  Q as N,
  ay as V,
  s as b,
  V as O,
  c as h,
  w as ae,
  S as se,
  o as g,
  a as R,
  b as s,
  e as d,
  u as r,
  m as y,
  l as U,
  d as k,
  t as l,
  q as w,
  L as oe,
  G as ne,
  az as le,
  aA as M,
  B as ie,
  J as re,
  aB as ce,
  aC as ue,
  P as de
} from "./index-BoplerB3.js"; /* empty css                                                 */
const pe = {
    class: "box"
  },
  me = {
    class: "card"
  },
  ve = {
    class: "rename"
  },
  fe = {
    class: "name"
  },
  _e = {
    class: "btn-list"
  },
  he = {
    class: "content"
  },
  ge = {
    class: "tip"
  },
  ye = {
    class: "text"
  },
  Ce = {
    class: "btn"
  },
  be = {
    class: "content"
  },
  ke = {
    class: "tip"
  },
  we = {
    class: "text"
  },
  $e = {
    class: "btn"
  },
  Ie = {
    __name: "more",
    setup(Ee) {
      const {
        t: m
      } = Z(), {
        write: $,
        earphoneStore: t,
        uniappConfig: i,
        isMagic: Se,
        router: A,
        audioSharingTip: L
      } = x(), v = _(!1), n = _(i.device_name), F = ee({
        1: "earphone.more.Chinese",
        2: "earphone.more.ring",
        0: "earphone.more.English"
      }), {
        proxy: I
      } = oe(), c = _(!1), p = _(!1);
      t.config.protocol_type === 2 ? ($(te, {
        list: ["promptSoundInfo", "connectedDeviceInfo"]
      }), N.on(V, ({
        success: e
      }) => {
        e ? (S(), c.value = !1) : (c.value = !1, b({
          message: m("earphone.more.failed"),
          className: "particulars-detail-popup",
          duration: 2e3
        }))
      })) : I.$keyVoiceStatusChange(O.INSTRUCTION, O.CMD_DATA);
      const E = h(() => t.config.is_ai_assistant || t.config.is_xf_ai),
        f = h(() => ({
          "parent-element": !(t.is_classic_bluetooth_state == 2 && i.ble_link_state && t.batteryLoaded)
        })),
        P = h(() => t.is_classic_bluetooth_state == 2 && i.ble_link_state && t.batteryLoaded),
        Y = h(() => (t.deviceInfo.battery === 255 || t.deviceInfo.right_battery === 255 || t.deviceInfo.battery === 0 || t.deviceInfo.right_battery === 0) && !t.config.is_head_phones),
        C = (e, a, u) => {
          if (a) {
            L();
            return
          }
          if (u) {
            ne({
              title: m("earphone.common.tip"),
              message: m("earphone.equipment.ai_assistant_tip1"),
              theme: "round-button",
              showConfirmButton: !1,
              closeOnClickOverlay: !0
            });
            return
          }
          e === "update-ota" && (t.setIsOtaUpdateOnce(2), t.setOtaUpdate(!1)), A.push({
            name: e
          })
        },
        q = () => {
          if (i.platform !== "ios") C("instructions");
          else {
            console.info("3.0版本 ios说明书查看自行处理");
            const e = {
              type: "getInstructions"
            };
            uni.postMessage({
              data: e
            })
          }
        },
        z = () => {
          c.value = !0
        };
      ae([() => t.is_classic_bluetooth_state, () => i.ble_link_state], ([e, a]) => {
        (e !== 2 || !a) && (c.value = !1)
      });
      const Q = async () => {
        if (t.config.protocol_type === 2) $(le);
        else if (I.$keyVoiceStatusChange(M.INSTRUCTION, M.CMD_DATA), c.value = !1, t.config.is_max2) {
          await ie(200);
          const e = {
            type: "unpairBluetoothDevice"
          };
          uni.postMessage({
            data: e
          }), uni.postMessage({
            data: {
              type: "deleteDevice"
            }
          })
        }
      }, S = () => {
        const e = {
          type: "deleteDevice"
        };
        uni.postMessage({
          data: e
        }), p.value = !1
      }, W = () => {
        p.value = !1, S()
      }, G = () => {
        const e = {
          type: "disconnectBluetoothDevice"
        };
        uni.postMessage({
          data: e
        })
      }, J = () => {
        v.value = !1, n.value = i.device_name
      }, j = () => {
        if (n.value) {
          if (n.value.length < 2 || n.value.length > 30) {
            b({
              message: m("earphone.more.name_empty"),
              className: "particulars-detail-popup",
              duration: 2e3
            });
            return
          }
          n.value = n.value.length > 30 ? n.value.slice(0, 30) : n.value, i.setDeviceName(n.value);
          const e = {
            type: "rename",
            payload: {
              dataBuffer: "",
              name: n.value
            }
          };
          uni.postMessage({
            data: e
          })
        } else return b({
          message: m("earphone.more.name_empty"),
          className: "particulars-detail-popup",
          duration: 2e3
        });
        v.value = !1
      };
      return se(() => {
        t.config.protocol_type === 2 && N.off(V)
      }), (e, a) => {
        var B, D;
        const u = re,
          H = ce,
          K = ue,
          T = de;
        return g(), R("div", pe, [s("div", me, [d(u, {
          "value-class": "no-warp-row",
          title: e.$t("earphone.more.device_name"),
          value: r(i).device_name,
          "is-link": "",
          onClick: a[0] || (a[0] = o => v.value = !0)
        }, null, 8, ["title", "value"]), d(u, {
          title: e.$t("earphone.more.broadcast_voice"),
          class: y(f.value),
          value: e.$t(F[r(t).deviceInfo.sound_type]),
          "is-link": "",
          onClick: a[1] || (a[1] = o => C("sound-type-setting"))
        }, null, 8, ["title", "class", "value"]), r(i).isVisitor ? k("", !0) : (g(), U(u, {
          key: 0,
          title: e.$t("earphone.more.user_manual"),
          value: "",
          "is-link": "",
          onClick: q
        }, null, 8, ["title"])), r(t).config.is_firmware_upgrade_enabled && !r(i).isVisitor ? (g(), U(u, {
          key: 1,
          title: e.$t("earphone.more.firmware_upgrade"),
          class: y([f.value, {
            "cell-ota": ((B = r(t).deviceOtaInfo) == null ? void 0 : B.latestVersion) && ((D = r(t).deviceOtaInfo) == null ? void 0 : D.latestVersion) != "false"
          }]),
          value: r(t).deviceInfo.version || "",
          "is-link": "",
          onClick: a[2] || (a[2] = o => C("update-ota", r(t).deviceInfo.audio_sharing, r(t).deviceInfo.ai_control_state))
        }, null, 8, ["title", "class", "value"])) : k("", !0), d(u, {
          title: e.$t("earphone.more.factory_reset"),
          class: y([f.value, {
            "parent-element": Y.value
          }]),
          "is-link": "",
          value: "",
          onClick: z
        }, null, 8, ["title", "class"]), d(u, {
          title: e.$t("earphone.more.delete_device"),
          "is-link": "",
          value: "",
          onClick: a[3] || (a[3] = o => p.value = !0)
        }, null, 8, ["title"])]), P.value ? (g(), R("div", {
          key: 0,
          class: y(["disconnect", f.value]),
          round: "",
          onClick: G,
          block: ""
        }, [s("span", null, l(e.$t("earphone.more.disconnect")), 1)], 2)) : k("", !0), d(K, {
          show: v.value,
          "onUpdate:show": a[5] || (a[5] = o => v.value = o),
          "close-on-click-overlay": !1,
          showConfirmButton: !1
        }, {
          default: w(() => [s("div", ve, [s("div", fe, l(e.$t("powerroam.device.Rename")), 1), d(H, {
            modelValue: n.value,
            "onUpdate:modelValue": a[4] || (a[4] = o => n.value = o),
            type: "text",
            maxlength: 30,
            formatter: e.formatter,
            "format-trigger": "update:model-value",
            placeholder: e.$t("powerroam.tipInfo.placeholder_rename")
          }, null, 8, ["modelValue", "formatter", "placeholder"]), s("div", _e, [s("div", {
            class: "btn_cancel",
            onClick: J
          }, l(e.$t("powerroam.device.Cancel")), 1), s("div", {
            class: "btn",
            onClick: j
          }, l(e.$t("powerroam.device.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"]), d(T, {
          class: "popup",
          position: "bottom",
          show: c.value,
          "onUpdate:show": a[7] || (a[7] = o => c.value = o),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: w(() => [s("div", he, [s("div", ge, l(e.$t("earphone.more.confirm_factory_reset")), 1), s("div", ye, l(E.value ? e.$t("earphone.more.reset_message_ai") : e.$t("earphone.more.reset_message")), 1), s("div", Ce, [s("div", {
            class: "cancel btn-cancel",
            onClick: a[6] || (a[6] = o => c.value = !1)
          }, l(e.$t("earphone.common.cancel")), 1), s("div", {
            class: "confirm btn-confirm",
            onClick: Q
          }, l(e.$t("earphone.common.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"]), d(T, {
          class: "popup",
          position: "bottom",
          show: p.value,
          "onUpdate:show": a[9] || (a[9] = o => p.value = o),
          round: "",
          style: {
            width: "100%",
            padding: "24px"
          }
        }, {
          default: w(() => [s("div", be, [s("div", ke, l(e.$t("earphone.more.delete_device")), 1), s("div", we, l(E.value ? e.$t("earphone.more.delete_prompt_ai") : e.$t("earphone.more.delete_prompt")), 1), s("div", $e, [s("div", {
            class: "cancel btn-cancel",
            onClick: a[8] || (a[8] = o => p.value = !1)
          }, l(e.$t("earphone.common.cancel")), 1), s("div", {
            class: "confirm btn-confirm",
            onClick: W
          }, l(e.$t("earphone.common.confirm")), 1)])])]),
          _: 1
        }, 8, ["show"])])
      }
    }
  },
  De = X(Ie, [
    ["__scopeId", "data-v-6f09b7be"]
  ]);
export {
  De as
  default
};