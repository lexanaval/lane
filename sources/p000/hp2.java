package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 extends qa4 implements m83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ b89 f13153j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f13154k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f13155l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp2(b89 b89Var, w73 w73Var, int i) {
        super(2);
        this.f13153j = b89Var;
        this.f13154k = w73Var;
        this.f13155l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM4828F = i15.m4828F(this.f13155l | 1);
        op2.m8096a(this.f13153j, this.f13154k, (k93) obj, iM4828F);
        return dc9.f5870a;
    }
}
