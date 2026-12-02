package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zs8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public float f43863m;

    /* JADX INFO: renamed from: n */
    public byte f43864n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f43865o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ at8 f43866p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f43867q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f43868r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ uj7 f43869s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs8(float f, at8 at8Var, boolean z, long j, uj7 uj7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43865o = f;
        this.f43866p = at8Var;
        this.f43867q = z;
        this.f43868r = j;
        this.f43869s = uj7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zs8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new zs8(this.f43865o, this.f43866p, this.f43867q, this.f43868r, this.f43869s, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r9.m2187a(r6, r8) == r5) goto L33;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.f43864n
            at8 r1 = r8.f43866p
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r0 == 0) goto L21
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L14
            p000.yy4.m12769w(r9)
            goto L8d
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r8)
            r8 = 0
            return r8
        L1b:
            float r0 = r8.f43863m
            p000.yy4.m12769w(r9)
            goto L4f
        L21:
            p000.yy4.m12769w(r9)
            float r9 = r8.f43865o
            boolean r0 = java.lang.Float.isNaN(r9)
            if (r0 != 0) goto L3c
            boolean r0 = java.lang.Float.isInfinite(r9)
            if (r0 != 0) goto L3c
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            double r6 = (double) r9
            if (r0 <= 0) goto L3e
            double r6 = java.lang.Math.ceil(r6)
        L3b:
            float r9 = (float) r6
        L3c:
            r0 = r9
            goto L43
        L3e:
            double r6 = java.lang.Math.floor(r6)
            goto L3b
        L43:
            jy7 r9 = r1.f1651F
            r8.f43863m = r0
            r8.f43864n = r4
            java.lang.Object r9 = p000.v15.m10876H(r9, r0, r8)
            if (r9 == r5) goto L8c
        L4f:
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            boolean r4 = r8.f43867q
            if (r4 == 0) goto L8d
            long r6 = r8.f43868r
            boolean r4 = p000.dx8.m2611d(r6)
            uj7 r6 = r8.f43869s
            if (r4 == 0) goto L80
            float r4 = r6.f35801c
            float r7 = r6.f35799a
            float r4 = r4 - r7
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L80
            float r0 = r0 - r9
            float r9 = java.lang.Math.abs(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 < 0) goto L80
            float r9 = r6.f35801c
            float r9 = r9 + r0
            r0 = 11
            uj7 r6 = p000.uj7.m10727b(r6, r2, r9, r0)
        L80:
            uw8 r9 = r1.f1646A
            d01 r9 = r9.f36235g
            r8.f43864n = r3
            java.lang.Object r8 = r9.m2187a(r6, r8)
            if (r8 != r5) goto L8d
        L8c:
            return r5
        L8d:
            dc9 r8 = p000.dc9.f5870a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zs8.mo7w(java.lang.Object):java.lang.Object");
    }
}
