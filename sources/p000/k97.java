package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k97 {

    /* JADX INFO: renamed from: a */
    public static final long f17502a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f17503b = jo7.m5801h(4279571733L);

    /* JADX INFO: renamed from: c */
    public static final float f17504c = 290.0f;

    /* JADX INFO: renamed from: d */
    public static final float f17505d = 820.0f;

    /* JADX INFO: renamed from: e */
    public static final float f17506e = 310.0f;

    /* JADX INFO: renamed from: f */
    public static final float f17507f = 560.0f;

    /* JADX INFO: renamed from: a */
    public static final void m6102a(String str, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(332762011);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z || objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean z2 = i3 == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == obj) {
                objM6051Q2 = l14.m6454a(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            C0585pr c0585pr = (C0585pr) objM6051Q2;
            Boolean bool = (Boolean) ef5Var.getValue();
            bool.booleanValue();
            boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(c0585pr);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj) {
                objM6051Q3 = new zs5(c0585pr, ef5Var, null, (byte) 2);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7558l(bool, str, (m83) objM6051Q3, k93Var);
            boolean zM6074h = k93Var.m6074h(c0585pr);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new z63(c0585pr, (byte) 3);
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5Var, (y73) objM6051Q4);
            boolean zM6070f2 = k93Var.m6070f(ef5Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == obj) {
                objM6051Q5 = new v26(ef5Var, (byte) 18);
                k93Var.m6083l0(objM6051Q5);
            }
            y73 y73Var = (y73) objM6051Q5;
            boolean zM6070f3 = k93Var.m6070f(ef5Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == obj) {
                objM6051Q6 = new v26(ef5Var, (byte) 19);
                k93Var.m6083l0(objM6051Q6);
            }
            l14.m6457d(str, null, ob5VarM12788B, y73Var, (y73) objM6051Q6, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, i3 | 12582960, 0, 8008);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6103b(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
        int i2;
        k93Var.m6067d0(-1915457161);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM2498q = ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var, 46.0f), ot7.f26218a), jo7.m5801h(4286019447L), e65.f7205r), false, null, null, w73Var, 15);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2498q);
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
            lq3.m6935a(z14.m12824x(), ec4.m2880a((dl8) oj8.f25679t0.getValue(), new Object[0], k93Var), ob8.m7970n(lb5.f19503i, 25.0f), bc1.f2451e, k93Var, 3456, 0);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ev3(w73Var, ob5Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:262:0x087a  */
    /* JADX INFO: renamed from: c */
    public static final void m6104c(final m77 m77Var, final boolean z, final v27 v27Var, boolean z2, final boolean z3, final uk5 uk5Var, final float f, final w73 w73Var, final w73 w73Var2, final v67 v67Var, final y73 y73Var, final w73 w73Var3, final w73 w73Var4, jy7 jy7Var, final y73 y73Var2, final m83 m83Var, final w73 w73Var5, final w73 w73Var6, final w73 w73Var7, final y73 y73Var3, final y73 y73Var4, final e57 e57Var, final w73 w73Var8, final w73 w73Var9, final boolean z4, final boolean z5, final Boolean bool, k93 k93Var, final int i) throws Exception {
        boolean z6;
        final jy7 jy7Var2;
        jy7 jy7VarM6740H;
        int i2;
        ch0 ch0Var;
        float f2;
        float f3;
        long j;
        v27 v27Var2;
        String strM2880a;
        boolean z7;
        float f4;
        m77Var.getClass();
        boolean z8 = m77Var.f20981j;
        w73Var.getClass();
        w73Var2.getClass();
        v67Var.getClass();
        y73Var.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(671996629);
        int i3 = i | ((i & 8) == 0 ? k93Var.m6070f(m77Var) : k93Var.m6074h(m77Var) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6070f(v27Var) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024) | (k93Var.m6072g(z3) ? 16384 : 8192) | (k93Var.m6070f(uk5Var) ? 131072 : 65536) | (k93Var.m6064c(f) ? 1048576 : 524288) | (k93Var.m6074h(w73Var) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var2) ? 67108864 : 33554432) | (k93Var.m6070f(v67Var) ? 536870912 : 268435456);
        int i4 = (k93Var.m6074h(y73Var) ? 4 : 2) | (k93Var.m6074h(w73Var3) ? 32 : 16) | (k93Var.m6074h(w73Var4) ? 256 : 128) | 1024 | (k93Var.m6074h(y73Var2) ? 16384 : 8192) | (k93Var.m6074h(m83Var) ? 131072 : 65536) | (k93Var.m6074h(w73Var5) ? 1048576 : 524288) | (k93Var.m6074h(w73Var6) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var7) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var3) ? 536870912 : 268435456);
        int i5 = (k93Var.m6074h(y73Var4) ? 4 : 2) | (k93Var.m6070f(e57Var) ? 32 : 16) | (k93Var.m6074h(w73Var8) ? 256 : 128) | (k93Var.m6074h(w73Var9) ? 2048 : 1024) | (k93Var.m6072g(z4) ? 16384 : 8192) | (k93Var.m6072g(z5) ? 131072 : 65536) | (k93Var.m6070f(bool) ? 1048576 : 524288);
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 599187) == 599186) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7VarM6740H = ld0.m6740H(k93Var);
                i2 = i4 & (-7169);
            } else {
                k93Var.m6056W();
                i2 = i4 & (-7169);
                jy7VarM6740H = jy7Var;
            }
            k93Var.m6091q();
            String str = m77Var.f20976e;
            if (str == null || nl8.m7654p0(str)) {
                str = null;
            }
            long j2 = str == null ? f17503b : f17502a;
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = z14.m12814m(s05.m9513l(k93Var).f24123f, k93Var).m11163d() + 18.0f + 46.0f;
            int i6 = i2;
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            String str2 = str;
            float f5 = f17504c;
            int iMo849H0 = e42Var.mo849H0((f5 + 24.0f) - fM11163d);
            boolean zM6070f = k93Var.m6070f(jy7VarM6740H) | k93Var.m6066d(iMo849H0);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = ae8.m271b(new n50(jy7VarM6740H, iMo849H0, (byte) 1));
                k93Var.m6083l0(objM6051Q);
            }
            jg8 jg8Var = (jg8) objM6051Q;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) jg8Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11780Q(180, 0, null, 6), "profile-compact-title", k93Var, 3120, 20);
            k93 k93Var2 = k93Var;
            dd3 dd3VarM4473a = hd3.m4473a(k93Var2);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) objM6051Q2;
            boolean zM6070f2 = k93Var2.m6070f(dd3VarM4473a);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new nb3(dd3VarM4473a, new pp6(ef5Var, (byte) 19));
                k93Var2.m6083l0(objM6051Q3);
            }
            nb3 nb3Var = (nb3) objM6051Q3;
            lb5 lb5Var = lb5.f19503i;
            jy7 jy7Var3 = jy7VarM6740H;
            ob5 ob5VarM11970q = C0863x8.m11970q(j2, ob8.m7960d(lb5Var, 1.0f));
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(kf2.m6238r(k93Var2));
            n16 n16VarM6100z = k93Var2.m6100z();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11970q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean zM6038D = k93Var2.m6038D();
            dc4 dc4Var = te4.f33812a0;
            if (zM6038D) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6100z);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (objM6051Q4 == c0769up) {
                objM6051Q4 = new v26(ef5Var, (byte) 16);
                k93Var2.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM7846Q = o99.m7846Q(ob5VarM7960d, (y73) objM6051Q4);
            boolean zM6070f3 = k93Var2.m6070f(jy7Var3);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q5 == c0769up) {
                objM6051Q5 = new g50(jy7Var3, (byte) 5);
                k93Var2.m6083l0(objM6051Q5);
            }
            w73 w73Var10 = (w73) objM6051Q5;
            ob5VarM7846Q.getClass();
            dd3VarM4473a.getClass();
            w73Var10.getClass();
            ob5 ob5VarM6747Q = ld0.m6747Q(C0863x8.m11970q(j2, v15.m10873E(ob5VarM7846Q, dd3VarM4473a, w73Var10)), jy7Var3, false, 14);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode2 = Long.hashCode(kf2.m6238r(k93Var2));
            n16 n16VarM6100z2 = k93Var2.m6100z();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM6747Q);
            k93Var2.m6071f0();
            if (k93Var2.m6038D()) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6100z2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(kf2.m6238r(k93Var2));
            n16 n16VarM6100z3 = k93Var2.m6100z();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            k93Var2.m6071f0();
            if (k93Var2.m6038D()) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6100z3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            uz0 uz0Var = uz0.f36301a;
            if (str2 == null) {
                k93Var2.m6065c0(295778641);
                k93Var2.m6094t();
            } else {
                k93Var2.m6065c0(295778642);
                ka5.m6132b(str2, f17502a, f17506e, f17507f, f17505d, ob8.m7976t(uz0Var.mo10593a(lb5Var), fv7.f10114s, true), 0.65f, 1.0f, pq3.f27674j, null, null, null, true, k93Var2, 114847152, 384, 3584);
                k93Var2 = k93Var2;
                k93Var2.m6094t();
            }
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode4 = Long.hashCode(kf2.m6238r(k93Var2));
            n16 n16VarM6100z4 = k93Var2.m6100z();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.m6038D()) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6100z4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), f5);
            s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
            int iHashCode5 = Long.hashCode(kf2.m6238r(k93Var2));
            n16 n16VarM6100z5 = k93Var2.m6100z();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7964h);
            k93Var2.m6071f0();
            if (k93Var2.m6038D()) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c3);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6100z5);
            ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
            String str3 = m77Var.f20975d;
            String str4 = m77Var.f20973b;
            if (e57Var == null || (ch0Var = e57Var.f7154d) == null) {
                ch0Var = new ch0((eh0) null, (List) (0 == true ? 1 : 0), 7);
            }
            ch0 ch0Var2 = ch0Var;
            List list = e57Var != null ? e57Var.f7155e : null;
            if (list == null) {
                list = wn2.f38991i;
            }
            ob5 ob5VarM7970n = ob8.m7970n(ni0.m7533T(uz0Var.m10834b(lb5Var, fv7.f10111p), 22.0f, 0.0f, 0.0f, 0.0f, 14), 88.0f);
            bh0 bh0Var = ch0.Companion;
            m15.m7047h(str3, str4, ch0Var2, list, ob5VarM7970n, k93Var, 512, 0);
            k93 k93Var3 = k93Var;
            k93Var3.m6093s();
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 20.0f, 0.0f, 2);
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var3, 0);
            int iHashCode6 = Long.hashCode(kf2.m6238r(k93Var3));
            n16 n16VarM6100z6 = k93Var3.m6100z();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM7531R);
            k93Var3.m6071f0();
            if (k93Var3.m6038D()) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a3);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6100z6);
            ml1.m7232t(iHashCode6, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P6);
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 24.0f));
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            lx0 lx0Var = fv7.f10115t;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
            int iHashCode7 = Long.hashCode(kf2.m6238r(k93Var3));
            n16 n16VarM6100z7 = k93Var3.m6100z();
            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, ob5VarM7962f2);
            k93Var3.m6071f0();
            if (k93Var3.m6038D()) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6100z7);
            ml1.m7232t(iHashCode7, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P7);
            if (m77Var.f20984m) {
                k93Var3.m6065c0(711368428);
                lq3.m6935a(lq4.m6953n(), ec4.m2880a((dl8) gj8.f11302z.getValue(), new Object[0], k93Var3), ob8.m7970n(lb5Var, 25.0f), bc1.f2451e, k93Var3, 3456, 0);
                k93Var3 = k93Var3;
                xo4.m12268c(k93Var3, ob8.m7970n(lb5Var, 8.0f));
                k93Var3.m6094t();
            } else {
                k93Var3.m6065c0(711817215);
                k93Var3.m6094t();
            }
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f3 = Float.MAX_VALUE;
                f2 = Float.MAX_VALUE;
            } else {
                f2 = Float.MAX_VALUE;
                f3 = 1.0f;
            }
            if4 if4Var = new if4(f3, true);
            cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var3, 48);
            int iHashCode8 = Long.hashCode(kf2.m6238r(k93Var3));
            n16 n16VarM6100z8 = k93Var3.m6100z();
            ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var3, if4Var);
            k93Var3.m6071f0();
            if (k93Var3.m6038D()) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6100z8);
            ml1.m7232t(iHashCode8, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P8);
            String str5 = m77Var.f20973b;
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var2 = new if4(1.0f > f2 ? f2 : 1.0f, false);
            long j3 = bc1.f2451e;
            pw8.m8565b(str5, if4Var2, j3, qu4.m8959o(24), null, p13.f26601m, cp4.m1996C(k93Var), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var, 1597824, 24960, 241448);
            ex6 ex6VarM9486A = s05.m9486A(m77Var.f20986o, m77Var.f20983l, 0L, 4);
            if (ex6VarM9486A != ex6.f8569i) {
                k93Var.m6065c0(68046991);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                f95.m3333a(ex6VarM9486A, ob8.m7970n(lb5Var, 21.0f), k93Var, 48);
                k93Var.m6094t();
            } else {
                k93Var.m6065c0(68219971);
                k93Var.m6094t();
            }
            k93Var.m6093s();
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 8.0f));
            s85.m9656c(m77Var.f20972a, m77Var.f20981j, v27Var, z2, null, z5, bool, k93Var, (i3 & 8064) | (i5 & 458752) | (i5 & 3670016));
            k93Var.m6093s();
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            boolean zM10761Y = ul8.m10761Y(m77Var.f20974c, "@", false);
            String strM11686e = m77Var.f20974c;
            if (!zM10761Y) {
                strM11686e = wv8.m11686e("@", strM11686e);
            }
            pw8.m8565b(strM11686e, null, j3, qu4.m8959o(17), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261930);
            k93 k93Var4 = k93Var;
            String str6 = m77Var.f20977f;
            if (str6 == null || nl8.m7654p0(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                k93Var4.m6065c0(-1197828812);
                k93Var4.m6094t();
                j = j3;
            } else {
                tc5.m10179v(k93Var4, -1197828811, lb5Var, 24.0f, k93Var4);
                boolean zM6070f4 = k93Var4.m6070f(str6);
                Object objM6051Q6 = k93Var4.m6051Q();
                if (zM6070f4 || objM6051Q6 == c0769up) {
                    objM6051Q6 = jg9.m5696a(str6);
                    k93Var4.m6083l0(objM6051Q6);
                }
                j = j3;
                pw8.m8566c((C0699st) objM6051Q6, null, jo7.m5801h(4290098613L), qu4.m8959o(16), null, cp4.m1997D(k93Var4), 0L, null, 0L, 0, false, 0, 0, null, null, null, k93Var, 24960, 0, 524138);
                k93Var4 = k93Var;
                k93Var4.m6094t();
            }
            xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 36.0f));
            cu7 cu7VarM628a3 = au7.m628a(new C0964zz(44.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var4, 6);
            int iHashCode9 = Long.hashCode(kf2.m6238r(k93Var4));
            n16 n16VarM6100z9 = k93Var4.m6100z();
            ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var4, lb5Var);
            k93Var4.m6071f0();
            if (k93Var4.m6038D()) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, cu7VarM628a3);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6100z9);
            ml1.m7232t(iHashCode9, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P9);
            m6105d(m77Var.f20978g, ec4.m2880a(xj8.m12211b(), new Object[0], k93Var4), w73Var6, k93Var4, (i6 >> 15) & 896);
            m6105d(m77Var.f20979h, ec4.m2880a((dl8) xj8.f40494x0.getValue(), new Object[0], k93Var4), w73Var7, k93Var4, (i6 >> 18) & 896);
            k93Var4.m6093s();
            o97 o97Var = m77Var.f20980i;
            if (o97Var == null) {
                k93Var4.m6065c0(-1196961184);
                k93Var4.m6094t();
                z6 = z2;
            } else {
                tc5.m10179v(k93Var4, -1196961183, lb5Var, 28.0f, k93Var4);
                z6 = z2;
                m6111j(o97Var, z6, y73Var3, k93Var4, o97.f25025e | ((i3 >> 6) & 112) | ((i6 >> 21) & 896));
                k93Var4.m6094t();
            }
            if (v27Var != null) {
                ue9 ue9Var = v27Var.f36460a;
                if (z14.m12812k(ue9Var.f35569a, m77Var.f20972a) && ue9Var.f35571c && ue9Var.f35572d && ue9Var.f35570b && ue9Var.f35574f != null) {
                    v27Var2 = v27Var;
                } else {
                    v27Var2 = null;
                }
            } else {
                v27Var2 = null;
            }
            if (v27Var2 == null) {
                k93Var4.m6065c0(-1196553937);
                k93Var4.m6094t();
            } else {
                tc5.m10179v(k93Var4, -1196553936, lb5Var, 20.0f, k93Var4);
                m6108g(v27Var2, z6, y73Var4, k93Var4, ((i3 >> 6) & 112) | ((i5 << 6) & 896));
                k93Var4.m6094t();
            }
            xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 24.0f));
            w73 w73Var11 = z8 ? w73Var5 : w73Var2;
            boolean z9 = z8 || !z3;
            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 60.0f);
            mt7 mt7VarM8136b = ot7.m8136b(22.0f);
            iw5 iw5Var = h21.f12063a;
            long j4 = j;
            k93 k93Var5 = k93Var4;
            o99.m7857c(w73Var11, ob5VarM7964h2, z9, mt7VarM8136b, h21.m4358a(j4, jo7.m5801h(4279703319L), bc1.m1005c(z8 ? 1.0f : 0.72f, j4), jo7.m5801h(4279703319L), k93Var5, 0), null, null, null, e72.m2831y(1904330807, new C0423ld(z3, m77Var, (byte) 6), k93Var5), k93Var, 805306416, 480);
            k93 k93Var6 = k93Var;
            if (uk5Var == null) {
                k93Var6.m6065c0(-1194657295);
                k93Var6.m6094t();
            } else {
                tc5.m10179v(k93Var6, -1194657294, lb5Var, 12.0f, k93Var6);
                if (z14.m12812k(uk5Var, qk5.f28926i)) {
                    k93Var6.m6065c0(1859745849);
                    strM2880a = ec4.m2880a(gk8.m4132b(), new Object[0], k93Var6);
                    k93Var6.m6094t();
                } else {
                    pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
                    if (pk5Var == null || pk5Var.f27406i != 429) {
                        k93Var6.m6065c0(1859753897);
                        strM2880a = ec4.m2880a(tj8.m10325a(), new Object[0], k93Var6);
                        k93Var6.m6094t();
                    } else {
                        k93Var6.m6065c0(1859750403);
                        strM2880a = ec4.m2880a(tk8.m10333a(), new Object[0], k93Var6);
                        k93Var6.m6094t();
                    }
                }
                pw8.m8565b(strM2880a, null, jo7.m5801h(4294936455L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var6 = k93Var;
                k93Var6.m6094t();
            }
            if (z) {
                k93Var6.m6065c0(-1193826649);
                xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 14.0f));
                z7 = false;
                pw8.m8565b(ec4.m2880a(ok8.m8068d(), new Object[0], k93Var6), null, jo7.m5801h(4290098613L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var6 = k93Var;
                k93Var6.m6094t();
            } else {
                z7 = false;
                k93Var6.m6065c0(-1193438405);
                k93Var6.m6094t();
            }
            if (z8 || !v67Var.f36663a.isEmpty() || v67Var.f36665c || v67Var.f36668f != null) {
                tc5.m10179v(k93Var6, -1193262325, lb5Var, 26.0f, k93Var6);
                f4 = 26.0f;
                o67.m7807e(v67Var.f36663a, m77Var.f20981j, v67Var.f36665c, v67Var.f36666d, v67Var.f36667e, v67Var.f36668f, y73Var, w73Var3, w73Var4, null, y73Var2, w73Var9, (z6 && z4) ? true : z7, v67Var.f36670h, k93Var, (i6 << 18) & 267911168, ((i6 >> 12) & 14) | ((i5 >> 6) & 112));
                k93Var6 = k93Var;
                k93Var6.m6094t();
            } else {
                k93Var6.m6065c0(-1192293637);
                k93Var6.m6094t();
                f4 = 26.0f;
            }
            if (m77Var.f20985n.isEmpty()) {
                k93Var6.m6065c0(-1192050597);
                k93Var6.m6094t();
            } else {
                tc5.m10179v(k93Var6, -1192221655, lb5Var, f4, k93Var6);
                f95.m3334b(m77Var.f20985n, m83Var, null, k93Var6, (i6 >> 12) & 112);
                k93Var6.m6094t();
            }
            xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 28.0f + f));
            k93Var6.m6093s();
            k93Var6.m6093s();
            k93Var6.m6093s();
            k93Var6.m6093s();
            mx0 mx0Var2 = fv7.f10106k;
            ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(uz0Var.m10834b(lb5Var, mx0Var2), 1.0f), fM11163d + 56.0f);
            byte b = nb3.f23497d;
            m6107f(nb3Var, jy7Var3, j2, ob5VarM7964h3, k93Var6, b);
            boolean zBooleanValue = ((Boolean) jg8Var.getValue()).booleanValue();
            ob5 ob5VarM10834b = uz0Var.m10834b(lb5Var, mx0Var2);
            boolean zM6070f5 = k93Var6.m6070f(jg8VarM8873b);
            Object objM6051Q7 = k93Var6.m6051Q();
            if (zM6070f5 || objM6051Q7 == c0769up) {
                objM6051Q7 = new h50(jg8VarM8873b, (byte) 19);
                k93Var6.m6083l0(objM6051Q7);
            }
            m6110i(m77Var, nb3Var, w73Var, zBooleanValue, (w73) objM6051Q7, ob5VarM10834b, w73Var8, k93Var6, m77.f20971p | (i3 & 14) | (b << 3) | ((i3 >> 15) & 896) | ((i5 << 12) & 3670016));
            k93Var.m6093s();
            jy7Var2 = jy7Var3;
        } else {
            z6 = z2;
            k93Var.m6056W();
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final boolean z10 = z6;
            hj7VarM6095u.m4578e(new m83() { // from class: h97
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) throws Exception {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    k97.m6104c(m77Var, z, v27Var, z10, z3, uk5Var, f, w73Var, w73Var2, v67Var, y73Var, w73Var3, w73Var4, jy7Var2, y73Var2, m83Var, w73Var5, w73Var6, w73Var7, y73Var3, y73Var4, e57Var, w73Var8, w73Var9, z4, z5, bool, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX INFO: renamed from: d */
    public static final void m6105d(Long l, String str, w73 w73Var, k93 k93Var, int i) {
        int i2;
        String strM5641b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(547347057);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            tr7 tr7Var = new tr7(0);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(lb5Var, 0.96f, false, str, tr7Var, w73Var, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM8834C);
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
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue >= 1000000) {
                    strM5641b = jd4.m5641b(mc4.f21624c1, Long.valueOf(jLongValue / 1000000));
                } else {
                    strM5641b = jLongValue >= 10000 ? jd4.m5641b(mc4.f21639d1, Long.valueOf(jLongValue / 1000)) : String.valueOf(jLongValue);
                }
                if (strM5641b == null) {
                    strM5641b = "—";
                }
            } else {
                strM5641b = "—";
            }
            pw8.m8565b(strM5641b, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 1597824, 0, 261930);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f));
            pw8.m8565b(str, null, jo7.m5801h(4290098613L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, ((i2 >> 3) & 14) | 24960, 0, 261994);
            k93Var2 = k93Var2;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) l, (Object) str, w73Var, i, (byte) 25);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6106e(w73 w73Var, final boolean z, w73 w73Var2, float f, boolean z2, k93 k93Var, final int i, final int i2) {
        w73 w73Var3;
        int i3;
        float f2;
        int i4;
        boolean z3;
        int i5;
        k93 k93Var2;
        w73 w73Var4;
        w73 w73Var5;
        final float f3;
        final boolean z4;
        float f4;
        boolean z5;
        int i6;
        w73 w73Var6;
        lb5 lb5Var;
        k93Var.m6067d0(-557158185);
        int i7 = i | (k93Var.m6074h(w73Var) ? 4 : 2);
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 = i7 | 384;
            w73Var3 = w73Var2;
        } else {
            w73Var3 = w73Var2;
            i3 = i7 | (k93Var.m6074h(w73Var3) ? 256 : 128);
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i4 = i3 | 3072;
            f2 = f;
        } else {
            f2 = f;
            i4 = i3 | (k93Var.m6064c(f2) ? 2048 : 1024);
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i5 = i4 | 24576;
            z3 = z2;
        } else {
            z3 = z2;
            i5 = i4 | (k93Var.m6072g(z3) ? 16384 : 8192);
        }
        if (k93Var.m6053T(i5 & 1, (i5 & 9363) != 9362)) {
            if (i8 != 0) {
                w73Var3 = null;
            }
            float f5 = i9 != 0 ? 0.0f : f2;
            boolean z6 = i10 != 0 ? false : z3;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var2, 1.0f), f17502a, e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z7 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z7) {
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
            if (z) {
                k93Var.m6065c0(1272231316);
                o87.m7826a(o87.m7828c(z6, k93Var), f5, null, k93Var, 8 | ((i5 >> 6) & 112));
                k93Var.m6090p(false);
                int i11 = i5;
                k93Var2 = k93Var;
                i6 = i11;
                f4 = f5;
                w73Var5 = w73Var3;
                z5 = z6;
                lb5Var = lb5Var2;
            } else {
                k93Var.m6065c0(1272439047);
                ob5 ob5VarM10834b = uz0.f36301a.m10834b(lb5Var2, fv7.f10109n);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM10834b);
                k93Var.m6071f0();
                int i12 = i5;
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                String strM2880a = ec4.m2880a((dl8) tj8.f34143k.getValue(), new Object[0], k93Var);
                w73 w73Var7 = w73Var3;
                long j = bc1.f2451e;
                f4 = f5;
                z5 = z6;
                i6 = i12;
                pw8.m8565b(strM2880a, null, j, 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262010);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var2, 16.0f));
                String strM2880a2 = ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var);
                boolean z8 = (i6 & 896) == 256;
                Object objM6051Q = k93Var.m6051Q();
                if (z8 || objM6051Q == ti1.f33974a) {
                    w73Var6 = w73Var7;
                    objM6051Q = new e97(w73Var6, (byte) 0);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    w73Var6 = w73Var7;
                }
                lb5Var = lb5Var2;
                w73Var5 = w73Var6;
                pw8.m8565b(strM2880a2, ni0.m7529P(ds7.m2498q(lb5Var2, false, null, null, (w73) objM6051Q, 15), 12.0f), j, 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262008);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
            }
            w73Var4 = w73Var;
            m6103b(i6 & 14, w73Var4, k93Var2, ni0.m7533T(j15.m5440H(lb5Var), 24.0f, 18.0f, 0.0f, 0.0f, 12));
            k93Var2.m6090p(true);
            f3 = f4;
            z4 = z5;
        } else {
            k93Var2 = k93Var;
            w73Var4 = w73Var;
            k93Var2.m6056W();
            w73Var5 = w73Var3;
            f3 = f2;
            z4 = z3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final w73 w73Var8 = w73Var4;
            final w73 w73Var9 = w73Var5;
            hj7VarM6095u.f12920d = new m83(z, w73Var9, f3, z4, i, i2) { // from class: g97

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f10732j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f10733k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ float f10734l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f10735m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ byte f10736n;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f10736n = i2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(49);
                    k97.m6106e(this.f10731i, this.f10732j, this.f10733k, this.f10734l, this.f10735m, (k93) obj, iM4828F, this.f10736n);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6107f(nb3 nb3Var, jy7 jy7Var, long j, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        k93Var.m6067d0(1387301796);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(jy7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6068e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ob5Var2 = ob5Var;
            i2 |= k93Var.m6070f(ob5Var2) ? 2048 : 1024;
        } else {
            ob5Var2 = ob5Var;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z || objM6051Q == obj) {
                objM6051Q = new ae1(jy7Var, b);
                k93Var.m6083l0(objM6051Q);
            }
            jg8 jg8VarM10874F = v15.m10874F((y73) objM6051Q, k93Var);
            boolean zM6070f = k93Var.m6070f(jg8VarM10874F);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new h50(jg8VarM10874F, (byte) 20);
                k93Var.m6083l0(objM6051Q2);
            }
            w73 w73Var = (w73) objM6051Q2;
            boolean z2 = i3 == 32;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z2 || objM6051Q3 == obj) {
                objM6051Q3 = new g50(jy7Var, (byte) 6);
                k93Var.m6083l0(objM6051Q3);
            }
            v15.m10897h(nb3Var, w73Var, (w73) objM6051Q3, ob5Var2, 0.0f, j, k93Var, nb3.f23497d | (i2 & 14) | (i2 & 7168) | ((i2 << 9) & 458752), 16);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ib5(nb3Var, jy7Var, j, ob5Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0313  */
    /* JADX WARN: Code duplicated, block: B:102:0x0317  */
    /* JADX WARN: Code duplicated, block: B:105:0x032a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0342  */
    /* JADX WARN: Code duplicated, block: B:114:0x0393  */
    /* JADX WARN: Code duplicated, block: B:116:0x039e  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:123:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:128:0x0413  */
    /* JADX WARN: Code duplicated, block: B:131:0x0456  */
    /* JADX WARN: Code duplicated, block: B:84:0x024f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0255  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d2  */
    /* JADX INFO: renamed from: g */
    public static final void m6108g(v27 v27Var, boolean z, y73 y73Var, k93 k93Var, int i) {
        v27 v27Var2;
        Object iy5Var;
        Long l;
        Object q72Var;
        iy5 iy5Var2;
        boolean z2;
        String strM2880a;
        C0769up c0769up;
        dc4 dc4Var;
        String str;
        float f;
        String strM2880a2;
        String str2;
        boolean z3;
        boolean zM6070f;
        Object objM6051Q;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(441231523);
        int i2 = (k93Var2.m6070f(v27Var) ? 4 : 2) | i | (k93Var2.m6072g(z) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            ue9 ue9Var = v27Var.f36460a;
            String str3 = ue9Var.f35574f;
            String str4 = null;
            String str5 = (str3 == null || nl8.m7654p0(str3)) ? null : str3;
            Long l2 = ue9Var.f35578j;
            if (l2 == null || l2.longValue() <= 0) {
                l2 = null;
            }
            int i4 = i3 & 14;
            boolean z4 = i4 == 4;
            Object objM6051Q2 = k93Var2.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (z4 || objM6051Q2 == c0769up2) {
                u07 u07Var = u07.f34945a;
                iy5Var = new iy5(re2.m9258d(yy8.m12773a(u07.f34946b)));
                k93Var2.m6083l0(iy5Var);
            } else {
                iy5Var = objM6051Q2;
            }
            iy5 iy5Var3 = (iy5) iy5Var;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6074h = ((i3 & 112) == 32) | k93Var2.m6074h(ue9Var) | k93Var2.m6070f(l2) | k93Var2.m6070f(iy5Var3) | (i4 == 4);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up2) {
                l = l2;
                iy5Var2 = iy5Var3;
                q72Var = new q72(z, ue9Var, l, v27Var, iy5Var2, (nn1) null);
                k93Var2.m6083l0(q72Var);
            } else {
                l = l2;
                q72Var = objM6051Q3;
                iy5Var2 = iy5Var3;
            }
            ni0.m7558l(v27Var, boolValueOf, (m83) q72Var, k93Var2);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z5) {
                k93Var2.m6080k(dc4Var2);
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
            if (ue9Var.f35580l) {
                k93Var2.m6065c0(-538152782);
                z2 = false;
                strM2880a = ec4.m2880a((dl8) kk8.f18152N.getValue(), new Object[0], k93Var2);
            } else {
                z2 = false;
                k93Var2.m6065c0(-538151399);
                strM2880a = ec4.m2880a((dl8) bk8.f2828L0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(z2);
            String str6 = str5;
            Long l3 = l;
            iy5 iy5Var4 = iy5Var2;
            pw8.m8565b(strM2880a, null, jo7.m5801h(4288124823L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 18.0f, k93Var, lb5Var, 1.0f);
            boolean z6 = z && str6 != null;
            String strM5641b = jd4.m5641b(mc4.f21987z9, new Object[0]);
            tr7 tr7Var = new tr7(0);
            boolean zM6070f2 = k93Var.m6070f(str6) | ((i3 & 896) == 256);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2) {
                c0769up = c0769up2;
            } else {
                c0769up = c0769up2;
                if (objM6051Q4 == c0769up) {
                }
                ob5 ob5VarM8834C = qp4.m8834C(ob5VarM8180h, 0.0f, z6, strM5641b, tr7Var, (w73) objM6051Q4, 1);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8834C);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    dc4Var = dc4Var2;
                    k93Var.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var2;
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 34.0f), ot7.m8136b(10.0f)), jo7.m5801h(4281545523L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM11969p);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                str = ue9Var.f35577i;
                if (str != null || nl8.m7654p0(str)) {
                    str = null;
                }
                if (str == null) {
                    k93Var.m6065c0(863238824);
                    k93Var.m6090p(false);
                    f = 1.0f;
                } else {
                    k93Var.m6065c0(863238825);
                    f = 1.0f;
                    m6102a(str, ob8.m7960d(lb5Var, 1.0f), k93Var, 48);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(true);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                if4 if4Var = new if4(f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, if4Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P4);
                strM2880a2 = ue9Var.f35575g;
                if (strM2880a2 == null) {
                    k93Var.m6065c0(1366656791);
                    strM2880a2 = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var);
                } else {
                    k93Var.m6065c0(1366656171);
                }
                k93Var.m6090p(false);
                C0769up c0769up3 = c0769up;
                pw8.m8565b(strM2880a2, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var, 1597824, 25008, 239402);
                k93Var2 = k93Var;
                str2 = ue9Var.f35576h;
                if (str2 != null && !nl8.m7654p0(str2)) {
                    str4 = str2;
                }
                if (str4 == null) {
                    k93Var2.m6065c0(-582874811);
                    k93Var2.m6090p(false);
                } else {
                    tc5.m10179v(k93Var2, -582874810, lb5Var, 4.0f, k93Var2);
                    pw8.m8565b(str4, null, jo7.m5801h(4288124823L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var2, 24960, 25008, 239466);
                    k93Var2 = k93Var2;
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                if (l3 != null) {
                    tc5.m10179v(k93Var2, 499016194, lb5Var, 22.0f, k93Var2);
                    if (i4 != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    zM6070f = z3 | k93Var2.m6070f(iy5Var4) | k93Var2.m6070f(l3);
                    objM6051Q = k93Var2.m6051Q();
                    if (!zM6070f || objM6051Q == c0769up3) {
                        v27Var2 = v27Var;
                        objM6051Q = new qw4((Object) v27Var2, (Object) l3, (Object) iy5Var4, (byte) 20);
                        k93Var2.m6083l0(objM6051Q);
                    } else {
                        v27Var2 = v27Var;
                    }
                    k93 k93Var3 = k93Var2;
                    la7.m6676b((w73) objM6051Q, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 3.0f), jo7.m5801h(4290098613L), jo7.m5801h(4282992969L), 1, 4.0f, null, k93Var3, 200112, 64);
                    k93Var2 = k93Var3;
                    k93Var2.m6090p(false);
                } else {
                    v27Var2 = v27Var;
                    k93Var2.m6065c0(499434229);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            }
            objM6051Q4 = new hy3(str6, y73Var);
            k93Var.m6083l0(objM6051Q4);
            ob5 ob5VarM8834C2 = qp4.m8834C(ob5VarM8180h, 0.0f, z6, strM5641b, tr7Var, (w73) objM6051Q4, 1);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 48);
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM8834C2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                dc4Var = dc4Var2;
                k93Var.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P5);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 34.0f), ot7.m8136b(10.0f)), jo7.m5801h(4281545523L), e65.f7205r);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode6 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l6 = k93Var.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P6);
            str = ue9Var.f35577i;
            if (str != null) {
                str = null;
            } else {
                str = null;
            }
            if (str == null) {
                k93Var.m6065c0(863238824);
                k93Var.m6090p(false);
                f = 1.0f;
            } else {
                k93Var.m6065c0(863238825);
                f = 1.0f;
                m6102a(str, ob8.m7960d(lb5Var, 1.0f), k93Var, 48);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
            if4 if4Var2 = new if4(f, true);
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode7 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l7 = k93Var.m6082l();
            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, if4Var2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a3);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l7);
            ml1.m7232t(iHashCode7, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P7);
            strM2880a2 = ue9Var.f35575g;
            if (strM2880a2 == null) {
                k93Var.m6065c0(1366656791);
                strM2880a2 = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(1366656171);
            }
            k93Var.m6090p(false);
            C0769up c0769up4 = c0769up;
            pw8.m8565b(strM2880a2, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var, 1597824, 25008, 239402);
            k93Var2 = k93Var;
            str2 = ue9Var.f35576h;
            if (str2 != null) {
                str4 = str2;
            }
            if (str4 == null) {
                k93Var2.m6065c0(-582874811);
                k93Var2.m6090p(false);
            } else {
                tc5.m10179v(k93Var2, -582874810, lb5Var, 4.0f, k93Var2);
                pw8.m8565b(str4, null, jo7.m5801h(4288124823L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 2, false, 1, 0, null, null, k93Var2, 24960, 25008, 239466);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            if (l3 != null) {
                tc5.m10179v(k93Var2, 499016194, lb5Var, 22.0f, k93Var2);
                if (i4 != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                zM6070f = z3 | k93Var2.m6070f(iy5Var4) | k93Var2.m6070f(l3);
                objM6051Q = k93Var2.m6051Q();
                if (zM6070f) {
                    v27Var2 = v27Var;
                    objM6051Q = new qw4((Object) v27Var2, (Object) l3, (Object) iy5Var4, (byte) 20);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    v27Var2 = v27Var;
                    objM6051Q = new qw4((Object) v27Var2, (Object) l3, (Object) iy5Var4, (byte) 20);
                    k93Var2.m6083l0(objM6051Q);
                }
                k93 k93Var4 = k93Var2;
                la7.m6676b((w73) objM6051Q, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 3.0f), jo7.m5801h(4290098613L), jo7.m5801h(4282992969L), 1, 4.0f, null, k93Var4, 200112, 64);
                k93Var2 = k93Var4;
                k93Var2.m6090p(false);
            } else {
                v27Var2 = v27Var;
                k93Var2.m6065c0(499434229);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            v27Var2 = v27Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new us5(v27Var2, z, y73Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r57v0, types: [k93] */
    /* JADX INFO: renamed from: h */
    public static final void m6109h(final String str, final float f, final boolean z, final w73 w73Var, final m83 m83Var, final w73 w73Var2, final w73 w73Var3, final y73 y73Var, final y73 y73Var2, final y73 y73Var3, final y73 y73Var4, final w73 w73Var4, final y73 y73Var5, ca7 ca7Var, k93 k93Var, final int i) {
        final ca7 ca7Var2;
        ca7 ca7Var3;
        byte b;
        boolean z2;
        final Boolean bool;
        final ge9 ge9Var;
        byte b2;
        Object obj;
        ca7 ca7Var4;
        boolean z3;
        ?? r27;
        Iterator it;
        nn1 nn1Var;
        Object obj2;
        Object obj3;
        ca7 ca7Var5;
        Object obj4;
        w73Var.getClass();
        m83Var.getClass();
        k93Var.m6067d0(1804028427);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(m83Var) ? 16384 : 8192) | (k93Var.m6074h(w73Var2) ? 131072 : 65536) | (k93Var.m6074h(w73Var3) ? 1048576 : 524288) | (k93Var.m6074h(y73Var) ? 8388608 : 4194304) | (k93Var.m6074h(y73Var2) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var3) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, ((306783379 & i2) == 306783378 && (((((k93Var.m6074h(y73Var4) ? (char) 4 : (char) 2) | (k93Var.m6074h(w73Var4) ? ' ' : (char) 16)) | (k93Var.m6074h(y73Var5) ? (char) 256 : (char) 128)) | 1024) & 1171) == 1170) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ca7Var3 = (ca7) x11.m11772I(fk7.m3566a(ca7.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
            } else {
                k93Var.m6056W();
                ca7Var3 = ca7Var;
            }
            k93Var.m6091q();
            final ef5 ef5VarM3832u = fy5.m3832u(ca7Var3.f3986f, k93Var, 0);
            final ef5 ef5VarM3832u2 = fy5.m3832u(ca7Var3.f3989i, k93Var, 0);
            final ef5 ef5VarM3832u3 = fy5.m3832u(ca7Var3.f3983c, k93Var, 0);
            final y73 y73VarM8835D = qp4.m8835D(k93Var);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            Object obj5 = objM6051Q;
            if (objM6051Q == c0769up) {
                ky5 ky5VarM4847q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(ky5VarM4847q);
                obj5 = ky5VarM4847q;
            }
            final ef5 ef5Var = (ef5) obj5;
            Object[] objArr = {str};
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj6 = objM6051Q2;
            if (objM6051Q2 == c0769up) {
                ct6 ct6Var = new ct6((byte) 23);
                k93Var.m6083l0(ct6Var);
                obj6 = ct6Var;
            }
            final ef5 ef5Var2 = (ef5) cp4.m2007N(objArr, (w73) obj6, k93Var, 48);
            Object[] objArr2 = {str};
            Object objM6051Q3 = k93Var.m6051Q();
            Object obj7 = objM6051Q3;
            if (objM6051Q3 == c0769up) {
                ct6 ct6Var2 = new ct6((byte) 24);
                k93Var.m6083l0(ct6Var2);
                obj7 = ct6Var2;
            }
            final ef5 ef5Var3 = (ef5) cp4.m2007N(objArr2, (w73) obj7, k93Var, 48);
            Object[] objArr3 = {str};
            Object objM6051Q4 = k93Var.m6051Q();
            Object obj8 = objM6051Q4;
            if (objM6051Q4 == c0769up) {
                ct6 ct6Var3 = new ct6((byte) 25);
                k93Var.m6083l0(ct6Var3);
                obj8 = ct6Var3;
            }
            final ef5 ef5Var4 = (ef5) cp4.m2007N(objArr3, (w73) obj8, k93Var, 48);
            ef5 ef5VarM4851u = i15.m4851u(w73Var4, k93Var);
            boolean zM6074h = k93Var.m6074h(ca7Var3) | ((i2 & 14) == 4) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h || objM6051Q5 == c0769up) {
                b = 1;
                z2 = false;
                q57 q57Var = new q57((Object) ca7Var3, str, (Object) ef5Var, ef5VarM4851u, (byte) 2);
                k93Var.m6083l0(q57Var);
                objM6051Q5 = q57Var;
            } else {
                b = 1;
                z2 = false;
            }
            y73 y73Var6 = (y73) objM6051Q5;
            int i3 = 8 | ((i2 << 3) & 112);
            byte b3 = b;
            boolean z4 = z2;
            ca7 ca7Var6 = ca7Var3;
            fy5.m3818g(ca7Var6, str, null, y73Var6, k93Var, i3);
            v97 v97Var = (v97) ef5VarM3832u.getValue();
            nn1 nn1Var2 = null;
            r97 r97Var = v97Var instanceof r97 ? (r97) v97Var : null;
            m77 m77Var = r97Var != null ? r97Var.f30182a : null;
            if (m77Var == null || m77Var.f20981j != b3) {
                k93Var.m6065c0(886889554);
                k93Var.m6090p(z4);
                bool = null;
            } else {
                k93Var.m6065c0(886790262);
                Boolean bool2 = ((t48) fy5.m3832u(ca7Var6.f3987g, k93Var, z4 ? 1 : 0).getValue()).f33361d;
                k93Var.m6090p(z4);
                bool = bool2;
            }
            if (m77Var == null) {
                ge9Var = null;
            } else {
                m77 m77Var2 = !m77Var.f20981j ? m77Var : null;
                if (m77Var2 != null) {
                    ge9Var = new ge9(m77Var2.f20972a, m77Var2.f20974c, m77Var2.f20975d);
                } else {
                    ge9Var = null;
                }
            }
            ?? r2 = (!((Boolean) ef5Var4.getValue()).booleanValue() || ge9Var == null) ? z4 ? 1 : 0 : b3;
            String language = ((EnumC0629qy) k93Var.m6078j(ec4.f7506a)).f29552i;
            if (language == null) {
                language = i46.f13744a.m7926y().m1318a().f1636a.getLanguage();
            }
            boolean zM6070f = k93Var.m6070f(((v67) ef5VarM3832u2.getValue()).f36670h) | k93Var.m6070f(language);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f || objM6051Q6 == c0769up) {
                Map map = ((v67) ef5VarM3832u2.getValue()).f36670h;
                LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ho0.m4633f((mu0) entry.getValue(), language));
                    b3 = b3;
                }
                b2 = b3;
                k93Var.m6083l0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                b2 = b3;
                obj = objM6051Q6;
            }
            final Map map2 = (Map) obj;
            String str2 = m77Var != null ? m77Var.f20972a : null;
            Boolean boolValueOf = Boolean.valueOf(((Boolean) ef5Var.getValue()).booleanValue());
            boolean zM6074h2 = k93Var.m6074h(m77Var) | k93Var.m6074h(ca7Var6);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q7 == c0769up) {
                objM6051Q7 = new yp6(m77Var, ca7Var6, ef5Var, nn1Var2, (byte) 4);
                ca7Var4 = ca7Var6;
                k93Var.m6083l0(objM6051Q7);
            } else {
                ca7Var4 = ca7Var6;
            }
            ni0.m7558l(str2, boolValueOf, (m83) objM6051Q7, k93Var);
            boolean zM6070f2 = k93Var.m6070f(m77Var != null ? m77Var.f20972a : nn1Var2);
            Object objM6051Q8 = k93Var.m6051Q();
            Object obj9 = objM6051Q8;
            if (zM6070f2 || objM6051Q8 == c0769up) {
                hy5 hy5Var = new hy5(z4 ? 1 : 0);
                k93Var.m6083l0(hy5Var);
                obj9 = hy5Var;
            }
            final hy5 hy5Var2 = (hy5) obj9;
            boolean zM6070f3 = k93Var.m6070f(m77Var != null ? m77Var.f20972a : nn1Var2);
            Object objM6051Q9 = k93Var.m6051Q();
            Object objM12033M0 = wn2.f38991i;
            Object obj10 = objM6051Q9;
            if (zM6070f3 || objM6051Q9 == c0769up) {
                ky5 ky5VarM4847q2 = i15.m4847q(objM12033M0);
                k93Var.m6083l0(ky5VarM4847q2);
                obj10 = ky5VarM4847q2;
            }
            final ef5 ef5Var5 = (ef5) obj10;
            boolean zM6070f4 = k93Var.m6070f(m77Var != null ? m77Var.f20972a : null) | k93Var.m6072g(r2);
            Object objM6051Q10 = k93Var.m6051Q();
            Object obj11 = objM6051Q10;
            if (zM6070f4 || objM6051Q10 == c0769up) {
                ky5 ky5VarM4847q3 = i15.m4847q(objM12033M0);
                k93Var.m6083l0(ky5VarM4847q3);
                obj11 = ky5VarM4847q3;
            }
            final ef5 ef5Var6 = (ef5) obj11;
            List list = r2 != 0 ? (List) ef5Var6.getValue() : (List) ef5Var5.getValue();
            boolean zM6070f5 = k93Var.m6070f(list) | k93Var.m6070f(((v67) ef5VarM3832u2.getValue()).f36663a) | k93Var.m6072g(((Boolean) ef5Var.getValue()).booleanValue());
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q11 == c0769up) {
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    ?? r3 = r2;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        yp0 yp0Var = (yp0) next;
                        List list2 = ((v67) ef5VarM3832u2.getValue()).f36663a;
                        if (list2 != null && list2.isEmpty()) {
                            r27 = r3;
                            it = it2;
                            break;
                            break;
                        }
                        Iterator it3 = list2.iterator();
                        r3 = r3;
                        while (true) {
                            if (!it3.hasNext()) {
                                r27 = r3;
                                it = it2;
                                break;
                            }
                            Iterator it4 = it3;
                            yp0 yp0Var2 = (yp0) it3.next();
                            r27 = r3 == true ? 1 : 0;
                            it = it2;
                            if (z14.m12812k(yp0Var2.f42175a.f37393a, yp0Var.f42175a.f37393a) && z14.m12812k(yp0Var2.f42175a.f37402j, yp0Var.f42175a.f37402j)) {
                                arrayList.add(next);
                                break;
                            } else {
                                it2 = it;
                                it3 = it4;
                                r3 = r27 == true ? 1 : 0;
                            }
                        }
                        it2 = it;
                        r3 = r27;
                    }
                    z3 = r3 == true ? 1 : 0;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj12 = arrayList.get(i4);
                        i4++;
                        int i5 = size;
                        if (hashSet.add(((yp0) obj12).f42175a.f37402j)) {
                            arrayList2.add(obj12);
                        }
                        size = i5;
                    }
                    objM12033M0 = xb1.m12033M0(arrayList2, 2);
                } else {
                    z3 = r2 == true ? 1 : 0;
                }
                k93Var.m6083l0(objM12033M0);
                objM6051Q11 = objM12033M0;
            } else {
                z3 = r2 == true ? 1 : 0;
            }
            List list3 = (List) objM6051Q11;
            boolean zM6070f6 = k93Var.m6070f(m77Var != null ? m77Var.f20972a : null) | k93Var.m6072g(((Boolean) ef5Var.getValue()).booleanValue());
            Object objM6051Q12 = k93Var.m6051Q();
            Object obj13 = objM6051Q12;
            if (zM6070f6 || objM6051Q12 == c0769up) {
                ky5 ky5VarM4847q4 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(ky5VarM4847q4);
                obj13 = ky5VarM4847q4;
            }
            ef5 ef5Var7 = (ef5) obj13;
            Boolean boolValueOf2 = Boolean.valueOf(!list3.isEmpty());
            boolean zM6074h3 = k93Var.m6074h(list3) | k93Var.m6070f(ef5Var7);
            Object objM6051Q13 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q13 == c0769up) {
                nn1Var = null;
                u10 u10Var = new u10(list3, ef5Var7, null, b2);
                k93Var.m6083l0(u10Var);
                obj2 = u10Var;
            } else {
                nn1Var = null;
                obj2 = objM6051Q13;
            }
            ni0.m7556k((m83) obj2, k93Var, boolValueOf2);
            if (!((Boolean) ef5Var.getValue()).booleanValue() || m77Var == null || (!((Boolean) ef5Var7.getValue()).booleanValue() && ((v67) ef5VarM3832u2.getValue()).f36669g == null)) {
                k93Var.m6065c0(889083858);
                k93Var.m6090p(false);
                obj3 = nn1Var;
            } else {
                k93Var.m6065c0(888962463);
                k93Var.m6061a0(-1495344141, k93Var.m6042H(k93Var.m6042H(m77Var.f20972a, Boolean.valueOf(m77Var.f20981j)), Integer.valueOf(hy5Var2.m4727h())));
                sq0 sq0VarM10358b = tq0.m10358b(k93Var);
                k93Var.m6090p(false);
                k93Var.m6090p(false);
                obj3 = sq0VarM10358b;
            }
            boolean zM6074h4 = k93Var.m6074h(ca7Var4) | k93Var.m6074h(list3) | k93Var.m6074h(obj3);
            Object objM6051Q14 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q14 == c0769up) {
                Object obj14 = obj3;
                ca7 ca7Var7 = ca7Var4;
                objM6051Q14 = new zs0((Object) ca7Var7, (Object) list3, obj14, nn1Var, (byte) 15, false);
                ca7Var5 = ca7Var7;
                obj4 = obj14;
                k93Var.m6083l0(objM6051Q14);
            } else {
                obj4 = obj3;
                ca7Var5 = ca7Var4;
            }
            ni0.m7558l(obj4, list3, (m83) objM6051Q14, k93Var);
            final ca7 ca7Var8 = ca7Var5;
            final m77 m77Var3 = m77Var;
            final boolean z5 = z3;
            yb4.m12572b(tq0.f34520a.mo1659a(obj4), e72.m2831y(-1121526069, new m83() { // from class: f97
                /* JADX WARN: Code duplicated, block: B:125:0x047f  */
                /* JADX WARN: Code duplicated, block: B:95:0x0381  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v4 */
                /* JADX WARN: Type inference failed for: r0v5 */
                /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r0v7 */
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj15, Object obj16) throws Exception {
                    ef5 ef5Var8;
                    ef5 ef5Var9;
                    ef5 ef5Var10;
                    boolean z6;
                    uk5 uk5Var;
                    Object v57Var;
                    y73 y73Var7;
                    ef5 ef5Var11;
                    ef5 ef5Var12;
                    w73 w73Var5;
                    boolean z7;
                    ef5 ef5Var13;
                    ef5 ef5Var14;
                    y73 y73Var8;
                    ?? r0;
                    Object v57Var2;
                    k93 k93Var2;
                    Object obj17;
                    byte b4;
                    bh1 bh1VarM2831y;
                    ge9 ge9Var2;
                    y73 y73Var9;
                    boolean zM6070f7;
                    Object objM6051Q15;
                    k93 k93Var3 = (k93) obj15;
                    int iIntValue = ((Integer) obj16).intValue();
                    if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        v97 v97Var2 = (v97) ef5VarM3832u.getValue();
                        boolean zM12812k = z14.m12812k(v97Var2, p97.f26971a);
                        w73 w73Var6 = w73Var;
                        float f2 = f;
                        ca7 ca7Var9 = ca7Var8;
                        y73 y73Var10 = y73Var5;
                        ef5 ef5Var15 = ef5Var3;
                        ef5 ef5Var16 = ef5Var4;
                        boolean z8 = z5;
                        ef5 ef5Var17 = ef5Var2;
                        ef5 ef5Var18 = ef5Var;
                        ef5 ef5Var19 = ef5VarM3832u2;
                        C0769up c0769up2 = ti1.f33974a;
                        if (zM12812k) {
                            k93Var3.m6065c0(250241378);
                            ef5Var8 = ef5Var17;
                            ef5Var10 = ef5Var19;
                            ef5Var9 = ef5Var18;
                            k97.m6106e(w73Var6, true, null, f2, ((Boolean) ef5Var18.getValue()).booleanValue(), k93Var3, 48, 4);
                            k93Var3.m6090p(false);
                            r0 = 0;
                            y73Var8 = y73Var10;
                            ef5Var14 = ef5Var15;
                            ca7Var9 = ca7Var9;
                            ef5Var13 = ef5Var16;
                            z6 = z8;
                            k93Var2 = k93Var3;
                        } else {
                            ef5Var8 = ef5Var17;
                            ef5Var9 = ef5Var18;
                            ef5Var10 = ef5Var19;
                            if (z14.m12812k(v97Var2, t97.f33587a)) {
                                k93Var3.m6065c0(250248425);
                                boolean zM6074h5 = k93Var3.m6074h(ca7Var9);
                                Object objM6051Q16 = k93Var3.m6051Q();
                                if (zM6074h5 || objM6051Q16 == c0769up2) {
                                    z6 = z8;
                                    v57Var2 = new v57(0, ca7Var9, ca7.class, "retry", "retry()V", 0, (byte) 12);
                                    k93Var3.m6083l0(v57Var2);
                                } else {
                                    z6 = z8;
                                    v57Var2 = objM6051Q16;
                                }
                                k97.m6106e(w73Var6, false, (w73) ((x83) v57Var2), 0.0f, false, k93Var3, 48, 24);
                                k93Var3.m6090p(false);
                                r0 = 0;
                                y73Var8 = y73Var10;
                                ca7Var9 = ca7Var9;
                                ef5Var14 = ef5Var15;
                                ef5Var13 = ef5Var16;
                                k93Var2 = k93Var3;
                            } else {
                                z6 = z8;
                                if (!(v97Var2 instanceof r97)) {
                                    throw tc5.m10163f(250241108, k93Var3, false);
                                }
                                k93Var3.m6065c0(-832030861);
                                final r97 r97Var2 = (r97) v97Var2;
                                m77 m77Var4 = r97Var2.f30182a;
                                boolean z9 = r97Var2.f30183b;
                                v27 v27Var = r97Var2.f30184c;
                                boolean zBooleanValue = ((Boolean) ef5Var9.getValue()).booleanValue();
                                boolean z10 = r97Var2.f30185d;
                                uk5 uk5Var2 = r97Var2.f30186e;
                                boolean zM6074h6 = k93Var3.m6074h(ca7Var9);
                                Object objM6051Q17 = k93Var3.m6051Q();
                                if (zM6074h6 || objM6051Q17 == c0769up2) {
                                    uk5Var = uk5Var2;
                                    y73Var7 = y73Var10;
                                    ef5Var11 = ef5Var15;
                                    ef5Var12 = ef5Var16;
                                    v57Var = new v57(0, ca7Var9, ca7.class, "toggleFollow", "toggleFollow()V", 0, (byte) 15);
                                    k93Var3.m6083l0(v57Var);
                                } else {
                                    v57Var = objM6051Q17;
                                    uk5Var = uk5Var2;
                                    y73Var7 = y73Var10;
                                    ef5Var11 = ef5Var15;
                                    ef5Var12 = ef5Var16;
                                }
                                w83 w83Var = (x83) v57Var;
                                w73 w73Var7 = null;
                                if (m77Var4.f20981j || y73Var7 == null) {
                                    k93Var3.m6065c0(-831390030);
                                    k93Var3.m6090p(false);
                                    w73Var5 = null;
                                } else {
                                    k93Var3.m6065c0(-831418239);
                                    boolean zM6070f8 = k93Var3.m6070f(ef5Var11);
                                    Object objM6051Q18 = k93Var3.m6051Q();
                                    if (zM6070f8 || objM6051Q18 == c0769up2) {
                                        objM6051Q18 = new pp6(ef5Var11, (byte) 21);
                                        k93Var3.m6083l0(objM6051Q18);
                                    }
                                    k93Var3.m6090p(false);
                                    w73Var5 = (w73) objM6051Q18;
                                }
                                v67 v67Var = (v67) ef5Var10.getValue();
                                e57 e57Var = (e57) ((Map) ef5VarM3832u3.getValue()).get(m77Var4.f20972a);
                                boolean zM6074h7 = k93Var3.m6074h(ca7Var9);
                                Object objM6051Q19 = k93Var3.m6051Q();
                                if (zM6074h7 || objM6051Q19 == c0769up2) {
                                    tz6 tz6Var = new tz6(1, ca7Var9, ca7.class, "openBadge", "openBadge(Lcom/skiy/lane/data/model/BadgeInstanceDetails;)V", 0, (byte) 9);
                                    k93Var3.m6083l0(tz6Var);
                                    objM6051Q19 = tz6Var;
                                }
                                w83 w83Var2 = (x83) objM6051Q19;
                                boolean zM6074h8 = k93Var3.m6074h(ca7Var9);
                                Object objM6051Q20 = k93Var3.m6051Q();
                                if (zM6074h8 || objM6051Q20 == c0769up2) {
                                    v57 v57Var3 = new v57(0, ca7Var9, ca7.class, "loadMoreBadges", "loadMoreBadges()V", 0, (byte) 16);
                                    k93Var3.m6083l0(v57Var3);
                                    objM6051Q20 = v57Var3;
                                }
                                w83 w83Var3 = (x83) objM6051Q20;
                                boolean zM6074h9 = k93Var3.m6074h(ca7Var9);
                                Object objM6051Q21 = k93Var3.m6051Q();
                                if (zM6074h9 || objM6051Q21 == c0769up2) {
                                    v57 v57Var4 = new v57(0, ca7Var9, ca7.class, "retryBadges", "retryBadges()V", 0, (byte) 17);
                                    k93Var3.m6083l0(v57Var4);
                                    objM6051Q21 = v57Var4;
                                }
                                w83 w83Var4 = (x83) objM6051Q21;
                                if (m77Var4.f20981j) {
                                    z7 = false;
                                    k93Var3.m6065c0(-830788878);
                                } else {
                                    k93Var3.m6065c0(-830819970);
                                    boolean zM6070f9 = k93Var3.m6070f(ef5Var12);
                                    Object objM6051Q22 = k93Var3.m6051Q();
                                    if (zM6070f9 || objM6051Q22 == c0769up2) {
                                        objM6051Q22 = new pp6(ef5Var12, (byte) 15);
                                        k93Var3.m6083l0(objM6051Q22);
                                    }
                                    w73Var7 = (w73) objM6051Q22;
                                    z7 = false;
                                }
                                k93Var3.m6090p(z7);
                                boolean z11 = !z6;
                                w73 w73Var8 = (w73) w83Var;
                                y73 y73Var11 = (y73) w83Var2;
                                w73 w73Var9 = (w73) w83Var3;
                                w73 w73Var10 = (w73) w83Var4;
                                ef5 ef5Var20 = ef5Var5;
                                boolean zM6070f10 = k93Var3.m6070f(ef5Var20);
                                Object objM6051Q23 = k93Var3.m6051Q();
                                if (zM6070f10 || objM6051Q23 == c0769up2) {
                                    objM6051Q23 = new v26(ef5Var20, (byte) 15);
                                    k93Var3.m6083l0(objM6051Q23);
                                }
                                y73 y73Var12 = (y73) objM6051Q23;
                                boolean zM6070f11 = k93Var3.m6070f(ef5Var8);
                                ef5 ef5Var21 = ef5Var11;
                                Object objM6051Q24 = k93Var3.m6051Q();
                                if (zM6070f11 || objM6051Q24 == c0769up2) {
                                    objM6051Q24 = new pp6(ef5Var8, (byte) 16);
                                    k93Var3.m6083l0(objM6051Q24);
                                }
                                w73 w73Var11 = (w73) objM6051Q24;
                                final y73 y73Var13 = y73Var;
                                boolean zM6070f12 = k93Var3.m6070f(y73Var13) | k93Var3.m6074h(v97Var2);
                                ef5Var8 = ef5Var8;
                                Object objM6051Q25 = k93Var3.m6051Q();
                                if (zM6070f12 || objM6051Q25 == c0769up2) {
                                    final byte b5 = 0;
                                    objM6051Q25 = new w73() { // from class: d97
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b6 = b5;
                                            dc9 dc9Var = dc9.f5870a;
                                            r97 r97Var3 = r97Var2;
                                            y73 y73Var14 = y73Var13;
                                            switch (b6) {
                                                case 0:
                                                    y73Var14.mo37c(r97Var3.f30182a.f20972a);
                                                    break;
                                                default:
                                                    y73Var14.mo37c(r97Var3.f30182a.f20972a);
                                                    break;
                                            }
                                            return dc9Var;
                                        }
                                    };
                                    k93Var3.m6083l0(objM6051Q25);
                                }
                                w73 w73Var12 = (w73) objM6051Q25;
                                final y73 y73Var14 = y73Var2;
                                boolean zM6070f13 = k93Var3.m6070f(y73Var14) | k93Var3.m6074h(v97Var2);
                                Object objM6051Q26 = k93Var3.m6051Q();
                                if (zM6070f13 || objM6051Q26 == c0769up2) {
                                    final byte b6 = 1;
                                    objM6051Q26 = new w73() { // from class: d97
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b7 = b6;
                                            dc9 dc9Var = dc9.f5870a;
                                            r97 r97Var3 = r97Var2;
                                            y73 y73Var15 = y73Var14;
                                            switch (b7) {
                                                case 0:
                                                    y73Var15.mo37c(r97Var3.f30182a.f20972a);
                                                    break;
                                                default:
                                                    y73Var15.mo37c(r97Var3.f30182a.f20972a);
                                                    break;
                                            }
                                            return dc9Var;
                                        }
                                    };
                                    k93Var3.m6083l0(objM6051Q26);
                                }
                                byte b7 = m77.f20971p;
                                int i6 = v67.f36662i;
                                d57 d57Var = e57.Companion;
                                ef5Var13 = ef5Var12;
                                ef5Var14 = ef5Var21;
                                y73Var8 = y73Var7;
                                r0 = 0;
                                k97.m6104c(m77Var4, z9, v27Var, zBooleanValue, z10, uk5Var, f2, w73Var6, w73Var8, v67Var, y73Var11, w73Var9, w73Var10, null, y73Var12, m83Var, w73Var11, w73Var12, (w73) objM6051Q26, y73Var3, y73Var4, e57Var, w73Var5, w73Var7, z11, z, bool, k93Var3, b7);
                                k93 k93Var4 = k93Var3;
                                k93Var4.m6090p(false);
                                k93Var2 = k93Var4;
                            }
                        }
                        boolean zBooleanValue2 = ((Boolean) ef5Var14.getValue()).booleanValue();
                        m77 m77Var5 = m77Var3;
                        if (!zBooleanValue2 || !((Boolean) ef5Var9.getValue()).booleanValue() || m77Var5 == null || m77Var5.f20981j || (y73Var9 = y73Var8) == null) {
                            obj17 = c0769up2;
                            k93Var2.m6065c0(-830294985);
                            k93Var2.m6090p(r0);
                        } else {
                            k93Var2.m6065c0(-830501600);
                            ef5 ef5Var22 = ef5Var14;
                            boolean zM6070f14 = k93Var2.m6070f(ef5Var22);
                            Object objM6051Q27 = k93Var2.m6051Q();
                            if (zM6070f14) {
                                obj17 = c0769up2;
                            } else {
                                obj17 = c0769up2;
                                if (objM6051Q27 == obj17) {
                                }
                                w73 w73Var13 = (w73) objM6051Q27;
                                zM6070f7 = k93Var2.m6070f(y73Var9) | k93Var2.m6074h(m77Var5);
                                objM6051Q15 = k93Var2.m6051Q();
                                if (zM6070f7 || objM6051Q15 == obj17) {
                                    objM6051Q15 = new my6((Object) y73Var9, (Object) m77Var5, (byte) 7);
                                    k93Var2.m6083l0(objM6051Q15);
                                }
                                bv4.m1337e(w73Var13, (w73) objM6051Q15, k93Var2, r0);
                                k93Var2.m6090p(r0);
                            }
                            objM6051Q27 = new pp6(ef5Var22, (byte) 17);
                            k93Var2.m6083l0(objM6051Q27);
                            w73 w73Var14 = (w73) objM6051Q27;
                            zM6070f7 = k93Var2.m6070f(y73Var9) | k93Var2.m6074h(m77Var5);
                            objM6051Q15 = k93Var2.m6051Q();
                            if (zM6070f7) {
                                objM6051Q15 = new my6((Object) y73Var9, (Object) m77Var5, (byte) 7);
                                k93Var2.m6083l0(objM6051Q15);
                            } else {
                                objM6051Q15 = new my6((Object) y73Var9, (Object) m77Var5, (byte) 7);
                                k93Var2.m6083l0(objM6051Q15);
                            }
                            bv4.m1337e(w73Var14, (w73) objM6051Q15, k93Var2, r0);
                            k93Var2.m6090p(r0);
                        }
                        boolean zBooleanValue3 = ((Boolean) ef5Var8.getValue()).booleanValue();
                        w73 w73Var15 = w73Var3;
                        if (zBooleanValue3 && ((Boolean) ef5Var9.getValue()).booleanValue() && m77Var5 != null) {
                            b4 = 1;
                            if (m77Var5.f20981j) {
                                k93Var2.m6065c0(-830213393);
                                ef5 ef5Var23 = ef5Var8;
                                boolean zM6070f15 = k93Var2.m6070f(ef5Var23);
                                Object objM6051Q28 = k93Var2.m6051Q();
                                if (zM6070f15 || objM6051Q28 == obj17) {
                                    objM6051Q28 = new pp6(ef5Var23, (byte) 18);
                                    k93Var2.m6083l0(objM6051Q28);
                                }
                                w73 w73Var16 = (w73) objM6051Q28;
                                boolean zM6070f16 = k93Var2.m6070f(ef5Var23);
                                w73 w73Var17 = w73Var2;
                                boolean zM6070f17 = zM6070f16 | k93Var2.m6070f(w73Var17);
                                Object objM6051Q29 = k93Var2.m6051Q();
                                if (zM6070f17 || objM6051Q29 == obj17) {
                                    objM6051Q29 = new k50(w73Var17, ef5Var23, (byte) 6);
                                    k93Var2.m6083l0(objM6051Q29);
                                }
                                s05.m9508g(w73Var16, (w73) objM6051Q29, w73Var15, k93Var2, r0);
                                k93Var2.m6090p(r0);
                            }
                            ef5 ef5Var24 = ef5Var9;
                            ef5 ef5Var25 = ef5Var10;
                            ca7 ca7Var10 = ca7Var9;
                            bh1VarM2831y = e72.m2831y(484001249, new t11(ef5Var25, ef5Var24, m77Var5, ca7Var10, y73VarM8835D, w73Var15, hy5Var2), k93Var2);
                            if (z6 || (ge9Var2 = ge9Var) == null) {
                                k93Var2.m6065c0(250475455);
                                bh1VarM2831y.mo5o(k93Var2, 6);
                                k93Var2.m6090p(r0);
                            } else {
                                k93Var2.m6065c0(-826365828);
                                k93Var2.m6061a0(250438006, ge9Var2.f10986a);
                                boolean zM6074h10 = k93Var2.m6074h(ca7Var10);
                                ef5 ef5Var26 = ef5Var13;
                                boolean zM6070f18 = zM6074h10 | k93Var2.m6070f(ef5Var26);
                                Object objM6051Q30 = k93Var2.m6051Q();
                                if (zM6070f18 || objM6051Q30 == obj17) {
                                    objM6051Q30 = new i97(ca7Var10, ef5Var26, b4);
                                    k93Var2.m6083l0(objM6051Q30);
                                }
                                bv4.m1341i((w73) objM6051Q30, e72.m2831y(-566837665, new su3(ge9Var2, map2, ca7Var10, ef5Var26, ef5Var6, bh1VarM2831y, ef5Var25, ef5Var24), k93Var2), k93Var2, 48);
                                k93Var2.m6090p(r0);
                                k93Var2.m6090p(r0);
                            }
                        } else {
                            b4 = 1;
                        }
                        k93Var2.m6065c0(-829959689);
                        k93Var2.m6090p(r0);
                        ef5 ef5Var27 = ef5Var9;
                        ef5 ef5Var28 = ef5Var10;
                        ca7 ca7Var11 = ca7Var9;
                        bh1VarM2831y = e72.m2831y(484001249, new t11(ef5Var28, ef5Var27, m77Var5, ca7Var11, y73VarM8835D, w73Var15, hy5Var2), k93Var2);
                        if (z6) {
                            k93Var2.m6065c0(250475455);
                            bh1VarM2831y.mo5o(k93Var2, 6);
                            k93Var2.m6090p(r0);
                        } else {
                            k93Var2.m6065c0(250475455);
                            bh1VarM2831y.mo5o(k93Var2, 6);
                            k93Var2.m6090p(r0);
                        }
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 48);
            ca7Var2 = ca7Var5;
        } else {
            k93Var.m6056W();
            ca7Var2 = ca7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, f, z, w73Var, m83Var, w73Var2, w73Var3, y73Var, y73Var2, y73Var3, y73Var4, w73Var4, y73Var5, ca7Var2, i) { // from class: j97

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f15923i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f15924j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f15925k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f15926l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ m83 f15927m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f15928n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f15929o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ y73 f15930p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ y73 f15931q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ y73 f15932r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ y73 f15933s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ w73 f15934t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ y73 f15935u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ ca7 f15936v;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj15, Object obj16) {
                    ((Integer) obj16).getClass();
                    int iM4828F = i15.m4828F(1);
                    k97.m6109h(this.f15923i, this.f15924j, this.f15925k, this.f15926l, this.f15927m, this.f15928n, this.f15929o, this.f15930p, this.f15931q, this.f15932r, this.f15933s, this.f15934t, this.f15935u, this.f15936v, (k93) obj15, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m6110i(m77 m77Var, nb3 nb3Var, w73 w73Var, boolean z, w73 w73Var2, ob5 ob5Var, w73 w73Var3, k93 k93Var, int i) {
        int i2;
        w73 w73Var4;
        m77 m77Var2;
        ob5 ob5VarM2743a;
        k93Var.m6067d0(942524247);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(m77Var) : k93Var.m6074h(m77Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6072g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            ob5 ob5VarM7964h = ob8.m7964h(ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13), 46.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            int i3 = i2;
            mt7 mt7Var = ot7.f26218a;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
            bh1 bh1VarM2831y = e72.m2831y(52320693, new C0756uc(w73Var, (byte) 20), k93Var);
            int i4 = i3 >> 3;
            int i5 = nb3.f23497d | 196608 | (i4 & 14);
            e72.m2809c(nb3Var, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var, i5, 24);
            ob5 ob5VarM7531R = ni0.m7531R(new if4(1.0f, true), 12.0f, 0.0f, 2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            ob5 ob5VarM7975s = ob8.m7975s(ob8.m7964h(lb5Var, 46.0f), 0.0f, 220.0f, 1);
            if (z) {
                k93Var.m6065c0(-530794519);
                k93Var.m6090p(false);
                ob5VarM2743a = lb5Var;
            } else {
                k93Var.m6065c0(-530795432);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new h67((byte) 28);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM2743a = e38.m2743a(lb5Var, (y73) objM6051Q);
                k93Var.m6090p(false);
            }
            m77Var2 = m77Var;
            e72.m2809c(nb3Var, mt7VarM8136b, ob5VarM7975s.mo6714D(ob5VarM2743a), w73Var2, 0L, e72.m2831y(1438758715, new C0867xc((Object) m77Var2, (byte) 24), k93Var), k93Var, i5 | (i4 & 7168), 16);
            k93Var.m6090p(true);
            if (w73Var3 != null) {
                k93Var.m6065c0(-111235299);
                w73Var4 = w73Var3;
                e72.m2809c(nb3Var, mt7Var, ob8.m7970n(lb5Var, 46.0f), null, 0L, e72.m2831y(1171778320, new C0756uc(w73Var4, (byte) 21), k93Var), k93Var, i5, 24);
                k93Var.m6090p(false);
            } else {
                w73Var4 = w73Var3;
                k93Var.m6065c0(550613557);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 46.0f));
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
        } else {
            w73Var4 = w73Var3;
            m77Var2 = m77Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c91(m77Var2, nb3Var, w73Var, z, w73Var2, ob5Var, w73Var4, i);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m6111j(o97 o97Var, boolean z, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(53205552);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(o97Var) : k93Var2.m6074h(o97Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            j39 j39Var = o97Var.f25029d;
            String str = o97Var.f25027b;
            String str2 = o97Var.f25028c;
            if (j39Var == null || nl8.m7654p0(j39Var.f15651a) || nl8.m7654p0(j39Var.f15652b)) {
                j39Var = null;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            boolean z2 = z && j39Var != null;
            String strM2880a = ec4.m2880a((dl8) kk8.f18175a0.getValue(), new Object[0], k93Var2);
            tr7 tr7Var = new tr7(0);
            boolean zM6074h = k93Var2.m6074h(j39Var) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var2.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new f30(j39Var, y73Var);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2814h = e72.m2814h(qp4.m8834C(ob5VarM7962f, 0.0f, z2, strM2880a, tr7Var, (w73) objM6051Q, 1), ot7.m8136b(24.0f));
            long j = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.065f, j);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM7530Q = ni0.m7530Q(kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var), 1.0f, bc1.m1005c(0.045f, j), ot7.m8136b(24.0f)), 14.0f, 10.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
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
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 34.0f), ot7.m8136b(10.0f)), jo7.m5801h(4286019447L), nk3Var);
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
            if (nl8.m7654p0(str2)) {
                k93Var2.m6065c0(1219256860);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1219168448);
                m6102a(str2, ob8.m7960d(lb5Var, 1.0f), k93Var2, 48);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            C0624qt c0624qt = new C0624qt();
            if (!nl8.m7654p0(str)) {
                int iM8932d = c0624qt.m8932d(new ff8(jo7.m5801h(4288716960L), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                try {
                    c0624qt.m8930b(str);
                    c0624qt.m8931c(iM8932d);
                    c0624qt.m8930b(" - ");
                } catch (Throwable th) {
                    c0624qt.m8931c(iM8932d);
                    throw th;
                }
            }
            int iM8932d2 = c0624qt.m8932d(new ff8(0L, 0L, p13.f26602n, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
            try {
                c0624qt.m8930b(o97Var.f25026a);
                c0624qt.m8931c(iM8932d2);
                pw8.m8566c(c0624qt.m8933e(), ni0.m7531R(new if4(1.0f, true), 10.0f, 0.0f, 2), j, qu4.m8959o(14), null, cp4.m1997D(k93Var2), 0L, null, qu4.m8959o(20), 2, false, 1, 0, null, null, null, k93Var, 24960, 25008, 501608);
                k93Var2 = k93Var;
                lq3.m6935a(l14.m6473u(), null, ob8.m7970n(lb5Var, 24.0f), j, k93Var2, 3504, 0);
                k93Var2.m6090p(true);
            } catch (Throwable th2) {
                c0624qt.m8931c(iM8932d2);
                throw th2;
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(o97Var, z, y73Var, i, (byte) 6);
        }
    }
}
