package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class us1 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f36072k;

    /* JADX INFO: renamed from: l */
    public boolean f36073l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f36074m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us1(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f36072k = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36072k;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((us1) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
                break;
            case 1:
                ((us1) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
                break;
            default:
                ((us1) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
                break;
        }
        return ap1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f36072k) {
            case 0:
                us1 us1Var = new us1(2, nn1Var, (byte) 0);
                us1Var.f36074m = (nn1) obj;
                return us1Var;
            case 1:
                us1 us1Var2 = new us1(2, nn1Var, (byte) 1);
                us1Var2.f36074m = (nn1) obj;
                return us1Var2;
            default:
                us1 us1Var3 = new us1(2, nn1Var, (byte) 2);
                us1Var3.f36074m = (nn1) obj;
                return us1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0 A[LOOP:2: B:43:0x00aa->B:45:0x00b0, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002a -> B:14:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0063 -> B:28:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009e -> B:42:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x007f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.f36072k
            gt6 r1 = p000.gt6.f11790i
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r4 = p000.ap1.f1423i
            r5 = 1
            switch(r0) {
                case 0: goto L7f;
                case 1: goto L46;
                default: goto Ld;
            }
        Ld:
            nn1 r0 = r7.f36074m
            ep8 r0 = (p000.ep8) r0
            boolean r6 = r7.f36073l
            if (r6 == 0) goto L1f
            if (r6 != r5) goto L1b
            p000.yy4.m12769w(r8)
            goto L2e
        L1b:
            p000.fr2.m3619r(r3)
            goto L2d
        L1f:
            p000.yy4.m12769w(r8)
        L22:
            r7.f36074m = r0
            r7.f36073l = r5
            java.lang.Object r8 = r0.m3135c(r1, r7)
            if (r8 != r4) goto L2e
            r2 = r4
        L2d:
            return r2
        L2e:
            ft6 r8 = (p000.ft6) r8
            java.util.List r8 = r8.f9983a
            java.util.Iterator r8 = r8.iterator()
        L36:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r8.next()
            nt6 r2 = (p000.nt6) r2
            r2.m7707a()
            goto L36
        L46:
            nn1 r0 = r7.f36074m
            ep8 r0 = (p000.ep8) r0
            boolean r6 = r7.f36073l
            if (r6 == 0) goto L58
            if (r6 != r5) goto L54
            p000.yy4.m12769w(r8)
            goto L67
        L54:
            p000.fr2.m3619r(r3)
            goto L66
        L58:
            p000.yy4.m12769w(r8)
        L5b:
            r7.f36074m = r0
            r7.f36073l = r5
            java.lang.Object r8 = r0.m3135c(r1, r7)
            if (r8 != r4) goto L67
            r2 = r4
        L66:
            return r2
        L67:
            ft6 r8 = (p000.ft6) r8
            java.util.List r8 = r8.f9983a
            java.util.Iterator r8 = r8.iterator()
        L6f:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L5b
            java.lang.Object r2 = r8.next()
            nt6 r2 = (p000.nt6) r2
            r2.m7707a()
            goto L6f
        L7f:
            nn1 r0 = r7.f36074m
            ep8 r0 = (p000.ep8) r0
            boolean r1 = r7.f36073l
            if (r1 == 0) goto L91
            if (r1 != r5) goto L8d
            p000.yy4.m12769w(r8)
            goto La2
        L8d:
            p000.fr2.m3619r(r3)
            goto La1
        L91:
            p000.yy4.m12769w(r8)
        L94:
            r7.f36074m = r0
            r7.f36073l = r5
            gt6 r8 = p000.gt6.f11791j
            java.lang.Object r8 = r0.m3135c(r8, r7)
            if (r8 != r4) goto La2
            r2 = r4
        La1:
            return r2
        La2:
            ft6 r8 = (p000.ft6) r8
            java.util.List r8 = r8.f9983a
            java.util.Iterator r8 = r8.iterator()
        Laa:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r8.next()
            nt6 r1 = (p000.nt6) r1
            r1.m7707a()
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.us1.mo7w(java.lang.Object):java.lang.Object");
    }
}
