package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hg2 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public a04 f12744m;

    /* JADX INFO: renamed from: n */
    public long f12745n;

    /* JADX INFO: renamed from: o */
    public byte f12746o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ fx2 f12747p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ td2 f12748q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ e60 f12749r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg2(td2 td2Var, e60 e60Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f12748q = td2Var;
        this.f12749r = e60Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        hg2 hg2Var = new hg2(this.f12748q, this.f12749r, (nn1) obj3);
        hg2Var.f12747p = (fx2) obj;
        return hg2Var.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009c, code lost:
    
        if (r3 != r11) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        if (r10 == r11) goto L25;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            fx2 r1 = r0.f12747p
            byte r2 = r0.f12746o
            dc9 r3 = p000.dc9.f5870a
            r4 = 0
            r5 = 0
            e60 r7 = r0.f12749r
            r8 = 3
            r9 = 2
            r10 = 1
            ap1 r11 = p000.ap1.f1423i
            if (r2 == 0) goto L33
            if (r2 == r10) goto L2b
            if (r2 == r9) goto L25
            if (r2 != r8) goto L1f
            p000.yy4.m12769w(r17)
            goto Lba
        L1f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r4
        L25:
            a04 r2 = r0.f12744m
            p000.yy4.m12769w(r17)
            goto L9e
        L2b:
            long r12 = r0.f12745n
            a04 r2 = r0.f12744m
            p000.yy4.m12769w(r17)
            goto L83
        L33:
            p000.yy4.m12769w(r17)
            td2 r2 = r0.f12748q
            java.lang.Object r2 = r2.mo240b()
            dz8 r2 = (p000.dz8) r2
            bs4 r12 = new bs4
            r13 = 2027(0x7eb, float:2.84E-42)
            r12.<init>(r13, r10, r10)
            java.time.LocalDate r12 = r12.f3198i
            java.time.ZoneId r2 = r2.f6956a
            java.time.ZonedDateTime r2 = r12.atStartOfDay(r2)
            java.time.Instant r2 = r2.toInstant()
            r2.getClass()
            a04 r12 = p000.a04.f11k
            long r12 = r2.getEpochSecond()
            int r2 = r2.getNano()
            long r14 = (long) r2
            a04 r2 = p000.C0958zt.m13113s(r12, r14)
            java.lang.Object r12 = r7.mo240b()
            a04 r12 = (p000.a04) r12
            long r12 = r2.m11b(r12)
            int r14 = p000.re2.m9257c(r12, r5)
            if (r14 <= 0) goto L83
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            r0.f12747p = r1
            r0.f12744m = r2
            r0.f12745n = r12
            r0.f12746o = r10
            java.lang.Object r10 = r1.mo104j(r14, r0)
            if (r10 == r11) goto Lb9
        L83:
            int r10 = p000.re2.m9257c(r12, r5)
            if (r10 <= 0) goto La9
            r0.f12747p = r1
            r0.f12744m = r2
            r0.f12745n = r12
            r0.f12746o = r9
            long r12 = p000.C0860x5.m11842K(r12)
            java.lang.Object r10 = p000.C0860x5.m11865s(r12, r0)
            if (r10 == r11) goto L9c
            r10 = r3
        L9c:
            if (r10 == r11) goto Lb9
        L9e:
            java.lang.Object r10 = r7.mo240b()
            a04 r10 = (p000.a04) r10
            long r12 = r2.m11b(r10)
            goto L83
        La9:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f12747p = r4
            r0.f12744m = r4
            r0.f12745n = r12
            r0.f12746o = r8
            java.lang.Object r0 = r1.mo104j(r2, r0)
            if (r0 != r11) goto Lba
        Lb9:
            return r11
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hg2.mo7w(java.lang.Object):java.lang.Object");
    }
}
