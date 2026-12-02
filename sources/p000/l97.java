package p000;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l97 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public pq7 f19420m;

    /* JADX INFO: renamed from: n */
    public byte f19421n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qw3 f19422o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f19423p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f19424q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f19425r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f19426s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ r97 f19427t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l97(qw3 qw3Var, String str, long j, long j2, long j3, r97 r97Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f19422o = qw3Var;
        this.f19423p = str;
        this.f19424q = j;
        this.f19425r = j2;
        this.f19426s = j3;
        this.f19427t = r97Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((l97) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new l97(this.f19422o, this.f19423p, this.f19424q, this.f19425r, this.f19426s, this.f19427t, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x010f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        qq7 qq7Var;
        dc9 dc9Var;
        Object objM8993v;
        m77 m77Var;
        m77 m77Var2;
        Object value;
        r97 r97Var;
        ef9 ef9Var;
        t17 t17Var;
        ue9 ue9Var;
        ue9 ue9Var2;
        boolean z;
        qw3 qw3Var = this.f19422o;
        mg8 mg8Var = qw3Var.f29441b;
        byte b = this.f19421n;
        long j = this.f19425r;
        long j2 = this.f19424q;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var2 = dc9.f5870a;
        String str = this.f19423p;
        ap1 ap1Var = ap1.f1423i;
        if (b != 0) {
            if (b == 1) {
                yy4.m12769w(obj);
                objMo5o = obj;
            } else {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pq7 pq7Var = this.f19420m;
                yy4.m12769w(obj);
                qq7Var = pq7Var;
                dc9Var = dc9Var2;
                objM8993v = obj;
            }
            m77Var2 = (m77) objM8993v;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (qw3Var.f29445f == j2 && qw3Var.f29452m == j && qw3Var.f29444e) {
                value = mg8Var.getValue();
                if (value instanceof r97) {
                    r97Var = (r97) value;
                } else {
                    r97Var = null;
                }
                if (r97Var != null) {
                    if (((ef9) ((pq7) qq7Var).f27693a).f7631b == ff9.f9334k) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r97 r97VarM9215a = r97.m9215a(r97Var, m77Var2, z, null, false, null, 28);
                    qw3Var.f29462w = r97VarM9215a;
                    mg8Var.m7181m(null, r97VarM9215a);
                }
                ef9Var = (ef9) ((pq7) qq7Var).f27693a;
                if (ef9Var.f7631b == ff9.f9333j) {
                    t17Var = (t17) qw3Var.f29457r;
                    ue9Var = ef9Var.f7630a.f6083o;
                    if (ue9Var == null && z14.m12812k(ue9Var.f35569a, str)) {
                        ue9Var2 = ue9Var;
                    } else {
                        ue9Var2 = null;
                    }
                    if (ue9Var2 != null && !((Map) t17Var.f33233f.f32186i.getValue()).containsKey(ue9Var2.f35569a)) {
                        t17Var.m10002a(ue9Var2);
                        return dc9Var;
                    }
                }
            }
            return dc9Var;
        }
        yy4.m12769w(obj);
        C0868xd c0868xd = (C0868xd) qw3Var.f29456q;
        this.f19421n = (byte) 1;
        objMo5o = c0868xd.mo5o(str, this);
        if (objMo5o == ap1Var) {
            return ap1Var;
        }
        qq7Var = (qq7) objMo5o;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        dc9Var = dc9Var2;
        if (qw3Var.f29444e && qw3Var.f29445f == j2 && qw3Var.f29452m == j && qw3Var.f29450k == this.f19426s) {
            Object value2 = mg8Var.getValue();
            r97 r97Var2 = value2 instanceof r97 ? (r97) value2 : null;
            if (z14.m12812k((r97Var2 == null || (m77Var = r97Var2.f30182a) == null) ? null : m77Var.f20972a, str)) {
                if (!(qq7Var instanceof pq7)) {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                    if (!z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                        Set setM9108q0 = r00.m9108q0(new Integer[]{new Integer(401), new Integer(403)});
                        pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
                        if (!xb1.m12051b0(setM9108q0, pk5Var != null ? new Integer(pk5Var.f27406i) : null)) {
                            if (z14.m12812k(interfaceC0518ny, qk5.f28926i)) {
                                Object value3 = mg8Var.getValue();
                                r97 r97Var3 = value3 instanceof r97 ? (r97) value3 : null;
                                if (r97Var3 != null) {
                                    r97 r97VarM9215a2 = r97.m9215a(r97Var3, null, true, null, false, null, 29);
                                    qw3Var.f29462w = r97VarM9215a2;
                                    mg8Var.m7181m(null, r97VarM9215a2);
                                    return dc9Var;
                                }
                            }
                        }
                    }
                    qw3Var.m8979h();
                    return dc9Var;
                }
                pq7 pq7Var2 = (pq7) qq7Var;
                ef9 ef9Var2 = (ef9) pq7Var2.f27693a;
                if (!z14.m12812k(ef9Var2.f7630a.f6072d, str)) {
                    qw3Var.m8979h();
                    return dc9Var;
                }
                df9 df9Var = ef9Var2.f7630a;
                m77 m77Var3 = this.f19427t.f30182a;
                this.f19420m = pq7Var2;
                this.f19421n = (byte) 2;
                objM8993v = qw3Var.m8993v(df9Var, m77Var3, this);
                if (objM8993v == ap1Var) {
                    return ap1Var;
                }
                m77Var2 = (m77) objM8993v;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (qw3Var.f29445f == j2) {
                    value = mg8Var.getValue();
                    if (value instanceof r97) {
                        r97Var = (r97) value;
                    } else {
                        r97Var = null;
                    }
                    if (r97Var != null) {
                        if (((ef9) ((pq7) qq7Var).f27693a).f7631b == ff9.f9334k) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r97 r97VarM9215a3 = r97.m9215a(r97Var, m77Var2, z, null, false, null, 28);
                        qw3Var.f29462w = r97VarM9215a3;
                        mg8Var.m7181m(null, r97VarM9215a3);
                    }
                    ef9Var = (ef9) ((pq7) qq7Var).f27693a;
                    if (ef9Var.f7631b == ff9.f9333j) {
                        t17Var = (t17) qw3Var.f29457r;
                        ue9Var = ef9Var.f7630a.f6083o;
                        if (ue9Var == null) {
                            ue9Var2 = null;
                        } else {
                            ue9Var2 = null;
                        }
                        if (ue9Var2 != null) {
                            t17Var.m10002a(ue9Var2);
                            return dc9Var;
                        }
                    }
                }
            }
        }
        return dc9Var;
    }
}
