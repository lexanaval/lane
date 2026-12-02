package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l09 {

    /* JADX INFO: renamed from: a */
    public static final iw5 f18895a = new iw5(8.0f, 4.0f, 8.0f, 4.0f);

    /* JADX INFO: renamed from: a */
    public static final void m6440a(final n09 n09Var, ob5 ob5Var, float f, k78 k78Var, long j, long j2, final bh1 bh1Var, k93 k93Var, final int i) {
        int i2;
        ob5 ob5Var2;
        final float f2;
        final k78 k78Var2;
        final long j3;
        final long j4;
        final long jM8382c;
        int i3;
        k78 k78Var3;
        long j5;
        k93Var.m6067d0(-343758958);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(n09Var) : k93Var.m6074h(n09Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 3504;
        if ((i & 24576) == 0) {
            i4 = i2 | 11696;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        int i5 = i4 | 113246208;
        if ((805306368 & i) == 0) {
            i5 |= k93Var.m6074h(bh1Var) ? 536870912 : 268435456;
        }
        if (k93Var.m6053T(i5 & 1, (306783379 & i5) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                k78 k78VarM8320a = p78.m8320a(hz0.f13533z, k93Var);
                jM8382c = pc1.m8382c(hz0.f13511A, k93Var);
                long jM8382c2 = pc1.m8382c(hz0.f13532y, k93Var);
                i3 = i5 & (-4186113);
                lb5 lb5Var = lb5.f19503i;
                k78Var3 = k78VarM8320a;
                f2 = m15.f20672b;
                j5 = jM8382c2;
                ob5Var2 = lb5Var;
            } else {
                k93Var.m6056W();
                i3 = i5 & (-4186113);
                ob5Var2 = ob5Var;
                f2 = f;
                k78Var3 = k78Var;
                jM8382c = j;
                j5 = j2;
            }
            k93Var.m6091q();
            k93Var.m6065c0(-1719869687);
            k93Var.m6090p(false);
            int i6 = i3 >> 9;
            to8.m10351a(ob5Var2, k78Var3, j5, 0L, 0.0f, 0.0f, null, e72.m2831y(-1573998995, new m83() { // from class: j09
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    k93 k93Var2 = (k93) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ob5 ob5VarM7528O = ni0.m7528O(ob8.m7973q(lb5.f19503i, 40.0f, f2, 8), l09.f18895a);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7528O);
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
                        yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(jM8382c)), pw8.f28031a.mo1659a(ha9.m4469a(hz0.f13512B, k93Var2))}, bh1Var, k93Var2, 8);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 12582912 | (57344 & i6) | (i6 & 458752), 72);
            j3 = jM8382c;
            k78Var2 = k78Var3;
            j4 = j5;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            f2 = f;
            k78Var2 = k78Var;
            j3 = j;
            j4 = j2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final ob5 ob5Var3 = ob5Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: k09
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l09.m6440a(n09Var, ob5Var3, f2, k78Var2, j3, j4, bh1Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6441b(m09 m09Var, bh1 bh1Var, o09 o09Var, ob5 ob5Var, boolean z, bh1 bh1Var2, k93 k93Var, int i) {
        boolean z2;
        boolean z3;
        Object objM7218f;
        boolean z4;
        Object objM7218f2;
        k93Var.m6067d0(-293753984);
        int i2 = i | (k93Var.m6070f(m09Var) ? 4 : 2) | (k93Var.m6070f(o09Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024) | 14376960 | (k93Var.m6074h(bh1Var2) ? 67108864 : 33554432);
        if (k93Var.m6053T(i2 & 1, (38347923 & i2) != 38347922)) {
            b89 b89VarM6448C = l14.m6448C(o09Var.f24649b, "tooltip transition", k93Var, 48);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                new in8(ef5Var, (byte) 4);
                objM6051Q2 = new n09();
                k93Var.m6083l0(objM6051Q2);
            }
            n09 n09Var = (n09) objM6051Q2;
            bh1 bh1VarM2831y = e72.m2831y(-23901870, new rv8(ef5Var, bh1Var2, (byte) 2), k93Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var2 = (ef5) objM6051Q3;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = ae8.m271b(new dw3(ef5Var, ef5Var2, (byte) 17));
                k93Var.m6083l0(objM6051Q4);
            }
            jg8 jg8Var = (jg8) objM6051Q4;
            tf8 tf8VarM8970z = qu4.m8970z(pc5.f27110j, k93Var);
            tf8 tf8VarM8970z2 = qu4.m8970z(pc5.f27112l, k93Var);
            l99 l99Var = kg3.f17821B;
            boolean zM963h = b89VarM6448C.m963h();
            iv0 iv0Var = b89VarM6448C.f2274a;
            if (zM963h) {
                z3 = false;
                objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean zM6070f = k93Var.m6070f(b89VarM6448C);
                objM7218f = k93Var.m6051Q();
                if (zM6070f || objM7218f == obj) {
                    nd8 nd8VarM4155c = gm7.m4155c();
                    y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                    nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                    try {
                        Object objMo5295h1 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        k93Var.m6083l0(objMo5295h1);
                        objM7218f = objMo5295h1;
                    } catch (Throwable th) {
                        gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                        throw th;
                    }
                }
                z3 = false;
                k93Var.m6090p(false);
            }
            boolean zBooleanValue = ((Boolean) objM7218f).booleanValue();
            k93Var.m6065c0(838300572);
            float f = zBooleanValue ? 1.0f : 0.8f;
            k93Var.m6090p(z3);
            Float fValueOf = Float.valueOf(f);
            boolean zM6070f2 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == obj) {
                objM6051Q5 = ae8.m271b(new v87(b89VarM6448C, (byte) 10));
                k93Var.m6083l0(objM6051Q5);
            }
            boolean zBooleanValue2 = ((Boolean) ((jg8) objM6051Q5).getValue()).booleanValue();
            k93Var.m6065c0(838300572);
            float f2 = zBooleanValue2 ? 1.0f : 0.8f;
            k93Var.m6090p(false);
            Float fValueOf2 = Float.valueOf(f2);
            boolean zM6070f3 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == obj) {
                objM6051Q6 = ae8.m271b(new v87(b89VarM6448C, (byte) 11));
                k93Var.m6083l0(objM6051Q6);
            }
            k93Var.m6065c0(-1664496585);
            k93Var.m6090p(false);
            y79 y79VarM6468p = l14.m6468p(b89VarM6448C, fValueOf, fValueOf2, tf8VarM8970z, l99Var, k93Var, 196608);
            if (b89VarM6448C.m963h()) {
                z4 = false;
                objM7218f2 = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
            } else {
                k93Var.m6065c0(1666573488);
                boolean zM6070f4 = k93Var.m6070f(b89VarM6448C);
                objM7218f2 = k93Var.m6051Q();
                if (zM6070f4 || objM7218f2 == obj) {
                    nd8 nd8VarM4155c2 = gm7.m4155c();
                    y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
                    nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                    try {
                        Object objMo5295h2 = iv0Var.mo5295h1();
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        k93Var.m6083l0(objMo5295h2);
                        objM7218f2 = objMo5295h2;
                    } catch (Throwable th2) {
                        gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                        throw th2;
                    }
                }
                z4 = false;
                k93Var.m6090p(false);
            }
            boolean zBooleanValue3 = ((Boolean) objM7218f2).booleanValue();
            k93Var.m6065c0(-1903393104);
            float f3 = zBooleanValue3 ? 1.0f : 0.0f;
            k93Var.m6090p(z4);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zM6070f5 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q7 == obj) {
                objM6051Q7 = ae8.m271b(new v87(b89VarM6448C, (byte) 12));
                k93Var.m6083l0(objM6051Q7);
            }
            boolean zBooleanValue4 = ((Boolean) ((jg8) objM6051Q7).getValue()).booleanValue();
            k93Var.m6065c0(-1903393104);
            float f4 = zBooleanValue4 ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf4 = Float.valueOf(f4);
            boolean zM6070f6 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q8 == obj) {
                objM6051Q8 = ae8.m271b(new v87(b89VarM6448C, (byte) 13));
                k93Var.m6083l0(objM6051Q8);
            }
            k93Var.m6065c0(-111222965);
            k93Var.m6090p(false);
            ld0.m6749b(m09Var, e72.m2831y(-527401546, new C0422lc(ef5Var2, y79VarM6468p, l14.m6468p(b89VarM6448C, fValueOf3, fValueOf4, tf8VarM8970z2, l99Var, k93Var, 196608), jg8Var, bh1Var, n09Var, (byte) 11), k93Var), o09Var, ob5Var, bh1VarM2831y, k93Var, (i2 & 14) | 100663344 | (i2 & 896) | (i2 & 7168) | 14376960);
            z2 = true;
        } else {
            k93Var.m6056W();
            z2 = z;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new is1(m09Var, bh1Var, o09Var, ob5Var, z2, bh1Var2, i);
        }
    }
}
