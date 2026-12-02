package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wk5 implements nt2 {

    /* JADX INFO: renamed from: i */
    public final rp8 f38872i;

    /* JADX INFO: renamed from: j */
    public final rp8 f38873j;

    /* JADX INFO: renamed from: k */
    public final d65 f38874k;

    /* JADX INFO: renamed from: l */
    public final rp8 f38875l;

    public wk5(v44 v44Var) {
        ci5 ci5Var = new ci5((byte) 2);
        vk5 vk5Var = vk5.f37222p;
        ci5 ci5Var2 = new ci5((byte) 3);
        this.f38872i = new rp8(v44Var);
        this.f38873j = o99.m7841L(ci5Var);
        d65 d65Var = new d65((byte) 26, false);
        d65Var.f5580j = vk5Var;
        d65Var.f5581k = ko3.f18352L;
        this.f38874k = d65Var;
        this.f38875l = o99.m7841L(ci5Var2);
    }

    @Override // p000.nt2
    /* JADX INFO: renamed from: f */
    public final ot2 mo2287f(Object obj, yu5 yu5Var, ff7 ff7Var) {
        rd9 rd9Var = (rd9) obj;
        if (!z14.m12812k(rd9Var.f30338c, "http") && !z14.m12812k(rd9Var.f30338c, "https")) {
            return null;
        }
        String str = rd9Var.f30336a;
        rp8 rp8Var = this.f38872i;
        rp8 rp8Var2 = new rp8(new zj5(ff7Var, (byte) 2));
        rp8 rp8Var3 = this.f38873j;
        d65 d65Var = this.f38874k;
        Context context = yu5Var.f42367a;
        Object obj2 = d65Var.f5581k;
        ko3 ko3Var = ko3.f18352L;
        if (obj2 == ko3Var) {
            synchronized (d65Var) {
                obj2 = d65Var.f5581k;
                if (obj2 == ko3Var) {
                    y73 y73Var = (y73) d65Var.f5580j;
                    y73Var.getClass();
                    Object objMo37c = y73Var.mo37c(context);
                    d65Var.f5581k = objMo37c;
                    d65Var.f5580j = null;
                    obj2 = objMo37c;
                }
            }
        }
        return new al5(str, yu5Var, rp8Var, rp8Var2, rp8Var3, new ly3(obj2), this.f38875l);
    }
}
