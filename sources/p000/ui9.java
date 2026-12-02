package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ui9 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f35747j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ vi9 f35748k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui9(vi9 vi9Var, byte b) {
        super(1);
        this.f35747j = b;
        this.f35748k = vi9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        long j;
        byte b = this.f35747j;
        vi9 vi9Var = this.f35748k;
        switch (b) {
            case 0:
                w79 w79Var = (w79) obj;
                ep2 ep2Var = ep2.f8159i;
                ep2 ep2Var2 = ep2.f8160j;
                if (w79Var.mo10597c(ep2Var, ep2Var2)) {
                    a89 a89Var = vi9Var.f37149x.f34483a;
                    return op2.f26036c;
                }
                if (!w79Var.mo10597c(ep2Var2, ep2.f8161k)) {
                    return op2.f26036c;
                }
                a89 a89Var2 = vi9Var.f37150y.f18531a;
                return op2.f26036c;
            default:
                int iOrdinal = ((ep2) obj).ordinal();
                if (iOrdinal == 0) {
                    a89 a89Var3 = vi9Var.f37149x.f34483a;
                    j = bc1.f2454h;
                } else if (iOrdinal == 1) {
                    a89 a89Var4 = vi9Var.f37149x.f34483a;
                    a89 a89Var5 = vi9Var.f37150y.f18531a;
                    j = bc1.f2454h;
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    a89 a89Var6 = vi9Var.f37150y.f18531a;
                    j = vi9Var.f37151z.f10716e;
                }
                return new bc1(j);
        }
    }
}
