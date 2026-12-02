package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tu0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f34678m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f34679n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f34680o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0585pr f34681p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f34682q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu0(boolean z, boolean z2, C0585pr c0585pr, boolean z3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f34679n = z;
        this.f34680o = z2;
        this.f34681p = c0585pr;
        this.f34682q = z3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((tu0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new tu0(this.f34679n, this.f34680o, this.f34681p, this.f34682q, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (p000.C0585pr.m8474b(r11.f34681p, r5, r6, null, null, r11, 12) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r11.f34681p.m8480g(r11, r11) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        return r0;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.f34678m
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L15
            if (r0 == r3) goto L11
            if (r0 == r2) goto L11
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r11)
            return r1
        L11:
            p000.yy4.m12769w(r12)
            goto L5a
        L15:
            p000.yy4.m12769w(r12)
            boolean r12 = r11.f34679n
            ap1 r0 = p000.ap1.f1423i
            if (r12 != 0) goto L48
            boolean r12 = r11.f34680o
            if (r12 != 0) goto L48
            java.lang.Float r5 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r12)
            boolean r12 = r11.f34682q
            if (r12 == 0) goto L30
            r12 = 180(0xb4, float:2.52E-43)
            goto L32
        L30:
            r12 = 700(0x2bc, float:9.81E-43)
        L32:
            r2 = 0
            r4 = 6
            k99 r6 = p000.x11.m11780Q(r12, r2, r1, r4)
            r11.f34678m = r3
            pr r4 = r11.f34681p
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = p000.C0585pr.m8474b(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L5a
            goto L59
        L48:
            r9 = r11
            java.lang.Float r11 = new java.lang.Float
            r12 = 0
            r11.<init>(r12)
            r9.f34678m = r2
            pr r12 = r9.f34681p
            java.lang.Object r11 = r12.m8480g(r9, r11)
            if (r11 != r0) goto L5a
        L59:
            return r0
        L5a:
            dc9 r11 = p000.dc9.f5870a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tu0.mo7w(java.lang.Object):java.lang.Object");
    }
}
