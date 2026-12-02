package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od1 {

    /* JADX INFO: renamed from: a */
    public static final long f25232a = jo7.m5801h(4294948024L);

    /* JADX INFO: renamed from: b */
    public static final long f25233b = jo7.m5801h(4288256409L);

    /* JADX INFO: renamed from: c */
    public static final mt7 f25234c = ot7.m8136b(23.0f);

    /* JADX INFO: renamed from: d */
    public static final List f25235d = zl5.m13005E(new pe8(jo7.m5801h(4287335316L), 4477658895682109440L, 1.1f, 0.85f, 0.38f), new pe8(jo7.m5801h(4287652457L), 4556201675568499917L, 0.75f, 0.8f, 0.13f));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [int] */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX INFO: renamed from: a */
    public static final void m7985a(pd4 pd4Var, boolean z, boolean z2, String str, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, ob5 ob5Var, ng0 ng0Var, k93 k93Var, int i) {
        int i2;
        pd4 pd4Var2;
        k93 k93Var2;
        dc4 dc4Var;
        ?? r7;
        int i3;
        k93 k93Var3;
        String strM2880a;
        pr3 pr3VarM2465G;
        boolean z3;
        k93 k93Var4 = k93Var;
        String str2 = pd4Var.f27142e;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var4.m6067d0(1266866634);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var4.m6070f(pd4Var) : k93Var4.m6074h(pd4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var4.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var4.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var4.m6070f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var4.m6074h(w73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var4.m6074h(w73Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var4.m6074h(w73Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var4.m6074h(w73Var4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= k93Var4.m6070f(ob5Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= (1073741824 & i) == 0 ? k93Var4.m6070f(ng0Var) : k93Var4.m6074h(ng0Var) ? 536870912 : 268435456;
        }
        int i4 = i2;
        if (k93Var4.m6053T(i4 & 1, (i4 & 306783379) != 306783378)) {
            k93Var4.m6058Y();
            if ((i & 1) != 0 && !k93Var4.m6036B()) {
                k93Var4.m6056W();
            }
            k93Var4.m6091q();
            ob5 ob5VarM7532S = ni0.m7532S(ld0.m6747Q(ob8.m7962f(ob5Var, 1.0f), ld0.m6740H(k93Var4), false, 14), 20.0f, 16.0f, 20.0f, 20.0f);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var4, 0);
            int iHashCode = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l = k93Var4.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7532S);
            ni1.f23866d.getClass();
            k93Var4.m6071f0();
            boolean z4 = k93Var4.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z4) {
                k93Var4.m6080k(dc4Var2);
            } else {
                k93Var4.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var4, numValueOf);
            tt4.m10369D(k93Var4);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var4, 48);
            int iHashCode2 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l2 = k93Var4.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7962f);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var2);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P2);
            int i5 = i4 >> 9;
            p19.m8258b(pd4Var.f27140c, pd4Var.f27139b, 40.0f, null, null, null, ng0Var, k93Var4, (ng0.f23771f << 18) | 384 | (i5 & 3670016), 56);
            if4 if4VarM10165h = tc5.m10165h(lb5Var, 16.0f, k93Var4, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var4, 0);
            int iHashCode3 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l3 = k93Var4.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, if4VarM10165h);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                dc4Var = dc4Var2;
                k93Var4.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P3);
            dc4 dc4Var3 = dc4Var;
            pd4Var2 = pd4Var;
            pw8.m8565b(pd4Var.f27139b, ob8.m7962f(lb5Var, 1.0f), bc1.f2451e, qu4.m8959o(13), null, null, cp4.m1996C(k93Var4), qu4.m8959o(0), null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var, 100688304, 25008, 239208);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 7.0f));
            String strM2880a2 = !nl8.m7654p0(str2) ? str2 : null;
            if (strM2880a2 == null) {
                String str3 = pd4Var2.f27146i;
                if (str3 == null || nl8.m7654p0(str3)) {
                    z3 = false;
                    k93Var.m6065c0(1997111840);
                    strM2880a2 = ec4.m2880a((dl8) oj8.f25673q0.getValue(), new Object[0], k93Var);
                } else {
                    k93Var.m6065c0(1997110494);
                    z3 = false;
                    strM2880a2 = ec4.m2880a((dl8) bk8.f2821I.getValue(), new Object[0], k93Var);
                }
                k93Var.m6090p(z3);
                r7 = z3;
            } else {
                r7 = 0;
            }
            pw8.m8565b(strM2880a2, ob8.m7962f(lb5Var, 1.0f), f25233b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), qu4.m8959o(r7), null, null, qu4.m8959o(20), 2, false, 2, 0, null, null, k93Var, 100688304, 25008, 239208);
            k93 k93Var5 = k93Var;
            k93Var5.m6090p(true);
            k93Var5.m6090p(true);
            if (str == null || nl8.m7654p0(str)) {
                i3 = 0;
                k93Var5.m6065c0(1217409122);
                k93Var5.m6090p(false);
                k93Var3 = k93Var5;
            } else {
                tc5.m10179v(k93Var5, 1217108329, lb5Var, 18.0f, k93Var5);
                q03 q03VarM1997D = cp4.m1997D(k93Var5);
                long jM8959o = qu4.m8959o(12);
                long jM8959o2 = qu4.m8959o(18);
                long jM8959o3 = qu4.m8959o(0);
                ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                Object objM6051Q = k93Var5.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new op0((byte) 29);
                    k93Var5.m6083l0(objM6051Q);
                }
                pw8.m8565b(str, e38.m2744b(ob5VarM7962f2, false, (y73) objM6051Q), f25232a, jM8959o, null, null, q03VarM1997D, jM8959o3, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i5 & 14) | 100688256, 48, 259688);
                k93 k93Var6 = k93Var;
                i3 = 0;
                k93Var6.m6090p(false);
                k93Var3 = k93Var6;
            }
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 28.0f));
            ob5 ob5VarM7987c = m7987c(ob8.m7962f(lb5Var, 1.0f));
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var3, i3);
            int iHashCode4 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l4 = k93Var3.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7987c);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var3);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a3);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P4);
            boolean z5 = !z2;
            m7986b(ec4.m2880a((dl8) bk8.f2875m.getValue(), new Object[0], k93Var3), kf2.m6237q(), z5, w73Var, 0L, false, k93Var3, (i4 >> 3) & 7168, 48);
            ov6.m8170A(k93Var3, true, lb5Var, 12.0f, k93Var3);
            ob5 ob5VarM7987c2 = m7987c(ob8.m7962f(lb5Var, 1.0f));
            xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz, kx0Var, k93Var3, 0);
            int iHashCode5 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l5 = k93Var3.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM7987c2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var3);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a4);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P5);
            if (z) {
                k93Var3.m6065c0(2030225778);
                strM2880a = ec4.m2880a((dl8) tj8.f34103O.getValue(), new Object[0], k93Var3);
                k93Var3.m6090p(false);
                pr3VarM2465G = e72.m2820n();
            } else {
                k93Var3.m6065c0(2030227154);
                strM2880a = ec4.m2880a((dl8) ok8.f25726D.getValue(), new Object[0], k93Var3);
                k93Var3.m6090p(false);
                pr3VarM2465G = ds7.m2465G();
            }
            m7986b(strM2880a, pr3VarM2465G, z5, z ? w73Var2 : w73Var3, f25232a, z2 && z, k93Var3, 24576, 0);
            String strM2880a3 = ec4.m2880a((dl8) oj8.f25598B0.getValue(), new Object[0], k93Var3);
            pr3 pr3VarM8125e = fy5.f10232q;
            if (pr3VarM8125e == null) {
                or3 or3Var = new or3("Outlined.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(16.0f, 1.0f);
                vk1Var.m11049C(4.0f, 1.0f);
                vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1Var.m11061O(14.0f);
                vk1Var.m11048B(2.0f);
                vk1Var.m11049C(4.0f, 3.0f);
                vk1Var.m11048B(12.0f);
                vk1Var.m11049C(16.0f, 1.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(19.0f, 5.0f);
                vk1Var.m11049C(8.0f, 5.0f);
                vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1Var.m11061O(14.0f);
                vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                vk1Var.m11048B(11.0f);
                vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                vk1Var.m11049C(21.0f, 7.0f);
                vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(19.0f, 21.0f);
                vk1Var.m11049C(8.0f, 21.0f);
                vk1Var.m11049C(8.0f, 7.0f);
                vk1Var.m11048B(11.0f);
                vk1Var.m11061O(14.0f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3VarM8125e = or3Var.m8125e();
                fy5.f10232q = pr3VarM8125e;
            }
            m7986b(strM2880a3, pr3VarM8125e, (z2 || nl8.m7654p0(str2)) ? false : true, w73Var4, 0L, false, k93Var3, (i4 >> 12) & 7168, 48);
            k93Var3.m6090p(true);
            k93Var3.m6090p(true);
            k93Var2 = k93Var3;
        } else {
            pd4Var2 = pd4Var;
            k93Var4.m6056W();
            k93Var2 = k93Var4;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ph2(pd4Var2, z, z2, str, w73Var, w73Var2, w73Var3, w73Var4, ob5Var, ng0Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:0x0228  */
    /* JADX WARN: Code duplicated, block: B:95:0x0232  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m7986b(final String str, final pr3 pr3Var, final boolean z, final w73 w73Var, long j, boolean z2, k93 k93Var, final int i, final int i2) {
        int i3;
        final long j2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        final boolean z5;
        hj7 hj7VarM6095u;
        long j3;
        final boolean z6;
        lb5 lb5Var;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objM6051Q;
        C0769up c0769up;
        boolean z10;
        Object objM6051Q2;
        boolean z11;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1337979228);
        if ((i & 6) == 0) {
            i3 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var2.m6070f(pr3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                j2 = j;
                i3 |= k93Var2.m6068e(j2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z3 = z2;
                    if (k93Var2.m6072g(z3)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((74899 & i6) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var2.m6053T(i6 & 1, z4)) {
                    if (i7 != 0) {
                        j2 = bc1.f2451e;
                    }
                    j3 = j2;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), 0.985f, z, null, new tr7(0), w73Var, 4);
                    if ((i6 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((458752 & i6) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objM6051Q = k93Var2.m6051Q();
                    c0769up = ti1.f33974a;
                    if (z9 || objM6051Q == c0769up) {
                        objM6051Q = new y73() { // from class: ld1
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj) {
                                ar7 ar7Var = (ar7) obj;
                                ar7Var.getClass();
                                ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                                return dc9.f5870a;
                            }
                        };
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7530Q = ni0.m7530Q(z14.m12788B(ob5VarM8834C, (y73) objM6051Q), 16.0f, 18.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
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
                    int i8 = i6 >> 3;
                    lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j3, k93Var2, (i8 & 14) | 432 | (i8 & 7168), 0);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                    z10 = z6;
                    pw8.m8565b(str, new if4(1.0f, true), j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), qu4.m8959o(0), null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 100687872 | ((i6 >> 6) & 896), 48, 259688);
                    k93Var2 = k93Var;
                    if (z10) {
                        k93Var2.m6065c0(2018596901);
                        xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 17.0f);
                        objM6051Q2 = k93Var2.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            z11 = false;
                            objM6051Q2 = new md1(0 == true ? 1 : 0);
                            k93Var2.m6083l0(objM6051Q2);
                        } else {
                            z11 = false;
                        }
                        la7.m6675a(e38.m2744b(ob5VarM7970n, z11, (y73) objM6051Q2), j3, 1.6f, 0L, 0, 0.0f, k93Var2, ((i6 >> 9) & 112) | 384, 56);
                        k93Var2.m6090p(z11);
                    } else {
                        k93Var2.m6065c0(2018840034);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                    j2 = j3;
                    z5 = z10;
                } else {
                    k93Var2.m6056W();
                    z5 = z3;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: nd1
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            od1.m7986b(str, pr3Var, z, w73Var, j2, z5, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 196608;
            z3 = z2;
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var2.m6053T(i6 & 1, z4)) {
                if (i7 != 0) {
                    j2 = bc1.f2451e;
                }
                j3 = j2;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM8834C2 = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), 0.985f, z, null, new tr7(0), w73Var, 4);
                if ((i6 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((458752 & i6) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objM6051Q = k93Var2.m6051Q();
                c0769up = ti1.f33974a;
                if (z9) {
                    objM6051Q = new y73() { // from class: ld1
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            ar7 ar7Var = (ar7) obj;
                            ar7Var.getClass();
                            ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new y73() { // from class: ld1
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            ar7 ar7Var = (ar7) obj;
                            ar7Var.getClass();
                            ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7530Q2 = ni0.m7530Q(z14.m12788B(ob5VarM8834C2, (y73) objM6051Q), 16.0f, 18.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q2);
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
                int i9 = i6 >> 3;
                lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j3, k93Var2, (i9 & 14) | 432 | (i9 & 7168), 0);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                z10 = z6;
                pw8.m8565b(str, new if4(1.0f, true), j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), qu4.m8959o(0), null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 100687872 | ((i6 >> 6) & 896), 48, 259688);
                k93Var2 = k93Var;
                if (z10) {
                    k93Var2.m6065c0(2018596901);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                    ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 17.0f);
                    objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        z11 = false;
                        objM6051Q2 = new md1(0 == true ? 1 : 0);
                        k93Var2.m6083l0(objM6051Q2);
                    } else {
                        z11 = false;
                    }
                    la7.m6675a(e38.m2744b(ob5VarM7970n2, z11, (y73) objM6051Q2), j3, 1.6f, 0L, 0, 0.0f, k93Var2, ((i6 >> 9) & 112) | 384, 56);
                    k93Var2.m6090p(z11);
                } else {
                    k93Var2.m6065c0(2018840034);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                j2 = j3;
                z5 = z10;
            } else {
                k93Var2.m6056W();
                z5 = z3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nd1
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        od1.m7986b(str, pr3Var, z, w73Var, j2, z5, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        j2 = j;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z3 = z2;
                if (k93Var2.m6072g(z3)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var2.m6053T(i6 & 1, z4)) {
                if (i7 != 0) {
                    j2 = bc1.f2451e;
                }
                j3 = j2;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM8834C3 = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), 0.985f, z, null, new tr7(0), w73Var, 4);
                if ((i6 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((458752 & i6) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objM6051Q = k93Var2.m6051Q();
                c0769up = ti1.f33974a;
                if (z9) {
                    objM6051Q = new y73() { // from class: ld1
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            ar7 ar7Var = (ar7) obj;
                            ar7Var.getClass();
                            ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new y73() { // from class: ld1
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj) {
                            ar7 ar7Var = (ar7) obj;
                            ar7Var.getClass();
                            ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7530Q3 = ni0.m7530Q(z14.m12788B(ob5VarM8834C3, (y73) objM6051Q), 16.0f, 18.0f);
                cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7530Q3);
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
                int i10 = i6 >> 3;
                lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j3, k93Var2, (i10 & 14) | 432 | (i10 & 7168), 0);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                z10 = z6;
                pw8.m8565b(str, new if4(1.0f, true), j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), qu4.m8959o(0), null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 100687872 | ((i6 >> 6) & 896), 48, 259688);
                k93Var2 = k93Var;
                if (z10) {
                    k93Var2.m6065c0(2018596901);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                    ob5 ob5VarM7970n3 = ob8.m7970n(lb5Var, 17.0f);
                    objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        z11 = false;
                        objM6051Q2 = new md1(0 == true ? 1 : 0);
                        k93Var2.m6083l0(objM6051Q2);
                    } else {
                        z11 = false;
                    }
                    la7.m6675a(e38.m2744b(ob5VarM7970n3, z11, (y73) objM6051Q2), j3, 1.6f, 0L, 0, 0.0f, k93Var2, ((i6 >> 9) & 112) | 384, 56);
                    k93Var2.m6090p(z11);
                } else {
                    k93Var2.m6065c0(2018840034);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                j2 = j3;
                z5 = z10;
            } else {
                k93Var2.m6056W();
                z5 = z3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nd1
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        od1.m7986b(str, pr3Var, z, w73Var, j2, z5, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        z3 = z2;
        i6 = i3;
        if ((74899 & i6) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (k93Var2.m6053T(i6 & 1, z4)) {
            if (i7 != 0) {
                j2 = bc1.f2451e;
            }
            j3 = j2;
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C4 = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), 0.985f, z, null, new tr7(0), w73Var, 4);
            if ((i6 & 896) == 256) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((458752 & i6) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z7 | z8;
            objM6051Q = k93Var2.m6051Q();
            c0769up = ti1.f33974a;
            if (z9) {
                objM6051Q = new y73() { // from class: ld1
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        ar7 ar7Var = (ar7) obj;
                        ar7Var.getClass();
                        ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                        return dc9.f5870a;
                    }
                };
                k93Var2.m6083l0(objM6051Q);
            } else {
                objM6051Q = new y73() { // from class: ld1
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        ar7 ar7Var = (ar7) obj;
                        ar7Var.getClass();
                        ar7Var.m562c((z || z6) ? 1.0f : 0.5f);
                        return dc9.f5870a;
                    }
                };
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q4 = ni0.m7530Q(z14.m12788B(ob5VarM8834C4, (y73) objM6051Q), 16.0f, 18.0f);
            cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7530Q4);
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
            int i11 = i6 >> 3;
            lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j3, k93Var2, (i11 & 14) | 432 | (i11 & 7168), 0);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
            z10 = z6;
            pw8.m8565b(str, new if4(1.0f, true), j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), qu4.m8959o(0), null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 100687872 | ((i6 >> 6) & 896), 48, 259688);
            k93Var2 = k93Var;
            if (z10) {
                k93Var2.m6065c0(2018596901);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                ob5 ob5VarM7970n4 = ob8.m7970n(lb5Var, 17.0f);
                objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    z11 = false;
                    objM6051Q2 = new md1(0 == true ? 1 : 0);
                    k93Var2.m6083l0(objM6051Q2);
                } else {
                    z11 = false;
                }
                la7.m6675a(e38.m2744b(ob5VarM7970n4, z11, (y73) objM6051Q2), j3, 1.6f, 0L, 0, 0.0f, k93Var2, ((i6 >> 9) & 112) | 384, 56);
                k93Var2.m6090p(z11);
            } else {
                k93Var2.m6065c0(2018840034);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            j2 = j3;
            z5 = z10;
        } else {
            k93Var2.m6056W();
            z5 = z3;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nd1
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    od1.m7986b(str, pr3Var, z, w73Var, j2, z5, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final ob5 m7987c(ob5 ob5Var) {
        mt7 mt7Var = f25234c;
        ob5 ob5VarM2814h = e72.m2814h(ob5Var, mt7Var);
        long j = bc1.f2451e;
        return kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.025f, j), e65.f7205r), 0.5f, bc1.m1005c(0.045f, j), mt7Var);
    }
}
