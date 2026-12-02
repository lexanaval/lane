package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tb1 {

    /* JADX INFO: renamed from: a */
    public static final long f33634a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f33635b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: c */
    public static final long f33636c = jo7.m5801h(4279505940L);

    /* JADX INFO: renamed from: d */
    public static final long f33637d = jo7.m5801h(4294945707L);

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:59:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0185  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m10133a(re9 re9Var, ob5 ob5Var, float f, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        int i4;
        float f2;
        int i5;
        boolean z;
        ob5 ob5Var3;
        float f3;
        hj7 hj7VarM6095u;
        lb5 lb5Var;
        ob5 ob5Var4;
        float f4;
        String str;
        boolean z2;
        k93 k93Var2 = k93Var;
        re9Var.getClass();
        k93Var2.m6067d0(-869394956);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var2.m6070f(re9Var) : k93Var2.m6074h(re9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var2.m6070f(ob5Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    f2 = f;
                    if (k93Var2.m6064c(f2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var2.m6053T(i3 & 1, z)) {
                    lb5Var = lb5.f19503i;
                    if (i6 != 0) {
                        ob5Var4 = lb5Var;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i4 != 0) {
                        f4 = 44.0f;
                    } else {
                        f4 = f2;
                    }
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var4, f4), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    str = re9Var.f30383a;
                    if (nl8.m7654p0(str)) {
                        str = re9Var.f30385c;
                    }
                    String upperCase = nl8.m7637J0(1, str).toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    ob5 ob5Var5 = ob5Var4;
                    float f5 = f4;
                    pw8.m8565b(upperCase, null, f33635b, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var2 = k93Var;
                    if (nl8.m7654p0(re9Var.f30387e)) {
                        z2 = false;
                        k93Var2.m6065c0(-240134124);
                    } else {
                        k93Var2.m6065c0(130798156);
                        l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                        z2 = false;
                    }
                    k93Var2.m6090p(z2);
                    k93Var2.m6090p(true);
                    f3 = f5;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var2.m6056W();
                    ob5Var3 = ob5Var2;
                    f3 = f2;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new g20(re9Var, ob5Var3, f3, i, i2);
                }
            }
            i3 |= 384;
            f2 = f;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                lb5Var = lb5.f19503i;
                if (i6 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    f4 = 44.0f;
                } else {
                    f4 = f2;
                }
                ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var4, f4), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c2);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                str = re9Var.f30383a;
                if (nl8.m7654p0(str)) {
                    str = re9Var.f30385c;
                }
                String upperCase2 = nl8.m7637J0(1, str).toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                ob5 ob5Var6 = ob5Var4;
                float f6 = f4;
                pw8.m8565b(upperCase2, null, f33635b, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                if (nl8.m7654p0(re9Var.f30387e)) {
                    k93Var2.m6065c0(130798156);
                    l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                    z2 = false;
                } else {
                    z2 = false;
                    k93Var2.m6065c0(-240134124);
                }
                k93Var2.m6090p(z2);
                k93Var2.m6090p(true);
                f3 = f6;
                ob5Var3 = ob5Var6;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new g20(re9Var, ob5Var3, f3, i, i2);
            }
        }
        i3 |= 48;
        ob5Var2 = ob5Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                f2 = f;
                if (k93Var2.m6064c(f2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                lb5Var = lb5.f19503i;
                if (i6 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    f4 = 44.0f;
                } else {
                    f4 = f2;
                }
                ob5 ob5VarM11969p3 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var4, f4), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM11969p3);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c3);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P3);
                str = re9Var.f30383a;
                if (nl8.m7654p0(str)) {
                    str = re9Var.f30385c;
                }
                String upperCase3 = nl8.m7637J0(1, str).toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                ob5 ob5Var7 = ob5Var4;
                float f7 = f4;
                pw8.m8565b(upperCase3, null, f33635b, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                if (nl8.m7654p0(re9Var.f30387e)) {
                    k93Var2.m6065c0(130798156);
                    l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                    z2 = false;
                } else {
                    z2 = false;
                    k93Var2.m6065c0(-240134124);
                }
                k93Var2.m6090p(z2);
                k93Var2.m6090p(true);
                f3 = f7;
                ob5Var3 = ob5Var7;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new g20(re9Var, ob5Var3, f3, i, i2);
            }
        }
        i3 |= 384;
        f2 = f;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i3 & 1, z)) {
            lb5Var = lb5.f19503i;
            if (i6 != 0) {
                ob5Var4 = lb5Var;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i4 != 0) {
                f4 = 44.0f;
            } else {
                f4 = f2;
            }
            ob5 ob5VarM11969p4 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var4, f4), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM11969p4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c4);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P4);
            str = re9Var.f30383a;
            if (nl8.m7654p0(str)) {
                str = re9Var.f30385c;
            }
            String upperCase4 = nl8.m7637J0(1, str).toUpperCase(Locale.ROOT);
            upperCase4.getClass();
            ob5 ob5Var8 = ob5Var4;
            float f8 = f4;
            pw8.m8565b(upperCase4, null, f33635b, qu4.m8959o(20), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            if (nl8.m7654p0(re9Var.f30387e)) {
                k93Var2.m6065c0(130798156);
                l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                z2 = false;
            } else {
                z2 = false;
                k93Var2.m6065c0(-240134124);
            }
            k93Var2.m6090p(z2);
            k93Var2.m6090p(true);
            f3 = f8;
            ob5Var3 = ob5Var8;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
            f3 = f2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g20(re9Var, ob5Var3, f3, i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10134b(int i, w73 w73Var, k93 k93Var) {
        int i2;
        w73Var.getClass();
        k93Var.m6067d0(-360460484);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 48.0f);
            mt7 mt7Var = ot7.f26218a;
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), f33636c, e65.f7205r), 0.7f, bc1.m1005c(0.1f, bc1.f2451e), mt7Var), false, ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var), null, vv6.f37652e, k93Var, (i2 & 14) | 196608, 20);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rb1((byte) 1, i, w73Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10135c(String str, w73 w73Var, k93 k93Var, int i) {
        w73 w73Var2;
        byte b;
        k93 k93Var2 = k93Var;
        str.getClass();
        k93Var2.m6067d0(-1299705182);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 12.0f, 1);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new op0((byte) 28);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(str, null, f33637d, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 259946);
            if (w73Var != null) {
                k93Var.m6065c0(-121096384);
                b = 0;
                k93Var2 = k93Var;
                w73Var2 = w73Var;
                qp4.m8843b(w73Var2, ni0.m7533T(lb5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), false, jd4.m5641b(mc4.f21259Da, new Object[0]), null, vv6.f37654f, k93Var2, ((i2 >> 3) & 14) | 196656, 20);
                k93Var2.m6090p(false);
            } else {
                k93Var2 = k93Var;
                b = 0;
                w73Var2 = w73Var;
                k93Var2.m6065c0(541294602);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            w73Var2 = w73Var;
            b = 0;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new sb1(str, w73Var2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0163  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m10136d(re9 re9Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        boolean z;
        ob5 ob5Var3;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        String strM2880a;
        k93 k93Var2 = k93Var;
        re9Var.getClass();
        String str = re9Var.f30385c;
        k93Var2.m6067d0(2057005221);
        if ((i & 6) == 0) {
            i3 = i | ((i & 8) == 0 ? k93Var2.m6070f(re9Var) : k93Var2.m6074h(re9Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var2.m6070f(ob5Var2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i3 & 1, z)) {
                if (i4 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(2.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var4);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                k93Var2.m6065c0(895245924);
                strM2880a = re9Var.f30383a;
                if (nl8.m7654p0(strM2880a)) {
                    k93Var2.m6065c0(895246666);
                    if (nl8.m7654p0(str)) {
                        strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
                    } else {
                        strM2880a = str;
                    }
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(false);
                pw8.m8565b(strM2880a, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(23), 2, false, 1, 0, null, null, k93Var2, 1597824, 25008, 239402);
                pw8.m8565b("@".concat(nl8.m7661w0(str, "@")), null, f33635b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                ob5Var3 = ob5Var4;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new pm0(re9Var, ob5Var3, i, i2, (byte) 1);
            }
        }
        i3 |= 48;
        ob5Var2 = ob5Var;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i3 & 1, z)) {
            if (i4 != 0) {
                ob5Var4 = lb5.f19503i;
            } else {
                ob5Var4 = ob5Var2;
            }
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(2.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5Var4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a2);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
            k93Var2.m6065c0(895245924);
            strM2880a = re9Var.f30383a;
            if (nl8.m7654p0(strM2880a)) {
                k93Var2.m6065c0(895246666);
                if (nl8.m7654p0(str)) {
                    strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
                } else {
                    strM2880a = str;
                }
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(false);
            pw8.m8565b(strM2880a, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(23), 2, false, 1, 0, null, null, k93Var2, 1597824, 25008, 239402);
            pw8.m8565b("@".concat(nl8.m7661w0(str, "@")), null, f33635b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            ob5Var3 = ob5Var4;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pm0(re9Var, ob5Var3, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10137e(int i, k93 k93Var) {
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        k93Var.m6067d0(1976730200);
        boolean z = true;
        if (k93Var.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            byte b = 3;
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(22.0f, true, new fr2(b)), kx0Var, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-1337410361);
            int i2 = 0;
            while (i2 < 3) {
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7970n(lb5Var, 44.0f), jo7.m5801h(4280558628L), ot7.f26218a));
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 14.0f));
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(8.0f, true, new fr2(b)), kx0Var, k93Var, 6);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var, 128.0f), 13.0f), jo7.m5801h(4280558628L), ot7.m8136b(4.0f)));
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var, 90.0f), 10.0f), jo7.m5801h(4280295456L), ot7.m8136b(4.0f)));
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                i2++;
                z = true;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(z);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new hm0(i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m10138f(int i) {
        return i + " " + jd4.m5642c(i, mc4.f21721i8, mc4.f21691g8, mc4.f21706h8, new Object[0]);
    }
}
