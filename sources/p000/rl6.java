package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rl6 {

    /* JADX INFO: renamed from: a */
    public static final long f30704a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f30705b = bc1.m1005c(0.07f, bc1.f2451e);

    /* JADX INFO: renamed from: c */
    public static final long f30706c = jo7.m5801h(4286019447L);

    /* JADX INFO: renamed from: a */
    public static final void m9317a(String str, pr3 pr3Var, w73 w73Var, boolean z, k93 k93Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1816418711);
        int i4 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(pr3Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (k93Var2.m6072g(z2) ? 2048 : 1024);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z4 = i5 != 0 ? false : z2;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 49.0f);
            boolean z5 = w73Var != null;
            tr7 tr7Var = new tr7(0);
            boolean z6 = (i3 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            if (z6 || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0346jb(w73Var, (byte) 23);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7964h, 0.0f, z5, null, tr7Var, (w73) objM6051Q, 5);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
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
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            long j = w73Var != null ? bc1.f2451e : f30706c;
            lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 20.0f), j, k93Var2, ((i3 >> 3) & 14) | 432, 0);
            pw8.m8565b(str, tc5.m10165h(lb5Var, 12.0f, k93Var2, 1.0f, true), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i3 & 14) | 24576, 24960, 241512);
            k93Var2 = k93Var;
            if (z4) {
                k93Var2.m6065c0(1198919295);
                la7.m6675a(ob8.m7970n(lb5Var, 16.0f), bc1.f2451e, 1.5f, 0L, 0, 0.0f, k93Var, 438, 56);
                k93Var2 = k93Var;
            } else {
                k93Var2.m6065c0(-1488121027);
            }
            k93Var2.m6090p(false);
            k93Var2.m6090p(true);
            z3 = z4;
        } else {
            k93Var2.m6056W();
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ol6(str, pr3Var, w73Var, z3, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9318b(final jk4 jk4Var, final bc1 bc1Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final boolean z, final boolean z2, final String str, final w73 w73Var7, final w73 w73Var8, final w73 w73Var9, final boolean z3, final String str2, final w73 w73Var10, final boolean z4, k93 k93Var, final int i, final int i2) {
        int i3;
        w73 w73Var11;
        int i4;
        w73 w73Var12;
        jk4Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(771178079);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(jk4Var) : k93Var.m6074h(jk4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(bc1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            w73Var11 = w73Var2;
            i3 |= k93Var.m6074h(w73Var11) ? 2048 : 1024;
        } else {
            w73Var11 = w73Var2;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var.m6074h(w73Var5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6074h(w73Var6) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6072g(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6072g(z2) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6074h(w73Var7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            w73Var12 = w73Var8;
            i4 |= k93Var.m6074h(w73Var12) ? 256 : 128;
        } else {
            w73Var12 = w73Var8;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(w73Var9) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= k93Var.m6072g(z3) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= k93Var.m6070f(str2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= k93Var.m6074h(w73Var10) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= k93Var.m6072g(z4) ? 8388608 : 4194304;
        }
        if (k93Var.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean z5 = (i5 & 112) == 32;
            Object objM6051Q = k93Var.m6051Q();
            if (z5 || objM6051Q == ti1.f33974a) {
                objM6051Q = zl5.m13004D(new pe8(bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4284032042L), 4551157642388653998L, 0.98f, 0.72f, 0.26f));
                k93Var.m6083l0(objM6051Q);
            }
            final List list = (List) objM6051Q;
            final gk4 gk4Var = jk4Var.f16366p;
            final w73 w73Var13 = w73Var11;
            final w73 w73Var14 = w73Var12;
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), f30704a, 0L, bc1.m1005c(0.78f, bc1.f2448b), null, new ff6((byte) 6), null, e72.m2831y(-1276946317, new n83() { // from class: pl6
                /* JADX WARN: Code duplicated, block: B:100:0x062e  */
                /* JADX WARN: Code duplicated, block: B:118:0x072e  */
                /* JADX WARN: Code duplicated, block: B:120:0x0746  */
                /* JADX WARN: Code duplicated, block: B:122:0x074c  */
                /* JADX WARN: Code duplicated, block: B:124:0x077e A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:125:0x0780  */
                /* JADX WARN: Code duplicated, block: B:129:0x07a2  */
                /* JADX WARN: Code duplicated, block: B:133:0x07b3  */
                /* JADX WARN: Code duplicated, block: B:135:0x07cf  */
                /* JADX WARN: Code duplicated, block: B:136:0x07dc  */
                /* JADX WARN: Code duplicated, block: B:138:0x07f6 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:139:0x07f8  */
                /* JADX WARN: Code duplicated, block: B:142:0x0815  */
                /* JADX WARN: Code duplicated, block: B:145:0x0823  */
                /* JADX WARN: Code duplicated, block: B:147:0x083b  */
                /* JADX WARN: Code duplicated, block: B:150:0x0911  */
                /* JADX WARN: Code duplicated, block: B:152:0x0915  */
                /* JADX WARN: Code duplicated, block: B:153:0x0922  */
                /* JADX WARN: Code duplicated, block: B:155:0x093c A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:156:0x093e  */
                /* JADX WARN: Code duplicated, block: B:159:0x0958  */
                /* JADX WARN: Code duplicated, block: B:162:0x0965  */
                /* JADX WARN: Code duplicated, block: B:164:0x0981  */
                /* JADX WARN: Code duplicated, block: B:166:0x098d  */
                /* JADX WARN: Code duplicated, block: B:168:0x09a7 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:169:0x09a9  */
                /* JADX WARN: Code duplicated, block: B:173:0x09c9  */
                /* JADX WARN: Code duplicated, block: B:87:0x059f  */
                /* JADX WARN: Code duplicated, block: B:89:0x05bb  */
                /* JADX WARN: Code duplicated, block: B:90:0x05d0  */
                /* JADX WARN: Code duplicated, block: B:92:0x05f0 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:94:0x05f5  */
                /* JADX WARN: Code duplicated, block: B:97:0x0616  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v33 */
                /* JADX WARN: Type inference failed for: r0v9 */
                /* JADX WARN: Type inference failed for: r14v30 */
                /* JADX WARN: Type inference failed for: r14v31 */
                /* JADX WARN: Type inference failed for: r14v32 */
                /* JADX WARN: Type inference failed for: r14v33 */
                /* JADX WARN: Type inference failed for: r3v37 */
                /* JADX WARN: Type inference failed for: r3v54 */
                /* JADX WARN: Type inference failed for: r3v71 */
                /* JADX WARN: Type inference failed for: r3v73 */
                /* JADX WARN: Type inference failed for: r3v74 */
                /* JADX WARN: Type inference failed for: r3v75 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    jk4 jk4Var2;
                    nk3 nk3Var;
                    int i6;
                    w73 w73Var15;
                    qh1 qh1Var;
                    k93 k93Var2;
                    String strM2880a;
                    w73 w73Var16;
                    lk4 lk4Var;
                    jk4 jk4Var3;
                    w73 w73Var17;
                    lk4 lk4Var2;
                    jk4 jk4Var4;
                    byte b;
                    pl6 pl6Var;
                    bz0 bz0Var;
                    w73 w73Var18;
                    Object obj4;
                    gk4 gk4Var2;
                    boolean z6;
                    float f;
                    k93 k93Var3;
                    gk4 gk4Var3;
                    String str3;
                    boolean z7;
                    k93 k93Var4;
                    k93 k93Var5;
                    int i7;
                    byte b2;
                    bz0 bz0Var2;
                    w73 w73Var19;
                    Object obj5;
                    lk4 lk4Var3;
                    lk4 lk4Var4;
                    lb5 lb5Var;
                    gk4 gk4Var4;
                    bz0 bz0Var3;
                    w73 w73Var20;
                    Object obj6;
                    lk4 lk4Var5;
                    lk4 lk4Var6;
                    int i8;
                    k93 k93Var6;
                    pl6 pl6Var2;
                    bz0 bz0Var4;
                    w73 w73Var21;
                    Object obj7;
                    int i9;
                    gk4 gk4Var5;
                    int i10;
                    w73 w73Var22;
                    int i11;
                    w73 w73Var23;
                    boolean zM6070f;
                    Object objM6051Q2;
                    boolean z8;
                    pr3 pr3VarM8125e;
                    boolean z9;
                    boolean zM6070f2;
                    Object objM6051Q3;
                    boolean z10;
                    w73 w73Var24;
                    w73 w73Var25;
                    boolean zM6070f3;
                    Object objM6051Q4;
                    boolean z11;
                    w73 w73Var26;
                    w73 w73Var27;
                    boolean zM6070f4;
                    Object objM6051Q5;
                    String strM2880a2;
                    pr3 pr3VarM5861i;
                    boolean z12;
                    k93 k93Var7;
                    w73 w73Var28;
                    boolean zM6070f5;
                    Object objM6051Q6;
                    w73 w73Var29;
                    boolean z13;
                    k93 k93Var8 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var8.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM7533T = ni0.m7533T(j15.m5470z(ld0.m6747Q(k15.m5965v(ob8.m7962f(lb5Var2, 1.0f), rl6.f30704a, list, null, 12), ld0.m6740H(k93Var8), false, 14)), 24.0f, 0.0f, 24.0f, 32.0f, 2);
                        C0890xz c0890xz = r00.f29642c;
                        kx0 kx0Var = fv7.f10117v;
                        xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var8, 0);
                        int iHashCode = Long.hashCode(k93Var8.f17470T);
                        n16 n16VarM6082l = k93Var8.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var8, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var8.m6071f0();
                        boolean z14 = k93Var8.f17469S;
                        w73 w73Var30 = te4.f33812a0;
                        if (z14) {
                            k93Var8.m6080k(w73Var30);
                        } else {
                            k93Var8.m6089o0();
                        }
                        qh1 qh1Var2 = fv7.f10075F;
                        tt4.m10372G(qh1Var2, k93Var8, xc1VarM11457a);
                        qh1 qh1Var3 = fv7.f10074E;
                        tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var4 = fv7.f10076G;
                        tt4.m10372G(qh1Var4, k93Var8, numValueOf);
                        tt4.m10369D(k93Var8);
                        qh1 qh1Var5 = fv7.f10073D;
                        tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P);
                        ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 24.0f, 0.0f, 24.0f, 5);
                        mx0 mx0Var = fv7.f10109n;
                        s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                        int iHashCode2 = Long.hashCode(k93Var8.f17470T);
                        n16 n16VarM6082l2 = k93Var8.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var8, ob5VarM7533T2);
                        k93Var8.m6071f0();
                        if (k93Var8.f17469S) {
                            k93Var8.m6080k(w73Var30);
                        } else {
                            k93Var8.m6089o0();
                        }
                        tt4.m10372G(qh1Var2, k93Var8, s15VarM9036c);
                        tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var8, qh1Var4, k93Var8);
                        tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P2);
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var2, 36.0f, 4.0f), ot7.m8136b(2.0f));
                        long j = bc1.f2451e;
                        long jM1005c = bc1.m1005c(0.5f, j);
                        nk3 nk3Var2 = e65.f7205r;
                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var2), k93Var8, 0);
                        k93Var8.m6090p(true);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 52.0f);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var8, 54);
                        int iHashCode3 = Long.hashCode(k93Var8.f17470T);
                        n16 n16VarM6082l3 = k93Var8.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var8, ob5VarM7964h);
                        k93Var8.m6071f0();
                        if (k93Var8.f17469S) {
                            k93Var8.m6080k(w73Var30);
                        } else {
                            k93Var8.m6089o0();
                        }
                        tt4.m10372G(qh1Var2, k93Var8, cu7VarM628a);
                        tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var8, qh1Var4, k93Var8);
                        tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P3);
                        jk4 jk4Var5 = jk4Var;
                        String str4 = jk4Var5.f16353c;
                        lk4 lk4Var7 = jk4Var5.f16365o;
                        pw8.m8565b(str4, new if4(1.0f, true), j, qu4.m8959o(18), null, null, cp4.m1996C(k93Var8), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var8, 24960, 24960, 241512);
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 52.0f), ot7.m8136b(12.0f)), jo7.m5801h(4280558628L), nk3Var2);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                        int iHashCode4 = Long.hashCode(k93Var8.f17470T);
                        n16 n16VarM6082l4 = k93Var8.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var8, ob5VarM11969p);
                        k93Var8.m6071f0();
                        if (k93Var8.f17469S) {
                            k93Var8.m6080k(w73Var30);
                        } else {
                            k93Var8.m6089o0();
                        }
                        tt4.m10372G(qh1Var2, k93Var8, s15VarM9036c2);
                        tt4.m10372G(qh1Var3, k93Var8, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var8, qh1Var4, k93Var8);
                        tt4.m10372G(qh1Var5, k93Var8, ob5VarM11941P4);
                        lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var2, 24.0f), rl6.f30706c, k93Var8, 3504, 0);
                        k93 k93Var9 = k93Var8;
                        if (nl8.m7654p0(jk4Var5.f16352b)) {
                            jk4Var2 = jk4Var5;
                            nk3Var = nk3Var2;
                            i6 = 0;
                            w73Var15 = w73Var30;
                            qh1Var = qh1Var4;
                            k93Var9.m6065c0(141398959);
                            k93Var9.m6090p(false);
                            k93Var2 = k93Var9;
                        } else {
                            k93Var9.m6065c0(141106133);
                            i6 = 0;
                            jk4Var2 = jk4Var5;
                            w73Var15 = w73Var30;
                            nk3Var = nk3Var2;
                            qh1Var = qh1Var4;
                            l14.m6457d(jk4Var5.f16352b, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var9, 12583344, 0, 8056);
                            k93 k93Var10 = k93Var9;
                            k93Var10.m6090p(false);
                            k93Var2 = k93Var10;
                        }
                        xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, true, true, lb5Var2, 20.0f));
                        qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 1.0f), rl6.f30705b, nk3Var), k93Var2, 6);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var2, 8.0f));
                        if (z) {
                            k93Var2.m6065c0(-660823744);
                            strM2880a = ec4.m2880a((dl8) gk8.f11434z.getValue(), new Object[i6], k93Var2);
                        } else {
                            k93Var2.m6065c0(-660821808);
                            strM2880a = ec4.m2880a((dl8) tj8.f34130d0.getValue(), new Object[i6], k93Var2);
                        }
                        k93Var2.m6090p(i6);
                        pr3 pr3VarM2463E = ds7.m2463E();
                        w73 w73Var31 = w73Var6;
                        bz0 bz0Var5 = bz0VarM5341K;
                        w73 w73Var32 = w73Var;
                        Object obj8 = ti1.f33974a;
                        w73 w73Var33 = null;
                        if (w73Var31 == null) {
                            k93Var2.m6065c0(989453247);
                            k93Var2.m6090p(i6);
                            w73Var16 = null;
                        } else {
                            k93Var2.m6065c0(989453248);
                            boolean zM6070f6 = k93Var2.m6070f(bz0Var5) | k93Var2.m6070f(w73Var32) | k93Var2.m6070f(w73Var31);
                            Object objM6051Q7 = k93Var2.m6051Q();
                            if (zM6070f6 || objM6051Q7 == obj8) {
                                objM6051Q7 = new C0274hb(w73Var31, bz0Var5, w73Var32, (byte) 9);
                                k93Var2.m6083l0(objM6051Q7);
                            }
                            k93Var2.m6090p(i6);
                            w73Var16 = (w73) objM6051Q7;
                        }
                        rl6.m9317a(strM2880a, pr3VarM2463E, w73Var16, false, k93Var2, 0, 8);
                        gk4 gk4Var6 = gk4Var;
                        boolean z15 = gk4Var6.f11325c;
                        if (z15) {
                            lk4Var = lk4Var7;
                            jk4Var3 = jk4Var2;
                        } else {
                            lk4Var = lk4Var7;
                            if (lk4Var == lk4.f19990k) {
                                jk4Var3 = jk4Var2;
                                if (z14.m12812k(jk4Var3.f16351a, "lane_likes")) {
                                }
                                if (gk4Var3.f11326d) {
                                    k93Var5.m6065c0(990702827);
                                    String strM2880a3 = ec4.m2880a((dl8) xj8.f40483s.getValue(), new Object[i7], k93Var5);
                                    pr3 pr3VarM58l = a25.m58l();
                                    w73Var28 = w73Var3;
                                    if (w73Var28 == null) {
                                        k93Var5.m6065c0(990874783);
                                        k93Var5.m6090p(i7);
                                        b2 = b;
                                        z13 = i7;
                                        w73Var29 = null;
                                        bz0Var2 = bz0Var;
                                        w73Var19 = w73Var18;
                                        obj5 = obj4;
                                    } else {
                                        k93Var5.m6065c0(990874784);
                                        bz0Var2 = bz0Var;
                                        w73Var19 = w73Var18;
                                        zM6070f5 = k93Var5.m6070f(bz0Var2) | k93Var5.m6070f(w73Var19) | k93Var5.m6070f(w73Var28);
                                        objM6051Q6 = k93Var5.m6051Q();
                                        obj5 = obj4;
                                        if (!zM6070f5 || objM6051Q6 == obj5) {
                                            b2 = b;
                                            objM6051Q6 = new C0274hb(w73Var28, bz0Var2, w73Var19, b2);
                                            k93Var5.m6083l0(objM6051Q6);
                                        } else {
                                            b2 = b;
                                        }
                                        w73Var29 = (w73) objM6051Q6;
                                        z13 = 0;
                                        k93Var5.m6090p(false);
                                    }
                                    rl6.m9317a(strM2880a3, pr3VarM58l, w73Var29, false, k93Var5, 0, 8);
                                    k93Var5.m6090p(z13);
                                } else {
                                    b2 = b;
                                    bz0Var2 = bz0Var;
                                    w73Var19 = w73Var18;
                                    obj5 = obj4;
                                    k93Var5.m6065c0(990931545);
                                    k93Var5.m6090p(i7);
                                }
                                lk4Var3 = lk4.f19989j;
                                lk4Var4 = lk4Var2;
                                if (lk4Var4 == lk4Var3 || !gk4Var3.f11329g) {
                                    lb5Var = lb5Var2;
                                    gk4Var4 = gk4Var3;
                                    bz0Var3 = bz0Var2;
                                    w73Var20 = w73Var19;
                                    obj6 = obj5;
                                    lk4Var5 = lk4Var3;
                                    lk4Var6 = lk4Var4;
                                    i8 = 0;
                                    k93Var5.m6065c0(991865017);
                                    k93Var5.m6090p(false);
                                    k93Var6 = k93Var5;
                                } else {
                                    k93Var5.m6065c0(991061621);
                                    if (z14.m12812k(jk4Var4.f16361k, "private")) {
                                        k93Var5.m6065c0(-660763277);
                                        strM2880a2 = ec4.m2880a((dl8) gk8.f11428w.getValue(), new Object[0], k93Var5);
                                        k93Var5.m6090p(false);
                                        pr3VarM5861i = kf2.m6239s();
                                    } else {
                                        k93Var5.m6065c0(-660761740);
                                        strM2880a2 = ec4.m2880a((dl8) gk8.f11426v.getValue(), new Object[0], k93Var5);
                                        k93Var5.m6090p(false);
                                        pr3VarM5861i = jt4.m5861i();
                                    }
                                    pr3 pr3Var = pr3VarM5861i;
                                    w73 w73Var34 = w73Var9;
                                    boolean z16 = z3;
                                    if (w73Var34 == null || z16 || bz0Var2.m1382b()) {
                                        w73Var34 = null;
                                    }
                                    rl6.m9317a(strM2880a2, pr3Var, w73Var34, z16, k93Var5, 0, 0);
                                    String str5 = str2;
                                    if (str5 != null) {
                                        k93Var5.m6065c0(991597828);
                                        lb5 lb5Var3 = lb5Var2;
                                        k93 k93Var11 = k93Var5;
                                        lb5Var = lb5Var3;
                                        lk4Var5 = lk4Var3;
                                        bz0Var3 = bz0Var2;
                                        w73Var20 = w73Var19;
                                        obj6 = obj5;
                                        gk4Var4 = gk4Var3;
                                        lk4Var6 = lk4Var4;
                                        pw8.m8565b(str5, ni0.m7533T(ob8.m7962f(lb5Var3, 1.0f), 32.0f, 0.0f, 0.0f, f, 6), jo7.m5801h(4294948277L), qu4.m8959o(b2), null, null, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var11, 25008, 48, 259944);
                                        k93 k93Var12 = k93Var11;
                                        z12 = false;
                                        k93Var12.m6090p(false);
                                        k93Var7 = k93Var12;
                                    } else {
                                        lb5Var = lb5Var2;
                                        gk4Var4 = gk4Var3;
                                        bz0Var3 = bz0Var2;
                                        w73Var20 = w73Var19;
                                        obj6 = obj5;
                                        lk4Var5 = lk4Var3;
                                        lk4Var6 = lk4Var4;
                                        z12 = false;
                                        k93Var5.m6065c0(991851129);
                                        k93Var5.m6090p(false);
                                        k93Var7 = k93Var5;
                                    }
                                    k93Var7.m6090p(z12);
                                    i8 = z12;
                                    k93Var6 = k93Var7;
                                }
                                if (lk4Var6 == lk4Var5) {
                                    pl6Var2 = this;
                                    w73Var27 = w73Var14;
                                    if (w73Var27 != null) {
                                        k93Var6.m6065c0(991963659);
                                        String strM2880a4 = ec4.m2880a((dl8) gk8.f11359L.getValue(), new Object[i8], k93Var6);
                                        pr3 pr3VarM11934I = C0863x8.m11934I();
                                        bz0Var4 = bz0Var3;
                                        w73Var21 = w73Var20;
                                        zM6070f4 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var27);
                                        objM6051Q5 = k93Var6.m6051Q();
                                        obj7 = obj6;
                                        if (zM6070f4 || objM6051Q5 == obj7) {
                                            objM6051Q5 = new C0274hb(w73Var27, bz0Var4, w73Var21, (byte) 12);
                                            k93Var6.m6083l0(objM6051Q5);
                                        }
                                        rl6.m9317a(strM2880a4, pr3VarM11934I, (w73) objM6051Q5, false, k93Var6, 0, 8);
                                        i9 = 0;
                                        k93Var6.m6090p(false);
                                    }
                                    gk4Var5 = gk4Var4;
                                    if (gk4Var5.f11327e) {
                                        k93Var6.m6065c0(992147768);
                                        String strM2880a5 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                                        pr3 pr3VarM2820n = e72.m2820n();
                                        w73Var25 = w73Var4;
                                        if (w73Var25 == null) {
                                            k93Var6.m6065c0(992294335);
                                            k93Var6.m6090p(i9);
                                            z11 = i9;
                                            w73Var26 = null;
                                        } else {
                                            k93Var6.m6065c0(992294336);
                                            zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                            objM6051Q4 = k93Var6.m6051Q();
                                            if (zM6070f3 || objM6051Q4 == obj7) {
                                                objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                                k93Var6.m6083l0(objM6051Q4);
                                            }
                                            z11 = 0;
                                            k93Var6.m6090p(false);
                                            w73Var26 = (w73) objM6051Q4;
                                        }
                                        rl6.m9317a(strM2880a5, pr3VarM2820n, w73Var26, false, k93Var6, 0, 8);
                                        k93Var6.m6090p(z11);
                                        i10 = z11;
                                    } else {
                                        boolean z17 = i9;
                                        k93Var6.m6065c0(992333241);
                                        k93Var6.m6090p(z17);
                                        i10 = z17;
                                    }
                                    w73Var22 = w73Var10;
                                    if (w73Var22 != null) {
                                        k93Var6.m6065c0(992387522);
                                        String strM2880a6 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                                        pr3VarM8125e = bz4.f3467b;
                                        if (pr3VarM8125e == null) {
                                            or3 or3Var = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                            int i12 = hi9.f12865a;
                                            te8 te8Var = new te8(bc1.f2448b);
                                            vk1 vk1Var = new vk1((byte) 14);
                                            vk1Var.m11052F(14.0f, 10.0f);
                                            vk1Var.m11047A(3.0f);
                                            vk1Var.m11061O(2.0f);
                                            vk1Var.m11048B(11.0f);
                                            vk1Var.m11060N(10.0f);
                                            vk1Var.m11064w();
                                            vk1Var.m11052F(14.0f, 6.0f);
                                            vk1Var.m11047A(3.0f);
                                            vk1Var.m11061O(2.0f);
                                            vk1Var.m11048B(11.0f);
                                            vk1Var.m11060N(6.0f);
                                            vk1Var.m11064w();
                                            vk1Var.m11052F(3.0f, 16.0f);
                                            vk1Var.m11048B(7.0f);
                                            vk1Var.m11061O(-2.0f);
                                            vk1Var.m11047A(3.0f);
                                            vk1Var.m11060N(16.0f);
                                            vk1Var.m11064w();
                                            vk1Var.m11052F(14.41f, 22.0f);
                                            vk1Var.m11049C(17.0f, 19.41f);
                                            vk1Var.m11049C(19.59f, 22.0f);
                                            vk1Var.m11049C(21.0f, 20.59f);
                                            vk1Var.m11049C(18.41f, 18.0f);
                                            vk1Var.m11049C(21.0f, 15.41f);
                                            vk1Var.m11049C(19.59f, 14.0f);
                                            vk1Var.m11049C(17.0f, 16.59f);
                                            vk1Var.m11049C(14.41f, 14.0f);
                                            vk1Var.m11049C(13.0f, 15.41f);
                                            vk1Var.m11049C(15.59f, 18.0f);
                                            vk1Var.m11049C(13.0f, 20.59f);
                                            vk1Var.m11049C(14.41f, 22.0f);
                                            vk1Var.m11064w();
                                            or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                                            pr3VarM8125e = or3Var.m8125e();
                                            bz4.f3467b = pr3VarM8125e;
                                        }
                                        z9 = z4;
                                        if (z9) {
                                            w73Var22 = null;
                                        }
                                        if (w73Var22 == null) {
                                            k93Var6.m6065c0(992568127);
                                            z10 = false;
                                            k93Var6.m6090p(false);
                                            w73Var24 = null;
                                        } else {
                                            k93Var6.m6065c0(992568128);
                                            zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                            objM6051Q3 = k93Var6.m6051Q();
                                            if (zM6070f2 || objM6051Q3 == obj7) {
                                                objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                                k93Var6.m6083l0(objM6051Q3);
                                            }
                                            z10 = false;
                                            k93Var6.m6090p(false);
                                            w73Var24 = (w73) objM6051Q3;
                                        }
                                        rl6.m9317a(strM2880a6, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                                        k93Var6.m6090p(z10);
                                        i11 = z10;
                                    } else {
                                        k93Var6.m6065c0(992655641);
                                        k93Var6.m6090p(i10);
                                        i11 = i10;
                                    }
                                    if (gk4Var5.f11328f) {
                                        k93Var6.m6065c0(992700436);
                                        String strM2880a7 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                                        pr3 pr3VarM1999F = cp4.m1999F();
                                        w73Var23 = w73Var5;
                                        if (w73Var23 == null) {
                                            k93Var6.m6065c0(992820095);
                                            z8 = i11;
                                        } else {
                                            k93Var6.m6065c0(992820096);
                                            zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                            objM6051Q2 = k93Var6.m6051Q();
                                            if (zM6070f || objM6051Q2 == obj7) {
                                                objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                                k93Var6.m6083l0(objM6051Q2);
                                            }
                                            w73Var33 = (w73) objM6051Q2;
                                            z8 = 0;
                                        }
                                        k93Var6.m6090p(z8);
                                        rl6.m9317a(strM2880a7, pr3VarM1999F, w73Var33, false, k93Var6, 0, 8);
                                        k93Var6.m6090p(z8);
                                    } else {
                                        k93Var6.m6065c0(992859001);
                                        k93Var6.m6090p(i11);
                                    }
                                    wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                                } else {
                                    pl6Var2 = this;
                                }
                                bz0Var4 = bz0Var3;
                                w73Var21 = w73Var20;
                                obj7 = obj6;
                                k93Var6.m6065c0(992100121);
                                k93Var6.m6090p(i8);
                                i9 = i8;
                                gk4Var5 = gk4Var4;
                                if (gk4Var5.f11327e) {
                                    k93Var6.m6065c0(992147768);
                                    String strM2880a8 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                                    pr3 pr3VarM2820n2 = e72.m2820n();
                                    w73Var25 = w73Var4;
                                    if (w73Var25 == null) {
                                        k93Var6.m6065c0(992294335);
                                        k93Var6.m6090p(i9);
                                        z11 = i9;
                                        w73Var26 = null;
                                    } else {
                                        k93Var6.m6065c0(992294336);
                                        zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                        objM6051Q4 = k93Var6.m6051Q();
                                        if (zM6070f3) {
                                            objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                            k93Var6.m6083l0(objM6051Q4);
                                        } else {
                                            objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                            k93Var6.m6083l0(objM6051Q4);
                                        }
                                        z11 = 0;
                                        k93Var6.m6090p(false);
                                        w73Var26 = (w73) objM6051Q4;
                                    }
                                    rl6.m9317a(strM2880a8, pr3VarM2820n2, w73Var26, false, k93Var6, 0, 8);
                                    k93Var6.m6090p(z11);
                                    i10 = z11;
                                } else {
                                    boolean z18 = i9;
                                    k93Var6.m6065c0(992333241);
                                    k93Var6.m6090p(z18);
                                    i10 = z18;
                                }
                                w73Var22 = w73Var10;
                                if (w73Var22 != null) {
                                    k93Var6.m6065c0(992387522);
                                    String strM2880a9 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                                    pr3VarM8125e = bz4.f3467b;
                                    if (pr3VarM8125e == null) {
                                        or3 or3Var2 = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                        int i13 = hi9.f12865a;
                                        te8 te8Var2 = new te8(bc1.f2448b);
                                        vk1 vk1Var2 = new vk1((byte) 14);
                                        vk1Var2.m11052F(14.0f, 10.0f);
                                        vk1Var2.m11047A(3.0f);
                                        vk1Var2.m11061O(2.0f);
                                        vk1Var2.m11048B(11.0f);
                                        vk1Var2.m11060N(10.0f);
                                        vk1Var2.m11064w();
                                        vk1Var2.m11052F(14.0f, 6.0f);
                                        vk1Var2.m11047A(3.0f);
                                        vk1Var2.m11061O(2.0f);
                                        vk1Var2.m11048B(11.0f);
                                        vk1Var2.m11060N(6.0f);
                                        vk1Var2.m11064w();
                                        vk1Var2.m11052F(3.0f, 16.0f);
                                        vk1Var2.m11048B(7.0f);
                                        vk1Var2.m11061O(-2.0f);
                                        vk1Var2.m11047A(3.0f);
                                        vk1Var2.m11060N(16.0f);
                                        vk1Var2.m11064w();
                                        vk1Var2.m11052F(14.41f, 22.0f);
                                        vk1Var2.m11049C(17.0f, 19.41f);
                                        vk1Var2.m11049C(19.59f, 22.0f);
                                        vk1Var2.m11049C(21.0f, 20.59f);
                                        vk1Var2.m11049C(18.41f, 18.0f);
                                        vk1Var2.m11049C(21.0f, 15.41f);
                                        vk1Var2.m11049C(19.59f, 14.0f);
                                        vk1Var2.m11049C(17.0f, 16.59f);
                                        vk1Var2.m11049C(14.41f, 14.0f);
                                        vk1Var2.m11049C(13.0f, 15.41f);
                                        vk1Var2.m11049C(15.59f, 18.0f);
                                        vk1Var2.m11049C(13.0f, 20.59f);
                                        vk1Var2.m11049C(14.41f, 22.0f);
                                        vk1Var2.m11064w();
                                        or3.m8122d(or3Var2, (ArrayList) vk1Var2.f37208i, te8Var2);
                                        pr3VarM8125e = or3Var2.m8125e();
                                        bz4.f3467b = pr3VarM8125e;
                                    }
                                    z9 = z4;
                                    if (z9) {
                                        w73Var22 = null;
                                    }
                                    if (w73Var22 == null) {
                                        k93Var6.m6065c0(992568127);
                                        z10 = false;
                                        k93Var6.m6090p(false);
                                        w73Var24 = null;
                                    } else {
                                        k93Var6.m6065c0(992568128);
                                        zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                        objM6051Q3 = k93Var6.m6051Q();
                                        if (zM6070f2) {
                                            objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                            k93Var6.m6083l0(objM6051Q3);
                                        } else {
                                            objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                            k93Var6.m6083l0(objM6051Q3);
                                        }
                                        z10 = false;
                                        k93Var6.m6090p(false);
                                        w73Var24 = (w73) objM6051Q3;
                                    }
                                    rl6.m9317a(strM2880a9, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                                    k93Var6.m6090p(z10);
                                    i11 = z10;
                                } else {
                                    k93Var6.m6065c0(992655641);
                                    k93Var6.m6090p(i10);
                                    i11 = i10;
                                }
                                if (gk4Var5.f11328f) {
                                    k93Var6.m6065c0(992700436);
                                    String strM2880a10 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                                    pr3 pr3VarM1999F2 = cp4.m1999F();
                                    w73Var23 = w73Var5;
                                    if (w73Var23 == null) {
                                        k93Var6.m6065c0(992820095);
                                        z8 = i11;
                                    } else {
                                        k93Var6.m6065c0(992820096);
                                        zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                        objM6051Q2 = k93Var6.m6051Q();
                                        if (zM6070f) {
                                            objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                            k93Var6.m6083l0(objM6051Q2);
                                        } else {
                                            objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                            k93Var6.m6083l0(objM6051Q2);
                                        }
                                        w73Var33 = (w73) objM6051Q2;
                                        z8 = 0;
                                    }
                                    k93Var6.m6090p(z8);
                                    rl6.m9317a(strM2880a10, pr3VarM1999F2, w73Var33, false, k93Var6, 0, 8);
                                    k93Var6.m6090p(z8);
                                } else {
                                    k93Var6.m6065c0(992859001);
                                    k93Var6.m6090p(i11);
                                }
                                wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                            } else {
                                jk4Var3 = jk4Var2;
                            }
                            k93Var2.m6065c0(990647833);
                            k93Var2.m6090p(i6);
                            i7 = i6;
                            lb5Var2 = lb5Var2;
                            jk4Var4 = jk4Var3;
                            lk4Var2 = lk4Var;
                            pl6Var = this;
                            bz0Var = bz0Var5;
                            w73Var18 = w73Var32;
                            obj4 = obj8;
                            gk4Var3 = gk4Var6;
                            b = 11;
                            f = 8.0f;
                            k93Var5 = k93Var2;
                            if (gk4Var3.f11326d) {
                                k93Var5.m6065c0(990702827);
                                String strM2880a11 = ec4.m2880a((dl8) xj8.f40483s.getValue(), new Object[i7], k93Var5);
                                pr3 pr3VarM58l2 = a25.m58l();
                                w73Var28 = w73Var3;
                                if (w73Var28 == null) {
                                    k93Var5.m6065c0(990874783);
                                    k93Var5.m6090p(i7);
                                    b2 = b;
                                    z13 = i7;
                                    w73Var29 = null;
                                    bz0Var2 = bz0Var;
                                    w73Var19 = w73Var18;
                                    obj5 = obj4;
                                } else {
                                    k93Var5.m6065c0(990874784);
                                    bz0Var2 = bz0Var;
                                    w73Var19 = w73Var18;
                                    zM6070f5 = k93Var5.m6070f(bz0Var2) | k93Var5.m6070f(w73Var19) | k93Var5.m6070f(w73Var28);
                                    objM6051Q6 = k93Var5.m6051Q();
                                    obj5 = obj4;
                                    if (zM6070f5) {
                                        b2 = b;
                                        objM6051Q6 = new C0274hb(w73Var28, bz0Var2, w73Var19, b2);
                                        k93Var5.m6083l0(objM6051Q6);
                                    } else {
                                        b2 = b;
                                        objM6051Q6 = new C0274hb(w73Var28, bz0Var2, w73Var19, b2);
                                        k93Var5.m6083l0(objM6051Q6);
                                    }
                                    w73Var29 = (w73) objM6051Q6;
                                    z13 = 0;
                                    k93Var5.m6090p(false);
                                }
                                rl6.m9317a(strM2880a11, pr3VarM58l2, w73Var29, false, k93Var5, 0, 8);
                                k93Var5.m6090p(z13);
                            } else {
                                b2 = b;
                                bz0Var2 = bz0Var;
                                w73Var19 = w73Var18;
                                obj5 = obj4;
                                k93Var5.m6065c0(990931545);
                                k93Var5.m6090p(i7);
                            }
                            lk4Var3 = lk4.f19989j;
                            lk4Var4 = lk4Var2;
                            if (lk4Var4 == lk4Var3) {
                                lb5Var = lb5Var2;
                                gk4Var4 = gk4Var3;
                                bz0Var3 = bz0Var2;
                                w73Var20 = w73Var19;
                                obj6 = obj5;
                                lk4Var5 = lk4Var3;
                                lk4Var6 = lk4Var4;
                                i8 = 0;
                                k93Var5.m6065c0(991865017);
                                k93Var5.m6090p(false);
                                k93Var6 = k93Var5;
                            } else {
                                lb5Var = lb5Var2;
                                gk4Var4 = gk4Var3;
                                bz0Var3 = bz0Var2;
                                w73Var20 = w73Var19;
                                obj6 = obj5;
                                lk4Var5 = lk4Var3;
                                lk4Var6 = lk4Var4;
                                i8 = 0;
                                k93Var5.m6065c0(991865017);
                                k93Var5.m6090p(false);
                                k93Var6 = k93Var5;
                            }
                            if (lk4Var6 == lk4Var5) {
                                pl6Var2 = this;
                                w73Var27 = w73Var14;
                                if (w73Var27 != null) {
                                    k93Var6.m6065c0(991963659);
                                    String strM2880a12 = ec4.m2880a((dl8) gk8.f11359L.getValue(), new Object[i8], k93Var6);
                                    pr3 pr3VarM11934I2 = C0863x8.m11934I();
                                    bz0Var4 = bz0Var3;
                                    w73Var21 = w73Var20;
                                    zM6070f4 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var27);
                                    objM6051Q5 = k93Var6.m6051Q();
                                    obj7 = obj6;
                                    if (zM6070f4) {
                                        objM6051Q5 = new C0274hb(w73Var27, bz0Var4, w73Var21, (byte) 12);
                                        k93Var6.m6083l0(objM6051Q5);
                                    } else {
                                        objM6051Q5 = new C0274hb(w73Var27, bz0Var4, w73Var21, (byte) 12);
                                        k93Var6.m6083l0(objM6051Q5);
                                    }
                                    rl6.m9317a(strM2880a12, pr3VarM11934I2, (w73) objM6051Q5, false, k93Var6, 0, 8);
                                    i9 = 0;
                                    k93Var6.m6090p(false);
                                }
                                gk4Var5 = gk4Var4;
                                if (gk4Var5.f11327e) {
                                    k93Var6.m6065c0(992147768);
                                    String strM2880a13 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                                    pr3 pr3VarM2820n3 = e72.m2820n();
                                    w73Var25 = w73Var4;
                                    if (w73Var25 == null) {
                                        k93Var6.m6065c0(992294335);
                                        k93Var6.m6090p(i9);
                                        z11 = i9;
                                        w73Var26 = null;
                                    } else {
                                        k93Var6.m6065c0(992294336);
                                        zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                        objM6051Q4 = k93Var6.m6051Q();
                                        if (zM6070f3) {
                                            objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                            k93Var6.m6083l0(objM6051Q4);
                                        } else {
                                            objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                            k93Var6.m6083l0(objM6051Q4);
                                        }
                                        z11 = 0;
                                        k93Var6.m6090p(false);
                                        w73Var26 = (w73) objM6051Q4;
                                    }
                                    rl6.m9317a(strM2880a13, pr3VarM2820n3, w73Var26, false, k93Var6, 0, 8);
                                    k93Var6.m6090p(z11);
                                    i10 = z11;
                                } else {
                                    boolean z19 = i9;
                                    k93Var6.m6065c0(992333241);
                                    k93Var6.m6090p(z19);
                                    i10 = z19;
                                }
                                w73Var22 = w73Var10;
                                if (w73Var22 != null) {
                                    k93Var6.m6065c0(992387522);
                                    String strM2880a14 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                                    pr3VarM8125e = bz4.f3467b;
                                    if (pr3VarM8125e == null) {
                                        or3 or3Var3 = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                        int i14 = hi9.f12865a;
                                        te8 te8Var3 = new te8(bc1.f2448b);
                                        vk1 vk1Var3 = new vk1((byte) 14);
                                        vk1Var3.m11052F(14.0f, 10.0f);
                                        vk1Var3.m11047A(3.0f);
                                        vk1Var3.m11061O(2.0f);
                                        vk1Var3.m11048B(11.0f);
                                        vk1Var3.m11060N(10.0f);
                                        vk1Var3.m11064w();
                                        vk1Var3.m11052F(14.0f, 6.0f);
                                        vk1Var3.m11047A(3.0f);
                                        vk1Var3.m11061O(2.0f);
                                        vk1Var3.m11048B(11.0f);
                                        vk1Var3.m11060N(6.0f);
                                        vk1Var3.m11064w();
                                        vk1Var3.m11052F(3.0f, 16.0f);
                                        vk1Var3.m11048B(7.0f);
                                        vk1Var3.m11061O(-2.0f);
                                        vk1Var3.m11047A(3.0f);
                                        vk1Var3.m11060N(16.0f);
                                        vk1Var3.m11064w();
                                        vk1Var3.m11052F(14.41f, 22.0f);
                                        vk1Var3.m11049C(17.0f, 19.41f);
                                        vk1Var3.m11049C(19.59f, 22.0f);
                                        vk1Var3.m11049C(21.0f, 20.59f);
                                        vk1Var3.m11049C(18.41f, 18.0f);
                                        vk1Var3.m11049C(21.0f, 15.41f);
                                        vk1Var3.m11049C(19.59f, 14.0f);
                                        vk1Var3.m11049C(17.0f, 16.59f);
                                        vk1Var3.m11049C(14.41f, 14.0f);
                                        vk1Var3.m11049C(13.0f, 15.41f);
                                        vk1Var3.m11049C(15.59f, 18.0f);
                                        vk1Var3.m11049C(13.0f, 20.59f);
                                        vk1Var3.m11049C(14.41f, 22.0f);
                                        vk1Var3.m11064w();
                                        or3.m8122d(or3Var3, (ArrayList) vk1Var3.f37208i, te8Var3);
                                        pr3VarM8125e = or3Var3.m8125e();
                                        bz4.f3467b = pr3VarM8125e;
                                    }
                                    z9 = z4;
                                    if (z9) {
                                        w73Var22 = null;
                                    }
                                    if (w73Var22 == null) {
                                        k93Var6.m6065c0(992568127);
                                        z10 = false;
                                        k93Var6.m6090p(false);
                                        w73Var24 = null;
                                    } else {
                                        k93Var6.m6065c0(992568128);
                                        zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                        objM6051Q3 = k93Var6.m6051Q();
                                        if (zM6070f2) {
                                            objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                            k93Var6.m6083l0(objM6051Q3);
                                        } else {
                                            objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                            k93Var6.m6083l0(objM6051Q3);
                                        }
                                        z10 = false;
                                        k93Var6.m6090p(false);
                                        w73Var24 = (w73) objM6051Q3;
                                    }
                                    rl6.m9317a(strM2880a14, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                                    k93Var6.m6090p(z10);
                                    i11 = z10;
                                } else {
                                    k93Var6.m6065c0(992655641);
                                    k93Var6.m6090p(i10);
                                    i11 = i10;
                                }
                                if (gk4Var5.f11328f) {
                                    k93Var6.m6065c0(992700436);
                                    String strM2880a15 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                                    pr3 pr3VarM1999F3 = cp4.m1999F();
                                    w73Var23 = w73Var5;
                                    if (w73Var23 == null) {
                                        k93Var6.m6065c0(992820095);
                                        z8 = i11;
                                    } else {
                                        k93Var6.m6065c0(992820096);
                                        zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                        objM6051Q2 = k93Var6.m6051Q();
                                        if (zM6070f) {
                                            objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                            k93Var6.m6083l0(objM6051Q2);
                                        } else {
                                            objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                            k93Var6.m6083l0(objM6051Q2);
                                        }
                                        w73Var33 = (w73) objM6051Q2;
                                        z8 = 0;
                                    }
                                    k93Var6.m6090p(z8);
                                    rl6.m9317a(strM2880a15, pr3VarM1999F3, w73Var33, false, k93Var6, 0, 8);
                                    k93Var6.m6090p(z8);
                                } else {
                                    k93Var6.m6065c0(992859001);
                                    k93Var6.m6090p(i11);
                                }
                                wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                            } else {
                                pl6Var2 = this;
                            }
                            bz0Var4 = bz0Var3;
                            w73Var21 = w73Var20;
                            obj7 = obj6;
                            k93Var6.m6065c0(992100121);
                            k93Var6.m6090p(i8);
                            i9 = i8;
                            gk4Var5 = gk4Var4;
                            if (gk4Var5.f11327e) {
                                k93Var6.m6065c0(992147768);
                                String strM2880a16 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                                pr3 pr3VarM2820n4 = e72.m2820n();
                                w73Var25 = w73Var4;
                                if (w73Var25 == null) {
                                    k93Var6.m6065c0(992294335);
                                    k93Var6.m6090p(i9);
                                    z11 = i9;
                                    w73Var26 = null;
                                } else {
                                    k93Var6.m6065c0(992294336);
                                    zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                    objM6051Q4 = k93Var6.m6051Q();
                                    if (zM6070f3) {
                                        objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                        k93Var6.m6083l0(objM6051Q4);
                                    } else {
                                        objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                        k93Var6.m6083l0(objM6051Q4);
                                    }
                                    z11 = 0;
                                    k93Var6.m6090p(false);
                                    w73Var26 = (w73) objM6051Q4;
                                }
                                rl6.m9317a(strM2880a16, pr3VarM2820n4, w73Var26, false, k93Var6, 0, 8);
                                k93Var6.m6090p(z11);
                                i10 = z11;
                            } else {
                                boolean z110 = i9;
                                k93Var6.m6065c0(992333241);
                                k93Var6.m6090p(z110);
                                i10 = z110;
                            }
                            w73Var22 = w73Var10;
                            if (w73Var22 != null) {
                                k93Var6.m6065c0(992387522);
                                String strM2880a17 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                                pr3VarM8125e = bz4.f3467b;
                                if (pr3VarM8125e == null) {
                                    or3 or3Var4 = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i15 = hi9.f12865a;
                                    te8 te8Var4 = new te8(bc1.f2448b);
                                    vk1 vk1Var4 = new vk1((byte) 14);
                                    vk1Var4.m11052F(14.0f, 10.0f);
                                    vk1Var4.m11047A(3.0f);
                                    vk1Var4.m11061O(2.0f);
                                    vk1Var4.m11048B(11.0f);
                                    vk1Var4.m11060N(10.0f);
                                    vk1Var4.m11064w();
                                    vk1Var4.m11052F(14.0f, 6.0f);
                                    vk1Var4.m11047A(3.0f);
                                    vk1Var4.m11061O(2.0f);
                                    vk1Var4.m11048B(11.0f);
                                    vk1Var4.m11060N(6.0f);
                                    vk1Var4.m11064w();
                                    vk1Var4.m11052F(3.0f, 16.0f);
                                    vk1Var4.m11048B(7.0f);
                                    vk1Var4.m11061O(-2.0f);
                                    vk1Var4.m11047A(3.0f);
                                    vk1Var4.m11060N(16.0f);
                                    vk1Var4.m11064w();
                                    vk1Var4.m11052F(14.41f, 22.0f);
                                    vk1Var4.m11049C(17.0f, 19.41f);
                                    vk1Var4.m11049C(19.59f, 22.0f);
                                    vk1Var4.m11049C(21.0f, 20.59f);
                                    vk1Var4.m11049C(18.41f, 18.0f);
                                    vk1Var4.m11049C(21.0f, 15.41f);
                                    vk1Var4.m11049C(19.59f, 14.0f);
                                    vk1Var4.m11049C(17.0f, 16.59f);
                                    vk1Var4.m11049C(14.41f, 14.0f);
                                    vk1Var4.m11049C(13.0f, 15.41f);
                                    vk1Var4.m11049C(15.59f, 18.0f);
                                    vk1Var4.m11049C(13.0f, 20.59f);
                                    vk1Var4.m11049C(14.41f, 22.0f);
                                    vk1Var4.m11064w();
                                    or3.m8122d(or3Var4, (ArrayList) vk1Var4.f37208i, te8Var4);
                                    pr3VarM8125e = or3Var4.m8125e();
                                    bz4.f3467b = pr3VarM8125e;
                                }
                                z9 = z4;
                                if (z9) {
                                    w73Var22 = null;
                                }
                                if (w73Var22 == null) {
                                    k93Var6.m6065c0(992568127);
                                    z10 = false;
                                    k93Var6.m6090p(false);
                                    w73Var24 = null;
                                } else {
                                    k93Var6.m6065c0(992568128);
                                    zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                    objM6051Q3 = k93Var6.m6051Q();
                                    if (zM6070f2) {
                                        objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                        k93Var6.m6083l0(objM6051Q3);
                                    } else {
                                        objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                        k93Var6.m6083l0(objM6051Q3);
                                    }
                                    z10 = false;
                                    k93Var6.m6090p(false);
                                    w73Var24 = (w73) objM6051Q3;
                                }
                                rl6.m9317a(strM2880a17, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                                k93Var6.m6090p(z10);
                                i11 = z10;
                            } else {
                                k93Var6.m6065c0(992655641);
                                k93Var6.m6090p(i10);
                                i11 = i10;
                            }
                            if (gk4Var5.f11328f) {
                                k93Var6.m6065c0(992700436);
                                String strM2880a18 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                                pr3 pr3VarM1999F4 = cp4.m1999F();
                                w73Var23 = w73Var5;
                                if (w73Var23 == null) {
                                    k93Var6.m6065c0(992820095);
                                    z8 = i11;
                                } else {
                                    k93Var6.m6065c0(992820096);
                                    zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                    objM6051Q2 = k93Var6.m6051Q();
                                    if (zM6070f) {
                                        objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                        k93Var6.m6083l0(objM6051Q2);
                                    } else {
                                        objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                        k93Var6.m6083l0(objM6051Q2);
                                    }
                                    w73Var33 = (w73) objM6051Q2;
                                    z8 = 0;
                                }
                                k93Var6.m6090p(z8);
                                rl6.m9317a(strM2880a18, pr3VarM1999F4, w73Var33, false, k93Var6, 0, 8);
                                k93Var6.m6090p(z8);
                            } else {
                                k93Var6.m6065c0(992859001);
                                k93Var6.m6090p(i11);
                            }
                            wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                        }
                        k93Var2.m6065c0(989642627);
                        String strM2880a19 = ec4.m2880a((dl8) ok8.f25815y.getValue(), new Object[i6], k93Var2);
                        pr3 pr3VarM8125e2 = f95.f9009a;
                        if (pr3VarM8125e2 == null) {
                            or3 or3Var5 = new or3("Outlined.Menu", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i16 = hi9.f12865a;
                            te8 te8Var5 = new te8(bc1.f2448b);
                            vk1 vk1Var5 = new vk1((byte) 14);
                            vk1Var5.m11052F(3.0f, 18.0f);
                            vk1Var5.m11048B(18.0f);
                            vk1Var5.m11061O(-2.0f);
                            vk1Var5.m11049C(3.0f, 16.0f);
                            vk1Var5.m11061O(2.0f);
                            vk1Var5.m11064w();
                            vk1Var5.m11052F(3.0f, 13.0f);
                            vk1Var5.m11048B(18.0f);
                            vk1Var5.m11061O(-2.0f);
                            vk1Var5.m11049C(3.0f, 11.0f);
                            vk1Var5.m11061O(2.0f);
                            vk1Var5.m11064w();
                            vk1Var5.m11052F(3.0f, 6.0f);
                            vk1Var5.m11061O(2.0f);
                            vk1Var5.m11048B(18.0f);
                            vk1Var5.m11049C(21.0f, 6.0f);
                            vk1Var5.m11049C(3.0f, 6.0f);
                            vk1Var5.m11064w();
                            or3.m8122d(or3Var5, (ArrayList) vk1Var5.f37208i, te8Var5);
                            pr3VarM8125e2 = or3Var5.m8125e();
                            f95.f9009a = pr3VarM8125e2;
                        }
                        pr3 pr3Var2 = pr3VarM8125e2;
                        w73 w73Var35 = w73Var13;
                        lk4 lk4Var8 = lk4Var;
                        boolean z20 = z2;
                        if (w73Var35 == null || !z15 || z20) {
                            w73Var35 = null;
                        }
                        if (w73Var35 == null) {
                            k93Var2.m6065c0(989803423);
                            k93Var2.m6090p(false);
                            w73Var17 = null;
                        } else {
                            k93Var2.m6065c0(989803424);
                            boolean zM6070f7 = k93Var2.m6070f(bz0Var5) | k93Var2.m6070f(w73Var32) | k93Var2.m6070f(w73Var35);
                            Object objM6051Q8 = k93Var2.m6051Q();
                            if (zM6070f7 || objM6051Q8 == obj8) {
                                objM6051Q8 = new C0274hb(w73Var35, bz0Var5, w73Var32, (byte) 10);
                                k93Var2.m6083l0(objM6051Q8);
                            }
                            w73Var17 = (w73) objM6051Q8;
                            k93Var2.m6090p(false);
                        }
                        lk4Var2 = lk4Var8;
                        jk4Var4 = jk4Var3;
                        b = 11;
                        rl6.m9317a(strM2880a19, pr3Var2, w73Var17, z20, k93Var2, 0, 0);
                        if (z15 || (str3 = str) == null) {
                            pl6Var = this;
                            bz0Var = bz0Var5;
                            w73Var18 = w73Var32;
                            obj4 = obj8;
                            gk4Var2 = gk4Var6;
                            z6 = false;
                            f = 8.0f;
                            k93Var2.m6065c0(990633945);
                            k93Var2.m6090p(false);
                            k93Var3 = k93Var2;
                        } else {
                            k93Var2.m6065c0(989981426);
                            ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 32.0f, 0.0f, 0.0f, 8.0f, 6);
                            f = 8.0f;
                            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                            int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l5 = k93Var2.m6082l();
                            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7533T3);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(w73Var15);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var2, k93Var2, xc1VarM11457a2);
                            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l5);
                            ml1.m7232t(iHashCode5, k93Var2, qh1Var, k93Var2);
                            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P5);
                            k93 k93Var13 = k93Var2;
                            gk4Var2 = gk4Var6;
                            bz0Var = bz0Var5;
                            w73Var18 = w73Var32;
                            obj4 = obj8;
                            pl6Var = this;
                            pw8.m8565b(str3, null, jo7.m5801h(4294948277L), qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var13, 24960, 48, 259946);
                            k93 k93Var14 = k93Var13;
                            w73 w73Var36 = w73Var7;
                            if (w73Var36 != null) {
                                k93Var14.m6065c0(-1006318225);
                                qp4.m8843b(w73Var36, null, !z20, null, null, e72.f7251d, k93Var14, 196608, 26);
                                k93 k93Var15 = k93Var14;
                                z7 = false;
                                k93Var15.m6090p(false);
                                k93Var4 = k93Var15;
                            } else {
                                z7 = false;
                                k93Var14.m6065c0(-1130792147);
                                k93Var14.m6090p(false);
                                k93Var4 = k93Var14;
                            }
                            k93Var4.m6090p(true);
                            k93Var4.m6090p(z7);
                            z6 = z7;
                            k93Var3 = k93Var4;
                        }
                        k93Var3.m6090p(z6);
                        gk4Var3 = gk4Var2;
                        i7 = z6;
                        k93Var5 = k93Var3;
                        if (gk4Var3.f11326d) {
                            k93Var5.m6065c0(990702827);
                            String strM2880a110 = ec4.m2880a((dl8) xj8.f40483s.getValue(), new Object[i7], k93Var5);
                            pr3 pr3VarM58l3 = a25.m58l();
                            w73Var28 = w73Var3;
                            if (w73Var28 == null) {
                                k93Var5.m6065c0(990874783);
                                k93Var5.m6090p(i7);
                                b2 = b;
                                z13 = i7;
                                w73Var29 = null;
                                bz0Var2 = bz0Var;
                                w73Var19 = w73Var18;
                                obj5 = obj4;
                            } else {
                                k93Var5.m6065c0(990874784);
                                bz0Var2 = bz0Var;
                                w73Var19 = w73Var18;
                                zM6070f5 = k93Var5.m6070f(bz0Var2) | k93Var5.m6070f(w73Var19) | k93Var5.m6070f(w73Var28);
                                objM6051Q6 = k93Var5.m6051Q();
                                obj5 = obj4;
                                if (zM6070f5) {
                                    b2 = b;
                                    objM6051Q6 = new C0274hb(w73Var28, bz0Var2, w73Var19, b2);
                                    k93Var5.m6083l0(objM6051Q6);
                                } else {
                                    b2 = b;
                                    objM6051Q6 = new C0274hb(w73Var28, bz0Var2, w73Var19, b2);
                                    k93Var5.m6083l0(objM6051Q6);
                                }
                                w73Var29 = (w73) objM6051Q6;
                                z13 = 0;
                                k93Var5.m6090p(false);
                            }
                            rl6.m9317a(strM2880a110, pr3VarM58l3, w73Var29, false, k93Var5, 0, 8);
                            k93Var5.m6090p(z13);
                        } else {
                            b2 = b;
                            bz0Var2 = bz0Var;
                            w73Var19 = w73Var18;
                            obj5 = obj4;
                            k93Var5.m6065c0(990931545);
                            k93Var5.m6090p(i7);
                        }
                        lk4Var3 = lk4.f19989j;
                        lk4Var4 = lk4Var2;
                        if (lk4Var4 == lk4Var3) {
                            lb5Var = lb5Var2;
                            gk4Var4 = gk4Var3;
                            bz0Var3 = bz0Var2;
                            w73Var20 = w73Var19;
                            obj6 = obj5;
                            lk4Var5 = lk4Var3;
                            lk4Var6 = lk4Var4;
                            i8 = 0;
                            k93Var5.m6065c0(991865017);
                            k93Var5.m6090p(false);
                            k93Var6 = k93Var5;
                        } else {
                            lb5Var = lb5Var2;
                            gk4Var4 = gk4Var3;
                            bz0Var3 = bz0Var2;
                            w73Var20 = w73Var19;
                            obj6 = obj5;
                            lk4Var5 = lk4Var3;
                            lk4Var6 = lk4Var4;
                            i8 = 0;
                            k93Var5.m6065c0(991865017);
                            k93Var5.m6090p(false);
                            k93Var6 = k93Var5;
                        }
                        if (lk4Var6 == lk4Var5) {
                            pl6Var2 = this;
                            w73Var27 = w73Var14;
                            if (w73Var27 != null) {
                                k93Var6.m6065c0(991963659);
                                String strM2880a111 = ec4.m2880a((dl8) gk8.f11359L.getValue(), new Object[i8], k93Var6);
                                pr3 pr3VarM11934I3 = C0863x8.m11934I();
                                bz0Var4 = bz0Var3;
                                w73Var21 = w73Var20;
                                zM6070f4 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var27);
                                objM6051Q5 = k93Var6.m6051Q();
                                obj7 = obj6;
                                if (zM6070f4) {
                                    objM6051Q5 = new C0274hb(w73Var27, bz0Var4, w73Var21, (byte) 12);
                                    k93Var6.m6083l0(objM6051Q5);
                                } else {
                                    objM6051Q5 = new C0274hb(w73Var27, bz0Var4, w73Var21, (byte) 12);
                                    k93Var6.m6083l0(objM6051Q5);
                                }
                                rl6.m9317a(strM2880a111, pr3VarM11934I3, (w73) objM6051Q5, false, k93Var6, 0, 8);
                                i9 = 0;
                                k93Var6.m6090p(false);
                            }
                            gk4Var5 = gk4Var4;
                            if (gk4Var5.f11327e) {
                                k93Var6.m6065c0(992147768);
                                String strM2880a112 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                                pr3 pr3VarM2820n5 = e72.m2820n();
                                w73Var25 = w73Var4;
                                if (w73Var25 == null) {
                                    k93Var6.m6065c0(992294335);
                                    k93Var6.m6090p(i9);
                                    z11 = i9;
                                    w73Var26 = null;
                                } else {
                                    k93Var6.m6065c0(992294336);
                                    zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                    objM6051Q4 = k93Var6.m6051Q();
                                    if (zM6070f3) {
                                        objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                        k93Var6.m6083l0(objM6051Q4);
                                    } else {
                                        objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                        k93Var6.m6083l0(objM6051Q4);
                                    }
                                    z11 = 0;
                                    k93Var6.m6090p(false);
                                    w73Var26 = (w73) objM6051Q4;
                                }
                                rl6.m9317a(strM2880a112, pr3VarM2820n5, w73Var26, false, k93Var6, 0, 8);
                                k93Var6.m6090p(z11);
                                i10 = z11;
                            } else {
                                boolean z111 = i9;
                                k93Var6.m6065c0(992333241);
                                k93Var6.m6090p(z111);
                                i10 = z111;
                            }
                            w73Var22 = w73Var10;
                            if (w73Var22 != null) {
                                k93Var6.m6065c0(992387522);
                                String strM2880a113 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                                pr3VarM8125e = bz4.f3467b;
                                if (pr3VarM8125e == null) {
                                    or3 or3Var6 = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i17 = hi9.f12865a;
                                    te8 te8Var6 = new te8(bc1.f2448b);
                                    vk1 vk1Var6 = new vk1((byte) 14);
                                    vk1Var6.m11052F(14.0f, 10.0f);
                                    vk1Var6.m11047A(3.0f);
                                    vk1Var6.m11061O(2.0f);
                                    vk1Var6.m11048B(11.0f);
                                    vk1Var6.m11060N(10.0f);
                                    vk1Var6.m11064w();
                                    vk1Var6.m11052F(14.0f, 6.0f);
                                    vk1Var6.m11047A(3.0f);
                                    vk1Var6.m11061O(2.0f);
                                    vk1Var6.m11048B(11.0f);
                                    vk1Var6.m11060N(6.0f);
                                    vk1Var6.m11064w();
                                    vk1Var6.m11052F(3.0f, 16.0f);
                                    vk1Var6.m11048B(7.0f);
                                    vk1Var6.m11061O(-2.0f);
                                    vk1Var6.m11047A(3.0f);
                                    vk1Var6.m11060N(16.0f);
                                    vk1Var6.m11064w();
                                    vk1Var6.m11052F(14.41f, 22.0f);
                                    vk1Var6.m11049C(17.0f, 19.41f);
                                    vk1Var6.m11049C(19.59f, 22.0f);
                                    vk1Var6.m11049C(21.0f, 20.59f);
                                    vk1Var6.m11049C(18.41f, 18.0f);
                                    vk1Var6.m11049C(21.0f, 15.41f);
                                    vk1Var6.m11049C(19.59f, 14.0f);
                                    vk1Var6.m11049C(17.0f, 16.59f);
                                    vk1Var6.m11049C(14.41f, 14.0f);
                                    vk1Var6.m11049C(13.0f, 15.41f);
                                    vk1Var6.m11049C(15.59f, 18.0f);
                                    vk1Var6.m11049C(13.0f, 20.59f);
                                    vk1Var6.m11049C(14.41f, 22.0f);
                                    vk1Var6.m11064w();
                                    or3.m8122d(or3Var6, (ArrayList) vk1Var6.f37208i, te8Var6);
                                    pr3VarM8125e = or3Var6.m8125e();
                                    bz4.f3467b = pr3VarM8125e;
                                }
                                z9 = z4;
                                if (z9) {
                                    w73Var22 = null;
                                }
                                if (w73Var22 == null) {
                                    k93Var6.m6065c0(992568127);
                                    z10 = false;
                                    k93Var6.m6090p(false);
                                    w73Var24 = null;
                                } else {
                                    k93Var6.m6065c0(992568128);
                                    zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                    objM6051Q3 = k93Var6.m6051Q();
                                    if (zM6070f2) {
                                        objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                        k93Var6.m6083l0(objM6051Q3);
                                    } else {
                                        objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                        k93Var6.m6083l0(objM6051Q3);
                                    }
                                    z10 = false;
                                    k93Var6.m6090p(false);
                                    w73Var24 = (w73) objM6051Q3;
                                }
                                rl6.m9317a(strM2880a113, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                                k93Var6.m6090p(z10);
                                i11 = z10;
                            } else {
                                k93Var6.m6065c0(992655641);
                                k93Var6.m6090p(i10);
                                i11 = i10;
                            }
                            if (gk4Var5.f11328f) {
                                k93Var6.m6065c0(992700436);
                                String strM2880a114 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                                pr3 pr3VarM1999F5 = cp4.m1999F();
                                w73Var23 = w73Var5;
                                if (w73Var23 == null) {
                                    k93Var6.m6065c0(992820095);
                                    z8 = i11;
                                } else {
                                    k93Var6.m6065c0(992820096);
                                    zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                    objM6051Q2 = k93Var6.m6051Q();
                                    if (zM6070f) {
                                        objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                        k93Var6.m6083l0(objM6051Q2);
                                    } else {
                                        objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                        k93Var6.m6083l0(objM6051Q2);
                                    }
                                    w73Var33 = (w73) objM6051Q2;
                                    z8 = 0;
                                }
                                k93Var6.m6090p(z8);
                                rl6.m9317a(strM2880a114, pr3VarM1999F5, w73Var33, false, k93Var6, 0, 8);
                                k93Var6.m6090p(z8);
                            } else {
                                k93Var6.m6065c0(992859001);
                                k93Var6.m6090p(i11);
                            }
                            wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                        } else {
                            pl6Var2 = this;
                        }
                        bz0Var4 = bz0Var3;
                        w73Var21 = w73Var20;
                        obj7 = obj6;
                        k93Var6.m6065c0(992100121);
                        k93Var6.m6090p(i8);
                        i9 = i8;
                        gk4Var5 = gk4Var4;
                        if (gk4Var5.f11327e) {
                            k93Var6.m6065c0(992147768);
                            String strM2880a115 = ec4.m2880a((dl8) tj8.f34109R.getValue(), new Object[i9], k93Var6);
                            pr3 pr3VarM2820n6 = e72.m2820n();
                            w73Var25 = w73Var4;
                            if (w73Var25 == null) {
                                k93Var6.m6065c0(992294335);
                                k93Var6.m6090p(i9);
                                z11 = i9;
                                w73Var26 = null;
                            } else {
                                k93Var6.m6065c0(992294336);
                                zM6070f3 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var25);
                                objM6051Q4 = k93Var6.m6051Q();
                                if (zM6070f3) {
                                    objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                    k93Var6.m6083l0(objM6051Q4);
                                } else {
                                    objM6051Q4 = new C0274hb(w73Var25, bz0Var4, w73Var21, (byte) 13);
                                    k93Var6.m6083l0(objM6051Q4);
                                }
                                z11 = 0;
                                k93Var6.m6090p(false);
                                w73Var26 = (w73) objM6051Q4;
                            }
                            rl6.m9317a(strM2880a115, pr3VarM2820n6, w73Var26, false, k93Var6, 0, 8);
                            k93Var6.m6090p(z11);
                            i10 = z11;
                        } else {
                            boolean z112 = i9;
                            k93Var6.m6065c0(992333241);
                            k93Var6.m6090p(z112);
                            i10 = z112;
                        }
                        w73Var22 = w73Var10;
                        if (w73Var22 != null) {
                            k93Var6.m6065c0(992387522);
                            String strM2880a116 = ec4.m2880a((dl8) ok8.f25779g.getValue(), new Object[i10], k93Var6);
                            pr3VarM8125e = bz4.f3467b;
                            if (pr3VarM8125e == null) {
                                or3 or3Var7 = new or3("Outlined.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i18 = hi9.f12865a;
                                te8 te8Var7 = new te8(bc1.f2448b);
                                vk1 vk1Var7 = new vk1((byte) 14);
                                vk1Var7.m11052F(14.0f, 10.0f);
                                vk1Var7.m11047A(3.0f);
                                vk1Var7.m11061O(2.0f);
                                vk1Var7.m11048B(11.0f);
                                vk1Var7.m11060N(10.0f);
                                vk1Var7.m11064w();
                                vk1Var7.m11052F(14.0f, 6.0f);
                                vk1Var7.m11047A(3.0f);
                                vk1Var7.m11061O(2.0f);
                                vk1Var7.m11048B(11.0f);
                                vk1Var7.m11060N(6.0f);
                                vk1Var7.m11064w();
                                vk1Var7.m11052F(3.0f, 16.0f);
                                vk1Var7.m11048B(7.0f);
                                vk1Var7.m11061O(-2.0f);
                                vk1Var7.m11047A(3.0f);
                                vk1Var7.m11060N(16.0f);
                                vk1Var7.m11064w();
                                vk1Var7.m11052F(14.41f, 22.0f);
                                vk1Var7.m11049C(17.0f, 19.41f);
                                vk1Var7.m11049C(19.59f, 22.0f);
                                vk1Var7.m11049C(21.0f, 20.59f);
                                vk1Var7.m11049C(18.41f, 18.0f);
                                vk1Var7.m11049C(21.0f, 15.41f);
                                vk1Var7.m11049C(19.59f, 14.0f);
                                vk1Var7.m11049C(17.0f, 16.59f);
                                vk1Var7.m11049C(14.41f, 14.0f);
                                vk1Var7.m11049C(13.0f, 15.41f);
                                vk1Var7.m11049C(15.59f, 18.0f);
                                vk1Var7.m11049C(13.0f, 20.59f);
                                vk1Var7.m11049C(14.41f, 22.0f);
                                vk1Var7.m11064w();
                                or3.m8122d(or3Var7, (ArrayList) vk1Var7.f37208i, te8Var7);
                                pr3VarM8125e = or3Var7.m8125e();
                                bz4.f3467b = pr3VarM8125e;
                            }
                            z9 = z4;
                            if (z9) {
                                w73Var22 = null;
                            }
                            if (w73Var22 == null) {
                                k93Var6.m6065c0(992568127);
                                z10 = false;
                                k93Var6.m6090p(false);
                                w73Var24 = null;
                            } else {
                                k93Var6.m6065c0(992568128);
                                zM6070f2 = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var22);
                                objM6051Q3 = k93Var6.m6051Q();
                                if (zM6070f2) {
                                    objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                    k93Var6.m6083l0(objM6051Q3);
                                } else {
                                    objM6051Q3 = new C0274hb(w73Var22, bz0Var4, w73Var21, (byte) 14);
                                    k93Var6.m6083l0(objM6051Q3);
                                }
                                z10 = false;
                                k93Var6.m6090p(false);
                                w73Var24 = (w73) objM6051Q3;
                            }
                            rl6.m9317a(strM2880a116, pr3VarM8125e, w73Var24, z9, k93Var6, 0, 0);
                            k93Var6.m6090p(z10);
                            i11 = z10;
                        } else {
                            k93Var6.m6065c0(992655641);
                            k93Var6.m6090p(i10);
                            i11 = i10;
                        }
                        if (gk4Var5.f11328f) {
                            k93Var6.m6065c0(992700436);
                            String strM2880a117 = ec4.m2880a((dl8) ok8.f25731F0.getValue(), new Object[i11], k93Var6);
                            pr3 pr3VarM1999F6 = cp4.m1999F();
                            w73Var23 = w73Var5;
                            if (w73Var23 == null) {
                                k93Var6.m6065c0(992820095);
                                z8 = i11;
                            } else {
                                k93Var6.m6065c0(992820096);
                                zM6070f = k93Var6.m6070f(bz0Var4) | k93Var6.m6070f(w73Var21) | k93Var6.m6070f(w73Var23);
                                objM6051Q2 = k93Var6.m6051Q();
                                if (zM6070f) {
                                    objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                    k93Var6.m6083l0(objM6051Q2);
                                } else {
                                    objM6051Q2 = new C0274hb(w73Var23, bz0Var4, w73Var21, (byte) 15);
                                    k93Var6.m6083l0(objM6051Q2);
                                }
                                w73Var33 = (w73) objM6051Q2;
                                z8 = 0;
                            }
                            k93Var6.m6090p(z8);
                            rl6.m9317a(strM2880a117, pr3VarM1999F6, w73Var33, false, k93Var6, 0, 8);
                            k93Var6.m6090p(z8);
                        } else {
                            k93Var6.m6065c0(992859001);
                            k93Var6.m6090p(i11);
                        }
                        wv8.m11689h(lb5Var, 24.0f, k93Var6, true);
                    } else {
                        k93Var8.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i5 >> 6) & 14) | 100663296, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ql6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    rl6.m9318b(jk4Var, bc1Var, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, z, z2, str, w73Var7, w73Var8, w73Var9, z3, str2, w73Var10, z4, (k93) obj, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9319c(bz0 bz0Var, w73 w73Var, w73 w73Var2) {
        C0311ib c0311ib = new C0311ib(w73Var, w73Var2, (byte) 8);
        bz0Var.getClass();
        bz0Var.m1383c(true, c0311ib);
    }
}
