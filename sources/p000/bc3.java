package p000;

import android.text.TextUtils;
import android.util.Pair;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bc3 implements on1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2460i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f2461j;

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) throws ExecutionException {
        byte b = this.f2460i;
        String str = this.f2461j;
        switch (b) {
            case 0:
                if (!z3aVar.m12881i()) {
                    throw new ExecutionException(z3aVar.m12878f());
                }
                String str2 = (String) z3aVar.m12879g();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !z3aVar.m12881i() ? du4.m2561u(dc1.m2297t(z3aVar)) : du4.m2562v(new Pair((String) z3aVar.m12879g(), str));
        }
    }
}
