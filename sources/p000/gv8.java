package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gv8 implements rs8 {

    /* JADX INFO: renamed from: a */
    public final my6 f11856a;

    /* JADX INFO: renamed from: b */
    public int f11857b = -1;

    /* JADX INFO: renamed from: c */
    public long f11858c = 9205357640488583168L;

    /* JADX INFO: renamed from: d */
    public long f11859d = 0;

    /* JADX INFO: renamed from: e */
    public ce3 f11860e = ce3.f4128k;

    /* JADX INFO: renamed from: f */
    public boolean f11861f = true;

    /* JADX INFO: renamed from: g */
    public px7 f11862g = fv7.f10094Y;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ pv8 f11863h;

    public gv8(pv8 pv8Var, my6 my6Var) {
        this.f11863h = pv8Var;
        this.f11856a = my6Var;
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: a */
    public final void mo4306a(long j, px7 px7Var) {
        pv8 pv8Var = this.f11863h;
        boolean z = pv8Var.f27973i;
        p79 p79Var = pv8Var.f27965a;
        uw8 uw8Var = pv8Var.f27966b;
        if (z) {
            pv8Var.m8536A(this.f11860e, j);
            pv8Var.m8558w(false);
            pv8Var.f27982r.setValue(ev8.f8473j);
            this.f11858c = j;
            this.f11859d = 0L;
            pv8Var.f27987w = -1;
            this.f11861f = true;
            this.f11862g = px7Var;
            if (uw8Var.m10814c() != null) {
                if (uw8Var.m10817f(j)) {
                    if (p79Var.m8327d().f37527k.length() == 0) {
                        return;
                    }
                    int iM10815d = uw8Var.m10815d(j, true);
                    long jM8537B = pv8Var.m8537B(new vs8(pv8Var.f27965a.m8327d(), dx8.f6868b, null, null, null, null, null, 124), iM10815d, iM10815d, false, this.f11862g, false, false, new ne3(0));
                    p79Var.m8331j(jM8537B);
                    pv8Var.m8559x(px8.f28113k);
                    this.f11857b = (int) (jM8537B >> 32);
                    return;
                }
                int iM10815d2 = uw8Var.m10815d(j, true);
                me3 me3Var = pv8Var.f27975k;
                if (me3Var != null) {
                    ((t36) me3Var).m10055a(0);
                }
                p79Var.getClass();
                p79Var.m8331j(qr4.m8900c(iM10815d2, iM10815d2));
                pv8Var.m8558w(true);
                this.f11861f = false;
                pv8Var.m8559x(px8.f28112j);
            }
        }
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: b */
    public final void mo4307b() {
        m4311f();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010a A[PHI: r16
  0x010a: PHI (r16v3 long) = (r16v5 long), (r16v6 long) binds: [B:53:0x0108, B:48:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.rs8
    /* JADX INFO: renamed from: e */
    public final void mo4310e(long j) {
        int iIntValue;
        int iM10815d;
        px7 px7Var;
        C0699st c0699st;
        long j2;
        pv8 pv8Var = this.f11863h;
        boolean z = pv8Var.f27973i;
        p79 p79Var = pv8Var.f27965a;
        uw8 uw8Var = pv8Var.f27966b;
        if (!z || uw8Var.m10814c() == null || p79Var.m8327d().f37527k.length() == 0) {
            return;
        }
        long jM7695g = nq5.m7695g(this.f11859d, j);
        this.f11859d = jM7695g;
        long jM7695g2 = nq5.m7695g(this.f11858c, jM7695g);
        if (this.f11857b >= 0 || uw8Var.m10817f(jM7695g2)) {
            sw8 sw8VarM10814c = uw8Var.m10814c();
            int length = (sw8VarM10814c == null || (c0699st = sw8VarM10814c.f32982a.f31251a) == null) ? 0 : c0699st.f32825j.length();
            int i = this.f11857b;
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0 || i > length) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : uw8Var.m10815d(this.f11858c, false);
            iM10815d = uw8Var.m10815d(jM7695g2, false);
            if (this.f11857b < 0 && iIntValue == iM10815d) {
                return;
            }
            px7Var = this.f11862g;
            pv8Var.m8559x(px8.f28113k);
        } else {
            iIntValue = uw8Var.m10815d(this.f11858c, true);
            iM10815d = uw8Var.m10815d(jM7695g2, true);
            px7Var = iIntValue == iM10815d ? fv7.f10094Y : this.f11862g;
        }
        px7 px7Var2 = px7Var;
        int i2 = iIntValue;
        int i3 = iM10815d;
        long j3 = p79Var.m8327d().f37528l;
        long jM8537B = pv8Var.m8537B(pv8Var.f27965a.m8327d(), i2, i3, false, px7Var2, false, false, new ne3(9));
        if (this.f11857b == -1 && !dx8.m2611d(jM8537B)) {
            this.f11857b = (int) (jM8537B >> 32);
        }
        if (dx8.m2615h(jM8537B)) {
            jM8537B = qr4.m8900c((int) (jM8537B & 4294967295L), (int) (jM8537B >> 32));
        }
        if (dx8.m2610c(jM8537B, j3)) {
            j2 = j3;
        } else {
            int i4 = (int) (jM8537B >> 32);
            int i5 = (int) (j3 >> 32);
            ce3 ce3Var = ce3.f4128k;
            ce3 ce3Var2 = ce3.f4127j;
            if (i4 != i5) {
                j2 = j3;
                if (((int) (jM8537B & 4294967295L)) == ((int) (j2 & 4294967295L))) {
                    ce3Var = ce3Var2;
                }
                this.f11860e = ce3Var;
                this.f11861f = false;
            } else {
                j2 = j3;
                if (((int) (jM8537B & 4294967295L)) == ((int) (j2 & 4294967295L))) {
                }
                this.f11860e = ce3Var;
                this.f11861f = false;
            }
            if ((i4 + ((int) (jM8537B & 4294967295L))) / 2.0f <= (i5 + ((int) (j2 & 4294967295L))) / 2.0f) {
                ce3Var = ce3Var2;
            }
            this.f11860e = ce3Var;
            this.f11861f = false;
        }
        if (dx8.m2611d(j2) || !dx8.m2611d(jM8537B)) {
            p79Var.m8331j(jM8537B);
        }
        pv8Var.m8536A(this.f11860e, jM7695g2);
    }

    /* JADX INFO: renamed from: f */
    public final void m4311f() {
        if ((this.f11858c & 9223372034707292159L) != 9205357640488583168L) {
            pv8 pv8Var = this.f11863h;
            pv8Var.m8539b();
            this.f11857b = -1;
            this.f11858c = 9205357640488583168L;
            this.f11859d = 0L;
            pv8Var.f27987w = -1;
            this.f11862g = fv7.f10094Y;
            pv8Var.f27982r.setValue(ev8.f8472i);
            this.f11856a.mo240b();
            if (this.f11861f) {
                pv8Var.m8553r();
            }
        }
    }

    @Override // p000.rs8
    public final void onCancel() {
        m4311f();
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: c */
    public final void mo4308c() {
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: d */
    public final void mo4309d() {
    }
}
