package p000;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ij5 extends jj5 {

    /* JADX INFO: renamed from: q */
    public final Class f14689q;

    public ij5(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            b85.m936e(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            b85.m936e(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.f14689q = cls;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public String mo4115b() {
        return this.f14689q.getName();
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.f14689q.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij5)) {
            return false;
        }
        return this.f14689q.equals(((ij5) obj).f14689q);
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable mo4116d(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.f14689q.hashCode();
    }

    public ij5(Class cls, int i) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.f14689q = cls;
        } else {
            b85.m936e(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
