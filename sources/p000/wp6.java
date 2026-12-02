package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wp6 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public byte f39109m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ int f39110n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f39111o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f39112p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ wo6 f39113q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f39114r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f39115s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ es6 f39116t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ jk4 f39117u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp6(String str, wo6 wo6Var, String str2, String str3, es6 es6Var, jk4 jk4Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f39112p = str;
        this.f39113q = wo6Var;
        this.f39114r = str2;
        this.f39115s = str3;
        this.f39116t = es6Var;
        this.f39117u = jk4Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        es6 es6Var = this.f39116t;
        jk4 jk4Var = this.f39117u;
        wp6 wp6Var = new wp6(this.f39112p, this.f39113q, this.f39114r, this.f39115s, es6Var, jk4Var, (nn1) obj3);
        wp6Var.f39110n = iIntValue;
        wp6Var.f39111o = iIntValue2;
        return wp6Var.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r11 != r9) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r11 == r9) goto L22;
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
            int r1 = r10.f39110n
            int r2 = r10.f39111o
            byte r0 = r10.f39109m
            r6 = 0
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L1e
            if (r0 == r4) goto L1a
            if (r0 != r3) goto L14
            p000.yy4.m12769w(r11)
            r7 = r10
            goto L6d
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r10)
            return r6
        L1a:
            p000.yy4.m12769w(r11)
            goto L45
        L1e:
            p000.yy4.m12769w(r11)
            java.lang.String r11 = r10.f39112p
            boolean r11 = p000.nl8.m7654p0(r11)
            ap1 r9 = p000.ap1.f1423i
            if (r11 == 0) goto L48
            r10.f39110n = r1
            r10.f39111o = r2
            r10.f39109m = r4
            wo6 r0 = r10.f39113q
            r3 = r2
            r2 = r1
            java.lang.String r1 = r10.f39114r
            r4 = 0
            java.lang.String r5 = r10.f39115s
            es6 r6 = r10.f39116t
            r8 = 8
            r7 = r10
            java.lang.Object r11 = p000.wo6.m11625u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r11 == r9) goto L6c
        L45:
            qq7 r11 = (p000.qq7) r11
            return r11
        L48:
            r7 = r10
            r10 = r2
            r2 = r1
            jk4 r11 = r7.f39117u
            if (r11 != 0) goto L57
            nq7 r10 = new nq7
            sk5 r11 = p000.sk5.f32500i
            r10.<init>(r11)
            return r10
        L57:
            r7.f39110n = r2
            r7.f39111o = r10
            r7.f39109m = r3
            wo6 r0 = r7.f39113q
            java.lang.String r4 = r7.f39114r
            java.lang.String r5 = r7.f39112p
            r1 = r2
            r3 = r7
            r2 = r10
            java.lang.Object r11 = r0.m11640S(r1, r2, r3, r4, r5)
            if (r11 != r9) goto L6d
        L6c:
            return r9
        L6d:
            qq7 r11 = (p000.qq7) r11
            boolean r10 = r11 instanceof p000.pq7
            if (r10 == 0) goto L8b
            pq7 r10 = new pq7
            cl6 r0 = new cl6
            pq7 r11 = (p000.pq7) r11
            java.lang.Object r11 = r11.f27693a
            r2 = r11
            kx5 r2 = (p000.kx5) r2
            r4 = 0
            r5 = 124(0x7c, float:1.74E-43)
            jk4 r1 = r7.f39117u
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r10.<init>(r0)
            return r10
        L8b:
            boolean r10 = r11 instanceof p000.nq7
            if (r10 == 0) goto L90
            return r11
        L90:
            p000.fr2.m3615n()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.wp6.mo7w(java.lang.Object):java.lang.Object");
    }
}
