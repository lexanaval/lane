package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kw3 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f18630k;

    /* JADX INFO: renamed from: l */
    public byte f18631l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f18632m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw3(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f18630k = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f18630k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((kw3) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f18630k) {
            case 0:
                kw3 kw3Var = new kw3(2, nn1Var, (byte) 0);
                kw3Var.f18632m = (nn1) obj;
                return kw3Var;
            default:
                kw3 kw3Var2 = new kw3(2, nn1Var, (byte) 1);
                kw3Var2.f18632m = (nn1) obj;
                return kw3Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:1: B:42:0x00ad->B:51:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:33:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.f18630k
            dc9 r1 = p000.dc9.f5870a
            gt6 r2 = p000.gt6.f11791j
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            ap1 r5 = p000.ap1.f1423i
            r6 = 1
            r7 = 2
            r8 = 0
            switch(r0) {
                case 0: goto L50;
                default: goto L11;
            }
        L11:
            nn1 r0 = r10.f18632m
            ep8 r0 = (p000.ep8) r0
            byte r9 = r10.f18631l
            if (r9 == 0) goto L2a
            if (r9 == r6) goto L26
            if (r9 != r7) goto L21
            p000.yy4.m12769w(r11)
            goto L48
        L21:
            p000.fr2.m3619r(r4)
            r1 = r8
            goto L4f
        L26:
            p000.yy4.m12769w(r11)
            goto L37
        L2a:
            p000.yy4.m12769w(r11)
            r10.f18632m = r0
            r10.f18631l = r6
            java.lang.Object r11 = p000.pq8.m8466b(r0, r3, r10, r7)
            if (r11 == r5) goto L46
        L37:
            nt6 r11 = (p000.nt6) r11
            r11.m7707a()
            r10.f18632m = r8
            r10.f18631l = r7
            java.lang.Object r11 = p000.pq8.m8473i(r0, r2, r10)
            if (r11 != r5) goto L48
        L46:
            r1 = r5
            goto L4f
        L48:
            nt6 r11 = (p000.nt6) r11
            if (r11 == 0) goto L4f
            r11.m7707a()
        L4f:
            return r1
        L50:
            nn1 r0 = r10.f18632m
            ep8 r0 = (p000.ep8) r0
            byte r9 = r10.f18631l
            if (r9 == 0) goto L69
            if (r9 == r6) goto L65
            if (r9 != r7) goto L60
            p000.yy4.m12769w(r11)
            goto L87
        L60:
            p000.fr2.m3619r(r4)
            r1 = r8
            goto Lbe
        L65:
            p000.yy4.m12769w(r11)
            goto L76
        L69:
            p000.yy4.m12769w(r11)
            r10.f18632m = r0
            r10.f18631l = r6
            java.lang.Object r11 = p000.pq8.m8466b(r0, r3, r10, r7)
            if (r11 == r5) goto L85
        L76:
            nt6 r11 = (p000.nt6) r11
            r11.m7707a()
        L7b:
            r10.f18632m = r0
            r10.f18631l = r7
            java.lang.Object r11 = r0.m3135c(r2, r10)
            if (r11 != r5) goto L87
        L85:
            r1 = r5
            goto Lbe
        L87:
            ft6 r11 = (p000.ft6) r11
            java.util.List r3 = r11.f9983a
            java.util.Iterator r3 = r3.iterator()
        L8f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L9f
            java.lang.Object r4 = r3.next()
            nt6 r4 = (p000.nt6) r4
            r4.m7707a()
            goto L8f
        L9f:
            java.util.List r11 = r11.f9983a
            if (r11 == 0) goto La9
            boolean r3 = r11.isEmpty()
            if (r3 != 0) goto Lbe
        La9:
            java.util.Iterator r11 = r11.iterator()
        Lad:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto Lbe
            java.lang.Object r3 = r11.next()
            nt6 r3 = (p000.nt6) r3
            boolean r3 = r3.f24346d
            if (r3 == 0) goto Lad
            goto L7b
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.kw3.mo7w(java.lang.Object):java.lang.Object");
    }
}
