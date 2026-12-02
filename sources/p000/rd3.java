package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rd3 extends xh9 {

    /* JADX INFO: renamed from: b */
    public float[] f30310b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f30311c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f30312d = true;

    /* JADX INFO: renamed from: e */
    public long f30313e = bc1.f2455i;

    /* JADX INFO: renamed from: f */
    public List f30314f;

    /* JADX INFO: renamed from: g */
    public boolean f30315g;

    /* JADX INFO: renamed from: h */
    public C0951zm f30316h;

    /* JADX INFO: renamed from: i */
    public y73 f30317i;

    /* JADX INFO: renamed from: j */
    public final s11 f30318j;

    /* JADX INFO: renamed from: k */
    public String f30319k;

    /* JADX INFO: renamed from: l */
    public float f30320l;

    /* JADX INFO: renamed from: m */
    public float f30321m;

    /* JADX INFO: renamed from: n */
    public float f30322n;

    /* JADX INFO: renamed from: o */
    public float f30323o;

    /* JADX INFO: renamed from: p */
    public float f30324p;

    /* JADX INFO: renamed from: q */
    public float f30325q;

    /* JADX INFO: renamed from: r */
    public float f30326r;

    /* JADX INFO: renamed from: s */
    public boolean f30327s;

    public rd3() {
        int i = hi9.f12865a;
        this.f30314f = wn2.f38991i;
        this.f30315g = true;
        this.f30318j = new s11(this, (byte) 27);
        this.f30319k = "";
        this.f30323o = 1.0f;
        this.f30324p = 1.0f;
        this.f30327s = true;
    }

    @Override // p000.xh9
    /* JADX INFO: renamed from: a */
    public final void mo2409a(md2 md2Var) {
        if (this.f30327s) {
            float[] fArrM6480a = this.f30310b;
            if (fArrM6480a == null) {
                fArrM6480a = l15.m6480a();
                this.f30310b = fArrM6480a;
            } else {
                l15.m6483d(fArrM6480a);
            }
            l15.m6487h(fArrM6480a, this.f30325q + this.f30321m, this.f30326r + this.f30322n);
            l15.m6484e(fArrM6480a, this.f30320l);
            l15.m6485f(fArrM6480a, this.f30323o, this.f30324p);
            l15.m6487h(fArrM6480a, -this.f30321m, -this.f30322n);
            this.f30327s = false;
        }
        if (this.f30315g) {
            if (!this.f30314f.isEmpty()) {
                C0951zm c0951zmM1818a = this.f30316h;
                if (c0951zmM1818a == null) {
                    c0951zmM1818a = AbstractC0100cn.m1818a();
                    this.f30316h = c0951zmM1818a;
                }
                i15.m4826D(this.f30314f, c0951zmM1818a);
            }
            this.f30315g = false;
        }
        oa1 oa1VarMo194y0 = md2Var.mo194y0();
        long jM7889E = oa1VarMo194y0.m7889E();
        oa1VarMo194y0.m7923v().mo9341i();
        try {
            ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
            float[] fArr = this.f30310b;
            if (fArr != null) {
                ((oa1) ct7Var.f5083j).m7923v().mo9345m(fArr);
            }
            C0951zm c0951zm = this.f30316h;
            if (!this.f30314f.isEmpty() && c0951zm != null) {
                ct7Var.m2113c(c0951zm, 1);
            }
            ArrayList arrayList = this.f30311c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((xh9) arrayList.get(i)).mo2409a(md2Var);
            }
        } finally {
            ov6.m8194v(oa1VarMo194y0, jM7889E);
        }
    }

    @Override // p000.xh9
    /* JADX INFO: renamed from: b */
    public final y73 mo9245b() {
        return this.f30317i;
    }

    @Override // p000.xh9
    /* JADX INFO: renamed from: d */
    public final void mo9246d(s11 s11Var) {
        this.f30317i = s11Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m9247e(int i, xh9 xh9Var) {
        ArrayList arrayList = this.f30311c;
        if (i < arrayList.size()) {
            arrayList.set(i, xh9Var);
        } else {
            arrayList.add(xh9Var);
        }
        m9249g(xh9Var);
        xh9Var.mo9246d(this.f30318j);
        m12175c();
    }

    /* JADX INFO: renamed from: f */
    public final void m9248f(long j) {
        if (!this.f30312d || j == 16) {
            return;
        }
        long j2 = this.f30313e;
        if (j2 == 16) {
            this.f30313e = j;
            return;
        }
        int i = hi9.f12865a;
        if (bc1.m1010h(j2) == bc1.m1010h(j) && bc1.m1009g(j2) == bc1.m1009g(j) && bc1.m1007e(j2) == bc1.m1007e(j)) {
            return;
        }
        this.f30312d = false;
        this.f30313e = bc1.f2455i;
    }

    /* JADX INFO: renamed from: g */
    public final void m9249g(xh9 xh9Var) {
        if (!(xh9Var instanceof iz5)) {
            if (xh9Var instanceof rd3) {
                rd3 rd3Var = (rd3) xh9Var;
                if (rd3Var.f30312d && this.f30312d) {
                    m9248f(rd3Var.f30313e);
                    return;
                } else {
                    this.f30312d = false;
                    this.f30313e = bc1.f2455i;
                    return;
                }
            }
            return;
        }
        iz5 iz5Var = (iz5) xh9Var;
        o01 o01Var = iz5Var.f15414b;
        if (this.f30312d && o01Var != null) {
            if (o01Var instanceof te8) {
                m9248f(((te8) o01Var).f33868a);
            } else {
                this.f30312d = false;
                this.f30313e = bc1.f2455i;
            }
        }
        o01 o01Var2 = iz5Var.f15419g;
        if (!this.f30312d || o01Var2 == null) {
            return;
        }
        if (o01Var2 instanceof te8) {
            m9248f(((te8) o01Var2).f33868a);
        } else {
            this.f30312d = false;
            this.f30313e = bc1.f2455i;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f30319k);
        ArrayList arrayList = this.f30311c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xh9 xh9Var = (xh9) arrayList.get(i);
            sb.append("\t");
            sb.append(xh9Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
