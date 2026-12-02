package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i93 extends cj1 {

    /* JADX INFO: renamed from: a */
    public final long f14091a;

    /* JADX INFO: renamed from: b */
    public final boolean f14092b;

    /* JADX INFO: renamed from: c */
    public final boolean f14093c;

    /* JADX INFO: renamed from: d */
    public HashSet f14094d;

    /* JADX INFO: renamed from: e */
    public final ye5 f14095e;

    /* JADX INFO: renamed from: f */
    public final ky5 f14096f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ k93 f14097g;

    public i93(k93 k93Var, long j, boolean z, boolean z2, jl9 jl9Var) {
        this.f14097g = k93Var;
        this.f14091a = j;
        this.f14092b = z;
        this.f14093c = z2;
        ye5 ye5Var = hx7.f13446a;
        this.f14095e = new ye5();
        this.f14096f = new ky5(n16.f23114l, fv7.f10092W);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: a */
    public final void mo1748a(hj1 hj1Var, m83 m83Var) {
        this.f14097g.f17473b.mo1748a(hj1Var, m83Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: b */
    public final ye5 mo1749b(hj1 hj1Var, t98 t98Var, m83 m83Var) {
        return this.f14097g.f17473b.mo1749b(hj1Var, t98Var, m83Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: c */
    public final void mo1750c() {
        this.f14097g.f17451A--;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: d */
    public final boolean mo1751d() {
        return this.f14097g.f17473b.mo1751d();
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: e */
    public final boolean mo1752e() {
        return this.f14092b;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: f */
    public final boolean mo1753f() {
        return this.f14093c;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: g */
    public final long mo1754g() {
        return this.f14091a;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: h */
    public final bj1 mo1755h() {
        return this.f14097g.f17479h;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: i */
    public final n16 mo1756i() {
        return (n16) this.f14096f.getValue();
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: j */
    public final qo1 mo1757j() {
        return this.f14097g.f17473b.mo1757j();
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: k */
    public final boolean mo1758k() {
        return this.f14097g.f17473b.mo1758k();
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: l */
    public final void mo1759l(hj1 hj1Var) {
        k93 k93Var = this.f14097g;
        cj1 cj1Var = k93Var.f17473b;
        cj1Var.mo1759l(k93Var.f17479h);
        cj1Var.mo1759l(hj1Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: m */
    public final zc5 mo1760m(ad5 ad5Var) {
        return this.f14097g.f17473b.mo1760m(ad5Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: n */
    public final ye5 mo1761n(hj1 hj1Var, t98 t98Var, ye5 ye5Var) {
        return this.f14097g.f17473b.mo1761n(hj1Var, t98Var, ye5Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: o */
    public final void mo1762o(Set set) {
        HashSet hashSet = this.f14094d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f14094d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: p */
    public final void mo1763p(k93 k93Var) {
        this.f14095e.m12610a(k93Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: q */
    public final void mo1764q(hj7 hj7Var) {
        this.f14097g.f17473b.mo1764q(hj7Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: r */
    public final void mo1765r(hj1 hj1Var) {
        this.f14097g.f17473b.mo1765r(hj1Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: s */
    public final u61 mo1766s(xh2 xh2Var) {
        return this.f14097g.f17473b.mo1766s(xh2Var);
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: t */
    public final void mo1767t() {
        this.f14097g.f17451A++;
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: u */
    public final void mo1768u(k93 k93Var) {
        HashSet<Set> hashSet = this.f14094d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                k93Var.getClass();
                set.remove(k93Var.m6099y());
            }
        }
        if (k93Var != null) {
            this.f14095e.m12621l(k93Var);
        }
    }

    @Override // p000.cj1
    /* JADX INFO: renamed from: v */
    public final void mo1769v(hj1 hj1Var) {
        this.f14097g.f17473b.mo1769v(hj1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public final void m4916w() {
        ye5 ye5Var = this.f14095e;
        if (ye5Var.m12617h()) {
            HashSet hashSet = this.f14094d;
            if (hashSet != null) {
                Object[] objArr = ye5Var.f41744b;
                long[] jArr = ye5Var.f41743a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    k93 k93Var = (k93) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(k93Var.m6099y());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            ye5Var.m12611b();
        }
    }
}
