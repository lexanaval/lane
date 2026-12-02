package p000;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gl7 extends ms3 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ hl7 f11455k;

    public gl7(hl7 hl7Var) {
        this.f11455k = hl7Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hl7 hl7Var = this.f11455k;
        du4.m2556p(i, hl7Var.f12989o);
        Object[] objArr = hl7Var.f12987m;
        int i2 = i << 1;
        boolean z = hl7Var.f12988n;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: h */
    public final boolean mo2872h() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11455k.f12989o;
    }
}
