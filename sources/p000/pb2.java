package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pb2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27063m;

    /* JADX INFO: renamed from: n */
    public boolean f27064n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ee5 f27065o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f27066p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pb2(ee5 ee5Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27063m = b;
        this.f27065o = ee5Var;
        this.f27066p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27063m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((pb2) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f27063m) {
            case 0:
                return new pb2(this.f27065o, this.f27066p, nn1Var, (byte) 0);
            case 1:
                return new pb2(this.f27065o, this.f27066p, nn1Var, (byte) 1);
            default:
                return new pb2(this.f27065o, this.f27066p, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f27063m;
        ef5 ef5Var = this.f27066p;
        ee5 ee5Var = this.f27065o;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f27064n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ArrayList arrayList = new ArrayList();
                e88 e88Var = ee5Var.f7591a;
                ob2 ob2Var = new ob2(arrayList, ef5Var, (byte) 0);
                this.f27064n = true;
                e88Var.mo418a(ob2Var, this);
                return ap1Var;
            case 1:
                boolean z2 = this.f27064n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ArrayList arrayList2 = new ArrayList();
                e88 e88Var2 = ee5Var.f7591a;
                ob2 ob2Var2 = new ob2(arrayList2, ef5Var, (byte) 1);
                this.f27064n = true;
                e88Var2.mo418a(ob2Var2, this);
                return ap1Var;
            default:
                boolean z3 = this.f27064n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ArrayList arrayList3 = new ArrayList();
                e88 e88Var3 = ee5Var.f7591a;
                ob2 ob2Var3 = new ob2(arrayList3, ef5Var, (byte) 2);
                this.f27064n = true;
                e88Var3.mo418a(ob2Var3, this);
                return ap1Var;
        }
    }
}
