package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gj5 extends ij5 {

    /* JADX INFO: renamed from: r */
    public final Class f11208r;

    public gj5(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.f11208r = cls;
        } else {
            b85.m936e(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // p000.ij5, p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        return this.f11208r.getName();
    }

    @Override // p000.ij5
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum mo4116d(String str) {
        Object obj;
        Class cls = this.f11208r;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (ul8.m10755S(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbM8188p = ov6.m8188p("Enum value ", str, " not found for type ");
        sbM8188p.append(cls.getName());
        sbM8188p.append('.');
        throw new IllegalArgumentException(sbM8188p.toString());
    }
}
