package p000;

/* JADX INFO: renamed from: r */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0631r extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29624m;

    /* JADX INFO: renamed from: n */
    public byte f29625n;

    /* JADX INFO: renamed from: o */
    public long f29626o;

    /* JADX INFO: renamed from: p */
    public Object f29627p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f29628q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f29629r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631r(y73 y73Var, r78 r78Var, long j, m83 m83Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29624m = (byte) 13;
        this.f29627p = y73Var;
        this.f29628q = r78Var;
        this.f29626o = j;
        this.f29629r = m83Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (r1.f18894d.m2978p(r21) == r8) goto L24;
     */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m9044A(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            long r1 = r0.f29626o
            java.lang.Object r3 = r0.f29627p
            j18 r3 = (p000.j18) r3
            byte r4 = r0.f29625n
            r5 = 0
            r6 = 2
            r7 = 1
            ap1 r8 = p000.ap1.f1423i
            if (r4 == 0) goto L26
            if (r4 == r7) goto L20
            if (r4 != r6) goto L1a
            p000.yy4.m12769w(r22)
            goto Lb7
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r5
        L20:
            p000.yy4.m12769w(r22)
            r4 = r22
            goto L4b
        L26:
            p000.yy4.m12769w(r22)
            l08 r4 = r3.f15536b
            java.lang.Object r9 = r0.f29628q
            wb4 r9 = (p000.wb4) r9
            java.lang.Object r10 = r0.f29629r
            k07 r10 = (p000.k07) r10
            r0.f29625n = r7
            boolean r7 = r4.m6437e(r10)
            if (r7 != 0) goto L43
            nq7 r4 = new nq7
            sk5 r7 = p000.sk5.f32500i
            r4.<init>(r7)
            goto L49
        L43:
            ek3 r4 = r4.f18894d
            java.lang.Object r4 = r4.m2963a(r9, r5, r0)
        L49:
            if (r4 == r8) goto L8d
        L4b:
            qq7 r4 = (p000.qq7) r4
            boolean r7 = r4 instanceof p000.pq7
            if (r7 == 0) goto L8e
            long r9 = r3.f15539e
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L81
            mg8 r1 = r3.f15537c
        L59:
            java.lang.Object r2 = r1.getValue()
            r9 = r2
            e18 r9 = (p000.e18) r9
            r5 = r4
            pq7 r5 = (p000.pq7) r5
            java.lang.Object r5 = r5.f27693a
            r18 = r5
            java.util.List r18 = (java.util.List) r18
            r19 = 0
            r20 = 1279(0x4ff, float:1.792E-42)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            e18 r5 = p000.e18.m2729a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r2 = r1.m7179k(r2, r5)
            if (r2 == 0) goto L59
        L81:
            l08 r1 = r3.f15536b
            r0.f29625n = r6
            ek3 r1 = r1.f18894d
            java.lang.Object r0 = r1.m2978p(r0)
            if (r0 != r8) goto Lb7
        L8d:
            return r8
        L8e:
            boolean r0 = r4 instanceof p000.nq7
            if (r0 == 0) goto Lba
            long r4 = r3.f15539e
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb7
            mg8 r0 = r3.f15537c
        L9a:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            e18 r2 = (p000.e18) r2
            r12 = 0
            r13 = 1535(0x5ff, float:2.151E-42)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            e18 r2 = p000.e18.m2729a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r1 = r0.m7179k(r1, r2)
            if (r1 == 0) goto L9a
        Lb7:
            dc9 r0 = p000.dc9.f5870a
            return r0
        Lba:
            p000.fr2.m3615n()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.m9044A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r1.f18894d.m2978p(r21) == r8) goto L24;
     */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m9045B(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            long r1 = r0.f29626o
            java.lang.Object r3 = r0.f29627p
            j18 r3 = (p000.j18) r3
            byte r4 = r0.f29625n
            r5 = 0
            r6 = 2
            r7 = 1
            ap1 r8 = p000.ap1.f1423i
            if (r4 == 0) goto L26
            if (r4 == r7) goto L20
            if (r4 != r6) goto L1a
            p000.yy4.m12769w(r22)
            goto Lbd
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r5
        L20:
            p000.yy4.m12769w(r22)
            r4 = r22
            goto L51
        L26:
            p000.yy4.m12769w(r22)
            l08 r4 = r3.f15536b
            java.lang.Object r9 = r0.f29628q
            wb4 r9 = (p000.wb4) r9
            java.lang.Object r10 = r0.f29629r
            o07 r10 = (p000.o07) r10
            r0.f29625n = r7
            boolean r10 = r4.m6438f(r10)
            if (r10 != 0) goto L43
            nq7 r4 = new nq7
            sk5 r7 = p000.sk5.f32500i
            r4.<init>(r7)
            goto L4f
        L43:
            ek3 r4 = r4.f18894d
            jc0 r10 = new jc0
            r11 = 7
            r10.<init>(r7, r5, r11)
            java.lang.Object r4 = r4.m2963a(r9, r10, r0)
        L4f:
            if (r4 == r8) goto L93
        L51:
            qq7 r4 = (p000.qq7) r4
            boolean r7 = r4 instanceof p000.pq7
            if (r7 == 0) goto L94
            long r9 = r3.f15539e
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L87
            mg8 r1 = r3.f15537c
        L5f:
            java.lang.Object r2 = r1.getValue()
            r9 = r2
            e18 r9 = (p000.e18) r9
            r5 = r4
            pq7 r5 = (p000.pq7) r5
            java.lang.Object r5 = r5.f27693a
            r18 = r5
            java.util.List r18 = (java.util.List) r18
            r19 = 0
            r20 = 1279(0x4ff, float:1.792E-42)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            e18 r5 = p000.e18.m2729a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r2 = r1.m7179k(r2, r5)
            if (r2 == 0) goto L5f
        L87:
            l08 r1 = r3.f15536b
            r0.f29625n = r6
            ek3 r1 = r1.f18894d
            java.lang.Object r0 = r1.m2978p(r0)
            if (r0 != r8) goto Lbd
        L93:
            return r8
        L94:
            boolean r0 = r4 instanceof p000.nq7
            if (r0 == 0) goto Lc0
            long r4 = r3.f15539e
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto Lbd
            mg8 r0 = r3.f15537c
        La0:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            e18 r2 = (p000.e18) r2
            r12 = 0
            r13 = 1535(0x5ff, float:2.151E-42)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            e18 r2 = p000.e18.m2729a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r1 = r0.m7179k(r1, r2)
            if (r1 == 0) goto La0
        Lbd:
            dc9 r0 = p000.dc9.f5870a
            return r0
        Lc0:
            p000.fr2.m3615n()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.m9045B(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r2.m9204a(r0) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r4.mo5o(r12, r11) == r10) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
    
        if (r2.m9204a(r0) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
    
        r2.f30104g = null;
        r3.m7181m(null, p000.s78.m9644a((p000.s78) r3.getValue(), 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00de, code lost:
    
        return r5;
     */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m9046C(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.m9046C(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r0.m2885a(r2, r7) != r6) goto L16;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m9047D(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f29629r
            ee5 r0 = (p000.ee5) r0
            java.lang.Object r1 = r7.f29628q
            ef5 r1 = (p000.ef5) r1
            byte r2 = r7.f29625n
            r3 = 0
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r2 == 0) goto L2b
            if (r2 == r5) goto L23
            if (r2 != r4) goto L1d
            java.lang.Object r7 = r7.f29627p
            d37 r7 = (p000.d37) r7
            p000.yy4.m12769w(r8)
            goto L60
        L1d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r3
        L23:
            java.lang.Object r2 = r7.f29627p
            ef5 r2 = (p000.ef5) r2
            p000.yy4.m12769w(r8)
            goto L48
        L2b:
            p000.yy4.m12769w(r8)
            java.lang.Object r8 = r1.getValue()
            d37 r8 = (p000.d37) r8
            if (r8 == 0) goto L4b
            c37 r2 = new c37
            r2.<init>(r8)
            if (r0 == 0) goto L47
            r7.f29627p = r1
            r7.f29625n = r5
            java.lang.Object r8 = r0.m2885a(r2, r7)
            if (r8 == r6) goto L5e
        L47:
            r2 = r1
        L48:
            r2.setValue(r3)
        L4b:
            d37 r8 = new d37
            long r2 = r7.f29626o
            r8.<init>(r2)
            if (r0 == 0) goto L61
            r7.f29627p = r8
            r7.f29625n = r4
            java.lang.Object r7 = r0.m2885a(r8, r7)
            if (r7 != r6) goto L5f
        L5e:
            return r6
        L5f:
            r7 = r8
        L60:
            r8 = r7
        L61:
            r1.setValue(r8)
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.m9047D(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:44|36) */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
    
        if (p000.v15.m10876H(r10, r6, r16) == r9) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e8, code lost:
    
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e9, code lost:
    
        r4.getClass();
        p000.b04.m782t(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d5, code lost:
    
        r10 = r12;
     */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m9048y(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.m9048y(java.lang.Object):java.lang.Object");
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29624m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0631r) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0631r) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0631r) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f29624m;
        Object obj2 = this.f29629r;
        Object obj3 = this.f29628q;
        switch (b) {
            case 0:
                return new C0631r((xf8) obj3, this.f29626o, (ee5) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0631r((ck0) obj3, (t07) obj2, this.f29626o, nn1Var, (byte) 1);
            case 2:
                return new C0631r((uj7) this.f29627p, this.f29626o, (ef5) obj3, (y73) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0631r((k52) this.f29627p, (u52) obj3, (t52) obj2, this.f29626o, nn1Var, (byte) 3);
            case 4:
                return new C0631r((rg2) this.f29627p, (el2) obj3, (t07) obj2, this.f29626o, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0631r c0631r = new C0631r((aw3) this.f29627p, (t07) obj3, (String) obj2, nn1Var, (byte) 5);
                c0631r.f29626o = ((Number) obj).longValue();
                return c0631r;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0631r c0631r2 = new C0631r((aw3) this.f29627p, (t07) obj3, (qp1) obj2, nn1Var, (byte) 6);
                c0631r2.f29626o = ((Number) obj).longValue();
                return c0631r2;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0631r((ch4) obj3, (ev2) obj2, this.f29626o, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0631r((t27) this.f29627p, this.f29626o, (l27) obj3, (m27) obj2, nn1Var, (byte) 8);
            case 9:
                return new C0631r((vg7) this.f29627p, (ah7) obj3, (wg7) obj2, this.f29626o, nn1Var, (byte) 9);
            case 10:
                C0631r c0631r3 = new C0631r((mm7) obj3, (String) obj2, nn1Var);
                c0631r3.f29627p = obj;
                return c0631r3;
            case 11:
                return new C0631r((j18) this.f29627p, (wb4) obj3, (k07) obj2, this.f29626o, nn1Var, (byte) 11);
            case 12:
                return new C0631r((j18) this.f29627p, (wb4) obj3, (o07) obj2, this.f29626o, nn1Var, (byte) 12);
            case 13:
                return new C0631r((y73) this.f29627p, (r78) obj3, this.f29626o, (m83) obj2, nn1Var);
            case 14:
                return new C0631r((zr8) this.f29627p, this.f29626o, (fs8) obj3, (yr8) obj2, nn1Var, (byte) 14);
            case 15:
                return new C0631r((ef5) obj3, this.f29626o, (ee5) obj2, nn1Var, (byte) 15);
            default:
                return new C0631r((pv8) obj3, this.f29626o, (ee5) obj2, nn1Var, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:192:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:196:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:350:0x0848  */
    /* JADX WARN: Code duplicated, block: B:410:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:486:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x017d  */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02f5, code lost:
    
        if (r2.m8480g(r5, r6) != r10) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0321, code lost:
    
        if (p000.C0585pr.m8474b(r2, r6, r2, null, r4, r5, 4) == r10) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r6.m2885a(r0, r5) == r10) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0400, code lost:
    
        if (r3 == r10) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0546, code lost:
    
        if (r2 == r10) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06e7, code lost:
    
        if (r2 != r10) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06fa, code lost:
    
        if (r2 != r10) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x07c5, code lost:
    
        if (r0 == r10) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0906, code lost:
    
        if (p000.C0585pr.m8474b(r1, r1, r4, null, r18, r44, 4) == r10) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0949, code lost:
    
        if (r3 != r10) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x096c, code lost:
    
        if (r4 == r10) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0a60, code lost:
    
        if (r6.m2885a(r0, r5) == r10) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0100, code lost:
    
        if (r3 != r10) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015a, code lost:
    
        if (r0 == r10) goto L76;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:381:0x096c -> B:383:0x0971). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r45) {
        /*
            Method dump skipped, instruction units count: 2700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0631r.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631r(aw3 aw3Var, t07 t07Var, Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29624m = b;
        this.f29627p = aw3Var;
        this.f29628q = t07Var;
        this.f29629r = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631r(mm7 mm7Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29624m = (byte) 10;
        this.f29628q = mm7Var;
        this.f29629r = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631r(Object obj, long j, ee5 ee5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29624m = b;
        this.f29628q = obj;
        this.f29626o = j;
        this.f29629r = ee5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631r(Object obj, long j, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29624m = b;
        this.f29627p = obj;
        this.f29626o = j;
        this.f29628q = obj2;
        this.f29629r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631r(Object obj, Object obj2, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29624m = b;
        this.f29628q = obj;
        this.f29629r = obj2;
        this.f29626o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631r(Object obj, Object obj2, Object obj3, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29624m = b;
        this.f29627p = obj;
        this.f29628q = obj2;
        this.f29629r = obj3;
        this.f29626o = j;
    }
}
