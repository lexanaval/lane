package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p39 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public byte f26759m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f26760n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ r39 f26761o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ s39 f26762p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p39(boolean z, r39 r39Var, s39 s39Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f26760n = z;
        this.f26761o = r39Var;
        this.f26762p = s39Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((p39) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new p39(this.f26760n, this.f26761o, this.f26762p, nn1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r6 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r6 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        return r0;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            byte r0 = r5.f26759m
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L11
            if (r0 == r1) goto L11
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            r5 = 0
            return r5
        L11:
            p000.yy4.m12769w(r6)
            goto L3c
        L15:
            p000.yy4.m12769w(r6)
            s39 r6 = r5.f26762p
            ap1 r0 = p000.ap1.f1423i
            boolean r3 = r5.f26760n
            r39 r4 = r5.f26761o
            if (r3 == 0) goto L2f
            d54 r1 = r4.f29925c
            java.lang.String r6 = r6.f31527b
            r5.f26759m = r2
            java.lang.Object r6 = r1.mo5o(r6, r5)
            if (r6 != r0) goto L3c
            goto L3b
        L2f:
            kv r2 = r4.f29924b
            java.lang.String r6 = r6.f31527b
            r5.f26759m = r1
            java.lang.Object r6 = r2.mo5o(r6, r5)
            if (r6 != r0) goto L3c
        L3b:
            return r0
        L3c:
            qq7 r6 = (p000.qq7) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.p39.mo7w(java.lang.Object):java.lang.Object");
    }
}
