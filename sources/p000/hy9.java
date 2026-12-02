package p000;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hy9 {

    /* JADX INFO: renamed from: b */
    public static final Set f13506b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public final dc3 f13507a;

    public hy9(dc3 dc3Var) {
        this.f13507a = dc3Var;
    }

    /* JADX INFO: renamed from: a */
    public final zz9 m4731a(zz9 zz9Var) {
        boolean z = true;
        if (!zz9Var.f4804i && !((Boolean) BasePendingResult.f4795j.get()).booleanValue()) {
            z = false;
        }
        zz9Var.f4804i = z;
        dc3 dc3Var = this.f13507a;
        ic3 ic3Var = dc3Var.f5842k;
        ic3Var.getClass();
        my9 my9Var = new my9(new ry9(zz9Var), ic3Var.f14276i.get(), dc3Var);
        gz9 gz9Var = ic3Var.f14280m;
        gz9Var.sendMessage(gz9Var.obtainMessage(4, my9Var));
        return zz9Var;
    }
}
