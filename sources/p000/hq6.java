package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hq6 {

    /* JADX INFO: renamed from: a */
    public static final long f13221a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f13222b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final float f13223c = 48.0f;

    /* JADX INFO: renamed from: A */
    public static final void m4665A(String str, nb3 nb3Var, es6 es6Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, k93 k93Var, int i) {
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1560572492);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(nb3Var) : k93Var2.m6074h(nb3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6066d(es6Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 1048576 : 524288;
        }
        if (k93Var2.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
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
            int i3 = i2;
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
            bh1 bh1VarM2831y = e72.m2831y(670368938, new C0756uc(w73Var, (byte) 19), k93Var2);
            int i4 = nb3.f23497d | 196608 | ((i3 >> 3) & 14);
            e72.m2809c(nb3Var, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var2, i4, 24);
            e72.m2809c(nb3Var, ot7.m8136b(28.0f), ob8.m7964h(new if4(1.0f, true), 46.0f), null, 0L, e72.m2831y(-441911839, new C0793vc(str, (byte) 16), k93Var2), k93Var2, i4, 24);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5Var, 138.0f), 46.0f);
            bh1 bh1VarM2831y2 = e72.m2831y(1770504098, new kh4(w73Var2, es6Var, w73Var3, w73Var4, (byte) 11), k93Var2);
            k93Var2 = k93Var2;
            e72.m2809c(nb3Var, mt7VarM8136b, ob5VarM7964h, null, 0L, bh1VarM2831y2, k93Var2, i4, 24);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yg1(str, nb3Var, es6Var, w73Var, w73Var2, w73Var3, w73Var4, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:153:0x0305  */
    /* JADX WARN: Code duplicated, block: B:156:0x0317  */
    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0345  */
    /* JADX WARN: Code duplicated, block: B:162:0x0349  */
    /* JADX WARN: Code duplicated, block: B:165:0x035a  */
    /* JADX WARN: Code duplicated, block: B:167:0x037f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0393  */
    /* JADX WARN: Code duplicated, block: B:171:0x0398  */
    /* JADX WARN: Code duplicated, block: B:174:0x039e  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:185:0x040a  */
    /* JADX WARN: Code duplicated, block: B:186:0x040e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0427  */
    /* JADX WARN: Code duplicated, block: B:192:0x0446  */
    /* JADX WARN: Code duplicated, block: B:195:0x0452  */
    /* JADX WARN: Code duplicated, block: B:197:0x0455  */
    /* JADX WARN: Code duplicated, block: B:200:0x0486  */
    /* JADX WARN: Code duplicated, block: B:201:0x048a  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x0519  */
    /* JADX WARN: Code duplicated, block: B:211:0x0522  */
    /* JADX WARN: Code duplicated, block: B:214:0x0572  */
    /* JADX WARN: Code duplicated, block: B:216:0x0576  */
    /* JADX WARN: Code duplicated, block: B:219:0x0583  */
    /* JADX WARN: Code duplicated, block: B:221:0x0587  */
    /* JADX WARN: Code duplicated, block: B:222:0x058a  */
    /* JADX WARN: Code duplicated, block: B:226:0x059f  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:230:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:232:0x05d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:237:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:241:0x05f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:246:0x061a  */
    /* JADX WARN: Code duplicated, block: B:251:0x0626  */
    /* JADX WARN: Code duplicated, block: B:254:0x062d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x062f  */
    /* JADX WARN: Code duplicated, block: B:259:0x065f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0663  */
    /* JADX INFO: renamed from: B */
    public static final void m4666B(j39 j39Var, final boolean z, final String str, final w73 w73Var, w73 w73Var2, ob5 ob5Var, final boolean z2, final boolean z3, final w73 w73Var3, boolean z4, final boolean z5, final w73 w73Var4, final jg8 jg8Var, k93 k93Var, final int i) {
        w73 w73Var5;
        ob5 ob5Var2;
        k93 k93Var2;
        jg8 jg8VarM8873b;
        C0769up c0769up;
        float f;
        jg8 jg8Var2;
        int i2;
        int i3;
        lb5 lb5Var;
        float f2;
        ob5 ob5VarM8834C;
        C0769up c0769up2;
        k93 k93Var3;
        boolean z6;
        dc4 dc4Var;
        jg8 jg8Var3;
        boolean zM6070f;
        Object objM6051Q;
        long j;
        C0769up c0769up3;
        boolean z7;
        float f3;
        float f4;
        float f5;
        boolean zM6070f2;
        Object objM6051Q2;
        C0769up c0769up4;
        C0769up c0769up5;
        String strM5503c;
        float f6;
        boolean z8;
        boolean zM6070f3;
        Object objM6051Q3;
        C0769up c0769up6;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objM6051Q4;
        boolean z12;
        Object objM6051Q5;
        boolean z13;
        ob5 ob5VarM2744b;
        Object objM6051Q6;
        int i4;
        float f7;
        String str2;
        final j39 j39Var2 = j39Var;
        final boolean z14 = z4;
        k93 k93Var4 = k93Var;
        str.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var4.m6067d0(1418288867);
        int i5 = i | ((i & 8) == 0 ? k93Var4.m6070f(j39Var2) : k93Var4.m6074h(j39Var2) ? 4 : 2) | (k93Var4.m6072g(z) ? 32 : 16) | (k93Var4.m6070f(str) ? 256 : 128) | (k93Var4.m6074h(w73Var) ? 2048 : 1024) | (k93Var4.m6074h(w73Var2) ? 16384 : 8192) | 196608 | (k93Var4.m6072g(z2) ? 1048576 : 524288) | (k93Var4.m6072g(z3) ? 8388608 : 4194304) | (k93Var4.m6074h(w73Var3) ? 67108864 : 33554432) | (k93Var4.m6072g(z14) ? 536870912 : 268435456);
        int i6 = (k93Var4.m6072g(z5) ? (char) 4 : (char) 2) | (k93Var4.m6074h(w73Var4) ? ' ' : (char) 16) | (k93Var4.m6070f(jg8Var) ? (char) 256 : (char) 128);
        if (k93Var4.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            if (jg8Var == null) {
                k93Var4.m6065c0(1470984032);
                jg8VarM8873b = AbstractC0622qr.m8873b(z14 ? 1.0f : 0.0f, x11.m11780Q(180, 0, null, 6), "track-selection-reveal", k93Var4, 3120, 20);
                k93Var2 = k93Var4;
                k93Var2.m6090p(false);
            } else {
                k93Var2 = k93Var4;
                k93Var2.m6065c0(1470983381);
                k93Var2.m6090p(false);
                jg8VarM8873b = jg8Var;
            }
            float f8 = z14 ? 1.0f : 0.0f;
            float f9 = k93Var2.m6078j(oj1.f25531n) == ce4.f4131j ? -1.0f : 1.0f;
            lb5 lb5Var2 = lb5.f19503i;
            C0769up c0769up7 = ti1.f33974a;
            if (!z3 || (w73Var3 == null && !z14)) {
                float f10 = f9;
                jg8 jg8Var4 = jg8VarM8873b;
                k93Var2.m6065c0(1471012573);
                k93Var2.m6090p(false);
                c0769up = c0769up7;
                f = f10;
                jg8Var2 = jg8Var4;
                i2 = i6;
                i3 = i5;
                lb5Var = lb5Var2;
                f2 = 1.0f;
                ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z2 && z3, null, new tr7(0), w73Var, 5);
            } else {
                k93Var2.m6065c0(-1643692148);
                if (z14) {
                    k93Var2.m6065c0(-1643510086);
                    k93Var2.m6090p(false);
                    i4 = 1;
                    f7 = 1.0f;
                    str2 = null;
                } else {
                    k93Var2.m6065c0(1471002670);
                    i4 = 0;
                    String strM2880a = ec4.m2880a((dl8) ok8.f25796o0.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                    str2 = strM2880a;
                    f7 = 0.95f;
                }
                int i7 = i5 & 1879048192;
                boolean z15 = (i7 == 536870912) | ((i5 & 234881024) == 67108864);
                Object objM6051Q7 = k93Var2.m6051Q();
                if (z15 || objM6051Q7 == c0769up7) {
                    objM6051Q7 = new ln1((byte) 3, w73Var3, z14);
                    k93Var2.m6083l0(objM6051Q7);
                }
                w73 w73Var6 = (w73) objM6051Q7;
                boolean z16 = (i7 == 536870912) | ((i6 & 112) == 32) | ((i5 & 3670016) == 1048576) | ((i5 & 7168) == 2048);
                Object objM6051Q8 = k93Var2.m6051Q();
                if (z16 || objM6051Q8 == c0769up7) {
                    objM6051Q8 = new w73() { // from class: dp6
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            w73 w73Var7;
                            if (!z14) {
                                if (z2) {
                                    w73Var7 = w73Var;
                                }
                                return dc9.f5870a;
                            }
                            w73Var7 = w73Var4;
                            w73Var7.mo240b();
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q8);
                }
                ob5 ob5VarM8867z = qp4.m8867z(lb5Var2, w73Var6, (w73) objM6051Q8, f7, null, str2, new tr7(i4), 8);
                k93Var2.m6090p(false);
                ob5VarM8834C = ob5VarM8867z;
                c0769up = c0769up7;
                f = f9;
                jg8Var2 = jg8VarM8873b;
                lb5Var = lb5Var2;
                i2 = i6;
                f2 = 1.0f;
                i3 = i5;
            }
            ob5 ob5VarMo6714D = AbstractC0021ak.m340i(ob8.m7962f(lb5Var, f2), (z2 || z14) ? f2 : 0.38f).mo6714D(ob5VarM8834C);
            int i8 = i3 & 1879048192;
            boolean z17 = (i8 == 536870912) | ((i2 & 14) == 4) | ((i3 & 3670016) == 1048576);
            Object objM6051Q9 = k93Var.m6051Q();
            if (z17) {
                c0769up2 = c0769up;
            } else {
                c0769up2 = c0769up;
                if (objM6051Q9 != c0769up2) {
                    k93Var3 = k93Var;
                }
                ob5 ob5VarM7531R = ni0.m7531R(ob8.m7966j(e38.m2744b(ob5VarMo6714D, false, (y73) objM6051Q9), 64.0f, 0.0f, 2), 0.0f, 8.0f, 1);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
                int iHashCode = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l = k93Var3.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7531R);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                z6 = k93Var3.f17469S;
                dc4Var = te4.f33812a0;
                if (z6) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                tt4.m10369D(k93Var3);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 24.0f);
                jg8Var3 = jg8Var2;
                zM6070f = k93Var3.m6070f(jg8Var3);
                objM6051Q = k93Var3.m6051Q();
                if (zM6070f || objM6051Q == c0769up2) {
                    objM6051Q = new ip0(jg8Var3, (byte) 21);
                    k93Var3.m6083l0(objM6051Q);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) objM6051Q);
                if (z5) {
                    j = bc1.f2451e;
                } else {
                    j = f13222b;
                }
                ob5 ob5VarM6292o = kg3.m6292o(ob5VarM12788B, 1.8f, j, ot7.f26218a);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                c0769up3 = c0769up2;
                int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l2 = k93Var3.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM6292o);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                if (z5) {
                    k93Var3.m6065c0(19169368);
                    k93 k93Var5 = k93Var3;
                    lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 17.0f), bc1.f2451e, k93Var5, 3504, 0);
                    k93Var4 = k93Var5;
                    z7 = false;
                } else {
                    k93Var4 = k93Var3;
                    z7 = false;
                    k93Var4.m6065c0(19249131);
                }
                k93Var4.m6090p(z7);
                k93Var4.m6090p(true);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                if (z14) {
                    f3 = 36.0f;
                } else {
                    f3 = 0.0f;
                }
                f4 = f13223c;
                if (z14) {
                    f5 = 0.0f;
                } else {
                    f5 = f4;
                }
                ob5 ob5VarM7533T = ni0.m7533T(ob5VarM7962f, f3, 0.0f, f5, 0.0f, 10);
                float f11 = f8;
                float f12 = f;
                zM6070f2 = k93Var4.m6070f(jg8Var3) | k93Var4.m6064c(f11) | k93Var4.m6064c(f12);
                objM6051Q2 = k93Var4.m6051Q();
                if (zM6070f2) {
                    c0769up4 = c0769up3;
                } else {
                    c0769up4 = c0769up3;
                    if (objM6051Q2 == c0769up4) {
                    }
                    ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7533T, (y73) objM6051Q2);
                    lx0 lx0Var = fv7.f10115t;
                    c0769up5 = c0769up4;
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), lx0Var, k93Var4, 54);
                    int iHashCode3 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l3 = k93Var4.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, ob5VarM12788B2);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P3);
                    strM5503c = j39Var.m5503c();
                    if (nl8.m7654p0(strM5503c)) {
                        strM5503c = str;
                    }
                    m4694z(strM5503c, ob8.m7970n(lb5Var, 42.0f), z, k93Var4, ((i3 << 3) & 896) | 48);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f6 = Float.MAX_VALUE;
                    } else {
                        f6 = 1.0f;
                    }
                    if4 if4Var = new if4(f6, true);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var4, 6);
                    int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l4 = k93Var4.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, if4Var);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P4);
                    j39Var2 = j39Var;
                    String str3 = j39Var2.f15653c;
                    long j2 = bc1.f2451e;
                    pw8.m8565b(str3, null, j2, qu4.m8959o(16), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241514);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, lx0Var, k93Var4, 48);
                    int iHashCode5 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l5 = k93Var4.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var4, lb5Var);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, cu7VarM628a2);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P5);
                    String str4 = j39Var2.f15654d;
                    q03 q03VarM1997D = cp4.m1997D(k93Var4);
                    long jM8959o = qu4.m8959o(12);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    pw8.m8565b(str4, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), f13222b, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241512);
                    m4676h(j39Var2.f15652b, k93Var4, 0);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                    mx0 mx0Var = fv7.f10110o;
                    ob5 ob5VarM7970n2 = ob8.m7970n(uz0.f36301a.m10834b(lb5Var, mx0Var), f4);
                    if (i8 == 536870912) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zM6070f3 = z8 | k93Var4.m6070f(jg8Var3);
                    objM6051Q3 = k93Var4.m6051Q();
                    if (zM6070f3) {
                        c0769up6 = c0769up5;
                    } else {
                        c0769up6 = c0769up5;
                        if (objM6051Q3 != c0769up6) {
                            z14 = z4;
                        }
                        ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM7970n2, (y73) objM6051Q3);
                        if (z14) {
                            k93Var4.m6065c0(-364175147);
                            objM6051Q6 = k93Var4.m6051Q();
                            if (objM6051Q6 == c0769up6) {
                                objM6051Q6 = new lk6((byte) 17);
                                k93Var4.m6083l0(objM6051Q6);
                            }
                            ob5 ob5VarM2743a = e38.m2743a(lb5Var, (y73) objM6051Q6);
                            k93Var4.m6090p(false);
                            ob5Var2 = lb5Var;
                            ob5VarM2744b = ob5VarM2743a;
                            z13 = false;
                            w73Var5 = w73Var2;
                        } else {
                            k93Var4.m6065c0(-364168014);
                            if (z2 || !z3) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            tr7 tr7Var = new tr7(0);
                            boolean zM6070f4 = k93Var4.m6070f(jg8Var3);
                            ob5Var2 = lb5Var;
                            if ((i3 & 57344) == 16384) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = zM6070f4 | z10;
                            objM6051Q4 = k93Var4.m6051Q();
                            if (!z11 || objM6051Q4 == c0769up6) {
                                w73Var5 = w73Var2;
                                objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                                k93Var4.m6083l0(objM6051Q4);
                            } else {
                                w73Var5 = w73Var2;
                            }
                            ob5 ob5VarM8834C2 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var, (w73) objM6051Q4, 5);
                            if ((i3 & 14) != 4 || ((i3 & 8) != 0 && k93Var4.m6074h(j39Var2))) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            objM6051Q5 = k93Var4.m6051Q();
                            if (z12 || objM6051Q5 == c0769up6) {
                                objM6051Q5 = new tm6(j39Var2, (byte) 1);
                                k93Var4.m6083l0(objM6051Q5);
                            }
                            z13 = false;
                            ob5VarM2744b = e38.m2744b(ob5VarM8834C2, false, (y73) objM6051Q5);
                            k93Var4.m6090p(false);
                        }
                        ob5 ob5VarMo6714D2 = ob5VarM12788B3.mo6714D(ob5VarM2744b);
                        s15 s15VarM9036c3 = qz0.m9036c(mx0Var, z13);
                        int iHashCode6 = Long.hashCode(k93Var4.f17470T);
                        n16 n16VarM6082l6 = k93Var4.m6082l();
                        ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var4, ob5VarMo6714D2);
                        k93Var4.m6071f0();
                        if (k93Var4.f17469S) {
                            k93Var4.m6080k(dc4Var);
                        } else {
                            k93Var4.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var4, s15VarM9036c3);
                        tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l6);
                        ml1.m7232t(iHashCode6, k93Var4, qh1Var3, k93Var4);
                        tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P6);
                        lq3.m6935a(du4.m2566z(), null, null, j2, k93Var4, 3120, 4);
                        k93Var4.m6090p(true);
                        k93Var4.m6090p(true);
                    }
                    z14 = z4;
                    objM6051Q3 = new de1(z14, jg8Var3, (byte) 2);
                    k93Var4.m6083l0(objM6051Q3);
                    ob5 ob5VarM12788B4 = z14.m12788B(ob5VarM7970n2, (y73) objM6051Q3);
                    if (z14) {
                        k93Var4.m6065c0(-364175147);
                        objM6051Q6 = k93Var4.m6051Q();
                        if (objM6051Q6 == c0769up6) {
                            objM6051Q6 = new lk6((byte) 17);
                            k93Var4.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM2743a2 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                        k93Var4.m6090p(false);
                        ob5Var2 = lb5Var;
                        ob5VarM2744b = ob5VarM2743a2;
                        z13 = false;
                        w73Var5 = w73Var2;
                    } else {
                        k93Var4.m6065c0(-364168014);
                        if (z2) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        tr7 tr7Var2 = new tr7(0);
                        boolean zM6070f5 = k93Var4.m6070f(jg8Var3);
                        ob5Var2 = lb5Var;
                        if ((i3 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zM6070f5 | z10;
                        objM6051Q4 = k93Var4.m6051Q();
                        if (z11) {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        } else {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        ob5 ob5VarM8834C3 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var2, (w73) objM6051Q4, 5);
                        if ((i3 & 14) != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objM6051Q5 = k93Var4.m6051Q();
                        if (z12) {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        } else {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        z13 = false;
                        ob5VarM2744b = e38.m2744b(ob5VarM8834C3, false, (y73) objM6051Q5);
                        k93Var4.m6090p(false);
                    }
                    ob5 ob5VarMo6714D3 = ob5VarM12788B4.mo6714D(ob5VarM2744b);
                    s15 s15VarM9036c4 = qz0.m9036c(mx0Var, z13);
                    int iHashCode7 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l7 = k93Var4.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var4, ob5VarMo6714D3);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, s15VarM9036c4);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l7);
                    ml1.m7232t(iHashCode7, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P7);
                    lq3.m6935a(du4.m2566z(), null, null, j2, k93Var4, 3120, 4);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                }
                objM6051Q2 = new hb3(jg8Var3, f11, f12, (byte) 1);
                k93Var4.m6083l0(objM6051Q2);
                ob5 ob5VarM12788B5 = z14.m12788B(ob5VarM7533T, (y73) objM6051Q2);
                lx0 lx0Var2 = fv7.f10115t;
                c0769up5 = c0769up4;
                cu7 cu7VarM628a3 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), lx0Var2, k93Var4, 54);
                int iHashCode8 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l8 = k93Var4.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var4, ob5VarM12788B5);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var4, cu7VarM628a3);
                tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l8);
                ml1.m7232t(iHashCode8, k93Var4, qh1Var3, k93Var4);
                tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P8);
                strM5503c = j39Var.m5503c();
                if (nl8.m7654p0(strM5503c)) {
                    strM5503c = str;
                }
                m4694z(strM5503c, ob8.m7970n(lb5Var, 42.0f), z, k93Var4, ((i3 << 3) & 896) | 48);
                if (1.0f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f6 = Float.MAX_VALUE;
                } else {
                    f6 = 1.0f;
                }
                if4 if4Var2 = new if4(f6, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var4, 6);
                int iHashCode9 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l9 = k93Var4.m6082l();
                ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var4, if4Var2);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l9);
                ml1.m7232t(iHashCode9, k93Var4, qh1Var3, k93Var4);
                tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P9);
                j39Var2 = j39Var;
                String str5 = j39Var2.f15653c;
                long j3 = bc1.f2451e;
                pw8.m8565b(str5, null, j3, qu4.m8959o(16), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241514);
                cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, lx0Var2, k93Var4, 48);
                int iHashCode10 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l10 = k93Var4.m6082l();
                ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var4, lb5Var);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var4, cu7VarM628a4);
                tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l10);
                ml1.m7232t(iHashCode10, k93Var4, qh1Var3, k93Var4);
                tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P10);
                String str6 = j39Var2.f15654d;
                q03 q03VarM1997D2 = cp4.m1997D(k93Var4);
                long jM8959o2 = qu4.m8959o(12);
                if (1.0f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                pw8.m8565b(str6, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), f13222b, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241512);
                m4676h(j39Var2.f15652b, k93Var4, 0);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
                mx0 mx0Var2 = fv7.f10110o;
                ob5 ob5VarM7970n3 = ob8.m7970n(uz0.f36301a.m10834b(lb5Var, mx0Var2), f4);
                if (i8 == 536870912) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zM6070f3 = z8 | k93Var4.m6070f(jg8Var3);
                objM6051Q3 = k93Var4.m6051Q();
                if (zM6070f3) {
                    c0769up6 = c0769up5;
                    if (objM6051Q3 != c0769up6) {
                        z14 = z4;
                    }
                    ob5 ob5VarM12788B6 = z14.m12788B(ob5VarM7970n3, (y73) objM6051Q3);
                    if (z14) {
                        k93Var4.m6065c0(-364175147);
                        objM6051Q6 = k93Var4.m6051Q();
                        if (objM6051Q6 == c0769up6) {
                            objM6051Q6 = new lk6((byte) 17);
                            k93Var4.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM2743a3 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                        k93Var4.m6090p(false);
                        ob5Var2 = lb5Var;
                        ob5VarM2744b = ob5VarM2743a3;
                        z13 = false;
                        w73Var5 = w73Var2;
                    } else {
                        k93Var4.m6065c0(-364168014);
                        if (z2) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        tr7 tr7Var3 = new tr7(0);
                        boolean zM6070f6 = k93Var4.m6070f(jg8Var3);
                        ob5Var2 = lb5Var;
                        if ((i3 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zM6070f6 | z10;
                        objM6051Q4 = k93Var4.m6051Q();
                        if (z11) {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        } else {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        ob5 ob5VarM8834C4 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var3, (w73) objM6051Q4, 5);
                        if ((i3 & 14) != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objM6051Q5 = k93Var4.m6051Q();
                        if (z12) {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        } else {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        z13 = false;
                        ob5VarM2744b = e38.m2744b(ob5VarM8834C4, false, (y73) objM6051Q5);
                        k93Var4.m6090p(false);
                    }
                    ob5 ob5VarMo6714D4 = ob5VarM12788B6.mo6714D(ob5VarM2744b);
                    s15 s15VarM9036c5 = qz0.m9036c(mx0Var2, z13);
                    int iHashCode11 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l11 = k93Var4.m6082l();
                    ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var4, ob5VarMo6714D4);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, s15VarM9036c5);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l11);
                    ml1.m7232t(iHashCode11, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P11);
                    lq3.m6935a(du4.m2566z(), null, null, j3, k93Var4, 3120, 4);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                } else {
                    c0769up6 = c0769up5;
                }
                z14 = z4;
                objM6051Q3 = new de1(z14, jg8Var3, (byte) 2);
                k93Var4.m6083l0(objM6051Q3);
                ob5 ob5VarM12788B7 = z14.m12788B(ob5VarM7970n3, (y73) objM6051Q3);
                if (z14) {
                    k93Var4.m6065c0(-364175147);
                    objM6051Q6 = k93Var4.m6051Q();
                    if (objM6051Q6 == c0769up6) {
                        objM6051Q6 = new lk6((byte) 17);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM2743a4 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                    k93Var4.m6090p(false);
                    ob5Var2 = lb5Var;
                    ob5VarM2744b = ob5VarM2743a4;
                    z13 = false;
                    w73Var5 = w73Var2;
                } else {
                    k93Var4.m6065c0(-364168014);
                    if (z2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    tr7 tr7Var4 = new tr7(0);
                    boolean zM6070f7 = k93Var4.m6070f(jg8Var3);
                    ob5Var2 = lb5Var;
                    if ((i3 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zM6070f7 | z10;
                    objM6051Q4 = k93Var4.m6051Q();
                    if (z11) {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    } else {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ob5 ob5VarM8834C5 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var4, (w73) objM6051Q4, 5);
                    if ((i3 & 14) != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    objM6051Q5 = k93Var4.m6051Q();
                    if (z12) {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    } else {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    z13 = false;
                    ob5VarM2744b = e38.m2744b(ob5VarM8834C5, false, (y73) objM6051Q5);
                    k93Var4.m6090p(false);
                }
                ob5 ob5VarMo6714D5 = ob5VarM12788B7.mo6714D(ob5VarM2744b);
                s15 s15VarM9036c6 = qz0.m9036c(mx0Var2, z13);
                int iHashCode12 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l12 = k93Var4.m6082l();
                ob5 ob5VarM11941P12 = C0863x8.m11941P(k93Var4, ob5VarMo6714D5);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var4, s15VarM9036c6);
                tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l12);
                ml1.m7232t(iHashCode12, k93Var4, qh1Var3, k93Var4);
                tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P12);
                lq3.m6935a(du4.m2566z(), null, null, j3, k93Var4, 3120, 4);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
            }
            objM6051Q9 = new y73() { // from class: ep6
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    o38 o38Var = (o38) obj;
                    o38Var.getClass();
                    if (z14) {
                        boolean z18 = z5;
                        m38.m7101s(o38Var, z18 ? vz8.f37858i : vz8.f37859j);
                        m38.m7100r(o38Var, z18 ? jd4.m5641b(mc4.f21544Wa, new Object[0]) : jd4.m5641b(mc4.f21452Q8, new Object[0]));
                    } else if (!z2) {
                        m38.m7100r(o38Var, jd4.m5641b(mc4.f21820od, new Object[0]));
                    }
                    return dc9.f5870a;
                }
            };
            k93Var3 = k93Var;
            k93Var3.m6083l0(objM6051Q9);
            ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7966j(e38.m2744b(ob5VarMo6714D, false, (y73) objM6051Q9), 64.0f, 0.0f, 2), 0.0f, 8.0f, 1);
            s15 s15VarM9036c7 = qz0.m9036c(fv7.f10108m, false);
            int iHashCode13 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l13 = k93Var3.m6082l();
            ob5 ob5VarM11941P13 = C0863x8.m11941P(k93Var3, ob5VarM7531R2);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            z6 = k93Var3.f17469S;
            dc4Var = te4.f33812a0;
            if (z6) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var3, s15VarM9036c7);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l13);
            Integer numValueOf2 = Integer.valueOf(iHashCode13);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var3, numValueOf2);
            tt4.m10369D(k93Var3);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P13);
            ob5 ob5VarM7970n4 = ob8.m7970n(lb5Var, 24.0f);
            jg8Var3 = jg8Var2;
            zM6070f = k93Var3.m6070f(jg8Var3);
            objM6051Q = k93Var3.m6051Q();
            if (zM6070f) {
                objM6051Q = new ip0(jg8Var3, (byte) 21);
                k93Var3.m6083l0(objM6051Q);
            } else {
                objM6051Q = new ip0(jg8Var3, (byte) 21);
                k93Var3.m6083l0(objM6051Q);
            }
            ob5 ob5VarM12788B8 = z14.m12788B(ob5VarM7970n4, (y73) objM6051Q);
            if (z5) {
                j = bc1.f2451e;
            } else {
                j = f13222b;
            }
            ob5 ob5VarM6292o2 = kg3.m6292o(ob5VarM12788B8, 1.8f, j, ot7.f26218a);
            s15 s15VarM9036c8 = qz0.m9036c(fv7.f10109n, false);
            c0769up3 = c0769up2;
            int iHashCode14 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l14 = k93Var3.m6082l();
            ob5 ob5VarM11941P14 = C0863x8.m11941P(k93Var3, ob5VarM6292o2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, s15VarM9036c8);
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l14);
            ml1.m7232t(iHashCode14, k93Var3, qh1Var7, k93Var3);
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P14);
            if (z5) {
                k93Var3.m6065c0(19169368);
                k93 k93Var6 = k93Var3;
                lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 17.0f), bc1.f2451e, k93Var6, 3504, 0);
                k93Var4 = k93Var6;
                z7 = false;
            } else {
                k93Var4 = k93Var3;
                z7 = false;
                k93Var4.m6065c0(19249131);
            }
            k93Var4.m6090p(z7);
            k93Var4.m6090p(true);
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            if (z14) {
                f3 = 36.0f;
            } else {
                f3 = 0.0f;
            }
            f4 = f13223c;
            if (z14) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            ob5 ob5VarM7533T2 = ni0.m7533T(ob5VarM7962f2, f3, 0.0f, f5, 0.0f, 10);
            float f13 = f8;
            float f14 = f;
            zM6070f2 = k93Var4.m6070f(jg8Var3) | k93Var4.m6064c(f13) | k93Var4.m6064c(f14);
            objM6051Q2 = k93Var4.m6051Q();
            if (zM6070f2) {
                c0769up4 = c0769up3;
                if (objM6051Q2 == c0769up4) {
                }
                ob5 ob5VarM12788B9 = z14.m12788B(ob5VarM7533T2, (y73) objM6051Q2);
                lx0 lx0Var3 = fv7.f10115t;
                c0769up5 = c0769up4;
                cu7 cu7VarM628a5 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), lx0Var3, k93Var4, 54);
                int iHashCode15 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l15 = k93Var4.m6082l();
                ob5 ob5VarM11941P15 = C0863x8.m11941P(k93Var4, ob5VarM12788B9);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var4, cu7VarM628a5);
                tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l15);
                ml1.m7232t(iHashCode15, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P15);
                strM5503c = j39Var.m5503c();
                if (nl8.m7654p0(strM5503c)) {
                    strM5503c = str;
                }
                m4694z(strM5503c, ob8.m7970n(lb5Var, 42.0f), z, k93Var4, ((i3 << 3) & 896) | 48);
                if (1.0f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f6 = Float.MAX_VALUE;
                } else {
                    f6 = 1.0f;
                }
                if4 if4Var3 = new if4(f6, true);
                xc1 xc1VarM11457a3 = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var4, 6);
                int iHashCode16 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l16 = k93Var4.m6082l();
                ob5 ob5VarM11941P16 = C0863x8.m11941P(k93Var4, if4Var3);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var4, xc1VarM11457a3);
                tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l16);
                ml1.m7232t(iHashCode16, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P16);
                j39Var2 = j39Var;
                String str7 = j39Var2.f15653c;
                long j4 = bc1.f2451e;
                pw8.m8565b(str7, null, j4, qu4.m8959o(16), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241514);
                cu7 cu7VarM628a6 = au7.m628a(r00.f29640a, lx0Var3, k93Var4, 48);
                int iHashCode17 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l17 = k93Var4.m6082l();
                ob5 ob5VarM11941P17 = C0863x8.m11941P(k93Var4, lb5Var);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var4, cu7VarM628a6);
                tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l17);
                ml1.m7232t(iHashCode17, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P17);
                String str8 = j39Var2.f15654d;
                q03 q03VarM1997D3 = cp4.m1997D(k93Var4);
                long jM8959o3 = qu4.m8959o(12);
                if (1.0f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                pw8.m8565b(str8, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), f13222b, jM8959o3, null, null, q03VarM1997D3, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241512);
                m4676h(j39Var2.f15652b, k93Var4, 0);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
                mx0 mx0Var3 = fv7.f10110o;
                ob5 ob5VarM7970n5 = ob8.m7970n(uz0.f36301a.m10834b(lb5Var, mx0Var3), f4);
                if (i8 == 536870912) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zM6070f3 = z8 | k93Var4.m6070f(jg8Var3);
                objM6051Q3 = k93Var4.m6051Q();
                if (zM6070f3) {
                    c0769up6 = c0769up5;
                    if (objM6051Q3 != c0769up6) {
                        z14 = z4;
                    }
                    ob5 ob5VarM12788B10 = z14.m12788B(ob5VarM7970n5, (y73) objM6051Q3);
                    if (z14) {
                        k93Var4.m6065c0(-364175147);
                        objM6051Q6 = k93Var4.m6051Q();
                        if (objM6051Q6 == c0769up6) {
                            objM6051Q6 = new lk6((byte) 17);
                            k93Var4.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM2743a5 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                        k93Var4.m6090p(false);
                        ob5Var2 = lb5Var;
                        ob5VarM2744b = ob5VarM2743a5;
                        z13 = false;
                        w73Var5 = w73Var2;
                    } else {
                        k93Var4.m6065c0(-364168014);
                        if (z2) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        tr7 tr7Var5 = new tr7(0);
                        boolean zM6070f8 = k93Var4.m6070f(jg8Var3);
                        ob5Var2 = lb5Var;
                        if ((i3 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = zM6070f8 | z10;
                        objM6051Q4 = k93Var4.m6051Q();
                        if (z11) {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        } else {
                            w73Var5 = w73Var2;
                            objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        ob5 ob5VarM8834C6 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var5, (w73) objM6051Q4, 5);
                        if ((i3 & 14) != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objM6051Q5 = k93Var4.m6051Q();
                        if (z12) {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        } else {
                            objM6051Q5 = new tm6(j39Var2, (byte) 1);
                            k93Var4.m6083l0(objM6051Q5);
                        }
                        z13 = false;
                        ob5VarM2744b = e38.m2744b(ob5VarM8834C6, false, (y73) objM6051Q5);
                        k93Var4.m6090p(false);
                    }
                    ob5 ob5VarMo6714D6 = ob5VarM12788B10.mo6714D(ob5VarM2744b);
                    s15 s15VarM9036c9 = qz0.m9036c(mx0Var3, z13);
                    int iHashCode18 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l18 = k93Var4.m6082l();
                    ob5 ob5VarM11941P18 = C0863x8.m11941P(k93Var4, ob5VarMo6714D6);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var4, s15VarM9036c9);
                    tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l18);
                    ml1.m7232t(iHashCode18, k93Var4, qh1Var7, k93Var4);
                    tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P18);
                    lq3.m6935a(du4.m2566z(), null, null, j4, k93Var4, 3120, 4);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                } else {
                    c0769up6 = c0769up5;
                }
                z14 = z4;
                objM6051Q3 = new de1(z14, jg8Var3, (byte) 2);
                k93Var4.m6083l0(objM6051Q3);
                ob5 ob5VarM12788B11 = z14.m12788B(ob5VarM7970n5, (y73) objM6051Q3);
                if (z14) {
                    k93Var4.m6065c0(-364175147);
                    objM6051Q6 = k93Var4.m6051Q();
                    if (objM6051Q6 == c0769up6) {
                        objM6051Q6 = new lk6((byte) 17);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM2743a6 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                    k93Var4.m6090p(false);
                    ob5Var2 = lb5Var;
                    ob5VarM2744b = ob5VarM2743a6;
                    z13 = false;
                    w73Var5 = w73Var2;
                } else {
                    k93Var4.m6065c0(-364168014);
                    if (z2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    tr7 tr7Var6 = new tr7(0);
                    boolean zM6070f9 = k93Var4.m6070f(jg8Var3);
                    ob5Var2 = lb5Var;
                    if ((i3 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zM6070f9 | z10;
                    objM6051Q4 = k93Var4.m6051Q();
                    if (z11) {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    } else {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ob5 ob5VarM8834C7 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var6, (w73) objM6051Q4, 5);
                    if ((i3 & 14) != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    objM6051Q5 = k93Var4.m6051Q();
                    if (z12) {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    } else {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    z13 = false;
                    ob5VarM2744b = e38.m2744b(ob5VarM8834C7, false, (y73) objM6051Q5);
                    k93Var4.m6090p(false);
                }
                ob5 ob5VarMo6714D7 = ob5VarM12788B11.mo6714D(ob5VarM2744b);
                s15 s15VarM9036c10 = qz0.m9036c(mx0Var3, z13);
                int iHashCode19 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l19 = k93Var4.m6082l();
                ob5 ob5VarM11941P19 = C0863x8.m11941P(k93Var4, ob5VarMo6714D7);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var4, s15VarM9036c10);
                tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l19);
                ml1.m7232t(iHashCode19, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P19);
                lq3.m6935a(du4.m2566z(), null, null, j4, k93Var4, 3120, 4);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
            } else {
                c0769up4 = c0769up3;
            }
            objM6051Q2 = new hb3(jg8Var3, f13, f14, (byte) 1);
            k93Var4.m6083l0(objM6051Q2);
            ob5 ob5VarM12788B12 = z14.m12788B(ob5VarM7533T2, (y73) objM6051Q2);
            lx0 lx0Var4 = fv7.f10115t;
            c0769up5 = c0769up4;
            cu7 cu7VarM628a7 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), lx0Var4, k93Var4, 54);
            int iHashCode110 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l110 = k93Var4.m6082l();
            ob5 ob5VarM11941P110 = C0863x8.m11941P(k93Var4, ob5VarM12788B12);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var4, cu7VarM628a7);
            tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l110);
            ml1.m7232t(iHashCode110, k93Var4, qh1Var7, k93Var4);
            tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P110);
            strM5503c = j39Var.m5503c();
            if (nl8.m7654p0(strM5503c)) {
                strM5503c = str;
            }
            m4694z(strM5503c, ob8.m7970n(lb5Var, 42.0f), z, k93Var4, ((i3 << 3) & 896) | 48);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f6 = Float.MAX_VALUE;
            } else {
                f6 = 1.0f;
            }
            if4 if4Var4 = new if4(f6, true);
            xc1 xc1VarM11457a4 = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var4, 6);
            int iHashCode111 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l111 = k93Var4.m6082l();
            ob5 ob5VarM11941P111 = C0863x8.m11941P(k93Var4, if4Var4);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var4, xc1VarM11457a4);
            tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l111);
            ml1.m7232t(iHashCode111, k93Var4, qh1Var7, k93Var4);
            tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P111);
            j39Var2 = j39Var;
            String str9 = j39Var2.f15653c;
            long j5 = bc1.f2451e;
            pw8.m8565b(str9, null, j5, qu4.m8959o(16), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241514);
            cu7 cu7VarM628a8 = au7.m628a(r00.f29640a, lx0Var4, k93Var4, 48);
            int iHashCode112 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l112 = k93Var4.m6082l();
            ob5 ob5VarM11941P112 = C0863x8.m11941P(k93Var4, lb5Var);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var4, cu7VarM628a8);
            tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l112);
            ml1.m7232t(iHashCode112, k93Var4, qh1Var7, k93Var4);
            tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P112);
            String str10 = j39Var2.f15654d;
            q03 q03VarM1997D4 = cp4.m1997D(k93Var4);
            long jM8959o4 = qu4.m8959o(12);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            pw8.m8565b(str10, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), f13222b, jM8959o4, null, null, q03VarM1997D4, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 24960, 24960, 241512);
            m4676h(j39Var2.f15652b, k93Var4, 0);
            k93Var4.m6090p(true);
            k93Var4.m6090p(true);
            k93Var4.m6090p(true);
            mx0 mx0Var4 = fv7.f10110o;
            ob5 ob5VarM7970n6 = ob8.m7970n(uz0.f36301a.m10834b(lb5Var, mx0Var4), f4);
            if (i8 == 536870912) {
                z8 = true;
            } else {
                z8 = false;
            }
            zM6070f3 = z8 | k93Var4.m6070f(jg8Var3);
            objM6051Q3 = k93Var4.m6051Q();
            if (zM6070f3) {
                c0769up6 = c0769up5;
                if (objM6051Q3 != c0769up6) {
                    z14 = z4;
                }
                ob5 ob5VarM12788B13 = z14.m12788B(ob5VarM7970n6, (y73) objM6051Q3);
                if (z14) {
                    k93Var4.m6065c0(-364175147);
                    objM6051Q6 = k93Var4.m6051Q();
                    if (objM6051Q6 == c0769up6) {
                        objM6051Q6 = new lk6((byte) 17);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM2743a7 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                    k93Var4.m6090p(false);
                    ob5Var2 = lb5Var;
                    ob5VarM2744b = ob5VarM2743a7;
                    z13 = false;
                    w73Var5 = w73Var2;
                } else {
                    k93Var4.m6065c0(-364168014);
                    if (z2) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    tr7 tr7Var7 = new tr7(0);
                    boolean zM6070f10 = k93Var4.m6070f(jg8Var3);
                    ob5Var2 = lb5Var;
                    if ((i3 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zM6070f10 | z10;
                    objM6051Q4 = k93Var4.m6051Q();
                    if (z11) {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    } else {
                        w73Var5 = w73Var2;
                        objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ob5 ob5VarM8834C8 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var7, (w73) objM6051Q4, 5);
                    if ((i3 & 14) != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    objM6051Q5 = k93Var4.m6051Q();
                    if (z12) {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    } else {
                        objM6051Q5 = new tm6(j39Var2, (byte) 1);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    z13 = false;
                    ob5VarM2744b = e38.m2744b(ob5VarM8834C8, false, (y73) objM6051Q5);
                    k93Var4.m6090p(false);
                }
                ob5 ob5VarMo6714D8 = ob5VarM12788B13.mo6714D(ob5VarM2744b);
                s15 s15VarM9036c11 = qz0.m9036c(mx0Var4, z13);
                int iHashCode113 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l113 = k93Var4.m6082l();
                ob5 ob5VarM11941P113 = C0863x8.m11941P(k93Var4, ob5VarMo6714D8);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(dc4Var);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var4, s15VarM9036c11);
                tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l113);
                ml1.m7232t(iHashCode113, k93Var4, qh1Var7, k93Var4);
                tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P113);
                lq3.m6935a(du4.m2566z(), null, null, j5, k93Var4, 3120, 4);
                k93Var4.m6090p(true);
                k93Var4.m6090p(true);
            } else {
                c0769up6 = c0769up5;
            }
            z14 = z4;
            objM6051Q3 = new de1(z14, jg8Var3, (byte) 2);
            k93Var4.m6083l0(objM6051Q3);
            ob5 ob5VarM12788B14 = z14.m12788B(ob5VarM7970n6, (y73) objM6051Q3);
            if (z14) {
                k93Var4.m6065c0(-364175147);
                objM6051Q6 = k93Var4.m6051Q();
                if (objM6051Q6 == c0769up6) {
                    objM6051Q6 = new lk6((byte) 17);
                    k93Var4.m6083l0(objM6051Q6);
                }
                ob5 ob5VarM2743a8 = e38.m2743a(lb5Var, (y73) objM6051Q6);
                k93Var4.m6090p(false);
                ob5Var2 = lb5Var;
                ob5VarM2744b = ob5VarM2743a8;
                z13 = false;
                w73Var5 = w73Var2;
            } else {
                k93Var4.m6065c0(-364168014);
                if (z2) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                tr7 tr7Var8 = new tr7(0);
                boolean zM6070f11 = k93Var4.m6070f(jg8Var3);
                ob5Var2 = lb5Var;
                if ((i3 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zM6070f11 | z10;
                objM6051Q4 = k93Var4.m6051Q();
                if (z11) {
                    w73Var5 = w73Var2;
                    objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                    k93Var4.m6083l0(objM6051Q4);
                } else {
                    w73Var5 = w73Var2;
                    objM6051Q4 = new qy4(jg8Var3, w73Var5, (byte) 1);
                    k93Var4.m6083l0(objM6051Q4);
                }
                ob5 ob5VarM8834C9 = qp4.m8834C(ob5Var2, 0.0f, z9, null, tr7Var8, (w73) objM6051Q4, 5);
                if ((i3 & 14) != 4) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                objM6051Q5 = k93Var4.m6051Q();
                if (z12) {
                    objM6051Q5 = new tm6(j39Var2, (byte) 1);
                    k93Var4.m6083l0(objM6051Q5);
                } else {
                    objM6051Q5 = new tm6(j39Var2, (byte) 1);
                    k93Var4.m6083l0(objM6051Q5);
                }
                z13 = false;
                ob5VarM2744b = e38.m2744b(ob5VarM8834C9, false, (y73) objM6051Q5);
                k93Var4.m6090p(false);
            }
            ob5 ob5VarMo6714D9 = ob5VarM12788B14.mo6714D(ob5VarM2744b);
            s15 s15VarM9036c12 = qz0.m9036c(mx0Var4, z13);
            int iHashCode114 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l114 = k93Var4.m6082l();
            ob5 ob5VarM11941P114 = C0863x8.m11941P(k93Var4, ob5VarMo6714D9);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var4, s15VarM9036c12);
            tt4.m10372G(qh1Var6, k93Var4, n16VarM6082l114);
            ml1.m7232t(iHashCode114, k93Var4, qh1Var7, k93Var4);
            tt4.m10372G(qh1Var8, k93Var4, ob5VarM11941P114);
            lq3.m6935a(du4.m2566z(), null, null, j5, k93Var4, 3120, 4);
            k93Var4.m6090p(true);
            k93Var4.m6090p(true);
        } else {
            w73Var5 = w73Var2;
            k93Var4.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var4.m6095u();
        if (hj7VarM6095u != null) {
            final w73 w73Var7 = w73Var5;
            final boolean z18 = z14;
            final ob5 ob5Var3 = ob5Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: bp6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    hq6.m4666B(j39Var2, z, str, w73Var, w73Var7, ob5Var3, z2, z3, w73Var3, z18, z5, w73Var4, jg8Var, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m4667C(int i, k93 k93Var) {
        k93Var.m6067d0(225084928);
        if (k93Var.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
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
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            m4675g(ob8.m7970n(lb5Var, 42.0f), 9.0f, k93Var, 54, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            m4675g(ob8.m7964h(ob8.m7962f(lb5Var, 0.82f), 16.0f), 0.0f, k93Var, 6, 2);
            m4675g(ob8.m7964h(ob8.m7962f(lb5Var, 0.5f), 12.0f), 0.0f, k93Var, 6, 2);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ff6(i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: D */
    public static final gm6 m4668D(sa6 sa6Var, String str, String str2) {
        String str3;
        lh6 lh6VarM12513J = y95.m12513J(sa6Var);
        s96 s96Var = sa6Var.f32015i;
        j39 j39Var = null;
        r96 r96Var = s96Var instanceof r96 ? (r96) s96Var : null;
        boolean z = r96Var != null && z14.m12812k(r96Var.f30179a, str) && ((str3 = r96Var.f30181c) == null || str2 == null || str3.equals(str2));
        j39 j39VarM9709c = sa6Var.m9709c();
        if (lh6VarM12513J != null && z) {
            j39Var = j39VarM9709c;
        }
        return new gm6(lh6VarM12513J, j39Var);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m4669a(String str, boolean z, w73 w73Var, boolean z2, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        hj7 hj7VarM6095u;
        boolean z6;
        boolean z7;
        Object objM6051Q;
        int i4;
        k93Var.m6067d0(1555381028);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= k93Var.m6072g(z3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (k93Var.m6074h(bh1Var)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var.m6053T(i3 & 1, z4)) {
                if (i5 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 52.0f);
                mt7 mt7Var = ot7.f26218a;
                ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), jo7.m5801h(4279834905L), e65.f7205r), 1.0f, bc1.m1005c(0.04f, bc1.f2451e), mt7Var);
                z7 = (i3 & 14) == 4;
                objM6051Q = k93Var.m6051Q();
                if (z7 || objM6051Q == ti1.f33974a) {
                    objM6051Q = new li4(str, (byte) 25);
                    k93Var.m6083l0(objM6051Q);
                }
                z14.m12806d(w73Var, e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q), z, null, null, e72.m2831y(57927874, new xm0(z, z6, bh1Var), k93Var), k93Var, ((i3 >> 6) & 14) | 1572864 | ((i3 << 3) & 896), 56);
                z5 = z6;
            } else {
                k93Var.m6056W();
                z5 = z3;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new dv3(str, z, w73Var, z5, bh1Var, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if (k93Var.m6074h(bh1Var)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (k93Var.m6053T(i3 & 1, z4)) {
            if (i5 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5.f19503i, 52.0f);
            mt7 mt7Var2 = ot7.f26218a;
            ob5 ob5VarM6292o2 = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n2, mt7Var2), jo7.m5801h(4279834905L), e65.f7205r), 1.0f, bc1.m1005c(0.04f, bc1.f2451e), mt7Var2);
            if ((i3 & 14) == 4) {
            }
            objM6051Q = k93Var.m6051Q();
            if (z7) {
                objM6051Q = new li4(str, (byte) 25);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new li4(str, (byte) 25);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12806d(w73Var, e38.m2744b(ob5VarM6292o2, false, (y73) objM6051Q), z, null, null, e72.m2831y(57927874, new xm0(z, z6, bh1Var), k93Var), k93Var, ((i3 >> 6) & 14) | 1572864 | ((i3 << 3) & 896), 56);
            z5 = z6;
        } else {
            k93Var.m6056W();
            z5 = z3;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new dv3(str, z, w73Var, z5, bh1Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0116 A[EDGE_INSN: B:97:0x0116->B:98:0x0118 BREAK  A[LOOP:0: B:92:0x0101->B:165:?]] */
    /* JADX INFO: renamed from: b */
    public static final void m4670b(fs6 fs6Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, boolean z2, boolean z3, w73 w73Var6, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        boolean z4;
        boolean z5;
        String strM2880a;
        boolean z6;
        String strM2880a2;
        w73 w73Var7;
        jk4 jk4Var;
        gk4 gk4Var;
        k93Var.m6067d0(-729990004);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(fs6Var) : k93Var.m6074h(fs6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var.m6072g(z2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= k93Var.m6072g(z3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var6) ? 536870912 : 268435456;
        }
        if (k93Var.m6053T(i2 & 1, (306783379 & i2) != 306783378)) {
            boolean z7 = fs6Var.f9927e;
            List list = fs6Var.f9924b;
            boolean z8 = fs6Var.f9947y;
            boolean z9 = fs6Var.f9938p;
            if (!z7) {
                if (z8) {
                    List list2 = fs6Var.f9921A;
                    if (!list2.isEmpty()) {
                        list = list2;
                    }
                }
                if (list != null && list.isEmpty()) {
                    z4 = false;
                    break;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z4 = false;
                        break;
                    } else if (fs6Var.m3652c((j39) it.next())) {
                        z4 = true;
                        break;
                    }
                }
            } else {
                z4 = false;
                break;
            }
            boolean z10 = z9 && (jk4Var = fs6Var.f9923a) != null && (gk4Var = jk4Var.f16366p) != null && gk4Var.f11326d;
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            int i3 = i2;
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            ob5 ob5VarM7964h = ob8.m7964h(tc5.m10164g(k93Var, ob5VarM11941P, fv7.f10073D, 1.0f, true), 56.0f);
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            iw5 iw5VarM7564o = ni0.m7564o(2, 10.0f);
            iw5 iw5Var = h21.f12063a;
            long j = bc1.f2451e;
            long j2 = bc1.f2448b;
            boolean z11 = z10;
            boolean z12 = z4;
            o99.m7857c(w73Var, ob5VarM7964h, z12, mt7VarM8136b, h21.m4358a(j, j2, bc1.m1005c(0.65f, j), j2, k93Var, 0), null, null, iw5VarM7564o, e72.m2831y(702576864, new eb3((byte) 6, z), k93Var), k93Var, ((i3 >> 6) & 14) | 817889280, 352);
            m4669a(ec4.m2880a((dl8) ok8.f25751P0.getValue(), new Object[0], k93Var), z12 && !fs6Var.f9928f, w73Var2, false, e72.m2831y(126375547, new pt3(fs6Var, (byte) 15), k93Var), k93Var, ((i3 >> 3) & 896) | 24576, 8);
            if (z2) {
                k93Var.m6065c0(-713641977);
                z5 = false;
                strM2880a = ec4.m2880a((dl8) ok8.f25771c.getValue(), new Object[0], k93Var);
            } else {
                z5 = false;
                k93Var.m6065c0(-713640032);
                strM2880a = ec4.m2880a((dl8) tj8.f34138h0.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(z5);
            boolean z13 = w73Var5 != null;
            boolean z14 = (i3 & 3670016) == 1048576;
            Object objM6051Q = k93Var.m6051Q();
            if (z14 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0346jb(w73Var5, (byte) 27);
                k93Var.m6083l0(objM6051Q);
            }
            m4669a(strM2880a, z13, (w73) objM6051Q, false, e72.m2831y(-1501481934, new fp6(z3, z2), k93Var), k93Var, 24576, 8);
            if (z11) {
                k93Var.m6065c0(-713622724);
                z6 = false;
                strM2880a2 = ec4.m2880a((dl8) xj8.f40483s.getValue(), new Object[0], k93Var);
                k93Var.m6090p(false);
            } else {
                z6 = false;
                if (!z9) {
                    k93Var.m6065c0(-713614429);
                    strM2880a2 = ec4.m2880a((dl8) cj8.f4502w.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                } else if (w73Var6 != null) {
                    k93Var.m6065c0(-713619230);
                    strM2880a2 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-713616551);
                    strM2880a2 = ec4.m2880a((dl8) bk8.f2848X.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                }
            }
            boolean z15 = (fs6Var.f9939q || (!z11 && z9 && (w73Var6 == null || z8))) ? z6 : true;
            if (z11) {
                w73Var7 = w73Var4;
            } else {
                w73Var7 = (!z9 || w73Var6 == null) ? w73Var3 : w73Var6;
            }
            m4669a(strM2880a2, z15, w73Var7, fs6Var.f9938p, e72.m2831y(-1332230349, new C0571pd(z11, fs6Var, (byte) 3), k93Var), k93Var, 24576, 0);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0051ba(fs6Var, z, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, z2, z3, w73Var6, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4671c(final jk4 jk4Var, final w73 w73Var, k93 k93Var, final int i) {
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-410018260);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(jk4Var) : k93Var2.m6074h(jk4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            re9 re9Var = jk4Var.f16363m;
            if (re9Var == null) {
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: gp6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = b;
                            dc9 dc9Var = dc9.f5870a;
                            int i3 = i;
                            w73 w73Var2 = w73Var;
                            jk4 jk4Var2 = jk4Var;
                            k93 k93Var3 = (k93) obj;
                            ((Integer) obj2).intValue();
                            int i4 = i3 | 1;
                            switch (b3) {
                                case 0:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                                case 1:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                                default:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            String string = nl8.m7639L0(re9Var.f30383a).toString();
            if (string.length() <= 0) {
                string = null;
            }
            String str = string;
            if (str == null) {
                hj7 hj7VarM6095u2 = k93Var2.m6095u();
                if (hj7VarM6095u2 != null) {
                    hj7VarM6095u2.f12920d = new m83() { // from class: gp6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = b2;
                            dc9 dc9Var = dc9.f5870a;
                            int i3 = i;
                            w73 w73Var2 = w73Var;
                            jk4 jk4Var2 = jk4Var;
                            k93 k93Var3 = (k93) obj;
                            ((Integer) obj2).intValue();
                            int i4 = i3 | 1;
                            switch (b3) {
                                case 0:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                                case 1:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                                default:
                                    hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2498q = ds7.m2498q(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 48.0f), !nl8.m7654p0(jk4Var.f16357g), null, new tr7(0), w73Var, 10);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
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
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 24.0f), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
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
            lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var, 17.0f), f13222b, k93Var2, 3504, 0);
            if (nl8.m7654p0(re9Var.f30387e)) {
                k93Var2.m6065c0(1837008300);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1836894468);
                l14.m6457d(re9Var.f30387e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u3 = k93Var2.m6095u();
        if (hj7VarM6095u3 != null) {
            final byte b3 = 2;
            hj7VarM6095u3.f12920d = new m83() { // from class: gp6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b4 = b3;
                    dc9 dc9Var = dc9.f5870a;
                    int i3 = i;
                    w73 w73Var2 = w73Var;
                    jk4 jk4Var2 = jk4Var;
                    k93 k93Var3 = (k93) obj;
                    ((Integer) obj2).intValue();
                    int i4 = i3 | 1;
                    switch (b4) {
                        case 0:
                            hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                            break;
                        case 1:
                            hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                            break;
                        default:
                            hq6.m4671c(jk4Var2, w73Var2, k93Var3, i15.m4828F(i4));
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4672d(int i, long j, k93 k93Var, ob5 ob5Var, String str, boolean z) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-140343509);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6068e(j) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(ob5Var, 1.0f), 0.0f, 50.0f, 0.0f, 72.0f, 5);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10118w, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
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
            pw8.m8565b(str, null, j, qu4.m8959o(20), null, null, cp4.m1996C(k93Var2), 0L, null, new ir8(3), qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var2, (i2 & 14) | 24576 | ((i2 << 3) & 896), 48, 258922);
            k93Var2 = k93Var2;
            if (z) {
                k93Var2.m6065c0(1385046610);
                String strM2880a = ec4.m2880a((dl8) cj8.f4411A.getValue(), new Object[0], k93Var2);
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                pw8.m8565b(strM2880a, null, f13222b, qu4.m8959o(14), null, null, q03VarM1997D, 0L, null, new ir8(3), qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1385359245);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ge6(str, j, z, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4673e(jk4 jk4Var, fs6 fs6Var, boolean z, y73 y73Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, w73 w73Var6, boolean z2, boolean z3, ob5 ob5Var, List list, w73 w73Var7, w73 w73Var8, k93 k93Var, int i) {
        int i2;
        lb5 lb5Var;
        boolean z4;
        int i3;
        Long lValueOf;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1229504949);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(jk4Var) : k93Var2.m6074h(jk4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(fs6Var) : k93Var2.m6074h(fs6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var2.m6074h(w73Var5) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var2.m6074h(w73Var6) ? 536870912 : 268435456;
        }
        int i4 = i2;
        int i5 = (k93Var2.m6072g(z2) ? 4 : 2) | (k93Var2.m6072g(z3) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128) | (k93Var2.m6070f(list) ? 2048 : 1024) | (k93Var2.m6074h(w73Var7) ? 16384 : 8192) | (k93Var2.m6074h(w73Var8) ? 131072 : 65536);
        if (k93Var2.m6053T(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 74899) == 74898) ? false : true)) {
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var2.m6070f(context) | k93Var2.m6070f(jk4Var.f16352b);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = C0863x8.m11977x(context, jk4Var.f16352b);
                k93Var2.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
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
            lb5 lb5Var2 = lb5.f19503i;
            C0863x8.m11953b(ob8.m7962f(lb5Var2, 1.0f), fv7.f10109n, e72.m2831y(351751785, new C0645rc(jk4Var, br3Var, y73Var, (byte) 26), k93Var2), k93Var2, 3126, 4);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 28.0f));
            String str = jk4Var.f16353c;
            ob5 ob5VarM12582l = yb4.m12582l(ob8.m7962f(lb5Var2, 1.0f), Integer.MAX_VALUE, new pv0(24.0f, (byte) 0));
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new lk6((byte) 18);
                k93Var2.m6083l0(objM6051Q2);
            }
            pw8.m8565b(str, e38.m2744b(ob5VarM12582l, false, (y73) objM6051Q2), bc1.f2451e, qu4.m8959o(21), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 1, false, 1, 0, null, null, k93Var2, 24960, 28032, 233320);
            if (nl8.m7654p0(jk4Var.f16354d)) {
                lb5Var = lb5Var2;
                z4 = false;
                k93Var2.m6065c0(265932707);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(265741158);
                lb5Var = lb5Var2;
                pw8.m8565b(jk4Var.f16354d, ni0.m7533T(lb5Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), f13222b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, 25008, 48, 259944);
                z4 = false;
                k93Var2.m6090p(false);
            }
            int i6 = jk4.f16349r | (i4 & 14);
            int i7 = i4 >> 9;
            m4671c(jk4Var, w73Var, k93Var2, (i7 & 112) | i6);
            if (w73Var7 != null) {
                k93Var2.m6065c0(266023940);
                int i8 = i5 >> 6;
                i3 = 1;
                gp4.m4233b(jk4Var, list, w73Var7, null, k93Var2, i6 | (i8 & 112) | (i8 & 896));
                k93Var2.m6090p(z4);
            } else {
                i3 = 1;
                k93Var2.m6065c0(266115235);
                k93Var2.m6090p(z4);
            }
            long j = fs6Var.f9929g;
            Long lValueOf2 = fs6Var.f9930h;
            if (lValueOf2 == null) {
                List list2 = fs6Var.f9924b;
                list2.getClass();
                if (list2.size() != j) {
                    lValueOf2 = null;
                    break;
                }
                Iterator it = list2.iterator();
                long jLongValue = 0;
                while (true) {
                    if (!it.hasNext()) {
                        lValueOf2 = Long.valueOf(jLongValue);
                        break;
                    }
                    String str2 = ((j39) it.next()).f15656f;
                    boolean z5 = z4;
                    char[] cArr = new char[i3];
                    cArr[z5 ? 1 : 0] = ':';
                    List listM7664z0 = nl8.m7664z0(str2, cArr);
                    int size = listM7664z0.size();
                    if (2 <= size && size < 4) {
                        Iterator it2 = listM7664z0.iterator();
                        long j2 = 0;
                        int i9 = z5 ? 1 : 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                lValueOf = Long.valueOf(j2);
                                break;
                            }
                            int i10 = i9 + 1;
                            Long lM10764b0 = ul8.m10764b0((String) it2.next());
                            if (lM10764b0 != null) {
                                long jLongValue2 = lM10764b0.longValue();
                                if (jLongValue2 >= 0 && (i9 <= 0 || jLongValue2 <= 59)) {
                                    j2 = (j2 * 60) + jLongValue2;
                                    if (j2 <= 86400) {
                                        i9 = i10;
                                    }
                                }
                            }
                            lValueOf = null;
                            break;
                        }
                    }
                    lValueOf = null;
                    break;
                    if (lValueOf == null) {
                        lValueOf2 = null;
                        break;
                    } else {
                        jLongValue = lValueOf.longValue() + jLongValue;
                        z4 = z5 ? 1 : 0;
                        i3 = 1;
                    }
                }
            }
            if (j < 0) {
                j = 0;
            }
            String strM5644e = jd4.m5644e(j);
            if (lValueOf2 != null) {
                Long l = lValueOf2.longValue() >= 0 ? lValueOf2 : null;
                if (l != null) {
                    long jLongValue3 = l.longValue();
                    long j3 = jLongValue3 / 3600;
                    long j4 = (jLongValue3 % 3600) / 60;
                    strM5644e = j3 > 0 ? jd4.m5641b(mc4.f21210A6, strM5644e, Long.valueOf(j3), Long.valueOf(j4)) : jd4.m5641b(mc4.f21783m8, strM5644e, Long.valueOf(j4));
                }
            }
            pw8.m8565b(strM5644e, null, f13222b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            int i11 = i4 >> 3;
            int i12 = i5 << 21;
            m4670b(fs6Var, z, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, z2, z3, w73Var8, k93Var, fs6.f9920C | (i11 & 14) | (i11 & 112) | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (i7 & 3670016) | (29360128 & i12) | (i12 & 234881024) | ((i5 << 12) & 1879048192));
            k93Var2 = k93Var;
            wv8.m11689h(lb5Var, 16.0f, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new nv5(jk4Var, fs6Var, z, y73Var, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, z2, z3, ob5Var, list, w73Var7, w73Var8, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m4674f(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1246252046);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM6216A = kf2.m6216A(ob8.m7962f(ob5Var, 1.0f), null, k93Var, 0, 1);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new lk6((byte) 21);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6216A, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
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
            C0863x8.m11953b(ob8.m7962f(lb5Var, 1.0f), fv7.f10109n, kg3.f17844u, k93Var, 3126, 4);
            m4675g(ob8.m7964h(ov6.m8180h(lb5Var, 28.0f, k93Var, lb5Var, 0.9f), 26.0f), 0.0f, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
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
            m4675g(ob8.m7970n(lb5Var, 22.0f), 11.0f, k93Var, 54, 0);
            m4675g(ob8.m7964h(ob8.m7974r(lb5Var, 110.0f), 16.0f), 0.0f, k93Var, 6, 2);
            ov6.m8170A(k93Var, true, lb5Var, 14.0f, k93Var);
            m4675g(ob8.m7964h(ob8.m7974r(lb5Var, 128.0f), 13.0f), 0.0f, k93Var, 6, 2);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            m4675g(ob8.m7964h(tc5.m10164g(k93Var, ob5VarM11941P3, qh1Var4, 1.0f, true), 56.0f), 28.0f, k93Var, 48, 0);
            k93Var.m6065c0(-362190079);
            for (int i3 = 0; i3 < 3; i3++) {
                m4675g(ob8.m7970n(lb5Var, 52.0f), 26.0f, k93Var, 54, 0);
            }
            xo4.m12268c(k93Var, ov6.m8179g(k93Var, false, true, lb5Var, 34.0f));
            k93Var.m6065c0(566739468);
            for (int i4 = 0; i4 < 5; i4++) {
                m4667C(0, k93Var);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 26.0f));
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m4675g(ob5 ob5Var, float f, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(-2127353700);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6064c(f) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                f = 6.0f;
            }
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(f)), jo7.m5801h(4280887593L), e65.f7205r), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        float f2 = f;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0941zc(ob5Var, f2, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX INFO: renamed from: h */
    public static final void m4676h(String str, k93 k93Var, int i) {
        C0239gd c0239gd;
        hj7 hj7VarM6095u;
        ae2 ae2Var;
        k93Var.m6067d0(264359517);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            String lowerCase = nl8.m7639L0(str).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase) {
                case "apple_music":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5 lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                case "spotify":
                    ae2Var = (ae2) ud2.f35477s.getValue();
                    lb5 lb5Var2 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var2, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var2, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                case "telegram":
                    ae2Var = (ae2) ud2.f35478t.getValue();
                    lb5 lb5Var3 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var3, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var3, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                case "applemusic":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5 lb5Var4 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var4, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var4, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                case "soundcloud":
                    ae2Var = (ae2) ud2.f35476r.getValue();
                    lb5 lb5Var5 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var5, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var5, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                case "apple":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5 lb5Var6 = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var6, 6.0f));
                    vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var6, 15.0f), null, null, 0.0f, null, k93Var, 392, 120);
                    break;
                default:
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        c0239gd = new C0239gd(str, i, (byte) 15);
                    }
            }
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            c0239gd = new C0239gd(str, i, (byte) 16);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m4677i(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1260799126);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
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
            pw8.m8565b(str, null, f13222b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 0, 261994);
            k93Var2 = k93Var;
            o99.m7873s(w73Var, null, false, null, null, null, kg3.f17843t, k93Var2, ((i2 >> 3) & 14) | 805306368, 510);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0165ed(str, w73Var, ob5Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v109, types: [mn4, nn1] */
    /* JADX WARN: Type inference failed for: r1v204 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r32v0 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX INFO: renamed from: j */
    public static final void m4678j(final java.lang.String r81, final float r82, final p000.w73 r83, final p000.y73 r84, final p000.y73 r85, final p000.q83 r86, p000.ms6 r87, p000.l86 r88, p000.ig9 r89, p000.v78 r90, final java.lang.String r91, p000.wo6 r92, p000.bj6 r93, final boolean r94, p000.r39 r95, final p000.m83 r96, final p000.y73 r97, final p000.y73 r98, p000.id0 r99, final p000.w73 r100, final p000.y73 r101, final boolean r102, p000.k93 r103, final int r104) {
        /*
            Method dump skipped, instruction units count: 4137
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hq6.m4678j(java.lang.String, float, w73, y73, y73, q83, ms6, l86, ig9, v78, java.lang.String, wo6, bj6, boolean, r39, m83, y73, y73, id0, w73, y73, boolean, k93, int):void");
    }

    /* JADX INFO: renamed from: k */
    public static final fs6 m4679k(ef5 ef5Var) {
        return (fs6) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: l */
    public static final String m4680l(ef5 ef5Var) {
        return (String) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: m */
    public static final xm6 m4681m(ef5 ef5Var) {
        return (xm6) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: n */
    public static final String m4682n(ef5 ef5Var) {
        return (String) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: o */
    public static final k59 m4683o(ef5 ef5Var) {
        return (k59) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: p */
    public static final List m4684p(ef5 ef5Var) {
        return (List) ef5Var.getValue();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 73191. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: q */
    public static final void m4685q(p000.fs6 r136, java.lang.String r137, boolean r138, float r139, p000.w73 r140, p000.y73 r141, p000.y73 r142, p000.m83 r143, p000.w73 r144, p000.w73 r145, p000.w73 r146, p000.y73 r147, p000.w73 r148, p000.w73 r149, p000.w73 r150, boolean r151, p000.w73 r152, p000.w73 r153, p000.m83 r154, p000.m83 r155, p000.m83 r156, p000.w73 r157, p000.w73 r158, p000.lh6 r159, p000.j39 r160, p000.m83 r161, p000.m83 r162, p000.w73 r163, boolean r164, boolean r165, p000.m83 r166, p000.y73 r167, p000.w73 r168, boolean r169, java.lang.String r170, p000.w73 r171, p000.w73 r172, p000.y73 r173, java.util.List r174, p000.w73 r175, p000.w73 r176, p000.w73 r177, p000.y73 r178, boolean r179, java.lang.Object r180, p000.n83 r181, p000.m83 r182, p000.xm6 r183, p000.w73 r184, p000.w73 r185, p000.y73 r186, p000.y73 r187, p000.k93 r188, int r189, int r190, int r191, int r192) {
        /*
            Method dump skipped, instruction units count: 7319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hq6.m4685q(fs6, java.lang.String, boolean, float, w73, y73, y73, m83, w73, w73, w73, y73, w73, w73, w73, boolean, w73, w73, m83, m83, m83, w73, w73, lh6, j39, m83, m83, w73, boolean, boolean, m83, y73, w73, boolean, java.lang.String, w73, w73, y73, java.util.List, w73, w73, w73, y73, boolean, java.lang.Object, n83, m83, xm6, w73, w73, y73, y73, k93, int, int, int, int):void");
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m4686r(ef5 ef5Var) {
        return ((Boolean) ef5Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m4687s(ef5 ef5Var) {
        return ((Boolean) ef5Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m4688t(ef5 ef5Var) {
        return ((Boolean) ef5Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: u */
    public static final j39 m4689u(ef5 ef5Var) {
        return (j39) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: v */
    public static final j39 m4690v(ef5 ef5Var) {
        return (j39) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: w */
    public static final rq6 m4691w(ef5 ef5Var) {
        return (rq6) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: x */
    public static final float m4692x(ef5 ef5Var) {
        return ((gb2) ef5Var.getValue()).f10801i;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x01de  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0212  */
    /* JADX INFO: renamed from: y */
    public static final void m4693y(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        k93 k93Var2;
        y73 y73Var2;
        C0769up c0769up;
        int i2;
        boolean z2;
        Object objM6051Q;
        k93Var.m6067d0(541157839);
        int i3 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192);
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            Object objM6051Q2 = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = new qz2();
                k93Var.m6083l0(objM6051Q2);
            }
            qz2 qz2Var = (qz2) objM6051Q2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up2) {
                objM6051Q3 = new C0461me(qz2Var, null, (byte) 4);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, dc9.f5870a);
            ob5 ob5VarM7533T = ni0.m7533T(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(ob5Var, 1.0f), 52.0f), ot7.m8136b(26.0f)), jo7.m5801h(4279900698L), e65.f7205r), 16.0f, 0.0f, 4.0f, 0.0f, 10);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            pr3 pr3VarM12505A = y95.m12505A();
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3VarM12505A, null, ob8.m7970n(lb5Var, 20.0f), f13222b, k93Var, 3504, 0);
            ob5 ob5VarM6236p = kf2.m6236p(tc5.m10165h(lb5Var, 10.0f, k93Var, 1.0f, true), qz2Var);
            long j = bc1.f2451e;
            lx8 lx8Var = new lx8(j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 0, 3, 119);
            boolean z3 = (i3 & 896) == 256;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z3) {
                c0769up = c0769up2;
            } else {
                c0769up = c0769up2;
                if (objM6051Q4 == c0769up) {
                }
                i2 = i3 & 112;
                int i4 = (i3 & 14) | 102236160 | i2 | ((i3 >> 3) & 7168);
                C0769up c0769up3 = c0769up;
                k93Var2 = k93Var;
                gw0.m4313b(str, y73Var, ob5VarM6236p, z, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q4, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1725930640, new C0793vc(str, (byte) 17), k93Var), k93Var2, i4, 221184, 15888);
                y73Var2 = y73Var;
                if (str.length() > 0) {
                    k93Var2.m6065c0(2085724798);
                    if (i2 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objM6051Q = k93Var2.m6051Q();
                    if (z2 || objM6051Q == c0769up3) {
                        objM6051Q = new C0313id(y73Var2, (byte) 17);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    z14.m12806d((w73) objM6051Q, null, z, null, null, kg3.f17842s, k93Var2, ((i3 >> 6) & 896) | 1572864, 58);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(233123631);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            }
            objM6051Q4 = new C0790v9(w73Var, (byte) 14);
            k93Var.m6083l0(objM6051Q4);
            i2 = i3 & 112;
            int i5 = (i3 & 14) | 102236160 | i2 | ((i3 >> 3) & 7168);
            C0769up c0769up4 = c0769up;
            k93Var2 = k93Var;
            gw0.m4313b(str, y73Var, ob5VarM6236p, z, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q4, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1725930640, new C0793vc(str, (byte) 17), k93Var), k93Var2, i5, 221184, 15888);
            y73Var2 = y73Var;
            if (str.length() > 0) {
                k93Var2.m6065c0(2085724798);
                if (i2 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var2.m6051Q();
                if (z2) {
                    objM6051Q = new C0313id(y73Var2, (byte) 17);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0313id(y73Var2, (byte) 17);
                    k93Var2.m6083l0(objM6051Q);
                }
                z14.m12806d((w73) objM6051Q, null, z, null, null, kg3.f17842s, k93Var2, ((i3 >> 6) & 896) | 1572864, 58);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(233123631);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            y73Var2 = y73Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gg3(str, y73Var2, w73Var, ob5Var, z, i);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m4694z(String str, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        int i2;
        lb5 lb5Var;
        boolean z2;
        k93 k93Var2 = k93Var;
        str.getClass();
        ob5Var.getClass();
        k93Var2.m6067d0(-56974266);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var2.m6070f(context) | ((i3 & 14) == 4);
            Object objM6051Q = k93Var2.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                yq3 yq3Var = new yq3(context);
                yq3Var.f42225c = str;
                er3.m3149a(yq3Var, 200);
                objM6051Q = yq3Var.m12708a();
                k93Var2.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(9.0f)), jo7.m5801h(4280295456L), e65.f7205r);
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
            pr3 pr3VarM3834w = fy5.m3834w();
            lb5 lb5Var2 = lb5.f19503i;
            lq3.m6935a(pr3VarM3834w, null, ob8.m7970n(lb5Var2, 24.0f), f13222b, k93Var2, 3504, 0);
            if (nl8.m7654p0(str)) {
                lb5Var = lb5Var2;
                z2 = false;
                k93Var2.m6065c0(902348578);
            } else {
                k93Var2.m6065c0(902258244);
                lb5Var = lb5Var2;
                z2 = false;
                l14.m6457d(br3Var, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var2 = k93Var;
            }
            k93Var2.m6090p(z2);
            tt4.m10380f((i3 >> 6) & 14, k93Var2, uz0.f36301a.mo10593a(lb5Var), z);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new nm4(str, ob5Var, z, i, (byte) 2);
        }
    }
}
