package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class im3 {

    /* JADX INFO: renamed from: a */
    public static final qt4 f14764a = st4.m9925b("io.ktor.client.plugins.HttpCallValidator");

    /* JADX INFO: renamed from: b */
    public static final oa1 f14765b = new oa1("HttpResponseValidator", dm3.f6367p, new va3(26));

    /* JADX INFO: renamed from: c */
    public static final i90 f14766c;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(Boolean.class);
        try {
            r99VarM3568c = fk7.m3568c(Boolean.TYPE);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f14766c = new i90("ExpectSuccessAttributeKey", new n99(p91VarM3566a, r99VarM3568c));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final void m5143a(List list, Throwable th, go3 go3Var, pn1 pn1Var) {
        fm3 fm3Var;
        Iterator it;
        if (pn1Var instanceof fm3) {
            fm3Var = (fm3) pn1Var;
            int i = fm3Var.f9592m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm3Var.f9592m = i - Integer.MIN_VALUE;
            } else {
                fm3Var = new fm3(pn1Var);
            }
        } else {
            fm3Var = new fm3(pn1Var);
        }
        Object obj = fm3Var.f9591l;
        int i2 = fm3Var.f9592m;
        if (i2 == 0) {
            yy4.m12769w(obj);
            f14764a.mo7288h("Processing exception " + th + " for request " + go3Var.getUrl());
            it = list.iterator();
        } else if (i2 != 1 && i2 != 2) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            yy4.m12769w(obj);
            it = null;
        }
        if (it.hasNext()) {
            if (it.next() == null) {
                fr2.m3615n();
            } else {
                px7.m8567c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m5144b(List list, v02 v02Var, pn1 pn1Var) {
        gm3 gm3Var;
        Iterator it;
        if (pn1Var instanceof gm3) {
            gm3Var = (gm3) pn1Var;
            int i = gm3Var.f11472o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gm3Var.f11472o = i - Integer.MIN_VALUE;
            } else {
                gm3Var = new gm3(pn1Var);
            }
        } else {
            gm3Var = new gm3(pn1Var);
        }
        Object obj = gm3Var.f11471n;
        int i2 = gm3Var.f11472o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            f14764a.mo7288h("Validating response for request " + v02Var.m10857H().m7668d().getUrl());
            it = list.iterator();
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = gm3Var.f11470m;
            v02Var = gm3Var.f11469l;
            yy4.m12769w(obj);
        }
        while (it.hasNext()) {
            m83 m83Var = (m83) it.next();
            gm3Var.f11469l = v02Var;
            gm3Var.f11470m = it;
            gm3Var.f11472o = 1;
            Object objMo5o = m83Var.mo5o(v02Var, gm3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m5145c(ho3 ho3Var) {
        ho3Var.f13113f.m12205e(f14766c, Boolean.FALSE);
    }
}
