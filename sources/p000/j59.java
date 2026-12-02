package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j59 {

    /* JADX INFO: renamed from: a */
    public static final long f15751a = jo7.m5801h(4279111182L);

    /* JADX INFO: renamed from: b */
    public static final long f15752b = jo7.m5801h(4279703319L);

    /* JADX INFO: renamed from: c */
    public static final long f15753c = jo7.m5801h(4287795858L);

    /* JADX INFO: renamed from: d */
    public static final long f15754d = bc1.m1005c(0.12f, bc1.f2451e);

    /* JADX INFO: renamed from: e */
    public static final long f15755e = jo7.m5801h(4279571733L);

    /* JADX INFO: renamed from: f */
    public static final List f15756f = zl5.m13004D(new pe8(jo7.m5801h(4283519313L), 4567010310837239808L, 0.88f, 1.45f, 0.48f));

    /* JADX INFO: renamed from: a */
    public static final void m5507a(String str, pr3 pr3Var, w73 w73Var, boolean z, k93 k93Var, int i, int i2) {
        boolean z2;
        int i3;
        String str2 = str;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-685842894);
        int i4 = i | (k93Var2.m6070f(str2) ? 4 : 2) | (k93Var2.m6070f(pr3Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (k93Var2.m6072g(z2) ? 2048 : 1024);
        }
        int i6 = i3;
        if (k93Var2.m6053T(i6 & 1, (i6 & 1171) != 1170)) {
            boolean z3 = i5 != 0 ? false : z2;
            boolean z4 = w73Var != null;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            tr7 tr7Var = new tr7(0);
            boolean z5 = (i6 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z5 || objM6051Q == c0769up) {
                objM6051Q = new e97(w73Var, (byte) 7);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7970n, 0.0f, z4, str, tr7Var, (w73) objM6051Q, 1);
            str2 = str;
            boolean z6 = (i6 & 14) == 4;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z6 || objM6051Q2 == c0769up) {
                objM6051Q2 = new s87(str2, (byte) 11);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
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
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 38.0f);
            z2 = z3;
            e72.m2809c(null, mt7Var, ob5VarM7970n2, null, bc1.m1005c(z4 ? 0.065f : 0.035f, bc1.f2451e), e72.m2831y(640375218, new sm0(z3, z4, pr3Var, (byte) 2), k93Var2), k93Var, 196998, 8);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ol6(str2, pr3Var, w73Var, z2, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5508b(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        k93 k93Var2;
        ob5 ob5Var3;
        k93Var.m6067d0(-341744108);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i3 = i4 | (k93Var.m6070f(ob5Var2) ? 256 : 128);
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            ob5 ob5Var4 = i5 != 0 ? lb5.f19503i : ob5Var2;
            boolean z = w73Var != null;
            ob5 ob5VarM7964h = ob8.m7964h(ob5Var4, 48.0f);
            tr7 tr7Var = new tr7(0);
            boolean z2 = (i3 & 112) == 32;
            Object objM6051Q = k93Var.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new e97(w73Var, (byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7964h, 0.0f, z, null, tr7Var, (w73) objM6051Q, 5);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8834C);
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
            ob5Var3 = ob5Var4;
            pw8.m8565b(str, null, bc1.m1005c(z ? 1.0f : 0.94f, bc1.f2451e), qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 24576, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((Object) str, (Object) w73Var, (Object) ob5Var3, i, i2, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5509c(j39 j39Var, ob5 ob5Var, float f, k93 k93Var, int i) {
        int i2;
        float f2;
        boolean z;
        k93Var.m6067d0(-884463336);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 384;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(22.0f)), jo7.m5801h(4280887593L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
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
            pr3 pr3VarM3834w = fy5.m3834w();
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3VarM3834w, null, ob8.m7970n(lb5Var, 48.0f), f15753c, k93Var, 3504, 0);
            if (nl8.m7654p0(j39Var.f15655e)) {
                z = true;
                k93Var.m6065c0(185538948);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(185328179);
                z = true;
                l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(z);
            f2 = 22.0f;
        } else {
            k93Var.m6056W();
            f2 = f;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new q10(j39Var, ob5Var, f2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0240  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m5510d(final j39 j39Var, final String str, final pr3 pr3Var, final w73 w73Var, final boolean z, final boolean z2, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final String str2, final boolean z3, k93 k93Var, final int i) {
        k93 k93Var2;
        dc4 dc4Var;
        qh1 qh1Var;
        boolean z4;
        ob5 ob5VarM8834C;
        lb5 lb5Var;
        ob5 ob5Var;
        ob5 ob5VarM8834C2;
        String str3;
        k93Var.m6067d0(823442909);
        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(pr3Var) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6072g(z2) ? 131072 : 65536) | (k93Var.m6074h(w73Var2) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var4) ? 67108864 : 33554432) | (k93Var.m6070f(str2) ? 536870912 : 268435456);
        int i3 = k93Var.m6072g(z3) ? 4 : 2;
        if (k93Var.m6053T(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var, cu7VarM628a);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P);
            m5509c(j39Var, ob8.m7970n(lb5Var2, 84.0f), 0.0f, k93Var, j39.f15649n | 48 | (i2 & 14));
            if4 if4VarM10165h = tc5.m10165h(lb5Var2, 20.0f, k93Var, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4VarM10165h);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var4, k93Var);
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P2);
            String str4 = j39Var.f15653c;
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var2, 1.0f);
            if (w73Var3 != null) {
                z4 = false;
                dc4Var = dc4Var2;
                qh1Var = qh1Var5;
                ob5VarM8834C = qp4.m8834C(lb5Var2, 0.98f, false, jd4.m5641b(mc4.f21722i9, new Object[0]), new tr7(0), w73Var3, 2);
            } else {
                dc4Var = dc4Var2;
                qh1Var = qh1Var5;
                z4 = false;
                ob5VarM8834C = lb5Var2;
            }
            int i4 = z4;
            rq4.m9386d(str4, ob5VarM7962f2.mo6714D(ob5VarM8834C), 0L, z3, k93Var, (i3 << 9) & 7168, 4);
            ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var2, 1.0f);
            if (w73Var4 != null) {
                lb5Var = lb5Var2;
                ob5Var = ob5VarM7962f3;
                ob5VarM8834C2 = qp4.m8834C(lb5Var, 0.98f, false, jd4.m5641b(mc4.f21737j9, new Object[i4]), new tr7(i4), w73Var4, 2);
            } else {
                lb5Var = lb5Var2;
                ob5Var = ob5VarM7962f3;
                ob5VarM8834C2 = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5Var.mo6714D(ob5VarM8834C2);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(7.0f, true, new fr2((byte) 3)), lx0Var, k93Var, 54);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarMo6714D);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var4, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
            if (str2 == null) {
                str3 = j39Var.f15654d;
            } else {
                str3 = !nl8.m7654p0(str2) ? str2 : null;
                if (str3 == null) {
                    str3 = j39Var.f15654d;
                }
            }
            lb5 lb5Var3 = lb5Var;
            pw8.m8565b(str3, null, f15753c, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var3, 8.0f));
            if (z) {
                k93Var2.m6065c0(-720663712);
                m5507a(str, pr3Var, w73Var, z2, k93Var2, ((i2 >> 3) & 1022) | ((i2 >> 6) & 7168), 0);
            } else {
                k93Var2.m6065c0(-865647295);
            }
            k93Var2.m6090p(i4);
            m5507a(ec4.m2880a((dl8) cj8.f4504x.getValue(), new Object[i4], k93Var2), xo4.m12279n(), w73Var2, false, k93Var2, (i2 >> 12) & 896, 8);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: x49
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j59.m5510d(j39Var, str, pr3Var, w73Var, z, z2, w73Var2, w73Var3, w73Var4, str2, z3, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0159  */
    /* JADX WARN: Code duplicated, block: B:112:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0180  */
    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:123:0x020e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0212  */
    /* JADX WARN: Code duplicated, block: B:127:0x0226  */
    /* JADX WARN: Code duplicated, block: B:128:0x0229  */
    /* JADX WARN: Code duplicated, block: B:131:0x0251  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02af  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    /* JADX INFO: renamed from: e */
    public static final void m5511e(final String str, final lx5 lx5Var, final float f, final float f2, final w73 w73Var, boolean z, long j, ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        int i3;
        final boolean z2;
        int i4;
        long j2;
        int i5;
        ob5 ob5Var2;
        int i6;
        boolean z3;
        final ob5 ob5Var3;
        final long j3;
        hj7 hj7VarM6095u;
        int i7;
        lb5 lb5Var;
        ob5 ob5VarM8834C;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objM6051Q;
        boolean z7;
        ob5 ob5VarM2814h;
        long j4;
        ob5 ob5VarM11969p;
        boolean z8;
        dc4 dc4Var;
        float f3;
        float f4;
        k93Var.m6067d0(-2092638403);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? k93Var.m6070f(lx5Var) : k93Var.m6074h(lx5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6064c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6064c(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 16384 : 8192;
        }
        int i8 = i2 & 32;
        if (i8 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= k93Var.m6072g(z2) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    j2 = j;
                    if (k93Var.m6068e(j2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        ob5Var2 = ob5Var;
                        int i9 = k93Var.m6070f(ob5Var2) ? 8388608 : 4194304;
                        i3 |= i9;
                    } else {
                        ob5Var2 = ob5Var;
                    }
                    i3 |= i9;
                } else {
                    ob5Var2 = ob5Var;
                }
                i6 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i6 & 1, z3)) {
                    k93Var.m6058Y();
                    i7 = i & 1;
                    lb5Var = lb5.f19503i;
                    if (i7 != 0 || k93Var.m6036B()) {
                        if (i8 != 0) {
                            z2 = false;
                        }
                        if (i4 != 0) {
                            j2 = bc1.f2451e;
                        }
                        if ((i2 & 128) != 0) {
                            if (w73Var != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            tr7 tr7Var = new tr7(0);
                            if ((i6 & 57344) == 16384) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objM6051Q = k93Var.m6051Q();
                            if (z6 || objM6051Q == ti1.f33974a) {
                                objM6051Q = new e97(w73Var, (byte) 6);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var, (w73) objM6051Q, 5);
                            i6 &= -29360129;
                        } else {
                            ob5VarM8834C = ob5Var2;
                        }
                        z4 = z2;
                    } else {
                        k93Var.m6056W();
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                        }
                        ob5VarM8834C = ob5Var2;
                        z4 = z2;
                        lb5Var = lb5Var;
                    }
                    k93Var.m6091q();
                    if (w73Var != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    ob5VarM2814h = e72.m2814h(ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 6.0f, 0.0f, 2), 54.0f), ot7.m8136b(16.0f));
                    j4 = f15755e;
                    if (z4) {
                        ob5VarM11969p = k15.m5965v(ob5VarM2814h, j4, f15756f, null, 12);
                    } else {
                        ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, j4, e65.f7205r);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(ob5VarM11969p.mo6714D(ob5VarM8834C), 18.0f, 0.0f, 2);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    z8 = k93Var.f17469S;
                    ob5 ob5Var4 = ob5VarM8834C;
                    dc4Var = te4.f33812a0;
                    if (z8) {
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
                    ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 20.0f, 25.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7971o);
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
                    if (z7) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.94f;
                    }
                    lq3.m6936b(lx5Var, null, ob8.m7971o(lb5Var, f, f2), bc1.m1005c(f3, j2), k93Var, 56 | ((i6 >> 3) & 14), 0);
                    ov6.m8195w(k93Var, true, lb5Var, 12.0f, k93Var);
                    if (z7) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.94f;
                    }
                    pw8.m8565b(str, new if4(1.0f, true), bc1.m1005c(f4, j2), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i6 & 14) | 24576, 24960, 241512);
                    k93Var.m6090p(true);
                    j3 = j2;
                    z2 = z4;
                    ob5Var3 = ob5Var4;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    j3 = j2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: y49
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            j59.m5511e(str, lx5Var, f, f2, w73Var, z2, j3, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            j2 = j;
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    ob5Var2 = ob5Var;
                    if (k93Var.m6070f(ob5Var2)) {
                    }
                    i3 |= i9;
                } else {
                    ob5Var2 = ob5Var;
                }
                i3 |= i9;
            } else {
                ob5Var2 = ob5Var;
            }
            i6 = i3;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i6 & 1, z3)) {
                k93Var.m6058Y();
                i7 = i & 1;
                lb5Var = lb5.f19503i;
                if (i7 != 0) {
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        j2 = bc1.f2451e;
                    }
                    if ((i2 & 128) != 0) {
                        if (w73Var != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tr7 tr7Var2 = new tr7(0);
                        if ((i6 & 57344) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objM6051Q = k93Var.m6051Q();
                        if (z6) {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var2, (w73) objM6051Q, 5);
                        i6 &= -29360129;
                    } else {
                        ob5VarM8834C = ob5Var2;
                    }
                    z4 = z2;
                } else {
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        j2 = bc1.f2451e;
                    }
                    if ((i2 & 128) != 0) {
                        if (w73Var != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tr7 tr7Var3 = new tr7(0);
                        if ((i6 & 57344) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objM6051Q = k93Var.m6051Q();
                        if (z6) {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var3, (w73) objM6051Q, 5);
                        i6 &= -29360129;
                    } else {
                        ob5VarM8834C = ob5Var2;
                    }
                    z4 = z2;
                }
                k93Var.m6091q();
                if (w73Var != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ob5VarM2814h = e72.m2814h(ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 6.0f, 0.0f, 2), 54.0f), ot7.m8136b(16.0f));
                j4 = f15755e;
                if (z4) {
                    ob5VarM11969p = k15.m5965v(ob5VarM2814h, j4, f15756f, null, 12);
                } else {
                    ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, j4, e65.f7205r);
                }
                ob5 ob5VarM7531R2 = ni0.m7531R(ob5VarM11969p.mo6714D(ob5VarM8834C), 18.0f, 0.0f, 2);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7531R2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z8 = k93Var.f17469S;
                ob5 ob5Var5 = ob5VarM8834C;
                dc4Var = te4.f33812a0;
                if (z8) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var5 = fv7.f10075F;
                tt4.m10372G(qh1Var5, k93Var, cu7VarM628a2);
                qh1 qh1Var6 = fv7.f10074E;
                tt4.m10372G(qh1Var6, k93Var, n16VarM6082l3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                qh1 qh1Var7 = fv7.f10076G;
                tt4.m10372G(qh1Var7, k93Var, numValueOf2);
                tt4.m10369D(k93Var);
                qh1 qh1Var8 = fv7.f10073D;
                tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P3);
                ob5 ob5VarM7971o2 = ob8.m7971o(lb5Var, 20.0f, 25.0f);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM7971o2);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var, s15VarM9036c2);
                tt4.m10372G(qh1Var6, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var7, k93Var);
                tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P4);
                if (z7) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.94f;
                }
                lq3.m6936b(lx5Var, null, ob8.m7971o(lb5Var, f, f2), bc1.m1005c(f3, j2), k93Var, 56 | ((i6 >> 3) & 14), 0);
                ov6.m8195w(k93Var, true, lb5Var, 12.0f, k93Var);
                if (z7) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.94f;
                }
                pw8.m8565b(str, new if4(1.0f, true), bc1.m1005c(f4, j2), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i6 & 14) | 24576, 24960, 241512);
                k93Var.m6090p(true);
                j3 = j2;
                z2 = z4;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                j3 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: y49
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j59.m5511e(str, lx5Var, f, f2, w73Var, z2, j3, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        z2 = z;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                j2 = j;
                if (k93Var.m6068e(j2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    ob5Var2 = ob5Var;
                    if (k93Var.m6070f(ob5Var2)) {
                    }
                    i3 |= i9;
                } else {
                    ob5Var2 = ob5Var;
                }
                i3 |= i9;
            } else {
                ob5Var2 = ob5Var;
            }
            i6 = i3;
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i6 & 1, z3)) {
                k93Var.m6058Y();
                i7 = i & 1;
                lb5Var = lb5.f19503i;
                if (i7 != 0) {
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        j2 = bc1.f2451e;
                    }
                    if ((i2 & 128) != 0) {
                        if (w73Var != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tr7 tr7Var4 = new tr7(0);
                        if ((i6 & 57344) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objM6051Q = k93Var.m6051Q();
                        if (z6) {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var4, (w73) objM6051Q, 5);
                        i6 &= -29360129;
                    } else {
                        ob5VarM8834C = ob5Var2;
                    }
                    z4 = z2;
                } else {
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        j2 = bc1.f2451e;
                    }
                    if ((i2 & 128) != 0) {
                        if (w73Var != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tr7 tr7Var5 = new tr7(0);
                        if ((i6 & 57344) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objM6051Q = k93Var.m6051Q();
                        if (z6) {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new e97(w73Var, (byte) 6);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var5, (w73) objM6051Q, 5);
                        i6 &= -29360129;
                    } else {
                        ob5VarM8834C = ob5Var2;
                    }
                    z4 = z2;
                }
                k93Var.m6091q();
                if (w73Var != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ob5VarM2814h = e72.m2814h(ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 6.0f, 0.0f, 2), 54.0f), ot7.m8136b(16.0f));
                j4 = f15755e;
                if (z4) {
                    ob5VarM11969p = k15.m5965v(ob5VarM2814h, j4, f15756f, null, 12);
                } else {
                    ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, j4, e65.f7205r);
                }
                ob5 ob5VarM7531R3 = ni0.m7531R(ob5VarM11969p.mo6714D(ob5VarM8834C), 18.0f, 0.0f, 2);
                cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode5 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l5 = k93Var.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7531R3);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z8 = k93Var.f17469S;
                ob5 ob5Var6 = ob5VarM8834C;
                dc4Var = te4.f33812a0;
                if (z8) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var9 = fv7.f10075F;
                tt4.m10372G(qh1Var9, k93Var, cu7VarM628a3);
                qh1 qh1Var10 = fv7.f10074E;
                tt4.m10372G(qh1Var10, k93Var, n16VarM6082l5);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                qh1 qh1Var11 = fv7.f10076G;
                tt4.m10372G(qh1Var11, k93Var, numValueOf3);
                tt4.m10369D(k93Var);
                qh1 qh1Var12 = fv7.f10073D;
                tt4.m10372G(qh1Var12, k93Var, ob5VarM11941P5);
                ob5 ob5VarM7971o3 = ob8.m7971o(lb5Var, 20.0f, 25.0f);
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode6 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l6 = k93Var.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7971o3);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var9, k93Var, s15VarM9036c3);
                tt4.m10372G(qh1Var10, k93Var, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var, qh1Var11, k93Var);
                tt4.m10372G(qh1Var12, k93Var, ob5VarM11941P6);
                if (z7) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.94f;
                }
                lq3.m6936b(lx5Var, null, ob8.m7971o(lb5Var, f, f2), bc1.m1005c(f3, j2), k93Var, 56 | ((i6 >> 3) & 14), 0);
                ov6.m8195w(k93Var, true, lb5Var, 12.0f, k93Var);
                if (z7) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.94f;
                }
                pw8.m8565b(str, new if4(1.0f, true), bc1.m1005c(f4, j2), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i6 & 14) | 24576, 24960, 241512);
                k93Var.m6090p(true);
                j3 = j2;
                z2 = z4;
                ob5Var3 = ob5Var6;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                j3 = j2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: y49
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j59.m5511e(str, lx5Var, f, f2, w73Var, z2, j3, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 1572864;
        j2 = j;
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                ob5Var2 = ob5Var;
                if (k93Var.m6070f(ob5Var2)) {
                }
                i3 |= i9;
            } else {
                ob5Var2 = ob5Var;
            }
            i3 |= i9;
        } else {
            ob5Var2 = ob5Var;
        }
        i6 = i3;
        if ((i3 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i6 & 1, z3)) {
            k93Var.m6058Y();
            i7 = i & 1;
            lb5Var = lb5.f19503i;
            if (i7 != 0) {
                if (i8 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    j2 = bc1.f2451e;
                }
                if ((i2 & 128) != 0) {
                    if (w73Var != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    tr7 tr7Var6 = new tr7(0);
                    if ((i6 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q = new e97(w73Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new e97(w73Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var6, (w73) objM6051Q, 5);
                    i6 &= -29360129;
                } else {
                    ob5VarM8834C = ob5Var2;
                }
                z4 = z2;
            } else {
                if (i8 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    j2 = bc1.f2451e;
                }
                if ((i2 & 128) != 0) {
                    if (w73Var != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    tr7 tr7Var7 = new tr7(0);
                    if ((i6 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q = new e97(w73Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new e97(w73Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5VarM8834C = qp4.m8834C(lb5Var, 0.0f, z5, null, tr7Var7, (w73) objM6051Q, 5);
                    i6 &= -29360129;
                } else {
                    ob5VarM8834C = ob5Var2;
                }
                z4 = z2;
            }
            k93Var.m6091q();
            if (w73Var != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            ob5VarM2814h = e72.m2814h(ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 6.0f, 0.0f, 2), 54.0f), ot7.m8136b(16.0f));
            j4 = f15755e;
            if (z4) {
                ob5VarM11969p = k15.m5965v(ob5VarM2814h, j4, f15756f, null, 12);
            } else {
                ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, j4, e65.f7205r);
            }
            ob5 ob5VarM7531R4 = ni0.m7531R(ob5VarM11969p.mo6714D(ob5VarM8834C), 18.0f, 0.0f, 2);
            cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode7 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l7 = k93Var.m6082l();
            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, ob5VarM7531R4);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            z8 = k93Var.f17469S;
            ob5 ob5Var7 = ob5VarM8834C;
            dc4Var = te4.f33812a0;
            if (z8) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var13 = fv7.f10075F;
            tt4.m10372G(qh1Var13, k93Var, cu7VarM628a4);
            qh1 qh1Var14 = fv7.f10074E;
            tt4.m10372G(qh1Var14, k93Var, n16VarM6082l7);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            qh1 qh1Var15 = fv7.f10076G;
            tt4.m10372G(qh1Var15, k93Var, numValueOf4);
            tt4.m10369D(k93Var);
            qh1 qh1Var16 = fv7.f10073D;
            tt4.m10372G(qh1Var16, k93Var, ob5VarM11941P7);
            ob5 ob5VarM7971o4 = ob8.m7971o(lb5Var, 20.0f, 25.0f);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode8 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l8 = k93Var.m6082l();
            ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var, ob5VarM7971o4);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var13, k93Var, s15VarM9036c4);
            tt4.m10372G(qh1Var14, k93Var, n16VarM6082l8);
            ml1.m7232t(iHashCode8, k93Var, qh1Var15, k93Var);
            tt4.m10372G(qh1Var16, k93Var, ob5VarM11941P8);
            if (z7) {
                f3 = 1.0f;
            } else {
                f3 = 0.94f;
            }
            lq3.m6936b(lx5Var, null, ob8.m7971o(lb5Var, f, f2), bc1.m1005c(f3, j2), k93Var, 56 | ((i6 >> 3) & 14), 0);
            ov6.m8195w(k93Var, true, lb5Var, 12.0f, k93Var);
            if (z7) {
                f4 = 1.0f;
            } else {
                f4 = 0.94f;
            }
            pw8.m8565b(str, new if4(1.0f, true), bc1.m1005c(f4, j2), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i6 & 14) | 24576, 24960, 241512);
            k93Var.m6090p(true);
            j3 = j2;
            z2 = z4;
            ob5Var3 = ob5Var7;
        } else {
            k93Var.m6056W();
            ob5Var3 = ob5Var2;
            j3 = j2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: y49
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j59.m5511e(str, lx5Var, f, f2, w73Var, z2, j3, ob5Var3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final void m5512f(final String str, final ae2 ae2Var, final float f, final float f2, final w73 w73Var, boolean z, k93 k93Var, final int i, final int i2) {
        boolean z2;
        boolean z3;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objM6051Q;
        k93Var.m6067d0(-543397246);
        int i3 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(ae2Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 16384 : 8192);
        int i4 = i2 & 32;
        if (i4 == 0) {
            if ((i & 196608) == 0) {
                z2 = z;
                i3 |= k93Var.m6072g(z2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                lx5 lx5VarM4698b = hr3.m4698b(ae2Var, k93Var, (i3 >> 3) & 14);
                if (w73Var != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tr7 tr7Var = new tr7(0);
                int i5 = 57344 & i3;
                z7 = i5 == 16384;
                objM6051Q = k93Var.m6051Q();
                if (z7 || objM6051Q == ti1.f33974a) {
                    objM6051Q = new e97(w73Var, (byte) 5);
                    k93Var.m6083l0(objM6051Q);
                }
                m5511e(str, lx5VarM4698b, f, f2, w73Var, z5, 0L, qp4.m8834C(lb5.f19503i, 0.0f, z6, null, tr7Var, (w73) objM6051Q, 5), k93Var, (i3 & 14) | 3520 | i5 | (i3 & 458752), 64);
                z4 = z5;
            } else {
                k93Var.m6056W();
                z4 = z2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: w49
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j59.m5512f(str, ae2Var, f, f2, w73Var, z4, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 196608;
        z2 = z;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i3 & 1, z3)) {
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            lx5 lx5VarM4698b2 = hr3.m4698b(ae2Var, k93Var, (i3 >> 3) & 14);
            if (w73Var != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            tr7 tr7Var2 = new tr7(0);
            int i6 = 57344 & i3;
            if (i6 == 16384) {
            }
            objM6051Q = k93Var.m6051Q();
            if (z7) {
                objM6051Q = new e97(w73Var, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new e97(w73Var, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            }
            m5511e(str, lx5VarM4698b2, f, f2, w73Var, z5, 0L, qp4.m8834C(lb5.f19503i, 0.0f, z6, null, tr7Var2, (w73) objM6051Q, 5), k93Var, (i3 & 14) | 3520 | i6 | (i3 & 458752), 64);
            z4 = z5;
        } else {
            k93Var.m6056W();
            z4 = z2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: w49
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j59.m5512f(str, ae2Var, f, f2, w73Var, z4, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:316:0x0812  */
    /* JADX WARN: Code duplicated, block: B:317:0x0815  */
    /* JADX WARN: Code duplicated, block: B:320:0x0824  */
    /* JADX WARN: Code duplicated, block: B:321:0x0827  */
    /* JADX WARN: Code duplicated, block: B:326:0x0842  */
    /* JADX WARN: Code duplicated, block: B:329:0x086e  */
    /* JADX WARN: Code duplicated, block: B:330:0x0871  */
    /* JADX WARN: Code duplicated, block: B:334:0x0882  */
    /* JADX WARN: Code duplicated, block: B:337:0x0939  */
    /* JADX WARN: Code duplicated, block: B:340:0x094f  */
    /* JADX WARN: Code duplicated, block: B:343:0x0964  */
    /* JADX WARN: Code duplicated, block: B:344:0x0967  */
    /* JADX WARN: Code duplicated, block: B:347:0x0976  */
    /* JADX WARN: Code duplicated, block: B:351:0x0990  */
    /* JADX WARN: Code duplicated, block: B:355:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:359:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:362:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:364:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a03  */
    /* JADX INFO: renamed from: g */
    public static final void m5513g(final j39 j39Var, final w73 w73Var, final y73 y73Var, final w73 w73Var2, final w73 w73Var3, final y73 y73Var2, final w73 w73Var4, final w73 w73Var5, final y73 y73Var3, final y73 y73Var4, final y73 y73Var5, final boolean z, final w73 w73Var6, final boolean z2, final String str, final boolean z3, final boolean z4, final String str2, final t69 t69Var, final w73 w73Var7, final w73 w73Var8, final String str3, final w73 w73Var9, m83 m83Var, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        ef5 ef5Var;
        ef5 ef5Var2;
        ef5 ef5Var3;
        String strM2880a;
        pr3 pr3VarM2464F;
        ef5 ef5Var4;
        w73 w73Var10;
        final ef5 ef5Var5;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        boolean zM6070f;
        Object objM6051Q;
        ef5 ef5Var6;
        int i9;
        boolean z7;
        boolean zM6070f2;
        Object objM6051Q2;
        final ef5 ef5Var7;
        final bz0 bz0Var;
        final ef5 ef5Var8;
        final ef5 ef5Var9;
        y73 y73Var6;
        boolean z8;
        boolean zM6070f3;
        Object objM6051Q3;
        boolean z9;
        boolean zM6070f4;
        Object objM6051Q4;
        boolean zM6070f5;
        Object objM6051Q5;
        boolean zM6070f6;
        Object objM6051Q6;
        ef5 ef5Var10;
        m83 m83Var2 = m83Var;
        k93 k93Var2 = k93Var;
        String str4 = j39Var.f15651a;
        w73Var.getClass();
        k93Var2.m6067d0(-1168123334);
        if ((i & 6) == 0) {
            i4 = ((i & 8) == 0 ? k93Var2.m6070f(j39Var) : k93Var2.m6074h(j39Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= k93Var2.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= k93Var2.m6074h(y73Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= k93Var2.m6074h(w73Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= k93Var2.m6074h(w73Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= (i & 134217728) == 0 ? k93Var2.m6070f(y73Var3) : k93Var2.m6074h(y73Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= (i & 1073741824) == 0 ? k93Var2.m6070f(y73Var4) : k93Var2.m6074h(y73Var4) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | ((i2 & 8) == 0 ? k93Var2.m6070f(y73Var5) : k93Var2.m6074h(y73Var5) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= k93Var2.m6074h(w73Var6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= k93Var2.m6072g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= k93Var2.m6070f(str) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= k93Var2.m6072g(z3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= k93Var2.m6072g(z4) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= k93Var2.m6070f(str2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= (i2 & 134217728) == 0 ? k93Var2.m6070f(t69Var) : k93Var2.m6074h(t69Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= k93Var2.m6074h(w73Var7) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (k93Var2.m6074h(w73Var8) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= k93Var2.m6070f(str3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= k93Var2.m6074h(w73Var9) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= k93Var2.m6074h(m83Var2) ? 2048 : 1024;
        }
        int i10 = i6;
        if (k93Var2.m6053T(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i10 & 1171) == 1170) ? false : true)) {
            k93Var2.m6058Y();
            if ((i & 1) != 0 && !k93Var2.m6036B()) {
                k93Var2.m6056W();
            }
            k93Var2.m6091q();
            Object objM6051Q7 = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q7 == c0769up) {
                objM6051Q7 = ni0.m7578z(k93Var2);
                k93Var2.m6083l0(objM6051Q7);
            }
            final zo1 zo1Var = (zo1) objM6051Q7;
            y73 y73Var7 = (y73) k93Var2.m6078j(o59.f24864a);
            boolean zM6070f7 = k93Var2.m6070f(str4);
            Object objM6051Q8 = k93Var2.m6051Q();
            if (zM6070f7 || objM6051Q8 == c0769up) {
                objM6051Q8 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q8);
            }
            ef5 ef5Var11 = (ef5) objM6051Q8;
            boolean zM6070f8 = k93Var2.m6070f(str4);
            Object objM6051Q9 = k93Var2.m6051Q();
            if (zM6070f8 || objM6051Q9 == c0769up) {
                objM6051Q9 = i15.m4847q(co2.f4694i);
                k93Var2.m6083l0(objM6051Q9);
            }
            ef5 ef5Var12 = (ef5) objM6051Q9;
            boolean zM6070f9 = k93Var2.m6070f(str4);
            Object objM6051Q10 = k93Var2.m6051Q();
            if (zM6070f9 || objM6051Q10 == c0769up) {
                objM6051Q10 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q10);
            }
            ef5 ef5Var13 = (ef5) objM6051Q10;
            boolean zM6070f10 = k93Var2.m6070f(str4);
            Object objM6051Q11 = k93Var2.m6051Q();
            if (zM6070f10 || objM6051Q11 == c0769up) {
                objM6051Q11 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q11);
            }
            ef5 ef5Var14 = (ef5) objM6051Q11;
            boolean z10 = (!z || nl8.m7654p0(str4) || y73Var4 == null || y73Var3 == null || y73Var5 == null) ? false : true;
            ef5 ef5VarM4851u = i15.m4851u(y73Var4, k93Var2);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var3, k93Var2);
            ef5 ef5VarM4851u3 = i15.m4851u(y73Var5, k93Var2);
            boolean zM6070f11 = k93Var2.m6070f(str4);
            Object objM6051Q12 = k93Var2.m6051Q();
            if (zM6070f11 || objM6051Q12 == c0769up) {
                objM6051Q12 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q12);
            }
            ef5 ef5Var15 = (ef5) objM6051Q12;
            boolean zM6070f12 = k93Var2.m6070f(str4);
            Object objM6051Q13 = k93Var2.m6051Q();
            if (zM6070f12 || objM6051Q13 == c0769up) {
                objM6051Q13 = i15.m4847q(Boolean.valueOf(z10));
                k93Var2.m6083l0(objM6051Q13);
            }
            ef5 ef5Var16 = (ef5) objM6051Q13;
            boolean zM6070f13 = k93Var2.m6070f(str4);
            Object objM6051Q14 = k93Var2.m6051Q();
            if (zM6070f13 || objM6051Q14 == c0769up) {
                objM6051Q14 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q14);
            }
            ef5 ef5Var17 = (ef5) objM6051Q14;
            final y73 y73Var8 = y73Var7;
            int i11 = i4;
            ef5 ef5Var18 = ef5Var13;
            final c98 c98VarM4224C = gp4.m4224C(null, k93Var2, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var2, 0);
            ef5 ef5VarM4851u4 = i15.m4851u(Boolean.valueOf(k93Var2.m6078j(gd4.f10933b) != null), k93Var2);
            ef5 ef5VarM4851u5 = i15.m4851u(Boolean.valueOf(m83Var != null), k93Var2);
            ef5 ef5Var19 = ef5Var12;
            Boolean boolValueOf = Boolean.valueOf(z10);
            bz0 bz0Var2 = bz0VarM5341K;
            boolean z11 = z10;
            boolean zM6072g = k93Var2.m6072g(z11) | k93Var2.m6070f(ef5Var16) | k93Var2.m6070f(ef5Var17) | k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(ef5Var15);
            ef5 ef5Var20 = ef5Var16;
            Object objM6051Q15 = k93Var2.m6051Q();
            if (zM6072g || objM6051Q15 == c0769up) {
                ef5Var = ef5Var17;
                objM6051Q15 = new q72(z11, ef5Var20, ef5Var, ef5VarM4851u, ef5Var15, (nn1) null);
                ef5Var2 = ef5VarM4851u;
                ef5Var3 = ef5Var15;
                k93Var2.m6083l0(objM6051Q15);
            } else {
                ef5Var = ef5Var17;
                ef5Var3 = ef5Var15;
                ef5Var2 = ef5VarM4851u;
            }
            ni0.m7558l(str4, boolValueOf, (m83) objM6051Q15, k93Var2);
            if (((Boolean) ef5Var20.getValue()).booleanValue() && ((Boolean) ef5Var3.getValue()) == null) {
                k93Var2.m6065c0(-1579886549);
                strM2880a = ec4.m2880a((dl8) oj8.f25605F.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (((Boolean) ef5Var20.getValue()).booleanValue()) {
                k93Var2.m6065c0(-1579883951);
                strM2880a = ec4.m2880a((dl8) gj8.f11278n.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (z14.m12812k((Boolean) ef5Var3.getValue(), Boolean.TRUE)) {
                k93Var2.m6065c0(-1579881197);
                strM2880a = ec4.m2880a((dl8) ok8.f25730F.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (((String) ef5Var.getValue()) == null || ((Boolean) ef5Var3.getValue()) != null) {
                k93Var2.m6065c0(-1579875339);
                strM2880a = ec4.m2880a((dl8) xj8.f40450b0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1579877554);
                strM2880a = ec4.m2880a((dl8) ok8.f25736I.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            if (z14.m12812k((Boolean) ef5Var3.getValue(), Boolean.TRUE)) {
                pr3VarM2464F = cr4.f4996a;
                if (pr3VarM2464F == null) {
                    or3 or3Var = new or3("AutoMirrored.Outlined.Undo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i12 = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1VarM7216d = ml1.m7216d(12.5f, 8.0f);
                    vk1VarM7216d.m11066y(-2.65f, 0.0f, -5.05f, 0.99f, -6.9f, 2.6f);
                    vk1VarM7216d.m11049C(2.0f, 7.0f);
                    vk1VarM7216d.m11061O(9.0f);
                    vk1VarM7216d.m11048B(9.0f);
                    vk1VarM7216d.m11050D(-3.62f, -3.62f);
                    vk1VarM7216d.m11066y(1.39f, -1.16f, 3.16f, -1.88f, 5.12f, -1.88f);
                    vk1VarM7216d.m11066y(3.54f, 0.0f, 6.55f, 2.31f, 7.6f, 5.5f);
                    vk1VarM7216d.m11050D(2.37f, -0.78f);
                    vk1VarM7216d.m11065x(21.08f, 11.03f, 17.15f, 8.0f, 12.5f, 8.0f);
                    vk1VarM7216d.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                    pr3VarM2464F = or3Var.m8125e();
                    cr4.f4996a = pr3VarM2464F;
                }
                ef5Var14 = ef5Var14;
            } else {
                strM2880a = strM2880a;
                ef5VarM4851u5 = ef5VarM4851u5;
                ef5Var11 = ef5Var11;
                if (((String) ef5Var.getValue()) == null || ((Boolean) ef5Var3.getValue()) != null) {
                    ef5Var14 = ef5Var14;
                    pr3VarM2464F = ds7.m2464F();
                } else {
                    pr3 pr3VarM8125e = y95.f41549a;
                    if (pr3VarM8125e == null) {
                        or3 or3Var2 = new or3("Outlined.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i13 = hi9.f12865a;
                        te8 te8Var2 = new te8(bc1.f2448b);
                        vk1 vk1VarM7216d2 = ml1.m7216d(17.65f, 6.35f);
                        vk1VarM7216d2.m11065x(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
                        vk1VarM7216d2.m11066y(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
                        vk1VarM7216d2.m11056J(3.57f, 8.0f, 7.99f, 8.0f);
                        vk1VarM7216d2.m11066y(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
                        vk1VarM7216d2.m11048B(-2.08f);
                        vk1VarM7216d2.m11066y(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
                        vk1VarM7216d2.m11066y(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                        vk1VarM7216d2.m11056J(2.69f, -6.0f, 6.0f, -6.0f);
                        vk1VarM7216d2.m11066y(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                        vk1VarM7216d2.m11049C(13.0f, 11.0f);
                        vk1VarM7216d2.m11048B(7.0f);
                        vk1VarM7216d2.m11060N(4.0f);
                        vk1VarM7216d2.m11050D(-2.35f, 2.35f);
                        vk1VarM7216d2.m11064w();
                        or3.m8122d(or3Var2, (ArrayList) vk1VarM7216d2.f37208i, te8Var2);
                        pr3VarM8125e = or3Var2.m8125e();
                        y95.f41549a = pr3VarM8125e;
                    }
                    pr3VarM2464F = pr3VarM8125e;
                }
            }
            if (!z11 || ((Boolean) ef5Var20.getValue()).booleanValue()) {
                ef5Var4 = ef5Var;
                k93Var2.m6065c0(-1731110077);
                k93Var2.m6090p(false);
            } else {
                if (((Boolean) ef5Var3.getValue()) != null || ((String) ef5Var.getValue()) == null) {
                    ef5 ef5Var21 = ef5Var3;
                    ef5 ef5Var22 = ef5Var;
                    if (((Boolean) ef5Var21.getValue()) == null) {
                        k93Var2.m6065c0(-1730997981);
                        k93Var2.m6090p(false);
                        ef5Var4 = ef5Var22;
                    } else {
                        k93Var2.m6065c0(-1730976745);
                        ef5Var11 = ef5Var11;
                        ef5 ef5Var23 = ef5VarM4851u5;
                        ef5Var14 = ef5Var14;
                        i11 = i11;
                        boolean zM6072g2 = k93Var2.m6072g(z11) | k93Var2.m6070f(ef5Var20) | k93Var2.m6070f(ef5Var21) | k93Var2.m6070f(ef5Var22) | k93Var2.m6074h(zo1Var) | k93Var2.m6070f(ef5VarM4851u3) | k93Var2.m6070f(ef5VarM4851u2) | k93Var2.m6070f(ef5VarM4851u4) | k93Var2.m6070f(ef5Var11) | k93Var2.m6070f(ef5Var23) | k93Var2.m6070f(ef5Var14) | k93Var2.m6070f(bz0Var2) | ((i11 & 112) == 32) | k93Var2.m6070f(ef5Var19) | ((i11 & 896) == 256) | k93Var2.m6070f(ef5Var18) | k93Var2.m6070f(y73Var8);
                        Object objM6051Q16 = k93Var2.m6051Q();
                        if (zM6072g2 || objM6051Q16 == c0769up) {
                            objM6051Q16 = new g59(z11, zo1Var, ef5Var20, ef5Var21, ef5Var22, bz0Var2, ef5VarM4851u3, ef5VarM4851u2, ef5VarM4851u4, ef5Var11, ef5Var23, ef5Var14, w73Var, y73Var, ef5Var19, ef5Var18, y73Var8);
                            ef5Var20 = ef5Var20;
                            ef5Var4 = ef5Var22;
                            bz0Var2 = bz0Var2;
                            ef5Var18 = ef5Var18;
                            k93Var2.m6083l0(objM6051Q16);
                        } else {
                            ef5Var4 = ef5Var22;
                            bz0Var2 = bz0Var2;
                            ef5Var18 = ef5Var18;
                            ef5Var20 = ef5Var20;
                        }
                        k93Var2.m6090p(false);
                        w73Var10 = (w73) ((x83) objM6051Q16);
                        m83Var = m83Var;
                    }
                } else {
                    k93Var2.m6065c0(-1731049037);
                    ef5 ef5Var24 = ef5Var;
                    boolean zM6072g3 = k93Var2.m6072g(z11) | k93Var2.m6070f(ef5Var20) | k93Var2.m6070f(ef5Var24) | k93Var2.m6074h(zo1Var) | k93Var2.m6070f(ef5Var2) | k93Var2.m6070f(ef5Var3);
                    Object objM6051Q17 = k93Var2.m6051Q();
                    if (zM6072g3 || objM6051Q17 == c0769up) {
                        objM6051Q17 = new f59(z11, zo1Var, ef5Var20, ef5Var24, ef5Var2, ef5Var3);
                        ef5Var10 = ef5Var24;
                        k93Var2.m6083l0(objM6051Q17);
                    } else {
                        ef5Var10 = ef5Var24;
                    }
                    k93Var2.m6090p(false);
                    m83Var = m83Var;
                    ef5Var4 = ef5Var10;
                    w73Var10 = (w73) ((x83) objM6051Q17);
                    ef5Var20 = ef5Var20;
                    i11 = i11;
                    ef5Var11 = ef5Var11;
                    ef5Var14 = ef5Var14;
                    ef5Var19 = ef5Var19;
                    ef5Var18 = ef5Var18;
                    y73Var8 = y73Var8;
                }
                boolean zM5514h = m5514h(m83Var, ef5Var11, ef5Var14);
                final w73 w73Var11 = w73Var10;
                gb5 gb5Var = new gb5(m5514h(m83Var, ef5Var11, ef5Var14), m5514h(m83Var, ef5Var11, ef5Var14));
                mt7 mt7VarM8137c = ot7.m8137c(32.0f, 32.0f, 12);
                ef5Var5 = ef5Var14;
                long jM1005c = bc1.m1005c(0.76f, bc1.f2448b);
                i7 = i11 & 112;
                if (i7 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zM6070f14 = z5 | k93Var2.m6070f(ef5Var19);
                i8 = i11 & 896;
                if (i8 == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zM6070f = zM6070f14 | z6 | k93Var2.m6070f(ef5Var18) | k93Var2.m6070f(y73Var8);
                objM6051Q = k93Var2.m6051Q();
                if (!zM6070f || objM6051Q == c0769up) {
                    ef5 ef5Var25 = ef5Var19;
                    objM6051Q = new c59(w73Var, y73Var, ef5Var25, ef5Var18, y73Var8, (byte) 0);
                    ef5Var6 = ef5Var25;
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    ef5Var6 = ef5Var19;
                }
                w73 w73Var12 = (w73) ((x83) objM6051Q);
                boolean zM6070f15 = k93Var2.m6070f(ef5Var11);
                i9 = i11;
                if ((i10 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zM6070f2 = zM6070f15 | z7 | k93Var2.m6070f(ef5Var5);
                objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new f01(m83Var, ef5Var11, ef5Var5);
                    k93Var2.m6083l0(objM6051Q2);
                }
                final ef5 ef5Var26 = ef5Var20;
                final ef5 ef5Var27 = ef5Var4;
                ef5Var7 = ef5Var18;
                final m83 m83Var3 = m83Var;
                bz0Var = bz0Var2;
                ef5Var8 = ef5Var6;
                final String str5 = strM2880a;
                ef5Var9 = ef5Var11;
                final pr3 pr3Var = pr3VarM2464F;
                y73Var6 = y73Var8;
                iz1.m5362i(w73Var12, c98VarM4224C, bz0Var, null, (w73) ((x83) objM6051Q2), 0.0f, zM5514h, mt7VarM8137c, f15751a, 0L, jM1005c, null, new me8((byte) 12), gb5Var, e72.m2831y(-1437048666, new n83() { // from class: z49
                    @Override // p000.n83
                    /* JADX INFO: renamed from: g */
                    public final Object mo25g(Object obj, Object obj2, Object obj3) {
                        k93 k93Var3 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((yc1) obj).getClass();
                        if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                            final j39 j39Var2 = j39Var;
                            String str6 = j39Var2.f15655e;
                            final bz0 bz0Var3 = bz0Var;
                            final zo1 zo1Var2 = zo1Var;
                            final w73 w73Var13 = w73Var7;
                            final w73 w73Var14 = w73Var8;
                            final w73 w73Var15 = w73Var11;
                            final w73 w73Var16 = w73Var9;
                            final w73 w73Var17 = w73Var2;
                            final w73 w73Var18 = w73Var3;
                            final w73 w73Var19 = w73Var6;
                            final w73 w73Var20 = w73Var;
                            final w73 w73Var21 = w73Var4;
                            final w73 w73Var22 = w73Var5;
                            final y73 y73Var9 = y73Var2;
                            final y73 y73Var10 = y73Var;
                            final y73 y73Var11 = y73Var8;
                            final m83 m83Var4 = m83Var3;
                            final pr3 pr3Var2 = pr3Var;
                            final ef5 ef5Var28 = ef5Var9;
                            final ef5 ef5Var29 = ef5Var5;
                            final ef5 ef5Var30 = ef5Var26;
                            final ef5 ef5Var31 = ef5Var8;
                            final ef5 ef5Var32 = ef5Var7;
                            final ef5 ef5Var33 = ef5Var27;
                            final c98 c98Var = c98VarM4224C;
                            final t69 t69Var2 = t69Var;
                            final String str7 = str5;
                            final String str8 = str3;
                            final String str9 = str2;
                            final String str10 = str;
                            final boolean z12 = z;
                            final boolean z13 = z3;
                            final boolean z14 = z4;
                            final boolean z15 = z2;
                            j59.m5522p(str6, e72.m2831y(-2098953010, new m83() { // from class: b59
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v3 */
                                /* JADX WARN: Type inference failed for: r0v32 */
                                /* JADX WARN: Type inference failed for: r3v15 */
                                /* JADX WARN: Type inference failed for: r3v64 */
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj4, Object obj5) {
                                    dc4 dc4Var;
                                    bz0 bz0Var4;
                                    m83 m83Var5;
                                    ef5 ef5Var34;
                                    ef5 ef5Var35;
                                    w73 w73Var23;
                                    y73 y73Var12;
                                    ef5 ef5Var36;
                                    ef5 ef5Var37;
                                    y73 y73Var13;
                                    w73 w73Var24;
                                    w73 w73Var25;
                                    ef5 ef5Var38;
                                    y73 y73Var14;
                                    ef5 ef5Var39;
                                    y73 y73Var15;
                                    w73 w73Var26;
                                    ef5 ef5Var40;
                                    ef5 ef5Var41;
                                    m83 m83Var6;
                                    bz0 bz0Var5;
                                    qh1 qh1Var;
                                    int i14;
                                    ef5 ef5Var42;
                                    y73 y73Var16;
                                    w73 w73Var27;
                                    y73 y73Var17;
                                    ef5 ef5Var43;
                                    y73 y73Var18;
                                    w73 w73Var28;
                                    ef5 ef5Var44;
                                    m83 m83Var7;
                                    ef5 ef5Var45;
                                    bz0 bz0Var6;
                                    ef5 ef5Var46;
                                    float f;
                                    long j;
                                    float f2;
                                    b59 b59Var;
                                    float f3;
                                    int i15;
                                    String strM2880a2;
                                    lx5 lx5VarM4698b;
                                    float f4;
                                    ef5 ef5Var47;
                                    m83 m83Var8;
                                    ef5 ef5Var48;
                                    bz0 bz0Var7;
                                    w73 w73Var29;
                                    ef5 ef5Var49;
                                    y73 y73Var19;
                                    int i16;
                                    lb5 lb5Var;
                                    String strM5641b;
                                    int i17;
                                    C0769up c0769up2;
                                    bz0 bz0Var8;
                                    m83 m83Var9;
                                    ef5 ef5Var50;
                                    ef5 ef5Var51;
                                    c98 c98Var2;
                                    w73 w73Var30;
                                    boolean z16;
                                    boolean z17;
                                    String strM2880a3;
                                    k93 k93Var4 = (k93) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    if (k93Var4.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        lb5 lb5Var2 = lb5.f19503i;
                                        ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7962f(lb5Var2, 1.0f), ld0.m6740H(k93Var4), false, 14), 24.0f, 0.0f, 2);
                                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, 0);
                                        int iHashCode = Long.hashCode(k93Var4.f17470T);
                                        n16 n16VarM6082l = k93Var4.m6082l();
                                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7531R);
                                        ni1.f23866d.getClass();
                                        k93Var4.m6071f0();
                                        boolean z18 = k93Var4.f17469S;
                                        dc4 dc4Var2 = te4.f33812a0;
                                        if (z18) {
                                            k93Var4.m6080k(dc4Var2);
                                        } else {
                                            k93Var4.m6089o0();
                                        }
                                        qh1 qh1Var2 = fv7.f10075F;
                                        tt4.m10372G(qh1Var2, k93Var4, xc1VarM11457a);
                                        qh1 qh1Var3 = fv7.f10074E;
                                        tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l);
                                        Integer numValueOf = Integer.valueOf(iHashCode);
                                        qh1 qh1Var4 = fv7.f10076G;
                                        tt4.m10372G(qh1Var4, k93Var4, numValueOf);
                                        tt4.m10369D(k93Var4);
                                        qh1 qh1Var5 = fv7.f10073D;
                                        tt4.m10372G(qh1Var5, k93Var4, ob5VarM11941P);
                                        ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 24.0f, 0.0f, 30.0f, 5);
                                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                                        int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                                        n16 n16VarM6082l2 = k93Var4.m6082l();
                                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7533T);
                                        k93Var4.m6071f0();
                                        if (k93Var4.f17469S) {
                                            dc4Var = dc4Var2;
                                            k93Var4.m6080k(dc4Var);
                                        } else {
                                            dc4Var = dc4Var2;
                                            k93Var4.m6089o0();
                                        }
                                        tt4.m10372G(qh1Var2, k93Var4, s15VarM9036c);
                                        tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l2);
                                        ml1.m7232t(iHashCode2, k93Var4, qh1Var4, k93Var4);
                                        tt4.m10372G(qh1Var5, k93Var4, ob5VarM11941P2);
                                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var2, 32.0f, 4.0f), ot7.m8136b(2.0f));
                                        long j2 = bc1.f2451e;
                                        long jM1005c2 = bc1.m1005c(0.52f, j2);
                                        nk3 nk3Var = e65.f7205r;
                                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c2, nk3Var), k93Var4, 0);
                                        k93Var4.m6090p(true);
                                        boolean zBooleanValue = ((Boolean) ef5Var30.getValue()).booleanValue();
                                        w73 w73Var31 = w73Var13;
                                        ef5 ef5Var52 = ef5Var28;
                                        m83 m83Var10 = m83Var4;
                                        ef5 ef5Var53 = ef5Var29;
                                        bz0 bz0Var9 = bz0Var3;
                                        w73 w73Var32 = w73Var20;
                                        ef5 ef5Var54 = ef5Var31;
                                        y73 y73Var20 = y73Var10;
                                        ef5 ef5Var55 = ef5Var32;
                                        y73 y73Var21 = y73Var11;
                                        C0769up c0769up3 = ti1.f33974a;
                                        if (w73Var31 == null) {
                                            k93Var4.m6065c0(2100926954);
                                            k93Var4.m6090p(false);
                                            m83Var5 = m83Var10;
                                            bz0Var4 = bz0Var9;
                                            y73Var13 = y73Var21;
                                            w73Var24 = null;
                                            ef5Var37 = ef5Var55;
                                            y73Var12 = y73Var20;
                                            w73Var23 = w73Var32;
                                            ef5Var34 = ef5Var52;
                                            ef5Var36 = ef5Var54;
                                            ef5Var35 = ef5Var53;
                                        } else {
                                            k93Var4.m6065c0(2100926955);
                                            boolean zM6070f16 = k93Var4.m6070f(ef5Var52) | k93Var4.m6070f(m83Var10) | k93Var4.m6070f(ef5Var53) | k93Var4.m6070f(bz0Var9) | k93Var4.m6070f(w73Var32) | k93Var4.m6070f(ef5Var54) | k93Var4.m6070f(y73Var20) | k93Var4.m6070f(ef5Var55) | k93Var4.m6070f(y73Var21) | k93Var4.m6070f(w73Var31);
                                            bz0Var4 = bz0Var9;
                                            Object objM6051Q18 = k93Var4.m6051Q();
                                            if (zM6070f16 || objM6051Q18 == c0769up3) {
                                                objM6051Q18 = new v49(w73Var31, bz0Var4, m83Var10, ef5Var52, ef5Var53, w73Var32, y73Var20, ef5Var54, ef5Var55, y73Var21, (byte) 0);
                                                m83Var5 = m83Var10;
                                                ef5Var34 = ef5Var52;
                                                ef5Var35 = ef5Var53;
                                                w73Var23 = w73Var32;
                                                y73Var12 = y73Var20;
                                                ef5Var36 = ef5Var54;
                                                ef5Var37 = ef5Var55;
                                                y73Var13 = y73Var21;
                                                k93Var4.m6083l0(objM6051Q18);
                                            } else {
                                                m83Var5 = m83Var10;
                                                y73Var13 = y73Var21;
                                                ef5Var37 = ef5Var55;
                                                y73Var12 = y73Var20;
                                                w73Var23 = w73Var32;
                                                ef5Var34 = ef5Var52;
                                                ef5Var36 = ef5Var54;
                                                ef5Var35 = ef5Var53;
                                            }
                                            w73Var24 = (w73) objM6051Q18;
                                            k93Var4.m6090p(false);
                                        }
                                        w73 w73Var33 = w73Var14;
                                        if (w73Var33 == null) {
                                            k93Var4.m6065c0(2101010282);
                                            k93Var4.m6090p(false);
                                            w73Var25 = w73Var23;
                                            ef5Var38 = ef5Var36;
                                            y73Var14 = y73Var12;
                                            ef5Var39 = ef5Var37;
                                            y73Var15 = y73Var13;
                                            w73Var26 = null;
                                        } else {
                                            k93Var4.m6065c0(2101010283);
                                            boolean zM6070f17 = k93Var4.m6070f(ef5Var34) | k93Var4.m6070f(m83Var5) | k93Var4.m6070f(ef5Var35) | k93Var4.m6070f(bz0Var4) | k93Var4.m6070f(w73Var23) | k93Var4.m6070f(ef5Var36) | k93Var4.m6070f(y73Var12) | k93Var4.m6070f(ef5Var37) | k93Var4.m6070f(y73Var13) | k93Var4.m6070f(w73Var33);
                                            Object objM6051Q19 = k93Var4.m6051Q();
                                            if (zM6070f17 || objM6051Q19 == c0769up3) {
                                                w73Var25 = w73Var23;
                                                ef5Var38 = ef5Var36;
                                                y73Var14 = y73Var12;
                                                ef5Var39 = ef5Var37;
                                                y73Var15 = y73Var13;
                                                objM6051Q19 = new v49(w73Var33, bz0Var4, m83Var5, ef5Var34, ef5Var35, w73Var25, y73Var14, ef5Var38, ef5Var39, y73Var15, (byte) 1);
                                                k93Var4.m6083l0(objM6051Q19);
                                            } else {
                                                w73Var25 = w73Var23;
                                                ef5Var38 = ef5Var36;
                                                y73Var14 = y73Var12;
                                                ef5Var39 = ef5Var37;
                                                y73Var15 = y73Var13;
                                            }
                                            k93Var4.m6090p(false);
                                            w73Var26 = (w73) objM6051Q19;
                                        }
                                        boolean z19 = !(((Boolean) ef5Var34.getValue()).booleanValue() || m83Var5 != null);
                                        boolean zM6070f18 = k93Var4.m6070f(ef5Var34) | k93Var4.m6070f(m83Var5) | k93Var4.m6070f(ef5Var35) | k93Var4.m6070f(bz0Var4);
                                        Object objM6051Q20 = k93Var4.m6051Q();
                                        if (zM6070f18 || objM6051Q20 == c0769up3) {
                                            ef5 ef5Var56 = ef5Var34;
                                            m83 m83Var11 = m83Var5;
                                            ef5 ef5Var57 = ef5Var35;
                                            bz0 bz0Var10 = bz0Var4;
                                            objM6051Q20 = new g29(bz0Var10, m83Var11, ef5Var56, ef5Var57, (byte) 2);
                                            ef5Var40 = ef5Var57;
                                            ef5Var41 = ef5Var56;
                                            m83Var6 = m83Var11;
                                            bz0Var5 = bz0Var10;
                                            k93Var4.m6083l0(objM6051Q20);
                                        } else {
                                            ef5Var41 = ef5Var34;
                                            m83Var6 = m83Var5;
                                            ef5Var40 = ef5Var35;
                                            bz0Var5 = bz0Var4;
                                        }
                                        byte b = j39.f15649n;
                                        j39 j39Var3 = j39Var2;
                                        String str11 = str7;
                                        pr3 pr3Var3 = pr3Var2;
                                        w73 w73Var34 = w73Var15;
                                        boolean z20 = z12;
                                        C0769up c0769up4 = c0769up3;
                                        bz0 bz0Var11 = bz0Var5;
                                        m83 m83Var12 = m83Var6;
                                        ef5 ef5Var58 = ef5Var41;
                                        ef5 ef5Var59 = ef5Var40;
                                        dc4 dc4Var3 = dc4Var;
                                        j59.m5510d(j39Var3, str11, pr3Var3, w73Var34, z20, zBooleanValue, (w73) objM6051Q20, w73Var24, w73Var26, str8, z19, k93Var4, b);
                                        k93 k93Var5 = k93Var4;
                                        String str12 = (String) ef5Var33.getValue();
                                        if (str12 == null || !z20) {
                                            str12 = null;
                                        }
                                        if (str12 == null) {
                                            k93Var5.m6065c0(2101250687);
                                            k93Var5.m6090p(false);
                                            i14 = 0;
                                            qh1Var = qh1Var4;
                                            w73Var27 = w73Var25;
                                            y73Var16 = y73Var14;
                                            ef5Var42 = ef5Var38;
                                        } else {
                                            k93Var5.m6065c0(2101250688);
                                            qh1Var = qh1Var4;
                                            i14 = 0;
                                            ef5Var42 = ef5Var38;
                                            y73Var16 = y73Var14;
                                            w73Var27 = w73Var25;
                                            pw8.m8565b(str12, ni0.m7533T(lb5Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 25008, 0, 261992);
                                            k93Var5 = k93Var5;
                                            k93Var5.m6090p(false);
                                        }
                                        ob5 ob5VarM7964h = ob8.m7964h(ni0.m7531R(ov6.m8180h(lb5Var2, 18.0f, k93Var5, lb5Var2, 1.0f), 6.0f, 0.0f, 2), 1.0f);
                                        long j3 = j59.f15754d;
                                        qz0.m9034a(C0863x8.m11969p(ob5VarM7964h, j3, nk3Var), k93Var5, 6);
                                        xo4.m12268c(k93Var5, ob8.m7964h(lb5Var2, 20.0f));
                                        w73 w73Var35 = w73Var16;
                                        if (w73Var35 == null) {
                                            k93Var5.m6065c0(2101804533);
                                            k93Var5.m6090p(i14);
                                            f3 = 20.0f;
                                            j = j3;
                                            ef5Var44 = ef5Var58;
                                            m83Var7 = m83Var12;
                                            ef5Var45 = ef5Var59;
                                            bz0Var6 = bz0Var11;
                                            w73Var28 = w73Var27;
                                            ef5Var46 = ef5Var42;
                                            y73Var17 = y73Var16;
                                            ef5Var43 = ef5Var39;
                                            y73Var18 = y73Var15;
                                            f = 16.0f;
                                            i15 = i14;
                                            b59Var = this;
                                            f2 = 6.0f;
                                        } else {
                                            k93Var5.m6065c0(2101804534);
                                            String strM2880a4 = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[i14], k93Var5);
                                            ji9 ji9VarM12262B = xo4.m12262B(qp4.m8857p(), k93Var5);
                                            w73 w73Var36 = w73Var27;
                                            ef5 ef5Var60 = ef5Var42;
                                            y73 y73Var22 = y73Var16;
                                            boolean zM6070f19 = k93Var5.m6070f(ef5Var58) | k93Var5.m6070f(m83Var12) | k93Var5.m6070f(ef5Var59) | k93Var5.m6070f(bz0Var11) | k93Var5.m6070f(w73Var36) | k93Var5.m6070f(ef5Var60) | k93Var5.m6070f(y73Var22);
                                            y73Var17 = y73Var22;
                                            ef5 ef5Var61 = ef5Var39;
                                            boolean zM6070f20 = zM6070f19 | k93Var5.m6070f(ef5Var61);
                                            ef5Var43 = ef5Var61;
                                            y73 y73Var23 = y73Var15;
                                            boolean zM6070f21 = zM6070f20 | k93Var5.m6070f(y73Var23) | k93Var5.m6070f(w73Var35);
                                            y73Var18 = y73Var23;
                                            Object objM6051Q21 = k93Var5.m6051Q();
                                            w73Var28 = w73Var36;
                                            if (zM6070f21 || objM6051Q21 == c0769up4) {
                                                ef5Var44 = ef5Var58;
                                                m83Var7 = m83Var12;
                                                ef5Var45 = ef5Var59;
                                                bz0Var6 = bz0Var11;
                                                ef5Var46 = ef5Var60;
                                                objM6051Q21 = new v49(w73Var35, bz0Var6, m83Var7, ef5Var44, ef5Var45, w73Var28, y73Var17, ef5Var46, ef5Var43, y73Var18, (byte) 2);
                                                k93Var5.m6083l0(objM6051Q21);
                                            } else {
                                                ef5Var44 = ef5Var58;
                                                m83Var7 = m83Var12;
                                                ef5Var45 = ef5Var59;
                                                bz0Var6 = bz0Var11;
                                                ef5Var46 = ef5Var60;
                                            }
                                            w73 w73Var37 = (w73) objM6051Q21;
                                            k93 k93Var6 = k93Var5;
                                            f = 16.0f;
                                            c0769up4 = c0769up4;
                                            j = j3;
                                            f2 = 6.0f;
                                            b59Var = this;
                                            j59.m5511e(strM2880a4, ji9VarM12262B, 20.0f, 20.0f, w73Var37, false, 0L, null, k93Var6, 3520, 224);
                                            f3 = 20.0f;
                                            k93Var5 = k93Var6;
                                            i15 = 0;
                                            wv8.m11689h(lb5Var2, 16.0f, k93Var5, false);
                                        }
                                        boolean z21 = z13;
                                        boolean z22 = z14;
                                        if (z21) {
                                            if (z22) {
                                                k93Var5.m6065c0(2007474635);
                                                strM2880a2 = ec4.m2880a((dl8) ok8.f25803s.getValue(), new Object[i15], k93Var5);
                                                k93Var5.m6090p(i15);
                                            } else {
                                                k93Var5.m6065c0(2007477640);
                                                strM2880a2 = ec4.m2880a((dl8) tj8.f34164u0.getValue(), new Object[i15], k93Var5);
                                                k93Var5.m6090p(i15);
                                            }
                                        } else if (z22) {
                                            k93Var5.m6065c0(2007480489);
                                            strM2880a2 = ec4.m2880a((dl8) ok8.f25775e.getValue(), new Object[i15], k93Var5);
                                            k93Var5.m6090p(i15);
                                        } else {
                                            k93Var5.m6065c0(2007482981);
                                            strM2880a2 = ec4.m2880a((dl8) tj8.f34144k0.getValue(), new Object[i15], k93Var5);
                                            k93Var5.m6090p(i15);
                                        }
                                        if (z22) {
                                            k93Var5.m6065c0(2007485771);
                                            lx5VarM4698b = xo4.m12262B(e72.m2820n(), k93Var5);
                                        } else {
                                            k93Var5.m6065c0(2007487582);
                                            lx5VarM4698b = hr3.m4698b((ae2) ud2.f35463e.getValue(), k93Var5, i15);
                                        }
                                        k93Var5.m6090p(i15);
                                        w73 w73Var38 = w73Var17;
                                        if (w73Var38 == null || z21) {
                                            w73Var38 = null;
                                        }
                                        long jM5801h = z22 ? jo7.m5801h(4294927723L) : j2;
                                        k93 k93Var7 = k93Var5;
                                        j59.m5511e(strM2880a2, lx5VarM4698b, 18.0f, 18.0f, w73Var38, false, jM5801h, null, k93Var7, 3520, 160);
                                        k93 k93Var8 = k93Var7;
                                        String str13 = str9;
                                        if (str13 == null) {
                                            k93Var8.m6065c0(2102821829);
                                            i16 = 0;
                                            k93Var8.m6090p(false);
                                            f4 = f;
                                            lb5Var = lb5Var2;
                                            bz0Var7 = bz0Var6;
                                            m83Var8 = m83Var7;
                                            ef5Var47 = ef5Var44;
                                            ef5Var48 = ef5Var45;
                                            w73Var29 = w73Var28;
                                            y73Var19 = y73Var17;
                                            ef5Var49 = ef5Var46;
                                        } else {
                                            k93Var8.m6065c0(2102821830);
                                            f4 = f;
                                            ef5Var47 = ef5Var44;
                                            m83Var8 = m83Var7;
                                            ef5Var48 = ef5Var45;
                                            bz0Var7 = bz0Var6;
                                            w73Var29 = w73Var28;
                                            ef5Var49 = ef5Var46;
                                            y73Var19 = y73Var17;
                                            pw8.m8565b(str13, ni0.m7530Q(lb5Var2, f2, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 25008, 0, 261992);
                                            k93Var8 = k93Var8;
                                            i16 = 0;
                                            k93Var8.m6090p(false);
                                            lb5Var = lb5Var2;
                                        }
                                        xo4.m12268c(k93Var8, ob8.m7964h(lb5Var, f4));
                                        t69 t69Var3 = t69Var2;
                                        boolean z23 = t69Var3.f33456b;
                                        boolean z24 = t69Var3.f33458d;
                                        String str14 = t69Var3.f33459e;
                                        if (z24) {
                                            strM5641b = z23 ? jd4.m5641b(mc4.f21897ta, new Object[i16]) : jd4.m5641b(mc4.f21218B, new Object[i16]);
                                        } else if (t69Var3.f33455a) {
                                            strM5641b = z23 ? jd4.m5641b(mc4.f21833pa, new Object[i16]) : jd4.m5641b(mc4.f21203A, new Object[i16]);
                                        } else {
                                            strM5641b = str14 != null ? jd4.m5641b(mc4.f21274Ea, new Object[i16]) : jd4.m5641b(mc4.f21339J0, new Object[i16]);
                                        }
                                        ae2 ae2Var = (ae2) ud2.f35453L.getValue();
                                        w73 w73Var39 = w73Var18;
                                        if (w73Var39 == null || t69Var3.f33457c || z24) {
                                            w73Var39 = null;
                                        }
                                        j59.m5512f(strM5641b, ae2Var, f3, 18.0f, w73Var39, false, k93Var8, 3456, 32);
                                        if (str14 == null) {
                                            k93Var8.m6065c0(2103288069);
                                            k93Var8.m6090p(false);
                                            i17 = 0;
                                        } else {
                                            k93Var8.m6065c0(2103288070);
                                            k93 k93Var9 = k93Var8;
                                            pw8.m8565b(str14, ni0.m7530Q(lb5Var, 6.0f, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var9, 25008, 0, 261992);
                                            k93Var8 = k93Var9;
                                            i17 = 0;
                                            k93Var8.m6090p(false);
                                            lb5Var = lb5Var;
                                        }
                                        xo4.m12268c(k93Var8, ob8.m7964h(lb5Var, f4));
                                        String strM2880a5 = ec4.m2880a((dl8) tk8.f34252P.getValue(), new Object[i17], k93Var8);
                                        ae2 ae2Var2 = (ae2) ud2.f35454M.getValue();
                                        y73 y73Var24 = y73Var9;
                                        ef5 ef5Var62 = ef5Var47;
                                        m83 m83Var13 = m83Var8;
                                        ef5 ef5Var63 = ef5Var48;
                                        bz0 bz0Var12 = bz0Var7;
                                        if (y73Var24 == null || !j59.m5515i(bz0Var12, m83Var13, ef5Var62, ef5Var63)) {
                                            y73Var24 = null;
                                        }
                                        c98 c98Var3 = c98Var;
                                        if (y73Var24 == null) {
                                            k93Var8.m6065c0(2103724735);
                                            k93Var8.m6090p(false);
                                            ef5Var50 = ef5Var62;
                                            m83Var9 = m83Var13;
                                            bz0Var8 = bz0Var12;
                                            c98Var2 = c98Var3;
                                            ef5Var51 = ef5Var63;
                                            w73Var30 = null;
                                            c0769up2 = c0769up4;
                                        } else {
                                            k93Var8.m6065c0(2103724736);
                                            boolean zM6070f22 = k93Var8.m6070f(ef5Var62) | k93Var8.m6070f(m83Var13) | k93Var8.m6070f(ef5Var63) | k93Var8.m6070f(bz0Var12) | k93Var8.m6070f(y73Var24) | k93Var8.m6070f(c98Var3);
                                            zo1 zo1Var3 = zo1Var2;
                                            w73 w73Var40 = w73Var29;
                                            ef5 ef5Var64 = ef5Var49;
                                            y73 y73Var25 = y73Var19;
                                            boolean zM6074h = zM6070f22 | k93Var8.m6074h(zo1Var3) | k93Var8.m6070f(w73Var40) | k93Var8.m6070f(ef5Var64) | k93Var8.m6070f(y73Var25);
                                            ef5 ef5Var65 = ef5Var43;
                                            boolean zM6070f23 = zM6074h | k93Var8.m6070f(ef5Var65);
                                            y73 y73Var26 = y73Var18;
                                            boolean zM6070f24 = zM6070f23 | k93Var8.m6070f(y73Var26);
                                            Object objM6051Q22 = k93Var8.m6051Q();
                                            if (zM6070f24) {
                                                c0769up2 = c0769up4;
                                            } else {
                                                c0769up2 = c0769up4;
                                                if (objM6051Q22 != c0769up2) {
                                                    ef5Var50 = ef5Var62;
                                                    m83Var9 = m83Var13;
                                                    bz0Var8 = bz0Var12;
                                                    c98Var2 = c98Var3;
                                                    ef5Var51 = ef5Var63;
                                                }
                                                k93Var8.m6090p(false);
                                                w73Var30 = (w73) objM6051Q22;
                                            }
                                            bz0Var8 = bz0Var12;
                                            objM6051Q22 = new nx4(y73Var24, bz0Var8, m83Var13, ef5Var62, ef5Var63, c98Var3, zo1Var3, w73Var40, y73Var25, ef5Var64, ef5Var65, y73Var26);
                                            m83Var9 = m83Var13;
                                            ef5Var50 = ef5Var62;
                                            ef5Var51 = ef5Var63;
                                            c98Var2 = c98Var3;
                                            k93Var8.m6083l0(objM6051Q22);
                                            k93Var8.m6090p(false);
                                            w73Var30 = (w73) objM6051Q22;
                                        }
                                        C0769up c0769up5 = c0769up2;
                                        c98 c98Var4 = c98Var2;
                                        bz0 bz0Var13 = bz0Var8;
                                        j59.m5512f(strM2880a5, ae2Var2, 17.0f, 25.0f, w73Var30, true, k93Var8, 200064, 0);
                                        w73 w73Var41 = w73Var19;
                                        if (w73Var41 == null) {
                                            k93Var8.m6065c0(2103899079);
                                            z16 = false;
                                            k93Var8.m6090p(false);
                                        } else {
                                            tc5.m10179v(k93Var8, 2103899080, lb5Var, 16.0f, k93Var8);
                                            boolean zM5515i = j59.m5515i(bz0Var13, m83Var9, ef5Var50, ef5Var51);
                                            boolean zM6070f25 = k93Var8.m6070f(ef5Var50) | k93Var8.m6070f(m83Var9) | k93Var8.m6070f(ef5Var51) | k93Var8.m6070f(bz0Var13) | k93Var8.m6070f(c98Var4) | k93Var8.m6070f(w73Var41);
                                            Object objM6051Q23 = k93Var8.m6051Q();
                                            if (zM6070f25 || objM6051Q23 == c0769up5) {
                                                objM6051Q23 = new vp1(c98Var4, w73Var41, bz0Var13, m83Var9, ef5Var50, ef5Var51);
                                                k93Var8.m6083l0(objM6051Q23);
                                            }
                                            z16 = false;
                                            j59.m5521o(0, (w73) objM6051Q23, k93Var8, zM5515i);
                                            k93Var8.m6090p(false);
                                        }
                                        qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ni0.m7531R(ov6.m8180h(lb5Var, 20.0f, k93Var8, lb5Var, 1.0f), 6.0f, 0.0f, 2), 1.0f), j, nk3Var), k93Var8, 6);
                                        String str15 = str10;
                                        if (str15 == null) {
                                            k93Var8.m6065c0(2104369349);
                                            k93Var8.m6090p(z16);
                                        } else {
                                            k93Var8.m6065c0(2104369350);
                                            k93 k93Var10 = k93Var8;
                                            pw8.m8565b(str15, ni0.m7530Q(lb5Var, 6.0f, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var10, 25008, 0, 261992);
                                            k93Var8 = k93Var10;
                                            k93Var8.m6090p(false);
                                            lb5Var = lb5Var;
                                        }
                                        ob5 ob5VarM7531R2 = ni0.m7531R(ov6.m8180h(lb5Var, 8.0f, k93Var8, lb5Var, 1.0f), 6.0f, 0.0f, 2);
                                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var8, 48);
                                        int iHashCode3 = Long.hashCode(k93Var8.f17470T);
                                        n16 n16VarM6082l3 = k93Var8.m6082l();
                                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var8, ob5VarM7531R2);
                                        k93Var8.m6071f0();
                                        if (k93Var8.f17469S) {
                                            k93Var8.m6080k(dc4Var3);
                                        } else {
                                            k93Var8.m6089o0();
                                        }
                                        tt4.m10372G(qh1Var2, k93Var8, cu7VarM628a);
                                        tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l3);
                                        ml1.m7232t(iHashCode3, k93Var8, qh1Var, k93Var8);
                                        tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P3);
                                        boolean z25 = z15;
                                        if (z25) {
                                            k93Var8.m6065c0(1431932032);
                                            z17 = false;
                                            strM2880a3 = ec4.m2880a((dl8) tj8.f34081D.getValue(), new Object[0], k93Var8);
                                        } else {
                                            z17 = false;
                                            k93Var8.m6065c0(1431933628);
                                            strM2880a3 = ec4.m2880a((dl8) oj8.f25600C0.getValue(), new Object[0], k93Var8);
                                        }
                                        k93Var8.m6090p(z17);
                                        w73 w73Var42 = w73Var21;
                                        if (w73Var42 == null || z25) {
                                            w73Var42 = null;
                                        }
                                        j59.m5508b(strM2880a3, w73Var42, new if4(1.0f, true), k93Var8, 0, 0);
                                        String strM2880a6 = ec4.m2880a((dl8) gk8.f11377U.getValue(), new Object[0], k93Var8);
                                        w73 w73Var43 = w73Var22;
                                        if (w73Var43 == null || z25) {
                                            w73Var43 = null;
                                        }
                                        j59.m5508b(strM2880a6, w73Var43, null, k93Var8, 0, 4);
                                        k93Var8.m6090p(true);
                                        k93Var8.m6090p(true);
                                    } else {
                                        k93Var4.m6056W();
                                    }
                                    return dc9.f5870a;
                                }
                            }, k93Var3), k93Var3, 48);
                        } else {
                            k93Var3.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 100663296, 197040, 1576);
                if (((Boolean) ef5Var9.getValue()).booleanValue()) {
                    k93Var.m6065c0(-1723648252);
                    zM6070f3 = k93Var.m6070f(ef5Var9);
                    objM6051Q3 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new in8(ef5Var9, (byte) 9);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w73 w73Var13 = (w73) objM6051Q3;
                    boolean zM6070f16 = k93Var.m6070f(bz0Var);
                    if (i7 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zM6070f4 = zM6070f16 | z9 | k93Var.m6070f(ef5Var8) | (i8 == 256) | k93Var.m6070f(ef5Var7) | k93Var.m6070f(y73Var6);
                    objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f4 || objM6051Q4 == c0769up) {
                        vp1 vp1Var = new vp1((Object) bz0Var, w73Var, y73Var, ef5Var8, ef5Var7, y73Var6, (byte) 11);
                        k93Var.m6083l0(vp1Var);
                        objM6051Q4 = vp1Var;
                    }
                    w73 w73Var14 = (w73) objM6051Q4;
                    zM6070f5 = k93Var.m6070f(ef5Var8);
                    objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f5 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new h19(ef5Var8, (byte) 4);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    y73 y73Var9 = (y73) objM6051Q5;
                    zM6070f6 = k93Var.m6070f(ef5Var7);
                    objM6051Q6 = k93Var.m6051Q();
                    if (zM6070f6 || objM6051Q6 == c0769up) {
                        objM6051Q6 = new h19(ef5Var7, (byte) 5);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    du4.m2547g(j39Var, w73Var13, w73Var14, y73Var9, (y73) objM6051Q6, null, null, k93Var, j39.f15649n | (i9 & 14), 96);
                    k93Var2 = k93Var;
                    z8 = false;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2 = k93Var;
                    z8 = false;
                    k93Var2.m6065c0(-1723336888);
                    k93Var2.m6090p(false);
                }
                m83Var2 = m83Var;
                if (m83Var2 == null) {
                    k93Var2.m6065c0(-1723302913);
                    k93Var2.m6090p(z8);
                } else {
                    k93Var2.m6065c0(-1579611070);
                    ml1.m7231s((i10 >> 9) & 14, m83Var2, k93Var2, z8);
                }
            }
            w73Var10 = null;
            boolean zM5514h2 = m5514h(m83Var, ef5Var11, ef5Var14);
            final w73 w73Var15 = w73Var10;
            gb5 gb5Var2 = new gb5(m5514h(m83Var, ef5Var11, ef5Var14), m5514h(m83Var, ef5Var11, ef5Var14));
            mt7 mt7VarM8137c2 = ot7.m8137c(32.0f, 32.0f, 12);
            ef5Var5 = ef5Var14;
            long jM1005c2 = bc1.m1005c(0.76f, bc1.f2448b);
            i7 = i11 & 112;
            if (i7 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean zM6070f17 = z5 | k93Var2.m6070f(ef5Var19);
            i8 = i11 & 896;
            if (i8 == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            zM6070f = zM6070f17 | z6 | k93Var2.m6070f(ef5Var18) | k93Var2.m6070f(y73Var8);
            objM6051Q = k93Var2.m6051Q();
            if (zM6070f) {
                ef5 ef5Var28 = ef5Var19;
                objM6051Q = new c59(w73Var, y73Var, ef5Var28, ef5Var18, y73Var8, (byte) 0);
                ef5Var6 = ef5Var28;
                k93Var2.m6083l0(objM6051Q);
            } else {
                ef5 ef5Var29 = ef5Var19;
                objM6051Q = new c59(w73Var, y73Var, ef5Var29, ef5Var18, y73Var8, (byte) 0);
                ef5Var6 = ef5Var29;
                k93Var2.m6083l0(objM6051Q);
            }
            w73 w73Var16 = (w73) ((x83) objM6051Q);
            boolean zM6070f18 = k93Var2.m6070f(ef5Var11);
            i9 = i11;
            if ((i10 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            zM6070f2 = zM6070f18 | z7 | k93Var2.m6070f(ef5Var5);
            objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f2) {
                objM6051Q2 = new f01(m83Var, ef5Var11, ef5Var5);
                k93Var2.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new f01(m83Var, ef5Var11, ef5Var5);
                k93Var2.m6083l0(objM6051Q2);
            }
            final ef5 ef5Var210 = ef5Var20;
            final ef5 ef5Var211 = ef5Var4;
            ef5Var7 = ef5Var18;
            final m83 m83Var4 = m83Var;
            bz0Var = bz0Var2;
            ef5Var8 = ef5Var6;
            final String str6 = strM2880a;
            ef5Var9 = ef5Var11;
            final pr3 pr3Var2 = pr3VarM2464F;
            y73Var6 = y73Var8;
            iz1.m5362i(w73Var16, c98VarM4224C, bz0Var, null, (w73) ((x83) objM6051Q2), 0.0f, zM5514h2, mt7VarM8137c2, f15751a, 0L, jM1005c2, null, new me8((byte) 12), gb5Var2, e72.m2831y(-1437048666, new n83() { // from class: z49
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    k93 k93Var3 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        final j39 j39Var2 = j39Var;
                        String str7 = j39Var2.f15655e;
                        final bz0 bz0Var3 = bz0Var;
                        final zo1 zo1Var2 = zo1Var;
                        final w73 w73Var17 = w73Var7;
                        final w73 w73Var18 = w73Var8;
                        final w73 w73Var19 = w73Var15;
                        final w73 w73Var110 = w73Var9;
                        final w73 w73Var111 = w73Var2;
                        final w73 w73Var112 = w73Var3;
                        final w73 w73Var113 = w73Var6;
                        final w73 w73Var20 = w73Var;
                        final w73 w73Var21 = w73Var4;
                        final w73 w73Var22 = w73Var5;
                        final y73 y73Var10 = y73Var2;
                        final y73 y73Var11 = y73Var;
                        final y73 y73Var12 = y73Var8;
                        final m83 m83Var5 = m83Var4;
                        final pr3 pr3Var3 = pr3Var2;
                        final ef5 ef5Var212 = ef5Var9;
                        final ef5 ef5Var213 = ef5Var5;
                        final ef5 ef5Var30 = ef5Var210;
                        final ef5 ef5Var31 = ef5Var8;
                        final ef5 ef5Var32 = ef5Var7;
                        final ef5 ef5Var33 = ef5Var211;
                        final c98 c98Var = c98VarM4224C;
                        final t69 t69Var2 = t69Var;
                        final String str8 = str6;
                        final String str9 = str3;
                        final String str10 = str2;
                        final String str11 = str;
                        final boolean z12 = z;
                        final boolean z13 = z3;
                        final boolean z14 = z4;
                        final boolean z15 = z2;
                        j59.m5522p(str7, e72.m2831y(-2098953010, new m83() { // from class: b59
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v3 */
                            /* JADX WARN: Type inference failed for: r0v32 */
                            /* JADX WARN: Type inference failed for: r3v15 */
                            /* JADX WARN: Type inference failed for: r3v64 */
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj4, Object obj5) {
                                dc4 dc4Var;
                                bz0 bz0Var4;
                                m83 m83Var6;
                                ef5 ef5Var34;
                                ef5 ef5Var35;
                                w73 w73Var23;
                                y73 y73Var13;
                                ef5 ef5Var36;
                                ef5 ef5Var37;
                                y73 y73Var14;
                                w73 w73Var24;
                                w73 w73Var25;
                                ef5 ef5Var38;
                                y73 y73Var15;
                                ef5 ef5Var39;
                                y73 y73Var16;
                                w73 w73Var26;
                                ef5 ef5Var40;
                                ef5 ef5Var41;
                                m83 m83Var7;
                                bz0 bz0Var5;
                                qh1 qh1Var;
                                int i14;
                                ef5 ef5Var42;
                                y73 y73Var17;
                                w73 w73Var27;
                                y73 y73Var18;
                                ef5 ef5Var43;
                                y73 y73Var19;
                                w73 w73Var28;
                                ef5 ef5Var44;
                                m83 m83Var8;
                                ef5 ef5Var45;
                                bz0 bz0Var6;
                                ef5 ef5Var46;
                                float f;
                                long j;
                                float f2;
                                b59 b59Var;
                                float f3;
                                int i15;
                                String strM2880a2;
                                lx5 lx5VarM4698b;
                                float f4;
                                ef5 ef5Var47;
                                m83 m83Var9;
                                ef5 ef5Var48;
                                bz0 bz0Var7;
                                w73 w73Var29;
                                ef5 ef5Var49;
                                y73 y73Var110;
                                int i16;
                                lb5 lb5Var;
                                String strM5641b;
                                int i17;
                                C0769up c0769up2;
                                bz0 bz0Var8;
                                m83 m83Var10;
                                ef5 ef5Var50;
                                ef5 ef5Var51;
                                c98 c98Var2;
                                w73 w73Var30;
                                boolean z16;
                                boolean z17;
                                String strM2880a3;
                                k93 k93Var4 = (k93) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                if (k93Var4.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    lb5 lb5Var2 = lb5.f19503i;
                                    ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7962f(lb5Var2, 1.0f), ld0.m6740H(k93Var4), false, 14), 24.0f, 0.0f, 2);
                                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, 0);
                                    int iHashCode = Long.hashCode(k93Var4.f17470T);
                                    n16 n16VarM6082l = k93Var4.m6082l();
                                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7531R);
                                    ni1.f23866d.getClass();
                                    k93Var4.m6071f0();
                                    boolean z18 = k93Var4.f17469S;
                                    dc4 dc4Var2 = te4.f33812a0;
                                    if (z18) {
                                        k93Var4.m6080k(dc4Var2);
                                    } else {
                                        k93Var4.m6089o0();
                                    }
                                    qh1 qh1Var2 = fv7.f10075F;
                                    tt4.m10372G(qh1Var2, k93Var4, xc1VarM11457a);
                                    qh1 qh1Var3 = fv7.f10074E;
                                    tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    qh1 qh1Var4 = fv7.f10076G;
                                    tt4.m10372G(qh1Var4, k93Var4, numValueOf);
                                    tt4.m10369D(k93Var4);
                                    qh1 qh1Var5 = fv7.f10073D;
                                    tt4.m10372G(qh1Var5, k93Var4, ob5VarM11941P);
                                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 24.0f, 0.0f, 30.0f, 5);
                                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                                    int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                                    n16 n16VarM6082l2 = k93Var4.m6082l();
                                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7533T);
                                    k93Var4.m6071f0();
                                    if (k93Var4.f17469S) {
                                        dc4Var = dc4Var2;
                                        k93Var4.m6080k(dc4Var);
                                    } else {
                                        dc4Var = dc4Var2;
                                        k93Var4.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var2, k93Var4, s15VarM9036c);
                                    tt4.m10372G(qh1Var3, k93Var4, n16VarM6082l2);
                                    ml1.m7232t(iHashCode2, k93Var4, qh1Var4, k93Var4);
                                    tt4.m10372G(qh1Var5, k93Var4, ob5VarM11941P2);
                                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var2, 32.0f, 4.0f), ot7.m8136b(2.0f));
                                    long j2 = bc1.f2451e;
                                    long jM1005c3 = bc1.m1005c(0.52f, j2);
                                    nk3 nk3Var = e65.f7205r;
                                    qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c3, nk3Var), k93Var4, 0);
                                    k93Var4.m6090p(true);
                                    boolean zBooleanValue = ((Boolean) ef5Var30.getValue()).booleanValue();
                                    w73 w73Var31 = w73Var17;
                                    ef5 ef5Var52 = ef5Var212;
                                    m83 m83Var11 = m83Var5;
                                    ef5 ef5Var53 = ef5Var213;
                                    bz0 bz0Var9 = bz0Var3;
                                    w73 w73Var32 = w73Var20;
                                    ef5 ef5Var54 = ef5Var31;
                                    y73 y73Var20 = y73Var11;
                                    ef5 ef5Var55 = ef5Var32;
                                    y73 y73Var21 = y73Var12;
                                    C0769up c0769up3 = ti1.f33974a;
                                    if (w73Var31 == null) {
                                        k93Var4.m6065c0(2100926954);
                                        k93Var4.m6090p(false);
                                        m83Var6 = m83Var11;
                                        bz0Var4 = bz0Var9;
                                        y73Var14 = y73Var21;
                                        w73Var24 = null;
                                        ef5Var37 = ef5Var55;
                                        y73Var13 = y73Var20;
                                        w73Var23 = w73Var32;
                                        ef5Var34 = ef5Var52;
                                        ef5Var36 = ef5Var54;
                                        ef5Var35 = ef5Var53;
                                    } else {
                                        k93Var4.m6065c0(2100926955);
                                        boolean zM6070f19 = k93Var4.m6070f(ef5Var52) | k93Var4.m6070f(m83Var11) | k93Var4.m6070f(ef5Var53) | k93Var4.m6070f(bz0Var9) | k93Var4.m6070f(w73Var32) | k93Var4.m6070f(ef5Var54) | k93Var4.m6070f(y73Var20) | k93Var4.m6070f(ef5Var55) | k93Var4.m6070f(y73Var21) | k93Var4.m6070f(w73Var31);
                                        bz0Var4 = bz0Var9;
                                        Object objM6051Q18 = k93Var4.m6051Q();
                                        if (zM6070f19 || objM6051Q18 == c0769up3) {
                                            objM6051Q18 = new v49(w73Var31, bz0Var4, m83Var11, ef5Var52, ef5Var53, w73Var32, y73Var20, ef5Var54, ef5Var55, y73Var21, (byte) 0);
                                            m83Var6 = m83Var11;
                                            ef5Var34 = ef5Var52;
                                            ef5Var35 = ef5Var53;
                                            w73Var23 = w73Var32;
                                            y73Var13 = y73Var20;
                                            ef5Var36 = ef5Var54;
                                            ef5Var37 = ef5Var55;
                                            y73Var14 = y73Var21;
                                            k93Var4.m6083l0(objM6051Q18);
                                        } else {
                                            m83Var6 = m83Var11;
                                            y73Var14 = y73Var21;
                                            ef5Var37 = ef5Var55;
                                            y73Var13 = y73Var20;
                                            w73Var23 = w73Var32;
                                            ef5Var34 = ef5Var52;
                                            ef5Var36 = ef5Var54;
                                            ef5Var35 = ef5Var53;
                                        }
                                        w73Var24 = (w73) objM6051Q18;
                                        k93Var4.m6090p(false);
                                    }
                                    w73 w73Var33 = w73Var18;
                                    if (w73Var33 == null) {
                                        k93Var4.m6065c0(2101010282);
                                        k93Var4.m6090p(false);
                                        w73Var25 = w73Var23;
                                        ef5Var38 = ef5Var36;
                                        y73Var15 = y73Var13;
                                        ef5Var39 = ef5Var37;
                                        y73Var16 = y73Var14;
                                        w73Var26 = null;
                                    } else {
                                        k93Var4.m6065c0(2101010283);
                                        boolean zM6070f110 = k93Var4.m6070f(ef5Var34) | k93Var4.m6070f(m83Var6) | k93Var4.m6070f(ef5Var35) | k93Var4.m6070f(bz0Var4) | k93Var4.m6070f(w73Var23) | k93Var4.m6070f(ef5Var36) | k93Var4.m6070f(y73Var13) | k93Var4.m6070f(ef5Var37) | k93Var4.m6070f(y73Var14) | k93Var4.m6070f(w73Var33);
                                        Object objM6051Q19 = k93Var4.m6051Q();
                                        if (zM6070f110 || objM6051Q19 == c0769up3) {
                                            w73Var25 = w73Var23;
                                            ef5Var38 = ef5Var36;
                                            y73Var15 = y73Var13;
                                            ef5Var39 = ef5Var37;
                                            y73Var16 = y73Var14;
                                            objM6051Q19 = new v49(w73Var33, bz0Var4, m83Var6, ef5Var34, ef5Var35, w73Var25, y73Var15, ef5Var38, ef5Var39, y73Var16, (byte) 1);
                                            k93Var4.m6083l0(objM6051Q19);
                                        } else {
                                            w73Var25 = w73Var23;
                                            ef5Var38 = ef5Var36;
                                            y73Var15 = y73Var13;
                                            ef5Var39 = ef5Var37;
                                            y73Var16 = y73Var14;
                                        }
                                        k93Var4.m6090p(false);
                                        w73Var26 = (w73) objM6051Q19;
                                    }
                                    boolean z19 = !(((Boolean) ef5Var34.getValue()).booleanValue() || m83Var6 != null);
                                    boolean zM6070f111 = k93Var4.m6070f(ef5Var34) | k93Var4.m6070f(m83Var6) | k93Var4.m6070f(ef5Var35) | k93Var4.m6070f(bz0Var4);
                                    Object objM6051Q20 = k93Var4.m6051Q();
                                    if (zM6070f111 || objM6051Q20 == c0769up3) {
                                        ef5 ef5Var56 = ef5Var34;
                                        m83 m83Var12 = m83Var6;
                                        ef5 ef5Var57 = ef5Var35;
                                        bz0 bz0Var10 = bz0Var4;
                                        objM6051Q20 = new g29(bz0Var10, m83Var12, ef5Var56, ef5Var57, (byte) 2);
                                        ef5Var40 = ef5Var57;
                                        ef5Var41 = ef5Var56;
                                        m83Var7 = m83Var12;
                                        bz0Var5 = bz0Var10;
                                        k93Var4.m6083l0(objM6051Q20);
                                    } else {
                                        ef5Var41 = ef5Var34;
                                        m83Var7 = m83Var6;
                                        ef5Var40 = ef5Var35;
                                        bz0Var5 = bz0Var4;
                                    }
                                    byte b = j39.f15649n;
                                    j39 j39Var3 = j39Var2;
                                    String str12 = str8;
                                    pr3 pr3Var4 = pr3Var3;
                                    w73 w73Var34 = w73Var19;
                                    boolean z20 = z12;
                                    C0769up c0769up4 = c0769up3;
                                    bz0 bz0Var11 = bz0Var5;
                                    m83 m83Var13 = m83Var7;
                                    ef5 ef5Var58 = ef5Var41;
                                    ef5 ef5Var59 = ef5Var40;
                                    dc4 dc4Var3 = dc4Var;
                                    j59.m5510d(j39Var3, str12, pr3Var4, w73Var34, z20, zBooleanValue, (w73) objM6051Q20, w73Var24, w73Var26, str9, z19, k93Var4, b);
                                    k93 k93Var5 = k93Var4;
                                    String str13 = (String) ef5Var33.getValue();
                                    if (str13 == null || !z20) {
                                        str13 = null;
                                    }
                                    if (str13 == null) {
                                        k93Var5.m6065c0(2101250687);
                                        k93Var5.m6090p(false);
                                        i14 = 0;
                                        qh1Var = qh1Var4;
                                        w73Var27 = w73Var25;
                                        y73Var17 = y73Var15;
                                        ef5Var42 = ef5Var38;
                                    } else {
                                        k93Var5.m6065c0(2101250688);
                                        qh1Var = qh1Var4;
                                        i14 = 0;
                                        ef5Var42 = ef5Var38;
                                        y73Var17 = y73Var15;
                                        w73Var27 = w73Var25;
                                        pw8.m8565b(str13, ni0.m7533T(lb5Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 25008, 0, 261992);
                                        k93Var5 = k93Var5;
                                        k93Var5.m6090p(false);
                                    }
                                    ob5 ob5VarM7964h = ob8.m7964h(ni0.m7531R(ov6.m8180h(lb5Var2, 18.0f, k93Var5, lb5Var2, 1.0f), 6.0f, 0.0f, 2), 1.0f);
                                    long j3 = j59.f15754d;
                                    qz0.m9034a(C0863x8.m11969p(ob5VarM7964h, j3, nk3Var), k93Var5, 6);
                                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var2, 20.0f));
                                    w73 w73Var35 = w73Var110;
                                    if (w73Var35 == null) {
                                        k93Var5.m6065c0(2101804533);
                                        k93Var5.m6090p(i14);
                                        f3 = 20.0f;
                                        j = j3;
                                        ef5Var44 = ef5Var58;
                                        m83Var8 = m83Var13;
                                        ef5Var45 = ef5Var59;
                                        bz0Var6 = bz0Var11;
                                        w73Var28 = w73Var27;
                                        ef5Var46 = ef5Var42;
                                        y73Var18 = y73Var17;
                                        ef5Var43 = ef5Var39;
                                        y73Var19 = y73Var16;
                                        f = 16.0f;
                                        i15 = i14;
                                        b59Var = this;
                                        f2 = 6.0f;
                                    } else {
                                        k93Var5.m6065c0(2101804534);
                                        String strM2880a4 = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[i14], k93Var5);
                                        ji9 ji9VarM12262B = xo4.m12262B(qp4.m8857p(), k93Var5);
                                        w73 w73Var36 = w73Var27;
                                        ef5 ef5Var60 = ef5Var42;
                                        y73 y73Var22 = y73Var17;
                                        boolean zM6070f112 = k93Var5.m6070f(ef5Var58) | k93Var5.m6070f(m83Var13) | k93Var5.m6070f(ef5Var59) | k93Var5.m6070f(bz0Var11) | k93Var5.m6070f(w73Var36) | k93Var5.m6070f(ef5Var60) | k93Var5.m6070f(y73Var22);
                                        y73Var18 = y73Var22;
                                        ef5 ef5Var61 = ef5Var39;
                                        boolean zM6070f20 = zM6070f112 | k93Var5.m6070f(ef5Var61);
                                        ef5Var43 = ef5Var61;
                                        y73 y73Var23 = y73Var16;
                                        boolean zM6070f21 = zM6070f20 | k93Var5.m6070f(y73Var23) | k93Var5.m6070f(w73Var35);
                                        y73Var19 = y73Var23;
                                        Object objM6051Q21 = k93Var5.m6051Q();
                                        w73Var28 = w73Var36;
                                        if (zM6070f21 || objM6051Q21 == c0769up4) {
                                            ef5Var44 = ef5Var58;
                                            m83Var8 = m83Var13;
                                            ef5Var45 = ef5Var59;
                                            bz0Var6 = bz0Var11;
                                            ef5Var46 = ef5Var60;
                                            objM6051Q21 = new v49(w73Var35, bz0Var6, m83Var8, ef5Var44, ef5Var45, w73Var28, y73Var18, ef5Var46, ef5Var43, y73Var19, (byte) 2);
                                            k93Var5.m6083l0(objM6051Q21);
                                        } else {
                                            ef5Var44 = ef5Var58;
                                            m83Var8 = m83Var13;
                                            ef5Var45 = ef5Var59;
                                            bz0Var6 = bz0Var11;
                                            ef5Var46 = ef5Var60;
                                        }
                                        w73 w73Var37 = (w73) objM6051Q21;
                                        k93 k93Var6 = k93Var5;
                                        f = 16.0f;
                                        c0769up4 = c0769up4;
                                        j = j3;
                                        f2 = 6.0f;
                                        b59Var = this;
                                        j59.m5511e(strM2880a4, ji9VarM12262B, 20.0f, 20.0f, w73Var37, false, 0L, null, k93Var6, 3520, 224);
                                        f3 = 20.0f;
                                        k93Var5 = k93Var6;
                                        i15 = 0;
                                        wv8.m11689h(lb5Var2, 16.0f, k93Var5, false);
                                    }
                                    boolean z21 = z13;
                                    boolean z22 = z14;
                                    if (z21) {
                                        if (z22) {
                                            k93Var5.m6065c0(2007474635);
                                            strM2880a2 = ec4.m2880a((dl8) ok8.f25803s.getValue(), new Object[i15], k93Var5);
                                            k93Var5.m6090p(i15);
                                        } else {
                                            k93Var5.m6065c0(2007477640);
                                            strM2880a2 = ec4.m2880a((dl8) tj8.f34164u0.getValue(), new Object[i15], k93Var5);
                                            k93Var5.m6090p(i15);
                                        }
                                    } else if (z22) {
                                        k93Var5.m6065c0(2007480489);
                                        strM2880a2 = ec4.m2880a((dl8) ok8.f25775e.getValue(), new Object[i15], k93Var5);
                                        k93Var5.m6090p(i15);
                                    } else {
                                        k93Var5.m6065c0(2007482981);
                                        strM2880a2 = ec4.m2880a((dl8) tj8.f34144k0.getValue(), new Object[i15], k93Var5);
                                        k93Var5.m6090p(i15);
                                    }
                                    if (z22) {
                                        k93Var5.m6065c0(2007485771);
                                        lx5VarM4698b = xo4.m12262B(e72.m2820n(), k93Var5);
                                    } else {
                                        k93Var5.m6065c0(2007487582);
                                        lx5VarM4698b = hr3.m4698b((ae2) ud2.f35463e.getValue(), k93Var5, i15);
                                    }
                                    k93Var5.m6090p(i15);
                                    w73 w73Var38 = w73Var111;
                                    if (w73Var38 == null || z21) {
                                        w73Var38 = null;
                                    }
                                    long jM5801h = z22 ? jo7.m5801h(4294927723L) : j2;
                                    k93 k93Var7 = k93Var5;
                                    j59.m5511e(strM2880a2, lx5VarM4698b, 18.0f, 18.0f, w73Var38, false, jM5801h, null, k93Var7, 3520, 160);
                                    k93 k93Var8 = k93Var7;
                                    String str14 = str10;
                                    if (str14 == null) {
                                        k93Var8.m6065c0(2102821829);
                                        i16 = 0;
                                        k93Var8.m6090p(false);
                                        f4 = f;
                                        lb5Var = lb5Var2;
                                        bz0Var7 = bz0Var6;
                                        m83Var9 = m83Var8;
                                        ef5Var47 = ef5Var44;
                                        ef5Var48 = ef5Var45;
                                        w73Var29 = w73Var28;
                                        y73Var110 = y73Var18;
                                        ef5Var49 = ef5Var46;
                                    } else {
                                        k93Var8.m6065c0(2102821830);
                                        f4 = f;
                                        ef5Var47 = ef5Var44;
                                        m83Var9 = m83Var8;
                                        ef5Var48 = ef5Var45;
                                        bz0Var7 = bz0Var6;
                                        w73Var29 = w73Var28;
                                        ef5Var49 = ef5Var46;
                                        y73Var110 = y73Var18;
                                        pw8.m8565b(str14, ni0.m7530Q(lb5Var2, f2, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 25008, 0, 261992);
                                        k93Var8 = k93Var8;
                                        i16 = 0;
                                        k93Var8.m6090p(false);
                                        lb5Var = lb5Var2;
                                    }
                                    xo4.m12268c(k93Var8, ob8.m7964h(lb5Var, f4));
                                    t69 t69Var3 = t69Var2;
                                    boolean z23 = t69Var3.f33456b;
                                    boolean z24 = t69Var3.f33458d;
                                    String str15 = t69Var3.f33459e;
                                    if (z24) {
                                        strM5641b = z23 ? jd4.m5641b(mc4.f21897ta, new Object[i16]) : jd4.m5641b(mc4.f21218B, new Object[i16]);
                                    } else if (t69Var3.f33455a) {
                                        strM5641b = z23 ? jd4.m5641b(mc4.f21833pa, new Object[i16]) : jd4.m5641b(mc4.f21203A, new Object[i16]);
                                    } else {
                                        strM5641b = str15 != null ? jd4.m5641b(mc4.f21274Ea, new Object[i16]) : jd4.m5641b(mc4.f21339J0, new Object[i16]);
                                    }
                                    ae2 ae2Var = (ae2) ud2.f35453L.getValue();
                                    w73 w73Var39 = w73Var112;
                                    if (w73Var39 == null || t69Var3.f33457c || z24) {
                                        w73Var39 = null;
                                    }
                                    j59.m5512f(strM5641b, ae2Var, f3, 18.0f, w73Var39, false, k93Var8, 3456, 32);
                                    if (str15 == null) {
                                        k93Var8.m6065c0(2103288069);
                                        k93Var8.m6090p(false);
                                        i17 = 0;
                                    } else {
                                        k93Var8.m6065c0(2103288070);
                                        k93 k93Var9 = k93Var8;
                                        pw8.m8565b(str15, ni0.m7530Q(lb5Var, 6.0f, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var9, 25008, 0, 261992);
                                        k93Var8 = k93Var9;
                                        i17 = 0;
                                        k93Var8.m6090p(false);
                                        lb5Var = lb5Var;
                                    }
                                    xo4.m12268c(k93Var8, ob8.m7964h(lb5Var, f4));
                                    String strM2880a5 = ec4.m2880a((dl8) tk8.f34252P.getValue(), new Object[i17], k93Var8);
                                    ae2 ae2Var2 = (ae2) ud2.f35454M.getValue();
                                    y73 y73Var24 = y73Var10;
                                    ef5 ef5Var62 = ef5Var47;
                                    m83 m83Var14 = m83Var9;
                                    ef5 ef5Var63 = ef5Var48;
                                    bz0 bz0Var12 = bz0Var7;
                                    if (y73Var24 == null || !j59.m5515i(bz0Var12, m83Var14, ef5Var62, ef5Var63)) {
                                        y73Var24 = null;
                                    }
                                    c98 c98Var3 = c98Var;
                                    if (y73Var24 == null) {
                                        k93Var8.m6065c0(2103724735);
                                        k93Var8.m6090p(false);
                                        ef5Var50 = ef5Var62;
                                        m83Var10 = m83Var14;
                                        bz0Var8 = bz0Var12;
                                        c98Var2 = c98Var3;
                                        ef5Var51 = ef5Var63;
                                        w73Var30 = null;
                                        c0769up2 = c0769up4;
                                    } else {
                                        k93Var8.m6065c0(2103724736);
                                        boolean zM6070f22 = k93Var8.m6070f(ef5Var62) | k93Var8.m6070f(m83Var14) | k93Var8.m6070f(ef5Var63) | k93Var8.m6070f(bz0Var12) | k93Var8.m6070f(y73Var24) | k93Var8.m6070f(c98Var3);
                                        zo1 zo1Var3 = zo1Var2;
                                        w73 w73Var40 = w73Var29;
                                        ef5 ef5Var64 = ef5Var49;
                                        y73 y73Var25 = y73Var110;
                                        boolean zM6074h = zM6070f22 | k93Var8.m6074h(zo1Var3) | k93Var8.m6070f(w73Var40) | k93Var8.m6070f(ef5Var64) | k93Var8.m6070f(y73Var25);
                                        ef5 ef5Var65 = ef5Var43;
                                        boolean zM6070f23 = zM6074h | k93Var8.m6070f(ef5Var65);
                                        y73 y73Var26 = y73Var19;
                                        boolean zM6070f24 = zM6070f23 | k93Var8.m6070f(y73Var26);
                                        Object objM6051Q22 = k93Var8.m6051Q();
                                        if (zM6070f24) {
                                            c0769up2 = c0769up4;
                                        } else {
                                            c0769up2 = c0769up4;
                                            if (objM6051Q22 != c0769up2) {
                                                ef5Var50 = ef5Var62;
                                                m83Var10 = m83Var14;
                                                bz0Var8 = bz0Var12;
                                                c98Var2 = c98Var3;
                                                ef5Var51 = ef5Var63;
                                            }
                                            k93Var8.m6090p(false);
                                            w73Var30 = (w73) objM6051Q22;
                                        }
                                        bz0Var8 = bz0Var12;
                                        objM6051Q22 = new nx4(y73Var24, bz0Var8, m83Var14, ef5Var62, ef5Var63, c98Var3, zo1Var3, w73Var40, y73Var25, ef5Var64, ef5Var65, y73Var26);
                                        m83Var10 = m83Var14;
                                        ef5Var50 = ef5Var62;
                                        ef5Var51 = ef5Var63;
                                        c98Var2 = c98Var3;
                                        k93Var8.m6083l0(objM6051Q22);
                                        k93Var8.m6090p(false);
                                        w73Var30 = (w73) objM6051Q22;
                                    }
                                    C0769up c0769up5 = c0769up2;
                                    c98 c98Var4 = c98Var2;
                                    bz0 bz0Var13 = bz0Var8;
                                    j59.m5512f(strM2880a5, ae2Var2, 17.0f, 25.0f, w73Var30, true, k93Var8, 200064, 0);
                                    w73 w73Var41 = w73Var113;
                                    if (w73Var41 == null) {
                                        k93Var8.m6065c0(2103899079);
                                        z16 = false;
                                        k93Var8.m6090p(false);
                                    } else {
                                        tc5.m10179v(k93Var8, 2103899080, lb5Var, 16.0f, k93Var8);
                                        boolean zM5515i = j59.m5515i(bz0Var13, m83Var10, ef5Var50, ef5Var51);
                                        boolean zM6070f25 = k93Var8.m6070f(ef5Var50) | k93Var8.m6070f(m83Var10) | k93Var8.m6070f(ef5Var51) | k93Var8.m6070f(bz0Var13) | k93Var8.m6070f(c98Var4) | k93Var8.m6070f(w73Var41);
                                        Object objM6051Q23 = k93Var8.m6051Q();
                                        if (zM6070f25 || objM6051Q23 == c0769up5) {
                                            objM6051Q23 = new vp1(c98Var4, w73Var41, bz0Var13, m83Var10, ef5Var50, ef5Var51);
                                            k93Var8.m6083l0(objM6051Q23);
                                        }
                                        z16 = false;
                                        j59.m5521o(0, (w73) objM6051Q23, k93Var8, zM5515i);
                                        k93Var8.m6090p(false);
                                    }
                                    qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ni0.m7531R(ov6.m8180h(lb5Var, 20.0f, k93Var8, lb5Var, 1.0f), 6.0f, 0.0f, 2), 1.0f), j, nk3Var), k93Var8, 6);
                                    String str16 = str11;
                                    if (str16 == null) {
                                        k93Var8.m6065c0(2104369349);
                                        k93Var8.m6090p(z16);
                                    } else {
                                        k93Var8.m6065c0(2104369350);
                                        k93 k93Var10 = k93Var8;
                                        pw8.m8565b(str16, ni0.m7530Q(lb5Var, 6.0f, 8.0f), jo7.m5801h(4293964466L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var10, 25008, 0, 261992);
                                        k93Var8 = k93Var10;
                                        k93Var8.m6090p(false);
                                        lb5Var = lb5Var;
                                    }
                                    ob5 ob5VarM7531R2 = ni0.m7531R(ov6.m8180h(lb5Var, 8.0f, k93Var8, lb5Var, 1.0f), 6.0f, 0.0f, 2);
                                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var8, 48);
                                    int iHashCode3 = Long.hashCode(k93Var8.f17470T);
                                    n16 n16VarM6082l3 = k93Var8.m6082l();
                                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var8, ob5VarM7531R2);
                                    k93Var8.m6071f0();
                                    if (k93Var8.f17469S) {
                                        k93Var8.m6080k(dc4Var3);
                                    } else {
                                        k93Var8.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var2, k93Var8, cu7VarM628a);
                                    tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l3);
                                    ml1.m7232t(iHashCode3, k93Var8, qh1Var, k93Var8);
                                    tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P3);
                                    boolean z25 = z15;
                                    if (z25) {
                                        k93Var8.m6065c0(1431932032);
                                        z17 = false;
                                        strM2880a3 = ec4.m2880a((dl8) tj8.f34081D.getValue(), new Object[0], k93Var8);
                                    } else {
                                        z17 = false;
                                        k93Var8.m6065c0(1431933628);
                                        strM2880a3 = ec4.m2880a((dl8) oj8.f25600C0.getValue(), new Object[0], k93Var8);
                                    }
                                    k93Var8.m6090p(z17);
                                    w73 w73Var42 = w73Var21;
                                    if (w73Var42 == null || z25) {
                                        w73Var42 = null;
                                    }
                                    j59.m5508b(strM2880a3, w73Var42, new if4(1.0f, true), k93Var8, 0, 0);
                                    String strM2880a6 = ec4.m2880a((dl8) gk8.f11377U.getValue(), new Object[0], k93Var8);
                                    w73 w73Var43 = w73Var22;
                                    if (w73Var43 == null || z25) {
                                        w73Var43 = null;
                                    }
                                    j59.m5508b(strM2880a6, w73Var43, null, k93Var8, 0, 4);
                                    k93Var8.m6090p(true);
                                    k93Var8.m6090p(true);
                                } else {
                                    k93Var4.m6056W();
                                }
                                return dc9.f5870a;
                            }
                        }, k93Var3), k93Var3, 48);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 100663296, 197040, 1576);
            if (((Boolean) ef5Var9.getValue()).booleanValue()) {
                k93Var.m6065c0(-1723648252);
                zM6070f3 = k93Var.m6070f(ef5Var9);
                objM6051Q3 = k93Var.m6051Q();
                if (zM6070f3) {
                    objM6051Q3 = new in8(ef5Var9, (byte) 9);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new in8(ef5Var9, (byte) 9);
                    k93Var.m6083l0(objM6051Q3);
                }
                w73 w73Var17 = (w73) objM6051Q3;
                boolean zM6070f19 = k93Var.m6070f(bz0Var);
                if (i7 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zM6070f4 = zM6070f19 | z9 | k93Var.m6070f(ef5Var8) | (i8 == 256) | k93Var.m6070f(ef5Var7) | k93Var.m6070f(y73Var6);
                objM6051Q4 = k93Var.m6051Q();
                if (zM6070f4) {
                    vp1 vp1Var2 = new vp1((Object) bz0Var, w73Var, y73Var, ef5Var8, ef5Var7, y73Var6, (byte) 11);
                    k93Var.m6083l0(vp1Var2);
                    objM6051Q4 = vp1Var2;
                } else {
                    vp1 vp1Var3 = new vp1((Object) bz0Var, w73Var, y73Var, ef5Var8, ef5Var7, y73Var6, (byte) 11);
                    k93Var.m6083l0(vp1Var3);
                    objM6051Q4 = vp1Var3;
                }
                w73 w73Var18 = (w73) objM6051Q4;
                zM6070f5 = k93Var.m6070f(ef5Var8);
                objM6051Q5 = k93Var.m6051Q();
                if (zM6070f5) {
                    objM6051Q5 = new h19(ef5Var8, (byte) 4);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    objM6051Q5 = new h19(ef5Var8, (byte) 4);
                    k93Var.m6083l0(objM6051Q5);
                }
                y73 y73Var10 = (y73) objM6051Q5;
                zM6070f6 = k93Var.m6070f(ef5Var7);
                objM6051Q6 = k93Var.m6051Q();
                if (zM6070f6) {
                    objM6051Q6 = new h19(ef5Var7, (byte) 5);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    objM6051Q6 = new h19(ef5Var7, (byte) 5);
                    k93Var.m6083l0(objM6051Q6);
                }
                du4.m2547g(j39Var, w73Var17, w73Var18, y73Var10, (y73) objM6051Q6, null, null, k93Var, j39.f15649n | (i9 & 14), 96);
                k93Var2 = k93Var;
                z8 = false;
                k93Var2.m6090p(false);
            } else {
                k93Var2 = k93Var;
                z8 = false;
                k93Var2.m6065c0(-1723336888);
                k93Var2.m6090p(false);
            }
            m83Var2 = m83Var;
            if (m83Var2 == null) {
                k93Var2.m6065c0(-1723302913);
                k93Var2.m6090p(z8);
            } else {
                k93Var2.m6065c0(-1579611070);
                ml1.m7231s((i10 >> 9) & 14, m83Var2, k93Var2, z8);
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final m83 m83Var5 = m83Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: a59
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    int iM4828F3 = i15.m4828F(i3);
                    j59.m5513g(j39Var, w73Var, y73Var, w73Var2, w73Var3, y73Var2, w73Var4, w73Var5, y73Var3, y73Var4, y73Var5, z, w73Var6, z2, str, z3, z4, str2, t69Var, w73Var7, w73Var8, str3, w73Var9, m83Var5, (k93) obj, iM4828F, iM4828F2, iM4828F3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m5514h(m83 m83Var, ef5 ef5Var, ef5 ef5Var2) {
        return (((Boolean) ef5Var.getValue()).booleanValue() || m83Var != null || ((Boolean) ef5Var2.getValue()).booleanValue()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m5515i(bz0 bz0Var, m83 m83Var, ef5 ef5Var, ef5 ef5Var2) {
        return m5514h(m83Var, ef5Var, ef5Var2) && !bz0Var.m1382b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: j */
    public static final Object m5516j(c98 c98Var, zo1 zo1Var, bz0 bz0Var, ef5 ef5Var, w73 w73Var, y73 y73Var, ef5 ef5Var2, ef5 ef5Var3, y73 y73Var2, nn1 nn1Var) throws Throwable {
        e59 e59Var;
        ef5 ef5Var4;
        w73 w73Var2;
        y73 y73Var3;
        ef5 ef5Var5;
        bz0 bz0Var2;
        ef5 ef5Var6;
        c98 c98Var2;
        y73 y73Var4;
        zo1 zo1Var2;
        ef5 ef5Var7;
        if (nn1Var instanceof e59) {
            e59Var = (e59) nn1Var;
            int i = e59Var.f7174v;
            if ((i & Integer.MIN_VALUE) != 0) {
                e59Var.f7174v = i - Integer.MIN_VALUE;
            } else {
                e59Var = new e59(nn1Var);
            }
        } else {
            e59Var = new e59(nn1Var);
        }
        Object obj = e59Var.f7173u;
        int i2 = e59Var.f7174v;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                ef5Var.setValue(Boolean.TRUE);
                e59Var.f7164l = c98Var;
                e59Var.f7165m = zo1Var;
                e59Var.f7166n = bz0Var;
                e59Var.f7167o = ef5Var;
                w73Var2 = w73Var;
                e59Var.f7168p = w73Var2;
                y73Var3 = y73Var;
                e59Var.f7169q = y73Var3;
                e59Var.f7170r = ef5Var2;
                e59Var.f7171s = ef5Var3;
                e59Var.f7172t = y73Var2;
                e59Var.f7174v = 1;
                if (c98Var.m1636d(e59Var) != ap1Var) {
                    ef5Var4 = ef5Var;
                    ef5Var5 = ef5Var3;
                    bz0Var2 = bz0Var;
                    ef5Var6 = ef5Var2;
                    c98Var2 = c98Var;
                    y73Var4 = y73Var2;
                    zo1Var2 = zo1Var;
                }
                return ap1Var;
            }
            if (i2 == 1) {
                y73Var4 = e59Var.f7172t;
                ef5Var5 = e59Var.f7171s;
                ef5Var6 = e59Var.f7170r;
                y73 y73Var5 = e59Var.f7169q;
                w73 w73Var3 = e59Var.f7168p;
                ef5Var4 = e59Var.f7167o;
                bz0Var2 = e59Var.f7166n;
                zo1Var2 = e59Var.f7165m;
                c98Var2 = e59Var.f7164l;
                try {
                    yy4.m12769w(obj);
                    y73Var3 = y73Var5;
                    w73Var2 = w73Var3;
                } catch (Throwable th) {
                    th = th;
                    ef5Var4.setValue(Boolean.FALSE);
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5Var7 = e59Var.f7167o;
                yy4.m12769w(obj);
            }
            ef5Var4 = ef5Var7;
            ef5Var4.setValue(Boolean.FALSE);
            return dc9Var;
            if (!c98Var2.m1637e()) {
                p34 p34Var = (p34) zo1Var2.mo672f().mo89O(ko3.f18367w);
                ff1 ff1Var = new ff1(true);
                ff1Var.m885Z(p34Var);
                ef5 ef5Var8 = ef5Var5;
                ef5 ef5Var9 = ef5Var6;
                w73 w73Var4 = w73Var2;
                y73 y73Var6 = y73Var3;
                vp1 vp1Var = new vp1((Object) ff1Var, w73Var4, y73Var6, ef5Var9, ef5Var8, y73Var4, (byte) 9);
                bz0Var2.getClass();
                if (bz0Var2.m1383c(false, vp1Var)) {
                    e59Var.f7164l = null;
                    e59Var.f7165m = null;
                    e59Var.f7166n = null;
                    e59Var.f7167o = ef5Var4;
                    e59Var.f7168p = null;
                    e59Var.f7169q = null;
                    e59Var.f7170r = null;
                    e59Var.f7171s = null;
                    e59Var.f7172t = null;
                    e59Var.f7174v = 2;
                    if (ff1Var.m866C(e59Var) != ap1Var) {
                        ef5Var7 = ef5Var4;
                        ef5Var4 = ef5Var7;
                    }
                    return ap1Var;
                }
                ff1Var.mo895i(null);
            }
            ef5Var4.setValue(Boolean.FALSE);
            return dc9Var;
        } catch (Throwable th2) {
            th = th2;
            ef5Var4 = ef5Var;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m5517k(w73 w73Var, y73 y73Var, ef5 ef5Var, ef5 ef5Var2, y73 y73Var2) {
        w73Var.mo240b();
        if (!((Set) ef5Var.getValue()).isEmpty()) {
            y73Var.mo37c((Set) ef5Var.getValue());
        }
        n59 n59Var = (n59) ef5Var2.getValue();
        if (n59Var != null) {
            j39 j39Var = n59Var.f23303a;
            List list = n59Var.f23304b;
            t07 t07Var = n59Var.f23305c;
            int i = n59.f23302e;
            t07Var.getClass();
            y73Var.getClass();
            y73Var2.mo37c(new n59(j39Var, list, t07Var, y73Var));
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m5518l(ef5 ef5Var, boolean z) {
        ef5Var.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[Catch: Exception -> 0x0068, CancellationException -> 0x0079, all -> 0x007b, TryCatch #3 {CancellationException -> 0x0079, Exception -> 0x0068, blocks: (B:12:0x0029, B:23:0x004f, B:26:0x0055, B:27:0x0061, B:17:0x0036, B:19:0x003e), top: B:37:0x001f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[Catch: Exception -> 0x0068, CancellationException -> 0x0079, all -> 0x007b, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0079, Exception -> 0x0068, blocks: (B:12:0x0029, B:23:0x004f, B:26:0x0055, B:27:0x0061, B:17:0x0036, B:19:0x003e), top: B:37:0x001f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public static final Object m5519m(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, pn1 pn1Var) {
        h59 h59Var;
        Boolean bool;
        if (pn1Var instanceof h59) {
            h59Var = (h59) pn1Var;
            int i = h59Var.f12220p;
            if ((i & Integer.MIN_VALUE) != 0) {
                h59Var.f12220p = i - Integer.MIN_VALUE;
            } else {
                h59Var = new h59(pn1Var);
            }
        } else {
            h59Var = new h59(pn1Var);
        }
        Object objMo37c = h59Var.f12219o;
        int i2 = h59Var.f12220p;
        try {
            try {
                if (i2 == 0) {
                    yy4.m12769w(objMo37c);
                    y73 y73Var = (y73) ef5Var.getValue();
                    if (y73Var != null) {
                        h59Var.f12216l = ef5Var2;
                        h59Var.f12217m = ef5Var3;
                        h59Var.f12218n = ef5Var4;
                        h59Var.f12220p = 1;
                        objMo37c = y73Var.mo37c(h59Var);
                        ap1 ap1Var = ap1.f1423i;
                        if (objMo37c == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        bool = null;
                    }
                    if (bool == null) {
                        ef5Var2.setValue(jd4.m5641b(mc4.f21824p1, new Object[0]));
                    } else {
                        ef5Var3.setValue(bool);
                        ef5Var2.setValue(null);
                    }
                    m5518l(ef5Var4, false);
                    return dc9.f5870a;
                }
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5Var4 = h59Var.f12218n;
                ef5Var3 = h59Var.f12217m;
                ef5Var2 = h59Var.f12216l;
                yy4.m12769w(objMo37c);
                bool = (Boolean) objMo37c;
                if (bool == null) {
                    ef5Var2.setValue(jd4.m5641b(mc4.f21824p1, new Object[0]));
                } else {
                    ef5Var3.setValue(bool);
                    ef5Var2.setValue(null);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                ef5Var2.setValue(jd4.m5641b(mc4.f21824p1, new Object[0]));
            }
            m5518l(ef5Var4, false);
            return dc9.f5870a;
        } catch (Throwable th) {
            m5518l(ef5Var4, false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m5520n(bz0 bz0Var, m83 m83Var, ef5 ef5Var, ef5 ef5Var2, w73 w73Var, y73 y73Var, ef5 ef5Var3, ef5 ef5Var4, y73 y73Var2, w73 w73Var2) {
        if (m5515i(bz0Var, m83Var, ef5Var, ef5Var2)) {
            bz0Var.m1383c(true, new vp1(w73Var2, w73Var, y73Var, ef5Var3, ef5Var4, y73Var2));
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m5521o(int i, w73 w73Var, k93 k93Var, boolean z) {
        k93 k93Var2;
        k93Var.m6067d0(693392730);
        int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 6.0f, 0.0f, 2), 56.0f, 0.0f, 2), ot7.m8136b(16.0f)), f15755e, e65.f7205r), z, null, new tr7(0), w73Var, 10), 18.0f, 10.0f);
            byte b = 3;
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2(b)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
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
            pr3 pr3VarM7059t = m15.m7059t();
            long j = bc1.f2451e;
            lq3.m6935a(pr3VarM7059t, null, ob8.m7970n(lb5Var, 20.0f), j, k93Var, 3504, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2(b)), fv7.f10117v, k93Var, 6);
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
            pw8.m8565b(ec4.m2880a((dl8) gj8.f11254b.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            pw8.m8565b(ec4.m2880a((dl8) gk8.f11385a0.getValue(), new Object[0], k93Var), null, f15753c, qu4.m8959o(10), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(14), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            lq3.m6935a(C0823w5.m11383t(), null, ob8.m7970n(lb5Var, 20.0f), j, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ap0(z, w73Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m5522p(String str, bh1 bh1Var, k93 k93Var, int i) {
        bh1 bh1Var2;
        Object obj;
        ef5 ef5Var;
        Object cu2Var;
        ef5 ef5Var2;
        ef5 ef5Var3;
        lb5 lb5Var;
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1156081647);
        int i3 = i | (k93Var2.m6070f(str) ? 4 : 2);
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q);
            }
            ef5 ef5Var4 = (ef5) objM6051Q;
            boolean z2 = i4 == 4;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var5 = (ef5) objM6051Q2;
            Object objM6051Q3 = k93Var2.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = i15.m4847q(new ib8(0L));
                k93Var2.m6083l0(objM6051Q3);
            }
            ef5 ef5Var6 = (ef5) objM6051Q3;
            boolean z3 = i4 == 4;
            Object objM6051Q4 = k93Var2.m6051Q();
            if (z3 || objM6051Q4 == c0769up) {
                objM6051Q4 = i15.m4847q(wn2.f38991i);
                k93Var2.m6083l0(objM6051Q4);
            }
            ef5 ef5Var7 = (ef5) objM6051Q4;
            boolean z4 = i4 == 4;
            Object objM6051Q5 = k93Var2.m6051Q();
            if (z4 || objM6051Q5 == c0769up) {
                objM6051Q5 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q5);
            }
            ef5 ef5Var8 = (ef5) objM6051Q5;
            boolean z5 = i4 == 4;
            Object objM6051Q6 = k93Var2.m6051Q();
            if (z5 || objM6051Q6 == c0769up) {
                objM6051Q6 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q6);
            }
            ef5 ef5Var9 = (ef5) objM6051Q6;
            e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
            boolean zM6070f = k93Var2.m6070f((Context) k93Var2.m6078j(AbstractC0097ck.f4513b)) | (i4 == 4);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q7 == c0769up) {
                nl8.m7654p0(str);
                k93Var2.m6083l0(str);
                obj = str;
            } else {
                obj = objM6051Q7;
            }
            lx5 lx5Var = (lx5) ef5Var4.getValue();
            ib8 ib8Var = (ib8) ef5Var6.getValue();
            long j = ib8Var.f14199a;
            Object[] objArr = {str, lx5Var, ib8Var, e42Var, ce4Var};
            boolean zM6070f2 = k93Var2.m6070f(ef5Var4) | k93Var2.m6070f(ef5Var5) | k93Var2.m6070f(e42Var) | k93Var2.m6066d(ce4Var.ordinal()) | k93Var2.m6070f(ef5Var7) | k93Var2.m6070f(ef5Var8);
            Object objM6051Q8 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q8 == c0769up) {
                ef5Var = ef5Var7;
                ef5Var2 = ef5Var5;
                cu2Var = new cu2(e42Var, ce4Var, ef5Var4, ef5Var6, ef5Var2, ef5Var, ef5Var8, null);
                ef5Var3 = ef5Var4;
                k93Var2.m6083l0(cu2Var);
            } else {
                ef5Var3 = ef5Var4;
                ef5Var2 = ef5Var5;
                ef5Var = ef5Var7;
                cu2Var = objM6051Q8;
            }
            ni0.m7562n(objArr, (m83) cu2Var, k93Var2);
            boolean zM6070f3 = k93Var2.m6070f((bc1) ef5Var2.getValue());
            Object objM6051Q9 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q9 == c0769up) {
                bc1 bc1Var = (bc1) ef5Var2.getValue();
                objM6051Q9 = zl5.m13005E(new pe8(bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4281677109L), 4539628425417903309L, 1.15f, 0.43f, 0.35f), new pe8(jo7.m5801h(4285558896L), -4806241520436652278L, 0.55f, 0.35f, 0.55f), new pe8(jo7.m5801h(4285558896L), 4577458660575532810L, 0.55f, 0.35f, 0.55f));
                k93Var2.m6083l0(objM6051Q9);
            }
            List list = (List) objM6051Q9;
            byte b = 6;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(!((List) ef5Var.getValue()).isEmpty() ? 1.0f : 0.0f, x11.m11780Q(350, 0, null, 6), "track_sheet_prepared_cover", k93Var2, 3120, 20);
            k93Var2 = k93Var;
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(((Boolean) ef5Var9.getValue()).booleanValue() ? 0.3f : 0.0f, x11.m11780Q(350, 0, null, 6), "track_sheet_cover", k93Var2, 3120, 20);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
            Object objM6051Q10 = k93Var2.m6051Q();
            if (objM6051Q10 == c0769up) {
                objM6051Q10 = new h19(ef5Var6, b);
                k93Var2.m6083l0(objM6051Q10);
            }
            ob5 ob5VarM2814h = e72.m2814h(mr9.m7311u(ob5VarM7962f, (y73) objM6051Q10), ot7.m8137c(32.0f, 32.0f, 12));
            List list2 = (List) ef5Var.getValue();
            float fFloatValue = ((Number) jg8VarM8873b.getValue()).floatValue();
            ob5VarM2814h.getClass();
            list.getClass();
            list2.getClass();
            ob5 ob5VarM6765r = ld0.m6765r(ob5VarM2814h, new z31(f15752b, list, list2, fFloatValue));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM6765r);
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
            if (nl8.m7654p0(str)) {
                lb5Var = lb5Var2;
                i2 = 0;
                k93Var2.m6065c0(-2069317417);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-2070091332);
                ob5 ob5VarM2813g = e72.m2813g(jo7.m5819z(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 310.0f), 0.2f, 1.0f, true), 34.0f, 34.0f, null);
                boolean zM6070f4 = k93Var2.m6070f(jg8VarM8873b2);
                Object objM6051Q11 = k93Var2.m6051Q();
                if (zM6070f4 || objM6051Q11 == c0769up) {
                    objM6051Q11 = new dx6(jg8VarM8873b2, (byte) 7);
                    k93Var2.m6083l0(objM6051Q11);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM2813g, (y73) objM6051Q11);
                boolean zM6070f5 = k93Var2.m6070f(ef5Var9) | k93Var2.m6070f(ef5Var3);
                Object objM6051Q12 = k93Var2.m6051Q();
                if (zM6070f5 || objM6051Q12 == c0769up) {
                    objM6051Q12 = new p50(ef5Var9, ef5Var3, b);
                    k93Var2.m6083l0(objM6051Q12);
                }
                y73 y73Var = (y73) objM6051Q12;
                boolean zM6070f6 = k93Var2.m6070f(ef5Var9);
                Object objM6051Q13 = k93Var2.m6051Q();
                if (zM6070f6 || objM6051Q13 == c0769up) {
                    objM6051Q13 = new h19(ef5Var9, (byte) 3);
                    k93Var2.m6083l0(objM6051Q13);
                }
                i2 = 0;
                lb5Var = lb5Var2;
                l14.m6457d(obj, null, ob5VarM12788B, y73Var, (y73) objM6051Q13, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12582960, 0, 8008);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            qz0.m9034a(C0863x8.m11969p(uz0.f36301a.mo10593a(lb5Var), bc1.m1005c(0.4f, bc1.f2448b), e65.f7205r), k93Var2, i2);
            bh1Var2 = bh1Var;
            ml1.m7230r(6, bh1Var2, k93Var2, true);
        } else {
            bh1Var2 = bh1Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qa0(str, bh1Var2, i, (byte) 3);
        }
    }
}
