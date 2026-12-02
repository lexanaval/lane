package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e95 {

    /* JADX INFO: renamed from: a */
    public static final float f7360a;

    static {
        ni0.m7564o(2, 4.0f);
        ((Boolean) uu6.f36150a.getValue()).getClass();
        f7360a = 8.0f;
    }

    /* JADX INFO: renamed from: a */
    public static final void m2868a(ob5 ob5Var, jf5 jf5Var, ef5 ef5Var, jy7 jy7Var, k78 k78Var, long j, float f, wy0 wy0Var, bh1 bh1Var, k93 k93Var, int i) {
        boolean z;
        Object objM7218f;
        Object objM7218f2;
        k93Var.m6067d0(848986741);
        int i2 = i | (k93Var.m6070f(ob5Var) ? 4 : 2) | (k93Var.m6070f(jf5Var) ? 32 : 16) | (k93Var.m6070f(jy7Var) ? 2048 : 1024) | (k93Var.m6070f(k78Var) ? 16384 : 8192) | (k93Var.m6068e(j) ? 131072 : 65536) | (k93Var.m6064c(0.0f) ? 1048576 : 524288) | (k93Var.m6064c(f) ? 8388608 : 4194304) | (k93Var.m6070f(wy0Var) ? 67108864 : 33554432) | (k93Var.m6074h(bh1Var) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, (i2 & 306783379) != 306783378)) {
            b89 b89VarM6448C = l14.m6448C(jf5Var, "DropDownMenu", k93Var, 48);
            tf8 tf8VarM8970z = qu4.m8970z(pc5.f27110j, k93Var);
            tf8 tf8VarM8970z2 = qu4.m8970z(pc5.f27112l, k93Var);
            l99 l99Var = kg3.f17821B;
            boolean zM963h = b89VarM6448C.m963h();
            iv0 iv0Var = b89VarM6448C.f2274a;
            Object obj = ti1.f33974a;
            if (zM963h) {
                z = false;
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
                z = false;
                k93Var.m6090p(false);
            }
            boolean zBooleanValue = ((Boolean) objM7218f).booleanValue();
            k93Var.m6065c0(143964305);
            float f2 = zBooleanValue ? 1.0f : 0.8f;
            k93Var.m6090p(z);
            Float fValueOf = Float.valueOf(f2);
            boolean zM6070f2 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q == obj) {
                objM6051Q = ae8.m271b(new d91(b89VarM6448C, (byte) 22));
                k93Var.m6083l0(objM6051Q);
            }
            boolean zBooleanValue2 = ((Boolean) ((jg8) objM6051Q).getValue()).booleanValue();
            k93Var.m6065c0(143964305);
            float f3 = zBooleanValue2 ? 1.0f : 0.8f;
            k93Var.m6090p(false);
            Float fValueOf2 = Float.valueOf(f3);
            boolean zM6070f3 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q2 == obj) {
                objM6051Q2 = ae8.m271b(new d91(b89VarM6448C, (byte) 23));
                k93Var.m6083l0(objM6051Q2);
            }
            k93Var.m6065c0(-745957716);
            k93Var.m6090p(false);
            y79 y79VarM6468p = l14.m6468p(b89VarM6448C, fValueOf, fValueOf2, tf8VarM8970z, l99Var, k93Var, 0);
            if (b89VarM6448C.m963h()) {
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
                k93Var.m6090p(false);
            }
            boolean zBooleanValue3 = ((Boolean) objM7218f2).booleanValue();
            k93Var.m6065c0(892761509);
            float f4 = zBooleanValue3 ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf3 = Float.valueOf(f4);
            boolean zM6070f5 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q3 == obj) {
                objM6051Q3 = ae8.m271b(new d91(b89VarM6448C, (byte) 24));
                k93Var.m6083l0(objM6051Q3);
            }
            boolean zBooleanValue4 = ((Boolean) ((jg8) objM6051Q3).getValue()).booleanValue();
            k93Var.m6065c0(892761509);
            float f5 = zBooleanValue4 ? 1.0f : 0.0f;
            k93Var.m6090p(false);
            Float fValueOf4 = Float.valueOf(f5);
            boolean zM6070f6 = k93Var.m6070f(b89VarM6448C);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q4 == obj) {
                objM6051Q4 = ae8.m271b(new d91(b89VarM6448C, (byte) 25));
                k93Var.m6083l0(objM6051Q4);
            }
            k93Var.m6065c0(2839488);
            k93Var.m6090p(false);
            y79 y79VarM6468p2 = l14.m6468p(b89VarM6448C, fValueOf3, fValueOf4, tf8VarM8970z2, l99Var, k93Var, 0);
            boolean zBooleanValue5 = ((Boolean) k93Var.m6078j(xz3.f41080a)).booleanValue();
            boolean zM6072g = k93Var.m6072g(zBooleanValue5) | k93Var.m6070f(y79VarM6468p) | ((i2 & 112) == 32) | k93Var.m6070f(y79VarM6468p2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6072g || objM6051Q5 == obj) {
                Object h43Var = new h43(zBooleanValue5, jf5Var, ef5Var, y79VarM6468p, y79VarM6468p2);
                k93Var.m6083l0(h43Var);
                objM6051Q5 = h43Var;
            }
            int i3 = i2 >> 9;
            int i4 = i2 >> 6;
            to8.m10351a(z14.m12788B(lb5.f19503i, (y73) objM6051Q5), k78Var, j, 0L, 0.0f, f, wy0Var, e72.m2831y(-1463404422, new C0618qn(ob5Var, jy7Var, bh1Var, (byte) 25), k93Var), k93Var, (i3 & 112) | 12582912 | (i3 & 896) | (i4 & 57344) | (i4 & 458752) | (i4 & 3670016), 8);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0321im(ob5Var, jf5Var, ef5Var, jy7Var, k78Var, j, f, wy0Var, bh1Var, i);
        }
    }
}
