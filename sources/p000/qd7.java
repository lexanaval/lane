package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qd7 {

    /* JADX INFO: renamed from: a */
    public final Class f28655a;

    /* JADX INFO: renamed from: b */
    public final Class f28656b;

    public qd7(Class cls, Class cls2) {
        this.f28655a = cls;
        this.f28656b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static qd7 m8700a(Class cls) {
        return new qd7(pd7.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qd7.class != obj.getClass()) {
            return false;
        }
        qd7 qd7Var = (qd7) obj;
        if (this.f28656b.equals(qd7Var.f28656b)) {
            return this.f28655a.equals(qd7Var.f28655a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28655a.hashCode() + (this.f28656b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f28656b;
        Class cls2 = this.f28655a;
        if (cls2 == pd7.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
