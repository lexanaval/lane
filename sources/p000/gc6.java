package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gc6 {

    /* JADX INFO: renamed from: a */
    public static final List f10851a = zl5.m13005E(cc6.f4073l, cc6.f4072k);

    /* JADX INFO: renamed from: b */
    public static final List f10852b = zl5.m13004D(new pe8(jo7.m5801h(4281348144L), 4541069575939036283L, 0.85f, 0.58f, 0.62f));

    /* JADX INFO: renamed from: c */
    public static final List f10853c = zl5.m13005E(new pe8(jo7.m5801h(4291414730L), -4787506546658886287L, 0.74f, 0.71f, 0.7f), new pe8(jo7.m5801h(4288781207L), 4568451461341595566L, 0.7f, 0.49f, 0.49f), new pe8(jo7.m5801h(4286019445L), 4510805389555951206L, 0.85f, 0.44f, 0.35f));

    /* JADX INFO: renamed from: a */
    public static final void m3998a(w73 w73Var, C0039az c0039az, k93 k93Var, int i) {
        w73Var.getClass();
        k93Var.m6067d0(464234775);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i | 16;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            k93Var.m6058Y();
            int i3 = i & 1;
            Object obj = ti1.f33974a;
            if (i3 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(C0039az.class, qx7VarM1626a, null, null, k93Var);
                }
                c0039az = (C0039az) objM6051Q;
            } else {
                k93Var.m6056W();
            }
            int i4 = i2 & (-113);
            C0039az c0039az2 = c0039az;
            k93Var.m6091q();
            cc6 cc6Var = (cc6) fy5.m3832u(c0039az2.f1865h, k93Var, 0).getValue();
            boolean zM6074h = k93Var.m6074h(c0039az2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object d54Var = new d54(2, c0039az2, C0039az.class, "setPlayerAppearance", "setPlayerAppearance(Lcom/skiy/lane/data/model/PlayerAppearance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 25);
                k93Var.m6083l0(d54Var);
                objM6051Q2 = d54Var;
            }
            m4001d(cc6Var, w73Var, (m83) ((x83) objM6051Q2), k93Var, (i4 << 3) & 112);
            c0039az = c0039az2;
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(w73Var, c0039az, i, (byte) 15);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3999b(int i, w73 w73Var, k93 k93Var) {
        int i2;
        k93 k93Var2;
        k93Var.m6067d0(1455198684);
        if ((i & 6) == 0) {
            i2 = i | (k93Var.m6074h(w73Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            String strM2880a = ec4.m2880a((dl8) cj8.f4451U.getValue(), new Object[0], k93Var);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 46.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7970n(lb5Var, 46.0f), 0.0f, false, null, new tr7(0), w73Var, 7);
            long j = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.025f, j);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(ob5VarM8834C, jM1005c, mt7Var), 0.5f, bc1.m1005c(0.15f, j), mt7Var);
            mx0 mx0Var = fv7.f10109n;
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM6292o);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            lq3.m6935a(z14.m12824x(), strM2880a, ob8.m7970n(lb5Var, 24.0f), j, k93Var, 3456, 0);
            k93Var.m6090p(true);
            ob5 ob5VarM7531R = ni0.m7531R(kg3.m6292o(ob8.m7964h(uz0.f36301a.m10834b(lb5Var, mx0Var), 46.0f), 0.5f, bc1.m1005c(0.15f, j), mt7Var), 30.0f, 0.0f, 2);
            s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c3);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String strM2880a2 = ec4.m2880a((dl8) cj8.f4463c0.getValue(), new Object[0], k93Var);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new xs5((byte) 27);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a2, e38.m2744b(lb5Var, false, (y73) objM6051Q), j, qu4.m8959o(15), null, null, cp4.m1996C(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rb1((byte) 2, i, w73Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4000c(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
        k93Var.m6067d0(-825871734);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new xs5((byte) 25);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5Var, (y73) objM6051Q);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new xs5((byte) 26);
                k93Var.m6083l0(objM6051Q2);
            }
            C0863x8.m11953b(k15.m5965v(e72.m2814h(z14.m12788B(ob5VarM2743a, (y73) objM6051Q2), ot7.m8137c(28.0f, 28.0f, 12)), jo7.m5801h(4279703319L), f10853c, null, 12), null, e72.m2831y(-635996044, new C0756uc(w73Var, (byte) 17), k93Var), k93Var, 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vm0(w73Var, ob5Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0577  */
    /* JADX WARN: Code duplicated, block: B:127:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:128:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:132:0x05de  */
    /* JADX WARN: Code duplicated, block: B:163:0x074a  */
    /* JADX WARN: Code duplicated, block: B:164:0x074d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0755  */
    /* JADX WARN: Code duplicated, block: B:170:0x0762  */
    /* JADX WARN: Code duplicated, block: B:173:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:174:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x032c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0338  */
    /* JADX WARN: Code duplicated, block: B:93:0x034d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0384  */
    /* JADX WARN: Code duplicated, block: B:97:0x0388  */
    /* JADX INFO: renamed from: d */
    public static final void m4001d(cc6 cc6Var, w73 w73Var, m83 m83Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        dc4 dc4Var;
        dc4 dc4Var2;
        lb5 lb5Var;
        k93 k93Var3;
        qh1 qh1Var;
        dc4 dc4Var3;
        boolean z;
        m83 m83Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objM6051Q;
        int i3;
        C0769up c0769up;
        int i4;
        boolean zM6070f;
        Object objM6051Q2;
        final w73 w73Var2;
        boolean zM6066d;
        Object objM6051Q3;
        dl8 dl8Var;
        C0769up c0769up2;
        ob5 ob5VarM2743a;
        Object objM6051Q4;
        mx0 mx0Var = fv7.f10109n;
        qh1 qh1Var2 = fv7.f10073D;
        qh1 qh1Var3 = fv7.f10076G;
        qh1 qh1Var4 = fv7.f10074E;
        qh1 qh1Var5 = fv7.f10075F;
        mx0 mx0Var2 = fv7.f10112q;
        C0890xz c0890xz = r00.f29642c;
        cc6Var.getClass();
        w73Var.getClass();
        m83Var.getClass();
        k93Var.m6067d0(2052265883);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(cc6Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var.m6070f(m83Var) : k93Var.m6074h(m83Var) ? 256 : 128;
        }
        int i5 = i2;
        if (k93Var.m6053T(i5 & 1, (i2 & 147) != 146)) {
            List list = f10851a;
            int iIndexOf = list.indexOf(cc6Var);
            Object objM6051Q5 = k93Var.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (objM6051Q5 == c0769up3) {
                objM6051Q5 = new v96((byte) 12);
                k93Var.m6083l0(objM6051Q5);
            }
            l12 l12VarM3710b = fx5.m3710b(iIndexOf, (w73) objM6051Q5, k93Var);
            boolean zM6070f2 = k93Var.m6070f(l12VarM3710b);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q6 == c0769up3) {
                objM6051Q6 = new qh4(l12VarM3710b, (byte) 2);
                k93Var.m6083l0(objM6051Q6);
            }
            w73 w73Var3 = (w73) objM6051Q6;
            Object objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == c0769up3) {
                objM6051Q7 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q7);
            }
            zo1 zo1Var = (zo1) objM6051Q7;
            int iM8695a = qc4.m8695a((EnumC0218ft) k93Var.m6078j(qc4.f28609c), 320);
            Object objM6051Q8 = k93Var.m6051Q();
            if (objM6051Q8 == c0769up3) {
                objM6051Q8 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q8);
            }
            ef5 ef5Var = (ef5) objM6051Q8;
            Object objM6051Q9 = k93Var.m6051Q();
            if (objM6051Q9 == c0769up3) {
                objM6051Q9 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q9);
            }
            ef5 ef5Var2 = (ef5) objM6051Q9;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(ob8.m7960d(lb5Var2, 1.0f), bc1.f2448b, f10852b, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10106k, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM5965v);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            dc4 dc4Var4 = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(dc4Var4);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var4, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var2, k93Var, ob5VarM11941P);
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5470z(j15.m5440H(ob8.m7960d(ob8.m7975s(lb5Var2, 0.0f, 560.0f, 1), 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 14.0f, 5);
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var4);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var4, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var2, k93Var, ob5VarM11941P2);
            m3999b((i5 >> 3) & 14, w73Var, k93Var);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 24.0f));
            ob5 ob5VarM7962f = ob8.m7962f(new if4(1.0f, true), 1.0f);
            mx0 mx0Var3 = fv7.f10105j;
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var3, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var4);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var4, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var2, k93Var, ob5VarM11941P3);
            m4000c(48, w73Var3, k93Var, ni0.m7531R(ob8.m7960d(lb5Var2, 1.0f), 4.0f, 0.0f, 2));
            zo1 zo1Var2 = zo1Var;
            mx0 mx0Var4 = mx0Var;
            int i6 = iM8695a;
            C0769up c0769up4 = c0769up3;
            w73 w73Var4 = w73Var3;
            float f = 1.0f;
            C0890xz c0890xz2 = c0890xz;
            mx0 mx0Var5 = mx0Var2;
            tt4.m10375a(l12VarM3710b, ob8.m7960d(lb5Var2, 1.0f), null, null, null, null, !((Boolean) ef5Var.getValue()).booleanValue(), null, null, null, null, hz0.f13523p, k93Var, 48, 24576, 16124);
            l12 l12Var = l12VarM3710b;
            k93 k93Var4 = k93Var;
            uz0 uz0Var = uz0.f36301a;
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(uz0Var.m10834b(lb5Var2, mx0Var5), 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
            s15 s15VarM9036c3 = qz0.m9036c(mx0Var3, false);
            int iHashCode4 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l4 = k93Var4.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, ob5VarM7533T2);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                dc4Var = dc4Var4;
                k93Var4.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var4;
                k93Var4.m6089o0();
            }
            qh1 qh1Var6 = qh1Var5;
            tt4.m10372G(qh1Var6, k93Var4, s15VarM9036c3);
            tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l4);
            qh1 qh1Var7 = qh1Var3;
            ml1.m7232t(iHashCode4, k93Var4, qh1Var7, k93Var4);
            qh1 qh1Var8 = qh1Var2;
            List list2 = list;
            Iterator itM8190r = ov6.m8190r(k93Var4, ob5VarM11941P4, qh1Var8, 1048882308, list2);
            final int i7 = 0;
            while (true) {
                Throwable th = null;
                if (!itM8190r.hasNext()) {
                    qh1 qh1Var9 = qh1Var7;
                    dc4 dc4Var5 = dc4Var;
                    qh1 qh1Var10 = qh1Var6;
                    qh1 qh1Var11 = qh1Var8;
                    List list3 = list2;
                    l12 l12Var2 = l12Var;
                    w73 w73Var5 = w73Var4;
                    C0769up c0769up5 = c0769up4;
                    byte b = 3;
                    ov6.m8196x(k93Var4, false, true, true);
                    ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var2, 1.0f));
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2(b)), fv7.f10114s, k93Var4, 6);
                    int iHashCode5 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l5 = k93Var4.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var4, ob5VarM4228G);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        dc4Var2 = dc4Var5;
                        k93Var4.m6080k(dc4Var2);
                    } else {
                        dc4Var2 = dc4Var5;
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var10, k93Var4, cu7VarM628a);
                    tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l5);
                    qh1 qh1Var12 = qh1Var9;
                    ml1.m7232t(iHashCode5, k93Var4, qh1Var12, k93Var4);
                    Iterator itM8190r2 = ov6.m8190r(k93Var4, ob5VarM11941P5, qh1Var11, 697596611, list3);
                    final int i8 = 0;
                    while (itM8190r2.hasNext()) {
                        Object next = itM8190r2.next();
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            Throwable th2 = th;
                            zl5.m13018R();
                            throw th2;
                        }
                        String strM4739h = AbstractC0298hz.m4739h((cc6) next, k93Var4);
                        ob5 ob5VarM7964h = ob8.m7964h(new if4(1.0f, true), 38.0f);
                        boolean z6 = l12Var2.m2599k() == i8;
                        boolean z7 = !((Boolean) ef5Var.getValue()).booleanValue();
                        tr7 tr7Var = new tr7(b);
                        zo1 zo1Var3 = zo1Var2;
                        l12 l12Var3 = l12Var2;
                        Throwable th3 = th;
                        int i10 = i6;
                        boolean zM6074h = k93Var4.m6074h(zo1Var3) | k93Var4.m6070f(l12Var3) | k93Var4.m6066d(i8) | k93Var4.m6066d(i10);
                        Object objM6051Q10 = k93Var4.m6051Q();
                        if (zM6074h) {
                            c0769up = c0769up5;
                        } else {
                            c0769up = c0769up5;
                            if (objM6051Q10 != c0769up) {
                                i4 = i10;
                            }
                            ob5 ob5VarM4741B0 = hz0.m4741B0(ob5VarM7964h, z6, null, null, z7, tr7Var, (w73) objM6051Q10);
                            zM6070f = k93Var4.m6070f(strM4739h);
                            objM6051Q2 = k93Var4.m6051Q();
                            if (zM6070f || objM6051Q2 == c0769up) {
                                objM6051Q2 = new li4(strM4739h, (byte) 10);
                                k93Var4.m6083l0(objM6051Q2);
                            }
                            ob5 ob5VarM2744b = e38.m2744b(ob5VarM4741B0, false, (y73) objM6051Q2);
                            mx0 mx0Var6 = mx0Var4;
                            s15 s15VarM9036c4 = qz0.m9036c(mx0Var6, false);
                            int iHashCode6 = Long.hashCode(k93Var4.f17470T);
                            n16 n16VarM6082l6 = k93Var4.m6082l();
                            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var4, ob5VarM2744b);
                            ni1.f23866d.getClass();
                            k93Var4.m6071f0();
                            Iterator it = itM8190r2;
                            if (k93Var4.f17469S) {
                                k93Var4.m6080k(dc4Var2);
                            } else {
                                k93Var4.m6089o0();
                            }
                            tt4.m10372G(qh1Var10, k93Var4, s15VarM9036c4);
                            tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l6);
                            ml1.m7232t(iHashCode6, k93Var4, qh1Var12, k93Var4);
                            tt4.m10372G(qh1Var11, k93Var4, ob5VarM11941P6);
                            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 2.0f);
                            w73Var2 = w73Var5;
                            zM6066d = k93Var4.m6066d(i8) | k93Var4.m6070f(w73Var2);
                            objM6051Q3 = k93Var4.m6051Q();
                            if (zM6066d || objM6051Q3 == c0769up) {
                                final byte b2 = 1;
                                objM6051Q3 = new y73() { // from class: dc6
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        byte b3 = b2;
                                        dc9 dc9Var = dc9.f5870a;
                                        w73 w73Var6 = w73Var2;
                                        int i11 = i8;
                                        ar7 ar7Var = (ar7) obj;
                                        ar7Var.getClass();
                                        float f2 = i11;
                                        switch (b3) {
                                            case 0:
                                                ar7Var.m562c(1.0f - Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()));
                                                break;
                                            default:
                                                ar7Var.m562c(1.0f - (Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()) * 0.55f));
                                                break;
                                        }
                                        return dc9Var;
                                    }
                                };
                                k93Var4.m6083l0(objM6051Q3);
                            }
                            qz0.m9034a(C0863x8.m11969p(z14.m12788B(ob5VarM7964h2, (y73) objM6051Q3), bc1.f2451e, ot7.f26218a), k93Var4, 0);
                            k93Var4.m6090p(true);
                            w73Var5 = w73Var2;
                            i8 = i9;
                            c0769up5 = c0769up;
                            qh1Var12 = qh1Var12;
                            zo1Var2 = zo1Var3;
                            itM8190r2 = it;
                            mx0Var4 = mx0Var6;
                            i6 = i4;
                            th = th3;
                            b = 3;
                            l12Var2 = l12Var3;
                        }
                        i4 = i10;
                        objM6051Q10 = new ll3((Object) zo1Var3, (Object) l12Var3, i8, i4, (byte) 2);
                        k93Var4.m6083l0(objM6051Q10);
                        ob5 ob5VarM4741B1 = hz0.m4741B0(ob5VarM7964h, z6, null, null, z7, tr7Var, (w73) objM6051Q10);
                        zM6070f = k93Var4.m6070f(strM4739h);
                        objM6051Q2 = k93Var4.m6051Q();
                        if (zM6070f) {
                            objM6051Q2 = new li4(strM4739h, (byte) 10);
                            k93Var4.m6083l0(objM6051Q2);
                        } else {
                            objM6051Q2 = new li4(strM4739h, (byte) 10);
                            k93Var4.m6083l0(objM6051Q2);
                        }
                        ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM4741B1, false, (y73) objM6051Q2);
                        mx0 mx0Var7 = mx0Var4;
                        s15 s15VarM9036c5 = qz0.m9036c(mx0Var7, false);
                        int iHashCode7 = Long.hashCode(k93Var4.f17470T);
                        n16 n16VarM6082l7 = k93Var4.m6082l();
                        ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var4, ob5VarM2744b2);
                        ni1.f23866d.getClass();
                        k93Var4.m6071f0();
                        Iterator it2 = itM8190r2;
                        if (k93Var4.f17469S) {
                            k93Var4.m6080k(dc4Var2);
                        } else {
                            k93Var4.m6089o0();
                        }
                        tt4.m10372G(qh1Var10, k93Var4, s15VarM9036c5);
                        tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l7);
                        ml1.m7232t(iHashCode7, k93Var4, qh1Var12, k93Var4);
                        tt4.m10372G(qh1Var11, k93Var4, ob5VarM11941P7);
                        ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 2.0f);
                        w73Var2 = w73Var5;
                        zM6066d = k93Var4.m6066d(i8) | k93Var4.m6070f(w73Var2);
                        objM6051Q3 = k93Var4.m6051Q();
                        if (zM6066d) {
                            final byte b3 = 1;
                            objM6051Q3 = new y73() { // from class: dc6
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    byte b4 = b3;
                                    dc9 dc9Var = dc9.f5870a;
                                    w73 w73Var6 = w73Var2;
                                    int i11 = i8;
                                    ar7 ar7Var = (ar7) obj;
                                    ar7Var.getClass();
                                    float f2 = i11;
                                    switch (b4) {
                                        case 0:
                                            ar7Var.m562c(1.0f - Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()));
                                            break;
                                        default:
                                            ar7Var.m562c(1.0f - (Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()) * 0.55f));
                                            break;
                                    }
                                    return dc9Var;
                                }
                            };
                            k93Var4.m6083l0(objM6051Q3);
                        } else {
                            final byte b4 = 1;
                            objM6051Q3 = new y73() { // from class: dc6
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    byte b5 = b4;
                                    dc9 dc9Var = dc9.f5870a;
                                    w73 w73Var6 = w73Var2;
                                    int i11 = i8;
                                    ar7 ar7Var = (ar7) obj;
                                    ar7Var.getClass();
                                    float f2 = i11;
                                    switch (b5) {
                                        case 0:
                                            ar7Var.m562c(1.0f - Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()));
                                            break;
                                        default:
                                            ar7Var.m562c(1.0f - (Math.abs(f2 - ((Number) w73Var6.mo240b()).floatValue()) * 0.55f));
                                            break;
                                    }
                                    return dc9Var;
                                }
                            };
                            k93Var4.m6083l0(objM6051Q3);
                        }
                        qz0.m9034a(C0863x8.m11969p(z14.m12788B(ob5VarM7964h3, (y73) objM6051Q3), bc1.f2451e, ot7.f26218a), k93Var4, 0);
                        k93Var4.m6090p(true);
                        w73Var5 = w73Var2;
                        i8 = i9;
                        c0769up5 = c0769up;
                        qh1Var12 = qh1Var12;
                        zo1Var2 = zo1Var3;
                        itM8190r2 = it2;
                        mx0Var4 = mx0Var7;
                        i6 = i4;
                        th = th3;
                        b = 3;
                        l12Var2 = l12Var3;
                    }
                    qh1 qh1Var13 = qh1Var12;
                    l12 l12Var4 = l12Var2;
                    mx0 mx0Var8 = mx0Var4;
                    zo1 zo1Var4 = zo1Var2;
                    C0769up c0769up6 = c0769up5;
                    byte b5 = 0;
                    k93Var4.m6090p(false);
                    k93Var4.m6090p(true);
                    if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                        k93Var4.m6065c0(445181948);
                        String strM2880a = ec4.m2880a((dl8) cj8.f4477j0.getValue(), new Object[0], k93Var4);
                        ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var2, 0.0f, 0.0f, 0.0f, 8.0f, 7);
                        Object objM6051Q11 = k93Var4.m6051Q();
                        if (objM6051Q11 == c0769up6) {
                            objM6051Q11 = new ec6(b5);
                            k93Var4.m6083l0(objM6051Q11);
                        }
                        qh1Var = qh1Var11;
                        z = true;
                        k93 k93Var5 = k93Var4;
                        lb5Var = lb5Var2;
                        dc4Var3 = dc4Var2;
                        pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7533T3, false, (y73) objM6051Q11), jo7.m5801h(4294944165L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 24960, 0, 261992);
                        k93Var3 = k93Var5;
                        k93Var3.m6090p(false);
                    } else {
                        lb5Var = lb5Var2;
                        k93Var3 = k93Var4;
                        qh1Var = qh1Var11;
                        dc4Var3 = dc4Var2;
                        z = true;
                        k93Var3.m6065c0(445479331);
                        k93Var3.m6090p(false);
                    }
                    boolean z8 = (((Boolean) ef5Var.getValue()).booleanValue() || l12Var4.f6847k.mo2590a()) ? false : z;
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 54.0f, 0.0f, 2);
                    tr7 tr7Var2 = new tr7(0);
                    boolean zM6070f3 = k93Var3.m6070f(l12Var4) | k93Var3.m6074h(zo1Var4);
                    if ((i5 & 896) != 256) {
                        if ((i5 & 512) != 0) {
                            m83Var2 = m83Var;
                            if (k93Var3.m6074h(m83Var2)) {
                            }
                            boolean z9 = zM6070f3 | z2;
                            if ((i5 & 112) == 32) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            z4 = z9 | z3;
                            objM6051Q = k93Var3.m6051Q();
                            if (!z4 || objM6051Q == c0769up6) {
                                i3 = 3;
                                vp1 vp1Var = new vp1(l12Var4, zo1Var4, ef5Var, ef5Var2, m83Var2, w73Var);
                                k93Var3.m6083l0(vp1Var);
                                objM6051Q = vp1Var;
                            } else {
                                i3 = 3;
                            }
                            int i11 = i3;
                            qh1 qh1Var14 = qh1Var;
                            ob5 ob5VarM7529P = ni0.m7529P(C0863x8.m11969p(qp4.m8834C(ob5VarM7966j, 0.98f, z8, null, tr7Var2, (w73) objM6051Q, 4), bc1.f2451e, ot7.m8136b(22.0f)), 12.0f);
                            s15 s15VarM9036c6 = qz0.m9036c(mx0Var8, false);
                            int iHashCode8 = Long.hashCode(k93Var3.f17470T);
                            n16 n16VarM6082l8 = k93Var3.m6082l();
                            ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var3, ob5VarM7529P);
                            ni1.f23866d.getClass();
                            k93Var3.m6071f0();
                            if (k93Var3.f17469S) {
                                k93Var3.m6080k(dc4Var3);
                            } else {
                                k93Var3.m6089o0();
                            }
                            tt4.m10372G(qh1Var10, k93Var3, s15VarM9036c6);
                            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l8);
                            ml1.m7232t(iHashCode8, k93Var3, qh1Var13, k93Var3);
                            tt4.m10372G(qh1Var14, k93Var3, ob5VarM11941P8);
                            pw8.m8565b(ec4.m2880a((dl8) cj8.f4465d0.getValue(), new Object[0], k93Var3), null, bc1.f2448b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, new ir8(i11), 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 260970);
                            k93Var2 = k93Var;
                            ov6.m8196x(k93Var2, true, true, true);
                            break;
                        }
                        m83Var2 = m83Var;
                        z2 = false;
                        boolean z10 = zM6070f3 | z2;
                        if ((i5 & 112) == 32) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        z4 = z10 | z3;
                        objM6051Q = k93Var3.m6051Q();
                        if (z4) {
                            i3 = 3;
                            vp1 vp1Var2 = new vp1(l12Var4, zo1Var4, ef5Var, ef5Var2, m83Var2, w73Var);
                            k93Var3.m6083l0(vp1Var2);
                            objM6051Q = vp1Var2;
                        } else {
                            i3 = 3;
                            vp1 vp1Var3 = new vp1(l12Var4, zo1Var4, ef5Var, ef5Var2, m83Var2, w73Var);
                            k93Var3.m6083l0(vp1Var3);
                            objM6051Q = vp1Var3;
                        }
                        int i12 = i3;
                        qh1 qh1Var15 = qh1Var;
                        ob5 ob5VarM7529P2 = ni0.m7529P(C0863x8.m11969p(qp4.m8834C(ob5VarM7966j, 0.98f, z8, null, tr7Var2, (w73) objM6051Q, 4), bc1.f2451e, ot7.m8136b(22.0f)), 12.0f);
                        s15 s15VarM9036c7 = qz0.m9036c(mx0Var8, false);
                        int iHashCode9 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l9 = k93Var3.m6082l();
                        ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var3, ob5VarM7529P2);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var3);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var10, k93Var3, s15VarM9036c7);
                        tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l9);
                        ml1.m7232t(iHashCode9, k93Var3, qh1Var13, k93Var3);
                        tt4.m10372G(qh1Var15, k93Var3, ob5VarM11941P9);
                        pw8.m8565b(ec4.m2880a((dl8) cj8.f4465d0.getValue(), new Object[0], k93Var3), null, bc1.f2448b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, new ir8(i12), 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 260970);
                        k93Var2 = k93Var;
                        ov6.m8196x(k93Var2, true, true, true);
                        break;
                    }
                    m83Var2 = m83Var;
                    z2 = z;
                    boolean z11 = zM6070f3 | z2;
                    if ((i5 & 112) == 32) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    z4 = z11 | z3;
                    objM6051Q = k93Var3.m6051Q();
                    if (z4) {
                        i3 = 3;
                        vp1 vp1Var4 = new vp1(l12Var4, zo1Var4, ef5Var, ef5Var2, m83Var2, w73Var);
                        k93Var3.m6083l0(vp1Var4);
                        objM6051Q = vp1Var4;
                    } else {
                        i3 = 3;
                        vp1 vp1Var5 = new vp1(l12Var4, zo1Var4, ef5Var, ef5Var2, m83Var2, w73Var);
                        k93Var3.m6083l0(vp1Var5);
                        objM6051Q = vp1Var5;
                    }
                    int i13 = i3;
                    qh1 qh1Var16 = qh1Var;
                    ob5 ob5VarM7529P3 = ni0.m7529P(C0863x8.m11969p(qp4.m8834C(ob5VarM7966j, 0.98f, z8, null, tr7Var2, (w73) objM6051Q, 4), bc1.f2451e, ot7.m8136b(22.0f)), 12.0f);
                    s15 s15VarM9036c8 = qz0.m9036c(mx0Var8, false);
                    int iHashCode10 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l10 = k93Var3.m6082l();
                    ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var3, ob5VarM7529P3);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var3);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var10, k93Var3, s15VarM9036c8);
                    tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l10);
                    ml1.m7232t(iHashCode10, k93Var3, qh1Var13, k93Var3);
                    tt4.m10372G(qh1Var16, k93Var3, ob5VarM11941P10);
                    pw8.m8565b(ec4.m2880a((dl8) cj8.f4465d0.getValue(), new Object[0], k93Var3), null, bc1.f2448b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, new ir8(i13), 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 260970);
                    k93Var2 = k93Var;
                    ov6.m8196x(k93Var2, true, true, true);
                    break;
                }
                Object next2 = itM8190r.next();
                int i14 = i7 + 1;
                if (i7 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                cc6 cc6Var2 = (cc6) next2;
                int iOrdinal = cc6Var2.ordinal();
                if (iOrdinal == 0) {
                    dl8Var = (dl8) cj8.f4471g0.getValue();
                } else {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return;
                    }
                    dl8Var = (dl8) cj8.f4475i0.getValue();
                }
                String strM2880a2 = ec4.m2880a(dl8Var, new Object[0], k93Var4);
                ob5 ob5VarM10834b = uz0Var.m10834b(ob8.m7962f(lb5Var2, f), mx0Var5);
                final w73 w73Var6 = w73Var4;
                boolean zM6066d2 = k93Var4.m6066d(i7) | k93Var4.m6070f(w73Var6);
                Object objM6051Q12 = k93Var4.m6051Q();
                if (zM6066d2) {
                    c0769up2 = c0769up4;
                } else {
                    c0769up2 = c0769up4;
                    if (objM6051Q12 != c0769up2) {
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM10834b, (y73) objM6051Q12);
                    if (l12Var.m2599k() != i7) {
                        k93Var4.m6065c0(-1633623239);
                        objM6051Q4 = k93Var4.m6051Q();
                        if (objM6051Q4 == c0769up2) {
                            objM6051Q4 = new xs5((byte) 29);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        ob5VarM2743a = e38.m2743a(lb5Var2, (y73) objM6051Q4);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(-1633622295);
                        k93Var4.m6090p(false);
                        ob5VarM2743a = lb5Var2;
                    }
                    ob5 ob5VarMo6714D = ob5VarM12788B.mo6714D(ob5VarM2743a);
                    C0890xz c0890xz3 = c0890xz2;
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz3, fv7.f10118w, k93Var4, 48);
                    qh1 qh1Var17 = qh1Var8;
                    int iHashCode11 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l11 = k93Var4.m6082l();
                    ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var4, ob5VarMo6714D);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    uz0 uz0Var2 = uz0Var;
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var6, k93Var4, xc1VarM11457a2);
                    tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l11);
                    ml1.m7232t(iHashCode11, k93Var4, qh1Var7, k93Var4);
                    tt4.m10372G(qh1Var17, k93Var4, ob5VarM11941P11);
                    c0890xz2 = c0890xz3;
                    c0769up4 = c0769up2;
                    l12 l12Var5 = l12Var;
                    k93 k93Var6 = k93Var4;
                    pw8.m8565b(AbstractC0298hz.m4739h(cc6Var2, k93Var4), null, bc1.f2451e, qu4.m8959o(20), null, null, cp4.m1996C(k93Var4), 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var6, 24960, 48, 258922);
                    xo4.m12268c(k93Var6, ob8.m7964h(lb5Var2, 8.0f));
                    pw8.m8565b(strM2880a2, ni0.m7531R(ob8.m7975s(lb5Var2, 0.0f, 330.0f, 1), 6.0f, 0.0f, 2), jo7.m5801h(4288322202L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var6), 0L, null, new ir8(3), qu4.m8959o(19), 0, false, 0, 0, null, null, k93Var6, 25008, 48, 258920);
                    k93Var4 = k93Var6;
                    k93Var4.m6090p(true);
                    qh1Var6 = qh1Var6;
                    l12Var = l12Var5;
                    i7 = i14;
                    qh1Var8 = qh1Var17;
                    mx0Var5 = mx0Var5;
                    qh1Var7 = qh1Var7;
                    uz0Var = uz0Var2;
                    w73Var4 = w73Var6;
                    list2 = list2;
                    dc4Var = dc4Var;
                    f = 1.0f;
                }
                final byte b6 = 0;
                objM6051Q12 = new y73() { // from class: dc6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        byte b7 = b6;
                        dc9 dc9Var = dc9.f5870a;
                        w73 w73Var7 = w73Var6;
                        int i15 = i7;
                        ar7 ar7Var = (ar7) obj;
                        ar7Var.getClass();
                        float f2 = i15;
                        switch (b7) {
                            case 0:
                                ar7Var.m562c(1.0f - Math.abs(f2 - ((Number) w73Var7.mo240b()).floatValue()));
                                break;
                            default:
                                ar7Var.m562c(1.0f - (Math.abs(f2 - ((Number) w73Var7.mo240b()).floatValue()) * 0.55f));
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var4.m6083l0(objM6051Q12);
                ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM10834b, (y73) objM6051Q12);
                if (l12Var.m2599k() != i7) {
                    k93Var4.m6065c0(-1633623239);
                    objM6051Q4 = k93Var4.m6051Q();
                    if (objM6051Q4 == c0769up2) {
                        objM6051Q4 = new xs5((byte) 29);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ob5VarM2743a = e38.m2743a(lb5Var2, (y73) objM6051Q4);
                    k93Var4.m6090p(false);
                } else {
                    k93Var4.m6065c0(-1633622295);
                    k93Var4.m6090p(false);
                    ob5VarM2743a = lb5Var2;
                }
                ob5 ob5VarMo6714D2 = ob5VarM12788B2.mo6714D(ob5VarM2743a);
                C0890xz c0890xz4 = c0890xz2;
                xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz4, fv7.f10118w, k93Var4, 48);
                qh1 qh1Var18 = qh1Var8;
                int iHashCode12 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l12 = k93Var4.m6082l();
                ob5 ob5VarM11941P12 = C0863x8.m11941P(k93Var4, ob5VarMo6714D2);
                ni1.f23866d.getClass();
                k93Var4.m6071f0();
                uz0 uz0Var3 = uz0Var;
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var6, k93Var4, xc1VarM11457a3);
                tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l12);
                ml1.m7232t(iHashCode12, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var18, k93Var4, ob5VarM11941P12);
                c0890xz2 = c0890xz4;
                c0769up4 = c0769up2;
                l12 l12Var6 = l12Var;
                k93 k93Var7 = k93Var4;
                pw8.m8565b(AbstractC0298hz.m4739h(cc6Var2, k93Var4), null, bc1.f2451e, qu4.m8959o(20), null, null, cp4.m1996C(k93Var4), 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var7, 24960, 48, 258922);
                xo4.m12268c(k93Var7, ob8.m7964h(lb5Var2, 8.0f));
                pw8.m8565b(strM2880a2, ni0.m7531R(ob8.m7975s(lb5Var2, 0.0f, 330.0f, 1), 6.0f, 0.0f, 2), jo7.m5801h(4288322202L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var7), 0L, null, new ir8(3), qu4.m8959o(19), 0, false, 0, 0, null, null, k93Var7, 25008, 48, 258920);
                k93Var4 = k93Var7;
                k93Var4.m6090p(true);
                qh1Var6 = qh1Var6;
                l12Var = l12Var6;
                i7 = i14;
                qh1Var8 = qh1Var18;
                mx0Var5 = mx0Var5;
                qh1Var7 = qh1Var7;
                uz0Var = uz0Var3;
                w73Var4 = w73Var6;
                list2 = list2;
                dc4Var = dc4Var;
                f = 1.0f;
            }
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) cc6Var, w73Var, (Object) m83Var, i, (byte) 19);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4002e(ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        k93Var2.m6067d0(-1489818471);
        int i2 = i | (k93Var2.m6070f(ob5Var) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
            long j = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.52f, j);
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(ob5Var, 1.0f), 16.0f, 0.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
            pw8.m8565b("зеркало", tc5.m10164g(k93Var2, ob5VarM11941P2, qh1Var, 1.0f, true), bc1.m1005c(0.72f, j), qu4.m8959o(14), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 24966, 24576, 245608);
            lq3.m6936b(hr3.m4698b((ae2) ud2.f35446E.getValue(), k93Var, 0), null, ob8.m7970n(lb5Var, 15.0f), jM1005c, k93Var, 3512, 0);
            lq3.m6936b(hr3.m4698b((ae2) ud2.f35445D.getValue(), k93Var, 0), null, ob8.m7970n(lb5Var, 17.0f), jM1005c, k93Var, 3512, 0);
            lq3.m6935a(jt4.m5862j(), null, ob8.m7970n(lb5Var, 16.0f), jM1005c, k93Var, 3504, 0);
            ov6.m8170A(k93Var, true, lb5Var, 4.0f, k93Var);
            pw8.m8565b("ста2тика", null, jM1005c, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 24966, 24576, 245610);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 14.0f));
            boolean z2 = true;
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
            k93Var2.m6065c0(753847642);
            for (pr3 pr3Var : zl5.m13005E(xo4.m12279n(), z14.m12826z(), ds7.m2460B())) {
                ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7970n(lb5Var, 31.0f), bc1.m1005c(0.075f, bc1.f2451e), ot7.f26218a);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P4);
                lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 14.0f), jM1005c, k93Var2, 3504, 0);
                k93Var2.m6090p(true);
                z2 = true;
            }
            boolean z3 = z2;
            ov6.m8196x(k93Var2, false, z3, z3);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 4);
        }
    }
}
