package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public byte f5065m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f5066n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ zt0 f5067o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f5068p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f5069q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Boolean f5070r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ fu0 f5071s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ t07 f5072t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct0(String str, zt0 zt0Var, int i, String str2, Boolean bool, fu0 fu0Var, t07 t07Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f5066n = str;
        this.f5067o = zt0Var;
        this.f5068p = i;
        this.f5069q = str2;
        this.f5070r = bool;
        this.f5071s = fu0Var;
        this.f5072t = t07Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((ct0) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new ct0(this.f5066n, this.f5067o, this.f5068p, this.f5069q, this.f5070r, this.f5071s, this.f5072t, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (r13 != r11) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r13 == r11) goto L23;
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
            byte r0 = r12.f5065m
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L19
            if (r0 == r3) goto L15
            if (r0 != r2) goto Lf
            p000.yy4.m12769w(r13)
            goto L60
        Lf:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r1
        L15:
            p000.yy4.m12769w(r13)
            goto L44
        L19:
            p000.yy4.m12769w(r13)
            zt0 r13 = r12.f5067o
            tx9 r4 = r13.f43875a
            t07 r0 = r12.f5072t
            fu0 r5 = r12.f5071s
            ap1 r11 = p000.ap1.f1423i
            java.lang.String r7 = r12.f5066n
            if (r7 != 0) goto L47
            if (r5 == 0) goto L30
            java.lang.String r1 = r5.name()
        L30:
            r8 = r1
            java.lang.String r9 = r13.m13127a(r0)
            r12.f5065m = r3
            int r5 = r12.f5068p
            java.lang.String r6 = r12.f5069q
            java.lang.Boolean r7 = r12.f5070r
            r10 = r12
            java.lang.Object r13 = r4.m10488T(r5, r6, r7, r8, r9, r10)
            if (r13 == r11) goto L5f
        L44:
            v02 r13 = (p000.v02) r13
            return r13
        L47:
            r6 = r12
            if (r5 == 0) goto L4e
            java.lang.String r1 = r5.name()
        L4e:
            r9 = r1
            java.lang.String r10 = r13.m13127a(r0)
            r6.f5065m = r2
            int r5 = r6.f5068p
            java.lang.String r8 = r6.f5069q
            java.lang.Object r13 = r4.m10482R(r5, r6, r7, r8, r9, r10)
            if (r13 != r11) goto L60
        L5f:
            return r11
        L60:
            v02 r13 = (p000.v02) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ct0.mo7w(java.lang.Object):java.lang.Object");
    }
}
