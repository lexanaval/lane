package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ix1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15328m = 2;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f15329n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f15330o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f15331p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f15332q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f15333r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f15334s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix1(b89 b89Var, xi5 xi5Var, bi5 bi5Var, ke5 ke5Var, jg8 jg8Var, zh1 zh1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15329n = b89Var;
        this.f15331p = xi5Var;
        this.f15332q = bi5Var;
        this.f15333r = ke5Var;
        this.f15330o = jg8Var;
        this.f15334s = zh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15328m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((ix1) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                break;
            case 1:
                ((ix1) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                break;
            default:
                ((ix1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15328m;
        Object obj2 = this.f15334s;
        Object obj3 = this.f15330o;
        Object obj4 = this.f15333r;
        Object obj5 = this.f15332q;
        Object obj6 = this.f15331p;
        switch (b) {
            case 0:
                ix1 ix1Var = new ix1((qo1) obj6, (w73) obj5, (jx1) obj4, (String) obj3, (xw6) obj2, nn1Var);
                ix1Var.f15329n = obj;
                return ix1Var;
            case 1:
                ix1 ix1Var2 = new ix1((xq2) obj6, (r86) obj5, (s86) obj4, (xj7) obj2, (String) obj3, nn1Var);
                ix1Var2.f15329n = obj;
                return ix1Var2;
            default:
                return new ix1((b89) this.f15329n, (xi5) obj6, (bi5) obj5, (ke5) obj4, (jg8) obj3, (zh1) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        dc9 dc9Var;
        char c;
        byte b = this.f15328m;
        dc9 dc9Var2 = dc9.f5870a;
        Object obj2 = this.f15333r;
        Object obj3 = this.f15334s;
        Object obj4 = this.f15330o;
        Object obj5 = this.f15332q;
        Object obj6 = this.f15331p;
        switch (b) {
            case 0:
                jx1 jx1Var = (jx1) obj2;
                te5 te5Var = (te5) this.f15329n;
                yy4.m12769w(obj);
                if (b04.m742F((qo1) obj6) && ((Boolean) ((w73) obj5).mo240b()).booleanValue()) {
                    fv6 fv6Var = new fv6("premium_activation_".concat(AbstractC0454m7.m7106a((String) obj4)));
                    String strM2764d = jx1Var.f16879b.m2764d(xw6.Companion.serializer(), (xw6) obj3);
                    te5Var.getClass();
                    te5Var.m10262f(fv6Var, strM2764d);
                }
                return dc9Var2;
            case 1:
                te5 te5Var2 = (te5) this.f15329n;
                yy4.m12769w(obj);
                fv6 fv6Var2 = xq2.f40763e;
                ((xq2) obj6).getClass();
                List listM12299g = xq2.m12299g(te5Var2);
                String str = (String) obj4;
                if (listM12299g == null || !listM12299g.isEmpty()) {
                    Iterator it = listM12299g.iterator();
                    while (it.hasNext()) {
                        if (ul8.m10755S(((pq2) it.next()).f27671a, str, true)) {
                        }
                    }
                    fv6 fv6Var3 = xq2.f40763e;
                    d44 d44Var = e44.f7100d;
                    ArrayList arrayListM12074y0 = xb1.m12074y0(listM12299g, new pq2(((r86) obj5).f30132a, ((s86) obj2).f31794a));
                    d44Var.getClass();
                    te5Var2.m10261e(fv6Var3, d44Var.m2764d(new h00(pq2.Companion.serializer(), (byte) 0), arrayListM12074y0));
                    ((xj7) obj3).f40405i = true;
                } else {
                    fv6 fv6Var4 = xq2.f40763e;
                    d44 d44Var2 = e44.f7100d;
                    ArrayList arrayListM12074y1 = xb1.m12074y0(listM12299g, new pq2(((r86) obj5).f30132a, ((s86) obj2).f31794a));
                    d44Var2.getClass();
                    te5Var2.m10261e(fv6Var4, d44Var2.m2764d(new h00(pq2.Companion.serializer(), (byte) 0), arrayListM12074y1));
                    ((xj7) obj3).f40405i = true;
                }
                return dc9Var2;
            default:
                yy4.m12769w(obj);
                b89 b89Var = (b89) this.f15329n;
                Object objMo5295h1 = b89Var.f2274a.mo5295h1();
                ky5 ky5Var = b89Var.f2277d;
                if (z14.m12812k(objMo5295h1, ky5Var.getValue()) && (((xi5) obj6).f40371b.m5113f() == null || z14.m12812k(ky5Var.getValue(), (bi5) obj5))) {
                    zh1 zh1Var = (zh1) obj3;
                    Iterator it2 = ((List) ((jg8) obj4).getValue()).iterator();
                    while (it2.hasNext()) {
                        zh1Var.m10322b().m4107c((bi5) it2.next());
                    }
                    ke5 ke5Var = (ke5) obj2;
                    long[] jArr = ke5Var.f17720a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            char c2 = 7;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                int i3 = 0;
                                while (i3 < i2) {
                                    if ((j & 255) < 128) {
                                        int i4 = (i << 3) + i3;
                                        c = c2;
                                        Object obj7 = ke5Var.f17721b[i4];
                                        float f = ke5Var.f17722c[i4];
                                        if (!z14.m12812k((String) obj7, ((bi5) ky5Var.getValue()).f2695n)) {
                                            ke5Var.f17724e--;
                                            long[] jArr2 = ke5Var.f17720a;
                                            int i5 = ke5Var.f17723d;
                                            int i6 = i4 >> 3;
                                            int i7 = (i4 & 7) << 3;
                                            long j2 = (jArr2[i6] & (~(255 << i7))) | (254 << i7);
                                            jArr2[i6] = j2;
                                            jArr2[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j2;
                                            ke5Var.f17721b[i4] = null;
                                        }
                                    } else {
                                        c = c2;
                                    }
                                    j >>= 8;
                                    i3++;
                                    c2 = c;
                                    dc9Var2 = dc9Var2;
                                }
                                dc9Var = dc9Var2;
                                if (i2 != 8) {
                                    return dc9Var;
                                }
                            } else {
                                dc9Var = dc9Var2;
                            }
                            if (i == length) {
                                return dc9Var;
                            }
                            i++;
                            dc9Var2 = dc9Var;
                        }
                    }
                }
                return dc9Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix1(xq2 xq2Var, r86 r86Var, s86 s86Var, xj7 xj7Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15331p = xq2Var;
        this.f15332q = r86Var;
        this.f15333r = s86Var;
        this.f15334s = xj7Var;
        this.f15330o = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix1(qo1 qo1Var, w73 w73Var, jx1 jx1Var, String str, xw6 xw6Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15331p = qo1Var;
        this.f15332q = w73Var;
        this.f15333r = jx1Var;
        this.f15330o = str;
        this.f15334s = xw6Var;
    }
}
