package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uo7 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public byte f35960m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ck7 f35961n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ so1 f35962o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ np7 f35963p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ to7 f35964q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ff7 f35965r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ op7 f35966s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Context f35967t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo7(ck7 ck7Var, so1 so1Var, np7 np7Var, to7 to7Var, ff7 ff7Var, op7 op7Var, Context context, nn1 nn1Var) {
        super(1, nn1Var);
        this.f35961n = ck7Var;
        this.f35962o = so1Var;
        this.f35963p = np7Var;
        this.f35964q = to7Var;
        this.f35965r = ff7Var;
        this.f35966s = op7Var;
        this.f35967t = context;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((uo7) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new uo7(this.f35961n, this.f35962o, this.f35963p, this.f35964q, this.f35965r, this.f35966s, this.f35967t, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r15 != r6) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        if (r15 == r6) goto L18;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.f35960m
            r1 = 0
            r2 = 0
            ck7 r3 = r14.f35961n
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r0 == 0) goto L1e
            if (r0 == r5) goto L1a
            if (r0 != r4) goto L14
            p000.yy4.m12769w(r15)
            goto L5d
        L14:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r14)
            return r2
        L1a:
            p000.yy4.m12769w(r15)
            goto L3f
        L1e:
            p000.yy4.m12769w(r15)
            java.lang.Object r15 = r3.f4584i
            sp7 r15 = (p000.sp7) r15
            if (r15 != 0) goto L43
            ge r7 = new ge
            r12 = 0
            r13 = 8
            ff7 r8 = r14.f35965r
            so1 r9 = r14.f35962o
            op7 r10 = r14.f35966s
            android.content.Context r11 = r14.f35967t
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r14.f35960m = r5
            java.lang.Object r15 = p000.e65.m2782O(r9, r7, r14)
            if (r15 == r6) goto L5c
        L3f:
            sp7 r15 = (p000.sp7) r15
            r3.f4584i = r15
        L43:
            if (r15 == 0) goto L72
            np7 r0 = r14.f35963p
            java.lang.String r0 = r0.m7679a()
            r14.f35960m = r4
            so1 r3 = r15.f32718d
            mt0 r4 = new mt0
            to7 r7 = r14.f35964q
            r4.<init>(r15, r7, r0, r2)
            java.lang.Object r15 = p000.e65.m2782O(r3, r4, r14)
            if (r15 != r6) goto L5d
        L5c:
            return r6
        L5d:
            jp7 r15 = (p000.jp7) r15
            if (r15 == 0) goto L72
            int r14 = r15.f16645c
            if (r14 > 0) goto L71
            uk5 r14 = r15.f16646d
            if (r14 == 0) goto L72
            sk5 r15 = p000.sk5.f32500i
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L72
        L71:
            r1 = r5
        L72:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uo7.mo7w(java.lang.Object):java.lang.Object");
    }
}
