package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h06 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final j11 f11987i;

    /* JADX INFO: renamed from: j */
    public final s01 f11988j;

    /* JADX INFO: renamed from: k */
    public x18 f11989k;

    /* JADX INFO: renamed from: l */
    public int f11990l;

    /* JADX INFO: renamed from: m */
    public boolean f11991m;

    /* JADX INFO: renamed from: n */
    public long f11992n;

    public h06(j11 j11Var) {
        this.f11987i = j11Var;
        s01 s01VarMo5429b = j11Var.mo5429b();
        this.f11988j = s01VarMo5429b;
        x18 x18Var = s01VarMo5429b.f31373i;
        this.f11989k = x18Var;
        this.f11990l = x18Var != null ? x18Var.f39589b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 != r5.f39589b) goto L12;
     */
    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo1811L(long r9, p000.s01 r11) {
        /*
            r8 = this;
            r11.getClass()
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto L64
            boolean r3 = r8.f11991m
            if (r3 != 0) goto L5e
            x18 r3 = r8.f11989k
            s01 r4 = r8.f11988j
            if (r3 == 0) goto L26
            x18 r5 = r4.f31373i
            if (r3 != r5) goto L20
            int r3 = r8.f11990l
            r5.getClass()
            int r5 = r5.f39589b
            if (r3 == r5) goto L26
        L20:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            p000.fr2.m3619r(r8)
            return r0
        L26:
            if (r2 != 0) goto L29
            return r0
        L29:
            long r0 = r8.f11992n
            r2 = 1
            long r0 = r0 + r2
            j11 r2 = r8.f11987i
            boolean r0 = r2.mo5430e(r0)
            if (r0 != 0) goto L39
            r8 = -1
            return r8
        L39:
            x18 r0 = r8.f11989k
            if (r0 != 0) goto L47
            x18 r0 = r4.f31373i
            if (r0 == 0) goto L47
            r8.f11989k = r0
            int r0 = r0.f39589b
            r8.f11990l = r0
        L47:
            long r0 = r4.f31374j
            long r2 = r8.f11992n
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r9, r0)
            s01 r2 = r8.f11988j
            long r4 = r8.f11992n
            r3 = r11
            r2.m9474g(r3, r4, r6)
            long r9 = r8.f11992n
            long r9 = r9 + r6
            r8.f11992n = r9
            return r6
        L5e:
            java.lang.String r8 = "closed"
            p000.fr2.m3619r(r8)
            return r0
        L64:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = p000.ml1.m7221i(r9, r8)
            p000.fr2.m3611j(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.h06.mo1811L(long, s01):long");
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f11987i.mo1812c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11991m = true;
    }
}
