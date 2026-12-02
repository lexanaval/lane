package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qz4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29594m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f29595n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f29596o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f29597p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f29598q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f29599r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f29600s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f29601t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f29602u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz4(uz4 uz4Var, String str, lh4 lh4Var, long j, String str2, long j2, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29601t = uz4Var;
        this.f29596o = str;
        this.f29602u = lh4Var;
        this.f29597p = j;
        this.f29599r = str2;
        this.f29598q = j2;
        this.f29600s = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29594m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((qz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f29594m;
        Object obj2 = this.f29602u;
        Object obj3 = this.f29601t;
        switch (b) {
            case 0:
                long j = this.f29598q;
                long j2 = this.f29600s;
                return new qz4((uz4) obj3, this.f29596o, (lh4) obj2, this.f29597p, this.f29599r, j, j2, nn1Var);
            default:
                return new qz4((fr6) obj3, (zj6) obj2, this.f29596o, this.f29597p, this.f29598q, this.f29599r, this.f29600s, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [fr6] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [fr6] */
    /* JADX WARN: Type inference failed for: r7v9, types: [fr6] */
    /* JADX WARN: Type inference failed for: r9v2, types: [fr6] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objM812u;
        ?? r7;
        qo1 qo1Var;
        xf8 xf8Var;
        mg8 mg8Var;
        Object value;
        qo1 qo1Var2;
        ?? r25;
        Object objM5866n;
        Object value2;
        Object value3;
        Object value4;
        byte b = this.f29594m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f29602u;
        Object obj3 = this.f29601t;
        switch (b) {
            case 0:
                uz4 uz4Var = (uz4) obj3;
                boolean z = this.f29595n;
                String str = this.f29599r;
                if (!z) {
                    yy4.m12769w(obj);
                    b0a b0aVar = uz4Var.f36320l;
                    pz4 pz4Var = new pz4(this.f29597p, uz4Var, str, this.f29598q, this.f29600s);
                    this.f29595n = true;
                    objM812u = b0aVar.m812u(this.f29596o, null, pz4Var, this);
                    if (objM812u == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM812u = obj;
                }
                qq7 qq7Var = (qq7) objM812u;
                if (qq7Var instanceof pq7) {
                    j39 j39Var = (j39) ((pq7) qq7Var).f27693a;
                    if (!uz4Var.m10842B(j39Var.f15651a, j39Var.f15652b)) {
                        l86.m6592G(uz4Var.f36312d, j39Var, new C0563p5(EnumC0309i9.f14085q), null, 10);
                    }
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    boolean zM10840z = uz4.m10840z(this.f29597p, uz4Var, str, this.f29598q, this.f29600s);
                    uz4Var = uz4Var;
                    if (zM10840z && !z14.m12812k(((nq7) qq7Var).f24238a, sk5.f32500i)) {
                        ((lh4) obj2).mo240b();
                    }
                }
                if (this.f29597p == uz4Var.f36322n) {
                    uz4Var.f36321m = null;
                }
                return dc9Var;
            default:
                zj6 zj6Var = (zj6) obj2;
                ko3 ko3Var = ko3.f18367w;
                ?? r9 = (fr6) obj3;
                boolean z2 = this.f29595n;
                qo1 qo1Var3 = this.f27540j;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        fr6 fr6Var = (fr6) obj3;
                        String str2 = this.f29596o;
                        qo1Var2 = qo1Var3;
                        try {
                            r25 = r9;
                            try {
                                yq6 yq6Var = new yq6(fr6Var, str2, this.f29597p, this.f29598q, this.f29599r, this.f29600s);
                                zq6 zq6Var = new zq6(fr6Var, str2, zj6Var, null);
                                this.f29595n = true;
                                objM5866n = jt4.m5866n(yq6Var, zq6Var, this);
                                r25 = r25;
                                if (objM5866n == ap1Var) {
                                    return ap1Var;
                                }
                            } catch (Throwable th) {
                                th = th;
                                qo1Var = qo1Var2;
                                r7 = r25;
                                xf8Var = r7.f9868L;
                                qo1Var.getClass();
                                if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                    r7.f9868L = null;
                                    mg8Var = r7.f9881l;
                                    do {
                                        value = mg8Var.getValue();
                                    } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r7 = r9;
                            qo1Var = qo1Var2;
                            xf8Var = r7.f9868L;
                            qo1Var.getClass();
                            if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                r7.f9868L = null;
                                mg8Var = r7.f9881l;
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
                            }
                            throw th;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM5866n = obj;
                        r25 = r9;
                        qo1Var2 = qo1Var3;
                    }
                    qq7 qq7Var2 = (qq7) objM5866n;
                    qo1Var2.getClass();
                    b04.m782t(qo1Var2);
                    r9 = this.f29596o;
                    if (fr6.m3624m((fr6) obj3, r9, this.f29597p, this.f29598q, this.f29599r, this.f29600s)) {
                        qo1Var = qo1Var2;
                        r7 = r25;
                        try {
                            pq7 pq7Var = qq7Var2 instanceof pq7 ? (pq7) qq7Var2 : null;
                            List list = pq7Var != null ? (List) pq7Var.f27693a : null;
                            if (list == null) {
                                list = wn2.f38991i;
                            }
                            ArrayList arrayListM10870B = v15.m10870B(list);
                            if (arrayListM10870B.isEmpty()) {
                                mg8 mg8Var2 = r7.f9881l;
                                do {
                                    value3 = mg8Var2.getValue();
                                } while (!mg8Var2.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, jd4.m5641b(mc4.f21597a4, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268419071)));
                            } else {
                                f11 f11Var = r7.f9883n;
                                List listM12043W0 = xb1.m12043W0(arrayListM10870B);
                                Collections.shuffle(listM12043W0);
                                f11Var.mo3253d(zj6.m12985a(zj6Var, listM12043W0, 997));
                            }
                            if (r7.f9868L == qo1Var.mo89O(ko3Var)) {
                                r7.f9868L = null;
                                mg8 mg8Var3 = r7.f9881l;
                                do {
                                    value2 = mg8Var3.getValue();
                                } while (!mg8Var3.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            xf8Var = r7.f9868L;
                            qo1Var.getClass();
                            if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                r7.f9868L = null;
                                mg8Var = r7.f9881l;
                                do {
                                    value = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
                            }
                            throw th;
                        }
                    } else {
                        ?? r8 = r25;
                        if (r8.f9868L == qo1Var2.mo89O(ko3Var)) {
                            r8.f9868L = null;
                            mg8 mg8Var4 = r8.f9881l;
                            do {
                                value4 = mg8Var4.getValue();
                            } while (!mg8Var4.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435423)));
                        }
                    }
                    return dc9Var;
                } catch (Throwable th4) {
                    th = th4;
                    r7 = r9;
                    qo1Var = qo1Var3;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz4(fr6 fr6Var, zj6 zj6Var, String str, long j, long j2, String str2, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29601t = fr6Var;
        this.f29602u = zj6Var;
        this.f29596o = str;
        this.f29597p = j;
        this.f29598q = j2;
        this.f29599r = str2;
        this.f29600s = j3;
    }
}
