package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qp7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public int f29202m;

    /* JADX INFO: renamed from: n */
    public int f29203n;

    /* JADX INFO: renamed from: o */
    public w01 f29204o;

    /* JADX INFO: renamed from: p */
    public byte f29205p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ f11 f29206q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ w73 f29207r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ sp7 f29208s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Map f29209t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ my6 f29210u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp7(f11 f11Var, w73 w73Var, sp7 sp7Var, Map map, my6 my6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29206q = f11Var;
        this.f29207r = w73Var;
        this.f29208s = sp7Var;
        this.f29209t = map;
        this.f29210u = my6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((qp7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new qp7(this.f29206q, this.f29207r, this.f29208s, this.f29209t, this.f29210u, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e A[PHI: r0 r4 r5
  0x008e: PHI (r0v6 int) = (r0v3 int), (r0v7 int), (r0v8 int) binds: [B:17:0x006d, B:25:0x0090, B:23:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r4v3 int) = (r4v1 int), (r4v5 int), (r4v4 int) binds: [B:17:0x006d, B:25:0x0090, B:23:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r5v3 w01) = (r5v0 w01), (r5v4 w01), (r5v4 w01) binds: [B:17:0x006d, B:25:0x0090, B:23:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:24:0x008e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0081 -> B:21:0x0084). Please report as a decompilation issue!!! */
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
            byte r0 = r10.f29205p
            r1 = 2
            r2 = 1
            ap1 r3 = p000.ap1.f1423i
            if (r0 == 0) goto L2e
            if (r0 == r2) goto L21
            if (r0 != r1) goto L1a
            int r0 = r10.f29203n
            int r4 = r10.f29202m
            w01 r5 = r10.f29204o
            p000.yy4.m12769w(r11)
            r9 = r4
            r4 = r0
            r0 = r9
            goto L84
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r10)
            r10 = 0
            return r10
        L21:
            int r0 = r10.f29203n
            int r4 = r10.f29202m
            w01 r5 = r10.f29204o
            p000.yy4.m12769w(r11)
            r9 = r4
            r4 = r0
            r0 = r9
            goto L4b
        L2e:
            p000.yy4.m12769w(r11)
            w01 r11 = new w01
            f11 r0 = r10.f29206q
            r11.<init>(r0)
            r0 = 0
            r4 = r0
        L3a:
            r10.f29204o = r11
            r10.f29202m = r0
            r10.f29203n = r4
            r10.f29205p = r2
            java.lang.Object r5 = r11.m11229a(r10)
            if (r5 == r3) goto L83
            r9 = r5
            r5 = r11
            r11 = r9
        L4b:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L93
            java.lang.Object r11 = r5.m11230c()
            java.util.List r11 = (java.util.List) r11
            qo1 r6 = r10.f27540j
            r6.getClass()
            p000.b04.m782t(r6)
            w73 r6 = r10.f29207r
            java.lang.Object r6 = r6.mo240b()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L8e
            r10.f29204o = r5
            r10.f29202m = r0
            r10.f29203n = r4
            r10.f29205p = r1
            sp7 r6 = r10.f29208s
            java.util.Map r7 = r10.f29209t
            my6 r8 = r10.f29210u
            java.lang.Object r11 = r6.m9917b(r11, r7, r8, r10)
            if (r11 != r3) goto L84
        L83:
            return r3
        L84:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L90
            int r0 = r0 + 1
        L8e:
            r11 = r5
            goto L3a
        L90:
            int r4 = r4 + 1
            goto L8e
        L93:
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r0)
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r4)
            ox5 r0 = new ox5
            r0.<init>(r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qp7.mo7w(java.lang.Object):java.lang.Object");
    }
}
