package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sj4 f9693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yu8 f9694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ dm9 f9695c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ zo1 f9696d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ y73 f9697e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ bw8 f9698f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ wq5 f9699g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ e42 f9700h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ d01 f9701i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9702j;

    public fo1(sj4 sj4Var, yu8 yu8Var, dm9 dm9Var, zo1 zo1Var, y73 y73Var, bw8 bw8Var, wq5 wq5Var, e42 e42Var, d01 d01Var, int i) {
        this.f9693a = sj4Var;
        this.f9694b = yu8Var;
        this.f9695c = dm9Var;
        this.f9696d = zo1Var;
        this.f9697e = y73Var;
        this.f9698f = bw8Var;
        this.f9699g = wq5Var;
        this.f9700h = e42Var;
        this.f9701i = d01Var;
        this.f9702j = i;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: a */
    public final int mo1675a(t14 t14Var, List list, int i) {
        sj4 sj4Var = this.f9693a;
        sj4Var.f32447a.m8134a(t14Var.getLayoutDirection());
        dc1 dc1Var = sj4Var.f32447a.f26190f;
        if (dc1Var != null) {
            return nv4.m7746e(dc1Var.m2321r());
        }
        fr2.m3619r("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x0280  */
    /* JADX WARN: Code duplicated, block: B:91:0x0286  */
    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        sw8 sw8Var;
        int iM7605j;
        dc1 dc1Var;
        sw8 sw8Var2;
        sw8 sw8Var3;
        dc1 dc1Var2;
        fo1 fo1Var;
        sj4 sj4Var;
        sj4 sj4Var2 = this.f9693a;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            tw8 tw8VarM9871d = sj4Var2.m9871d();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            sw8 sw8Var4 = tw8VarM9871d != null ? tw8VarM9871d.f34799a : null;
            os8 os8Var = sj4Var2.f32447a;
            ce4 layoutDirection = u15Var.getLayoutDirection();
            boolean z = os8Var.f26187c;
            wn2 wn2Var = wn2.f38991i;
            int iM7752k = Integer.MAX_VALUE;
            if (sw8Var4 != null) {
                fd5 fd5Var = sw8Var4.f32983b;
                rw8 rw8Var = sw8Var4.f32982a;
                C0699st c0699st = os8Var.f26185a;
                lx8 lx8Var = os8Var.f26186b;
                e42 e42Var = os8Var.f26188d;
                j03 j03Var = os8Var.f26189e;
                if (fd5Var.f9231a.m2319p()) {
                    sw8Var = sw8Var4;
                } else {
                    C0699st c0699st2 = rw8Var.f31251a;
                    sw8 sw8Var5 = sw8Var4;
                    long j2 = rw8Var.f31260j;
                    if (z14.m12812k(c0699st2, c0699st) && rw8Var.f31252b.m7015d(lx8Var) && z14.m12812k(rw8Var.f31253c, wn2Var) && rw8Var.f31254d == Integer.MAX_VALUE && rw8Var.f31255e == z && rw8Var.f31256f == 1 && z14.m12812k(rw8Var.f31257g, e42Var) && rw8Var.f31258h == layoutDirection && z14.m12812k(rw8Var.f31259i, j03Var) && nl1.m7605j(j) == nl1.m7605j(j2) && (!z || (nl1.m7603h(j) == nl1.m7603h(j2) && nl1.m7602g(j) == nl1.m7602g(j2)))) {
                        sw8Var3 = new sw8(new rw8(rw8Var.f31251a, os8Var.f26186b, rw8Var.f31253c, rw8Var.f31254d, rw8Var.f31255e, rw8Var.f31256f, rw8Var.f31257g, rw8Var.f31258h, rw8Var.f31259i, j), fd5Var, ol1.m8074d(j, (((long) nv4.m7746e(fd5Var.f9234d)) << 32) | (((long) nv4.m7746e(fd5Var.f9235e)) & 4294967295L)));
                        sw8Var2 = sw8Var5;
                    } else {
                        sw8Var = sw8Var5;
                    }
                }
                os8Var.m8134a(layoutDirection);
                iM7605j = nl1.m7605j(j);
                if (z && nl1.m7599d(j)) {
                    iM7752k = nl1.m7603h(j);
                }
                if (iM7605j != iM7752k) {
                    dc1Var2 = os8Var.f26190f;
                    if (dc1Var2 != null) {
                        fr2.m3619r("layoutIntrinsics must be called first");
                        return null;
                    }
                    iM7752k = nv4.m7752k(nv4.m7746e(dc1Var2.m2321r()), iM7605j, iM7752k);
                }
                dc1Var = os8Var.f26190f;
                if (dc1Var != null) {
                    fr2.m3619r("layoutIntrinsics must be called first");
                    return null;
                }
                fd5 fd5Var2 = new fd5(dc1Var, e65.m2771B(0, iM7752k, 0, nl1.m7602g(j)), Integer.MAX_VALUE, 1);
                sw8Var2 = sw8Var;
                sw8Var3 = new sw8(new rw8(os8Var.f26185a, os8Var.f26186b, wn2Var, Integer.MAX_VALUE, os8Var.f26187c, 1, os8Var.f26188d, layoutDirection, os8Var.f26189e, j), fd5Var2, ol1.m8074d(j, (((long) nv4.m7746e(fd5Var2.f9234d)) << 32) | (((long) nv4.m7746e(fd5Var2.f9235e)) & 4294967295L)));
            } else {
                sw8Var = sw8Var4;
                os8Var.m8134a(layoutDirection);
                iM7605j = nl1.m7605j(j);
                if (z) {
                    iM7752k = nl1.m7603h(j);
                }
                if (iM7605j != iM7752k) {
                    dc1Var2 = os8Var.f26190f;
                    if (dc1Var2 != null) {
                        fr2.m3619r("layoutIntrinsics must be called first");
                        return null;
                    }
                    iM7752k = nv4.m7752k(nv4.m7746e(dc1Var2.m2321r()), iM7605j, iM7752k);
                }
                dc1Var = os8Var.f26190f;
                if (dc1Var != null) {
                    fr2.m3619r("layoutIntrinsics must be called first");
                    return null;
                }
                fd5 fd5Var3 = new fd5(dc1Var, e65.m2771B(0, iM7752k, 0, nl1.m7602g(j)), Integer.MAX_VALUE, 1);
                sw8Var2 = sw8Var;
                sw8Var3 = new sw8(new rw8(os8Var.f26185a, os8Var.f26186b, wn2Var, Integer.MAX_VALUE, os8Var.f26187c, 1, os8Var.f26188d, layoutDirection, os8Var.f26189e, j), fd5Var3, ol1.m8074d(j, (((long) nv4.m7746e(fd5Var3.f9234d)) << 32) | (((long) nv4.m7746e(fd5Var3.f9235e)) & 4294967295L)));
            }
            long j3 = sw8Var3.f32984c;
            Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            fd5 fd5Var4 = sw8Var3.f32983b;
            fd5Var4.f9231a.m2319p();
            sw8 sw8Var6 = sw8Var2;
            if (z14.m12812k(sw8Var6, sw8Var3)) {
                fo1Var = this;
                sj4Var = sj4Var2;
            } else {
                sj4Var = sj4Var2;
                sj4Var.f32455i.setValue(new tw8(sw8Var3, tw8VarM9871d != 0 ? tw8VarM9871d.f34801c : null));
                sj4Var.f32462p = false;
                fo1Var = this;
                yu8 yu8Var = fo1Var.f9694b;
                if (yu8Var.m12729i() && yu8Var.m12728h() && ((jj4) fo1Var.f9695c).m5719b() && dx8.m2611d(((dx8) sj4Var.f32445A.getValue()).f6870a) && dx8.m2611d(((dx8) sj4Var.f32446B.getValue()).f6870a) && sj4Var.m9869b()) {
                    if (!z14.m12812k(sw8Var6 != null ? sw8Var6.f32982a.f31251a : null, sw8Var3.f32982a.f31251a)) {
                        e65.m2776G(fo1Var.f9696d, null, null, new eo1(yu8Var, fo1Var.f9701i, null, (byte) 0), 3);
                    }
                }
                fo1Var.f9697e.mo37c(sw8Var3);
                dz0.m2644Y(sj4Var, fo1Var.f9698f, fo1Var.f9699g);
            }
            sj4Var.f32453g.setValue(new gb2(fo1Var.f9700h.mo854b0(fo1Var.f9702j == 1 ? nv4.m7746e(fd5Var4.m3454b(0)) : 0)));
            return u15Var.mo7507T(iIntValue, iIntValue2, s05.m9522u(new ox5(AbstractC0796vf.f36988a, Integer.valueOf(Math.round(sw8Var3.f32985d))), new ox5(AbstractC0796vf.f36989b, Integer.valueOf(Math.round(sw8Var3.f32986e)))), new md1((byte) 27));
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }
}
