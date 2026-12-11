import {
  bC as un,
  bD as ln,
  Q as cr
} from "./index-BoplerB3.js";
var pr = {
  exports: {}
};
const fn = {},
  cn = Object.freeze(Object.defineProperty({
    __proto__: null,
    default: fn
  }, Symbol.toStringTag, {
    value: "Module"
  })),
  wt = un(cn);
(function(m, g) {
  var w = void 0,
    b = function(q) {
      return w || (w = new Promise(function(N, D) {
        var A = typeof q < "u" ? q : {},
          z = A.onAbort;
        A.onAbort = function(e) {
          D(new Error(e)), z && z(e)
        }, A.postRun = A.postRun || [], A.postRun.push(function() {
          N(A)
        }), m = void 0;
        var o;
        o || (o = typeof A < "u" ? A : {});
        var V = typeof window == "object",
          L = typeof importScripts == "function",
          Z = typeof process == "object" && typeof process.versions == "object" && typeof process.versions.node == "string";
        o.onRuntimeInitialized = function() {
          function e(s, l) {
            switch (typeof l) {
              case "boolean":
                sn(s, l ? 1 : 0);
                break;
              case "number":
                rn(s, l);
                break;
              case "string":
                nn(s, l, -1, -1);
                break;
              case "object":
                if (l === null) ur(s);
                else if (l.length != null) {
                  var c = Ue(l, Ce);
                  on(s, c, l.length, -1), Be(c)
                } else Je(s, "Wrong API use : tried to return a value of an unknown type (" + l + ").", -1);
                break;
              default:
                ur(s)
            }
          }

          function t(s, l) {
            for (var c = [], y = 0; y < s; y += 1) {
              var M = ee(l + 4 * y, "i32"),
                I = Vr(M);
              if (I === 1 || I === 2) M = tn(M);
              else if (I === 3) M = Zr(M);
              else if (I === 4) {
                I = M, M = Xr(I), I = en(I);
                for (var Q = new Uint8Array(M), J = 0; J < M; J += 1) Q[J] = $[I + J];
                M = Q
              } else M = null;
              c.push(M)
            }
            return c
          }

          function r(s, l) {
            this.Ka = s, this.db = l, this.Ia = 1, this.eb = []
          }

          function n(s, l) {
            if (this.db = l, l = qe(s) + 1, this.Xa = mt(l), this.Xa === null) throw Error("Unable to allocate memory for the SQL string");
            te(s, F, this.Xa, l), this.cb = this.Xa, this.Ta = this.hb = null
          }

          function i(s) {
            if (this.filename = "dbfile_" + (4294967295 * Math.random() >>> 0), s != null) {
              var l = this.filename,
                c = "/",
                y = l;
              if (c && (c = typeof c == "string" ? c : Ge(c), y = l ? fe(c + "/" + l) : c), l = xt(!0, !0), y = Le(y, (l !== void 0 ? l : 438) & 4095 | 32768, 0), s) {
                if (typeof s == "string") {
                  c = Array(s.length);
                  for (var M = 0, I = s.length; M < I; ++M) c[M] = s.charCodeAt(M);
                  s = c
                }
                $e(y, l | 146), c = we(y, 577), Vt(c, s, 0, s.length, 0), ut(c), $e(y, l)
              }
            }
            this.handleError(p(this.filename, a)), this.db = ee(a, "i32"), fr(this.db), this.Ya = {}, this.Ma = {}
          }
          var a = se(4),
            u = o.cwrap,
            p = u("sqlite3_open", "number", ["string", "number"]),
            S = u("sqlite3_close_v2", "number", ["number"]),
            v = u("sqlite3_exec", "number", ["number", "string", "number", "number", "number"]),
            G = u("sqlite3_changes", "number", ["number"]),
            P = u("sqlite3_prepare_v2", "number", ["number", "string", "number", "number", "number"]),
            nr = u("sqlite3_sql", "string", ["number"]),
            xr = u("sqlite3_normalized_sql", "string", ["number"]),
            ir = u("sqlite3_prepare_v2", "number", ["number", "number", "number", "number", "number"]),
            Gr = u("sqlite3_bind_text", "number", ["number", "number", "number", "number", "number"]),
            or = u("sqlite3_bind_blob", "number", ["number", "number", "number", "number", "number"]),
            Lr = u("sqlite3_bind_double", "number", ["number", "number", "number"]),
            Tr = u("sqlite3_bind_int", "number", ["number", "number", "number"]),
            $r = u("sqlite3_bind_parameter_index", "number", ["number", "string"]),
            Pr = u("sqlite3_step", "number", ["number"]),
            Hr = u("sqlite3_errmsg", "string", ["number"]),
            Wr = u("sqlite3_column_count", "number", ["number"]),
            Cr = u("sqlite3_data_count", "number", ["number"]),
            Ur = u("sqlite3_column_double", "number", ["number", "number"]),
            sr = u("sqlite3_column_text", "string", ["number", "number"]),
            jr = u("sqlite3_column_blob", "number", ["number", "number"]),
            Br = u("sqlite3_column_bytes", "number", ["number", "number"]),
            zr = u("sqlite3_column_type", "number", ["number", "number"]),
            Jr = u("sqlite3_column_name", "string", ["number", "number"]),
            Kr = u("sqlite3_reset", "number", ["number"]),
            Qr = u("sqlite3_clear_bindings", "number", ["number"]),
            Yr = u("sqlite3_finalize", "number", ["number"]),
            ar = u("sqlite3_create_function_v2", "number", "number string number number number number number number number".split(" ")),
            Vr = u("sqlite3_value_type", "number", ["number"]),
            Xr = u("sqlite3_value_bytes", "number", ["number"]),
            Zr = u("sqlite3_value_text", "string", ["number"]),
            en = u("sqlite3_value_blob", "number", ["number"]),
            tn = u("sqlite3_value_double", "number", ["number"]),
            rn = u("sqlite3_result_double", "", ["number", "number"]),
            ur = u("sqlite3_result_null", "", ["number"]),
            nn = u("sqlite3_result_text", "", ["number", "string", "number", "number"]),
            on = u("sqlite3_result_blob", "", ["number", "number", "number", "number"]),
            sn = u("sqlite3_result_int", "", ["number", "number"]),
            Je = u("sqlite3_result_error", "", ["number", "string", "number"]),
            lr = u("sqlite3_aggregate_context", "number", ["number", "number"]),
            fr = u("RegisterExtensionFunctions", "number", ["number"]);
          r.prototype.bind = function(s) {
            if (!this.Ka) throw "Statement closed";
            return this.reset(), Array.isArray(s) ? this.vb(s) : s != null && typeof s == "object" ? this.wb(s) : !0
          }, r.prototype.step = function() {
            if (!this.Ka) throw "Statement closed";
            this.Ia = 1;
            var s = Pr(this.Ka);
            switch (s) {
              case 100:
                return !0;
              case 101:
                return !1;
              default:
                throw this.db.handleError(s)
            }
          }, r.prototype.qb = function(s) {
            return s == null && (s = this.Ia, this.Ia += 1), Ur(this.Ka, s)
          }, r.prototype.zb = function(s) {
            if (s == null && (s = this.Ia, this.Ia += 1), s = sr(this.Ka, s), typeof BigInt != "function") throw Error("BigInt is not supported");
            return BigInt(s)
          }, r.prototype.Ab = function(s) {
            return s == null && (s = this.Ia, this.Ia += 1), sr(this.Ka, s)
          }, r.prototype.getBlob = function(s) {
            s == null && (s = this.Ia, this.Ia += 1);
            var l = Br(this.Ka, s);
            s = jr(this.Ka, s);
            for (var c = new Uint8Array(l), y = 0; y < l; y += 1) c[y] = $[s + y];
            return c
          }, r.prototype.get = function(s, l) {
            l = l || {}, s != null && this.bind(s) && this.step(), s = [];
            for (var c = Cr(this.Ka), y = 0; y < c; y += 1) switch (zr(this.Ka, y)) {
              case 1:
                var M = l.useBigInt ? this.zb(y) : this.qb(y);
                s.push(M);
                break;
              case 2:
                s.push(this.qb(y));
                break;
              case 3:
                s.push(this.Ab(y));
                break;
              case 4:
                s.push(this.getBlob(y));
                break;
              default:
                s.push(null)
            }
            return s
          }, r.prototype.getColumnNames = function() {
            for (var s = [], l = Wr(this.Ka), c = 0; c < l; c += 1) s.push(Jr(this.Ka, c));
            return s
          }, r.prototype.getAsObject = function(s, l) {
            s = this.get(s, l), l = this.getColumnNames();
            for (var c = {}, y = 0; y < l.length; y += 1) c[l[y]] = s[y];
            return c
          }, r.prototype.getSQL = function() {
            return nr(this.Ka)
          }, r.prototype.getNormalizedSQL = function() {
            return xr(this.Ka)
          }, r.prototype.run = function(s) {
            return s != null && this.bind(s), this.step(), this.reset()
          }, r.prototype.mb = function(s, l) {
            l == null && (l = this.Ia, this.Ia += 1), s = Ot(s);
            var c = Ue(s, Ce);
            this.eb.push(c), this.db.handleError(Gr(this.Ka, l, c, s.length - 1, 0))
          }, r.prototype.ub = function(s, l) {
            l == null && (l = this.Ia, this.Ia += 1);
            var c = Ue(s, Ce);
            this.eb.push(c), this.db.handleError(or(this.Ka, l, c, s.length, 0))
          }, r.prototype.lb = function(s, l) {
            l == null && (l = this.Ia, this.Ia += 1), this.db.handleError((s === (s | 0) ? Tr : Lr)(this.Ka, l, s))
          }, r.prototype.xb = function(s) {
            s == null && (s = this.Ia, this.Ia += 1), or(this.Ka, s, 0, 0, 0)
          }, r.prototype.nb = function(s, l) {
            switch (l == null && (l = this.Ia, this.Ia += 1), typeof s) {
              case "string":
                this.mb(s, l);
                return;
              case "number":
                this.lb(s, l);
                return;
              case "bigint":
                this.mb(s.toString(), l);
                return;
              case "boolean":
                this.lb(s + 0, l);
                return;
              case "object":
                if (s === null) {
                  this.xb(l);
                  return
                }
                if (s.length != null) {
                  this.ub(s, l);
                  return
                }
            }
            throw "Wrong API use : tried to bind a value of an unknown type (" + s + ")."
          }, r.prototype.wb = function(s) {
            var l = this;
            return Object.keys(s).forEach(function(c) {
              var y = $r(l.Ka, c);
              y !== 0 && l.nb(s[c], y)
            }), !0
          }, r.prototype.vb = function(s) {
            for (var l = 0; l < s.length; l += 1) this.nb(s[l], l + 1);
            return !0
          }, r.prototype.reset = function() {
            return this.freemem(), Qr(this.Ka) === 0 && Kr(this.Ka) === 0
          }, r.prototype.freemem = function() {
            for (var s;
              (s = this.eb.pop()) !== void 0;) Be(s)
          }, r.prototype.free = function() {
            this.freemem();
            var s = Yr(this.Ka) === 0;
            return delete this.db.Ya[this.Ka], this.Ka = 0, s
          }, n.prototype.next = function() {
            if (this.Xa === null) return {
              done: !0
            };
            if (this.Ta !== null && (this.Ta.free(), this.Ta = null), !this.db.db) throw this.fb(), Error("Database closed");
            var s = De(),
              l = se(4);
            ge(a), ge(l);
            try {
              this.db.handleError(ir(this.db.db, this.cb, -1, a, l)), this.cb = ee(l, "i32");
              var c = ee(a, "i32");
              return c === 0 ? (this.fb(), {
                done: !0
              }) : (this.Ta = new r(c, this.db), this.db.Ya[c] = this.Ta, {
                value: this.Ta,
                done: !1
              })
            } catch (y) {
              throw this.hb = tt(this.cb), this.fb(), y
            } finally {
              Se(s)
            }
          }, n.prototype.fb = function() {
            Be(this.Xa), this.Xa = null
          }, n.prototype.getRemainingSQL = function() {
            return this.hb !== null ? this.hb : tt(this.cb)
          }, typeof Symbol == "function" && typeof Symbol.iterator == "symbol" && (n.prototype[Symbol.iterator] = function() {
            return this
          }), i.prototype.run = function(s, l) {
            if (!this.db) throw "Database closed";
            if (l) {
              s = this.prepare(s, l);
              try {
                s.step()
              } finally {
                s.free()
              }
            } else this.handleError(v(this.db, s, 0, 0, a));
            return this
          }, i.prototype.exec = function(s, l, c) {
            if (!this.db) throw "Database closed";
            var y = De(),
              M = null;
            try {
              var I = ht(s),
                Q = se(4);
              for (s = []; ee(I, "i8") !== 0;) {
                ge(a), ge(Q), this.handleError(ir(this.db, I, -1, a, Q));
                var J = ee(a, "i32");
                if (I = ee(Q, "i32"), J !== 0) {
                  var B = null;
                  for (M = new r(J, this), l != null && M.bind(l); M.step();) B === null && (B = {
                    columns: M.getColumnNames(),
                    values: []
                  }, s.push(B)), B.values.push(M.get(null, c));
                  M.free()
                }
              }
              return s
            } catch (Y) {
              throw M && M.free(), Y
            } finally {
              Se(y)
            }
          }, i.prototype.each = function(s, l, c, y, M) {
            typeof l == "function" && (y = c, c = l, l = void 0), s = this.prepare(s, l);
            try {
              for (; s.step();) c(s.getAsObject(null, M))
            } finally {
              s.free()
            }
            if (typeof y == "function") return y()
          }, i.prototype.prepare = function(s, l) {
            if (ge(a), this.handleError(P(this.db, s, -1, a, 0)), s = ee(a, "i32"), s === 0) throw "Nothing to prepare";
            var c = new r(s, this);
            return l != null && c.bind(l), this.Ya[s] = c
          }, i.prototype.iterateStatements = function(s) {
            return new n(s, this)
          }, i.prototype.export = function() {
            Object.values(this.Ya).forEach(function(l) {
              l.free()
            }), Object.values(this.Ma).forEach(ye), this.Ma = {}, this.handleError(S(this.db));
            var s = Ir(this.filename);
            return this.handleError(p(this.filename, a)), this.db = ee(a, "i32"), fr(this.db), s
          }, i.prototype.close = function() {
            this.db !== null && (Object.values(this.Ya).forEach(function(s) {
              s.free()
            }), Object.values(this.Ma).forEach(ye), this.Ma = {}, this.handleError(S(this.db)), Bt("/" + this.filename), this.db = null)
          }, i.prototype.handleError = function(s) {
            if (s === 0) return null;
            throw s = Hr(this.db), Error(s)
          }, i.prototype.getRowsModified = function() {
            return G(this.db)
          }, i.prototype.create_function = function(s, l) {
            Object.prototype.hasOwnProperty.call(this.Ma, s) && (ye(this.Ma[s]), delete this.Ma[s]);
            var c = je(function(y, M, I) {
              M = t(M, I);
              try {
                var Q = l.apply(null, M)
              } catch (J) {
                Je(y, J, -1);
                return
              }
              e(y, Q)
            }, "viii");
            return this.Ma[s] = c, this.handleError(ar(this.db, s, l.length, 1, 0, c, 0, 0, 0)), this
          }, i.prototype.create_aggregate = function(s, l) {
            var c = l.init || function() {
                return null
              },
              y = l.finalize || function(B) {
                return B
              },
              M = l.step;
            if (!M) throw "An aggregate function must have a step function in " + s;
            var I = {};
            Object.hasOwnProperty.call(this.Ma, s) && (ye(this.Ma[s]), delete this.Ma[s]), l = s + "__finalize", Object.hasOwnProperty.call(this.Ma, l) && (ye(this.Ma[l]), delete this.Ma[l]);
            var Q = je(function(B, Y, pt) {
                var me = lr(B, 1);
                Object.hasOwnProperty.call(I, me) || (I[me] = c()), Y = t(Y, pt), Y = [I[me]].concat(Y);
                try {
                  I[me] = M.apply(null, Y)
                } catch (an) {
                  delete I[me], Je(B, an, -1)
                }
              }, "viii"),
              J = je(function(B) {
                var Y = lr(B, 1);
                try {
                  var pt = y(I[Y])
                } catch (me) {
                  delete I[Y], Je(B, me, -1);
                  return
                }
                e(B, pt), delete I[Y]
              }, "vi");
            return this.Ma[s] = Q, this.Ma[l] = J, this.handleError(ar(this.db, s, M.length - 1, 1, 0, 0, Q, J, 0)), this
          }, o.Database = i
        };
        var T = Object.assign({}, o),
          K = "./this.program",
          U = "",
          Qe, Oe;
        if (Z) {
          var Ye = wt,
            yt = wt;
          U = __dirname + "/", Oe = e => (e = Ne(e) ? new URL(e) : yt.normalize(e), Ye.readFileSync(e)), Qe = e => (e = Ne(e) ? new URL(e) : yt.normalize(e), new Promise((t, r) => {
            Ye.readFile(e, void 0, (n, i) => {
              n ? r(n) : t(i.buffer)
            })
          })), !o.thisProgram && 1 < process.argv.length && (K = process.argv[1].replace(/\\/g, "/")), process.argv.slice(2), m.exports = o
        } else(V || L) && (L ? U = self.location.href : typeof document < "u" && document.currentScript && (U = document.currentScript.src), U = U.startsWith("blob:") ? "" : U.substr(0, U.replace(/[?#].*/, "").lastIndexOf("/") + 1), L && (Oe = e => {
          var t = new XMLHttpRequest;
          return t.open("GET", e, !1), t.responseType = "arraybuffer", t.send(null), new Uint8Array(t.response)
        }), Qe = e => Ne(e) ? new Promise((t, r) => {
          var n = new XMLHttpRequest;
          n.open("GET", e, !0), n.responseType = "arraybuffer", n.onload = () => {
            (n.status == 200 || n.status == 0 && n.response) && r(n.response), t(n.status)
          }, n.onerror = t, n.send(null)
        }) : fetch(e, {
          credentials: "same-origin"
        }).then(t => t.ok ? t.arrayBuffer() : Promise.reject(Error(t.status + " : " + t.url))));
        var _t = o.print || console.log.bind(console),
          ue = o.printErr || console.error.bind(console);
        Object.assign(o, T), T = null, o.thisProgram && (K = o.thisProgram);
        var _e;
        o.wasmBinary && (_e = o.wasmBinary);
        var Re, bt = !1,
          $, F, be, _, k, Ve, Xe;

        function vt() {
          var e = Re.buffer;
          o.HEAP8 = $ = new Int8Array(e), o.HEAP16 = be = new Int16Array(e), o.HEAPU8 = F = new Uint8Array(e), o.HEAPU16 = new Uint16Array(e), o.HEAP32 = _ = new Int32Array(e), o.HEAPU32 = k = new Uint32Array(e), o.HEAPF32 = Ve = new Float32Array(e), o.HEAPF64 = Xe = new Float64Array(e)
        }
        var gt = [],
          qt = [],
          Et = [];

        function wr() {
          var e = o.preRun.shift();
          gt.unshift(e)
        }
        var le = 0,
          ve = null;

        function ie(e) {
          var t;
          throw (t = o.onAbort) == null || t.call(o, e), e = "Aborted(" + e + ")", ue(e), bt = !0, new WebAssembly.RuntimeError(e + ". Build with -sASSERTIONS for more info.")
        }
        var Mt = e => e.startsWith("data:application/octet-stream;base64,"),
          Ne = e => e.startsWith("file://"),
          Ze;

        function At(e) {
          if (e == Ze && _e) return new Uint8Array(_e);
          if (Oe) return Oe(e);
          throw "both async and sync fetching of the wasm failed"
        }

        function yr(e) {
          return _e ? Promise.resolve().then(() => At(e)) : Qe(e).then(t => new Uint8Array(t), () => At(e))
        }

        function Ft(e, t, r) {
          return yr(e).then(n => WebAssembly.instantiate(n, t)).then(r, n => {
            ue("failed to asynchronously prepare wasm: ".concat(n)), ie(n)
          })
        }

        function _r(e, t) {
          var r = Ze;
          _e || typeof WebAssembly.instantiateStreaming != "function" || Mt(r) || Ne(r) || Z || typeof fetch != "function" ? Ft(r, e, t) : fetch(r, {
            credentials: "same-origin"
          }).then(n => WebAssembly.instantiateStreaming(n, e).then(t, function(i) {
            return ue("wasm streaming compile failed: ".concat(i)), ue("falling back to ArrayBuffer instantiation"), Ft(r, e, t)
          }))
        }
        var d, R, et = e => {
          for (; 0 < e.length;) e.shift()(o)
        };

        function ee(e, t = "i8") {
          switch (t.endsWith("*") && (t = "*"), t) {
            case "i1":
              return $[e];
            case "i8":
              return $[e];
            case "i16":
              return be[e >> 1];
            case "i32":
              return _[e >> 2];
            case "i64":
              ie("to do getValue(i64) use WASM_BIGINT");
            case "float":
              return Ve[e >> 2];
            case "double":
              return Xe[e >> 3];
            case "*":
              return k[e >> 2];
            default:
              ie("invalid type for getValue: ".concat(t))
          }
        }

        function ge(e) {
          var t = "i32";
          switch (t.endsWith("*") && (t = "*"), t) {
            case "i1":
              $[e] = 0;
              break;
            case "i8":
              $[e] = 0;
              break;
            case "i16":
              be[e >> 1] = 0;
              break;
            case "i32":
              _[e >> 2] = 0;
              break;
            case "i64":
              ie("to do setValue(i64) use WASM_BIGINT");
            case "float":
              Ve[e >> 2] = 0;
              break;
            case "double":
              Xe[e >> 3] = 0;
              break;
            case "*":
              k[e >> 2] = 0;
              break;
            default:
              ie("invalid type for setValue: ".concat(t))
          }
        }
        var St = typeof TextDecoder < "u" ? new TextDecoder : void 0,
          x = (e, t, r) => {
            var n = t + r;
            for (r = t; e[r] && !(r >= n);) ++r;
            if (16 < r - t && e.buffer && St) return St.decode(e.subarray(t, r));
            for (n = ""; t < r;) {
              var i = e[t++];
              if (i & 128) {
                var a = e[t++] & 63;
                if ((i & 224) == 192) n += String.fromCharCode((i & 31) << 6 | a);
                else {
                  var u = e[t++] & 63;
                  i = (i & 240) == 224 ? (i & 15) << 12 | a << 6 | u : (i & 7) << 18 | a << 12 | u << 6 | e[t++] & 63, 65536 > i ? n += String.fromCharCode(i) : (i -= 65536, n += String.fromCharCode(55296 | i >> 10, 56320 | i & 1023))
                }
              } else n += String.fromCharCode(i)
            }
            return n
          },
          tt = (e, t) => e ? x(F, e, t) : "",
          Dt = (e, t) => {
            for (var r = 0, n = e.length - 1; 0 <= n; n--) {
              var i = e[n];
              i === "." ? e.splice(n, 1) : i === ".." ? (e.splice(n, 1), r++) : r && (e.splice(n, 1), r--)
            }
            if (t)
              for (; r; r--) e.unshift("..");
            return e
          },
          fe = e => {
            var t = e.charAt(0) === "/",
              r = e.substr(-1) === "/";
            return (e = Dt(e.split("/").filter(n => !!n), !t).join("/")) || t || (e = "."), e && r && (e += "/"), (t ? "/" : "") + e
          },
          br = e => {
            var t = /^(\/?|)([\s\S]*?)((?:\.{1,2}|[^\/]+?|)(\.[^.\/]*|))(?:[\/]*)$/.exec(e).slice(1);
            return e = t[0], t = t[1], !e && !t ? "." : (t && (t = t.substr(0, t.length - 1)), e + t)
          },
          ke = e => {
            if (e === "/") return "/";
            e = fe(e), e = e.replace(/\/$/, "");
            var t = e.lastIndexOf("/");
            return t === -1 ? e : e.substr(t + 1)
          },
          vr = () => {
            if (typeof crypto == "object" && typeof crypto.getRandomValues == "function") return r => crypto.getRandomValues(r);
            if (Z) try {
              var e = wt;
              if (e.randomFillSync) return r => e.randomFillSync(r);
              var t = e.randomBytes;
              return r => (r.set(t(r.byteLength)), r)
            } catch (r) {}
            ie("initRandomDevice")
          },
          It = e => (It = vr())(e),
          xe = (...e) => {
            for (var t = "", r = !1, n = e.length - 1; - 1 <= n && !r; n--) {
              if (r = 0 <= n ? e[n] : "/", typeof r != "string") throw new TypeError("Arguments to path.resolve must be strings");
              if (!r) return "";
              t = r + "/" + t, r = r.charAt(0) === "/"
            }
            return t = Dt(t.split("/").filter(i => !!i), !r).join("/"), (r ? "/" : "") + t || "."
          },
          rt = [],
          qe = e => {
            for (var t = 0, r = 0; r < e.length; ++r) {
              var n = e.charCodeAt(r);
              127 >= n ? t++ : 2047 >= n ? t += 2 : 55296 <= n && 57343 >= n ? (t += 4, ++r) : t += 3
            }
            return t
          },
          te = (e, t, r, n) => {
            if (!(0 < n)) return 0;
            var i = r;
            n = r + n - 1;
            for (var a = 0; a < e.length; ++a) {
              var u = e.charCodeAt(a);
              if (55296 <= u && 57343 >= u) {
                var p = e.charCodeAt(++a);
                u = 65536 + ((u & 1023) << 10) | p & 1023
              }
              if (127 >= u) {
                if (r >= n) break;
                t[r++] = u
              } else {
                if (2047 >= u) {
                  if (r + 1 >= n) break;
                  t[r++] = 192 | u >> 6
                } else {
                  if (65535 >= u) {
                    if (r + 2 >= n) break;
                    t[r++] = 224 | u >> 12
                  } else {
                    if (r + 3 >= n) break;
                    t[r++] = 240 | u >> 18, t[r++] = 128 | u >> 12 & 63
                  }
                  t[r++] = 128 | u >> 6 & 63
                }
                t[r++] = 128 | u & 63
              }
            }
            return t[r] = 0, r - i
          };

        function Ot(e, t) {
          var r = Array(qe(e) + 1);
          return e = te(e, r, 0, r.length), t && (r.length = e), r
        }
        var Rt = [];

        function Nt(e, t) {
          Rt[e] = {
            input: [],
            output: [],
            Wa: t
          }, st(e, gr)
        }
        var gr = {
            open(e) {
              var t = Rt[e.node.rdev];
              if (!t) throw new f(43);
              e.tty = t, e.seekable = !1
            },
            close(e) {
              e.tty.Wa.fsync(e.tty)
            },
            fsync(e) {
              e.tty.Wa.fsync(e.tty)
            },
            read(e, t, r, n) {
              if (!e.tty || !e.tty.Wa.rb) throw new f(60);
              for (var i = 0, a = 0; a < n; a++) {
                try {
                  var u = e.tty.Wa.rb(e.tty)
                } catch (p) {
                  throw new f(29)
                }
                if (u === void 0 && i === 0) throw new f(6);
                if (u == null) break;
                i++, t[r + a] = u
              }
              return i && (e.node.timestamp = Date.now()), i
            },
            write(e, t, r, n) {
              if (!e.tty || !e.tty.Wa.ib) throw new f(60);
              try {
                for (var i = 0; i < n; i++) e.tty.Wa.ib(e.tty, t[r + i])
              } catch (a) {
                throw new f(29)
              }
              return n && (e.node.timestamp = Date.now()), i
            }
          },
          qr = {
            rb() {
              e: {
                if (!rt.length) {
                  var e = null;
                  if (Z) {
                    var t = Buffer.alloc(256),
                      r = 0,
                      n = process.stdin.fd;
                    try {
                      r = Ye.readSync(n, t, 0, 256)
                    } catch (i) {
                      if (i.toString().includes("EOF")) r = 0;
                      else throw i
                    }
                    0 < r && (e = t.slice(0, r).toString("utf-8"))
                  } else typeof window < "u" && typeof window.prompt == "function" && (e = window.prompt("Input: "), e !== null && (e += "\n"));
                  if (!e) {
                    e = null;
                    break e
                  }
                  rt = Ot(e, !0)
                }
                e = rt.shift()
              }
              return e
            },
            ib(e, t) {
              t === null || t === 10 ? (_t(x(e.output, 0)), e.output = []) : t != 0 && e.output.push(t)
            },
            fsync(e) {
              e.output && 0 < e.output.length && (_t(x(e.output, 0)), e.output = [])
            },
            Lb() {
              return {
                Gb: 25856,
                Ib: 5,
                Fb: 191,
                Hb: 35387,
                Eb: [3, 28, 127, 21, 4, 0, 1, 0, 17, 19, 26, 0, 18, 15, 23, 22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
              }
            },
            Mb() {
              return 0
            },
            Nb() {
              return [24, 80]
            }
          },
          Er = {
            ib(e, t) {
              t === null || t === 10 ? (ue(x(e.output, 0)), e.output = []) : t != 0 && e.output.push(t)
            },
            fsync(e) {
              e.output && 0 < e.output.length && (ue(x(e.output, 0)), e.output = [])
            }
          };

        function kt(e, t) {
          var r = e.Ha ? e.Ha.length : 0;
          r >= t || (t = Math.max(t, r * (1048576 > r ? 2 : 1.125) >>> 0), r != 0 && (t = Math.max(t, 256)), r = e.Ha, e.Ha = new Uint8Array(t), 0 < e.La && e.Ha.set(r.subarray(0, e.La), 0))
        }
        var E = {
            Pa: null,
            Qa() {
              return E.createNode(null, "/", 16895, 0)
            },
            createNode(e, t, r, n) {
              if ((r & 61440) === 24576 || (r & 61440) === 4096) throw new f(63);
              return E.Pa || (E.Pa = {
                dir: {
                  node: {
                    Oa: E.Fa.Oa,
                    Na: E.Fa.Na,
                    lookup: E.Fa.lookup,
                    $a: E.Fa.$a,
                    rename: E.Fa.rename,
                    unlink: E.Fa.unlink,
                    rmdir: E.Fa.rmdir,
                    readdir: E.Fa.readdir,
                    symlink: E.Fa.symlink
                  },
                  stream: {
                    Sa: E.Ga.Sa
                  }
                },
                file: {
                  node: {
                    Oa: E.Fa.Oa,
                    Na: E.Fa.Na
                  },
                  stream: {
                    Sa: E.Ga.Sa,
                    read: E.Ga.read,
                    write: E.Ga.write,
                    kb: E.Ga.kb,
                    ab: E.Ga.ab,
                    bb: E.Ga.bb
                  }
                },
                link: {
                  node: {
                    Oa: E.Fa.Oa,
                    Na: E.Fa.Na,
                    readlink: E.Fa.readlink
                  },
                  stream: {}
                },
                ob: {
                  node: {
                    Oa: E.Fa.Oa,
                    Na: E.Fa.Na
                  },
                  stream: Dr
                }
              }), r = $t(e, t, r, n), j(r.mode) ? (r.Fa = E.Pa.dir.node, r.Ga = E.Pa.dir.stream, r.Ha = {}) : (r.mode & 61440) === 32768 ? (r.Fa = E.Pa.file.node, r.Ga = E.Pa.file.stream, r.La = 0, r.Ha = null) : (r.mode & 61440) === 40960 ? (r.Fa = E.Pa.link.node, r.Ga = E.Pa.link.stream) : (r.mode & 61440) === 8192 && (r.Fa = E.Pa.ob.node, r.Ga = E.Pa.ob.stream), r.timestamp = Date.now(), e && (e.Ha[t] = r, e.timestamp = r.timestamp), r
            },
            Kb(e) {
              return e.Ha ? e.Ha.subarray ? e.Ha.subarray(0, e.La) : new Uint8Array(e.Ha) : new Uint8Array(0)
            },
            Fa: {
              Oa(e) {
                var t = {};
                return t.dev = (e.mode & 61440) === 8192 ? e.id : 1, t.ino = e.id, t.mode = e.mode, t.nlink = 1, t.uid = 0, t.gid = 0, t.rdev = e.rdev, j(e.mode) ? t.size = 4096 : (e.mode & 61440) === 32768 ? t.size = e.La : (e.mode & 61440) === 40960 ? t.size = e.link.length : t.size = 0, t.atime = new Date(e.timestamp), t.mtime = new Date(e.timestamp), t.ctime = new Date(e.timestamp), t.yb = 4096, t.blocks = Math.ceil(t.size / t.yb), t
              },
              Na(e, t) {
                if (t.mode !== void 0 && (e.mode = t.mode), t.timestamp !== void 0 && (e.timestamp = t.timestamp), t.size !== void 0 && (t = t.size, e.La != t))
                  if (t == 0) e.Ha = null, e.La = 0;
                  else {
                    var r = e.Ha;
                    e.Ha = new Uint8Array(t), r && e.Ha.set(r.subarray(0, Math.min(t, e.La))), e.La = t
                  }
              },
              lookup() {
                throw it[44]
              },
              $a(e, t, r, n) {
                return E.createNode(e, t, r, n)
              },
              rename(e, t, r) {
                if (j(e.mode)) {
                  try {
                    var n = ce(t, r)
                  } catch (a) {}
                  if (n)
                    for (var i in n.Ha) throw new f(55)
                }
                delete e.parent.Ha[e.name], e.parent.timestamp = Date.now(), e.name = r, t.Ha[r] = e, t.timestamp = e.parent.timestamp
              },
              unlink(e, t) {
                delete e.Ha[t], e.timestamp = Date.now()
              },
              rmdir(e, t) {
                var r = ce(e, t),
                  n;
                for (n in r.Ha) throw new f(55);
                delete e.Ha[t], e.timestamp = Date.now()
              },
              readdir(e) {
                var t = [".", ".."],
                  r;
                for (r of Object.keys(e.Ha)) t.push(r);
                return t
              },
              symlink(e, t, r) {
                return e = E.createNode(e, t, 41471, 0), e.link = r, e
              },
              readlink(e) {
                if ((e.mode & 61440) !== 40960) throw new f(28);
                return e.link
              }
            },
            Ga: {
              read(e, t, r, n, i) {
                var a = e.node.Ha;
                if (i >= e.node.La) return 0;
                if (e = Math.min(e.node.La - i, n), 8 < e && a.subarray) t.set(a.subarray(i, i + e), r);
                else
                  for (n = 0; n < e; n++) t[r + n] = a[i + n];
                return e
              },
              write(e, t, r, n, i, a) {
                if (t.buffer === $.buffer && (a = !1), !n) return 0;
                if (e = e.node, e.timestamp = Date.now(), t.subarray && (!e.Ha || e.Ha.subarray)) {
                  if (a) return e.Ha = t.subarray(r, r + n), e.La = n;
                  if (e.La === 0 && i === 0) return e.Ha = t.slice(r, r + n), e.La = n;
                  if (i + n <= e.La) return e.Ha.set(t.subarray(r, r + n), i), n
                }
                if (kt(e, i + n), e.Ha.subarray && t.subarray) e.Ha.set(t.subarray(r, r + n), i);
                else
                  for (a = 0; a < n; a++) e.Ha[i + a] = t[r + a];
                return e.La = Math.max(e.La, i + n), n
              },
              Sa(e, t, r) {
                if (r === 1 ? t += e.position : r === 2 && (e.node.mode & 61440) === 32768 && (t += e.node.La), 0 > t) throw new f(28);
                return t
              },
              kb(e, t, r) {
                kt(e.node, t + r), e.node.La = Math.max(e.node.La, t + r)
              },
              ab(e, t, r, n, i) {
                if ((e.node.mode & 61440) !== 32768) throw new f(43);
                if (e = e.node.Ha, i & 2 || e.buffer !== $.buffer) {
                  if ((0 < r || r + t < e.length) && (e.subarray ? e = e.subarray(r, r + t) : e = Array.prototype.slice.call(e, r, r + t)), r = !0, t = 65536 * Math.ceil(t / 65536), (i = tr(65536, t)) ? (F.fill(0, i, i + t), t = i) : t = 0, !t) throw new f(48);
                  $.set(e, t)
                } else r = !1, t = e.byteOffset;
                return {
                  Cb: t,
                  tb: r
                }
              },
              bb(e, t, r, n) {
                return E.Ga.write(e, t, 0, n, r, !1), 0
              }
            }
          },
          xt = (e, t) => {
            var r = 0;
            return e && (r |= 365), t && (r |= 146), r
          },
          nt = null,
          Gt = {},
          Ee = [],
          Mr = 1,
          oe = null,
          Lt = !0,
          f = class {
            constructor(e) {
              this.name = "ErrnoError", this.Ja = e
            }
          },
          it = {},
          Ar = class {
            constructor() {
              this.Za = {}, this.node = null
            }
            get flags() {
              return this.Za.flags
            }
            set flags(e) {
              this.Za.flags = e
            }
            get position() {
              return this.Za.position
            }
            set position(e) {
              this.Za.position = e
            }
          },
          Fr = class {
            constructor(e, t, r, n) {
              e || (e = this), this.parent = e, this.Qa = e.Qa, this.Ua = null, this.id = Mr++, this.name = t, this.mode = r, this.Fa = {}, this.Ga = {}, this.rdev = n
            }
            get read() {
              return (this.mode & 365) === 365
            }
            set read(e) {
              e ? this.mode |= 365 : this.mode &= -366
            }
            get write() {
              return (this.mode & 146) === 146
            }
            set write(e) {
              e ? this.mode |= 146 : this.mode &= -147
            }
          };

        function C(e, t = {}) {
          if (e = xe(e), !e) return {
            path: "",
            node: null
          };
          if (t = Object.assign({
              pb: !0,
              jb: 0
            }, t), 8 < t.jb) throw new f(32);
          e = e.split("/").filter(u => !!u);
          for (var r = nt, n = "/", i = 0; i < e.length; i++) {
            var a = i === e.length - 1;
            if (a && t.parent) break;
            if (r = ce(r, e[i]), n = fe(n + "/" + e[i]), r.Ua && (!a || a && t.pb) && (r = r.Ua.root), !a || t.Ra) {
              for (a = 0;
                (r.mode & 61440) === 40960;)
                if (r = zt(n), n = xe(br(n), r), r = C(n, {
                    jb: t.jb + 1
                  }).node, 40 < a++) throw new f(32)
            }
          }
          return {
            path: n,
            node: r
          }
        }

        function Ge(e) {
          for (var t;;) {
            if (e === e.parent) return e = e.Qa.sb, t ? e[e.length - 1] !== "/" ? "".concat(e, "/").concat(t) : e + t : e;
            t = t ? "".concat(e.name, "/").concat(t) : e.name, e = e.parent
          }
        }

        function ot(e, t) {
          for (var r = 0, n = 0; n < t.length; n++) r = (r << 5) - r + t.charCodeAt(n) | 0;
          return (e + r >>> 0) % oe.length
        }

        function Tt(e) {
          var t = ot(e.parent.id, e.name);
          if (oe[t] === e) oe[t] = e.Va;
          else
            for (t = oe[t]; t;) {
              if (t.Va === e) {
                t.Va = e.Va;
                break
              }
              t = t.Va
            }
        }

        function ce(e, t) {
          var r = j(e.mode) ? (r = pe(e, "x")) ? r : e.Fa.lookup ? 0 : 2 : 54;
          if (r) throw new f(r);
          for (r = oe[ot(e.id, t)]; r; r = r.Va) {
            var n = r.name;
            if (r.parent.id === e.id && n === t) return r
          }
          return e.Fa.lookup(e, t)
        }

        function $t(e, t, r, n) {
          return e = new Fr(e, t, r, n), t = ot(e.parent.id, e.name), e.Va = oe[t], oe[t] = e
        }

        function j(e) {
          return (e & 61440) === 16384
        }

        function Pt(e) {
          var t = ["r", "w", "rw"][e & 3];
          return e & 512 && (t += "w"), t
        }

        function pe(e, t) {
          if (Lt) return 0;
          if (!t.includes("r") || e.mode & 292) {
            if (t.includes("w") && !(e.mode & 146) || t.includes("x") && !(e.mode & 73)) return 2
          } else return 2;
          return 0
        }

        function Ht(e, t) {
          try {
            return ce(e, t), 20
          } catch (r) {}
          return pe(e, "wx")
        }

        function Wt(e, t, r) {
          try {
            var n = ce(e, t)
          } catch (i) {
            return i.Ja
          }
          if (e = pe(e, "wx")) return e;
          if (r) {
            if (!j(n.mode)) return 54;
            if (n === n.parent || Ge(n) === "/") return 10
          } else if (j(n.mode)) return 31;
          return 0
        }

        function W(e) {
          if (e = Ee[e], !e) throw new f(8);
          return e
        }

        function Ct(e, t = -1) {
          if (e = Object.assign(new Ar, e), t == -1) e: {
            for (t = 0; 4096 >= t; t++)
              if (!Ee[t]) break e;
            throw new f(33)
          }
          return e.fd = t, Ee[t] = e
        }

        function Sr(e, t = -1) {
          var r, n;
          return e = Ct(e, t), (n = (r = e.Ga) == null ? void 0 : r.Jb) == null || n.call(r, e), e
        }
        var Dr = {
          open(e) {
            var t, r;
            e.Ga = Gt[e.node.rdev].Ga, (r = (t = e.Ga).open) == null || r.call(t, e)
          },
          Sa() {
            throw new f(70)
          }
        };

        function st(e, t) {
          Gt[e] = {
            Ga: t
          }
        }

        function Ut(e, t) {
          var r = t === "/";
          if (r && nt) throw new f(10);
          if (!r && t) {
            var n = C(t, {
              pb: !1
            });
            if (t = n.path, n = n.node, n.Ua) throw new f(10);
            if (!j(n.mode)) throw new f(54)
          }
          t = {
            type: e,
            Ob: {},
            sb: t,
            Bb: []
          }, e = e.Qa(t), e.Qa = t, t.root = e, r ? nt = e : n && (n.Ua = t, n.Qa && n.Qa.Bb.push(t))
        }

        function Le(e, t, r) {
          var n = C(e, {
            parent: !0
          }).node;
          if (e = ke(e), !e || e === "." || e === "..") throw new f(28);
          var i = Ht(n, e);
          if (i) throw new f(i);
          if (!n.Fa.$a) throw new f(63);
          return n.Fa.$a(n, e, t, r)
        }

        function X(e, t) {
          return Le(e, (t !== void 0 ? t : 511) & 1023 | 16384, 0)
        }

        function Te(e, t, r) {
          typeof r > "u" && (r = t, t = 438), Le(e, t | 8192, r)
        }

        function at(e, t) {
          if (!xe(e)) throw new f(44);
          var r = C(t, {
            parent: !0
          }).node;
          if (!r) throw new f(44);
          t = ke(t);
          var n = Ht(r, t);
          if (n) throw new f(n);
          if (!r.Fa.symlink) throw new f(63);
          r.Fa.symlink(r, t, e)
        }

        function jt(e) {
          var t = C(e, {
            parent: !0
          }).node;
          e = ke(e);
          var r = ce(t, e),
            n = Wt(t, e, !0);
          if (n) throw new f(n);
          if (!t.Fa.rmdir) throw new f(63);
          if (r.Ua) throw new f(10);
          t.Fa.rmdir(t, e), Tt(r)
        }

        function Bt(e) {
          var t = C(e, {
            parent: !0
          }).node;
          if (!t) throw new f(44);
          e = ke(e);
          var r = ce(t, e),
            n = Wt(t, e, !1);
          if (n) throw new f(n);
          if (!t.Fa.unlink) throw new f(63);
          if (r.Ua) throw new f(10);
          t.Fa.unlink(t, e), Tt(r)
        }

        function zt(e) {
          if (e = C(e).node, !e) throw new f(44);
          if (!e.Fa.readlink) throw new f(28);
          return xe(Ge(e.parent), e.Fa.readlink(e))
        }

        function Me(e, t) {
          if (e = C(e, {
              Ra: !t
            }).node, !e) throw new f(44);
          if (!e.Fa.Oa) throw new f(63);
          return e.Fa.Oa(e)
        }

        function Jt(e) {
          return Me(e, !0)
        }

        function $e(e, t) {
          if (e = typeof e == "string" ? C(e, {
              Ra: !0
            }).node : e, !e.Fa.Na) throw new f(63);
          e.Fa.Na(e, {
            mode: t & 4095 | e.mode & -4096,
            timestamp: Date.now()
          })
        }

        function Kt(e, t) {
          if (0 > t) throw new f(28);
          if (e = typeof e == "string" ? C(e, {
              Ra: !0
            }).node : e, !e.Fa.Na) throw new f(63);
          if (j(e.mode)) throw new f(31);
          if ((e.mode & 61440) !== 32768) throw new f(28);
          var r = pe(e, "w");
          if (r) throw new f(r);
          e.Fa.Na(e, {
            size: t,
            timestamp: Date.now()
          })
        }

        function we(e, t, r) {
          if (e === "") throw new f(44);
          if (typeof t == "string") {
            var n = {
              r: 0,
              "r+": 2,
              w: 577,
              "w+": 578,
              a: 1089,
              "a+": 1090
            } [t];
            if (typeof n > "u") throw Error("Unknown file open mode: ".concat(t));
            t = n
          }
          if (r = t & 64 ? (typeof r > "u" ? 438 : r) & 4095 | 32768 : 0, typeof e == "object") var i = e;
          else {
            e = fe(e);
            try {
              i = C(e, {
                Ra: !(t & 131072)
              }).node
            } catch (a) {}
          }
          if (n = !1, t & 64)
            if (i) {
              if (t & 128) throw new f(20)
            } else i = Le(e, r, 0), n = !0;
          if (!i) throw new f(44);
          if ((i.mode & 61440) === 8192 && (t &= -513), t & 65536 && !j(i.mode)) throw new f(54);
          if (!n && (r = i ? (i.mode & 61440) === 40960 ? 32 : j(i.mode) && (Pt(t) !== "r" || t & 512) ? 31 : pe(i, Pt(t)) : 44)) throw new f(r);
          return t & 512 && !n && Kt(i, 0), t &= -131713, i = Ct({
            node: i,
            path: Ge(i),
            flags: t,
            seekable: !0,
            position: 0,
            Ga: i.Ga,
            Db: [],
            error: !1
          }), i.Ga.open && i.Ga.open(i), !o.logReadFiles || t & 1 || (lt || (lt = {}), e in lt || (lt[e] = 1)), i
        }

        function ut(e) {
          if (e.fd === null) throw new f(8);
          e.gb && (e.gb = null);
          try {
            e.Ga.close && e.Ga.close(e)
          } catch (t) {
            throw t
          } finally {
            Ee[e.fd] = null
          }
          e.fd = null
        }

        function Qt(e, t, r) {
          if (e.fd === null) throw new f(8);
          if (!e.seekable || !e.Ga.Sa) throw new f(70);
          if (r != 0 && r != 1 && r != 2) throw new f(28);
          e.position = e.Ga.Sa(e, t, r), e.Db = []
        }

        function Yt(e, t, r, n, i) {
          if (0 > n || 0 > i) throw new f(28);
          if (e.fd === null) throw new f(8);
          if ((e.flags & 2097155) === 1) throw new f(8);
          if (j(e.node.mode)) throw new f(31);
          if (!e.Ga.read) throw new f(28);
          var a = typeof i < "u";
          if (!a) i = e.position;
          else if (!e.seekable) throw new f(70);
          return t = e.Ga.read(e, t, r, n, i), a || (e.position += t), t
        }

        function Vt(e, t, r, n, i) {
          if (0 > n || 0 > i) throw new f(28);
          if (e.fd === null) throw new f(8);
          if (!(e.flags & 2097155)) throw new f(8);
          if (j(e.node.mode)) throw new f(31);
          if (!e.Ga.write) throw new f(28);
          e.seekable && e.flags & 1024 && Qt(e, 0, 2);
          var a = typeof i < "u";
          if (!a) i = e.position;
          else if (!e.seekable) throw new f(70);
          return t = e.Ga.write(e, t, r, n, i, void 0), a || (e.position += t), t
        }

        function Ir(e) {
          var t, r = we(e, r || 0);
          e = Me(e).size;
          var n = new Uint8Array(e);
          return Yt(r, n, 0, e, 0), t = n, ut(r), t
        }
        var Xt;

        function Ae(e, t, r) {
          e = fe("/dev/" + e);
          var n = xt(!!t, !!r);
          Zt || (Zt = 64);
          var i = Zt++ << 8 | 0;
          st(i, {
            open(a) {
              a.seekable = !1
            },
            close() {
              var a;
              (a = r == null ? void 0 : r.buffer) != null && a.length && r(10)
            },
            read(a, u, p, S) {
              for (var v = 0, G = 0; G < S; G++) {
                try {
                  var P = t()
                } catch (nr) {
                  throw new f(29)
                }
                if (P === void 0 && v === 0) throw new f(6);
                if (P == null) break;
                v++, u[p + G] = P
              }
              return v && (a.node.timestamp = Date.now()), v
            },
            write(a, u, p, S) {
              for (var v = 0; v < S; v++) try {
                r(u[p + v])
              } catch (G) {
                throw new f(29)
              }
              return S && (a.node.timestamp = Date.now()), v
            }
          }), Te(e, n, i)
        }
        var Zt, O = {},
          lt;

        function he(e, t, r) {
          if (t.charAt(0) === "/") return t;
          if (e = e === -100 ? "/" : W(e).path, t.length == 0) {
            if (!r) throw new f(44);
            return e
          }
          return fe(e + "/" + t)
        }

        function Pe(e, t, r) {
          e = e(t), _[r >> 2] = e.dev, _[r + 4 >> 2] = e.mode, k[r + 8 >> 2] = e.nlink, _[r + 12 >> 2] = e.uid, _[r + 16 >> 2] = e.gid, _[r + 20 >> 2] = e.rdev, R = [e.size >>> 0, (d = e.size, 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[r + 24 >> 2] = R[0], _[r + 28 >> 2] = R[1], _[r + 32 >> 2] = 4096, _[r + 36 >> 2] = e.blocks, t = e.atime.getTime();
          var n = e.mtime.getTime(),
            i = e.ctime.getTime();
          return R = [Math.floor(t / 1e3) >>> 0, (d = Math.floor(t / 1e3), 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[r + 40 >> 2] = R[0], _[r + 44 >> 2] = R[1], k[r + 48 >> 2] = t % 1e3 * 1e3, R = [Math.floor(n / 1e3) >>> 0, (d = Math.floor(n / 1e3), 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[r + 56 >> 2] = R[0], _[r + 60 >> 2] = R[1], k[r + 64 >> 2] = n % 1e3 * 1e3, R = [Math.floor(i / 1e3) >>> 0, (d = Math.floor(i / 1e3), 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[r + 72 >> 2] = R[0], _[r + 76 >> 2] = R[1], k[r + 80 >> 2] = i % 1e3 * 1e3, R = [e.ino >>> 0, (d = e.ino, 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[r + 88 >> 2] = R[0], _[r + 92 >> 2] = R[1], 0
        }
        var He = void 0;

        function We() {
          var e = _[+He >> 2];
          return He += 4, e
        }
        var Fe = (e, t) => t + 2097152 >>> 0 < 4194305 - !!e ? (e >>> 0) + 4294967296 * t : NaN,
          Or = [0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335],
          Rr = [0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334],
          ft = {},
          er = () => {
            if (!ct) {
              var e = {
                  USER: "web_user",
                  LOGNAME: "web_user",
                  PATH: "/",
                  PWD: "/",
                  HOME: "/home/web_user",
                  LANG: (typeof navigator == "object" && navigator.languages && navigator.languages[0] || "C").replace("-", "_") + ".UTF-8",
                  _: K || "./this.program"
                },
                t;
              for (t in ft) ft[t] === void 0 ? delete e[t] : e[t] = ft[t];
              var r = [];
              for (t in e) r.push("".concat(t, "=").concat(e[t]));
              ct = r
            }
            return ct
          },
          ct, ht = e => {
            var t = qe(e) + 1,
              r = se(t);
            return te(e, F, r, t), r
          },
          Nr = (e, t, r, n) => {
            var i = {
              string: v => {
                var G = 0;
                return v != null && v !== 0 && (G = ht(v)), G
              },
              array: v => {
                var G = se(v.length);
                return $.set(v, G), G
              }
            };
            e = o["_" + e];
            var a = [],
              u = 0;
            if (n)
              for (var p = 0; p < n.length; p++) {
                var S = i[r[p]];
                S ? (u === 0 && (u = De()), a[p] = S(n[p])) : a[p] = n[p]
              }
            return r = e(...a), r = function(v) {
              return u !== 0 && Se(u), t === "string" ? v ? x(F, v) : "" : t === "boolean" ? !!v : v
            }(r)
          },
          Ce = 0,
          Ue = (e, t) => (t = t == 1 ? se(e.length) : mt(e.length), e.subarray || e.slice || (e = new Uint8Array(e)), F.set(e, t), t),
          de, dt = [],
          re, ye = e => {
            de.delete(re.get(e)), re.set(e, null), dt.push(e)
          },
          je = (e, t) => {
            if (!de) {
              de = new WeakMap;
              var r = re.length;
              if (de)
                for (var n = 0; n < 0 + r; n++) {
                  var i = re.get(n);
                  i && de.set(i, n)
                }
            }
            if (r = de.get(e) || 0) return r;
            if (dt.length) r = dt.pop();
            else {
              try {
                re.grow(1)
              } catch (p) {
                throw p instanceof RangeError ? "Unable to grow wasm table. Set ALLOW_TABLE_GROWTH." : p
              }
              r = re.length - 1
            }
            try {
              re.set(r, e)
            } catch (p) {
              if (!(p instanceof TypeError)) throw p;
              if (typeof WebAssembly.Function == "function") {
                n = WebAssembly.Function, i = {
                  i: "i32",
                  j: "i64",
                  f: "f32",
                  d: "f64",
                  e: "externref",
                  p: "i32"
                };
                for (var a = {
                    parameters: [],
                    results: t[0] == "v" ? [] : [i[t[0]]]
                  }, u = 1; u < t.length; ++u) a.parameters.push(i[t[u]]);
                t = new n(a, e)
              } else {
                for (n = [1], i = t.slice(0, 1), t = t.slice(1), a = {
                    i: 127,
                    p: 127,
                    j: 126,
                    f: 125,
                    d: 124,
                    e: 111
                  }, n.push(96), u = t.length, 128 > u ? n.push(u) : n.push(u % 128 | 128, u >> 7), u = 0; u < t.length; ++u) n.push(a[t[u]]);
                i == "v" ? n.push(0) : n.push(1, a[i]), t = [0, 97, 115, 109, 1, 0, 0, 0, 1], i = n.length, 128 > i ? t.push(i) : t.push(i % 128 | 128, i >> 7), t.push(...n), t.push(2, 7, 1, 1, 101, 1, 102, 0, 0, 7, 5, 1, 1, 102, 0, 0), t = new WebAssembly.Module(new Uint8Array(t)), t = new WebAssembly.Instance(t, {
                  e: {
                    f: e
                  }
                }).exports.f
              }
              re.set(r, t)
            }
            return de.set(e, r), r
          };
        [44].forEach(e => {
            it[e] = new f(e), it[e].stack = "<generic error, no stack>"
          }), oe = Array(4096), Ut(E, "/"), X("/tmp"), X("/home"), X("/home/web_user"),
          function() {
            X("/dev"), st(259, {
              read: () => 0,
              write: (n, i, a, u) => u
            }), Te("/dev/null", 259), Nt(1280, qr), Nt(1536, Er), Te("/dev/tty", 1280), Te("/dev/tty1", 1536);
            var e = new Uint8Array(1024),
              t = 0,
              r = () => (t === 0 && (t = It(e).byteLength), e[--t]);
            Ae("random", r), Ae("urandom", r), X("/dev/shm"), X("/dev/shm/tmp")
          }(),
          function() {
            X("/proc");
            var e = X("/proc/self");
            X("/proc/self/fd"), Ut({
              Qa() {
                var t = $t(e, "fd", 16895, 73);
                return t.Fa = {
                  lookup(r, n) {
                    var i = W(+n);
                    return r = {
                      parent: null,
                      Qa: {
                        sb: "fake"
                      },
                      Fa: {
                        readlink: () => i.path
                      }
                    }, r.parent = r
                  }
                }, t
              }
            }, "/proc/self/fd")
          }();
        var kr = {
            a: (e, t, r, n) => {
              ie("Assertion failed: ".concat(e ? x(F, e) : "", ", at: ") + [t ? t ? x(F, t) : "" : "unknown filename", r, n ? n ? x(F, n) : "" : "unknown function"])
            },
            h: function(e, t) {
              try {
                return e = e ? x(F, e) : "", $e(e, t), 0
              } catch (r) {
                if (typeof O > "u" || r.name !== "ErrnoError") throw r;
                return -r.Ja
              }
            },
            H: function(e, t, r) {
              try {
                if (t = t ? x(F, t) : "", t = he(e, t), r & -8) return -28;
                var n = C(t, {
                  Ra: !0
                }).node;
                return n ? (e = "", r & 4 && (e += "r"), r & 2 && (e += "w"), r & 1 && (e += "x"), e && pe(n, e) ? -2 : 0) : -44
              } catch (i) {
                if (typeof O > "u" || i.name !== "ErrnoError") throw i;
                return -i.Ja
              }
            },
            i: function(e, t) {
              try {
                var r = W(e);
                return $e(r.node, t), 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            g: function(e) {
              try {
                var t = W(e).node,
                  r = typeof t == "string" ? C(t, {
                    Ra: !0
                  }).node : t;
                if (!r.Fa.Na) throw new f(63);
                return r.Fa.Na(r, {
                  timestamp: Date.now()
                }), 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            b: function(e, t, r) {
              He = r;
              try {
                var n = W(e);
                switch (t) {
                  case 0:
                    var i = We();
                    if (0 > i) break;
                    for (; Ee[i];) i++;
                    return Sr(n, i).fd;
                  case 1:
                  case 2:
                    return 0;
                  case 3:
                    return n.flags;
                  case 4:
                    return i = We(), n.flags |= i, 0;
                  case 12:
                    return i = We(), be[i + 0 >> 1] = 2, 0;
                  case 13:
                  case 14:
                    return 0
                }
                return -28
              } catch (a) {
                if (typeof O > "u" || a.name !== "ErrnoError") throw a;
                return -a.Ja
              }
            },
            f: function(e, t) {
              try {
                var r = W(e);
                return Pe(Me, r.path, t)
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            n: function(e, t, r) {
              t = Fe(t, r);
              try {
                if (isNaN(t)) return 61;
                var n = W(e);
                if (!(n.flags & 2097155)) throw new f(28);
                return Kt(n.node, t), 0
              } catch (i) {
                if (typeof O > "u" || i.name !== "ErrnoError") throw i;
                return -i.Ja
              }
            },
            C: function(e, t) {
              try {
                if (t === 0) return -28;
                var r = qe("/") + 1;
                return t < r ? -68 : (te("/", F, e, t), r)
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            F: function(e, t) {
              try {
                return e = e ? x(F, e) : "", Pe(Jt, e, t)
              } catch (r) {
                if (typeof O > "u" || r.name !== "ErrnoError") throw r;
                return -r.Ja
              }
            },
            z: function(e, t, r) {
              try {
                return t = t ? x(F, t) : "", t = he(e, t), t = fe(t), t[t.length - 1] === "/" && (t = t.substr(0, t.length - 1)), X(t, r), 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            E: function(e, t, r, n) {
              try {
                t = t ? x(F, t) : "";
                var i = n & 256;
                return t = he(e, t, n & 4096), Pe(i ? Jt : Me, t, r)
              } catch (a) {
                if (typeof O > "u" || a.name !== "ErrnoError") throw a;
                return -a.Ja
              }
            },
            x: function(e, t, r, n) {
              He = n;
              try {
                t = t ? x(F, t) : "", t = he(e, t);
                var i = n ? We() : 0;
                return we(t, r, i).fd
              } catch (a) {
                if (typeof O > "u" || a.name !== "ErrnoError") throw a;
                return -a.Ja
              }
            },
            v: function(e, t, r, n) {
              try {
                if (t = t ? x(F, t) : "", t = he(e, t), 0 >= n) return -28;
                var i = zt(t),
                  a = Math.min(n, qe(i)),
                  u = $[r + a];
                return te(i, F, r, n + 1), $[r + a] = u, a
              } catch (p) {
                if (typeof O > "u" || p.name !== "ErrnoError") throw p;
                return -p.Ja
              }
            },
            u: function(e) {
              try {
                return e = e ? x(F, e) : "", jt(e), 0
              } catch (t) {
                if (typeof O > "u" || t.name !== "ErrnoError") throw t;
                return -t.Ja
              }
            },
            G: function(e, t) {
              try {
                return e = e ? x(F, e) : "", Pe(Me, e, t)
              } catch (r) {
                if (typeof O > "u" || r.name !== "ErrnoError") throw r;
                return -r.Ja
              }
            },
            r: function(e, t, r) {
              try {
                return t = t ? x(F, t) : "", t = he(e, t), r === 0 ? Bt(t) : r === 512 ? jt(t) : ie("Invalid flags passed to unlinkat"), 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return -n.Ja
              }
            },
            q: function(e, t, r) {
              try {
                if (t = t ? x(F, t) : "", t = he(e, t, !0), r) {
                  var n = k[r >> 2] + 4294967296 * _[r + 4 >> 2],
                    i = _[r + 8 >> 2];
                  a = 1e3 * n + i / 1e6, r += 16, n = k[r >> 2] + 4294967296 * _[r + 4 >> 2], i = _[r + 8 >> 2], u = 1e3 * n + i / 1e6
                } else var a = Date.now(),
                  u = a;
                e = a;
                var p = C(t, {
                  Ra: !0
                }).node;
                return p.Fa.Na(p, {
                  timestamp: Math.max(e, u)
                }), 0
              } catch (S) {
                if (typeof O > "u" || S.name !== "ErrnoError") throw S;
                return -S.Ja
              }
            },
            l: function(e, t, r) {
              e = new Date(1e3 * Fe(e, t)), _[r >> 2] = e.getSeconds(), _[r + 4 >> 2] = e.getMinutes(), _[r + 8 >> 2] = e.getHours(), _[r + 12 >> 2] = e.getDate(), _[r + 16 >> 2] = e.getMonth(), _[r + 20 >> 2] = e.getFullYear() - 1900, _[r + 24 >> 2] = e.getDay(), t = e.getFullYear(), _[r + 28 >> 2] = (t % 4 !== 0 || t % 100 === 0 && t % 400 !== 0 ? Rr : Or)[e.getMonth()] + e.getDate() - 1 | 0, _[r + 36 >> 2] = -(60 * e.getTimezoneOffset()), t = new Date(e.getFullYear(), 6, 1).getTimezoneOffset();
              var n = new Date(e.getFullYear(), 0, 1).getTimezoneOffset();
              _[r + 32 >> 2] = (t != n && e.getTimezoneOffset() == Math.min(n, t)) | 0
            },
            j: function(e, t, r, n, i, a, u, p) {
              i = Fe(i, a);
              try {
                if (isNaN(i)) return 61;
                var S = W(n);
                if (t & 2 && !(r & 2) && (S.flags & 2097155) !== 2) throw new f(2);
                if ((S.flags & 2097155) === 1) throw new f(2);
                if (!S.Ga.ab) throw new f(43);
                var v = S.Ga.ab(S, e, i, t, r),
                  G = v.Cb;
                return _[u >> 2] = v.tb, k[p >> 2] = G, 0
              } catch (P) {
                if (typeof O > "u" || P.name !== "ErrnoError") throw P;
                return -P.Ja
              }
            },
            k: function(e, t, r, n, i, a, u) {
              a = Fe(a, u);
              try {
                var p = W(i);
                if (r & 2) {
                  if ((p.node.mode & 61440) !== 32768) throw new f(43);
                  if (!(n & 2)) {
                    var S = F.slice(e, e + t);
                    p.Ga.bb && p.Ga.bb(p, S, a, t, n)
                  }
                }
              } catch (v) {
                if (typeof O > "u" || v.name !== "ErrnoError") throw v;
                return -v.Ja
              }
            },
            y: (e, t, r, n) => {
              var i = new Date().getFullYear(),
                a = new Date(i, 0, 1).getTimezoneOffset();
              i = new Date(i, 6, 1).getTimezoneOffset(), k[e >> 2] = 60 * Math.max(a, i), _[t >> 2] = +(a != i), t = u => {
                var p = Math.abs(u);
                return "UTC".concat(0 <= u ? "-" : "+").concat(String(Math.floor(p / 60)).padStart(2, "0")).concat(String(p % 60).padStart(2, "0"))
              }, e = t(a), t = t(i), i < a ? (te(e, F, r, 17), te(t, F, n, 17)) : (te(e, F, n, 17), te(t, F, r, 17))
            },
            d: () => Date.now(),
            s: () => 2147483648,
            c: () => performance.now(),
            o: e => {
              var t = F.length;
              if (e >>>= 0, 2147483648 < e) return !1;
              for (var r = 1; 4 >= r; r *= 2) {
                var n = t * (1 + .2 / r);
                n = Math.min(n, e + 100663296);
                var i = Math;
                n = Math.max(e, n);
                e: {
                  i = (i.min.call(i, 2147483648, n + (65536 - n % 65536) % 65536) - Re.buffer.byteLength + 65535) / 65536;
                  try {
                    Re.grow(i), vt();
                    var a = 1;
                    break e
                  } catch (u) {}
                  a = void 0
                }
                if (a) return !0
              }
              return !1
            },
            A: (e, t) => {
              var r = 0;
              return er().forEach((n, i) => {
                var a = t + r;
                for (i = k[e + 4 * i >> 2] = a, a = 0; a < n.length; ++a) $[i++] = n.charCodeAt(a);
                $[i] = 0, r += n.length + 1
              }), 0
            },
            B: (e, t) => {
              var r = er();
              k[e >> 2] = r.length;
              var n = 0;
              return r.forEach(i => n += i.length + 1), k[t >> 2] = n, 0
            },
            e: function(e) {
              try {
                var t = W(e);
                return ut(t), 0
              } catch (r) {
                if (typeof O > "u" || r.name !== "ErrnoError") throw r;
                return r.Ja
              }
            },
            p: function(e, t) {
              try {
                var r = W(e);
                return $[t] = r.tty ? 2 : j(r.mode) ? 3 : (r.mode & 61440) === 40960 ? 7 : 4, be[t + 2 >> 1] = 0, R = [0, (d = 0, 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[t + 8 >> 2] = R[0], _[t + 12 >> 2] = R[1], R = [0, (d = 0, 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[t + 16 >> 2] = R[0], _[t + 20 >> 2] = R[1], 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return n.Ja
              }
            },
            w: function(e, t, r, n) {
              try {
                e: {
                  var i = W(e);e = t;
                  for (var a, u = t = 0; u < r; u++) {
                    var p = k[e >> 2],
                      S = k[e + 4 >> 2];
                    e += 8;
                    var v = Yt(i, $, p, S, a);
                    if (0 > v) {
                      var G = -1;
                      break e
                    }
                    if (t += v, v < S) break;
                    typeof a < "u" && (a += v)
                  }
                  G = t
                }
                return k[n >> 2] = G,
                0
              }
              catch (P) {
                if (typeof O > "u" || P.name !== "ErrnoError") throw P;
                return P.Ja
              }
            },
            m: function(e, t, r, n, i) {
              t = Fe(t, r);
              try {
                if (isNaN(t)) return 61;
                var a = W(e);
                return Qt(a, t, n), R = [a.position >>> 0, (d = a.position, 1 <= +Math.abs(d) ? 0 < d ? +Math.floor(d / 4294967296) >>> 0 : ~~+Math.ceil((d - +(~~d >>> 0)) / 4294967296) >>> 0 : 0)], _[i >> 2] = R[0], _[i + 4 >> 2] = R[1], a.gb && t === 0 && n === 0 && (a.gb = null), 0
              } catch (u) {
                if (typeof O > "u" || u.name !== "ErrnoError") throw u;
                return u.Ja
              }
            },
            D: function(e) {
              var r;
              try {
                var t = W(e);
                return (r = t.Ga) != null && r.fsync ? t.Ga.fsync(t) : 0
              } catch (n) {
                if (typeof O > "u" || n.name !== "ErrnoError") throw n;
                return n.Ja
              }
            },
            t: function(e, t, r, n) {
              try {
                e: {
                  var i = W(e);e = t;
                  for (var a, u = t = 0; u < r; u++) {
                    var p = k[e >> 2],
                      S = k[e + 4 >> 2];
                    e += 8;
                    var v = Vt(i, $, p, S, a);
                    if (0 > v) {
                      var G = -1;
                      break e
                    }
                    t += v, typeof a < "u" && (a += v)
                  }
                  G = t
                }
                return k[n >> 2] = G,
                0
              }
              catch (P) {
                if (typeof O > "u" || P.name !== "ErrnoError") throw P;
                return P.Ja
              }
            }
          },
          h = function() {
            var r;

            function e(n) {
              var i;
              return h = n.exports, Re = h.I, vt(), re = h.K, qt.unshift(h.J), le--, (i = o.monitorRunDependencies) == null || i.call(o, le), le == 0 && ve && (n = ve, ve = null, n()), h
            }
            var t = {
              a: kr
            };
            if (le++, (r = o.monitorRunDependencies) == null || r.call(o, le), o.instantiateWasm) try {
              return o.instantiateWasm(t, e)
            } catch (n) {
              return ue("Module.instantiateWasm callback failed with error: ".concat(n)), !1
            }
            return Ze || (Ze = Mt("sql-wasm.wasm") ? "sql-wasm.wasm" : o.locateFile ? o.locateFile("sql-wasm.wasm", U) : U + "sql-wasm.wasm"), _r(t, function(n) {
              e(n.instance)
            }), {}
          }();
        o._sqlite3_free = e => (o._sqlite3_free = h.L)(e), o._sqlite3_value_text = e => (o._sqlite3_value_text = h.M)(e), o._sqlite3_prepare_v2 = (e, t, r, n, i) => (o._sqlite3_prepare_v2 = h.N)(e, t, r, n, i), o._sqlite3_step = e => (o._sqlite3_step = h.O)(e), o._sqlite3_reset = e => (o._sqlite3_reset = h.P)(e), o._sqlite3_exec = (e, t, r, n, i) => (o._sqlite3_exec = h.Q)(e, t, r, n, i), o._sqlite3_finalize = e => (o._sqlite3_finalize = h.R)(e), o._sqlite3_column_name = (e, t) => (o._sqlite3_column_name = h.S)(e, t), o._sqlite3_column_text = (e, t) => (o._sqlite3_column_text = h.T)(e, t), o._sqlite3_column_type = (e, t) => (o._sqlite3_column_type = h.U)(e, t), o._sqlite3_errmsg = e => (o._sqlite3_errmsg = h.V)(e), o._sqlite3_clear_bindings = e => (o._sqlite3_clear_bindings = h.W)(e), o._sqlite3_value_blob = e => (o._sqlite3_value_blob = h.X)(e), o._sqlite3_value_bytes = e => (o._sqlite3_value_bytes = h.Y)(e), o._sqlite3_value_double = e => (o._sqlite3_value_double = h.Z)(e), o._sqlite3_value_int = e => (o._sqlite3_value_int = h._)(e), o._sqlite3_value_type = e => (o._sqlite3_value_type = h.$)(e), o._sqlite3_result_blob = (e, t, r, n) => (o._sqlite3_result_blob = h.aa)(e, t, r, n), o._sqlite3_result_double = (e, t) => (o._sqlite3_result_double = h.ba)(e, t), o._sqlite3_result_error = (e, t, r) => (o._sqlite3_result_error = h.ca)(e, t, r), o._sqlite3_result_int = (e, t) => (o._sqlite3_result_int = h.da)(e, t), o._sqlite3_result_int64 = (e, t, r) => (o._sqlite3_result_int64 = h.ea)(e, t, r), o._sqlite3_result_null = e => (o._sqlite3_result_null = h.fa)(e), o._sqlite3_result_text = (e, t, r, n) => (o._sqlite3_result_text = h.ga)(e, t, r, n), o._sqlite3_aggregate_context = (e, t) => (o._sqlite3_aggregate_context = h.ha)(e, t), o._sqlite3_column_count = e => (o._sqlite3_column_count = h.ia)(e), o._sqlite3_data_count = e => (o._sqlite3_data_count = h.ja)(e), o._sqlite3_column_blob = (e, t) => (o._sqlite3_column_blob = h.ka)(e, t), o._sqlite3_column_bytes = (e, t) => (o._sqlite3_column_bytes = h.la)(e, t), o._sqlite3_column_double = (e, t) => (o._sqlite3_column_double = h.ma)(e, t), o._sqlite3_bind_blob = (e, t, r, n, i) => (o._sqlite3_bind_blob = h.na)(e, t, r, n, i), o._sqlite3_bind_double = (e, t, r) => (o._sqlite3_bind_double = h.oa)(e, t, r), o._sqlite3_bind_int = (e, t, r) => (o._sqlite3_bind_int = h.pa)(e, t, r), o._sqlite3_bind_text = (e, t, r, n, i) => (o._sqlite3_bind_text = h.qa)(e, t, r, n, i), o._sqlite3_bind_parameter_index = (e, t) => (o._sqlite3_bind_parameter_index = h.ra)(e, t), o._sqlite3_sql = e => (o._sqlite3_sql = h.sa)(e), o._sqlite3_normalized_sql = e => (o._sqlite3_normalized_sql = h.ta)(e), o._sqlite3_changes = e => (o._sqlite3_changes = h.ua)(e), o._sqlite3_close_v2 = e => (o._sqlite3_close_v2 = h.va)(e), o._sqlite3_create_function_v2 = (e, t, r, n, i, a, u, p, S) => (o._sqlite3_create_function_v2 = h.wa)(e, t, r, n, i, a, u, p, S), o._sqlite3_open = (e, t) => (o._sqlite3_open = h.xa)(e, t);
        var mt = o._malloc = e => (mt = o._malloc = h.ya)(e),
          Be = o._free = e => (Be = o._free = h.za)(e);
        o._RegisterExtensionFunctions = e => (o._RegisterExtensionFunctions = h.Aa)(e);
        var tr = (e, t) => (tr = h.Ba)(e, t),
          Se = e => (Se = h.Ca)(e),
          se = e => (se = h.Da)(e),
          De = () => (De = h.Ea)();
        o.stackSave = () => De(), o.stackRestore = e => Se(e), o.stackAlloc = e => se(e), o.cwrap = (e, t, r, n) => {
          var i = !r || r.every(a => a === "number" || a === "boolean");
          return t !== "string" && i && !n ? o["_" + e] : (...a) => Nr(e, t, r, a)
        }, o.addFunction = je, o.removeFunction = ye, o.UTF8ToString = tt, o.ALLOC_NORMAL = Ce, o.allocate = Ue, o.allocateUTF8OnStack = ht;
        var ze;
        ve = function e() {
          ze || rr(), ze || (ve = e)
        };

        function rr() {
          function e() {
            var r;
            if (!ze && (ze = !0, o.calledRun = !0, !bt)) {
              if (o.noFSInit || Xt || (Xt = !0, o.stdin = o.stdin, o.stdout = o.stdout, o.stderr = o.stderr, o.stdin ? Ae("stdin", o.stdin) : at("/dev/tty", "/dev/stdin"), o.stdout ? Ae("stdout", null, o.stdout) : at("/dev/tty", "/dev/stdout"), o.stderr ? Ae("stderr", null, o.stderr) : at("/dev/tty1", "/dev/stderr"), we("/dev/stdin", 0), we("/dev/stdout", 1), we("/dev/stderr", 1)), Lt = !1, et(qt), (r = o.onRuntimeInitialized) == null || r.call(o), o.postRun)
                for (typeof o.postRun == "function" && (o.postRun = [o.postRun]); o.postRun.length;) {
                  var t = o.postRun.shift();
                  Et.unshift(t)
                }
              et(Et)
            }
          }
          if (!(0 < le)) {
            if (o.preRun)
              for (typeof o.preRun == "function" && (o.preRun = [o.preRun]); o.preRun.length;) wr();
            et(gt), 0 < le || (o.setStatus ? (o.setStatus("Running..."), setTimeout(function() {
              setTimeout(function() {
                o.setStatus("")
              }, 1), e()
            }, 1)) : e())
          }
        }
        if (o.preInit)
          for (typeof o.preInit == "function" && (o.preInit = [o.preInit]); 0 < o.preInit.length;) o.preInit.pop()();
        return rr(), A
      }), w)
    };
  m.exports = b, m.exports.default = b
})(pr);
var hn = pr.exports;
const dn = ln(hn),
  Ke = "recordingDb-";
let Ie = 50,
  H = [],
  hr = [];
const ae = {
  FINDING_DB: "finding_db",
  NO_DB_FOUND: "no_db_found",
  ANALYZING_DB: "analyzing_db",
  MIGRATING_RECORDINGS: "migrating_recordings",
  MIGRATING_TRANSLATIONS: "migrating_translations",
  CLEANING_DB: "cleaning_db",
  COMPLETED: "completed",
  ERROR: "error"
};

function mn(m) {
  m > 0 && m <= 1e3 ? (Ie = m, console.info("【数据迁移】分页大小已设置为:", Ie)) : console.warn("【数据迁移】分页大小必须在 1-1000 之间")
}
async function pn() {
  const m = await qn(),
    w = await (await fetch(m)).arrayBuffer();
  return dn({
    wasmBinary: w
  })
}
async function wn() {
  return (await indexedDB.databases()).filter(g => g.name && g.name.startsWith(Ke)).map(g => g.name)
}

function yn(m, g) {
  return new Promise((w, b) => {
    console.info("【数据迁移】尝试删除数据库: [".concat(g, "]"));
    const q = indexedDB.deleteDatabase(m);
    q.onsuccess = () => {
      console.info("【数据迁移】删除数据库成功: [".concat(g, "]")), w()
    }, q.onerror = N => {
      console.error("【数据迁移】删除数据库失败: [".concat(g, "]"), N), b(N)
    }, q.onblocked = () => {
      console.warn("【数据迁移】删除数据库被阻止: [".concat(g, "]，等待连接关闭..."))
    }
  })
}
async function Mn() {
  console.info("【数据迁移】开始删除本地数据库", H);
  const m = {
    success: [],
    failed: []
  };
  if (H.length === 0) {
    console.info("【数据迁移】没有需要删除的数据库"), ne({
      data: {
        type: "recording-db-migration",
        data: {
          type: "db-delete-complete",
          results: m
        }
      }
    });
    return
  }
  const g = () => {
    m.success.length + m.failed.length < H.length || (console.timeEnd("【数据迁移】删除全部数据库耗时"), console.info("【数据迁移】数据库删除完成", m), ne({
      data: {
        type: "recording-db-migration",
        data: {
          type: "db-delete-complete",
          results: m
        }
      }
    }))
  };
  console.info("【数据迁移】等待浏览器释放资源..."), await new Promise(w => setTimeout(w, 500)), console.time("【数据迁移】删除全部数据库耗时"), H.forEach(w => {
    const b = w.replace(Ke, "");
    yn(w, b).then(() => {
      m.success.push(w)
    }).catch(q => {
      console.error("【数据迁移】删除数据库异常: [".concat(b, "]"), q.message || q), m.failed.push(w)
    }).finally(g)
  })
}

function _n(m) {
  return new Promise((g, w) => {
    const b = indexedDB.open(m),
      q = "sqliteStore",
      N = "recordingDb";
    b.onerror = () => w(new Error("打开数据库 ".concat(m, " 失败"))), b.onsuccess = () => {
      const D = b.result;
      if (!D.objectStoreNames.contains(q)) {
        D.close(), g(null);
        return
      }
      try {
        const o = D.transaction(q, "readonly").objectStore(q).get(N);
        o.onsuccess = () => {
          const V = o.result;
          D.close(), g(V)
        }, o.onerror = () => {
          D.close(), w(new Error("读取数据库 ".concat(m, " 数据失败")))
        }
      } catch (A) {
        D.close(), w(A)
      }
    }, b.onupgradeneeded = D => {
      D.target.transaction.abort(), g(null)
    }
  })
}
async function dr(m, g, w, b) {
  try {
    const q = (w - 1) * b,
      N = "SELECT * FROM ".concat(g, " LIMIT ? OFFSET ?"),
      D = m.prepare(N);
    D.bind([b, q]);
    const A = [];
    for (; D.step();) A.push(D.getAsObject());
    return D.free(), A
  } catch (q) {
    return console.error("【数据迁移】查询 ".concat(g, " 表失败"), q), []
  }
}

function mr(m, g) {
  try {
    var w, b;
    return ((w = m.exec("SELECT COUNT(*) as count FROM ".concat(g))[0]) === null || w === void 0 || (b = w.values[0]) === null || b === void 0 ? void 0 : b[0]) || 0
  } catch (q) {
    return console.error("【数据迁移】获取 ".concat(g, " 表记录数失败"), q), 0
  }
}

function ne(m) {
  console.log("【数据迁移】发送数据到 APP:", m), typeof uni < "u" && uni.postMessage ? uni.postMessage(m) : typeof window < "u" && console.warn("【数据迁移】当前为浏览器环境，uni.postMessage 不可用")
}
async function bn(m, g, w, b, q, N) {
  const D = new m.Database(g);
  try {
    const {
      userId: A,
      recordingsCount: z,
      recordingsPages: o,
      translationsCount: V,
      translationsPages: L,
      pageSize: Z
    } = w;
    console.info("【数据迁移】数据库[".concat(A, "] 开始迁移录音记录，共 ").concat(o, " 页，总计 ").concat(z, " 条"));
    for (let T = 1; T <= o; T++) {
      N(ae.MIGRATING_RECORDINGS, "数据库 ".concat(b, "/").concat(q, " - 录音记录 (").concat(T, "/").concat(o, ")"), "用户 ".concat(A), {
        dbIndex: b,
        totalDbs: q,
        page: T,
        totalPages: o
      });
      const K = await dr(D, "recordings", T, Z);
      K.length > 0 && (console.log("【数据迁移】数据库[".concat(A, "] 查询到 ").concat(K.length, " 条录音记录 (页码: ").concat(T, "/").concat(o, ")")), ne({
        data: {
          type: "recording-db-migration",
          data: {
            userId: A,
            type: "recordings",
            table: "recordings",
            page: T,
            size: Z,
            total: z,
            totalPages: o,
            list: K,
            progress: {
              currentDb: b,
              totalDbs: q
            }
          }
        }
      }), await new Promise(U => setTimeout(U, 50)))
    }
    console.info("【数据迁移】数据库[".concat(A, "] 开始迁移翻译记录，共 ").concat(L, " 页，总计 ").concat(V, " 条"));
    for (let T = 1; T <= L; T++) {
      N(ae.MIGRATING_TRANSLATIONS, "数据库 ".concat(b, "/").concat(q, " - 翻译记录 (").concat(T, "/").concat(L, ")"), "用户 ".concat(A), {
        dbIndex: b,
        totalDbs: q,
        page: T,
        totalPages: L
      });
      const K = await dr(D, "translation", T, Z);
      K.length > 0 && (console.log("【数据迁移】数据库[".concat(A, "] 查询到 ").concat(K.length, " 条翻译记录 (页码: ").concat(T, "/").concat(L, ")")), ne({
        data: {
          type: "recording-db-migration",
          data: {
            userId: A,
            type: "translations",
            table: "translation",
            page: T,
            size: Z,
            total: V,
            totalPages: L,
            list: K,
            progress: {
              currentDb: b,
              totalDbs: q
            }
          }
        }
      }), await new Promise(U => setTimeout(U, 50)))
    }
  } finally {
    D.close()
  }
}
async function vn(m, g, w) {
  const b = new m.Database(g);
  try {
    const q = w.replace(Ke, ""),
      N = mr(b, "recordings"),
      D = mr(b, "translation"),
      A = Math.ceil(N / Ie),
      z = Math.ceil(D / Ie);
    return {
      userId: q,
      dbName: w,
      recordingsCount: N,
      translationsCount: D,
      recordingsPages: A,
      translationsPages: z,
      pageSize: Ie
    }
  } finally {
    b.close()
  }
}

function gn() {
  const m = window.location.hash.split("?")[1],
    w = new URLSearchParams(m).get("pageSize");
  if (w) {
    const b = parseInt(w);
    isNaN(b) || mn(b)
  }
}
async function An(m) {
  try {
    H = [], hr = [], m(ae.FINDING_DB, "正在初始化 SQL.js...", "");
    const g = await pn();
    if (console.info("【数据迁移】SQL.js 初始化完成"), m(ae.FINDING_DB, "正在查找数据库...", ""), H = await wn(), console.info("【数据迁移】找到数据库", H), ne({
        data: {
          type: "recording-db-migration",
          data: {
            type: "summary",
            dbCount: H.length
          }
        }
      }), H.length === 0) {
      m(ae.NO_DB_FOUND, "未找到需要迁移的数据库", "");
      return
    }
    console.info("【数据迁移】开始迁移 ".concat(H.length, " 个数据库"));
    let w = 0,
      b = 0,
      q = 0;
    gn();
    for (let D = 0; D < H.length; D++) {
      const A = H[D],
        z = D + 1,
        o = A.replace(Ke, "");
      console.info("--------------------------------"), console.info("【数据迁移】数据库[".concat(o, "] 准备迁移 (").concat(z, "/").concat(H.length, ")"));
      const V = await _n(A);
      if (!V) {
        console.warn("【数据迁移】数据库 ".concat(A, " 为空，通知APP该数据库为空")), b++, ne({
          data: {
            type: "recording-db-migration",
            data: {
              userId: o,
              type: "db-empty",
              reason: "数据库为空或对象存储不存在"
            }
          }
        });
        continue
      }
      m(ae.ANALYZING_DB, "正在迁移数据库 (".concat(z, "/").concat(H.length, ")"), A);
      try {
        const L = await vn(g, V, A);
        hr.push(L), console.info("【数据迁移】数据库[".concat(L.userId, "] 开始迁移"), {
          recordings: L.recordingsCount,
          translations: L.translationsCount
        }), await bn(g, V, L, z, H.length, m), console.info("【数据迁移】数据库[".concat(o, "] 迁移完成")), w++
      } catch (L) {
        console.error("【数据迁移】数据库[".concat(o, "] 迁移失败"), L), q++, ne({
          data: {
            type: "recording-db-migration",
            data: {
              userId: o,
              type: "db-error",
              error: L.message
            }
          }
        })
      }
      console.info("--------------------------------")
    }
    const N = H.length;
    console.info("【数据迁移】迁移统计:", {
      总数据库: N,
      成功: w,
      空数据库: b,
      错误: q
    }), ne({
      data: {
        type: "recording-db-migration",
        data: {
          type: "complete",
          totalDbs: N,
          successCount: w,
          emptyCount: b,
          errorCount: q
        }
      }
    }), w > 0 ? m(ae.COMPLETED, "迁移完成", "成功 ".concat(w, "/").concat(N, " 个数据库"), {
      successCount: w,
      emptyCount: b,
      errorCount: q
    }) : m(ae.NO_DB_FOUND, "未找到有效数据", "")
  } catch (g) {
    throw console.error("【数据迁移】迁移过程出错", g), ne({
      data: {
        type: "recording-db-migration",
        data: {
          type: "error",
          error: g.message
        }
      }
    }), g
  }
}
async function qn() {
  if (/Android/i.test(navigator.userAgent)) {
    var g, w, b;
    const q = (g = window) === null || g === void 0 || (w = g.androidBridge) === null || w === void 0 || (b = w.getWasmData) === null || b === void 0 ? void 0 : b.call(w);
    return console.info("【数据迁移】Android 环境，从 Bridge 获取 wasm 数据"), q
  } else return window.sqlWasm ? (console.info("【数据迁移】iOS 环境，使用已加载的 sqlWasm"), window.sqlWasm) : (console.info("【数据迁移】iOS 环境，等待 sqlWasm 加载..."), new Promise(q => {
    const N = () => {
      console.info("【数据迁移】iOS sqlWasm 已加载"), cr.off("sqlWasmLoaded"), q(window.sqlWasm)
    };
    cr.on("sqlWasmLoaded", N)
  }))
}
export {
  Mn as d, pn as i, An as m, ne as p
};