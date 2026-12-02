package p000;

/* JADX INFO: renamed from: d */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0115d extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f5309k = 0;

    /* JADX INFO: renamed from: l */
    public boolean f5310l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f5311m;

    /* JADX INFO: renamed from: n */
    public Object f5312n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f5313o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0115d(ku2 ku2Var, hz5 hz5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5312n = ku2Var;
        this.f5313o = hz5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5309k;
        dc9 dc9Var = dc9.f5870a;
        b48 b48Var = (b48) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0115d) mo6u(nn1Var, b48Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5309k;
        Object obj2 = this.f5313o;
        switch (b) {
            case 0:
                C0115d c0115d = new C0115d((ku2) this.f5312n, (hz5) obj2, nn1Var);
                c0115d.f5311m = (nn1) obj;
                return c0115d;
            default:
                C0115d c0115d2 = new C0115d((w73) obj2, nn1Var);
                c0115d2.f5311m = (nn1) obj;
                return c0115d2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0040 -> B:14:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.f5309k
            dc9 r1 = p000.dc9.f5870a
            java.lang.Object r2 = r12.f5313o
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r4 = p000.ap1.f1423i
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L44;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r12.f5310l
            if (r0 == 0) goto L24
            if (r0 != r5) goto L1f
            java.lang.Object r0 = r12.f5312n
            nn1 r3 = r12.f5311m
            b48 r3 = (p000.b48) r3
            p000.yy4.m12769w(r13)
            goto L41
        L1f:
            p000.fr2.m3619r(r3)
            r1 = r6
            goto L43
        L24:
            p000.yy4.m12769w(r13)
            nn1 r13 = r12.f5311m
            b48 r13 = (p000.b48) r13
            r3 = r13
        L2c:
            r13 = r2
            w73 r13 = (p000.w73) r13
            java.lang.Object r13 = r13.mo240b()
            if (r13 == 0) goto L40
            r12.f5311m = r3
            r12.f5312n = r13
            r12.f5310l = r5
            r3.m912d(r12, r13)
            r1 = r4
            goto L43
        L40:
            r0 = r6
        L41:
            if (r0 != 0) goto L2c
        L43:
            return r1
        L44:
            boolean r0 = r12.f5310l
            if (r0 == 0) goto L53
            if (r0 != r5) goto L4e
            p000.yy4.m12769w(r13)
            goto L73
        L4e:
            p000.fr2.m3619r(r3)
            r1 = r6
            goto L73
        L53:
            p000.yy4.m12769w(r13)
            nn1 r13 = r12.f5311m
            r6 = r13
            b48 r6 = (p000.b48) r6
            java.lang.Object r13 = r12.f5312n
            r7 = r13
            ku2 r7 = (p000.ku2) r7
            g00 r8 = new g00
            r8.<init>()
            r9 = r2
            hz5 r9 = (p000.hz5) r9
            r12.f5310l = r5
            r10 = 1
            r11 = r12
            java.lang.Object r12 = p000.AbstractC0021ak.m341j(r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L73
            r1 = r4
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0115d.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0115d(w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5313o = w73Var;
    }
}
