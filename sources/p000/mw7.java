package p000;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mw7 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22887i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f22888j;

    public /* synthetic */ mw7(Object obj, byte b) {
        this.f22887i = b;
        this.f22888j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0206 A[Catch: all -> 0x021c, LOOP:4: B:89:0x01d5->B:99:0x0206, LOOP_END, TryCatch #1 {all -> 0x021c, blocks: (B:86:0x01c1, B:89:0x01d5, B:91:0x01e3, B:93:0x01ed, B:95:0x01f3, B:96:0x01fc, B:101:0x020f, B:99:0x0206), top: B:156:0x01c1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() throws PendingIntent.CanceledException {
        w73 w73Var;
        char c;
        boolean z;
        char c2;
        long j;
        long j2 = -9187201950435737472L;
        char c3 = 7;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.f22887i) {
            case 0:
                nw7 nw7Var = (nw7) this.f22888j;
                nw7Var.mo1185g().m8800a(new tj7(nw7Var, (byte) 0));
                return dc9.f5870a;
            case 1:
                ly7 ly7Var = (ly7) this.f22888j;
                C0137dl c0137dl = (C0137dl) z14.m12822v(ly7Var, wv5.f39343a);
                ly7Var.f20579I = c0137dl;
                ly7Var.f20580J = c0137dl != null ? new C0098cl(c0137dl.f6305a, c0137dl.f6306b, c0137dl.f6307c, c0137dl.f6308d) : null;
                return dc9.f5870a;
            case 2:
                ((j18) this.f22888j).m5472u("");
                return dc9.f5870a;
            case 3:
                v18 v18Var = (v18) this.f22888j;
                b89 b89Var = v18Var.f36413m;
                v18Var.f36414n = b89Var != null ? ((Number) b89Var.f2286m.getValue()).longValue() : 0L;
                return dc9.f5870a;
            case 4:
                i48 i48Var = (i48) this.f22888j;
                return Integer.valueOf(f95.m3349q(i48Var, i48Var.f13765k));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                e78 e78Var = (e78) this.f22888j;
                ky5 ky5Var = e78Var.f7286k;
                if (((ib8) ky5Var.getValue()).f14199a == 9205357640488583168L || ib8.m4956e(((ib8) ky5Var.getValue()).f14199a)) {
                    return null;
                }
                return e78Var.f7284i.mo321c(((ib8) ky5Var.getValue()).f14199a);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.valueOf(((v78) this.f22888j).f36734b.m5005n());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                dc8 dc8Var = (dc8) this.f22888j;
                if (!((Boolean) dc8Var.f5864n.getValue()).booleanValue() && (w73Var = dc8Var.f5852b) != null) {
                    w73Var.mo240b();
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                long j3 = 128;
                he8 he8Var = (he8) this.f22888j;
                while (true) {
                    synchronized (he8Var.f12637g) {
                        if (he8Var.f12633c) {
                            c = c3;
                        } else {
                            he8Var.f12633c = z3;
                            try {
                                kf5 kf5Var = he8Var.f12636f;
                                Object[] objArr = kf5Var.f17776i;
                                int i = kf5Var.f17778k;
                                for (?? r4 = z2; r4 < i; r4++) {
                                    try {
                                        ge8 ge8Var = (ge8) objArr[r4];
                                        ye5 ye5Var = ge8Var.f10979g;
                                        y73 y73Var = ge8Var.f10973a;
                                        Object[] objArr2 = ye5Var.f41744b;
                                        long[] jArr = ye5Var.f41743a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            ?? r14 = z2;
                                            while (true) {
                                                long j4 = jArr[r14];
                                                c2 = c3;
                                                if ((((~j4) << c2) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i2 = 8 - ((~(r14 - length)) >>> 31);
                                                    int i3 = 0;
                                                    while (i3 < i2) {
                                                        if ((j4 & 255) < j3) {
                                                            y73Var.mo37c(objArr2[(r14 << 3) + i3]);
                                                        }
                                                        j4 >>= 8;
                                                        i3++;
                                                        j3 = 128;
                                                    }
                                                    if (i2 == 8) {
                                                        if (r14 != length) {
                                                            c3 = c2;
                                                            j3 = 128;
                                                            r14++;
                                                        }
                                                    }
                                                } else if (r14 != length) {
                                                    c3 = c2;
                                                    j3 = 128;
                                                    r14++;
                                                }
                                            }
                                        } else {
                                            c2 = c3;
                                        }
                                        ye5Var.m12611b();
                                        c3 = c2;
                                        z2 = false;
                                        j3 = 128;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = false;
                                        he8Var.f12633c = z;
                                        throw th;
                                    }
                                }
                                c = c3;
                                he8Var.f12633c = z2;
                            } catch (Throwable th2) {
                                th = th2;
                                z = z2;
                            }
                        }
                    }
                    if (!he8Var.m4494c()) {
                        return dc9.f5870a;
                    }
                    c3 = c;
                    z2 = false;
                    z3 = true;
                    j3 = 128;
                }
                break;
            case 9:
                hm8 hm8Var = (hm8) this.f22888j;
                dd3 dd3Var = hm8Var.f13022D;
                if (dd3Var != null) {
                    return dd3Var;
                }
                dd3 dd3VarMo244c = C0823w5.m11353P(hm8Var).mo244c();
                hm8Var.f13022D = dd3VarMo244c;
                return dd3VarMo244c;
            case 10:
                gf4 gf4VarM11090a = ((vm8) this.f22888j).m11090a();
                te4 te4Var = gf4VarM11090a.f11008i;
                if (gf4VarM11090a.f11021v != ((kf5) ((ne5) te4Var.m10246o()).f23723j).f17778k) {
                    xe5 xe5Var = gf4VarM11090a.f11013n;
                    Object[] objArr3 = xe5Var.f40202c;
                    long[] jArr2 = xe5Var.f40200a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j5 = jArr2[i4];
                            if ((((~j5) << 7) & j5 & j2) != j2) {
                                int i5 = 8 - ((~(i4 - length2)) >>> 31);
                                int i6 = 0;
                                while (i6 < i5) {
                                    if ((j5 & 255) < 128) {
                                        ((ze4) objArr3[(i4 << 3) + i6]).f43228d = true;
                                    }
                                    j5 >>= 8;
                                    i6++;
                                    j2 = j2;
                                }
                                j = j2;
                                if (i5 == 8) {
                                }
                            } else {
                                j = j2;
                            }
                            if (i4 != length2) {
                                i4++;
                                j2 = j;
                            }
                        }
                    }
                    if (te4Var.f33847p != null) {
                        if (!te4Var.f33829O.f40187e) {
                            te4.m10199W(te4Var, false, 7);
                        }
                    } else if (!te4Var.m10248q()) {
                        te4.m10200Y(te4Var, false, 7);
                    }
                }
                return dc9.f5870a;
            case 11:
                return i15.m4847q(Long.valueOf(((sn8) this.f22888j).f32622q));
            case 12:
                or8 or8Var = (or8) this.f22888j;
                or8Var.f26148M = null;
                tt4.m10367B(or8Var);
                yb4.m12594x(or8Var);
                x11.m11768C(or8Var);
                return Boolean.TRUE;
            case 13:
                qu4.m8969y(((RemoteAction) this.f22888j).getActionIntent());
                return dc9.f5870a;
            case 14:
                ls8 ls8Var = (ls8) this.f22888j;
                return ls8Var.f23514v ? bv4.m1345m(ls8Var) : ur8.f36058b;
            case 15:
                mu8 mu8Var = (mu8) this.f22888j;
                return new nq5(k15.m5951h(mu8Var.f22804y, mu8Var.f22805z, mu8Var.f22798A, ((x04) mu8Var.f22800C.getValue()).f39501a));
            case 16:
                return new BaseInputConnection(((kw8) this.f22888j).f18656a, false);
            case 17:
                return new p04(((t04) this.f22888j).m9991c());
            case 18:
                kx8 kx8Var = (kx8) this.f22888j;
                kx8Var.f18808H = null;
                tt4.m10367B(kx8Var);
                yb4.m12594x(kx8Var);
                x11.m11768C(kx8Var);
                return Boolean.TRUE;
            case 19:
                uz8 uz8Var = (uz8) this.f22888j;
                uz8Var.f36328V.mo37c(Boolean.valueOf(!uz8Var.f36327U));
                return dc9.f5870a;
            case 20:
                s69 s69Var = (s69) this.f22888j;
                mg8 mg8Var = s69Var.f31705e;
                if (s69Var.f31707g && !s69Var.f31708h && !nl8.m7654p0(s69Var.f31702b) && s69Var.f31710j == null) {
                    t69 t69Var = (t69) mg8Var.getValue();
                    if (t69Var.f33455a) {
                        long j6 = s69Var.f31709i;
                        boolean z4 = t69Var.f33456b;
                        mg8Var.m7181m(null, t69.m10092a(t69Var, true, null, 7));
                        xf8 xf8VarM2776G = e65.m2776G(s69Var.f31701a, null, cp1.f4895j, new C0609qe(s69Var, z4, j6, t69Var, (nn1) null), 1);
                        s69Var.f31710j = xf8VarM2776G;
                        xf8VarM2776G.start();
                    } else {
                        s69Var.m9643d();
                    }
                }
                return dc9.f5870a;
            case 21:
                return zl5.m13004D((vx0) this.f22888j);
            default:
                ji9 ji9Var = (ji9) this.f22888j;
                dc9 dc9Var = dc9.f5870a;
                ji9Var.f16286q.setValue(dc9Var);
                return dc9Var;
        }
    }
}
