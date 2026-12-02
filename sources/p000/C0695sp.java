package p000;

import java.util.List;

/* JADX INFO: renamed from: sp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0695sp implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32660i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f32661j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f32662k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f32663l;

    public /* synthetic */ C0695sp(long j, w73 w73Var, boolean z) {
        this.f32661j = j;
        this.f32663l = w73Var;
        this.f32662k = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32660i;
        boolean z = this.f32662k;
        long j = this.f32661j;
        Object obj2 = this.f32663l;
        switch (b) {
            case 0:
                u41 u41Var = (u41) obj;
                return u41Var.m10605d(new C0435lp((w73) obj2, z, ds7.m2502u(u41Var, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) / 2.0f), new yx0(j, 5)));
            default:
                ((l86) obj2).m6630e(j, (List) obj, z);
                return dc9.f5870a;
        }
    }

    public /* synthetic */ C0695sp(l86 l86Var, long j, boolean z) {
        this.f32663l = l86Var;
        this.f32661j = j;
        this.f32662k = z;
    }
}
