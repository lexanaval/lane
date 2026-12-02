package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class li7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19813m;

    /* JADX INFO: renamed from: n */
    public boolean f19814n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ mi7 f19815o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ki7 f19816p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f19817q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li7(mi7 mi7Var, ki7 ki7Var, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f19813m = b;
        this.f19815o = mi7Var;
        this.f19816p = ki7Var;
        this.f19817q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19813m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((li7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f19813m) {
            case 0:
                return new li7(this.f19815o, this.f19816p, this.f19817q, nn1Var, (byte) 0);
            default:
                return new li7(this.f19815o, this.f19816p, this.f19817q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo37c;
        Object value;
        Object value2;
        ai7 ai7Var;
        Object objMo37c2;
        Object value3;
        Object value4;
        byte b = this.f19813m;
        sk5 sk5Var = sk5.f32500i;
        long j = this.f19817q;
        ki7 ki7Var = this.f19816p;
        ap1 ap1Var = ap1.f1423i;
        mi7 mi7Var = this.f19815o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f19814n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                tz6 tz6Var = mi7Var.f22277b;
                this.f19814n = true;
                objMo37c = tz6Var.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo37c;
                boolean zM7192a = mi7Var.m7192a(ki7Var);
                mg8 mg8Var = mi7Var.f22282g;
                if (zM7192a && j == mi7Var.f22288m) {
                    if (qq7Var instanceof pq7) {
                        do {
                            value2 = mg8Var.getValue();
                            ai7Var = (ai7) ((pq7) qq7Var).f27693a;
                            ai7Var.getClass();
                        } while (!mg8Var.m7179k(value2, ni7.m7579a((ni7) value2, false, ai7Var, new ci7(ai7Var.f865a, xb1.m12046Y0(ai7Var.f866b), xb1.m12066q0(ai7Var.f867c, ", ", null, null, null, 62), xb1.m12066q0(ai7Var.f868d, ", ", null, null, null, 62), ai7Var.f869e), null, false, null, null, null, false, 882)));
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                        if (z14.m12812k(interfaceC0518ny, sk5Var)) {
                            mi7Var.m7196e();
                        } else {
                            do {
                                value = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value, ni7.m7579a((ni7) value, false, null, null, null, false, null, vz4.m11211y((uk5) interfaceC0518ny, jd4.m5641b(mc4.f21211A7, new Object[0])), null, false, 894)));
                        }
                    }
                }
                return dc9Var;
            default:
                mg8 mg8Var2 = mi7Var.f22282g;
                boolean z2 = this.f19814n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objMo37c2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                C0887xw c0887xw = mi7Var.f22279d;
                this.f19814n = true;
                objMo37c2 = c0887xw.mo37c(this);
                if (objMo37c2 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objMo37c2;
                if (mi7Var.m7192a(ki7Var) && j == mi7Var.f22289n) {
                    if (qq7Var2 instanceof pq7) {
                        do {
                            value4 = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value4, ni7.m7579a((ni7) value4, false, null, null, (List) ((pq7) qq7Var2).f27693a, false, null, null, null, false, 911)));
                    } else {
                        if (!(qq7Var2 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        InterfaceC0518ny interfaceC0518ny2 = ((nq7) qq7Var2).f24238a;
                        if (z14.m12812k(interfaceC0518ny2, sk5Var)) {
                            mi7Var.m7196e();
                        } else {
                            do {
                                value3 = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value3, ni7.m7579a((ni7) value3, false, null, null, null, false, vz4.m11211y((uk5) interfaceC0518ny2, jd4.m5641b(mc4.f21985z7, new Object[0])), null, null, false, 927)));
                        }
                    }
                }
                return dc9Var;
        }
    }
}
