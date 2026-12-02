package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o44 implements xo5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f24818a;

    @Override // p000.fo2
    /* JADX INFO: renamed from: a */
    public final void mo2883a(Object obj, Object obj2) {
        switch (this.f24818a) {
            case 0:
                throw new io2("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                yo5 yo5Var = (yo5) obj2;
                yo5Var.mo6574a(za7.f43094f, entry.getKey());
                yo5Var.mo6574a(za7.f43095g, entry.getValue());
                return;
            default:
                throw new io2("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
