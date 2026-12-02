package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b46 {

    /* JADX INFO: renamed from: a */
    public final cc4 f2062a;

    /* JADX INFO: renamed from: b */
    public final g84 f2063b;

    /* JADX INFO: renamed from: c */
    public final y36 f2064c;

    /* JADX INFO: renamed from: d */
    public final g84 f2065d;

    public b46(cc4 cc4Var, id0 id0Var, wo6 wo6Var) {
        g84 g84Var = new g84(id0Var, (byte) 16);
        y36 y36Var = new y36(wo6Var, null, (byte) 0);
        g84 g84Var2 = new g84(id0Var, (byte) 17);
        this.f2062a = cc4Var;
        this.f2063b = g84Var;
        this.f2064c = y36Var;
        this.f2065d = g84Var2;
    }

    /* JADX INFO: renamed from: a */
    public static nq7 m909a() {
        return new nq7(new kt3(lt3.f20369m, 62));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m910b(n83 n83Var, pn1 pn1Var) {
        a46 a46Var;
        t07 t07Var;
        if (pn1Var instanceof a46) {
            a46Var = (a46) pn1Var;
            int i = a46Var.f151o;
            if ((i & Integer.MIN_VALUE) != 0) {
                a46Var.f151o = i - Integer.MIN_VALUE;
            } else {
                a46Var = new a46(this, pn1Var);
            }
        } else {
            a46Var = new a46(this, pn1Var);
        }
        Object obj = a46Var.f149m;
        int i2 = a46Var.f151o;
        int i3 = 62;
        lt3 lt3Var = lt3.f20367k;
        g84 g84Var = this.f2063b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t07 t07Var2 = (t07) g84Var.mo240b();
            if (t07Var2 == null) {
                return new nq7(new kt3(lt3Var, i3));
            }
            Object obj2 = (String) this.f2065d.mo240b();
            if (obj2 == null) {
                return new nq7(new kt3(lt3Var, i3));
            }
            if (!z14.m12812k(g84Var.mo240b(), t07Var2)) {
                return new nq7(new kt3(lt3Var, i3));
            }
            a46Var.f148l = t07Var2;
            a46Var.f151o = 1;
            Object objMo25g = n83Var.mo25g(t07Var2, obj2, a46Var);
            Object obj3 = ap1.f1423i;
            if (objMo25g == obj3) {
                return obj3;
            }
            obj = objMo25g;
            t07Var = t07Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t07Var = a46Var.f148l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = a46Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        return z14.m12812k(g84Var.mo240b(), t07Var) ? qq7Var : new nq7(new kt3(lt3Var, i3));
    }
}
