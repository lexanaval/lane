package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: b5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0046b5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2076m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f2077n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f2078o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f2079p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f2080q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046b5(C0765ul c0765ul, long j, long j2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2076m = (byte) 3;
        this.f2079p = c0765ul;
        this.f2077n = j;
        this.f2078o = j2;
        this.f2080q = ef5Var;
    }

    /* JADX INFO: renamed from: y */
    public static final bc1 m915y(rx5 rx5Var) {
        if (rx5Var == null) {
            return null;
        }
        float[] fArr = rx5Var.f31283c;
        float f = fArr[0];
        float f2 = fArr[1];
        if (f2 > 0.6f) {
            f2 = 0.6f;
        }
        float fM7751j = nv4.m7751j(fArr[2], 0.65f, 0.85f);
        int i = bc1.f2456j;
        return new bc1(C0958zt.m13117w(f, f2, fM7751j));
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2076m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0046b5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case 1:
                return ((C0046b5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case 2:
                return ((C0046b5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            default:
                ((C0046b5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2076m;
        Object obj2 = this.f2080q;
        Object obj3 = this.f2079p;
        switch (b) {
            case 0:
                C0046b5 c0046b5 = new C0046b5(obj3, this.f2078o, obj2, nn1Var, (byte) 0);
                c0046b5.f2077n = ((Number) obj).longValue();
                return c0046b5;
            case 1:
                C0046b5 c0046b6 = new C0046b5(obj3, this.f2078o, obj2, nn1Var, (byte) 1);
                c0046b6.f2077n = ((Number) obj).longValue();
                return c0046b6;
            case 2:
                C0046b5 c0046b7 = new C0046b5(obj3, this.f2078o, obj2, nn1Var, (byte) 2);
                c0046b7.f2077n = ((Number) obj).longValue();
                return c0046b7;
            default:
                return new C0046b5((C0765ul) obj3, this.f2077n, this.f2078o, (ef5) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0064 A[PHI: r0
  0x0064: PHI (r0v9 bc1) = (r0v8 bc1), (r0v14 bc1) binds: [B:12:0x0051, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        xf8 xf8Var;
        xf8 xf8Var2;
        long j;
        byte b = this.f2076m;
        Object obj2 = this.f2080q;
        long j2 = this.f2078o;
        Object obj3 = this.f2079p;
        switch (b) {
            case 0:
                C0194f5 c0194f5 = (C0194f5) obj3;
                long j3 = this.f2077n;
                yy4.m12769w(obj);
                return Boolean.valueOf((j3 == j2 && z14.m12812k(((C0673s3) c0194f5.f8819b).mo240b(), ((C0859x4) obj2).f39689a) && c0194f5.m3306d()) ? false : true);
            case 1:
                C0197f8 c0197f8 = (C0197f8) obj3;
                long j4 = this.f2077n;
                yy4.m12769w(obj);
                return Boolean.valueOf((j4 == j2 && z14.m12812k(c0197f8.f8952b.mo240b(), (String) obj2) && (xf8Var = c0197f8.f8963m) != null && xf8Var.mo892g()) ? false : true);
            case 2:
                C0197f8 c0197f9 = (C0197f8) obj3;
                long j5 = this.f2077n;
                yy4.m12769w(obj);
                return Boolean.valueOf((j5 == j2 && z14.m12812k(c0197f9.f8952b.mo240b(), ((q56) obj2).f28382a) && (xf8Var2 = c0197f9.f8963m) != null && xf8Var2.mo892g()) ? false : true);
            default:
                yy4.m12769w(obj);
                s58 s58VarM9600H = new s58((C0765ul) obj3).m9600H();
                qq8 qq8Var = qq8.f29231e;
                qq8Var.getClass();
                HashMap map = (HashMap) s58VarM9600H.f31636k;
                bc1 bc1VarM915y = m915y((rx5) map.get(qq8Var));
                if (bc1VarM915y != null) {
                    j = bc1VarM915y.f2457a;
                } else {
                    bc1 bc1VarM915y2 = m915y((rx5) s58VarM9600H.f31638m);
                    j = bc1VarM915y2 != null ? bc1VarM915y2.f2457a : this.f2077n;
                }
                qq8 qq8Var2 = qq8.f29230d;
                qq8Var2.getClass();
                bc1 bc1VarM915y3 = m915y((rx5) map.get(qq8Var2));
                if (bc1VarM915y3 == null) {
                    qq8 qq8Var3 = qq8.f29234h;
                    qq8Var3.getClass();
                    bc1VarM915y3 = m915y((rx5) map.get(qq8Var3));
                    if (bc1VarM915y3 != null) {
                        j2 = bc1VarM915y3.f2457a;
                    }
                } else {
                    j2 = bc1VarM915y3.f2457a;
                }
                ((ef5) obj2).setValue(zl5.m13005E(new bc1(j), new bc1(j2)));
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0046b5(Object obj, long j, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2076m = b;
        this.f2078o = j;
        this.f2079p = obj;
        this.f2080q = obj2;
    }
}
