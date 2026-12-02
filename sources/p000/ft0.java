package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ft0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f9958m;

    /* JADX INFO: renamed from: n */
    public byte f9959n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f9960o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ zt0 f9961p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f9962q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ t07 f9963r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ft0(String str, zt0 zt0Var, String str2, t07 t07Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f9958m = b;
        this.f9960o = str;
        this.f9961p = zt0Var;
        this.f9962q = str2;
        this.f9963r = t07Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f9958m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ft0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f9958m) {
            case 0:
                return new ft0(this.f9960o, this.f9961p, this.f9962q, this.f9963r, nn1Var, (byte) 0);
            default:
                return new ft0(this.f9960o, this.f9961p, this.f9962q, this.f9963r, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r0 != r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r0 == r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r0 != r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r0 == r6) goto L35;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.f9958m
            zt0 r1 = r10.f9961p
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r6 = p000.ap1.f1423i
            r5 = 1
            r7 = 2
            java.lang.String r8 = r10.f9962q
            t07 r9 = r10.f9963r
            switch(r0) {
                case 0: goto L53;
                default: goto L12;
            }
        L12:
            byte r0 = r10.f9959n
            if (r0 == 0) goto L28
            if (r0 == r5) goto L23
            if (r0 != r7) goto L1f
            p000.yy4.m12769w(r11)
            r0 = r11
            goto L4f
        L1f:
            p000.fr2.m3619r(r4)
            goto L52
        L23:
            p000.yy4.m12769w(r11)
            r0 = r11
            goto L3d
        L28:
            p000.yy4.m12769w(r11)
            tx9 r0 = r1.f43875a
            java.lang.String r3 = r10.f9960o
            if (r3 != 0) goto L41
            java.lang.String r1 = r1.m13127a(r9)
            r10.f9959n = r5
            java.lang.Object r0 = r0.m10495W(r8, r1, r10)
            if (r0 == r6) goto L4d
        L3d:
            r3 = r0
            v02 r3 = (p000.v02) r3
            goto L52
        L41:
            java.lang.String r1 = r1.m13127a(r9)
            r10.f9959n = r7
            java.lang.Object r0 = r0.m10439C0(r3, r8, r1, r10)
            if (r0 != r6) goto L4f
        L4d:
            r3 = r6
            goto L52
        L4f:
            r3 = r0
            v02 r3 = (p000.v02) r3
        L52:
            return r3
        L53:
            byte r0 = r10.f9959n
            if (r0 == 0) goto L69
            if (r0 == r5) goto L64
            if (r0 != r7) goto L60
            p000.yy4.m12769w(r11)
            r0 = r11
            goto L97
        L60:
            p000.fr2.m3619r(r4)
            goto L9a
        L64:
            p000.yy4.m12769w(r11)
            r0 = r11
            goto L80
        L69:
            p000.yy4.m12769w(r11)
            tx9 r0 = r1.f43875a
            java.lang.String r3 = r10.f9960o
            if (r3 != 0) goto L84
            java.lang.String r1 = r1.m13127a(r9)
            r10.f9959n = r5
            r3 = 20
            java.lang.Object r0 = r0.m10491U(r3, r8, r1, r10)
            if (r0 == r6) goto L95
        L80:
            r3 = r0
            v02 r3 = (p000.v02) r3
            goto L9a
        L84:
            java.lang.String r5 = r1.m13127a(r9)
            r10.f9959n = r7
            r1 = 20
            java.lang.String r4 = r10.f9962q
            r2 = r10
            java.lang.Object r0 = r0.m10436B0(r1, r2, r3, r4, r5)
            if (r0 != r6) goto L97
        L95:
            r3 = r6
            goto L9a
        L97:
            r3 = r0
            v02 r3 = (p000.v02) r3
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ft0.mo7w(java.lang.Object):java.lang.Object");
    }
}
