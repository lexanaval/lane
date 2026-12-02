package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i18 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f13613m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ j18 f13614n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f13615o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f13616p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f13617q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i18(j18 j18Var, String str, int i, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13614n = j18Var;
        this.f13615o = str;
        this.f13616p = i;
        this.f13617q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((i18) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new i18(this.f13614n, this.f13615o, this.f13616p, this.f13617q, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r1.f18894d.m2978p(r19) == r6) goto L21;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r20) throws java.lang.Throwable {
        /*
            r19 = this;
            r0 = r19
            byte r1 = r0.f13613m
            r2 = 0
            r3 = 2
            r4 = 1
            j18 r5 = r0.f13614n
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L16
            p000.yy4.m12769w(r20)
            goto La6
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r2
        L1c:
            p000.yy4.m12769w(r20)
            r1 = r20
            goto L3a
        L22:
            p000.yy4.m12769w(r20)
            l08 r1 = r5.f15536b
            java.lang.Integer r7 = new java.lang.Integer
            int r8 = r0.f13616p
            r7.<init>(r8)
            r0.f13613m = r4
            ek3 r1 = r1.f18894d
            java.lang.String r4 = r0.f13615o
            java.lang.Object r1 = r1.m2972j(r4, r7, r0)
            if (r1 == r6) goto L7c
        L3a:
            qq7 r1 = (p000.qq7) r1
            boolean r4 = r1 instanceof p000.pq7
            long r7 = r0.f13617q
            if (r4 == 0) goto L7d
            long r9 = r5.f15539e
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 != 0) goto L70
            mg8 r2 = r5.f15537c
        L4a:
            java.lang.Object r4 = r2.getValue()
            r7 = r4
            e18 r7 = (p000.e18) r7
            r8 = r1
            pq7 r8 = (p000.pq7) r8
            java.lang.Object r8 = r8.f27693a
            r16 = r8
            java.util.List r16 = (java.util.List) r16
            r17 = 0
            r18 = 1279(0x4ff, float:1.792E-42)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            e18 r7 = p000.e18.m2729a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = r2.m7179k(r4, r7)
            if (r4 == 0) goto L4a
        L70:
            l08 r1 = r5.f15536b
            r0.f13613m = r3
            ek3 r1 = r1.f18894d
            java.lang.Object r0 = r1.m2978p(r0)
            if (r0 != r6) goto La6
        L7c:
            return r6
        L7d:
            boolean r0 = r1 instanceof p000.nq7
            if (r0 == 0) goto La9
            long r0 = r5.f15539e
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto La6
            mg8 r0 = r5.f15537c
        L89:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            e18 r2 = (p000.e18) r2
            r12 = 0
            r13 = 1535(0x5ff, float:2.151E-42)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            e18 r2 = p000.e18.m2729a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r1 = r0.m7179k(r1, r2)
            if (r1 == 0) goto L89
        La6:
            dc9 r0 = p000.dc9.f5870a
            return r0
        La9:
            p000.fr2.m3615n()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.i18.mo7w(java.lang.Object):java.lang.Object");
    }
}
