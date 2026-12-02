package p000;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: renamed from: ar */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0031ar implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1497i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ak9 f1498j;

    public /* synthetic */ C0031ar(ak9 ak9Var, byte b) {
        this.f1497i = b;
        this.f1498j = ak9Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f1497i;
        dc9 dc9Var = dc9.f5870a;
        ak9 ak9Var = this.f1498j;
        switch (b) {
            case 0:
                AbstractC0179er.m3144m(ak9Var);
                return dc9Var;
            case 1:
                ak9Var.f8224H.m10207E();
                return dc9Var;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                ak9Var.f989J.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                ak9.m358n(ak9Var);
                return dc9Var;
            case 4:
                ak9Var.f993N.mo37c(ak9Var.f989J);
                return dc9Var;
            default:
                ak9Var.f992M.mo37c(ak9Var.f989J);
                return dc9Var;
        }
    }
}
