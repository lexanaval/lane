package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s28 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f31491k = 0;

    /* JADX INFO: renamed from: l */
    public long f31492l;

    /* JADX INFO: renamed from: m */
    public boolean f31493m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ nn1 f31494n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f31495o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s28(long j, bk7 bk7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f31492l = j;
        this.f31495o = bk7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31491k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((s28) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f31491k;
        Object obj2 = this.f31495o;
        switch (b) {
            case 0:
                s28 s28Var = new s28(this.f31492l, (bk7) obj2, nn1Var);
                s28Var.f31494n = (nn1) obj;
                return s28Var;
            default:
                s28 s28Var2 = new s28((nt6) obj2, nn1Var);
                s28Var2.f31494n = (nn1) obj;
                return s28Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0044 -> B:13:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0046
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.f31491k
            java.lang.Object r1 = r9.f31495o
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r4 = p000.ap1.f1423i
            r5 = 1
            switch(r0) {
                case 0: goto L52;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r9.f31493m
            if (r0 == 0) goto L21
            if (r0 != r5) goto L1d
            long r0 = r9.f31492l
            nn1 r2 = r9.f31494n
            ep8 r2 = (p000.ep8) r2
            p000.yy4.m12769w(r10)
            goto L48
        L1d:
            p000.fr2.m3619r(r3)
            goto L51
        L21:
            p000.yy4.m12769w(r10)
            nn1 r10 = r9.f31494n
            ep8 r10 = (p000.ep8) r10
            nt6 r1 = (p000.nt6) r1
            long r0 = r1.f24344b
            zj9 r2 = r10.m3137e()
            r2.getClass()
            r2 = 40
            long r2 = r2 + r0
            r0 = r2
            r2 = r10
        L38:
            r9.f31494n = r2
            r9.f31492l = r0
            r9.f31493m = r5
            r10 = 0
            r3 = 3
            java.lang.Object r10 = p000.pq8.m8466b(r2, r10, r9, r3)
            if (r10 != r4) goto L48
            r2 = r4
            goto L51
        L48:
            nt6 r10 = (p000.nt6) r10
            long r6 = r10.f24344b
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 < 0) goto L38
            r2 = r10
        L51:
            return r2
        L52:
            bk7 r1 = (p000.bk7) r1
            boolean r0 = r9.f31493m
            if (r0 == 0) goto L66
            if (r0 != r5) goto L62
            nn1 r9 = r9.f31494n
            ep8 r9 = (p000.ep8) r9
            p000.yy4.m12769w(r10)
            goto L85
        L62:
            p000.fr2.m3619r(r3)
            goto Lb7
        L66:
            p000.yy4.m12769w(r10)
            nn1 r10 = r9.f31494n
            ep8 r10 = (p000.ep8) r10
            long r2 = r9.f31492l
            pt3 r0 = new pt3
            r6 = 22
            r0.<init>(r1, r6)
            r9.f31494n = r10
            r9.f31493m = r5
            java.lang.Object r9 = p000.hz0.m4770b0(r10, r2, r0, r9)
            if (r9 != r4) goto L82
            r2 = r4
            goto Lb7
        L82:
            r8 = r10
            r10 = r9
            r9 = r8
        L85:
            nt6 r10 = (p000.nt6) r10
            if (r10 == 0) goto L9d
            long r0 = r1.f2804i
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L9d
            sa2 r2 = p000.sa2.f31987j
            goto Lb7
        L9d:
            fp8 r9 = r9.f8176m
            ft6 r9 = r9.f9778B
            java.util.List r9 = r9.f9983a
            java.lang.Object r9 = p000.xb1.m12058i0(r9)
            nt6 r9 = (p000.nt6) r9
            boolean r10 = p000.cp4.m2039v(r9)
            if (r10 == 0) goto Lb5
            r9.m7707a()
            sa2 r2 = p000.sa2.f31986i
            goto Lb7
        Lb5:
            sa2 r2 = p000.sa2.f31989l
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s28.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s28(nt6 nt6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f31495o = nt6Var;
    }
}
