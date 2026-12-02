package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1443i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jq6 f1444j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ e42 f1445k;

    public /* synthetic */ ap6(jq6 jq6Var, e42 e42Var, byte b) {
        this.f1443i = b;
        this.f1444j = jq6Var;
        this.f1445k = e42Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f1443i;
        dc9 dc9Var = dc9.f5870a;
        e42 e42Var = this.f1445k;
        jq6 jq6Var = this.f1444j;
        x04 x04Var = (x04) obj;
        switch (b) {
            case 0:
                jq6Var.m5832a(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L)));
                break;
            case 1:
                jq6Var.f16689a.setValue(new gb2(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L))));
                break;
            case 2:
                jq6Var.m5832a(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L)));
                break;
            case 3:
                jq6Var.m5832a(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L)));
                break;
            case 4:
                jq6Var.m5832a(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L)));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                jq6Var.f16690b.setValue(new gb2(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L))));
                break;
            default:
                jq6Var.f16689a.setValue(new gb2(e42Var.mo854b0((int) (x04Var.f39501a & 4294967295L))));
                break;
        }
        return dc9Var;
    }
}
