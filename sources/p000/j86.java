package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public qo1 f15895m;

    /* JADX INFO: renamed from: n */
    public z22 f15896n;

    /* JADX INFO: renamed from: o */
    public z22 f15897o;

    /* JADX INFO: renamed from: p */
    public boolean f15898p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f15899q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ l86 f15900r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ j39 f15901s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f15902t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ boolean f15903u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86(l86 l86Var, j39 j39Var, String str, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15900r = l86Var;
        this.f15901s = j39Var;
        this.f15902t = str;
        this.f15903u = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((j86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        j86 j86Var = new j86(this.f15900r, this.f15901s, this.f15902t, this.f15903u, nn1Var);
        j86Var.f15899q = obj;
        return j86Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a2 -> B:20:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = r0.f15899q
            zo1 r1 = (p000.zo1) r1
            boolean r2 = r0.f15898p
            qo1 r3 = r0.f27540j
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L23
            if (r2 != r4) goto L1d
            z22 r2 = r0.f15897o
            z22 r6 = r0.f15896n
            qo1 r7 = r0.f15895m
            p000.yy4.m12769w(r17)     // Catch: java.lang.Throwable -> Laf
            r8 = r17
            goto La5
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r5
        L23:
            p000.yy4.m12769w(r17)
            r3.getClass()
            ll r2 = p000.m86.f21010k
            oo1 r2 = r3.mo89O(r2)
            m86 r2 = (p000.m86) r2
            if (r2 != 0) goto L35
            tn2 r2 = p000.tn2.f34412i
        L35:
            r7 = r2
            r2 = r5
        L37:
            if (r2 != 0) goto Lb7
            l86 r9 = r0.f15900r
            l58 r2 = r9.f19351a
            kg8 r2 = r2.f19175i
            java.lang.Object r2 = r2.getValue()
            r13 = r2
            cb6 r13 = (p000.cb6) r13
            zo1 r2 = r9.f19357d
            q72 r8 = new q72
            r14 = 0
            r15 = 4
            j39 r10 = r0.f15901s
            java.lang.String r11 = r0.f15902t
            boolean r12 = r0.f15903u
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            qo1 r2 = p000.C0860x5.m11840I(r2, r7)
            z22 r6 = new z22
            r6.<init>(r2, r4)
            cp1 r2 = p000.cp1.f4897l
            r6.m2186s0(r2, r6, r8)
            h86 r8 = new h86
            r10 = 0
            r8.<init>(r9, r13, r5, r10)
            z22 r2 = p000.e65.m2788l(r1, r5, r2, r8, r4)
            f28 r8 = new f28     // Catch: java.lang.Throwable -> Laf
            r3.getClass()     // Catch: java.lang.Throwable -> Laf
            r8.<init>(r3)     // Catch: java.lang.Throwable -> Laf
            s58 r10 = r2.m879T()     // Catch: java.lang.Throwable -> Laf
            a5 r11 = new a5     // Catch: java.lang.Throwable -> Laf
            r12 = 2
            r14 = 22
            r11.<init>(r12, r5, r14)     // Catch: java.lang.Throwable -> Laf
            r8.m3292h(r10, r11)     // Catch: java.lang.Throwable -> Laf
            s58 r10 = r6.m879T()     // Catch: java.lang.Throwable -> Laf
            xh r11 = new xh     // Catch: java.lang.Throwable -> Laf
            r12 = 26
            r11.<init>(r9, r13, r5, r12)     // Catch: java.lang.Throwable -> Laf
            r8.m3292h(r10, r11)     // Catch: java.lang.Throwable -> Laf
            r0.f15899q = r1     // Catch: java.lang.Throwable -> Laf
            r0.f15895m = r7     // Catch: java.lang.Throwable -> Laf
            r0.f15896n = r6     // Catch: java.lang.Throwable -> Laf
            r0.f15897o = r2     // Catch: java.lang.Throwable -> Laf
            r0.f15898p = r4     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r8 = p000.f28.m3285d(r8, r0)     // Catch: java.lang.Throwable -> Laf
            ap1 r9 = p000.ap1.f1423i
            if (r8 != r9) goto La5
            return r9
        La5:
            qq7 r8 = (p000.qq7) r8     // Catch: java.lang.Throwable -> Laf
            r2.mo895i(r5)
            r6.mo895i(r5)
            r2 = r8
            goto L37
        Laf:
            r0 = move-exception
            r2.mo895i(r5)
            r6.mo895i(r5)
            throw r0
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j86.mo7w(java.lang.Object):java.lang.Object");
    }
}
