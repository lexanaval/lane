package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tw5 implements t15 {

    /* JADX INFO: renamed from: a */
    public final List f34773a;

    /* JADX INFO: renamed from: b */
    public final int f34774b;

    /* JADX INFO: renamed from: c */
    public final int f34775c;

    /* JADX INFO: renamed from: d */
    public final int f34776d;

    /* JADX INFO: renamed from: e */
    public final bv5 f34777e;

    /* JADX INFO: renamed from: f */
    public final int f34778f;

    /* JADX INFO: renamed from: g */
    public final int f34779g;

    /* JADX INFO: renamed from: h */
    public final int f34780h;

    /* JADX INFO: renamed from: i */
    public final w15 f34781i;

    /* JADX INFO: renamed from: j */
    public final w15 f34782j;

    /* JADX INFO: renamed from: k */
    public final float f34783k;

    /* JADX INFO: renamed from: l */
    public final int f34784l;

    /* JADX INFO: renamed from: m */
    public final boolean f34785m;

    /* JADX INFO: renamed from: n */
    public final ko3 f34786n;

    /* JADX INFO: renamed from: o */
    public final t15 f34787o;

    /* JADX INFO: renamed from: p */
    public final boolean f34788p;

    /* JADX INFO: renamed from: q */
    public final List f34789q;

    /* JADX INFO: renamed from: r */
    public final List f34790r;

    /* JADX INFO: renamed from: s */
    public final zo1 f34791s;

    /* JADX INFO: renamed from: t */
    public final e42 f34792t;

    /* JADX INFO: renamed from: u */
    public final long f34793u;

    public tw5(List list, int i, int i2, int i3, bv5 bv5Var, int i4, int i5, int i6, w15 w15Var, w15 w15Var2, float f, int i7, boolean z, ko3 ko3Var, t15 t15Var, boolean z2, List list2, List list3, zo1 zo1Var, e42 e42Var, long j) {
        this.f34773a = list;
        this.f34774b = i;
        this.f34775c = i2;
        this.f34776d = i3;
        this.f34777e = bv5Var;
        this.f34778f = i4;
        this.f34779g = i5;
        this.f34780h = i6;
        this.f34781i = w15Var;
        this.f34782j = w15Var2;
        this.f34783k = f;
        this.f34784l = i7;
        this.f34785m = z;
        this.f34786n = ko3Var;
        this.f34787o = t15Var;
        this.f34788p = z2;
        this.f34789q = list2;
        this.f34790r = list3;
        this.f34791s = zo1Var;
        this.f34792t = e42Var;
        this.f34793u = j;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: a */
    public final int mo276a() {
        return this.f34787o.mo276a();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: b */
    public final int mo277b() {
        return this.f34787o.mo277b();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: c */
    public final Map mo278c() {
        return this.f34787o.mo278c();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: d */
    public final void mo279d() {
        this.f34787o.mo279d();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: e */
    public final y73 mo1698e() {
        return this.f34787o.mo1698e();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: f */
    public final m83 mo1699f() {
        return this.f34787o.mo1699f();
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: g */
    public final y73 mo280g() {
        return this.f34787o.mo280g();
    }

    /* JADX INFO: renamed from: h */
    public final tw5 m10421h(int i) {
        int i2;
        int i3 = this.f34774b + this.f34775c;
        if (this.f34788p) {
            return null;
        }
        List list = this.f34773a;
        if (list.isEmpty() || this.f34781i == null || (i2 = this.f34784l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.f34783k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.f34782j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        w15 w15Var = (w15) xb1.m12058i0(list);
        w15 w15Var2 = (w15) xb1.m12067r0(list);
        int i4 = this.f34779g;
        int i5 = this.f34778f;
        if (i < 0) {
            if (Math.min((w15Var.f37961j + i3) - i5, (w15Var2.f37961j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - w15Var.f37961j, i4 - w15Var2.f37961j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((w15) list.get(i6)).m11232a(i);
        }
        List list2 = this.f34789q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((w15) list2.get(i7)).m11232a(i);
        }
        List list3 = this.f34790r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((w15) list3.get(i8)).m11232a(i);
        }
        return new tw5(this.f34773a, this.f34774b, this.f34775c, this.f34776d, this.f34777e, this.f34778f, this.f34779g, this.f34780h, this.f34781i, this.f34782j, f, i2, this.f34785m || i > 0, this.f34786n, this.f34787o, this.f34788p, this.f34789q, this.f34790r, this.f34791s, this.f34792t, this.f34793u);
    }

    /* JADX INFO: renamed from: i */
    public final long m10422i() {
        t15 t15Var = this.f34787o;
        return (((long) t15Var.mo277b()) << 32) | (((long) t15Var.mo276a()) & 4294967295L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ tw5(int i, int i2, int i3, int i4, int i5, int i6, ko3 ko3Var, t15 t15Var, zo1 zo1Var, e42 e42Var, long j) {
        wn2 wn2Var = wn2.f38991i;
        this(wn2Var, i, i2, i3, bv5.f3295j, i4, i5, i6, null, null, 0.0f, 0, false, ko3Var, t15Var, false, wn2Var, wn2Var, zo1Var, e42Var, j);
    }
}
