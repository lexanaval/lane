package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c02 {

    /* JADX INFO: renamed from: a */
    public final tx9 f3502a;

    /* JADX INFO: renamed from: b */
    public final C0850ww f3503b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f3504c;

    /* JADX INFO: renamed from: d */
    public final C0557p f3505d;

    public c02(tx9 tx9Var, id0 id0Var) {
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 9);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 10);
        C0557p c0557p = new C0557p(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 25);
        this.f3502a = tx9Var;
        this.f3503b = c0850ww;
        this.f3504c = c0850ww2;
        this.f3505d = c0557p;
    }

    /* JADX INFO: renamed from: a */
    public static nq7 m1413a() {
        return new nq7(new pk5(400, "Invalid artist candle request", null, null, 12));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m1414b(String str, m83 m83Var, pn1 pn1Var) {
        b02 b02Var;
        long jLongValue;
        String str2;
        Object nq7Var;
        long j;
        String message;
        if (pn1Var instanceof b02) {
            b02Var = (b02) pn1Var;
            int i = b02Var.f1899p;
            if ((i & Integer.MIN_VALUE) != 0) {
                b02Var.f1899p = i - Integer.MIN_VALUE;
            } else {
                b02Var = new b02(this, pn1Var);
            }
        } else {
            b02Var = new b02(this, pn1Var);
        }
        qo1 qo1Var = b02Var.f27540j;
        Object objMo5o = b02Var.f1897n;
        int i2 = b02Var.f1899p;
        C0850ww c0850ww = this.f3504c;
        sk5 sk5Var = sk5.f32500i;
        C0850ww c0850ww2 = this.f3503b;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo5o);
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (nl8.m7654p0(str)) {
                    return m1413a();
                }
                String str3 = (String) c0850ww2.mo240b();
                if (str3 == null) {
                    return new nq7(sk5Var);
                }
                jLongValue = ((Number) c0850ww.mo240b()).longValue();
                try {
                    Object objMo37c = this.f3505d.mo37c(str3);
                    b02Var.f1895l = str3;
                    b02Var.f1896m = jLongValue;
                    b02Var.f1899p = 1;
                    objMo5o = m83Var.mo5o(objMo37c, b02Var);
                    if (objMo5o != obj) {
                        str2 = str3;
                    }
                } catch (kd0 e) {
                    e = e;
                    str2 = str3;
                    nq7Var = new nq7(e.f17620i);
                } catch (IOException unused) {
                    str2 = str3;
                    nq7Var = new nq7(qk5.f28926i);
                } catch (m48 e2) {
                    e = e2;
                    str2 = str3;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e3) {
                    e = e3;
                    str2 = str3;
                    b02Var.f1895l = str2;
                    b02Var.f1896m = jLongValue;
                    b02Var.f1899p = 3;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, b02Var);
                    if (objMo5o != obj) {
                        j = jLongValue;
                        nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                        jLongValue = j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (z14.m12812k(c0850ww2.mo240b(), str2)) {
                        }
                        return new nq7(sk5Var);
                    }
                } catch (qa1 e4) {
                    e = e4;
                    str2 = str3;
                    b02Var.f1895l = str2;
                    b02Var.f1896m = jLongValue;
                    b02Var.f1899p = 2;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, b02Var);
                    if (objMo5o != obj) {
                        j = jLongValue;
                        nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                        jLongValue = j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (z14.m12812k(c0850ww2.mo240b(), str2)) {
                        }
                        return new nq7(sk5Var);
                    }
                } catch (Exception e5) {
                    e = e5;
                    str2 = str3;
                    nq7Var = new nq7(new tk5(e));
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = b02Var.f1896m;
                    str2 = b02Var.f1895l;
                    yy4.m12769w(objMo5o);
                    nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                    jLongValue = j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    if (z14.m12812k(c0850ww2.mo240b(), str2)) {
                    }
                    return new nq7(sk5Var);
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = b02Var.f1896m;
                str2 = b02Var.f1895l;
                yy4.m12769w(objMo5o);
                nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                jLongValue = j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (z14.m12812k(c0850ww2.mo240b(), str2) || ((Number) c0850ww.mo240b()).longValue() != jLongValue) {
                    return new nq7(sk5Var);
                }
                if (nq7Var instanceof pq7) {
                    return (qq7) ((pq7) nq7Var).f27693a;
                }
                if (nq7Var instanceof nq7) {
                    return nq7Var;
                }
                fr2.m3615n();
                return null;
            }
            jLongValue = b02Var.f1896m;
            str2 = b02Var.f1895l;
            try {
                yy4.m12769w(objMo5o);
            } catch (kd0 e6) {
                e = e6;
                nq7Var = new nq7(e.f17620i);
            } catch (IOException unused2) {
                nq7Var = new nq7(qk5.f28926i);
            } catch (m48 e7) {
                e = e7;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
            } catch (m58 e8) {
                e = e8;
                b02Var.f1895l = str2;
                b02Var.f1896m = jLongValue;
                b02Var.f1899p = 3;
                objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, b02Var);
                if (objMo5o != obj) {
                    j = jLongValue;
                    nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                    jLongValue = j;
                }
                return obj;
            } catch (qa1 e9) {
                e = e9;
                b02Var.f1895l = str2;
                b02Var.f1896m = jLongValue;
                b02Var.f1899p = 2;
                objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, b02Var);
                if (objMo5o != obj) {
                    j = jLongValue;
                    nq7Var = new nq7((InterfaceC0518ny) objMo5o);
                    jLongValue = j;
                }
                return obj;
            } catch (Exception e10) {
                e = e10;
                nq7Var = new nq7(new tk5(e));
            }
            nq7Var = new pq7((qq7) objMo5o);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (z14.m12812k(c0850ww2.mo240b(), str2)) {
            }
            return new nq7(sk5Var);
        } catch (CancellationException e11) {
            throw e11;
        }
    }
}
