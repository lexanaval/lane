package p000;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k14 extends jj5 {

    /* JADX INFO: renamed from: q */
    public final Class f17132q;

    /* JADX INFO: renamed from: r */
    public final Class f17133r;

    public k14(Class cls) {
        super(true);
        this.f17132q = cls;
        if (!Serializable.class.isAssignableFrom(cls)) {
            b85.m936e(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            this.f17133r = cls;
        } else {
            b85.m936e(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof Serializable) {
            return (Serializable) obj;
        }
        return null;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        return this.f17133r.getName();
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        Object obj = null;
        if (str.equals("null")) {
            return null;
        }
        Class cls = this.f17133r;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        for (Object obj2 : enumConstants) {
            Enum r5 = (Enum) obj2;
            r5.getClass();
            if (ul8.m10755S(r5.name(), str, true)) {
                obj = obj2;
                break;
            }
        }
        Enum r1 = (Enum) obj;
        if (r1 != null) {
            return r1;
        }
        StringBuilder sbM8188p = ov6.m8188p("Enum value ", str, " not found for type ");
        sbM8188p.append(cls.getName());
        sbM8188p.append('.');
        throw new IllegalArgumentException(sbM8188p.toString());
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        str.getClass();
        bundle.putSerializable(str, (Serializable) this.f17132q.cast((Serializable) obj));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k14)) {
            return false;
        }
        return this.f17132q.equals(((k14) obj).f17132q);
    }

    public final int hashCode() {
        return this.f17132q.hashCode();
    }
}
