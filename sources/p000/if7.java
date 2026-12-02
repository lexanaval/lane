package p000;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class if7 {

    /* JADX INFO: renamed from: a */
    public final boolean f14495a;

    /* JADX INFO: renamed from: b */
    public final List f14496b;

    /* JADX INFO: renamed from: c */
    public int f14497c;

    /* JADX INFO: renamed from: d */
    public final Object f14498d;

    /* JADX INFO: renamed from: e */
    public final Object f14499e;

    /* JADX INFO: renamed from: f */
    public Object f14500f;

    /* JADX INFO: renamed from: g */
    public final Object f14501g;

    public if7(C0345ja c0345ja, ct7 ct7Var, ye7 ye7Var, boolean z) {
        List listM11724j;
        ct7Var.getClass();
        this.f14498d = c0345ja;
        this.f14499e = ct7Var;
        this.f14495a = z;
        wn2 wn2Var = wn2.f38991i;
        this.f14496b = wn2Var;
        this.f14500f = wn2Var;
        this.f14501g = new ArrayList();
        URI uriM7276g = c0345ja.f15950h.m7276g();
        if (uriM7276g.getHost() == null) {
            listM11724j = wx9.m11724j(new Proxy[]{Proxy.NO_PROXY});
        } else {
            List<Proxy> listSelect = c0345ja.f15949g.select(uriM7276g);
            listM11724j = (listSelect == null || listSelect.isEmpty()) ? wx9.m11724j(new Proxy[]{Proxy.NO_PROXY}) : wx9.m11723i(listSelect);
        }
        this.f14496b = listM11724j;
        this.f14497c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5049a() {
        return this.f14497c < this.f14496b.size() || !((ArrayList) this.f14501g).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX INFO: renamed from: b */
    public final Object m5050b(pn1 pn1Var) {
        hf7 hf7Var;
        g14 g14Var;
        br3 br3Var = (br3) this.f14498d;
        int i = this.f14497c;
        if (pn1Var instanceof hf7) {
            hf7Var = (hf7) pn1Var;
            int i2 = hf7Var.f12728o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hf7Var.f12728o = i2 - Integer.MIN_VALUE;
            } else {
                hf7Var = new hf7(this, pn1Var);
            }
        } else {
            hf7Var = new hf7(this, pn1Var);
        }
        hf7 hf7Var2 = hf7Var;
        Object objMo3899a = hf7Var2.f12726m;
        int i3 = hf7Var2.f12728o;
        if (i3 == 0) {
            yy4.m12769w(objMo3899a);
            g14 g14Var2 = (g14) this.f14496b.get(i);
            if7 if7Var = new if7(br3Var, this.f14496b, i + 1, (br3) this.f14499e, (hb8) this.f14500f, (hf3) this.f14501g, this.f14495a);
            hf7Var2.f12725l = g14Var2;
            hf7Var2.f12728o = 1;
            objMo3899a = g14Var2.mo3899a(if7Var, hf7Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objMo3899a == ap1Var) {
                return ap1Var;
            }
            g14Var = g14Var2;
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g14Var = hf7Var2.f12725l;
            yy4.m12769w(objMo3899a);
        }
        ir3 ir3Var = (ir3) objMo3899a;
        br3 br3VarMo2061b = ir3Var.mo2061b();
        if (br3VarMo2061b.f3157a != br3Var.f3157a) {
            fr2.m3612k(g14Var, "' cannot modify the request's context.", "Interceptor '");
            return null;
        }
        if (br3VarMo2061b.f3158b == no5.f24148a) {
            fr2.m3612k(g14Var, "' cannot set the request's data to null.", "Interceptor '");
            return null;
        }
        if (br3VarMo2061b.f3159c != br3Var.f3159c) {
            fr2.m3612k(g14Var, "' cannot modify the request's target.", "Interceptor '");
            return null;
        }
        if (br3VarMo2061b.f3170n == br3Var.f3170n) {
            return ir3Var;
        }
        fr2.m3612k(g14Var, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.", "Interceptor '");
        return null;
    }

    public if7(br3 br3Var, List list, int i, br3 br3Var2, hb8 hb8Var, hf3 hf3Var, boolean z) {
        this.f14498d = br3Var;
        this.f14496b = list;
        this.f14497c = i;
        this.f14499e = br3Var2;
        this.f14500f = hb8Var;
        this.f14501g = hf3Var;
        this.f14495a = z;
    }
}
