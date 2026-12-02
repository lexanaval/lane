package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rp2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f30913j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ sp2 f30914k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp2(sp2 sp2Var, byte b) {
        super(1);
        this.f30913j = b;
        this.f30914k = sp2Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f30913j;
        ep2 ep2Var = ep2.f8161k;
        ep2 ep2Var2 = ep2.f8160j;
        ep2 ep2Var3 = ep2.f8159i;
        sp2 sp2Var = this.f30914k;
        switch (b) {
            case 0:
                w79 w79Var = (w79) obj;
                boolean zMo10597c = w79Var.mo10597c(ep2Var3, ep2Var2);
                Object obj2 = null;
                if (zMo10597c) {
                    r71 r71Var = sp2Var.f32670A.f34483a.f371c;
                    if (r71Var != null) {
                        obj2 = r71Var.f30071c;
                    }
                } else if (w79Var.mo10597c(ep2Var2, ep2Var)) {
                    r71 r71Var2 = sp2Var.f32671B.f18531a.f371c;
                    if (r71Var2 != null) {
                        obj2 = r71Var2.f30071c;
                    }
                } else {
                    obj2 = op2.f26038e;
                }
                return obj2 == null ? op2.f26038e : obj2;
            default:
                w79 w79Var2 = (w79) obj;
                if (w79Var2.mo10597c(ep2Var3, ep2Var2)) {
                    sb8 sb8Var = sp2Var.f32670A.f34483a.f370b;
                    return sb8Var != null ? sb8Var.f32063b : op2.f26037d;
                }
                if (!w79Var2.mo10597c(ep2Var2, ep2Var)) {
                    return op2.f26037d;
                }
                sb8 sb8Var2 = sp2Var.f32671B.f18531a.f370b;
                return sb8Var2 != null ? sb8Var2.f32063b : op2.f26037d;
        }
    }
}
