package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i64 extends a64 {

    /* JADX INFO: renamed from: q */
    public String f13829q;

    /* JADX INFO: renamed from: r */
    public boolean f13830r;

    @Override // p000.a64
    /* JADX INFO: renamed from: J */
    public final b54 mo142J() {
        return new u54((LinkedHashMap) this.f251p);
    }

    @Override // p000.a64
    /* JADX INFO: renamed from: M */
    public final void mo145M(b54 b54Var, String str) {
        str.getClass();
        b54Var.getClass();
        if (!this.f13830r) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f251p;
            String str2 = this.f13829q;
            if (str2 == null) {
                z14.m12800N("tag");
                throw null;
            }
            linkedHashMap.put(str2, b54Var);
            this.f13830r = true;
            return;
        }
        if (b54Var instanceof y54) {
            this.f13829q = ((y54) b54Var).mo7799a();
            this.f13830r = false;
        } else {
            if (b54Var instanceof u54) {
                throw z14.m12809g(w54.f38234b);
            }
            if (b54Var instanceof g44) {
                throw z14.m12809g(i44.f13742b);
            }
            fr2.m3615n();
        }
    }
}
