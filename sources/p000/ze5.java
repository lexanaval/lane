package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ze5 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public v93 f43233k;

    /* JADX INFO: renamed from: l */
    public af5 f43234l;

    /* JADX INFO: renamed from: m */
    public long[] f43235m;

    /* JADX INFO: renamed from: n */
    public int f43236n;

    /* JADX INFO: renamed from: o */
    public int f43237o;

    /* JADX INFO: renamed from: p */
    public int f43238p;

    /* JADX INFO: renamed from: q */
    public int f43239q;

    /* JADX INFO: renamed from: r */
    public long f43240r;

    /* JADX INFO: renamed from: s */
    public boolean f43241s;

    /* JADX INFO: renamed from: t */
    public /* synthetic */ nn1 f43242t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ af5 f43243u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ v93 f43244v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze5(af5 af5Var, v93 v93Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43243u = af5Var;
        this.f43244v = v93Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ze5) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ze5 ze5Var = new ze5(this.f43243u, this.f43244v, nn1Var);
        ze5Var.f43242t = (nn1) obj;
        return ze5Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = r0.f43241s
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.f43239q
            int r5 = r0.f43238p
            long r6 = r0.f43240r
            int r8 = r0.f43237o
            int r9 = r0.f43236n
            long[] r10 = r0.f43235m
            af5 r11 = r0.f43234l
            v93 r12 = r0.f43233k
            nn1 r13 = r0.f43242t
            b48 r13 = (p000.b48) r13
            p000.yy4.m12769w(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            r0 = 0
            return r0
        L2c:
            p000.yy4.m12769w(r21)
            nn1 r1 = r0.f43242t
            b48 r1 = (p000.b48) r1
            af5 r5 = r0.f43243u
            ye5 r6 = r5.f701j
            long[] r6 = r6.f41743a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            v93 r8 = r0.f43244v
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.f36788j = r2
            ye5 r3 = r11.f701j
            java.lang.Object[] r3 = r3.f41744b
            r2 = r3[r2]
            r0.f43242t = r13
            r0.f43233k = r12
            r0.f43234l = r11
            r0.f43235m = r10
            r0.f43236n = r9
            r0.f43237o = r8
            r0.f43240r = r6
            r0.f43238p = r5
            r0.f43239q = r1
            r0.f43241s = r4
            r13.m912d(r0, r2)
            ap1 r0 = p000.ap1.f1423i
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            dc9 r0 = p000.dc9.f5870a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ze5.mo7w(java.lang.Object):java.lang.Object");
    }
}
