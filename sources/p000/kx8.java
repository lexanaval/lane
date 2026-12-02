package p000;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kx8 extends nb5 implements ke4, kd2, f38 {

    /* JADX INFO: renamed from: A */
    public boolean f18801A;

    /* JADX INFO: renamed from: B */
    public int f18802B;

    /* JADX INFO: renamed from: C */
    public int f18803C;

    /* JADX INFO: renamed from: D */
    public lc1 f18804D;

    /* JADX INFO: renamed from: E */
    public HashMap f18805E;

    /* JADX INFO: renamed from: F */
    public wx5 f18806F;

    /* JADX INFO: renamed from: G */
    public ix8 f18807G;

    /* JADX INFO: renamed from: H */
    public jx8 f18808H;

    /* JADX INFO: renamed from: w */
    public String f18809w;

    /* JADX INFO: renamed from: x */
    public lx8 f18810x;

    /* JADX INFO: renamed from: y */
    public j03 f18811y;

    /* JADX INFO: renamed from: z */
    public int f18812z;

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        wx5 wx5VarM6417n1;
        if (this.f23514v) {
            jx8 jx8Var = this.f18808H;
            if (jx8Var == null) {
                wx5VarM6417n1 = m6417n1();
            } else {
                if (!jx8Var.f16990c) {
                    jx8Var = null;
                }
                if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                    wx5VarM6417n1 = m6417n1();
                }
            }
            C0692sm c0692sm = wx5VarM6417n1.f39420j;
            if (c0692sm == null) {
                vy3.m11158b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.f18806F + ", textSubstitution=" + this.f18808H + ")");
                fr2.m3617p();
                return;
            }
            x61 x61VarM7923v = ve4Var.f36969i.f301j.m7923v();
            boolean z = wx5VarM6417n1.f39421k;
            if (z) {
                long j = wx5VarM6417n1.f39422l;
                x61VarM7923v.mo9341i();
                x61VarM7923v.mo9346n(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                lx8 lx8Var = this.f18810x;
                ff8 ff8Var = lx8Var.f20533a;
                ms8 ms8Var = ff8Var.f9328m;
                if (ms8Var == null) {
                    ms8Var = ms8.f22727b;
                }
                ms8 ms8Var2 = ms8Var;
                g78 g78Var = ff8Var.f9329n;
                if (g78Var == null) {
                    g78Var = g78.f10681d;
                }
                g78 g78Var2 = g78Var;
                nd2 nd2Var = ff8Var.f9331p;
                if (nd2Var == null) {
                    nd2Var = uu2.f36135a;
                }
                nd2 nd2Var2 = nd2Var;
                o01 o01VarM7013b = lx8Var.m7013b();
                if (o01VarM7013b != null) {
                    c0692sm.m9901f(x61VarM7923v, o01VarM7013b, lx8Var.f20533a.f9316a.mo2153a(), g78Var2, ms8Var2, nd2Var2);
                } else {
                    lc1 lc1Var = this.f18804D;
                    long jMo4293a = lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i;
                    if (jMo4293a == 16) {
                        jMo4293a = lx8Var.m7014c() != 16 ? lx8Var.m7014c() : bc1.f2448b;
                    }
                    c0692sm.m9900e(x61VarM7923v, jMo4293a, g78Var2, ms8Var2, nd2Var2);
                }
            } finally {
                if (z) {
                    x61VarM7923v.mo9349q();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000f  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        wx5 wx5VarM6417n1;
        jx8 jx8Var = this.f18808H;
        if (jx8Var == null) {
            wx5VarM6417n1 = m6417n1();
        } else {
            if (!jx8Var.f16990c) {
                jx8Var = null;
            }
            if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                wx5VarM6417n1 = m6417n1();
            }
        }
        wx5VarM6417n1.m11711c(xu4Var);
        return nv4.m7746e(((C0840wm) wx5VarM6417n1.m11712d(xu4Var.getLayoutDirection())).m11588b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [y73] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ix8] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        ix8 ix8Var = this.f18807G;
        ?? r0 = ix8Var;
        if (ix8Var == null) {
            final byte b = 0;
            ?? r1 = new y73(this) { // from class: ix8

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ kx8 f15349j;

                {
                    this.f15349j = this;
                }

                /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
                /* JADX WARN: Code duplicated, block: B:34:0x013e  */
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    sw8 sw8Var;
                    u15 u15Var;
                    byte b2 = b;
                    sw8 sw8Var2 = null;
                    boolean z = true;
                    kx8 kx8Var = this.f15349j;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            wx5 wx5VarM6417n1 = kx8Var.m6417n1();
                            lx8 lx8Var = kx8Var.f18810x;
                            lc1 lc1Var = kx8Var.f18804D;
                            lx8 lx8VarM7012f = lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                            ce4 ce4Var = wx5VarM6417n1.f39425o;
                            if (ce4Var == null || (u15Var = wx5VarM6417n1.f39419i) == null) {
                                sw8Var = null;
                            } else {
                                C0699st c0699st = new C0699st(wx5VarM6417n1.f39411a);
                                if (wx5VarM6417n1.f39420j == null || wx5VarM6417n1.f39424n == null) {
                                    sw8Var = null;
                                } else {
                                    long j = wx5VarM6417n1.f39426p & (-8589934589L);
                                    int i = wx5VarM6417n1.f39416f;
                                    boolean z2 = wx5VarM6417n1.f39415e;
                                    int i2 = wx5VarM6417n1.f39414d;
                                    j03 j03Var = wx5VarM6417n1.f39413c;
                                    wn2 wn2Var = wn2.f38991i;
                                    sw8Var = new sw8(new rw8(c0699st, lx8VarM7012f, wn2Var, i, z2, i2, u15Var, ce4Var, j03Var, j), new fd5(new dc1(c0699st, lx8VarM7012f, wn2Var, u15Var, j03Var, z2), j, wx5VarM6417n1.f39416f, wx5VarM6417n1.f39414d), wx5VarM6417n1.f39422l);
                                }
                            }
                            if (sw8Var != null) {
                                list.add(sw8Var);
                                sw8Var2 = sw8Var;
                            }
                            if (sw8Var2 == null) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            String str = ((C0699st) obj).f32825j;
                            jx8 jx8Var = kx8Var.f18808H;
                            if (jx8Var == null) {
                                jx8 jx8Var2 = new jx8(kx8Var.f18809w, str);
                                wx5 wx5Var = new wx5(str, kx8Var.f18810x, kx8Var.f18811y, kx8Var.f18812z, kx8Var.f18801A, kx8Var.f18802B, kx8Var.f18803C);
                                wx5Var.m11711c(kx8Var.m6417n1().f39419i);
                                jx8Var2.f16991d = wx5Var;
                                kx8Var.f18808H = jx8Var2;
                            } else if (!z14.m12812k(str, jx8Var.f16989b)) {
                                jx8Var.f16989b = str;
                                wx5 wx5Var2 = jx8Var.f16991d;
                                if (wx5Var2 != null) {
                                    lx8 lx8Var2 = kx8Var.f18810x;
                                    j03 j03Var2 = kx8Var.f18811y;
                                    int i3 = kx8Var.f18812z;
                                    boolean z3 = kx8Var.f18801A;
                                    int i4 = kx8Var.f18802B;
                                    int i5 = kx8Var.f18803C;
                                    wx5Var2.f39411a = str;
                                    wx5Var2.f39412b = lx8Var2;
                                    wx5Var2.f39413c = j03Var2;
                                    wx5Var2.f39414d = i3;
                                    wx5Var2.f39415e = z3;
                                    wx5Var2.f39416f = i4;
                                    wx5Var2.f39417g = i5;
                                    wx5Var2.f39429s = (wx5Var2.f39429s << 2) | 2;
                                    wx5Var2.f39420j = null;
                                    wx5Var2.f39424n = null;
                                    wx5Var2.f39425o = null;
                                    wx5Var2.f39427q = -1;
                                    wx5Var2.f39428r = -1;
                                    wx5Var2.f39426p = ol1.m8078h(0, 0, 0, 0);
                                    wx5Var2.f39422l = 0L;
                                    wx5Var2.f39421k = false;
                                }
                            }
                            tt4.m10367B(kx8Var);
                            yb4.m12594x(kx8Var);
                            x11.m11768C(kx8Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            jx8 jx8Var3 = kx8Var.f18808H;
                            if (jx8Var3 != null) {
                                jx8Var3.f16990c = zBooleanValue;
                                tt4.m10367B(kx8Var);
                                yb4.m12594x(kx8Var);
                                x11.m11768C(kx8Var);
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.f18807G = r1;
            r0 = r1;
        }
        C0699st c0699st = new C0699st(this.f18809w);
        z64[] z64VarArr = m38.f20786a;
        o38Var.mo1515a(l38.f19054C, zl5.m13004D(c0699st));
        jx8 jx8Var = this.f18808H;
        if (jx8Var != null) {
            boolean z = jx8Var.f16990c;
            n38 n38Var = l38.f19056E;
            z64[] z64VarArr2 = m38.f20786a;
            z64 z64Var = z64VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(z);
            n38Var.getClass();
            o38Var.mo1515a(n38Var, boolValueOf);
            C0699st c0699st2 = new C0699st(jx8Var.f16989b);
            n38 n38Var2 = l38.f19055D;
            z64 z64Var2 = z64VarArr2[16];
            n38Var2.getClass();
            o38Var.mo1515a(n38Var2, c0699st2);
        }
        final byte b2 = 1;
        o38Var.mo1515a(b38.f2026l, new C0191f2(null, new y73(this) { // from class: ix8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ kx8 f15349j;

            {
                this.f15349j = this;
            }

            /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
            /* JADX WARN: Code duplicated, block: B:34:0x013e  */
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                sw8 sw8Var;
                u15 u15Var;
                byte b3 = b2;
                sw8 sw8Var2 = null;
                boolean z2 = true;
                kx8 kx8Var = this.f15349j;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        wx5 wx5VarM6417n1 = kx8Var.m6417n1();
                        lx8 lx8Var = kx8Var.f18810x;
                        lc1 lc1Var = kx8Var.f18804D;
                        lx8 lx8VarM7012f = lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                        ce4 ce4Var = wx5VarM6417n1.f39425o;
                        if (ce4Var == null || (u15Var = wx5VarM6417n1.f39419i) == null) {
                            sw8Var = null;
                        } else {
                            C0699st c0699st3 = new C0699st(wx5VarM6417n1.f39411a);
                            if (wx5VarM6417n1.f39420j == null || wx5VarM6417n1.f39424n == null) {
                                sw8Var = null;
                            } else {
                                long j = wx5VarM6417n1.f39426p & (-8589934589L);
                                int i = wx5VarM6417n1.f39416f;
                                boolean z3 = wx5VarM6417n1.f39415e;
                                int i2 = wx5VarM6417n1.f39414d;
                                j03 j03Var = wx5VarM6417n1.f39413c;
                                wn2 wn2Var = wn2.f38991i;
                                sw8Var = new sw8(new rw8(c0699st3, lx8VarM7012f, wn2Var, i, z3, i2, u15Var, ce4Var, j03Var, j), new fd5(new dc1(c0699st3, lx8VarM7012f, wn2Var, u15Var, j03Var, z3), j, wx5VarM6417n1.f39416f, wx5VarM6417n1.f39414d), wx5VarM6417n1.f39422l);
                            }
                        }
                        if (sw8Var != null) {
                            list.add(sw8Var);
                            sw8Var2 = sw8Var;
                        }
                        if (sw8Var2 == null) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        String str = ((C0699st) obj).f32825j;
                        jx8 jx8Var2 = kx8Var.f18808H;
                        if (jx8Var2 == null) {
                            jx8 jx8Var3 = new jx8(kx8Var.f18809w, str);
                            wx5 wx5Var = new wx5(str, kx8Var.f18810x, kx8Var.f18811y, kx8Var.f18812z, kx8Var.f18801A, kx8Var.f18802B, kx8Var.f18803C);
                            wx5Var.m11711c(kx8Var.m6417n1().f39419i);
                            jx8Var3.f16991d = wx5Var;
                            kx8Var.f18808H = jx8Var3;
                        } else if (!z14.m12812k(str, jx8Var2.f16989b)) {
                            jx8Var2.f16989b = str;
                            wx5 wx5Var2 = jx8Var2.f16991d;
                            if (wx5Var2 != null) {
                                lx8 lx8Var2 = kx8Var.f18810x;
                                j03 j03Var2 = kx8Var.f18811y;
                                int i3 = kx8Var.f18812z;
                                boolean z4 = kx8Var.f18801A;
                                int i4 = kx8Var.f18802B;
                                int i5 = kx8Var.f18803C;
                                wx5Var2.f39411a = str;
                                wx5Var2.f39412b = lx8Var2;
                                wx5Var2.f39413c = j03Var2;
                                wx5Var2.f39414d = i3;
                                wx5Var2.f39415e = z4;
                                wx5Var2.f39416f = i4;
                                wx5Var2.f39417g = i5;
                                wx5Var2.f39429s = (wx5Var2.f39429s << 2) | 2;
                                wx5Var2.f39420j = null;
                                wx5Var2.f39424n = null;
                                wx5Var2.f39425o = null;
                                wx5Var2.f39427q = -1;
                                wx5Var2.f39428r = -1;
                                wx5Var2.f39426p = ol1.m8078h(0, 0, 0, 0);
                                wx5Var2.f39422l = 0L;
                                wx5Var2.f39421k = false;
                            }
                        }
                        tt4.m10367B(kx8Var);
                        yb4.m12594x(kx8Var);
                        x11.m11768C(kx8Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        jx8 jx8Var4 = kx8Var.f18808H;
                        if (jx8Var4 != null) {
                            jx8Var4.f16990c = zBooleanValue;
                            tt4.m10367B(kx8Var);
                            yb4.m12594x(kx8Var);
                            x11.m11768C(kx8Var);
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        o38Var.mo1515a(b38.f2027m, new C0191f2(null, new y73(this) { // from class: ix8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ kx8 f15349j;

            {
                this.f15349j = this;
            }

            /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
            /* JADX WARN: Code duplicated, block: B:34:0x013e  */
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                sw8 sw8Var;
                u15 u15Var;
                byte b4 = b3;
                sw8 sw8Var2 = null;
                boolean z2 = true;
                kx8 kx8Var = this.f15349j;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        wx5 wx5VarM6417n1 = kx8Var.m6417n1();
                        lx8 lx8Var = kx8Var.f18810x;
                        lc1 lc1Var = kx8Var.f18804D;
                        lx8 lx8VarM7012f = lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                        ce4 ce4Var = wx5VarM6417n1.f39425o;
                        if (ce4Var == null || (u15Var = wx5VarM6417n1.f39419i) == null) {
                            sw8Var = null;
                        } else {
                            C0699st c0699st3 = new C0699st(wx5VarM6417n1.f39411a);
                            if (wx5VarM6417n1.f39420j == null || wx5VarM6417n1.f39424n == null) {
                                sw8Var = null;
                            } else {
                                long j = wx5VarM6417n1.f39426p & (-8589934589L);
                                int i = wx5VarM6417n1.f39416f;
                                boolean z3 = wx5VarM6417n1.f39415e;
                                int i2 = wx5VarM6417n1.f39414d;
                                j03 j03Var = wx5VarM6417n1.f39413c;
                                wn2 wn2Var = wn2.f38991i;
                                sw8Var = new sw8(new rw8(c0699st3, lx8VarM7012f, wn2Var, i, z3, i2, u15Var, ce4Var, j03Var, j), new fd5(new dc1(c0699st3, lx8VarM7012f, wn2Var, u15Var, j03Var, z3), j, wx5VarM6417n1.f39416f, wx5VarM6417n1.f39414d), wx5VarM6417n1.f39422l);
                            }
                        }
                        if (sw8Var != null) {
                            list.add(sw8Var);
                            sw8Var2 = sw8Var;
                        }
                        if (sw8Var2 == null) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        String str = ((C0699st) obj).f32825j;
                        jx8 jx8Var2 = kx8Var.f18808H;
                        if (jx8Var2 == null) {
                            jx8 jx8Var3 = new jx8(kx8Var.f18809w, str);
                            wx5 wx5Var = new wx5(str, kx8Var.f18810x, kx8Var.f18811y, kx8Var.f18812z, kx8Var.f18801A, kx8Var.f18802B, kx8Var.f18803C);
                            wx5Var.m11711c(kx8Var.m6417n1().f39419i);
                            jx8Var3.f16991d = wx5Var;
                            kx8Var.f18808H = jx8Var3;
                        } else if (!z14.m12812k(str, jx8Var2.f16989b)) {
                            jx8Var2.f16989b = str;
                            wx5 wx5Var2 = jx8Var2.f16991d;
                            if (wx5Var2 != null) {
                                lx8 lx8Var2 = kx8Var.f18810x;
                                j03 j03Var2 = kx8Var.f18811y;
                                int i3 = kx8Var.f18812z;
                                boolean z4 = kx8Var.f18801A;
                                int i4 = kx8Var.f18802B;
                                int i5 = kx8Var.f18803C;
                                wx5Var2.f39411a = str;
                                wx5Var2.f39412b = lx8Var2;
                                wx5Var2.f39413c = j03Var2;
                                wx5Var2.f39414d = i3;
                                wx5Var2.f39415e = z4;
                                wx5Var2.f39416f = i4;
                                wx5Var2.f39417g = i5;
                                wx5Var2.f39429s = (wx5Var2.f39429s << 2) | 2;
                                wx5Var2.f39420j = null;
                                wx5Var2.f39424n = null;
                                wx5Var2.f39425o = null;
                                wx5Var2.f39427q = -1;
                                wx5Var2.f39428r = -1;
                                wx5Var2.f39426p = ol1.m8078h(0, 0, 0, 0);
                                wx5Var2.f39422l = 0L;
                                wx5Var2.f39421k = false;
                            }
                        }
                        tt4.m10367B(kx8Var);
                        yb4.m12594x(kx8Var);
                        x11.m11768C(kx8Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        jx8 jx8Var4 = kx8Var.f18808H;
                        if (jx8Var4 != null) {
                            jx8Var4.f16990c = zBooleanValue;
                            tt4.m10367B(kx8Var);
                            yb4.m12594x(kx8Var);
                            x11.m11768C(kx8Var);
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        o38Var.mo1515a(b38.f2028n, new C0191f2(null, new mw7(this, (byte) 18)));
        m38.m7083a(o38Var, r0);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x0005, B:5:0x0009, B:9:0x0010, B:12:0x0018, B:14:0x0027, B:15:0x002a, B:17:0x0035, B:19:0x003c, B:20:0x0044, B:21:0x006e, B:11:0x0014), top: B:27:0x0005 }] */
    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        wx5 wx5VarM6417n1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            jx8 jx8Var = this.f18808H;
            if (jx8Var == null) {
                wx5VarM6417n1 = m6417n1();
            } else {
                if (!jx8Var.f16990c) {
                    jx8Var = null;
                }
                if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                    wx5VarM6417n1 = m6417n1();
                }
            }
            wx5VarM6417n1.m11711c(u15Var);
            boolean zM11710b = wx5VarM6417n1.m11710b(j, u15Var.getLayoutDirection());
            C0840wm c0840wm = wx5VarM6417n1.f39424n;
            if (c0840wm != null) {
                c0840wm.m11587a();
            }
            C0692sm c0692sm = wx5VarM6417n1.f39420j;
            c0692sm.getClass();
            qw8 qw8Var = c0692sm.f32532d;
            long j2 = wx5VarM6417n1.f39422l;
            if (zM11710b) {
                yb4.m12593w(this);
                HashMap map = this.f18805E;
                if (map == null) {
                    map = new HashMap(2);
                    this.f18805E = map;
                }
                map.put(AbstractC0796vf.f36988a, Integer.valueOf(Math.round(qw8Var.m8999d(0) + 0.0f)));
                map.put(AbstractC0796vf.f36989b, Integer.valueOf(Math.round(qw8Var.m8999d(qw8Var.f29479g - 1) + 0.0f)));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            l36 l36VarMo30s = o15Var.mo30s(e65.m2771B(i, i, i2, i2));
            HashMap map2 = this.f18805E;
            map2.getClass();
            return u15Var.mo7507T(i, i2, map2, new C0077c0(l36VarMo30s, (byte) 23));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000f  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        wx5 wx5VarM6417n1;
        jx8 jx8Var = this.f18808H;
        if (jx8Var == null) {
            wx5VarM6417n1 = m6417n1();
        } else {
            if (!jx8Var.f16990c) {
                jx8Var = null;
            }
            if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                wx5VarM6417n1 = m6417n1();
            }
        }
        wx5VarM6417n1.m11711c(xu4Var);
        return nv4.m7746e(((C0840wm) wx5VarM6417n1.m11712d(xu4Var.getLayoutDirection())).f38951q.m4483c());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000f  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        wx5 wx5VarM6417n1;
        jx8 jx8Var = this.f18808H;
        if (jx8Var == null) {
            wx5VarM6417n1 = m6417n1();
        } else {
            if (!jx8Var.f16990c) {
                jx8Var = null;
            }
            if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                wx5VarM6417n1 = m6417n1();
            }
        }
        wx5VarM6417n1.m11711c(xu4Var);
        return wx5VarM6417n1.m11709a(i, xu4Var.getLayoutDirection());
    }

    /* JADX INFO: renamed from: n1 */
    public final wx5 m6417n1() {
        lx8 lx8Var = this.f18810x;
        wx5 wx5Var = this.f18806F;
        if (wx5Var == null) {
            wx5Var = new wx5(this.f18809w, lx8Var, this.f18811y, this.f18812z, this.f18801A, this.f18802B, this.f18803C);
            this.f18806F = wx5Var;
        }
        wx5Var.getClass();
        return wx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000f  */
    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        wx5 wx5VarM6417n1;
        jx8 jx8Var = this.f18808H;
        if (jx8Var == null) {
            wx5VarM6417n1 = m6417n1();
        } else {
            if (!jx8Var.f16990c) {
                jx8Var = null;
            }
            if (jx8Var == null || (wx5VarM6417n1 = jx8Var.f16991d) == null) {
                wx5VarM6417n1 = m6417n1();
            }
        }
        wx5VarM6417n1.m11711c(xu4Var);
        return wx5VarM6417n1.m11709a(i, xu4Var.getLayoutDirection());
    }
}
