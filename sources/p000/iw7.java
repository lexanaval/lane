package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iw7 implements lw7 {

    /* JADX INFO: renamed from: a */
    public final ep3 f15316a;

    /* JADX INFO: renamed from: b */
    public boolean f15317b;

    /* JADX INFO: renamed from: c */
    public Bundle f15318c;

    /* JADX INFO: renamed from: d */
    public final rp8 f15319d;

    public iw7(ep3 ep3Var, pk9 pk9Var) {
        ep3Var.getClass();
        this.f15316a = ep3Var;
        this.f15319d = new rp8(new zj5(pk9Var, (byte) 29));
    }

    @Override // p000.lw7
    /* JADX INFO: renamed from: a */
    public final Bundle mo2385a() {
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        Bundle bundle = this.f15318c;
        if (bundle != null) {
            bundleM2493l.putAll(bundle);
        }
        for (Map.Entry entry : ((jw7) this.f15319d.getValue()).f16866b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo2385a = ((dg1) ((ew7) entry.getValue()).f8504b.f5827m).mo2385a();
            if (!bundleMo2385a.isEmpty()) {
                str.getClass();
                bundleM2493l.putBundle(str, bundleMo2385a);
            }
        }
        this.f15317b = false;
        return bundleM2493l;
    }

    /* JADX INFO: renamed from: b */
    public final void m5324b() {
        if (this.f15317b) {
            return;
        }
        Bundle bundleM3130w = this.f15316a.m3130w("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        Bundle bundle = this.f15318c;
        if (bundle != null) {
            bundleM2493l.putAll(bundle);
        }
        if (bundleM3130w != null) {
            bundleM2493l.putAll(bundleM3130w);
        }
        this.f15318c = bundleM2493l;
        this.f15317b = true;
    }
}
