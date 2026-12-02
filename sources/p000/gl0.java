package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gl0 {

    /* JADX INFO: renamed from: a */
    public static final long f11439a = jo7.m5801h(4280360481L);

    /* JADX INFO: renamed from: b */
    public static final List f11440b = zl5.m13005E(new pe8(jo7.m5801h(4286739846L), 4530981513810893865L, 0.82f, 0.8f, 0.3f), new pe8(jo7.m5801h(4285616472L), 4562686855018803364L, 0.55f, 0.7f, 0.18f), new pe8(jo7.m5801h(4286085517L), 4510805389551924675L, 0.68f, 0.46f, 0.21f));

    /* JADX INFO: renamed from: c */
    public static final fe8 f11441c = new fe8();

    /* JADX INFO: renamed from: d */
    public static final List f11442d = zl5.m13005E(new vl0(0.31f, 0.216f, 0.5f, -10.0f, 1), new vl0(0.31f, 0.784f, 0.5f, 10.0f, 2), new vl0(0.43f, 0.5f, 0.48f, 0.0f, 0));

    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:105:0x017c  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x014f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX WARN: Code duplicated, block: B:98:0x015b  */
    /* JADX INFO: renamed from: a */
    public static final void m4136a(final wz0 wz0Var, final String str, final float f, final float f2, final float f3, final float f4, final float f5, int i, final y73 y73Var, k93 k93Var, final int i2, final int i3) {
        wz0 wz0Var2;
        int i4;
        int i5;
        boolean z;
        final int i6;
        hj7 hj7VarM6095u;
        int i7;
        Context context;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objM6051Q;
        boolean z5;
        Object objM6051Q2;
        boolean z6;
        Object objM6051Q3;
        int i8;
        k93Var.m6067d0(-2005076983);
        if ((i2 & 6) == 0) {
            wz0Var2 = wz0Var;
            i4 = (k93Var.m6070f(wz0Var2) ? 4 : 2) | i2;
        } else {
            wz0Var2 = wz0Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6064c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6064c(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= k93Var.m6064c(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= k93Var.m6064c(f4) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= k93Var.m6064c(f5) ? 1048576 : 524288;
        }
        int i9 = i3 & 64;
        if (i9 == 0) {
            if ((12582912 & i2) == 0) {
                i5 = i;
                i4 |= k93Var.m6066d(i5) ? 8388608 : 4194304;
            }
            if ((i2 & 100663296) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            if ((i4 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                if (i9 != 0) {
                    i7 = 448;
                } else {
                    i7 = i5;
                }
                context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                boolean zM6070f = k93Var.m6070f(context);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z7 = zM6070f | z2;
                if ((29360128 & i4) == 8388608) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z7 | z3;
                objM6051Q = k93Var.m6051Q();
                Object obj = ti1.f33974a;
                if (z4 || objM6051Q == obj) {
                    objM6051Q = m4141f(i7, context, str);
                    k93Var.m6083l0(objM6051Q);
                }
                br3 br3Var = (br3) objM6051Q;
                float f6 = ((gb2) C0860x5.m11839H(new gb2(wz0Var2.m11729d() * f), new gb2(wz0Var2.m11728c()))).f10801i;
                float f7 = f6 / 2.0f;
                ob5 ob5VarM7970n = ob8.m7970n(jo7.m5783F(lb5.f19503i, (wz0Var2.m11729d() * f2) - f7, (wz0Var2.m11728c() * f3) - f7), f6);
                if ((458752 & i4) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objM6051Q2 = k93Var.m6051Q();
                if (z5 || objM6051Q2 == obj) {
                    objM6051Q2 = new s50(f4, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) objM6051Q2);
                z6 = (i4 & 234881024) == 67108864;
                objM6051Q3 = k93Var.m6051Q();
                if (z6 || objM6051Q3 == obj) {
                    objM6051Q3 = new C0534od(y73Var, (byte) 3);
                    k93Var.m6083l0(objM6051Q3);
                }
                l14.m6457d(br3Var, null, ob5VarM12788B, y73Var, (y73) objM6051Q3, null, tm1.f34372b, f5, null, 2, false, null, k93Var, ((i4 >> 12) & 57344) | 12582960 | ((i4 << 6) & 234881024), 0, 6728);
                i6 = i7;
            } else {
                k93Var.m6056W();
                i6 = i5;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: zk0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        gl0.m4136a(wz0Var, str, f, f2, f3, f4, f5, i6, y73Var, (k93) obj2, i15.m4828F(i2 | 1), i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 12582912;
        i5 = i;
        if ((i2 & 100663296) == 0) {
            if (k93Var.m6074h(y73Var)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i4 |= i8;
        }
        if ((i4 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i4 & 1, z)) {
            if (i9 != 0) {
                i7 = 448;
            } else {
                i7 = i5;
            }
            context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f2 = k93Var.m6070f(context);
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z8 = zM6070f2 | z2;
            if ((29360128 & i4) == 8388608) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z8 | z3;
            objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (z4) {
                objM6051Q = m4141f(i7, context, str);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = m4141f(i7, context, str);
                k93Var.m6083l0(objM6051Q);
            }
            br3 br3Var2 = (br3) objM6051Q;
            float f8 = ((gb2) C0860x5.m11839H(new gb2(wz0Var2.m11729d() * f), new gb2(wz0Var2.m11728c()))).f10801i;
            float f9 = f8 / 2.0f;
            ob5 ob5VarM7970n2 = ob8.m7970n(jo7.m5783F(lb5.f19503i, (wz0Var2.m11729d() * f2) - f9, (wz0Var2.m11728c() * f3) - f9), f8);
            if ((458752 & i4) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objM6051Q2 = k93Var.m6051Q();
            if (z5) {
                objM6051Q2 = new s50(f4, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new s50(f4, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7970n2, (y73) objM6051Q2);
            if ((i4 & 234881024) == 67108864) {
            }
            objM6051Q3 = k93Var.m6051Q();
            if (z6) {
                objM6051Q3 = new C0534od(y73Var, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = new C0534od(y73Var, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            l14.m6457d(br3Var2, null, ob5VarM12788B2, y73Var, (y73) objM6051Q3, null, tm1.f34372b, f5, null, 2, false, null, k93Var, ((i4 >> 12) & 57344) | 12582960 | ((i4 << 6) & 234881024), 0, 6728);
            i6 = i7;
        } else {
            k93Var.m6056W();
            i6 = i5;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: zk0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    gl0.m4136a(wz0Var, str, f, f2, f3, f4, f5, i6, y73Var, (k93) obj3, i15.m4828F(i2 | 1), i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:127:0x0203  */
    /* JADX WARN: Code duplicated, block: B:131:0x0212  */
    /* JADX WARN: Code duplicated, block: B:134:0x022b  */
    /* JADX WARN: Code duplicated, block: B:135:0x024d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x024f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0266  */
    /* JADX WARN: Code duplicated, block: B:141:0x027a  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:147:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:79:0x012a  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145 A[LOOP:1: B:84:0x013f->B:86:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x0176  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m4137b(List list, ob5 ob5Var, boolean z, bh1 bh1Var, k93 k93Var, int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        int i3;
        boolean z6;
        Object objM6051Q;
        fe8 fe8Var;
        String str;
        g80 g80Var;
        lx5 lx5Var;
        e42 e42Var;
        ce4 ce4Var;
        bc1 bc1Var;
        boolean zM6070f;
        Object objM6051Q2;
        boolean zM6070f2;
        List<pe8> list2;
        ArrayList arrayList;
        fe8 fe8Var2;
        Object obj;
        List list3;
        boolean z7;
        fe8 fe8Var3;
        List list4;
        boolean z8;
        boolean zM6070f3;
        Object objM6051Q3;
        ef5 ef5Var;
        boolean z9;
        boolean zM6074h;
        Object objM6051Q4;
        C0765ul c0765ul;
        lb5 lb5Var;
        boolean zM6074h2;
        Object objM6051Q5;
        boolean z10;
        ob5 ob5VarM6765r;
        int i4;
        k93Var.m6067d0(143626619);
        int i5 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var.m6070f(list) : k93Var.m6074h(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i5 |= k93Var.m6072g(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (k93Var.m6074h(bh1Var)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 |= i4;
            }
            if ((i5 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i5 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                i3 = i5 & 14;
                if (i3 != 4 || ((i5 & 8) != 0 && k93Var.m6070f(list))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objM6051Q = k93Var.m6051Q();
                Object obj2 = ti1.f33974a;
                if (z6 || objM6051Q == obj2) {
                    objM6051Q = new fe8();
                    k93Var.m6083l0(objM6051Q);
                }
                fe8Var = (fe8) objM6051Q;
                str = (String) xb1.m12060k0(list);
                if (str != null || z5) {
                    str = null;
                }
                g80Var = (g80) fe8Var.get(0);
                if (g80Var != null) {
                    lx5Var = g80Var.f10690a;
                } else {
                    lx5Var = null;
                }
                e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                if (str != null) {
                    bc1Var = (bc1) f11441c.get(str);
                } else {
                    bc1Var = null;
                }
                Object[] objArr = {str, lx5Var, e42Var, ce4Var};
                zM6070f = k93Var.m6070f(str) | k93Var.m6074h(lx5Var) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
                objM6051Q2 = k93Var.m6051Q();
                if (zM6070f || objM6051Q2 == obj2) {
                    Object c0879xo = new C0879xo(str, lx5Var, e42Var, ce4Var, null);
                    k93Var.m6083l0(c0879xo);
                    objM6051Q2 = c0879xo;
                }
                ni0.m7562n(objArr, (m83) objM6051Q2, k93Var);
                zM6070f2 = k93Var.m6070f(bc1Var);
                Object objM6051Q6 = k93Var.m6051Q();
                if (!zM6070f2 || objM6051Q6 == obj2) {
                    list2 = f11440b;
                    if (bc1Var == null) {
                        arrayList = list2;
                    } else {
                        arrayList = new ArrayList(yb1.m12566V(list2, 10));
                        for (pe8 pe8Var : list2) {
                            arrayList.add(pe8.m8410a(pe8Var, jo7.m5779B(pe8Var.f27200a, bc1Var.f2457a, 0.25f), 0.0f, 30));
                            fe8Var = fe8Var;
                        }
                    }
                    fe8Var2 = fe8Var;
                    k93Var.m6083l0(arrayList);
                    obj = arrayList;
                } else {
                    fe8Var2 = fe8Var;
                    obj = objM6051Q6;
                }
                list3 = (List) obj;
                if (fe8Var2.size() == list.size()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z5 || !z7) {
                    fe8Var3 = fe8Var2;
                    list4 = wn2.f38991i;
                } else {
                    s04 s04VarM13045x = zl5.m13045x(list);
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(s04VarM13045x, 10));
                    Iterator it = s04VarM13045x.iterator();
                    while (((r04) it).f29677k) {
                        fe8 fe8Var4 = fe8Var2;
                        g80 g80Var2 = (g80) fe8Var4.get(Integer.valueOf(((l04) it).nextInt()));
                        oq3 oq3Var = g80Var2 != null ? g80Var2.f10691b.f39005a : null;
                        arrayList2.add(oq3Var instanceof sx0 ? (sx0) oq3Var : null);
                        fe8Var2 = fe8Var4;
                    }
                    fe8Var3 = fe8Var2;
                    list4 = arrayList2;
                }
                if (i3 != 4 || ((i5 & 8) != 0 && k93Var.m6070f(list))) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zM6070f3 = z8 | k93Var.m6070f(list4);
                objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q3 == obj2) {
                    objM6051Q3 = i15.m4847q(null);
                    k93Var.m6083l0(objM6051Q3);
                }
                ef5Var = (ef5) objM6051Q3;
                boolean zM6070f4 = k93Var.m6070f(ef5Var);
                if (i3 != 4 || ((i5 & 8) != 0 && k93Var.m6074h(list))) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zM6074h = zM6070f4 | z9 | k93Var.m6074h(list4);
                objM6051Q4 = k93Var.m6051Q();
                if (zM6074h || objM6051Q4 == obj2) {
                    objM6051Q4 = new C0314ie(ef5Var, list, list4, (nn1) null);
                    k93Var.m6083l0(objM6051Q4);
                }
                ni0.m7558l(list, list4, (m83) objM6051Q4, k93Var);
                c0765ul = (C0765ul) ef5Var.getValue();
                lb5Var = lb5.f19503i;
                if (!z5) {
                    k93Var.m6065c0(586287830);
                    k93Var.m6090p(false);
                    ob5VarM6765r = ld0.m6765r(k15.m5965v(lb5Var, f11439a, list3, null, 12), new x50((byte) 14));
                } else if (c0765ul == null) {
                    k93Var.m6065c0(586289864);
                    k93Var.m6090p(false);
                    ob5VarM6765r = k15.m5965v(lb5Var, f11439a, f11440b, null, 12);
                } else {
                    k93Var.m6065c0(586292275);
                    zM6074h2 = k93Var.m6074h(c0765ul);
                    objM6051Q5 = k93Var.m6051Q();
                    if (!zM6074h2 || objM6051Q5 == obj2) {
                        z10 = false;
                        objM6051Q5 = new el0(c0765ul, (byte) 0);
                        k93Var.m6083l0(objM6051Q5);
                    } else {
                        z10 = false;
                    }
                    ob5VarM6765r = ld0.m6765r(lb5Var, (y73) objM6051Q5);
                    k93Var.m6090p(z10);
                }
                C0863x8.m11953b(e72.m2815i(ob5Var).mo6714D(ob5VarM6765r), null, e72.m2831y(-10699163, new v20(list, bh1Var, z7, fe8Var3), k93Var), k93Var, 3072, 6);
                z4 = z5;
            } else {
                k93Var.m6056W();
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new fl0(list, ob5Var, z4, bh1Var, i, i2);
            }
        }
        i5 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (k93Var.m6074h(bh1Var)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i5 |= i4;
        }
        if ((i5 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i5 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            i3 = i5 & 14;
            if (i3 != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            objM6051Q = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            if (z6) {
                objM6051Q = new fe8();
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new fe8();
                k93Var.m6083l0(objM6051Q);
            }
            fe8Var = (fe8) objM6051Q;
            str = (String) xb1.m12060k0(list);
            if (str != null) {
                str = null;
            } else {
                str = null;
            }
            g80Var = (g80) fe8Var.get(0);
            if (g80Var != null) {
                lx5Var = g80Var.f10690a;
            } else {
                lx5Var = null;
            }
            e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            if (str != null) {
                bc1Var = (bc1) f11441c.get(str);
            } else {
                bc1Var = null;
            }
            Object[] objArr2 = {str, lx5Var, e42Var, ce4Var};
            zM6070f = k93Var.m6070f(str) | k93Var.m6074h(lx5Var) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
            objM6051Q2 = k93Var.m6051Q();
            if (zM6070f) {
                Object c0879xo2 = new C0879xo(str, lx5Var, e42Var, ce4Var, null);
                k93Var.m6083l0(c0879xo2);
                objM6051Q2 = c0879xo2;
            } else {
                Object c0879xo3 = new C0879xo(str, lx5Var, e42Var, ce4Var, null);
                k93Var.m6083l0(c0879xo3);
                objM6051Q2 = c0879xo3;
            }
            ni0.m7562n(objArr2, (m83) objM6051Q2, k93Var);
            zM6070f2 = k93Var.m6070f(bc1Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f2) {
                list2 = f11440b;
                if (bc1Var == null) {
                    arrayList = list2;
                } else {
                    arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    while (r0.hasNext()) {
                        arrayList.add(pe8.m8410a(pe8Var, jo7.m5779B(pe8Var.f27200a, bc1Var.f2457a, 0.25f), 0.0f, 30));
                        fe8Var = fe8Var;
                    }
                }
                fe8Var2 = fe8Var;
                k93Var.m6083l0(arrayList);
                obj = arrayList;
            } else {
                list2 = f11440b;
                if (bc1Var == null) {
                    arrayList = list2;
                } else {
                    arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    while (r0.hasNext()) {
                        arrayList.add(pe8.m8410a(pe8Var, jo7.m5779B(pe8Var.f27200a, bc1Var.f2457a, 0.25f), 0.0f, 30));
                        fe8Var = fe8Var;
                    }
                }
                fe8Var2 = fe8Var;
                k93Var.m6083l0(arrayList);
                obj = arrayList;
            }
            list3 = (List) obj;
            if (fe8Var2.size() == list.size()) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z5) {
                fe8Var3 = fe8Var2;
                list4 = wn2.f38991i;
            } else {
                fe8Var3 = fe8Var2;
                list4 = wn2.f38991i;
            }
            if (i3 != 4) {
                z8 = true;
            } else {
                z8 = true;
            }
            zM6070f3 = z8 | k93Var.m6070f(list4);
            objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5Var = (ef5) objM6051Q3;
            boolean zM6070f5 = k93Var.m6070f(ef5Var);
            if (i3 != 4) {
                z9 = true;
            } else {
                z9 = true;
            }
            zM6074h = zM6070f5 | z9 | k93Var.m6074h(list4);
            objM6051Q4 = k93Var.m6051Q();
            if (zM6074h) {
                objM6051Q4 = new C0314ie(ef5Var, list, list4, (nn1) null);
                k93Var.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new C0314ie(ef5Var, list, list4, (nn1) null);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7558l(list, list4, (m83) objM6051Q4, k93Var);
            c0765ul = (C0765ul) ef5Var.getValue();
            lb5Var = lb5.f19503i;
            if (!z5) {
                k93Var.m6065c0(586287830);
                k93Var.m6090p(false);
                ob5VarM6765r = ld0.m6765r(k15.m5965v(lb5Var, f11439a, list3, null, 12), new x50((byte) 14));
            } else if (c0765ul == null) {
                k93Var.m6065c0(586289864);
                k93Var.m6090p(false);
                ob5VarM6765r = k15.m5965v(lb5Var, f11439a, f11440b, null, 12);
            } else {
                k93Var.m6065c0(586292275);
                zM6074h2 = k93Var.m6074h(c0765ul);
                objM6051Q5 = k93Var.m6051Q();
                if (zM6074h2) {
                    z10 = false;
                    objM6051Q5 = new el0(c0765ul, (byte) 0);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    z10 = false;
                    objM6051Q5 = new el0(c0765ul, (byte) 0);
                    k93Var.m6083l0(objM6051Q5);
                }
                ob5VarM6765r = ld0.m6765r(lb5Var, (y73) objM6051Q5);
                k93Var.m6090p(z10);
            }
            C0863x8.m11953b(e72.m2815i(ob5Var).mo6714D(ob5VarM6765r), null, e72.m2831y(-10699163, new v20(list, bh1Var, z7, fe8Var3), k93Var), k93Var, 3072, 6);
            z4 = z5;
        } else {
            k93Var.m6056W();
            z4 = z2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fl0(list, ob5Var, z4, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4138c(List list, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1984456472);
        int i2 = (k93Var.m6070f(list) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                List listM12033M0 = xb1.m12033M0(list, 3);
                objM6051Q = listM12033M0.size() == 2 ? xb1.m12074y0(listM12033M0, listM12033M0.get(1)) : listM12033M0;
                k93Var.m6083l0(objM6051Q);
            }
            final List list2 = (List) objM6051Q;
            m4137b(list2, ob5Var, true, e72.m2831y(-1078414419, new p83() { // from class: bl0
                @Override // p000.p83
                /* JADX INFO: renamed from: p */
                public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    wz0 wz0Var = (wz0) obj;
                    float fFloatValue = ((Float) obj2).floatValue();
                    m83 m83Var = (m83) obj3;
                    k93 k93Var2 = (k93) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    wz0Var.getClass();
                    m83Var.getClass();
                    int i3 = (iIntValue & 6) == 0 ? (k93Var2.m6070f(wz0Var) ? 4 : 2) | iIntValue : iIntValue;
                    if ((iIntValue & 48) == 0) {
                        i3 |= k93Var2.m6064c(fFloatValue) ? 32 : 16;
                    }
                    int i4 = 256;
                    if ((iIntValue & 384) == 0) {
                        i3 |= k93Var2.m6074h(m83Var) ? 256 : 128;
                    }
                    int i5 = i3;
                    boolean z2 = false;
                    if (k93Var2.m6053T(i5 & 1, (i5 & 1171) != 1170)) {
                        for (vl0 vl0Var : gl0.f11442d) {
                            k93Var2.m6065c0(-688481070);
                            byte b = vl0Var.f37233a;
                            float f = vl0Var.f37234b;
                            float f2 = vl0Var.f37235c;
                            float f3 = vl0Var.f37236d;
                            float f4 = vl0Var.f37237e;
                            String str = (String) xb1.m12061l0(b, list2);
                            if (str == null) {
                                k93Var2.m6090p(z2);
                            } else {
                                int i6 = ((i5 & 896) == i4 ? 1 : z2 ? 1 : 0) | (k93Var2.m6066d(b) ? 1 : 0);
                                Object objM6051Q2 = k93Var2.m6051Q();
                                if (i6 != 0 || objM6051Q2 == ti1.f33974a) {
                                    objM6051Q2 = new dl0(m83Var, b, z2 ? (byte) 1 : (byte) 0);
                                    k93Var2.m6083l0(objM6051Q2);
                                }
                                boolean z3 = z2 ? 1 : 0;
                                gl0.m4136a(wz0Var, str, f, f2, f3, f4, fFloatValue, 640, (y73) objM6051Q2, k93Var2, (i5 & 14) | 12582912 | ((i5 << 15) & 3670016), 0);
                                k93Var2.m6090p(z3);
                                z2 = z3 ? 1 : 0;
                                i4 = 256;
                            }
                        }
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, (i2 & 112) | 3456, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new cl0(list, ob5Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4139d(final String str, final List list, final ob5 ob5Var, k93 k93Var, final int i) {
        List list2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        k93Var.m6067d0(1248271095);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(list) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM5819z = jo7.m5819z(ob5Var, 0.39f, 1.0f, true);
            if (str == null || nl8.m7654p0(str)) {
                boolean z = false;
                list2 = list;
                k93Var.m6065c0(1417925675);
                k93Var.m6090p(false);
                if ((i2 & 112) == 32) {
                    z = true;
                }
                Object objM6051Q = k93Var.m6051Q();
                if (z || objM6051Q == ti1.f33974a) {
                    objM6051Q = xb1.m12033M0(list2, 2);
                    k93Var.m6083l0(objM6051Q);
                }
                List list3 = (List) objM6051Q;
                final String str2 = (String) xb1.m12060k0(list3);
                final String str3 = (String) xb1.m12061l0(1, list3);
                m4137b(list3, ob5VarM5819z, false, e72.m2831y(-78143300, new p83() { // from class: al0
                    @Override // p000.p83
                    /* JADX INFO: renamed from: p */
                    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        int i3;
                        boolean z2;
                        wz0 wz0Var = (wz0) obj;
                        float fFloatValue = ((Float) obj2).floatValue();
                        m83 m83Var2 = (m83) obj3;
                        k93 k93Var2 = (k93) obj4;
                        int iIntValue = ((Integer) obj5).intValue();
                        wz0Var.getClass();
                        m83Var2.getClass();
                        if ((iIntValue & 6) == 0) {
                            i3 = (k93Var2.m6070f(wz0Var) ? 4 : 2) | iIntValue;
                        } else {
                            i3 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i3 |= k93Var2.m6064c(fFloatValue) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i3 |= k93Var2.m6074h(m83Var2) ? 256 : 128;
                        }
                        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                            String str4 = str2;
                            if (str4 != null) {
                                k93Var2.m6065c0(-94706147);
                                float f = fFloatValue * 0.34f;
                                String str5 = str3;
                                C0769up c0769up = ti1.f33974a;
                                if (str5 == null) {
                                    k93Var2.m6065c0(-94648301);
                                    boolean z3 = (i3 & 896) == 256;
                                    Object objM6051Q2 = k93Var2.m6051Q();
                                    if (z3 || objM6051Q2 == c0769up) {
                                        objM6051Q2 = new yk0(m83Var2, (byte) 0);
                                        k93Var2.m6083l0(objM6051Q2);
                                    }
                                    z2 = false;
                                    gl0.m4136a(wz0Var, str4, 0.74f, 0.53f, 0.22f, 9.0f, f, 0, (y73) objM6051Q2, k93Var2, (i3 & 14) | 224640, 64);
                                    k93Var2.m6090p(false);
                                } else {
                                    k93Var2.m6065c0(-94426806);
                                    int i4 = i3 & 896;
                                    boolean z4 = i4 == 256;
                                    Object objM6051Q3 = k93Var2.m6051Q();
                                    if (z4 || objM6051Q3 == c0769up) {
                                        objM6051Q3 = new yk0(m83Var2, (byte) 1);
                                        k93Var2.m6083l0(objM6051Q3);
                                    }
                                    int i5 = i3 & 14;
                                    gl0.m4136a(wz0Var, str5, 0.61f, 0.205f, 0.28f, -10.0f, f, 0, (y73) objM6051Q3, k93Var2, i5 | 28032, 64);
                                    boolean z5 = i4 == 256;
                                    Object objM6051Q4 = k93Var2.m6051Q();
                                    if (z5 || objM6051Q4 == c0769up) {
                                        objM6051Q4 = new yk0(m83Var2, (byte) 2);
                                        k93Var2.m6083l0(objM6051Q4);
                                    }
                                    gl0.m4136a(wz0Var, str4, 0.64f, 0.79f, 0.12f, 10.0f, f, 0, (y73) objM6051Q4, k93Var2, i5 | 224640, 64);
                                    z2 = false;
                                    k93Var2.m6090p(false);
                                }
                                k93Var2.m6090p(z2);
                            } else {
                                k93Var2.m6065c0(-94020954);
                                k93Var2.m6090p(false);
                            }
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 3072, 4);
            } else {
                k93Var.m6065c0(1417586442);
                ob5 ob5VarM6765r = ld0.m6765r(k15.m5965v(ob5VarM5819z, f11439a, f11440b, null, 12), new x50((byte) 14));
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6765r);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                l14.m6457d(str, null, uz0.f36301a.mo10593a(lb5.f19503i), null, null, null, tm1.f34371a, 0.64f, null, 0, false, null, k93Var, (i2 & 14) | 113246256, 0, 7800);
                k93Var.m6090p(true);
                k93Var.m6090p(false);
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                m83Var = new m83(str, list, ob5Var, i, b) { // from class: xk0

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ byte f40503i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ String f40504j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ List f40505k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ ob5 f40506l;

                    {
                        this.f40503i = b;
                    }

                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = this.f40503i;
                        dc9 dc9Var = dc9.f5870a;
                        ob5 ob5Var2 = this.f40506l;
                        List list4 = this.f40505k;
                        String str4 = this.f40504j;
                        k93 k93Var2 = (k93) obj;
                        ((Integer) obj2).getClass();
                        switch (b2) {
                            case 0:
                                gl0.m4139d(str4, list4, ob5Var2, k93Var2, i15.m4828F(385));
                                break;
                            default:
                                gl0.m4139d(str4, list4, ob5Var2, k93Var2, i15.m4828F(385));
                                break;
                        }
                        return dc9Var;
                    }
                };
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        list2 = list;
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            final List list4 = list2;
            m83Var = new m83(str, list4, ob5Var, i, b2) { // from class: xk0

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f40503i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f40504j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ List f40505k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ob5 f40506l;

                {
                    this.f40503i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f40503i;
                    dc9 dc9Var = dc9.f5870a;
                    ob5 ob5Var2 = this.f40506l;
                    List list5 = this.f40505k;
                    String str4 = this.f40504j;
                    k93 k93Var2 = (k93) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            gl0.m4139d(str4, list5, ob5Var2, k93Var2, i15.m4828F(385));
                            break;
                        default:
                            gl0.m4139d(str4, list5, ob5Var2, k93Var2, i15.m4828F(385));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4140e(C0951zm c0951zm, long j, float f, float f2, double d) {
        int i = 0;
        while (i < 7) {
            double d2 = i;
            double d3 = 0.25d;
            double d4 = (0.13d * d2) + 0.25d;
            int i2 = 0;
            while (i2 < 72) {
                double d5 = ((double) i2) * 0.08726646259971647d;
                double dSin = (Math.sin((2.0d * d5) + d) * 0.32d) + d5;
                double dCos = (Math.cos((d5 * 5.0d) - d) * 0.12d) + (Math.sin((0.1d * d2) + (3.0d * d5) + d) * d3) + 1.0d;
                int i3 = i;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + ((float) (((double) f) * d4 * dCos * Math.cos(dSin)));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + ((float) (Math.sin(dSin) * ((double) f2) * d4 * dCos));
                if (i2 == 0) {
                    c0951zm.m13056h(fIntBitsToFloat, fIntBitsToFloat2);
                } else {
                    c0951zm.m13055g(fIntBitsToFloat, fIntBitsToFloat2);
                }
                i2++;
                i = i3;
                d3 = 0.25d;
            }
            c0951zm.m13052d();
            i++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final br3 m4141f(int i, Context context, String str) {
        context.getClass();
        str.getClass();
        yq3 yq3VarM1310a = br3.m1310a(C0863x8.m11977x(context, str));
        yq3VarM1310a.f42237o = new mf7(du4.m2546f(i, i));
        yq3VarM1310a.f42238p = dx7.f6866j;
        yq3VarM1310a.f42239q = i == 640 ? tu6.f34696j : tu6.f34695i;
        String strValueOf = String.valueOf(i);
        if (strValueOf != null) {
            yq3VarM1310a.m12710c().put("badgeCatalogArtworkSize", strValueOf);
        } else {
            yq3VarM1310a.m12710c().remove("badgeCatalogArtworkSize");
        }
        C0826w8 c0826w8 = dr3.f6558a;
        er3.m3149a(yq3VarM1310a, 0);
        return yq3VarM1310a.m12708a();
    }
}
