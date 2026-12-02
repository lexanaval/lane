package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rm6 {

    /* JADX INFO: renamed from: a */
    public final zo1 f30749a;

    /* JADX INFO: renamed from: b */
    public final C0389kg f30750b;

    /* JADX INFO: renamed from: c */
    public final w73 f30751c;

    /* JADX INFO: renamed from: d */
    public final w73 f30752d;

    /* JADX INFO: renamed from: e */
    public final y73 f30753e;

    /* JADX INFO: renamed from: f */
    public final y73 f30754f;

    /* JADX INFO: renamed from: g */
    public final xf5 f30755g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap f30756h;

    public rm6(zo1 zo1Var, C0389kg c0389kg, fc0 fc0Var) {
        v96 v96Var = new v96((byte) 16);
        v96 v96Var2 = new v96((byte) 17);
        lk6 lk6Var = new lk6((byte) 10);
        this.f30749a = zo1Var;
        this.f30750b = c0389kg;
        this.f30751c = v96Var;
        this.f30752d = v96Var2;
        this.f30753e = lk6Var;
        this.f30754f = fc0Var;
        this.f30755g = new xf5();
        this.f30756h = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m9320a(im6 im6Var, LinkedHashSet linkedHashSet, Set set) {
        Collection collectionValues = im6Var.f14816c.values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            hm6 hm6Var = (hm6) obj;
            if (!linkedHashSet.contains(hm6Var.f13012a.f15651a) && !set.contains(hm6Var.f13012a.f15651a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m9321b(pn1 pn1Var) {
        km6 km6Var;
        xf5 xf5Var;
        LinkedHashMap linkedHashMap = this.f30756h;
        if (pn1Var instanceof km6) {
            km6Var = (km6) pn1Var;
            int i = km6Var.f18280o;
            if ((i & Integer.MIN_VALUE) != 0) {
                km6Var.f18280o = i - Integer.MIN_VALUE;
            } else {
                km6Var = new km6(this, pn1Var);
            }
        } else {
            km6Var = new km6(this, pn1Var);
        }
        Object obj = km6Var.f18278m;
        int i2 = km6Var.f18280o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5Var = this.f30755g;
            km6Var.f18277l = xf5Var;
            km6Var.f18280o = 1;
            Object objMo11012f = xf5Var.mo11012f(km6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = km6Var.f18277l;
            yy4.m12769w(obj);
        }
        try {
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                z22 z22Var = ((im6) it.next()).f14819f;
                if (z22Var != null) {
                    z22Var.mo895i(null);
                }
            }
            linkedHashMap.clear();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8 A[Catch: all -> 0x015d, TryCatch #0 {all -> 0x015d, blocks: (B:29:0x00b0, B:31:0x00b8, B:33:0x00c4, B:35:0x00cc, B:37:0x00d6, B:39:0x00e6, B:41:0x00fd, B:43:0x010d, B:45:0x0113, B:47:0x0123, B:49:0x0127, B:50:0x012e, B:52:0x0134, B:54:0x0138, B:55:0x013b, B:56:0x0143, B:58:0x0147, B:59:0x014e, B:60:0x0153, B:61:0x0154), top: B:67:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0154 A[Catch: all -> 0x015d, TRY_LEAVE, TryCatch #0 {all -> 0x015d, blocks: (B:29:0x00b0, B:31:0x00b8, B:33:0x00c4, B:35:0x00cc, B:37:0x00d6, B:39:0x00e6, B:41:0x00fd, B:43:0x010d, B:45:0x0113, B:47:0x0123, B:49:0x0127, B:50:0x012e, B:52:0x0134, B:54:0x0138, B:55:0x013b, B:56:0x0143, B:58:0x0147, B:59:0x014e, B:60:0x0153, B:61:0x0154), top: B:67:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0089, code lost:
    
        if (r0 != r12) goto L22;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9322c(p000.sm6 r21, p000.im6 r22, p000.kb6 r23, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rm6.m9322c(sm6, im6, kb6, pn1):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if ((r4 != null ? r4.f17568c : null) != null) goto L20;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.qq7 m9323d(p000.im6 r9, p000.sm6 r10, p000.nq7 r11) {
        /*
            r8 = this;
            java.util.LinkedHashMap r0 = r9.f14816c
            ny r1 = r11.f24238a
            boolean r2 = r1 instanceof p000.pk5
            r3 = 0
            if (r2 == 0) goto Lc
            pk5 r1 = (p000.pk5) r1
            goto Ld
        Lc:
            r1 = r3
        Ld:
            if (r1 == 0) goto L16
            int r1 = r1.f27406i
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L17
        L16:
            r1 = r3
        L17:
            r2 = 400(0x190, float:5.6E-43)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4 = 403(0x193, float:5.65E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 405(0x195, float:5.68E-43)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6 = 422(0x1a6, float:5.91E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 501(0x1f5, float:7.02E-43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer[] r2 = new java.lang.Integer[]{r2, r4, r5, r6, r7}
            java.util.Set r2 = p000.r00.m9108q0(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r2 = p000.xb1.m12051b0(r2, r1)
            if (r2 != 0) goto Laa
            r2 = 404(0x194, float:5.66E-43)
            if (r1 == 0) goto L59
            int r4 = r1.intValue()
            if (r4 != r2) goto L59
            kb6 r4 = r9.f14814a
            if (r4 == 0) goto L56
            java.lang.String r4 = r4.f17568c
            goto L57
        L56:
            r4 = r3
        L57:
            if (r4 == 0) goto Laa
        L59:
            if (r1 == 0) goto L61
            int r3 = r1.intValue()
            if (r3 == r2) goto L6c
        L61:
            if (r1 == 0) goto L6b
            int r1 = r1.intValue()
            r2 = 409(0x199, float:5.73E-43)
            if (r1 == r2) goto L6c
        L6b:
            return r11
        L6c:
            java.lang.String r10 = r10.f32566a
            kb6 r1 = new kb6
            w73 r2 = r8.f30751c
            java.lang.Object r2 = r2.mo240b()
            java.lang.String r2 = (java.lang.String) r2
            rb6 r3 = new rb6
            r3.<init>(r10)
            r1.<init>(r2, r3)
            r9.f14814a = r1
            w73 r8 = r8.f30752d
            java.lang.Object r8 = r8.mo240b()
            java.lang.Number r8 = (java.lang.Number) r8
            long r1 = r8.longValue()
            up r8 = p000.re2.f30351j
            r8 = 30
            ve2 r10 = p000.ve2.MINUTES
            long r3 = p000.C0823w5.m11359V(r8, r10)
            long r3 = p000.re2.m9258d(r3)
            long r3 = r3 + r1
            r9.f14815b = r3
            r0.clear()
            wn2 r8 = p000.wn2.f38991i
            r9.f14817d = r8
            r8 = 0
            r9.f14818e = r8
            return r11
        Laa:
            r9.f14814a = r3
            r0.clear()
            r10 = 1
            r9.f14818e = r10
            r8.m9328i(r9)
            pq7 r8 = new pq7
            dc9 r9 = p000.dc9.f5870a
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rm6.m9323d(im6, sm6, nq7):qq7");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m9324e(sm6 sm6Var, String str, pn1 pn1Var) {
        om6 om6Var;
        xf5 xf5Var;
        if (pn1Var instanceof om6) {
            om6Var = (om6) pn1Var;
            int i = om6Var.f25912q;
            if ((i & Integer.MIN_VALUE) != 0) {
                om6Var.f25912q = i - Integer.MIN_VALUE;
            } else {
                om6Var = new om6(this, pn1Var);
            }
        } else {
            om6Var = new om6(this, pn1Var);
        }
        Object obj = om6Var.f25910o;
        int i2 = om6Var.f25912q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            om6Var.f25907l = sm6Var;
            om6Var.f25908m = str;
            xf5Var = this.f30755g;
            om6Var.f25909n = xf5Var;
            om6Var.f25912q = 1;
            Object objMo11012f = xf5Var.mo11012f(om6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5 xf5Var2 = om6Var.f25909n;
            str = om6Var.f25908m;
            sm6 sm6Var2 = om6Var.f25907l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            sm6Var = sm6Var2;
        }
        try {
            im6 im6Var = (im6) this.f30756h.get(sm6Var);
            return im6Var != null ? (hm6) im6Var.f14816c.remove(str) : null;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m9325f(String str, long j, nn1 nn1Var) {
        pm6 pm6Var;
        xf5 xf5Var;
        if (nn1Var instanceof pm6) {
            pm6Var = (pm6) nn1Var;
            int i = pm6Var.f27507q;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm6Var.f27507q = i - Integer.MIN_VALUE;
            } else {
                pm6Var = new pm6(this, nn1Var);
            }
        } else {
            pm6Var = new pm6(this, nn1Var);
        }
        Object obj = pm6Var.f27505o;
        int i2 = pm6Var.f27507q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            pm6Var.f27502l = str;
            xf5Var = this.f30755g;
            pm6Var.f27503m = xf5Var;
            pm6Var.f27504n = j;
            pm6Var.f27507q = 1;
            Object objMo11012f = xf5Var.mo11012f(pm6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = pm6Var.f27504n;
            xf5 xf5Var2 = pm6Var.f27503m;
            String str2 = pm6Var.f27502l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            str = str2;
        }
        try {
            Set setEntrySet = this.f30756h.entrySet();
            setEntrySet.getClass();
            return Boolean.valueOf(xb1.m12055f0(setEntrySet, new fk0((Object) str, j, (byte) 6), true));
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024f A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #3 {all -> 0x025b, blocks: (B:95:0x021f, B:97:0x0225, B:99:0x0231, B:101:0x0241, B:102:0x024f), top: B:129:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0261  */
    /* JADX WARN: Code duplicated, block: B:113:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x013d A[Catch: all -> 0x0285, TryCatch #2 {all -> 0x0285, blocks: (B:26:0x00b6, B:31:0x00cb, B:46:0x0132, B:48:0x013d, B:49:0x014a, B:51:0x0150, B:53:0x015f, B:57:0x016f, B:59:0x0173, B:61:0x017d, B:63:0x0185, B:65:0x018b, B:67:0x018f, B:45:0x00fb), top: B:127:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0150 A[Catch: all -> 0x0285, TryCatch #2 {all -> 0x0285, blocks: (B:26:0x00b6, B:31:0x00cb, B:46:0x0132, B:48:0x013d, B:49:0x014a, B:51:0x0150, B:53:0x015f, B:57:0x016f, B:59:0x0173, B:61:0x017d, B:63:0x0185, B:65:0x018b, B:67:0x018f, B:45:0x00fb), top: B:127:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0173 A[Catch: all -> 0x0285, TryCatch #2 {all -> 0x0285, blocks: (B:26:0x00b6, B:31:0x00cb, B:46:0x0132, B:48:0x013d, B:49:0x014a, B:51:0x0150, B:53:0x015f, B:57:0x016f, B:59:0x0173, B:61:0x017d, B:63:0x0185, B:65:0x018b, B:67:0x018f, B:45:0x00fb), top: B:127:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2 A[Catch: all -> 0x0282, TryCatch #0 {all -> 0x0282, blocks: (B:71:0x019e, B:73:0x01a2, B:75:0x01a6), top: B:124:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6 A[Catch: all -> 0x0282, TRY_LEAVE, TryCatch #0 {all -> 0x0282, blocks: (B:71:0x019e, B:73:0x01a2, B:75:0x01a6), top: B:124:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0200 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x0205  */
    /* JADX WARN: Code duplicated, block: B:94:0x021e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0225 A[Catch: all -> 0x025b, TryCatch #3 {all -> 0x025b, blocks: (B:95:0x021f, B:97:0x0225, B:99:0x0231, B:101:0x0241, B:102:0x024f), top: B:129:0x021f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [w73] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r7v0, types: [w73] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11, types: [w73] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: g */
    public final Object m9326g(sm6 sm6Var, LinkedHashSet linkedHashSet, Set set, boolean z, pn1 pn1Var) throws Throwable {
        qm6 qm6Var;
        Set set2;
        LinkedHashSet linkedHashSet2;
        sm6 sm6Var2;
        boolean z2;
        vf5 vf5Var;
        ?? r7;
        Object obj;
        LinkedHashMap linkedHashMap;
        im6 im6Var;
        LinkedHashMap linkedHashMap2;
        sm6 sm6Var3;
        vf5 vf5Var2;
        kb6 kb6Var;
        z22 z22Var;
        sm6 sm6Var4;
        boolean z3;
        sm6 sm6Var5;
        LinkedHashSet linkedHashSet3;
        boolean z4;
        Set set3;
        Iterator it;
        Object next;
        Map.Entry entry;
        Map.Entry entry2;
        sk5 sk5Var;
        ?? r20;
        qq7 qq7Var;
        sm6 sm6Var6;
        ?? r21;
        Object nq7Var;
        if (pn1Var instanceof qm6) {
            qm6Var = (qm6) pn1Var;
            int i = qm6Var.f29002t;
            if ((i & Integer.MIN_VALUE) != 0) {
                qm6Var.f29002t = i - Integer.MIN_VALUE;
            } else {
                qm6Var = new qm6(this, pn1Var);
            }
        } else {
            qm6Var = new qm6(this, pn1Var);
        }
        qm6 qm6Var2 = qm6Var;
        Object objMo3488P = qm6Var2.f29000r;
        int i2 = qm6Var2.f29002t;
        ?? r8 = this.f30752d;
        y73 y73Var = this.f30754f;
        xf5 xf5Var = this.f30755g;
        sk5 sk5Var2 = sk5.f32500i;
        LinkedHashMap linkedHashMap3 = this.f30756h;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        boolean z5 = qm6Var2.f28999q;
                        vf5Var = (vf5) qm6Var2.f28997o;
                        Set set4 = qm6Var2.f28996n;
                        linkedHashSet2 = qm6Var2.f28995m;
                        sm6 sm6Var7 = qm6Var2.f28994l;
                        yy4.m12769w(objMo3488P);
                        z2 = z5;
                        sm6Var2 = sm6Var7;
                        set2 = set4;
                    } else if (i2 == 2) {
                        z4 = qm6Var2.f28999q;
                        im6 im6Var2 = (im6) qm6Var2.f28997o;
                        Set set5 = qm6Var2.f28996n;
                        LinkedHashSet linkedHashSet4 = qm6Var2.f28995m;
                        sm6Var5 = qm6Var2.f28994l;
                        try {
                            yy4.m12769w(objMo3488P);
                            ap1Var = ap1Var;
                            im6Var = im6Var2;
                            set3 = set5;
                            r20 = r8;
                            linkedHashSet3 = linkedHashSet4;
                            sk5Var2 = sk5Var2;
                            linkedHashMap2 = linkedHashMap3;
                            qq7Var = (qq7) objMo3488P;
                            if (qq7Var instanceof nq7) {
                                return qq7Var;
                            }
                            if (!(qq7Var instanceof pq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            qm6Var2.f28994l = sm6Var5;
                            qm6Var2.f28995m = linkedHashSet3;
                            qm6Var2.f28996n = set3;
                            qm6Var2.f28997o = im6Var;
                            qm6Var2.f28998p = xf5Var;
                            qm6Var2.f28999q = z4;
                            qm6Var2.f29002t = 3;
                            if (xf5Var.mo11012f(qm6Var2) == ap1Var) {
                                return ap1Var;
                            }
                            sm6Var6 = sm6Var5;
                            r21 = r20;
                        } catch (CancellationException unused) {
                            sk5Var = sk5Var2;
                            qo1 qo1Var = qm6Var2.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            return new nq7(sk5Var);
                        }
                    } else {
                        if (i2 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z4 = qm6Var2.f28999q;
                        xf5Var = qm6Var2.f28998p;
                        im6Var = (im6) qm6Var2.f28997o;
                        set3 = qm6Var2.f28996n;
                        linkedHashSet3 = qm6Var2.f28995m;
                        sm6Var6 = qm6Var2.f28994l;
                        yy4.m12769w(objMo3488P);
                        r21 = r8;
                        sk5Var2 = sk5Var2;
                        linkedHashMap2 = linkedHashMap3;
                    }
                    try {
                        if (linkedHashMap2.get(sm6Var6) == im6Var || !((Boolean) y73Var.mo37c(sm6Var6)).booleanValue() || im6Var.f14815b <= ((Number) r21.mo240b()).longValue()) {
                            nq7Var = new nq7(sk5Var2);
                        } else {
                            nq7Var = new pq7(m9327h(im6Var, m9320a(im6Var, linkedHashSet3, set3), z4));
                        }
                        return nq7Var;
                    } finally {
                        xf5Var.mo11013g(null);
                    }
                }
                yy4.m12769w(objMo3488P);
                qm6Var2.f28994l = sm6Var;
                qm6Var2.f28995m = linkedHashSet;
                qm6Var2.f28996n = set;
                qm6Var2.f28997o = xf5Var;
                qm6Var2.f28999q = z;
                qm6Var2.f29002t = 1;
                if (xf5Var.mo11012f(qm6Var2) == ap1Var) {
                    return ap1Var;
                }
                set2 = set;
                linkedHashSet2 = linkedHashSet;
                sm6Var2 = sm6Var;
                z2 = z;
                vf5Var = xf5Var;
                if (!((Boolean) y73Var.mo37c(sm6Var2)).booleanValue()) {
                    nq7 nq7Var2 = new nq7(sk5Var2);
                    vf5Var.mo11013g(null);
                    return nq7Var2;
                }
                long jLongValue = ((Number) r8.mo240b()).longValue();
                im6 im6Var3 = (im6) linkedHashMap3.remove(sm6Var2);
                try {
                    try {
                        if (im6Var3 != null) {
                            linkedHashMap = linkedHashMap3;
                            if (im6Var3.f14815b <= jLongValue) {
                                z22 z22Var2 = im6Var3.f14819f;
                                if (z22Var2 != null) {
                                    z22Var2.mo895i(null);
                                }
                            }
                            im6Var = im6Var3;
                            linkedHashMap2 = linkedHashMap;
                            linkedHashMap2.put(sm6Var2, im6Var);
                            if (linkedHashMap2.size() > 48) {
                                Set setEntrySet = linkedHashMap2.entrySet();
                                setEntrySet.getClass();
                                it = setEntrySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        sm6Var3 = sm6Var2;
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    entry2 = (Map.Entry) next;
                                    sm6Var3 = sm6Var2;
                                    if (entry2.getValue() == im6Var && ((im6) entry2.getValue()).f14819f == null) {
                                        break;
                                    }
                                    sm6Var2 = sm6Var3;
                                }
                                entry = (Map.Entry) next;
                                if (entry != null) {
                                    linkedHashMap2.remove(entry.getKey());
                                }
                            } else {
                                sm6Var3 = sm6Var2;
                            }
                            ArrayList arrayListM9320a = m9320a(im6Var, linkedHashSet2, set2);
                            if (!im6Var.f14818e && (!arrayListM9320a.isEmpty() || im6Var.f14814a == null)) {
                                pq7 pq7Var = new pq7(m9327h(im6Var, arrayListM9320a, z2));
                                vf5Var.mo11013g(null);
                                return pq7Var;
                            }
                            vf5Var2 = vf5Var;
                            kb6Var = im6Var.f14814a;
                            if (kb6Var != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            z22Var = im6Var.f14819f;
                            if (z22Var == null) {
                                sm6Var4 = sm6Var3;
                                z3 = z2;
                                z22 z22VarM2788l = e65.m2788l(this.f30749a, null, cp1.f4895j, new nm6(this, sm6Var4, im6Var, kb6Var, (nn1) null), 1);
                                im6Var.f14819f = z22VarM2788l;
                                z22VarM2788l.start();
                                z22Var = z22VarM2788l;
                            } else {
                                sm6Var4 = sm6Var3;
                                z3 = z2;
                            }
                            vf5Var2.mo11013g(null);
                            try {
                                qm6Var2.f28994l = sm6Var4;
                                qm6Var2.f28995m = linkedHashSet2;
                                qm6Var2.f28996n = set2;
                                qm6Var2.f28997o = im6Var;
                                qm6Var2.f28999q = z3;
                                qm6Var2.f29002t = 2;
                                objMo3488P = z22Var.mo3488P(qm6Var2);
                                if (objMo3488P != ap1Var) {
                                    return ap1Var;
                                }
                                sm6Var5 = sm6Var4;
                                linkedHashSet3 = linkedHashSet2;
                                z4 = z3;
                                set3 = set2;
                                r20 = r8;
                                qq7Var = (qq7) objMo3488P;
                                if (qq7Var instanceof nq7) {
                                    return qq7Var;
                                }
                                if (!(qq7Var instanceof pq7)) {
                                    fr2.m3615n();
                                    return null;
                                }
                                qm6Var2.f28994l = sm6Var5;
                                qm6Var2.f28995m = linkedHashSet3;
                                qm6Var2.f28996n = set3;
                                qm6Var2.f28997o = im6Var;
                                qm6Var2.f28998p = xf5Var;
                                qm6Var2.f28999q = z4;
                                qm6Var2.f29002t = 3;
                                if (xf5Var.mo11012f(qm6Var2) == ap1Var) {
                                    return ap1Var;
                                }
                                sm6Var6 = sm6Var5;
                                r21 = r20;
                                if (linkedHashMap2.get(sm6Var6) == im6Var) {
                                    nq7Var = new nq7(sk5Var2);
                                } else {
                                    nq7Var = new nq7(sk5Var2);
                                }
                                return nq7Var;
                            } catch (CancellationException unused2) {
                                sk5Var = sk5Var2;
                                qo1 qo1Var2 = qm6Var2.f27540j;
                                qo1Var2.getClass();
                                b04.m782t(qo1Var2);
                                return new nq7(sk5Var);
                            }
                        }
                        linkedHashMap = linkedHashMap3;
                        if (kb6Var != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        z22Var = im6Var.f14819f;
                        if (z22Var == null) {
                            sm6Var4 = sm6Var3;
                            z3 = z2;
                            z22 z22VarM2788l2 = e65.m2788l(this.f30749a, null, cp1.f4895j, new nm6(this, sm6Var4, im6Var, kb6Var, (nn1) null), 1);
                            im6Var.f14819f = z22VarM2788l2;
                            z22VarM2788l2.start();
                            z22Var = z22VarM2788l2;
                        } else {
                            sm6Var4 = sm6Var3;
                            z3 = z2;
                        }
                        vf5Var2.mo11013g(null);
                        qm6Var2.f28994l = sm6Var4;
                        qm6Var2.f28995m = linkedHashSet2;
                        qm6Var2.f28996n = set2;
                        qm6Var2.f28997o = im6Var;
                        qm6Var2.f28999q = z3;
                        qm6Var2.f29002t = 2;
                        objMo3488P = z22Var.mo3488P(qm6Var2);
                        if (objMo3488P != ap1Var) {
                            return ap1Var;
                        }
                        sm6Var5 = sm6Var4;
                        linkedHashSet3 = linkedHashSet2;
                        z4 = z3;
                        set3 = set2;
                        r20 = r8;
                        qq7Var = (qq7) objMo3488P;
                        if (qq7Var instanceof nq7) {
                            return qq7Var;
                        }
                        if (!(qq7Var instanceof pq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        qm6Var2.f28994l = sm6Var5;
                        qm6Var2.f28995m = linkedHashSet3;
                        qm6Var2.f28996n = set3;
                        qm6Var2.f28997o = im6Var;
                        qm6Var2.f28998p = xf5Var;
                        qm6Var2.f28999q = z4;
                        qm6Var2.f29002t = 3;
                        if (xf5Var.mo11012f(qm6Var2) == ap1Var) {
                            return ap1Var;
                        }
                        sm6Var6 = sm6Var5;
                        r21 = r20;
                        if (linkedHashMap2.get(sm6Var6) == im6Var) {
                            nq7Var = new nq7(sk5Var2);
                        } else {
                            nq7Var = new nq7(sk5Var2);
                        }
                        return nq7Var;
                    } catch (Throwable th) {
                        th = th;
                    }
                    kb6Var = im6Var.f14814a;
                } catch (Throwable th2) {
                    th = th2;
                    r8 = vf5Var2;
                }
                kb6 kb6Var2 = new kb6((String) this.f30751c.mo240b(), new rb6(sm6Var2.f32566a));
                long jLongValue2 = ((Number) r8.mo240b()).longValue();
                C0769up c0769up = re2.f30351j;
                im6Var3 = new im6(kb6Var2, re2.m9258d(C0823w5.m11359V(30, ve2.MINUTES)) + jLongValue2);
                im6Var = im6Var3;
                linkedHashMap2 = linkedHashMap;
                linkedHashMap2.put(sm6Var2, im6Var);
                if (linkedHashMap2.size() > 48) {
                    Set setEntrySet2 = linkedHashMap2.entrySet();
                    setEntrySet2.getClass();
                    it = setEntrySet2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            sm6Var3 = sm6Var2;
                            next = null;
                            break;
                        }
                        next = it.next();
                        entry2 = (Map.Entry) next;
                        sm6Var3 = sm6Var2;
                        if (entry2.getValue() == im6Var) {
                        }
                        sm6Var2 = sm6Var3;
                    }
                    entry = (Map.Entry) next;
                    if (entry != null) {
                        linkedHashMap2.remove(entry.getKey());
                    }
                } else {
                    sm6Var3 = sm6Var2;
                }
                ArrayList arrayListM9320a2 = m9320a(im6Var, linkedHashSet2, set2);
                if (!im6Var.f14818e) {
                }
                vf5Var2 = vf5Var;
            } catch (Throwable th3) {
                th = th3;
                r7 = vf5Var;
                obj = null;
            }
        } catch (Throwable th4) {
            th = th4;
            r8 = vf5Var;
        }
        obj = null;
        r7 = r8;
        r7.mo11013g(obj);
        throw th;
    }

    /* JADX INFO: renamed from: h */
    public final jm6 m9327h(im6 im6Var, ArrayList arrayList, boolean z) {
        if (!z || arrayList.isEmpty()) {
            return new jm6(arrayList, im6Var.f14814a != null);
        }
        List listM12074y0 = (List) this.f30753e.mo37c(arrayList);
        List listM12033M0 = xb1.m12033M0(listM12074y0, 4);
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12033M0, 10));
        Iterator it = listM12033M0.iterator();
        while (it.hasNext()) {
            arrayList2.add(((hm6) it.next()).f13012a.f15651a);
        }
        boolean zEquals = listM12074y0.size() > 4 ? xb1.m12046Y0(arrayList2).equals(xb1.m12046Y0(im6Var.f14817d)) : arrayList2.equals(im6Var.f14817d);
        if (listM12074y0.size() > 1 && zEquals) {
            listM12074y0 = xb1.m12074y0(xb1.m12053d0(listM12074y0, 1), xb1.m12058i0(listM12074y0));
        }
        List listM12033M1 = xb1.m12033M0(listM12074y0, 4);
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(listM12033M1, 10));
        Iterator it2 = listM12033M1.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((hm6) it2.next()).f13012a.f15651a);
        }
        im6Var.f14817d = arrayList3;
        return new jm6(listM12074y0, im6Var.f14814a != null);
    }

    /* JADX INFO: renamed from: i */
    public final void m9328i(im6 im6Var) {
        long j = im6Var.f14815b;
        long jLongValue = ((Number) this.f30752d.mo240b()).longValue();
        C0769up c0769up = re2.f30351j;
        im6Var.f14815b = Math.min(j, re2.m9258d(C0823w5.m11359V(5, ve2.MINUTES)) + jLongValue);
    }
}
