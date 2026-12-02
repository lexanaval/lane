package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b99 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public fp5[] f2348m;

    /* JADX INFO: renamed from: n */
    public c99 f2349n;

    /* JADX INFO: renamed from: o */
    public h79 f2350o;

    /* JADX INFO: renamed from: p */
    public int f2351p;

    /* JADX INFO: renamed from: q */
    public int f2352q;

    /* JADX INFO: renamed from: r */
    public int f2353r;

    /* JADX INFO: renamed from: s */
    public byte f2354s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ fp5[] f2355t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ c99 f2356u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ h79 f2357v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b99(fp5[] fp5VarArr, c99 c99Var, h79 h79Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2355t = fp5VarArr;
        this.f2356u = c99Var;
        this.f2357v = h79Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((b99) mo6u((nn1) obj2, (az5) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new b99(this.f2355t, this.f2356u, this.f2357v, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.f2354s
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto L11
            if (r0 == r2) goto L11
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r11)
            return r1
        L11:
            int r0 = r11.f2353r
            int r4 = r11.f2352q
            int r5 = r11.f2351p
            h79 r6 = r11.f2350o
            c99 r7 = r11.f2349n
            fp5[] r8 = r11.f2348m
            p000.yy4.m12769w(r12)
            goto L70
        L21:
            p000.yy4.m12769w(r12)
            fp5[] r12 = r11.f2355t
            int r0 = r12.length
            r4 = 0
            c99 r5 = r11.f2356u
            h79 r6 = r11.f2357v
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            ap1 r10 = p000.ap1.f1423i
            if (r5 == r3) goto L5a
            if (r5 != r2) goto L56
            r11.f2348m = r8
            r11.f2349n = r7
            r11.f2350o = r6
            r11.f2351p = r9
            r11.f2352q = r4
            r11.f2353r = r0
            r11.f2354s = r2
            java.lang.Object r12 = r7.m1645f(r6, r12, r11)
            if (r12 != r10) goto L6f
            goto L6e
        L56:
            p000.fr2.m3615n()
            return r1
        L5a:
            r11.f2348m = r8
            r11.f2349n = r7
            r11.f2350o = r6
            r11.f2351p = r9
            r11.f2352q = r4
            r11.f2353r = r0
            r11.f2354s = r3
            java.lang.Object r12 = r7.m1644e(r6, r12, r11)
            if (r12 != r10) goto L6f
        L6e:
            return r10
        L6f:
            r5 = r9
        L70:
            r12 = r5
            goto L73
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            dc9 r11 = p000.dc9.f5870a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.b99.mo7w(java.lang.Object):java.lang.Object");
    }
}
