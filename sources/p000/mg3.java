package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mg3 {

    /* JADX INFO: renamed from: a */
    public final String f22176a;

    /* JADX INFO: renamed from: b */
    public final String f22177b;

    public mg3(String str, String str2) {
        str2.getClass();
        this.f22176a = str;
        this.f22177b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg3)) {
            return false;
        }
        mg3 mg3Var = (mg3) obj;
        return this.f22176a.equals(mg3Var.f22176a) && z14.m12812k(this.f22177b, mg3Var.f22177b);
    }

    public final int hashCode() {
        return this.f22177b.hashCode() + (this.f22176a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("HomeFeedCacheLocale(language=", this.f22176a, ", country=", this.f22177b, ")");
    }
}
