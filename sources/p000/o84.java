package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o84 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public ox5 f24981m;

    /* JADX INFO: renamed from: n */
    public byte f24982n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ t07 f24983o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ int f24984p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ long f24985q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ dg2 f24986r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ zg5 f24987s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o84(dg2 dg2Var, zg5 zg5Var, nn1 nn1Var) {
        super(4, nn1Var);
        this.f24986r = dg2Var;
        this.f24987s = zg5Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        o84 o84Var = new o84(this.f24986r, this.f24987s, (nn1) obj4);
        o84Var.f24983o = (t07) obj;
        o84Var.f24984p = iIntValue;
        o84Var.f24985q = jLongValue;
        return o84Var.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
    
        if (r0 == r15) goto L16;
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
            t07 r3 = r0.f24983o
            int r4 = r0.f24984p
            long r5 = r0.f24985q
            byte r1 = r0.f24982n
            r8 = 2
            r2 = 1
            r12 = 0
            ap1 r15 = p000.ap1.f1423i
            if (r1 == 0) goto L2b
            if (r1 == r2) goto L25
            if (r1 != r8) goto L1e
            ox5 r0 = r0.f24981m
            p000.yy4.m12769w(r17)
            r1 = r0
            r0 = r17
            goto L6e
        L1e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            r0 = 0
            return r0
        L25:
            p000.yy4.m12769w(r17)
            r1 = r17
            goto L4f
        L2b:
            p000.yy4.m12769w(r17)
            r0.f24983o = r3
            r0.f24984p = r4
            r0.f24985q = r5
            r0.f24982n = r2
            bg2 r1 = new bg2
            r7 = 0
            dg2 r2 = r0.f24986r
            r1.<init>(r2, r3, r4, r5, r7)
            so1 r7 = r2.f6099d
            cd0 r9 = new cd0
            r14 = 2
            r13 = r12
            r11 = r1
            r10 = r2
            r9.<init>(r10, r11, r12, r13, r14)
            java.lang.Object r1 = p000.e65.m2782O(r7, r9, r0)
            if (r1 == r15) goto L6d
        L4f:
            ox5 r1 = (p000.ox5) r1
            if (r1 == 0) goto L77
            r0.f24983o = r12
            r0.f24981m = r1
            r0.f24984p = r4
            r0.f24985q = r5
            r0.f24982n = r8
            zg5 r2 = r0.f24987s
            b12 r4 = r2.f43355f
            je r5 = new je
            r6 = 7
            r5.<init>(r2, r3, r12, r6)
            java.lang.Object r0 = p000.e65.m2782O(r4, r5, r0)
            if (r0 != r15) goto L6e
        L6d:
            return r15
        L6e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L77
            return r1
        L77:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.o84.mo7w(java.lang.Object):java.lang.Object");
    }
}
