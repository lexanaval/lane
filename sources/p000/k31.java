package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k31 {

    /* JADX INFO: renamed from: a */
    public final n31 f17215a;

    /* JADX INFO: renamed from: b */
    public final j41 f17216b;

    /* JADX INFO: renamed from: c */
    public final l41 f17217c;

    /* JADX INFO: renamed from: d */
    public final int f17218d;

    /* JADX INFO: renamed from: e */
    public final af8 f17219e;

    /* JADX INFO: renamed from: f */
    public final int[] f17220f;

    /* JADX INFO: renamed from: g */
    public final t01 f17221g;

    /* JADX INFO: renamed from: h */
    public long f17222h;

    /* JADX INFO: renamed from: i */
    public int f17223i;

    public k31(n31 n31Var, j41 j41Var, l41 l41Var, long j) {
        n31Var.getClass();
        j41Var.getClass();
        l41Var.getClass();
        this.f17215a = n31Var;
        this.f17216b = j41Var;
        this.f17217c = l41Var;
        this.f17218d = (int) j;
        byte[] bArr = j41Var.f15675i;
        if (bArr.length <= 0) {
            fr2.m3618q("Empty match string not permitted for scanning");
            throw null;
        }
        this.f17219e = n31Var.mo1158f();
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            while (i > 0 && j41Var.m5504a(i2) != j41Var.m5504a(i)) {
                i = iArr[i - 1];
            }
            if (j41Var.m5504a(i2) == j41Var.m5504a(i)) {
                i++;
            }
            iArr[i2] = i;
        }
        this.f17220f = iArr;
        this.f17221g = new t01();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008d -> B:19:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m5982a(p000.pn1 r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof p000.h31
            if (r0 == 0) goto L13
            r0 = r13
            h31 r0 = (p000.h31) r0
            int r1 = r0.f12112n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12112n = r1
            goto L18
        L13:
            h31 r0 = new h31
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f12110l
            int r1 = r0.f12112n
            dc9 r2 = p000.dc9.f5870a
            r3 = 3
            r4 = 2
            r5 = 1
            af8 r6 = r12.f17219e
            ap1 r7 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L3c
            if (r1 != r3) goto L31
            p000.yy4.m12769w(r13)
            return r2
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            r12 = 0
            return r12
        L38:
            p000.yy4.m12769w(r13)
            goto L51
        L3c:
            p000.yy4.m12769w(r13)
        L3f:
            boolean r13 = r6.mo287r()
            if (r13 == 0) goto L59
            r0.f12112n = r5
            int r13 = p000.n31.f23166a
            n31 r13 = r12.f17215a
            java.lang.Object r13 = r13.mo1159g(r5, r0)
            if (r13 == r7) goto Lab
        L51:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lac
        L59:
            j41 r13 = r12.f17216b
            r1 = 0
            byte r13 = r13.m5504a(r1)
            r8 = 0
            r1 = 6
            long r8 = p000.ka5.m6148v(r6, r13, r8, r1)
            r10 = -1
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            l41 r1 = r12.f17217c
            if (r13 != 0) goto L90
            r6.getClass()
            r13 = r6
            t01 r13 = (p000.t01) r13
            long r8 = r13.f33168k
            r12.m5983b(r8)
            long r8 = r12.f17222h
            t01 r10 = r1.mo3913d()
            long r10 = r13.m9981u(r10)
            long r10 = r10 + r8
            r12.f17222h = r10
            r0.f12112n = r4
            java.lang.Object r13 = p000.l14.m6470r(r1, r0)
            if (r13 != r7) goto L3f
            goto Lab
        L90:
            r12.m5983b(r8)
            long r4 = r12.f17222h
            t01 r13 = r1.mo3913d()
            r13.getClass()
            long r8 = r6.mo4814s(r13, r8)
            long r8 = r8 + r4
            r12.f17222h = r8
            r0.f12112n = r3
            java.lang.Object r12 = p000.l14.m6470r(r1, r0)
            if (r12 != r7) goto Lac
        Lab:
            return r7
        Lac:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k31.m5982a(pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final void m5983b(long j) throws IOException {
        long j2 = this.f17222h + j;
        long j3 = this.f17218d;
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbM10176s = tc5.m10176s(j3, "Limit of ", " bytes exceeded while searching for \"");
        j41 j41Var = this.f17216b;
        j41Var.getClass();
        sbM10176s.append(ul8.m10759W(ul8.m10751O(j41Var.f15675i), "\n", "\\n"));
        sbM10176s.append('\"');
        throw new IOException(sbM10176s.toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:52:0x0080 A[ADDED_TO_REGION, EDGE_INSN: B:52:0x0080->B:35:0x0080 BREAK  A[LOOP:0: B:30:0x006c->B:34:0x0076], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:25:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004b -> B:21:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m5984c(p000.pn1 r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k31.m5984c(pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[PHI: r10 r11
  0x0068: PHI (r10v3 boolean) = (r10v6 boolean), (r10v8 boolean) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0068: PHI (r11v4 java.lang.Object) = (r11v14 java.lang.Object), (r11v1 java.lang.Object) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1 A[PHI: r10
  0x00c1: PHI (r10v2 boolean) = (r10v3 boolean), (r10v6 boolean) binds: [B:26:0x006e, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb A[PHI: r10
  0x00cb: PHI (r10v1 boolean) = (r10v2 boolean), (r10v9 boolean) binds: [B:35:0x00c9, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r1.mo3912c(r0) != r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d3, code lost:
    
        if (r11 == r6) goto L38;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0095, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:39:0x00d6). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5985d(boolean r10, p000.pn1 r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k31.m5985d(boolean, pn1):java.lang.Object");
    }
}
