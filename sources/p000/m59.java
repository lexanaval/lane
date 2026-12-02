package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m59 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f20922m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f20923n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0585pr f20924o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f20925p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f20926q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f20927r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m59(boolean z, C0585pr c0585pr, boolean z2, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20923n = z;
        this.f20924o = c0585pr;
        this.f20925p = z2;
        this.f20926q = ef5Var;
        this.f20927r = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((m59) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new m59(this.f20923n, this.f20924o, this.f20925p, this.f20926q, this.f20927r, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (p000.C0585pr.m8474b(r13.f20924o, r0, r2, null, null, r13, 12) == r12) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        if (r11.m8480g(r13, r0) == r12) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
    
        if (p000.C0585pr.m8474b(r13.f20924o, r1, r0, null, null, r13, 12) == r12) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b9, code lost:
    
        if (r11.m8480g(r13, r2) == r12) goto L34;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.f20922m
            ef5 r7 = r13.f20926q
            r1 = 4
            r2 = 3
            r3 = 0
            r4 = 2
            r6 = 1
            if (r0 == 0) goto L23
            if (r0 == r6) goto L1e
            if (r0 == r4) goto L1e
            if (r0 == r2) goto L19
            if (r0 == r1) goto L19
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r3
        L19:
            p000.yy4.m12769w(r14)
            goto Lbc
        L1e:
            p000.yy4.m12769w(r14)
            goto Lc1
        L23:
            p000.yy4.m12769w(r14)
            boolean r0 = r13.f20923n
            ef5 r8 = r13.f20927r
            boolean r9 = r13.f20925p
            r10 = 0
            pr r11 = r13.f20924o
            ap1 r12 = p000.ap1.f1423i
            if (r0 == 0) goto L81
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.setValue(r0)
            java.lang.Object r0 = r11.m8478e()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lc1
            if (r9 == 0) goto L73
            java.lang.Object r0 = r8.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r1)
            r1 = 180(0xb4, float:2.52E-43)
            r2 = 6
            k99 r2 = p000.x11.m11780Q(r1, r10, r3, r2)
            r13.f20922m = r6
            r1 = r0
            pr r0 = r13.f20924o
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r13
            java.lang.Object r0 = p000.C0585pr.m8474b(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r12) goto Lc1
            goto Lbb
        L73:
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r1)
            r13.f20922m = r4
            java.lang.Object r0 = r11.m8480g(r13, r0)
            if (r0 != r12) goto Lc1
            goto Lbb
        L81:
            r0 = 0
            if (r9 == 0) goto Lae
            java.lang.Object r3 = r8.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lae
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r0)
            r0 = 300(0x12c, float:4.2E-43)
            ot1 r3 = p000.cf2.f4164a
            k99 r0 = p000.x11.m11780Q(r0, r10, r3, r4)
            r13.f20922m = r2
            r2 = r0
            pr r0 = r13.f20924o
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r13
            java.lang.Object r0 = p000.C0585pr.m8474b(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r12) goto Lbc
            goto Lbb
        Lae:
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r0)
            r13.f20922m = r1
            java.lang.Object r0 = r11.m8480g(r13, r2)
            if (r0 != r12) goto Lbc
        Lbb:
            return r12
        Lbc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.setValue(r0)
        Lc1:
            dc9 r0 = p000.dc9.f5870a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.m59.mo7w(java.lang.Object):java.lang.Object");
    }
}
