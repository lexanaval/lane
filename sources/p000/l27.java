package p000;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l27 {

    /* JADX INFO: renamed from: a */
    public final zo1 f19004a;

    /* JADX INFO: renamed from: b */
    public final f11 f19005b;

    /* JADX INFO: renamed from: c */
    public t07 f19006c;

    /* JADX INFO: renamed from: d */
    public boolean f19007d;

    /* JADX INFO: renamed from: e */
    public final se7 f19008e;

    /* JADX INFO: renamed from: f */
    public h17 f19009f;

    /* JADX INFO: renamed from: g */
    public final C0092cf f19010g;

    /* JADX INFO: renamed from: h */
    public final et7 f19011h;

    /* JADX INFO: renamed from: i */
    public final C0548or f19012i;

    /* JADX INFO: renamed from: j */
    public final C0389kg f19013j;

    /* JADX INFO: renamed from: k */
    public final C0383ka f19014k;

    /* JADX INFO: renamed from: l */
    public final se7 f19015l;

    /* JADX INFO: renamed from: m */
    public final bs7 f19016m;

    /* JADX INFO: renamed from: n */
    public m27 f19017n;

    /* JADX INFO: renamed from: o */
    public long f19018o;

    /* JADX INFO: renamed from: p */
    public Long f19019p;

    /* JADX INFO: renamed from: q */
    public ln7 f19020q;

    /* JADX INFO: renamed from: r */
    public String f19021r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ t27 f19022s;

    public l27(t27 t27Var, zo1 zo1Var, f11 f11Var, t07 t07Var, boolean z, se7 se7Var, h17 h17Var, C0092cf c0092cf, et7 et7Var, C0548or c0548or, C0389kg c0389kg, C0383ka c0383ka, se7 se7Var2, bs7 bs7Var) {
        zo1Var.getClass();
        se7Var.getClass();
        this.f19022s = t27Var;
        this.f19004a = zo1Var;
        this.f19005b = f11Var;
        this.f19006c = t07Var;
        this.f19007d = z;
        this.f19008e = se7Var;
        this.f19009f = h17Var;
        this.f19010g = c0092cf;
        this.f19011h = et7Var;
        this.f19012i = c0548or;
        this.f19013j = c0389kg;
        this.f19014k = c0383ka;
        this.f19015l = se7Var2;
        this.f19016m = bs7Var;
        this.f19020q = gp4.m4227F((sa6) se7Var.f32186i.getValue());
        this.f19021r = (String) se7Var2.f32186i.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m6509a(m27 m27Var) {
        m27Var.f20736m++;
        xf8 xf8Var = m27Var.f20737n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        m27Var.f20737n = null;
        xf8 xf8Var2 = m27Var.f20738o;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        m27Var.f20738o = null;
        xf8 xf8Var3 = m27Var.f20739p;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        m27Var.f20739p = null;
        xf8 xf8Var4 = m27Var.f20740q;
        if (xf8Var4 != null) {
            xf8Var4.mo895i(null);
        }
        m27Var.f20740q = null;
        m6517i(m27Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m6510b(m27 m27Var, long j, boolean z) {
        long jLongValue = j - ((Number) ((w73) this.f19022s.f33284c.f15462j).mo240b()).longValue();
        if (z || (jLongValue > 0 && j > m27Var.f20745v)) {
            m27Var.f20745v = j;
            xf8 xf8Var = m27Var.f20746w;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            m27Var.f20746w = null;
            if (jLongValue <= 0) {
                return;
            }
            m27Var.f20746w = e65.m2776G(m27Var.f20726c, null, null, new C0631r((Object) this.f19022s, jLongValue, (Object) this, (Object) m27Var, (nn1) null, (byte) 8), 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public final m27 m6511c(long j) {
        m27 m27Var = this.f19017n;
        if (m27Var == null || m27Var.f20724a != j) {
            return null;
        }
        return m27Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m6512d(boolean z) {
        m27 m27Var = this.f19017n;
        if (m27Var != null) {
            iz1.m5366m(m27Var.f20726c, null);
        }
        this.f19017n = null;
        if (z) {
            this.f19022s.f33286e.m7181m(null, new u27());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6513e(m27 m27Var, sa6 sa6Var) {
        if (m27Var.f20730g) {
            return;
        }
        if (m27Var.f20727d == Long.MAX_VALUE) {
            m6512d(true);
            m6516h();
            return;
        }
        ln7 ln7VarM4227F = gp4.m4227F(sa6Var);
        String str = m27Var.f20725b;
        long j = m27Var.f20727d + 1;
        m27Var.f20727d = j;
        String str2 = ln7VarM4227F.f20098a;
        hd9 hd9Var = new hd9(str, j, str2, str2 == null ? 0L : nv4.m7754m(sa6Var.f32012f, 0L, 604800000L), ln7VarM4227F.f20099b, !this.f19007d);
        m27Var.f20728e = j;
        m27Var.f20731h = hd9Var;
        if (m27Var.f20732i == null && m27Var.f20733j == null) {
            m27Var.f20731h = null;
            m6521m(m27Var, hd9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:112:0x021c  */
    /* JADX INFO: renamed from: f */
    public final void m6514f(i27 i27Var) throws Exception {
        m27 m27Var;
        m27 m27Var2;
        m27 m27Var3;
        xf8 xf8Var;
        l27 l27Var = this;
        mg8 mg8Var = l27Var.f19008e.f32186i;
        mg8 mg8Var2 = l27Var.f19015l.f32186i;
        i27Var.getClass();
        boolean z = i27Var instanceof v17;
        bs7 bs7Var = l27Var.f19016m;
        nn1 nn1Var = null;
        if (z) {
            t07 t07Var = ((v17) i27Var).f36407a;
            if (z14.m12812k(t07Var, l27Var.f19006c)) {
                return;
            }
            t07 t07Var2 = l27Var.f19006c;
            l27Var.f19006c = t07Var;
            if (t07Var != null && t07Var2 != null && t07Var2.f33185b == t07Var.f33185b) {
                bs7Var.mo240b();
                l27Var.m6518j();
                return;
            } else {
                l27Var.f19021r = (String) mg8Var2.getValue();
                l27Var.f19019p = null;
                l27Var.m6512d(true);
                l27Var.m6516h();
                return;
            }
        }
        if (i27Var instanceof u17) {
            u17 u17Var = (u17) i27Var;
            String str = u17Var.f34970b;
            if (!z14.m12812k(u17Var.f34969a, l27Var.f19006c) || str == null || !str.equals((String) mg8Var2.getValue()) || str.equals(l27Var.f19021r)) {
                return;
            }
            l27Var.f19021r = str;
            bs7Var.mo240b();
            l27Var.m6518j();
            return;
        }
        if (i27Var instanceof x17) {
            boolean z2 = l27Var.f19007d;
            boolean z3 = ((x17) i27Var).f39587a;
            if (z2 != z3) {
                l27Var.f19007d = z3;
                m27 m27Var4 = l27Var.f19017n;
                if (m27Var4 != null) {
                    l27Var.m6513e(m27Var4, (sa6) mg8Var.getValue());
                    if (!l27Var.f19007d) {
                        l27Var.m6509a(m27Var4);
                        return;
                    }
                    l27Var.m6509a(m27Var4);
                    m27Var4.f20742s = 0;
                    l27Var.m6520l(m27Var4, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i27Var instanceof b27) {
            sa6 sa6Var = ((b27) i27Var).f1984a;
            ln7 ln7VarM4227F = gp4.m4227F(sa6Var);
            if (ln7VarM4227F.equals(l27Var.f19020q)) {
                return;
            }
            l27Var.f19020q = ln7VarM4227F;
            m27 m27Var5 = l27Var.f19017n;
            if (m27Var5 != null) {
                l27Var.m6513e(m27Var5, sa6Var);
                return;
            }
            return;
        }
        if (i27Var instanceof g27) {
            m27 m27Var6 = l27Var.f19017n;
            if (m27Var6 != null) {
                l27Var.m6513e(m27Var6, ((g27) i27Var).f10396a);
                return;
            }
            return;
        }
        if (i27Var instanceof z17) {
            h17 h17Var = ((z17) i27Var).f42717a;
            if (h17Var.equals(l27Var.f19009f)) {
                return;
            }
            l27Var.f19009f = h17Var;
            m27 m27Var7 = l27Var.f19017n;
            if (m27Var7 != null) {
                l27Var.m6509a(m27Var7);
                m27Var7.f20742s = 0;
                l27Var.m6520l(m27Var7, true);
                return;
            }
            return;
        }
        boolean zEquals = i27Var.equals(h27.f12078a);
        t27 t27Var = l27Var.f19022s;
        if (zEquals) {
            m27 m27Var8 = l27Var.f19017n;
            if (m27Var8 == null || m27Var8.f20730g) {
                return;
            }
            sa6 sa6Var2 = (sa6) mg8Var.getValue();
            if (!l27Var.f19007d || gp4.m4227F(sa6Var2).f20098a != null) {
                l27Var.m6513e(m27Var8, sa6Var2);
                return;
            }
            if (l27Var.f19007d && m27Var8.f20747x == null && m27Var8.f20732i == null) {
                if (m27Var8.f20737n == null || ((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue() - m27Var8.f20743t >= 30000) {
                    j05 j05Var = t27Var.f33284c;
                    w73 w73Var = (w73) j05Var.f15462j;
                    if (((Number) ((w73) j05Var.f15462j).mo240b()).longValue() - m27Var8.f20744u < 20000 || ((Number) w73Var.mo240b()).longValue() < m27Var8.f20749z) {
                        return;
                    }
                    m27Var8.f20747x = e65.m2776G(m27Var8.f20726c, null, null, new k27(l27Var, m27Var8, m27Var8.f20729f, ((Number) w73Var.mo240b()).longValue(), l27Var.f19022s, null), 3);
                    l27Var.m6517i(m27Var8);
                    return;
                }
                return;
            }
            return;
        }
        if (i27Var instanceof d27) {
            d27 d27Var = (d27) i27Var;
            long j = d27Var.f5387a;
            hd9 hd9Var = d27Var.f5388b;
            m27 m27VarM6511c = l27Var.m6511c(j);
            if (m27VarM6511c != null) {
                q41 q41Var = m27VarM6511c.f20726c;
                if (m27VarM6511c.f20730g) {
                    return;
                }
                m27VarM6511c.f20732i = null;
                qq7 qq7Var = d27Var.f5390d;
                if (qq7Var instanceof pq7) {
                    y27 y27Var = (y27) ((pq7) qq7Var).f27693a;
                    Long l = y27Var.f41220c;
                    boolean z4 = y27Var.f41219b;
                    if (l != null) {
                        m27VarM6511c.f20727d = Math.max(m27VarM6511c.f20727d, l.longValue());
                    }
                    if (z4) {
                        m27VarM6511c.f20744u = ((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue();
                    }
                    if (z4) {
                        m27VarM6511c.f20729f = hd9Var.f12591b;
                        l27Var.m6510b(m27VarM6511c, nv4.m7754m(y27Var.f41222e - y27Var.f41221d, 0L, 300000L) + d27Var.f5389c, true);
                        t07 t07Var3 = l27Var.f19006c;
                        xf8Var = m27VarM6511c.f20735l;
                        if (xf8Var != null) {
                            xf8Var.mo895i(null);
                        }
                        zs0 zs0Var = new zs0((Object) m27VarM6511c, (Object) l27Var, (Object) t07Var3, (Object) d27Var, (nn1) null, (byte) 13);
                        m27Var3 = m27VarM6511c;
                        l27Var = l27Var;
                        m27Var3.f20735l = e65.m2776G(q41Var, null, null, zs0Var, 3);
                    } else {
                        if (z14.m12812k(y27Var.f41218a, "duplicate")) {
                            Long l2 = y27Var.f41220c;
                            long j2 = hd9Var.f12591b;
                            if (l2 != null && l2.longValue() == j2) {
                                m27VarM6511c.f20729f = hd9Var.f12591b;
                                l27Var.m6510b(m27VarM6511c, nv4.m7754m(y27Var.f41222e - y27Var.f41221d, 0L, 300000L) + d27Var.f5389c, true);
                                t07 t07Var4 = l27Var.f19006c;
                                xf8Var = m27VarM6511c.f20735l;
                                if (xf8Var != null) {
                                    xf8Var.mo895i(null);
                                }
                                zs0 zs0Var2 = new zs0((Object) m27VarM6511c, (Object) l27Var, (Object) t07Var4, (Object) d27Var, (nn1) null, (byte) 13);
                                m27Var3 = m27VarM6511c;
                                l27Var = l27Var;
                                m27Var3.f20735l = e65.m2776G(q41Var, null, null, zs0Var2, 3);
                            }
                        }
                        m27Var3 = m27VarM6511c;
                    }
                    m27Var3.f20734k = 0;
                    hd9 hd9Var2 = m27Var3.f20731h;
                    if (hd9Var2 != null) {
                        m27Var3.f20731h = null;
                        l27Var.m6521m(m27Var3, hd9Var2);
                    }
                } else {
                    m27Var3 = m27VarM6511c;
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return;
                    }
                    b17 b17Var = (b17) ((nq7) qq7Var).f24238a;
                    if (l27Var.m6515g(m27Var3, b17Var)) {
                        return;
                    }
                    if (b17Var.mo825c()) {
                        int i = m27Var3.f20734k + 1;
                        m27Var3.f20734k = i;
                        jn0 jn0Var = new jn0(l27Var.f19022s, l27Var.m6519k(i, b17Var), l27Var, m27Var3, d27Var, null, (byte) 6);
                        l27Var = l27Var;
                        m27Var3.f20733j = e65.m2776G(q41Var, null, null, jn0Var, 3);
                    } else {
                        hd9 hd9Var3 = m27Var3.f20731h;
                        if (hd9Var3 != null) {
                            m27Var3.f20731h = null;
                            l27Var.m6521m(m27Var3, hd9Var3);
                        }
                    }
                }
                l27Var.m6517i(m27Var3);
                return;
            }
            return;
        }
        if (i27Var instanceof f27) {
            f27 f27Var = (f27) i27Var;
            m27 m27VarM6511c2 = l27Var.m6511c(f27Var.f8755a);
            if (m27VarM6511c2 != null) {
                m27VarM6511c2.f20733j = null;
                long j3 = m27VarM6511c2.f20728e;
                hd9 hd9Var4 = f27Var.f8756b;
                if (j3 == hd9Var4.f12591b) {
                    l27Var.m6521m(m27VarM6511c2, hd9Var4);
                    return;
                }
                hd9 hd9Var5 = m27VarM6511c2.f20731h;
                if (hd9Var5 != null) {
                    m27VarM6511c2.f20731h = null;
                    l27Var.m6521m(m27VarM6511c2, hd9Var5);
                    return;
                }
                return;
            }
            return;
        }
        if (i27Var instanceof c27) {
            c27 c27Var = (c27) i27Var;
            m27 m27VarM6511c3 = l27Var.m6511c(c27Var.f3574a);
            if (m27VarM6511c3 != null) {
                q41 q41Var2 = m27VarM6511c3.f20726c;
                if (c27Var.f3575b == m27VarM6511c3.f20736m) {
                    m27VarM6511c3.f20737n = null;
                    qq7 qq7Var2 = c27Var.f3576c;
                    if (!(qq7Var2 instanceof pq7)) {
                        m27Var = m27VarM6511c3;
                        if (!(qq7Var2 instanceof nq7)) {
                            fr2.m3615n();
                            return;
                        }
                        b17 b17Var2 = (b17) ((nq7) qq7Var2).f24238a;
                        if (l27Var.m6515g(m27Var, b17Var2)) {
                            return;
                        }
                        m27Var.f20740q = e65.m2776G(q41Var2, null, null, new j27((Object) l27Var, (Object) qq7Var2, (Object) l27Var.f19009f, nn1Var, (byte) 0), 3);
                        if (b17Var2.mo825c()) {
                            int i2 = m27Var.f20742s + 1;
                            m27Var.f20742s = i2;
                            m27Var2 = m27Var;
                            jn0 jn0Var2 = new jn0(l27Var.f19022s, l27Var.m6519k(i2, b17Var2), l27Var, m27Var2, c27Var, null, (byte) 5);
                            l27Var = l27Var;
                            m27Var2.f20738o = e65.m2776G(q41Var2, null, null, jn0Var2, 3);
                        }
                        l27Var.m6517i(m27Var2);
                        return;
                    }
                    m27VarM6511c3.f20744u = ((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue();
                    l27Var.m6510b(m27VarM6511c3, m27VarM6511c3.f20743t + 60000, false);
                    m27VarM6511c3.f20742s = 0;
                    if (((Collection) ((pq7) qq7Var2).f27693a).isEmpty()) {
                        m27Var = m27VarM6511c3;
                    } else {
                        m27Var = m27VarM6511c3;
                        l27Var = this;
                        e65.m2776G(q41Var2, null, null, new C0177ep(m27VarM6511c3, this, qq7Var2, nn1Var, (byte) 15), 3);
                    }
                    l27Var.m6520l(m27Var, false);
                    m27Var2 = m27Var;
                    l27Var.m6517i(m27Var2);
                    return;
                }
                return;
            }
            return;
        }
        if (i27Var instanceof e27) {
            e27 e27Var = (e27) i27Var;
            m27 m27VarM6511c4 = l27Var.m6511c(e27Var.f7053a);
            if (m27VarM6511c4 == null || e27Var.f7054b != m27VarM6511c4.f20736m) {
                return;
            }
            m27VarM6511c4.f20738o = null;
            l27Var.m6520l(m27VarM6511c4, true);
            return;
        }
        if (!(i27Var instanceof y17)) {
            if (i27Var instanceof a27) {
                m27 m27VarM6511c5 = l27Var.m6511c(((a27) i27Var).f82a);
                if (m27VarM6511c5 != null) {
                    l27Var.m6517i(m27VarM6511c5);
                    return;
                }
                return;
            }
            if (!(i27Var instanceof w17)) {
                fr2.m3615n();
                return;
            }
            t07 t07Var5 = l27Var.f19006c;
            l27Var.f19019p = t07Var5 != null ? Long.valueOf(t07Var5.f33185b) : null;
            m27 m27Var9 = l27Var.f19017n;
            String str2 = m27Var9 != null ? m27Var9.f20725b : null;
            l27Var.m6512d(true);
            ((w17) i27Var).f37963a.m889d0(str2);
            return;
        }
        y17 y17Var = (y17) i27Var;
        m27 m27VarM6511c6 = l27Var.m6511c(y17Var.f41181a);
        if (m27VarM6511c6 != null) {
            m27VarM6511c6.f20747x = null;
            qq7 qq7Var3 = y17Var.f41184d;
            if (qq7Var3 instanceof pq7) {
                m27VarM6511c6.f20748y = 0;
                y27 y27Var2 = (y27) ((pq7) qq7Var3).f27693a;
                if (y27Var2.f41219b && y17Var.f41182b == m27VarM6511c6.f20729f) {
                    m27VarM6511c6.f20744u = ((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue();
                    l27Var.m6510b(m27VarM6511c6, nv4.m7754m(y27Var2.f41222e - y27Var2.f41221d, 0L, 300000L) + y17Var.f41183c, false);
                }
            } else {
                if (!(qq7Var3 instanceof nq7)) {
                    fr2.m3615n();
                    return;
                }
                b17 b17Var3 = (b17) ((nq7) qq7Var3).f24238a;
                if (l27Var.m6515g(m27VarM6511c6, b17Var3)) {
                    return;
                }
                long jLongValue = ((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue();
                int i3 = m27VarM6511c6.f20748y + 1;
                m27VarM6511c6.f20748y = i3;
                m27VarM6511c6.f20749z = l27Var.m6519k(i3, b17Var3) + jLongValue;
            }
            l27Var.m6517i(m27VarM6511c6);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6515g(m27 m27Var, b17 b17Var) {
        if (b17Var instanceof a17) {
            m6512d(true);
            m6516h();
            return true;
        }
        if (!(b17Var instanceof w07)) {
            return false;
        }
        m27Var.f20730g = true;
        xf8 xf8Var = m27Var.f20735l;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        m27Var.f20735l = null;
        xf8 xf8Var2 = m27Var.f20732i;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        m27Var.f20732i = null;
        xf8 xf8Var3 = m27Var.f20733j;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        m27Var.f20733j = null;
        m27Var.f20731h = null;
        xf8 xf8Var4 = m27Var.f20747x;
        if (xf8Var4 != null) {
            xf8Var4.mo895i(null);
        }
        m27Var.f20747x = null;
        xf8 xf8Var5 = m27Var.f20746w;
        if (xf8Var5 != null) {
            xf8Var5.mo895i(null);
        }
        m27Var.f20745v = 0L;
        m6509a(m27Var);
        m6517i(m27Var);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m6516h() {
        mg8 mg8Var = this.f19008e.f32186i;
        t07 t07Var = this.f19006c;
        if (t07Var != null) {
            long j = t07Var.f33185b;
            Long l = this.f19019p;
            if (l == null || j != l.longValue()) {
                zo1 zo1Var = this.f19004a;
                co8 co8Var = new co8((p34) zo1Var.mo672f().mo89O(ko3.f18367w));
                long j2 = this.f19018o + 1;
                this.f19018o = j2;
                String str = (String) this.f19022s.f33285d.mo240b();
                q41 q41VarM5358e = iz1.m5358e(zo1Var.mo672f().mo88J(co8Var));
                m27 m27Var = new m27(j2, str, q41VarM5358e);
                this.f19017n = m27Var;
                this.f19020q = gp4.m4227F((sa6) mg8Var.getValue());
                m6517i(m27Var);
                m27Var.f20741r = e65.m2776G(q41VarM5358e, null, null, new w05(this, null, (byte) 12), 3);
                m6513e(m27Var, (sa6) mg8Var.getValue());
                m6509a(m27Var);
                m27Var.f20742s = 0;
                m6520l(m27Var, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX INFO: renamed from: i */
    public final void m6517i(m27 m27Var) {
        Boolean bool;
        boolean z = m27Var.f20730g;
        t27 t27Var = this.f19022s;
        if (z) {
            bool = null;
        } else if (((Number) ((w73) t27Var.f33284c.f15462j).mo240b()).longValue() < m27Var.f20745v) {
            bool = Boolean.TRUE;
        } else if (m27Var.f20732i == null && m27Var.f20733j == null && m27Var.f20747x == null) {
            bool = null;
        } else {
            bool = Boolean.FALSE;
        }
        t27Var.f33286e.m7181m(null, new u27(m27Var.f20725b, m27Var.f20730g, m27Var.f20737n != null, bool));
    }

    /* JADX INFO: renamed from: j */
    public final void m6518j() {
        m27 m27Var = this.f19017n;
        if (m27Var == null) {
            return;
        }
        String str = m27Var.f20725b;
        long j = m27Var.f20727d;
        long j2 = m27Var.f20745v;
        m6512d(false);
        zo1 zo1Var = this.f19004a;
        co8 co8Var = new co8((p34) zo1Var.mo672f().mo89O(ko3.f18367w));
        long j3 = this.f19018o + 1;
        this.f19018o = j3;
        m27 m27Var2 = new m27(j3, str, iz1.m5358e(zo1Var.mo672f().mo88J(co8Var)));
        m27Var2.f20727d = j;
        this.f19017n = m27Var2;
        m6510b(m27Var2, j2, false);
        m6513e(m27Var2, (sa6) this.f19008e.f32186i.getValue());
        m6509a(m27Var2);
        m27Var2.f20742s = 0;
        m6520l(m27Var2, true);
        m6517i(m27Var2);
    }

    /* JADX INFO: renamed from: k */
    public final long m6519k(int i, b17 b17Var) {
        long jM7752k = 1000 << nv4.m7752k(i - 1, 0, 5);
        if (jM7752k > 30000) {
            jM7752k = 30000;
        }
        long jLongValue = ((Number) ((y73) this.f19022s.f33284c.f15464l).mo37c(Long.valueOf(jM7752k))).longValue();
        if (jLongValue < 100) {
            jLongValue = 100;
        }
        Long lMo826d = b17Var.mo826d();
        return Math.max(jLongValue, lMo826d != null ? lMo826d.longValue() : 0L);
    }

    /* JADX INFO: renamed from: l */
    public final void m6520l(m27 m27Var, boolean z) {
        if (this.f19007d) {
            boolean z2 = m27Var.f20730g;
            q41 q41Var = m27Var.f20726c;
            if (z2 || m27Var.f20737n != null) {
                return;
            }
            long j = m27Var.f20736m;
            h17 h17Var = this.f19009f;
            m27Var.f20743t = ((Number) ((w73) this.f19022s.f33284c.f15462j).mo240b()).longValue();
            nn1 nn1Var = null;
            m27Var.f20737n = e65.m2776G(q41Var, null, null, new jn0(this.f19022s, m27Var, h17Var, this, j, (nn1) null), 3);
            m6517i(m27Var);
            if (z) {
                m27Var.f20739p = e65.m2776G(q41Var, null, null, new C0177ep(m27Var, this, h17Var, nn1Var, (byte) 16), 3);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6521m(m27 m27Var, hd9 hd9Var) {
        if (m27Var.f20730g || m27Var.f20732i != null) {
            return;
        }
        m27Var.f20732i = e65.m2776G(m27Var.f20726c, null, null, new jn0(this, m27Var, hd9Var, ((Number) ((w73) this.f19022s.f33284c.f15462j).mo240b()).longValue(), this.f19022s, (nn1) null), 3);
        m6517i(m27Var);
    }
}
