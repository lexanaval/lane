package p000;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u84 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35271m;

    /* JADX INFO: renamed from: n */
    public boolean f35272n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f35273o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Context f35274p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ kg8 f35275q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u84(Context context, kg8 kg8Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35271m = b;
        this.f35274p = context;
        this.f35275q = kg8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35271m;
        dc9 dc9Var = dc9.f5870a;
        List list = (List) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((u84) mo6u(nn1Var, list)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35271m;
        kg8 kg8Var = this.f35275q;
        Context context = this.f35274p;
        switch (b) {
            case 0:
                u84 u84Var = new u84(context, kg8Var, nn1Var, (byte) 0);
                u84Var.f35273o = obj;
                return u84Var;
            default:
                u84 u84Var2 = new u84(context, kg8Var, nn1Var, (byte) 1);
                u84Var2.f35273o = obj;
                return u84Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f35271m;
        dc9 dc9Var = dc9.f5870a;
        kg8 kg8Var = this.f35275q;
        Context context = this.f35274p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                List list = (List) this.f35273o;
                boolean z = this.f35272n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean z2 = !((Boolean) kg8Var.getValue()).booleanValue();
                this.f35273o = null;
                this.f35272n = true;
                return mr9.m7290A(context, list, z2, this) == ap1Var ? ap1Var : dc9Var;
            default:
                List list2 = (List) this.f35273o;
                boolean z3 = this.f35272n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean z4 = !((Boolean) kg8Var.getValue()).booleanValue();
                this.f35273o = null;
                this.f35272n = true;
                return mr9.m7290A(context, list2, z4, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
