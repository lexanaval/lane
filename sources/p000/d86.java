package p000;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5658m = 0;

    /* JADX INFO: renamed from: n */
    public byte f5659n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f5660o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f5661p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f5662q;

    /* JADX INFO: renamed from: r */
    public Serializable f5663r;

    /* JADX INFO: renamed from: s */
    public Object f5664s;

    /* JADX INFO: renamed from: t */
    public Object f5665t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f5666u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f5667v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d86(wo6 wo6Var, String str, ck7 ck7Var, jk4 jk4Var, String str2, long j, C0561p3 c0561p3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5664s = wo6Var;
        this.f5660o = str;
        this.f5665t = ck7Var;
        this.f5666u = jk4Var;
        this.f5661p = str2;
        this.f5662q = j;
        this.f5667v = c0561p3;
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m2276A(l86 l86Var, long j, g96 g96Var, String str, String str2) {
        return l86Var.f19352a0 == j && z14.m12812k(l86Var.f19366h0, g96Var) && z14.m12812k(l86Var.f19355c.getValue(), str) && z14.m12812k(l86Var.f19359e.m10105h(), str2);
    }

    /* JADX INFO: renamed from: y */
    public static final void m2277y(l86 l86Var) {
        l86Var.f19368i0 = new yy8(vb5.m10982b());
        if (l86Var.f19384q0) {
            l86Var.f19327N0 = false;
            mg8 mg8Var = l86Var.f19397x;
            sa6 sa6VarM9707a = sa6.m9707a((sa6) l86Var.f19399y.f32186i.getValue(), null, 0, null, false, false, 0L, 0L, jd4.m5641b(mc4.f21905u2, new Object[0]), null, false, null, null, null, null, null, null, null, null, null, null, false, 2097007);
            mg8Var.getClass();
            mg8Var.m7181m(null, sa6VarM9707a);
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5658m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((d86) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5658m;
        Object obj2 = this.f5667v;
        Object obj3 = this.f5666u;
        switch (b) {
            case 0:
                return new d86((g96) obj3, (l86) obj2, this.f5662q, this.f5660o, this.f5661p, nn1Var);
            default:
                return new d86((wo6) this.f5664s, this.f5660o, (ck7) this.f5665t, (jk4) obj3, this.f5661p, this.f5662q, (C0561p3) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0202  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:187:0x0310  */
    /* JADX WARN: Code duplicated, block: B:190:0x031a A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TRY_ENTER, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:192:0x031e A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0322  */
    /* JADX WARN: Code duplicated, block: B:195:0x0325 A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:196:0x032a  */
    /* JADX WARN: Code duplicated, block: B:198:0x032d A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0335 A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0340 A[Catch: Exception -> 0x03be, CancellationException -> 0x03c2, all -> 0x0504, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:217:0x038a A[PHI: r4 r25
  0x038a: PHI (r4v19 l86) = (r4v15 l86), (r4v21 l86) binds: [B:188:0x0316, B:216:0x0388] A[DONT_GENERATE, DONT_INLINE]
  0x038a: PHI (r25v10 dc9) = (r25v7 dc9), (r25v11 dc9) binds: [B:188:0x0316, B:216:0x0388] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:233:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:236:0x03d3 A[Catch: all -> 0x0410, Exception -> 0x0429, CancellationException -> 0x0500, TRY_ENTER, TRY_LEAVE, TryCatch #28 {Exception -> 0x0429, blocks: (B:179:0x02d9, B:234:0x03cd, B:236:0x03d3, B:240:0x03e5, B:244:0x03ed, B:246:0x0405, B:248:0x040a), top: B:332:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e5 A[Catch: Exception -> 0x0429, CancellationException -> 0x0492, all -> 0x0497, TRY_ENTER, TryCatch #28 {Exception -> 0x0429, blocks: (B:179:0x02d9, B:234:0x03cd, B:236:0x03d3, B:240:0x03e5, B:244:0x03ed, B:246:0x0405, B:248:0x040a), top: B:332:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:243:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:246:0x0405 A[Catch: all -> 0x0410, Exception -> 0x0429, CancellationException -> 0x0500, TRY_ENTER, TryCatch #28 {Exception -> 0x0429, blocks: (B:179:0x02d9, B:234:0x03cd, B:236:0x03d3, B:240:0x03e5, B:244:0x03ed, B:246:0x0405, B:248:0x040a), top: B:332:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x040a A[Catch: all -> 0x0410, Exception -> 0x0429, CancellationException -> 0x0500, TRY_LEAVE, TryCatch #28 {Exception -> 0x0429, blocks: (B:179:0x02d9, B:234:0x03cd, B:236:0x03d3, B:240:0x03e5, B:244:0x03ed, B:246:0x0405, B:248:0x040a), top: B:332:0x02d9 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0414  */
    /* JADX WARN: Code duplicated, block: B:257:0x041d A[Catch: all -> 0x0423, Exception -> 0x0427, CancellationException -> 0x042d, TRY_LEAVE, TryCatch #44 {CancellationException -> 0x042d, Exception -> 0x0427, all -> 0x0423, blocks: (B:255:0x0419, B:257:0x041d), top: B:346:0x0419 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x043e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0443  */
    /* JADX WARN: Code duplicated, block: B:292:0x04b7 A[Catch: all -> 0x0504, TRY_ENTER, TRY_LEAVE, TryCatch #48 {all -> 0x0504, blocks: (B:210:0x0365, B:219:0x0391, B:221:0x039d, B:190:0x031a, B:192:0x031e, B:195:0x0325, B:198:0x032d, B:200:0x0335, B:202:0x0340, B:204:0x034c, B:206:0x0350, B:309:0x0503, B:292:0x04b7), top: B:333:0x028d }] */
    /* JADX WARN: Code duplicated, block: B:295:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:313:0x0510  */
    /* JADX WARN: Code duplicated, block: B:315:0x0515  */
    /* JADX WARN: Code duplicated, block: B:346:0x0419 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x0363 -> B:341:0x0365). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        l86 l86Var;
        dc9 dc9Var;
        xf8 xf8Var;
        boolean zM2276A;
        l86 l86Var2;
        xf8 xf8Var2;
        zo1 zo1Var;
        C0572pe c0572pe;
        ArrayList arrayList;
        g96 g96Var;
        boolean z;
        boolean z2;
        int size;
        boolean z3;
        xf8 xf8Var3;
        xf8 xf8Var4;
        g96 g96Var2;
        l86 l86Var3;
        Object objM8457b;
        qq7 qq7Var;
        ArrayList arrayList2;
        boolean zM2276A2;
        l86 l86Var4;
        pq7 pq7Var;
        h96 h96Var;
        g96 g96Var3;
        ArrayList arrayList3;
        nq7 nq7Var;
        Object nq7Var2;
        C0561p3 c0561p3;
        wo6 wo6Var;
        wo6 wo6Var2;
        Object objM6409a;
        Object objM6409a2;
        Object objM6409a3;
        Object objM6409a4;
        Object objM6409a5;
        Object objM6409a6;
        String str;
        xs7 xs7Var;
        d86 d86Var;
        String str2;
        Object objM6409a7;
        Object objM6409a8;
        byte b = this.f5658m;
        dc9 dc9Var2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        String str3 = this.f5660o;
        String str4 = this.f5661p;
        long j = this.f5662q;
        Object obj2 = this.f5667v;
        l86 l86Var5 = this.f5666u;
        switch (b) {
            case 0:
                g96 g96Var4 = (g96) l86Var5;
                ko3 ko3Var = ko3.f18367w;
                l86 l86Var6 = (l86) obj2;
                se7 se7Var = l86Var6.f19399y;
                C0715t8 c0715t8 = l86Var6.f19359e;
                kg8 kg8Var = l86Var6.f19355c;
                byte b2 = this.f5659n;
                boolean z4 = false;
                qo1 qo1Var = this.f27540j;
                try {
                    try {
                        try {
                            try {
                                if (b2 == 0) {
                                    yy4.m12769w(obj);
                                    try {
                                        try {
                                            arrayList = new ArrayList();
                                            g96Var = g96Var4;
                                            if (g96Var == null) {
                                                dc9Var = dc9Var2;
                                                z = false;
                                                if (!z14.m12812k(g96Var, g96Var4)) {
                                                    l86Var6.f19366h0 = g96Var;
                                                    if (g96Var != null) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    l86Var6.f19364g0 = z2;
                                                    l86Var6.f19368i0 = null;
                                                    size = l86Var6.f19354b0.size();
                                                    l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                    if (l86Var6.f19354b0.size() == size) {
                                                        l86Var6.m6646m0();
                                                    }
                                                    if (z) {
                                                        m2277y(l86Var6);
                                                        z3 = false;
                                                    } else {
                                                        z3 = true;
                                                    }
                                                    if (l86Var6.f19384q0) {
                                                        if (!l86Var6.f19364g0) {
                                                            l86Var6.m6626c(l86Var6.f19386r0);
                                                        }
                                                    }
                                                    xf8Var3 = l86Var6.f19348Y;
                                                    qo1Var.getClass();
                                                    if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                        l86Var6.f19348Y = null;
                                                        if (z3) {
                                                            zo1Var = l86Var6.f19357d;
                                                            c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                            e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    m2277y(l86Var6);
                                                    xf8Var4 = l86Var6.f19348Y;
                                                    qo1Var.getClass();
                                                    if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                        l86Var6.f19348Y = null;
                                                    }
                                                }
                                                return dc9Var;
                                            }
                                            dc9Var = dc9Var2;
                                            pn7 pn7Var = l86Var6.f19369j;
                                            this.f5663r = arrayList;
                                            this.f5664s = g96Var;
                                            this.f5665t = g96Var;
                                            l86Var3 = l86Var6;
                                            this.f5659n = (byte) 1;
                                            objM8457b = pn7Var.m8457b(g96Var, this);
                                            if (objM8457b != ap1Var) {
                                                g96Var2 = g96Var;
                                                qq7Var = (qq7) objM8457b;
                                                qo1Var.getClass();
                                                b04.m782t(qo1Var);
                                                arrayList2 = arrayList;
                                                zM2276A2 = m2276A(l86Var3, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                l86Var4 = l86Var3;
                                                if (zM2276A2) {
                                                    if (qq7Var instanceof pq7) {
                                                        pq7Var = (pq7) qq7Var;
                                                    } else {
                                                        pq7Var = null;
                                                    }
                                                    if (pq7Var != null) {
                                                        h96Var = (h96) pq7Var.f27693a;
                                                    } else {
                                                        h96Var = null;
                                                    }
                                                    if (h96Var != null) {
                                                        g96Var3 = h96Var.f12405b;
                                                        if (l86.m6601a(g96Var, g96Var3)) {
                                                            xb1.m12045Y(arrayList2, h96Var.f12404a);
                                                            if (!(g96Var3 instanceof f96)) {
                                                            }
                                                            arrayList = arrayList2;
                                                            l86Var6 = l86Var4;
                                                            g96Var = g96Var3;
                                                            z = false;
                                                        }
                                                        if (!z14.m12812k(g96Var, g96Var4)) {
                                                            m2277y(l86Var6);
                                                            xf8Var4 = l86Var6.f19348Y;
                                                            qo1Var.getClass();
                                                            if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                                l86Var6.f19348Y = null;
                                                            }
                                                        } else {
                                                            l86Var6.f19366h0 = g96Var;
                                                            if (g96Var != null) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            l86Var6.f19364g0 = z2;
                                                            l86Var6.f19368i0 = null;
                                                            size = l86Var6.f19354b0.size();
                                                            l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                            if (l86Var6.f19354b0.size() == size) {
                                                                l86Var6.m6646m0();
                                                            }
                                                            if (z) {
                                                                m2277y(l86Var6);
                                                                z3 = false;
                                                            } else {
                                                                z3 = true;
                                                            }
                                                            if (l86Var6.f19384q0) {
                                                                if (!l86Var6.f19364g0) {
                                                                    l86Var6.m6626c(l86Var6.f19386r0);
                                                                }
                                                            }
                                                            xf8Var3 = l86Var6.f19348Y;
                                                            qo1Var.getClass();
                                                            if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                                l86Var6.f19348Y = null;
                                                                if (z3) {
                                                                    zo1Var = l86Var6.f19357d;
                                                                    c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                    e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList = arrayList2;
                                                    l86Var6 = l86Var4;
                                                    g96Var = g96Var2;
                                                    z = true;
                                                    if (!z14.m12812k(g96Var, g96Var4)) {
                                                        m2277y(l86Var6);
                                                        xf8Var4 = l86Var6.f19348Y;
                                                        qo1Var.getClass();
                                                        if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                            l86Var6.f19348Y = null;
                                                        }
                                                    } else {
                                                        l86Var6.f19366h0 = g96Var;
                                                        if (g96Var != null) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        l86Var6.f19364g0 = z2;
                                                        l86Var6.f19368i0 = null;
                                                        size = l86Var6.f19354b0.size();
                                                        l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                        if (l86Var6.f19354b0.size() == size) {
                                                            l86Var6.m6646m0();
                                                        }
                                                        if (z) {
                                                            m2277y(l86Var6);
                                                            z3 = false;
                                                        } else {
                                                            z3 = true;
                                                        }
                                                        if (l86Var6.f19384q0) {
                                                            if (!l86Var6.f19364g0) {
                                                                l86Var6.m6626c(l86Var6.f19386r0);
                                                            }
                                                        }
                                                        xf8Var3 = l86Var6.f19348Y;
                                                        qo1Var.getClass();
                                                        if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                            l86Var6.f19348Y = null;
                                                            if (z3) {
                                                                zo1Var = l86Var6.f19357d;
                                                                c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else if (l86Var4.f19348Y == qo1Var.mo89O(ko3Var)) {
                                                    l86Var4.f19348Y = null;
                                                }
                                                return dc9Var;
                                            }
                                            return ap1Var;
                                        } catch (CancellationException e) {
                                            e = e;
                                            l86Var = l86Var6;
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        l86Var = l86Var6;
                                        l86Var5 = l86Var;
                                        xf8Var = l86Var5.f19348Y;
                                        qo1Var.getClass();
                                        if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                            l86Var5.f19348Y = null;
                                            if (z4) {
                                                e65.m2776G(l86Var5.f19357d, null, null, new C0572pe(l86Var5, this.f5662q, this.f5660o, this.f5661p, (nn1) null), 3);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (b2 == 1) {
                                                g96 g96Var5 = (g96) this.f5665t;
                                                g96 g96Var6 = (g96) this.f5664s;
                                                ArrayList arrayList4 = (ArrayList) this.f5663r;
                                                yy4.m12769w(obj);
                                                g96Var2 = g96Var6;
                                                dc9Var = dc9Var2;
                                                objM8457b = obj;
                                                arrayList = arrayList4;
                                                g96Var = g96Var5;
                                                l86Var3 = l86Var6;
                                                qq7Var = (qq7) objM8457b;
                                                qo1Var.getClass();
                                                b04.m782t(qo1Var);
                                                arrayList2 = arrayList;
                                                zM2276A2 = m2276A(l86Var3, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                l86Var4 = l86Var3;
                                                if (zM2276A2) {
                                                    if (qq7Var instanceof pq7) {
                                                        pq7Var = (pq7) qq7Var;
                                                    } else {
                                                        pq7Var = null;
                                                    }
                                                    if (pq7Var != null) {
                                                        h96Var = (h96) pq7Var.f27693a;
                                                    } else {
                                                        h96Var = null;
                                                    }
                                                    if (h96Var != null) {
                                                        g96Var3 = h96Var.f12405b;
                                                        if (l86.m6601a(g96Var, g96Var3)) {
                                                            xb1.m12045Y(arrayList2, h96Var.f12404a);
                                                            if (!(g96Var3 instanceof f96) && ((sa6) se7Var.f32186i.getValue()).f32016j && !l86Var4.f19384q0) {
                                                                this.f5663r = arrayList2;
                                                                this.f5664s = g96Var3;
                                                                this.f5665t = null;
                                                                this.f5659n = (byte) 2;
                                                                if (xo4.m12265E(this) != ap1Var) {
                                                                    arrayList3 = arrayList2;
                                                                }
                                                                return ap1Var;
                                                            }
                                                            arrayList = arrayList2;
                                                            l86Var6 = l86Var4;
                                                            g96Var = g96Var3;
                                                            z = false;
                                                        }
                                                        if (!z14.m12812k(g96Var, g96Var4)) {
                                                            m2277y(l86Var6);
                                                            xf8Var4 = l86Var6.f19348Y;
                                                            qo1Var.getClass();
                                                            if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                                l86Var6.f19348Y = null;
                                                            }
                                                        } else {
                                                            l86Var6.f19366h0 = g96Var;
                                                            if (g96Var != null) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            l86Var6.f19364g0 = z2;
                                                            l86Var6.f19368i0 = null;
                                                            size = l86Var6.f19354b0.size();
                                                            l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                            if (l86Var6.f19354b0.size() == size) {
                                                                l86Var6.m6646m0();
                                                            }
                                                            if (z) {
                                                                m2277y(l86Var6);
                                                                z3 = false;
                                                            } else {
                                                                z3 = true;
                                                            }
                                                            try {
                                                                if (l86Var6.f19384q0) {
                                                                    try {
                                                                        if (!l86Var6.f19364g0) {
                                                                            l86Var6.m6626c(l86Var6.f19386r0);
                                                                        }
                                                                    } catch (CancellationException e2) {
                                                                        e = e2;
                                                                        throw e;
                                                                    } catch (Exception unused) {
                                                                        z4 = z3;
                                                                        l86Var = l86Var6;
                                                                        zM2276A = m2276A(l86Var, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                                        l86Var2 = l86Var;
                                                                        if (zM2276A) {
                                                                            m2277y(l86Var2);
                                                                        }
                                                                        xf8Var2 = l86Var2.f19348Y;
                                                                        qo1Var.getClass();
                                                                        if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                                                                            l86Var2.f19348Y = null;
                                                                            if (z4) {
                                                                                zo1Var = l86Var2.f19357d;
                                                                                c0572pe = new C0572pe(l86Var2, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                                e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                            }
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        z4 = z3;
                                                                        l86Var5 = l86Var6;
                                                                        xf8Var = l86Var5.f19348Y;
                                                                        qo1Var.getClass();
                                                                        if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                                                            l86Var5.f19348Y = null;
                                                                            if (z4) {
                                                                                e65.m2776G(l86Var5.f19357d, null, null, new C0572pe(l86Var5, this.f5662q, this.f5660o, this.f5661p, (nn1) null), 3);
                                                                            }
                                                                        }
                                                                        throw th;
                                                                    }
                                                                }
                                                                xf8Var3 = l86Var6.f19348Y;
                                                                qo1Var.getClass();
                                                                if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                                    l86Var6.f19348Y = null;
                                                                    if (z3 && l86Var6.f19352a0 == j && z14.m12812k(kg8Var.getValue(), str3) && z14.m12812k(c0715t8.m10105h(), str4)) {
                                                                        zo1Var = l86Var6.f19357d;
                                                                        c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                        e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                    }
                                                                }
                                                            } catch (CancellationException e3) {
                                                                e = e3;
                                                                l86Var = l86Var6;
                                                                throw e;
                                                            } catch (Exception unused2) {
                                                                l86Var = l86Var6;
                                                                z4 = z3;
                                                                zM2276A = m2276A(l86Var, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                                l86Var2 = l86Var;
                                                                if (zM2276A) {
                                                                    m2277y(l86Var2);
                                                                }
                                                                xf8Var2 = l86Var2.f19348Y;
                                                                qo1Var.getClass();
                                                                if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                                                                    l86Var2.f19348Y = null;
                                                                    if (z4) {
                                                                        zo1Var = l86Var2.f19357d;
                                                                        c0572pe = new C0572pe(l86Var2, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                        e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                l86Var = l86Var6;
                                                                z4 = z3;
                                                                l86Var5 = l86Var;
                                                                xf8Var = l86Var5.f19348Y;
                                                                qo1Var.getClass();
                                                                if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                                                    l86Var5.f19348Y = null;
                                                                    if (z4) {
                                                                        e65.m2776G(l86Var5.f19357d, null, null, new C0572pe(l86Var5, this.f5662q, this.f5660o, this.f5661p, (nn1) null), 3);
                                                                    }
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                    arrayList = arrayList2;
                                                    l86Var6 = l86Var4;
                                                    g96Var = g96Var2;
                                                    z = true;
                                                    if (!z14.m12812k(g96Var, g96Var4)) {
                                                        m2277y(l86Var6);
                                                        xf8Var4 = l86Var6.f19348Y;
                                                        qo1Var.getClass();
                                                        if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                            l86Var6.f19348Y = null;
                                                        }
                                                    } else {
                                                        l86Var6.f19366h0 = g96Var;
                                                        if (g96Var != null) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        l86Var6.f19364g0 = z2;
                                                        l86Var6.f19368i0 = null;
                                                        size = l86Var6.f19354b0.size();
                                                        l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                        if (l86Var6.f19354b0.size() == size) {
                                                            l86Var6.m6646m0();
                                                        }
                                                        if (z) {
                                                            m2277y(l86Var6);
                                                            z3 = false;
                                                        } else {
                                                            z3 = true;
                                                        }
                                                        if (l86Var6.f19384q0) {
                                                            if (!l86Var6.f19364g0) {
                                                                l86Var6.m6626c(l86Var6.f19386r0);
                                                            }
                                                        }
                                                        xf8Var3 = l86Var6.f19348Y;
                                                        qo1Var.getClass();
                                                        if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                            l86Var6.f19348Y = null;
                                                            if (z3) {
                                                                zo1Var = l86Var6.f19357d;
                                                                c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                            }
                                                        }
                                                    }
                                                    break;
                                                } else if (l86Var4.f19348Y == qo1Var.mo89O(ko3Var)) {
                                                    l86Var4.f19348Y = null;
                                                }
                                                return dc9Var;
                                            }
                                            if (b2 != 2) {
                                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                                return null;
                                            }
                                            g96 g96Var7 = (g96) this.f5664s;
                                            ArrayList arrayList5 = (ArrayList) this.f5663r;
                                            yy4.m12769w(obj);
                                            arrayList3 = arrayList5;
                                            dc9Var = dc9Var2;
                                            g96Var3 = g96Var7;
                                            l86Var4 = l86Var6;
                                            l86Var = l86Var4;
                                            boolean zM2276A3 = m2276A(l86Var, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                            l86Var4 = l86Var;
                                            if (zM2276A3) {
                                                if (!((sa6) se7Var.f32186i.getValue()).f32016j || l86Var4.f19384q0) {
                                                    l86Var6 = l86Var4;
                                                    g96Var = g96Var3;
                                                    arrayList = arrayList3;
                                                } else {
                                                    l86Var6 = l86Var4;
                                                    g96Var = g96Var3;
                                                    arrayList = arrayList3;
                                                    dc9Var2 = dc9Var;
                                                    if (g96Var == null) {
                                                        try {
                                                            dc9Var = dc9Var2;
                                                            pn7 pn7Var2 = l86Var6.f19369j;
                                                            this.f5663r = arrayList;
                                                            this.f5664s = g96Var;
                                                            this.f5665t = g96Var;
                                                            l86Var3 = l86Var6;
                                                            this.f5659n = (byte) 1;
                                                            objM8457b = pn7Var2.m8457b(g96Var, this);
                                                            if (objM8457b != ap1Var) {
                                                                g96Var2 = g96Var;
                                                                qq7Var = (qq7) objM8457b;
                                                                qo1Var.getClass();
                                                                b04.m782t(qo1Var);
                                                                arrayList2 = arrayList;
                                                                zM2276A2 = m2276A(l86Var3, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                                l86Var4 = l86Var3;
                                                                if (zM2276A2) {
                                                                    if (qq7Var instanceof pq7) {
                                                                        pq7Var = (pq7) qq7Var;
                                                                    } else {
                                                                        pq7Var = null;
                                                                    }
                                                                    if (pq7Var != null) {
                                                                        h96Var = (h96) pq7Var.f27693a;
                                                                    } else {
                                                                        h96Var = null;
                                                                    }
                                                                    if (h96Var != null) {
                                                                        g96Var3 = h96Var.f12405b;
                                                                        if (l86.m6601a(g96Var, g96Var3)) {
                                                                            xb1.m12045Y(arrayList2, h96Var.f12404a);
                                                                            if (!(g96Var3 instanceof f96)) {
                                                                            }
                                                                            arrayList = arrayList2;
                                                                            l86Var6 = l86Var4;
                                                                            g96Var = g96Var3;
                                                                        }
                                                                        if (!z14.m12812k(g96Var, g96Var4)) {
                                                                            m2277y(l86Var6);
                                                                            xf8Var4 = l86Var6.f19348Y;
                                                                            qo1Var.getClass();
                                                                            if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                                                l86Var6.f19348Y = null;
                                                                            }
                                                                        } else {
                                                                            l86Var6.f19366h0 = g96Var;
                                                                            if (g96Var != null) {
                                                                                z2 = true;
                                                                            } else {
                                                                                z2 = false;
                                                                            }
                                                                            l86Var6.f19364g0 = z2;
                                                                            l86Var6.f19368i0 = null;
                                                                            size = l86Var6.f19354b0.size();
                                                                            l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                                            if (l86Var6.f19354b0.size() == size) {
                                                                                l86Var6.m6646m0();
                                                                            }
                                                                            if (z) {
                                                                                m2277y(l86Var6);
                                                                                z3 = false;
                                                                            } else {
                                                                                z3 = true;
                                                                            }
                                                                            if (l86Var6.f19384q0) {
                                                                                if (!l86Var6.f19364g0) {
                                                                                    l86Var6.m6626c(l86Var6.f19386r0);
                                                                                }
                                                                            }
                                                                            xf8Var3 = l86Var6.f19348Y;
                                                                            qo1Var.getClass();
                                                                            if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                                                l86Var6.f19348Y = null;
                                                                                if (z3) {
                                                                                    zo1Var = l86Var6.f19357d;
                                                                                    c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                                    e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    arrayList = arrayList2;
                                                                    l86Var6 = l86Var4;
                                                                    g96Var = g96Var2;
                                                                    z = true;
                                                                    if (!z14.m12812k(g96Var, g96Var4)) {
                                                                        m2277y(l86Var6);
                                                                        xf8Var4 = l86Var6.f19348Y;
                                                                        qo1Var.getClass();
                                                                        if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                                            l86Var6.f19348Y = null;
                                                                        }
                                                                    } else {
                                                                        l86Var6.f19366h0 = g96Var;
                                                                        if (g96Var != null) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        l86Var6.f19364g0 = z2;
                                                                        l86Var6.f19368i0 = null;
                                                                        size = l86Var6.f19354b0.size();
                                                                        l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                                        if (l86Var6.f19354b0.size() == size) {
                                                                            l86Var6.m6646m0();
                                                                        }
                                                                        if (z) {
                                                                            m2277y(l86Var6);
                                                                            z3 = false;
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                        if (l86Var6.f19384q0) {
                                                                            if (!l86Var6.f19364g0) {
                                                                                l86Var6.m6626c(l86Var6.f19386r0);
                                                                            }
                                                                        }
                                                                        xf8Var3 = l86Var6.f19348Y;
                                                                        qo1Var.getClass();
                                                                        if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                                            l86Var6.f19348Y = null;
                                                                            if (z3) {
                                                                                zo1Var = l86Var6.f19357d;
                                                                                c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                                e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (l86Var4.f19348Y == qo1Var.mo89O(ko3Var)) {
                                                                    l86Var4.f19348Y = null;
                                                                }
                                                                break;
                                                            }
                                                            return ap1Var;
                                                        } catch (Exception unused3) {
                                                            l86Var = l86Var6;
                                                            zM2276A = m2276A(l86Var, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                                            l86Var2 = l86Var;
                                                            if (zM2276A) {
                                                                m2277y(l86Var2);
                                                            }
                                                            xf8Var2 = l86Var2.f19348Y;
                                                            qo1Var.getClass();
                                                            if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                                                                l86Var2.f19348Y = null;
                                                                if (z4 && l86Var2.f19352a0 == j && z14.m12812k(kg8Var.getValue(), str3) && z14.m12812k(c0715t8.m10105h(), str4)) {
                                                                    zo1Var = l86Var2.f19357d;
                                                                    c0572pe = new C0572pe(l86Var2, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                                    e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                                }
                                                            }
                                                            return dc9Var;
                                                        }
                                                    }
                                                    dc9Var = dc9Var2;
                                                }
                                                z = false;
                                                if (!z14.m12812k(g96Var, g96Var4)) {
                                                    m2277y(l86Var6);
                                                    xf8Var4 = l86Var6.f19348Y;
                                                    qo1Var.getClass();
                                                    if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                                                        l86Var6.f19348Y = null;
                                                    }
                                                } else {
                                                    l86Var6.f19366h0 = g96Var;
                                                    if (g96Var != null) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    l86Var6.f19364g0 = z2;
                                                    l86Var6.f19368i0 = null;
                                                    size = l86Var6.f19354b0.size();
                                                    l86Var6.m6630e(j, arrayList, g96Var4 instanceof f96);
                                                    if (l86Var6.f19354b0.size() == size) {
                                                        l86Var6.m6646m0();
                                                    }
                                                    if (z) {
                                                        m2277y(l86Var6);
                                                        z3 = false;
                                                    } else {
                                                        z3 = true;
                                                    }
                                                    if (l86Var6.f19384q0) {
                                                        if (!l86Var6.f19364g0) {
                                                            l86Var6.m6626c(l86Var6.f19386r0);
                                                        }
                                                    }
                                                    xf8Var3 = l86Var6.f19348Y;
                                                    qo1Var.getClass();
                                                    if (xf8Var3 == qo1Var.mo89O(ko3Var)) {
                                                        l86Var6.f19348Y = null;
                                                        if (z3) {
                                                            zo1Var = l86Var6.f19357d;
                                                            c0572pe = new C0572pe(l86Var6, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                            e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                        }
                                                    }
                                                }
                                            } else {
                                                xf8 xf8Var5 = l86Var4.f19348Y;
                                                qo1Var.getClass();
                                                if (xf8Var5 == qo1Var.mo89O(ko3Var)) {
                                                    l86Var4.f19348Y = null;
                                                }
                                            }
                                        } catch (CancellationException e4) {
                                            e = e4;
                                            throw e;
                                        } catch (Exception unused4) {
                                            zM2276A = m2276A(l86Var, this.f5662q, (g96) l86Var5, this.f5660o, this.f5661p);
                                            l86Var2 = l86Var;
                                            if (zM2276A) {
                                                m2277y(l86Var2);
                                            }
                                            xf8Var2 = l86Var2.f19348Y;
                                            qo1Var.getClass();
                                            if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                                                l86Var2.f19348Y = null;
                                                if (z4) {
                                                    zo1Var = l86Var2.f19357d;
                                                    c0572pe = new C0572pe(l86Var2, this.f5662q, this.f5660o, this.f5661p, (nn1) null);
                                                    e65.m2776G(zo1Var, null, null, c0572pe, 3);
                                                }
                                            }
                                            return dc9Var;
                                        }
                                        break;
                                    } catch (CancellationException e5) {
                                        throw e5;
                                    } catch (Exception unused5) {
                                        l86Var = l86Var4;
                                    }
                                    return dc9Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    l86Var5 = l86Var;
                                    xf8Var = l86Var5.f19348Y;
                                    qo1Var.getClass();
                                    if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                        l86Var5.f19348Y = null;
                                        if (z4 && l86Var5.f19352a0 == j && z14.m12812k(kg8Var.getValue(), str3) && z14.m12812k(c0715t8.m10105h(), str4)) {
                                            e65.m2776G(l86Var5.f19357d, null, null, new C0572pe(l86Var5, this.f5662q, this.f5660o, this.f5661p, (nn1) null), 3);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            xf8Var = l86Var5.f19348Y;
                            qo1Var.getClass();
                            if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                l86Var5.f19348Y = null;
                                if (z4) {
                                    e65.m2776G(l86Var5.f19357d, null, null, new C0572pe(l86Var5, this.f5662q, this.f5660o, this.f5661p, (nn1) null), 3);
                                }
                            }
                            throw th;
                        }
                    } catch (CancellationException e6) {
                        e = e6;
                    }
                } catch (Exception unused6) {
                    l86Var = l86Var6;
                    dc9Var = dc9Var2;
                }
                break;
            default:
                C0561p3 c0561p4 = (C0561p3) obj2;
                wo6 wo6Var3 = (wo6) this.f5664s;
                ig9 ig9Var = wo6Var3.f39055c;
                try {
                    try {
                        try {
                            try {
                                switch (this.f5659n) {
                                    case 0:
                                        yy4.m12769w(obj);
                                        wo6Var3.m11658o(str3);
                                        xb1.m12075z0(wo6Var3.f39070r.keySet(), new li4(str3, (byte) 22));
                                        wo6Var3.f39064l.remove(str3);
                                        wo6Var3.f39065m.remove(str3);
                                        wo6Var3.f39066n.remove(str3);
                                        wo6Var3.f39071s = null;
                                        jk4 jk4Var = (jk4) l86Var5;
                                        ((ck7) this.f5665t).f4584i = jk4Var;
                                        String str5 = this.f5661p;
                                        c0561p3 = c0561p4;
                                        long j2 = this.f5662q;
                                        try {
                                            this.f5659n = (byte) 1;
                                            wo6Var2 = wo6Var3;
                                            try {
                                                if (ig9Var.f14560j.m7627s(jk4Var, false, str5, j2, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            } catch (kd0 e7) {
                                                e = e7;
                                                e.f17620i.getClass();
                                            } catch (IOException | Exception unused7) {
                                            } catch (m48 e8) {
                                                e = e8;
                                                e.getMessage();
                                            } catch (m58 e9) {
                                                e = e9;
                                                this.f5659n = (byte) 3;
                                                objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a2 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a2).getClass();
                                            } catch (qa1 e10) {
                                                e = e10;
                                                this.f5659n = (byte) 2;
                                                objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a).getClass();
                                            }
                                        } catch (kd0 e11) {
                                            e = e11;
                                            wo6Var2 = wo6Var3;
                                        } catch (IOException | Exception unused8) {
                                            wo6Var2 = wo6Var3;
                                        } catch (m48 e12) {
                                            e = e12;
                                            wo6Var2 = wo6Var3;
                                        } catch (m58 e13) {
                                            e = e13;
                                            wo6Var2 = wo6Var3;
                                        } catch (qa1 e14) {
                                            e = e14;
                                            wo6Var2 = wo6Var3;
                                        }
                                        wo6Var = wo6Var2;
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            try {
                                                this.f5659n = (byte) 4;
                                                if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            } catch (kd0 e15) {
                                                e = e15;
                                                e.f17620i.getClass();
                                            } catch (IOException | Exception unused9) {
                                            } catch (m48 e16) {
                                                e = e16;
                                                e.getMessage();
                                            } catch (m58 e17) {
                                                e = e17;
                                                this.f5659n = (byte) 6;
                                                objM6409a4 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a4 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a4).getClass();
                                            } catch (qa1 e18) {
                                                e = e18;
                                                this.f5659n = (byte) 5;
                                                objM6409a3 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a3 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a3).getClass();
                                            }
                                        }
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            try {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            } catch (kd0 e19) {
                                                e = e19;
                                                e.f17620i.getClass();
                                            } catch (IOException | Exception unused10) {
                                            } catch (m48 e20) {
                                                e = e20;
                                                e.getMessage();
                                            } catch (m58 e21) {
                                                e = e21;
                                                this.f5659n = (byte) 9;
                                                objM6409a6 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a6 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a6).getClass();
                                            } catch (qa1 e22) {
                                                e = e22;
                                                this.f5659n = (byte) 8;
                                                objM6409a5 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                                if (objM6409a5 == ap1Var) {
                                                    return ap1Var;
                                                }
                                                ((InterfaceC0518ny) objM6409a5).getClass();
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        try {
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (m58 e23) {
                                            e = e23;
                                            d86Var = this;
                                            this.f5663r = null;
                                            this.f5659n = (byte) 12;
                                            objM6409a8 = AbstractC0405kw.m6409a(e.f13224i, null, d86Var);
                                            if (objM6409a8 == ap1Var) {
                                                return ap1Var;
                                            }
                                            nq7Var = new nq7((InterfaceC0518ny) objM6409a8);
                                            return nq7Var;
                                        } catch (qa1 e24) {
                                            e = e24;
                                            d86Var = this;
                                            this.f5663r = null;
                                            this.f5659n = (byte) 11;
                                            objM6409a7 = AbstractC0405kw.m6409a(e.f13224i, null, d86Var);
                                            if (objM6409a7 == ap1Var) {
                                                return ap1Var;
                                            }
                                            nq7Var = new nq7((InterfaceC0518ny) objM6409a7);
                                            return nq7Var;
                                        }
                                    case 1:
                                        try {
                                            yy4.m12769w(obj);
                                            break;
                                        } catch (kd0 e25) {
                                            e = e25;
                                            c0561p3 = c0561p4;
                                            wo6Var2 = wo6Var3;
                                            e.f17620i.getClass();
                                            wo6Var = wo6Var2;
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                this.f5659n = (byte) 4;
                                                if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (IOException | Exception unused11) {
                                        } catch (m48 e26) {
                                            e = e26;
                                            c0561p3 = c0561p4;
                                            wo6Var2 = wo6Var3;
                                            e.getMessage();
                                            wo6Var = wo6Var2;
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                this.f5659n = (byte) 4;
                                                if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (m58 e27) {
                                            e = e27;
                                            c0561p3 = c0561p4;
                                            wo6Var2 = wo6Var3;
                                            this.f5659n = (byte) 3;
                                            objM6409a2 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a2 == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a2).getClass();
                                            wo6Var = wo6Var2;
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                this.f5659n = (byte) 4;
                                                if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (qa1 e28) {
                                            e = e28;
                                            c0561p3 = c0561p4;
                                            wo6Var2 = wo6Var3;
                                            this.f5659n = (byte) 2;
                                            objM6409a = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a).getClass();
                                            wo6Var = wo6Var2;
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                this.f5659n = (byte) 4;
                                                if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        }
                                        c0561p3 = c0561p4;
                                        wo6Var2 = wo6Var3;
                                        wo6Var = wo6Var2;
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            this.f5659n = (byte) 4;
                                            if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case 2:
                                        yy4.m12769w(obj);
                                        objM6409a = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var2 = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a).getClass();
                                        wo6Var = wo6Var2;
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            this.f5659n = (byte) 4;
                                            if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case 3:
                                        yy4.m12769w(obj);
                                        objM6409a2 = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var2 = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a2).getClass();
                                        wo6Var = wo6Var2;
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            this.f5659n = (byte) 4;
                                            if (ig9Var.f14560j.m7614e(this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case 4:
                                        try {
                                            yy4.m12769w(obj);
                                            break;
                                        } catch (kd0 e29) {
                                            e = e29;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            e.f17620i.getClass();
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (IOException | Exception unused12) {
                                        } catch (m48 e30) {
                                            e = e30;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            e.getMessage();
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (m58 e31) {
                                            e = e31;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            this.f5659n = (byte) 6;
                                            objM6409a4 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a4 == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a4).getClass();
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (qa1 e32) {
                                            e = e32;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            this.f5659n = (byte) 5;
                                            objM6409a3 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a3 == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a3).getClass();
                                            if (wo6.m11623f(wo6Var, str4, j)) {
                                                str = c0561p3.f26708c;
                                                this.f5659n = (byte) 7;
                                                if (ig9Var.m5093r(str, this) == ap1Var) {
                                                    return ap1Var;
                                                }
                                            }
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        }
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                                        yy4.m12769w(obj);
                                        objM6409a3 = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a3).getClass();
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                        yy4.m12769w(obj);
                                        objM6409a4 = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a4).getClass();
                                        if (wo6.m11623f(wo6Var, str4, j)) {
                                            str = c0561p3.f26708c;
                                            this.f5659n = (byte) 7;
                                            if (ig9Var.m5093r(str, this) == ap1Var) {
                                                return ap1Var;
                                            }
                                        }
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                        try {
                                            yy4.m12769w(obj);
                                            break;
                                        } catch (kd0 e33) {
                                            e = e33;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            e.f17620i.getClass();
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (IOException | Exception unused13) {
                                        } catch (m48 e34) {
                                            e = e34;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            e.getMessage();
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (m58 e35) {
                                            e = e35;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            this.f5659n = (byte) 9;
                                            objM6409a6 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a6 == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a6).getClass();
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (qa1 e36) {
                                            e = e36;
                                            c0561p3 = c0561p4;
                                            wo6Var = wo6Var3;
                                            this.f5659n = (byte) 8;
                                            objM6409a5 = AbstractC0405kw.m6409a(e.f13224i, null, this);
                                            if (objM6409a5 == ap1Var) {
                                                return ap1Var;
                                            }
                                            ((InterfaceC0518ny) objM6409a5).getClass();
                                            xs7Var = wo6Var.f39056d;
                                            str2 = c0561p3.f26708c;
                                            this.f5663r = this;
                                            this.f5659n = (byte) 10;
                                            if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                                return ap1Var;
                                            }
                                            d86Var = this;
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        }
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                        yy4.m12769w(obj);
                                        objM6409a5 = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a5).getClass();
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case 9:
                                        yy4.m12769w(obj);
                                        objM6409a6 = obj;
                                        c0561p3 = c0561p4;
                                        wo6Var = wo6Var3;
                                        ((InterfaceC0518ny) objM6409a6).getClass();
                                        xs7Var = wo6Var.f39056d;
                                        str2 = c0561p3.f26708c;
                                        this.f5663r = this;
                                        this.f5659n = (byte) 10;
                                        if (xs7Var.m12313e(str2, str3, this) != ap1Var) {
                                            return ap1Var;
                                        }
                                        d86Var = this;
                                        nq7Var2 = new pq7(dc9Var2);
                                        return nq7Var2;
                                    case 10:
                                        d86Var = (d86) this.f5663r;
                                        try {
                                            yy4.m12769w(obj);
                                            nq7Var2 = new pq7(dc9Var2);
                                            return nq7Var2;
                                        } catch (m58 e37) {
                                            e = e37;
                                            this.f5663r = null;
                                            this.f5659n = (byte) 12;
                                            objM6409a8 = AbstractC0405kw.m6409a(e.f13224i, null, d86Var);
                                            if (objM6409a8 == ap1Var) {
                                                return ap1Var;
                                            }
                                            nq7Var = new nq7((InterfaceC0518ny) objM6409a8);
                                            return nq7Var;
                                        } catch (qa1 e38) {
                                            e = e38;
                                            this.f5663r = null;
                                            this.f5659n = (byte) 11;
                                            objM6409a7 = AbstractC0405kw.m6409a(e.f13224i, null, d86Var);
                                            if (objM6409a7 == ap1Var) {
                                                return ap1Var;
                                            }
                                            nq7Var = new nq7((InterfaceC0518ny) objM6409a7);
                                            return nq7Var;
                                        }
                                    case 11:
                                        yy4.m12769w(obj);
                                        objM6409a7 = obj;
                                        nq7Var = new nq7((InterfaceC0518ny) objM6409a7);
                                        return nq7Var;
                                    case 12:
                                        yy4.m12769w(obj);
                                        objM6409a8 = obj;
                                        nq7Var = new nq7((InterfaceC0518ny) objM6409a8);
                                        return nq7Var;
                                    default:
                                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                }
                            } catch (kd0 e39) {
                                nq7Var = new nq7(e39.f17620i);
                            } catch (IOException unused14) {
                                nq7Var2 = new nq7(qk5.f28926i);
                            } catch (CancellationException e40) {
                                throw e40;
                            } catch (m48 e41) {
                                String message = e41.getMessage();
                                if (message == null) {
                                    message = "Unknown serialization error";
                                }
                                nq7Var = new nq7(new rk5(message));
                            } catch (Exception e42) {
                                nq7Var = new nq7(new tk5(e42));
                            }
                        } catch (CancellationException e43) {
                            throw e43;
                        }
                    } catch (CancellationException e44) {
                        throw e44;
                    }
                } catch (CancellationException e45) {
                    throw e45;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d86(g96 g96Var, l86 l86Var, long j, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5666u = g96Var;
        this.f5667v = l86Var;
        this.f5662q = j;
        this.f5660o = str;
        this.f5661p = str2;
    }
}
