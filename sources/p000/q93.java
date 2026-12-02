package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q93 implements u95 {

    /* JADX INFO: renamed from: b */
    public static final q93 f28539b = new q93(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f28540a;

    public /* synthetic */ q93(byte b) {
        this.f28540a = b;
    }

    @Override // p000.u95
    /* JADX INFO: renamed from: a */
    public final he7 mo1415a(Class cls) {
        switch (this.f28540a) {
            case 0:
                if (!t93.class.isAssignableFrom(cls)) {
                    fr2.m3618q("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (he7) t93.m10118d(cls.asSubclass(t93.class)).mo6406c(3);
                } catch (Exception e) {
                    b85.m943m("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // p000.u95
    /* JADX INFO: renamed from: b */
    public final boolean mo1416b(Class cls) {
        switch (this.f28540a) {
            case 0:
                return t93.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
