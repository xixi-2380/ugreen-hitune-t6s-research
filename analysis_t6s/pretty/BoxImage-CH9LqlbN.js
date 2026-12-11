import {
  _ as p,
  ae as t,
  c as _,
  o as i,
  a as m,
  b as o,
  m as u,
  u as d
} from "./index-BoplerB3.js";
const f = {
    class: "box-image"
  },
  g = ["src"],
  h = ["src"],
  x = {
    __name: "BoxImage",
    props: {
      imgInfo: {
        type: Object,
        required: !0
      },
      wallpaperInfo: {
        type: Object,
        default: () => null
      }
    },
    setup(s) {
      const c = t(),
        r = s,
        n = _(() => {
          var e, a, l;
          return (e = r.wallpaperInfo) != null && e.wallpaper ? (l = (a = r.wallpaperInfo) == null ? void 0 : a.wallpaper) == null ? void 0 : l.img : c.headphoneBox.wallpaper
        });
      return (e, a) => (i(), m("div", f, [o("img", {
        class: "box-img",
        src: s.imgInfo.headphone_box
      }, null, 8, g), o("div", {
        class: u(["wallpaper", {
          h6: d(c).config.is_h6_magic_box
        }])
      }, [o("img", {
        class: "img",
        src: n.value
      }, null, 8, h)], 2)]))
    }
  },
  w = p(x, [
    ["__scopeId", "data-v-6b6caf39"]
  ]);
export {
  w as _
};