package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j84 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15889i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList f15890j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ph0 f15891k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ l94 f15892l;

    public /* synthetic */ j84(ArrayList arrayList, ph0 ph0Var, l94 l94Var, byte b) {
        this.f15889i = b;
        this.f15890j = arrayList;
        this.f15891k = ph0Var;
        this.f15892l = l94Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15889i;
        dc9 dc9Var = dc9.f5870a;
        l94 l94Var = this.f15892l;
        ph0 ph0Var = this.f15891k;
        ArrayList arrayList = this.f15890j;
        switch (b) {
            case 0:
                pm3 pm3Var = (pm3) obj;
                pm3Var.getClass();
                pm3Var.f27499e = false;
                pm3Var.m8451a(sh0.f32264d, new j84(arrayList, ph0Var, l94Var, (byte) 1));
                pm3Var.m8451a(kp3.f18408b, new q24((byte) 13));
                break;
            default:
                th0 th0Var = (th0) obj;
                th0Var.getClass();
                th0Var.f33940b = arrayList;
                th0Var.f33942d = ph0Var;
                th0Var.f33941c = l94Var;
                break;
        }
        return dc9Var;
    }
}
