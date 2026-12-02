package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ky3 {

    /* JADX INFO: renamed from: a */
    public static final long f18821a = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: a */
    public static final void m6422a(int i, k93 k93Var) {
        k93 k93Var2;
        k93Var.m6067d0(-1227033989);
        if (k93Var.m6053T(i & 1, i != 0)) {
            k93Var2 = k93Var;
            fy5.m3815d(null, 0.5f, bc1.m1005c(0.04f, bc1.f2451e), k93Var2, 432, 1);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tu3(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187  */
    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m6423b(final String str, final String str2, final y73 y73Var, long j, float f, k93 k93Var, final int i, final int i2) {
        long j2;
        int i3;
        float f2;
        int i4;
        boolean z;
        final long j3;
        final float f3;
        hj7 hj7VarM6095u;
        float f4;
        boolean z2;
        Object objM6051Q;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(493659612);
        int i5 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6074h(y73Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                j2 = j;
                i5 |= k93Var2.m6068e(j2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (k93Var2.m6064c(f2)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i5 |= i4;
                }
                if ((i5 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var2.m6053T(i5 & 1, z)) {
                    if (i6 != 0) {
                        j2 = f18821a;
                    }
                    if (i3 != 0) {
                        f4 = 46.0f;
                    } else {
                        f4 = f2;
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), f4, 0.0f, 2);
                    String strM2880a = ec4.m2880a((dl8) kk8.f18222y.getValue(), new Object[0], k93Var2);
                    tr7 tr7Var = new tr7(0);
                    if ((i5 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    if (z2 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new hy3((byte) 0, y73Var, str2);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(ob5VarM7966j, false, strM2880a, tr7Var, (w73) objM6051Q, 9), 0.0f, 12.0f, 1);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    long j4 = j2;
                    pw8.m8565b(str, new if4(1.0f, true), j4, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | ((i5 >> 3) & 896), 48, 259944);
                    k93Var2 = k93Var;
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 16.0f));
                    lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var, 22.0f), j4, k93Var2, (i5 & 7168) | 432, 0);
                    k93Var2.m6090p(true);
                    j3 = j4;
                    f3 = f4;
                } else {
                    k93Var2.m6056W();
                    j3 = j2;
                    f3 = f2;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: iy3
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ky3.m6423b(str, str2, y73Var, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i5 |= 24576;
            f2 = f;
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    j2 = f18821a;
                }
                if (i3 != 0) {
                    f4 = 46.0f;
                } else {
                    f4 = f2;
                }
                lb5 lb5Var2 = lb5.f19503i;
                ob5 ob5VarM7966j2 = ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), f4, 0.0f, 2);
                String strM2880a2 = ec4.m2880a((dl8) kk8.f18222y.getValue(), new Object[0], k93Var2);
                tr7 tr7Var2 = new tr7(0);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z2) {
                    objM6051Q = new hy3((byte) 0, y73Var, str2);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new hy3((byte) 0, y73Var, str2);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R2 = ni0.m7531R(ds7.m2498q(ob5VarM7966j2, false, strM2880a2, tr7Var2, (w73) objM6051Q, 9), 0.0f, 12.0f, 1);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a2);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                long j5 = j2;
                pw8.m8565b(str, new if4(1.0f, true), j5, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | ((i5 >> 3) & 896), 48, 259944);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 16.0f));
                lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var2, 22.0f), j5, k93Var2, (i5 & 7168) | 432, 0);
                k93Var2.m6090p(true);
                j3 = j5;
                f3 = f4;
            } else {
                k93Var2.m6056W();
                j3 = j2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: iy3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ky3.m6423b(str, str2, y73Var, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 3072;
        j2 = j;
        i3 = i2 & 16;
        if (i3 != 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                if (k93Var2.m6064c(f2)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i5 |= i4;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var2.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    j2 = f18821a;
                }
                if (i3 != 0) {
                    f4 = 46.0f;
                } else {
                    f4 = f2;
                }
                lb5 lb5Var3 = lb5.f19503i;
                ob5 ob5VarM7966j3 = ob8.m7966j(ob8.m7962f(lb5Var3, 1.0f), f4, 0.0f, 2);
                String strM2880a3 = ec4.m2880a((dl8) kk8.f18222y.getValue(), new Object[0], k93Var2);
                tr7 tr7Var3 = new tr7(0);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z2) {
                    objM6051Q = new hy3((byte) 0, y73Var, str2);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new hy3((byte) 0, y73Var, str2);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R3 = ni0.m7531R(ds7.m2498q(ob5VarM7966j3, false, strM2880a3, tr7Var3, (w73) objM6051Q, 9), 0.0f, 12.0f, 1);
                cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7531R3);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a3);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P3);
                long j6 = j2;
                pw8.m8565b(str, new if4(1.0f, true), j6, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | ((i5 >> 3) & 896), 48, 259944);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var3, 16.0f));
                lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var3, 22.0f), j6, k93Var2, (i5 & 7168) | 432, 0);
                k93Var2.m6090p(true);
                j3 = j6;
                f3 = f4;
            } else {
                k93Var2.m6056W();
                j3 = j2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: iy3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ky3.m6423b(str, str2, y73Var, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 24576;
        f2 = f;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var2.m6053T(i5 & 1, z)) {
            if (i6 != 0) {
                j2 = f18821a;
            }
            if (i3 != 0) {
                f4 = 46.0f;
            } else {
                f4 = f2;
            }
            lb5 lb5Var4 = lb5.f19503i;
            ob5 ob5VarM7966j4 = ob8.m7966j(ob8.m7962f(lb5Var4, 1.0f), f4, 0.0f, 2);
            String strM2880a4 = ec4.m2880a((dl8) kk8.f18222y.getValue(), new Object[0], k93Var2);
            tr7 tr7Var4 = new tr7(0);
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objM6051Q = k93Var2.m6051Q();
            if (z2) {
                objM6051Q = new hy3((byte) 0, y73Var, str2);
                k93Var2.m6083l0(objM6051Q);
            } else {
                objM6051Q = new hy3((byte) 0, y73Var, str2);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R4 = ni0.m7531R(ds7.m2498q(ob5VarM7966j4, false, strM2880a4, tr7Var4, (w73) objM6051Q, 9), 0.0f, 12.0f, 1);
            cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7531R4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a4);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P4);
            long j7 = j2;
            pw8.m8565b(str, new if4(1.0f, true), j7, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 24576 | ((i5 >> 3) & 896), 48, 259944);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var4, 16.0f));
            lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var4, 22.0f), j7, k93Var2, (i5 & 7168) | 432, 0);
            k93Var2.m6090p(true);
            j3 = j7;
            f3 = f4;
        } else {
            k93Var2.m6056W();
            j3 = j2;
            f3 = f2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: iy3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ky3.m6423b(str, str2, y73Var, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6424c(final String str, final String str2, final String str3, final w73 w73Var, final y73 y73Var, final float f, ob5 ob5Var, jy7 jy7Var, final String str4, final w73 w73Var2, k93 k93Var, final int i) {
        int i2;
        float f2;
        final ob5 ob5Var2;
        final jy7 jy7Var2;
        int i3;
        jy7 jy7VarM6740H;
        ob5 ob5Var3;
        str2.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-958178273);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            f2 = f;
            i2 |= k93Var.m6064c(f2) ? 131072 : 65536;
        } else {
            f2 = f;
        }
        int i4 = 1572864 | i2;
        if ((12582912 & i) == 0) {
            i4 = 5767168 | i2;
        }
        if ((100663296 & i) == 0) {
            i4 |= k93Var.m6070f(str4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= k93Var.m6074h(w73Var2) ? 536870912 : 268435456;
        }
        if (k93Var.m6053T(i4 & 1, (306783379 & i4) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i3 = i4 & (-29360129);
                jy7VarM6740H = ld0.m6740H(k93Var);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                i3 = i4 & (-29360129);
                ob5Var3 = ob5Var;
                jy7VarM6740H = jy7Var;
            }
            k93Var.m6091q();
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new t42();
                k93Var.m6083l0(objM6051Q);
            }
            t42 t42Var = (t42) objM6051Q;
            boolean zM6074h = k93Var.m6074h(t42Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new mi3((Object) t42Var, (byte) 12);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7542b(t42Var, (y73) objM6051Q2, k93Var);
            String strM2880a = ec4.m2880a((dl8) cj8.f4462c.getValue(), new Object[0], k93Var);
            boolean zM6074h2 = k93Var.m6074h(t42Var) | ((i3 & 7168) == 2048);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj) {
                objM6051Q3 = new fy3(t42Var, w73Var, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            int i5 = i3 >> 9;
            int i6 = (i5 & 896) | 100859904 | (i5 & 7168);
            jy7 jy7Var3 = jy7VarM6740H;
            ob5 ob5Var4 = ob5Var3;
            u68.m10642a(strM2880a, (w73) objM6051Q3, f2, ob5Var4, jy7Var3, "information_support_compact_title", null, null, e72.m2831y(-488824462, new C0224fz(str, str2, w73Var2, str3, y73Var, str4, t42Var, (byte) 2), k93Var), k93Var, i6, 192);
            ob5Var2 = ob5Var4;
            jy7Var2 = jy7Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: gy3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    ky3.m6424c(str, str2, str3, w73Var, y73Var, f, ob5Var2, jy7Var2, str4, w73Var2, (k93) obj2, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6425d(String str, String str2, w73 w73Var, k93 k93Var, int i, int i2) {
        w73 w73Var2;
        int i3;
        w73 w73Var3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1485365093);
        int i4 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            w73Var2 = w73Var;
        } else {
            w73Var2 = w73Var;
            i3 = i4 | (k93Var2.m6074h(w73Var2) ? 256 : 128);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            w73 w73Var4 = i5 != 0 ? null : w73Var2;
            lb5 lb5Var = lb5.f19503i;
            w73 w73Var5 = w73Var4;
            ob5 ob5VarMo6714D = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 46.0f, 0.0f, 2).mo6714D(w73Var4 != null ? ds7.m2497p(lb5Var, null, null, false, new tr7(0), w73Var4, 12) : lb5Var);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new cn3((byte) 21);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarMo6714D, true, (y73) objM6051Q), 0.0f, 12.0f, 1);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(14);
            long jM8959o2 = qu4.m8959o(20);
            int i6 = i3;
            if4 if4Var = new if4(1.0f, true);
            int i7 = (i6 & 14) | 24960;
            long j = f18821a;
            pw8.m8565b(str, if4Var, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, i7, 48, 259944);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 16.0f));
            String str3 = nl8.m7654p0(str2) ? "—" : str2;
            q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
            pw8.m8565b(str3, null, j, qu4.m8959o(14), null, null, q03VarM1997D2, 0L, null, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            w73Var3 = w73Var5;
        } else {
            k93Var2.m6056W();
            w73Var3 = w73Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new jy3(str, str2, w73Var3, i, i2, (byte) 0);
        }
    }
}
