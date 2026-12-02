package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class si4 implements oh4 {

    /* JADX INFO: renamed from: a */
    public final int f32344a;

    /* JADX INFO: renamed from: b */
    public final List f32345b;

    /* JADX INFO: renamed from: c */
    public final boolean f32346c;

    /* JADX INFO: renamed from: d */
    public final kx0 f32347d;

    /* JADX INFO: renamed from: e */
    public final lx0 f32348e;

    /* JADX INFO: renamed from: f */
    public final ce4 f32349f;

    /* JADX INFO: renamed from: g */
    public final int f32350g;

    /* JADX INFO: renamed from: h */
    public final int f32351h;

    /* JADX INFO: renamed from: i */
    public final int f32352i;

    /* JADX INFO: renamed from: j */
    public final long f32353j;

    /* JADX INFO: renamed from: k */
    public final Object f32354k;

    /* JADX INFO: renamed from: l */
    public final Object f32355l;

    /* JADX INFO: renamed from: m */
    public final gh4 f32356m;

    /* JADX INFO: renamed from: n */
    public final long f32357n;

    /* JADX INFO: renamed from: o */
    public int f32358o;

    /* JADX INFO: renamed from: p */
    public final int f32359p;

    /* JADX INFO: renamed from: q */
    public final int f32360q;

    /* JADX INFO: renamed from: r */
    public final int f32361r;

    /* JADX INFO: renamed from: s */
    public final int f32362s;

    /* JADX INFO: renamed from: t */
    public final int f32363t;

    /* JADX INFO: renamed from: u */
    public final int f32364u;

    /* JADX INFO: renamed from: v */
    public boolean f32365v;

    /* JADX INFO: renamed from: w */
    public int f32366w = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    public int f32367x;

    /* JADX INFO: renamed from: y */
    public int f32368y;

    /* JADX INFO: renamed from: z */
    public final int[] f32369z;

    public si4(int i, List list, boolean z, kx0 kx0Var, lx0 lx0Var, ce4 ce4Var, int i2, int i3, int i4, long j, Object obj, Object obj2, gh4 gh4Var, long j2) {
        this.f32344a = i;
        this.f32345b = list;
        this.f32346c = z;
        this.f32347d = kx0Var;
        this.f32348e = lx0Var;
        this.f32349f = ce4Var;
        this.f32350g = i2;
        this.f32351h = i3;
        this.f32352i = i4;
        this.f32353j = j;
        this.f32354k = obj;
        this.f32355l = obj2;
        this.f32356m = gh4Var;
        this.f32357n = j2;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            l36 l36Var = (l36) list.get(i6);
            boolean z2 = this.f32346c;
            i5 += z2 ? l36Var.f19044j : l36Var.f19043i;
            iMax = Math.max(iMax, !z2 ? l36Var.f19044j : l36Var.f19043i);
        }
        this.f32359p = i5;
        this.f32364u = iMax;
        this.f32369z = new int[this.f32345b.size() << 1];
        if (this.f32346c) {
            this.f32363t = this.f32352i;
            this.f32361r = i5;
            this.f32360q = iMax;
            this.f32362s = 0;
            return;
        }
        this.f32363t = 0;
        this.f32361r = iMax;
        this.f32360q = i5;
        this.f32362s = this.f32352i;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: a */
    public final int mo2389a() {
        return this.f32362s;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: b */
    public final int mo2390b() {
        return 1;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: c */
    public final int mo2391c() {
        return this.f32361r;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: d */
    public final long mo2392d() {
        return this.f32357n;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: e */
    public final List mo2393e() {
        return this.f32345b;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: f */
    public final int mo2394f() {
        return this.f32363t;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: g */
    public final long mo2395g(int i) {
        if (i == 0 && this.f32345b.size() == 0) {
            int i2 = this.f32358o;
            return this.f32346c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i << 1;
        int[] iArr = this.f32369z;
        return (((long) iArr[i3]) << 32) | (((long) iArr[i3 + 1]) & 4294967295L);
    }

    @Override // p000.oh4
    public final int getIndex() {
        return this.f32344a;
    }

    @Override // p000.oh4
    public final Object getKey() {
        return this.f32354k;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: h */
    public final int mo2396h() {
        return 0;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: i */
    public final int mo2397i() {
        return this.f32360q;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: j */
    public final void mo2398j() {
        this.f32365v = true;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: k */
    public final void mo2399k(int i, int i2, int i3, int i4) {
        m9831o(i, i3, i4);
    }

    /* JADX INFO: renamed from: l */
    public final int m9828l(long j) {
        return (int) (this.f32346c ? j & 4294967295L : j >> 32);
    }

    /* JADX INFO: renamed from: m */
    public final int m9829m() {
        int i;
        int i2;
        if (this.f32346c) {
            i = this.f32361r;
            i2 = this.f32363t;
        } else {
            i = this.f32360q;
            i2 = this.f32362s;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: n */
    public final void m9830n(k36 k36Var, boolean z) {
        if (this.f32366w == Integer.MIN_VALUE) {
            vy3.m11157a("position() should be called first");
        }
        List list = this.f32345b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            l36 l36Var = (l36) list.get(i);
            int i2 = this.f32367x;
            boolean z2 = this.f32346c;
            int i3 = i2 - (z2 ? l36Var.f19044j : l36Var.f19043i);
            int i4 = this.f32368y;
            long jMo2395g = mo2395g(i);
            ch4 ch4VarM4093a = this.f32356m.m4093a(i, this.f32354k);
            dd3 dd3Var = null;
            if (ch4VarM4093a != null) {
                if (z) {
                    ch4VarM4093a.f4305n = jMo2395g;
                } else {
                    if (!p04.m8246b(ch4VarM4093a.f4305n, 9223372034707292159L)) {
                        jMo2395g = ch4VarM4093a.f4305n;
                    }
                    long jM8248d = p04.m8248d(jMo2395g, ((p04) ch4VarM4093a.f4309r.getValue()).f26552a);
                    if (((m9828l(jMo2395g) <= i3 && m9828l(jM8248d) <= i3) || (m9828l(jMo2395g) >= i4 && m9828l(jM8248d) >= i4)) && ((Boolean) ch4VarM4093a.f4299h.getValue()).booleanValue()) {
                        e65.m2776G(ch4VarM4093a.f4292a, null, null, new zg4(ch4VarM4093a, null, (byte) 1), 3);
                    }
                    jMo2395g = jM8248d;
                }
                dd3Var = ch4VarM4093a.f4306o;
            } else {
                list = list;
                size = size;
            }
            long jM8248d2 = p04.m8248d(jMo2395g, this.f32353j);
            if (!z && ch4VarM4093a != null) {
                ch4VarM4093a.f4304m = jM8248d2;
            }
            if (z2) {
                if (dd3Var != null) {
                    k36Var.m6006e(l36Var);
                    l36Var.mo3184d0(p04.m8248d(jM8248d2, l36Var.f19047m), 0.0f, dd3Var);
                } else {
                    k36.m6002q(k36Var, l36Var, jM8248d2);
                }
            } else if (dd3Var == null) {
                k36.m6000l(k36Var, l36Var, jM8248d2);
            } else if (k36Var.mo6004c() == ce4.f4130i || k36Var.mo6005d() == 0) {
                k36Var.m6006e(l36Var);
                l36Var.mo3184d0(p04.m8248d(jM8248d2, l36Var.f19047m), 0.0f, dd3Var);
            } else {
                int iMo6005d = (k36Var.mo6005d() - l36Var.f19043i) - ((int) (jM8248d2 >> 32));
                k36Var.m6006e(l36Var);
                l36Var.mo3184d0(p04.m8248d((((long) iMo6005d) << 32) | (((long) ((int) (jM8248d2 & 4294967295L))) & 4294967295L), l36Var.f19047m), 0.0f, dd3Var);
            }
            i++;
            list = list;
            size = size;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9831o(int i, int i2, int i3) {
        int i4;
        this.f32358o = i;
        boolean z = this.f32346c;
        this.f32366w = z ? i3 : i2;
        List list = this.f32345b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            l36 l36Var = (l36) list.get(i5);
            int i6 = i5 << 1;
            int[] iArr = this.f32369z;
            if (z) {
                kx0 kx0Var = this.f32347d;
                if (kx0Var == null) {
                    throw ml1.m7215c("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = kx0Var.mo5325a(l36Var.f19043i, i2, this.f32349f);
                iArr[i6 + 1] = i;
                i4 = l36Var.f19044j;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                lx0 lx0Var = this.f32348e;
                if (lx0Var == null) {
                    throw ml1.m7215c("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = lx0Var.m6999a(l36Var.f19044j, i3);
                i4 = l36Var.f19043i;
            }
            i += i4;
        }
        this.f32367x = -this.f32350g;
        this.f32368y = this.f32366w + this.f32351h;
    }
}
