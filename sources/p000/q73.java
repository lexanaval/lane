package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q73 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public Object f28461m;

    /* JADX INFO: renamed from: n */
    public byte f28462n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ String f28463o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ boolean f28464p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ u73 f28465q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q73(u73 u73Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f28465q = u73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        q73 q73Var = new q73(this.f28465q, (nn1) obj3);
        q73Var.f28463o = (String) obj;
        q73Var.f28464p = zBooleanValue;
        return q73Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f28463o;
        boolean z = this.f28464p;
        byte b = this.f28462n;
        u73 u73Var = this.f28465q;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            wo6 wo6Var = u73Var.f35232d;
            this.f28463o = str;
            this.f28464p = z;
            this.f28462n = (byte) 1;
            id0 id0Var = wo6Var.f39054b;
            obj = wo6Var.m11646a0("lane_likes", new oo6(wo6Var, id0Var.m5004m(), id0Var.m5005n(), "lane_likes", str, z, null), this);
            if (obj != ap1Var) {
            }
            return ap1Var;
        }
        if (b != 1) {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = this.f28461m;
            yy4.m12769w(obj);
            return obj2;
        }
        yy4.m12769w(obj);
        if (((qq7) obj) instanceof pq7) {
            r69 r69Var = u73Var.f35231c;
            this.f28463o = null;
            this.f28461m = obj;
            this.f28464p = z;
            this.f28462n = (byte) 2;
            if (r69Var.f30067a.m8663c(str, this) == ap1Var) {
                return ap1Var;
            }
        }
        return obj;
    }
}
