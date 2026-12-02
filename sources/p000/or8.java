package p000;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class or8 extends nb5 implements ke4, kd2, f38 {

    /* JADX INFO: renamed from: A */
    public int f26136A;

    /* JADX INFO: renamed from: B */
    public boolean f26137B;

    /* JADX INFO: renamed from: C */
    public int f26138C;

    /* JADX INFO: renamed from: D */
    public int f26139D;

    /* JADX INFO: renamed from: E */
    public List f26140E;

    /* JADX INFO: renamed from: F */
    public y73 f26141F;

    /* JADX INFO: renamed from: G */
    public lc1 f26142G;

    /* JADX INFO: renamed from: H */
    public bf0 f26143H;

    /* JADX INFO: renamed from: I */
    public y73 f26144I;

    /* JADX INFO: renamed from: J */
    public LinkedHashMap f26145J;

    /* JADX INFO: renamed from: K */
    public id5 f26146K;

    /* JADX INFO: renamed from: L */
    public mr8 f26147L;

    /* JADX INFO: renamed from: M */
    public nr8 f26148M;

    /* JADX INFO: renamed from: w */
    public C0699st f26149w;

    /* JADX INFO: renamed from: x */
    public lx8 f26150x;

    /* JADX INFO: renamed from: y */
    public j03 f26151y;

    /* JADX INFO: renamed from: z */
    public y73 f26152z;

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        List list;
        if (this.f23514v) {
            x61 x61VarM7923v = ve4Var.f36969i.f301j.m7923v();
            id5 id5VarM8128o1 = m8128o1(ve4Var);
            sw8 sw8Var = id5VarM8128o1.f14388o;
            if (sw8Var == null) {
                b85.m951u(id5VarM8128o1, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
                return;
            }
            fd5 fd5Var = sw8Var.f32983b;
            boolean zM9921b = false;
            boolean z = sw8Var.m9952e() && this.f26136A != 3;
            if (z) {
                long j = sw8Var.f32984c;
                uj7 uj7VarM9657d = s85.m9657d(0L, (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
                x61VarM7923v.mo9341i();
                x61.m11900r(x61VarM7923v, uj7VarM9657d);
            }
            try {
                lx8 lx8Var = this.f26150x;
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
                    e65.m2798w(fd5Var, x61VarM7923v, o01VarM7013b, this.f26150x.f20533a.f9316a.mo2153a(), g78Var2, ms8Var2, nd2Var2);
                } else {
                    lc1 lc1Var = this.f26142G;
                    long jMo4293a = lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i;
                    if (jMo4293a == 16) {
                        jMo4293a = this.f26150x.m7014c() != 16 ? this.f26150x.m7014c() : bc1.f2448b;
                    }
                    fd5Var.m3461i(x61VarM7923v, jMo4293a, g78Var2, ms8Var2, nd2Var2);
                }
                if (z) {
                    x61VarM7923v.mo9349q();
                }
                nr8 nr8Var = this.f26148M;
                if (nr8Var == null || !nr8Var.f24282c) {
                    C0699st c0699st = this.f26149w;
                    zM9921b = c0699st.m9921b(c0699st.f32825j.length());
                }
                if (zM9921b || !((list = this.f26140E) == null || list.isEmpty())) {
                    ve4Var.m11009a();
                }
            } catch (Throwable th) {
                if (!z) {
                    throw th;
                }
                x61VarM7923v.mo9349q();
                throw th;
            }
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: I0 */
    public final int mo4326I0(xu4 xu4Var, o15 o15Var, int i) {
        return nv4.m7746e(m8128o1(xu4Var).m5029e(xu4Var.getLayoutDirection()).m2322s());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [y73] */
    /* JADX WARN: Type inference failed for: r0v2, types: [mr8] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        mr8 mr8Var = this.f26147L;
        ?? r0 = mr8Var;
        if (mr8Var == null) {
            final byte b = 0;
            ?? r1 = new y73(this) { // from class: mr8

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ or8 f22675j;

                {
                    this.f22675j = this;
                }

                /* JADX WARN: Code duplicated, block: B:32:0x0109  */
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    boolean z;
                    byte b2 = b;
                    sw8 sw8Var = null;
                    or8 or8Var = this.f22675j;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            sw8 sw8Var2 = or8Var.m8127n1().f14388o;
                            if (sw8Var2 != null) {
                                rw8 rw8Var = sw8Var2.f32982a;
                                C0699st c0699st = rw8Var.f31251a;
                                lx8 lx8Var = or8Var.f26150x;
                                lc1 lc1Var = or8Var.f26142G;
                                sw8 sw8Var3 = new sw8(new rw8(c0699st, lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214), rw8Var.f31253c, rw8Var.f31254d, rw8Var.f31255e, rw8Var.f31256f, rw8Var.f31257g, rw8Var.f31258h, rw8Var.f31259i, rw8Var.f31260j), sw8Var2.f32983b, sw8Var2.f32984c);
                                list.add(sw8Var3);
                                sw8Var = sw8Var3;
                            }
                            if (sw8Var != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            C0699st c0699st2 = (C0699st) obj;
                            nr8 nr8Var = or8Var.f26148M;
                            wn2 wn2Var = wn2.f38991i;
                            if (nr8Var == null) {
                                nr8 nr8Var2 = new nr8(or8Var.f26149w, c0699st2);
                                id5 id5Var = new id5(c0699st2, or8Var.f26150x, or8Var.f26151y, or8Var.f26136A, or8Var.f26137B, or8Var.f26138C, or8Var.f26139D, wn2Var, or8Var.f26143H);
                                id5Var.m5028d(or8Var.m8127n1().f14384k);
                                nr8Var2.f24283d = id5Var;
                                or8Var.f26148M = nr8Var2;
                            } else if (!z14.m12812k(c0699st2, nr8Var.f24281b)) {
                                nr8Var.f24281b = c0699st2;
                                id5 id5Var2 = nr8Var.f24283d;
                                if (id5Var2 != null) {
                                    lx8 lx8Var2 = or8Var.f26150x;
                                    j03 j03Var = or8Var.f26151y;
                                    int i = or8Var.f26136A;
                                    boolean z2 = or8Var.f26137B;
                                    int i2 = or8Var.f26138C;
                                    int i3 = or8Var.f26139D;
                                    bf0 bf0Var = or8Var.f26143H;
                                    id5Var2.f14374a = c0699st2;
                                    id5Var2.m5030f(lx8Var2);
                                    id5Var2.f14375b = j03Var;
                                    id5Var2.f14376c = i;
                                    id5Var2.f14377d = z2;
                                    id5Var2.f14378e = i2;
                                    id5Var2.f14379f = i3;
                                    id5Var2.f14380g = wn2Var;
                                    id5Var2.f14381h = bf0Var;
                                    id5Var2.f14392s = (id5Var2.f14392s << 2) | 2;
                                    id5Var2.f14386m = null;
                                    id5Var2.f14388o = null;
                                    id5Var2.f14390q = -1;
                                    id5Var2.f14389p = -1;
                                    id5Var2.f14391r = null;
                                }
                            }
                            tt4.m10367B(or8Var);
                            yb4.m12594x(or8Var);
                            x11.m11768C(or8Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            nr8 nr8Var3 = or8Var.f26148M;
                            if (nr8Var3 != null) {
                                y73 y73Var = or8Var.f26144I;
                                if (y73Var != null) {
                                    y73Var.mo37c(nr8Var3);
                                }
                                nr8 nr8Var4 = or8Var.f26148M;
                                if (nr8Var4 != null) {
                                    nr8Var4.f24282c = zBooleanValue;
                                }
                                tt4.m10367B(or8Var);
                                yb4.m12594x(or8Var);
                                x11.m11768C(or8Var);
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.f26147L = r1;
            r0 = r1;
        }
        C0699st c0699st = this.f26149w;
        z64[] z64VarArr = m38.f20786a;
        o38Var.mo1515a(l38.f19054C, zl5.m13004D(c0699st));
        nr8 nr8Var = this.f26148M;
        if (nr8Var != null) {
            C0699st c0699st2 = nr8Var.f24281b;
            n38 n38Var = l38.f19055D;
            z64[] z64VarArr2 = m38.f20786a;
            z64 z64Var = z64VarArr2[16];
            n38Var.getClass();
            o38Var.mo1515a(n38Var, c0699st2);
            boolean z = nr8Var.f24282c;
            n38 n38Var2 = l38.f19056E;
            z64 z64Var2 = z64VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(z);
            n38Var2.getClass();
            o38Var.mo1515a(n38Var2, boolValueOf);
        }
        final byte b2 = 1;
        o38Var.mo1515a(b38.f2026l, new C0191f2(null, new y73(this) { // from class: mr8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ or8 f22675j;

            {
                this.f22675j = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0109  */
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                boolean z2;
                byte b3 = b2;
                sw8 sw8Var = null;
                or8 or8Var = this.f22675j;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        sw8 sw8Var2 = or8Var.m8127n1().f14388o;
                        if (sw8Var2 != null) {
                            rw8 rw8Var = sw8Var2.f32982a;
                            C0699st c0699st3 = rw8Var.f31251a;
                            lx8 lx8Var = or8Var.f26150x;
                            lc1 lc1Var = or8Var.f26142G;
                            sw8 sw8Var3 = new sw8(new rw8(c0699st3, lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214), rw8Var.f31253c, rw8Var.f31254d, rw8Var.f31255e, rw8Var.f31256f, rw8Var.f31257g, rw8Var.f31258h, rw8Var.f31259i, rw8Var.f31260j), sw8Var2.f32983b, sw8Var2.f32984c);
                            list.add(sw8Var3);
                            sw8Var = sw8Var3;
                        }
                        if (sw8Var != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        C0699st c0699st4 = (C0699st) obj;
                        nr8 nr8Var2 = or8Var.f26148M;
                        wn2 wn2Var = wn2.f38991i;
                        if (nr8Var2 == null) {
                            nr8 nr8Var3 = new nr8(or8Var.f26149w, c0699st4);
                            id5 id5Var = new id5(c0699st4, or8Var.f26150x, or8Var.f26151y, or8Var.f26136A, or8Var.f26137B, or8Var.f26138C, or8Var.f26139D, wn2Var, or8Var.f26143H);
                            id5Var.m5028d(or8Var.m8127n1().f14384k);
                            nr8Var3.f24283d = id5Var;
                            or8Var.f26148M = nr8Var3;
                        } else if (!z14.m12812k(c0699st4, nr8Var2.f24281b)) {
                            nr8Var2.f24281b = c0699st4;
                            id5 id5Var2 = nr8Var2.f24283d;
                            if (id5Var2 != null) {
                                lx8 lx8Var2 = or8Var.f26150x;
                                j03 j03Var = or8Var.f26151y;
                                int i = or8Var.f26136A;
                                boolean z3 = or8Var.f26137B;
                                int i2 = or8Var.f26138C;
                                int i3 = or8Var.f26139D;
                                bf0 bf0Var = or8Var.f26143H;
                                id5Var2.f14374a = c0699st4;
                                id5Var2.m5030f(lx8Var2);
                                id5Var2.f14375b = j03Var;
                                id5Var2.f14376c = i;
                                id5Var2.f14377d = z3;
                                id5Var2.f14378e = i2;
                                id5Var2.f14379f = i3;
                                id5Var2.f14380g = wn2Var;
                                id5Var2.f14381h = bf0Var;
                                id5Var2.f14392s = (id5Var2.f14392s << 2) | 2;
                                id5Var2.f14386m = null;
                                id5Var2.f14388o = null;
                                id5Var2.f14390q = -1;
                                id5Var2.f14389p = -1;
                                id5Var2.f14391r = null;
                            }
                        }
                        tt4.m10367B(or8Var);
                        yb4.m12594x(or8Var);
                        x11.m11768C(or8Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        nr8 nr8Var4 = or8Var.f26148M;
                        if (nr8Var4 != null) {
                            y73 y73Var = or8Var.f26144I;
                            if (y73Var != null) {
                                y73Var.mo37c(nr8Var4);
                            }
                            nr8 nr8Var5 = or8Var.f26148M;
                            if (nr8Var5 != null) {
                                nr8Var5.f24282c = zBooleanValue;
                            }
                            tt4.m10367B(or8Var);
                            yb4.m12594x(or8Var);
                            x11.m11768C(or8Var);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        o38Var.mo1515a(b38.f2027m, new C0191f2(null, new y73(this) { // from class: mr8

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ or8 f22675j;

            {
                this.f22675j = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0109  */
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                boolean z2;
                byte b4 = b3;
                sw8 sw8Var = null;
                or8 or8Var = this.f22675j;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        sw8 sw8Var2 = or8Var.m8127n1().f14388o;
                        if (sw8Var2 != null) {
                            rw8 rw8Var = sw8Var2.f32982a;
                            C0699st c0699st3 = rw8Var.f31251a;
                            lx8 lx8Var = or8Var.f26150x;
                            lc1 lc1Var = or8Var.f26142G;
                            sw8 sw8Var3 = new sw8(new rw8(c0699st3, lx8.m7012f(lx8Var, lc1Var != null ? lc1Var.mo4293a() : bc1.f2455i, 0L, null, null, null, 0L, null, 0, 0L, 16777214), rw8Var.f31253c, rw8Var.f31254d, rw8Var.f31255e, rw8Var.f31256f, rw8Var.f31257g, rw8Var.f31258h, rw8Var.f31259i, rw8Var.f31260j), sw8Var2.f32983b, sw8Var2.f32984c);
                            list.add(sw8Var3);
                            sw8Var = sw8Var3;
                        }
                        if (sw8Var != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        C0699st c0699st4 = (C0699st) obj;
                        nr8 nr8Var2 = or8Var.f26148M;
                        wn2 wn2Var = wn2.f38991i;
                        if (nr8Var2 == null) {
                            nr8 nr8Var3 = new nr8(or8Var.f26149w, c0699st4);
                            id5 id5Var = new id5(c0699st4, or8Var.f26150x, or8Var.f26151y, or8Var.f26136A, or8Var.f26137B, or8Var.f26138C, or8Var.f26139D, wn2Var, or8Var.f26143H);
                            id5Var.m5028d(or8Var.m8127n1().f14384k);
                            nr8Var3.f24283d = id5Var;
                            or8Var.f26148M = nr8Var3;
                        } else if (!z14.m12812k(c0699st4, nr8Var2.f24281b)) {
                            nr8Var2.f24281b = c0699st4;
                            id5 id5Var2 = nr8Var2.f24283d;
                            if (id5Var2 != null) {
                                lx8 lx8Var2 = or8Var.f26150x;
                                j03 j03Var = or8Var.f26151y;
                                int i = or8Var.f26136A;
                                boolean z3 = or8Var.f26137B;
                                int i2 = or8Var.f26138C;
                                int i3 = or8Var.f26139D;
                                bf0 bf0Var = or8Var.f26143H;
                                id5Var2.f14374a = c0699st4;
                                id5Var2.m5030f(lx8Var2);
                                id5Var2.f14375b = j03Var;
                                id5Var2.f14376c = i;
                                id5Var2.f14377d = z3;
                                id5Var2.f14378e = i2;
                                id5Var2.f14379f = i3;
                                id5Var2.f14380g = wn2Var;
                                id5Var2.f14381h = bf0Var;
                                id5Var2.f14392s = (id5Var2.f14392s << 2) | 2;
                                id5Var2.f14386m = null;
                                id5Var2.f14388o = null;
                                id5Var2.f14390q = -1;
                                id5Var2.f14389p = -1;
                                id5Var2.f14391r = null;
                            }
                        }
                        tt4.m10367B(or8Var);
                        yb4.m12594x(or8Var);
                        x11.m11768C(or8Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        nr8 nr8Var4 = or8Var.f26148M;
                        if (nr8Var4 != null) {
                            y73 y73Var = or8Var.f26144I;
                            if (y73Var != null) {
                                y73Var.mo37c(nr8Var4);
                            }
                            nr8 nr8Var5 = or8Var.f26148M;
                            if (nr8Var5 != null) {
                                nr8Var5.f24282c = zBooleanValue;
                            }
                            tt4.m10367B(or8Var);
                            yb4.m12594x(or8Var);
                            x11.m11768C(or8Var);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        o38Var.mo1515a(b38.f2028n, new C0191f2(null, new mw7(this, (byte) 12)));
        m38.m7083a(o38Var, r0);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            id5 id5VarM8128o1 = m8128o1(u15Var);
            boolean zM5027c = id5VarM8128o1.m5027c(j, u15Var.getLayoutDirection());
            sw8 sw8Var = id5VarM8128o1.f14388o;
            if (sw8Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + id5VarM8128o1);
            }
            long j2 = sw8Var.f32984c;
            sw8Var.f32983b.f9231a.m2319p();
            if (zM5027c) {
                yb4.m12593w(this);
                y73 y73Var = this.f26152z;
                if (y73Var != null) {
                    y73Var.mo37c(sw8Var);
                }
                LinkedHashMap linkedHashMap = this.f26145J;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(AbstractC0796vf.f36988a, Integer.valueOf(Math.round(sw8Var.f32985d)));
                linkedHashMap.put(AbstractC0796vf.f36989b, Integer.valueOf(Math.round(sw8Var.f32986e)));
                this.f26145J = linkedHashMap;
            }
            y73 y73Var2 = this.f26141F;
            if (y73Var2 != null) {
                y73Var2.mo37c(sw8Var.f32987f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            l36 l36VarMo30s = o15Var.mo30s(e65.m2771B(i, i, i2, i2));
            LinkedHashMap linkedHashMap2 = this.f26145J;
            linkedHashMap2.getClass();
            t15 t15VarMo7507T = u15Var.mo7507T(i, i2, linkedHashMap2, new C0077c0(l36VarMo30s, (byte) 19));
            Trace.endSection();
            return t15VarMo7507T;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: j */
    public final int mo4327j(xu4 xu4Var, o15 o15Var, int i) {
        return nv4.m7746e(m8128o1(xu4Var).m5029e(xu4Var.getLayoutDirection()).m2321r());
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: m0 */
    public final int mo4328m0(xu4 xu4Var, o15 o15Var, int i) {
        return m8128o1(xu4Var).m5025a(i, xu4Var.getLayoutDirection());
    }

    /* JADX INFO: renamed from: n1 */
    public final id5 m8127n1() {
        id5 id5Var = this.f26146K;
        if (id5Var == null) {
            id5 id5Var2 = new id5(this.f26149w, this.f26150x, this.f26151y, this.f26136A, this.f26137B, this.f26138C, this.f26139D, this.f26140E, this.f26143H);
            this.f26146K = id5Var2;
            id5Var = id5Var2;
        }
        id5Var.getClass();
        return id5Var;
    }

    /* JADX INFO: renamed from: o1 */
    public final id5 m8128o1(e42 e42Var) {
        id5 id5Var;
        nr8 nr8Var = this.f26148M;
        if (nr8Var != null && nr8Var.f24282c && (id5Var = nr8Var.f24283d) != null) {
            id5Var.m5028d(e42Var);
            return id5Var;
        }
        id5 id5VarM8127n1 = m8127n1();
        id5VarM8127n1.m5028d(e42Var);
        return id5VarM8127n1;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: x0 */
    public final int mo4329x0(xu4 xu4Var, o15 o15Var, int i) {
        return m8128o1(xu4Var).m5025a(i, xu4Var.getLayoutDirection());
    }
}
