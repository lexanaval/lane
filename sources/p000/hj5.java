package p000;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj5 extends jj5 {

    /* JADX INFO: renamed from: q */
    public final Class f12913q;

    public hj5(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f12913q = cls;
        } else {
            b85.m936e(cls, " does not implement Parcelable or Serializable.");
            throw null;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.get(str);
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        return this.f12913q.getName();
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        str.getClass();
        this.f12913q.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !hj5.class.equals(obj.getClass())) {
            return false;
        }
        return this.f12913q.equals(((hj5) obj).f12913q);
    }

    public final int hashCode() {
        return this.f12913q.hashCode();
    }
}
