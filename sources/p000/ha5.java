package p000;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ha5 {

    /* JADX INFO: renamed from: a */
    public final dz3 f12446a;

    /* JADX INFO: renamed from: b */
    public final oa1 f12447b;

    /* JADX INFO: renamed from: c */
    public final HashMap f12448c;

    public ha5(Context context, oa1 oa1Var) {
        dz3 dz3Var = new dz3(context, (byte) 17);
        this.f12448c = new HashMap();
        this.f12446a = dz3Var;
        this.f12447b = oa1Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized h89 m4468a(String str) {
        if (this.f12448c.containsKey(str)) {
            return (h89) this.f12448c.get(str);
        }
        CctBackendFactory cctBackendFactoryM2701m = this.f12446a.m2701m(str);
        if (cctBackendFactoryM2701m == null) {
            return null;
        }
        oa1 oa1Var = this.f12447b;
        h89 h89VarCreate = cctBackendFactoryM2701m.create(new hf0((Context) oa1Var.f25076j, (ab1) oa1Var.f25077k, (ab1) oa1Var.f25078l, str));
        this.f12448c.put(str, h89VarCreate);
        return h89VarCreate;
    }
}
