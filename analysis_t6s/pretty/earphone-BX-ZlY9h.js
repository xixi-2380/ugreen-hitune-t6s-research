import {
  O as i,
  f as p,
  j as _,
  Q as r,
  w as n,
  S as l,
  _ as b,
  T as d,
  o as m,
  a as S,
  e as g,
  n as y,
  u as h,
  V as f,
  U as x,
  L as k
} from "./index-BoplerB3.js"; /* empty css                                                 */
function A() {
  const c = i(),
    {
      uniappConfig: a
    } = p();
  _(() => {
    r.on("aiAssistant", e => {
      let {
        action: o,
        data: t
      } = e;
      if (o === "connectState") {
        const s = t === 10;
        c.setSdkLoaded(s)
      }
    }), uni.postMessage({
      data: {
        type: "aiAssistant",
        action: "connectDevice"
      }
    })
  }), n(() => a.VW, (e, o) => {
    e && uni.postMessage({
      data: {
        type: "aiAssistant",
        action: "connectDevice"
      }
    })
  }), l(() => {
    console.info("关闭AI助手"), r.off("aiAssistant")
  })
}
const v = {
    __name: "earphone",
    setup(c) {
      const {
        uniappConfig: a,
        earphoneStore: e
      } = p(), {
        proxy: o
      } = k();
      return d() && A(), n(() => e.batteryLoaded, async t => {
        if (t) {
          o.$keyVoiceStatusChange(f.INSTRUCTION, f.CMD_DATA);
          const s = i();
          setTimeout(() => {
            !s.sdkLoaded && a.platform !== "ios" && d() && !a.isVisitor && uni.postMessage({
              data: {
                type: "reAuthentications"
              }
            })
          }, 1e3), e.config.is_xf_ai && !s.sdkLoaded && !a.isVisitor && uni.postMessage({
            data: {
              type: "aiXF",
              action: "reAuthentications"
            }
          })
        }
      }, {
        immediate: !0
      }), n(() => e.is_classic_bluetooth_state, t => {
        t === 1 || t === 2 || t === !0 || (i().setSdkLoaded(!1), e.setDeviceInfo({
          battery: 255,
          right_battery: 255,
          box_battery: 255,
          maxPacketLength: 0
        }))
      }), n(() => e.ble_link_state, (t, s) => {
        !t && s && (console.info("ble 连接断开,使用户可重新点击连接 ", t, s), e.setClassicBluetoothState(0))
      }), (t, s) => {
        const u = x("router-view");
        return m(), S("div", {
          class: "pages",
          style: y({
            "padding-top": h(a).statusbar + "px"
          })
        }, [g(u)], 4)
      }
    }
  },
  B = b(v, [
    ["__scopeId", "data-v-566cc8bf"]
  ]);
export {
  B as
  default
};