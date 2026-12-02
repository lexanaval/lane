package p000;

import java.util.List;

/* JADX INFO: renamed from: hz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0298hz {

    /* JADX INFO: renamed from: a */
    public static final List f13508a = zl5.m13004D(new pe8(jo7.m5801h(4281611316L), 4536746122254997258L, 1.14f, 0.45f, 0.54f));

    /* JADX INFO: renamed from: b */
    public static final long f13509b = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: c */
    public static final long f13510c = jo7.m5801h(4287730065L);

    /* JADX INFO: renamed from: a */
    public static final void m4732a(w73 w73Var, float f, C0039az c0039az, k93 k93Var, int i) {
        C0039az c0039az2;
        int i2;
        C0039az c0039az3;
        w73Var.getClass();
        k93Var.m6067d0(1565218364);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(C0039az.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i3 & (-897);
                c0039az3 = (C0039az) objM6051Q;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                c0039az3 = c0039az;
            }
            k93Var.m6091q();
            String strM2880a = ec4.m2880a((dl8) cj8.f4441P.getValue(), new Object[0], k93Var);
            se7 se7Var = c0039az3.f1863f;
            C0044b3 c0044b3 = new C0044b3((byte) 2);
            boolean zM6074h = k93Var.m6074h(c0039az3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object c0308i8 = new C0308i8(2, c0039az3, C0039az.class, "setAnimationSpeed", "setAnimationSpeed(Lcom/skiy/lane/data/model/AnimationSpeed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                k93Var.m6083l0(c0308i8);
                objM6051Q2 = c0308i8;
            }
            m4733b(strM2880a, EnumC0218ft.f9956l, se7Var, c0044b3, (m83) ((x83) objM6051Q2), w73Var, f, null, k93Var, (i2 << 15) & 4128768, 128);
            c0039az2 = c0039az3;
        } else {
            k93Var.m6056W();
            c0039az2 = c0039az;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0187ez(w73Var, f, c0039az2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x0165  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m4733b(final String str, final cq2 cq2Var, final se7 se7Var, final n83 n83Var, final m83 m83Var, final w73 w73Var, final float f, String str2, k93 k93Var, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        boolean z;
        final String str4;
        hj7 hj7VarM6095u;
        String str5;
        cl8 cl8Var;
        qx7 qx7VarM1626a;
        boolean zM6070f;
        Object objM6051Q;
        Object obj;
        Object objM6051Q2;
        k93Var.m6067d0(-1140058917);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? k93Var.m6070f(cq2Var) : k93Var.m6074h(cq2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? k93Var.m6070f(se7Var) : k93Var.m6074h(se7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(n83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? k93Var.m6070f(m83Var) : k93Var.m6074h(m83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= k93Var.m6064c(f) ? 1048576 : 524288;
        }
        int i5 = i2 & 128;
        if (i5 == 0) {
            if ((12582912 & i) == 0) {
                str3 = str2;
                i3 |= k93Var.m6070f(str3) ? 8388608 : 4194304;
            }
            i4 = i3;
            if ((i4 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                if (i5 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                ef5 ef5VarM3832u = fy5.m3832u(se7Var, k93Var, (i4 >> 6) & 14);
                cl8Var = m94.f21063a;
                qx7VarM1626a = c84.m1626a(k93Var);
                zM6070f = k93Var.m6070f(cl8Var) | k93Var.m6070f(qx7VarM1626a);
                objM6051Q = k93Var.m6051Q();
                obj = ti1.f33974a;
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(zo1.class, qx7VarM1626a, cl8Var, null, k93Var);
                }
                zo1 zo1Var = (zo1) objM6051Q;
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q2);
                }
                ef5 ef5Var = (ef5) objM6051Q2;
                String str6 = str5;
                int i6 = i4 >> 12;
                u68.m10642a(str, w73Var, f, null, null, null, f13508a, ec4.m2880a((dl8) cj8.f4451U.getValue(), new Object[0], k93Var), e72.m2831y(-280594904, new C0224fz(str6, cq2Var, zo1Var, m83Var, ef5VarM3832u, ef5Var, n83Var, (byte) 0), k93Var), k93Var, (i4 & 14) | 100663296 | (i6 & 112) | (i6 & 896), 56);
                str4 = str6;
            } else {
                k93Var.m6056W();
                str4 = str3;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: gz
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        AbstractC0298hz.m4733b(str, cq2Var, se7Var, n83Var, m83Var, w73Var, f, str4, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 12582912;
        str3 = str2;
        i4 = i3;
        if ((i4 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i4 & 1, z)) {
            if (i5 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            ef5 ef5VarM3832u2 = fy5.m3832u(se7Var, k93Var, (i4 >> 6) & 14);
            cl8Var = m94.f21063a;
            qx7VarM1626a = c84.m1626a(k93Var);
            zM6070f = k93Var.m6070f(cl8Var) | k93Var.m6070f(qx7VarM1626a);
            objM6051Q = k93Var.m6051Q();
            obj = ti1.f33974a;
            if (zM6070f) {
                objM6051Q = ov6.m8183k(zo1.class, qx7VarM1626a, cl8Var, null, k93Var);
            } else {
                objM6051Q = ov6.m8183k(zo1.class, qx7VarM1626a, cl8Var, null, k93Var);
            }
            zo1 zo1Var2 = (zo1) objM6051Q;
            objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            String str7 = str5;
            int i7 = i4 >> 12;
            u68.m10642a(str, w73Var, f, null, null, null, f13508a, ec4.m2880a((dl8) cj8.f4451U.getValue(), new Object[0], k93Var), e72.m2831y(-280594904, new C0224fz(str7, cq2Var, zo1Var2, m83Var, ef5VarM3832u2, ef5Var2, n83Var, (byte) 0), k93Var), k93Var, (i4 & 14) | 100663296 | (i7 & 112) | (i7 & 896), 56);
            str4 = str7;
        } else {
            k93Var.m6056W();
            str4 = str3;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: gz
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    AbstractC0298hz.m4733b(str, cq2Var, se7Var, n83Var, m83Var, w73Var, f, str4, (k93) obj2, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4734c(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(420237823);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            mt7 mt7VarM8136b = ot7.m8136b(24.0f);
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7962f(ob5Var, 1.0f), mt7VarM8136b), f13509b, e65.f7205r), 0.5f, bc1.m1005c(0.055f, bc1.f2451e), mt7VarM8136b);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6292o);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            bh1Var.mo25g(yc1.f41668a, k93Var, 54);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0620qp(ob5Var, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4735d(w73 w73Var, float f, C0039az c0039az, k93 k93Var, int i) {
        C0039az c0039az2;
        int i2;
        C0039az c0039az3;
        w73Var.getClass();
        k93Var.m6067d0(-1183611215);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(C0039az.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i3 & (-897);
                c0039az3 = (C0039az) objM6051Q;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                c0039az3 = c0039az;
            }
            k93Var.m6091q();
            String strM2880a = ec4.m2880a((dl8) cj8.f4454W.getValue(), new Object[0], k93Var);
            se7 se7Var = c0039az3.f1864g;
            C0044b3 c0044b3 = new C0044b3((byte) 3);
            boolean zM6074h = k93Var.m6074h(c0039az3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object c0308i8 = new C0308i8(2, c0039az3, C0039az.class, "setLanguage", "setLanguage(Lcom/skiy/lane/data/model/AppLanguage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7);
                k93Var.m6083l0(c0308i8);
                objM6051Q2 = c0308i8;
            }
            m4733b(strM2880a, EnumC0629qy.f29551l, se7Var, c0044b3, (m83) ((x83) objM6051Q2), w73Var, f, ec4.m2880a((dl8) cj8.f4455X.getValue(), new Object[0], k93Var), k93Var, (i2 << 15) & 4128768, 0);
            c0039az2 = c0039az3;
        } else {
            k93Var.m6056W();
            c0039az2 = c0039az;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0187ez(w73Var, f, c0039az2, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4736e(int i, int i2, w73 w73Var, k93 k93Var, pr3 pr3Var, String str, String str2) {
        String str3;
        int i3;
        int i4;
        pr3 pr3Var2;
        String str4;
        int i5;
        lb5 lb5Var;
        int i6;
        String str5;
        lb5 lb5Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(673842363);
        int i7 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16);
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 = i7 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i7 | (k93Var2.m6070f(str3) ? 256 : 128);
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i4 = i3 | 3072;
        } else {
            i4 = i3 | (k93Var.m6070f(pr3Var) ? 2048 : 1024);
        }
        if (k93Var2.m6053T(i4 & 1, (i4 & 1171) != 1170)) {
            String str6 = i8 != 0 ? null : str3;
            int i10 = i4;
            pr3Var2 = i9 != 0 ? null : pr3Var;
            lb5 lb5Var3 = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var3, 1.0f), 64.0f, 0.0f, 2), 0.98f, false, null, new tr7(0), w73Var, 6), 13.0f, 12.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            if (pr3Var2 != null) {
                k93Var2.m6065c0(-876394808);
                lb5Var = lb5Var3;
                i5 = i10;
                i6 = 0;
                lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var3, 17.0f), bc1.f2451e, k93Var2, ((i10 >> 9) & 14) | 3504, 0);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 9.0f));
                k93Var2.m6090p(false);
            } else {
                i5 = i10;
                lb5Var = lb5Var3;
                i6 = 0;
                k93Var2.m6065c0(-876245853);
                k93Var2.m6090p(false);
            }
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, i6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            long j = bc1.f2451e;
            lb5 lb5Var4 = lb5Var;
            pw8.m8565b(str, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            if (str6 != null) {
                tc5.m10179v(k93Var2, -1086845312, lb5Var4, 4.0f, k93Var2);
                String str7 = str6;
                lb5Var2 = lb5Var4;
                pw8.m8565b(str7, null, f13510c, qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i5 >> 6) & 14) | 24960, 48, 259946);
                str5 = str7;
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                str5 = str6;
                lb5Var2 = lb5Var4;
                k93Var2.m6065c0(-1086648307);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            lb5 lb5Var5 = lb5Var2;
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var5, 8.0f));
            lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var5, 22.0f), j, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
            str4 = str5;
        } else {
            k93Var2.m6056W();
            pr3Var2 = pr3Var;
            str4 = str3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0114cz(str, w73Var, str4, pr3Var2, i, i2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m4737f(w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, float f, C0039az c0039az, k93 k93Var, int i) {
        C0039az c0039az2;
        int i2;
        C0039az c0039az3;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(1018577560);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6074h(w73Var3) ? 256 : 128) | (k93Var.m6074h(w73Var4) ? 2048 : 1024) | (k93Var.m6064c(f) ? 16384 : 8192) | 65536;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == ti1.f33974a) {
                    objM6051Q = ov6.m8183k(C0039az.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i3 & (-458753);
                c0039az3 = (C0039az) objM6051Q;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                c0039az3 = c0039az;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(c0039az3.f1863f, k93Var, 0);
            u68.m10642a(ec4.m2880a((dl8) cj8.f4479k0.getValue(), new Object[0], k93Var), w73Var, f, null, null, null, f13508a, ec4.m2880a((dl8) cj8.f4451U.getValue(), new Object[0], k93Var), e72.m2831y(120957291, new C0747u3(w73Var2, w73Var3, fy5.m3832u(c0039az3.f1865h, k93Var, 0), ef5VarM3832u, w73Var4), k93Var), k93Var, ((i2 << 3) & 112) | 100663296 | ((i2 >> 6) & 896), 56);
            c0039az2 = c0039az3;
        } else {
            k93Var.m6056W();
            c0039az2 = c0039az;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0635r3(w73Var, w73Var2, w73Var3, w73Var4, f, c0039az2, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String m4738g(EnumC0218ft enumC0218ft, k93 k93Var) {
        dl8 dl8Var;
        int iOrdinal = enumC0218ft.ordinal();
        if (iOrdinal == 0) {
            dl8Var = (dl8) cj8.f4445R.getValue();
        } else if (iOrdinal == 1) {
            dl8Var = (dl8) cj8.f4449T.getValue();
        } else {
            if (iOrdinal != 2) {
                fr2.m3615n();
                return null;
            }
            dl8Var = (dl8) cj8.f4447S.getValue();
        }
        return ec4.m2880a(dl8Var, new Object[0], k93Var);
    }

    /* JADX INFO: renamed from: h */
    public static final String m4739h(cc6 cc6Var, k93 k93Var) {
        dl8 dl8Var;
        cc6Var.getClass();
        int iOrdinal = cc6Var.ordinal();
        if (iOrdinal == 0) {
            dl8Var = (dl8) cj8.f4469f0.getValue();
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return null;
            }
            dl8Var = (dl8) cj8.f4473h0.getValue();
        }
        return ec4.m2880a(dl8Var, new Object[0], k93Var);
    }
}
