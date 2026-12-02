package p000;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r44 implements go2 {

    /* JADX INFO: renamed from: f */
    public static final p44 f29971f;

    /* JADX INFO: renamed from: g */
    public static final p44 f29972g;

    /* JADX INFO: renamed from: a */
    public final HashMap f29974a;

    /* JADX INFO: renamed from: b */
    public final HashMap f29975b;

    /* JADX INFO: renamed from: c */
    public final o44 f29976c;

    /* JADX INFO: renamed from: d */
    public boolean f29977d;

    /* JADX INFO: renamed from: e */
    public static final o44 f29970e = new o44((byte) 0);

    /* JADX INFO: renamed from: h */
    public static final q44 f29973h = new q44();

    /* JADX WARN: Type inference failed for: r0v1, types: [p44] */
    /* JADX WARN: Type inference failed for: r0v2, types: [p44] */
    static {
        final byte b = 0;
        f29971f = new yh9() { // from class: p44
            @Override // p000.fo2
            /* JADX INFO: renamed from: a */
            public final void mo2883a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((zh9) obj2).mo215b((String) obj);
                        break;
                    default:
                        ((zh9) obj2).mo216c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        f29972g = new yh9() { // from class: p44
            @Override // p000.fo2
            /* JADX INFO: renamed from: a */
            public final void mo2883a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((zh9) obj2).mo215b((String) obj);
                        break;
                    default:
                        ((zh9) obj2).mo216c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public r44() {
        HashMap map = new HashMap();
        this.f29974a = map;
        HashMap map2 = new HashMap();
        this.f29975b = map2;
        this.f29976c = f29970e;
        this.f29977d = false;
        map2.put(String.class, f29971f);
        map.remove(String.class);
        map2.put(Boolean.class, f29972g);
        map.remove(Boolean.class);
        map2.put(Date.class, f29973h);
        map.remove(Date.class);
    }

    /* JADX INFO: renamed from: a */
    public final go2 m9201a(Class cls, xo5 xo5Var) {
        this.f29974a.put(cls, xo5Var);
        this.f29975b.remove(cls);
        return this;
    }
}
