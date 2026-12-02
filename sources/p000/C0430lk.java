package p000;

import java.util.List;

/* JADX INFO: renamed from: lk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0430lk implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19959i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f19960j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f19961k;

    public /* synthetic */ C0430lk(long j, ob5 ob5Var) {
        this.f19959i = (byte) 0;
        this.f19960j = j;
        this.f19961k = ob5Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object value;
        ng3 ng3Var;
        byte b = this.f19959i;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f19960j;
        Object obj3 = this.f19961k;
        switch (b) {
            case 0:
                ob5 ob5Var = (ob5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else if (j != 9205357640488583168L) {
                    k93Var.m6065c0(-1244013944);
                    ob5 ob5VarM7969m = ob8.m7969m(ob5Var, jb2.m5558b(j), jb2.m5557a(j), 0.0f, 0.0f, 12);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10106k, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7969m);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    AbstractC0615qk.m8739b(0, 1, k93Var, null);
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-1243644858);
                    AbstractC0615qk.m8739b(0, 0, k93Var, ob5Var);
                    k93Var.m6090p(false);
                }
                return dc9Var;
            case 1:
                ((Integer) obj2).getClass();
                jm0.m5746d((String) obj3, j, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 2:
                fh3 fh3Var = (fh3) obj3;
                lg3 lg3Var = (lg3) obj;
                vf7 vf7Var = (vf7) obj2;
                lg3Var.getClass();
                vf7Var.getClass();
                mg8 mg8Var = fh3Var.f9435l;
                do {
                    value = mg8Var.getValue();
                    ng3Var = (ng3) value;
                    if (z14.m12812k(fh3Var.m3508c(), lg3Var) && j == fh3Var.f9439p) {
                        if (ng3Var == null) {
                            ng3Var = new ng3(lg3Var);
                        } else {
                            if (!z14.m12812k(ng3Var.f23782a, lg3Var)) {
                                ng3Var = null;
                            }
                            if (ng3Var == null) {
                                ng3Var = new ng3(lg3Var);
                            }
                        }
                        ng3Var = ng3.m7495a(ng3Var, null, vf7Var, Long.valueOf(fh3Var.m3515j()), null, false, false, 0L, 0L, null, null, 1971);
                    }
                } while (!mg8Var.m7179k(value, ng3Var));
                return vf7Var;
            case 3:
                ((Integer) obj2).getClass();
                kg3.m6287j((List) obj3, j, (k93) obj, i15.m4828F(1));
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                ac7.m232a((yw2) obj3, j, (k93) obj, i15.m4828F(1));
                return dc9Var;
        }
    }

    public /* synthetic */ C0430lk(fh3 fh3Var, long j) {
        this.f19959i = (byte) 2;
        this.f19961k = fh3Var;
        this.f19960j = j;
    }

    public /* synthetic */ C0430lk(Object obj, long j, int i, byte b) {
        this.f19959i = b;
        this.f19961k = obj;
        this.f19960j = j;
    }
}
