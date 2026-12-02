package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dq7 implements Closeable {

    /* JADX INFO: renamed from: i */
    public final C0953zo f6521i;

    /* JADX INFO: renamed from: j */
    public final bb7 f6522j;

    /* JADX INFO: renamed from: k */
    public final String f6523k;

    /* JADX INFO: renamed from: l */
    public final int f6524l;

    /* JADX INFO: renamed from: m */
    public final ie3 f6525m;

    /* JADX INFO: renamed from: n */
    public final af3 f6526n;

    /* JADX INFO: renamed from: o */
    public final gq7 f6527o;

    /* JADX INFO: renamed from: p */
    public final oa1 f6528p;

    /* JADX INFO: renamed from: q */
    public final dq7 f6529q;

    /* JADX INFO: renamed from: r */
    public final dq7 f6530r;

    /* JADX INFO: renamed from: s */
    public final dq7 f6531s;

    /* JADX INFO: renamed from: t */
    public final long f6532t;

    /* JADX INFO: renamed from: u */
    public final long f6533u;

    /* JADX INFO: renamed from: v */
    public final qr2 f6534v;

    /* JADX INFO: renamed from: w */
    public final c79 f6535w;

    public dq7(C0953zo c0953zo, bb7 bb7Var, String str, int i, ie3 ie3Var, af3 af3Var, gq7 gq7Var, oa1 oa1Var, dq7 dq7Var, dq7 dq7Var2, dq7 dq7Var3, long j, long j2, qr2 qr2Var, c79 c79Var) {
        c0953zo.getClass();
        bb7Var.getClass();
        str.getClass();
        gq7Var.getClass();
        c79Var.getClass();
        this.f6521i = c0953zo;
        this.f6522j = bb7Var;
        this.f6523k = str;
        this.f6524l = i;
        this.f6525m = ie3Var;
        this.f6526n = af3Var;
        this.f6527o = gq7Var;
        this.f6528p = oa1Var;
        this.f6529q = dq7Var;
        this.f6530r = dq7Var2;
        this.f6531s = dq7Var3;
        this.f6532t = j;
        this.f6533u = j2;
        this.f6534v = qr2Var;
        this.f6535w = c79Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6527o.close();
    }

    /* JADX INFO: renamed from: f */
    public final cq7 m2446f() {
        cq7 cq7Var = new cq7();
        cq7Var.f4958c = -1;
        cq7Var.f4962g = gq7.f11654i;
        cq7Var.f4970o = c79.f3824h;
        cq7Var.f4956a = this.f6521i;
        cq7Var.f4957b = this.f6522j;
        cq7Var.f4958c = this.f6524l;
        cq7Var.f4959d = this.f6523k;
        cq7Var.f4960e = this.f6525m;
        cq7Var.f4961f = qp4.m8853l(this.f6526n);
        cq7Var.f4962g = this.f6527o;
        cq7Var.f4963h = this.f6528p;
        cq7Var.f4964i = this.f6529q;
        cq7Var.f4965j = this.f6530r;
        cq7Var.f4966k = this.f6531s;
        cq7Var.f4967l = this.f6532t;
        cq7Var.f4968m = this.f6533u;
        cq7Var.f4969n = this.f6534v;
        cq7Var.f4970o = this.f6535w;
        return cq7Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.f6522j + ", code=" + this.f6524l + ", message=" + this.f6523k + ", url=" + ((mp3) this.f6521i.f43661b) + '}';
    }
}
