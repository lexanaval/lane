package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fg8 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public byte f9400m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ fx2 f9401n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f9402o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ gg8 f9403p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg8(gg8 gg8Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f9403p = gg8Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        fg8 fg8Var = new fg8(this.f9403p, (nn1) obj3);
        fg8Var.f9401n = (fx2) obj;
        fg8Var.f9402o = iIntValue;
        return fg8Var.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r0.mo104j(p000.m88.f21013i, r12) == r9) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r0.mo104j(p000.m88.f21015k, r12) == r9) goto L28;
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
            fx2 r0 = r12.f9401n
            int r1 = r12.f9402o
            byte r2 = r12.f9400m
            r3 = 0
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            ap1 r9 = p000.ap1.f1423i
            if (r2 == 0) goto L30
            if (r2 == r8) goto L2c
            if (r2 == r7) goto L28
            if (r2 == r6) goto L24
            if (r2 == r5) goto L20
            if (r2 == r4) goto L2c
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r3
        L20:
            p000.yy4.m12769w(r13)
            goto L74
        L24:
            p000.yy4.m12769w(r13)
            goto L63
        L28:
            p000.yy4.m12769w(r13)
            goto L55
        L2c:
            p000.yy4.m12769w(r13)
            goto L83
        L30:
            p000.yy4.m12769w(r13)
            if (r1 <= 0) goto L44
            r12.f9401n = r3
            r12.f9402o = r1
            r12.f9400m = r8
            m88 r13 = p000.m88.f21013i
            java.lang.Object r12 = r0.mo104j(r13, r12)
            if (r12 != r9) goto L83
            goto L82
        L44:
            gg8 r13 = r12.f9403p
            short r13 = r13.f11088i
            long r10 = (long) r13
            r12.f9401n = r0
            r12.f9402o = r1
            r12.f9400m = r7
            java.lang.Object r13 = p000.C0860x5.m11865s(r10, r12)
            if (r13 == r9) goto L82
        L55:
            r12.f9401n = r0
            r12.f9402o = r1
            r12.f9400m = r6
            m88 r13 = p000.m88.f21014j
            java.lang.Object r13 = r0.mo104j(r13, r12)
            if (r13 == r9) goto L82
        L63:
            r12.f9401n = r0
            r12.f9402o = r1
            r12.f9400m = r5
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r13 = p000.C0860x5.m11865s(r5, r12)
            if (r13 == r9) goto L82
        L74:
            r12.f9401n = r3
            r12.f9402o = r1
            r12.f9400m = r4
            m88 r13 = p000.m88.f21015k
            java.lang.Object r12 = r0.mo104j(r13, r12)
            if (r12 != r9) goto L83
        L82:
            return r9
        L83:
            dc9 r12 = p000.dc9.f5870a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fg8.mo7w(java.lang.Object):java.lang.Object");
    }
}
