package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z02 {

    /* JADX INFO: renamed from: a */
    public final tx9 f42561a;

    /* JADX INFO: renamed from: b */
    public final C0850ww f42562b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f42563c;

    public z02(tx9 tx9Var, id0 id0Var) {
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 11);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 12);
        this.f42561a = tx9Var;
        this.f42562b = c0850ww;
        this.f42563c = c0850ww2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m12779a(C0434lo c0434lo, nn1 nn1Var) {
        y02 y02Var;
        String str;
        long j;
        if (nn1Var instanceof y02) {
            y02Var = (y02) nn1Var;
            int i = y02Var.f41101p;
            if ((i & Integer.MIN_VALUE) != 0) {
                y02Var.f41101p = i - Integer.MIN_VALUE;
            } else {
                y02Var = new y02(this, nn1Var);
            }
        } else {
            y02Var = new y02(this, nn1Var);
        }
        qo1 qo1Var = y02Var.f27540j;
        Object obj = y02Var.f41099n;
        int i2 = y02Var.f41101p;
        C0850ww c0850ww = this.f42563c;
        sk5 sk5Var = sk5.f32500i;
        C0850ww c0850ww2 = this.f42562b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            String str2 = (String) c0850ww2.mo240b();
            if (str2 == null) {
                return new nq7(sk5Var);
            }
            long jLongValue = ((Number) c0850ww.mo240b()).longValue();
            if (!z14.m12812k(c0850ww2.mo240b(), str2) || ((Number) c0850ww.mo240b()).longValue() != jLongValue) {
                return new nq7(sk5Var);
            }
            y02Var.f41097l = str2;
            y02Var.f41098m = jLongValue;
            y02Var.f41101p = 1;
            Object objMo37c = c0434lo.mo37c(y02Var);
            Object obj2 = ap1.f1423i;
            if (objMo37c == obj2) {
                return obj2;
            }
            obj = objMo37c;
            str = str2;
            j = jLongValue;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = y02Var.f41098m;
            str = y02Var.f41097l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return (z14.m12812k(c0850ww2.mo240b(), str) && ((Number) c0850ww.mo240b()).longValue() == j) ? qq7Var : new nq7(sk5Var);
    }
}
