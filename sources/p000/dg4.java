package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dg4 implements oh4 {

    /* JADX INFO: renamed from: a */
    public final int f6107a;

    /* JADX INFO: renamed from: b */
    public final Object f6108b;

    /* JADX INFO: renamed from: c */
    public final int f6109c;

    /* JADX INFO: renamed from: d */
    public final ce4 f6110d;

    /* JADX INFO: renamed from: e */
    public final int f6111e;

    /* JADX INFO: renamed from: f */
    public final int f6112f;

    /* JADX INFO: renamed from: g */
    public final List f6113g;

    /* JADX INFO: renamed from: h */
    public final long f6114h;

    /* JADX INFO: renamed from: i */
    public final Object f6115i;

    /* JADX INFO: renamed from: j */
    public final gh4 f6116j;

    /* JADX INFO: renamed from: k */
    public final long f6117k;

    /* JADX INFO: renamed from: l */
    public final int f6118l;

    /* JADX INFO: renamed from: m */
    public final int f6119m;

    /* JADX INFO: renamed from: n */
    public final int f6120n;

    /* JADX INFO: renamed from: o */
    public final int f6121o;

    /* JADX INFO: renamed from: p */
    public final int f6122p;

    /* JADX INFO: renamed from: q */
    public final int f6123q;

    /* JADX INFO: renamed from: r */
    public final int f6124r;

    /* JADX INFO: renamed from: s */
    public int f6125s = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: t */
    public int f6126t;

    /* JADX INFO: renamed from: u */
    public int f6127u;

    /* JADX INFO: renamed from: v */
    public final long f6128v;

    /* JADX INFO: renamed from: w */
    public long f6129w;

    /* JADX INFO: renamed from: x */
    public int f6130x;

    /* JADX INFO: renamed from: y */
    public int f6131y;

    /* JADX INFO: renamed from: z */
    public boolean f6132z;

    public dg4(int i, Object obj, int i2, int i3, ce4 ce4Var, int i4, int i5, List list, long j, Object obj2, gh4 gh4Var, long j2, int i6, int i7) {
        this.f6107a = i;
        this.f6108b = obj;
        this.f6109c = i2;
        this.f6110d = ce4Var;
        this.f6111e = i4;
        this.f6112f = i5;
        this.f6113g = list;
        this.f6114h = j;
        this.f6115i = obj2;
        this.f6116j = gh4Var;
        this.f6117k = j2;
        this.f6118l = i6;
        this.f6119m = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((l36) list.get(i8)).f19044j);
        }
        this.f6120n = iMax;
        this.f6124r = i3;
        this.f6122p = iMax;
        int i9 = this.f6109c;
        this.f6121o = i9;
        this.f6123q = 0;
        this.f6128v = (((long) i9) << 32) | (((long) iMax) & 4294967295L);
        this.f6129w = 0L;
        this.f6130x = -1;
        this.f6131y = -1;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: a */
    public final int mo2389a() {
        return this.f6123q;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: b */
    public final int mo2390b() {
        return this.f6119m;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: c */
    public final int mo2391c() {
        return this.f6122p;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: d */
    public final long mo2392d() {
        return this.f6117k;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: e */
    public final List mo2393e() {
        return this.f6113g;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: f */
    public final int mo2394f() {
        return this.f6124r;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: g */
    public final long mo2395g(int i) {
        return this.f6129w;
    }

    @Override // p000.oh4
    public final int getIndex() {
        return this.f6107a;
    }

    @Override // p000.oh4
    public final Object getKey() {
        return this.f6108b;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: h */
    public final int mo2396h() {
        return this.f6118l;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: i */
    public final int mo2397i() {
        return this.f6121o;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: j */
    public final void mo2398j() {
        this.f6132z = true;
    }

    @Override // p000.oh4
    /* JADX INFO: renamed from: k */
    public final void mo2399k(int i, int i2, int i3, int i4) {
        m2402n(i, i2, i3, i4, -1, -1);
    }

    /* JADX INFO: renamed from: l */
    public final int m2400l() {
        return this.f6122p + this.f6124r;
    }

    /* JADX INFO: renamed from: m */
    public final void m2401m(k36 k36Var, boolean z) {
        if (this.f6125s == Integer.MIN_VALUE) {
            vy3.m11157a("position() should be called first");
        }
        List list = this.f6113g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            l36 l36Var = (l36) list.get(i);
            int i2 = this.f6126t - l36Var.f19044j;
            int i3 = this.f6127u;
            long j = this.f6129w;
            ch4 ch4VarM4093a = this.f6116j.m4093a(i, this.f6108b);
            dd3 dd3Var = null;
            byte b = 0;
            if (ch4VarM4093a != null) {
                if (z) {
                    ch4VarM4093a.f4305n = j;
                } else {
                    long jM8248d = p04.m8248d(!p04.m8246b(ch4VarM4093a.f4305n, 9223372034707292159L) ? ch4VarM4093a.f4305n : j, ((p04) ch4VarM4093a.f4309r.getValue()).f26552a);
                    int i4 = (int) (j & 4294967295L);
                    if (((i4 <= i2 && ((int) (jM8248d & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jM8248d & 4294967295L)) >= i3)) && ((Boolean) ch4VarM4093a.f4299h.getValue()).booleanValue()) {
                        e65.m2776G(ch4VarM4093a.f4292a, null, null, new zg4(ch4VarM4093a, b == true ? 1 : 0, (byte) 1), 3);
                    }
                    j = jM8248d;
                }
                dd3Var = ch4VarM4093a.f4306o;
            }
            long jM8248d2 = p04.m8248d(j, this.f6114h);
            if (!z && ch4VarM4093a != null) {
                ch4VarM4093a.f4304m = jM8248d2;
            }
            if (dd3Var != null) {
                k36Var.m6006e(l36Var);
                l36Var.mo3184d0(p04.m8248d(jM8248d2, l36Var.f19047m), 0.0f, dd3Var);
            } else {
                k36.m6002q(k36Var, l36Var, jM8248d2);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2402n(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f6125s = i4;
        if (this.f6110d == ce4.f4131j) {
            i2 = (i3 - i2) - this.f6109c;
        }
        this.f6129w = (((long) i2) << 32) | (((long) i) & 4294967295L);
        this.f6130x = i5;
        this.f6131y = i6;
        this.f6126t = -this.f6111e;
        this.f6127u = i4 + this.f6112f;
    }
}
