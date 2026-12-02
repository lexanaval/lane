package p000;

/* JADX INFO: renamed from: t */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0706t extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33154m;

    /* JADX INFO: renamed from: n */
    public byte f33155n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ee5 f33156o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ d37 f33157p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ AbstractC0817w f33158q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0706t(ee5 ee5Var, d37 d37Var, AbstractC0817w abstractC0817w, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33154m = b;
        this.f33156o = ee5Var;
        this.f33157p = d37Var;
        this.f33158q = abstractC0817w;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33154m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0706t) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f33154m) {
            case 0:
                return new C0706t(this.f33156o, this.f33157p, this.f33158q, nn1Var, (byte) 0);
            default:
                return new C0706t(this.f33156o, this.f33157p, this.f33158q, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r3.m2885a(r9, r10) == r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r3.m2885a(r9, r10) == r6) goto L29;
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
            byte r0 = r10.f33154m
            dc9 r1 = p000.dc9.f5870a
            w r2 = r10.f33158q
            ee5 r3 = r10.f33156o
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r6 = p000.ap1.f1423i
            r7 = 1
            r8 = 2
            d37 r9 = r10.f33157p
            switch(r0) {
                case 0: goto L43;
                default: goto L14;
            }
        L14:
            byte r0 = r10.f33155n
            if (r0 == 0) goto L29
            if (r0 == r7) goto L25
            if (r0 != r8) goto L20
            p000.yy4.m12769w(r11)
            goto L40
        L20:
            p000.fr2.m3619r(r5)
            r1 = r4
            goto L42
        L25:
            p000.yy4.m12769w(r11)
            goto L36
        L29:
            p000.yy4.m12769w(r11)
            long r4 = p000.ha1.f12439a
            r10.f33155n = r7
            java.lang.Object r11 = p000.C0860x5.m11865s(r4, r10)
            if (r11 == r6) goto L3e
        L36:
            r10.f33155n = r8
            java.lang.Object r10 = r3.m2885a(r9, r10)
            if (r10 != r6) goto L40
        L3e:
            r1 = r6
            goto L42
        L40:
            r2.f37873K = r9
        L42:
            return r1
        L43:
            byte r0 = r10.f33155n
            if (r0 == 0) goto L58
            if (r0 == r7) goto L54
            if (r0 != r8) goto L4f
            p000.yy4.m12769w(r11)
            goto L6f
        L4f:
            p000.fr2.m3619r(r5)
            r1 = r4
            goto L71
        L54:
            p000.yy4.m12769w(r11)
            goto L65
        L58:
            p000.yy4.m12769w(r11)
            long r4 = p000.ha1.f12439a
            r10.f33155n = r7
            java.lang.Object r11 = p000.C0860x5.m11865s(r4, r10)
            if (r11 == r6) goto L6d
        L65:
            r10.f33155n = r8
            java.lang.Object r10 = r3.m2885a(r9, r10)
            if (r10 != r6) goto L6f
        L6d:
            r1 = r6
            goto L71
        L6f:
            r2.f37877O = r9
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0706t.mo7w(java.lang.Object):java.lang.Object");
    }
}
