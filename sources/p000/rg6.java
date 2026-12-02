package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rg6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f30457m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0585pr f30458n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f30459o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg6(C0585pr c0585pr, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30458n = c0585pr;
        this.f30459o = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((rg6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new rg6(this.f30458n, this.f30459o, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (p000.C0585pr.m8474b(r12.f30458n, r6, r7, null, null, r12, 12) == r4) goto L14;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.f30457m
            r1 = 0
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            p000.yy4.m12769w(r13)
            goto L4f
        L11:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r1
        L17:
            p000.yy4.m12769w(r13)
            goto L30
        L1b:
            p000.yy4.m12769w(r13)
            java.lang.Float r13 = new java.lang.Float
            r0 = 1060320051(0x3f333333, float:0.7)
            r13.<init>(r0)
            r12.f30457m = r3
            pr r0 = r12.f30458n
            java.lang.Object r13 = r0.m8480g(r12, r13)
            if (r13 == r4) goto L4e
        L30:
            java.lang.Float r6 = new java.lang.Float
            r13 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r13)
            r13 = 0
            r0 = 6
            int r3 = r12.f30459o
            k99 r7 = p000.x11.m11780Q(r3, r13, r1, r0)
            r12.f30457m = r2
            pr r5 = r12.f30458n
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = p000.C0585pr.m8474b(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L4f
        L4e:
            return r4
        L4f:
            dc9 r12 = p000.dc9.f5870a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rg6.mo7w(java.lang.Object):java.lang.Object");
    }
}
