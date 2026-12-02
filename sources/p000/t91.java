package p000;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t91 {

    /* JADX INFO: renamed from: a */
    public final byte f33570a;

    /* JADX INFO: renamed from: b */
    public final Method f33571b;

    /* JADX WARN: Multi-variable type inference failed */
    public t91(int i, Method method) {
        this.f33570a = i;
        this.f33571b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t91)) {
            return false;
        }
        t91 t91Var = (t91) obj;
        return this.f33570a == t91Var.f33570a && this.f33571b.getName().equals(t91Var.f33571b.getName());
    }

    public final int hashCode() {
        return this.f33571b.getName().hashCode() + (this.f33570a * 31);
    }
}
