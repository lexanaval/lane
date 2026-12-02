package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nr2 implements hb7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24253i;

    /* JADX INFO: renamed from: j */
    public final ct7 f24254j;

    public /* synthetic */ nr2(ct7 ct7Var, byte b) {
        this.f24253i = b;
        this.f24254j = ct7Var;
    }

    @Override // p000.hb7
    public final Object get() {
        byte b = this.f24253i;
        ct7 ct7Var = this.f24254j;
        switch (b) {
            case 0:
                String packageName = ((Context) ct7Var.f5083j).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                fr2.m3614m("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new nx7(nx7.f24542l, (Context) ct7Var.f5083j, "com.google.android.datatransport.events");
        }
    }
}
