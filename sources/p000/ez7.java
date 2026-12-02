package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ez7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8630i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fz7 f8631j;

    public /* synthetic */ ez7(fz7 fz7Var, byte b) {
        this.f8630i = b;
        this.f8631j = fz7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f8630i;
        dc9 dc9Var = dc9.f5870a;
        fz7 fz7Var = this.f8631j;
        q91 q91Var = (q91) obj;
        switch (b) {
            case 0:
                q91Var.getClass();
                q91Var.m8686a("type", hl8.f12991b);
                q91Var.m8686a("value", sd5.m9749v("kotlinx.serialization.Sealed<" + fz7Var.f10277a.m8338d() + '>', j48.f15700d, new g48[0], new ez7(fz7Var, (byte) 1)));
                List list = fz7Var.f10278b;
                list.getClass();
                q91Var.f28532b = list;
                break;
            default:
                q91Var.getClass();
                for (Map.Entry entry : fz7Var.f10281e.entrySet()) {
                    q91Var.m8686a((String) entry.getKey(), ((a74) entry.getValue()).mo24e());
                }
                break;
        }
        return dc9Var;
    }
}
