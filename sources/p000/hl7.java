package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hl7 extends ps3 {

    /* JADX INFO: renamed from: l */
    public final transient os3 f12986l;

    /* JADX INFO: renamed from: m */
    public final transient Object[] f12987m;

    /* JADX INFO: renamed from: n */
    public final transient boolean f12988n;

    /* JADX INFO: renamed from: o */
    public final transient int f12989o;

    /* JADX WARN: Multi-variable type inference failed */
    public hl7(os3 os3Var, Object[] objArr, int i, int i2) {
        this.f12986l = os3Var;
        this.f12987m = objArr;
        this.f12988n = i;
        this.f12989o = i2;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: b */
    public final int mo2871b(int i, Object[] objArr) {
        return mo2870a().mo2871b(i, objArr);
    }

    @Override // p000.gs3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f12986l.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public final kc9 iterator() {
        return mo2870a().listIterator(0);
    }

    @Override // p000.ps3
    /* JADX INFO: renamed from: l */
    public final ms3 mo4611l() {
        return new gl7(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f12989o;
    }
}
