package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17415m = 3;

    /* JADX INFO: renamed from: n */
    public byte f17416n;

    /* JADX INFO: renamed from: o */
    public Object f17417o;

    /* JADX INFO: renamed from: p */
    public long f17418p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f17419q;

    /* JADX INFO: renamed from: r */
    public Object f17420r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f17421s;

    /* JADX INFO: renamed from: t */
    public Object f17422t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f17423u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f17424v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(u67 u67Var, q67 q67Var, yp0 yp0Var, long j, long j2, t07 t07Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17421s = u67Var;
        this.f17422t = q67Var;
        this.f17423u = yp0Var;
        this.f17418p = j;
        this.f17419q = j2;
        this.f17424v = t07Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17415m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((k86) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f17415m;
        Object obj2 = this.f17424v;
        Object obj3 = this.f17423u;
        Object obj4 = this.f17421s;
        switch (b) {
            case 0:
                return new k86((l86) obj4, (String) this.f17422t, (String) obj3, this.f17419q, (String) obj2, nn1Var);
            case 1:
                k86 k86Var = new k86((u67) obj4, (q67) this.f17422t, (yp0) obj3, this.f17418p, this.f17419q, (t07) obj2, nn1Var);
                k86Var.f17417o = obj;
                return k86Var;
            case 2:
                return new k86((ig9) obj4, (km2) obj2, (String) obj3, this.f17419q, nn1Var);
            default:
                return new k86((ig9) obj4, (String) obj3, (String) obj2, this.f17419q, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0339  */
    /* JADX WARN: Code duplicated, block: B:131:0x033d  */
    /* JADX WARN: Code duplicated, block: B:132:0x033f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0343  */
    /* JADX WARN: Code duplicated, block: B:135:0x0355  */
    /* JADX WARN: Code duplicated, block: B:137:0x0359  */
    /* JADX WARN: Code duplicated, block: B:140:0x0375  */
    /* JADX WARN: Code duplicated, block: B:185:0x0468 A[Catch: Exception -> 0x050c, CancellationException -> 0x062d, all -> 0x0645, TRY_LEAVE, TryCatch #2 {Exception -> 0x050c, blocks: (B:183:0x0464, B:185:0x0468, B:180:0x045c), top: B:273:0x045c }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0474 A[Catch: CancellationException -> 0x062d, Exception -> 0x0635, all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:234:0x058f, B:236:0x059d, B:238:0x05a1, B:240:0x05a7, B:242:0x05b1, B:244:0x05bb, B:246:0x05cd, B:264:0x0644, B:183:0x0464, B:185:0x0468, B:187:0x046c, B:189:0x0474, B:210:0x0508, B:213:0x0515, B:215:0x0525, B:217:0x052f, B:219:0x0536, B:221:0x0544, B:223:0x054e, B:230:0x0578, B:191:0x0490, B:193:0x0496, B:198:0x04a0, B:201:0x04a6, B:204:0x04db, B:207:0x04e1, B:209:0x04f8, B:206:0x04df, B:200:0x04a4, B:195:0x049a, B:180:0x045c), top: B:275:0x03bb }] */
    /* JADX WARN: Code duplicated, block: B:190:0x048e  */
    /* JADX WARN: Code duplicated, block: B:195:0x049a A[Catch: CancellationException -> 0x062d, Exception -> 0x0635, all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:234:0x058f, B:236:0x059d, B:238:0x05a1, B:240:0x05a7, B:242:0x05b1, B:244:0x05bb, B:246:0x05cd, B:264:0x0644, B:183:0x0464, B:185:0x0468, B:187:0x046c, B:189:0x0474, B:210:0x0508, B:213:0x0515, B:215:0x0525, B:217:0x052f, B:219:0x0536, B:221:0x0544, B:223:0x054e, B:230:0x0578, B:191:0x0490, B:193:0x0496, B:198:0x04a0, B:201:0x04a6, B:204:0x04db, B:207:0x04e1, B:209:0x04f8, B:206:0x04df, B:200:0x04a4, B:195:0x049a, B:180:0x045c), top: B:275:0x03bb }] */
    /* JADX WARN: Code duplicated, block: B:200:0x04a4 A[Catch: CancellationException -> 0x062d, Exception -> 0x0635, all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:234:0x058f, B:236:0x059d, B:238:0x05a1, B:240:0x05a7, B:242:0x05b1, B:244:0x05bb, B:246:0x05cd, B:264:0x0644, B:183:0x0464, B:185:0x0468, B:187:0x046c, B:189:0x0474, B:210:0x0508, B:213:0x0515, B:215:0x0525, B:217:0x052f, B:219:0x0536, B:221:0x0544, B:223:0x054e, B:230:0x0578, B:191:0x0490, B:193:0x0496, B:198:0x04a0, B:201:0x04a6, B:204:0x04db, B:207:0x04e1, B:209:0x04f8, B:206:0x04df, B:200:0x04a4, B:195:0x049a, B:180:0x045c), top: B:275:0x03bb }] */
    /* JADX WARN: Code duplicated, block: B:203:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:206:0x04df A[Catch: CancellationException -> 0x062d, Exception -> 0x0635, all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:234:0x058f, B:236:0x059d, B:238:0x05a1, B:240:0x05a7, B:242:0x05b1, B:244:0x05bb, B:246:0x05cd, B:264:0x0644, B:183:0x0464, B:185:0x0468, B:187:0x046c, B:189:0x0474, B:210:0x0508, B:213:0x0515, B:215:0x0525, B:217:0x052f, B:219:0x0536, B:221:0x0544, B:223:0x054e, B:230:0x0578, B:191:0x0490, B:193:0x0496, B:198:0x04a0, B:201:0x04a6, B:204:0x04db, B:207:0x04e1, B:209:0x04f8, B:206:0x04df, B:200:0x04a4, B:195:0x049a, B:180:0x045c), top: B:275:0x03bb }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:215:0x0525 A[Catch: CancellationException -> 0x062d, Exception -> 0x0635, all -> 0x0645, TryCatch #3 {all -> 0x0645, blocks: (B:234:0x058f, B:236:0x059d, B:238:0x05a1, B:240:0x05a7, B:242:0x05b1, B:244:0x05bb, B:246:0x05cd, B:264:0x0644, B:183:0x0464, B:185:0x0468, B:187:0x046c, B:189:0x0474, B:210:0x0508, B:213:0x0515, B:215:0x0525, B:217:0x052f, B:219:0x0536, B:221:0x0544, B:223:0x054e, B:230:0x0578, B:191:0x0490, B:193:0x0496, B:198:0x04a0, B:201:0x04a6, B:204:0x04db, B:207:0x04e1, B:209:0x04f8, B:206:0x04df, B:200:0x04a4, B:195:0x049a, B:180:0x045c), top: B:275:0x03bb }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[Catch: all -> 0x00ce, TryCatch #7 {all -> 0x00ce, blocks: (B:21:0x007d, B:23:0x0083, B:24:0x0089, B:26:0x0094, B:28:0x0098, B:29:0x00ac, B:31:0x00c4), top: B:278:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0089 A[Catch: all -> 0x00ce, TryCatch #7 {all -> 0x00ce, blocks: (B:21:0x007d, B:23:0x0083, B:24:0x0089, B:26:0x0094, B:28:0x0098, B:29:0x00ac, B:31:0x00c4), top: B:278:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:250:0x061d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0628 A[PHI: r1 r18
  0x0628: PHI (r1v6 l86) = (r1v7 l86), (r1v19 l86), (r1v22 l86) binds: [B:259:0x063e, B:251:0x0626, B:248:0x061a] A[DONT_GENERATE, DONT_INLINE]
  0x0628: PHI (r18v2 dc9) = (r18v4 dc9), (r18v9 dc9), (r18v15 dc9) binds: [B:259:0x063e, B:251:0x0626, B:248:0x061a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:268:0x0651  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 A[Catch: all -> 0x00ce, TryCatch #7 {all -> 0x00ce, blocks: (B:21:0x007d, B:23:0x0083, B:24:0x0089, B:26:0x0094, B:28:0x0098, B:29:0x00ac, B:31:0x00c4), top: B:278:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:283:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0189 A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #1 {all -> 0x0193, blocks: (B:55:0x014e, B:57:0x015a, B:59:0x0164, B:60:0x016b, B:62:0x0183, B:63:0x0189), top: B:272:0x014e }] */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02ed, code lost:
    
        if (r0 != r14) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x030e, code lost:
    
        if (r1 == r14) goto L119;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k86.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(l86 l86Var, String str, String str2, long j, String str3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17421s = l86Var;
        this.f17422t = str;
        this.f17423u = str2;
        this.f17419q = j;
        this.f17424v = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(ig9 ig9Var, km2 km2Var, String str, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17421s = ig9Var;
        this.f17424v = km2Var;
        this.f17423u = str;
        this.f17419q = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(ig9 ig9Var, String str, String str2, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17421s = ig9Var;
        this.f17423u = str;
        this.f17424v = str2;
        this.f17419q = j;
    }
}
