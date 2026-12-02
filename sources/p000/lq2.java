package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lq2 {

    /* JADX INFO: renamed from: a */
    public static final long f20229a = jo7.m5801h(4279703319L);

    /* JADX INFO: renamed from: b */
    public static final long f20230b = jo7.m5801h(4288190616L);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f20231c = 0;

    /* JADX INFO: renamed from: a */
    public static final void m6929a(r86 r86Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        int i2;
        dc4 dc4Var;
        dc4 dc4Var2;
        boolean z;
        k93 k93Var2 = k93Var;
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(2039067906);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(r86Var) : k93Var2.m6074h(r86Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 2048 : 1024;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            String strM2880a = ec4.m2880a((dl8) xj8.f40432N.getValue(), new Object[0], k93Var2);
            boolean z2 = !z14.m12812k(r86Var, r86.f30130d);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var3 = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var3);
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
            String strM2880a2 = ec4.m2880a((dl8) xj8.f40446Z.getValue(), new Object[0], k93Var2);
            long j = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(22);
            eu7 eu7Var = eu7.f8415a;
            ob5 ob5VarMo2574b = eu7Var.mo2574b(lb5Var, 1.0f, true);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new yf2((byte) 29);
                k93Var2.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a2, e38.m2744b(ob5VarMo2574b, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            ob5 ob5VarM7533T = ni0.m7533T(qp4.m8834C(ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), 0.0f, z2, null, new tr7(0), w73Var3, 5), 8.0f, 0.0f, 0.0f, 0.0f, 14);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(5.0f, true, new fr2((byte) 3)), lx0Var, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                dc4Var = dc4Var3;
                k93Var.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var3;
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            String strM2880a3 = ec4.m2880a((dl8) xj8.f40444X.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D2 = cp4.m1997D(k93Var);
            long jM8959o2 = qu4.m8959o(14);
            long j2 = f20230b;
            dc4 dc4Var4 = dc4Var;
            pw8.m8565b(strM2880a3, null, j2, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            lq3.m6935a(du4.m2532C(), null, ob8.m7970n(lb5Var, 18.0f), j2, k93Var, 3504, 0);
            xo4.m12268c(k93Var, ov6.m8179g(k93Var, true, true, lb5Var, 8.0f));
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a3 = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                dc4Var2 = dc4Var4;
                k93Var.m6080k(dc4Var2);
            } else {
                dc4Var2 = dc4Var4;
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a3);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            boolean zM6070f = k93Var.m6070f(strM2880a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0712t5(strM2880a, (byte) 15);
                k93Var.m6083l0(objM6051Q2);
            }
            dc4 dc4Var5 = dc4Var2;
            ob5 ob5VarM2814h = e72.m2814h(qp4.m8834C(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q2), 0.0f, false, null, new tr7(0), w73Var2, 7), ot7.f26218a);
            nk3 nk3Var = e65.f7205r;
            long j3 = f20229a;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, j3, nk3Var);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM11969p);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P4);
            lq3.m6935a(j15.m5459o(), null, ob8.m7970n(lb5Var, 23.0f), j, k93Var, 3504, 0);
            k93Var.m6090p(true);
            ob5 ob5VarM7531R = ni0.m7531R(C0863x8.m11969p(e72.m2814h(qp4.m8834C(ob8.m7964h(eu7Var.mo2574b(lb5Var, 1.0f, true), 48.0f), 0.0f, false, ec4.m2880a((dl8) xj8.f40439S.getValue(), new Object[0], k93Var), new tr7(0), w73Var, 3), ot7.m8136b(25.0f)), j3, nk3Var), 16.0f, 0.0f, 2);
            cu7 cu7VarM628a4 = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), lx0Var, k93Var, 54);
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a4);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P5);
            lq3.m6935a(m15.m7059t(), null, ob8.m7970n(lb5Var, 18.0f), j, k93Var, 3504, 0);
            String strM2880a4 = r86Var != null ? r86Var.f30132a : null;
            if (strM2880a4 == null) {
                k93Var.m6065c0(-993709671);
                z = false;
                strM2880a4 = ec4.m2880a((dl8) xj8.f40434O.getValue(), new Object[0], k93Var);
            } else {
                z = false;
                k93Var.m6065c0(-993710415);
            }
            k93Var.m6090p(z);
            pw8.m8565b(strM2880a4, eu7Var.mo2574b(lb5Var, 1.0f, true), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241512);
            k93Var2 = k93Var;
            lq3.m6935a(C0823w5.m11383t(), null, ob8.m7970n(lb5Var, 20.0f), j, k93Var2, 3504, 0);
            xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, true, true, lb5Var, 20.0f));
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf((Object) r86Var, w73Var, w73Var2, (i83) w73Var3, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x054d  */
    /* JADX WARN: Code duplicated, block: B:104:0x059d  */
    /* JADX WARN: Code duplicated, block: B:107:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:108:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x0668  */
    /* JADX WARN: Code duplicated, block: B:112:0x066a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0677  */
    /* JADX WARN: Code duplicated, block: B:116:0x0679  */
    /* JADX WARN: Code duplicated, block: B:122:0x0699  */
    /* JADX WARN: Code duplicated, block: B:125:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:127:0x06de  */
    /* JADX WARN: Code duplicated, block: B:130:0x0707  */
    /* JADX WARN: Code duplicated, block: B:131:0x070d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0730  */
    /* JADX WARN: Code duplicated, block: B:135:0x0733  */
    /* JADX WARN: Code duplicated, block: B:85:0x045b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0473  */
    /* JADX WARN: Code duplicated, block: B:88:0x0481  */
    /* JADX WARN: Code duplicated, block: B:89:0x0499  */
    /* JADX WARN: Code duplicated, block: B:91:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:93:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0515  */
    /* JADX WARN: Code duplicated, block: B:98:0x0545  */
    /* JADX INFO: renamed from: b */
    public static final void m6930b(final List list, final m83 m83Var, final w73 w73Var, final w73 w73Var2, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2;
        qe8 qe8Var;
        kz2 kz2Var;
        Object obj;
        final qe8 qe8Var2;
        final zo1 zo1Var;
        final ef5 ef5Var;
        final ef5 ef5Var2;
        C0769up c0769up;
        String str;
        long j;
        float f;
        C0769up c0769up2;
        lb5 lb5Var;
        k93 k93Var3;
        String strM2880a;
        dc4 dc4Var;
        ef5 ef5Var3;
        boolean zM6070f;
        Object objM6051Q;
        k93 k93Var4;
        boolean z;
        boolean z2;
        boolean zM6070f2;
        Object objM6051Q2;
        dc4 dc4Var2;
        boolean z3;
        long j2;
        long j3;
        Object objM6051Q3;
        list.getClass();
        m83Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-784744305);
        int i2 = i | (k93Var.m6070f(list) ? 4 : 2) | (k93Var.m6070f(m83Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            final vv8 vv8VarM9649D = s85.m9649D(null, k93Var, 0, 3);
            Object objM6051Q4 = k93Var.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (objM6051Q4 == c0769up3) {
                objM6051Q4 = new qz2();
                k93Var.m6083l0(objM6051Q4);
            }
            qz2 qz2Var = (qz2) objM6051Q4;
            qe8 qe8Var3 = (qe8) k93Var.m6078j(oj1.f25534q);
            kz2 kz2Var2 = (kz2) k93Var.m6078j(oj1.f25526i);
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up3) {
                objM6051Q5 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q5);
            }
            zo1 zo1Var2 = (zo1) objM6051Q5;
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up3) {
                objM6051Q6 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q6);
            }
            ef5 ef5Var4 = (ef5) objM6051Q6;
            Object objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == c0769up3) {
                objM6051Q7 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q7);
            }
            ef5 ef5Var5 = (ef5) objM6051Q7;
            String strM2880a2 = ec4.m2880a((dl8) xj8.f40441U.getValue(), new Object[0], k93Var);
            String string = nl8.m7639L0(vv8VarM9649D.m11142b().f37527k).toString();
            boolean zM6932d = m6932d(string, list);
            boolean z4 = (string.length() <= 0 || zM6932d || ((Boolean) ef5Var4.getValue()).booleanValue()) ? false : true;
            boolean zM6070f3 = k93Var.m6070f(qe8Var3) | k93Var.m6074h(kz2Var2);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q8 == c0769up3) {
                objM6051Q8 = new C0656rn(ef5Var4, qe8Var3, kz2Var2, w73Var2, w73Var);
                qe8Var = qe8Var3;
                kz2Var = kz2Var2;
                k93Var.m6083l0(objM6051Q8);
            } else {
                kz2Var = kz2Var2;
                qe8Var = qe8Var3;
            }
            du4.m2541a(0, (w73) objM6051Q8, k93Var);
            Object objM6051Q9 = k93Var.m6051Q();
            if (objM6051Q9 == c0769up3) {
                objM6051Q9 = new C0461me(qz2Var, null, (byte) 2);
                k93Var.m6083l0(objM6051Q9);
            }
            ni0.m7556k((m83) objM6051Q9, k93Var, qz2Var);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10112q, false);
            qe8 qe8Var4 = qe8Var;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            dc4 dc4Var3 = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(dc4Var3);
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
            uz0 uz0Var = uz0.f36301a;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarMo10593a = uz0Var.mo10593a(lb5Var2);
            long j4 = bc1.f2448b;
            long jM1005c = bc1.m1005c(0.76f, j4);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarMo10593a, jM1005c, nk3Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (objM6051Q10 == c0769up3) {
                objM6051Q10 = vs1.f37503c;
                k93Var.m6083l0(objM6051Q10);
            }
            qz0.m9034a(bp8.m1243a(ob5VarM11969p, dc9.f5870a, (PointerInputEventHandler) objM6051Q10), k93Var, 0);
            ob5 ob5VarM7529P = ni0.m7529P(ld0.m6747Q(ob8.m7962f(lb5Var2, 1.0f), ld0.m6740H(k93Var), false, 14), 16.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7529P);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var3);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            byte b = 0;
            String strM2880a3 = ec4.m2880a((dl8) xj8.f40438R.getValue(), new Object[0], k93Var);
            long j5 = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            p13 p13Var = p13.f26603o;
            long jM8959o = qu4.m8959o(22);
            Object objM6051Q11 = k93Var.m6051Q();
            if (objM6051Q11 == c0769up3) {
                objM6051Q11 = new iq2(b);
                k93Var.m6083l0(objM6051Q11);
            }
            final kz2 kz2Var3 = kz2Var;
            C0769up c0769up4 = c0769up3;
            pw8.m8565b(strM2880a3, e38.m2744b(lb5Var2, false, (y73) objM6051Q11), j5, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 8.0f));
            String strM2880a4 = ec4.m2880a((dl8) xj8.f40445Y.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D2 = cp4.m1997D(k93Var);
            long jM8959o2 = qu4.m8959o(14);
            long j6 = f20230b;
            pw8.m8565b(strM2880a4, null, j6, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 20.0f));
            mt7 mt7VarM8136b = ot7.m8136b(26.0f);
            xu2 xu2Var = new xu2(new n15(40));
            boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
            fv7 fv7Var = fv7.f10101f0;
            lx8 lx8Var = new lx8(j5, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j5);
            u74 u74Var = new u74(3, 0, 7, 118);
            int i3 = i2 & 14;
            int i4 = i2 & 112;
            boolean zM6070f4 = k93Var.m6070f(vv8VarM9649D) | (i3 == 4) | k93Var.m6074h(zo1Var2) | (i4 == 32) | k93Var.m6070f(qe8Var4) | k93Var.m6074h(kz2Var3);
            Object objM6051Q12 = k93Var.m6051Q();
            if (zM6070f4) {
                qe8Var2 = qe8Var4;
                zo1Var = zo1Var2;
                ef5Var = ef5Var4;
                ef5Var2 = ef5Var5;
                c0769up = c0769up4;
                str = null;
                j = j5;
                f = 1.0f;
                obj = new p74() { // from class: jq2
                    @Override // p000.p74
                    /* JADX INFO: renamed from: a */
                    public final void mo5831a(it8 it8Var) {
                        lq2.m6933e(vv8VarM9649D, zo1Var, ef5Var, list, m83Var, qe8Var2, kz2Var3, w73Var2, w73Var, ef5Var2);
                    }
                };
                kz2Var3 = kz2Var3;
                k93Var.m6083l0(obj);
            } else if (objM6051Q12 == c0769up4) {
                c0769up4 = c0769up4;
                qe8Var2 = qe8Var4;
                zo1Var = zo1Var2;
                ef5Var = ef5Var4;
                ef5Var2 = ef5Var5;
                c0769up = c0769up4;
                str = null;
                j = j5;
                f = 1.0f;
                obj = new p74() { // from class: jq2
                    @Override // p000.p74
                    /* JADX INFO: renamed from: a */
                    public final void mo5831a(it8 it8Var) {
                        lq2.m6933e(vv8VarM9649D, zo1Var, ef5Var, list, m83Var, qe8Var2, kz2Var3, w73Var2, w73Var, ef5Var2);
                    }
                };
                kz2Var3 = kz2Var3;
                k93Var.m6083l0(obj);
            } else {
                c0769up = c0769up4;
                obj = objM6051Q12;
                zo1Var = zo1Var2;
                ef5Var2 = ef5Var5;
                str = null;
                qe8Var2 = qe8Var4;
                ef5Var = ef5Var4;
                j = j5;
                f = 1.0f;
            }
            p74 p74Var = (p74) obj;
            ob5 ob5VarM2814h = e72.m2814h(kf2.m6236p(ob8.m7966j(ob8.m7962f(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03e3: INVOKE (r4v16 'ob5VarM2814h' ob5) = 
                  (wrap ob5:0x03df: INVOKE 
                  (wrap ob5:0x03db: INVOKE 
                  (wrap ob5:0x03d3: INVOKE (r22v1 ?? I:??[OBJECT, ARRAY]), (r15v14 'f' float) STATIC call: ob8.f(ob5, float):ob5 A[MD:(ob5, float):ob5 (m), WRAPPED] (LINE:980))
                  (52.0f float)
                  (0.0f float)
                  (2 int)
                 STATIC call: ob8.j(ob5, float, float, int):ob5 A[MD:(ob5, float, float, int):ob5 (m), WRAPPED] (LINE:988))
                  (r13v2 'qz2Var' qz2)
                 STATIC call: kf2.p(ob5, qz2):ob5 A[MD:(ob5, qz2):ob5 (m), WRAPPED] (LINE:992))
                  (r13v9 'mt7VarM8136b' mt7)
                 STATIC call: e72.h(ob5, k78):ob5 A[DECLARE_VAR, MD:(ob5, k78):ob5 (m)] (LINE:996) in method: lq2.b(java.util.List, m83, w73, w73, ob5, k93, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v1 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1938
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.lq2.m6930b(java.util.List, m83, w73, w73, ob5, k93, int):void");
        }

        /* JADX INFO: renamed from: c */
        public static final void m6931c(qe8 qe8Var, kz2 kz2Var, w73 w73Var, w73 w73Var2, boolean z) {
            if (qe8Var != null) {
                ((u32) qe8Var).m10600a();
            }
            kz2.m6429a(kz2Var);
            if (z) {
                w73Var.mo240b();
            } else {
                w73Var2.mo240b();
            }
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m6932d(String str, List list) {
            if (list != null && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (ul8.m10755S(((r86) it.next()).f30132a, str, true)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public static final void m6933e(vv8 vv8Var, zo1 zo1Var, ef5 ef5Var, List list, m83 m83Var, qe8 qe8Var, kz2 kz2Var, w73 w73Var, w73 w73Var2, ef5 ef5Var2) {
            String string = nl8.m7639L0(vv8Var.m11142b().f37527k).toString();
            if (((Boolean) ef5Var.getValue()).booleanValue() || string.length() == 0 || m6932d(string, list)) {
                return;
            }
            ef5Var.setValue(Boolean.TRUE);
            e65.m2776G(zo1Var, null, null, new h60(m83Var, string, qe8Var, kz2Var, w73Var, w73Var2, ef5Var2, ef5Var, (nn1) null), 3);
        }

        /* JADX INFO: renamed from: f */
        public static final void m6934f(List list, r86 r86Var, w73 w73Var, final y73 y73Var, w73 w73Var2, ob5 ob5Var, final y73 y73Var2, r86 r86Var2, boolean z, k93 k93Var, int i) {
            int i2;
            lb5 lb5Var;
            float f;
            lb5 lb5Var2;
            boolean z2;
            boolean z3;
            boolean z4;
            k93 k93Var2 = k93Var;
            qh1 qh1Var = fv7.f10073D;
            qh1 qh1Var2 = fv7.f10076G;
            qh1 qh1Var3 = fv7.f10074E;
            qh1 qh1Var4 = fv7.f10075F;
            C0853wz c0853wz = r00.f29640a;
            lx0 lx0Var = fv7.f10115t;
            list.getClass();
            w73Var.getClass();
            y73Var.getClass();
            w73Var2.getClass();
            k93Var2.m6067d0(-1167021895);
            if ((i & 6) == 0) {
                i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(list) : k93Var2.m6074h(list) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= (i & 64) == 0 ? k93Var2.m6070f(r86Var) : k93Var2.m6074h(r86Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= k93Var2.m6074h(w73Var) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= k93Var2.m6074h(y73Var) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= k93Var2.m6074h(w73Var2) ? 16384 : 8192;
            }
            if ((i & 196608) == 0) {
                i2 |= k93Var2.m6070f(ob5Var) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i2 |= k93Var2.m6074h(y73Var2) ? 1048576 : 524288;
            }
            if ((i & 12582912) == 0) {
                i2 |= (i & 16777216) == 0 ? k93Var2.m6070f(r86Var2) : k93Var2.m6074h(r86Var2) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i2 |= k93Var2.m6072g(z) ? 67108864 : 33554432;
            }
            int i3 = i2;
            if (k93Var2.m6053T(i3 & 1, (i3 & 38347923) != 38347922)) {
                String strM2880a = ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var2);
                ob5 ob5VarM7531R = ni0.m7531R(ob5Var, 16.0f, 0.0f, 2);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                int i4 = i3;
                boolean z5 = k93Var2.f17469S;
                dc4 dc4Var = te4.f33812a0;
                if (z5) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
                ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
                cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                lb5 lb5Var3 = lb5.f19503i;
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var3);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var3, 48.0f);
                boolean zM6070f = k93Var2.m6070f(strM2880a);
                Object objM6051Q = k93Var2.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = new C0712t5(strM2880a, (byte) 17);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM8834C = qp4.m8834C(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), 0.0f, false, null, new tr7(0), w73Var, 7);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM8834C);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
                pr3 pr3VarM787y = b04.m787y();
                ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var3, 23.0f);
                long j = bc1.f2451e;
                byte b = 2;
                lx0 lx0Var2 = lx0Var;
                lb5 lb5Var4 = lb5Var3;
                C0853wz c0853wz2 = c0853wz;
                lq3.m6935a(pr3VarM787y, null, ob5VarM7970n2, j, k93Var2, 3504, 0);
                k93Var2.m6090p(true);
                String strM2880a2 = ec4.m2880a((dl8) xj8.f40443W.getValue(), new Object[0], k93Var2);
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                long jM8959o = qu4.m8959o(22);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new iq2(b);
                    k93Var2.m6083l0(objM6051Q2);
                }
                pw8.m8565b(strM2880a2, e38.m2744b(lb5Var4, false, (y73) objM6051Q2), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                k93 k93Var3 = k93Var;
                ov6.m8170A(k93Var3, true, lb5Var4, 12.0f, k93Var3);
                ob5 ob5VarM4228G = gp4.m4228G(lb5Var4);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), kx0Var, k93Var3, 6);
                int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l4 = k93Var3.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM4228G);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var3, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var3, qh1Var2, k93Var3);
                Iterator itM8190r = ov6.m8190r(k93Var3, ob5VarM11941P4, qh1Var, -1674001249, list);
                while (itM8190r.hasNext()) {
                    final r86 r86Var3 = (r86) itM8190r.next();
                    boolean zM12812k = z14.m12812k(r86Var3, r86Var);
                    boolean zM12812k2 = z14.m12812k(r86Var3, r86Var2);
                    Iterator it = itM8190r;
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7962f(lb5Var4, 1.0f), ot7.m8136b(24.0f)), zM12812k ? f20229a : bc1.f2454h, e65.f7205r);
                    lx0 lx0Var3 = lx0Var2;
                    C0853wz c0853wz3 = c0853wz2;
                    cu7 cu7VarM628a2 = au7.m628a(c0853wz3, lx0Var3, k93Var3, 48);
                    int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l5 = k93Var3.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    lb5 lb5Var5 = lb5Var4;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var3, cu7VarM628a2);
                    tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var3, qh1Var2, k93Var3);
                    tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P5);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    ob5 ob5VarM7966j = ob8.m7966j(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    boolean zM6072g = k93Var3.m6072g(zM12812k);
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6072g || objM6051Q3 == c0769up) {
                        objM6051Q3 = new h20((byte) 7, zM12812k);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM7966j, false, (y73) objM6051Q3);
                    boolean z6 = !zM12812k2;
                    tr7 tr7Var = new tr7(3);
                    int i5 = i4;
                    boolean zM6074h = ((i5 & 7168) == 2048) | k93Var3.m6074h(r86Var3);
                    Object objM6051Q4 = k93Var3.m6051Q();
                    if (zM6074h || objM6051Q4 == c0769up) {
                        final byte b2 = 0;
                        objM6051Q4 = new w73() { // from class: gq2
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b3 = b2;
                                dc9 dc9Var = dc9.f5870a;
                                r86 r86Var4 = r86Var3;
                                y73 y73Var3 = y73Var;
                                switch (b3) {
                                    case 0:
                                        y73Var3.mo37c(r86Var4);
                                        break;
                                    default:
                                        y73Var3.mo37c(r86Var4);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                        k93Var3.m6083l0(objM6051Q4);
                    }
                    i4 = i5;
                    ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(ob5VarM2744b, 0.0f, z6, null, tr7Var, (w73) objM6051Q4, 5), 16.0f, 8.0f);
                    cu7 cu7VarM628a3 = au7.m628a(c0853wz3, lx0Var3, k93Var3, 48);
                    int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l6 = k93Var3.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var3, cu7VarM628a3);
                    tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var3, qh1Var2, k93Var3);
                    tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P6);
                    String str = r86Var3.f30132a;
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    long j2 = bc1.f2451e;
                    pw8.m8565b(str, if4Var, j2, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241512);
                    k93Var3 = k93Var;
                    if (zM12812k) {
                        k93Var3.m6065c0(-1648916458);
                        lb5Var2 = lb5Var5;
                        lq3.m6935a(dz0.m2641V(), null, ob8.m7970n(lb5Var5, 19.0f), j2, k93Var3, 3504, 0);
                        z2 = false;
                    } else {
                        lb5Var2 = lb5Var5;
                        z2 = false;
                        k93Var3.m6065c0(423268470);
                    }
                    k93Var3.m6090p(z2);
                    k93Var3.m6090p(true);
                    if (r86.f30131e.contains(r86Var3)) {
                        z3 = true;
                        k93Var3.m6065c0(-657164582);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-658008340);
                        String strM2880a3 = ec4.m2880a((dl8) xj8.f40436P.getValue(), new Object[]{r86Var3.f30132a}, k93Var3);
                        ob5 ob5VarM7970n3 = ob8.m7970n(lb5Var2, 48.0f);
                        boolean zM6070f2 = k93Var3.m6070f(strM2880a3);
                        Object objM6051Q5 = k93Var3.m6051Q();
                        if (zM6070f2 || objM6051Q5 == c0769up) {
                            objM6051Q5 = new C0712t5(strM2880a3, (byte) 14);
                            k93Var3.m6083l0(objM6051Q5);
                        }
                        ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7970n3, false, (y73) objM6051Q5);
                        boolean z7 = r86Var2 == null;
                        tr7 tr7Var2 = new tr7(0);
                        boolean zM6074h2 = ((i4 & 3670016) == 1048576) | k93Var3.m6074h(r86Var3);
                        Object objM6051Q6 = k93Var3.m6051Q();
                        if (zM6074h2 || objM6051Q6 == c0769up) {
                            final byte b3 = 1;
                            objM6051Q6 = new w73() { // from class: gq2
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    byte b4 = b3;
                                    dc9 dc9Var = dc9.f5870a;
                                    r86 r86Var4 = r86Var3;
                                    y73 y73Var3 = y73Var2;
                                    switch (b4) {
                                        case 0:
                                            y73Var3.mo37c(r86Var4);
                                            break;
                                        default:
                                            y73Var3.mo37c(r86Var4);
                                            break;
                                    }
                                    return dc9Var;
                                }
                            };
                            k93Var3.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM8834C2 = qp4.m8834C(ob5VarM2744b2, 0.0f, z7, null, tr7Var2, (w73) objM6051Q6, 5);
                        s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode7 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l7 = k93Var3.m6082l();
                        ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, ob5VarM8834C2);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var3, s15VarM9036c2);
                        tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l7);
                        ml1.m7232t(iHashCode7, k93Var3, qh1Var2, k93Var3);
                        tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P7);
                        if (zM12812k2) {
                            k93Var3.m6065c0(2053770433);
                            la7.m6675a(ob8.m7970n(lb5Var2, 16.0f), f20230b, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                            k93Var3 = k93Var;
                            z4 = false;
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(2053926983);
                            lq3.m6935a(e72.m2820n(), null, ob8.m7970n(lb5Var2, 20.0f), f20230b, k93Var3, 3504, 0);
                            z4 = false;
                            k93Var3.m6090p(false);
                        }
                        z3 = true;
                        k93Var3.m6090p(true);
                        k93Var3.m6090p(z4);
                    }
                    k93Var3.m6090p(z3);
                    lx0Var2 = lx0Var3;
                    c0853wz2 = c0853wz3;
                    itM8190r = it;
                    lb5Var4 = lb5Var2;
                }
                lb5 lb5Var6 = lb5Var4;
                lx0 lx0Var4 = lx0Var2;
                k93Var3.m6090p(false);
                k93Var3.m6090p(true);
                if (z) {
                    k93Var3.m6065c0(-1332501123);
                    String strM2880a4 = ec4.m2880a((dl8) xj8.f40437Q.getValue(), new Object[0], k93Var3);
                    long jM5801h = jo7.m5801h(4294941852L);
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var3);
                    long jM8959o2 = qu4.m8959o(13);
                    ob5 ob5VarM7533T = ni0.m7533T(lb5Var6, 16.0f, 8.0f, 0.0f, 0.0f, 12);
                    lb5Var = lb5Var6;
                    Object objM6051Q7 = k93Var3.m6051Q();
                    if (objM6051Q7 == c0769up) {
                        objM6051Q7 = new yf2((byte) 28);
                        k93Var3.m6083l0(objM6051Q7);
                    }
                    f = 8.0f;
                    pw8.m8565b(strM2880a4, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q7), jM5801h, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                    k93Var.m6090p(false);
                } else {
                    lb5Var = lb5Var6;
                    f = 8.0f;
                    k93Var3.m6065c0(-1332162541);
                    k93Var3.m6090p(false);
                }
                ob5 ob5VarM7533T2 = ni0.m7533T(ni0.m7531R(lb5Var, 12.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 14.0f, 5);
                long j3 = bc1.f2451e;
                fy5.m3815d(ob5VarM7533T2, 0.0f, bc1.m1005c(0.07f, j3), k93Var, 390, 2);
                ob5 ob5VarM7531R2 = ni0.m7531R(qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 48.0f, 0.0f, 2), 0.0f, false, null, new tr7(0), w73Var2, 7), f, 0.0f, 2);
                cu7 cu7VarM628a4 = au7.m628a(new C0964zz(f, true, new fr2((byte) 3)), lx0Var4, k93Var, 54);
                int iHashCode8 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l8 = k93Var.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var, ob5VarM7531R2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a4);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l8);
                ml1.m7232t(iHashCode8, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P8);
                lq3.m6935a(j15.m5459o(), null, ob8.m7970n(lb5Var, 18.0f), j3, k93Var, 3504, 0);
                pw8.m8565b(ec4.m2880a((dl8) xj8.f40432N.getValue(), new Object[0], k93Var), null, j3, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
            } else {
                k93Var2.m6056W();
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new hq2(list, r86Var, w73Var, y73Var, w73Var2, ob5Var, y73Var2, r86Var2, z, i);
            }
        }
    }
