package p000;

import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z88 {

    /* JADX INFO: renamed from: a */
    public static final float f43022a;

    /* JADX INFO: renamed from: b */
    public static final float f43023b;

    /* JADX INFO: renamed from: c */
    public static final float f43024c;

    /* JADX INFO: renamed from: d */
    public static final long f43025d;

    static {
        x11.m11780Q(300, 0, cf2.f4164a, 2);
        f43022a = 22.0f;
        f43023b = 48.0f;
        f43024c = 24.0f;
        f43025d = yy4.m12756i(0.5f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01af  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0161  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m12900a(final ob5 ob5Var, final c98 c98Var, final w73 w73Var, final float f, final boolean z, final boolean z2, final bh1 bh1Var, final m83 m83Var, final k78 k78Var, final long j, final long j2, final float f2, final bh1 bh1Var2, k93 k93Var, final int i) {
        int i2;
        boolean z3;
        boolean zM6074h;
        Object objM6051Q;
        Object obj;
        Object objM6051Q2;
        C0585pr c0585pr;
        Object objM6051Q3;
        Object obj2;
        boolean z4;
        boolean z5;
        Object c0533oc;
        C0585pr c0585pr2;
        int i3;
        int i4;
        Object obj3;
        boolean z6;
        boolean zM6074h2;
        Object objM6051Q4;
        k93Var.m6067d0(143447414);
        int i5 = i | (k93Var.m6070f(ob5Var) ? 4 : 2) | (k93Var.m6070f(c98Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6064c(f) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6072g(z2) ? 131072 : 65536) | (k93Var.m6074h(bh1Var) ? 1048576 : 524288) | (k93Var.m6074h(m83Var) ? 8388608 : 4194304) | (k93Var.m6070f(k78Var) ? 67108864 : 33554432) | (k93Var.m6068e(j) ? 536870912 : 268435456);
        int i6 = (k93Var.m6068e(j2) ? 4 : 2) | (k93Var.m6064c(f2) ? 32 : 16) | 384 | (k93Var.m6074h(bh1Var2) ? 2048 : 1024);
        if (k93Var.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            cb7 cb7Var = h15.f12043a;
            ((e15) k93Var.m6078j(cb7Var)).getClass();
            oc5 oc5Var = oc5.f25210a;
            tf8 tf8Var = oc5.f25211b;
            tf8Var.getClass();
            ((e15) k93Var.m6078j(cb7Var)).getClass();
            tf8 tf8Var2 = oc5.f25215f;
            tf8Var2.getClass();
            ((e15) k93Var.m6078j(cb7Var)).getClass();
            int i7 = (i5 & 112) ^ 48;
            if (i7 <= 32 || !k93Var.m6070f(c98Var)) {
                i2 = i6;
                if ((i5 & 48) != 32) {
                    z3 = false;
                }
                zM6074h = z3 | k93Var.m6074h(tf8Var) | k93Var.m6074h(tf8Var2) | k93Var.m6074h(tf8Var);
                objM6051Q = k93Var.m6051Q();
                obj = ti1.f33974a;
                if (zM6074h || objM6051Q == obj) {
                    objM6051Q = new qw4(c98Var, tf8Var, tf8Var2, tf8Var);
                    k93Var.m6083l0(objM6051Q);
                }
                ni0.m7568q((w73) objM6051Q, k93Var);
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = l14.m6454a(0.0f);
                    k93Var.m6083l0(objM6051Q2);
                }
                c0585pr = (C0585pr) objM6051Q2;
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    objM6051Q3 = ni0.m7578z(k93Var);
                    k93Var.m6083l0(objM6051Q3);
                }
                obj2 = (zo1) objM6051Q3;
                boolean zM6074h3 = ((i7 <= 32 && k93Var.m6070f(c98Var)) || (i5 & 48) == 32) | k93Var.m6074h(obj2) | k93Var.m6074h(c0585pr);
                if ((i5 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zM6074h3 | z4;
                Object objM6051Q5 = k93Var.m6051Q();
                if (!z5 || objM6051Q5 == obj) {
                    c0585pr2 = c0585pr;
                    i3 = i5;
                    i4 = 0;
                    c0533oc = new C0533oc((Object) c98Var, obj2, (Object) c0585pr2, (Object) w73Var, (byte) 26);
                    k93Var.m6083l0(c0533oc);
                } else {
                    i3 = i5;
                    c0533oc = objM6051Q5;
                    c0585pr2 = c0585pr;
                    i4 = 0;
                }
                obj3 = (w73) c0533oc;
                if (z2 || !c98Var.m1637e()) {
                    z6 = i4;
                } else {
                    z6 = 1;
                }
                zM6074h2 = k93Var.m6074h(c0585pr2) | k93Var.m6070f(obj3);
                objM6051Q4 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q4 == obj) {
                    objM6051Q4 = new C0177ep(obj3, c0585pr2, null, (byte) 22);
                    k93Var.m6083l0(objM6051Q4);
                }
                C0863x8.m11962i(i4, (m83) objM6051Q4, k93Var, z6);
                int i8 = i3 >> 6;
                int i9 = ((i3 << 3) & 524272) | (3670016 & i8) | (i8 & 29360128);
                int i10 = i2 << 24;
                int i11 = i9 | (234881024 & i10) | (i10 & 1879048192);
                int i12 = i3 >> 15;
                m12901b(((Number) c0585pr2.m8478e()).floatValue(), ob5Var, c98Var, w73Var, f, z, k78Var, j, j2, f2, bh1Var, m83Var, bh1Var2, k93Var, i11, 6 | (i12 & 112) | (i12 & 896) | (i2 & 7168));
            } else {
                i2 = i6;
            }
            z3 = true;
            zM6074h = z3 | k93Var.m6074h(tf8Var) | k93Var.m6074h(tf8Var2) | k93Var.m6074h(tf8Var);
            objM6051Q = k93Var.m6051Q();
            obj = ti1.f33974a;
            if (zM6074h) {
                objM6051Q = new qw4(c98Var, tf8Var, tf8Var2, tf8Var);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new qw4(c98Var, tf8Var, tf8Var2, tf8Var);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7568q((w73) objM6051Q, k93Var);
            objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = l14.m6454a(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            c0585pr = (C0585pr) objM6051Q2;
            objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q3);
            }
            obj2 = (zo1) objM6051Q3;
            boolean zM6074h4 = ((i7 <= 32 && k93Var.m6070f(c98Var)) || (i5 & 48) == 32) | k93Var.m6074h(obj2) | k93Var.m6074h(c0585pr);
            if ((i5 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zM6074h4 | z4;
            Object objM6051Q6 = k93Var.m6051Q();
            if (z5) {
                c0585pr2 = c0585pr;
                i3 = i5;
                i4 = 0;
                c0533oc = new C0533oc((Object) c98Var, obj2, (Object) c0585pr2, (Object) w73Var, (byte) 26);
                k93Var.m6083l0(c0533oc);
            } else {
                c0585pr2 = c0585pr;
                i3 = i5;
                i4 = 0;
                c0533oc = new C0533oc((Object) c98Var, obj2, (Object) c0585pr2, (Object) w73Var, (byte) 26);
                k93Var.m6083l0(c0533oc);
            }
            obj3 = (w73) c0533oc;
            if (z2) {
                z6 = i4;
            } else {
                z6 = i4;
            }
            zM6074h2 = k93Var.m6074h(c0585pr2) | k93Var.m6070f(obj3);
            objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2) {
                objM6051Q4 = new C0177ep(obj3, c0585pr2, null, (byte) 22);
                k93Var.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new C0177ep(obj3, c0585pr2, null, (byte) 22);
                k93Var.m6083l0(objM6051Q4);
            }
            C0863x8.m11962i(i4, (m83) objM6051Q4, k93Var, z6);
            int i13 = i3 >> 6;
            int i14 = ((i3 << 3) & 524272) | (3670016 & i13) | (i13 & 29360128);
            int i15 = i2 << 24;
            int i16 = i14 | (234881024 & i15) | (i15 & 1879048192);
            int i17 = i3 >> 15;
            m12901b(((Number) c0585pr2.m8478e()).floatValue(), ob5Var, c98Var, w73Var, f, z, k78Var, j, j2, f2, bh1Var, m83Var, bh1Var2, k93Var, i16, 6 | (i17 & 112) | (i17 & 896) | (i2 & 7168));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(c98Var, w73Var, f, z, z2, bh1Var, m83Var, k78Var, j, j2, f2, bh1Var2, i) { // from class: t88

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ c98 f33547j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f33548k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ float f33549l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f33550m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f33551n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ bh1 f33552o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ m83 f33553p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ k78 f33554q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ long f33555r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ long f33556s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ float f33557t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ bh1 f33558u;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM4828F = i15.m4828F(1);
                    z88.m12900a(this.f33546i, this.f33547j, this.f33548k, this.f33549l, this.f33550m, this.f33551n, this.f33552o, this.f33553p, this.f33554q, this.f33555r, this.f33556s, this.f33557t, this.f33558u, (k93) obj4, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0267  */
    /* JADX INFO: renamed from: b */
    public static final void m12901b(final float f, final ob5 ob5Var, final c98 c98Var, final w73 w73Var, final float f2, final boolean z, final k78 k78Var, final long j, final long j2, final float f3, final bh1 bh1Var, final m83 m83Var, final bh1 bh1Var2, k93 k93Var, final int i, final int i2) {
        int i3;
        int i4;
        Object v88Var;
        int i5;
        w73 w73Var2;
        zo1 zo1Var;
        boolean z2;
        Object objM6051Q;
        final c98 c98Var2 = c98Var;
        k93Var.m6067d0(-1300295990);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6064c(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(c98Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6064c(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= k93Var.m6072g(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= k93Var.m6070f(k78Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6068e(j) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6068e(j2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6064c(f3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6064c(0.0f) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6074h(bh1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6074h(m83Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(bh1Var2) ? 2048 : 1024;
        }
        int i6 = i4;
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            String strM3346n = f95.m3346n(R.string.m3c_bottom_sheet_pane_title, k93Var);
            ((e15) k93Var.m6078j(h15.f12043a)).getClass();
            oc5 oc5Var = oc5.f25210a;
            tf8 tf8Var = oc5.f25211b;
            tf8Var.getClass();
            zj9 zj9Var = (zj9) k93Var.m6078j(oj1.f25537t);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            k99 k99Var = AbstractC0205fg.f9336a;
            C0723tg c0723tg = c98Var2.f3937e;
            C0723tg c0723tg2 = c98Var2.f3937e;
            int i7 = (i3 & 896) ^ 384;
            boolean z3 = (i7 > 256 && k93Var.m6070f(c98Var2)) || (i3 & 384) == 256;
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z3 || objM6051Q2 == obj) {
                objM6051Q2 = new s88(c98Var2, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            id8 id8VarM3500a = AbstractC0205fg.m3500a(c0723tg, (y73) objM6051Q2, tf8Var, k93Var, AbstractC0205fg.f9338c << 9);
            boolean zM6070f = k93Var.m6070f(id8VarM3500a) | ((i7 > 256 && k93Var.m6070f(c98Var2)) || (i3 & 384) == 256) | k93Var.m6070f(zj9Var) | k93Var.m6070f(e42Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj) {
                i5 = i3;
                v88Var = new v88(zj9Var, c98Var2, e42Var, id8VarM3500a, w73Var);
                c98Var2 = c98Var2;
                w73Var2 = w73Var;
                k93Var.m6083l0(v88Var);
            } else {
                i5 = i3;
                v88Var = objM6051Q3;
                w73Var2 = w73Var;
            }
            v88 v88Var2 = (v88) v88Var;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q4);
            }
            zo1 zo1Var2 = (zo1) objM6051Q4;
            boolean zM6074h = ((i7 > 256 && k93Var.m6070f(c98Var2)) || (i5 & 384) == 256) | k93Var.m6074h(zo1Var2) | ((i5 & 7168) == 2048);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h || objM6051Q5 == obj) {
                objM6051Q5 = new cb5(c98Var2, zo1Var2, w73Var2, (byte) 3);
                k93Var.m6083l0(objM6051Q5);
            }
            final w73 w73Var3 = (w73) objM6051Q5;
            ob5 ob5VarM7962f = ob8.m7962f(ob8.m7975s(ob5Var, 0.0f, f2, 1), 1.0f);
            ob5 ob5VarM13011K = lb5.f19503i;
            if (z) {
                k93Var.m6065c0(251170029);
                if (i7 <= 256 || !k93Var.m6070f(c98Var2)) {
                    zo1Var = zo1Var2;
                    if ((i5 & 384) != 256) {
                        z2 = false;
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z2 || objM6051Q == obj) {
                        objM6051Q = new y88(c98Var2, v88Var2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5VarM13011K = zl5.m13011K(ob5VarM13011K, (yj5) objM6051Q, null);
                    k93Var.m6090p(false);
                } else {
                    zo1Var = zo1Var2;
                }
                z2 = true;
                objM6051Q = k93Var.m6051Q();
                if (z2) {
                    objM6051Q = new y88(c98Var2, v88Var2);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new y88(c98Var2, v88Var2);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM13011K = zl5.m13011K(ob5VarM13011K, (yj5) objM6051Q, null);
                k93Var.m6090p(false);
            } else {
                zo1Var = zo1Var2;
                k93Var.m6065c0(251184850);
                k93Var.m6090p(false);
            }
            ob5 ob5VarMo6714D = ob5VarM7962f.mo6714D(ob5VarM13011K);
            boolean z4 = (i7 > 256 && k93Var.m6070f(c98Var2)) || (i5 & 384) == 256;
            Object objM6051Q6 = k93Var.m6051Q();
            if (z4 || objM6051Q6 == obj) {
                objM6051Q6 = new pt3((Object) c98Var2, (byte) 23);
                k93Var.m6083l0(objM6051Q6);
            }
            ob5 ob5VarM4765W = hz0.m4765W(mr9.m7309q(ob5VarMo6714D, c0723tg2, (m83) objM6051Q6), c0723tg2, z && c98Var2.m1635c() != d98.f5742i, v88Var2);
            boolean zM6070f2 = k93Var.m6070f(strM3346n);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q7 == obj) {
                objM6051Q7 = new s87(strM3346n, (byte) 7);
                k93Var.m6083l0(objM6051Q7);
            }
            final zo1 zo1Var3 = zo1Var;
            int i8 = i5 >> 15;
            to8.m10351a(z14.m12788B(z14.m12788B(e38.m2744b(ob5VarM4765W, false, (y73) objM6051Q7), new ks1((Object) c98Var2, f, (byte) 8)), new s88(c98Var2, (byte) 0)), k78Var, j, j2, f3, 0.0f, null, e72.m2831y(623721295, new m83() { // from class: q88
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM12788B = z14.m12788B(yb4.m12570D(ob8.m7962f(lb5Var, 1.0f), (fm9) m83Var.mo5o(k93Var2, 0)), new s50(f, (byte) 7));
                        c98 c98Var3 = c98Var2;
                        ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM12788B, new s88(c98Var3, (byte) 1));
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM12788B2);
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
                        bh1 bh1Var3 = bh1Var;
                        if (bh1Var3 != null) {
                            k93Var2.m6065c0(611696255);
                            String strM3346n2 = f95.m3346n(R.string.m3c_bottom_sheet_collapse_description, k93Var2);
                            String strM3346n3 = f95.m3346n(R.string.m3c_bottom_sheet_dismiss_description, k93Var2);
                            String strM3346n4 = f95.m3346n(R.string.m3c_bottom_sheet_expand_description, k93Var2);
                            boolean zM6070f3 = k93Var2.m6070f(c98Var3);
                            w73 w73Var4 = w73Var3;
                            boolean zM6070f4 = zM6070f3 | k93Var2.m6070f(w73Var4);
                            zo1 zo1Var4 = zo1Var3;
                            boolean zM6074h2 = zM6070f4 | k93Var2.m6074h(zo1Var4);
                            Object objM6051Q8 = k93Var2.m6051Q();
                            C0769up c0769up = ti1.f33974a;
                            if (zM6074h2 || objM6051Q8 == c0769up) {
                                objM6051Q8 = new cb5(c98Var3, w73Var4, zo1Var4);
                                k93Var2.m6083l0(objM6051Q8);
                            }
                            ob5 ob5VarM2498q = ds7.m2498q(lb5Var, false, null, null, (w73) objM6051Q8, 15);
                            boolean z5 = z;
                            boolean zM6072g = k93Var2.m6072g(z5) | k93Var2.m6070f(c98Var3) | k93Var2.m6070f(strM3346n3) | k93Var2.m6070f(w73Var4) | k93Var2.m6070f(strM3346n4) | k93Var2.m6074h(zo1Var4) | k93Var2.m6070f(strM3346n2);
                            Object objM6051Q9 = k93Var2.m6051Q();
                            if (zM6072g || objM6051Q9 == c0769up) {
                                kk2 kk2Var = new kk2(z5, c98Var3, strM3346n3, strM3346n4, strM3346n2, w73Var4, zo1Var4, (byte) 1);
                                k93Var2.m6083l0(kk2Var);
                                objM6051Q9 = kk2Var;
                            }
                            z88.m12902c(e38.m2744b(ob5VarM2498q, true, (y73) objM6051Q9), bh1Var3, k93Var2, 0);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(614062237);
                            k93Var2.m6090p(false);
                        }
                        bh1Var2.mo25g(yc1.f41668a, k93Var2, 6);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, (i8 & 112) | 12582912 | (i8 & 896) | (i8 & 7168) | (i8 & 57344) | ((i6 << 15) & 458752), 64);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: r88
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    z88.m12901b(f, ob5Var, c98Var, w73Var, f2, z, k78Var, j, j2, f3, bh1Var, m83Var, bh1Var2, (k93) obj2, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12902c(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(1361920385);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6074h(bh1Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            String strM3346n = f95.m3346n(R.string.m3c_bottom_sheet_drag_handle_description, k93Var);
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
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
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            iw5 iw5Var = l09.f18895a;
            int iMo849H0 = ((e42) k93Var.m6078j(oj1.f25525h)).mo849H0(4.0f);
            long jM5718a = ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5718a();
            boolean zM6066d = k93Var.m6066d(iMo849H0) | k93Var.m6068e(jM5718a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6066d || objM6051Q == obj) {
                objM6051Q = new m09(iMo849H0, jM5718a);
                k93Var.m6083l0(objM6051Q);
            }
            m09 m09Var = (m09) objM6051Q;
            tf5 tf5Var = pw0.f27998a;
            boolean zM6072g = k93Var.m6072g(false) | k93Var.m6070f(tf5Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6072g || objM6051Q2 == obj) {
                objM6051Q2 = new o09(tf5Var);
                k93Var.m6083l0(objM6051Q2);
            }
            l09.m6441b(m09Var, e72.m2831y(1497042086, new C0793vc(strM3346n, (byte) 23), k93Var), (o09) objM6051Q2, ob5Var, false, bh1Var, k93Var, ((i2 << 9) & 7168) | 48 | ((i2 << 21) & 234881024));
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c78(ob5Var, bh1Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m12903d(ar7 ar7Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ar7Var.f1570z >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (i15.m4843m(0.0f, Math.min(ar7Var.f1547B.mo184b() * f43023b, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    /* JADX INFO: renamed from: e */
    public static final float m12904e(ar7 ar7Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ar7Var.f1570z & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (i15.m4843m(0.0f, Math.min(ar7Var.f1547B.mo184b() * f43024c, fIntBitsToFloat), f) / fIntBitsToFloat);
    }
}
