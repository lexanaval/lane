package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j14 extends wb1 {

    /* JADX INFO: renamed from: q */
    public final gj5 f15493q;

    public j14(Class cls) {
        super(true);
        this.f15493q = new gj5(cls);
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        return "List<" + this.f15493q.f11208r.getName() + "}>";
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: c */
    public final Object mo5432c(Object obj, String str) {
        List list = (List) obj;
        List listM13004D = zl5.m13004D(this.f15493q.mo4116d(str));
        return list != null ? xb1.m12073x0(list, listM13004D) : listM13004D;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        return zl5.m13004D(this.f15493q.mo4116d(str));
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        List list = (List) obj;
        str.getClass();
        bundle.putSerializable(str, list != null ? new ArrayList(list) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j14)) {
            return false;
        }
        return this.f15493q.equals(((j14) obj).f15493q);
    }

    public final int hashCode() {
        return this.f15493q.f14689q.hashCode();
    }
}
