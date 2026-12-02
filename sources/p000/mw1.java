package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mw1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22855m;

    /* JADX INFO: renamed from: n */
    public byte f22856n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ sw1 f22857o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw1(sw1 sw1Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f22855m = b;
        this.f22857o = sw1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22855m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((mw1) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f22855m;
        sw1 sw1Var = this.f22857o;
        switch (b) {
            case 0:
                return new mw1(sw1Var, nn1Var, (byte) 0);
            default:
                return new mw1(sw1Var, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r10 == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        if (r10.mo418a(r0, r9) == r4) goto L38;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            byte r0 = r9.f22855m
            r1 = -1
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r4 = p000.ap1.f1423i
            sw1 r5 = r9.f22857o
            r6 = 1
            r7 = 2
            switch(r0) {
                case 0: goto L53;
                default: goto Lf;
            }
        Lf:
            ct7 r0 = r5.f32963h
            byte r8 = r9.f22856n
            if (r8 == 0) goto L25
            if (r8 == r6) goto L21
            if (r8 != r7) goto L1d
            p000.yy4.m12769w(r10)
            goto L48
        L1d:
            p000.fr2.m3619r(r3)
            goto L52
        L21:
            p000.yy4.m12769w(r10)     // Catch: java.lang.Throwable -> L4c
            goto L3d
        L25:
            p000.yy4.m12769w(r10)
            ig8 r10 = r0.m2122n()
            boolean r10 = r10 instanceof p000.av2
            if (r10 == 0) goto L35
            ig8 r2 = r0.m2122n()
            goto L52
        L35:
            r9.f22856n = r6     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r10 = r5.m9944f(r9)     // Catch: java.lang.Throwable -> L4c
            if (r10 == r4) goto L46
        L3d:
            r9.f22856n = r7
            r10 = 0
            java.lang.Object r10 = r5.m9945g(r10, r9)
            if (r10 != r4) goto L48
        L46:
            r2 = r4
            goto L52
        L48:
            r2 = r10
            ig8 r2 = (p000.ig8) r2
            goto L52
        L4c:
            r9 = move-exception
            ne7 r2 = new ne7
            r2.<init>(r9, r1)
        L52:
            return r2
        L53:
            byte r0 = r9.f22856n
            dc9 r8 = p000.dc9.f5870a
            if (r0 == 0) goto L6a
            if (r0 == r6) goto L66
            if (r0 != r7) goto L62
            p000.yy4.m12769w(r10)
        L60:
            r2 = r8
            goto L98
        L62:
            p000.fr2.m3619r(r3)
            goto L98
        L66:
            p000.yy4.m12769w(r10)
            goto L7e
        L6a:
            p000.yy4.m12769w(r10)
            s58 r10 = r5.f32964i
            r9.f22856n = r6
            java.lang.Object r10 = r10.f31636k
            ff1 r10 = (p000.ff1) r10
            java.lang.Object r10 = r10.m866C(r9)
            if (r10 == r4) goto L7c
            r10 = r8
        L7c:
            if (r10 == r4) goto L97
        L7e:
            wa8 r10 = r5.m9941c()
            iw1 r10 = r10.f38454c
            ex2 r10 = p000.ds7.m2492k(r10, r1)
            a4 r0 = new a4
            r1 = 12
            r0.<init>(r5, r1)
            r9.f22856n = r7
            java.lang.Object r9 = r10.mo418a(r0, r9)
            if (r9 != r4) goto L60
        L97:
            r2 = r4
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mw1.mo7w(java.lang.Object):java.lang.Object");
    }
}
