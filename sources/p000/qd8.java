package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qd8 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public long[] f28657k;

    /* JADX INFO: renamed from: l */
    public int f28658l;

    /* JADX INFO: renamed from: m */
    public int f28659m;

    /* JADX INFO: renamed from: n */
    public byte f28660n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ nn1 f28661o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rd8 f28662p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd8(rd8 rd8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f28662p = rd8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((qd8) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        qd8 qd8Var = new qd8(this.f28662p, nn1Var);
        qd8Var.f28661o = (nn1) obj;
        return qd8Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:26:0x0092). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bb -> B:37:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0094
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            rd8 r1 = r0.f28662p
            long r2 = r1.f30332i
            long r4 = r1.f30334k
            long r6 = r1.f30333j
            byte r8 = r0.f28660n
            r9 = 0
            r12 = 64
            r13 = 3
            r14 = 2
            r16 = 0
            r18 = 1
            r10 = 1
            ap1 r11 = p000.ap1.f1423i
            if (r8 == 0) goto L4a
            if (r8 == r10) goto L3b
            if (r8 == r14) goto L31
            if (r8 != r13) goto L2b
            int r1 = r0.f28658l
            nn1 r6 = r0.f28661o
            b48 r6 = (p000.b48) r6
            p000.yy4.m12769w(r23)
            goto Lbc
        L2b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r9
        L31:
            int r1 = r0.f28658l
            nn1 r8 = r0.f28661o
            b48 r8 = (p000.b48) r8
            p000.yy4.m12769w(r23)
            goto L92
        L3b:
            int r1 = r0.f28659m
            int r8 = r0.f28658l
            long[] r15 = r0.f28657k
            nn1 r13 = r0.f28661o
            b48 r13 = (p000.b48) r13
            p000.yy4.m12769w(r23)
            int r8 = r8 + r10
            goto L58
        L4a:
            p000.yy4.m12769w(r23)
            nn1 r8 = r0.f28661o
            r13 = r8
            b48 r13 = (p000.b48) r13
            long[] r15 = r1.f30335l
            if (r15 == 0) goto L6f
            int r1 = r15.length
            r8 = 0
        L58:
            if (r8 >= r1) goto L6f
            r2 = r15[r8]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.f28661o = r13
            r0.f28657k = r15
            r0.f28658l = r8
            r0.f28659m = r1
            r0.f28660n = r10
            r13.m912d(r0, r4)
            return r11
        L6f:
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 == 0) goto L95
            r8 = r13
            r1 = 0
        L75:
            if (r1 >= r12) goto L94
            long r20 = r18 << r1
            long r20 = r6 & r20
            int r13 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r13 == 0) goto L92
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.f28661o = r8
            r0.f28657k = r9
            r0.f28658l = r1
            r0.f28660n = r14
            r8.m912d(r0, r2)
            return r11
        L92:
            int r1 = r1 + r10
            goto L75
        L94:
            r13 = r8
        L95:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbf
            r6 = r13
            r15 = 0
        L9b:
            if (r15 >= r12) goto Lbf
            long r7 = r18 << r15
            long r7 = r7 & r2
            int r1 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbb
            long r1 = (long) r15
            long r4 = r4 + r1
            r1 = 64
            long r4 = r4 + r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r4)
            r0.f28661o = r6
            r0.f28657k = r9
            r0.f28658l = r15
            r7 = 3
            r0.f28660n = r7
            r6.m912d(r0, r1)
            return r11
        Lbb:
            r1 = r15
        Lbc:
            int r15 = r1 + 1
            goto L9b
        Lbf:
            dc9 r0 = p000.dc9.f5870a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qd8.mo7w(java.lang.Object):java.lang.Object");
    }
}
