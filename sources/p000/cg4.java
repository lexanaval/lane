package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cg4 implements t15 {

    /* JADX INFO: renamed from: a */
    public final eg4 f4234a;

    /* JADX INFO: renamed from: b */
    public final int f4235b;

    /* JADX INFO: renamed from: c */
    public final boolean f4236c;

    /* JADX INFO: renamed from: d */
    public final float f4237d;

    /* JADX INFO: renamed from: e */
    public final t15 f4238e;

    /* JADX INFO: renamed from: f */
    public final float f4239f;

    /* JADX INFO: renamed from: g */
    public final boolean f4240g;

    /* JADX INFO: renamed from: h */
    public final zo1 f4241h;

    /* JADX INFO: renamed from: i */
    public final e42 f4242i;

    /* JADX INFO: renamed from: j */
    public final int f4243j;

    /* JADX INFO: renamed from: k */
    public final y73 f4244k;

    /* JADX INFO: renamed from: l */
    public final y73 f4245l;

    /* JADX INFO: renamed from: m */
    public final int f4246m;

    /* JADX INFO: renamed from: n */
    public final List f4247n;

    /* JADX INFO: renamed from: o */
    public final int f4248o;

    /* JADX INFO: renamed from: p */
    public final int f4249p;

    /* JADX INFO: renamed from: q */
    public final int f4250q;

    /* JADX INFO: renamed from: r */
    public final bv5 f4251r;

    /* JADX INFO: renamed from: s */
    public final int f4252s;

    /* JADX INFO: renamed from: t */
    public final int f4253t;

    public cg4(eg4 eg4Var, int i, boolean z, float f, t15 t15Var, float f2, boolean z2, zo1 zo1Var, e42 e42Var, int i2, y73 y73Var, y73 y73Var2, int i3, List list, int i4, int i5, int i6, bv5 bv5Var, int i7, int i8) {
        this.f4234a = eg4Var;
        this.f4235b = i;
        this.f4236c = z;
        this.f4237d = f;
        this.f4238e = t15Var;
        this.f4239f = f2;
        this.f4240g = z2;
        this.f4241h = zo1Var;
        this.f4242i = e42Var;
        this.f4243j = i2;
        this.f4244k = y73Var;
        this.f4245l = y73Var2;
        this.f4246m = i3;
        this.f4247n = list;
        this.f4248o = i4;
        this.f4249p = i5;
        this.f4250q = i6;
        this.f4251r = bv5Var;
        this.f4252s = i7;
        this.f4253t = i8;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: a */
    public final int mo276a() {
        return this.f4238e.mo276a();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: b */
    public final int mo277b() {
        return this.f4238e.mo277b();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: c */
    public final Map mo278c() {
        return this.f4238e.mo278c();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: d */
    public final void mo279d() {
        this.f4238e.mo279d();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: e */
    public final y73 mo1698e() {
        return this.f4238e.mo1698e();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: f */
    public final m83 mo1699f() {
        return this.f4238e.mo1699f();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: g */
    public final y73 mo280g() {
        return this.f4238e.mo280g();
    }

    /* JADX INFO: renamed from: h */
    public final cg4 m1725h(int i, boolean z) {
        eg4 eg4Var;
        List list;
        int i2;
        long j;
        if (this.f4240g) {
            return null;
        }
        List list2 = this.f4247n;
        if (list2.isEmpty() || (eg4Var = this.f4234a) == null) {
            return null;
        }
        int i3 = eg4Var.f7647g;
        int i4 = this.f4235b - i;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        dg4 dg4Var = (dg4) xb1.m12058i0(list2);
        dg4 dg4Var2 = (dg4) xb1.m12067r0(list2);
        if (dg4Var.f6132z || dg4Var2.f6132z) {
            return null;
        }
        int i5 = this.f4249p;
        int i6 = this.f4248o;
        bv5 bv5Var = this.f4251r;
        if (i < 0) {
            if (Math.min((dg4Var.m2400l() + jo7.m5785H(dg4Var, bv5Var)) - i6, (dg4Var2.m2400l() + jo7.m5785H(dg4Var2, bv5Var)) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - jo7.m5785H(dg4Var, bv5Var), i5 - jo7.m5785H(dg4Var2, bv5Var)) <= i) {
            return null;
        }
        int size = list2.size();
        int i7 = 0;
        while (i7 < size) {
            dg4 dg4Var3 = (dg4) list2.get(i7);
            dg4Var3.getClass();
            if (dg4Var3.f6132z) {
                list = list2;
                i2 = size;
            } else {
                long j2 = dg4Var3.f6129w;
                long j3 = 4294967295L;
                dg4Var3.f6129w = (((long) ((int) (j2 >> 32))) << 32) | (((long) (((int) (j2 & 4294967295L)) + i)) & 4294967295L);
                if (z) {
                    int size2 = dg4Var3.f6113g.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        ch4 ch4VarM4093a = dg4Var3.f6116j.m4093a(i8, dg4Var3.f6108b);
                        if (ch4VarM4093a != null) {
                            long j4 = ch4VarM4093a.f4303l;
                            j = j3;
                            ch4VarM4093a.f4303l = (((long) ((int) (j4 >> 32))) << 32) | (((long) (((int) (j4 & j)) + i)) & j);
                        } else {
                            j = j3;
                        }
                        i8++;
                        list2 = list2;
                        j3 = j;
                        size = size;
                    }
                }
                list = list2;
                i2 = size;
            }
            i7++;
            i4 = i4;
            list2 = list;
            size = i2;
        }
        return new cg4(this.f4234a, i4, this.f4236c || i > 0, i, this.f4238e, this.f4239f, this.f4240g, this.f4241h, this.f4242i, this.f4243j, this.f4244k, this.f4245l, this.f4246m, list2, this.f4248o, this.f4249p, this.f4250q, bv5Var, this.f4252s, this.f4253t);
    }

    /* JADX INFO: renamed from: i */
    public final long m1726i() {
        t15 t15Var = this.f4238e;
        return (((long) t15Var.mo277b()) << 32) | (((long) t15Var.mo276a()) & 4294967295L);
    }
}
