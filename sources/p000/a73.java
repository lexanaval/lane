package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a73 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f304m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f305n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0585pr f306o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f307p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a73(boolean z, C0585pr c0585pr, float f, nn1 nn1Var) {
        super(2, nn1Var);
        this.f305n = z;
        this.f306o = c0585pr;
        this.f307p = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((a73) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new a73(this.f305n, this.f306o, this.f307p, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (p000.C0585pr.m8474b(r4, r5, r6, null, null, r11, 12) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r4.m8480g(r11, r11) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        return r0;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.f304m
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L11
            if (r0 == r1) goto L11
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r11)
            r11 = 0
            return r11
        L11:
            p000.yy4.m12769w(r12)
            goto L46
        L15:
            p000.yy4.m12769w(r12)
            float r12 = r11.f307p
            ap1 r0 = p000.ap1.f1423i
            boolean r3 = r11.f305n
            pr r4 = r11.f306o
            if (r3 == 0) goto L37
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r12)
            tf8 r6 = p000.b04.f1920r
            r11.f304m = r2
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = p000.C0585pr.m8474b(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L46
            goto L45
        L37:
            r9 = r11
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r12)
            r9.f304m = r1
            java.lang.Object r11 = r4.m8480g(r9, r11)
            if (r11 != r0) goto L46
        L45:
            return r0
        L46:
            dc9 r11 = p000.dc9.f5870a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.a73.mo7w(java.lang.Object):java.lang.Object");
    }
}
