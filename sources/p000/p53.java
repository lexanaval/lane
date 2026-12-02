package p000;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p53 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ ef5 f26827A;

    /* JADX INFO: renamed from: m */
    public List f26828m;

    /* JADX INFO: renamed from: n */
    public C0765ul f26829n;

    /* JADX INFO: renamed from: o */
    public byte f26830o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f26831p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ox5 f26832q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ n07 f26833r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ pc6 f26834s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f26835t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ n07 f26836u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ long f26837v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ boolean f26838w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ e42 f26839x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ce4 f26840y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ t04 f26841z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p53(boolean z, ox5 ox5Var, n07 n07Var, pc6 pc6Var, boolean z2, n07 n07Var2, long j, boolean z3, e42 e42Var, ce4 ce4Var, t04 t04Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f26831p = z;
        this.f26832q = ox5Var;
        this.f26833r = n07Var;
        this.f26834s = pc6Var;
        this.f26835t = z2;
        this.f26836u = n07Var2;
        this.f26837v = j;
        this.f26838w = z3;
        this.f26839x = e42Var;
        this.f26840y = ce4Var;
        this.f26841z = t04Var;
        this.f26827A = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((p53) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new p53(this.f26831p, this.f26832q, this.f26833r, this.f26834s, this.f26835t, this.f26836u, this.f26837v, this.f26838w, this.f26839x, this.f26840y, this.f26841z, this.f26827A, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        C0765ul c0765ulM8656g;
        C0765ul c0765ul;
        List list;
        Object objM7738B;
        List list2;
        f53 f53Var;
        byte b = this.f26830o;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f26837v;
        ef5 ef5Var = this.f26827A;
        pc6 pc6Var = this.f26834s;
        C0765ul c0765ul2 = null;
        try {
            try {
                if (b == 0) {
                    yy4.m12769w(obj);
                    if (!this.f26831p) {
                        int i = q53.f28376b;
                        n07 n07Var = (n07) ef5Var.getValue();
                        if (!z14.m12812k(n07Var != null ? n07Var.f23089a : null, this.f26832q)) {
                            ef5Var.setValue(this.f26833r);
                        }
                    }
                    if (pc6Var == null && this.f26835t) {
                        int i2 = q53.f28376b;
                        ef5Var.setValue(this.f26836u);
                    }
                    if (pc6Var == null || ib8.m4956e(j) || this.f26838w) {
                        return dc9Var;
                    }
                    list2 = wn2.f38991i;
                    f53Var = new f53(pc6Var.f27117c);
                } else {
                    if (b != 1) {
                        if (b != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c0765ul = this.f26829n;
                        list = this.f26828m;
                        try {
                            yy4.m12769w(obj);
                            c0765ulM8656g = c0765ul;
                            objM7738B = obj;
                            try {
                                c0765ul2 = (C0765ul) objM7738B;
                            } catch (Exception unused) {
                                c0765ul = c0765ulM8656g;
                                c0765ulM8656g = c0765ul;
                            }
                        } catch (Exception unused2) {
                            c0765ulM8656g = c0765ul;
                            list2 = list;
                            qo1 qo1Var = this.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            n07 n07Var2 = new n07(pc6Var.f27115a, pc6Var.f27117c, list2, c0765ulM8656g, c0765ul2, 16);
                            int i3 = q53.f28376b;
                            ef5Var.setValue(n07Var2);
                            return dc9Var;
                        }
                        list2 = list;
                        qo1 qo1Var2 = this.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        n07 n07Var3 = new n07(pc6Var.f27115a, pc6Var.f27117c, list2, c0765ulM8656g, c0765ul2, 16);
                        int i4 = q53.f28376b;
                        ef5Var.setValue(n07Var3);
                        return dc9Var;
                    }
                    f53Var = (f53) this.f26829n;
                    List list3 = this.f26828m;
                    yy4.m12769w(obj);
                    list2 = (List) obj;
                }
                c0765ulM8656g = list2.isEmpty() ? q53.m8656g(f53Var, j, this.f26839x, this.f26840y) : null;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused3) {
            }
            t04 t04Var = this.f26841z;
            if (t04Var != null) {
                e42 e42Var = this.f26839x;
                ce4 ce4Var = this.f26840y;
                try {
                    lx5 lx5Var = pc6Var.f27117c;
                    int iM5435C = j15.m5435C(Float.intBitsToFloat((int) (j >> 32)));
                    int iM5435C2 = j15.m5435C(Float.intBitsToFloat((int) (j & 4294967295L)));
                    this.f26828m = list2;
                    this.f26829n = c0765ulM8656g;
                    this.f26830o = (byte) 2;
                    objM7738B = nv4.m7738B(lx5Var, (((long) iM5435C) << 32) | (((long) iM5435C2) & 4294967295L), t04Var, e42Var, ce4Var, this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM7738B == ap1Var) {
                        return ap1Var;
                    }
                    list = list2;
                    c0765ul2 = (C0765ul) objM7738B;
                    list2 = list;
                } catch (Exception unused4) {
                    c0765ul = c0765ulM8656g;
                    list = list2;
                    c0765ulM8656g = c0765ul;
                    list2 = list;
                    qo1 qo1Var3 = this.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    n07 n07Var4 = new n07(pc6Var.f27115a, pc6Var.f27117c, list2, c0765ulM8656g, c0765ul2, 16);
                    int i5 = q53.f28376b;
                    ef5Var.setValue(n07Var4);
                    return dc9Var;
                }
            }
            qo1 qo1Var4 = this.f27540j;
            qo1Var4.getClass();
            b04.m782t(qo1Var4);
            n07 n07Var5 = new n07(pc6Var.f27115a, pc6Var.f27117c, list2, c0765ulM8656g, c0765ul2, 16);
            int i6 = q53.f28376b;
            ef5Var.setValue(n07Var5);
            return dc9Var;
        } catch (CancellationException e2) {
            throw e2;
        }
    }
}
