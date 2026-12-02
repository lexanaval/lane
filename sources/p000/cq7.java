package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cq7 {

    /* JADX INFO: renamed from: a */
    public C0953zo f4956a;

    /* JADX INFO: renamed from: b */
    public bb7 f4957b;

    /* JADX INFO: renamed from: d */
    public String f4959d;

    /* JADX INFO: renamed from: e */
    public ie3 f4960e;

    /* JADX INFO: renamed from: h */
    public oa1 f4963h;

    /* JADX INFO: renamed from: i */
    public dq7 f4964i;

    /* JADX INFO: renamed from: j */
    public dq7 f4965j;

    /* JADX INFO: renamed from: k */
    public dq7 f4966k;

    /* JADX INFO: renamed from: l */
    public long f4967l;

    /* JADX INFO: renamed from: m */
    public long f4968m;

    /* JADX INFO: renamed from: n */
    public qr2 f4969n;

    /* JADX INFO: renamed from: c */
    public int f4958c = -1;

    /* JADX INFO: renamed from: g */
    public gq7 f4962g = gq7.f11654i;

    /* JADX INFO: renamed from: o */
    public c79 f4970o = c79.f3824h;

    /* JADX INFO: renamed from: f */
    public C0333iz f4961f = new C0333iz((byte) 1);

    /* JADX INFO: renamed from: b */
    public static void m2058b(String str, dq7 dq7Var) {
        if (dq7Var != null) {
            if (dq7Var.f6529q != null) {
                fr2.m3611j(str.concat(".networkResponse != null"));
            } else if (dq7Var.f6530r != null) {
                fr2.m3611j(str.concat(".cacheResponse != null"));
            } else if (dq7Var.f6531s != null) {
                fr2.m3611j(str.concat(".priorResponse != null"));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final dq7 m2059a() {
        int i = this.f4958c;
        if (i < 0) {
            px7.m8568d(this.f4958c, "code < 0: ");
            return null;
        }
        C0953zo c0953zo = this.f4956a;
        if (c0953zo == null) {
            fr2.m3619r("request == null");
            return null;
        }
        bb7 bb7Var = this.f4957b;
        if (bb7Var == null) {
            fr2.m3619r("protocol == null");
            return null;
        }
        String str = this.f4959d;
        if (str == null) {
            fr2.m3619r("message == null");
            return null;
        }
        ie3 ie3Var = this.f4960e;
        C0333iz c0333iz = this.f4961f;
        c0333iz.getClass();
        return new dq7(c0953zo, bb7Var, str, i, ie3Var, qp4.m8851j(c0333iz), this.f4962g, this.f4963h, this.f4964i, this.f4965j, this.f4966k, this.f4967l, this.f4968m, this.f4969n, this.f4970o);
    }
}
