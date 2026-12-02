package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j85 implements n55 {

    /* JADX INFO: renamed from: i */
    public final xp3 f15893i;

    /* JADX INFO: renamed from: j */
    public final int f15894j;

    public j85(xp3 xp3Var, int i) {
        this.f15893i = xp3Var;
        this.f15894j = i;
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: a */
    public final void mo5528a(int i) {
        this.f15893i.mo113a(i);
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: c */
    public final void mo5529c(int i, int i2, int i3) {
        this.f15893i.mo114c(i, i2, i3);
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: d */
    public final void mo2509d() {
        s05.m9514m(this.f15893i);
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: e */
    public final void mo2510e(int i, w58 w58Var) {
        this.f15893i.mo107B(i, w58Var.m11396b(), Bundle.EMPTY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != j85.class) {
            return false;
        }
        return Objects.equals(this.f15893i.asBinder(), ((j85) obj).f15893i.asBinder());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        if (r2 != 4) goto L27;
     */
    @Override // p000.n55
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo5530g(int r13, p000.gm4 r14) {
        /*
            r12 = this;
            java.lang.String r0 = p000.gm4.f11476j
            java.lang.Object r1 = r14.f11481c
            int r2 = r14.f11482d
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = p000.gm4.f11473g
            int r5 = r14.f11479a
            r3.putInt(r4, r5)
            java.lang.String r4 = p000.gm4.f11474h
            long r5 = r14.f11480b
            r3.putLong(r4, r5)
            u45 r4 = r14.f11483e
            if (r4 == 0) goto L43
            java.lang.String r5 = p000.gm4.f11475i
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = p000.u45.f35084e
            android.os.Bundle r8 = r4.f35088a
            r6.putBundle(r7, r8)
            java.lang.String r7 = p000.u45.f35085f
            boolean r8 = r4.f35089b
            r6.putBoolean(r7, r8)
            java.lang.String r7 = p000.u45.f35086g
            boolean r8 = r4.f35090c
            r6.putBoolean(r7, r8)
            java.lang.String r7 = p000.u45.f35087h
            boolean r4 = r4.f35091d
            r6.putBoolean(r7, r4)
            r3.putBundle(r5, r6)
        L43:
            y58 r14 = r14.f11484f
            if (r14 == 0) goto L50
            java.lang.String r4 = p000.gm4.f11478l
            android.os.Bundle r14 = r14.m12447b()
            r3.putBundle(r4, r14)
        L50:
            java.lang.String r14 = p000.gm4.f11477k
            r3.putInt(r14, r2)
            if (r1 == 0) goto Lae
            r14 = 1
            if (r2 == r14) goto Lb4
            r14 = 2
            r4 = 0
            int r5 = r12.f15894j
            if (r2 == r14) goto La5
            r14 = 3
            r6 = 4
            if (r2 == r14) goto L67
            if (r2 == r6) goto Lb4
            goto Lae
        L67:
            y11 r14 = new y11
            ms3 r1 = (p000.ms3) r1
            js3 r2 = p000.ms3.f22705j
            java.lang.String r2 = "initialCapacity"
            p000.j15.m5454j(r6, r2)
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r6 = r4
            r7 = r6
        L76:
            int r8 = r1.size()
            if (r6 >= r8) goto L9a
            java.lang.Object r8 = r1.get(r6)
            s45 r8 = (p000.s45) r8
            android.os.Bundle r8 = r8.m9584b(r5, r4)
            int r9 = r2.length
            int r10 = r7 + 1
            int r9 = p000.is3.m5258e(r9, r10)
            int r11 = r2.length
            if (r9 <= r11) goto L94
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r9)
        L94:
            r2[r7] = r8
            int r6 = r6 + 1
            r7 = r10
            goto L76
        L9a:
            fl7 r1 = p000.ms3.m7320j(r7, r2)
            r14.<init>(r1)
            r3.putBinder(r0, r14)
            goto Lae
        La5:
            s45 r1 = (p000.s45) r1
            android.os.Bundle r14 = r1.m9584b(r5, r4)
            r3.putBundle(r0, r14)
        Lae:
            xp3 r12 = r12.f15893i
            r12.mo109J(r13, r3)
            return
        Lb4:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j85.mo5530g(int, gm4):void");
    }

    public final int hashCode() {
        return Objects.hash(this.f15893i.asBinder());
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: i */
    public final void mo2511i(int i, xb6 xb6Var) {
        this.f15893i.mo117w(i, xb6Var.m12078c());
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: k */
    public final void mo5531k(int i, b68 b68Var) {
        this.f15893i.mo118x0(i, b68Var.m924b());
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: l */
    public final void mo5532l(int i, de6 de6Var, xb6 xb6Var, boolean z, boolean z2) {
        Bundle bundleM2370s;
        int i2 = this.f15894j;
        du4.m2560t(i2 != 0);
        boolean z3 = z || !xb6Var.m12077a(17);
        boolean z4 = z2 || !xb6Var.m12077a(30);
        xp3 xp3Var = this.f15893i;
        if (i2 < 2) {
            xp3Var.mo112Y(de6Var.m2368p(xb6Var, z, true).m2370s(i2), i, z3);
            return;
        }
        de6 de6VarM2368p = de6Var.m2368p(xb6Var, z, z2);
        if (xp3Var instanceof a45) {
            bundleM2370s = new Bundle();
            bundleM2370s.putBinder(de6.f5983o0, new ce6(de6VarM2368p));
        } else {
            bundleM2370s = de6VarM2368p.m2370s(i2);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(be6.f2557d, z3);
        bundle.putBoolean(be6.f2558e, z4);
        xp3Var.mo108E(i, bundleM2370s, bundle);
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: m */
    public final void mo2512m(int i, a68 a68Var, boolean z, boolean z2, int i2) {
        this.f15893i.mo119z(i, a68Var.m173a(z, z2).m174c(i2));
    }
}
