package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wv3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public aw3 f39334m;

    /* JADX INFO: renamed from: n */
    public Object f39335n;

    /* JADX INFO: renamed from: o */
    public xf5 f39336o;

    /* JADX INFO: renamed from: p */
    public byte f39337p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ aw3 f39338q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ t07 f39339r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv3(aw3 aw3Var, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39338q = aw3Var;
        this.f39339r = t07Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((wv3) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new wv3(this.f39338q, this.f39339r, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r7.m11695a(r2, r6) == r4) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5, types: [vf5] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.f39337p
            r1 = 2
            r2 = 1
            r3 = 0
            ap1 r4 = p000.ap1.f1423i
            if (r0 == 0) goto L2f
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1d
            xf5 r0 = r6.f39336o
            wv3 r0 = (p000.wv3) r0
            java.lang.Object r0 = r6.f39335n
            vf5 r0 = (p000.vf5) r0
            aw3 r6 = r6.f39334m
            java.lang.String r6 = (java.lang.String) r6
            p000.yy4.m12769w(r7)     // Catch: java.lang.Throwable -> L6b
            goto L67
        L1d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r3
        L23:
            xf5 r0 = r6.f39336o
            java.lang.Object r2 = r6.f39335n
            java.lang.String r2 = (java.lang.String) r2
            aw3 r5 = r6.f39334m
            p000.yy4.m12769w(r7)
            goto L56
        L2f:
            p000.yy4.m12769w(r7)
            aw3 r5 = r6.f39338q
            r5.getClass()
            t07 r7 = r6.f39339r
            java.lang.String r7 = r7.f33184a
            java.lang.String r0 = p000.AbstractC0454m7.m7106a(r7)
            java.lang.String r7 = p000.ya6.m12561a(r7, r0)
            if (r7 == 0) goto L70
            xf5 r0 = r5.f1759o
            r6.f39334m = r5
            r6.f39335n = r7
            r6.f39336o = r0
            r6.f39337p = r2
            java.lang.Object r2 = r0.mo11012f(r6)
            if (r2 == r4) goto L66
            r2 = r7
        L56:
            ww1 r7 = r5.f1747c     // Catch: java.lang.Throwable -> L6b
            r6.f39334m = r3     // Catch: java.lang.Throwable -> L6b
            r6.f39335n = r0     // Catch: java.lang.Throwable -> L6b
            r6.f39336o = r3     // Catch: java.lang.Throwable -> L6b
            r6.f39337p = r1     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r6 = r7.m11695a(r2, r6)     // Catch: java.lang.Throwable -> L6b
            if (r6 != r4) goto L67
        L66:
            return r4
        L67:
            r0.mo11013g(r3)
            goto L70
        L6b:
            r6 = move-exception
            r0.mo11013g(r3)
            throw r6
        L70:
            dc9 r6 = p000.dc9.f5870a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wv3.mo7w(java.lang.Object):java.lang.Object");
    }
}
