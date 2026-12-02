package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gt8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11798i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ot8 f11799j;

    public /* synthetic */ gt8(ot8 ot8Var, byte b) {
        this.f11798i = b;
        this.f11799j = ot8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f11798i;
        dc9 dc9Var = dc9.f5870a;
        ot8 ot8Var = this.f11799j;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean z = ot8Var.f26221C && !ot8Var.f26222D;
                if (zBooleanValue) {
                    if (((fz3) ((hz3) ((gz3) z14.m12822v(ot8Var, oj1.f25530m))).f13540a.getValue()).f10261a != 1) {
                        ot8Var.f26219A.m8557v(false);
                    }
                    if (z) {
                        ot8Var.m8144w1(false);
                    }
                } else {
                    ot8Var.m8139r1();
                    p79 p79Var = ot8Var.f26240y;
                    vv8 vv8Var = p79Var.f26926a;
                    xu2 xu2Var = p79Var.f26927b;
                    vv8Var.f37686b.m10795a().m3129v();
                    us8 us8Var = vv8Var.f37686b;
                    us8Var.m10799f(null);
                    p79Var.m8333l(us8Var);
                    vv8Var.m11141a(xu2Var, true, rt8.f31130i);
                    vv8Var.m11145e(true);
                    vv8Var.m11144d(vv8Var.f37686b.f36093m);
                    ot8Var.f26240y.m8324a();
                }
                bz4.m1402p(ot8Var, new ft8(ot8Var, (byte) 1));
                return dc9Var;
            case 1:
                a25.m62p(ot8Var);
                return dc9Var;
            case 2:
                mb2 mb2Var = new mb2();
                ot8Var.f26226H.m2886b(mb2Var);
                ot8Var.f26230L = mb2Var;
                a25.m62p(ot8Var);
                return dc9Var;
            case 3:
                uw8 uw8Var = ot8Var.f26241z;
                long jMo644u = ((nq5) obj).f24231a;
                be4 be4VarM10813b = uw8Var.m10813b();
                if (be4VarM10813b != null && be4VarM10813b.mo639g()) {
                    jMo644u = be4VarM10813b.mo644u(jMo644u);
                }
                int iM10815d = ot8Var.f26241z.m10815d(jMo644u, true);
                if (iM10815d >= 0) {
                    ot8Var.f26240y.m8331j(qr4.m8900c(iM10815d, iM10815d));
                }
                ot8Var.f26219A.m8536A(ce3.f4126i, jMo644u);
                return dc9Var;
            case 4:
                ot8Var.m8140s1();
                ot8Var.f26219A.m8539b();
                a25.m62p(ot8Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ot8Var.m8140s1();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                List list = (List) obj;
                sw8 sw8VarM10814c = ot8Var.f26241z.m10814c();
                return Boolean.valueOf(sw8VarM10814c != null ? list.add(sw8VarM10814c) : false);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ot8Var.f26219A.f27976l.setValue(bool);
                return dc9Var;
        }
    }
}
