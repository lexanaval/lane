package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v43 {

    /* JADX INFO: renamed from: a */
    public static final List f36525a = zl5.m13005E(new pe8(jo7.m5801h(4282068005L), 4577458660589961216L, 1.25f, 0.54f, 0.68f), new pe8(jo7.m5801h(4281611567L), -4745713143308405965L, 1.25f, 0.4f, 0.72f), new pe8(jo7.m5801h(4281939496L), 4576377797723270676L, 1.25f, 0.47f, 0.6f), new pe8(jo7.m5801h(4281019686L), 4522334602199186801L, 1.05f, 0.36f, 0.42f));

    /* JADX INFO: renamed from: b */
    public static final C0964zz f36526b = new C0964zz(0.0f, false, new C0161e9((Object) new lx0(0.2f), (byte) 1));

    /* JADX INFO: renamed from: a */
    public static final void m10948a(final float f, final float f2, ob5 ob5Var, final w73 w73Var, final w73 w73Var2, final jy7 jy7Var, final bh1 bh1Var, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        ob5 ob5Var3;
        k93Var.m6067d0(549742371);
        int i2 = i | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6064c(f2) ? 32 : 16) | 384 | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6070f(jy7Var) ? 131072 : 65536) | (k93Var.m6074h(bh1Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
            }
            k93Var.m6091q();
            m10949b(f, f2, ob5Var3, e72.m2831y(-796881124, new s43(w73Var2, bh1Var), k93Var), jy7Var, e72.m2831y(1726460746, new C0756uc(w73Var, (byte) 10), k93Var), k93Var, (i2 & 14) | 199680 | (i2 & 112) | 384 | ((i2 >> 3) & 57344));
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, ob5Var2, w73Var, w73Var2, jy7Var, bh1Var, i) { // from class: t43

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f33339i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f33340j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f33341k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ w73 f33342l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f33343m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ jy7 f33344n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ bh1 f33345o;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    v43.m10948a(this.f33339i, this.f33340j, this.f33341k, this.f33342l, this.f33343m, this.f33344n, this.f33345o, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10949b(final float f, final float f2, final ob5 ob5Var, final bh1 bh1Var, final jy7 jy7Var, final bh1 bh1Var2, k93 k93Var, final int i) {
        int i2;
        k93Var.m6067d0(-1539018415);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6064c(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6064c(f2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(jy7Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var2) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            ob5 ob5VarM7533T = ni0.m7533T(ld0.m6747Q(ni0.m7533T(ob8.m7960d(ob5Var, 1.0f), 0.0f, 0.0f, 0.0f, f2, 7), jy7Var, false, 14), 0.0f, f, 0.0f, 0.0f, 13);
            kx0 kx0Var = fv7.f10118w;
            xc1 xc1VarM11457a = wc1.m11457a(f36526b, kx0Var, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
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
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5.f19503i, 1.0f), 26.0f, 24.0f);
            int i3 = ((i2 >> 6) & 7168) | 390;
            int i4 = i2;
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, kx0Var, k93Var, 48);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            bh1Var2.mo25g(yc1.f41668a, k93Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            k93Var.m6090p(true);
            if (bh1Var == null) {
                k93Var.m6065c0(-1176960526);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-453608465);
                ml1.m7230r((i4 >> 9) & 14, bh1Var, k93Var, false);
            }
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: u43
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v43.m10949b(f, f2, ob5Var, bh1Var, jy7Var, bh1Var2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
