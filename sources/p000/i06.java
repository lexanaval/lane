package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i06 implements ke7 {

    /* JADX INFO: renamed from: i */
    public final af8 f13582i;

    /* JADX INFO: renamed from: j */
    public final t01 f13583j;

    /* JADX INFO: renamed from: k */
    public w18 f13584k;

    /* JADX INFO: renamed from: l */
    public int f13585l;

    /* JADX INFO: renamed from: m */
    public boolean f13586m;

    /* JADX INFO: renamed from: n */
    public long f13587n;

    public i06(af8 af8Var) {
        this.f13582i = af8Var;
        t01 t01VarMo285b = af8Var.mo285b();
        this.f13583j = t01VarMo285b;
        w18 w18Var = t01VarMo285b.f33166i;
        this.f13584k = w18Var;
        this.f13585l = w18Var != null ? w18Var.f37965b : -1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13586m = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 != r5.f37965b) goto L12;
     */
    @Override // p000.ke7
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo4814s(p000.t01 r12, long r13) {
        /*
            r11 = this;
            boolean r0 = r11.f13586m
            r1 = 0
            if (r0 != 0) goto Lbe
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb2
            w18 r3 = r11.f13584k
            t01 r4 = r11.f13583j
            if (r3 == 0) goto L23
            w18 r5 = r4.f33166i
            if (r3 != r5) goto L1d
            int r3 = r11.f13585l
            r5.getClass()
            int r5 = r5.f37965b
            if (r3 == r5) goto L23
        L1d:
            java.lang.String r11 = "Peek source is invalid because upstream source was used"
            p000.fr2.m3619r(r11)
            return r1
        L23:
            if (r0 != 0) goto L26
            return r1
        L26:
            long r5 = r11.f13587n
            r7 = 1
            long r5 = r5 + r7
            af8 r0 = r11.f13582i
            boolean r0 = r0.mo286e(r5)
            if (r0 != 0) goto L36
            r11 = -1
            return r11
        L36:
            w18 r0 = r11.f13584k
            if (r0 != 0) goto L44
            w18 r0 = r4.f33166i
            if (r0 == 0) goto L44
            r11.f13584k = r0
            int r0 = r0.f37965b
            r11.f13585l = r0
        L44:
            long r5 = r4.f33168k
            long r7 = r11.f13587n
            long r5 = r5 - r7
            long r13 = java.lang.Math.min(r13, r5)
            long r7 = r11.f13587n
            long r9 = r7 + r13
            long r5 = r4.f33168k
            p000.e65.m2791o(r5, r7, r9)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto Lac
            long r9 = r9 - r7
            long r5 = r12.f33168k
            long r5 = r5 + r9
            r12.f33168k = r5
            w18 r0 = r4.f33166i
        L62:
            r0.getClass()
            int r3 = r0.f37966c
            int r4 = r0.f37965b
            int r3 = r3 - r4
            long r3 = (long) r3
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 < 0) goto L73
            long r7 = r7 - r3
            w18 r0 = r0.f37969f
            goto L62
        L73:
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 <= 0) goto Lac
            r0.getClass()
            w18 r3 = r0.m11239f()
            int r4 = r3.f37965b
            int r5 = (int) r7
            int r4 = r4 + r5
            r3.f37965b = r4
            int r5 = (int) r9
            int r4 = r4 + r5
            int r5 = r3.f37966c
            int r4 = java.lang.Math.min(r4, r5)
            r3.f37966c = r4
            w18 r4 = r12.f33166i
            if (r4 != 0) goto L97
            r12.f33166i = r3
            r12.f33167j = r3
            goto La1
        L97:
            w18 r4 = r12.f33167j
            r4.getClass()
            r4.m11238e(r3)
            r12.f33167j = r3
        La1:
            int r4 = r3.f37966c
            int r3 = r3.f37965b
            int r4 = r4 - r3
            long r3 = (long) r4
            long r9 = r9 - r3
            w18 r0 = r0.f37969f
            r7 = r1
            goto L73
        Lac:
            long r0 = r11.f13587n
            long r0 = r0 + r13
            r11.f13587n = r0
            return r13
        Lb2:
            java.lang.String r11 = "byteCount ("
            java.lang.String r12 = ") < 0"
            java.lang.String r11 = p000.ml1.m7222j(r13, r11, r12)
            p000.fr2.m3611j(r11)
            return r1
        Lbe:
            java.lang.String r11 = "Source is closed."
            p000.fr2.m3619r(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.i06.mo4814s(t01, long):long");
    }
}
