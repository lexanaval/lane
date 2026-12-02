package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ww0 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public gt6 f39355k;

    /* JADX INFO: renamed from: l */
    public boolean f39356l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f39357m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zo1 f39358n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ o09 f39359o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww0(zo1 zo1Var, o09 o09Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39358n = zo1Var;
        this.f39359o = o09Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        ((ww0) mo6u((nn1) obj2, (ep8) obj)).mo7w(dc9.f5870a);
        return ap1.f1423i;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ww0 ww0Var = new ww0(this.f39358n, this.f39359o, nn1Var);
        ww0Var.f39357m = (nn1) obj;
        return ww0Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = r7.f39356l
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            if (r0 != r2) goto L12
            gt6 r0 = r7.f39355k
            nn1 r3 = r7.f39357m
            ep8 r3 = (p000.ep8) r3
            p000.yy4.m12769w(r8)
            goto L31
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r1
        L18:
            p000.yy4.m12769w(r8)
            nn1 r8 = r7.f39357m
            ep8 r8 = (p000.ep8) r8
            gt6 r0 = p000.gt6.f11791j
            r3 = r8
        L22:
            r7.f39357m = r3
            r7.f39355k = r0
            r7.f39356l = r2
            java.lang.Object r8 = r3.m3135c(r0, r7)
            ap1 r4 = p000.ap1.f1423i
            if (r8 != r4) goto L31
            return r4
        L31:
            ft6 r8 = (p000.ft6) r8
            java.util.List r4 = r8.f9983a
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            nt6 r4 = (p000.nt6) r4
            byte r4 = r4.f24351i
            r5 = 2
            if (r4 != r5) goto L22
            byte r8 = r8.f9988f
            r4 = 4
            o09 r6 = r7.f39359o
            if (r8 != r4) goto L54
            rw0 r8 = new rw0
            r8.<init>(r6, r1, r5)
            r4 = 3
            zo1 r5 = r7.f39358n
            p000.e65.m2776G(r5, r1, r1, r8, r4)
            goto L22
        L54:
            r4 = 5
            if (r8 != r4) goto L22
            r6.getClass()
            r6.m7789a()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ww0.mo7w(java.lang.Object):java.lang.Object");
    }
}
