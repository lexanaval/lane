package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk4 {

    /* JADX INFO: renamed from: a */
    public static final long f30679a = jo7.m5801h(4287795858L);

    /* JADX INFO: renamed from: b */
    public static final long f30680b = jo7.m5801h(4294932346L);

    /* JADX INFO: renamed from: c */
    public static final long f30681c = bc1.m1005c(0.065f, bc1.f2451e);

    /* JADX INFO: renamed from: d */
    public static final List f30682d = zl5.m13004D(new pe8(jo7.m5801h(4281874488L), 4539628427565386957L, 1.8f, 1.0f, 0.34f));

    /* JADX INFO: renamed from: a */
    public static final void m9310a(sk4 sk4Var, boolean z, w73 w73Var, y73 y73Var, w73 w73Var2, k93 k93Var, int i) {
        sk4 sk4Var2;
        boolean z2;
        w73 w73Var3;
        y73 y73Var2;
        w73 w73Var4;
        k93 k93Var2;
        w73Var.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(1073464504);
        int i2 = (k93Var.m6070f(sk4Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            sk4Var2 = sk4Var;
            z2 = z;
            w73Var3 = w73Var;
            y73Var2 = y73Var;
            w73Var4 = w73Var2;
            k93Var2 = k93Var;
            C0863x8.m11953b(ob8.m7960d(lb5.f19503i, 1.0f), null, e72.m2831y(-961149406, new dk2((byte) 3, (Object) sk4Var2, (Object) w73Var4, (Object) w73Var3, (Object) y73Var2, z2), k93Var), k93Var2, 3078, 6);
        } else {
            sk4Var2 = sk4Var;
            z2 = z;
            w73Var3 = w73Var;
            y73Var2 = y73Var;
            w73Var4 = w73Var2;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gg3(sk4Var2, z2, w73Var3, y73Var2, w73Var4, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r49v0, types: [k93] */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: b */
    public static final void m9311b(sk4 sk4Var, String str, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        ?? r7;
        String strM2880a;
        Object obj;
        w73 w73Var;
        int i2;
        Object obj2;
        int i3;
        w73 w73Var2;
        int i4;
        boolean z;
        w73 w73Var3;
        boolean z2;
        k93Var.m6067d0(1444121101);
        int i5 = i | (k93Var.m6070f(sk4Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024);
        if (k93Var.m6053T(i5 & 1, (i5 & 1171) != 1170)) {
            ob5 ob5VarM7530Q = ni0.m7530Q(ld0.m6747Q(k15.m5965v(e72.m2814h(ob5Var, ot7.m8136b(24.0f)), jo7.m5801h(4279045389L), f30682d, null, 12), ld0.m6740H(k93Var), false, 14), 10.0f, 12.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            um4 um4Var = sk4Var.f32491a;
            w73 w73Var4 = sk4Var.f32493c;
            if (um4Var.f35880f == null) {
                k93Var.m6065c0(1532751637);
                r7 = 0;
                strM2880a = ec4.m2880a((dl8) kk8.f18164T.getValue(), new Object[0], k93Var);
            } else {
                r7 = 0;
                k93Var.m6065c0(1532752919);
                strM2880a = ec4.m2880a((dl8) gj8.f11274l.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(r7);
            lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35443B.getValue(), k93Var, r7);
            int i6 = i5 & 896;
            int i7 = (i6 == 256 ? 1 : r7) | ((i5 & 14) != 4 ? r7 : 1);
            Object objM6051Q = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            if (i7 != 0 || objM6051Q == obj3) {
                objM6051Q = new nt3(y73Var, sk4Var, (byte) 14);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var5 = (w73) objM6051Q;
            ?? r9 = um4Var.f35880f != null ? 1 : r7;
            eu7 eu7Var = eu7.f8415a;
            m9314e(strM2880a, null, lx5VarM4698b, w73Var5, r9, eu7Var.mo2574b(lb5Var, 1.0f, true), k93Var, 512, 2);
            String strM2880a2 = ec4.m2880a((dl8) cj8.f4506y.getValue(), new Object[0], k93Var);
            pr3 pr3VarM8125e = jt4.f16763c;
            if (pr3VarM8125e == null) {
                or3 or3Var = new or3("AutoMirrored.Outlined.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                int i8 = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(22.0f, 6.0f);
                vk1Var.m11048B(-5.0f);
                vk1Var.m11061O(8.18f);
                vk1Var.m11065x(16.69f, 14.07f, 16.35f, 14.0f, 16.0f, 14.0f);
                vk1Var.m11066y(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                vk1Var.m11056J(1.34f, 3.0f, 3.0f, 3.0f);
                vk1Var.m11056J(3.0f, -1.34f, 3.0f, -3.0f);
                vk1Var.m11060N(8.0f);
                vk1Var.m11048B(3.0f);
                vk1Var.m11060N(6.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(15.0f, 6.0f);
                vk1Var.m11047A(3.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11048B(12.0f);
                vk1Var.m11060N(6.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(15.0f, 10.0f);
                vk1Var.m11047A(3.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11048B(12.0f);
                vk1Var.m11060N(10.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(11.0f, 14.0f);
                vk1Var.m11047A(3.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11048B(8.0f);
                vk1Var.m11060N(14.0f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3VarM8125e = or3Var.m8125e();
                jt4.f16763c = pr3VarM8125e;
            }
            vp1 vp1Var = sk4Var.f32497g;
            w73 w73Var6 = null;
            if (vp1Var == null) {
                k93Var.m6065c0(271184392);
                i2 = 0;
                k93Var.m6090p(false);
                w73Var = null;
                obj = obj3;
            } else {
                k93Var.m6065c0(271184393);
                boolean zM6070f = (i6 == 256) | k93Var.m6070f(vp1Var);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f) {
                    obj = obj3;
                } else {
                    obj = obj3;
                    if (objM6051Q2 == obj) {
                    }
                    w73Var = (w73) objM6051Q2;
                    i2 = 0;
                    k93Var.m6090p(false);
                }
                objM6051Q2 = new nt3(y73Var, vp1Var, (byte) 15);
                k93Var.m6083l0(objM6051Q2);
                w73Var = (w73) objM6051Q2;
                i2 = 0;
                k93Var.m6090p(false);
            }
            Object obj4 = obj;
            m9314e(strM2880a2, pr3VarM8125e, null, w73Var, false, eu7Var.mo2574b(lb5Var, 1.0f, true), k93Var, 0, 20);
            m9314e(ec4.m2880a((dl8) tj8.f34130d0.getValue(), new Object[i2], k93Var), ds7.m2463E(), null, null, false, eu7Var.mo2574b(lb5Var, 1.0f, true), k93Var, 3072, 20);
            k93Var.m6090p(true);
            m9313d(0, k93Var);
            int iOrdinal = um4Var.f35875a.ordinal();
            char c = '\f';
            if (iOrdinal == 0) {
                obj2 = obj4;
                k93Var.m6065c0(-675966992);
                String strM2880a3 = ec4.m2880a((dl8) bk8.f2873l.getValue(), new Object[0], k93Var);
                pr3 pr3VarM12279n = xo4.m12279n();
                k93Var.m6065c0(520047621);
                boolean zM6070f2 = (i6 == 256) | k93Var.m6070f(w73Var4);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q3 == obj2) {
                    objM6051Q3 = new mk4(y73Var, w73Var4, (byte) 1);
                    k93Var.m6083l0(objM6051Q3);
                }
                i3 = 0;
                k93Var.m6090p(false);
                m9312c(strM2880a3, pr3VarM12279n, (w73) objM6051Q3, false, false, null, k93Var, 0, 56);
                k93Var.m6090p(false);
            } else if (iOrdinal == 1) {
                k93Var.m6065c0(-675977450);
                String strM2880a4 = ec4.m2880a((dl8) bk8.f2871k.getValue(), new Object[0], k93Var);
                pr3 pr3VarM3344l = f95.m3344l();
                k93Var.m6065c0(519709349);
                boolean zM6070f3 = (i6 == 256) | k93Var.m6070f(w73Var4);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q4 == obj4) {
                    z = false;
                    objM6051Q4 = new mk4(y73Var, w73Var4, (byte) 0);
                    k93Var.m6083l0(objM6051Q4);
                } else {
                    z = false;
                }
                k93Var.m6090p(z);
                String str2 = um4Var.f35878d;
                obj2 = obj4;
                m9312c(strM2880a4, pr3VarM3344l, (w73) objM6051Q4, false, false, str2, k93Var, 0, 24);
                k93Var.m6090p(z);
                i3 = z;
            } else {
                if (iOrdinal != 2) {
                    throw tc5.m10163f(-676000958, k93Var, false);
                }
                k93Var.m6065c0(518848882);
                String strM2880a5 = ec4.m2880a((dl8) bk8.f2877n.getValue(), new Object[0], k93Var);
                pr3 pr3VarM2465G = ds7.m2465G();
                k93Var.m6065c0(519032805);
                boolean zM6070f4 = (i6 == 256) | k93Var.m6070f(w73Var4);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q5 == obj4) {
                    objM6051Q5 = new mk4(y73Var, w73Var4, (byte) 2);
                    k93Var.m6083l0(objM6051Q5);
                }
                w73 w73Var7 = (w73) objM6051Q5;
                k93Var.m6090p(false);
                obj2 = obj4;
                m9312c(strM2880a5, pr3VarM2465G, w73Var7, false, true, null, k93Var, 24576, 40);
                String strM2880a6 = ec4.m2880a((dl8) bk8.f2871k.getValue(), new Object[0], k93Var);
                pr3 pr3VarM3344l2 = f95.m3344l();
                C0656rn c0656rn = sk4Var.f32494d;
                if (c0656rn == null) {
                    k93Var.m6065c0(519335364);
                    k93Var.m6090p(false);
                    z2 = false;
                    w73Var3 = null;
                } else {
                    k93Var.m6065c0(519335365);
                    boolean zM6070f5 = (i6 == 256) | k93Var.m6070f(c0656rn);
                    Object objM6051Q6 = k93Var.m6051Q();
                    if (zM6070f5 || objM6051Q6 == obj2) {
                        objM6051Q6 = new nt3(y73Var, c0656rn, (byte) 11);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    w73Var3 = (w73) objM6051Q6;
                    z2 = false;
                    k93Var.m6090p(false);
                }
                boolean z4 = z2;
                m9312c(strM2880a6, pr3VarM3344l2, w73Var3, true, false, str, k93Var, ((i5 << 12) & 458752) | 3072, 16);
                k93Var.m6090p(z4);
                i3 = z4;
            }
            m9313d(i3, k93Var);
            m9312c(ec4.m2880a((dl8) cj8.f4504x.getValue(), new Object[i3], k93Var), xo4.m12279n(), null, false, false, null, k93Var, 384, 56);
            String strM2880a7 = ec4.m2880a((dl8) ok8.f25737I0.getValue(), new Object[0], k93Var);
            pr3 pr3VarM1999F = cp4.m1999F();
            C0656rn c0656rn2 = sk4Var.f32499i;
            if (c0656rn2 == null) {
                k93Var.m6065c0(520369028);
                k93Var.m6090p(false);
                i4 = 0;
                w73Var2 = null;
            } else {
                k93Var.m6065c0(520369029);
                boolean zM6070f6 = (i6 == 256) | k93Var.m6070f(c0656rn2);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6070f6 || objM6051Q7 == obj2) {
                    objM6051Q7 = new nt3(y73Var, c0656rn2, c);
                    k93Var.m6083l0(objM6051Q7);
                }
                w73Var2 = (w73) objM6051Q7;
                i4 = 0;
                k93Var.m6090p(false);
            }
            m9312c(strM2880a7, pr3VarM1999F, w73Var2, false, false, null, k93Var, 0, 56);
            m9313d(i4, k93Var);
            String strM2880a8 = ec4.m2880a((dl8) ok8.f25783i.getValue(), new Object[i4], k93Var);
            pr3 pr3VarM2820n = e72.m2820n();
            hm4 hm4Var = sk4Var.f32498h;
            if (hm4Var == null) {
                k93Var.m6065c0(520625956);
                k93Var.m6090p(i4);
            } else {
                k93Var.m6065c0(520625957);
                boolean zM6070f7 = (i6 == 256) | k93Var.m6070f(hm4Var);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6070f7 || objM6051Q8 == obj2) {
                    objM6051Q8 = new nt3(y73Var, hm4Var, (byte) 13);
                    k93Var.m6083l0(objM6051Q8);
                }
                w73Var6 = (w73) objM6051Q8;
                k93Var.m6090p(false);
            }
            m9312c(strM2880a8, pr3VarM2820n, w73Var6, true, false, null, k93Var, 3072, 48);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) sk4Var, str, (i83) y73Var, (Object) ob5Var, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0179  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:110:0x025f  */
    /* JADX WARN: Code duplicated, block: B:113:0x026b  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0105  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0153  */
    /* JADX WARN: Code duplicated, block: B:97:0x0157  */
    /* JADX INFO: renamed from: c */
    public static final void m9312c(final String str, final pr3 pr3Var, final w73 w73Var, boolean z, boolean z2, String str2, k93 k93Var, final int i, final int i2) {
        int i3;
        pr3 pr3Var2;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        String str3;
        int i7;
        boolean z5;
        final boolean z6;
        final boolean z7;
        final String str4;
        hj7 hj7VarM6095u;
        boolean z8;
        boolean z9;
        String str5;
        long jM1005c;
        long j;
        lb5 lb5Var;
        boolean z10;
        boolean z11;
        Object objM6051Q;
        boolean z12;
        dc4 dc4Var;
        int i8;
        boolean z13;
        String str6;
        long j2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1463817655);
        if ((i & 6) == 0) {
            i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            pr3Var2 = pr3Var;
            i3 |= k93Var2.m6070f(pr3Var2) ? 32 : 16;
        } else {
            pr3Var2 = pr3Var;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z3 = z;
                i3 |= k93Var2.m6072g(z3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    if (k93Var2.m6072g(z4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        str3 = str2;
                        if (k93Var2.m6070f(str3)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (k93Var2.m6053T(i3 & 1, z5)) {
                        if (i9 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i4 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i6 != 0) {
                            str5 = null;
                        } else {
                            str5 = str3;
                        }
                        jM1005c = f30679a;
                        if (w73Var == null) {
                            jM1005c = bc1.m1005c(0.85f, jM1005c);
                        } else if (z8) {
                            jM1005c = f30680b;
                        } else if (!z9) {
                            jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                        }
                        j = jM1005c;
                        lb5Var = lb5.f19503i;
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                        if (w73Var != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        tr7 tr7Var = new tr7(0);
                        if ((i3 & 896) == 256) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objM6051Q = k93Var2.m6051Q();
                        if (z11 || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0346jb(w73Var, (byte) 15);
                            k93Var2.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob5VarM2814h, 0.0f, z10, str, tr7Var, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        z12 = k93Var2.f17469S;
                        dc4Var = te4.f33812a0;
                        if (z12) {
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
                        if (str5 != null || nl8.m7654p0(str5)) {
                            i8 = 14;
                            k93Var2.m6065c0(-780757828);
                            z13 = true;
                            str6 = str5;
                            j2 = j;
                            lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                            k93Var2.m6090p(false);
                        } else {
                            i8 = 14;
                            k93Var2.m6065c0(-780986856);
                            String str7 = str5;
                            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 20.0f), ot7.f26218a), jo7.m5801h(4280690214L), e65.f7205r);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l2 = k93Var2.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                            qm4.m8774e(str7, ob8.m7960d(lb5Var, 1.0f), false, k93Var2, ((i3 >> 15) & 14) | 3504);
                            k93Var2.m6090p(true);
                            k93Var2.m6090p(false);
                            z13 = true;
                            str6 = str7;
                            j2 = j;
                        }
                        xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                        pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(z13);
                        str4 = str6;
                        z6 = z8;
                        z7 = z9;
                    } else {
                        k93Var2.m6056W();
                        z6 = z3;
                        z7 = z4;
                        str4 = str3;
                    }
                    hj7VarM6095u = k93Var2.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: nk4
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                str3 = str2;
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (k93Var2.m6053T(i3 & 1, z5)) {
                    if (i9 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i6 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    jM1005c = f30679a;
                    if (w73Var == null) {
                        jM1005c = bc1.m1005c(0.85f, jM1005c);
                    } else if (z8) {
                        jM1005c = f30680b;
                    } else if (!z9) {
                        jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                    }
                    j = jM1005c;
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                    if (w73Var != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    tr7 tr7Var2 = new tr7(0);
                    if ((i3 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    if (z11) {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R2 = ni0.m7531R(qp4.m8834C(ob5VarM2814h2, 0.0f, z10, str, tr7Var2, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    z12 = k93Var2.f17469S;
                    dc4Var = te4.f33812a0;
                    if (z12) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var5 = fv7.f10075F;
                    tt4.m10372G(qh1Var5, k93Var2, cu7VarM628a2);
                    qh1 qh1Var6 = fv7.f10074E;
                    tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    qh1 qh1Var7 = fv7.f10076G;
                    tt4.m10372G(qh1Var7, k93Var2, numValueOf2);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var8 = fv7.f10073D;
                    tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P3);
                    if (str5 != null) {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    } else {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    }
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                    pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(z13);
                    str4 = str6;
                    z6 = z8;
                    z7 = z9;
                } else {
                    k93Var2.m6056W();
                    z6 = z3;
                    z7 = z4;
                    str4 = str3;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: nk4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 24576;
            z4 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    str3 = str2;
                    if (k93Var2.m6070f(str3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (k93Var2.m6053T(i3 & 1, z5)) {
                    if (i9 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i6 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    jM1005c = f30679a;
                    if (w73Var == null) {
                        jM1005c = bc1.m1005c(0.85f, jM1005c);
                    } else if (z8) {
                        jM1005c = f30680b;
                    } else if (!z9) {
                        jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                    }
                    j = jM1005c;
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM2814h3 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                    if (w73Var != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    tr7 tr7Var3 = new tr7(0);
                    if ((i3 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    if (z11) {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R3 = ni0.m7531R(qp4.m8834C(ob5VarM2814h3, 0.0f, z10, str, tr7Var3, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                    cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7531R3);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    z12 = k93Var2.f17469S;
                    dc4Var = te4.f33812a0;
                    if (z12) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var9 = fv7.f10075F;
                    tt4.m10372G(qh1Var9, k93Var2, cu7VarM628a3);
                    qh1 qh1Var10 = fv7.f10074E;
                    tt4.m10372G(qh1Var10, k93Var2, n16VarM6082l4);
                    Integer numValueOf3 = Integer.valueOf(iHashCode4);
                    qh1 qh1Var11 = fv7.f10076G;
                    tt4.m10372G(qh1Var11, k93Var2, numValueOf3);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var12 = fv7.f10073D;
                    tt4.m10372G(qh1Var12, k93Var2, ob5VarM11941P4);
                    if (str5 != null) {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    } else {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    }
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                    pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(z13);
                    str4 = str6;
                    z6 = z8;
                    z7 = z9;
                } else {
                    k93Var2.m6056W();
                    z6 = z3;
                    z7 = z4;
                    str4 = str3;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: nk4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 196608;
            str3 = str2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k93Var2.m6053T(i3 & 1, z5)) {
                if (i9 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                jM1005c = f30679a;
                if (w73Var == null) {
                    jM1005c = bc1.m1005c(0.85f, jM1005c);
                } else if (z8) {
                    jM1005c = f30680b;
                } else if (!z9) {
                    jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                }
                j = jM1005c;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM2814h4 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                if (w73Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                tr7 tr7Var4 = new tr7(0);
                if ((i3 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z11) {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R4 = ni0.m7531R(qp4.m8834C(ob5VarM2814h4, 0.0f, z10, str, tr7Var4, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l5 = k93Var2.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7531R4);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z12 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z12) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var13 = fv7.f10075F;
                tt4.m10372G(qh1Var13, k93Var2, cu7VarM628a4);
                qh1 qh1Var14 = fv7.f10074E;
                tt4.m10372G(qh1Var14, k93Var2, n16VarM6082l5);
                Integer numValueOf4 = Integer.valueOf(iHashCode5);
                qh1 qh1Var15 = fv7.f10076G;
                tt4.m10372G(qh1Var15, k93Var2, numValueOf4);
                tt4.m10369D(k93Var2);
                qh1 qh1Var16 = fv7.f10073D;
                tt4.m10372G(qh1Var16, k93Var2, ob5VarM11941P5);
                if (str5 != null) {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                } else {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                }
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                k93Var2 = k93Var;
                k93Var2.m6090p(z13);
                str4 = str6;
                z6 = z8;
                z7 = z9;
            } else {
                k93Var2.m6056W();
                z6 = z3;
                z7 = z4;
                str4 = str3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nk4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z4 = z2;
                if (k93Var2.m6072g(z4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    str3 = str2;
                    if (k93Var2.m6070f(str3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (k93Var2.m6053T(i3 & 1, z5)) {
                    if (i9 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i6 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    jM1005c = f30679a;
                    if (w73Var == null) {
                        jM1005c = bc1.m1005c(0.85f, jM1005c);
                    } else if (z8) {
                        jM1005c = f30680b;
                    } else if (!z9) {
                        jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                    }
                    j = jM1005c;
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM2814h5 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                    if (w73Var != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    tr7 tr7Var5 = new tr7(0);
                    if ((i3 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    if (z11) {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0346jb(w73Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R5 = ni0.m7531R(qp4.m8834C(ob5VarM2814h5, 0.0f, z10, str, tr7Var5, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                    cu7 cu7VarM628a5 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l6 = k93Var2.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM7531R5);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    z12 = k93Var2.f17469S;
                    dc4Var = te4.f33812a0;
                    if (z12) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var17 = fv7.f10075F;
                    tt4.m10372G(qh1Var17, k93Var2, cu7VarM628a5);
                    qh1 qh1Var18 = fv7.f10074E;
                    tt4.m10372G(qh1Var18, k93Var2, n16VarM6082l6);
                    Integer numValueOf5 = Integer.valueOf(iHashCode6);
                    qh1 qh1Var19 = fv7.f10076G;
                    tt4.m10372G(qh1Var19, k93Var2, numValueOf5);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var110 = fv7.f10073D;
                    tt4.m10372G(qh1Var110, k93Var2, ob5VarM11941P6);
                    if (str5 != null) {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    } else {
                        i8 = 14;
                        k93Var2.m6065c0(-780757828);
                        z13 = true;
                        str6 = str5;
                        j2 = j;
                        lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                        k93Var2.m6090p(false);
                    }
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                    pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(z13);
                    str4 = str6;
                    z6 = z8;
                    z7 = z9;
                } else {
                    k93Var2.m6056W();
                    z6 = z3;
                    z7 = z4;
                    str4 = str3;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: nk4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 196608;
            str3 = str2;
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k93Var2.m6053T(i3 & 1, z5)) {
                if (i9 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                jM1005c = f30679a;
                if (w73Var == null) {
                    jM1005c = bc1.m1005c(0.85f, jM1005c);
                } else if (z8) {
                    jM1005c = f30680b;
                } else if (!z9) {
                    jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                }
                j = jM1005c;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM2814h6 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                if (w73Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                tr7 tr7Var6 = new tr7(0);
                if ((i3 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z11) {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R6 = ni0.m7531R(qp4.m8834C(ob5VarM2814h6, 0.0f, z10, str, tr7Var6, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                cu7 cu7VarM628a6 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode7 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l7 = k93Var2.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var2, ob5VarM7531R6);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z12 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z12) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var111 = fv7.f10075F;
                tt4.m10372G(qh1Var111, k93Var2, cu7VarM628a6);
                qh1 qh1Var112 = fv7.f10074E;
                tt4.m10372G(qh1Var112, k93Var2, n16VarM6082l7);
                Integer numValueOf6 = Integer.valueOf(iHashCode7);
                qh1 qh1Var113 = fv7.f10076G;
                tt4.m10372G(qh1Var113, k93Var2, numValueOf6);
                tt4.m10369D(k93Var2);
                qh1 qh1Var114 = fv7.f10073D;
                tt4.m10372G(qh1Var114, k93Var2, ob5VarM11941P7);
                if (str5 != null) {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                } else {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                }
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                k93Var2 = k93Var;
                k93Var2.m6090p(z13);
                str4 = str6;
                z6 = z8;
                z7 = z9;
            } else {
                k93Var2.m6056W();
                z6 = z3;
                z7 = z4;
                str4 = str3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nk4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        z4 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                str3 = str2;
                if (k93Var2.m6070f(str3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k93Var2.m6053T(i3 & 1, z5)) {
                if (i9 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                jM1005c = f30679a;
                if (w73Var == null) {
                    jM1005c = bc1.m1005c(0.85f, jM1005c);
                } else if (z8) {
                    jM1005c = f30680b;
                } else if (!z9) {
                    jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
                }
                j = jM1005c;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM2814h7 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
                if (w73Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                tr7 tr7Var7 = new tr7(0);
                if ((i3 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z11) {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0346jb(w73Var, (byte) 15);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R7 = ni0.m7531R(qp4.m8834C(ob5VarM2814h7, 0.0f, z10, str, tr7Var7, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
                cu7 cu7VarM628a7 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode8 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l8 = k93Var2.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var2, ob5VarM7531R7);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z12 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z12) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var115 = fv7.f10075F;
                tt4.m10372G(qh1Var115, k93Var2, cu7VarM628a7);
                qh1 qh1Var116 = fv7.f10074E;
                tt4.m10372G(qh1Var116, k93Var2, n16VarM6082l8);
                Integer numValueOf7 = Integer.valueOf(iHashCode8);
                qh1 qh1Var117 = fv7.f10076G;
                tt4.m10372G(qh1Var117, k93Var2, numValueOf7);
                tt4.m10369D(k93Var2);
                qh1 qh1Var118 = fv7.f10073D;
                tt4.m10372G(qh1Var118, k93Var2, ob5VarM11941P8);
                if (str5 != null) {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                } else {
                    i8 = 14;
                    k93Var2.m6065c0(-780757828);
                    z13 = true;
                    str6 = str5;
                    j2 = j;
                    lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                    k93Var2.m6090p(false);
                }
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
                k93Var2 = k93Var;
                k93Var2.m6090p(z13);
                str4 = str6;
                z6 = z8;
                z7 = z9;
            } else {
                k93Var2.m6056W();
                z6 = z3;
                z7 = z4;
                str4 = str3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nk4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        str3 = str2;
        if ((74899 & i3) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (k93Var2.m6053T(i3 & 1, z5)) {
            if (i9 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            jM1005c = f30679a;
            if (w73Var == null) {
                jM1005c = bc1.m1005c(0.85f, jM1005c);
            } else if (z8) {
                jM1005c = f30680b;
            } else if (!z9) {
                jM1005c = bc1.m1005c(0.89f, bc1.f2451e);
            }
            j = jM1005c;
            lb5Var = lb5.f19503i;
            ob5 ob5VarM2814h8 = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 44.0f), ot7.m8136b(12.0f));
            if (w73Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            tr7 tr7Var8 = new tr7(0);
            if ((i3 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            objM6051Q = k93Var2.m6051Q();
            if (z11) {
                objM6051Q = new C0346jb(w73Var, (byte) 15);
                k93Var2.m6083l0(objM6051Q);
            } else {
                objM6051Q = new C0346jb(w73Var, (byte) 15);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R8 = ni0.m7531R(qp4.m8834C(ob5VarM2814h8, 0.0f, z10, str, tr7Var8, (w73) objM6051Q, 1), 10.0f, 0.0f, 2);
            cu7 cu7VarM628a8 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode9 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l9 = k93Var2.m6082l();
            ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var2, ob5VarM7531R8);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            z12 = k93Var2.f17469S;
            dc4Var = te4.f33812a0;
            if (z12) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var119 = fv7.f10075F;
            tt4.m10372G(qh1Var119, k93Var2, cu7VarM628a8);
            qh1 qh1Var1110 = fv7.f10074E;
            tt4.m10372G(qh1Var1110, k93Var2, n16VarM6082l9);
            Integer numValueOf8 = Integer.valueOf(iHashCode9);
            qh1 qh1Var1111 = fv7.f10076G;
            tt4.m10372G(qh1Var1111, k93Var2, numValueOf8);
            tt4.m10369D(k93Var2);
            qh1 qh1Var1112 = fv7.f10073D;
            tt4.m10372G(qh1Var1112, k93Var2, ob5VarM11941P9);
            if (str5 != null) {
                i8 = 14;
                k93Var2.m6065c0(-780757828);
                z13 = true;
                str6 = str5;
                j2 = j;
                lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                k93Var2.m6090p(false);
            } else {
                i8 = 14;
                k93Var2.m6065c0(-780757828);
                z13 = true;
                str6 = str5;
                j2 = j;
                lq3.m6935a(pr3Var2, null, ob8.m7970n(lb5Var, 20.0f), j2, k93Var2, ((i3 >> 3) & 14) | 432, 0);
                k93Var2.m6090p(false);
            }
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
            pw8.m8565b(str, null, j2, qu4.m8959o(i8), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24576, 245610);
            k93Var2 = k93Var;
            k93Var2.m6090p(z13);
            str4 = str6;
            z6 = z8;
            z7 = z9;
        } else {
            k93Var2.m6056W();
            z6 = z3;
            z7 = z4;
            str4 = str3;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nk4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rk4.m9312c(str, pr3Var, w73Var, z6, z7, str4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9313d(int i, k93 k93Var) {
        k93Var.m6067d0(-1732729356);
        if (k93Var.m6053T(i & 1, i != 0)) {
            qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ni0.m7530Q(ob8.m7962f(lb5.f19503i, 1.0f), 8.0f, 12.0f), 1.0f), f30681c, e65.f7205r), k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m84(i, (byte) 26);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9314e(String str, pr3 pr3Var, lx5 lx5Var, w73 w73Var, boolean z, ob5 ob5Var, k93 k93Var, int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        pr3 pr3Var2;
        lx5 lx5Var2;
        boolean z3;
        long jM1005c;
        int i6;
        long j;
        boolean z4;
        pr3 pr3Var3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-2115207818);
        int i7 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 = i7 | 48;
        } else {
            i3 = i7 | (k93Var2.m6070f(pr3Var) ? 32 : 16);
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i4 = i3 | 384;
        } else {
            i4 = i3 | ((i & 512) == 0 ? k93Var2.m6070f(lx5Var) : k93Var2.m6074h(lx5Var) ? 256 : 128);
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i5 = i4 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i5 = i4 | (k93Var2.m6072g(z2) ? 16384 : 8192);
        }
        int i11 = i5 | (k93Var2.m6070f(ob5Var) ? 131072 : 65536);
        if (k93Var2.m6053T(i11 & 1, (74899 & i11) != 74898)) {
            pr3 pr3Var4 = i8 != 0 ? null : pr3Var;
            lx5 lx5Var3 = i9 != 0 ? null : lx5Var;
            boolean z5 = i10 != 0 ? false : z2;
            if (w73Var == null) {
                jM1005c = bc1.m1005c(0.52f, f30679a);
            } else {
                jM1005c = z5 ? f30680b : bc1.f2451e;
            }
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob5Var, 82.0f), ot7.m8136b(19.0f)), z5 ? jo7.m5801h(4280555802L) : bc1.f2454h, e65.f7205r);
            boolean z6 = w73Var != null;
            tr7 tr7Var = new tr7(0);
            boolean z7 = (i11 & 7168) == 2048;
            Object objM6051Q = k93Var2.m6051Q();
            if (z7 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0346jb(w73Var, (byte) 16);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2498q = ds7.m2498q(ob5VarM11969p, z6, str, tr7Var, (w73) objM6051Q, 8);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29643d, fv7.f10118w, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z8 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z8) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            boolean z9 = z5;
            if (lx5Var3 != null) {
                k93Var2.m6065c0(2081780277);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 21.0f);
                i6 = i11;
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                pr3 pr3Var5 = pr3Var4;
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7970n);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                j = jM1005c;
                z4 = true;
                lq3.m6936b(lx5Var3, null, ob8.m7970n(lb5Var, 17.0f), j, k93Var2, 440 | ((i6 >> 6) & 14), 0);
                lx5Var2 = lx5Var3;
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
                pr3Var3 = pr3Var5;
            } else {
                i6 = i11;
                pr3 pr3Var6 = pr3Var4;
                lx5Var2 = lx5Var3;
                j = jM1005c;
                z4 = true;
                if (pr3Var6 != null) {
                    k93Var2.m6065c0(2082017551);
                    lq3.m6935a(pr3Var6, null, ob8.m7970n(lb5Var, 21.0f), j, k93Var2, ((i6 >> 3) & 14) | 432, 0);
                    pr3Var3 = pr3Var6;
                    k93Var2.m6090p(false);
                } else {
                    pr3Var3 = pr3Var6;
                    k93Var2.m6065c0(2082107234);
                    k93Var2.m6090p(false);
                }
            }
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f));
            pw8.m8565b(str, null, j, qu4.m8959o(12), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var2, (i6 & 14) | 1597440, 24576, 245546);
            k93Var2 = k93Var2;
            k93Var2.m6090p(z4);
            z3 = z9;
            pr3Var2 = pr3Var3;
        } else {
            k93Var2.m6056W();
            pr3Var2 = pr3Var;
            lx5Var2 = lx5Var;
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ok4(str, pr3Var2, lx5Var2, w73Var, z3, ob5Var, i, i2);
        }
    }
}
