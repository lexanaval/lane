package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ke6 {

    /* JADX INFO: renamed from: a */
    public final C0585pr f17726a;

    /* JADX INFO: renamed from: b */
    public final C0585pr f17727b;

    /* JADX INFO: renamed from: c */
    public final C0585pr f17728c;

    /* JADX INFO: renamed from: d */
    public long f17729d;

    public ke6(long j, boolean z) {
        this.f17726a = l14.m6454a(z ? 1.0f : 0.0f);
        this.f17727b = l14.m6454a(0.0f);
        this.f17728c = l14.m6454a(1.0f);
        this.f17729d = j;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[PHI: r21
  0x00d2: PHI (r21v3 dc9) = (r21v1 dc9), (r21v4 dc9) binds: [B:38:0x00cf, B:35:0x00ba] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: a */
    public final Object m6215a(boolean z, long j, pn1 pn1Var) {
        ie6 ie6Var;
        dc9 dc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        Float f;
        boolean z5 = z;
        long j2 = j;
        if (pn1Var instanceof ie6) {
            ie6Var = (ie6) pn1Var;
            int i = ie6Var.f14435q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ie6Var.f14435q = i - Integer.MIN_VALUE;
            } else {
                ie6Var = new ie6(this, pn1Var);
            }
        } else {
            ie6Var = new ie6(this, pn1Var);
        }
        Object obj = ie6Var.f14433o;
        int i2 = ie6Var.f14435q;
        dc9 dc9Var2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            dc9Var = dc9Var2;
            z2 = j2 != this.f17729d;
            this.f17729d = j2;
            if (z2) {
                h86 h86Var = new h86(this, z5, (nn1) null);
                ie6Var.f14430l = z5;
                ie6Var.f14431m = j2;
                ie6Var.f14432n = z2;
                ie6Var.f14435q = 4;
                if (iz1.m5370t(h86Var, ie6Var) != ap1Var) {
                    return dc9Var;
                }
            } else {
                Float f2 = new Float(z5 ? 1.0f : 0.0f);
                ie6Var.f14430l = z5;
                ie6Var.f14431m = j2;
                ie6Var.f14432n = z2;
                ie6Var.f14435q = 1;
                if (this.f17726a.m8480g(ie6Var, f2) != ap1Var) {
                }
            }
            return ap1Var;
        }
        if (i2 == 1) {
            boolean z6 = ie6Var.f14432n;
            j2 = ie6Var.f14431m;
            boolean z7 = ie6Var.f14430l;
            yy4.m12769w(obj);
            z2 = z6;
            z5 = z7;
            dc9Var = dc9Var2;
        } else {
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                    yy4.m12769w(obj);
                    return dc9Var2;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = ie6Var.f14432n;
            j2 = ie6Var.f14431m;
            z3 = ie6Var.f14430l;
            yy4.m12769w(obj);
            dc9Var = dc9Var2;
        }
        f = new Float(1.0f);
        ie6Var.f14430l = z3;
        ie6Var.f14431m = j2;
        ie6Var.f14432n = z4;
        ie6Var.f14435q = 3;
        if (this.f17728c.m8480g(ie6Var, f) != ap1Var) {
            return ap1Var;
        }
        return dc9Var;
        Float f3 = new Float(0.0f);
        ie6Var.f14430l = z5;
        ie6Var.f14431m = j2;
        ie6Var.f14432n = z2;
        ie6Var.f14435q = 2;
        if (this.f17727b.m8480g(ie6Var, f3) != ap1Var) {
            boolean z8 = z2;
            z3 = z5;
            z4 = z8;
            f = new Float(1.0f);
            ie6Var.f14430l = z3;
            ie6Var.f14431m = j2;
            ie6Var.f14432n = z4;
            ie6Var.f14435q = 3;
            if (this.f17728c.m8480g(ie6Var, f) != ap1Var) {
                return dc9Var;
            }
        }
        return ap1Var;
    }
}
