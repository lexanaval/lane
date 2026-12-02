package p000;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: v6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@sj5("activity")
public class C0787v6 extends tj5 {

    /* JADX INFO: renamed from: c */
    public final Activity f36642c;

    public C0787v6(Context context) {
        context.getClass();
        for (Object obj : d48.m2224E0(new C0856x1((byte) 10), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f36642c = (Activity) obj;
            }
        }
        obj = null;
        this.f36642c = (Activity) obj;
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: c */
    public final qi5 mo10323c(qi5 qi5Var) {
        throw new IllegalStateException(tc5.m10171n(new StringBuilder("Destination "), ((C0750u6) qi5Var).f28868j.f29492a, " does not have an Intent set.").toString());
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: f */
    public final boolean mo10324f() {
        Activity activity = this.f36642c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
