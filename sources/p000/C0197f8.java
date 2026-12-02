package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: f8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0197f8 {

    /* JADX INFO: renamed from: a */
    public final s58 f8951a;

    /* JADX INFO: renamed from: b */
    public final C0673s3 f8952b;

    /* JADX INFO: renamed from: c */
    public final kg8 f8953c;

    /* JADX INFO: renamed from: d */
    public final m83 f8954d;

    /* JADX INFO: renamed from: e */
    public final C0557p f8955e;

    /* JADX INFO: renamed from: f */
    public final C0234g8 f8956f;

    /* JADX INFO: renamed from: g */
    public final C0673s3 f8957g;

    /* JADX INFO: renamed from: h */
    public final w73 f8958h;

    /* JADX INFO: renamed from: i */
    public final xf5 f8959i = new xf5();

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f8960j = new LinkedHashMap();

    /* JADX INFO: renamed from: k */
    public final f11 f8961k = fy5.m3814c(-1, 6, null);

    /* JADX INFO: renamed from: l */
    public final mg8 f8962l = a25.m51e(0L);

    /* JADX INFO: renamed from: m */
    public xf8 f8963m;

    public C0197f8(s58 s58Var, C0673s3 c0673s3, kg8 kg8Var, m83 m83Var, C0557p c0557p, C0234g8 c0234g8, C0673s3 c0673s4, w73 w73Var) {
        this.f8951a = s58Var;
        this.f8952b = c0673s3;
        this.f8953c = kg8Var;
        this.f8954d = m83Var;
        this.f8955e = c0557p;
        this.f8956f = c0234g8;
        this.f8957g = c0673s4;
        this.f8958h = w73Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(5:37|95|38|39|(9:101|41|(3:44|45|42)|109|46|(1:48)(1:51)|91|52|(2:54|(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))))(5:64|99|65|66|(1:68)(1:110)))(4:51|91|52|(2:54|(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))))(5:64|99|65|66|(1:68)(1:110))))|107|76|77) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:62|99|65|66|(1:68)(1:110)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:34|97|35|(8:37|95|38|39|(9:101|41|(3:44|45|42)|109|46|(1:48)(1:51)|91|52|(2:54|(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))))(5:64|99|65|66|(1:68)(1:110)))(4:51|91|52|(2:54|(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))))(5:64|99|65|66|(1:68)(1:110)))|107|76|77)|56|81) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:101|41|(3:44|45|42)|109|46|(1:48)(1:51)|91|52|(2:54|(4:57|89|58|(2:60|61)(5:62|99|65|66|(1:68)(1:110))))(5:64|99|65|66|(1:68)(1:110))) */
    /* JADX WARN: Code duplicated, block: B:101:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5 A[Catch: all -> 0x0109, TRY_LEAVE, TryCatch #6 {all -> 0x0109, blocks: (B:41:0x00e1, B:42:0x00ef, B:44:0x00f5), top: B:101:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113 A[Catch: Exception -> 0x0190, CancellationException -> 0x01d5, TRY_LEAVE, TryCatch #1 {Exception -> 0x0190, blocks: (B:52:0x010e, B:54:0x0113), top: B:91:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133 A[Catch: Exception -> 0x0140, CancellationException -> 0x01d5, TRY_LEAVE, TryCatch #0 {Exception -> 0x0140, blocks: (B:58:0x012b, B:60:0x0133), top: B:89:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cf  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0140, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0189, code lost:
    
        r11 = r5;
        r5 = r2;
        r2 = r10;
        r3 = r12;
        r10 = r13;
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0190, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0191, code lost:
    
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019b, code lost:
    
        r11 = r4;
        r16 = r14;
        r10 = r2;
        r2 = r3;
        r3 = r5;
        r5 = r12;
        r12 = r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x017f -> B:69:0x0182). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3320a(java.lang.String r20, java.lang.String r21, p000.pn1 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0197f8.m3320a(java.lang.String, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (p000.ld0.m6768u(r15, r0, r13) == r14) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ae -> B:32:0x00b1). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3321b(p000.q56 r17, p000.o86 r18, long r19, p000.pn1 r21) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = r16
            r0 = r21
            boolean r2 = r0 instanceof p000.C0936z7
            if (r2 == 0) goto L17
            r2 = r0
            z7 r2 = (p000.C0936z7) r2
            int r3 = r2.f42976q
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f42976q = r3
            goto L1c
        L17:
            z7 r2 = new z7
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.f42974o
            int r3 = r2.f42976q
            r7 = 2
            r8 = 1
            r9 = 0
            if (r3 == 0) goto L42
            if (r3 == r8) goto L3e
            if (r3 != r7) goto L38
            long r3 = r2.f42973n
            o86 r5 = r2.f42972m
            q56 r6 = r2.f42971l
            p000.yy4.m12769w(r0)
            r13 = r2
            r11 = r3
            r10 = r5
            r4 = r6
            goto Lb1
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r9
        L3e:
            p000.yy4.m12769w(r0)
            return r0
        L42:
            p000.yy4.m12769w(r0)
            r4 = r17
            r10 = r18
            r11 = r19
            r13 = r2
        L4c:
            s3 r0 = r1.f8952b
            java.lang.Object r0 = r0.mo240b()
            java.lang.String r2 = r4.f28382a
            boolean r0 = p000.z14.m12812k(r0, r2)
            if (r0 == 0) goto Lb4
            xf8 r0 = r1.f8963m
            if (r0 == 0) goto Lb4
            boolean r0 = r0.mo892g()
            if (r0 != r8) goto Lb4
            mg8 r0 = r1.f8962l
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            ff1 r5 = r1.m3325f(r4, r10, r11)
            ap1 r14 = p000.ap1.f1423i
            if (r5 == 0) goto L87
            r13.f42971l = r9
            r13.f42972m = r9
            r13.f42973n = r11
            r13.f42976q = r8
            java.lang.Object r0 = r5.m866C(r13)
            if (r0 == r14) goto Lb0
            return r0
        L87:
            g8 r5 = r1.f8956f
            java.lang.String r6 = "ACTIVITY_WRITER_CAPACITY_REACHED"
            r5.mo37c(r6)
            y7 r5 = new y7
            r6 = 3
            r5.<init>(r6, r9, r8)
            fe r15 = new fe
            kg8 r6 = r1.f8953c
            r15.<init>(r6, r0, r5, r7)
            b5 r0 = new b5
            r5 = 0
            r6 = 2
            r0.<init>(r1, r2, r4, r5, r6)
            r13.f42971l = r4
            r13.f42972m = r10
            r13.f42973n = r11
            r13.f42976q = r7
            java.lang.Object r0 = p000.ld0.m6768u(r15, r0, r13)
            if (r0 != r14) goto Lb1
        Lb0:
            return r14
        Lb1:
            r1 = r16
            goto L4c
        Lb4:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0197f8.m3321b(q56, o86, long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0825w7 m3322c(InterfaceC0825w7 interfaceC0825w7) {
        LinkedHashMap linkedHashMap = this.f8960j;
        xf8 xf8Var = this.f8963m;
        if (xf8Var != null && xf8Var.mo892g() && z14.m12812k(this.f8952b.mo240b(), interfaceC0825w7.mo10093a())) {
            xf5 xf5Var = this.f8959i;
            if (xf5Var.m12124e()) {
                try {
                    InterfaceC0825w7 interfaceC0825w8 = (InterfaceC0825w7) linkedHashMap.get(interfaceC0825w7.getKey());
                    if (interfaceC0825w8 instanceof C0788v7) {
                        return interfaceC0825w8;
                    }
                    if (interfaceC0825w7.mo10094b() <= 262144 && (interfaceC0825w8 != null || linkedHashMap.size() < 32)) {
                        Collection collectionValues = linkedHashMap.values();
                        collectionValues.getClass();
                        Iterator it = collectionValues.iterator();
                        int iMo10094b = 0;
                        while (it.hasNext()) {
                            iMo10094b += ((InterfaceC0825w7) it.next()).mo10094b();
                        }
                        if ((iMo10094b - (interfaceC0825w8 != null ? interfaceC0825w8.mo10094b() : 0)) + interfaceC0825w7.mo10094b() <= 1048576) {
                            linkedHashMap.put(interfaceC0825w7.getKey(), interfaceC0825w7);
                            m3324e();
                            return interfaceC0825w7;
                        }
                    }
                    this.f8956f.mo37c("ACTIVITY_WRITER_CAPACITY_REACHED");
                    return null;
                } finally {
                    xf5Var.mo11013g(null);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: d */
    public final Object m3323d(InterfaceC0825w7 interfaceC0825w7, boolean z, pn1 pn1Var) {
        C0009a8 c0009a8;
        xf5 xf5Var;
        Object value;
        LinkedHashMap linkedHashMap = this.f8960j;
        if (pn1Var instanceof C0009a8) {
            c0009a8 = (C0009a8) pn1Var;
            int i = c0009a8.f330q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0009a8.f330q = i - Integer.MIN_VALUE;
            } else {
                c0009a8 = new C0009a8(this, pn1Var);
            }
        } else {
            c0009a8 = new C0009a8(this, pn1Var);
        }
        Object obj = c0009a8.f328o;
        int i2 = c0009a8.f330q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            c0009a8.f325l = interfaceC0825w7;
            xf5Var = this.f8959i;
            c0009a8.f326m = xf5Var;
            c0009a8.f327n = z;
            c0009a8.f330q = 1;
            Object objMo11012f = xf5Var.mo11012f(c0009a8);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = c0009a8.f327n;
            xf5 xf5Var2 = c0009a8.f326m;
            InterfaceC0825w7 interfaceC0825w8 = c0009a8.f325l;
            yy4.m12769w(obj);
            xf5Var = xf5Var2;
            interfaceC0825w7 = interfaceC0825w8;
        }
        try {
            if (linkedHashMap.get(interfaceC0825w7.getKey()) == interfaceC0825w7) {
                linkedHashMap.remove(interfaceC0825w7.getKey());
            }
            if (interfaceC0825w7 instanceof C0788v7) {
                ((C0788v7) interfaceC0825w7).f36675c.m889d0(Boolean.valueOf(z));
            }
            mg8 mg8Var = this.f8962l;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, new Long(((Number) value).longValue() + 1)));
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3324e() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f8962l;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
        this.f8961k.mo3253d(dc9.f5870a);
    }

    /* JADX INFO: renamed from: f */
    public final ff1 m3325f(q56 q56Var, o86 o86Var, long j) {
        o86Var.getClass();
        InterfaceC0825w7 interfaceC0825w7M3322c = m3322c(new C0788v7(q56Var, AbstractC0454m7.m7108c(q56Var, o86Var, j)));
        C0788v7 c0788v7 = interfaceC0825w7M3322c instanceof C0788v7 ? (C0788v7) interfaceC0825w7M3322c : null;
        if (c0788v7 != null) {
            return c0788v7.f36675c;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Object m3326g(String str, long j, pn1 pn1Var) {
        Object objM5370t = iz1.m5370t(new C0160e8(this, j, str, null), pn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }
}
