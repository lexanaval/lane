package p000;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ov7 implements lv7, nw7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ mv7 f26358i;

    /* JADX INFO: renamed from: j */
    public qn4 f26359j;

    /* JADX INFO: renamed from: k */
    public dz3 f26360k;

    public ov7(mv7 mv7Var) {
        this.f26358i = mv7Var;
        Object objMo208e = mv7Var.mo208e("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objMo208e instanceof Bundle ? (Bundle) objMo208e : null;
        if (bundle != null && this.f26360k == null) {
            dz3 dz3Var = new dz3(new j45(this, new mw7(this, (byte) 0)));
            this.f26360k = dz3Var;
            dz3Var.m2710x(bundle);
        }
        mv7Var.mo205a(new zj5(this, (byte) 28), "androidx.savedstate.SavedStateRegistry");
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: a */
    public final kv7 mo205a(w73 w73Var, String str) {
        return this.f26358i.mo205a(w73Var, str);
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: c */
    public final boolean mo206c(Object obj) {
        return this.f26358i.mo206c(obj);
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: d */
    public final Map mo207d() {
        return this.f26358i.mo207d();
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: e */
    public final Object mo208e(String str) {
        return this.f26358i.mo208e(str);
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        dz3 dz3Var = this.f26360k;
        if (dz3Var == null) {
            dz3 dz3Var2 = new dz3(new j45(this, new mw7(this, (byte) 0)));
            this.f26360k = dz3Var2;
            dz3Var2.m2710x(null);
            dz3Var = dz3Var2;
        }
        return (ep3) dz3Var.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        qn4 qn4Var = this.f26359j;
        if (qn4Var != null) {
            return qn4Var;
        }
        qn4 qn4Var2 = new qn4(this, false);
        this.f26359j = qn4Var2;
        return qn4Var2;
    }
}
