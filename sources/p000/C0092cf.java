package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: cf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0092cf extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4147m;

    /* JADX INFO: renamed from: n */
    public byte f4148n;

    /* JADX INFO: renamed from: o */
    public Object f4149o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f4150p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0092cf(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f4147m = b;
        this.f4149o = obj;
        this.f4150p = obj2;
    }

    /* JADX INFO: renamed from: A */
    private final Object m1689A(Object obj) {
        it7 it7Var = (it7) this.f4150p;
        dw6 dw6Var = it7Var.f15198i;
        List list = (List) this.f4149o;
        byte b = this.f4148n;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            t17 t17Var = it7Var.f15193d;
            this.f4149o = list;
            this.f4148n = (byte) 1;
            if (t17Var.m10006e(list, this) != ap1Var) {
            }
            return ap1Var;
        }
        if (b != 1) {
            if (b == 2) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((r48) it.next()) instanceof iz6) {
                    ly6 ly6Var = it7Var.f15199j;
                    if (ly6Var == null) {
                        break;
                    }
                    ly6Var.m7020c();
                    break;
                }
            }
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((r48) it2.next()) instanceof qk0) {
                    ck0 ck0Var = it7Var.f15200k;
                    if (ck0Var == null) {
                        break;
                    }
                    ck0Var.m1782j();
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof gw6) {
                arrayList.add(obj2);
            }
        }
        boolean z = false;
        if (dw6Var != null) {
            gw6 gw6Var = (gw6) xb1.m12068s0(arrayList);
            if (gw6Var != null) {
                boolean z2 = gw6Var.f11884b;
                if (dw6Var.f6787b.f32186i.getValue() != null) {
                    if (!z2) {
                        dw6Var.m2586e();
                        return dc9Var;
                    }
                    xf8 xf8Var = dw6Var.f6800o;
                    if (xf8Var != null && xf8Var.mo892g()) {
                        z = true;
                    }
                    dw6Var.f6797l = true;
                    dw6Var.m2584c();
                    if (z) {
                        dw6Var.f6801p.mo3253d(dc9Var);
                        return dc9Var;
                    }
                }
            }
        } else if (!arrayList.isEmpty()) {
            ig9 ig9Var = it7Var.f15192c;
            this.f4149o = null;
            this.f4148n = (byte) 2;
            if (ig9Var.f14558h.m2968f(true, false, this) == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052 A[PHI: r1 r7
  0x0052: PHI (r1v1 eo1) = (r1v3 eo1), (r1v5 eo1) binds: [B:13:0x0050, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r7v6 java.lang.Object) = (r7v14 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x0050, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r1.mo5o(r7, r6) == r5) goto L16;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005a -> B:17:0x005d). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1690B(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f4150p
            s58 r0 = (p000.s58) r0
            byte r1 = r6.f4148n
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            p000.yy4.m12769w(r7)
            goto L5d
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L1b:
            java.lang.Object r1 = r6.f4149o
            eo1 r1 = (p000.eo1) r1
            p000.yy4.m12769w(r7)
            goto L52
        L23:
            p000.yy4.m12769w(r7)
            java.lang.Object r7 = r0.f31638m
            b0a r7 = (p000.b0a) r7
            java.lang.Object r7 = r7.f1944i
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6e
        L34:
            java.lang.Object r7 = r0.f31635j
            zo1 r7 = (p000.zo1) r7
            qo1 r7 = r7.mo672f()
            p000.b04.m782t(r7)
            java.lang.Object r7 = r0.f31636k
            r1 = r7
            eo1 r1 = (p000.eo1) r1
            java.lang.Object r7 = r0.f31637l
            f11 r7 = (p000.f11) r7
            r6.f4149o = r1
            r6.f4148n = r4
            java.lang.Object r7 = r7.mo3268s(r6)
            if (r7 == r5) goto L5c
        L52:
            r6.f4149o = r2
            r6.f4148n = r3
            java.lang.Object r7 = r1.mo5o(r7, r6)
            if (r7 != r5) goto L5d
        L5c:
            return r5
        L5d:
            java.lang.Object r7 = r0.f31638m
            b0a r7 = (p000.b0a) r7
            java.lang.Object r7 = r7.f1944i
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L34
            dc9 r6 = p000.dc9.f5870a
            return r6
        L6e:
            java.lang.String r6 = "Check failed."
            p000.fr2.m3619r(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092cf.m1690B(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: C */
    private final Object m1691C(Object obj) {
        b88 b88Var = (b88) this.f4150p;
        byte b = this.f4148n;
        if (b == 0) {
            yy4.m12769w(obj);
            ix2 ix2Var = new ix2((x47) this.f4149o, (byte) 1);
            this.f4148n = (byte) 1;
            Object objMo418a = b88Var.mo418a(ix2Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo418a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (b != 1 && b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r5.m856d(r4) == r3) goto L14;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1692D(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.f4148n
            r1 = 2
            r2 = 1
            ap1 r3 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            p000.yy4.m12769w(r5)
            goto L37
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r4)
            r4 = 0
            return r4
        L17:
            p000.yy4.m12769w(r5)
            goto L2a
        L1b:
            p000.yy4.m12769w(r5)
            java.lang.Object r5 = r4.f4149o
            p34 r5 = (p000.p34) r5
            r4.f4148n = r2
            java.lang.Object r5 = r5.mo906t(r4)
            if (r5 == r3) goto L36
        L2a:
            java.lang.Object r5 = r4.f4150p
            b37 r5 = (p000.b37) r5
            r4.f4148n = r1
            java.lang.Object r4 = r5.m856d(r4)
            if (r4 != r3) goto L37
        L36:
            return r3
        L37:
            dc9 r4 = p000.dc9.f5870a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092cf.m1692D(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r8 != r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r8 != r6) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r8 == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        return r6;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1693E(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f4149o
            java.lang.String r0 = (java.lang.String) r0
            byte r1 = r7.f4148n
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L18
            p000.yy4.m12769w(r8)
            goto L74
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r5
        L1e:
            p000.yy4.m12769w(r8)
            goto L8b
        L22:
            p000.yy4.m12769w(r8)     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            goto L37
        L26:
            p000.yy4.m12769w(r8)
            java.lang.Object r8 = r7.f4150p
            tx9 r8 = (p000.tx9) r8
            r7.f4149o = r5     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            r7.f4148n = r4     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            java.lang.Object r8 = r8.m10452G1(r0, r7)     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            if (r8 == r6) goto L8a
        L37:
            l69 r8 = (p000.l69) r8     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            pq7 r0 = new pq7     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            r0.<init>(r8)     // Catch: java.lang.Exception -> L3f p000.m48 -> L4b java.io.IOException -> L5f p000.m58 -> L67 p000.qa1 -> L7d p000.kd0 -> L93 java.util.concurrent.CancellationException -> L9c
            return r0
        L3f:
            r7 = move-exception
            nq7 r8 = new nq7
            tk5 r0 = new tk5
            r0.<init>(r7)
            r8.<init>(r0)
            goto L9b
        L4b:
            r7 = move-exception
            nq7 r8 = new nq7
            rk5 r0 = new rk5
            java.lang.String r7 = r7.getMessage()
            if (r7 != 0) goto L58
            java.lang.String r7 = "Unknown serialization error"
        L58:
            r0.<init>(r7)
            r8.<init>(r0)
            goto L9b
        L5f:
            nq7 r8 = new nq7
            qk5 r7 = p000.qk5.f28926i
            r8.<init>(r7)
            goto L9b
        L67:
            r8 = move-exception
            r7.f4149o = r5
            r7.f4148n = r2
            v02 r8 = r8.f13224i
            java.lang.Object r8 = p000.AbstractC0405kw.m6409a(r8, r5, r7)
            if (r8 == r6) goto L8a
        L74:
            ny r8 = (p000.InterfaceC0518ny) r8
            nq7 r7 = new nq7
            r7.<init>(r8)
        L7b:
            r8 = r7
            goto L9b
        L7d:
            r8 = move-exception
            r7.f4149o = r5
            r7.f4148n = r3
            v02 r8 = r8.f13224i
            java.lang.Object r8 = p000.AbstractC0405kw.m6409a(r8, r5, r7)
            if (r8 != r6) goto L8b
        L8a:
            return r6
        L8b:
            ny r8 = (p000.InterfaceC0518ny) r8
            nq7 r7 = new nq7
            r7.<init>(r8)
            goto L7b
        L93:
            r7 = move-exception
            nq7 r8 = new nq7
            uk5 r7 = r7.f17620i
            r8.<init>(r7)
        L9b:
            return r8
        L9c:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092cf.m1693E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r8 == r6) goto L18;
     */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m1694y(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f4150p
            zt0 r0 = (p000.zt0) r0
            java.lang.Object r1 = r7.f4149o
            java.lang.String r1 = (java.lang.String) r1
            byte r2 = r7.f4148n
            r3 = 0
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r2 == 0) goto L23
            if (r2 == r5) goto L1f
            if (r2 != r4) goto L19
            p000.yy4.m12769w(r8)
            goto L4f
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r3
        L1f:
            p000.yy4.m12769w(r8)
            goto L30
        L23:
            p000.yy4.m12769w(r8)
            r7.f4149o = r1
            r7.f4148n = r5
            java.io.Serializable r8 = r0.m13128b(r1, r7)
            if (r8 == r6) goto L4e
        L30:
            ox5 r8 = (p000.ox5) r8
            java.lang.Object r8 = r8.f26456i
            kl0 r8 = (p000.kl0) r8
            if (r8 == 0) goto L3e
            pq7 r7 = new pq7
            r7.<init>(r8)
            return r7
        L3e:
            r7.f4149o = r3
            r7.f4148n = r4
            zs0 r8 = new zs0
            r2 = 0
            r8.<init>(r1, r0, r3, r2)
            java.lang.Object r8 = r0.m13139s(r8, r7)
            if (r8 != r6) goto L4f
        L4e:
            return r6
        L4f:
            qq7 r8 = (p000.qq7) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092cf.m1694y(java.lang.Object):java.lang.Object");
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f4147m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0092cf) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 1:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0092cf) mo6u((nn1) obj2, (y47) obj)).mo7w(dc9Var);
            case 3:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 10:
                return ((C0092cf) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 11:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0092cf) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 19:
                return ((C0092cf) mo6u((nn1) obj2, (List) obj)).mo7w(dc9Var);
            case 20:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0092cf) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
            case 22:
                return ((C0092cf) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((C0092cf) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((C0092cf) mo6u((nn1) obj2, (h79) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f4147m;
        Object obj2 = this.f4150p;
        switch (b) {
            case 0:
                C0092cf c0092cf = new C0092cf((c50) obj2, nn1Var, (byte) 0);
                c0092cf.f4149o = obj;
                return c0092cf;
            case 1:
                return new C0092cf((C0537og) this.f4149o, (bc2) obj2, nn1Var, (byte) 1);
            case 2:
                C0092cf c0092cf2 = new C0092cf((C0133dh) obj2, nn1Var, (byte) 2);
                c0092cf2.f4149o = (nn1) obj;
                return c0092cf2;
            case 3:
                return new C0092cf((C0174em) this.f4149o, (dz3) obj2, nn1Var, (byte) 3);
            case 4:
                return new C0092cf((bf5) this.f4149o, (dz3) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0092cf((id0) this.f4149o, (ck7) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0092cf((p34) this.f4149o, (hu1) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0092cf((sw1) this.f4149o, (t95) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0092cf((ex2) this.f4149o, (x47) obj2, nn1Var, (byte) 8);
            case 9:
                return new C0092cf((Integer) this.f4149o, (e53) obj2, nn1Var, (byte) 9);
            case 10:
                C0092cf c0092cf3 = new C0092cf((uz4) obj2, nn1Var, (byte) 10);
                c0092cf3.f4149o = obj;
                return c0092cf3;
            case 11:
                return new C0092cf((xf8) this.f4149o, (x05) obj2, nn1Var, (byte) 11);
            case 12:
                C0092cf c0092cf4 = new C0092cf((yc5) obj2, nn1Var, (byte) 12);
                c0092cf4.f4149o = obj;
                return c0092cf4;
            case 13:
                C0092cf c0092cf5 = new C0092cf((hh5) obj2, nn1Var, (byte) 13);
                c0092cf5.f4149o = obj;
                return c0092cf5;
            case 14:
                return new C0092cf((wh5) obj2, nn1Var, (byte) 14);
            case 15:
                return new C0092cf((it5) obj2, nn1Var, (byte) 15);
            case 16:
                return new C0092cf((it5) this.f4149o, (String) obj2, nn1Var, (byte) 16);
            case 17:
                return new C0092cf((ep3) obj2, nn1Var, (byte) 17);
            case 18:
                C0092cf c0092cf6 = new C0092cf((zt0) obj2, nn1Var, (byte) 18);
                c0092cf6.f4149o = obj;
                return c0092cf6;
            case 19:
                C0092cf c0092cf7 = new C0092cf((it7) obj2, nn1Var, (byte) 19);
                c0092cf7.f4149o = obj;
                return c0092cf7;
            case 20:
                return new C0092cf((s58) obj2, nn1Var, (byte) 20);
            case 21:
                C0092cf c0092cf8 = new C0092cf((b88) obj2, nn1Var, (byte) 21);
                c0092cf8.f4149o = obj;
                return c0092cf8;
            case 22:
                return new C0092cf((p34) this.f4149o, (b37) obj2, nn1Var, (byte) 22);
            case 23:
                C0092cf c0092cf9 = new C0092cf((tx9) obj2, nn1Var, (byte) 23);
                c0092cf9.f4149o = obj;
                return c0092cf9;
            default:
                C0092cf c0092cf10 = new C0092cf((c99) obj2, nn1Var, (byte) 24);
                c0092cf10.f4149o = obj;
                return c0092cf10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:212:0x0413 A[PHI: r2 r3
  0x0413: PHI (r2v50 zo1) = (r2v59 zo1), (r2v61 zo1) binds: [B:217:0x0431, B:211:0x0411] A[DONT_GENERATE, DONT_INLINE]
  0x0413: PHI (r3v36 java.lang.Object) = (r3v41 java.lang.Object), (r3v42 java.lang.Object) binds: [B:217:0x0431, B:211:0x0411] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:216:0x0426 A[Catch: all -> 0x0463, TryCatch #2 {all -> 0x0463, blocks: (B:206:0x03ff, B:214:0x041c, B:216:0x0426, B:219:0x0434, B:210:0x040e), top: B:527:0x03f3 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0433  */
    /* JADX WARN: Code duplicated, block: B:222:0x0459  */
    /* JADX WARN: Code duplicated, block: B:270:0x0536  */
    /* JADX WARN: Code duplicated, block: B:370:0x06bf A[Catch: all -> 0x06d1, TryCatch #0 {all -> 0x06d1, blocks: (B:352:0x0673, B:374:0x06cd, B:368:0x06b7, B:370:0x06bf, B:355:0x067e, B:356:0x0682, B:357:0x068a, B:365:0x06a9, B:367:0x06b0), top: B:526:0x0666 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x029b -> B:130:0x029d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:193:0x03e1 -> B:184:0x03bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:222:0x0459 -> B:214:0x041c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:371:0x06c9 -> B:374:0x06cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00e1 -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092cf.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0092cf(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f4147m = b;
        this.f4150p = obj;
    }
}
